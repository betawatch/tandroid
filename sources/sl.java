// default package

import android.net.Uri;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class sl implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul b;

    public /* synthetic */ sl(ul ulVar, byte b) {
        this.a = b;
        this.b = ulVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ul ulVar = this.b;
        switch (b) {
            case 0:
                ulVar.a.unregisterReceiver(ulVar.d);
                break;
            case 1:
                ulVar.a();
                break;
            default:
                Uri uri = ul.g;
                ulVar.b();
                break;
        }
    }
}
