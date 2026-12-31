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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class u20 implements View.OnClickListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ u20(byte b) {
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
                i15.c1(false, null);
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
                bof bofVar = x.I0;
                if (bofVar != null) {
                    bofVar.r0(false);
                }
                x.l0();
                x.h();
                z77 z77Var = x.y0;
                if (z77Var != null) {
                    ws7 f = ws7.f(z77Var.K1);
                    z77 z77Var2 = x.y0;
                    f.k(ws7.i2, Integer.valueOf(z77Var2 != null ? z77Var2.j1() : 0));
                    break;
                }
                break;
            case 8:
                PhotoViewer.q0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 9:
                String str = LaunchActivity.I1;
                break;
            case 10:
                view.setVisibility(8);
                break;
            case 11:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new wzf());
                    break;
                }
                break;
            case 12:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new wzf());
                    break;
                }
                break;
            case 13:
                PhotoViewer.q0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 14:
                RectF rectF = ProfileActivity.o7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    break;
                } catch (ActivityNotFoundException e) {
                    qe4.g(e, true);
                    return;
                }
            case 15:
            case 16:
                break;
            case 17:
                ((bh2) view).c(!r5.b(), true);
                break;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance == null) {
                    duf.b();
                    break;
                } else {
                    sharedInstance.hangUp();
                    break;
                }
        }
    }

    public /* synthetic */ u20(Object obj, byte b) {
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
