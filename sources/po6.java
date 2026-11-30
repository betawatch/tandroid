// default package

import android.net.Uri;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class po6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ po6(gfc gfcVar, Uri uri, byte b) {
        this.a = b;
        this.b = gfcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                String[] strArr = MediaController.W1;
                gfcVar.a(uri);
                break;
            default:
                String[] strArr2 = MediaController.W1;
                gfcVar.a(uri);
                break;
        }
    }
}
