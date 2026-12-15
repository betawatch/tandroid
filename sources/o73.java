// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class o73 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o73(npb npbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = npbVar;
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
                npb npbVar = (npb) this.b;
                if (!npbVar.b || (cursor = npbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                npbVar.a = npbVar.c.requery();
                return;
            case 1:
                bm.f3(new ll4(this, (byte) 15));
                return;
            default:
                mld mldVar = (mld) this.b;
                synchronized (mldVar.d) {
                    mldVar.e = null;
                }
                ((mld) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o73(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
