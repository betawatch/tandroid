// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class no0 extends gg0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public no0(Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.d.setTypeface(pl.o());
    }

    @Override // gg0
    public final boolean b() {
        return !(this instanceof oo0);
    }

    @Override // gg0
    public void d() {
        this.c.setLayoutParams(j0f.d(40, 40.0f, (ag6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = ag6.a0;
        this.d.setLayoutParams(j0f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = ag6.a0;
        this.e.setLayoutParams(j0f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(j0f.d(22, 22.0f, (ag6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
