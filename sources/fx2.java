// default package

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fx2 extends ContentObserver {
    public final sd a;
    public final /* synthetic */ hx2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx2(hx2 hx2Var) {
        super(null);
        this.b = hx2Var;
        this.a = new sd((byte) 25);
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        synchronized (this.b.f) {
            if (this.b.d) {
                return;
            }
            Utilities.e.a(this.a);
            Utilities.e.c(this.a, 500L);
        }
    }
}
