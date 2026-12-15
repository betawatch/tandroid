// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class at3 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ et3 b;

    public /* synthetic */ at3(et3 et3Var, byte b) {
        this.a = b;
        this.b = et3Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        et3 et3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                dt3 dt3Var = et3Var.n;
                if (dt3Var != null) {
                    dt3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (et3Var.c && et3Var.r != null) {
                    et3Var.n.b(R.raw.ic_save_to_gallery, 3500, hi6.N0("VideoSavedHint"));
                    et3Var.c = false;
                    et3Var.d();
                    et3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                et3Var.c = false;
                et3Var.d();
                dt3 dt3Var2 = et3Var.n;
                if (dt3Var2 != null) {
                    dt3Var2.a();
                    et3Var.n = null;
                }
                dt3 dt3Var3 = new dt3(et3Var.getContext());
                et3Var.n = dt3Var3;
                dt3Var3.b(R.raw.ic_save_to_gallery, 2500, hi6.N0("PhotoSavedHint"));
                et3Var.b.addView(et3Var.n);
                et3Var.w = uri2;
                break;
        }
    }
}
