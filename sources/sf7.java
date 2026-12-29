// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class sf7 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;

    public /* synthetic */ sf7(mk7 mk7Var, byte b) {
        this.a = b;
        this.b = mk7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new yf7(mk7Var, (p7d) obj2, objArr == true ? 1 : 0));
                break;
            case 1:
                o7d o7dVar = (o7d) obj;
                if (o7dVar instanceof p7d) {
                    mk7Var.j5((p7d) o7dVar);
                    break;
                }
                break;
            case 2:
                y1d y1dVar = (y1d) obj;
                if (y1dVar != null) {
                    mk7Var.d4(y1dVar, false);
                }
                nm.h3(new ze7(mk7Var, (byte) 29));
                break;
            case 3:
                y1d y1dVar2 = (y1d) obj;
                if (y1dVar2 != null) {
                    mk7Var.d4(y1dVar2, false);
                }
                nm.h3(new ei7(mk7Var, (byte) 1));
                break;
            case 4:
                o7d o7dVar2 = (o7d) obj;
                if (o7dVar2 instanceof p7d) {
                    mk7Var.j5((p7d) o7dVar2);
                    break;
                }
                break;
            case 5:
                ded dedVar = (ded) obj;
                if (dedVar != null) {
                    mk7Var.u5 = dedVar;
                }
                ArrayList arrayList = mk7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((ubf) obj3).a(Boolean.valueOf(mk7Var.u5 instanceof eed));
                }
                mk7Var.t5 = null;
                break;
            default:
                y1d y1dVar3 = (y1d) obj;
                if (y1dVar3 != null) {
                    mk7Var.d4(y1dVar3, false);
                    break;
                }
                break;
        }
    }
}
