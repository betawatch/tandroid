// default package

import android.database.ContentObserver;
import android.os.Handler;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rd1 extends ContentObserver {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rd1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                fo.C(fo.g());
                break;
            case 1:
                super.onChange(z);
                Runnable runnable = MediaController.Z1;
                if (runnable != null) {
                    gl.r(runnable);
                }
                uh6 uh6Var = new uh6((byte) 2);
                MediaController.Z1 = uh6Var;
                gl.e3(uh6Var, 2000L);
                break;
            case 2:
                super.onChange(z);
                Runnable runnable2 = MediaController.Z1;
                if (runnable2 != null) {
                    gl.r(runnable2);
                }
                gb6 gb6Var = new gb6(this, (byte) 13);
                MediaController.Z1 = gb6Var;
                gl.e3(gb6Var, 2000L);
                break;
            default:
                dpf.e.set(true);
                break;
        }
    }
}
