// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class se1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cvb b;

    public /* synthetic */ se1(cvb cvbVar, byte b) {
        this.a = b;
        this.b = cvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cvb cvbVar = this.b;
        switch (b) {
            case 0:
                cvbVar.n();
                break;
            case 1:
                cvbVar.N0 = false;
                cvbVar.O0 = TLObject.FLAG_31;
                cvbVar.invalidate();
                cvbVar.V0.setVisibility(0);
                cvbVar.W0.setVisibility(0);
                break;
            default:
                lvb lvbVar = cvbVar.V1;
                bvb bvbVar = lvbVar.b1;
                if (bvbVar != null) {
                    bvbVar.S = false;
                    bvbVar.b();
                    bvb bvbVar2 = lvbVar.b1;
                    bvbVar2.m(0L);
                    owd owdVar = bvbVar2.J;
                    if (owdVar != null) {
                        owdVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
