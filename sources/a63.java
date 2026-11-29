// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class a63 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a63(gib gibVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = gibVar;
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
                gib gibVar = (gib) this.b;
                if (!gibVar.b || (cursor = gibVar.c) == null || cursor.isClosed()) {
                    return;
                }
                gibVar.a = gibVar.c.requery();
                return;
            case 1:
                hm.c3(new qi4(this, (byte) 14));
                return;
            default:
                rdd rddVar = (rdd) this.b;
                synchronized (rddVar.d) {
                    rddVar.e = null;
                }
                ((rdd) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
