// default package

import android.net.Uri;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class hk implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk b;

    public /* synthetic */ hk(jk jkVar, byte b) {
        this.a = b;
        this.b = jkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jk jkVar = this.b;
        switch (b) {
            case 0:
                jkVar.a.unregisterReceiver(jkVar.d);
                break;
            case 1:
                jkVar.a();
                break;
            default:
                Uri uri = jk.g;
                jkVar.b();
                break;
        }
    }
}
