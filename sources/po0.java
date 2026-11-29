// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class po0 extends ig0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public po0(Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.d.setTypeface(hm.o());
    }

    @Override // ig0
    public final boolean b() {
        return !(this instanceof qo0);
    }

    @Override // ig0
    public void d() {
        this.c.setLayoutParams(dve.d(40, 40.0f, (nd6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = nd6.a0;
        this.d.setLayoutParams(dve.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = nd6.a0;
        this.e.setLayoutParams(dve.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(dve.d(22, 22.0f, (nd6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
