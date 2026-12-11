package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public g85 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        g85 g85Var = this.b;
        this.b = null;
        try {
            this.d.h0(g85Var, false, new c85(this, (byte) 0));
        } finally {
            g85Var.close();
        }
    }
}
