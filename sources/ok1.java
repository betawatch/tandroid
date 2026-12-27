// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok1 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk1 b;

    public /* synthetic */ ok1(sk1 sk1Var, byte b) {
        this.a = b;
        this.b = sk1Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        sk1 sk1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof wud) {
                    view.setBackgroundColor(ord.u0(ord.c5, sk1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof wud) {
                    wud wudVar = (wud) view;
                    wudVar.setFallbackWallpaper(wudVar.K.a.b ? null : sk1Var.w);
                    break;
                }
                break;
        }
    }
}
