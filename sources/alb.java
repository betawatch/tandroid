// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class alb extends y91 {
    @Override // y91
    public final void e(int i, Object obj, xfe xfeVar) {
        ms7.b0(i).a.b(new q79(i, obj, xfeVar, (byte) 21));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y91
    public final void f(int i, Object obj, long j, x91 x91Var) {
        t4d t4dVar;
        Integer num = (Integer) obj;
        byte b = 2;
        if (num.intValue() == 1) {
            x4d x4dVar = new x4d();
            x4dVar.hash = (int) j;
            t4dVar = x4dVar;
        } else if (num.intValue() == 2) {
            w4d w4dVar = new w4d();
            w4dVar.hash = (int) j;
            t4dVar = w4dVar;
        } else if (num.intValue() == 3) {
            y4d y4dVar = new y4d();
            y4dVar.hash = (int) j;
            t4dVar = y4dVar;
        } else {
            t4d t4dVar2 = new t4d();
            t4dVar2.hash = (int) j;
            t4dVar = t4dVar2;
        }
        ConnectionsManager.getInstance(i).sendRequest(t4dVar, new so7(x91Var, b));
    }

    @Override // y91
    public final void g(int i, Object obj, Object obj2) {
        ms7.b0(i).a.b(new q79(i, obj2, obj, (byte) 22));
    }
}
