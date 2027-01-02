// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ocb extends bh5 {
    public final xo r;

    public ocb(Context context, ave aveVar) {
        super(context, aveVar);
        xo xoVar = new xo(context, true, true, true);
        this.r = xoVar;
        xoVar.b(0.45f, 240L, q33.h);
        xoVar.setGravity(md6.a0 ? 3 : 5);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTypeface(pm.o());
        fwe.U(xoVar, eve.F6, aveVar);
        addView(xoVar, f2i.d(-2, 24.0f, (md6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        fwe.h(eve.b5, aveVar, this);
    }
}
