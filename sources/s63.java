// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class s63 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s63(clb clbVar) {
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
                ol.d3(new vl4(this, (byte) 13));
                return;
            default:
                ahd ahdVar = (ahd) this.b;
                synchronized (ahdVar.d) {
                    ahdVar.e = null;
                }
                ((ahd) this.b).b();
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
