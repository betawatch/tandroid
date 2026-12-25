// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class m7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f8a b;

    public /* synthetic */ m7a(f8a f8aVar, byte b) {
        this.a = b;
        this.b = f8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        f8a f8aVar = this.b;
        switch (b) {
            case 0:
                f8aVar.e();
                break;
            case 1:
                LaunchActivity launchActivity = f8aVar.a;
                Typeface typeface = cn.a;
                if (Settings.canDrawOverlays(launchActivity) && !j8a.e()) {
                    j8a.f(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = f8aVar.x;
                if (!f8aVar.x0 && !f8aVar.M0) {
                    if (fh2.w(14, f8aVar.d)) {
                        textView.setText(cn.W2(uo6.M0(2131747732, null)));
                    } else {
                        TLRPC.Chat chat = f8aVar.d;
                        textView.setText(uo6.a0(null, null, 2131747731, chat != null ? chat.title : ""));
                    }
                    f8aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    k09.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!f8aVar.M0) {
                    cn.h3(f8aVar.Q0, 2000L);
                    if (f8aVar.x0 && !f8aVar.W && !f8aVar.L0 && f8aVar.v0 && ml6.e(512) && (bitmap = f8aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = f8a.b(0, bitmap);
                        int b3 = f8a.b(2, bitmap);
                        bitmap.recycle();
                        int i = f8aVar.C0;
                        int i2 = f8aVar.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            f8aVar.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            f8aVar.F0 = i2;
                            f8aVar.G0 = b2;
                            f8aVar.H0 = b3;
                            f8aVar.I0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                f8aVar.q();
                break;
            case 5:
                f8aVar.dismiss();
                break;
            case 6:
                f8aVar.d0 = false;
                f8aVar.k(!f8aVar.q0, true);
                break;
            case 7:
                if (!f8aVar.N.L) {
                    f8aVar.k(false, true);
                    break;
                } else {
                    f8aVar.j();
                    break;
                }
            default:
                f8a f8aVar2 = f8a.T0;
                f8aVar.u();
                break;
        }
    }
}
