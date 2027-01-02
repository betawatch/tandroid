// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class rq3 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq3 b;

    public /* synthetic */ rq3(vq3 vq3Var, byte b) {
        this.a = b;
        this.b = vq3Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        vq3 vq3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                uq3 uq3Var = vq3Var.n;
                if (uq3Var != null) {
                    uq3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (vq3Var.c && vq3Var.r != null) {
                    vq3Var.n.b(R.raw.ic_save_to_gallery, 3500, md6.N0("VideoSavedHint"));
                    vq3Var.c = false;
                    vq3Var.d();
                    vq3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                vq3Var.c = false;
                vq3Var.d();
                uq3 uq3Var2 = vq3Var.n;
                if (uq3Var2 != null) {
                    uq3Var2.a();
                    vq3Var.n = null;
                }
                uq3 uq3Var3 = new uq3(vq3Var.getContext());
                vq3Var.n = uq3Var3;
                uq3Var3.b(R.raw.ic_save_to_gallery, 2500, md6.N0("PhotoSavedHint"));
                vq3Var.b.addView(vq3Var.n);
                vq3Var.w = uri2;
                break;
        }
    }
}
