// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ga9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ ga9(pa9 pa9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = pa9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        pa9 pa9Var = this.b;
        switch (b) {
            case 0:
                yt7.f(pa9Var.b).d(new ga9(pa9Var, tLObject, (byte) 1));
                break;
            default:
                pa9Var.b(tLObject);
                break;
        }
    }
}
