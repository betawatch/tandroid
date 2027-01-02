// default package

import android.app.Activity;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i08 extends ku1 {
    public final /* synthetic */ qjf je;
    public final /* synthetic */ q08 ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i08(q08 q08Var, qjf qjfVar) {
        super(null);
        this.ke = q08Var;
        this.je = qjfVar;
    }

    @Override // ku1, yy1
    public final long a() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ku1, me6
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        t8c t8cVar;
        t8c t8cVar2;
        if (fecVar instanceof pec) {
            t8cVar2 = new t8c();
            t8cVar2.geo = fecVar.geo;
        } else {
            if (!(fecVar instanceof gfc)) {
                return;
            }
            gfc gfcVar = (gfc) fecVar;
            long j2 = gfcVar.query_id;
            if (j2 == -1 || j2 == -2) {
                t8c t8cVar3 = new t8c();
                t8cVar3.geo = fecVar.geo;
                t8cVar3.address = gfcVar.geoAddress;
                Utilities.e.b(new qo7(fecVar, t8cVar3, (byte) 19));
                t8cVar = t8cVar3;
            } else {
                r8c r8cVar = new r8c();
                r8cVar.query_id = gfcVar.query_id;
                r8cVar.result_id = gfcVar.result_id;
                t8cVar = r8cVar;
            }
            t8cVar2 = t8cVar;
        }
        this.je.a(fecVar, t8cVar2);
    }

    @Override // ku1
    public final boolean g8() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e, qs5
    public final Activity getParentActivity() {
        return pm.X(this.ke.getContext());
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        return this.ke.m1;
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override // ku1, yy1
    public final w8d l() {
        return yhf.h(this.currentAccount).f();
    }
}
