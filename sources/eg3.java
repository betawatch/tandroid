// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eg3 {
    public final fg3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public eg3(fg3 fg3Var) {
        this.a = fg3Var;
    }

    public final void a(int i, n57 n57Var, jlb jlbVar) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int j1 = (n57Var == null || jlbVar == null) ? 0 : n57Var.j1();
        if (this.b != j1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = j1;
            TextPaint textPaint = eve.C0[0];
            if (jlbVar != null) {
                ArrayList m = rd7.w1(i).m4.m(jlbVar.id);
                if (m == null || m.isEmpty()) {
                    if (rd7.w1(i).m4.f(jlbVar.id)) {
                        this.g = md6.M0(lc2.p0(jlbVar) ? 2131747726 : 2131747673, null);
                        return;
                    }
                    rd7.w1(i).m4.o(0, jlbVar.id, true);
                    this.g = md6.M0(2131748415, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(m);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new vn((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (n57Var == null || lc2.p0(jlbVar)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = n57.j2(i, n57Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    xvb g = rd7.w1(i).m4.g(jlbVar.id, j);
                    if (g != null) {
                        CharSequence j2 = dp4.j(g, textPaint, null);
                        spannableStringBuilder.append(j2);
                        i3 = g.unread_count > 0 ? j2.length() : 0;
                        this.c = j2.length();
                        if (n57Var.c4()) {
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
                        spannableStringBuilder.setSpan(new dg3(pm.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (lc2.p0(jlbVar)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = pth.n(((xvb) arrayList3.get(i4)).from_id);
                        zd0 zd0Var = new zd0(i, this.a);
                        zd0Var.h = false;
                        zd0Var.c(n);
                        this.f.put(Long.valueOf(n), zd0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(pth.k(yhf.w0, n));
                        valueOf.insert(0, (CharSequence) "  ");
                        valueOf.setSpan(zd0Var, 0, i2, 33);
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
                        if (((xvb) arrayList4.get(i5)).id == j) {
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
                            spannableStringBuilder.append(dp4.j((xvb) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = pm.o();
                    int i6 = eve.R8;
                    wef wefVar = new wef();
                    wefVar.a = o;
                    wefVar.c = i6;
                    wefVar.b = eve.v0(null, i6, false);
                    spannableStringBuilder.setSpan(wefVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
