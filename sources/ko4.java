// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ko4 implements dt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ko4(at2 at2Var, bt2 bt2Var) {
        this.a = (byte) 3;
        this.b = bt2Var;
    }

    @Override // dt2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                lo4 lo4Var = (lo4) obj;
                if (lo4Var == null) {
                    lo4Var = new lo4(-3);
                }
                ((xy6) this.b).P(lo4Var);
                return;
            case 1:
                lo4 lo4Var2 = (lo4) obj;
                synchronized (mo4.c) {
                    cka ckaVar = mo4.d;
                    ArrayList arrayList = (ArrayList) ckaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    ckaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((dt2) arrayList.get(i)).accept(lo4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((uj0) ((tf0) this.b).b).d((yj0) obj, arrayList2);
                return;
            default:
                ((bt2) this.b).b((yj0) obj);
                return;
        }
    }

    public /* synthetic */ ko4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
