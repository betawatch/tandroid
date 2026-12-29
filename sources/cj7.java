// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class cj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ y1d c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ cj7(mk7 mk7Var, y1d y1dVar, boolean z, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = y1dVar;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new cj7(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.d4(this.c, this.d);
                break;
        }
    }
}
