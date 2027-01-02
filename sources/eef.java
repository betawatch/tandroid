// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eef implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mef b;

    public /* synthetic */ eef(mef mefVar, byte b) {
        this.a = b;
        this.b = mefVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        mef mefVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = mefVar.n;
                if (editTextBoldCursor == null || editTextBoldCursor.getVisibility() != 0) {
                    return;
                }
                mefVar.n.requestFocus();
                pm.J3(mefVar.n);
                return;
            case 1:
                xg6 xg6Var = mefVar.s;
                if (xg6Var == null || xg6Var.getVisibility() != 0) {
                    return;
                }
                mefVar.s.f[0].requestFocus();
                return;
            case 2:
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = mefVar.n;
                if (editTextBoldCursor2 != null) {
                    if (editTextBoldCursor2.length() == 0) {
                        mefVar.N0(true);
                        return;
                    }
                    mefVar.f0[2].L(49);
                    mefVar.f0[2].P(false, 0.0f);
                    mefVar.a.d();
                    return;
                }
                return;
            case 4:
                if (mefVar.g0 != null) {
                    mefVar.N0(false);
                    return;
                }
                return;
            case 5:
                mefVar.x0();
                return;
            case 6:
                pm.i3(new eef(mefVar, (byte) 8), 150L);
                return;
            case 7:
                mefVar.Q0();
                return;
            default:
                zj2[] zj2VarArr = mefVar.s.f;
                int length = zj2VarArr.length;
                while (i < length) {
                    zj2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            zj2[] zj2VarArr2 = mefVar.s.f;
            if (i >= zj2VarArr2.length) {
                return;
            }
            zj2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
