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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    break;
                }
                break;
            case 3:
                w25.a1(false, null);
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
                xpc xpcVar = y.F0;
                if (xpcVar != null) {
                    xpcVar.r0(false);
                }
                y.l0();
                y.h();
                db7 db7Var = y.v0;
                if (db7Var != null) {
                    uv7 f = uv7.f(db7Var.K1);
                    db7 db7Var2 = y.v0;
                    f.k(uv7.i2, Integer.valueOf(db7Var2 != null ? db7Var2.f1() : 0));
                    break;
                }
                break;
            case 8:
                PhotoViewer.r0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 9:
                String str = LaunchActivity.D1;
                break;
            case 10:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new m1d());
                    break;
                }
                break;
            case 11:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new m1d());
                    break;
                }
                break;
            case 12:
                PhotoViewer.r0().b(1.0f, 0.0f, 0.0f, false);
                break;
            case 13:
                RectF rectF = ProfileActivity.s7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    break;
                } catch (ActivityNotFoundException e) {
                    cg4.g(e, true);
                    return;
                }
            case 14:
            case 15:
                break;
            case 16:
                ((dj2) view).c(!r5.b(), true);
                break;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance == null) {
                    rvc.b();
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
