// default package

import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class th implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ th(qhe qheVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = qheVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(hashMap);
                break;
            default:
                qheVar.a(hashMap);
                break;
        }
    }
}
