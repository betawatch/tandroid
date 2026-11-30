// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gg4 extends oh5 {
    public final si r;

    public gg4(Context context, trb trbVar) {
        super(context);
        si siVar = new si(context, true, true, true, (byte) 1);
        this.r = siVar;
        siVar.setGravity(xd6.a0 ? 3 : 5);
        vsb.U(siVar, xrb.L6, trbVar);
        siVar.setTextSize(hl.O(15.0f));
        addView(siVar, rwe.d(-1, 18.0f, (xd6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        c3f.b(siVar, 0.04f, 1.2f);
    }
}
