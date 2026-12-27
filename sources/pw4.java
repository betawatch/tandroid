// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pw4 implements fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pw4(cy2 cy2Var, dy2 dy2Var) {
        this.a = (byte) 3;
        this.b = dy2Var;
    }

    @Override // fy2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                qw4 qw4Var = (qw4) obj;
                if (qw4Var == null) {
                    qw4Var = new qw4(-3);
                }
                ((ea7) this.b).C(qw4Var);
                return;
            case 1:
                qw4 qw4Var2 = (qw4) obj;
                synchronized (rw4.c) {
                    y3b y3bVar = rw4.d;
                    ArrayList arrayList = (ArrayList) y3bVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    y3bVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((fy2) arrayList.get(i)).accept(qw4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((uk0) ((tg0) this.b).b).b((yk0) obj, arrayList2);
                return;
            default:
                ((dy2) this.b).e((yk0) obj);
                return;
        }
    }

    public /* synthetic */ pw4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
