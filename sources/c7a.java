// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class c7a implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ e7a a;

    public c7a(e7a e7aVar) {
        this.a = e7aVar;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        rk4.b("[LivePlayer] connectionState = " + i);
        e7a e7aVar = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (e7aVar.J == z2) {
            return;
        }
        e7aVar.J = z2;
        cn.g3(new an6(e7aVar, (byte) 3));
    }
}
