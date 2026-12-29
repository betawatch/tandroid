// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ru2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l57 b;
    public final /* synthetic */ j47 c;

    public /* synthetic */ ru2(l57 l57Var, j47 j47Var, byte b) {
        this.a = b;
        this.b = l57Var;
        this.c = j47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j47 j47Var = this.c;
        l57 l57Var = this.b;
        switch (b) {
            case 0:
                if (!l57Var.i()) {
                    if (l57Var.x) {
                        if (!l57.j(j47Var)) {
                            if (l57Var.h(j47Var)) {
                                l57Var.x = false;
                            }
                        }
                    }
                    l57Var.e.getClass();
                    break;
                }
                break;
            case 1:
                l57Var.g.S(j47Var, TLObject.FLAG_31, 1, f77.X(new r67((byte) 12)));
                break;
            case 2:
                l57Var.g.S(j47Var, TLObject.FLAG_31, 9, f77.X(new r67((byte) 17)));
                break;
            case 3:
                l57Var.g.S(j47Var, TLObject.FLAG_31, 7, f77.X(new r67((byte) 14)));
                break;
            case 4:
                l57Var.g.S(j47Var, TLObject.FLAG_31, 12, f77.X(new r67((byte) 16)));
                break;
            case 5:
                l57Var.g.S(j47Var, TLObject.FLAG_31, 11, f77.X(new r67((byte) 13)));
                break;
            case 6:
                l57Var.g.S(j47Var, TLObject.FLAG_31, 3, f77.X(new r67((byte) 18)));
                break;
            case 7:
                l57Var.g.S(j47Var, TLObject.FLAG_31, 1, f77.X(new r67((byte) 12)));
                break;
            case 8:
                l57Var.g.Q(j47Var, TLObject.FLAG_31);
                break;
            default:
                l57Var.g.Q(j47Var, TLObject.FLAG_31);
                break;
        }
    }
}
