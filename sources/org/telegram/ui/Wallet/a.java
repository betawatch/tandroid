package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
