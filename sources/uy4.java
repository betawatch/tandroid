// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ jz0 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TL_fragment.TL_collectibleInfo f;
    public final /* synthetic */ f6c h;

    public /* synthetic */ uy4(Context context, int i, jz0 jz0Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, f6c f6cVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = jz0Var;
        this.e = str;
        this.f = tL_collectibleInfo;
        this.h = f6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bvc.f(this.b, this.c, this.d, this.e, this.f, this.h);
                break;
            default:
                bvc.f(this.b, this.c, this.d, this.e, this.f, this.h);
                break;
        }
    }
}
