// default package

import android.net.Uri;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class sk implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk b;

    public /* synthetic */ sk(uk ukVar, byte b) {
        this.a = b;
        this.b = ukVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uk ukVar = this.b;
        switch (b) {
            case 0:
                ukVar.a.unregisterReceiver(ukVar.d);
                break;
            case 1:
                ukVar.a();
                break;
            default:
                Uri uri = uk.g;
                ukVar.b();
                break;
        }
    }
}
