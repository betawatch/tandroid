package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public j95 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        j95 j95Var = this.b;
        this.b = null;
        try {
            this.d.k0(j95Var, false, new f95(this, (byte) 0));
        } finally {
            j95Var.close();
        }
    }
}
