// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui6 b;

    public /* synthetic */ ki6(ui6 ui6Var, byte b) {
        this.a = b;
        this.b = ui6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ui6 ui6Var = this.b;
        switch (b) {
            case 0:
                ri6 ri6Var = ui6Var.a;
                vi6 vi6Var = ui6Var.h0;
                ri6 ri6Var2 = ui6Var.b;
                if (ri6Var2 != null) {
                    if (vi6Var.d0) {
                        ri6Var.clearFocus();
                        ri6Var2.clearFocus();
                    } else if (ri6Var.length() != 0) {
                        ri6Var2.requestFocus();
                        if (!ui6Var.U) {
                            ri6Var2.setSelection(ri6Var2.length());
                        }
                        vi6Var.L1(ri6Var2);
                    } else {
                        ri6Var.requestFocus();
                        vi6Var.L1(ri6Var);
                    }
                }
                if (vi6Var.G == 0) {
                    ui6Var.s();
                    break;
                }
                break;
            case 1:
                ui6Var.postDelayed(new ki6(ui6Var, (byte) 2), 200L);
                break;
            case 2:
                ui6Var.h(null);
                break;
            case 3:
                ui6Var.t(true);
                break;
            default:
                ui6Var.h0.L1(ui6Var.b);
                break;
        }
    }
}
