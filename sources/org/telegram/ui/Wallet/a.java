package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
