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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02da A[LOOP:1: B:165:0x02d4->B:167:0x02da, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02a2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        rvb P0;
        String[] strArr;
        SparseIntArray S0;
        int[] iArr;
        int i2;
        qvb i3;
        pa8 pa8Var;
        boolean z;
        Drawable drawable;
        int i4;
        ts1 ts1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    ((o58) obj).d.N.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                ((PasskeysActivity) obj).a0();
                break;
            case 2:
                ((c78) obj).a.finishFragment();
                break;
            case 3:
                xj.u0(((h78) obj).e.getParentActivity(), fg6.M0(2131743417, null), true);
                break;
            case 4:
                double currentTimeMillis = System.currentTimeMillis();
                n78 n78Var = (n78) ((ez3) obj).b;
                double d = currentTimeMillis - n78Var.H;
                n78Var.H = currentTimeMillis;
                int i5 = (int) (n78Var.F - d);
                n78Var.F = i5;
                if (i5 <= 1000) {
                    n78Var.r.setVisibility(0);
                    n78Var.n.setVisibility(8);
                    n78Var.q();
                    break;
                }
                break;
            case 5:
                m78 m78Var = (m78) obj;
                n78 n78Var2 = m78Var.a;
                int i6 = n78Var2.E;
                o78 o78Var = n78Var2.s;
                zb zbVar = n78Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = n78Var2.N;
                    if (i10 == 4 || i10 == 3) {
                        zbVar.setText(fg6.a0("CallText", null, 2131752575, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        zbVar.setText(fg6.a0("SmsText", null, 2131744968, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (o78Var != null) {
                        o78Var.c = 1.0f - (n78Var2.E / n78Var2.Q);
                        o78Var.invalidate();
                        break;
                    }
                } else {
                    if (o78Var != null) {
                        o78Var.c = 1.0f;
                        o78Var.invalidate();
                    }
                    n78Var2.r();
                    int i11 = n78Var2.M;
                    if (i11 == 3) {
                        ul.z3(false);
                        yt7.e().n(n78Var2, yt7.m4);
                        n78Var2.J = false;
                        n78Var2.q();
                        n78Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = n78Var2.N;
                        if (i12 == 4) {
                            zbVar.setText(fg6.M0(2131752571, null));
                        } else if (i12 == 2) {
                            zbVar.setText(fg6.M0(2131745250, null));
                        } else if (i12 == 3) {
                            ul.A3(false);
                            yt7.e().n(n78Var2, yt7.l4);
                            n78Var2.J = false;
                            n78Var2.q();
                            n78Var2.s();
                            break;
                        }
                        n78Var2.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = n78Var2.a;
                        tL_auth_resendCode.phone_code_hash = n78Var2.b;
                        i = ((e) n78Var2.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new v55(m78Var, (byte) 18), 2);
                        break;
                    }
                }
                break;
            case 6:
                q11.u(((c98) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 7:
                p pVar = (p) ((ad3) obj).b;
                pVar.i0();
                pVar.N0(true, false);
                pVar.J0(false);
                break;
            case 8:
                q11.u(((c98) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 9:
                wa8 wa8Var = (wa8) obj;
                wa8Var.T = !wa8Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (svb.P0(string) == null || svb.P0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (svb.P0(string2) == null || !svb.P0(string2).o()) {
                    string2 = "Dark Blue";
                }
                rvb rvbVar = svb.I;
                if (string.equals(string2)) {
                    if (rvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        P0 = !wa8Var.T ? svb.P0(str2) : svb.P0(str);
                        wa8Var.w.clear();
                        strArr = new String[1];
                        String str3 = P0.d;
                        S0 = str3 == null ? svb.S0(null, str3, strArr) : svb.S0(new File(P0.b), null, strArr);
                        iArr = svb.fm;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                wa8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < S0.size(); i2++) {
                            wa8Var.w.put(S0.keyAt(i2), S0.valueAt(i2));
                        }
                        i3 = P0.i(false);
                        if (i3 != null) {
                            i3.d(S0, wa8Var.w);
                        }
                        pa8Var = wa8Var.h;
                        if (pa8Var != null && pa8Var.w != null) {
                            vn2 I = svb.I(P0, wa8Var.w, strArr[0], 0, true);
                            ka8 ka8Var = wa8Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            ka8Var.setOverrideBackground(drawable);
                        }
                        z = wa8Var.T;
                        if (wa8Var.b0 != z) {
                            wa8Var.b0 = z;
                            d99 d99Var = wa8Var.U;
                            d99Var.L(z ? d99Var.e[0] : 0);
                            d99 d99Var2 = wa8Var.U;
                            if (d99Var2 != null) {
                                d99Var2.start();
                            }
                        }
                        wa8Var.J0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!wa8Var.T) {
                }
                wa8Var.w.clear();
                strArr = new String[1];
                String str32 = P0.d;
                if (str32 == null) {
                }
                iArr = svb.fm;
                if (iArr != null) {
                }
                while (i2 < S0.size()) {
                }
                i3 = P0.i(false);
                if (i3 != null) {
                }
                pa8Var = wa8Var.h;
                if (pa8Var != null) {
                    vn2 I2 = svb.I(P0, wa8Var.w, strArr[0], 0, true);
                    ka8 ka8Var2 = wa8Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    ka8Var2.setOverrideBackground(drawable);
                }
                z = wa8Var.T;
                if (wa8Var.b0 != z) {
                }
                wa8Var.J0();
                break;
            case 10:
                na8 na8Var = (na8) obj;
                pa8 pa8Var2 = na8Var.c;
                va8 va8Var = pa8Var2.F;
                wa8 wa8Var2 = pa8Var2.q0;
                if (va8Var != null && pa8Var2.M.size() > 1) {
                    va8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) pa8Var2.N.get(1);
                    pa8Var2.L = starGift;
                    gk9 gk9Var = pa8Var2.K;
                    if (starGift == null) {
                        if (gk9Var != null) {
                            gk9Var.i();
                            pa8Var2.K = null;
                        }
                    } else if (gk9Var == null || !gk9Var.b.contains(Long.valueOf(starGift.id))) {
                        i4 = ((e) wa8Var2).currentAccount;
                        gk9 gk9Var2 = new gk9(i4, pa8Var2.L.id, new cn7(na8Var, (byte) 11));
                        gk9Var2.x = true;
                        pa8Var2.K = gk9Var2;
                        gk9Var2.o(false);
                    }
                    pa8Var2.e();
                    (wa8Var2.J.getCurrentPosition() == 1 ? wa8Var2.n : wa8Var2.h).d();
                    break;
                }
                break;
            case 11:
                ((gc8) obj).a.E0();
                break;
            case 12:
                dd8 dd8Var = ((kc8) obj).y;
                zc8 zc8Var = dd8Var.q1;
                if (zc8Var != null) {
                    if (!dd8Var.t1 && !dd8Var.u1 && !dd8Var.v1) {
                        dkb dkbVar = ((ujb) zc8Var).d;
                        if (!dkbVar.o0.getCurrentPeerView().T0(true) && !dkbVar.o0.E(true)) {
                            dkbVar.o(true);
                            break;
                        }
                    } else if (dd8Var.o1.e) {
                        ((ckb) dd8Var.m2.c).loopBack();
                        break;
                    } else {
                        dd8Var.w0 = 0L;
                        break;
                    }
                }
                break;
            case 13:
                ((ld8) obj).j1.start();
                break;
            case 14:
                ((se8) obj).a.invalidate();
                break;
            case 15:
                zi4 zi4Var = ((nf8) obj).c.m0;
                if (zi4Var != null) {
                    zi4Var.b(false, true, false);
                    break;
                }
                break;
            case 16:
                pf8 pf8Var = (pf8) obj;
                pf8Var.r = false;
                pf8Var.invalidate();
                break;
            case 17:
                zf8 zf8Var = (zf8) ((fn0) obj).c;
                zf8Var.g0(zf8Var.Q.getSearchField());
                break;
            case 18:
                ((uf8) obj).W.M.f();
                break;
            case 19:
                ((sj8) obj).invalidate();
                break;
            case 20:
                zz0 zz0Var = (zz0) obj;
                PhotoViewer photoViewer = (PhotoViewer) zz0Var.d;
                long j = zz0Var.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.C1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = zz0Var.a;
                    photoViewer.d8 = j2;
                    if (photoViewer.c8 != j2) {
                        photoViewer.c8 = -1L;
                    }
                }
                zz0Var.c = null;
                break;
            case 21:
                PhotoViewer photoViewer2 = (PhotoViewer) ((vh3) obj).b;
                ImageView imageView = photoViewer2.E3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.E3.getParent()).removeView(photoViewer2.E3);
                    if (photoViewer2.D3 != null) {
                        ImageView imageView2 = photoViewer2.E3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        ul.y2(photoViewer2.D3);
                        photoViewer2.D3 = null;
                    }
                    photoViewer2.E3 = null;
                    break;
                }
                break;
            case 22:
                gw1 gw1Var = ((ki8) obj).S2.k4;
                if (gw1Var != null && (ts1Var = gw1Var.a0) != null) {
                    ts1Var.n1();
                    break;
                }
                break;
            case 23:
                PhotoViewer photoViewer3 = (PhotoViewer) ((li8) ((m58) obj).b).c;
                photoViewer3.H2 = false;
                inc incVar = photoViewer3.G2;
                if (incVar != null) {
                    incVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 24:
                PhotoViewer photoViewer4 = ((kh8) obj).a;
                photoViewer4.H2 = false;
                inc incVar2 = photoViewer4.G2;
                if (incVar2 != null) {
                    incVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            case 25:
                PhotoViewer photoViewer5 = ((v) ((m58) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
            case 26:
                PhotoViewer photoViewer6 = ((oi8) obj).b;
                Runnable runnable2 = photoViewer6.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.o4 = null;
                    break;
                }
                break;
            case 27:
                ((nj8) obj).y.e(true);
                break;
            case 28:
                ((rj8) obj).d = true;
                break;
            default:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = er8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i14 = E + (!photoViewer7.s ? ul.m : 0);
                if (i14 != layoutParams.topMargin) {
                    layoutParams.topMargin = i14;
                    photoViewer7.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int E2 = er8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i15 = E2 + (photoViewer8.s ? 0 : ul.m);
                if (layoutParams2.topMargin != i15) {
                    layoutParams2.topMargin = i15;
                    photoViewer8.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
        }
    }
}
