// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rv3 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv3 b;

    public /* synthetic */ rv3(vv3 vv3Var, byte b) {
        this.a = b;
        this.b = vv3Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        vv3 vv3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                uv3 uv3Var = vv3Var.n;
                if (uv3Var != null) {
                    uv3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (vv3Var.c && vv3Var.r != null) {
                    vv3Var.n.b(R.raw.ic_save_to_gallery, 3500, on6.N0("VideoSavedHint"));
                    vv3Var.c = false;
                    vv3Var.d();
                    vv3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                vv3Var.c = false;
                vv3Var.d();
                uv3 uv3Var2 = vv3Var.n;
                if (uv3Var2 != null) {
                    uv3Var2.a();
                    vv3Var.n = null;
                }
                uv3 uv3Var3 = new uv3(vv3Var.getContext());
                vv3Var.n = uv3Var3;
                uv3Var3.b(R.raw.ic_save_to_gallery, 2500, on6.N0("PhotoSavedHint"));
                vv3Var.b.addView(vv3Var.n);
                vv3Var.w = uri2;
                break;
        }
    }
}
