// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho3 implements zm3 {
    public final /* synthetic */ so3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ qg2 d;

    public /* synthetic */ ho3(so3 so3Var, int i, String str, qg2 qg2Var) {
        this.a = so3Var;
        this.b = i;
        this.c = str;
        this.d = qg2Var;
    }

    @Override // zm3
    public final void a(boolean z) {
        String str;
        bn3 bn3Var;
        bn3 bn3Var2;
        so3 so3Var = this.a;
        int i = this.b;
        String str2 = this.c;
        qg2 qg2Var = this.d;
        if (so3Var.i || i != so3Var.s) {
            return;
        }
        if (!z) {
            so3Var.d("speech model download failed");
            return;
        }
        if (so3Var.o != null) {
            if (!DictationAsr.O() && (str = so3Var.p) != null && (bn3Var = so3Var.o.h) != null && ((bn3Var2 = (bn3) so3Var.q.get(str)) == null || bn3Var.c >= bn3Var2.c)) {
                so3Var.q.put(so3Var.p, bn3Var);
            }
            so3Var.o.p = true;
        }
        bn3 bn3Var3 = !DictationAsr.O() ? (bn3) so3Var.q.get(str2) : null;
        so3Var.p = str2;
        cn3 cn3Var = new cn3(so3Var.l, qg2Var, bn3Var3, new xg(so3Var, i, qg2Var, (byte) 4));
        so3Var.o = cn3Var;
        cn3Var.s = DictationAsr.z(so3Var.b, so3Var.c, null);
        if (bn3Var3 != null) {
            StringBuilder p = qm8.p("Dictation: tinyasr: restored ", str2, " (");
            p.append(bn3Var3.a.length());
            p.append(" chars) from ");
            p.append(bn3Var3.c / 32);
            p.append(" ms");
            xc4.b(p.toString());
        }
        cn3 cn3Var2 = so3Var.o;
        int i2 = bn3Var3 != null ? bn3Var3.c : 0;
        cn3Var2.getClass();
        new Thread(new wz2((Object) cn3Var2, i2, (byte) 2), "DictationAsr").start();
        if (so3Var.h) {
            so3Var.e();
        }
    }
}
