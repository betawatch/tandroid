// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jr3 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr3 b;

    public /* synthetic */ jr3(nr3 nr3Var, byte b) {
        this.a = b;
        this.b = nr3Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        nr3 nr3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                mr3 mr3Var = nr3Var.n;
                if (mr3Var != null) {
                    mr3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (nr3Var.c && nr3Var.r != null) {
                    nr3Var.n.b(R.raw.ic_save_to_gallery, 3500, ve6.N0("VideoSavedHint"));
                    nr3Var.c = false;
                    nr3Var.d();
                    nr3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                nr3Var.c = false;
                nr3Var.d();
                mr3 mr3Var2 = nr3Var.n;
                if (mr3Var2 != null) {
                    mr3Var2.a();
                    nr3Var.n = null;
                }
                mr3 mr3Var3 = new mr3(nr3Var.getContext());
                nr3Var.n = mr3Var3;
                mr3Var3.b(R.raw.ic_save_to_gallery, 2500, ve6.N0("PhotoSavedHint"));
                nr3Var.b.addView(nr3Var.n);
                nr3Var.w = uri2;
                break;
        }
    }
}
