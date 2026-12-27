// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dae implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mae b;

    public /* synthetic */ dae(mae maeVar, byte b) {
        this.a = b;
        this.b = maeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        mae maeVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = maeVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        maeVar.N0(true);
                        return;
                    }
                    maeVar.f0[2].L(49);
                    maeVar.f0[2].P(false, 0.0f);
                    maeVar.a.d();
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = maeVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                maeVar.n.requestFocus();
                an.J3(maeVar.n);
                return;
            case 2:
                es6 es6Var = maeVar.s;
                if (es6Var == null || es6Var.getVisibility() != 0) {
                    return;
                }
                maeVar.s.f[0].requestFocus();
                return;
            case 3:
                if (maeVar.g0 != null) {
                    maeVar.N0(false);
                    return;
                }
                return;
            case 4:
                maeVar.x0();
                return;
            case 5:
                an.i3(new dae(maeVar, (byte) 7), 150L);
                return;
            case 6:
                maeVar.Q0();
                return;
            case 7:
                vo2[] vo2VarArr = maeVar.s.f;
                int length = vo2VarArr.length;
                while (i < length) {
                    vo2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            vo2[] vo2VarArr2 = maeVar.s.f;
            if (i >= vo2VarArr2.length) {
                return;
            }
            vo2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
