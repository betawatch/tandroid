// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
