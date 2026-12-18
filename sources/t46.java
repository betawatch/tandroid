// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ t46(TLRPC.TL_error tL_error, zw1 zw1Var, TLRPC.User user) {
        this.a = (byte) 5;
        this.c = tL_error;
        this.b = zw1Var;
        this.d = user;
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
        byte b3 = 0;
        switch (this.a) {
            case 0:
                c56 c56Var = (c56) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    c56Var.s2 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = ep7.s1(c56Var.a).N0(c56Var.o2);
                    if (N0 != null) {
                        N0.exported_invite = c56Var.s2;
                    }
                    if (c56Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", c56Var.s2.link));
                        d51.j(c56Var.j2).j();
                        c56Var.dismiss();
                    }
                }
                c56Var.r2 = false;
                break;
            case 1:
                y46 y46Var = (y46) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                y46Var.h = null;
                y46Var.c = arrayList;
                y46Var.d = arrayList2;
                ica icaVar = y46Var.e;
                icaVar.f(arrayList, null);
                c56 c56Var2 = y46Var.n;
                c56Var2.E0(y46Var.f - 1);
                y46Var.f();
                if (!icaVar.e() && y46Var.b() <= 2) {
                    c56Var2.s1.e(false, true);
                    break;
                }
                break;
            case 2:
                y56 y56Var = (y56) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (y56Var.E != null && overScroller.computeScrollOffset()) {
                    y56Var.e0 = Math.max(0.0f, Math.min(y56Var.d0, overScroller.getCurrY()));
                    y56Var.E.invalidate();
                    y56Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                i6c i6cVar = (i6c) this.c;
                String str = LaunchActivity.G1;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                    launchActivity.V0 = i6cVar;
                    launchActivity.T0 = kj4.s(null, tL_wallPaper.document);
                    launchActivity.U0 = tL_wallPaper;
                    kj4.H(i6cVar.I).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 4:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                xb6 xb6Var = (xb6) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                String str2 = LaunchActivity.G1;
                try {
                    xb6Var.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error2.text)) {
                        ek.u0(launchActivity2, on6.M0(2131743342, null), true);
                    } else {
                        launchActivity2.F0(ek.K(launchActivity2, null, on6.M0(2131751064, null) + "\n" + tL_error2.text));
                    }
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 5:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                zw1 zw1Var = (zw1) this.b;
                TLRPC.User user = (TLRPC.User) this.d;
                String str3 = LaunchActivity.G1;
                if (tL_error3 == null) {
                    if (user != null && !muc.D(user)) {
                        y40.w(on6.a0(null, null, 2131747794, muc.k(user, true)), d51.b0(zw1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    d51.b0(zw1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                ed6 ed6Var = (ed6) this.d;
                String str4 = LaunchActivity.G1;
                ep7.s1(launchActivity3.S).j4(user2, true, false);
                ed6Var.a(user2);
                break;
            case 7:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.G1;
                int i13 = iArr[0] - 1;
                iArr[0] = i13;
                if (i13 == 0) {
                    v18.f(launchActivity4.S).k(v18.A5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 8:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                i6c i6cVar2 = (i6c) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.G1;
                i6cVar2.b(file, i6cVar2.c);
                cm.f3(new sb6(launchActivity5, b2));
                break;
            case 9:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                xb6 xb6Var2 = (xb6) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str7 = LaunchActivity.G1;
                try {
                    xb6Var2.run();
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    ek.u0(launchActivity6, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 10:
                vk vkVar = (vk) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) vkVar.b;
                String str10 = LaunchActivity.G1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (j6c.O0(string) != null && !j6c.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (j6c.O0(string2) != null && j6c.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z = "night".equals(str8) || !("day".equals(str8) || j6c.I.o());
                        if (z) {
                            str11 = str12;
                        }
                        i6c O0 = j6c.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z ? "night" : "day");
                        sb.append(" (");
                        sb.append(O0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                v18.e().k(v18.y4, O0, Boolean.FALSE, new int[]{launchActivity7.B0.getMeasuredWidth() / 2, launchActivity7.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                                break;
                            } else {
                                j6c.J1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            v18.e().k(v18.y4, O0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = m7c.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(gnf.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (cm.R1() && (actionBarLayout = launchActivity7.u0) != null) {
                            actionBarLayout.V(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        pj4.g(e3, true);
                        return;
                    }
                }
                break;
            case 11:
                v18 v18Var = (v18) this.b;
                r18[] r18VarArr = (r18[]) this.c;
                xb6 xb6Var3 = (xb6) this.d;
                v18Var.n(r18VarArr[0], v18.g4);
                xb6Var3.run();
                break;
            case 12:
                bi6 bi6Var = (bi6) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str13 = (String) this.c;
                bi6Var.c();
                if (tLObject4 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject4;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        ek.u0(bi6Var.a, on6.M0(2131743342, null), true);
                    }
                    uh6 uh6Var = new uh6(bi6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        mqc mqcVar = new mqc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, password);
                        mqcVar.j0 = uh6Var;
                        bi6Var.v(mqcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = password;
                        twoStepVerificationActivity.I = false;
                        bi6Var.v(twoStepVerificationActivity, false);
                        uh6Var.run();
                        break;
                    }
                }
                break;
            case 13:
                bi6 bi6Var2 = (bi6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (bi6.m == runnableArr2[0]) {
                    bi6.m = null;
                    bi6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 14:
                bi6 bi6Var3 = (bi6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                t46 t46Var = (t46) this.d;
                if (bi6.m == runnableArr3[0]) {
                    bi6.m = null;
                    cm.r(t46Var);
                    bi6Var3.c();
                    bi6Var3.n();
                    break;
                }
                break;
            case 15:
                yh6 yh6Var = (yh6) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.User user3 = (TLRPC.User) this.c;
                if (tLObject5 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject5;
                    yh6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    yh6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                u5d.m(user3, false, userFull != null && userFull.video_calls_available, yh6Var.getParentActivity(), userFull, yh6Var.getAccountInstance());
                break;
            case 16:
                mi6 mi6Var = (mi6) this.b;
                ni6 ni6Var = (ni6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                li6 li6Var = mi6Var.h;
                if (li6Var != null && mi6Var.e == ni6Var) {
                    li6Var.a(clickableSpan);
                    mi6Var.e = null;
                    mi6Var.b.e(true);
                    break;
                }
                break;
            case 17:
                wl6 wl6Var = (wl6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                int i14 = wl6Var.e;
                if (!wl6Var.w) {
                    if (tLObject6 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject6;
                        ep7.s1(i14).k4(groupcall.users, false);
                        ep7.s1(i14).d4(groupcall.chats, false);
                        wl6Var.s = groupcall.call;
                        v18.f(i14).k(v18.H2, Long.valueOf(wl6Var.s.id));
                    } else if (tL_error4 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error4.text)) {
                        cm.f3(new ul6(wl6Var, b));
                    }
                    if (wl6Var.L) {
                        Runnable runnable2 = wl6Var.N;
                        if (runnable2 != null) {
                            cm.r(runnable2);
                        }
                        ul6 ul6Var = new ul6(wl6Var, r14);
                        wl6Var.N = ul6Var;
                        cm.g3(ul6Var, wl6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 18:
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
            case 19:
                vo6 vo6Var = (vo6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(vo6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    pj4.g(e4, true);
                }
                cm.g3(new t46(vo6Var, viewGroup, gLSurfaceView, (byte) 20), 100L);
                break;
            case 20:
                vo6 vo6Var2 = (vo6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    pj4.g(e5, true);
                }
                vo6Var2.M = true;
                vo6Var2.finishFragment();
                break;
            case 21:
                vo6 vo6Var3 = (vo6) this.b;
                ee[] eeVarArr = (ee[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                eeVarArr[0] = null;
                vo6Var3.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                vo6Var3.finishFragment();
                break;
            case 22:
                jp6 jp6Var = (jp6) this.b;
                ip6 ip6Var = (ip6) this.c;
                ip6 ip6Var2 = (ip6) this.d;
                ArrayList arrayList3 = jp6Var.M;
                if (ip6Var != null) {
                    arrayList3.remove(ip6Var);
                }
                arrayList3.add(ip6Var2);
                jp6Var.N.k(ip6Var2.a, ip6Var2);
                jp6.q();
                v18.e().k(v18.I4, new Object[0]);
                break;
            case 23:
                ((ut6) this.b).O1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 24:
                ((ut6) this.b).y1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                break;
            case 25:
                h00 h00Var = (h00) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(h00Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 26:
                fr6 fr6Var = (fr6) this.b;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.c;
                ut6 ut6Var = fr6Var.d0;
                if (!(tLObject7 instanceof TL_account.TL_emailVerified) || ut6Var.J != 3) {
                    if (!(tLObject7 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject7 instanceof TLRPC.TL_auth_authorization) {
                            ut6Var.K1((TLRPC.TL_auth_authorization) tLObject7, false);
                            break;
                        }
                    } else {
                        ut6Var.y1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject7).sent_code, true);
                        break;
                    }
                } else {
                    ut6Var.finishFragment();
                    ut6Var.j0.run();
                    break;
                }
                break;
            case 27:
                fs6 fs6Var = (fs6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                fs6Var.R = fileLocation;
                fs6Var.S = photoSize2.location;
                fs6Var.e.m(qy5.e(fileLocation), "50_50", fs6Var.f, null);
                break;
            case 28:
                ys6 ys6Var = (ys6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b4 = ys6Var.l0;
                ut6 ut6Var2 = ys6Var.y0;
                ys6Var.x(false);
                ys6Var.j0 = false;
                if (tL_error5 != null) {
                    ys6Var.k0 = tL_error5.text;
                    if ((b4 == 3 && ((i4 = ys6Var.m0) == 4 || i4 == 2 || i4 == 17 || i4 == 16)) || ((b4 == 2 && ((i2 = ys6Var.m0) == 4 || i2 == 3)) || (b4 == 4 && ((i = ys6Var.m0) == 2 || i == 17 || i == 16)))) {
                        ys6Var.r();
                    }
                    if (b4 == 15) {
                        v18.e().a(ys6Var, v18.l4);
                    } else if (b4 == 2) {
                        cm.B3(true);
                        v18.e().a(ys6Var, v18.l4);
                    } else if (b4 == 3) {
                        cm.A3(true);
                        v18.e().a(ys6Var, v18.m4);
                    }
                    ys6Var.i0 = true;
                    if (b4 != 3) {
                        i3 = ((e) ut6Var2).currentAccount;
                        ek.c0(i3, tL_error5, ut6Var2, confirmphone, new Object[0]);
                    }
                    if (!tL_error5.text.contains("PHONE_CODE_EMPTY") && !tL_error5.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                            ys6Var.c(true);
                            ut6Var2.S1(0, true, null, true);
                            break;
                        }
                    } else {
                        ys6Var.w();
                        break;
                    }
                } else {
                    Activity parentActivity = ut6Var2.getParentActivity();
                    if (parentActivity != null) {
                        ys6Var.o(new ps6(ys6Var, parentActivity, b3));
                        break;
                    }
                }
                break;
            default:
                ys6 ys6Var2 = (ys6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                byte b5 = ys6Var2.l0;
                ut6 ut6Var3 = ys6Var2.y0;
                ys6Var2.x(false);
                ys6Var2.j0 = false;
                if (tL_error6 != null) {
                    ys6Var2.k0 = tL_error6.text;
                    ys6Var2.j0 = false;
                    ut6Var3.T1(false, true);
                    if ((b5 == 3 && ((i7 = ys6Var2.m0) == 4 || i7 == 2 || i7 == 17 || i7 == 16)) || ((b5 == 2 && ((i6 = ys6Var2.m0) == 4 || i6 == 3)) || (b5 == 4 && ((i5 = ys6Var2.m0) == 2 || i5 == 17 || i5 == 16)))) {
                        ys6Var2.r();
                    }
                    if (b5 == 15) {
                        v18.e().a(ys6Var2, v18.l4);
                    } else if (b5 == 2) {
                        cm.B3(true);
                        v18.e().a(ys6Var2, v18.l4);
                    } else if (b5 == 3) {
                        cm.A3(true);
                        v18.e().a(ys6Var2, v18.m4);
                    }
                    ys6Var2.i0 = true;
                    if (b5 != 3) {
                        if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                            ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131748864, "InvalidPhoneNumber"));
                        } else if (tL_error6.text.contains("PHONE_CODE_EMPTY") || tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            ys6Var2.w();
                            break;
                        } else if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            ys6Var2.c(true);
                            ut6Var3.S1(0, true, null, true);
                            ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error6.text.startsWith("FLOOD_WAIT")) {
                            ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                        } else {
                            ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error6.text);
                        }
                        int i16 = 0;
                        while (true) {
                            on2 on2Var = ys6Var2.f;
                            co2[] co2VarArr = on2Var.f;
                            if (i16 >= co2VarArr.length) {
                                on2Var.e = false;
                                co2VarArr[0].requestFocus();
                                break;
                            } else {
                                co2VarArr[i16].setText("");
                                i16++;
                            }
                        }
                    }
                } else {
                    TLRPC.User user4 = (TLRPC.User) tLObject8;
                    ys6Var2.t();
                    ys6Var2.s();
                    i8 = ((e) ut6Var3).currentAccount;
                    ztc.h(i8).v(user4);
                    i9 = ((e) ut6Var3).currentAccount;
                    ztc.h(i9).u(true);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(user4);
                    i10 = ((e) ut6Var3).currentAccount;
                    sr7.a0(i10).q1(arrayList4, null, true, true);
                    i11 = ((e) ut6Var3).currentAccount;
                    ep7.s1(i11).j4(user4, false, false);
                    i12 = ((e) ut6Var3).currentAccount;
                    v18.f(i12).k(49, new Object[0]);
                    ut6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b5 == 3) {
                        cm.U();
                    }
                    ys6Var2.o(new js6(ys6Var2, r14));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ t46(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    public /* synthetic */ t46(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
