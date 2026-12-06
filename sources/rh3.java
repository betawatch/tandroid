// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rh3 {
    public final sh3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public rh3(sh3 sh3Var) {
        this.a = sh3Var;
    }

    public final void a(int i, k97 k97Var, TLRPC.Chat chat) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int f1 = (k97Var == null || chat == null) ? 0 : k97Var.f1();
        if (this.b != f1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = f1;
            TextPaint textPaint = svb.E0[0];
            if (chat != null) {
                ArrayList l = qh7.s1(i).j4.l(chat.id);
                if (l == null || l.isEmpty()) {
                    if (qh7.s1(i).j4.e(chat.id)) {
                        this.g = fg6.M0(se2.p0(chat) ? 2131747869 : 2131747816, null);
                        return;
                    }
                    qh7.s1(i).j4.n(0, chat.id, true);
                    this.g = fg6.M0(2131748523, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(l);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new an((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (k97Var == null || se2.p0(chat)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = k97.c2(i, k97Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic f = qh7.s1(i).j4.f(chat.id, j);
                    if (f != null) {
                        CharSequence k = vr4.k(f, textPaint, null);
                        spannableStringBuilder.append(k);
                        i3 = f.unread_count > 0 ? k.length() : 0;
                        this.c = k.length();
                        if (k97Var.P3()) {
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
                        spannableStringBuilder.setSpan(new qh3(ul.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (se2.p0(chat)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = ai3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        jd0 jd0Var = new jd0(i, this.a);
                        jd0Var.h = false;
                        jd0Var.c(n);
                        this.f.put(Long.valueOf(n), jd0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ai3.k(uic.t0, n));
                        valueOf.insert(0, (CharSequence) "  ");
                        valueOf.setSpan(jd0Var, 0, i2, 33);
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
                            spannableStringBuilder.append(vr4.k((TLRPC.ForumTopic) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = ul.o();
                    int i6 = svb.X8;
                    vfc vfcVar = new vfc();
                    vfcVar.a = o;
                    vfcVar.c = i6;
                    vfcVar.b = svb.x0(null, i6, false);
                    spannableStringBuilder.setSpan(vfcVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
