// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mh3 {
    public final nh3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public mh3(nh3 nh3Var) {
        this.a = nh3Var;
    }

    public final void a(int i, u87 u87Var, TLRPC.Chat chat) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int f1 = (u87Var == null || chat == null) ? 0 : u87Var.f1();
        if (this.b != f1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = f1;
            TextPaint textPaint = wtb.E0[0];
            if (chat != null) {
                ArrayList l = ah7.s1(i).j4.l(chat.id);
                if (l == null || l.isEmpty()) {
                    if (ah7.s1(i).j4.e(chat.id)) {
                        this.g = qf6.M0(oe2.p0(chat) ? 2131747908 : 2131747855, null);
                        return;
                    }
                    ah7.s1(i).j4.n(0, chat.id, true);
                    this.g = qf6.M0(2131748522, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(l);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new vm((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (u87Var == null || oe2.p0(chat)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = u87.c2(i, u87Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic f = ah7.s1(i).j4.f(chat.id, j);
                    if (f != null) {
                        CharSequence k = lr4.k(f, textPaint, null);
                        spannableStringBuilder.append(k);
                        i3 = f.unread_count > 0 ? k.length() : 0;
                        this.c = k.length();
                        if (u87Var.P3()) {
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
                        spannableStringBuilder.setSpan(new lh3(pl.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (oe2.p0(chat)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = vh3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        ed0 ed0Var = new ed0(i, this.a);
                        ed0Var.h = false;
                        ed0Var.c(n);
                        this.f.put(Long.valueOf(n), ed0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(vh3.k(ygc.t0, n));
                        valueOf.insert(0, (CharSequence) "  ");
                        valueOf.setSpan(ed0Var, 0, i2, 33);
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
                            spannableStringBuilder.append(lr4.k((TLRPC.ForumTopic) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = pl.o();
                    int i6 = wtb.X8;
                    zdc zdcVar = new zdc();
                    zdcVar.a = o;
                    zdcVar.c = i6;
                    zdcVar.b = wtb.w0(null, i6, false);
                    spannableStringBuilder.setSpan(zdcVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
