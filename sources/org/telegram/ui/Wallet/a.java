package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public b75 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        b75 b75Var = this.b;
        this.b = null;
        try {
            this.d.h0(b75Var, false, new x65(this, (byte) 0));
        } finally {
            b75Var.close();
        }
    }
}
