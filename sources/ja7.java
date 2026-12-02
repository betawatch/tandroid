// default package

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ja7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gl.F3(((ka7) obj).l1);
                return;
            case 1:
                ((un1) obj).run();
                return;
            case 2:
                sab sabVar = ((jg7) obj).E;
                if (sabVar != null) {
                    sabVar.p(3, true);
                    return;
                }
                return;
            case 3:
                ((wf2) obj).a(null);
                return;
            case 4:
                ((zk7) obj).invalidateSelf();
                return;
            case 5:
                rfb rfbVar = (rfb) obj;
                if (rfbVar.J) {
                    rfbVar.J = false;
                    rfbVar.invalidate();
                    return;
                }
                return;
            case 6:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 7:
                ((gn7) obj).invalidateSelf();
                return;
            case 8:
                vo7 vo7Var = (vo7) obj;
                qb3 qb3Var = (qb3) vo7Var.a.get();
                if (qb3Var != null) {
                    int h = vo7Var.c.h();
                    rb3 rb3Var = qb3Var.a;
                    synchronized (rb3Var) {
                        int i = rb3Var.n;
                        if (i == 0 || rb3Var.e) {
                            if (i != h || rb3Var.o == null) {
                                rb3Var.n = h;
                                if (h == 1 || h == 0 || h == 8) {
                                    return;
                                }
                                if (rb3Var.o == null) {
                                    Context context = rb3Var.a;
                                    String str = mhc.a;
                                    if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                        String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                        if (!TextUtils.isEmpty(networkCountryIso)) {
                                            d = hxd.d(networkCountryIso);
                                            rb3Var.o = d;
                                        }
                                    }
                                    d = hxd.d(Locale.getDefault().getCountry());
                                    rb3Var.o = d;
                                }
                                rb3Var.l = rb3Var.c(h);
                                rb3Var.d.getClass();
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                rb3Var.e(rb3Var.i, rb3Var.g > 0 ? (int) (elapsedRealtime - rb3Var.h) : 0, rb3Var.l);
                                rb3Var.h = elapsedRealtime;
                                rb3Var.i = 0L;
                                rb3Var.k = 0L;
                                rb3Var.j = 0L;
                                hsa hsaVar = rb3Var.f;
                                hsaVar.a.clear();
                                hsaVar.c = -1;
                                hsaVar.d = 0;
                                hsaVar.e = 0;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 9:
                gl.F3(((ep7) ((sq3) obj).a).F1);
                return;
            case 10:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 11:
                ((eq7) obj).k.setVisibility(8);
                return;
            case 12:
                ((lk3) obj).jumpDrawablesToCurrentState();
                return;
            case 13:
                ((mq7) obj).a(Boolean.FALSE);
                return;
            case 14:
                ((t96) obj).setLoading(null);
                return;
            case 15:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 16:
                ((NotificationsSettingsActivity) obj).A0();
                return;
            case 17:
                or7.f(((eu7) obj).a).k(43, new Object[0]);
                return;
            case 18:
                ((OldVideoPlayerRewinder) obj).lambda$incrementRewindCount$0();
                return;
            case 19:
                ((tx7) obj).run();
                return;
            case 20:
                EditTextBoldCursor editTextBoldCursor = ((xx7) obj).j1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 21:
                dy7 dy7Var = (dy7) obj;
                dy7Var.a.g3.O(true);
                dy7Var.a0(true);
                return;
            case 22:
                ((gz7) obj).c();
                return;
            case 23:
                jc9 jc9Var = ((v18) obj).b.a;
                if (jc9Var != null) {
                    jc9Var.f0();
                    return;
                }
                return;
            case 24:
                w18 w18Var = ((v18) obj).b;
                if (w18Var.d == null) {
                    w18Var.L = null;
                    return;
                }
                int currentColor = w18Var.f.getCurrentColor();
                w18Var.l(w18Var.b, false, false);
                px d2 = w18Var.d(w18Var.b, currentColor, new RectF(w18Var.h));
                w18Var.b();
                rha rhaVar = w18Var.d;
                RectF rectF = new RectF();
                w18Var.h = rectF;
                rhaVar.a(rectF);
                w18Var.p(w18Var.e(rhaVar, currentColor, new RectF(w18Var.h)), false);
                w18Var.p(d2, false);
                w18Var.e(rhaVar, currentColor, null);
                w18Var.d = null;
                w18Var.J = 0.0f;
                w18Var.L = null;
                return;
            case 25:
                ((PasscodeActivity) ((ii6) obj).n).v0();
                return;
            case 26:
                try {
                    ((h38) obj).d.N.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 27:
                ((PasskeysActivity) obj).a0();
                return;
            case 28:
                ((v48) obj).a.finishFragment();
                return;
            default:
                ij.u0(((a58) obj).e.getParentActivity(), ue6.M0(2131743462, null), true);
                return;
        }
    }
}
