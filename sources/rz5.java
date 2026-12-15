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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rz5(Object obj, Object obj2, Object obj3, byte b) {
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
                sz5 sz5Var = (sz5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                sz5Var.h = null;
                sz5Var.c = arrayList;
                sz5Var.d = arrayList2;
                p4a p4aVar = sz5Var.e;
                p4aVar.f(arrayList, null);
                wz5 wz5Var = sz5Var.n;
                wz5Var.E0(sz5Var.f - 1);
                sz5Var.f();
                if (!p4aVar.e() && sz5Var.b() <= 2) {
                    wz5Var.p1.e(false, true);
                    break;
                }
                break;
            case 1:
                s06 s06Var = (s06) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (s06Var.E != null && overScroller.computeScrollOffset()) {
                    s06Var.e0 = Math.max(0.0f, Math.min(s06Var.d0, overScroller.getCurrY()));
                    s06Var.E.invalidate();
                    s06Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                byb bybVar = (byb) this.d;
                String str = LaunchActivity.D1;
                if (!(tLObject instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                    launchActivity.S0 = bybVar;
                    launchActivity.Q0 = wf4.s(null, tL_wallPaper.document);
                    launchActivity.R0 = tL_wallPaper;
                    wf4.H(bybVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                z76 z76Var = (z76) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str2 = LaunchActivity.D1;
                try {
                    z76Var.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(launchActivity2, hi6.M0(2131743378, null), true);
                    } else {
                        launchActivity2.F0(dk.K(launchActivity2, null, hi6.M0(2131751064, null) + "\n" + tL_error.text));
                    }
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 4:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str3 = LaunchActivity.D1;
                if (tL_error2 == null) {
                    if (user != null && !rlc.D(user)) {
                        o40.w(hi6.a0(null, null, 2131747830, rlc.k(user, true)), m41.b0(gw1Var), R.raw.contact_check, 36);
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
                v76 v76Var = (v76) this.d;
                String str4 = LaunchActivity.D1;
                lj7.s1(launchActivity3.P).j4(user2, true, false);
                v76Var.a(user2);
                break;
            case 6:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.D1;
                int i13 = iArr[0] - 1;
                iArr[0] = i13;
                if (i13 == 0) {
                    rv7.f(launchActivity4.P).k(rv7.A5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                byb bybVar2 = (byb) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.D1;
                bybVar2.b(file, bybVar2.c);
                bm.f3(new k66(launchActivity5, b2));
                break;
            case 8:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                z76 z76Var2 = (z76) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str7 = LaunchActivity.D1;
                try {
                    z76Var2.run();
                } catch (Exception e2) {
                    bg4.g(e2, true);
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
                        if (cyb.O0(string) != null && !cyb.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (cyb.O0(string2) != null && cyb.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z = "night".equals(str8) || !("day".equals(str8) || cyb.I.o());
                        if (z) {
                            str11 = str12;
                        }
                        byb O0 = cyb.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z ? "night" : "day");
                        sb.append(" (");
                        sb.append(O0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                rv7.e().k(rv7.y4, O0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                                break;
                            } else {
                                cyb.J1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            rv7.e().k(rv7.y4, O0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = ezb.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(pbf.c(intValue));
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
                        bg4.g(e3, true);
                        return;
                    }
                }
                break;
            case 10:
                rv7 rv7Var = (rv7) this.b;
                nv7[] nv7VarArr = (nv7[]) this.c;
                z76 z76Var3 = (z76) this.d;
                rv7Var.n(nv7VarArr[0], rv7.g4);
                z76Var3.run();
                break;
            case 11:
                uc6 uc6Var = (uc6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str13 = (String) this.d;
                uc6Var.c();
                if (tLObject3 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        dk.u0(uc6Var.a, hi6.M0(2131743378, null), true);
                    }
                    nc6 nc6Var = new nc6(uc6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        thc thcVar = new thc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, password);
                        thcVar.g0 = nc6Var;
                        uc6Var.v(thcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.E = password;
                        twoStepVerificationActivity.F = false;
                        uc6Var.v(twoStepVerificationActivity, false);
                        nc6Var.run();
                        break;
                    }
                }
                break;
            case 12:
                uc6 uc6Var2 = (uc6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (uc6.m == runnableArr2[0]) {
                    uc6.m = null;
                    uc6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 13:
                uc6 uc6Var3 = (uc6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                rz5 rz5Var = (rz5) this.d;
                if (uc6.m == runnableArr3[0]) {
                    uc6.m = null;
                    bm.r(rz5Var);
                    uc6Var3.c();
                    uc6Var3.n();
                    break;
                }
                break;
            case 14:
                rc6 rc6Var = (rc6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.d;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    rc6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    rc6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                hvc.m(user3, false, userFull != null && userFull.video_calls_available, rc6Var.getParentActivity(), userFull, rc6Var.getAccountInstance());
                break;
            case 15:
                fd6 fd6Var = (fd6) this.b;
                gd6 gd6Var = (gd6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                ed6 ed6Var = fd6Var.h;
                if (ed6Var != null && fd6Var.e == gd6Var) {
                    ed6Var.a(clickableSpan);
                    fd6Var.e = null;
                    fd6Var.b.e(true);
                    break;
                }
                break;
            case 16:
                pg6 pg6Var = (pg6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i14 = pg6Var.e;
                if (!pg6Var.w) {
                    if (tLObject5 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                        lj7.s1(i14).k4(groupcall.users, false);
                        lj7.s1(i14).d4(groupcall.chats, false);
                        pg6Var.s = groupcall.call;
                        rv7.f(i14).k(rv7.H2, Long.valueOf(pg6Var.s.id));
                    } else if (tL_error3 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error3.text)) {
                        bm.f3(new ng6(pg6Var, b));
                    }
                    if (pg6Var.I) {
                        Runnable runnable2 = pg6Var.K;
                        if (runnable2 != null) {
                            bm.r(runnable2);
                        }
                        ng6 ng6Var = new ng6(pg6Var, r14);
                        pg6Var.K = ng6Var;
                        bm.g3(ng6Var, pg6Var.o() ? 5000 : 20000);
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
                nj6 nj6Var = (nj6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(nj6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    bg4.g(e4, true);
                }
                bm.g3(new rz5(nj6Var, viewGroup, gLSurfaceView, (byte) 19), 100L);
                break;
            case 19:
                nj6 nj6Var2 = (nj6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    bg4.g(e5, true);
                }
                nj6Var2.J = true;
                nj6Var2.finishFragment();
                break;
            case 20:
                nj6 nj6Var3 = (nj6) this.b;
                de[] deVarArr = (de[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                nj6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                nj6Var3.finishFragment();
                break;
            case 21:
                bk6 bk6Var = (bk6) this.b;
                ak6 ak6Var = (ak6) this.c;
                ak6 ak6Var2 = (ak6) this.d;
                ArrayList arrayList3 = bk6Var.J;
                if (ak6Var != null) {
                    arrayList3.remove(ak6Var);
                }
                arrayList3.add(ak6Var2);
                bk6Var.K.k(ak6Var2.a, ak6Var2);
                bk6.q();
                rv7.e().k(rv7.I4, new Object[0]);
                break;
            case 22:
                ((ko6) this.b).H1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 23:
                ((ko6) this.b).r1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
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
                xl6 xl6Var = (xl6) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                ko6 ko6Var = xl6Var.a0;
                if (!(tLObject6 instanceof TL_account.TL_emailVerified) || ko6Var.G != 3) {
                    if (!(tLObject6 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject6 instanceof TLRPC.TL_auth_authorization) {
                            ko6Var.D1((TLRPC.TL_auth_authorization) tLObject6, false);
                            break;
                        }
                    } else {
                        ko6Var.r1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject6).sent_code, true);
                        break;
                    }
                } else {
                    ko6Var.finishFragment();
                    ko6Var.g0.run();
                    break;
                }
                break;
            case 26:
                xm6 xm6Var = (xm6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                xm6Var.O = fileLocation;
                xm6Var.P = photoSize2.location;
                xm6Var.e.n(st5.e(fileLocation), "50_50", xm6Var.f, null);
                break;
            case 27:
                on6 on6Var = (on6) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b3 = on6Var.i0;
                ko6 ko6Var2 = on6Var.v0;
                on6Var.x(false);
                on6Var.g0 = false;
                if (tL_error4 != null) {
                    on6Var.h0 = tL_error4.text;
                    if ((b3 == 3 && ((i4 = on6Var.j0) == 4 || i4 == 2 || i4 == 17 || i4 == 16)) || ((b3 == 2 && ((i2 = on6Var.j0) == 4 || i2 == 3)) || (b3 == 4 && ((i = on6Var.j0) == 2 || i == 17 || i == 16)))) {
                        on6Var.r();
                    }
                    if (b3 == 15) {
                        rv7.e().a(on6Var, rv7.l4);
                    } else if (b3 == 2) {
                        bm.B3(true);
                        rv7.e().a(on6Var, rv7.l4);
                    } else if (b3 == 3) {
                        bm.A3(true);
                        rv7.e().a(on6Var, rv7.m4);
                    }
                    on6Var.f0 = true;
                    if (b3 != 3) {
                        i3 = ((e) ko6Var2).currentAccount;
                        dk.c0(i3, tL_error4, ko6Var2, confirmphone, new Object[0]);
                    }
                    if (!tL_error4.text.contains("PHONE_CODE_EMPTY") && !tL_error4.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error4.text.contains("PHONE_CODE_EXPIRED")) {
                            on6Var.c(true);
                            ko6Var2.L1(0, true, null, true);
                            break;
                        }
                    } else {
                        on6Var.w();
                        break;
                    }
                } else {
                    Activity parentActivity = ko6Var2.getParentActivity();
                    if (parentActivity != null) {
                        on6Var.o(new z76(on6Var, parentActivity, (byte) 23));
                        break;
                    }
                }
                break;
            case 28:
                on6 on6Var2 = (on6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                byte b4 = on6Var2.i0;
                ko6 ko6Var3 = on6Var2.v0;
                on6Var2.x(false);
                on6Var2.g0 = false;
                if (tL_error5 != null) {
                    on6Var2.h0 = tL_error5.text;
                    on6Var2.g0 = false;
                    ko6Var3.M1(false, true);
                    if ((b4 == 3 && ((i7 = on6Var2.j0) == 4 || i7 == 2 || i7 == 17 || i7 == 16)) || ((b4 == 2 && ((i6 = on6Var2.j0) == 4 || i6 == 3)) || (b4 == 4 && ((i5 = on6Var2.j0) == 2 || i5 == 17 || i5 == 16)))) {
                        on6Var2.r();
                    }
                    if (b4 == 15) {
                        rv7.e().a(on6Var2, rv7.l4);
                    } else if (b4 == 2) {
                        bm.B3(true);
                        rv7.e().a(on6Var2, rv7.l4);
                    } else if (b4 == 3) {
                        bm.A3(true);
                        rv7.e().a(on6Var2, rv7.m4);
                    }
                    on6Var2.f0 = true;
                    if (b4 != 3) {
                        if (tL_error5.text.contains("PHONE_NUMBER_INVALID")) {
                            ko6Var3.A1(hi6.M0(2131745710, null), hi6.M0(2131748900, "InvalidPhoneNumber"));
                        } else if (tL_error5.text.contains("PHONE_CODE_EMPTY") || tL_error5.text.contains("PHONE_CODE_INVALID")) {
                            on6Var2.w();
                            break;
                        } else if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            on6Var2.c(true);
                            ko6Var3.L1(0, true, null, true);
                            ko6Var3.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error5.text.startsWith("FLOOD_WAIT")) {
                            ko6Var3.A1(hi6.M0(2131745710, null), hi6.M0(2131750641, "FloodWait"));
                        } else {
                            ko6Var3.A1(hi6.M0(2131745710, null), hi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error5.text);
                        }
                        int i16 = 0;
                        while (true) {
                            lm2 lm2Var = on6Var2.f;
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
                    on6Var2.t();
                    on6Var2.s();
                    i8 = ((e) ko6Var3).currentAccount;
                    dlc.h(i8).v(user4);
                    i9 = ((e) ko6Var3).currentAccount;
                    dlc.h(i9).u(true);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(user4);
                    i10 = ((e) ko6Var3).currentAccount;
                    zl7.a0(i10).q1(arrayList4, null, true, true);
                    i11 = ((e) ko6Var3).currentAccount;
                    lj7.s1(i11).j4(user4, false, false);
                    i12 = ((e) ko6Var3).currentAccount;
                    rv7.f(i12).k(49, new Object[0]);
                    ko6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b4 == 3) {
                        bm.U();
                    }
                    on6Var2.o(new bn6(on6Var2, r14));
                    break;
                }
                break;
            default:
                on6 on6Var3 = (on6) this.b;
                Bundle bundle2 = (Bundle) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                on6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                on6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    on6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    on6Var3.j0 = 16;
                }
                on6Var3.v0.r1(bundle2, tL_auth_sentCode, true);
                break;
        }
    }
}
