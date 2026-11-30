// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oq3 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq3 b;

    public /* synthetic */ oq3(sq3 sq3Var, byte b) {
        this.a = b;
        this.b = sq3Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        sq3 sq3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                rq3 rq3Var = sq3Var.n;
                if (rq3Var != null) {
                    rq3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (sq3Var.c && sq3Var.r != null) {
                    sq3Var.n.b(R.raw.ic_save_to_gallery, 3500, xd6.N0("VideoSavedHint"));
                    sq3Var.c = false;
                    sq3Var.d();
                    sq3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                sq3Var.c = false;
                sq3Var.d();
                rq3 rq3Var2 = sq3Var.n;
                if (rq3Var2 != null) {
                    rq3Var2.a();
                    sq3Var.n = null;
                }
                rq3 rq3Var3 = new rq3(sq3Var.getContext());
                sq3Var.n = rq3Var3;
                rq3Var3.b(R.raw.ic_save_to_gallery, 2500, xd6.N0("PhotoSavedHint"));
                sq3Var.b.addView(sq3Var.n);
                sq3Var.w = uri2;
                break;
        }
    }
}
