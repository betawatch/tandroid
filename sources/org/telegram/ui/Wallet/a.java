package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public ye5 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        ye5 ye5Var = this.b;
        this.b = null;
        try {
            this.d.k0(ye5Var, false, new ue5(this, (byte) 0));
        } finally {
            ye5Var.close();
        }
    }
}
