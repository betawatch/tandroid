// default package

import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class s7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s7d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7d t7dVar = (t7d) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + t7dVar.a.getAction() + " finishing.");
                t7dVar.b.trySetResult(null);
                break;
            default:
                nca ncaVar = (nca) obj;
                ((uv9) ncaVar.d).f(new dxb(ncaVar, (byte) 27));
                break;
        }
    }
}
