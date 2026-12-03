package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class a {
    public String a;
    public n65 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        n65 n65Var = this.b;
        this.b = null;
        try {
            this.d.h0(n65Var, false, new j65(this, (byte) 0));
        } finally {
            n65Var.close();
        }
    }
}
