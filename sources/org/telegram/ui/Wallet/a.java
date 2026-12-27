package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public qe5 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        qe5 qe5Var = this.b;
        this.b = null;
        try {
            this.d.k0(qe5Var, false, new me5(this, (byte) 0));
        } finally {
            qe5Var.close();
        }
    }
}
