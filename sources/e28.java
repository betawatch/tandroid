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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e28(Object obj, byte b) {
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
        eqd Q0;
        String[] strArr;
        SparseIntArray T0;
        int[] iArr;
        int i2;
        dqd i3;
        qj8 qj8Var;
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
                    lk4.g(e, true);
                    return;
                }
            case 1:
                ((NotificationsSettingsActivity) obj).I0();
                break;
            case 2:
                q28.f(((d58) obj).a).k(45, new Object[0]);
                break;
            case 3:
                ((zb2) obj).V();
                break;
            case 4:
                ((OldVideoPlayerRewinder) obj).lambda$incrementRewindCount$0();
                break;
            case 5:
                ((z88) obj).run();
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = ((c98) obj).m1;
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                break;
            case 7:
                j98 j98Var = (j98) obj;
                j98Var.a.j3.O(true);
                j98Var.i0(true);
                break;
            case 8:
                ((la8) obj).c();
                break;
            case 9:
                d79 d79Var = ((bd8) obj).b.a;
                if (d79Var != null) {
                    d79Var.n2();
                    break;
                }
                break;
            case 10:
                cd8 cd8Var = ((bd8) obj).b;
                if (cd8Var.d == null) {
                    cd8Var.L = null;
                    break;
                } else {
                    int currentColor = cd8Var.f.getCurrentColor();
                    cd8Var.l(cd8Var.b, false, false);
                    rz d = cd8Var.d(cd8Var.b, currentColor, new RectF(cd8Var.h));
                    cd8Var.b();
                    kua kuaVar = cd8Var.d;
                    RectF rectF = new RectF();
                    cd8Var.h = rectF;
                    kuaVar.a(rectF);
                    cd8Var.p(cd8Var.e(kuaVar, currentColor, new RectF(cd8Var.h)), false);
                    cd8Var.p(d, false);
                    cd8Var.e(kuaVar, currentColor, null);
                    cd8Var.d = null;
                    cd8Var.J = 0.0f;
                    cd8Var.L = null;
                    break;
                }
            case 11:
                ((PasscodeActivity) ((es6) obj).n).D0();
                break;
            case 12:
                try {
                    ((oe8) obj).d.Q.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 13:
                ((PasskeysActivity) obj).i0();
                break;
            case 14:
                ((cg8) obj).a.finishFragment();
                break;
            case 15:
                dl.u0(((hg8) obj).e.getParentActivity(), oo6.M0(2131743269, null), true);
                break;
            case 16:
                double currentTimeMillis = System.currentTimeMillis();
                ng8 ng8Var = (ng8) ((t34) obj).b;
                double d2 = currentTimeMillis - ng8Var.K;
                ng8Var.K = currentTimeMillis;
                int i5 = (int) (ng8Var.I - d2);
                ng8Var.I = i5;
                if (i5 <= 1000) {
                    ng8Var.r.setVisibility(0);
                    ng8Var.n.setVisibility(8);
                    ng8Var.q();
                    break;
                }
                break;
            case 17:
                mg8 mg8Var = (mg8) obj;
                ng8 ng8Var2 = mg8Var.a;
                int i6 = ng8Var2.H;
                og8 og8Var = ng8Var2.s;
                ac acVar = ng8Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = ng8Var2.Q;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(oo6.a0("CallText", null, 2131752544, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(oo6.a0("SmsText", null, 2131744822, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (og8Var != null) {
                        og8Var.c = 1.0f - (ng8Var2.H / ng8Var2.T);
                        og8Var.invalidate();
                        break;
                    }
                } else {
                    if (og8Var != null) {
                        og8Var.c = 1.0f;
                        og8Var.invalidate();
                    }
                    ng8Var2.r();
                    int i11 = ng8Var2.P;
                    if (i11 == 3) {
                        an.C3(false);
                        q28.e().n(ng8Var2, q28.q4);
                        ng8Var2.M = false;
                        ng8Var2.q();
                        ng8Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = ng8Var2.Q;
                        if (i12 == 4) {
                            acVar.setText(oo6.M0(2131752540, null));
                        } else if (i12 == 2) {
                            acVar.setText(oo6.M0(2131745133, null));
                        } else if (i12 == 3) {
                            an.D3(false);
                            q28.e().n(ng8Var2, q28.p4);
                            ng8Var2.M = false;
                            ng8Var2.q();
                            ng8Var2.s();
                            break;
                        }
                        ng8Var2.o();
                        lvc lvcVar = new lvc();
                        lvcVar.phone_number = ng8Var2.a;
                        lvcVar.phone_code_hash = ng8Var2.b;
                        i = ((e) ng8Var2.U).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(lvcVar, new jk5(mg8Var, (byte) 16), 2);
                        break;
                    }
                }
                break;
            case 18:
                f31.u(((di8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 19:
                p pVar = (p) ((jc5) obj).b;
                pVar.q0();
                pVar.V0(true, false);
                pVar.R0(false);
                break;
            case 20:
                f31.u(((di8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 21:
                xj8 xj8Var = (xj8) obj;
                xj8Var.W = !xj8Var.W;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (fqd.Q0(string) == null || fqd.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (fqd.Q0(string2) == null || !fqd.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                eqd eqdVar = fqd.I;
                if (string.equals(string2)) {
                    if (eqdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        Q0 = !xj8Var.W ? fqd.Q0(str2) : fqd.Q0(str);
                        xj8Var.w.clear();
                        strArr = new String[1];
                        String str3 = Q0.d;
                        T0 = str3 == null ? fqd.T0(null, str3, strArr) : fqd.T0(new File(Q0.b), null, strArr);
                        iArr = fqd.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                xj8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < T0.size(); i2++) {
                            xj8Var.w.put(T0.keyAt(i2), T0.valueAt(i2));
                        }
                        i3 = Q0.i(false);
                        if (i3 != null) {
                            i3.d(T0, xj8Var.w);
                        }
                        qj8Var = xj8Var.h;
                        if (qj8Var != null && qj8Var.w != null) {
                            iq2 G = fqd.G(Q0, xj8Var.w, strArr[0], 0, true);
                            lj8 lj8Var = xj8Var.h.w;
                            drawable = (BitmapDrawable) G.c;
                            if (drawable == null) {
                                drawable = (Drawable) G.b;
                            }
                            lj8Var.setOverrideBackground(drawable);
                        }
                        z = xj8Var.W;
                        if (xj8Var.e0 != z) {
                            xj8Var.e0 = z;
                            qi9 qi9Var = xj8Var.X;
                            qi9Var.L(z ? qi9Var.e[0] : 0);
                            qi9 qi9Var2 = xj8Var.X;
                            if (qi9Var2 != null) {
                                qi9Var2.start();
                            }
                        }
                        xj8Var.R0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!xj8Var.W) {
                }
                xj8Var.w.clear();
                strArr = new String[1];
                String str32 = Q0.d;
                if (str32 == null) {
                }
                iArr = fqd.Zl;
                if (iArr != null) {
                }
                while (i2 < T0.size()) {
                }
                i3 = Q0.i(false);
                if (i3 != null) {
                }
                qj8Var = xj8Var.h;
                if (qj8Var != null) {
                    iq2 G2 = fqd.G(Q0, xj8Var.w, strArr[0], 0, true);
                    lj8 lj8Var2 = xj8Var.h.w;
                    drawable = (BitmapDrawable) G2.c;
                    if (drawable == null) {
                    }
                    lj8Var2.setOverrideBackground(drawable);
                }
                z = xj8Var.W;
                if (xj8Var.e0 != z) {
                }
                xj8Var.R0();
                break;
            case 22:
                oj8 oj8Var = (oj8) obj;
                qj8 qj8Var2 = oj8Var.c;
                wj8 wj8Var = qj8Var2.I;
                xj8 xj8Var2 = qj8Var2.t0;
                if (wj8Var != null && qj8Var2.P.size() > 1) {
                    wj8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) qj8Var2.Q.get(1);
                    qj8Var2.O = starGift;
                    kt9 kt9Var = qj8Var2.N;
                    if (starGift == null) {
                        if (kt9Var != null) {
                            kt9Var.i();
                            qj8Var2.N = null;
                        }
                    } else if (kt9Var == null || !kt9Var.k(starGift.id)) {
                        i4 = ((e) xj8Var2).currentAccount;
                        kt9 kt9Var2 = new kt9(i4, qj8Var2.O.id, new sh7(oj8Var, (byte) 13));
                        kt9Var2.x = true;
                        qj8Var2.N = kt9Var2;
                        kt9Var2.q(false);
                    }
                    qj8Var2.e();
                    (xj8Var2.M.getCurrentPosition() == 1 ? xj8Var2.n : xj8Var2.h).d();
                    break;
                }
                break;
            case 23:
                ((jl8) obj).a.E0();
                break;
            case 24:
                fm8 fm8Var = ((ml8) obj).y;
                bm8 bm8Var = fm8Var.u1;
                if (bm8Var != null) {
                    if (!fm8Var.x1 && !fm8Var.y1 && !fm8Var.z1) {
                        gvb gvbVar = ((xub) bm8Var).d;
                        if (!gvbVar.r0.getCurrentPeerView().T0(true) && !gvbVar.r0.E(true)) {
                            gvbVar.o(true);
                            break;
                        }
                    } else if (fm8Var.s1.e) {
                        ((fvb) fm8Var.q2.c).loopBack();
                        break;
                    } else {
                        fm8Var.A0 = 0L;
                        break;
                    }
                }
                break;
            case 25:
                ((nm8) obj).m1.start();
                break;
            case 26:
                ((un8) obj).a.invalidate();
                break;
            case 27:
                co4 co4Var = ((oo8) obj).c.p0;
                if (co4Var != null) {
                    co4Var.b(false, true, false);
                    break;
                }
                break;
            case 28:
                qo8 qo8Var = (qo8) obj;
                qo8Var.r = false;
                qo8Var.invalidate();
                break;
            default:
                bp8 bp8Var = (bp8) ((yo0) obj).c;
                bp8Var.o0(bp8Var.T.getSearchField());
                break;
        }
    }
}
