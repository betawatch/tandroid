package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public ue5 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        ue5 ue5Var = this.b;
        this.b = null;
        try {
            this.d.k0(ue5Var, false, new qe5(this, (byte) 0));
        } finally {
            ue5Var.close();
        }
    }
}
