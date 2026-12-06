// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ru2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m27 b;
    public final /* synthetic */ l17 c;

    public /* synthetic */ ru2(m27 m27Var, l17 l17Var, byte b) {
        this.a = b;
        this.b = m27Var;
        this.c = l17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l17 l17Var = this.c;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                if (!m27Var.i()) {
                    if (m27Var.x) {
                        if (!m27.j(l17Var)) {
                            if (m27Var.h(l17Var)) {
                                m27Var.x = false;
                            }
                        }
                    }
                    m27Var.e.getClass();
                    break;
                }
                break;
            case 1:
                m27Var.g.S(l17Var, TLObject.FLAG_31, 1, g47.X(new s37((byte) 7)));
                break;
            case 2:
                m27Var.g.S(l17Var, TLObject.FLAG_31, 9, g47.X(new s37((byte) 12)));
                break;
            case 3:
                m27Var.g.S(l17Var, TLObject.FLAG_31, 7, g47.X(new s37((byte) 9)));
                break;
            case 4:
                m27Var.g.S(l17Var, TLObject.FLAG_31, 12, g47.X(new s37((byte) 11)));
                break;
            case 5:
                m27Var.g.S(l17Var, TLObject.FLAG_31, 11, g47.X(new s37((byte) 8)));
                break;
            case 6:
                m27Var.g.S(l17Var, TLObject.FLAG_31, 3, g47.X(new s37((byte) 13)));
                break;
            case 7:
                m27Var.g.S(l17Var, TLObject.FLAG_31, 1, g47.X(new s37((byte) 7)));
                break;
            case 8:
                m27Var.g.Q(l17Var, TLObject.FLAG_31);
                break;
            default:
                m27Var.g.Q(l17Var, TLObject.FLAG_31);
                break;
        }
    }
}
