// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tg9 implements a38 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final ee5 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public tg9(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, ee5 ee5Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = ee5Var;
        e38.f(i).a(this, e38.a2);
        hk4.I(i);
        if (!hk4.M(document, null, true, true).exists()) {
            hk4.I(i).a0(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (this.e || this.f) {
            return;
        }
        hk4.I(this.a);
        if (hk4.M(this.b, null, true, true).exists()) {
            this.f = true;
            e38.f(this.a).n(this, e38.a2);
            hk4.I(this.a);
            Utilities.e.b(new g49(this, hk4.M(this.b, null, true, true), (byte) 28));
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.a2) {
            a();
        }
    }
}
