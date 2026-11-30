// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rib extends oh5 {
    public final in r;

    public rib(Context context, trb trbVar) {
        super(context, trbVar);
        in inVar = new in(context, true, true, true);
        this.r = inVar;
        inVar.b(0.45f, 240L, v43.h);
        inVar.setGravity(xd6.a0 ? 3 : 5);
        inVar.setTextSize(hl.M(15.0f));
        inVar.setTypeface(hl.o());
        vsb.U(inVar, xrb.L6, trbVar);
        addView(inVar, rwe.d(-2, 24.0f, (xd6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        vsb.h(xrb.h5, trbVar, this);
    }
}
