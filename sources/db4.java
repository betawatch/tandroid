// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class db4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf b;

    public /* synthetic */ db4(bf bfVar, byte b) {
        this.a = b;
        this.b = bfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bf bfVar = this.b;
        switch (b) {
            case 0:
                ((lb4) bfVar.c).a(bfVar.b, -4, (ArrayList) bfVar.d);
                break;
            case 1:
                ((lb4) bfVar.c).a(bfVar.b, -3, (ArrayList) bfVar.d);
                break;
            default:
                ((lb4) bfVar.c).a(bfVar.b, -4, (ArrayList) bfVar.d);
                break;
        }
    }
}
