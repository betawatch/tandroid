// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                this.b.e0(this.c, this.d);
                break;
        }
    }
}
