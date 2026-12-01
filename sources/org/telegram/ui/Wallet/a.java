package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public r55 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        r55 r55Var = this.b;
        this.b = null;
        try {
            this.d.h0(r55Var, false, new n55(this, (byte) 0));
        } finally {
            r55Var.close();
        }
    }
}
