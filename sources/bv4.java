// default package

import android.app.Activity;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ TL_fragment.TL_collectibleInfo c;

    public /* synthetic */ bv4(Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo, byte b) {
        this.a = b;
        this.b = activity;
        this.c = tL_collectibleInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                s11.u(this.b, this.c.url);
                break;
            default:
                s11.u(this.b, this.c.url);
                break;
        }
    }
}
