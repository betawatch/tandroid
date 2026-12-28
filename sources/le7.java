// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class le7 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;

    public /* synthetic */ le7(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new re7(gj7Var, (v4d) obj2, objArr == true ? 1 : 0));
                break;
            case 1:
                u4d u4dVar = (u4d) obj;
                if (u4dVar instanceof v4d) {
                    gj7Var.l5((v4d) u4dVar);
                    break;
                }
                break;
            case 2:
                ezc ezcVar = (ezc) obj;
                if (ezcVar != null) {
                    gj7Var.f4(ezcVar, false);
                }
                nm.h3(new sd7(gj7Var, (byte) 29));
                break;
            case 3:
                ezc ezcVar2 = (ezc) obj;
                if (ezcVar2 != null) {
                    gj7Var.f4(ezcVar2, false);
                }
                nm.h3(new yg7(gj7Var, (byte) 1));
                break;
            case 4:
                u4d u4dVar2 = (u4d) obj;
                if (u4dVar2 instanceof v4d) {
                    gj7Var.l5((v4d) u4dVar2);
                    break;
                }
                break;
            case 5:
                jbd jbdVar = (jbd) obj;
                if (jbdVar != null) {
                    gj7Var.u5 = jbdVar;
                }
                ArrayList arrayList = gj7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((d8f) obj3).a(Boolean.valueOf(gj7Var.u5 instanceof kbd));
                }
                gj7Var.t5 = null;
                break;
            default:
                ezc ezcVar3 = (ezc) obj;
                if (ezcVar3 != null) {
                    gj7Var.f4(ezcVar3, false);
                    break;
                }
                break;
        }
    }
}
