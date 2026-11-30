// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a71 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ q61 d;

    public /* synthetic */ i61(a71 a71Var, p pVar, q61 q61Var, byte b) {
        this.a = b;
        this.b = a71Var;
        this.c = pVar;
        this.d = q61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.c(new i61(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.f0(this.c, this.d);
                break;
        }
    }
}
