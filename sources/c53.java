// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c53 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c53(hib hibVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = hibVar;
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
                hib hibVar = (hib) this.b;
                if (!hibVar.b || (cursor = hibVar.c) == null || cursor.isClosed()) {
                    return;
                }
                hibVar.a = hibVar.c.requery();
                return;
            case 1:
                pm.h3(new lj4(this, (byte) 18));
                return;
            default:
                kjg kjgVar = (kjg) this.b;
                synchronized (kjgVar.d) {
                    kjgVar.e = null;
                }
                ((kjg) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c53(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
