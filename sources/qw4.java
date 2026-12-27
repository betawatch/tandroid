// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qw4 implements gy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qw4(dy2 dy2Var, ey2 ey2Var) {
        this.a = (byte) 3;
        this.b = ey2Var;
    }

    @Override // gy2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                rw4 rw4Var = (rw4) obj;
                if (rw4Var == null) {
                    rw4Var = new rw4(-3);
                }
                ((sa7) this.b).C(rw4Var);
                return;
            case 1:
                rw4 rw4Var2 = (rw4) obj;
                synchronized (sw4.c) {
                    x4b x4bVar = sw4.d;
                    ArrayList arrayList = (ArrayList) x4bVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    x4bVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((gy2) arrayList.get(i)).accept(rw4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((uk0) ((tg0) this.b).b).b((yk0) obj, arrayList2);
                return;
            default:
                ((ey2) this.b).e((yk0) obj);
                return;
        }
    }

    public /* synthetic */ qw4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
