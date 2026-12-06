// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ina implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ ina(wd[] wdVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = wdVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        wd[] wdVarArr = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    wdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: mma
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            switch (b2) {
                                case 0:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    break;
                                default:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    break;
                            }
                        }
                    });
                    wdVarArr[0].show();
                    break;
                }
                break;
            default:
                wd wdVar2 = wdVarArr[0];
                if (wdVar2 != null) {
                    final byte b3 = 1;
                    wdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: mma
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            switch (b3) {
                                case 0:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    break;
                                default:
                                    ConnectionsManager.getInstance(i2).cancelRequest(i, true);
                                    break;
                            }
                        }
                    });
                    wdVarArr[0].show();
                    break;
                }
                break;
        }
    }
}
