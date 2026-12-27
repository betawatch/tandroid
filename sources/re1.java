// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class re1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dub b;

    public /* synthetic */ re1(dub dubVar, byte b) {
        this.a = b;
        this.b = dubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dub dubVar = this.b;
        switch (b) {
            case 0:
                dubVar.n();
                break;
            case 1:
                dubVar.N0 = false;
                dubVar.O0 = TLObject.FLAG_31;
                dubVar.invalidate();
                dubVar.V0.setVisibility(0);
                dubVar.W0.setVisibility(0);
                break;
            default:
                nub nubVar = dubVar.V1;
                cub cubVar = nubVar.b1;
                if (cubVar != null) {
                    cubVar.S = false;
                    cubVar.b();
                    cub cubVar2 = nubVar.b1;
                    cubVar2.m(0L);
                    bvd bvdVar = cubVar2.J;
                    if (bvdVar != null) {
                        bvdVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
