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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j28(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0239 A[LOOP:1: B:136:0x0233->B:138:0x0239, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0201  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        fyb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i2;
        eyb i3;
        tc8 tc8Var;
        boolean z;
        Drawable drawable;
        int i4;
        ws1 ws1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m28 m28Var = (m28) obj;
                m28Var.a.h3.O(true);
                m28Var.b0(true);
                break;
            case 1:
                ((n38) obj).c();
                break;
            case 2:
                lv8 lv8Var = ((d68) obj).b.a;
                if (lv8Var != null) {
                    lv8Var.o2();
                    break;
                }
                break;
            case 3:
                e68 e68Var = ((d68) obj).b;
                if (e68Var.d == null) {
                    e68Var.L = null;
                    break;
                } else {
                    int currentColor = e68Var.f.getCurrentColor();
                    e68Var.l(e68Var.b, false, false);
                    oy d = e68Var.d(e68Var.b, currentColor, new RectF(e68Var.h));
                    e68Var.b();
                    ema emaVar = e68Var.d;
                    RectF rectF = new RectF();
                    e68Var.h = rectF;
                    emaVar.a(rectF);
                    e68Var.p(e68Var.e(emaVar, currentColor, new RectF(e68Var.h)), false);
                    e68Var.p(d, false);
                    e68Var.e(emaVar, currentColor, null);
                    e68Var.d = null;
                    e68Var.J = 0.0f;
                    e68Var.L = null;
                    break;
                }
            case 4:
                ((PasscodeActivity) ((yl6) obj).n).w0();
                break;
            case 5:
                try {
                    ((p78) obj).d.N.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 6:
                ((PasskeysActivity) obj).b0();
                break;
            case 7:
                ((f98) obj).a.finishFragment();
                break;
            case 8:
                dk.u0(((k98) obj).e.getParentActivity(), ki6.M0(2131743378, null), true);
                break;
            case 9:
                double currentTimeMillis = System.currentTimeMillis();
                q98 q98Var = (q98) ((xz3) obj).b;
                double d2 = currentTimeMillis - q98Var.H;
                q98Var.H = currentTimeMillis;
                int i5 = (int) (q98Var.F - d2);
                q98Var.F = i5;
                if (i5 <= 1000) {
                    q98Var.r.setVisibility(0);
                    q98Var.n.setVisibility(8);
                    q98Var.q();
                    break;
                }
                break;
            case 10:
                p98 p98Var = (p98) obj;
                q98 q98Var2 = p98Var.a;
                int i6 = q98Var2.E;
                r98 r98Var = q98Var2.s;
                ac acVar = q98Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = q98Var2.N;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(ki6.a0("CallText", null, 2131752576, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(ki6.a0("SmsText", null, 2131744929, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (r98Var != null) {
                        r98Var.c = 1.0f - (q98Var2.E / q98Var2.Q);
                        r98Var.invalidate();
                        break;
                    }
                } else {
                    if (r98Var != null) {
                        r98Var.c = 1.0f;
                        r98Var.invalidate();
                    }
                    q98Var2.r();
                    int i11 = q98Var2.M;
                    if (i11 == 3) {
                        bm.A3(false);
                        uv7.e().n(q98Var2, uv7.m4);
                        q98Var2.J = false;
                        q98Var2.q();
                        q98Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = q98Var2.N;
                        if (i12 == 4) {
                            acVar.setText(ki6.M0(2131752572, null));
                        } else if (i12 == 2) {
                            acVar.setText(ki6.M0(2131745211, null));
                        } else if (i12 == 3) {
                            bm.B3(false);
                            uv7.e().n(q98Var2, uv7.l4);
                            q98Var2.J = false;
                            q98Var2.q();
                            q98Var2.s();
                            break;
                        }
                        q98Var2.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = q98Var2.a;
                        tL_auth_resendCode.phone_code_hash = q98Var2.b;
                        i = ((e) q98Var2.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new u75(p98Var, (byte) 18), 2);
                        break;
                    }
                }
                break;
            case 11:
                v11.u(((gb8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 12:
                p pVar = (p) ((pd3) obj).b;
                pVar.j0();
                pVar.O0(true, false);
                pVar.K0(false);
                break;
            case 13:
                v11.u(((gb8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 14:
                ad8 ad8Var = (ad8) obj;
                ad8Var.T = !ad8Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (gyb.O0(string) == null || gyb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (gyb.O0(string2) == null || !gyb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                fyb fybVar = gyb.I;
                if (string.equals(string2)) {
                    if (fybVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !ad8Var.T ? gyb.O0(str2) : gyb.O0(str);
                        ad8Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? gyb.R0(null, str3, strArr) : gyb.R0(new File(O0.b), null, strArr);
                        iArr = gyb.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                ad8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < R0.size(); i2++) {
                            ad8Var.w.put(R0.keyAt(i2), R0.valueAt(i2));
                        }
                        i3 = O0.i(false);
                        if (i3 != null) {
                            i3.d(R0, ad8Var.w);
                        }
                        tc8Var = ad8Var.h;
                        if (tc8Var != null && tc8Var.w != null) {
                            mo2 F = gyb.F(O0, ad8Var.w, strArr[0], 0, true);
                            oc8 oc8Var = ad8Var.h.w;
                            drawable = (BitmapDrawable) F.c;
                            if (drawable == null) {
                                drawable = (Drawable) F.b;
                            }
                            oc8Var.setOverrideBackground(drawable);
                        }
                        z = ad8Var.T;
                        if (ad8Var.b0 != z) {
                            ad8Var.b0 = z;
                            gb9 gb9Var = ad8Var.U;
                            gb9Var.L(z ? gb9Var.e[0] : 0);
                            gb9 gb9Var2 = ad8Var.U;
                            if (gb9Var2 != null) {
                                gb9Var2.start();
                            }
                        }
                        ad8Var.K0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!ad8Var.T) {
                }
                ad8Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = gyb.Zl;
                if (iArr != null) {
                }
                while (i2 < R0.size()) {
                }
                i3 = O0.i(false);
                if (i3 != null) {
                }
                tc8Var = ad8Var.h;
                if (tc8Var != null) {
                    mo2 F2 = gyb.F(O0, ad8Var.w, strArr[0], 0, true);
                    oc8 oc8Var2 = ad8Var.h.w;
                    drawable = (BitmapDrawable) F2.c;
                    if (drawable == null) {
                    }
                    oc8Var2.setOverrideBackground(drawable);
                }
                z = ad8Var.T;
                if (ad8Var.b0 != z) {
                }
                ad8Var.K0();
                break;
            case 15:
                rc8 rc8Var = (rc8) obj;
                tc8 tc8Var2 = rc8Var.c;
                zc8 zc8Var = tc8Var2.F;
                ad8 ad8Var2 = tc8Var2.q0;
                if (zc8Var != null && tc8Var2.M.size() > 1) {
                    zc8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) tc8Var2.N.get(1);
                    tc8Var2.L = starGift;
                    am9 am9Var = tc8Var2.K;
                    if (starGift == null) {
                        if (am9Var != null) {
                            am9Var.i();
                            tc8Var2.K = null;
                        }
                    } else if (am9Var == null || !am9Var.k(starGift.id)) {
                        i4 = ((e) ad8Var2).currentAccount;
                        am9 am9Var2 = new am9(i4, tc8Var2.L.id, new ob7(rc8Var, (byte) 13));
                        am9Var2.w = true;
                        tc8Var2.K = am9Var2;
                        am9Var2.q(false);
                    }
                    tc8Var2.e();
                    (ad8Var2.J.getCurrentPosition() == 1 ? ad8Var2.n : ad8Var2.h).d();
                    break;
                }
                break;
            case 16:
                ((ke8) obj).a.E0();
                break;
            case 17:
                hf8 hf8Var = ((ne8) obj).y;
                df8 df8Var = hf8Var.r1;
                if (df8Var != null) {
                    if (!hf8Var.u1 && !hf8Var.v1 && !hf8Var.w1) {
                        smb smbVar = ((jmb) df8Var).d;
                        if (!smbVar.o0.getCurrentPeerView().T0(true) && !smbVar.o0.E(true)) {
                            smbVar.o(true);
                            break;
                        }
                    } else if (hf8Var.p1.e) {
                        ((rmb) hf8Var.n2.c).loopBack();
                        break;
                    } else {
                        hf8Var.x0 = 0L;
                        break;
                    }
                }
                break;
            case 18:
                ((pf8) obj).j1.start();
                break;
            case 19:
                ((wg8) obj).a.invalidate();
                break;
            case 20:
                sj4 sj4Var = ((qh8) obj).c.m0;
                if (sj4Var != null) {
                    sj4Var.b(false, true, false);
                    break;
                }
                break;
            case 21:
                sh8 sh8Var = (sh8) obj;
                sh8Var.r = false;
                sh8Var.invalidate();
                break;
            case 22:
                ci8 ci8Var = (ci8) ((ln0) obj).c;
                ci8Var.h0(ci8Var.Q.getSearchField());
                break;
            case 23:
                ((xh8) obj).a0.M.f();
                break;
            case 24:
                ((wl8) obj).invalidate();
                break;
            case 25:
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
            case 26:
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
            case 27:
                gw1 gw1Var = ((nk8) obj).S2.k4;
                if (gw1Var != null && (ws1Var = gw1Var.a0) != null) {
                    ws1Var.n1();
                    break;
                }
                break;
            case 28:
                PhotoViewer photoViewer3 = (PhotoViewer) ((c98) ((e48) obj).b).c;
                photoViewer3.H2 = false;
                xpc xpcVar = photoViewer3.G2;
                if (xpcVar != null) {
                    xpcVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            default:
                PhotoViewer photoViewer4 = ((nj8) obj).a;
                photoViewer4.H2 = false;
                xpc xpcVar2 = photoViewer4.G2;
                if (xpcVar2 != null) {
                    xpcVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
        }
    }
}
