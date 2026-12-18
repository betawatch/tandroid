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
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p88(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0229 A[LOOP:1: B:131:0x0223->B:133:0x0229, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f1  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        i6c O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i2;
        h6c i3;
        jj8 jj8Var;
        boolean z;
        Drawable drawable;
        int i4;
        ot1 ot1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = ((q88) obj).m1;
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                break;
            case 1:
                w88 w88Var = (w88) obj;
                w88Var.a.k3.O(true);
                w88Var.h0(true);
                break;
            case 2:
                ((aa8) obj).c();
                break;
            case 3:
                it8 it8Var = ((rc8) obj).b.a;
                if (it8Var != null) {
                    it8Var.B1();
                    break;
                }
                break;
            case 4:
                sc8 sc8Var = ((rc8) obj).b;
                if (sc8Var.d == null) {
                    sc8Var.L = null;
                    break;
                } else {
                    int currentColor = sc8Var.f.getCurrentColor();
                    sc8Var.l(sc8Var.b, false, false);
                    ty d = sc8Var.d(sc8Var.b, currentColor, new RectF(sc8Var.h));
                    sc8Var.b();
                    cua cuaVar = sc8Var.d;
                    RectF rectF = new RectF();
                    sc8Var.h = rectF;
                    cuaVar.a(rectF);
                    sc8Var.p(sc8Var.e(cuaVar, currentColor, new RectF(sc8Var.h)), false);
                    sc8Var.p(d, false);
                    sc8Var.e(cuaVar, currentColor, null);
                    sc8Var.d = null;
                    sc8Var.J = 0.0f;
                    sc8Var.L = null;
                    break;
                }
            case 5:
                ((PasscodeActivity) ((dr6) obj).n).D0();
                break;
            case 6:
                try {
                    ((fe8) obj).d.Q.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                ((PasskeysActivity) obj).h0();
                break;
            case 8:
                ((vf8) obj).a.finishFragment();
                break;
            case 9:
                ek.u0(((bg8) obj).e.getParentActivity(), on6.M0(2131743342, null), true);
                break;
            case 10:
                double currentTimeMillis = System.currentTimeMillis();
                hg8 hg8Var = (hg8) ((r24) obj).b;
                double d2 = currentTimeMillis - hg8Var.K;
                hg8Var.K = currentTimeMillis;
                int i5 = (int) (hg8Var.I - d2);
                hg8Var.I = i5;
                if (i5 <= 1000) {
                    hg8Var.r.setVisibility(0);
                    hg8Var.n.setVisibility(8);
                    hg8Var.q();
                    break;
                }
                break;
            case 11:
                gg8 gg8Var = (gg8) obj;
                hg8 hg8Var2 = gg8Var.a;
                int i6 = hg8Var2.H;
                ig8 ig8Var = hg8Var2.s;
                ac acVar = hg8Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = hg8Var2.Q;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(on6.a0("CallText", null, 2131752576, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(on6.a0("SmsText", null, 2131744893, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (ig8Var != null) {
                        ig8Var.c = 1.0f - (hg8Var2.H / hg8Var2.T);
                        ig8Var.invalidate();
                        break;
                    }
                } else {
                    if (ig8Var != null) {
                        ig8Var.c = 1.0f;
                        ig8Var.invalidate();
                    }
                    hg8Var2.r();
                    int i11 = hg8Var2.P;
                    if (i11 == 3) {
                        cm.A3(false);
                        v18.e().n(hg8Var2, v18.m4);
                        hg8Var2.M = false;
                        hg8Var2.q();
                        hg8Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = hg8Var2.Q;
                        if (i12 == 4) {
                            acVar.setText(on6.M0(2131752572, null));
                        } else if (i12 == 2) {
                            acVar.setText(on6.M0(2131745175, null));
                        } else if (i12 == 3) {
                            cm.B3(false);
                            v18.e().n(hg8Var2, v18.l4);
                            hg8Var2.M = false;
                            hg8Var2.q();
                            hg8Var2.s();
                            break;
                        }
                        hg8Var2.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = hg8Var2.a;
                        tL_auth_resendCode.phone_code_hash = hg8Var2.b;
                        i = ((e) hg8Var2.U).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new ic5(gg8Var, (byte) 18), 2);
                        break;
                    }
                }
                break;
            case 12:
                l21.u(((xh8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 13:
                p pVar = (p) ((hn4) obj).b;
                pVar.p0();
                pVar.V0(true, false);
                pVar.R0(false);
                break;
            case 14:
                l21.u(((xh8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 15:
                qj8 qj8Var = (qj8) obj;
                qj8Var.W = !qj8Var.W;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (j6c.O0(string) == null || j6c.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (j6c.O0(string2) == null || !j6c.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                i6c i6cVar = j6c.I;
                if (string.equals(string2)) {
                    if (i6cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !qj8Var.W ? j6c.O0(str2) : j6c.O0(str);
                        qj8Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? j6c.R0(null, str3, strArr) : j6c.R0(new File(O0.b), null, strArr);
                        iArr = j6c.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                qj8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < R0.size(); i2++) {
                            qj8Var.w.put(R0.keyAt(i2), R0.valueAt(i2));
                        }
                        i3 = O0.i(false);
                        if (i3 != null) {
                            i3.d(R0, qj8Var.w);
                        }
                        jj8Var = qj8Var.h;
                        if (jj8Var != null && jj8Var.w != null) {
                            pp2 F = j6c.F(O0, qj8Var.w, strArr[0], 0, true);
                            ej8 ej8Var = qj8Var.h.w;
                            drawable = (BitmapDrawable) F.c;
                            if (drawable == null) {
                                drawable = (Drawable) F.b;
                            }
                            ej8Var.setOverrideBackground(drawable);
                        }
                        z = qj8Var.W;
                        if (qj8Var.e0 != z) {
                            qj8Var.e0 = z;
                            bi9 bi9Var = qj8Var.X;
                            bi9Var.L(z ? bi9Var.e[0] : 0);
                            bi9 bi9Var2 = qj8Var.X;
                            if (bi9Var2 != null) {
                                bi9Var2.start();
                            }
                        }
                        qj8Var.R0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!qj8Var.W) {
                }
                qj8Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = j6c.Zl;
                if (iArr != null) {
                }
                while (i2 < R0.size()) {
                }
                i3 = O0.i(false);
                if (i3 != null) {
                }
                jj8Var = qj8Var.h;
                if (jj8Var != null) {
                    pp2 F2 = j6c.F(O0, qj8Var.w, strArr[0], 0, true);
                    ej8 ej8Var2 = qj8Var.h.w;
                    drawable = (BitmapDrawable) F2.c;
                    if (drawable == null) {
                    }
                    ej8Var2.setOverrideBackground(drawable);
                }
                z = qj8Var.W;
                if (qj8Var.e0 != z) {
                }
                qj8Var.R0();
                break;
            case 16:
                hj8 hj8Var = (hj8) obj;
                jj8 jj8Var2 = hj8Var.c;
                pj8 pj8Var = jj8Var2.I;
                qj8 qj8Var2 = jj8Var2.t0;
                if (pj8Var != null && jj8Var2.P.size() > 1) {
                    pj8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) jj8Var2.Q.get(1);
                    jj8Var2.O = starGift;
                    ys9 ys9Var = jj8Var2.N;
                    if (starGift == null) {
                        if (ys9Var != null) {
                            ys9Var.i();
                            jj8Var2.N = null;
                        }
                    } else if (ys9Var == null || !ys9Var.k(starGift.id)) {
                        i4 = ((e) qj8Var2).currentAccount;
                        ys9 ys9Var2 = new ys9(i4, jj8Var2.O.id, new hi7(hj8Var, (byte) 12));
                        ys9Var2.x = true;
                        jj8Var2.N = ys9Var2;
                        ys9Var2.q(false);
                    }
                    jj8Var2.e();
                    (qj8Var2.M.getCurrentPosition() == 1 ? qj8Var2.n : qj8Var2.h).d();
                    break;
                }
                break;
            case 17:
                ((bl8) obj).a.E0();
                break;
            case 18:
                xl8 xl8Var = ((el8) obj).y;
                tl8 tl8Var = xl8Var.u1;
                if (tl8Var != null) {
                    if (!xl8Var.x1 && !xl8Var.y1 && !xl8Var.z1) {
                        kub kubVar = ((bub) tl8Var).d;
                        if (!kubVar.r0.getCurrentPeerView().T0(true) && !kubVar.r0.E(true)) {
                            kubVar.o(true);
                            break;
                        }
                    } else if (xl8Var.s1.e) {
                        ((jub) xl8Var.q2.c).loopBack();
                        break;
                    } else {
                        xl8Var.A0 = 0L;
                        break;
                    }
                }
                break;
            case 19:
                ((fm8) obj).m1.start();
                break;
            case 20:
                ((mn8) obj).a.invalidate();
                break;
            case 21:
                gn4 gn4Var = ((go8) obj).c.p0;
                if (gn4Var != null) {
                    gn4Var.b(false, true, false);
                    break;
                }
                break;
            case 22:
                io8 io8Var = (io8) obj;
                io8Var.r = false;
                io8Var.invalidate();
                break;
            case 23:
                so8 so8Var = (so8) ((co0) obj).c;
                so8Var.n0(so8Var.T.getSearchField());
                break;
            case 24:
                ((no8) obj).d0.P.f();
                break;
            case 25:
                ((ls8) obj).invalidate();
                break;
            case 26:
                s01 s01Var = (s01) obj;
                PhotoViewer photoViewer = (PhotoViewer) s01Var.d;
                long j = s01Var.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.C1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = s01Var.a;
                    photoViewer.h8 = j2;
                    if (photoViewer.g8 != j2) {
                        photoViewer.g8 = -1L;
                    }
                }
                s01Var.c = null;
                break;
            case 27:
                PhotoViewer photoViewer2 = (PhotoViewer) ((bl3) obj).b;
                ImageView imageView = photoViewer2.H3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.H3.getParent()).removeView(photoViewer2.H3);
                    if (photoViewer2.G3 != null) {
                        ImageView imageView2 = photoViewer2.H3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        cm.z2(photoViewer2.G3);
                        photoViewer2.G3 = null;
                    }
                    photoViewer2.H3 = null;
                    break;
                }
                break;
            case 28:
                zw1 zw1Var = ((dr8) obj).V2.n4;
                if (zw1Var != null && (ot1Var = zw1Var.d0) != null) {
                    ot1Var.q1();
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer3 = (PhotoViewer) ((sf8) ((ra8) obj).b).c;
                photoViewer3.K2 = false;
                b0d b0dVar = photoViewer3.J2;
                if (b0dVar != null) {
                    b0dVar.g0();
                }
                photoViewer3.L2 = null;
                break;
        }
    }
}
