package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public s55 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        s55 s55Var = this.b;
        this.b = null;
        try {
            this.d.h0(s55Var, false, new o55(this, (byte) 0));
        } finally {
            s55Var.close();
        }
    }
}
