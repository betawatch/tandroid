// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c79 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ t69(c79 c79Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = c79Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        c79 c79Var = this.b;
        switch (b) {
            case 0:
                lq7.f(c79Var.b).d(new t69(c79Var, tLObject, (byte) 1));
                break;
            default:
                c79Var.b(tLObject);
                break;
        }
    }
}
