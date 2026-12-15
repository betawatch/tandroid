// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ehc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mhc b;

    public /* synthetic */ ehc(mhc mhcVar, byte b) {
        this.a = b;
        this.b = mhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        mhc mhcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = mhcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        mhcVar.G0(true);
                        return;
                    }
                    mhcVar.c0[2].L(49);
                    mhcVar.c0[2].P(false, 0.0f);
                    mhcVar.a.d();
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = mhcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                mhcVar.n.requestFocus();
                bm.H3(mhcVar.n);
                return;
            case 2:
                tl6 tl6Var = mhcVar.s;
                if (tl6Var == null || tl6Var.getVisibility() != 0) {
                    return;
                }
                mhcVar.s.f[0].requestFocus();
                return;
            case 3:
                if (mhcVar.d0 != null) {
                    mhcVar.G0(false);
                    return;
                }
                return;
            case 4:
                mhcVar.q0();
                return;
            case 5:
                bm.g3(new ehc(mhcVar, (byte) 7), 150L);
                return;
            case 6:
                mhcVar.J0();
                return;
            case 7:
                zm2[] zm2VarArr = mhcVar.s.f;
                int length = zm2VarArr.length;
                while (i < length) {
                    zm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            zm2[] zm2VarArr2 = mhcVar.s.f;
            if (i >= zm2VarArr2.length) {
                return;
            }
            zm2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
