// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k89 implements qv7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final o85 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public k89(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, o85 o85Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = o85Var;
        uv7.f(i).a(this, uv7.a2);
        xf4.H(i);
        if (!xf4.L(document, null, true, true).exists()) {
            xf4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (this.e || this.f) {
            return;
        }
        xf4.H(this.a);
        if (xf4.L(this.b, null, true, true).exists()) {
            this.f = true;
            uv7.f(this.a).n(this, uv7.a2);
            xf4.H(this.a);
            Utilities.e.b(new zz8((Object) this, (Object) xf4.L(this.b, null, true, true), (byte) 11));
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.a2) {
            a();
        }
    }
}
