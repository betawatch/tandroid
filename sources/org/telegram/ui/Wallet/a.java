package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public b95 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        b95 b95Var = this.b;
        this.b = null;
        try {
            this.d.h0(b95Var, false, new x85(this, (byte) 0));
        } finally {
            b95Var.close();
        }
    }
}
