// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class og1 extends oh5 {
    public final v86 r;

    public og1(Context context, trb trbVar) {
        super(context, trbVar);
        v86 v86Var = new v86(context, trbVar);
        this.r = v86Var;
        v86Var.setTextSize(1, 14.0f);
        vsb.X(v86Var, xrb.z6, trbVar);
        vsb.G(v86Var, xrb.L6, trbVar);
        v86Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        addView(v86Var, rwe.d(-2, -2.0f, (xd6.a0 ? 3 : 5) | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
