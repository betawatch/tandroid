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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pz5(Object obj, Object obj2, Object obj3, byte b) {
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
                qz5 qz5Var = (qz5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                qz5Var.h = null;
                qz5Var.c = arrayList;
                qz5Var.d = arrayList2;
                m4a m4aVar = qz5Var.e;
                m4aVar.f(arrayList, null);
                uz5 uz5Var = qz5Var.n;
                uz5Var.E0(qz5Var.f - 1);
                qz5Var.f();
                if (!m4aVar.e() && qz5Var.b() <= 2) {
                    uz5Var.p1.e(false, true);
                    break;
                }
                break;
            case 1:
                q06 q06Var = (q06) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (q06Var.E != null && overScroller.computeScrollOffset()) {
                    q06Var.e0 = Math.max(0.0f, Math.min(q06Var.d0, overScroller.getCurrY()));
                    q06Var.E.invalidate();
                    q06Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                uxb uxbVar = (uxb) this.d;
                String str = LaunchActivity.D1;
                if (!(tLObject instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                    launchActivity.S0 = uxbVar;
                    launchActivity.Q0 = uf4.s(null, tL_wallPaper.document);
                    launchActivity.R0 = tL_wallPaper;
                    uf4.H(uxbVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                x76 x76Var = (x76) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str2 = LaunchActivity.D1;
                try {
                    x76Var.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(launchActivity2, fi6.M0(2131743378, null), true);
                    } else {
                        launchActivity2.F0(dk.K(launchActivity2, null, fi6.M0(2131751064, null) + "\n" + tL_error.text));
                    }
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 4:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str3 = LaunchActivity.D1;
                if (tL_error2 == null) {
                    if (user != null && !klc.D(user)) {
                        o40.w(fi6.a0(null, null, 2131747830, klc.k(user, true)), m41.b0(gw1Var), R.raw.contact_check, 36);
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
                t76 t76Var = (t76) this.d;
                String str4 = LaunchActivity.D1;
                ij7.s1(launchActivity3.P).j4(user2, true, false);
                t76Var.a(user2);
                break;
            case 6:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.D1;
                int i13 = iArr[0] - 1;
                iArr[0] = i13;
                if (i13 == 0) {
                    ov7.f(launchActivity4.P).k(ov7.A5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                uxb uxbVar2 = (uxb) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.D1;
                uxbVar2.b(file, uxbVar2.c);
                bm.f3(new i66(launchActivity5, b2));
                break;
            case 8:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                x76 x76Var2 = (x76) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str7 = LaunchActivity.D1;
                try {
                    x76Var2.run();
                } catch (Exception e2) {
                    zf4.g(e2, true);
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
                        if (vxb.O0(string) != null && !vxb.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (vxb.O0(string2) != null && vxb.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z = "night".equals(str8) || !("day".equals(str8) || vxb.I.o());
                        if (z) {
                            str11 = str12;
                        }
                        uxb O0 = vxb.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z ? "night" : "day");
                        sb.append(" (");
                        sb.append(O0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                ov7.e().k(ov7.y4, O0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                                break;
                            } else {
                                vxb.J1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            ov7.e().k(ov7.y4, O0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = xyb.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(fbf.c(intValue));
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
                        zf4.g(e3, true);
                        return;
                    }
                }
                break;
            case 10:
                ov7 ov7Var = (ov7) this.b;
                kv7[] kv7VarArr = (kv7[]) this.c;
                x76 x76Var3 = (x76) this.d;
                ov7Var.n(kv7VarArr[0], ov7.g4);
                x76Var3.run();
                break;
            case 11:
                sc6 sc6Var = (sc6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str13 = (String) this.d;
                sc6Var.c();
                if (tLObject3 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    if (!TwoStepVerificationActivity.c0(password, false)) {
                        dk.u0(sc6Var.a, fi6.M0(2131743378, null), true);
                    }
                    lc6 lc6Var = new lc6(sc6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        mhc mhcVar = new mhc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, password);
                        mhcVar.g0 = lc6Var;
                        sc6Var.v(mhcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.E = password;
                        twoStepVerificationActivity.F = false;
                        sc6Var.v(twoStepVerificationActivity, false);
                        lc6Var.run();
                        break;
                    }
                }
                break;
            case 12:
                sc6 sc6Var2 = (sc6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (sc6.m == runnableArr2[0]) {
                    sc6.m = null;
                    sc6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 13:
                sc6 sc6Var3 = (sc6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                pz5 pz5Var = (pz5) this.d;
                if (sc6.m == runnableArr3[0]) {
                    sc6.m = null;
                    bm.r(pz5Var);
                    sc6Var3.c();
                    sc6Var3.n();
                    break;
                }
                break;
            case 14:
                pc6 pc6Var = (pc6) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.d;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    pc6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    pc6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                zuc.m(user3, false, userFull != null && userFull.video_calls_available, pc6Var.getParentActivity(), userFull, pc6Var.getAccountInstance());
                break;
            case 15:
                dd6 dd6Var = (dd6) this.b;
                ed6 ed6Var = (ed6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                cd6 cd6Var = dd6Var.h;
                if (cd6Var != null && dd6Var.e == ed6Var) {
                    cd6Var.a(clickableSpan);
                    dd6Var.e = null;
                    dd6Var.b.e(true);
                    break;
                }
                break;
            case 16:
                ng6 ng6Var = (ng6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i14 = ng6Var.e;
                if (!ng6Var.w) {
                    if (tLObject5 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                        ij7.s1(i14).k4(groupcall.users, false);
                        ij7.s1(i14).d4(groupcall.chats, false);
                        ng6Var.s = groupcall.call;
                        ov7.f(i14).k(ov7.H2, Long.valueOf(ng6Var.s.id));
                    } else if (tL_error3 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error3.text)) {
                        bm.f3(new lg6(ng6Var, b));
                    }
                    if (ng6Var.I) {
                        Runnable runnable2 = ng6Var.K;
                        if (runnable2 != null) {
                            bm.r(runnable2);
                        }
                        lg6 lg6Var = new lg6(ng6Var, r14);
                        ng6Var.K = lg6Var;
                        bm.g3(lg6Var, ng6Var.o() ? 5000 : 20000);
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
                lj6 lj6Var = (lj6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(lj6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
                bm.g3(new pz5(lj6Var, viewGroup, gLSurfaceView, (byte) 19), 100L);
                break;
            case 19:
                lj6 lj6Var2 = (lj6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                lj6Var2.J = true;
                lj6Var2.finishFragment();
                break;
            case 20:
                lj6 lj6Var3 = (lj6) this.b;
                de[] deVarArr = (de[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                lj6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                lj6Var3.finishFragment();
                break;
            case 21:
                zj6 zj6Var = (zj6) this.b;
                yj6 yj6Var = (yj6) this.c;
                yj6 yj6Var2 = (yj6) this.d;
                ArrayList arrayList3 = zj6Var.J;
                if (yj6Var != null) {
                    arrayList3.remove(yj6Var);
                }
                arrayList3.add(yj6Var2);
                zj6Var.K.k(yj6Var2.a, yj6Var2);
                zj6.q();
                ov7.e().k(ov7.I4, new Object[0]);
                break;
            case 22:
                ((io6) this.b).H1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 23:
                ((io6) this.b).r1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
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
                vl6 vl6Var = (vl6) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                io6 io6Var = vl6Var.a0;
                if (!(tLObject6 instanceof TL_account.TL_emailVerified) || io6Var.G != 3) {
                    if (!(tLObject6 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject6 instanceof TLRPC.TL_auth_authorization) {
                            io6Var.D1((TLRPC.TL_auth_authorization) tLObject6, false);
                            break;
                        }
                    } else {
                        io6Var.r1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject6).sent_code, true);
                        break;
                    }
                } else {
                    io6Var.finishFragment();
                    io6Var.g0.run();
                    break;
                }
                break;
            case 26:
                vm6 vm6Var = (vm6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                vm6Var.O = fileLocation;
                vm6Var.P = photoSize2.location;
                vm6Var.e.n(qt5.e(fileLocation), "50_50", vm6Var.f, null);
                break;
            case 27:
                mn6 mn6Var = (mn6) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b3 = mn6Var.i0;
                io6 io6Var2 = mn6Var.v0;
                mn6Var.x(false);
                mn6Var.g0 = false;
                if (tL_error4 != null) {
                    mn6Var.h0 = tL_error4.text;
                    if ((b3 == 3 && ((i4 = mn6Var.j0) == 4 || i4 == 2 || i4 == 17 || i4 == 16)) || ((b3 == 2 && ((i2 = mn6Var.j0) == 4 || i2 == 3)) || (b3 == 4 && ((i = mn6Var.j0) == 2 || i == 17 || i == 16)))) {
                        mn6Var.r();
                    }
                    if (b3 == 15) {
                        ov7.e().a(mn6Var, ov7.l4);
                    } else if (b3 == 2) {
                        bm.B3(true);
                        ov7.e().a(mn6Var, ov7.l4);
                    } else if (b3 == 3) {
                        bm.A3(true);
                        ov7.e().a(mn6Var, ov7.m4);
                    }
                    mn6Var.f0 = true;
                    if (b3 != 3) {
                        i3 = ((e) io6Var2).currentAccount;
                        dk.c0(i3, tL_error4, io6Var2, confirmphone, new Object[0]);
                    }
                    if (!tL_error4.text.contains("PHONE_CODE_EMPTY") && !tL_error4.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error4.text.contains("PHONE_CODE_EXPIRED")) {
                            mn6Var.c(true);
                            io6Var2.L1(0, true, null, true);
                            break;
                        }
                    } else {
                        mn6Var.w();
                        break;
                    }
                } else {
                    Activity parentActivity = io6Var2.getParentActivity();
                    if (parentActivity != null) {
                        mn6Var.o(new x76(mn6Var, parentActivity, (byte) 23));
                        break;
                    }
                }
                break;
            case 28:
                mn6 mn6Var2 = (mn6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                byte b4 = mn6Var2.i0;
                io6 io6Var3 = mn6Var2.v0;
                mn6Var2.x(false);
                mn6Var2.g0 = false;
                if (tL_error5 != null) {
                    mn6Var2.h0 = tL_error5.text;
                    mn6Var2.g0 = false;
                    io6Var3.M1(false, true);
                    if ((b4 == 3 && ((i7 = mn6Var2.j0) == 4 || i7 == 2 || i7 == 17 || i7 == 16)) || ((b4 == 2 && ((i6 = mn6Var2.j0) == 4 || i6 == 3)) || (b4 == 4 && ((i5 = mn6Var2.j0) == 2 || i5 == 17 || i5 == 16)))) {
                        mn6Var2.r();
                    }
                    if (b4 == 15) {
                        ov7.e().a(mn6Var2, ov7.l4);
                    } else if (b4 == 2) {
                        bm.B3(true);
                        ov7.e().a(mn6Var2, ov7.l4);
                    } else if (b4 == 3) {
                        bm.A3(true);
                        ov7.e().a(mn6Var2, ov7.m4);
                    }
                    mn6Var2.f0 = true;
                    if (b4 != 3) {
                        if (tL_error5.text.contains("PHONE_NUMBER_INVALID")) {
                            io6Var3.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, "InvalidPhoneNumber"));
                        } else if (tL_error5.text.contains("PHONE_CODE_EMPTY") || tL_error5.text.contains("PHONE_CODE_INVALID")) {
                            mn6Var2.w();
                            break;
                        } else if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            mn6Var2.c(true);
                            io6Var3.L1(0, true, null, true);
                            io6Var3.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error5.text.startsWith("FLOOD_WAIT")) {
                            io6Var3.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, "FloodWait"));
                        } else {
                            io6Var3.A1(fi6.M0(2131745710, null), fi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error5.text);
                        }
                        int i16 = 0;
                        while (true) {
                            lm2 lm2Var = mn6Var2.f;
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
                    mn6Var2.t();
                    mn6Var2.s();
                    i8 = ((e) io6Var3).currentAccount;
                    wkc.h(i8).v(user4);
                    i9 = ((e) io6Var3).currentAccount;
                    wkc.h(i9).u(true);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(user4);
                    i10 = ((e) io6Var3).currentAccount;
                    wl7.a0(i10).p1(arrayList4, null, true, true);
                    i11 = ((e) io6Var3).currentAccount;
                    ij7.s1(i11).j4(user4, false, false);
                    i12 = ((e) io6Var3).currentAccount;
                    ov7.f(i12).k(49, new Object[0]);
                    io6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b4 == 3) {
                        bm.U();
                    }
                    mn6Var2.o(new zm6(mn6Var2, r14));
                    break;
                }
                break;
            default:
                mn6 mn6Var3 = (mn6) this.b;
                Bundle bundle2 = (Bundle) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                mn6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                mn6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    mn6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    mn6Var3.j0 = 16;
                }
                mn6Var3.v0.r1(bundle2, tL_auth_sentCode, true);
                break;
        }
    }
}
