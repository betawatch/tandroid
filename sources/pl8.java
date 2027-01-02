// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl8 implements te, vjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql8 b;

    public /* synthetic */ pl8(ql8 ql8Var, byte b) {
        this.a = b;
        this.b = ql8Var;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((zef) obj).d == 1) {
            ase aseVar = (ase) view;
            boolean z = !aseVar.e.h;
            ql8 ql8Var = this.b;
            ql8Var.n = z;
            aseVar.setChecked(z);
            ql8Var.d.j3.O(true);
            ql8Var.e0(true);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        ql8 ql8Var = this.b;
        switch (b) {
            case 0:
                ql8Var.j0();
                break;
            default:
                ql8Var.finishFragment();
                break;
        }
    }
}
