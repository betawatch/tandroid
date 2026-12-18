// default package

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p20 implements View.OnClickListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ p20(byte b) {
        this.a = b;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                if (!MediaController.x().E0) {
                    if (!MediaController.x().G()) {
                        MediaController.x().P(MediaController.x().y0, true);
                        break;
                    } else {
                        MediaController.x().Q(MediaController.x().y0);
                        break;
                    }
                }
                break;
            case 1:
                break;
            case 2:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    break;
                }
                break;
            case 3:
                y65.b1(false, null);
                break;
            case 4:
                ArrayList arrayList = ExternalActionActivity.y;
                break;
            case 5:
            case 6:
                break;
            case 7:
                float[] fArr = FragmentContextView.Z0;
                MediaController x = MediaController.x();
                b0d b0dVar = x.I0;
                if (b0dVar != null) {
                    b0dVar.r0(false);
                }
                x.l0();
                x.h();
                ug7 ug7Var = x.y0;
                if (ug7Var != null) {
                    v18 f = v18.f(ug7Var.K1);
                    ug7 ug7Var2 = x.y0;
                    f.k(v18.i2, Integer.valueOf(ug7Var2 != null ? ug7Var2.f1() : 0));
                    break;
                }
                break;
            case 8:
                PhotoViewer.q0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 9:
                String str = LaunchActivity.G1;
                break;
            case 10:
                view.setVisibility(8);
                break;
            case 11:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new vbd());
                    break;
                }
                break;
            case 12:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new vbd());
                    break;
                }
                break;
            case 13:
                PhotoViewer.q0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 14:
                RectF rectF = ProfileActivity.v7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    break;
                } catch (ActivityNotFoundException e) {
                    pj4.g(e, true);
                    return;
                }
            case 15:
            case 16:
                break;
            case 17:
                ((gk2) view).c(!r5.b(), true);
                break;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance == null) {
                    a6d.b();
                    break;
                } else {
                    sharedInstance.hangUp();
                    break;
                }
        }
    }

    public /* synthetic */ p20(Object obj, byte b) {
        this.a = b;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }
}
