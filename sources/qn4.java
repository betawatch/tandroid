// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qn4 extends or5 {
    public final mk r;

    public qn4(Context context, krd krdVar) {
        super(context);
        mk mkVar = new mk(context, true, true, true, (byte) 1);
        this.r = mkVar;
        mkVar.setGravity(qo6.a0 ? 3 : 5);
        qsd.U(mkVar, ord.F6, krdVar);
        mkVar.setTextSize(an.O(15.0f));
        addView(mkVar, tzg.d(-1, 18.0f, (qo6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        m6h.b(mkVar, 0.04f, 1.2f);
    }
}
