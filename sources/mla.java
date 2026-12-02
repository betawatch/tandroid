// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ mla(pd[] pdVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = pdVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        pd[] pdVarArr = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                pd pdVar = pdVarArr[0];
                if (pdVar != null) {
                    pdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ola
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
                    pdVarArr[0].show();
                    break;
                }
                break;
            default:
                pd pdVar2 = pdVarArr[0];
                if (pdVar2 != null) {
                    final byte b3 = 1;
                    pdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ola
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
                    pdVarArr[0].show();
                    break;
                }
                break;
        }
    }
}
