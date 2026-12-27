// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class hx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ma7 b;
    public final /* synthetic */ l97 c;

    public /* synthetic */ hx2(ma7 ma7Var, l97 l97Var, byte b) {
        this.a = b;
        this.b = ma7Var;
        this.c = l97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l97 l97Var = this.c;
        ma7 ma7Var = this.b;
        switch (b) {
            case 0:
                if (!ma7Var.i()) {
                    if (ma7Var.x) {
                        if (!ma7.j(l97Var)) {
                            if (ma7Var.h(l97Var)) {
                                ma7Var.x = false;
                            }
                        }
                    }
                    ma7Var.e.getClass();
                    break;
                }
                break;
            case 1:
                ma7Var.g.S(l97Var, TLObject.FLAG_31, 1, gc7.X(new sb7((byte) 12)));
                break;
            case 2:
                ma7Var.g.S(l97Var, TLObject.FLAG_31, 9, gc7.X(new sb7((byte) 17)));
                break;
            case 3:
                ma7Var.g.S(l97Var, TLObject.FLAG_31, 7, gc7.X(new sb7((byte) 14)));
                break;
            case 4:
                ma7Var.g.S(l97Var, TLObject.FLAG_31, 12, gc7.X(new sb7((byte) 16)));
                break;
            case 5:
                ma7Var.g.S(l97Var, TLObject.FLAG_31, 11, gc7.X(new sb7((byte) 13)));
                break;
            case 6:
                ma7Var.g.S(l97Var, TLObject.FLAG_31, 3, gc7.X(new sb7((byte) 18)));
                break;
            case 7:
                ma7Var.g.S(l97Var, TLObject.FLAG_31, 1, gc7.X(new sb7((byte) 12)));
                break;
            case 8:
                ma7Var.g.Q(l97Var, TLObject.FLAG_31);
                break;
            default:
                ma7Var.g.Q(l97Var, TLObject.FLAG_31);
                break;
        }
    }
}
