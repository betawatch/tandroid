// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class v0a implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ x0a a;

    public v0a(x0a x0aVar) {
        this.a = x0aVar;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        zf4.b("[LivePlayer] connectionState = " + i);
        x0a x0aVar = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (x0aVar.G == z2) {
            return;
        }
        x0aVar.G = z2;
        bm.g3(new ch6(x0aVar, (byte) 3));
    }
}
