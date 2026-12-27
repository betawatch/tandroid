// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8a b;

    public /* synthetic */ f8a(y8a y8aVar, byte b) {
        this.a = b;
        this.b = y8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        y8a y8aVar = this.b;
        switch (b) {
            case 0:
                y8aVar.e();
                break;
            case 1:
                LaunchActivity launchActivity = y8aVar.a;
                Typeface typeface = an.a;
                if (Settings.canDrawOverlays(launchActivity) && !c9a.e()) {
                    c9a.f(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = y8aVar.x;
                if (!y8aVar.x0 && !y8aVar.M0) {
                    if (yg2.w(14, y8aVar.d)) {
                        textView.setText(an.X2(qo6.M0(2131747732, null)));
                    } else {
                        TLRPC.Chat chat = y8aVar.d;
                        textView.setText(qo6.a0(null, null, 2131747731, chat != null ? chat.title : ""));
                    }
                    y8aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    g19.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!y8aVar.M0) {
                    an.i3(y8aVar.Q0, 2000L);
                    if (y8aVar.x0 && !y8aVar.W && !y8aVar.L0 && y8aVar.v0 && il6.e(512) && (bitmap = y8aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = y8a.b(0, bitmap);
                        int b3 = y8a.b(2, bitmap);
                        bitmap.recycle();
                        int i = y8aVar.C0;
                        int i2 = y8aVar.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            y8aVar.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            y8aVar.F0 = i2;
                            y8aVar.G0 = b2;
                            y8aVar.H0 = b3;
                            y8aVar.I0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                y8aVar.q();
                break;
            case 5:
                y8aVar.dismiss();
                break;
            case 6:
                y8aVar.d0 = false;
                y8aVar.k(!y8aVar.q0, true);
                break;
            case 7:
                if (!y8aVar.N.L) {
                    y8aVar.k(false, true);
                    break;
                } else {
                    y8aVar.j();
                    break;
                }
            default:
                y8a y8aVar2 = y8a.T0;
                y8aVar.u();
                break;
        }
    }
}
