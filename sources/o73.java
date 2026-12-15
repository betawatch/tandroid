// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class o73 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o73(hpb hpbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = hpbVar;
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
                hpb hpbVar = (hpb) this.b;
                if (!hpbVar.b || (cursor = hpbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                hpbVar.a = hpbVar.c.requery();
                return;
            case 1:
                bm.f3(new kl4(this, (byte) 14));
                return;
            default:
                ild ildVar = (ild) this.b;
                synchronized (ildVar.d) {
                    ildVar.e = null;
                }
                ((ild) this.b).b();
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
