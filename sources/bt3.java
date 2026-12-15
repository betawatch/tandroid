// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bt3 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft3 b;

    public /* synthetic */ bt3(ft3 ft3Var, byte b) {
        this.a = b;
        this.b = ft3Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        ft3 ft3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                et3 et3Var = ft3Var.n;
                if (et3Var != null) {
                    et3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (ft3Var.c && ft3Var.r != null) {
                    ft3Var.n.b(R.raw.ic_save_to_gallery, 3500, ki6.N0("VideoSavedHint"));
                    ft3Var.c = false;
                    ft3Var.d();
                    ft3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                ft3Var.c = false;
                ft3Var.d();
                et3 et3Var2 = ft3Var.n;
                if (et3Var2 != null) {
                    et3Var2.a();
                    ft3Var.n = null;
                }
                et3 et3Var3 = new et3(ft3Var.getContext());
                ft3Var.n = et3Var3;
                et3Var3.b(R.raw.ic_save_to_gallery, 2500, ki6.N0("PhotoSavedHint"));
                ft3Var.b.addView(ft3Var.n);
                ft3Var.w = uri2;
                break;
        }
    }
}
