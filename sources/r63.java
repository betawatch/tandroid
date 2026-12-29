// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class r63 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r63(spb spbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = spbVar;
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
                spb spbVar = (spb) this.b;
                if (!spbVar.b || (cursor = spbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                spbVar.a = spbVar.c.requery();
                return;
            case 1:
                nm.h3(new al4(this, (byte) 21));
                return;
            default:
                vbg vbgVar = (vbg) this.b;
                synchronized (vbgVar.d) {
                    vbgVar.e = null;
                }
                ((vbg) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
