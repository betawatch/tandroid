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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uz5(Object obj, Object obj2, Object obj3, byte b) {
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
                vz5 vz5Var = (vz5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                vz5Var.h = null;
                vz5Var.c = arrayList;
                vz5Var.d = arrayList2;
                s4a s4aVar = vz5Var.e;
                s4aVar.f(arrayList, null);
                zz5 zz5Var = vz5Var.n;
                zz5Var.E0(vz5Var.f - 1);
                vz5Var.f();
                if (!s4aVar.e() && vz5Var.b() <= 2) {
                    zz5Var.p1.e(false, true);
                    break;
                }
                break;
            case 1:
                v06 v06Var = (v06) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (v06Var.E != null && overScroller.computeScrollOffset()) {
                    v06Var.e0 = Math.max(0.0f, Math.min(v06Var.d0, overScroller.getCurrY()));
                    v06Var.E.invalidate();
                    v06Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                fyb fybVar = (fyb) this.d;
                String str = LaunchActivity.D1;
                if (!(tLObject instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                    launchActivity.S0 = fybVar;
                    launchActivity.Q0 = xf4.s(null, tL_wallPaper.document);
                    launchActivity.R0 = tL_wallPaper;
                    xf4.H(fybVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                d86 d86Var = (d86) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str2 = LaunchActivity.D1;
                try {
                    d86Var.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(launchActivity2, ki6.M0(2131743378, null), true);
                    } else {
                        launchActivity2.F0(dk.K(launchActivity2, null, ki6.M0(2131751064, null) + "\n" + tL_error.text));
                    }
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 4:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str3 = LaunchActivity.D1;
                if (tL_error2 == null) {
                    if (user != null && !wlc.D(user)) {
                        o40.w(ki6.a0(null, null, 2131747830, wlc.k(user, true)), m41.b0(gw1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    m41.b0(gw1Var).g0(tL_error2, false);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                z76 z76Var = (z76) this.d;
                String str4 = LaunchActivity.D1;
                oj7.s1(launchActivity3.P).j4(user2, true, false);
                z76Var.a(user2);
                break;
            case 6:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.D1;
                int i13 = iArr[0] - 1;
                iArr[0] = i13;
                if (i13 == 0) {
                    uv7.f(launchActivity4.P).k(uv7.A5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                fyb fybVar2 = (fyb) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.D1;
                fybVar2.b(file, fybVar2.c);
                bm.f3(new n66(launchActivity5, b2));
                break;
            case 8:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                d86 d86Var2 = (d86) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str7 = LaunchActivity.D1;
                try {
                    d86Var2.run();
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                if (tLObject2 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject2;
                    dk.u0(launchActivity6, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 9:
                uk ukVar = (uk) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) ukVar.b;
                String str10 = LaunchActivity.D1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (gyb.O0(string) != null && !gyb.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (gyb.O0(string2) != null && gyb.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z = "night".equals(str8) || !("day".equals(str8) || gyb.I.o());
                        if (z) {
                            str11 = str12;
                        }
                        fyb O0 = gyb.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z ? "night" : "day");
                        sb.append(" (");
                        sb.append(O0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                uv7.e().k(uv7.y4, O0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                                break;
                            } else {
                                gyb.J1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            uv7.e().k(uv7.y4, O0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = izb.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(tbf.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (bm.R1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.V(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        cg4.g(e3, true);
                        return;
                    }
                }
                break;
            case 10:
                uv7 uv7Var = (uv7) this.b;
                qv7[] qv7VarArr = (qv7[]) this.c;
                d86 d86Var3 = (d86) this.d;
                uv7Var.n(qv7VarArr[0], uv7.g4);
                d86Var3.run();
                break;
            case 11:
                xc6 xc6Var = (xc6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str13 = (String) this.d;
                xc6Var.c();
                if (tLObject3 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        dk.u0(xc6Var.a, ki6.M0(2131743378, null), true);
                    }
                    qc6 qc6Var = new qc6(xc6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        xhc xhcVar = new xhc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, password);
                        xhcVar.g0 = qc6Var;
                        xc6Var.v(xhcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.E = password;
                        twoStepVerificationActivity.F = false;
                        xc6Var.v(twoStepVerificationActivity, false);
                        qc6Var.run();
                        break;
                    }
                }
                break;
            case 12:
                xc6 xc6Var2 = (xc6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (xc6.m == runnableArr2[0]) {
                    xc6.m = null;
                    xc6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 13:
                xc6 xc6Var3 = (xc6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                uz5 uz5Var = (uz5) this.d;
                if (xc6.m == runnableArr3[0]) {
                    xc6.m = null;
                    bm.r(uz5Var);
                    xc6Var3.c();
                    xc6Var3.n();
                    break;
                }
                break;
            case 14:
                uc6 uc6Var = (uc6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.d;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    uc6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    uc6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                lvc.m(user3, false, userFull != null && userFull.video_calls_available, uc6Var.getParentActivity(), userFull, uc6Var.getAccountInstance());
                break;
            case 15:
                id6 id6Var = (id6) this.b;
                jd6 jd6Var = (jd6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                hd6 hd6Var = id6Var.h;
                if (hd6Var != null && id6Var.e == jd6Var) {
                    hd6Var.a(clickableSpan);
                    id6Var.e = null;
                    id6Var.b.e(true);
                    break;
                }
                break;
            case 16:
                sg6 sg6Var = (sg6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i14 = sg6Var.e;
                if (!sg6Var.w) {
                    if (tLObject5 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                        oj7.s1(i14).k4(groupcall.users, false);
                        oj7.s1(i14).d4(groupcall.chats, false);
                        sg6Var.s = groupcall.call;
                        uv7.f(i14).k(uv7.H2, Long.valueOf(sg6Var.s.id));
                    } else if (tL_error3 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error3.text)) {
                        bm.f3(new qg6(sg6Var, b));
                    }
                    if (sg6Var.I) {
                        Runnable runnable2 = sg6Var.K;
                        if (runnable2 != null) {
                            bm.r(runnable2);
                        }
                        qg6 qg6Var = new qg6(sg6Var, r14);
                        sg6Var.K = qg6Var;
                        bm.g3(qg6Var, sg6Var.o() ? 5000 : 20000);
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
                qj6 qj6Var = (qj6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(qj6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
                bm.g3(new uz5(qj6Var, viewGroup, gLSurfaceView, (byte) 19), 100L);
                break;
            case 19:
                qj6 qj6Var2 = (qj6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    cg4.g(e5, true);
                }
                qj6Var2.J = true;
                qj6Var2.finishFragment();
                break;
            case 20:
                qj6 qj6Var3 = (qj6) this.b;
                de[] deVarArr = (de[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                qj6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                qj6Var3.finishFragment();
                break;
            case 21:
                ek6 ek6Var = (ek6) this.b;
                dk6 dk6Var = (dk6) this.c;
                dk6 dk6Var2 = (dk6) this.d;
                ArrayList arrayList3 = ek6Var.J;
                if (dk6Var != null) {
                    arrayList3.remove(dk6Var);
                }
                arrayList3.add(dk6Var2);
                ek6Var.K.k(dk6Var2.a, dk6Var2);
                ek6.q();
                uv7.e().k(uv7.I4, new Object[0]);
                break;
            case 22:
                ((no6) this.b).H1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 23:
                ((no6) this.b).r1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                break;
            case 24:
                b00 b00Var = (b00) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(b00Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 25:
                am6 am6Var = (am6) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                no6 no6Var = am6Var.a0;
                if (!(tLObject6 instanceof TL_account.TL_emailVerified) || no6Var.G != 3) {
                    if (!(tLObject6 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject6 instanceof TLRPC.TL_auth_authorization) {
                            no6Var.D1((TLRPC.TL_auth_authorization) tLObject6, false);
                            break;
                        }
                    } else {
                        no6Var.r1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject6).sent_code, true);
                        break;
                    }
                } else {
                    no6Var.finishFragment();
                    no6Var.g0.run();
                    break;
                }
                break;
            case 26:
                an6 an6Var = (an6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                an6Var.O = fileLocation;
                an6Var.P = photoSize2.location;
                an6Var.e.n(vt5.e(fileLocation), "50_50", an6Var.f, null);
                break;
            case 27:
                rn6 rn6Var = (rn6) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b3 = rn6Var.i0;
                no6 no6Var2 = rn6Var.v0;
                rn6Var.x(false);
                rn6Var.g0 = false;
                if (tL_error4 != null) {
                    rn6Var.h0 = tL_error4.text;
                    if ((b3 == 3 && ((i4 = rn6Var.j0) == 4 || i4 == 2 || i4 == 17 || i4 == 16)) || ((b3 == 2 && ((i2 = rn6Var.j0) == 4 || i2 == 3)) || (b3 == 4 && ((i = rn6Var.j0) == 2 || i == 17 || i == 16)))) {
                        rn6Var.r();
                    }
                    if (b3 == 15) {
                        uv7.e().a(rn6Var, uv7.l4);
                    } else if (b3 == 2) {
                        bm.B3(true);
                        uv7.e().a(rn6Var, uv7.l4);
                    } else if (b3 == 3) {
                        bm.A3(true);
                        uv7.e().a(rn6Var, uv7.m4);
                    }
                    rn6Var.f0 = true;
                    if (b3 != 3) {
                        i3 = ((e) no6Var2).currentAccount;
                        dk.c0(i3, tL_error4, no6Var2, confirmphone, new Object[0]);
                    }
                    if (!tL_error4.text.contains("PHONE_CODE_EMPTY") && !tL_error4.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error4.text.contains("PHONE_CODE_EXPIRED")) {
                            rn6Var.c(true);
                            no6Var2.L1(0, true, null, true);
                            break;
                        }
                    } else {
                        rn6Var.w();
                        break;
                    }
                } else {
                    Activity parentActivity = no6Var2.getParentActivity();
                    if (parentActivity != null) {
                        rn6Var.o(new d86(rn6Var, parentActivity, (byte) 23));
                        break;
                    }
                }
                break;
            case 28:
                rn6 rn6Var2 = (rn6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                byte b4 = rn6Var2.i0;
                no6 no6Var3 = rn6Var2.v0;
                rn6Var2.x(false);
                rn6Var2.g0 = false;
                if (tL_error5 != null) {
                    rn6Var2.h0 = tL_error5.text;
                    rn6Var2.g0 = false;
                    no6Var3.M1(false, true);
                    if ((b4 == 3 && ((i7 = rn6Var2.j0) == 4 || i7 == 2 || i7 == 17 || i7 == 16)) || ((b4 == 2 && ((i6 = rn6Var2.j0) == 4 || i6 == 3)) || (b4 == 4 && ((i5 = rn6Var2.j0) == 2 || i5 == 17 || i5 == 16)))) {
                        rn6Var2.r();
                    }
                    if (b4 == 15) {
                        uv7.e().a(rn6Var2, uv7.l4);
                    } else if (b4 == 2) {
                        bm.B3(true);
                        uv7.e().a(rn6Var2, uv7.l4);
                    } else if (b4 == 3) {
                        bm.A3(true);
                        uv7.e().a(rn6Var2, uv7.m4);
                    }
                    rn6Var2.f0 = true;
                    if (b4 != 3) {
                        if (tL_error5.text.contains("PHONE_NUMBER_INVALID")) {
                            no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131748900, "InvalidPhoneNumber"));
                        } else if (tL_error5.text.contains("PHONE_CODE_EMPTY") || tL_error5.text.contains("PHONE_CODE_INVALID")) {
                            rn6Var2.w();
                            break;
                        } else if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            rn6Var2.c(true);
                            no6Var3.L1(0, true, null, true);
                            no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error5.text.startsWith("FLOOD_WAIT")) {
                            no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, "FloodWait"));
                        } else {
                            no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error5.text);
                        }
                        int i16 = 0;
                        while (true) {
                            lm2 lm2Var = rn6Var2.f;
                            zm2[] zm2VarArr = lm2Var.f;
                            if (i16 >= zm2VarArr.length) {
                                lm2Var.e = false;
                                zm2VarArr[0].requestFocus();
                                break;
                            } else {
                                zm2VarArr[i16].setText("");
                                i16++;
                            }
                        }
                    }
                } else {
                    TLRPC.User user4 = (TLRPC.User) tLObject7;
                    rn6Var2.t();
                    rn6Var2.s();
                    i8 = ((e) no6Var3).currentAccount;
                    ilc.h(i8).v(user4);
                    i9 = ((e) no6Var3).currentAccount;
                    ilc.h(i9).u(true);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(user4);
                    i10 = ((e) no6Var3).currentAccount;
                    cm7.a0(i10).q1(arrayList4, null, true, true);
                    i11 = ((e) no6Var3).currentAccount;
                    oj7.s1(i11).j4(user4, false, false);
                    i12 = ((e) no6Var3).currentAccount;
                    uv7.f(i12).k(49, new Object[0]);
                    no6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b4 == 3) {
                        bm.U();
                    }
                    rn6Var2.o(new en6(rn6Var2, r14));
                    break;
                }
                break;
            default:
                rn6 rn6Var3 = (rn6) this.b;
                Bundle bundle2 = (Bundle) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                rn6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                rn6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    rn6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    rn6Var3.j0 = 16;
                }
                rn6Var3.v0.r1(bundle2, tL_auth_sentCode, true);
                break;
        }
    }
}
