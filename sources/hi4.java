// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hi4 extends pj5 {
    public final aj r;

    public hi4(Context context, hvb hvbVar) {
        super(context);
        aj ajVar = new aj(context, true, true, true, (byte) 1);
        this.r = ajVar;
        ajVar.setGravity(ag6.a0 ? 3 : 5);
        jwb.U(ajVar, lvb.L6, hvbVar);
        ajVar.setTextSize(pl.O(15.0f));
        addView(ajVar, j0f.d(-1, 18.0f, (ag6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        x6f.b(ajVar, 0.04f, 1.2f);
    }
}
