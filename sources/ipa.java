// default package

import android.util.Log;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ipa extends ulb implements cv4 {
    public boolean a;
    public /* synthetic */ gp4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ npa d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ipa(npa npaVar, wy2 wy2Var) {
        super(3, wy2Var);
        this.d = npaVar;
    }

    @Override // cv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        ipa ipaVar = new ipa(this.d, (wy2) obj3);
        ipaVar.b = (gp4) obj;
        ipaVar.c = (Throwable) obj2;
        return ipaVar.invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            k4f.b(obj);
            gp4 gp4Var = this.b;
            Throwable th = this.c;
            ffa a = this.d.b.a(null);
            bfa bfaVar = new bfa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = gp4Var.c(bfaVar, this);
            sz2 sz2Var = sz2.a;
            if (c == sz2Var) {
                return sz2Var;
            }
        } else {
            if (!z) {
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k4f.b(obj);
        }
        return gfc.a;
    }
}
