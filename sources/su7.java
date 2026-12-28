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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ su7(Object obj, byte b) {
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
        zie Q0;
        String[] strArr;
        SparseIntArray T0;
        int[] iArr;
        int i2;
        yie i3;
        mc8 mc8Var;
        boolean z;
        Drawable drawable;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zu7) obj).c();
                break;
            case 1:
                ((bw0) obj).a("");
                break;
            case 2:
                try {
                    a.b.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, (Bundle) obj);
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 3:
                ((NotificationsSettingsActivity) obj).I0();
                break;
            case 4:
                yv7.f(((ly7) obj).a).k(45, new Object[0]);
                break;
            case 5:
                ((y92) obj).X();
                break;
            case 6:
                ((OldVideoPlayerRewinder) obj).lambda$incrementRewindCount$0();
                break;
            case 7:
                ((g28) obj).run();
                break;
            case 8:
                EditTextBoldCursor editTextBoldCursor = ((j28) obj).m1;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                break;
            case 9:
                q28 q28Var = (q28) obj;
                q28Var.a.j3.O(true);
                q28Var.i0(true);
                break;
            case 10:
                ((s38) obj).c();
                break;
            case 11:
                p77 p77Var = ((h68) obj).b.a;
                if (p77Var != null) {
                    p77Var.e0();
                    break;
                }
                break;
            case 12:
                i68 i68Var = ((h68) obj).b;
                if (i68Var.d == null) {
                    i68Var.L = null;
                    break;
                } else {
                    int currentColor = i68Var.f.getCurrentColor();
                    i68Var.l(i68Var.b, false, false);
                    cz d = i68Var.d(i68Var.b, currentColor, new RectF(i68Var.h));
                    i68Var.b();
                    ala alaVar = i68Var.d;
                    RectF rectF = new RectF();
                    i68Var.h = rectF;
                    alaVar.a(rectF);
                    i68Var.p(i68Var.e(alaVar, currentColor, new RectF(i68Var.h)), false);
                    i68Var.p(d, false);
                    i68Var.e(alaVar, currentColor, null);
                    i68Var.d = null;
                    i68Var.J = 0.0f;
                    i68Var.L = null;
                    break;
                }
            case 13:
                ((PasscodeActivity) ((zl6) obj).n).D0();
                break;
            case 14:
                try {
                    ((t78) obj).d.Q.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 15:
                ((PasskeysActivity) obj).i0();
                break;
            case 16:
                ((g98) obj).a.finishFragment();
                break;
            case 17:
                qk.u0(((l98) obj).e.getParentActivity(), ki6.M0(2131743269, null), true);
                break;
            case 18:
                double currentTimeMillis = System.currentTimeMillis();
                q98 q98Var = (q98) ((r04) obj).b;
                double d2 = currentTimeMillis - q98Var.K;
                q98Var.K = currentTimeMillis;
                int i5 = (int) (q98Var.I - d2);
                q98Var.I = i5;
                if (i5 <= 1000) {
                    q98Var.r.setVisibility(0);
                    q98Var.n.setVisibility(8);
                    q98Var.r();
                    break;
                }
                break;
            case 19:
                p98 p98Var = (p98) obj;
                q98 q98Var2 = p98Var.a;
                int i6 = q98Var2.H;
                r98 r98Var = q98Var2.s;
                l77 l77Var = q98Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = q98Var2.Q;
                    if (i10 == 4 || i10 == 3) {
                        l77Var.setText(ki6.a0("CallText", null, 2131752544, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        l77Var.setText(ki6.a0("SmsText", null, 2131744822, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (r98Var != null) {
                        r98Var.c = 1.0f - (q98Var2.H / q98Var2.T);
                        r98Var.invalidate();
                        break;
                    }
                } else {
                    if (r98Var != null) {
                        r98Var.c = 1.0f;
                        r98Var.invalidate();
                    }
                    q98Var2.s();
                    int i11 = q98Var2.P;
                    if (i11 == 3) {
                        nm.C3(false);
                        yv7.e().n(q98Var2, yv7.q4);
                        q98Var2.M = false;
                        q98Var2.r();
                        q98Var2.t();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = q98Var2.Q;
                        if (i12 == 4) {
                            l77Var.setText(ki6.M0(2131752540, null));
                        } else if (i12 == 2) {
                            l77Var.setText(ki6.M0(2131745133, null));
                        } else if (i12 == 3) {
                            nm.D3(false);
                            yv7.e().n(q98Var2, yv7.p4);
                            q98Var2.M = false;
                            q98Var2.r();
                            q98Var2.t();
                            break;
                        }
                        q98Var2.o();
                        wod wodVar = new wod();
                        wodVar.phone_number = q98Var2.a;
                        wodVar.phone_code_hash = q98Var2.b;
                        i = ((e) q98Var2.U).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(wodVar, new wj5(p98Var, (byte) 15), 2);
                        break;
                    }
                }
                break;
            case 20:
                e21.u(((db8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 21:
                m mVar = ((bb8) obj).a;
                mVar.q0();
                mVar.V0(true, false);
                mVar.R0(false);
                break;
            case 22:
                e21.u(((db8) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 23:
                uc8 uc8Var = (uc8) obj;
                uc8Var.W = !uc8Var.W;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (aje.Q0(string) == null || aje.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (aje.Q0(string2) == null || !aje.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                zie zieVar = aje.I;
                if (string.equals(string2)) {
                    if (zieVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        Q0 = !uc8Var.W ? aje.Q0(str2) : aje.Q0(str);
                        uc8Var.w.clear();
                        strArr = new String[1];
                        String str3 = Q0.d;
                        T0 = str3 == null ? aje.T0(null, str3, strArr) : aje.T0(new File(Q0.b), null, strArr);
                        iArr = aje.Zl;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                uc8Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < T0.size(); i2++) {
                            uc8Var.w.put(T0.keyAt(i2), T0.valueAt(i2));
                        }
                        i3 = Q0.i(false);
                        if (i3 != null) {
                            i3.d(T0, uc8Var.w);
                        }
                        mc8Var = uc8Var.h;
                        if (mc8Var != null && mc8Var.w != null) {
                            un2 G = aje.G(Q0, uc8Var.w, strArr[0], 0, true);
                            hc8 hc8Var = uc8Var.h.w;
                            drawable = (BitmapDrawable) G.c;
                            if (drawable == null) {
                                drawable = (Drawable) G.b;
                            }
                            hc8Var.setOverrideBackground(drawable);
                        }
                        z = uc8Var.W;
                        if (uc8Var.e0 != z) {
                            uc8Var.e0 = z;
                            pa9 pa9Var = uc8Var.X;
                            pa9Var.L(z ? pa9Var.e[0] : 0);
                            pa9 pa9Var2 = uc8Var.X;
                            if (pa9Var2 != null) {
                                pa9Var2.start();
                            }
                        }
                        uc8Var.R0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!uc8Var.W) {
                }
                uc8Var.w.clear();
                strArr = new String[1];
                String str32 = Q0.d;
                if (str32 == null) {
                }
                iArr = aje.Zl;
                if (iArr != null) {
                }
                while (i2 < T0.size()) {
                }
                i3 = Q0.i(false);
                if (i3 != null) {
                }
                mc8Var = uc8Var.h;
                if (mc8Var != null) {
                    un2 G2 = aje.G(Q0, uc8Var.w, strArr[0], 0, true);
                    hc8 hc8Var2 = uc8Var.h.w;
                    drawable = (BitmapDrawable) G2.c;
                    if (drawable == null) {
                    }
                    hc8Var2.setOverrideBackground(drawable);
                }
                z = uc8Var.W;
                if (uc8Var.e0 != z) {
                }
                uc8Var.R0();
                break;
            case 24:
                kc8 kc8Var = (kc8) obj;
                mc8 mc8Var2 = kc8Var.c;
                tc8 tc8Var = mc8Var2.I;
                uc8 uc8Var2 = mc8Var2.t0;
                if (tc8Var != null && mc8Var2.P.size() > 1) {
                    tc8Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) mc8Var2.Q.get(1);
                    mc8Var2.O = starGift;
                    dl9 dl9Var = mc8Var2.N;
                    if (starGift == null) {
                        if (dl9Var != null) {
                            dl9Var.i();
                            mc8Var2.N = null;
                        }
                    } else if (dl9Var == null || !dl9Var.k(starGift.id)) {
                        i4 = ((e) uc8Var2).currentAccount;
                        dl9 dl9Var2 = new dl9(i4, mc8Var2.O.id, new gb7(kc8Var, (byte) 13));
                        dl9Var2.x = true;
                        mc8Var2.N = dl9Var2;
                        dl9Var2.q(false);
                    }
                    mc8Var2.e();
                    (uc8Var2.M.getCurrentPosition() == 1 ? uc8Var2.n : uc8Var2.h).d();
                    break;
                }
                break;
            case 25:
                ((fe8) obj).a.E0();
                break;
            case 26:
                bf8 bf8Var = ((ie8) obj).y;
                xe8 xe8Var = bf8Var.u1;
                if (xe8Var != null) {
                    if (!bf8Var.x1 && !bf8Var.y1 && !bf8Var.z1) {
                        qkb qkbVar = ((hkb) xe8Var).d;
                        if (!qkbVar.r0.getCurrentPeerView().T0(true) && !qkbVar.r0.E(true)) {
                            qkbVar.o(true);
                            break;
                        }
                    } else if (bf8Var.s1.e) {
                        ((pkb) bf8Var.q2.c).loopBack();
                        break;
                    } else {
                        bf8Var.A0 = 0L;
                        break;
                    }
                }
                break;
            case 27:
                ((jf8) obj).m1.start();
                break;
            case 28:
                ((lg8) obj).a.invalidate();
                break;
            default:
                lk4 lk4Var = ((fh8) obj).c.p0;
                if (lk4Var != null) {
                    lk4Var.b(false, true, false);
                    break;
                }
                break;
        }
    }
}
