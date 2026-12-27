// default package

import android.app.Activity;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ TL_fragment.TL_collectibleInfo c;

    public /* synthetic */ uz4(Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo, byte b) {
        this.a = b;
        this.b = activity;
        this.c = tL_collectibleInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f31.u(this.b, this.c.url);
                break;
            default:
                f31.u(this.b, this.c.url);
                break;
        }
    }
}
