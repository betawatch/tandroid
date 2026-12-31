// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class mbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qbb b;

    public /* synthetic */ mbb(qbb qbbVar, byte b) {
        this.a = b;
        this.b = qbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qbb qbbVar = this.b;
        switch (b) {
            case 0:
                pce pceVar = new pce();
                pceVar.message = qbbVar.S1.d.getText().toString();
                qbbVar.c2 = ConnectionsManager.getInstance(qbbVar.a).sendRequest(pceVar, new oka(qbbVar, (byte) 11));
                break;
            case 1:
                qbbVar.Y0();
                break;
            default:
                zv3 zv3Var = qbbVar.S1;
                if (qbbVar.isShowing()) {
                    zv3Var.d.requestFocus();
                    pm.J3(zv3Var.d);
                    break;
                }
                break;
        }
    }
}
