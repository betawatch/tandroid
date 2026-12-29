package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public pa5 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        pa5 pa5Var = this.b;
        this.b = null;
        try {
            this.d.k0(pa5Var, false, new la5(this, (byte) 0));
        } finally {
            pa5Var.close();
        }
    }
}
