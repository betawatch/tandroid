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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o28(Object obj, byte b) {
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
        mwb P0;
        String[] strArr;
        SparseIntArray S0;
        int[] iArr;
        int i2;
        lwb i3;
        ub8 ub8Var;
        boolean z;
        Drawable drawable;
        int i4;
        ys1 ys1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((q28) obj).c();
                break;
            case 1:
                tm4 tm4Var = ((h58) obj).b.a;
                if (tm4Var != null) {
                    tm4Var.O();
                    break;
                }
                break;
            case 2:
                i58 i58Var = ((h58) obj).b;
                if (i58Var.d == null) {
                    i58Var.L = null;
                    break;
                } else {
                    int currentColor = i58Var.f.getCurrentColor();
                    i58Var.l(i58Var.b, false, false);
                    oy d = i58Var.d(i58Var.b, currentColor, new RectF(i58Var.h));
                    i58Var.b();
                    uka ukaVar = i58Var.d;
                    RectF rectF = new RectF();
                    i58Var.h = rectF;
                    ukaVar.a(rectF);
                    i58Var.p(i58Var.e(ukaVar, currentColor, new RectF(i58Var.h)), false);
                    i58Var.p(d, false);
                    i58Var.e(ukaVar, currentColor, null);
                    i58Var.d = null;
                    i58Var.J = 0.0f;
                    i58Var.L = null;
                    break;
                }
            case 3:
                ((PasscodeActivity) ((yk6) obj).n).v0();
                break;
            case 4:
                try {
                    ((u68) obj).d.N.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 5:
                ((PasskeysActivity) obj).a0();
                break;
            case 6:
                ((h88) obj).a.finishFragment();
                break;
            case 7:
                dk.u0(((m88) obj).e.getParentActivity(), kh6.M0(2131743408, null), true);
                break;
            case 8:
                double currentTimeMillis = System.currentTimeMillis();
                s88 s88Var = (s88) ((iz3) obj).b;
                double d2 = currentTimeMillis - s88Var.H;
                s88Var.H = currentTimeMillis;
                int i5 = (int) (s88Var.F - d2);
                s88Var.F = i5;
                if (i5 <= 1000) {
                    s88Var.r.setVisibility(0);
                    s88Var.n.setVisibility(8);
                    s88Var.q();
                    break;
                }
                break;
            case 9:
                r88 r88Var = (r88) obj;
                s88 s88Var2 = r88Var.a;
                int i6 = s88Var2.E;
                t88 t88Var = s88Var2.s;
                ac acVar = s88Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = s88Var2.N;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(kh6.a0("CallText", null, 2131752575, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(kh6.a0("SmsText", null, 2131744959, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (t88Var != null) {
                        t88Var.c = 1.0f - (s88Var2.E / s88Var2.Q);
                        t88Var.invalidate();
                        break;
                    }
                } else {
                    if (t88Var != null) {
                        t88Var.c = 1.0f;
                        t88Var.invalidate();
                    }
                    s88Var2.r();
                    int i11 = s88Var2.M;
                    if (i11 == 3) {
                        bm.A3(false);
                        dv7.e().n(s88Var2, dv7.m4);
                        s88Var2.J = false;
                        s88Var2.q();
                        s88Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = s88Var2.N;
                        if (i12 == 4) {
                            acVar.setText(kh6.M0(2131752571, null));
                        } else if (i12 == 2) {
                            acVar.setText(kh6.M0(2131745241, null));
                        } else if (i12 == 3) {
                            bm.B3(false);
                            dv7.e().n(s88Var2, dv7.l4);
                            s88Var2.J = false;
                            s88Var2.q();
                            s88Var2.s();
                            break;
                        }
                        s88Var2.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = s88Var2.a;
                        tL_auth_resendCode.phone_code_hash = s88Var2.b;
                        i = ((e) s88Var2.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new z65(r88Var, (byte) 18), 2);
                        break;
                    }
                }
                break;
            case 10:
                v11.u(((ha8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 11:
                p pVar = (p) ((tm4) obj).b;
                pVar.i0();
                pVar.N0(true, false);
                pVar.J0(false);
                break;
            case 12:
                v11.u(((ha8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 13:
                bc8 bc8Var = (bc8) obj;
                bc8Var.T = !bc8Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (nwb.P0(string) == null || nwb.P0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (nwb.P0(string2) == null || !nwb.P0(string2).o()) {
                    string2 = "Dark Blue";
                }
                mwb mwbVar = nwb.I;
                if (string.equals(string2)) {
                    if (mwbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        P0 = !bc8Var.T ? nwb.P0(str2) : nwb.P0(str);
                        bc8Var.w.clear();
                        strArr = new String[1];
                        String str3 = P0.d;
                        S0 = str3 == null ? nwb.S0(null, str3, strArr) : nwb.S0(new File(P0.b), null, strArr);
                        iArr = nwb.fm;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                bc8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < S0.size(); i2++) {
                            bc8Var.w.put(S0.keyAt(i2), S0.valueAt(i2));
                        }
                        i3 = P0.i(false);
                        if (i3 != null) {
                            i3.d(S0, bc8Var.w);
                        }
                        ub8Var = bc8Var.h;
                        if (ub8Var != null && ub8Var.w != null) {
                            ao2 I = nwb.I(P0, bc8Var.w, strArr[0], 0, true);
                            pb8 pb8Var = bc8Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            pb8Var.setOverrideBackground(drawable);
                        }
                        z = bc8Var.T;
                        if (bc8Var.b0 != z) {
                            bc8Var.b0 = z;
                            ia9 ia9Var = bc8Var.U;
                            ia9Var.L(z ? ia9Var.e[0] : 0);
                            ia9 ia9Var2 = bc8Var.U;
                            if (ia9Var2 != null) {
                                ia9Var2.start();
                            }
                        }
                        bc8Var.J0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!bc8Var.T) {
                }
                bc8Var.w.clear();
                strArr = new String[1];
                String str32 = P0.d;
                if (str32 == null) {
                }
                iArr = nwb.fm;
                if (iArr != null) {
                }
                while (i2 < S0.size()) {
                }
                i3 = P0.i(false);
                if (i3 != null) {
                }
                ub8Var = bc8Var.h;
                if (ub8Var != null) {
                    ao2 I2 = nwb.I(P0, bc8Var.w, strArr[0], 0, true);
                    pb8 pb8Var2 = bc8Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    pb8Var2.setOverrideBackground(drawable);
                }
                z = bc8Var.T;
                if (bc8Var.b0 != z) {
                }
                bc8Var.J0();
                break;
            case 14:
                sb8 sb8Var = (sb8) obj;
                ub8 ub8Var2 = sb8Var.c;
                ac8 ac8Var = ub8Var2.F;
                bc8 bc8Var2 = ub8Var2.q0;
                if (ac8Var != null && ub8Var2.M.size() > 1) {
                    ac8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) ub8Var2.N.get(1);
                    ub8Var2.L = starGift;
                    al9 al9Var = ub8Var2.K;
                    if (starGift == null) {
                        if (al9Var != null) {
                            al9Var.i();
                            ub8Var2.K = null;
                        }
                    } else if (al9Var == null || !al9Var.k(starGift.id)) {
                        i4 = ((e) bc8Var2).currentAccount;
                        al9 al9Var2 = new al9(i4, ub8Var2.L.id, new io7(sb8Var, (byte) 11));
                        al9Var2.x = true;
                        ub8Var2.K = al9Var2;
                        al9Var2.r(false);
                    }
                    ub8Var2.e();
                    (bc8Var2.J.getCurrentPosition() == 1 ? bc8Var2.n : bc8Var2.h).d();
                    break;
                }
                break;
            case 15:
                ((ld8) obj).a.E0();
                break;
            case 16:
                ie8 ie8Var = ((od8) obj).y;
                ee8 ee8Var = ie8Var.q1;
                if (ee8Var != null) {
                    if (!ie8Var.t1 && !ie8Var.u1 && !ie8Var.v1) {
                        zkb zkbVar = ((qkb) ee8Var).d;
                        if (!zkbVar.o0.getCurrentPeerView().T0(true) && !zkbVar.o0.E(true)) {
                            zkbVar.o(true);
                            break;
                        }
                    } else if (ie8Var.o1.e) {
                        ((ykb) ie8Var.m2.c).loopBack();
                        break;
                    } else {
                        ie8Var.w0 = 0L;
                        break;
                    }
                }
                break;
            case 17:
                ((qe8) obj).j1.start();
                break;
            case 18:
                ((xf8) obj).a.invalidate();
                break;
            case 19:
                dj4 dj4Var = ((sg8) obj).c.m0;
                if (dj4Var != null) {
                    dj4Var.b(false, true, false);
                    break;
                }
                break;
            case 20:
                ug8 ug8Var = (ug8) obj;
                ug8Var.r = false;
                ug8Var.invalidate();
                break;
            case 21:
                eh8 eh8Var = (eh8) ((kn0) obj).c;
                eh8Var.g0(eh8Var.Q.getSearchField());
                break;
            case 22:
                ((zg8) obj).W.M.f();
                break;
            case 23:
                ((zk8) obj).invalidate();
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
                PhotoViewer photoViewer2 = (PhotoViewer) ((bi3) obj).b;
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
                kw1 kw1Var = ((pj8) obj).S2.k4;
                if (kw1Var != null && (ys1Var = kw1Var.a0) != null) {
                    ys1Var.n1();
                    break;
                }
                break;
            case 27:
                PhotoViewer photoViewer3 = (PhotoViewer) ((qj8) ((v48) obj).b).c;
                photoViewer3.H2 = false;
                doc docVar = photoViewer3.G2;
                if (docVar != null) {
                    docVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 28:
                PhotoViewer photoViewer4 = ((pi8) obj).a;
                photoViewer4.H2 = false;
                doc docVar2 = photoViewer4.G2;
                if (docVar2 != null) {
                    docVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            default:
                PhotoViewer photoViewer5 = ((v) ((v48) obj).b).r;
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
