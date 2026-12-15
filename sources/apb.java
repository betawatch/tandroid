// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class apb extends yl5 {
    public final jo r;

    public apb(Context context, cyb cybVar) {
        super(context, cybVar);
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, f73.h);
        joVar.setGravity(ki6.a0 ? 3 : 5);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        izb.U(joVar, gyb.F6, cybVar);
        addView(joVar, l3f.d(-2, 24.0f, (ki6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        izb.h(gyb.b5, cybVar, this);
    }
}
