// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rab extends u81 {
    @Override // u81
    public final void e(int i, Object obj, w7f w7fVar) {
        xl7.b0(i).a.b(new wz8(i, obj, w7fVar, (byte) 21));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u81
    public final void f(int i, Object obj, long j, t81 t81Var) {
        cyd cydVar;
        Integer num = (Integer) obj;
        byte b = 2;
        if (num.intValue() == 1) {
            gyd gydVar = new gyd();
            gydVar.hash = (int) j;
            cydVar = gydVar;
        } else if (num.intValue() == 2) {
            fyd fydVar = new fyd();
            fydVar.hash = (int) j;
            cydVar = fydVar;
        } else if (num.intValue() == 3) {
            hyd hydVar = new hyd();
            hydVar.hash = (int) j;
            cydVar = hydVar;
        } else {
            cyd cydVar2 = new cyd();
            cydVar2.hash = (int) j;
            cydVar = cydVar2;
        }
        ConnectionsManager.getInstance(i).sendRequest(cydVar, new di7(t81Var, b));
    }

    @Override // u81
    public final void g(int i, Object obj, Object obj2) {
        xl7.b0(i).a.b(new wz8(i, obj2, obj, (byte) 22));
    }
}
