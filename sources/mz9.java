// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f0a b;

    public /* synthetic */ mz9(f0a f0aVar, byte b) {
        this.a = b;
        this.b = f0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        f0a f0aVar = this.b;
        switch (b) {
            case 0:
                f0aVar.e();
                break;
            case 1:
                LaunchActivity launchActivity = f0aVar.a;
                Typeface typeface = bm.a;
                if (Settings.canDrawOverlays(launchActivity) && !j0a.c()) {
                    j0a.d(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = f0aVar.x;
                if (!f0aVar.u0 && !f0aVar.J0) {
                    if (bf2.w(14, f0aVar.d)) {
                        textView.setText(bm.V2(ki6.M0(2131747809, null)));
                    } else {
                        TLRPC.Chat chat = f0aVar.d;
                        textView.setText(ki6.a0(null, null, 2131747808, chat != null ? chat.title : ""));
                    }
                    f0aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    ft8.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!f0aVar.J0) {
                    bm.g3(f0aVar.N0, 2000L);
                    if (f0aVar.u0 && !f0aVar.T && !f0aVar.I0 && f0aVar.s0 && bf6.e(512) && (bitmap = f0aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = f0a.b(0, bitmap);
                        int b3 = f0a.b(2, bitmap);
                        bitmap.recycle();
                        int i = f0aVar.z0;
                        int i2 = f0aVar.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            f0aVar.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            f0aVar.C0 = i2;
                            f0aVar.D0 = b2;
                            f0aVar.E0 = b3;
                            f0aVar.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                f0aVar.q();
                break;
            case 5:
                f0aVar.dismiss();
                break;
            case 6:
                f0aVar.a0 = false;
                f0aVar.k(!f0aVar.n0, true);
                break;
            case 7:
                if (!f0aVar.K.I) {
                    f0aVar.k(false, true);
                    break;
                } else {
                    f0aVar.j();
                    break;
                }
            default:
                f0a f0aVar2 = f0a.Q0;
                f0aVar.u();
                break;
        }
    }
}
