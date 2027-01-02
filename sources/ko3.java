// default package

import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko3 implements zn3, le5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ko3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    @Override // le5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.c;
        boolean[] zArr = privacyControlActivity.J;
        int i = privacyControlActivity.Y;
        int i2 = this.a;
        boolean z3 = this.b;
        int i3 = 0;
        if (i2 == i) {
            privacyControlActivity.M = arrayList;
            zArr[privacyControlActivity.N] = z3 && z2;
            while (i3 < privacyControlActivity.M.size()) {
                privacyControlActivity.L.remove(privacyControlActivity.M.get(i3));
                i3++;
            }
        } else {
            boolean[] zArr2 = privacyControlActivity.I;
            byte b = privacyControlActivity.N;
            zArr2[b == 2 ? (char) 0 : (char) 1] = z;
            zArr[b] = z3 && z2;
            privacyControlActivity.L = arrayList;
            while (i3 < privacyControlActivity.L.size()) {
                privacyControlActivity.M.remove(privacyControlActivity.L.get(i3));
                i3++;
            }
        }
        privacyControlActivity.W0();
        privacyControlActivity.a.f();
    }

    @Override // zn3
    public final void e(int i, long j, float[] fArr) {
        String str;
        so3 so3Var = (so3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (so3Var.i || i2 != so3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.X()) {
            so3Var.d.g(DictationLid.d, fArr, i);
        }
        ao3 n = DictationLid.n(Math.min(0.6f, DictationLid.i(i)), fArr);
        qg2 qg2Var = null;
        boolean z2 = false;
        if (n != null && n.c) {
            boolean z3 = so3Var.u;
            String str2 = n.a;
            qg2 qg2Var2 = so3Var.m;
            qg2 y0 = z3 ? DictationAsr.y0(str2, qg2Var2) : DictationAsr.z0(str2, qg2Var2, false);
            if (y0 != null) {
                if (n.b >= 0.6f && (str = n.a) != null && !str.equals(rd7.g1().getString("tinylid_lang", null))) {
                    rd7.g1().edit().putString("tinylid_lang", str).apply();
                }
                so3Var.n(n.a);
            }
            qg2Var = y0;
        } else if (!z && n != null && ((!"other".equals(n.a) || n.b < 0.6f) && (qg2Var = DictationAsr.x0(DictationLid.d, fArr, so3Var.m, false, 0.4f)) != null)) {
            so3Var.n((String) qg2Var.c);
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? b50.k(new StringBuilder(" (recheck of "), so3Var.I, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(n);
        sb.append(" → ");
        sb.append(qg2Var != null ? qg2Var : "-");
        xc4.b(sb.toString());
        if (n != null && "other".equals(n.a) && n.b >= 0.6f) {
            z2 = true;
        }
        if (qg2Var != null && (so3Var.u ? !qg2Var.K(so3Var.m) : i >= 1000)) {
            so3Var.j(qg2Var);
            return;
        }
        if (so3Var.u || z2) {
            so3Var.e();
            return;
        }
        qg2 h = so3Var.h();
        if (h == null) {
            so3Var.e();
        } else {
            so3Var.n((String) h.c);
            so3Var.j(h);
        }
    }
}
