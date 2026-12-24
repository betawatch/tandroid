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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q30 implements View.OnClickListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ q30(byte b) {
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
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    break;
                }
                break;
            case 3:
                g85.c1(false, null);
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
                m2d m2dVar = x.I0;
                if (m2dVar != null) {
                    m2dVar.r0(false);
                }
                x.l0();
                x.h();
                fi7 fi7Var = x.y0;
                if (fi7Var != null) {
                    j38 f = j38.f(fi7Var.K1);
                    fi7 fi7Var2 = x.y0;
                    f.k(j38.i2, Integer.valueOf(fi7Var2 != null ? fi7Var2.i1() : 0));
                    break;
                }
                break;
            case 8:
                PhotoViewer.r0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 9:
                String str = LaunchActivity.J1;
                break;
            case 10:
                view.setVisibility(8);
                break;
            case 11:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new ied());
                    break;
                }
                break;
            case 12:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new ied());
                    break;
                }
                break;
            case 13:
                PhotoViewer.r0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 14:
                RectF rectF = ProfileActivity.o7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    break;
                } catch (ActivityNotFoundException e) {
                    tk4.g(e, true);
                    return;
                }
            case 15:
            case 16:
                break;
            case 17:
                ((jl2) view).c(!r5.b(), true);
                break;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance == null) {
                    k8d.b();
                    break;
                } else {
                    sharedInstance.hangUp();
                    break;
                }
        }
    }

    public /* synthetic */ q30(Object obj, byte b) {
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
