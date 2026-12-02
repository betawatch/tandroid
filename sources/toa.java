// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class toa extends blb implements iu4 {
    public boolean a;
    public /* synthetic */ mo4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ yoa d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public toa(yoa yoaVar, dy2 dy2Var) {
        super(3, dy2Var);
        this.d = yoaVar;
    }

    @Override // iu4
    public final Object a(Object obj, Object obj2, Object obj3) {
        toa toaVar = new toa(this.d, (dy2) obj3);
        toaVar.b = (mo4) obj;
        toaVar.c = (Throwable) obj2;
        return toaVar.invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            m3f.b(obj);
            mo4 mo4Var = this.b;
            Throwable th = this.c;
            qea a = this.d.b.a(null);
            mea meaVar = new mea(a, null, null);
            StringBuilder sb = new StringBuilder("Init session datastore failed with exception message: ");
            sb.append(th.getMessage());
            sb.append(". Emit fallback session ");
            et2.w(sb, a.a, "FirebaseSessions");
            this.b = null;
            this.a = true;
            Object c = mo4Var.c(meaVar, this);
            zy2 zy2Var = zy2.a;
            if (c == zy2Var) {
                return zy2Var;
            }
        } else {
            if (!z) {
                rmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m3f.b(obj);
        }
        return lec.a;
    }
}
