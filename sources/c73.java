// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c73 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c73(tnb tnbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = tnbVar;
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
                tnb tnbVar = (tnb) this.b;
                if (!tnbVar.b || (cursor = tnbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                tnbVar.a = tnbVar.c.requery();
                return;
            case 1:
                bm.f3(new ok4(this, (byte) 16));
                return;
            default:
                njd njdVar = (njd) this.b;
                synchronized (njdVar.d) {
                    njdVar.e = null;
                }
                ((njd) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c73(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
