// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;

    public /* synthetic */ nhc(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = vhcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        vhcVar.G0(true);
                        return;
                    }
                    vhcVar.c0[2].L(49);
                    vhcVar.c0[2].P(false, 0.0f);
                    vhcVar.a.d();
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = vhcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                vhcVar.n.requestFocus();
                bm.H3(vhcVar.n);
                return;
            case 2:
                wl6 wl6Var = vhcVar.s;
                if (wl6Var == null || wl6Var.getVisibility() != 0) {
                    return;
                }
                vhcVar.s.f[0].requestFocus();
                return;
            case 3:
                if (vhcVar.d0 != null) {
                    vhcVar.G0(false);
                    return;
                }
                return;
            case 4:
                vhcVar.q0();
                return;
            case 5:
                bm.g3(new nhc(vhcVar, (byte) 7), 150L);
                return;
            case 6:
                vhcVar.J0();
                return;
            case 7:
                zm2[] zm2VarArr = vhcVar.s.f;
                int length = zm2VarArr.length;
                while (i < length) {
                    zm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            zm2[] zm2VarArr2 = vhcVar.s.f;
            if (i >= zm2VarArr2.length) {
                return;
            }
            zm2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
