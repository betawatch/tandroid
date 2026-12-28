// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q63 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q63(knb knbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = knbVar;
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
                knb knbVar = (knb) this.b;
                if (!knbVar.b || (cursor = knbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                knbVar.a = knbVar.c.requery();
                return;
            case 1:
                nm.h3(new zk4(this, (byte) 21));
                return;
            default:
                b8g b8gVar = (b8g) this.b;
                synchronized (b8gVar.d) {
                    b8gVar.e = null;
                }
                ((b8g) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
