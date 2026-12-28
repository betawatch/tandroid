// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ mu3(d8f d8fVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = d8fVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(arrayList);
                break;
            default:
                if (d8fVar != null) {
                    d8fVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
