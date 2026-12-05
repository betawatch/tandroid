// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lh3 {
    public final mh3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public lh3(mh3 mh3Var) {
        this.a = mh3Var;
    }

    public final void a(int i, e97 e97Var, TLRPC.Chat chat) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int f1 = (e97Var == null || chat == null) ? 0 : e97Var.f1();
        if (this.b != f1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = f1;
            TextPaint textPaint = lvb.E0[0];
            if (chat != null) {
                ArrayList l = kh7.s1(i).j4.l(chat.id);
                if (l == null || l.isEmpty()) {
                    if (kh7.s1(i).j4.e(chat.id)) {
                        this.g = ag6.M0(ne2.p0(chat) ? 2131747868 : 2131747815, null);
                        return;
                    }
                    kh7.s1(i).j4.n(0, chat.id, true);
                    this.g = ag6.M0(2131748522, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(l);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new vm((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (e97Var == null || ne2.p0(chat)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = e97.c2(i, e97Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic f = kh7.s1(i).j4.f(chat.id, j);
                    if (f != null) {
                        CharSequence k = tr4.k(f, textPaint, null);
                        spannableStringBuilder.append(k);
                        i3 = f.unread_count > 0 ? k.length() : 0;
                        this.c = k.length();
                        if (e97Var.P3()) {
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
                        spannableStringBuilder.setSpan(new kh3(pl.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (ne2.p0(chat)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = uh3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        ed0 ed0Var = new ed0(i, this.a);
                        ed0Var.h = false;
                        ed0Var.c(n);
                        this.f.put(Long.valueOf(n), ed0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(uh3.k(nic.t0, n));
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
                            spannableStringBuilder.append(tr4.k((TLRPC.ForumTopic) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = pl.o();
                    int i6 = lvb.X8;
                    ofc ofcVar = new ofc();
                    ofcVar.a = o;
                    ofcVar.c = i6;
                    ofcVar.b = lvb.w0(null, i6, false);
                    spannableStringBuilder.setSpan(ofcVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
