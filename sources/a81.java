// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class a81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t81 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ i81 d;

    public /* synthetic */ a81(t81 t81Var, p pVar, i81 i81Var, byte b) {
        this.a = b;
        this.b = t81Var;
        this.c = pVar;
        this.d = i81Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new a81(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.o0(this.c, this.d);
                break;
        }
    }
}
