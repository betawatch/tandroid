// default package

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sv2 extends ContentObserver {
    public final ud a;
    public final /* synthetic */ uv2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv2(uv2 uv2Var) {
        super(null);
        this.b = uv2Var;
        this.a = new ud((byte) 25);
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
