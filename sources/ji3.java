// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ji3 {
    public final ki3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public ji3(ki3 ki3Var) {
        this.a = ki3Var;
    }

    public final void a(int i, bb7 bb7Var, TLRPC.Chat chat) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int f1 = (bb7Var == null || chat == null) ? 0 : bb7Var.f1();
        if (this.b != f1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = f1;
            TextPaint textPaint = eyb.C0[0];
            if (chat != null) {
                ArrayList l = mj7.s1(i).j4.l(chat.id);
                if (l == null || l.isEmpty()) {
                    if (mj7.s1(i).j4.e(chat.id)) {
                        this.g = ii6.M0(bf2.p0(chat) ? 2131747836 : 2131747783, null);
                        return;
                    }
                    mj7.s1(i).j4.n(0, chat.id, true);
                    this.g = ii6.M0(2131748497, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(l);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new hn((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (bb7Var == null || bf2.p0(chat)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = bb7.c2(i, bb7Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic f = mj7.s1(i).j4.f(chat.id, j);
                    if (f != null) {
                        CharSequence j2 = ps4.j(f, textPaint, null);
                        spannableStringBuilder.append(j2);
                        i3 = f.unread_count > 0 ? j2.length() : 0;
                        this.c = j2.length();
                        if (bb7Var.Q3()) {
                            this.d = false;
                            z2 = false;
                        } else {
                            z2 = f.unread_count > 0;
                            this.d = z2;
                        }
                    } else {
                        this.d = false;
                        z2 = false;
                        i3 = 0;
                    }
                    if (z2) {
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.setSpan(new ii3(bm.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (bf2.p0(chat)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = si3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        pd0 pd0Var = new pd0(i, this.a);
                        pd0Var.h = false;
                        pd0Var.c(n);
                        this.f.put(Long.valueOf(n), pd0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(si3.k(glc.t0, n));
                        valueOf.insert(0, (CharSequence) "  ");
                        valueOf.setSpan(pd0Var, 0, i2, 33);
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
                            spannableStringBuilder.append(ps4.j((TLRPC.ForumTopic) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = bm.o();
                    int i6 = eyb.R8;
                    fic ficVar = new fic();
                    ficVar.a = o;
                    ficVar.c = i6;
                    ficVar.b = eyb.v0(null, i6, false);
                    spannableStringBuilder.setSpan(ficVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
