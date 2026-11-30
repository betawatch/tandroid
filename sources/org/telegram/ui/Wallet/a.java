package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public z35 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        z35 z35Var = this.b;
        this.b = null;
        try {
            this.d.e0(z35Var, false, new v35(this, (byte) 0));
        } finally {
            z35Var.close();
        }
    }
}
