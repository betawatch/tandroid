// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class t63 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t63(clb clbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = clbVar;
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
                clb clbVar = (clb) this.b;
                if (!clbVar.b || (cursor = clbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                clbVar.a = clbVar.c.requery();
                return;
            case 1:
                pl.e3(new vl4(this, (byte) 13));
                return;
            default:
                zgd zgdVar = (zgd) this.b;
                synchronized (zgdVar.d) {
                    zgdVar.e = null;
                }
                ((zgd) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
