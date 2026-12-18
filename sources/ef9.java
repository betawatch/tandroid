// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ef9 implements r18 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final cd5 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public ef9(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, cd5 cd5Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = cd5Var;
        v18.f(i).a(this, v18.a2);
        kj4.H(i);
        if (!kj4.L(document, null, true, true).exists()) {
            kj4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (this.e || this.f) {
            return;
        }
        kj4.H(this.a);
        if (kj4.L(this.b, null, true, true).exists()) {
            this.f = true;
            v18.f(this.a).n(this, v18.a2);
            kj4.H(this.a);
            Utilities.e.b(new k39(this, kj4.L(this.b, null, true, true), (byte) 24));
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.a2) {
            a();
        }
    }
}
