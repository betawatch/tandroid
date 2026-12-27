// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7a b;

    public /* synthetic */ g7a(z7a z7aVar, byte b) {
        this.a = b;
        this.b = z7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        z7a z7aVar = this.b;
        switch (b) {
            case 0:
                z7aVar.e();
                break;
            case 1:
                LaunchActivity launchActivity = z7aVar.a;
                Typeface typeface = an.a;
                if (Settings.canDrawOverlays(launchActivity) && !d8a.e()) {
                    d8a.f(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = z7aVar.x;
                if (!z7aVar.x0 && !z7aVar.M0) {
                    if (xg2.w(14, z7aVar.d)) {
                        textView.setText(an.X2(oo6.M0(2131747732, null)));
                    } else {
                        TLRPC.Chat chat = z7aVar.d;
                        textView.setText(oo6.a0(null, null, 2131747731, chat != null ? chat.title : ""));
                    }
                    z7aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    g09.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!z7aVar.M0) {
                    an.i3(z7aVar.Q0, 2000L);
                    if (z7aVar.x0 && !z7aVar.W && !z7aVar.L0 && z7aVar.v0 && gl6.e(512) && (bitmap = z7aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = z7a.b(0, bitmap);
                        int b3 = z7a.b(2, bitmap);
                        bitmap.recycle();
                        int i = z7aVar.C0;
                        int i2 = z7aVar.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            z7aVar.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            z7aVar.F0 = i2;
                            z7aVar.G0 = b2;
                            z7aVar.H0 = b3;
                            z7aVar.I0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                z7aVar.q();
                break;
            case 5:
                z7aVar.dismiss();
                break;
            case 6:
                z7aVar.d0 = false;
                z7aVar.k(!z7aVar.q0, true);
                break;
            case 7:
                if (!z7aVar.N.L) {
                    z7aVar.k(false, true);
                    break;
                } else {
                    z7aVar.j();
                    break;
                }
            default:
                z7a z7aVar2 = z7a.T0;
                z7aVar.u();
                break;
        }
    }
}
