package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public u45 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        u45 u45Var = this.b;
        this.b = null;
        try {
            this.d.h0(u45Var, false, new q45(this, (byte) 0));
        } finally {
            u45Var.close();
        }
    }
}
