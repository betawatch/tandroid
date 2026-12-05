// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class eaa extends t2a {
    public r3a f;
    public final /* synthetic */ raa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eaa(raa raaVar, Context context, w73 w73Var) {
        super(context, 13.0f, w73Var);
        this.h = raaVar;
    }

    @Override // t2a
    public final void a(String str) {
        r3a r3aVar = this.f;
        if (r3aVar != null) {
            pl.r(r3aVar);
        }
        this.f = new r3a(this, str, (byte) 8);
        boolean isEmpty = TextUtils.isEmpty(str);
        r3a r3aVar2 = this.f;
        if (isEmpty) {
            r3aVar2.run();
        } else {
            pl.f3(r3aVar2, 300L);
        }
        if (this.f != null) {
            raa raaVar = this.h;
            if (raaVar.R) {
                return;
            }
            raaVar.R = true;
            raaVar.x.E();
            raaVar.y.g1(0, -raaVar.r.getPaddingTop());
        }
    }
}
