// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pn4 extends mr5 {
    public final mk r;

    public pn4(Context context, bqd bqdVar) {
        super(context);
        mk mkVar = new mk(context, true, true, true, (byte) 1);
        this.r = mkVar;
        mkVar.setGravity(oo6.a0 ? 3 : 5);
        hrd.U(mkVar, fqd.F6, bqdVar);
        mkVar.setTextSize(an.O(15.0f));
        addView(mkVar, hyg.d(-1, 18.0f, (oo6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        y4h.b(mkVar, 0.04f, 1.2f);
    }
}
