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
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s28(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019d A[LOOP:1: B:93:0x0197->B:95:0x019d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        nrd Q0;
        String[] strArr;
        SparseIntArray T0;
        int[] iArr;
        int i2;
        mrd i3;
        rk8 rk8Var;
        boolean z;
        Drawable drawable;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 1:
                ((NotificationsSettingsActivity) obj).I0();
                break;
            case 2:
                e38.f(((r58) obj).a).k(45, new Object[0]);
                break;
            case 3:
                ((ac2) obj).V();
                break;
            case 4:
                ((OldVideoPlayerRewinder) obj).lambda$incrementRewindCount$0();
                break;
            case 5:
                ((x98) obj).run();
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = ((aa8) obj).m1;
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                break;
            case 7:
                ga8 ga8Var = (ga8) obj;
                ga8Var.a.j3.O(true);
                ga8Var.i0(true);
                break;
            case 8:
                ((lb8) obj).c();
                break;
            case 9:
                c89 c89Var = ((be8) obj).b.a;
                if (c89Var != null) {
                    c89Var.n2();
                    break;
                }
                break;
            case 10:
                ce8 ce8Var = ((be8) obj).b;
                if (ce8Var.d == null) {
                    ce8Var.L = null;
                    break;
                } else {
                    int currentColor = ce8Var.f.getCurrentColor();
                    ce8Var.l(ce8Var.b, false, false);
                    rz d = ce8Var.d(ce8Var.b, currentColor, new RectF(ce8Var.h));
                    ce8Var.b();
                    kva kvaVar = ce8Var.d;
                    RectF rectF = new RectF();
                    ce8Var.h = rectF;
                    kvaVar.a(rectF);
                    ce8Var.p(ce8Var.e(kvaVar, currentColor, new RectF(ce8Var.h)), false);
                    ce8Var.p(d, false);
                    ce8Var.e(kvaVar, currentColor, null);
                    ce8Var.d = null;
                    ce8Var.J = 0.0f;
                    ce8Var.L = null;
                    break;
                }
            case 11:
                ((PasscodeActivity) ((gs6) obj).n).D0();
                break;
            case 12:
                try {
                    ((of8) obj).d.Q.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 13:
                ((PasskeysActivity) obj).i0();
                break;
            case 14:
                ((ch8) obj).a.finishFragment();
                break;
            case 15:
                dl.u0(((hh8) obj).e.getParentActivity(), qo6.M0(2131743269, null), true);
                break;
            case 16:
                double currentTimeMillis = System.currentTimeMillis();
                nh8 nh8Var = (nh8) ((u34) obj).b;
                double d2 = currentTimeMillis - nh8Var.K;
                nh8Var.K = currentTimeMillis;
                int i5 = (int) (nh8Var.I - d2);
                nh8Var.I = i5;
                if (i5 <= 1000) {
                    nh8Var.r.setVisibility(0);
                    nh8Var.n.setVisibility(8);
                    nh8Var.q();
                    break;
                }
                break;
            case 17:
                mh8 mh8Var = (mh8) obj;
                nh8 nh8Var2 = mh8Var.a;
                int i6 = nh8Var2.H;
                oh8 oh8Var = nh8Var2.s;
                ac acVar = nh8Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = nh8Var2.Q;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(qo6.a0("CallText", null, 2131752544, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(qo6.a0("SmsText", null, 2131744822, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (oh8Var != null) {
                        oh8Var.c = 1.0f - (nh8Var2.H / nh8Var2.T);
                        oh8Var.invalidate();
                        break;
                    }
                } else {
                    if (oh8Var != null) {
                        oh8Var.c = 1.0f;
                        oh8Var.invalidate();
                    }
                    nh8Var2.r();
                    int i11 = nh8Var2.P;
                    if (i11 == 3) {
                        an.C3(false);
                        e38.e().n(nh8Var2, e38.q4);
                        nh8Var2.M = false;
                        nh8Var2.q();
                        nh8Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = nh8Var2.Q;
                        if (i12 == 4) {
                            acVar.setText(qo6.M0(2131752540, null));
                        } else if (i12 == 2) {
                            acVar.setText(qo6.M0(2131745133, null));
                        } else if (i12 == 3) {
                            an.D3(false);
                            e38.e().n(nh8Var2, e38.p4);
                            nh8Var2.M = false;
                            nh8Var2.q();
                            nh8Var2.s();
                            break;
                        }
                        nh8Var2.o();
                        twc twcVar = new twc();
                        twcVar.phone_number = nh8Var2.a;
                        twcVar.phone_code_hash = nh8Var2.b;
                        i = ((e) nh8Var2.U).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(twcVar, new lk5(mh8Var, (byte) 16), 2);
                        break;
                    }
                }
                break;
            case 18:
                g31.u(((fj8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 19:
                p pVar = (p) ((kc5) obj).b;
                pVar.q0();
                pVar.V0(true, false);
                pVar.R0(false);
                break;
            case 20:
                g31.u(((fj8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 21:
                yk8 yk8Var = (yk8) obj;
                yk8Var.W = !yk8Var.W;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (ord.Q0(string) == null || ord.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (ord.Q0(string2) == null || !ord.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                nrd nrdVar = ord.I;
                if (string.equals(string2)) {
                    if (nrdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        Q0 = !yk8Var.W ? ord.Q0(str2) : ord.Q0(str);
                        yk8Var.w.clear();
                        strArr = new String[1];
                        String str3 = Q0.d;
                        T0 = str3 == null ? ord.T0(null, str3, strArr) : ord.T0(new File(Q0.b), null, strArr);
                        iArr = ord.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                yk8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < T0.size(); i2++) {
                            yk8Var.w.put(T0.keyAt(i2), T0.valueAt(i2));
                        }
                        i3 = Q0.i(false);
                        if (i3 != null) {
                            i3.d(T0, yk8Var.w);
                        }
                        rk8Var = yk8Var.h;
                        if (rk8Var != null && rk8Var.w != null) {
                            jq2 G = ord.G(Q0, yk8Var.w, strArr[0], 0, true);
                            mk8 mk8Var = yk8Var.h.w;
                            drawable = (BitmapDrawable) G.c;
                            if (drawable == null) {
                                drawable = (Drawable) G.b;
                            }
                            mk8Var.setOverrideBackground(drawable);
                        }
                        z = yk8Var.W;
                        if (yk8Var.e0 != z) {
                            yk8Var.e0 = z;
                            qj9 qj9Var = yk8Var.X;
                            qj9Var.L(z ? qj9Var.e[0] : 0);
                            qj9 qj9Var2 = yk8Var.X;
                            if (qj9Var2 != null) {
                                qj9Var2.start();
                            }
                        }
                        yk8Var.R0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!yk8Var.W) {
                }
                yk8Var.w.clear();
                strArr = new String[1];
                String str32 = Q0.d;
                if (str32 == null) {
                }
                iArr = ord.Zl;
                if (iArr != null) {
                }
                while (i2 < T0.size()) {
                }
                i3 = Q0.i(false);
                if (i3 != null) {
                }
                rk8Var = yk8Var.h;
                if (rk8Var != null) {
                    jq2 G2 = ord.G(Q0, yk8Var.w, strArr[0], 0, true);
                    mk8 mk8Var2 = yk8Var.h.w;
                    drawable = (BitmapDrawable) G2.c;
                    if (drawable == null) {
                    }
                    mk8Var2.setOverrideBackground(drawable);
                }
                z = yk8Var.W;
                if (yk8Var.e0 != z) {
                }
                yk8Var.R0();
                break;
            case 22:
                pk8 pk8Var = (pk8) obj;
                rk8 rk8Var2 = pk8Var.c;
                xk8 xk8Var = rk8Var2.I;
                yk8 yk8Var2 = rk8Var2.t0;
                if (xk8Var != null && rk8Var2.P.size() > 1) {
                    xk8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) rk8Var2.Q.get(1);
                    rk8Var2.O = starGift;
                    ju9 ju9Var = rk8Var2.N;
                    if (starGift == null) {
                        if (ju9Var != null) {
                            ju9Var.i();
                            rk8Var2.N = null;
                        }
                    } else if (ju9Var == null || !ju9Var.k(starGift.id)) {
                        i4 = ((e) yk8Var2).currentAccount;
                        ju9 ju9Var2 = new ju9(i4, rk8Var2.O.id, new gi7(pk8Var, (byte) 13));
                        ju9Var2.x = true;
                        rk8Var2.N = ju9Var2;
                        ju9Var2.q(false);
                    }
                    rk8Var2.e();
                    (yk8Var2.M.getCurrentPosition() == 1 ? yk8Var2.n : yk8Var2.h).d();
                    break;
                }
                break;
            case 23:
                ((jm8) obj).a.E0();
                break;
            case 24:
                fn8 fn8Var = ((mm8) obj).y;
                bn8 bn8Var = fn8Var.u1;
                if (bn8Var != null) {
                    if (!fn8Var.x1 && !fn8Var.y1 && !fn8Var.z1) {
                        ewb ewbVar = ((vvb) bn8Var).d;
                        if (!ewbVar.r0.getCurrentPeerView().T0(true) && !ewbVar.r0.E(true)) {
                            ewbVar.o(true);
                            break;
                        }
                    } else if (fn8Var.s1.e) {
                        ((dwb) fn8Var.q2.c).loopBack();
                        break;
                    } else {
                        fn8Var.A0 = 0L;
                        break;
                    }
                }
                break;
            case 25:
                ((nn8) obj).m1.start();
                break;
            case 26:
                ((uo8) obj).a.invalidate();
                break;
            case 27:
                do4 do4Var = ((op8) obj).c.p0;
                if (do4Var != null) {
                    do4Var.b(false, true, false);
                    break;
                }
                break;
            case 28:
                qp8 qp8Var = (qp8) obj;
                qp8Var.r = false;
                qp8Var.invalidate();
                break;
            default:
                bq8 bq8Var = (bq8) ((yo0) obj).c;
                bq8Var.o0(bq8Var.T.getSearchField());
                break;
        }
    }
}
