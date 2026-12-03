// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cs3 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs3 b;

    public /* synthetic */ cs3(gs3 gs3Var, byte b) {
        this.a = b;
        this.b = gs3Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        gs3 gs3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                fs3 fs3Var = gs3Var.n;
                if (fs3Var != null) {
                    fs3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (gs3Var.c && gs3Var.r != null) {
                    gs3Var.n.b(R.raw.ic_save_to_gallery, 3500, of6.N0("VideoSavedHint"));
                    gs3Var.c = false;
                    gs3Var.d();
                    gs3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                gs3Var.c = false;
                gs3Var.d();
                fs3 fs3Var2 = gs3Var.n;
                if (fs3Var2 != null) {
                    fs3Var2.a();
                    gs3Var.n = null;
                }
                fs3 fs3Var3 = new fs3(gs3Var.getContext());
                gs3Var.n = fs3Var3;
                fs3Var3.b(R.raw.ic_save_to_gallery, 2500, of6.N0("PhotoSavedHint"));
                gs3Var.b.addView(gs3Var.n);
                gs3Var.w = uri2;
                break;
        }
    }
}
