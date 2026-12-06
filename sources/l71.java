// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d81 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ t71 d;

    public /* synthetic */ l71(d81 d81Var, p pVar, t71 t71Var, byte b) {
        this.a = b;
        this.b = d81Var;
        this.c = pVar;
        this.d = t71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new l71(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.g0(this.c, this.d);
                break;
        }
    }
}
