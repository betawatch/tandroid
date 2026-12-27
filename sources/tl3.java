// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tl3 {
    public final ul3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public tl3(ul3 ul3Var) {
        this.a = ul3Var;
    }

    public final void a(int i, hh7 hh7Var, TLRPC.Chat chat) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int i1 = (hh7Var == null || chat == null) ? 0 : hh7Var.i1();
        if (this.b != i1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = i1;
            TextPaint textPaint = fqd.C0[0];
            if (chat != null) {
                ArrayList m = wp7.w1(i).m4.m(chat.id);
                if (m == null || m.isEmpty()) {
                    if (wp7.w1(i).m4.f(chat.id)) {
                        this.g = oo6.M0(xg2.p0(chat) ? 2131747759 : 2131747706, null);
                        return;
                    }
                    wp7.w1(i).m4.o(0, chat.id, true);
                    this.g = oo6.M0(2131748418, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(m);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new ho((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (hh7Var == null || xg2.p0(chat)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = hh7.i2(i, hh7Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic g = wp7.w1(i).m4.g(chat.id, j);
                    if (g != null) {
                        CharSequence j2 = ix4.j(g, textPaint, null);
                        spannableStringBuilder.append(j2);
                        i3 = g.unread_count > 0 ? j2.length() : 0;
                        this.c = j2.length();
                        if (hh7Var.a4()) {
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
                        spannableStringBuilder.setSpan(new sl3(an.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (xg2.p0(chat)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = cm3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        ye0 ye0Var = new ye0(i, this.a);
                        ye0Var.h = false;
                        ye0Var.c(n);
                        this.f.put(Long.valueOf(n), ye0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(cm3.k(aee.w0, n));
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
                            spannableStringBuilder.append(ix4.j((TLRPC.ForumTopic) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = an.o();
                    int i6 = fqd.R8;
                    wae waeVar = new wae();
                    waeVar.a = o;
                    waeVar.c = i6;
                    waeVar.b = fqd.v0(null, i6, false);
                    spannableStringBuilder.setSpan(waeVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
