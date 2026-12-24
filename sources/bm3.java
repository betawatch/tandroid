// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bm3 {
    public final cm3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public bm3(cm3 cm3Var) {
        this.a = cm3Var;
    }

    public final void a(int i, fi7 fi7Var, TLRPC.Chat chat) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int i1 = (fi7Var == null || chat == null) ? 0 : fi7Var.i1();
        if (this.b != i1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = i1;
            TextPaint textPaint = l8c.C0[0];
            if (chat != null) {
                ArrayList m = pq7.v1(i).m4.m(chat.id);
                if (m == null || m.isEmpty()) {
                    if (pq7.v1(i).m4.f(chat.id)) {
                        this.g = xo6.M0(hh2.p0(chat) ? 2131747756 : 2131747703, null);
                        return;
                    }
                    pq7.v1(i).m4.o(0, chat.id, true);
                    this.g = xo6.M0(2131748415, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(m);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new jo((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (fi7Var == null || hh2.p0(chat)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = fi7.i2(i, fi7Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic g = pq7.v1(i).m4.g(chat.id, j);
                    if (g != null) {
                        CharSequence j2 = px4.j(g, textPaint, null);
                        spannableStringBuilder.append(j2);
                        i3 = g.unread_count > 0 ? j2.length() : 0;
                        this.c = j2.length();
                        if (fi7Var.a4()) {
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
                        spannableStringBuilder.setSpan(new am3(cn.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (hh2.p0(chat)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = km3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        af0 af0Var = new af0(i, this.a);
                        af0Var.h = false;
                        af0Var.c(n);
                        this.f.put(Long.valueOf(n), af0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(km3.k(hwc.w0, n));
                        valueOf.insert(0, (CharSequence) "  ");
                        valueOf.setSpan(af0Var, 0, i2, 33);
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
                            spannableStringBuilder.append(px4.j((TLRPC.ForumTopic) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = cn.o();
                    int i6 = l8c.R8;
                    etc etcVar = new etc();
                    etcVar.a = o;
                    etcVar.c = i6;
                    etcVar.b = l8c.v0(null, i6, false);
                    spannableStringBuilder.setSpan(etcVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
