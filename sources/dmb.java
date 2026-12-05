// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dmb extends pj5 {
    public final vn r;

    public dmb(Context context, hvb hvbVar) {
        super(context, hvbVar);
        vn vnVar = new vn(context, true, true, true);
        this.r = vnVar;
        vnVar.b(0.45f, 240L, j63.h);
        vnVar.setGravity(ag6.a0 ? 3 : 5);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTypeface(pl.o());
        jwb.U(vnVar, lvb.L6, hvbVar);
        addView(vnVar, j0f.d(-2, 24.0f, (ag6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        jwb.h(lvb.h5, hvbVar, this);
    }
}
