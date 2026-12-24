// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i81 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ y71 d;

    public /* synthetic */ q71(i81 i81Var, p pVar, y71 y71Var, byte b) {
        this.a = b;
        this.b = i81Var;
        this.c = pVar;
        this.d = y71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new q71(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.g0(this.c, this.d);
                break;
        }
    }
}
