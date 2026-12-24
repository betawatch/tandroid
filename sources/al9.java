// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class al9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ al9(jl9 jl9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = jl9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        jl9 jl9Var = this.b;
        switch (b) {
            case 0:
                j38.f(jl9Var.b).d(new al9(jl9Var, tLObject, (byte) 1));
                break;
            default:
                jl9Var.b(tLObject);
                break;
        }
    }
}
