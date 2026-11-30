// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e53 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e53(djb djbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = djbVar;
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
                djb djbVar = (djb) this.b;
                if (!djbVar.b || (cursor = djbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                djbVar.a = djbVar.c.requery();
                return;
            case 1:
                hl.d3(new qm4(this, (byte) 11));
                return;
            default:
                xed xedVar = (xed) this.b;
                synchronized (xedVar.d) {
                    xedVar.e = null;
                }
                ((xed) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e53(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
