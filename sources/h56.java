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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h56(Object obj, Object obj2, Object obj3, byte b) {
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
                x56 x56Var = (x56) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                x56Var.e2 = true;
                break;
            case 1:
                r56 r56Var = (r56) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                s56 s56Var = r56Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    x56 x56Var2 = s56Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = x56Var2.m1;
                        if (chatFull != null) {
                            int i2 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i2;
                            if (i2 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            qs7.a0(x56Var2.a).A1(x56Var2.m1.invitesCount, x56Var2.Z1);
                        }
                        oi1 oi1Var = x56Var2.c2;
                        if (oi1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = x56Var2.k1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            yi1 yi1Var = oi1Var.a;
                            ArrayList arrayList = yi1Var.t0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = yuc.h(yi1Var.getAccountInstance().a).n;
                            i = ((e) yi1Var).currentAccount;
                            if (new qh7(i, tL_channelAdminLogEvent, yi1Var.s0, yi1Var.r0, yi1Var.f, yi1Var.X, true).U != ee2.y) {
                                yi1Var.W0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    yi1Var.H0.N = true;
                                    vi1 vi1Var = yi1Var.I;
                                    vi1Var.p(vi1Var.h, size2);
                                    yi1Var.g1();
                                }
                                yi1Var.D0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull2 = x56Var2.m1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (x56Var2.c2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 2:
                h66 h66Var = (h66) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    h66Var.s2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull P0 = cq7.w1(h66Var.a).P0(h66Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = h66Var.s2;
                    }
                    if (h66Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", h66Var.s2.link));
                        b61.j(h66Var.j2).j();
                        h66Var.dismiss();
                    }
                }
                h66Var.r2 = false;
                break;
            case 3:
                d66 d66Var = (d66) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                d66Var.h = null;
                d66Var.c = arrayList2;
                d66Var.d = arrayList3;
                wca wcaVar = d66Var.e;
                wcaVar.f(arrayList2, null);
                h66 h66Var2 = d66Var.n;
                h66Var2.F0(d66Var.f - 1);
                d66Var.f();
                if (!wcaVar.e() && d66Var.b() <= 2) {
                    h66Var2.s1.e(false, true);
                    break;
                }
                break;
            case 4:
                d76 d76Var = (d76) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (d76Var.E != null && overScroller.computeScrollOffset()) {
                    d76Var.e0 = Math.max(0.0f, Math.min(d76Var.d0, overScroller.getCurrY()));
                    d76Var.E.invalidate();
                    d76Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                c7c c7cVar = (c7c) this.d;
                String str = LaunchActivity.I1;
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.j0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject3;
                    launchActivity.V0 = c7cVar;
                    launchActivity.T0 = mk4.t(null, tL_wallPaper.document);
                    launchActivity.U0 = tL_wallPaper;
                    mk4.I(c7cVar.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                mc6 mc6Var = (mc6) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str2 = LaunchActivity.I1;
                try {
                    mc6Var.run();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                if (tLObject4 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject4;
                    el.u0(launchActivity2, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                le6 le6Var = (le6) this.d;
                String str3 = LaunchActivity.I1;
                cq7.w1(launchActivity3.S).o4(user2, true, false);
                le6Var.a(user2);
                break;
            case 8:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                wx1 wx1Var = (wx1) this.d;
                TLRPC.User user3 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.I1;
                if (tL_error3 == null) {
                    if (user3 != null && !lvc.D(user3)) {
                        y50.w(uo6.a0(null, null, 2131747753, lvc.k(user3, true)), b61.b0(wx1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    b61.b0(wx1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                mc6 mc6Var2 = (mc6) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str5 = LaunchActivity.I1;
                try {
                    mc6Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        el.u0(launchActivity4, uo6.M0(2131743269, null), true);
                    } else {
                        launchActivity4.G0(el.K(launchActivity4, null, uo6.M0(2131751028, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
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
                    v28.f(launchActivity5.S).k(v28.E5, new Object[0]);
                    launchActivity5.q0(jArr, false);
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                c7c c7cVar2 = (c7c) this.c;
                File file = (File) this.d;
                String str7 = LaunchActivity.I1;
                c7cVar2.b(file, c7cVar2.c);
                cn.g3(new ad6(launchActivity6, b3));
                break;
            case 12:
                vl vlVar = (vl) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) vlVar.b;
                String str10 = LaunchActivity.I1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (d7c.Q0(string) != null && !d7c.Q0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (d7c.Q0(string2) != null && d7c.Q0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || d7c.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        c7c Q0 = d7c.Q0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(Q0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                v28.e().k(v28.C4, Q0, Boolean.FALSE, new int[]{launchActivity7.B0.getMeasuredWidth() / 2, launchActivity7.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                d7c.K1(Q0, false, -1, null);
                                break;
                            }
                        } else {
                            v28.e().k(v28.C4, Q0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = f8c.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(nof.c(intValue));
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
                        rk4.g(e3, true);
                        return;
                    }
                }
                break;
            case 13:
                v28 v28Var = (v28) this.b;
                r28[] r28VarArr = (r28[]) this.c;
                mc6 mc6Var3 = (mc6) this.d;
                v28Var.n(r28VarArr[0], v28.k4);
                mc6Var3.run();
                break;
            case 14:
                ij6 ij6Var = (ij6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                ij6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        el.u0(ij6Var.a, uo6.M0(2131743269, null), true);
                    }
                    bj6 bj6Var = new bj6(ij6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        lrc lrcVar = new lrc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        lrcVar.j0 = bj6Var;
                        ij6Var.v(lrcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = password;
                        twoStepVerificationActivity.I = false;
                        ij6Var.v(twoStepVerificationActivity, false);
                        bj6Var.run();
                        break;
                    }
                }
                break;
            case 15:
                ij6 ij6Var2 = (ij6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (ij6.m == runnableArr2[0]) {
                    ij6.m = null;
                    ij6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 16:
                ij6 ij6Var3 = (ij6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                h56 h56Var = (h56) this.d;
                if (ij6.m == runnableArr3[0]) {
                    ij6.m = null;
                    cn.r(h56Var);
                    ij6Var3.c();
                    ij6Var3.n();
                    break;
                }
                break;
            case 17:
                fj6 fj6Var = (fj6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.User user4 = (TLRPC.User) this.c;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    fj6Var.getMessagesController().p4(tL_users_userFull.users, false);
                    fj6Var.getMessagesController().i4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull2 = userFull;
                t6d.m(user4, false, userFull2 != null && userFull2.video_calls_available, fj6Var.getParentActivity(), userFull2, fj6Var.getAccountInstance());
                break;
            case 18:
                tj6 tj6Var = (tj6) this.b;
                uj6 uj6Var = (uj6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                sj6 sj6Var = tj6Var.h;
                if (sj6Var != null && tj6Var.e == uj6Var) {
                    sj6Var.a(clickableSpan);
                    tj6Var.e = null;
                    tj6Var.b.e(true);
                    break;
                }
                break;
            case 19:
                cn6 cn6Var = (cn6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i4 = cn6Var.e;
                if (!cn6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        cq7.w1(i4).p4(groupcall.users, false);
                        cq7.w1(i4).i4(groupcall.chats, false);
                        cn6Var.s = groupcall.call;
                        v28.f(i4).k(v28.H2, Long.valueOf(cn6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        cn.g3(new an6(cn6Var, b2));
                    }
                    if (cn6Var.L) {
                        Runnable runnable2 = cn6Var.N;
                        if (runnable2 != null) {
                            cn.r(runnable2);
                        }
                        an6 an6Var = new an6(cn6Var, b);
                        cn6Var.N = an6Var;
                        cn.h3(an6Var, cn6Var.o() ? 5000 : 20000);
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
                bq6 bq6Var = (bq6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(bq6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    rk4.g(e4, true);
                }
                cn.h3(new h56((Object) bq6Var, (Object) viewGroup, (Object) gLSurfaceView, (byte) 22), 100L);
                break;
            case 22:
                bq6 bq6Var2 = (bq6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    rk4.g(e5, true);
                }
                bq6Var2.M = true;
                bq6Var2.finishFragment();
                break;
            case 23:
                bq6 bq6Var3 = (bq6) this.b;
                ef[] efVarArr = (ef[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                efVarArr[0] = null;
                bq6Var3.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                bq6Var3.finishFragment();
                break;
            case 24:
                pq6 pq6Var = (pq6) this.b;
                oq6 oq6Var = (oq6) this.c;
                oq6 oq6Var2 = (oq6) this.d;
                ArrayList arrayList4 = pq6Var.M;
                if (oq6Var != null) {
                    arrayList4.remove(oq6Var);
                }
                arrayList4.add(oq6Var2);
                pq6Var.N.k(oq6Var2.a, oq6Var2);
                pq6.q();
                v28.e().k(v28.M4, new Object[0]);
                break;
            case 25:
                ((bv6) this.b).W1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 26:
                ((bv6) this.b).F1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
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
                ns6 ns6Var = (ns6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                bv6 bv6Var = ns6Var.d0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || bv6Var.J != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            bv6Var.S1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        bv6Var.F1(bundle2, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    bv6Var.finishFragment();
                    bv6Var.j0.run();
                    break;
                }
                break;
            default:
                nt6 nt6Var = (nt6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                nt6Var.S = fileLocation;
                nt6Var.T = photoSize2.location;
                nt6Var.e.m(tz5.e(fileLocation), "50_50", nt6Var.f, null);
                break;
        }
    }

    public /* synthetic */ h56(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
