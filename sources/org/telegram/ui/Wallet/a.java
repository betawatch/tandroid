package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class a {
    public String a;
    public m65 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        m65 m65Var = this.b;
        this.b = null;
        try {
            this.d.h0(m65Var, false, new i65(this, (byte) 0));
        } finally {
            m65Var.close();
        }
    }
}
