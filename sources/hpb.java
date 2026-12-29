// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hpb extends bm5 {
    public final vo r;

    public hpb(Context context, ule uleVar) {
        super(context, uleVar);
        vo voVar = new vo(context, true, true, true);
        this.r = voVar;
        voVar.b(0.45f, 240L, i63.h);
        voVar.setGravity(fj6.a0 ? 3 : 5);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTypeface(nm.o());
        ane.U(voVar, yle.F6, uleVar);
        addView(voVar, euh.d(-2, 24.0f, (fj6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        ane.h(yle.b5, uleVar, this);
    }
}
