package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public v45 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        v45 v45Var = this.b;
        this.b = null;
        try {
            this.d.e0(v45Var, false, new r45(this, (byte) 0));
        } finally {
            v45Var.close();
        }
    }
}
