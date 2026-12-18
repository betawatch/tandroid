package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public pd5 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        pd5 pd5Var = this.b;
        this.b = null;
        try {
            this.d.h0(pd5Var, false, new ld5(this, (byte) 0));
        } finally {
            pd5Var.close();
        }
    }
}
