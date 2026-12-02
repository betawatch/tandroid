// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class mu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v17 b;
    public final /* synthetic */ u07 c;

    public /* synthetic */ mu2(v17 v17Var, u07 u07Var, byte b) {
        this.a = b;
        this.b = v17Var;
        this.c = u07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u07 u07Var = this.c;
        v17 v17Var = this.b;
        switch (b) {
            case 0:
                if (!v17Var.i()) {
                    if (v17Var.x) {
                        if (!v17.j(u07Var)) {
                            if (v17Var.h(u07Var)) {
                                v17Var.x = false;
                            }
                        }
                    }
                    v17Var.e.getClass();
                    break;
                }
                break;
            case 1:
                v17Var.g.S(u07Var, TLObject.FLAG_31, 1, p37.X(new b37((byte) 7)));
                break;
            case 2:
                v17Var.g.S(u07Var, TLObject.FLAG_31, 9, p37.X(new b37((byte) 12)));
                break;
            case 3:
                v17Var.g.S(u07Var, TLObject.FLAG_31, 7, p37.X(new b37((byte) 9)));
                break;
            case 4:
                v17Var.g.S(u07Var, TLObject.FLAG_31, 12, p37.X(new b37((byte) 11)));
                break;
            case 5:
                v17Var.g.S(u07Var, TLObject.FLAG_31, 11, p37.X(new b37((byte) 8)));
                break;
            case 6:
                v17Var.g.S(u07Var, TLObject.FLAG_31, 3, p37.X(new b37((byte) 13)));
                break;
            case 7:
                v17Var.g.S(u07Var, TLObject.FLAG_31, 1, p37.X(new b37((byte) 7)));
                break;
            case 8:
                v17Var.g.Q(u07Var, TLObject.FLAG_31);
                break;
            default:
                v17Var.g.Q(u07Var, TLObject.FLAG_31);
                break;
        }
    }
}
