// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gh3 {
    public final hh3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public gh3(hh3 hh3Var) {
        this.a = hh3Var;
    }

    public final void a(int i, z77 z77Var, iqb iqbVar) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int j1 = (z77Var == null || iqbVar == null) ? 0 : z77Var.j1();
        if (this.b != j1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = j1;
            TextPaint textPaint = ave.C0[0];
            if (iqbVar != null) {
                ArrayList m = gg7.w1(i).m4.m(iqbVar.id);
                if (m == null || m.isEmpty()) {
                    if (gg7.w1(i).m4.f(iqbVar.id)) {
                        this.g = rf6.M0(gd2.p0(iqbVar) ? 2131747726 : 2131747673, null);
                        return;
                    }
                    gg7.w1(i).m4.o(0, iqbVar.id, true);
                    this.g = rf6.M0(2131748415, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(m);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new vn((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (z77Var == null || gd2.p0(iqbVar)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = z77.j2(i, z77Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    fyb g = gg7.w1(i).m4.g(iqbVar.id, j);
                    if (g != null) {
                        CharSequence j2 = xq4.j(g, textPaint, null);
                        spannableStringBuilder.append(j2);
                        i3 = g.unread_count > 0 ? j2.length() : 0;
                        this.c = j2.length();
                        if (z77Var.c4()) {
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
                        spannableStringBuilder.setSpan(new fh3(pm.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (gd2.p0(iqbVar)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = nth.n(((fyb) arrayList3.get(i4)).from_id);
                        ae0 ae0Var = new ae0(i, this.a);
                        ae0Var.h = false;
                        ae0Var.c(n);
                        this.f.put(Long.valueOf(n), ae0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(nth.k(zhf.w0, n));
                        valueOf.insert(0, (CharSequence) "  ");
                        valueOf.setSpan(ae0Var, 0, i2, 33);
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
                        if (((fyb) arrayList4.get(i5)).id == j) {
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
                            spannableStringBuilder.append(xq4.j((fyb) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = pm.o();
                    int i6 = ave.R8;
                    xef xefVar = new xef();
                    xefVar.a = o;
                    xefVar.c = i6;
                    xefVar.b = ave.v0(null, i6, false);
                    spannableStringBuilder.setSpan(xefVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
