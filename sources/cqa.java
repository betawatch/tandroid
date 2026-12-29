// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ cqa(ze[] zeVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = zeVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        ze[] zeVarArr = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    final byte b3 = 1;
                    zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: hpa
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
                    zeVarArr[0].show();
                    break;
                }
                break;
            default:
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    zeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: hpa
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
                    zeVarArr[0].show();
                    break;
                }
                break;
        }
    }
}
