// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ sia(ie[] ieVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = ieVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        ie[] ieVarArr = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: uia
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
                    ieVarArr[0].show();
                    break;
                }
                break;
            default:
                ie ieVar2 = ieVarArr[0];
                if (ieVar2 != null) {
                    final byte b3 = 1;
                    ieVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: uia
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
                    ieVarArr[0].show();
                    break;
                }
                break;
        }
    }
}
