// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x91 b;
    public final /* synthetic */ o c;
    public final /* synthetic */ m91 d;

    public /* synthetic */ e91(x91 x91Var, o oVar, m91 m91Var, byte b) {
        this.a = b;
        this.b = x91Var;
        this.c = oVar;
        this.d = m91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new e91(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.o0(this.c, this.d);
                break;
        }
    }
}
