// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class md9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vd9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ md9(vd9 vd9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = vd9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        vd9 vd9Var = this.b;
        switch (b) {
            case 0:
                ex7.f(vd9Var.b).d(new md9(vd9Var, tLObject, (byte) 1));
                break;
            default:
                vd9Var.b(tLObject);
                break;
        }
    }
}
