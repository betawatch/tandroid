// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tf9 implements m28 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final de5 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public tf9(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, de5 de5Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = de5Var;
        q28.f(i).a(this, q28.a2);
        gk4.I(i);
        if (!gk4.M(document, null, true, true).exists()) {
            gk4.I(i).a0(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (this.e || this.f) {
            return;
        }
        gk4.I(this.a);
        if (gk4.M(this.b, null, true, true).exists()) {
            this.f = true;
            q28.f(this.a).n(this, q28.a2);
            gk4.I(this.a);
            Utilities.e.b(new s39(this, gk4.M(this.b, null, true, true), (byte) 25));
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.a2) {
            a();
        }
    }
}
