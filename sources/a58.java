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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
import org.telegram.ui.v;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a58(Object obj, byte b) {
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
        o0c P0;
        String[] strArr;
        SparseIntArray S0;
        int[] iArr;
        int i2;
        n0c i3;
        he8 he8Var;
        boolean z;
        Drawable drawable;
        int i4;
        ps1 ps1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c58) obj).c();
                break;
            case 1:
                hm8 hm8Var = ((u78) obj).b.a;
                if (hm8Var != null) {
                    hm8Var.A2();
                    break;
                }
                break;
            case 2:
                v78 v78Var = ((u78) obj).b;
                if (v78Var.d == null) {
                    v78Var.L = null;
                    break;
                } else {
                    int currentColor = v78Var.f.getCurrentColor();
                    v78Var.l(v78Var.b, false, false);
                    oy d = v78Var.d(v78Var.b, currentColor, new RectF(v78Var.h));
                    v78Var.b();
                    coa coaVar = v78Var.d;
                    RectF rectF = new RectF();
                    v78Var.h = rectF;
                    coaVar.a(rectF);
                    v78Var.p(v78Var.e(coaVar, currentColor, new RectF(v78Var.h)), false);
                    v78Var.p(d, false);
                    v78Var.e(coaVar, currentColor, null);
                    v78Var.d = null;
                    v78Var.J = 0.0f;
                    v78Var.L = null;
                    break;
                }
            case 3:
                ((PasscodeActivity) ((lm6) obj).n).w0();
                break;
            case 4:
                try {
                    ((g98) obj).d.N.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 5:
                ((PasskeysActivity) obj).a0();
                break;
            case 6:
                ((ua8) obj).a.finishFragment();
                break;
            case 7:
                dk.u0(((za8) obj).e.getParentActivity(), wi6.M0(2131743297, null), true);
                break;
            case 8:
                double currentTimeMillis = System.currentTimeMillis();
                fb8 fb8Var = (fb8) ((xz3) obj).b;
                double d2 = currentTimeMillis - fb8Var.H;
                fb8Var.H = currentTimeMillis;
                int i5 = (int) (fb8Var.F - d2);
                fb8Var.F = i5;
                if (i5 <= 1000) {
                    fb8Var.r.setVisibility(0);
                    fb8Var.n.setVisibility(8);
                    fb8Var.q();
                    break;
                }
                break;
            case 9:
                eb8 eb8Var = (eb8) obj;
                fb8 fb8Var2 = eb8Var.a;
                int i6 = fb8Var2.E;
                gb8 gb8Var = fb8Var2.s;
                ac acVar = fb8Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = fb8Var2.N;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(wi6.a0("CallText", null, 2131752576, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(wi6.a0("SmsText", null, 2131744850, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (gb8Var != null) {
                        gb8Var.c = 1.0f - (fb8Var2.E / fb8Var2.Q);
                        gb8Var.invalidate();
                        break;
                    }
                } else {
                    if (gb8Var != null) {
                        gb8Var.c = 1.0f;
                        gb8Var.invalidate();
                    }
                    fb8Var2.r();
                    int i11 = fb8Var2.M;
                    if (i11 == 3) {
                        bm.B3(false);
                        xw7.e().n(fb8Var2, xw7.p4);
                        fb8Var2.J = false;
                        fb8Var2.q();
                        fb8Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = fb8Var2.N;
                        if (i12 == 4) {
                            acVar.setText(wi6.M0(2131752572, null));
                        } else if (i12 == 2) {
                            acVar.setText(wi6.M0(2131745161, null));
                        } else if (i12 == 3) {
                            bm.C3(false);
                            xw7.e().n(fb8Var2, xw7.o4);
                            fb8Var2.J = false;
                            fb8Var2.q();
                            fb8Var2.s();
                            break;
                        }
                        fb8Var2.o();
                        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                        tLMethod_auth_resendCode.phone_number = fb8Var2.a;
                        tLMethod_auth_resendCode.phone_code_hash = fb8Var2.b;
                        i = ((e) fb8Var2.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_resendCode, new ef5(eb8Var, (byte) 16), 2);
                        break;
                    }
                }
                break;
            case 10:
                s11.u(((vc8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 11:
                p pVar = (p) ((en4) obj).b;
                pVar.i0();
                pVar.O0(true, false);
                pVar.K0(false);
                break;
            case 12:
                s11.u(((vc8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 13:
                oe8 oe8Var = (oe8) obj;
                oe8Var.T = !oe8Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (p0c.P0(string) == null || p0c.P0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (p0c.P0(string2) == null || !p0c.P0(string2).o()) {
                    string2 = "Dark Blue";
                }
                o0c o0cVar = p0c.I;
                if (string.equals(string2)) {
                    if (o0cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        P0 = !oe8Var.T ? p0c.P0(str2) : p0c.P0(str);
                        oe8Var.w.clear();
                        strArr = new String[1];
                        String str3 = P0.d;
                        S0 = str3 == null ? p0c.S0(null, str3, strArr) : p0c.S0(new File(P0.b), null, strArr);
                        iArr = p0c.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                oe8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < S0.size(); i2++) {
                            oe8Var.w.put(S0.keyAt(i2), S0.valueAt(i2));
                        }
                        i3 = P0.i(false);
                        if (i3 != null) {
                            i3.d(S0, oe8Var.w);
                        }
                        he8Var = oe8Var.h;
                        if (he8Var != null && he8Var.w != null) {
                            ko2 G = p0c.G(P0, oe8Var.w, strArr[0], 0, true);
                            ce8 ce8Var = oe8Var.h.w;
                            drawable = (BitmapDrawable) G.c;
                            if (drawable == null) {
                                drawable = (Drawable) G.b;
                            }
                            ce8Var.setOverrideBackground(drawable);
                        }
                        z = oe8Var.T;
                        if (oe8Var.b0 != z) {
                            oe8Var.b0 = z;
                            cd9 cd9Var = oe8Var.U;
                            cd9Var.L(z ? cd9Var.e[0] : 0);
                            cd9 cd9Var2 = oe8Var.U;
                            if (cd9Var2 != null) {
                                cd9Var2.start();
                            }
                        }
                        oe8Var.K0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!oe8Var.T) {
                }
                oe8Var.w.clear();
                strArr = new String[1];
                String str32 = P0.d;
                if (str32 == null) {
                }
                iArr = p0c.Zl;
                if (iArr != null) {
                }
                while (i2 < S0.size()) {
                }
                i3 = P0.i(false);
                if (i3 != null) {
                }
                he8Var = oe8Var.h;
                if (he8Var != null) {
                    ko2 G2 = p0c.G(P0, oe8Var.w, strArr[0], 0, true);
                    ce8 ce8Var2 = oe8Var.h.w;
                    drawable = (BitmapDrawable) G2.c;
                    if (drawable == null) {
                    }
                    ce8Var2.setOverrideBackground(drawable);
                }
                z = oe8Var.T;
                if (oe8Var.b0 != z) {
                }
                oe8Var.K0();
                break;
            case 14:
                fe8 fe8Var = (fe8) obj;
                he8 he8Var2 = fe8Var.c;
                ne8 ne8Var = he8Var2.F;
                oe8 oe8Var2 = he8Var2.q0;
                if (ne8Var != null && he8Var2.M.size() > 1) {
                    ne8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) he8Var2.N.get(1);
                    he8Var2.L = starGift;
                    wn9 wn9Var = he8Var2.K;
                    if (starGift == null) {
                        if (wn9Var != null) {
                            wn9Var.i();
                            he8Var2.K = null;
                        }
                    } else if (wn9Var == null || !wn9Var.k(starGift.id)) {
                        i4 = ((e) oe8Var2).currentAccount;
                        wn9 wn9Var2 = new wn9(i4, he8Var2.L.id, new qc7(fe8Var, (byte) 13));
                        wn9Var2.x = true;
                        he8Var2.K = wn9Var2;
                        wn9Var2.q(false);
                    }
                    he8Var2.e();
                    (oe8Var2.J.getCurrentPosition() == 1 ? oe8Var2.n : oe8Var2.h).d();
                    break;
                }
                break;
            case 15:
                ((zf8) obj).a.E0();
                break;
            case 16:
                vg8 vg8Var = ((cg8) obj).y;
                rg8 rg8Var = vg8Var.r1;
                if (rg8Var != null) {
                    if (!vg8Var.u1 && !vg8Var.v1 && !vg8Var.w1) {
                        qob qobVar = ((hob) rg8Var).d;
                        if (!qobVar.o0.getCurrentPeerView().T0(true) && !qobVar.o0.E(true)) {
                            qobVar.o(true);
                            break;
                        }
                    } else if (vg8Var.p1.e) {
                        ((pob) vg8Var.n2.c).loopBack();
                        break;
                    } else {
                        vg8Var.x0 = 0L;
                        break;
                    }
                }
                break;
            case 17:
                ((dh8) obj).j1.start();
                break;
            case 18:
                ((li8) obj).a.invalidate();
                break;
            case 19:
                oj4 oj4Var = ((fj8) obj).c.m0;
                if (oj4Var != null) {
                    oj4Var.b(false, true, false);
                    break;
                }
                break;
            case 20:
                hj8 hj8Var = (hj8) obj;
                hj8Var.r = false;
                hj8Var.invalidate();
                break;
            case 21:
                rj8 rj8Var = (rj8) ((jn0) obj).c;
                rj8Var.g0(rj8Var.Q.getSearchField());
                break;
            case 22:
                ((mj8) obj).a0.M.f();
                break;
            case 23:
                ((mn8) obj).invalidate();
                break;
            case 24:
                a01 a01Var = (a01) obj;
                PhotoViewer photoViewer = (PhotoViewer) a01Var.d;
                long j = a01Var.a;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.D1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = a01Var.a;
                    photoViewer.e8 = j2;
                    if (photoViewer.d8 != j2) {
                        photoViewer.d8 = -1L;
                    }
                }
                a01Var.c = null;
                break;
            case 25:
                PhotoViewer photoViewer2 = (PhotoViewer) ((li3) obj).b;
                ImageView imageView = photoViewer2.E3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.E3.getParent()).removeView(photoViewer2.E3);
                    if (photoViewer2.D3 != null) {
                        ImageView imageView2 = photoViewer2.E3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        bm.A2(photoViewer2.D3);
                        photoViewer2.D3 = null;
                    }
                    photoViewer2.E3 = null;
                    break;
                }
                break;
            case 26:
                zv1 zv1Var = ((dm8) obj).S2.k4;
                if (zv1Var != null && (ps1Var = zv1Var.b0) != null) {
                    ps1Var.o1();
                    break;
                }
                break;
            case 27:
                PhotoViewer photoViewer3 = (PhotoViewer) ((sa8) ((t58) obj).b).c;
                photoViewer3.H2 = false;
                ctc ctcVar = photoViewer3.G2;
                if (ctcVar != null) {
                    ctcVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 28:
                PhotoViewer photoViewer4 = ((dl8) obj).a;
                photoViewer4.H2 = false;
                ctc ctcVar2 = photoViewer4.G2;
                if (ctcVar2 != null) {
                    ctcVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            default:
                PhotoViewer photoViewer5 = ((v) ((t58) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.I1(true);
                break;
        }
    }
}
