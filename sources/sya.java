// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ sya(df[] dfVarArr, int i, int i2, byte b) {
        this.a = b;
        this.b = dfVarArr;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        final int i2 = this.c;
        df[] dfVarArr = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    final byte b3 = 1;
                    dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: wxa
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
                    dfVarArr[0].show();
                    break;
                }
                break;
            default:
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: wxa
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
                    dfVarArr[0].show();
                    break;
                }
                break;
        }
    }
}
