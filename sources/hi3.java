// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hi3 {
    public final ii3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public hi3(ii3 ii3Var) {
        this.a = ii3Var;
    }

    public final void a(int i, fc7 fc7Var, TLRPC.Chat chat) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int i1 = (fc7Var == null || chat == null) ? 0 : fc7Var.i1();
        if (this.b != i1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = i1;
            TextPaint textPaint = p0c.C0[0];
            if (chat != null) {
                ArrayList m = pk7.u1(i).j4.m(chat.id);
                if (m == null || m.isEmpty()) {
                    if (pk7.u1(i).j4.f(chat.id)) {
                        this.g = wi6.M0(bf2.p0(chat) ? 2131747787 : 2131747734, null);
                        return;
                    }
                    pk7.u1(i).j4.o(0, chat.id, true);
                    this.g = wi6.M0(2131748448, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(m);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new hn((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (fc7Var == null || bf2.p0(chat)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = fc7.f2(i, fc7Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic g = pk7.u1(i).j4.g(chat.id, j);
                    if (g != null) {
                        CharSequence j2 = ps4.j(g, textPaint, null);
                        spannableStringBuilder.append(j2);
                        i3 = g.unread_count > 0 ? j2.length() : 0;
                        this.c = j2.length();
                        if (fc7Var.Y3()) {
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
                        spannableStringBuilder.setSpan(new gi3(bm.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
                        long n = qi3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        pd0 pd0Var = new pd0(i, this.a);
                        pd0Var.h = false;
                        pd0Var.c(n);
                        this.f.put(Long.valueOf(n), pd0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(qi3.k(znc.t0, n));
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
                    int i6 = p0c.R8;
                    vkc vkcVar = new vkc();
                    vkcVar.a = o;
                    vkcVar.c = i6;
                    vkcVar.b = p0c.v0(null, i6, false);
                    spannableStringBuilder.setSpan(vkcVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
