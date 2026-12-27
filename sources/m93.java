// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class m93 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m93(izb izbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = izbVar;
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
                izb izbVar = (izb) this.b;
                if (!izbVar.b || (cursor = izbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                izbVar.a = izbVar.c.requery();
                return;
            case 1:
                an.h3(new bp4(this, (byte) 19));
                return;
            default:
                uhf uhfVar = (uhf) this.b;
                synchronized (uhfVar.d) {
                    uhfVar.e = null;
                }
                ((uhf) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m93(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
