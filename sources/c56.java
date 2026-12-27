// default package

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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c56(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ActionBarLayout actionBarLayout;
        byte b = 5;
        byte b2 = 4;
        byte b3 = 2;
        TLRPC.UserFull userFull = null;
        switch (this.a) {
            case 0:
                s56 s56Var = (s56) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                s56Var.e2 = true;
                break;
            case 1:
                m56 m56Var = (m56) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                n56 n56Var = m56Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof tlc;
                    s56 s56Var2 = n56Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = s56Var2.m1;
                        if (chatFull != null) {
                            int i2 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i2;
                            if (i2 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            at7.b0(s56Var2.a).B1(s56Var2.m1.invitesCount, s56Var2.Z1);
                        }
                        ki1 ki1Var = s56Var2.c2;
                        if (ki1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = s56Var2.k1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            ui1 ui1Var = ki1Var.a;
                            ArrayList arrayList = ui1Var.t0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = mfe.h(ui1Var.getAccountInstance().a).n;
                            i = ((e) ui1Var).currentAccount;
                            if (new vh7(i, tL_channelAdminLogEvent, ui1Var.s0, ui1Var.r0, ui1Var.f, ui1Var.X, true).U != xd2.y) {
                                ui1Var.W0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    ui1Var.H0.N = true;
                                    ri1 ri1Var = ui1Var.I;
                                    ri1Var.p(ri1Var.h, size2);
                                    ui1Var.g1();
                                }
                                ui1Var.D0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        tlc tlcVar = (tlc) tLObject;
                        TLRPC.ChatFull chatFull2 = s56Var2.m1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = tlcVar.new_invite;
                        }
                        if (s56Var2.c2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 2:
                c66 c66Var = (c66) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    c66Var.s2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull P0 = kq7.w1(c66Var.a).P0(c66Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = c66Var.s2;
                    }
                    if (c66Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", c66Var.s2.link));
                        x51.j(c66Var.j2).j();
                        c66Var.dismiss();
                    }
                }
                c66Var.r2 = false;
                break;
            case 3:
                y56 y56Var = (y56) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                y56Var.h = null;
                y56Var.c = arrayList2;
                y56Var.d = arrayList3;
                oda odaVar = y56Var.e;
                odaVar.f(arrayList2, null);
                c66 c66Var2 = y56Var.n;
                c66Var2.F0(y56Var.f - 1);
                y56Var.f();
                if (!odaVar.e() && y56Var.b() <= 2) {
                    c66Var2.s1.e(false, true);
                    break;
                }
                break;
            case 4:
                y66 y66Var = (y66) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (y66Var.E != null && overScroller.computeScrollOffset()) {
                    y66Var.e0 = Math.max(0.0f, Math.min(y66Var.d0, overScroller.getCurrY()));
                    y66Var.E.invalidate();
                    y66Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                nrd nrdVar = (nrd) this.d;
                String str = LaunchActivity.I1;
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.j0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject3;
                    launchActivity.V0 = nrdVar;
                    launchActivity.T0 = hk4.t(null, tL_wallPaper.document);
                    launchActivity.U0 = tL_wallPaper;
                    hk4.I(nrdVar.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                hc6 hc6Var = (hc6) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str2 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                if (tLObject4 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject4;
                    dl.u0(launchActivity2, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                ge6 ge6Var = (ge6) this.d;
                String str3 = LaunchActivity.I1;
                kq7.w1(launchActivity3.S).p4(user2, true, false);
                ge6Var.a(user2);
                break;
            case 8:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                rx1 rx1Var = (rx1) this.d;
                TLRPC.User user3 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.I1;
                if (tL_error3 == null) {
                    if (user3 != null && !zfe.D(user3)) {
                        w50.w(qo6.a0(null, null, 2131747753, zfe.k(user3, true)), x51.b0(rx1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    x51.b0(rx1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                hc6 hc6Var2 = (hc6) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str5 = LaunchActivity.I1;
                try {
                    hc6Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        dl.u0(launchActivity4, qo6.M0(2131743269, null), true);
                    } else {
                        launchActivity4.G0(dl.K(launchActivity4, null, qo6.M0(2131751028, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 10:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str6 = LaunchActivity.I1;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    e38.f(launchActivity5.S).k(e38.E5, new Object[0]);
                    launchActivity5.q0(jArr, false);
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                nrd nrdVar2 = (nrd) this.c;
                File file = (File) this.d;
                String str7 = LaunchActivity.I1;
                nrdVar2.b(file, nrdVar2.c);
                an.h3(new vc6(launchActivity6, b3));
                break;
            case 12:
                tl tlVar = (tl) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) tlVar.b;
                String str10 = LaunchActivity.I1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (ord.Q0(string) != null && !ord.Q0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (ord.Q0(string2) != null && ord.Q0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || ord.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        nrd Q0 = ord.Q0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(Q0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                e38.e().k(e38.C4, Q0, Boolean.FALSE, new int[]{launchActivity7.B0.getMeasuredWidth() / 2, launchActivity7.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                ord.K1(Q0, false, -1, null);
                                break;
                            }
                        } else {
                            e38.e().k(e38.C4, Q0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = qsd.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(j9h.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.z0(true);
                        if (an.S1() && (actionBarLayout = launchActivity7.u0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        mk4.g(e3, true);
                        return;
                    }
                }
                break;
            case 13:
                e38 e38Var = (e38) this.b;
                a38[] a38VarArr = (a38[]) this.c;
                hc6 hc6Var3 = (hc6) this.d;
                e38Var.n(a38VarArr[0], e38.k4);
                hc6Var3.run();
                break;
            case 14:
                ej6 ej6Var = (ej6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                ej6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.j0(password, false)) {
                        dl.u0(ej6Var.a, qo6.M0(2131743269, null), true);
                    }
                    xi6 xi6Var = new xi6(ej6Var, str13, (byte) 1);
                    if (!password.has_password) {
                        ybe ybeVar = new ybe(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        ybeVar.j0 = xi6Var;
                        ej6Var.v(ybeVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = password;
                        twoStepVerificationActivity.I = false;
                        ej6Var.v(twoStepVerificationActivity, false);
                        xi6Var.run();
                        break;
                    }
                }
                break;
            case 15:
                ej6 ej6Var2 = (ej6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (ej6.m == runnableArr2[0]) {
                    ej6.m = null;
                    ej6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 16:
                ej6 ej6Var3 = (ej6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                c56 c56Var = (c56) this.d;
                if (ej6.m == runnableArr3[0]) {
                    ej6.m = null;
                    an.r(c56Var);
                    ej6Var3.c();
                    ej6Var3.n();
                    break;
                }
                break;
            case 17:
                bj6 bj6Var = (bj6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.User user4 = (TLRPC.User) this.c;
                if (tLObject6 instanceof mqc) {
                    mqc mqcVar = (mqc) tLObject6;
                    bj6Var.getMessagesController().q4(mqcVar.users, false);
                    bj6Var.getMessagesController().j4(mqcVar.chats, false);
                    userFull = mqcVar.full_user;
                }
                TLRPC.UserFull userFull2 = userFull;
                lre.m(user4, false, userFull2 != null && userFull2.video_calls_available, bj6Var.getParentActivity(), userFull2, bj6Var.getAccountInstance());
                break;
            case 18:
                pj6 pj6Var = (pj6) this.b;
                qj6 qj6Var = (qj6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                oj6 oj6Var = pj6Var.h;
                if (oj6Var != null && pj6Var.e == qj6Var) {
                    oj6Var.a(clickableSpan);
                    pj6Var.e = null;
                    pj6Var.b.e(true);
                    break;
                }
                break;
            case 19:
                ym6 ym6Var = (ym6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i4 = ym6Var.e;
                if (!ym6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        kq7.w1(i4).q4(groupcall.users, false);
                        kq7.w1(i4).j4(groupcall.chats, false);
                        ym6Var.s = groupcall.call;
                        e38.f(i4).k(e38.H2, Long.valueOf(ym6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        an.h3(new wm6(ym6Var, b2));
                    }
                    if (ym6Var.L) {
                        Runnable runnable2 = ym6Var.N;
                        if (runnable2 != null) {
                            an.r(runnable2);
                        }
                        wm6 wm6Var = new wm6(ym6Var, b);
                        ym6Var.N = wm6Var;
                        an.i3(wm6Var, ym6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 20:
                int[] iArr2 = (int[]) this.b;
                int[] iArr3 = (int[]) this.c;
                Runnable runnable3 = (Runnable) this.d;
                int i5 = iArr2[0] + 1;
                iArr2[0] = i5;
                if (i5 >= iArr3[0] && runnable3 != null) {
                    runnable3.run();
                    break;
                }
                break;
            case 21:
                xp6 xp6Var = (xp6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(xp6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    mk4.g(e4, true);
                }
                an.i3(new c56((Object) xp6Var, (Object) viewGroup, (Object) gLSurfaceView, (byte) 22), 100L);
                break;
            case 22:
                xp6 xp6Var2 = (xp6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    mk4.g(e5, true);
                }
                xp6Var2.M = true;
                xp6Var2.finishFragment();
                break;
            case 23:
                xp6 xp6Var3 = (xp6) this.b;
                df[] dfVarArr = (df[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                dfVarArr[0] = null;
                xp6Var3.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                xp6Var3.finishFragment();
                break;
            case 24:
                lq6 lq6Var = (lq6) this.b;
                kq6 kq6Var = (kq6) this.c;
                kq6 kq6Var2 = (kq6) this.d;
                ArrayList arrayList4 = lq6Var.M;
                if (kq6Var != null) {
                    arrayList4.remove(kq6Var);
                }
                arrayList4.add(kq6Var2);
                lq6Var.N.k(kq6Var2.a, kq6Var2);
                lq6.q();
                e38.e().k(e38.M4, new Object[0]);
                break;
            case 25:
                ((xu6) this.b).W1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 26:
                ((xu6) this.b).F1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                break;
            case 27:
                f10 f10Var = (f10) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(f10Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 28:
                js6 js6Var = (js6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                xu6 xu6Var = js6Var.d0;
                if (!(tLObject8 instanceof chc) || xu6Var.J != 3) {
                    if (!(tLObject8 instanceof dhc)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            xu6Var.S1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        xu6Var.F1(bundle2, ((dhc) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    xu6Var.finishFragment();
                    xu6Var.j0.run();
                    break;
                }
                break;
            default:
                jt6 jt6Var = (jt6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                jt6Var.S = fileLocation;
                jt6Var.T = photoSize2.location;
                jt6Var.e.m(oz5.e(fileLocation), "50_50", jt6Var.f, null);
                break;
        }
    }

    public /* synthetic */ c56(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
