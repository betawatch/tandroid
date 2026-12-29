// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class n0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;

    public /* synthetic */ n0a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.e();
                break;
            case 1:
                d1aVar.q();
                break;
            case 2:
                d1aVar.d0 = false;
                d1aVar.k(!d1aVar.q0, true);
                break;
            case 3:
                d1aVar.dismiss();
                break;
            case 4:
                if (!d1aVar.N.L) {
                    d1aVar.k(false, true);
                    break;
                } else {
                    d1aVar.j();
                    break;
                }
            case 5:
                LaunchActivity launchActivity = d1aVar.a;
                Typeface typeface = nm.a;
                if (Settings.canDrawOverlays(launchActivity) && !h1a.e()) {
                    h1a.f(launchActivity);
                    break;
                }
                break;
            case 6:
                TextView textView = d1aVar.x;
                if (!d1aVar.x0 && !d1aVar.M0) {
                    if (qe2.w(14, d1aVar.d)) {
                        textView.setText(nm.X2(fj6.M0(2131747699, null)));
                    } else {
                        bxb bxbVar = d1aVar.d;
                        textView.setText(fj6.a0(null, null, 2131747698, bxbVar != null ? bxbVar.title : ""));
                    }
                    d1aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    nu8.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 7:
                if (!d1aVar.M0) {
                    nm.i3(d1aVar.Q0, 2000L);
                    if (d1aVar.x0 && !d1aVar.W && !d1aVar.L0 && d1aVar.v0 && tuh.e(512) && (bitmap = d1aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = d1a.b(0, bitmap);
                        int b3 = d1a.b(2, bitmap);
                        bitmap.recycle();
                        int i = d1aVar.C0;
                        int i2 = d1aVar.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            d1aVar.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            d1aVar.F0 = i2;
                            d1aVar.G0 = b2;
                            d1aVar.H0 = b3;
                            d1aVar.I0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            default:
                d1a d1aVar2 = d1a.T0;
                d1aVar.u();
                break;
        }
    }
}
