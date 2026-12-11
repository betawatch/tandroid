// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ks3 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os3 b;

    public /* synthetic */ ks3(os3 os3Var, byte b) {
        this.a = b;
        this.b = os3Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        os3 os3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                ns3 ns3Var = os3Var.n;
                if (ns3Var != null) {
                    ns3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (os3Var.c && os3Var.r != null) {
                    os3Var.n.b(R.raw.ic_save_to_gallery, 3500, jh6.N0("VideoSavedHint"));
                    os3Var.c = false;
                    os3Var.d();
                    os3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                os3Var.c = false;
                os3Var.d();
                ns3 ns3Var2 = os3Var.n;
                if (ns3Var2 != null) {
                    ns3Var2.a();
                    os3Var.n = null;
                }
                ns3 ns3Var3 = new ns3(os3Var.getContext());
                os3Var.n = ns3Var3;
                ns3Var3.b(R.raw.ic_save_to_gallery, 2500, jh6.N0("PhotoSavedHint"));
                os3Var.b.addView(os3Var.n);
                os3Var.w = uri2;
                break;
        }
    }
}
