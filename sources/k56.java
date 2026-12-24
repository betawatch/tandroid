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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k56(Object obj, Object obj2, Object obj3, byte b) {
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
        byte b3 = 3;
        TLRPC.UserFull userFull = null;
        switch (this.a) {
            case 0:
                a66 a66Var = (a66) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                a66Var.e2 = true;
                break;
            case 1:
                u56 u56Var = (u56) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                v56 v56Var = u56Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    a66 a66Var2 = v56Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = a66Var2.m1;
                        if (chatFull != null) {
                            int i2 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i2;
                            if (i2 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            et7.a0(a66Var2.a).A1(a66Var2.m1.invitesCount, a66Var2.Z1);
                        }
                        qi1 qi1Var = a66Var2.c2;
                        if (qi1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = a66Var2.k1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            aj1 aj1Var = qi1Var.a;
                            ArrayList arrayList = aj1Var.t0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = hwc.h(aj1Var.getAccountInstance().a).n;
                            i = ((e) aj1Var).currentAccount;
                            if (new fi7(i, tL_channelAdminLogEvent, aj1Var.s0, aj1Var.r0, aj1Var.f, aj1Var.X, true).U != fe2.y) {
                                aj1Var.W0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    aj1Var.H0.N = true;
                                    xi1 xi1Var = aj1Var.I;
                                    xi1Var.p(xi1Var.h, size2);
                                    aj1Var.g1();
                                }
                                aj1Var.D0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull2 = a66Var2.m1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (a66Var2.c2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 2:
                k66 k66Var = (k66) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    k66Var.s2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull O0 = pq7.v1(k66Var.a).O0(k66Var.o2);
                    if (O0 != null) {
                        O0.exported_invite = k66Var.s2;
                    }
                    if (k66Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", k66Var.s2.link));
                        d61.j(k66Var.j2).j();
                        k66Var.dismiss();
                    }
                }
                k66Var.r2 = false;
                break;
            case 3:
                g66 g66Var = (g66) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                g66Var.h = null;
                g66Var.c = arrayList2;
                g66Var.d = arrayList3;
                wda wdaVar = g66Var.e;
                wdaVar.f(arrayList2, null);
                k66 k66Var2 = g66Var.n;
                k66Var2.F0(g66Var.f - 1);
                g66Var.f();
                if (!wdaVar.e() && g66Var.b() <= 2) {
                    k66Var2.s1.e(false, true);
                    break;
                }
                break;
            case 4:
                g76 g76Var = (g76) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (g76Var.E != null && overScroller.computeScrollOffset()) {
                    g76Var.e0 = Math.max(0.0f, Math.min(g76Var.d0, overScroller.getCurrY()));
                    g76Var.E.invalidate();
                    g76Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                pc6 pc6Var = (pc6) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str = LaunchActivity.J1;
                try {
                    pc6Var.run();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    el.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                k8c k8cVar = (k8c) this.d;
                String str2 = LaunchActivity.J1;
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.j0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.V0 = k8cVar;
                    launchActivity2.T0 = ok4.t(null, tL_wallPaper.document);
                    launchActivity2.U0 = tL_wallPaper;
                    ok4.I(k8cVar.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                pc6 pc6Var2 = (pc6) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                String str3 = LaunchActivity.J1;
                try {
                    pc6Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error3.text)) {
                        el.u0(launchActivity3, xo6.M0(2131743266, null), true);
                    } else {
                        launchActivity3.G0(el.K(launchActivity3, null, xo6.M0(2131751028, null) + "\n" + tL_error3.text));
                    }
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 8:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                yx1 yx1Var = (yx1) this.d;
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.J1;
                if (tL_error4 == null) {
                    if (user2 != null && !uwc.D(user2)) {
                        y50.w(xo6.a0(null, null, 2131747750, uwc.k(user2, true)), d61.b0(yx1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    d61.b0(yx1Var).g0(tL_error4, false);
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TLRPC.User user3 = (TLRPC.User) this.c;
                le6 le6Var = (le6) this.d;
                String str5 = LaunchActivity.J1;
                pq7.v1(launchActivity4.S).n4(user3, true, false);
                le6Var.a(user3);
                break;
            case 10:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str6 = LaunchActivity.J1;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    j38.f(launchActivity5.S).k(j38.E5, new Object[0]);
                    launchActivity5.q0(jArr, false);
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                k8c k8cVar2 = (k8c) this.c;
                File file = (File) this.d;
                String str7 = LaunchActivity.J1;
                k8cVar2.b(file, k8cVar2.c);
                cn.g3(new zc6(launchActivity6, b3));
                break;
            case 12:
                vl vlVar = (vl) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) vlVar.b;
                String str10 = LaunchActivity.J1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (l8c.Q0(string) != null && !l8c.Q0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (l8c.Q0(string2) != null && l8c.Q0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || l8c.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        k8c Q0 = l8c.Q0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(Q0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                j38.e().k(j38.C4, Q0, Boolean.FALSE, new int[]{launchActivity7.B0.getMeasuredWidth() / 2, launchActivity7.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                l8c.K1(Q0, false, -1, null);
                                break;
                            }
                        } else {
                            j38.e().k(j38.C4, Q0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = n9c.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(tpf.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.z0(true);
                        if (cn.S1() && (actionBarLayout = launchActivity7.u0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        tk4.g(e3, true);
                        return;
                    }
                }
                break;
            case 13:
                j38 j38Var = (j38) this.b;
                f38[] f38VarArr = (f38[]) this.c;
                pc6 pc6Var3 = (pc6) this.d;
                j38Var.n(f38VarArr[0], j38.k4);
                pc6Var3.run();
                break;
            case 14:
                kj6 kj6Var = (kj6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                kj6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        el.u0(kj6Var.a, xo6.M0(2131743266, null), true);
                    }
                    dj6 dj6Var = new dj6(kj6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        usc uscVar = new usc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        uscVar.j0 = dj6Var;
                        kj6Var.v(uscVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = password;
                        twoStepVerificationActivity.I = false;
                        kj6Var.v(twoStepVerificationActivity, false);
                        dj6Var.run();
                        break;
                    }
                }
                break;
            case 15:
                kj6 kj6Var2 = (kj6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (kj6.m == runnableArr2[0]) {
                    kj6.m = null;
                    kj6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 16:
                kj6 kj6Var3 = (kj6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                k56 k56Var = (k56) this.d;
                if (kj6.m == runnableArr3[0]) {
                    kj6.m = null;
                    cn.r(k56Var);
                    kj6Var3.c();
                    kj6Var3.n();
                    break;
                }
                break;
            case 17:
                hj6 hj6Var = (hj6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.User user4 = (TLRPC.User) this.c;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    hj6Var.getMessagesController().o4(tL_users_userFull.users, false);
                    hj6Var.getMessagesController().h4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull2 = userFull;
                d8d.m(user4, false, userFull2 != null && userFull2.video_calls_available, hj6Var.getParentActivity(), userFull2, hj6Var.getAccountInstance());
                break;
            case 18:
                vj6 vj6Var = (vj6) this.b;
                wj6 wj6Var = (wj6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                uj6 uj6Var = vj6Var.h;
                if (uj6Var != null && vj6Var.e == wj6Var) {
                    uj6Var.a(clickableSpan);
                    vj6Var.e = null;
                    vj6Var.b.e(true);
                    break;
                }
                break;
            case 19:
                fn6 fn6Var = (fn6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i4 = fn6Var.e;
                if (!fn6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        pq7.v1(i4).o4(groupcall.users, false);
                        pq7.v1(i4).h4(groupcall.chats, false);
                        fn6Var.s = groupcall.call;
                        j38.f(i4).k(j38.H2, Long.valueOf(fn6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        cn.g3(new dn6(fn6Var, b2));
                    }
                    if (fn6Var.L) {
                        Runnable runnable2 = fn6Var.N;
                        if (runnable2 != null) {
                            cn.r(runnable2);
                        }
                        dn6 dn6Var = new dn6(fn6Var, b);
                        fn6Var.N = dn6Var;
                        cn.h3(dn6Var, fn6Var.o() ? 5000 : 20000);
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
                eq6 eq6Var = (eq6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(eq6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    tk4.g(e4, true);
                }
                cn.h3(new k56((Object) eq6Var, (Object) viewGroup, (Object) gLSurfaceView, (byte) 22), 100L);
                break;
            case 22:
                eq6 eq6Var2 = (eq6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    tk4.g(e5, true);
                }
                eq6Var2.M = true;
                eq6Var2.finishFragment();
                break;
            case 23:
                eq6 eq6Var3 = (eq6) this.b;
                ef[] efVarArr = (ef[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                efVarArr[0] = null;
                eq6Var3.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                eq6Var3.finishFragment();
                break;
            case 24:
                sq6 sq6Var = (sq6) this.b;
                rq6 rq6Var = (rq6) this.c;
                rq6 rq6Var2 = (rq6) this.d;
                ArrayList arrayList4 = sq6Var.M;
                if (rq6Var != null) {
                    arrayList4.remove(rq6Var);
                }
                arrayList4.add(rq6Var2);
                sq6Var.N.k(rq6Var2.a, rq6Var2);
                sq6.q();
                j38.e().k(j38.M4, new Object[0]);
                break;
            case 25:
                ((ev6) this.b).W1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 26:
                ((ev6) this.b).F1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                break;
            case 27:
                h10 h10Var = (h10) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(h10Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 28:
                ps6 ps6Var = (ps6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                ev6 ev6Var = ps6Var.d0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || ev6Var.J != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            ev6Var.S1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        ev6Var.F1(bundle2, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    ev6Var.finishFragment();
                    ev6Var.j0.run();
                    break;
                }
                break;
            default:
                qt6 qt6Var = (qt6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                qt6Var.S = fileLocation;
                qt6Var.T = photoSize2.location;
                qt6Var.e.m(xz5.e(fileLocation), "50_50", qt6Var.f, null);
                break;
        }
    }

    public /* synthetic */ k56(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
