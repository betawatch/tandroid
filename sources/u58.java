// default package

import android.content.SharedPreferences;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
import org.telegram.ui.v;
import org.telegram.ui.z;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0352 A[LOOP:2: B:211:0x034c->B:213:0x0352, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x031a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        vtb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i2;
        utb i3;
        z88 z88Var;
        boolean z;
        Drawable drawable;
        int i4;
        ns1 ns1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v58 v58Var = (v58) obj;
                w58 w58Var = v58Var.a;
                int i5 = w58Var.E;
                x58 x58Var = w58Var.s;
                xb xbVar = w58Var.n;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    int i9 = w58Var.N;
                    if (i9 == 4 || i9 == 3) {
                        xbVar.setText(of6.a0("CallText", null, 2131752574, Integer.valueOf(i7), Integer.valueOf(i8)));
                    } else if (i9 == 2) {
                        xbVar.setText(of6.a0("SmsText", null, 2131745010, Integer.valueOf(i7), Integer.valueOf(i8)));
                    }
                    if (x58Var != null) {
                        x58Var.c = 1.0f - (w58Var.E / w58Var.Q);
                        x58Var.invalidate();
                        break;
                    }
                } else {
                    if (x58Var != null) {
                        x58Var.c = 1.0f;
                        x58Var.invalidate();
                    }
                    w58Var.r();
                    int i10 = w58Var.M;
                    if (i10 == 3) {
                        ol.y3(false);
                        ds7.e().n(w58Var, ds7.k4);
                        w58Var.J = false;
                        w58Var.q();
                        w58Var.s();
                        break;
                    } else if (i10 == 2 || i10 == 4) {
                        int i11 = w58Var.N;
                        if (i11 == 4) {
                            xbVar.setText(of6.M0(2131752570, null));
                        } else if (i11 == 2) {
                            xbVar.setText(of6.M0(2131745292, null));
                        } else if (i11 == 3) {
                            ol.z3(false);
                            ds7.e().n(w58Var, ds7.j4);
                            w58Var.J = false;
                            w58Var.q();
                            w58Var.s();
                            break;
                        }
                        w58Var.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = w58Var.a;
                        tL_auth_resendCode.phone_code_hash = w58Var.b;
                        i = ((e) w58Var.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new f55(v58Var, (byte) 17), 2);
                        break;
                    }
                }
                break;
            case 1:
                k11.u(((m78) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 2:
                p pVar = (p) ((zo3) obj).b;
                pVar.i0();
                pVar.N0(true, false);
                pVar.J0(false);
                break;
            case 3:
                k11.u(((m78) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 4:
                g98 g98Var = (g98) obj;
                g98Var.T = !g98Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (wtb.O0(string) == null || wtb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (wtb.O0(string2) == null || !wtb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                vtb vtbVar = wtb.I;
                if (string.equals(string2)) {
                    if (vtbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !g98Var.T ? wtb.O0(str2) : wtb.O0(str);
                        g98Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? wtb.R0(null, str3, strArr) : wtb.R0(new File(O0.b), null, strArr);
                        iArr = wtb.hm;
                        if (iArr != null) {
                            for (int i12 = 0; i12 < iArr.length; i12++) {
                                g98Var.w.put(i12, iArr[i12]);
                            }
                        }
                        for (i2 = 0; i2 < R0.size(); i2++) {
                            g98Var.w.put(R0.keyAt(i2), R0.valueAt(i2));
                        }
                        i3 = O0.i(false);
                        if (i3 != null) {
                            i3.d(R0, g98Var.w);
                        }
                        z88Var = g98Var.h;
                        if (z88Var != null && z88Var.w != null) {
                            rn2 I = wtb.I(O0, g98Var.w, strArr[0], 0, true);
                            u88 u88Var = g98Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            u88Var.setOverrideBackground(drawable);
                        }
                        z = g98Var.T;
                        if (g98Var.b0 != z) {
                            g98Var.b0 = z;
                            k79 k79Var = g98Var.U;
                            k79Var.L(z ? k79Var.e[0] : 0);
                            k79 k79Var2 = g98Var.U;
                            if (k79Var2 != null) {
                                k79Var2.start();
                            }
                        }
                        g98Var.J0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!g98Var.T) {
                }
                g98Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = wtb.hm;
                if (iArr != null) {
                }
                while (i2 < R0.size()) {
                }
                i3 = O0.i(false);
                if (i3 != null) {
                }
                z88Var = g98Var.h;
                if (z88Var != null) {
                    rn2 I2 = wtb.I(O0, g98Var.w, strArr[0], 0, true);
                    u88 u88Var2 = g98Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    u88Var2.setOverrideBackground(drawable);
                }
                z = g98Var.T;
                if (g98Var.b0 != z) {
                }
                g98Var.J0();
                break;
            case 5:
                x88 x88Var = (x88) obj;
                z88 z88Var2 = x88Var.c;
                f98 f98Var = z88Var2.F;
                g98 g98Var2 = z88Var2.q0;
                if (f98Var != null && z88Var2.M.size() > 1) {
                    f98Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) z88Var2.N.get(1);
                    z88Var2.L = starGift;
                    oi9 oi9Var = z88Var2.K;
                    if (starGift == null) {
                        if (oi9Var != null) {
                            oi9Var.i();
                            z88Var2.K = null;
                        }
                    } else if (oi9Var == null || !oi9Var.b.contains(Long.valueOf(starGift.id))) {
                        i4 = ((e) g98Var2).currentAccount;
                        oi9 oi9Var2 = new oi9(i4, z88Var2.L.id, new km7(x88Var, (byte) 12));
                        oi9Var2.x = true;
                        z88Var2.K = oi9Var2;
                        oi9Var2.o(false);
                    }
                    z88Var2.e();
                    (g98Var2.J.getCurrentPosition() == 1 ? g98Var2.n : g98Var2.h).d();
                    break;
                }
                break;
            case 6:
                ((pa8) obj).a.M0();
                break;
            case 7:
                nb8 nb8Var = ((sa8) obj).y;
                ib8 ib8Var = nb8Var.K1;
                if (ib8Var != null) {
                    if (!nb8Var.N1 && !nb8Var.O1 && !nb8Var.P1) {
                        gib gibVar = ((xhb) ib8Var).d;
                        if (!gibVar.o0.getCurrentPeerView().b1(true) && !gibVar.o0.E(true)) {
                            gibVar.o(true);
                            break;
                        }
                    } else if (nb8Var.I1.e) {
                        ((fib) nb8Var.G2.c).loopBack();
                        break;
                    } else {
                        nb8Var.Q0 = 0L;
                        break;
                    }
                }
                break;
            case 8:
                ((vb8) obj).j1.start();
                break;
            case 9:
                ((cd8) obj).a.invalidate();
                break;
            case 10:
                li4 li4Var = ((xd8) obj).c.m0;
                if (li4Var != null) {
                    li4Var.b(false, true, false);
                    break;
                }
                break;
            case 11:
                zd8 zd8Var = (zd8) obj;
                zd8Var.r = false;
                zd8Var.invalidate();
                break;
            case 12:
                je8 je8Var = (je8) ((zm0) obj).c;
                je8Var.g0(je8Var.Q.getSearchField());
                break;
            case 13:
                ((ee8) obj).t0.M.f();
                break;
            case 14:
                ((ci8) obj).invalidate();
                break;
            case 15:
                tz0 tz0Var = (tz0) obj;
                PhotoViewer photoViewer = (PhotoViewer) tz0Var.d;
                long j = tz0Var.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.C1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = tz0Var.a;
                    photoViewer.d8 = j2;
                    if (photoViewer.c8 != j2) {
                        photoViewer.c8 = -1L;
                    }
                }
                tz0Var.c = null;
                break;
            case 16:
                PhotoViewer photoViewer2 = (PhotoViewer) ((ph3) obj).b;
                ImageView imageView = photoViewer2.E3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.E3.getParent()).removeView(photoViewer2.E3);
                    if (photoViewer2.D3 != null) {
                        ImageView imageView2 = photoViewer2.E3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        ol.x2(photoViewer2.D3);
                        photoViewer2.D3 = null;
                    }
                    photoViewer2.E3 = null;
                    break;
                }
                break;
            case 17:
                bw1 bw1Var = ((vg8) obj).S2.k4;
                if (bw1Var != null && (ns1Var = bw1Var.a0) != null) {
                    ns1Var.o1();
                    break;
                }
                break;
            case 18:
                PhotoViewer photoViewer3 = (PhotoViewer) ((v5) ((jb8) obj).b).c;
                photoViewer3.H2 = false;
                llc llcVar = photoViewer3.G2;
                if (llcVar != null) {
                    llcVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 19:
                PhotoViewer photoViewer4 = ((uf8) obj).a;
                photoViewer4.H2 = false;
                llc llcVar2 = photoViewer4.G2;
                if (llcVar2 != null) {
                    llcVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            case 20:
                PhotoViewer photoViewer5 = ((v) ((jb8) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
            case 21:
                PhotoViewer photoViewer6 = ((yg8) obj).b;
                Runnable runnable2 = photoViewer6.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.o4 = null;
                    break;
                }
                break;
            case 22:
                ((xh8) obj).y.e(true);
                break;
            case 23:
                ((bi8) obj).d = true;
                break;
            case 24:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int D = np8.D(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i13 = D + (!photoViewer7.s ? ol.m : 0);
                if (i13 != layoutParams.topMargin) {
                    layoutParams.topMargin = i13;
                    photoViewer7.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int D2 = np8.D(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i14 = D2 + (photoViewer8.s ? 0 : ol.m);
                if (layoutParams2.topMargin != i14) {
                    layoutParams2.topMargin = i14;
                    photoViewer8.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 25:
                ((ni8) obj).h = null;
                break;
            case 26:
                ni8 ni8Var = (ni8) ((sp4) obj).c;
                ni8Var.d.p0(ni8Var.e, false);
                break;
            case 27:
                ph8 ph8Var = (ph8) obj;
                if (ph8Var.y) {
                    ph8Var.h("pollPosition();");
                }
                if (ph8Var.H) {
                    ol.e3(ph8Var.M, 500L);
                    break;
                }
                break;
            case 28:
                ee3 ee3Var = (ee3) obj;
                ArrayList arrayList = (ArrayList) ee3Var.c;
                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                    rj8 rj8Var = (rj8) arrayList.get(i15);
                    po4 po4Var = rj8Var.e;
                    if (po4Var != null && rj8Var.c == 1 && po4Var.h && !po4Var.N) {
                        if ((!po4Var.d && po4Var.b.B() && Settings.canDrawOverlays(po4Var.c)) != po4Var.g) {
                            po4Var.m();
                            po4Var.a();
                        }
                    }
                }
                ee3Var.d();
                break;
            default:
                ((nj8) obj).e0();
                break;
        }
    }
}
