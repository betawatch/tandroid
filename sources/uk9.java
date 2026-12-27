// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ uk9(dl9 dl9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = dl9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        dl9 dl9Var = this.b;
        switch (b) {
            case 0:
                e38.f(dl9Var.b).d(new uk9(dl9Var, tLObject, (byte) 1));
                break;
            default:
                dl9Var.b(tLObject);
                break;
        }
    }
}
