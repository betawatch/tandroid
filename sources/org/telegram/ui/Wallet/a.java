package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public z85 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        z85 z85Var = this.b;
        this.b = null;
        try {
            this.d.h0(z85Var, false, new v85(this, (byte) 0));
        } finally {
            z85Var.close();
        }
    }
}
