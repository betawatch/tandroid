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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kv7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0177 A[LOOP:1: B:82:0x0171->B:84:0x0177, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ba  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        xle Q0;
        String[] strArr;
        SparseIntArray T0;
        int[] iArr;
        int i2;
        wle i3;
        fe8 fe8Var;
        boolean z;
        Drawable drawable;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wy6) obj).a(Boolean.FALSE);
                break;
            case 1:
                ((od6) obj).setLoading(null);
                break;
            case 2:
                ((fw7) obj).c();
                break;
            case 3:
                ((bw0) obj).a("");
                break;
            case 4:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 5:
                ((NotificationsSettingsActivity) obj).I0();
                break;
            case 6:
                ex7.f(((rz7) obj).a).k(45, new Object[0]);
                break;
            case 7:
                ((z92) obj).Y();
                break;
            case 8:
                ((OldVideoPlayerRewinder) obj).lambda$incrementRewindCount$0();
                break;
            case 9:
                ((y38) obj).run();
                break;
            case 10:
                EditTextBoldCursor editTextBoldCursor = ((b48) obj).m1;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                break;
            case 11:
                h48 h48Var = (h48) obj;
                h48Var.a.j3.O(true);
                h48Var.i0(true);
                break;
            case 12:
                ((l58) obj).c();
                break;
            case 13:
                v87 v87Var = ((z78) obj).b.a;
                if (v87Var != null) {
                    v87Var.b0();
                    break;
                }
                break;
            case 14:
                a88 a88Var = ((z78) obj).b;
                if (a88Var.d == null) {
                    a88Var.L = null;
                    break;
                } else {
                    int currentColor = a88Var.f.getCurrentColor();
                    a88Var.l(a88Var.b, false, false);
                    cz d = a88Var.d(a88Var.b, currentColor, new RectF(a88Var.h));
                    a88Var.b();
                    vma vmaVar = a88Var.d;
                    RectF rectF = new RectF();
                    a88Var.h = rectF;
                    vmaVar.a(rectF);
                    a88Var.p(a88Var.e(vmaVar, currentColor, new RectF(a88Var.h)), false);
                    a88Var.p(d, false);
                    a88Var.e(vmaVar, currentColor, null);
                    a88Var.d = null;
                    a88Var.J = 0.0f;
                    a88Var.L = null;
                    break;
                }
            case 15:
                ((PasscodeActivity) ((tm6) obj).n).D0();
                break;
            case 16:
                try {
                    ((k98) obj).d.Q.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 17:
                ((PasskeysActivity) obj).i0();
                break;
            case 18:
                ((ya8) obj).a.finishFragment();
                break;
            case 19:
                qk.u0(((db8) obj).e.getParentActivity(), fj6.M0(2131743235, null), true);
                break;
            case 20:
                double currentTimeMillis = System.currentTimeMillis();
                ib8 ib8Var = (ib8) ((s04) obj).b;
                double d2 = currentTimeMillis - ib8Var.K;
                ib8Var.K = currentTimeMillis;
                int i5 = (int) (ib8Var.I - d2);
                ib8Var.I = i5;
                if (i5 <= 1000) {
                    ib8Var.r.setVisibility(0);
                    ib8Var.n.setVisibility(8);
                    ib8Var.r();
                    break;
                }
                break;
            case 21:
                hb8 hb8Var = (hb8) obj;
                ib8 ib8Var2 = hb8Var.a;
                int i6 = ib8Var2.H;
                jb8 jb8Var = ib8Var2.s;
                r87 r87Var = ib8Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = ib8Var2.Q;
                    if (i10 == 4 || i10 == 3) {
                        r87Var.setText(fj6.a0("CallText", null, 2131752544, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        r87Var.setText(fj6.a0("SmsText", null, 2131744789, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (jb8Var != null) {
                        jb8Var.c = 1.0f - (ib8Var2.H / ib8Var2.T);
                        jb8Var.invalidate();
                        break;
                    }
                } else {
                    if (jb8Var != null) {
                        jb8Var.c = 1.0f;
                        jb8Var.invalidate();
                    }
                    ib8Var2.s();
                    int i11 = ib8Var2.P;
                    if (i11 == 3) {
                        nm.C3(false);
                        ex7.e().n(ib8Var2, ex7.q4);
                        ib8Var2.M = false;
                        ib8Var2.r();
                        ib8Var2.t();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = ib8Var2.Q;
                        if (i12 == 4) {
                            r87Var.setText(fj6.M0(2131752540, null));
                        } else if (i12 == 2) {
                            r87Var.setText(fj6.M0(2131745100, null));
                        } else if (i12 == 3) {
                            nm.D3(false);
                            ex7.e().n(ib8Var2, ex7.p4);
                            ib8Var2.M = false;
                            ib8Var2.r();
                            ib8Var2.t();
                            break;
                        }
                        ib8Var2.o();
                        rrd rrdVar = new rrd();
                        rrdVar.phone_number = ib8Var2.a;
                        rrdVar.phone_code_hash = ib8Var2.b;
                        i = ((e) ib8Var2.U).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(rrdVar, new yj5(hb8Var, (byte) 15), 2);
                        break;
                    }
                }
                break;
            case 22:
                f21.u(((xc8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 23:
                m mVar = ((vc8) obj).a;
                mVar.q0();
                mVar.V0(true, false);
                mVar.R0(false);
                break;
            case 24:
                f21.u(((xc8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 25:
                ne8 ne8Var = (ne8) obj;
                ne8Var.W = !ne8Var.W;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (yle.Q0(string) == null || yle.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (yle.Q0(string2) == null || !yle.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                xle xleVar = yle.I;
                if (string.equals(string2)) {
                    if (xleVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        Q0 = !ne8Var.W ? yle.Q0(str2) : yle.Q0(str);
                        ne8Var.w.clear();
                        strArr = new String[1];
                        String str3 = Q0.d;
                        T0 = str3 == null ? yle.T0(null, str3, strArr) : yle.T0(new File(Q0.b), null, strArr);
                        iArr = yle.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                ne8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < T0.size(); i2++) {
                            ne8Var.w.put(T0.keyAt(i2), T0.valueAt(i2));
                        }
                        i3 = Q0.i(false);
                        if (i3 != null) {
                            i3.d(T0, ne8Var.w);
                        }
                        fe8Var = ne8Var.h;
                        if (fe8Var != null && fe8Var.w != null) {
                            vn2 G = yle.G(Q0, ne8Var.w, strArr[0], 0, true);
                            ae8 ae8Var = ne8Var.h.w;
                            drawable = (BitmapDrawable) G.c;
                            if (drawable == null) {
                                drawable = (Drawable) G.b;
                            }
                            ae8Var.setOverrideBackground(drawable);
                        }
                        z = ne8Var.W;
                        if (ne8Var.e0 != z) {
                            ne8Var.e0 = z;
                            ic9 ic9Var = ne8Var.X;
                            ic9Var.L(z ? ic9Var.e[0] : 0);
                            ic9 ic9Var2 = ne8Var.X;
                            if (ic9Var2 != null) {
                                ic9Var2.start();
                            }
                        }
                        ne8Var.R0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!ne8Var.W) {
                }
                ne8Var.w.clear();
                strArr = new String[1];
                String str32 = Q0.d;
                if (str32 == null) {
                }
                iArr = yle.Zl;
                if (iArr != null) {
                }
                while (i2 < T0.size()) {
                }
                i3 = Q0.i(false);
                if (i3 != null) {
                }
                fe8Var = ne8Var.h;
                if (fe8Var != null) {
                    vn2 G2 = yle.G(Q0, ne8Var.w, strArr[0], 0, true);
                    ae8 ae8Var2 = ne8Var.h.w;
                    drawable = (BitmapDrawable) G2.c;
                    if (drawable == null) {
                    }
                    ae8Var2.setOverrideBackground(drawable);
                }
                z = ne8Var.W;
                if (ne8Var.e0 != z) {
                }
                ne8Var.R0();
                break;
            case 26:
                de8 de8Var = (de8) obj;
                fe8 fe8Var2 = de8Var.c;
                me8 me8Var = fe8Var2.I;
                ne8 ne8Var2 = fe8Var2.t0;
                if (me8Var != null && fe8Var2.P.size() > 1) {
                    me8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) fe8Var2.Q.get(1);
                    fe8Var2.O = starGift;
                    xm9 xm9Var = fe8Var2.N;
                    if (starGift == null) {
                        if (xm9Var != null) {
                            xm9Var.i();
                            fe8Var2.N = null;
                        }
                    } else if (xm9Var == null || !xm9Var.b.contains(Long.valueOf(starGift.id))) {
                        i4 = ((e) ne8Var2).currentAccount;
                        xm9 xm9Var2 = new xm9(i4, fe8Var2.O.id, new mc7(de8Var, (byte) 13));
                        xm9Var2.y = true;
                        fe8Var2.N = xm9Var2;
                        xm9Var2.r(false);
                    }
                    fe8Var2.e();
                    (ne8Var2.M.getCurrentPosition() == 1 ? ne8Var2.n : ne8Var2.h).d();
                    break;
                }
                break;
            case 27:
                ((xf8) obj).a.E0();
                break;
            case 28:
                tg8 tg8Var = ((ag8) obj).y;
                pg8 pg8Var = tg8Var.u1;
                if (pg8Var != null) {
                    if (!tg8Var.x1 && !tg8Var.y1 && !tg8Var.z1) {
                        lmb lmbVar = ((cmb) pg8Var).d;
                        if (!lmbVar.r0.getCurrentPeerView().T0(true) && !lmbVar.r0.E(true)) {
                            lmbVar.o(true);
                            break;
                        }
                    } else if (tg8Var.s1.e) {
                        ((kmb) tg8Var.q2.c).loopBack();
                        break;
                    } else {
                        tg8Var.A0 = 0L;
                        break;
                    }
                }
                break;
            default:
                ((bh8) obj).m1.start();
                break;
        }
    }
}
