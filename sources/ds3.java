// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ds3 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs3 b;

    public /* synthetic */ ds3(hs3 hs3Var, byte b) {
        this.a = b;
        this.b = hs3Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        hs3 hs3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                gs3 gs3Var = hs3Var.n;
                if (gs3Var != null) {
                    gs3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (hs3Var.c && hs3Var.r != null) {
                    hs3Var.n.b(R.raw.ic_save_to_gallery, 3500, qf6.N0("VideoSavedHint"));
                    hs3Var.c = false;
                    hs3Var.d();
                    hs3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                hs3Var.c = false;
                hs3Var.d();
                gs3 gs3Var2 = hs3Var.n;
                if (gs3Var2 != null) {
                    gs3Var2.a();
                    hs3Var.n = null;
                }
                gs3 gs3Var3 = new gs3(hs3Var.getContext());
                hs3Var.n = gs3Var3;
                gs3Var3.b(R.raw.ic_save_to_gallery, 2500, qf6.N0("PhotoSavedHint"));
                hs3Var.b.addView(hs3Var.n);
                hs3Var.w = uri2;
                break;
        }
    }
}
