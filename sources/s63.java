// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class s63 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s63(blb blbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = blbVar;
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
                blb blbVar = (blb) this.b;
                if (!blbVar.b || (cursor = blbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                blbVar.a = blbVar.c.requery();
                return;
            case 1:
                ol.d3(new ul4(this, (byte) 13));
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
    public /* synthetic */ s63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
