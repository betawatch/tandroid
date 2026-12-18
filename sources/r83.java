// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class r83 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r83(mxb mxbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = mxbVar;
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
                mxb mxbVar = (mxb) this.b;
                if (!mxbVar.b || (cursor = mxbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                mxbVar.a = mxbVar.c.requery();
                return;
            case 1:
                cm.f3(new cp4(this, (byte) 15));
                return;
            default:
                zvd zvdVar = (zvd) this.b;
                synchronized (zvdVar.d) {
                    zvdVar.e = null;
                }
                ((zvd) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r83(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
