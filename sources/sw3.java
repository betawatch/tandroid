// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sw3 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww3 b;

    public /* synthetic */ sw3(ww3 ww3Var, byte b) {
        this.a = b;
        this.b = ww3Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        ww3 ww3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                vw3 vw3Var = ww3Var.n;
                if (vw3Var != null) {
                    vw3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (ww3Var.c && ww3Var.r != null) {
                    ww3Var.n.b(R.raw.ic_save_to_gallery, 3500, qo6.N0("VideoSavedHint"));
                    ww3Var.c = false;
                    ww3Var.d();
                    ww3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                ww3Var.c = false;
                ww3Var.d();
                vw3 vw3Var2 = ww3Var.n;
                if (vw3Var2 != null) {
                    vw3Var2.a();
                    ww3Var.n = null;
                }
                vw3 vw3Var3 = new vw3(ww3Var.getContext());
                ww3Var.n = vw3Var3;
                vw3Var3.b(R.raw.ic_save_to_gallery, 2500, qo6.N0("PhotoSavedHint"));
                ww3Var.b.addView(ww3Var.n);
                ww3Var.w = uri2;
                break;
        }
    }
}
