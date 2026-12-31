// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fef implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nef b;

    public /* synthetic */ fef(nef nefVar, byte b) {
        this.a = b;
        this.b = nefVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        nef nefVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = nefVar.n;
                if (editTextBoldCursor == null || editTextBoldCursor.getVisibility() != 0) {
                    return;
                }
                nefVar.n.requestFocus();
                pm.J3(nefVar.n);
                return;
            case 1:
                cj6 cj6Var = nefVar.s;
                if (cj6Var == null || cj6Var.getVisibility() != 0) {
                    return;
                }
                nefVar.s.f[0].requestFocus();
                return;
            case 2:
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = nefVar.n;
                if (editTextBoldCursor2 != null) {
                    if (editTextBoldCursor2.length() == 0) {
                        nefVar.N0(true);
                        return;
                    }
                    nefVar.f0[2].L(49);
                    nefVar.f0[2].P(false, 0.0f);
                    nefVar.a.d();
                    return;
                }
                return;
            case 4:
                if (nefVar.g0 != null) {
                    nefVar.N0(false);
                    return;
                }
                return;
            case 5:
                nefVar.w0();
                return;
            case 6:
                pm.i3(new fef(nefVar, (byte) 8), 150L);
                return;
            case 7:
                nefVar.Q0();
                return;
            default:
                vk2[] vk2VarArr = nefVar.s.f;
                int length = vk2VarArr.length;
                while (i < length) {
                    vk2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            vk2[] vk2VarArr2 = nefVar.s.f;
            if (i >= vk2VarArr2.length) {
                return;
            }
            vk2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
