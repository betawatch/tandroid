// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da1 b;
    public final /* synthetic */ o c;
    public final /* synthetic */ s91 d;

    public /* synthetic */ k91(da1 da1Var, o oVar, s91 s91Var, byte b) {
        this.a = b;
        this.b = da1Var;
        this.c = oVar;
        this.d = s91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new k91(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.n0(this.c, this.d);
                break;
        }
    }
}
