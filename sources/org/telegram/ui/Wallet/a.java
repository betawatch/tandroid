package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public re5 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        re5 re5Var = this.b;
        this.b = null;
        try {
            this.d.k0(re5Var, false, new ne5(this, (byte) 0));
        } finally {
            re5Var.close();
        }
    }
}
