// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sg3 {
    public final tg3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public sg3(tg3 tg3Var) {
        this.a = tg3Var;
    }

    public final void a(int i, z77 z77Var, TLRPC.Chat chat) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int e1 = (z77Var == null || chat == null) ? 0 : z77Var.e1();
        if (this.b != e1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = e1;
            TextPaint textPaint = etb.E0[0];
            if (chat != null) {
                ArrayList l = fg7.s1(i).h4.l(chat.id);
                if (l == null || l.isEmpty()) {
                    if (fg7.s1(i).h4.e(chat.id)) {
                        this.g = ue6.M0(ae2.p0(chat) ? 2131747908 : 2131747855, null);
                        return;
                    }
                    fg7.s1(i).h4.n(0, chat.id, true);
                    this.g = ue6.M0(2131748522, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(l);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new mm((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (z77Var == null || ae2.p0(chat)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = z77.b2(i, z77Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic f = fg7.s1(i).h4.f(chat.id, j);
                    if (f != null) {
                        CharSequence k = qq4.k(f, textPaint, null);
                        spannableStringBuilder.append(k);
                        i3 = f.unread_count > 0 ? k.length() : 0;
                        this.c = k.length();
                        if (z77Var.O3()) {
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
                        spannableStringBuilder.setSpan(new rg3(gl.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (ae2.p0(chat)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = bh3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        qc0 qc0Var = new qc0(i, this.a);
                        qc0Var.h = false;
                        qc0Var.c(n);
                        this.f.put(Long.valueOf(n), qc0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(bh3.k(dgc.t0, n));
                        valueOf.insert(0, (CharSequence) "  ");
                        valueOf.setSpan(qc0Var, 0, i2, 33);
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
                            spannableStringBuilder.append(qq4.k((TLRPC.ForumTopic) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = gl.o();
                    int i6 = etb.X8;
                    edc edcVar = new edc();
                    edcVar.a = o;
                    edcVar.c = i6;
                    edcVar.b = etb.w0(null, i6, false);
                    spannableStringBuilder.setSpan(edcVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
