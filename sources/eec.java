// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eec extends a4a {
    public final /* synthetic */ pec f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eec(pec pecVar, Context context, iwb iwbVar) {
        super(context, 14.0f, iwbVar);
        this.f = pecVar;
    }

    @Override // a4a
    public final void a(String str) {
        mdb mdbVar = this.f.w;
        ldb ldbVar = mdbVar.T;
        int i = mdbVar.c;
        if (mdbVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(mdbVar.O, true);
            mdbVar.O = 0;
        }
        if (mdbVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(mdbVar.P, true);
            mdbVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            mdbVar.S = null;
            mdbVar.G.clear();
            mdbVar.J.clear();
            mdbVar.F.clear();
            mdbVar.e.b(false);
            mdbVar.f();
        } else {
            mdbVar.S = str.toLowerCase();
        }
        bm.r(ldbVar);
        bm.g3(ldbVar, 300L);
    }
}
