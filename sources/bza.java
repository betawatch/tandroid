// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ bza(ef[] efVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = efVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        ef[] efVarArr = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    final byte b3 = 1;
                    efVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: fya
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
                    efVarArr[0].show();
                    break;
                }
                break;
            default:
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: fya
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
                    efVarArr[0].show();
                    break;
                }
                break;
        }
    }
}
