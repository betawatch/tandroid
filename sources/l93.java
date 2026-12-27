// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l93 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l93(byb bybVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = bybVar;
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
                byb bybVar = (byb) this.b;
                if (!bybVar.b || (cursor = bybVar.c) == null || cursor.isClosed()) {
                    return;
                }
                bybVar.a = bybVar.c.requery();
                return;
            case 1:
                an.h3(new ap4(this, (byte) 19));
                return;
            default:
                fgf fgfVar = (fgf) this.b;
                synchronized (fgfVar.d) {
                    fgfVar.e = null;
                }
                ((fgf) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l93(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
