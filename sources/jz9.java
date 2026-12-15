// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0a b;

    public /* synthetic */ jz9(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.e();
                break;
            case 1:
                LaunchActivity launchActivity = c0aVar.a;
                Typeface typeface = bm.a;
                if (Settings.canDrawOverlays(launchActivity) && !g0a.c()) {
                    g0a.d(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = c0aVar.x;
                if (!c0aVar.u0 && !c0aVar.J0) {
                    if (bf2.w(14, c0aVar.d)) {
                        textView.setText(bm.V2(hi6.M0(2131747809, null)));
                    } else {
                        TLRPC.Chat chat = c0aVar.d;
                        textView.setText(hi6.a0(null, null, 2131747808, chat != null ? chat.title : ""));
                    }
                    c0aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    ct8.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!c0aVar.J0) {
                    bm.g3(c0aVar.N0, 2000L);
                    if (c0aVar.u0 && !c0aVar.T && !c0aVar.I0 && c0aVar.s0 && ye6.e(512) && (bitmap = c0aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = c0a.b(0, bitmap);
                        int b3 = c0a.b(2, bitmap);
                        bitmap.recycle();
                        int i = c0aVar.z0;
                        int i2 = c0aVar.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            c0aVar.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            c0aVar.C0 = i2;
                            c0aVar.D0 = b2;
                            c0aVar.E0 = b3;
                            c0aVar.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                c0aVar.q();
                break;
            case 5:
                c0aVar.dismiss();
                break;
            case 6:
                c0aVar.a0 = false;
                c0aVar.k(!c0aVar.n0, true);
                break;
            case 7:
                if (!c0aVar.K.I) {
                    c0aVar.k(false, true);
                    break;
                } else {
                    c0aVar.j();
                    break;
                }
            default:
                c0a c0aVar2 = c0a.Q0;
                c0aVar.u();
                break;
        }
    }
}
