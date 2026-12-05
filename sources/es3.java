// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class es3 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is3 b;

    public /* synthetic */ es3(is3 is3Var, byte b) {
        this.a = b;
        this.b = is3Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        is3 is3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                hs3 hs3Var = is3Var.n;
                if (hs3Var != null) {
                    hs3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (is3Var.c && is3Var.r != null) {
                    is3Var.n.b(R.raw.ic_save_to_gallery, 3500, ag6.N0("VideoSavedHint"));
                    is3Var.c = false;
                    is3Var.d();
                    is3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                is3Var.c = false;
                is3Var.d();
                hs3 hs3Var2 = is3Var.n;
                if (hs3Var2 != null) {
                    hs3Var2.a();
                    is3Var.n = null;
                }
                hs3 hs3Var3 = new hs3(is3Var.getContext());
                is3Var.n = hs3Var3;
                hs3Var3.b(R.raw.ic_save_to_gallery, 2500, ag6.N0("PhotoSavedHint"));
                is3Var.b.addView(is3Var.n);
                is3Var.w = uri2;
                break;
        }
    }
}
