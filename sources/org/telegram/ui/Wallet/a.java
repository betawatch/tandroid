package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
