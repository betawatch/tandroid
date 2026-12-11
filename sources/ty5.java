// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.OverScroller;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ty5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActionBarLayout actionBarLayout;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        byte b = 4;
        TLRPC.UserFull userFull = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                uy5 uy5Var = (uy5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                uy5Var.h = null;
                uy5Var.c = arrayList;
                uy5Var.d = arrayList2;
                g3a g3aVar = uy5Var.e;
                g3aVar.f(arrayList, null);
                yy5 yy5Var = uy5Var.n;
                yy5Var.E0(uy5Var.f - 1);
                uy5Var.f();
                if (!g3aVar.e() && uy5Var.b() <= 2) {
                    yy5Var.p1.e(false, true);
                    break;
                }
                break;
            case 1:
                uz5 uz5Var = (uz5) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (uz5Var.E != null && overScroller.computeScrollOffset()) {
                    uz5Var.e0 = Math.max(0.0f, Math.min(uz5Var.d0, overScroller.getCurrY()));
                    uz5Var.E.invalidate();
                    uz5Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                iwb iwbVar = (iwb) this.d;
                String str = LaunchActivity.D1;
                if (!(tLObject instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                    launchActivity.S0 = iwbVar;
                    launchActivity.Q0 = gf4.s(null, tL_wallPaper.document);
                    launchActivity.R0 = tL_wallPaper;
                    gf4.H(iwbVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                b76 b76Var = (b76) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str2 = LaunchActivity.D1;
                try {
                    b76Var.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ck.u0(launchActivity2, jh6.M0(2131743394, null), true);
                    } else {
                        launchActivity2.F0(ck.K(launchActivity2, null, jh6.M0(2131751064, null) + "\n" + tL_error.text));
                    }
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 4:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                hw1 hw1Var = (hw1) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str3 = LaunchActivity.D1;
                if (tL_error2 == null) {
                    if (user != null && !rjc.D(user)) {
                        j10.v(jh6.a0(null, null, 2131747846, rjc.k(user, true)), m41.b0(hw1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    m41.b0(hw1Var).g0(tL_error2, false);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                x66 x66Var = (x66) this.d;
                String str4 = LaunchActivity.D1;
                li7.s1(launchActivity3.P).j4(user2, true, false);
                x66Var.a(user2);
                break;
            case 6:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.D1;
                int i13 = iArr[0] - 1;
                iArr[0] = i13;
                if (i13 == 0) {
                    ru7.f(launchActivity4.P).k(ru7.A5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                iwb iwbVar2 = (iwb) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.D1;
                iwbVar2.b(file, iwbVar2.c);
                am.f3(new m56(launchActivity5, b2));
                break;
            case 8:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                b76 b76Var2 = (b76) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str7 = LaunchActivity.D1;
                try {
                    b76Var2.run();
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
                if (tLObject2 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject2;
                    ck.u0(launchActivity6, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 9:
                tk tkVar = (tk) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) tkVar.b;
                String str10 = LaunchActivity.D1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (jwb.P0(string) != null && !jwb.P0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (jwb.P0(string2) != null && jwb.P0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z = "night".equals(str8) || !("day".equals(str8) || jwb.I.o());
                        if (z) {
                            str11 = str12;
                        }
                        iwb P0 = jwb.P0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z ? "night" : "day");
                        sb.append(" (");
                        sb.append(P0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                ru7.e().k(ru7.y4, P0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                                break;
                            } else {
                                jwb.K1(P0, false, -1, null);
                                break;
                            }
                        } else {
                            ru7.e().k(ru7.y4, P0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = hxb.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(j9f.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (am.R1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.V(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        lf4.g(e3, true);
                        return;
                    }
                }
                break;
            case 10:
                ru7 ru7Var = (ru7) this.b;
                nu7[] nu7VarArr = (nu7[]) this.c;
                b76 b76Var3 = (b76) this.d;
                ru7Var.n(nu7VarArr[0], ru7.g4);
                b76Var3.run();
                break;
            case 11:
                wb6 wb6Var = (wb6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str13 = (String) this.d;
                wb6Var.c();
                if (tLObject3 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        ck.u0(wb6Var.a, jh6.M0(2131743394, null), true);
                    }
                    pb6 pb6Var = new pb6(wb6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        tfc tfcVar = new tfc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, password);
                        tfcVar.g0 = pb6Var;
                        wb6Var.v(tfcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.E = password;
                        twoStepVerificationActivity.F = false;
                        wb6Var.v(twoStepVerificationActivity, false);
                        pb6Var.run();
                        break;
                    }
                }
                break;
            case 12:
                wb6 wb6Var2 = (wb6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (wb6.m == runnableArr2[0]) {
                    wb6.m = null;
                    wb6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 13:
                wb6 wb6Var3 = (wb6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                ty5 ty5Var = (ty5) this.d;
                if (wb6.m == runnableArr3[0]) {
                    wb6.m = null;
                    am.r(ty5Var);
                    wb6Var3.c();
                    wb6Var3.n();
                    break;
                }
                break;
            case 14:
                tb6 tb6Var = (tb6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.d;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    tb6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    tb6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                gtc.m(user3, false, userFull != null && userFull.video_calls_available, tb6Var.getParentActivity(), userFull, tb6Var.getAccountInstance());
                break;
            case 15:
                hc6 hc6Var = (hc6) this.b;
                ic6 ic6Var = (ic6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                gc6 gc6Var = hc6Var.h;
                if (gc6Var != null && hc6Var.e == ic6Var) {
                    gc6Var.a(clickableSpan);
                    hc6Var.e = null;
                    hc6Var.b.e(true);
                    break;
                }
                break;
            case 16:
                rf6 rf6Var = (rf6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i14 = rf6Var.e;
                if (!rf6Var.w) {
                    if (tLObject5 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                        li7.s1(i14).k4(groupcall.users, false);
                        li7.s1(i14).d4(groupcall.chats, false);
                        rf6Var.s = groupcall.call;
                        ru7.f(i14).k(ru7.H2, Long.valueOf(rf6Var.s.id));
                    } else if (tL_error3 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error3.text)) {
                        am.f3(new pf6(rf6Var, b));
                    }
                    if (rf6Var.I) {
                        Runnable runnable2 = rf6Var.K;
                        if (runnable2 != null) {
                            am.r(runnable2);
                        }
                        pf6 pf6Var = new pf6(rf6Var, r14);
                        rf6Var.K = pf6Var;
                        am.g3(pf6Var, rf6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 17:
                int[] iArr2 = (int[]) this.b;
                int[] iArr3 = (int[]) this.c;
                Runnable runnable3 = (Runnable) this.d;
                int i15 = iArr2[0] + 1;
                iArr2[0] = i15;
                if (i15 >= iArr3[0] && runnable3 != null) {
                    runnable3.run();
                    break;
                }
                break;
            case 18:
                pi6 pi6Var = (pi6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(pi6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
                am.g3(new ty5(pi6Var, viewGroup, gLSurfaceView, (byte) 19), 100L);
                break;
            case 19:
                pi6 pi6Var2 = (pi6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    lf4.g(e5, true);
                }
                pi6Var2.J = true;
                pi6Var2.finishFragment();
                break;
            case 20:
                pi6 pi6Var3 = (pi6) this.b;
                ce[] ceVarArr = (ce[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ceVarArr[0] = null;
                pi6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                pi6Var3.finishFragment();
                break;
            case 21:
                dj6 dj6Var = (dj6) this.b;
                cj6 cj6Var = (cj6) this.c;
                cj6 cj6Var2 = (cj6) this.d;
                ArrayList arrayList3 = dj6Var.J;
                if (cj6Var != null) {
                    arrayList3.remove(cj6Var);
                }
                arrayList3.add(cj6Var2);
                dj6Var.K.k(cj6Var2.a, cj6Var2);
                dj6.q();
                ru7.e().k(ru7.I4, new Object[0]);
                break;
            case 22:
                ((nn6) this.b).H1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 23:
                ((nn6) this.b).r1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                break;
            case 24:
                a00 a00Var = (a00) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(a00Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 25:
                zk6 zk6Var = (zk6) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                nn6 nn6Var = zk6Var.a0;
                if (!(tLObject6 instanceof TL_account.TL_emailVerified) || nn6Var.G != 3) {
                    if (!(tLObject6 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject6 instanceof TLRPC.TL_auth_authorization) {
                            nn6Var.D1((TLRPC.TL_auth_authorization) tLObject6, false);
                            break;
                        }
                    } else {
                        nn6Var.r1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject6).sent_code, true);
                        break;
                    }
                } else {
                    nn6Var.finishFragment();
                    nn6Var.g0.run();
                    break;
                }
                break;
            case 26:
                zl6 zl6Var = (zl6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                zl6Var.O = fileLocation;
                zl6Var.P = photoSize2.location;
                zl6Var.e.n(vs5.e(fileLocation), "50_50", zl6Var.f, null);
                break;
            case 27:
                qm6 qm6Var = (qm6) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b3 = qm6Var.i0;
                nn6 nn6Var2 = qm6Var.v0;
                qm6Var.x(false);
                qm6Var.g0 = false;
                if (tL_error4 != null) {
                    qm6Var.h0 = tL_error4.text;
                    if ((b3 == 3 && ((i4 = qm6Var.j0) == 4 || i4 == 2 || i4 == 17 || i4 == 16)) || ((b3 == 2 && ((i2 = qm6Var.j0) == 4 || i2 == 3)) || (b3 == 4 && ((i = qm6Var.j0) == 2 || i == 17 || i == 16)))) {
                        qm6Var.r();
                    }
                    if (b3 == 15) {
                        ru7.e().a(qm6Var, ru7.l4);
                    } else if (b3 == 2) {
                        am.B3(true);
                        ru7.e().a(qm6Var, ru7.l4);
                    } else if (b3 == 3) {
                        am.A3(true);
                        ru7.e().a(qm6Var, ru7.m4);
                    }
                    qm6Var.f0 = true;
                    if (b3 != 3) {
                        i3 = ((e) nn6Var2).currentAccount;
                        ck.c0(i3, tL_error4, nn6Var2, confirmphone, new Object[0]);
                    }
                    if (!tL_error4.text.contains("PHONE_CODE_EMPTY") && !tL_error4.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error4.text.contains("PHONE_CODE_EXPIRED")) {
                            qm6Var.c(true);
                            nn6Var2.L1(0, true, null, true);
                            break;
                        }
                    } else {
                        qm6Var.w();
                        break;
                    }
                } else {
                    Activity parentActivity = nn6Var2.getParentActivity();
                    if (parentActivity != null) {
                        qm6Var.o(new b76(qm6Var, parentActivity, (byte) 24));
                        break;
                    }
                }
                break;
            case 28:
                qm6 qm6Var2 = (qm6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                byte b4 = qm6Var2.i0;
                nn6 nn6Var3 = qm6Var2.v0;
                qm6Var2.x(false);
                qm6Var2.g0 = false;
                if (tL_error5 != null) {
                    qm6Var2.h0 = tL_error5.text;
                    qm6Var2.g0 = false;
                    nn6Var3.M1(false, true);
                    if ((b4 == 3 && ((i7 = qm6Var2.j0) == 4 || i7 == 2 || i7 == 17 || i7 == 16)) || ((b4 == 2 && ((i6 = qm6Var2.j0) == 4 || i6 == 3)) || (b4 == 4 && ((i5 = qm6Var2.j0) == 2 || i5 == 17 || i5 == 16)))) {
                        qm6Var2.r();
                    }
                    if (b4 == 15) {
                        ru7.e().a(qm6Var2, ru7.l4);
                    } else if (b4 == 2) {
                        am.B3(true);
                        ru7.e().a(qm6Var2, ru7.l4);
                    } else if (b4 == 3) {
                        am.A3(true);
                        ru7.e().a(qm6Var2, ru7.m4);
                    }
                    qm6Var2.f0 = true;
                    if (b4 != 3) {
                        if (tL_error5.text.contains("PHONE_NUMBER_INVALID")) {
                            nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, "InvalidPhoneNumber"));
                        } else if (tL_error5.text.contains("PHONE_CODE_EMPTY") || tL_error5.text.contains("PHONE_CODE_INVALID")) {
                            qm6Var2.w();
                            break;
                        } else if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            qm6Var2.c(true);
                            nn6Var3.L1(0, true, null, true);
                            nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error5.text.startsWith("FLOOD_WAIT")) {
                            nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, "FloodWait"));
                        } else {
                            nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error5.text);
                        }
                        int i16 = 0;
                        while (true) {
                            zl2 zl2Var = qm6Var2.f;
                            nm2[] nm2VarArr = zl2Var.f;
                            if (i16 >= nm2VarArr.length) {
                                zl2Var.e = false;
                                nm2VarArr[0].requestFocus();
                                break;
                            } else {
                                nm2VarArr[i16].setText("");
                                i16++;
                            }
                        }
                    }
                } else {
                    TLRPC.User user4 = (TLRPC.User) tLObject7;
                    qm6Var2.t();
                    qm6Var2.s();
                    i8 = ((e) nn6Var3).currentAccount;
                    djc.h(i8).v(user4);
                    i9 = ((e) nn6Var3).currentAccount;
                    djc.h(i9).u(true);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(user4);
                    i10 = ((e) nn6Var3).currentAccount;
                    zk7.a0(i10).o1(arrayList4, null, true, true);
                    i11 = ((e) nn6Var3).currentAccount;
                    li7.s1(i11).j4(user4, false, false);
                    i12 = ((e) nn6Var3).currentAccount;
                    ru7.f(i12).k(49, new Object[0]);
                    nn6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b4 == 3) {
                        am.U();
                    }
                    qm6Var2.o(new dm6(qm6Var2, r14));
                    break;
                }
                break;
            default:
                qm6 qm6Var3 = (qm6) this.b;
                Bundle bundle2 = (Bundle) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                qm6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                qm6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    qm6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    qm6Var3.j0 = 16;
                }
                qm6Var3.v0.r1(bundle2, tL_auth_sentCode, true);
                break;
        }
    }
}
