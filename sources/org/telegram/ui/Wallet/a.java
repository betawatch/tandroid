package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public h85 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        h85 h85Var = this.b;
        this.b = null;
        try {
            this.d.h0(h85Var, false, new d85(this, (byte) 0));
        } finally {
            h85Var.close();
        }
    }
}
