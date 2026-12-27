// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ul3 {
    public final vl3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public ul3(vl3 vl3Var) {
        this.a = vl3Var;
    }

    public final void a(int i, vh7 vh7Var, TLRPC.Chat chat) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int i1 = (vh7Var == null || chat == null) ? 0 : vh7Var.i1();
        if (this.b != i1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = i1;
            TextPaint textPaint = ord.C0[0];
            if (chat != null) {
                ArrayList m = kq7.w1(i).m4.m(chat.id);
                if (m == null || m.isEmpty()) {
                    if (kq7.w1(i).m4.f(chat.id)) {
                        this.g = qo6.M0(yg2.p0(chat) ? 2131747759 : 2131747706, null);
                        return;
                    }
                    kq7.w1(i).m4.o(0, chat.id, true);
                    this.g = qo6.M0(2131748418, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(m);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new ho((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (vh7Var == null || yg2.p0(chat)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = vh7.i2(i, vh7Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic g = kq7.w1(i).m4.g(chat.id, j);
                    if (g != null) {
                        CharSequence j2 = jx4.j(g, textPaint, null);
                        spannableStringBuilder.append(j2);
                        i3 = g.unread_count > 0 ? j2.length() : 0;
                        this.c = j2.length();
                        if (vh7Var.a4()) {
                            this.d = false;
                            z2 = false;
                        } else {
                            z2 = g.unread_count > 0;
                            this.d = z2;
                        }
                    } else {
                        this.d = false;
                        z2 = false;
                        i3 = 0;
                    }
                    if (z2) {
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.setSpan(new tl3(an.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (yg2.p0(chat)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = dm3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        ye0 ye0Var = new ye0(i, this.a);
                        ye0Var.h = false;
                        ye0Var.c(n);
                        this.f.put(Long.valueOf(n), ye0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(dm3.k(mfe.w0, n));
                        valueOf.insert(0, (CharSequence) "  ");
                        valueOf.setSpan(ye0Var, 0, i2, 33);
                        spannableStringBuilder.append((CharSequence) valueOf);
                        i4++;
                        arrayList = arrayList3;
                        i2 = 1;
                    }
                } else {
                    ArrayList arrayList4 = arrayList;
                    boolean z3 = true;
                    for (int i5 = 0; i5 < Math.min(4, arrayList4.size()); i5++) {
                        TextPaint textPaint2 = textPaint;
                        if (((TLRPC.TL_forumTopic) arrayList4.get(i5)).id == j) {
                            textPaint = textPaint2;
                        } else {
                            if (spannableStringBuilder.length() != 0) {
                                if (z3 && z) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                } else {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                            }
                            textPaint = textPaint2;
                            spannableStringBuilder.append(jx4.j((TLRPC.ForumTopic) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = an.o();
                    int i6 = ord.R8;
                    ice iceVar = new ice();
                    iceVar.a = o;
                    iceVar.c = i6;
                    iceVar.b = ord.v0(null, i6, false);
                    spannableStringBuilder.setSpan(iceVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
