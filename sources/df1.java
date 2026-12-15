// default package

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class df1 extends ContentObserver {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ df1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                gp.C(gp.g());
                break;
            default:
                kxf.e.set(true);
                break;
        }
    }
}
