// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ ak9(jk9 jk9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = jk9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        jk9 jk9Var = this.b;
        switch (b) {
            case 0:
                v28.f(jk9Var.b).d(new ak9(jk9Var, tLObject, (byte) 1));
                break;
            default:
                jk9Var.b(tLObject);
                break;
        }
    }
}
