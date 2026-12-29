// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class rt3 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt3 b;

    public /* synthetic */ rt3(vt3 vt3Var, byte b) {
        this.a = b;
        this.b = vt3Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        vt3 vt3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                ut3 ut3Var = vt3Var.n;
                if (ut3Var != null) {
                    ut3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (vt3Var.c && vt3Var.r != null) {
                    vt3Var.n.b(R.raw.ic_save_to_gallery, 3500, fj6.N0("VideoSavedHint"));
                    vt3Var.c = false;
                    vt3Var.d();
                    vt3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                vt3Var.c = false;
                vt3Var.d();
                ut3 ut3Var2 = vt3Var.n;
                if (ut3Var2 != null) {
                    ut3Var2.a();
                    vt3Var.n = null;
                }
                ut3 ut3Var3 = new ut3(vt3Var.getContext());
                vt3Var.n = ut3Var3;
                ut3Var3.b(R.raw.ic_save_to_gallery, 2500, fj6.N0("PhotoSavedHint"));
                vt3Var.b.addView(vt3Var.n);
                vt3Var.w = uri2;
                break;
        }
    }
}
