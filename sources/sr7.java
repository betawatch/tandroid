// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseIntArray;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sr7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0193 A[LOOP:1: B:91:0x018d->B:93:0x0193, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        zue Q0;
        String[] strArr;
        SparseIntArray T0;
        int[] iArr;
        int i2;
        yue i3;
        o98 o98Var;
        boolean z;
        Drawable drawable;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xr7) obj).c();
                break;
            case 1:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 2:
                ((NotificationsSettingsActivity) obj).I0();
                break;
            case 3:
                ws7.f(((jv7) obj).a).k(45, new Object[0]);
                break;
            case 4:
                ((s82) obj).W();
                break;
            case 5:
                ((OldVideoPlayerRewinder) obj).lambda$incrementRewindCount$0();
                break;
            case 6:
                ((pz7) obj).run();
                break;
            case 7:
                EditTextBoldCursor editTextBoldCursor = ((rz7) obj).m1;
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                break;
            case 8:
                xz7 xz7Var = (xz7) obj;
                xz7Var.b.j3.O(true);
                xz7Var.f0(true);
                break;
            case 9:
                ((b18) obj).c();
                break;
            case 10:
                g88 g88Var = ((p38) obj).b.a;
                if (g88Var != null) {
                    g88Var.x0();
                    break;
                }
                break;
            case 11:
                q38 q38Var = ((p38) obj).b;
                if (q38Var.d == null) {
                    q38Var.L = null;
                    break;
                } else {
                    int currentColor = q38Var.f.getCurrentColor();
                    q38Var.l(q38Var.b, false, false);
                    yy d = q38Var.d(q38Var.b, currentColor, new RectF(q38Var.h));
                    q38Var.b();
                    kga kgaVar = q38Var.d;
                    RectF rectF = new RectF();
                    q38Var.h = rectF;
                    kgaVar.a(rectF);
                    q38Var.p(q38Var.e(kgaVar, currentColor, new RectF(q38Var.h)), false);
                    q38Var.p(d, false);
                    q38Var.e(kgaVar, currentColor, null);
                    q38Var.d = null;
                    q38Var.J = 0.0f;
                    q38Var.L = null;
                    break;
                }
            case 12:
                ((PasscodeActivity) ((cj6) obj).n).C0();
                break;
            case 13:
                try {
                    ((z48) obj).d.Q.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 14:
                ((PasskeysActivity) obj).f0();
                break;
            case 15:
                ((x68) ((uv5) obj).b).finishFragment();
                break;
            case 16:
                sk.u0(((o68) obj).e.getParentActivity(), rf6.M0(2131743233, null), true);
                break;
            case 17:
                double currentTimeMillis = System.currentTimeMillis();
                t68 t68Var = ((s68) obj).b;
                double d2 = currentTimeMillis - t68Var.K;
                t68Var.K = currentTimeMillis;
                int i5 = (int) (t68Var.I - d2);
                t68Var.I = i5;
                if (i5 <= 1000) {
                    t68Var.r.setVisibility(0);
                    t68Var.n.setVisibility(8);
                    t68Var.q();
                    break;
                }
                break;
            case 18:
                s68 s68Var = (s68) obj;
                t68 t68Var2 = s68Var.b;
                int i6 = t68Var2.H;
                u68 u68Var = t68Var2.s;
                s47 s47Var = t68Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = t68Var2.Q;
                    if (i10 == 4 || i10 == 3) {
                        s47Var.setText(rf6.a0("CallText", null, 2131752544, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        s47Var.setText(rf6.a0("SmsText", null, 2131744787, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (u68Var != null) {
                        u68Var.c = 1.0f - (t68Var2.H / t68Var2.T);
                        u68Var.invalidate();
                        break;
                    }
                } else {
                    if (u68Var != null) {
                        u68Var.c = 1.0f;
                        u68Var.invalidate();
                    }
                    t68Var2.r();
                    int i11 = t68Var2.P;
                    if (i11 == 3) {
                        pm.C3(false);
                        ws7.e().n(t68Var2, ws7.q4);
                        t68Var2.M = false;
                        t68Var2.q();
                        t68Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = t68Var2.Q;
                        if (i12 == 4) {
                            s47Var.setText(rf6.M0(2131752540, null));
                        } else if (i12 == 2) {
                            s47Var.setText(rf6.M0(2131745100, null));
                        } else if (i12 == 3) {
                            pm.D3(false);
                            ws7.e().n(t68Var2, ws7.p4);
                            t68Var2.M = false;
                            t68Var2.q();
                            t68Var2.s();
                            break;
                        }
                        t68Var2.o();
                        t0e t0eVar = new t0e();
                        t0eVar.phone_number = t68Var2.a;
                        t0eVar.phone_code_hash = t68Var2.b;
                        i = ((e) t68Var2.U).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(t0eVar, new zg5(s68Var, (byte) 15), 2);
                        break;
                    }
                }
                break;
            case 19:
                j4h.u(((i88) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 20:
                m mVar = ((f88) obj).a;
                mVar.p0();
                mVar.V0(true, false);
                mVar.R0(false);
                break;
            case 21:
                j4h.u(((i88) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 22:
                w98 w98Var = (w98) obj;
                w98Var.W = !w98Var.W;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (ave.Q0(string) == null || ave.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (ave.Q0(string2) == null || !ave.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                zue zueVar = ave.I;
                if (string.equals(string2)) {
                    if (zueVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        Q0 = !w98Var.W ? ave.Q0(str2) : ave.Q0(str);
                        w98Var.w.clear();
                        strArr = new String[1];
                        String str3 = Q0.d;
                        T0 = str3 == null ? ave.T0(null, str3, strArr) : ave.T0(new File(Q0.b), null, strArr);
                        iArr = ave.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                w98Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < T0.size(); i2++) {
                            w98Var.w.put(T0.keyAt(i2), T0.valueAt(i2));
                        }
                        i3 = Q0.i(false);
                        if (i3 != null) {
                            i3.d(T0, w98Var.w);
                        }
                        o98Var = w98Var.h;
                        if (o98Var != null && o98Var.w != null) {
                            hm2 G = ave.G(Q0, w98Var.w, strArr[0], 0, true);
                            j98 j98Var = w98Var.h.w;
                            drawable = (BitmapDrawable) G.c;
                            if (drawable == null) {
                                drawable = (Drawable) G.b;
                            }
                            j98Var.setOverrideBackground(drawable);
                        }
                        z = w98Var.W;
                        if (w98Var.e0 != z) {
                            w98Var.e0 = z;
                            a79 a79Var = w98Var.X;
                            a79Var.L(z ? a79Var.e[0] : 0);
                            a79 a79Var2 = w98Var.X;
                            if (a79Var2 != null) {
                                a79Var2.start();
                            }
                        }
                        w98Var.R0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!w98Var.W) {
                }
                w98Var.w.clear();
                strArr = new String[1];
                String str32 = Q0.d;
                if (str32 == null) {
                }
                iArr = ave.Zl;
                if (iArr != null) {
                }
                while (i2 < T0.size()) {
                }
                i3 = Q0.i(false);
                if (i3 != null) {
                }
                o98Var = w98Var.h;
                if (o98Var != null) {
                    hm2 G2 = ave.G(Q0, w98Var.w, strArr[0], 0, true);
                    j98 j98Var2 = w98Var.h.w;
                    drawable = (BitmapDrawable) G2.c;
                    if (drawable == null) {
                    }
                    j98Var2.setOverrideBackground(drawable);
                }
                z = w98Var.W;
                if (w98Var.e0 != z) {
                }
                w98Var.R0();
                break;
            case 23:
                m98 m98Var = (m98) obj;
                o98 o98Var2 = m98Var.c;
                v98 v98Var = o98Var2.I;
                w98 w98Var2 = o98Var2.t0;
                if (v98Var != null && o98Var2.P.size() > 1) {
                    v98Var.a(1, true);
                    fwc fwcVar = (fwc) o98Var2.Q.get(1);
                    o98Var2.O = fwcVar;
                    kh9 kh9Var = o98Var2.N;
                    if (fwcVar == null) {
                        if (kh9Var != null) {
                            kh9Var.i();
                            o98Var2.N = null;
                        }
                    } else if (kh9Var == null || !kh9Var.b.contains(Long.valueOf(fwcVar.id))) {
                        i4 = ((e) w98Var2).currentAccount;
                        kh9 kh9Var2 = new kh9(i4, o98Var2.O.id, new i87(m98Var, (byte) 13));
                        kh9Var2.y = true;
                        o98Var2.N = kh9Var2;
                        kh9Var2.r(false);
                    }
                    o98Var2.e();
                    (w98Var2.M.getCurrentPosition() == 1 ? w98Var2.n : w98Var2.h).d();
                    break;
                }
                break;
            case 24:
                ((bb8) obj).a.E0();
                break;
            case 25:
                xb8 xb8Var = ((eb8) obj).y;
                tb8 tb8Var = xb8Var.u1;
                if (tb8Var != null) {
                    if (!xb8Var.x1 && !xb8Var.y1 && !xb8Var.z1) {
                        efb efbVar = ((web) tb8Var).d;
                        if (!efbVar.r0.getCurrentPeerView().T0(true) && !efbVar.r0.E(true)) {
                            efbVar.o(true);
                            break;
                        }
                    } else if (xb8Var.s1.e) {
                        ((dfb) xb8Var.q2.c).loopBack();
                        break;
                    } else {
                        xb8Var.A0 = 0L;
                        break;
                    }
                }
                break;
            case 26:
                ((fc8) obj).m1.start();
                break;
            case 27:
                ((id8) obj).a.invalidate();
                break;
            case 28:
                ci4 ci4Var = ((ce8) obj).c.p0;
                if (ci4Var != null) {
                    ci4Var.b(false, true, false);
                    break;
                }
                break;
            default:
                ee8 ee8Var = (ee8) obj;
                ee8Var.r = false;
                ee8Var.invalidate();
                break;
        }
    }
}
