// default package

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uu2 extends ContentObserver {
    public final ud a;
    public final /* synthetic */ wu2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu2(wu2 wu2Var) {
        super(null);
        this.b = wu2Var;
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
