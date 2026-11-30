// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class c53 extends ContentObserver {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c53(whb whbVar) {
        super(new Handler());
        this.b = whbVar;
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
                whb whbVar = (whb) this.b;
                if (!whbVar.b || (cursor = whbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                whbVar.a = whbVar.c.requery();
                return;
            default:
                fdd fddVar = (fdd) this.b;
                synchronized (fddVar.d) {
                    fddVar.e = null;
                }
                ((fdd) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c53(fdd fddVar) {
        super(null);
        this.b = fddVar;
    }
}
