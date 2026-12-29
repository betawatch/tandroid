// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;
    public final /* synthetic */ int c;

    public /* synthetic */ ox5(s sVar, int i, byte b) {
        this.a = b;
        this.b = sVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yx5 yx5Var;
        byte b = this.a;
        int i = this.c;
        s sVar = this.b;
        switch (b) {
            case 0:
                if (i == sVar.K1 && (yx5Var = sVar.a) != null) {
                    ((rm1) yx5Var).b.Md.a(false, true);
                    break;
                }
                break;
            default:
                if (i == sVar.K1) {
                    sVar.v();
                    sVar.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
