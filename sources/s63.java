// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class s63 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s63(pmb pmbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = pmbVar;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                pmb pmbVar = (pmb) this.b;
                if (!pmbVar.b || (cursor = pmbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                pmbVar.a = pmbVar.c.requery();
                return;
            case 1:
                pl.e3(new qk4(this, (byte) 14));
                return;
            default:
                oid oidVar = (oid) this.b;
                synchronized (oidVar.d) {
                    oidVar.e = null;
                }
                ((oid) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
