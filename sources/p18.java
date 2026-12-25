// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseIntArray;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class p18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p18(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0185 A[LOOP:1: B:89:0x017f->B:91:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        c7c Q0;
        String[] strArr;
        SparseIntArray T0;
        int[] iArr;
        int i2;
        b7c i3;
        vj8 vj8Var;
        boolean z;
        Drawable drawable;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((w18) obj).c();
                break;
            case 1:
                ((fx0) obj).a("");
                break;
            case 2:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 3:
                ((NotificationsSettingsActivity) obj).I0();
                break;
            case 4:
                v28.f(((i58) obj).a).k(45, new Object[0]);
                break;
            case 5:
                ((gc2) obj).V();
                break;
            case 6:
                ((OldVideoPlayerRewinder) obj).lambda$incrementRewindCount$0();
                break;
            case 7:
                ((e98) obj).run();
                break;
            case 8:
                EditTextBoldCursor editTextBoldCursor = ((h98) obj).m1;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                break;
            case 9:
                o98 o98Var = (o98) obj;
                o98Var.a.j3.O(true);
                o98Var.h0(true);
                break;
            case 10:
                ((qa8) obj).c();
                break;
            case 11:
                dv8 dv8Var = ((gd8) obj).b.a;
                if (dv8Var != null) {
                    dv8Var.k2();
                    break;
                }
                break;
            case 12:
                hd8 hd8Var = ((gd8) obj).b;
                if (hd8Var.d == null) {
                    hd8Var.L = null;
                    break;
                } else {
                    int currentColor = hd8Var.f.getCurrentColor();
                    hd8Var.l(hd8Var.b, false, false);
                    tz d = hd8Var.d(hd8Var.b, currentColor, new RectF(hd8Var.h));
                    hd8Var.b();
                    sua suaVar = hd8Var.d;
                    RectF rectF = new RectF();
                    hd8Var.h = rectF;
                    suaVar.a(rectF);
                    hd8Var.p(hd8Var.e(suaVar, currentColor, new RectF(hd8Var.h)), false);
                    hd8Var.p(d, false);
                    hd8Var.e(suaVar, currentColor, null);
                    hd8Var.d = null;
                    hd8Var.J = 0.0f;
                    hd8Var.L = null;
                    break;
                }
            case 13:
                ((PasscodeActivity) ((ks6) obj).n).D0();
                break;
            case 14:
                try {
                    ((te8) obj).d.Q.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 15:
                ((PasskeysActivity) obj).h0();
                break;
            case 16:
                ((hg8) obj).a.finishFragment();
                break;
            case 17:
                el.u0(((mg8) obj).e.getParentActivity(), uo6.M0(2131743269, null), true);
                break;
            case 18:
                double currentTimeMillis = System.currentTimeMillis();
                sg8 sg8Var = (sg8) ((x34) obj).b;
                double d2 = currentTimeMillis - sg8Var.K;
                sg8Var.K = currentTimeMillis;
                int i5 = (int) (sg8Var.I - d2);
                sg8Var.I = i5;
                if (i5 <= 1000) {
                    sg8Var.r.setVisibility(0);
                    sg8Var.n.setVisibility(8);
                    sg8Var.q();
                    break;
                }
                break;
            case 19:
                rg8 rg8Var = (rg8) obj;
                sg8 sg8Var2 = rg8Var.a;
                int i6 = sg8Var2.H;
                tg8 tg8Var = sg8Var2.s;
                ac acVar = sg8Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = sg8Var2.Q;
                    if (i10 == 4 || i10 == 3) {
                        acVar.setText(uo6.a0("CallText", null, 2131752544, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        acVar.setText(uo6.a0("SmsText", null, 2131744822, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (tg8Var != null) {
                        tg8Var.c = 1.0f - (sg8Var2.H / sg8Var2.T);
                        tg8Var.invalidate();
                        break;
                    }
                } else {
                    if (tg8Var != null) {
                        tg8Var.c = 1.0f;
                        tg8Var.invalidate();
                    }
                    sg8Var2.r();
                    int i11 = sg8Var2.P;
                    if (i11 == 3) {
                        cn.B3(false);
                        v28.e().n(sg8Var2, v28.q4);
                        sg8Var2.M = false;
                        sg8Var2.q();
                        sg8Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = sg8Var2.Q;
                        if (i12 == 4) {
                            acVar.setText(uo6.M0(2131752540, null));
                        } else if (i12 == 2) {
                            acVar.setText(uo6.M0(2131745133, null));
                        } else if (i12 == 3) {
                            cn.C3(false);
                            v28.e().n(sg8Var2, v28.p4);
                            sg8Var2.M = false;
                            sg8Var2.q();
                            sg8Var2.s();
                            break;
                        }
                        sg8Var2.o();
                        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                        tLMethod_auth_resendCode.phone_number = sg8Var2.a;
                        tLMethod_auth_resendCode.phone_code_hash = sg8Var2.b;
                        i = ((e) sg8Var2.U).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_resendCode, new qk5(rg8Var, (byte) 16), 2);
                        break;
                    }
                }
                break;
            case 20:
                k31.u(((ii8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 21:
                p pVar = (p) ((jo4) obj).b;
                pVar.p0();
                pVar.V0(true, false);
                pVar.R0(false);
                break;
            case 22:
                k31.u(((ii8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 23:
                ck8 ck8Var = (ck8) obj;
                ck8Var.W = !ck8Var.W;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (d7c.Q0(string) == null || d7c.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (d7c.Q0(string2) == null || !d7c.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                c7c c7cVar = d7c.I;
                if (string.equals(string2)) {
                    if (c7cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        Q0 = !ck8Var.W ? d7c.Q0(str2) : d7c.Q0(str);
                        ck8Var.w.clear();
                        strArr = new String[1];
                        String str3 = Q0.d;
                        T0 = str3 == null ? d7c.T0(null, str3, strArr) : d7c.T0(new File(Q0.b), null, strArr);
                        iArr = d7c.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                ck8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < T0.size(); i2++) {
                            ck8Var.w.put(T0.keyAt(i2), T0.valueAt(i2));
                        }
                        i3 = Q0.i(false);
                        if (i3 != null) {
                            i3.d(T0, ck8Var.w);
                        }
                        vj8Var = ck8Var.h;
                        if (vj8Var != null && vj8Var.w != null) {
                            pq2 G = d7c.G(Q0, ck8Var.w, strArr[0], 0, true);
                            qj8 qj8Var = ck8Var.h.w;
                            drawable = (BitmapDrawable) G.c;
                            if (drawable == null) {
                                drawable = (Drawable) G.b;
                            }
                            qj8Var.setOverrideBackground(drawable);
                        }
                        z = ck8Var.W;
                        if (ck8Var.e0 != z) {
                            ck8Var.e0 = z;
                            vi9 vi9Var = ck8Var.X;
                            vi9Var.L(z ? vi9Var.e[0] : 0);
                            vi9 vi9Var2 = ck8Var.X;
                            if (vi9Var2 != null) {
                                vi9Var2.start();
                            }
                        }
                        ck8Var.R0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!ck8Var.W) {
                }
                ck8Var.w.clear();
                strArr = new String[1];
                String str32 = Q0.d;
                if (str32 == null) {
                }
                iArr = d7c.Zl;
                if (iArr != null) {
                }
                while (i2 < T0.size()) {
                }
                i3 = Q0.i(false);
                if (i3 != null) {
                }
                vj8Var = ck8Var.h;
                if (vj8Var != null) {
                    pq2 G2 = d7c.G(Q0, ck8Var.w, strArr[0], 0, true);
                    qj8 qj8Var2 = ck8Var.h.w;
                    drawable = (BitmapDrawable) G2.c;
                    if (drawable == null) {
                    }
                    qj8Var2.setOverrideBackground(drawable);
                }
                z = ck8Var.W;
                if (ck8Var.e0 != z) {
                }
                ck8Var.R0();
                break;
            case 24:
                tj8 tj8Var = (tj8) obj;
                vj8 vj8Var2 = tj8Var.c;
                bk8 bk8Var = vj8Var2.I;
                ck8 ck8Var2 = vj8Var2.t0;
                if (bk8Var != null && vj8Var2.P.size() > 1) {
                    bk8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) vj8Var2.Q.get(1);
                    vj8Var2.O = starGift;
                    ot9 ot9Var = vj8Var2.N;
                    if (starGift == null) {
                        if (ot9Var != null) {
                            ot9Var.i();
                            vj8Var2.N = null;
                        }
                    } else if (ot9Var == null || !ot9Var.k(starGift.id)) {
                        i4 = ((e) ck8Var2).currentAccount;
                        ot9 ot9Var2 = new ot9(i4, vj8Var2.O.id, new bi7(tj8Var, (byte) 13));
                        ot9Var2.x = true;
                        vj8Var2.N = ot9Var2;
                        ot9Var2.q(false);
                    }
                    vj8Var2.e();
                    (ck8Var2.M.getCurrentPosition() == 1 ? ck8Var2.n : ck8Var2.h).d();
                    break;
                }
                break;
            case 25:
                ((nl8) obj).a.E0();
                break;
            case 26:
                jm8 jm8Var = ((ql8) obj).y;
                fm8 fm8Var = jm8Var.u1;
                if (fm8Var != null) {
                    if (!jm8Var.x1 && !jm8Var.y1 && !jm8Var.z1) {
                        nvb nvbVar = ((evb) fm8Var).d;
                        if (!nvbVar.r0.getCurrentPeerView().T0(true) && !nvbVar.r0.E(true)) {
                            nvbVar.o(true);
                            break;
                        }
                    } else if (jm8Var.s1.e) {
                        ((mvb) jm8Var.q2.c).loopBack();
                        break;
                    } else {
                        jm8Var.A0 = 0L;
                        break;
                    }
                }
                break;
            case 27:
                ((rm8) obj).m1.start();
                break;
            case 28:
                ((yn8) obj).a.invalidate();
                break;
            default:
                io4 io4Var = ((so8) obj).c.p0;
                if (io4Var != null) {
                    io4Var.b(false, true, false);
                    break;
                }
                break;
        }
    }
}
