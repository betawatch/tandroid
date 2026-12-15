// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
import org.telegram.ui.v;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j38(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0253 A[LOOP:1: B:141:0x024d->B:143:0x0253, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x021b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        dyb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i2;
        cyb i3;
        rc8 rc8Var;
        boolean z;
        Drawable drawable;
        int i4;
        ws1 ws1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((l38) obj).c();
                break;
            case 1:
                jv8 jv8Var = ((b68) obj).b.a;
                if (jv8Var != null) {
                    jv8Var.o2();
                    break;
                }
                break;
            case 2:
                c68 c68Var = ((b68) obj).b;
                if (c68Var.d == null) {
                    c68Var.L = null;
                    break;
                } else {
                    int currentColor = c68Var.f.getCurrentColor();
                    c68Var.l(c68Var.b, false, false);
                    oy d = c68Var.d(c68Var.b, currentColor, new RectF(c68Var.h));
                    c68Var.b();
                    cma cmaVar = c68Var.d;
                    RectF rectF = new RectF();
                    c68Var.h = rectF;
                    cmaVar.a(rectF);
                    c68Var.p(c68Var.e(cmaVar, currentColor, new RectF(c68Var.h)), false);
                    c68Var.p(d, false);
                    c68Var.e(cmaVar, currentColor, null);
                    c68Var.d = null;
                    c68Var.J = 0.0f;
                    c68Var.L = null;
                    break;
                }
            case 3:
                ((PasscodeActivity) ((wl6) obj).n).w0();
                break;
            case 4:
                try {
                    ((n78) obj).d.N.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 5:
                ((PasskeysActivity) obj).b0();
                break;
            case 6:
                ((d98) obj).a.finishFragment();
                break;
            case 7:
                dk.u0(((i98) obj).e.getParentActivity(), ii6.M0(2131743378, null), true);
                break;
            case 8:
                double currentTimeMillis = System.currentTimeMillis();
                o98 o98Var = (o98) ((xz3) obj).b;
                double d2 = currentTimeMillis - o98Var.H;
                o98Var.H = currentTimeMillis;
                int i5 = (int) (o98Var.F - d2);
                o98Var.F = i5;
                if (i5 <= 1000) {
                    o98Var.r.setVisibility(0);
                    o98Var.n.setVisibility(8);
                    o98Var.q();
                    break;
                }
                break;
            case 9:
                n98 n98Var = (n98) obj;
                o98 o98Var2 = n98Var.a;
                int i6 = o98Var2.E;
                p98 p98Var = o98Var2.s;
                ac acVar = o98Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = o98Var2.N;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(ii6.a0("CallText", null, 2131752576, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(ii6.a0("SmsText", null, 2131744929, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (p98Var != null) {
                        p98Var.c = 1.0f - (o98Var2.E / o98Var2.Q);
                        p98Var.invalidate();
                        break;
                    }
                } else {
                    if (p98Var != null) {
                        p98Var.c = 1.0f;
                        p98Var.invalidate();
                    }
                    o98Var2.r();
                    int i11 = o98Var2.M;
                    if (i11 == 3) {
                        bm.A3(false);
                        sv7.e().n(o98Var2, sv7.m4);
                        o98Var2.J = false;
                        o98Var2.q();
                        o98Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = o98Var2.N;
                        if (i12 == 4) {
                            acVar.setText(ii6.M0(2131752572, null));
                        } else if (i12 == 2) {
                            acVar.setText(ii6.M0(2131745211, null));
                        } else if (i12 == 3) {
                            bm.B3(false);
                            sv7.e().n(o98Var2, sv7.l4);
                            o98Var2.J = false;
                            o98Var2.q();
                            o98Var2.s();
                            break;
                        }
                        o98Var2.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = o98Var2.a;
                        tL_auth_resendCode.phone_code_hash = o98Var2.b;
                        i = ((e) o98Var2.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new s75(n98Var, (byte) 18), 2);
                        break;
                    }
                }
                break;
            case 10:
                v11.u(((eb8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 11:
                p pVar = (p) ((pd3) obj).b;
                pVar.j0();
                pVar.O0(true, false);
                pVar.K0(false);
                break;
            case 12:
                v11.u(((eb8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 13:
                yc8 yc8Var = (yc8) obj;
                yc8Var.T = !yc8Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (eyb.O0(string) == null || eyb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (eyb.O0(string2) == null || !eyb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                dyb dybVar = eyb.I;
                if (string.equals(string2)) {
                    if (dybVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !yc8Var.T ? eyb.O0(str2) : eyb.O0(str);
                        yc8Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? eyb.R0(null, str3, strArr) : eyb.R0(new File(O0.b), null, strArr);
                        iArr = eyb.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                yc8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < R0.size(); i2++) {
                            yc8Var.w.put(R0.keyAt(i2), R0.valueAt(i2));
                        }
                        i3 = O0.i(false);
                        if (i3 != null) {
                            i3.d(R0, yc8Var.w);
                        }
                        rc8Var = yc8Var.h;
                        if (rc8Var != null && rc8Var.w != null) {
                            mo2 F = eyb.F(O0, yc8Var.w, strArr[0], 0, true);
                            mc8 mc8Var = yc8Var.h.w;
                            drawable = (BitmapDrawable) F.c;
                            if (drawable == null) {
                                drawable = (Drawable) F.b;
                            }
                            mc8Var.setOverrideBackground(drawable);
                        }
                        z = yc8Var.T;
                        if (yc8Var.b0 != z) {
                            yc8Var.b0 = z;
                            eb9 eb9Var = yc8Var.U;
                            eb9Var.L(z ? eb9Var.e[0] : 0);
                            eb9 eb9Var2 = yc8Var.U;
                            if (eb9Var2 != null) {
                                eb9Var2.start();
                            }
                        }
                        yc8Var.K0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!yc8Var.T) {
                }
                yc8Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = eyb.Zl;
                if (iArr != null) {
                }
                while (i2 < R0.size()) {
                }
                i3 = O0.i(false);
                if (i3 != null) {
                }
                rc8Var = yc8Var.h;
                if (rc8Var != null) {
                    mo2 F2 = eyb.F(O0, yc8Var.w, strArr[0], 0, true);
                    mc8 mc8Var2 = yc8Var.h.w;
                    drawable = (BitmapDrawable) F2.c;
                    if (drawable == null) {
                    }
                    mc8Var2.setOverrideBackground(drawable);
                }
                z = yc8Var.T;
                if (yc8Var.b0 != z) {
                }
                yc8Var.K0();
                break;
            case 14:
                pc8 pc8Var = (pc8) obj;
                rc8 rc8Var2 = pc8Var.c;
                xc8 xc8Var = rc8Var2.F;
                yc8 yc8Var2 = rc8Var2.q0;
                if (xc8Var != null && rc8Var2.M.size() > 1) {
                    xc8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) rc8Var2.N.get(1);
                    rc8Var2.L = starGift;
                    yl9 yl9Var = rc8Var2.K;
                    if (starGift == null) {
                        if (yl9Var != null) {
                            yl9Var.i();
                            rc8Var2.K = null;
                        }
                    } else if (yl9Var == null || !yl9Var.k(starGift.id)) {
                        i4 = ((e) yc8Var2).currentAccount;
                        yl9 yl9Var2 = new yl9(i4, rc8Var2.L.id, new mb7(pc8Var, (byte) 13));
                        yl9Var2.w = true;
                        rc8Var2.K = yl9Var2;
                        yl9Var2.q(false);
                    }
                    rc8Var2.e();
                    (yc8Var2.J.getCurrentPosition() == 1 ? yc8Var2.n : yc8Var2.h).d();
                    break;
                }
                break;
            case 15:
                ((ie8) obj).a.E0();
                break;
            case 16:
                ff8 ff8Var = ((le8) obj).y;
                bf8 bf8Var = ff8Var.r1;
                if (bf8Var != null) {
                    if (!ff8Var.u1 && !ff8Var.v1 && !ff8Var.w1) {
                        qmb qmbVar = ((hmb) bf8Var).d;
                        if (!qmbVar.o0.getCurrentPeerView().T0(true) && !qmbVar.o0.E(true)) {
                            qmbVar.o(true);
                            break;
                        }
                    } else if (ff8Var.p1.e) {
                        ((pmb) ff8Var.n2.c).loopBack();
                        break;
                    } else {
                        ff8Var.x0 = 0L;
                        break;
                    }
                }
                break;
            case 17:
                ((nf8) obj).j1.start();
                break;
            case 18:
                ((ug8) obj).a.invalidate();
                break;
            case 19:
                sj4 sj4Var = ((oh8) obj).c.m0;
                if (sj4Var != null) {
                    sj4Var.b(false, true, false);
                    break;
                }
                break;
            case 20:
                qh8 qh8Var = (qh8) obj;
                qh8Var.r = false;
                qh8Var.invalidate();
                break;
            case 21:
                ai8 ai8Var = (ai8) ((ln0) obj).c;
                ai8Var.h0(ai8Var.Q.getSearchField());
                break;
            case 22:
                ((vh8) obj).a0.M.f();
                break;
            case 23:
                ((ul8) obj).invalidate();
                break;
            case 24:
                e01 e01Var = (e01) obj;
                PhotoViewer photoViewer = (PhotoViewer) e01Var.d;
                long j = e01Var.a;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.C1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = e01Var.a;
                    photoViewer.e8 = j2;
                    if (photoViewer.d8 != j2) {
                        photoViewer.d8 = -1L;
                    }
                }
                e01Var.c = null;
                break;
            case 25:
                PhotoViewer photoViewer2 = (PhotoViewer) ((ni3) obj).b;
                ImageView imageView = photoViewer2.E3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.E3.getParent()).removeView(photoViewer2.E3);
                    if (photoViewer2.D3 != null) {
                        ImageView imageView2 = photoViewer2.E3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        bm.z2(photoViewer2.D3);
                        photoViewer2.D3 = null;
                    }
                    photoViewer2.E3 = null;
                    break;
                }
                break;
            case 26:
                gw1 gw1Var = ((lk8) obj).S2.k4;
                if (gw1Var != null && (ws1Var = gw1Var.a0) != null) {
                    ws1Var.n1();
                    break;
                }
                break;
            case 27:
                PhotoViewer photoViewer3 = (PhotoViewer) ((a98) ((c48) obj).b).c;
                photoViewer3.H2 = false;
                vpc vpcVar = photoViewer3.G2;
                if (vpcVar != null) {
                    vpcVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 28:
                PhotoViewer photoViewer4 = ((lj8) obj).a;
                photoViewer4.H2 = false;
                vpc vpcVar2 = photoViewer4.G2;
                if (vpcVar2 != null) {
                    vpcVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            default:
                PhotoViewer photoViewer5 = ((v) ((c48) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
        }
    }
}
