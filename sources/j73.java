// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class j73 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j73(trb trbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = trbVar;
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
                trb trbVar = (trb) this.b;
                if (!trbVar.b || (cursor = trbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                trbVar.a = trbVar.c.requery();
                return;
            case 1:
                bm.g3(new mn4(this, (byte) 14));
                return;
            default:
                uod uodVar = (uod) this.b;
                synchronized (uodVar.d) {
                    uodVar.e = null;
                }
                ((uod) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j73(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
