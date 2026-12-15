package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public y85 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        y85 y85Var = this.b;
        this.b = null;
        try {
            this.d.h0(y85Var, false, new u85(this, (byte) 0));
        } finally {
            y85Var.close();
        }
    }
}
