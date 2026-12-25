// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class t93 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t93(iyb iybVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = iybVar;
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
                iyb iybVar = (iyb) this.b;
                if (!iybVar.b || (cursor = iybVar.c) == null || cursor.isClosed()) {
                    return;
                }
                iybVar.a = iybVar.c.requery();
                return;
            case 1:
                cn.g3(new yo4(this, (byte) 21));
                return;
            default:
                exd exdVar = (exd) this.b;
                synchronized (exdVar.d) {
                    exdVar.e = null;
                }
                ((exd) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t93(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
