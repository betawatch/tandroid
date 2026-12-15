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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i38(Object obj, byte b) {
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
        byb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i2;
        ayb i3;
        qc8 qc8Var;
        boolean z;
        Drawable drawable;
        int i4;
        ws1 ws1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((k38) obj).c();
                break;
            case 1:
                iv8 iv8Var = ((a68) obj).b.a;
                if (iv8Var != null) {
                    iv8Var.o2();
                    break;
                }
                break;
            case 2:
                b68 b68Var = ((a68) obj).b;
                if (b68Var.d == null) {
                    b68Var.L = null;
                    break;
                } else {
                    int currentColor = b68Var.f.getCurrentColor();
                    b68Var.l(b68Var.b, false, false);
                    oy d = b68Var.d(b68Var.b, currentColor, new RectF(b68Var.h));
                    b68Var.b();
                    bma bmaVar = b68Var.d;
                    RectF rectF = new RectF();
                    b68Var.h = rectF;
                    bmaVar.a(rectF);
                    b68Var.p(b68Var.e(bmaVar, currentColor, new RectF(b68Var.h)), false);
                    b68Var.p(d, false);
                    b68Var.e(bmaVar, currentColor, null);
                    b68Var.d = null;
                    b68Var.J = 0.0f;
                    b68Var.L = null;
                    break;
                }
            case 3:
                ((PasscodeActivity) ((vl6) obj).n).w0();
                break;
            case 4:
                try {
                    ((m78) obj).d.N.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 5:
                ((PasskeysActivity) obj).b0();
                break;
            case 6:
                ((c98) obj).a.finishFragment();
                break;
            case 7:
                dk.u0(((h98) obj).e.getParentActivity(), hi6.M0(2131743378, null), true);
                break;
            case 8:
                double currentTimeMillis = System.currentTimeMillis();
                n98 n98Var = (n98) ((wz3) obj).b;
                double d2 = currentTimeMillis - n98Var.H;
                n98Var.H = currentTimeMillis;
                int i5 = (int) (n98Var.F - d2);
                n98Var.F = i5;
                if (i5 <= 1000) {
                    n98Var.r.setVisibility(0);
                    n98Var.n.setVisibility(8);
                    n98Var.q();
                    break;
                }
                break;
            case 9:
                m98 m98Var = (m98) obj;
                n98 n98Var2 = m98Var.a;
                int i6 = n98Var2.E;
                o98 o98Var = n98Var2.s;
                ac acVar = n98Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = n98Var2.N;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(hi6.a0("CallText", null, 2131752576, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(hi6.a0("SmsText", null, 2131744929, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (o98Var != null) {
                        o98Var.c = 1.0f - (n98Var2.E / n98Var2.Q);
                        o98Var.invalidate();
                        break;
                    }
                } else {
                    if (o98Var != null) {
                        o98Var.c = 1.0f;
                        o98Var.invalidate();
                    }
                    n98Var2.r();
                    int i11 = n98Var2.M;
                    if (i11 == 3) {
                        bm.A3(false);
                        rv7.e().n(n98Var2, rv7.m4);
                        n98Var2.J = false;
                        n98Var2.q();
                        n98Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = n98Var2.N;
                        if (i12 == 4) {
                            acVar.setText(hi6.M0(2131752572, null));
                        } else if (i12 == 2) {
                            acVar.setText(hi6.M0(2131745211, null));
                        } else if (i12 == 3) {
                            bm.B3(false);
                            rv7.e().n(n98Var2, rv7.l4);
                            n98Var2.J = false;
                            n98Var2.q();
                            n98Var2.s();
                            break;
                        }
                        n98Var2.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = n98Var2.a;
                        tL_auth_resendCode.phone_code_hash = n98Var2.b;
                        i = ((e) n98Var2.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new r75(m98Var, (byte) 18), 2);
                        break;
                    }
                }
                break;
            case 10:
                v11.u(((db8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 11:
                p pVar = (p) ((pd3) obj).b;
                pVar.j0();
                pVar.O0(true, false);
                pVar.K0(false);
                break;
            case 12:
                v11.u(((db8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 13:
                xc8 xc8Var = (xc8) obj;
                xc8Var.T = !xc8Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (cyb.O0(string) == null || cyb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (cyb.O0(string2) == null || !cyb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                byb bybVar = cyb.I;
                if (string.equals(string2)) {
                    if (bybVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !xc8Var.T ? cyb.O0(str2) : cyb.O0(str);
                        xc8Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? cyb.R0(null, str3, strArr) : cyb.R0(new File(O0.b), null, strArr);
                        iArr = cyb.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                xc8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < R0.size(); i2++) {
                            xc8Var.w.put(R0.keyAt(i2), R0.valueAt(i2));
                        }
                        i3 = O0.i(false);
                        if (i3 != null) {
                            i3.d(R0, xc8Var.w);
                        }
                        qc8Var = xc8Var.h;
                        if (qc8Var != null && qc8Var.w != null) {
                            mo2 F = cyb.F(O0, xc8Var.w, strArr[0], 0, true);
                            lc8 lc8Var = xc8Var.h.w;
                            drawable = (BitmapDrawable) F.c;
                            if (drawable == null) {
                                drawable = (Drawable) F.b;
                            }
                            lc8Var.setOverrideBackground(drawable);
                        }
                        z = xc8Var.T;
                        if (xc8Var.b0 != z) {
                            xc8Var.b0 = z;
                            db9 db9Var = xc8Var.U;
                            db9Var.L(z ? db9Var.e[0] : 0);
                            db9 db9Var2 = xc8Var.U;
                            if (db9Var2 != null) {
                                db9Var2.start();
                            }
                        }
                        xc8Var.K0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!xc8Var.T) {
                }
                xc8Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = cyb.Zl;
                if (iArr != null) {
                }
                while (i2 < R0.size()) {
                }
                i3 = O0.i(false);
                if (i3 != null) {
                }
                qc8Var = xc8Var.h;
                if (qc8Var != null) {
                    mo2 F2 = cyb.F(O0, xc8Var.w, strArr[0], 0, true);
                    lc8 lc8Var2 = xc8Var.h.w;
                    drawable = (BitmapDrawable) F2.c;
                    if (drawable == null) {
                    }
                    lc8Var2.setOverrideBackground(drawable);
                }
                z = xc8Var.T;
                if (xc8Var.b0 != z) {
                }
                xc8Var.K0();
                break;
            case 14:
                oc8 oc8Var = (oc8) obj;
                qc8 qc8Var2 = oc8Var.c;
                wc8 wc8Var = qc8Var2.F;
                xc8 xc8Var2 = qc8Var2.q0;
                if (wc8Var != null && qc8Var2.M.size() > 1) {
                    wc8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) qc8Var2.N.get(1);
                    qc8Var2.L = starGift;
                    xl9 xl9Var = qc8Var2.K;
                    if (starGift == null) {
                        if (xl9Var != null) {
                            xl9Var.i();
                            qc8Var2.K = null;
                        }
                    } else if (xl9Var == null || !xl9Var.k(starGift.id)) {
                        i4 = ((e) xc8Var2).currentAccount;
                        xl9 xl9Var2 = new xl9(i4, qc8Var2.L.id, new lb7(oc8Var, (byte) 13));
                        xl9Var2.w = true;
                        qc8Var2.K = xl9Var2;
                        xl9Var2.q(false);
                    }
                    qc8Var2.e();
                    (xc8Var2.J.getCurrentPosition() == 1 ? xc8Var2.n : xc8Var2.h).d();
                    break;
                }
                break;
            case 15:
                ((he8) obj).a.E0();
                break;
            case 16:
                ef8 ef8Var = ((ke8) obj).y;
                af8 af8Var = ef8Var.r1;
                if (af8Var != null) {
                    if (!ef8Var.u1 && !ef8Var.v1 && !ef8Var.w1) {
                        nmb nmbVar = ((emb) af8Var).d;
                        if (!nmbVar.o0.getCurrentPeerView().T0(true) && !nmbVar.o0.E(true)) {
                            nmbVar.o(true);
                            break;
                        }
                    } else if (ef8Var.p1.e) {
                        ((mmb) ef8Var.n2.c).loopBack();
                        break;
                    } else {
                        ef8Var.x0 = 0L;
                        break;
                    }
                }
                break;
            case 17:
                ((mf8) obj).j1.start();
                break;
            case 18:
                ((tg8) obj).a.invalidate();
                break;
            case 19:
                rj4 rj4Var = ((nh8) obj).c.m0;
                if (rj4Var != null) {
                    rj4Var.b(false, true, false);
                    break;
                }
                break;
            case 20:
                ph8 ph8Var = (ph8) obj;
                ph8Var.r = false;
                ph8Var.invalidate();
                break;
            case 21:
                zh8 zh8Var = (zh8) ((ln0) obj).c;
                zh8Var.h0(zh8Var.Q.getSearchField());
                break;
            case 22:
                ((uh8) obj).a0.M.f();
                break;
            case 23:
                ((tl8) obj).invalidate();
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
                gw1 gw1Var = ((kk8) obj).S2.k4;
                if (gw1Var != null && (ws1Var = gw1Var.a0) != null) {
                    ws1Var.n1();
                    break;
                }
                break;
            case 27:
                PhotoViewer photoViewer3 = (PhotoViewer) ((z88) ((b48) obj).b).c;
                photoViewer3.H2 = false;
                tpc tpcVar = photoViewer3.G2;
                if (tpcVar != null) {
                    tpcVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 28:
                PhotoViewer photoViewer4 = ((kj8) obj).a;
                photoViewer4.H2 = false;
                tpc tpcVar2 = photoViewer4.G2;
                if (tpcVar2 != null) {
                    tpcVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            default:
                PhotoViewer photoViewer5 = ((v) ((b48) obj).b).r;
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
