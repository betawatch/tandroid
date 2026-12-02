// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
