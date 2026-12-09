// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hnb extends zk5 {
    public final io r;

    public hnb(Context context, iwb iwbVar) {
        super(context, iwbVar);
        io ioVar = new io(context, true, true, true);
        this.r = ioVar;
        ioVar.b(0.45f, 240L, t63.h);
        ioVar.setGravity(kh6.a0 ? 3 : 5);
        ioVar.setTextSize(bm.M(15.0f));
        ioVar.setTypeface(bm.o());
        lxb.U(ioVar, nwb.L6, iwbVar);
        addView(ioVar, k1f.d(-2, 24.0f, (kh6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        lxb.h(nwb.h5, iwbVar, this);
    }
}
