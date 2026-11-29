// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ir3 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr3 b;

    public /* synthetic */ ir3(mr3 mr3Var, byte b) {
        this.a = b;
        this.b = mr3Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        mr3 mr3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                lr3 lr3Var = mr3Var.n;
                if (lr3Var != null) {
                    lr3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (mr3Var.c && mr3Var.r != null) {
                    mr3Var.n.b(R.raw.ic_save_to_gallery, 3500, nd6.N0("VideoSavedHint"));
                    mr3Var.c = false;
                    mr3Var.d();
                    mr3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                mr3Var.c = false;
                mr3Var.d();
                lr3 lr3Var2 = mr3Var.n;
                if (lr3Var2 != null) {
                    lr3Var2.a();
                    mr3Var.n = null;
                }
                lr3 lr3Var3 = new lr3(mr3Var.getContext());
                mr3Var.n = lr3Var3;
                lr3Var3.b(R.raw.ic_save_to_gallery, 2500, nd6.N0("PhotoSavedHint"));
                mr3Var.b.addView(mr3Var.n);
                mr3Var.w = uri2;
                break;
        }
    }
}
