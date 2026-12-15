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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e38(Object obj, byte b) {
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
        uxb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i2;
        txb i3;
        nc8 nc8Var;
        boolean z;
        Drawable drawable;
        int i4;
        ws1 ws1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((g38) obj).c();
                break;
            case 1:
                fv8 fv8Var = ((x58) obj).b.a;
                if (fv8Var != null) {
                    fv8Var.o2();
                    break;
                }
                break;
            case 2:
                y58 y58Var = ((x58) obj).b;
                if (y58Var.d == null) {
                    y58Var.L = null;
                    break;
                } else {
                    int currentColor = y58Var.f.getCurrentColor();
                    y58Var.l(y58Var.b, false, false);
                    oy d = y58Var.d(y58Var.b, currentColor, new RectF(y58Var.h));
                    y58Var.b();
                    yla ylaVar = y58Var.d;
                    RectF rectF = new RectF();
                    y58Var.h = rectF;
                    ylaVar.a(rectF);
                    y58Var.p(y58Var.e(ylaVar, currentColor, new RectF(y58Var.h)), false);
                    y58Var.p(d, false);
                    y58Var.e(ylaVar, currentColor, null);
                    y58Var.d = null;
                    y58Var.J = 0.0f;
                    y58Var.L = null;
                    break;
                }
            case 3:
                ((PasscodeActivity) ((tl6) obj).n).w0();
                break;
            case 4:
                try {
                    ((j78) obj).d.N.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 5:
                ((PasskeysActivity) obj).b0();
                break;
            case 6:
                ((z88) obj).a.finishFragment();
                break;
            case 7:
                dk.u0(((e98) obj).e.getParentActivity(), fi6.M0(2131743378, null), true);
                break;
            case 8:
                double currentTimeMillis = System.currentTimeMillis();
                k98 k98Var = (k98) ((uz3) obj).b;
                double d2 = currentTimeMillis - k98Var.H;
                k98Var.H = currentTimeMillis;
                int i5 = (int) (k98Var.F - d2);
                k98Var.F = i5;
                if (i5 <= 1000) {
                    k98Var.r.setVisibility(0);
                    k98Var.n.setVisibility(8);
                    k98Var.q();
                    break;
                }
                break;
            case 9:
                j98 j98Var = (j98) obj;
                k98 k98Var2 = j98Var.a;
                int i6 = k98Var2.E;
                l98 l98Var = k98Var2.s;
                ac acVar = k98Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = k98Var2.N;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(fi6.a0("CallText", null, 2131752576, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(fi6.a0("SmsText", null, 2131744929, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (l98Var != null) {
                        l98Var.c = 1.0f - (k98Var2.E / k98Var2.Q);
                        l98Var.invalidate();
                        break;
                    }
                } else {
                    if (l98Var != null) {
                        l98Var.c = 1.0f;
                        l98Var.invalidate();
                    }
                    k98Var2.r();
                    int i11 = k98Var2.M;
                    if (i11 == 3) {
                        bm.A3(false);
                        ov7.e().n(k98Var2, ov7.m4);
                        k98Var2.J = false;
                        k98Var2.q();
                        k98Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = k98Var2.N;
                        if (i12 == 4) {
                            acVar.setText(fi6.M0(2131752572, null));
                        } else if (i12 == 2) {
                            acVar.setText(fi6.M0(2131745211, null));
                        } else if (i12 == 3) {
                            bm.B3(false);
                            ov7.e().n(k98Var2, ov7.l4);
                            k98Var2.J = false;
                            k98Var2.q();
                            k98Var2.s();
                            break;
                        }
                        k98Var2.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = k98Var2.a;
                        tL_auth_resendCode.phone_code_hash = k98Var2.b;
                        i = ((e) k98Var2.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new p75(j98Var, (byte) 18), 2);
                        break;
                    }
                }
                break;
            case 10:
                v11.u(((ab8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 11:
                p pVar = (p) ((pd3) obj).b;
                pVar.j0();
                pVar.O0(true, false);
                pVar.K0(false);
                break;
            case 12:
                v11.u(((ab8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 13:
                uc8 uc8Var = (uc8) obj;
                uc8Var.T = !uc8Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (vxb.O0(string) == null || vxb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (vxb.O0(string2) == null || !vxb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                uxb uxbVar = vxb.I;
                if (string.equals(string2)) {
                    if (uxbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !uc8Var.T ? vxb.O0(str2) : vxb.O0(str);
                        uc8Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? vxb.R0(null, str3, strArr) : vxb.R0(new File(O0.b), null, strArr);
                        iArr = vxb.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                uc8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < R0.size(); i2++) {
                            uc8Var.w.put(R0.keyAt(i2), R0.valueAt(i2));
                        }
                        i3 = O0.i(false);
                        if (i3 != null) {
                            i3.d(R0, uc8Var.w);
                        }
                        nc8Var = uc8Var.h;
                        if (nc8Var != null && nc8Var.w != null) {
                            mo2 F = vxb.F(O0, uc8Var.w, strArr[0], 0, true);
                            ic8 ic8Var = uc8Var.h.w;
                            drawable = (BitmapDrawable) F.c;
                            if (drawable == null) {
                                drawable = (Drawable) F.b;
                            }
                            ic8Var.setOverrideBackground(drawable);
                        }
                        z = uc8Var.T;
                        if (uc8Var.b0 != z) {
                            uc8Var.b0 = z;
                            ab9 ab9Var = uc8Var.U;
                            ab9Var.L(z ? ab9Var.e[0] : 0);
                            ab9 ab9Var2 = uc8Var.U;
                            if (ab9Var2 != null) {
                                ab9Var2.start();
                            }
                        }
                        uc8Var.K0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!uc8Var.T) {
                }
                uc8Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = vxb.Zl;
                if (iArr != null) {
                }
                while (i2 < R0.size()) {
                }
                i3 = O0.i(false);
                if (i3 != null) {
                }
                nc8Var = uc8Var.h;
                if (nc8Var != null) {
                    mo2 F2 = vxb.F(O0, uc8Var.w, strArr[0], 0, true);
                    ic8 ic8Var2 = uc8Var.h.w;
                    drawable = (BitmapDrawable) F2.c;
                    if (drawable == null) {
                    }
                    ic8Var2.setOverrideBackground(drawable);
                }
                z = uc8Var.T;
                if (uc8Var.b0 != z) {
                }
                uc8Var.K0();
                break;
            case 14:
                lc8 lc8Var = (lc8) obj;
                nc8 nc8Var2 = lc8Var.c;
                tc8 tc8Var = nc8Var2.F;
                uc8 uc8Var2 = nc8Var2.q0;
                if (tc8Var != null && nc8Var2.M.size() > 1) {
                    tc8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) nc8Var2.N.get(1);
                    nc8Var2.L = starGift;
                    ul9 ul9Var = nc8Var2.K;
                    if (starGift == null) {
                        if (ul9Var != null) {
                            ul9Var.i();
                            nc8Var2.K = null;
                        }
                    } else if (ul9Var == null || !ul9Var.k(starGift.id)) {
                        i4 = ((e) uc8Var2).currentAccount;
                        ul9 ul9Var2 = new ul9(i4, nc8Var2.L.id, new lc7(lc8Var, (byte) 12));
                        ul9Var2.w = true;
                        nc8Var2.K = ul9Var2;
                        ul9Var2.q(false);
                    }
                    nc8Var2.e();
                    (uc8Var2.J.getCurrentPosition() == 1 ? uc8Var2.n : uc8Var2.h).d();
                    break;
                }
                break;
            case 15:
                ((ee8) obj).a.E0();
                break;
            case 16:
                bf8 bf8Var = ((he8) obj).y;
                xe8 xe8Var = bf8Var.r1;
                if (xe8Var != null) {
                    if (!bf8Var.u1 && !bf8Var.v1 && !bf8Var.w1) {
                        gmb gmbVar = ((xlb) xe8Var).d;
                        if (!gmbVar.o0.getCurrentPeerView().T0(true) && !gmbVar.o0.E(true)) {
                            gmbVar.o(true);
                            break;
                        }
                    } else if (bf8Var.p1.e) {
                        ((fmb) bf8Var.n2.c).loopBack();
                        break;
                    } else {
                        bf8Var.x0 = 0L;
                        break;
                    }
                }
                break;
            case 17:
                ((jf8) obj).j1.start();
                break;
            case 18:
                ((qg8) obj).a.invalidate();
                break;
            case 19:
                pj4 pj4Var = ((kh8) obj).c.m0;
                if (pj4Var != null) {
                    pj4Var.b(false, true, false);
                    break;
                }
                break;
            case 20:
                mh8 mh8Var = (mh8) obj;
                mh8Var.r = false;
                mh8Var.invalidate();
                break;
            case 21:
                wh8 wh8Var = (wh8) ((ln0) obj).c;
                wh8Var.h0(wh8Var.Q.getSearchField());
                break;
            case 22:
                ((rh8) obj).a0.M.f();
                break;
            case 23:
                ((ql8) obj).invalidate();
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
                PhotoViewer photoViewer2 = (PhotoViewer) ((mi3) obj).b;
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
                gw1 gw1Var = ((hk8) obj).S2.k4;
                if (gw1Var != null && (ws1Var = gw1Var.a0) != null) {
                    ws1Var.n1();
                    break;
                }
                break;
            case 27:
                PhotoViewer photoViewer3 = (PhotoViewer) ((w88) ((x38) obj).b).c;
                photoViewer3.H2 = false;
                mpc mpcVar = photoViewer3.G2;
                if (mpcVar != null) {
                    mpcVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 28:
                PhotoViewer photoViewer4 = ((hj8) obj).a;
                photoViewer4.H2 = false;
                mpc mpcVar2 = photoViewer4.G2;
                if (mpcVar2 != null) {
                    mpcVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            default:
                PhotoViewer photoViewer5 = ((v) ((x38) obj).b).r;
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
