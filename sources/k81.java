// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c91 b;
    public final /* synthetic */ o c;
    public final /* synthetic */ s81 d;

    public /* synthetic */ k81(c91 c91Var, o oVar, s81 s81Var, byte b) {
        this.a = b;
        this.b = c91Var;
        this.c = oVar;
        this.d = s81Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new k81(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.n0(this.c, this.d);
                break;
        }
    }
}
