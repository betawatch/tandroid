// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qt3 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut3 b;

    public /* synthetic */ qt3(ut3 ut3Var, byte b) {
        this.a = b;
        this.b = ut3Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                tt3 tt3Var = ut3Var.n;
                if (tt3Var != null) {
                    tt3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (ut3Var.c && ut3Var.r != null) {
                    ut3Var.n.b(R.raw.ic_save_to_gallery, 3500, ki6.N0("VideoSavedHint"));
                    ut3Var.c = false;
                    ut3Var.d();
                    ut3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                ut3Var.c = false;
                ut3Var.d();
                tt3 tt3Var2 = ut3Var.n;
                if (tt3Var2 != null) {
                    tt3Var2.a();
                    ut3Var.n = null;
                }
                tt3 tt3Var3 = new tt3(ut3Var.getContext());
                ut3Var.n = tt3Var3;
                tt3Var3.b(R.raw.ic_save_to_gallery, 2500, ki6.N0("PhotoSavedHint"));
                ut3Var.b.addView(ut3Var.n);
                ut3Var.w = uri2;
                break;
        }
    }
}
