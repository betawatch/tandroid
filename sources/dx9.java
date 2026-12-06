// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dx9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ fx9 a;

    public dx9(fx9 fx9Var) {
        this.a = fx9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        if4.b("[LivePlayer] connectionState = " + i);
        fx9 fx9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (fx9Var.G == z2) {
            return;
        }
        fx9Var.G = z2;
        ul.e3(new le6(fx9Var, (byte) 3));
    }
}
