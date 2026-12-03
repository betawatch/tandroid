package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a {
    public String a;
    public l65 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        l65 l65Var = this.b;
        this.b = null;
        try {
            this.d.h0(l65Var, false, new h65(this, (byte) 0));
        } finally {
            l65Var.close();
        }
    }
}
