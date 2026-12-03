// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ola implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ ola(qd[] qdVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = qdVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        qd[] qdVarArr = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: pla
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
                    qdVarArr[0].show();
                    break;
                }
                break;
            default:
                qd qdVar2 = qdVarArr[0];
                if (qdVar2 != null) {
                    final byte b3 = 1;
                    qdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: pla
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
                    qdVarArr[0].show();
                    break;
                }
                break;
        }
    }
}
