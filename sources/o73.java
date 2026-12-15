// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class o73 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o73(apb apbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = apbVar;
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
                apb apbVar = (apb) this.b;
                if (!apbVar.b || (cursor = apbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                apbVar.a = apbVar.c.requery();
                return;
            case 1:
                bm.f3(new il4(this, (byte) 14));
                return;
            default:
                zkd zkdVar = (zkd) this.b;
                synchronized (zkdVar.d) {
                    zkdVar.e = null;
                }
                ((zkd) this.b).b();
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
