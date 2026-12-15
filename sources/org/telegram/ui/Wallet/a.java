package org.telegram.ui.Wallet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class a {
    public String a;
    public w85 b;
    public byte[] c;
    public final /* synthetic */ c d;

    public a(c cVar) {
        this.d = cVar;
    }

    public final void a() {
        w85 w85Var = this.b;
        this.b = null;
        try {
            this.d.h0(w85Var, false, new s85(this, (byte) 0));
        } finally {
            w85Var.close();
        }
    }
}
