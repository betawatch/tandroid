package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public oa5 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        oa5 oa5Var = this.b;
        this.b = null;
        try {
            this.d.k0(oa5Var, false, new ka5(this, (byte) 0));
        } finally {
            oa5Var.close();
        }
    }
}
