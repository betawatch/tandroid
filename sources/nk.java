// default package

import android.net.Uri;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class nk implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk b;

    public /* synthetic */ nk(pk pkVar, byte b) {
        this.a = b;
        this.b = pkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk pkVar = this.b;
        switch (b) {
            case 0:
                pkVar.a.unregisterReceiver(pkVar.d);
                break;
            case 1:
                pkVar.a();
                break;
            default:
                Uri uri = pk.g;
                pkVar.b();
                break;
        }
    }
}
