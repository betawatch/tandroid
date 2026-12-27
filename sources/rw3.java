// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rw3 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw3 b;

    public /* synthetic */ rw3(vw3 vw3Var, byte b) {
        this.a = b;
        this.b = vw3Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        vw3 vw3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                uw3 uw3Var = vw3Var.n;
                if (uw3Var != null) {
                    uw3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (vw3Var.c && vw3Var.r != null) {
                    vw3Var.n.b(R.raw.ic_save_to_gallery, 3500, oo6.N0("VideoSavedHint"));
                    vw3Var.c = false;
                    vw3Var.d();
                    vw3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                vw3Var.c = false;
                vw3Var.d();
                uw3 uw3Var2 = vw3Var.n;
                if (uw3Var2 != null) {
                    uw3Var2.a();
                    vw3Var.n = null;
                }
                uw3 uw3Var3 = new uw3(vw3Var.getContext());
                vw3Var.n = uw3Var3;
                uw3Var3.b(R.raw.ic_save_to_gallery, 2500, oo6.N0("PhotoSavedHint"));
                vw3Var.b.addView(vw3Var.n);
                vw3Var.w = uri2;
                break;
        }
    }
}
