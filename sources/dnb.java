// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dnb extends yk5 {
    public final io r;

    public dnb(Context context, ewb ewbVar) {
        super(context, ewbVar);
        io ioVar = new io(context, true, true, true);
        this.r = ioVar;
        ioVar.b(0.45f, 240L, r63.h);
        ioVar.setGravity(jh6.a0 ? 3 : 5);
        ioVar.setTextSize(am.M(15.0f));
        ioVar.setTypeface(am.o());
        hxb.U(ioVar, jwb.L6, ewbVar);
        addView(ioVar, b1f.d(-2, 24.0f, (jh6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        hxb.h(jwb.h5, ewbVar, this);
    }
}
