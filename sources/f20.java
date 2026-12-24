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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f20 implements View.OnClickListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ f20(byte b) {
        this.a = b;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                if (!MediaController.y().B0) {
                    if (!MediaController.y().G()) {
                        MediaController.y().P(MediaController.y().v0, true);
                        break;
                    } else {
                        MediaController.y().Q(MediaController.y().v0);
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
                e35.c1(false, null);
                break;
            case 4:
                ArrayList arrayList = ExternalActionActivity.y;
                break;
            case 5:
            case 6:
                break;
            case 7:
                float[] fArr = FragmentContextView.W0;
                MediaController y = MediaController.y();
                ctc ctcVar = y.F0;
                if (ctcVar != null) {
                    ctcVar.r0(false);
                }
                y.l0();
                y.h();
                fc7 fc7Var = y.v0;
                if (fc7Var != null) {
                    xw7 f = xw7.f(fc7Var.K1);
                    fc7 fc7Var2 = y.v0;
                    f.k(xw7.i2, Integer.valueOf(fc7Var2 != null ? fc7Var2.i1() : 0));
                    break;
                }
                break;
            case 8:
                PhotoViewer.s0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 9:
                String str = LaunchActivity.G1;
                break;
            case 10:
                view.setVisibility(8);
                break;
            case 11:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new s4d());
                    break;
                }
                break;
            case 12:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new s4d());
                    break;
                }
                break;
            case 13:
                PhotoViewer.s0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 14:
                RectF rectF = ProfileActivity.g7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    break;
                } catch (ActivityNotFoundException e) {
                    zf4.g(e, true);
                    return;
                }
            case 15:
            case 16:
                break;
            case 17:
                ((dj2) view).c(!r5.b(), true);
                break;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance == null) {
                    yyc.b();
                    break;
                } else {
                    sharedInstance.hangUp();
                    break;
                }
        }
    }

    public /* synthetic */ f20(Object obj, byte b) {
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
