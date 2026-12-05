package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public v65 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        v65 v65Var = this.b;
        this.b = null;
        try {
            this.d.h0(v65Var, false, new r65(this, (byte) 0));
        } finally {
            v65Var.close();
        }
    }
}
