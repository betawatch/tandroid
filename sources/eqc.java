// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;

    public /* synthetic */ eqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = mqcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        mqcVar.N0(true);
                        return;
                    }
                    mqcVar.f0[2].L(49);
                    mqcVar.f0[2].P(false, 0.0f);
                    mqcVar.a.d();
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = mqcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                mqcVar.n.requestFocus();
                cm.H3(mqcVar.n);
                return;
            case 2:
                dr6 dr6Var = mqcVar.s;
                if (dr6Var == null || dr6Var.getVisibility() != 0) {
                    return;
                }
                mqcVar.s.f[0].requestFocus();
                return;
            case 3:
                if (mqcVar.g0 != null) {
                    mqcVar.N0(false);
                    return;
                }
                return;
            case 4:
                mqcVar.w0();
                return;
            case 5:
                cm.g3(new eqc(mqcVar, (byte) 7), 150L);
                return;
            case 6:
                mqcVar.Q0();
                return;
            case 7:
                co2[] co2VarArr = mqcVar.s.f;
                int length = co2VarArr.length;
                while (i < length) {
                    co2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            co2[] co2VarArr2 = mqcVar.s.f;
            if (i >= co2VarArr2.length) {
                return;
            }
            co2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
