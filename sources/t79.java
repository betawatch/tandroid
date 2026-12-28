// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t79 implements uv7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final aa5 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public t79(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, aa5 aa5Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = aa5Var;
        yv7.f(i).a(this, yv7.a2);
        og4.I(i);
        if (!og4.M(document, null, true, true).exists()) {
            og4.I(i).a0(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (this.e || this.f) {
            return;
        }
        og4.I(this.a);
        if (og4.M(this.b, null, true, true).exists()) {
            this.f = true;
            yv7.f(this.a).n(this, yv7.a2);
            og4.I(this.a);
            Utilities.e.b(new fw8(this, og4.M(this.b, null, true, true), (byte) 25));
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.a2) {
            a();
        }
    }
}
