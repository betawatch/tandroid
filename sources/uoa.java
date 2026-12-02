// default package

import android.util.Log;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class uoa extends blb implements gu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ yoa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uoa(yoa yoaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = yoaVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        yoa yoaVar = this.c;
        switch (b) {
            case 0:
                return new uoa(yoaVar, dy2Var, (byte) 0);
            default:
                return new uoa(yoaVar, dy2Var, (byte) 1);
        }
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((uoa) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, zy2] */
    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        lec lecVar = lec.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = zy2.a;
        yoa yoaVar = this.c;
        dy2 dy2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        m3f.b(obj);
                        return lecVar;
                    }
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m3f.b(obj);
                t07 t07Var = new t07(yoaVar.e.getData(), new toa(yoaVar, null), r2 == true ? 1 : 0, (byte) 29);
                f93 f93Var = new f93(yoaVar, (byte) 2);
                this.b = true;
                return t07Var.k(f93Var, this) == r4 ? r4 : lecVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        m3f.b(obj);
                        u83 u83Var = yoaVar.e;
                        woa woaVar = new woa(yoaVar, dy2Var, b2);
                        this.b = true;
                        if (u83Var.a(woaVar, this) == r4) {
                            lecVar = r4;
                        }
                    } else {
                        if (!z2) {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        m3f.b(obj);
                    }
                    return lecVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    mea meaVar = yoaVar.h;
                    if (meaVar == null) {
                        uu5.e("localSessionData");
                        throw null;
                    }
                    yoaVar.d.getClass();
                    yoaVar.h = mea.a(meaVar, null, wwb.a(), null, 5);
                    return lecVar;
                }
        }
    }
}
