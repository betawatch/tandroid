// default package

import android.app.Activity;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ TL_fragment.TL_collectibleInfo c;

    public /* synthetic */ b05(Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo, byte b) {
        this.a = b;
        this.b = activity;
        this.c = tL_collectibleInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                m31.u(this.b, this.c.url);
                break;
            default:
                m31.u(this.b, this.c.url);
                break;
        }
    }
}
