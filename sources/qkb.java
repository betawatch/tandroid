// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qkb extends gj5 {
    public final un r;

    public qkb(Context context, stb stbVar) {
        super(context, stbVar);
        un unVar = new un(context, true, true, true);
        this.r = unVar;
        unVar.b(0.45f, 240L, j63.h);
        unVar.setGravity(pf6.a0 ? 3 : 5);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTypeface(ol.o());
        vub.U(unVar, xtb.L6, stbVar);
        addView(unVar, tye.d(-2, 24.0f, (pf6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        vub.h(xtb.h5, stbVar, this);
    }
}
