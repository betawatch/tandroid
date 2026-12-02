// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa5 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed5 b;

    public /* synthetic */ aa5(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ed5 ed5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    zg7.s1(ed5Var.j1.a).X3(updates, false);
                } else {
                    ed5Var.getClass();
                }
                ol.d3(new r95(ed5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    zg7.s1(ed5Var.j1.a).X3(updates, false);
                    break;
                }
                break;
        }
    }
}
