package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public v75 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        v75 v75Var = this.b;
        this.b = null;
        try {
            this.d.k0(v75Var, false, new r75(this, (byte) 0));
        } finally {
            v75Var.close();
        }
    }
}
