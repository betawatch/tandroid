// default package

import android.content.SharedPreferences;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
import org.telegram.ui.v;
import org.telegram.ui.z;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02de A[LOOP:1: B:167:0x02d8->B:169:0x02de, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02a6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        kvb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i2;
        jvb i3;
        ia8 ia8Var;
        boolean z;
        Drawable drawable;
        int i4;
        ns1 ns1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((PasskeysActivity) obj).a0();
                break;
            case 1:
                ((v68) obj).a.finishFragment();
                break;
            case 2:
                rj.u0(((a78) obj).e.getParentActivity(), ag6.M0(2131743416, null), true);
                break;
            case 3:
                double currentTimeMillis = System.currentTimeMillis();
                g78 g78Var = (g78) ((az3) obj).b;
                double d = currentTimeMillis - g78Var.H;
                g78Var.H = currentTimeMillis;
                int i5 = (int) (g78Var.F - d);
                g78Var.F = i5;
                if (i5 <= 1000) {
                    g78Var.r.setVisibility(0);
                    g78Var.n.setVisibility(8);
                    g78Var.q();
                    break;
                }
                break;
            case 4:
                f78 f78Var = (f78) obj;
                g78 g78Var2 = f78Var.a;
                int i6 = g78Var2.E;
                h78 h78Var = g78Var2.s;
                xb xbVar = g78Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = g78Var2.N;
                    if (i10 == 4 || i10 == 3) {
                        xbVar.setText(ag6.a0("CallText", null, 2131752574, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        xbVar.setText(ag6.a0("SmsText", null, 2131744967, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (h78Var != null) {
                        h78Var.c = 1.0f - (g78Var2.E / g78Var2.Q);
                        h78Var.invalidate();
                        break;
                    }
                } else {
                    if (h78Var != null) {
                        h78Var.c = 1.0f;
                        h78Var.invalidate();
                    }
                    g78Var2.r();
                    int i11 = g78Var2.M;
                    if (i11 == 3) {
                        pl.z3(false);
                        rt7.e().n(g78Var2, rt7.m4);
                        g78Var2.J = false;
                        g78Var2.q();
                        g78Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = g78Var2.N;
                        if (i12 == 4) {
                            xbVar.setText(ag6.M0(2131752570, null));
                        } else if (i12 == 2) {
                            xbVar.setText(ag6.M0(2131745249, null));
                        } else if (i12 == 3) {
                            pl.A3(false);
                            rt7.e().n(g78Var2, rt7.l4);
                            g78Var2.J = false;
                            g78Var2.q();
                            g78Var2.s();
                            break;
                        }
                        g78Var2.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = g78Var2.a;
                        tL_auth_resendCode.phone_code_hash = g78Var2.b;
                        i = ((e) g78Var2.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new p55(f78Var, (byte) 19), 2);
                        break;
                    }
                }
                break;
            case 5:
                l11.u(((v88) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 6:
                p pVar = (p) ((or3) obj).a;
                pVar.i0();
                pVar.N0(true, false);
                pVar.J0(false);
                break;
            case 7:
                l11.u(((v88) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 8:
                pa8 pa8Var = (pa8) obj;
                pa8Var.T = !pa8Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (lvb.O0(string) == null || lvb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (lvb.O0(string2) == null || !lvb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                kvb kvbVar = lvb.I;
                if (string.equals(string2)) {
                    if (kvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !pa8Var.T ? lvb.O0(str2) : lvb.O0(str);
                        pa8Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? lvb.R0(null, str3, strArr) : lvb.R0(new File(O0.b), null, strArr);
                        iArr = lvb.hm;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                pa8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < R0.size(); i2++) {
                            pa8Var.w.put(R0.keyAt(i2), R0.valueAt(i2));
                        }
                        i3 = O0.i(false);
                        if (i3 != null) {
                            i3.d(R0, pa8Var.w);
                        }
                        ia8Var = pa8Var.h;
                        if (ia8Var != null && ia8Var.w != null) {
                            rn2 I = lvb.I(O0, pa8Var.w, strArr[0], 0, true);
                            da8 da8Var = pa8Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            da8Var.setOverrideBackground(drawable);
                        }
                        z = pa8Var.T;
                        if (pa8Var.b0 != z) {
                            pa8Var.b0 = z;
                            u89 u89Var = pa8Var.U;
                            u89Var.L(z ? u89Var.e[0] : 0);
                            u89 u89Var2 = pa8Var.U;
                            if (u89Var2 != null) {
                                u89Var2.start();
                            }
                        }
                        pa8Var.J0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!pa8Var.T) {
                }
                pa8Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = lvb.hm;
                if (iArr != null) {
                }
                while (i2 < R0.size()) {
                }
                i3 = O0.i(false);
                if (i3 != null) {
                }
                ia8Var = pa8Var.h;
                if (ia8Var != null) {
                    rn2 I2 = lvb.I(O0, pa8Var.w, strArr[0], 0, true);
                    da8 da8Var2 = pa8Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    da8Var2.setOverrideBackground(drawable);
                }
                z = pa8Var.T;
                if (pa8Var.b0 != z) {
                }
                pa8Var.J0();
                break;
            case 9:
                ga8 ga8Var = (ga8) obj;
                ia8 ia8Var2 = ga8Var.c;
                oa8 oa8Var = ia8Var2.F;
                pa8 pa8Var2 = ia8Var2.q0;
                if (oa8Var != null && ia8Var2.M.size() > 1) {
                    oa8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) ia8Var2.N.get(1);
                    ia8Var2.L = starGift;
                    vj9 vj9Var = ia8Var2.K;
                    if (starGift == null) {
                        if (vj9Var != null) {
                            vj9Var.i();
                            ia8Var2.K = null;
                        }
                    } else if (vj9Var == null || !vj9Var.b.contains(Long.valueOf(starGift.id))) {
                        i4 = ((e) pa8Var2).currentAccount;
                        vj9 vj9Var2 = new vj9(i4, ia8Var2.L.id, new wm7(ga8Var, (byte) 11));
                        vj9Var2.x = true;
                        ia8Var2.K = vj9Var2;
                        vj9Var2.o(false);
                    }
                    ia8Var2.e();
                    (pa8Var2.J.getCurrentPosition() == 1 ? pa8Var2.n : pa8Var2.h).d();
                    break;
                }
                break;
            case 10:
                ((zb8) obj).a.M0();
                break;
            case 11:
                wc8 wc8Var = ((dc8) obj).y;
                sc8 sc8Var = wc8Var.K1;
                if (sc8Var != null) {
                    if (!wc8Var.N1 && !wc8Var.O1 && !wc8Var.P1) {
                        ujb ujbVar = ((ljb) sc8Var).d;
                        if (!ujbVar.o0.getCurrentPeerView().b1(true) && !ujbVar.o0.E(true)) {
                            ujbVar.o(true);
                            break;
                        }
                    } else if (wc8Var.I1.e) {
                        ((tjb) wc8Var.G2.c).loopBack();
                        break;
                    } else {
                        wc8Var.Q0 = 0L;
                        break;
                    }
                }
                break;
            case 12:
                ((ed8) obj).j1.start();
                break;
            case 13:
                ((le8) obj).a.invalidate();
                break;
            case 14:
                vi4 vi4Var = ((gf8) obj).c.m0;
                if (vi4Var != null) {
                    vi4Var.b(false, true, false);
                    break;
                }
                break;
            case 15:
                if8 if8Var = (if8) obj;
                if8Var.r = false;
                if8Var.invalidate();
                break;
            case 16:
                sf8 sf8Var = (sf8) ((an0) obj).c;
                sf8Var.g0(sf8Var.Q.getSearchField());
                break;
            case 17:
                ((nf8) obj).t0.M.f();
                break;
            case 18:
                ((kj8) obj).invalidate();
                break;
            case 19:
                uz0 uz0Var = (uz0) obj;
                PhotoViewer photoViewer = (PhotoViewer) uz0Var.d;
                long j = uz0Var.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.C1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = uz0Var.a;
                    photoViewer.d8 = j2;
                    if (photoViewer.c8 != j2) {
                        photoViewer.c8 = -1L;
                    }
                }
                uz0Var.c = null;
                break;
            case 20:
                PhotoViewer photoViewer2 = (PhotoViewer) ((ph3) obj).b;
                ImageView imageView = photoViewer2.E3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.E3.getParent()).removeView(photoViewer2.E3);
                    if (photoViewer2.D3 != null) {
                        ImageView imageView2 = photoViewer2.E3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        pl.y2(photoViewer2.D3);
                        photoViewer2.D3 = null;
                    }
                    photoViewer2.E3 = null;
                    break;
                }
                break;
            case 21:
                bw1 bw1Var = ((di8) obj).S2.k4;
                if (bw1Var != null && (ns1Var = bw1Var.a0) != null) {
                    ns1Var.n1();
                    break;
                }
                break;
            case 22:
                PhotoViewer photoViewer3 = (PhotoViewer) ((v5) ((e58) obj).b).c;
                photoViewer3.H2 = false;
                bnc bncVar = photoViewer3.G2;
                if (bncVar != null) {
                    bncVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 23:
                PhotoViewer photoViewer4 = ((dh8) obj).a;
                photoViewer4.H2 = false;
                bnc bncVar2 = photoViewer4.G2;
                if (bncVar2 != null) {
                    bncVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            case 24:
                PhotoViewer photoViewer5 = ((v) ((e58) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
            case 25:
                PhotoViewer photoViewer6 = ((gi8) obj).b;
                Runnable runnable2 = photoViewer6.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.o4 = null;
                    break;
                }
                break;
            case 26:
                ((fj8) obj).y.e(true);
                break;
            case 27:
                ((jj8) obj).d = true;
                break;
            case 28:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int D = xq8.D(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i14 = D + (!photoViewer7.s ? pl.m : 0);
                if (i14 != layoutParams.topMargin) {
                    layoutParams.topMargin = i14;
                    photoViewer7.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int D2 = xq8.D(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i15 = D2 + (photoViewer8.s ? 0 : pl.m);
                if (layoutParams2.topMargin != i15) {
                    layoutParams2.topMargin = i15;
                    photoViewer8.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            default:
                ((wj8) obj).h = null;
                break;
        }
    }
}
