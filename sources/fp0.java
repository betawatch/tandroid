// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tub b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ d8f e;

    public /* synthetic */ fp0(tub tubVar, int i, ArrayList arrayList, d8f d8fVar, byte b) {
        this.a = b;
        this.b = tubVar;
        this.c = i;
        this.d = arrayList;
        this.e = d8fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d8f d8fVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        tub tubVar = this.b;
        switch (b) {
            case 0:
                if (tubVar == null) {
                    mp0.o(i, arrayList);
                }
                d8fVar.a(arrayList);
                break;
            default:
                if (tubVar == null) {
                    mp0.o(i, arrayList);
                }
                d8fVar.a(arrayList);
                break;
        }
    }
}
