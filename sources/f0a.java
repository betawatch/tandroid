// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f0a implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ g0a a;

    public f0a(g0a g0aVar) {
        this.a = g0aVar;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        ug4.b("[LivePlayer] connectionState = " + i);
        g0a g0aVar = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (g0aVar.J == z2) {
            return;
        }
        g0aVar.J = z2;
        nm.h3(new ug6(g0aVar, (byte) 3));
    }
}
