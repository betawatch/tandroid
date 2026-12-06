// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g69 implements ut7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final j75 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public g69(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, j75 j75Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = j75Var;
        yt7.f(i).a(this, yt7.a2);
        df4.H(i);
        if (!df4.L(document, null, true, true).exists()) {
            df4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (this.e || this.f) {
            return;
        }
        df4.H(this.a);
        if (df4.L(this.b, null, true, true).exists()) {
            this.f = true;
            yt7.f(this.a).n(this, yt7.a2);
            df4.H(this.a);
            Utilities.e.b(new zy8(this, df4.L(this.b, null, true, true), (byte) 7));
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.a2) {
            a();
        }
    }
}
