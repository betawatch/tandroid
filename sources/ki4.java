// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg b;

    public /* synthetic */ ki4(wg wgVar, byte b) {
        this.a = b;
        this.b = wgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wg wgVar = this.b;
        switch (b) {
            case 0:
                ((si4) wgVar.c).a(wgVar.b, -4, (ArrayList) wgVar.d);
                break;
            case 1:
                ((si4) wgVar.c).a(wgVar.b, -3, (ArrayList) wgVar.d);
                break;
            default:
                ((si4) wgVar.c).a(wgVar.b, -4, (ArrayList) wgVar.d);
                break;
        }
    }
}
