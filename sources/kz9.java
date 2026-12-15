// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d0a b;

    public /* synthetic */ kz9(d0a d0aVar, byte b) {
        this.a = b;
        this.b = d0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        d0a d0aVar = this.b;
        switch (b) {
            case 0:
                d0aVar.e();
                break;
            case 1:
                LaunchActivity launchActivity = d0aVar.a;
                Typeface typeface = bm.a;
                if (Settings.canDrawOverlays(launchActivity) && !h0a.c()) {
                    h0a.d(launchActivity);
                    break;
                }
                break;
            case 2:
                TextView textView = d0aVar.x;
                if (!d0aVar.u0 && !d0aVar.J0) {
                    if (bf2.w(14, d0aVar.d)) {
                        textView.setText(bm.V2(ii6.M0(2131747809, null)));
                    } else {
                        TLRPC.Chat chat = d0aVar.d;
                        textView.setText(ii6.a0(null, null, 2131747808, chat != null ? chat.title : ""));
                    }
                    d0aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    dt8.t(textView.animate(), 1.0f, 150L);
                    break;
                }
                break;
            case 3:
                if (!d0aVar.J0) {
                    bm.g3(d0aVar.N0, 2000L);
                    if (d0aVar.u0 && !d0aVar.T && !d0aVar.I0 && d0aVar.s0 && ze6.e(512) && (bitmap = d0aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = d0a.b(0, bitmap);
                        int b3 = d0a.b(2, bitmap);
                        bitmap.recycle();
                        int i = d0aVar.z0;
                        int i2 = d0aVar.A0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            d0aVar.B0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            d0aVar.C0 = i2;
                            d0aVar.D0 = b2;
                            d0aVar.E0 = b3;
                            d0aVar.F0 = SystemClock.uptimeMillis();
                            break;
                        }
                    }
                }
                break;
            case 4:
                d0aVar.q();
                break;
            case 5:
                d0aVar.dismiss();
                break;
            case 6:
                d0aVar.a0 = false;
                d0aVar.k(!d0aVar.n0, true);
                break;
            case 7:
                if (!d0aVar.K.I) {
                    d0aVar.k(false, true);
                    break;
                } else {
                    d0aVar.j();
                    break;
                }
            default:
                d0a d0aVar2 = d0a.Q0;
                d0aVar.u();
                break;
        }
    }
}
