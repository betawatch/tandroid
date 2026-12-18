// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ kxa(ee[] eeVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = eeVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        ee[] eeVarArr = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ee eeVar = eeVarArr[0];
                if (eeVar != null) {
                    eeVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: owa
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
                    eeVarArr[0].show();
                    break;
                }
                break;
            default:
                ee eeVar2 = eeVarArr[0];
                if (eeVar2 != null) {
                    final byte b3 = 1;
                    eeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: owa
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
                    eeVarArr[0].show();
                    break;
                }
                break;
        }
    }
}
