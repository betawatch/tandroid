// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bfc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfc b;

    public /* synthetic */ bfc(lfc lfcVar, byte b) {
        this.a = b;
        this.b = lfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = lfcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        lfcVar.K0(true);
                        return;
                    }
                    lfcVar.g0[2].L(49);
                    lfcVar.g0[2].P(false, 0.0f);
                    lfcVar.a.d();
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = lfcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                lfcVar.n.requestFocus();
                ul.G3(lfcVar.n);
                return;
            case 3:
                tj6 tj6Var = lfcVar.x;
                if (tj6Var == null || tj6Var.getVisibility() != 0) {
                    return;
                }
                lfcVar.x.f[0].requestFocus();
                return;
            case 4:
                if (lfcVar.h0 != null) {
                    lfcVar.K0(false);
                    return;
                }
                return;
            case 5:
                lfcVar.v0();
                return;
            case 6:
                ul.f3(new bfc(lfcVar, (byte) 7), 150L);
                return;
            default:
                jm2[] jm2VarArr = lfcVar.x.f;
                int length = jm2VarArr.length;
                while (i < length) {
                    jm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            jm2[] jm2VarArr2 = lfcVar.x.f;
            if (i >= jm2VarArr2.length) {
                return;
            }
            jm2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
