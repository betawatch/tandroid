// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ lpa(de[] deVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = deVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        de[] deVarArr = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: qoa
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
                    deVarArr[0].show();
                    break;
                }
                break;
            default:
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    final byte b3 = 1;
                    deVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: qoa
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
                    deVarArr[0].show();
                    break;
                }
                break;
        }
    }
}
