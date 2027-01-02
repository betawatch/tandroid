package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public z55 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        z55 z55Var = this.b;
        this.b = null;
        try {
            this.d.k0(z55Var, false, new v55(this, (byte) 0));
        } finally {
            z55Var.close();
        }
    }
}
