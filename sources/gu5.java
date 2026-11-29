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
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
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
import org.telegram.ui.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gu5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x02d0, code lost:
    
        if (r10 != 16) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02db, code lost:
    
        if (r10 != 3) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02e7, code lost:
    
        if (r10 == 16) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a1, code lost:
    
        if (r0 != 16) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01ac, code lost:
    
        if (r0 != 3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b8, code lost:
    
        if (r0 == 16) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ed  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ActionBarLayout actionBarLayout;
        TLRPC.UserFull userFull;
        byte b;
        int i2;
        byte b2;
        byte b3;
        byte b4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b5 = 11;
        byte b6 = 0;
        switch (this.a) {
            case 0:
                wu5 wu5Var = (wu5) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                wu5Var.f2 = true;
                break;
            case 1:
                qu5 qu5Var = (qu5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                ru5 ru5Var = qu5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    wu5 wu5Var2 = ru5Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = wu5Var2.n1;
                        if (chatFull != null) {
                            int i8 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i8;
                            if (i8 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            nh7.a0(wu5Var2.a).x1(wu5Var2.n1.invitesCount, wu5Var2.a2);
                        }
                        lg1 lg1Var = wu5Var2.d2;
                        if (lg1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = wu5Var2.l1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            wg1 wg1Var = lg1Var.a;
                            ArrayList arrayList = wg1Var.q0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = aec.h(wg1Var.getAccountInstance().a).n;
                            i = ((e) wg1Var).currentAccount;
                            if (new s67(i, tL_channelAdminLogEvent, wg1Var.p0, wg1Var.o0, wg1Var.f, wg1Var.U, true).U >= 0) {
                                wg1Var.O0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    wg1Var.E0.N = true;
                                    tg1 tg1Var = wg1Var.F;
                                    tg1Var.p(tg1Var.h, size2);
                                    wg1Var.Y0();
                                }
                                wg1Var.A0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull2 = wu5Var2.n1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (wu5Var2.d2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 2:
                gv5 gv5Var = (gv5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    gv5Var.t2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull O0 = ye7.t1(gv5Var.a).O0(gv5Var.p2);
                    if (O0 != null) {
                        O0.exported_invite = gv5Var.t2;
                    }
                    if (gv5Var.t2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gv5Var.t2.link));
                        d41.j(gv5Var.k2).j();
                        gv5Var.dismiss();
                    }
                }
                gv5Var.s2 = false;
                break;
            case 3:
                cv5 cv5Var = (cv5) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                cv5Var.h = null;
                cv5Var.c = arrayList2;
                cv5Var.d = arrayList3;
                ky9 ky9Var = cv5Var.e;
                ky9Var.f(arrayList2, null);
                gv5 gv5Var2 = cv5Var.n;
                gv5Var2.K0(cv5Var.f - 1);
                cv5Var.f();
                if (!ky9Var.e() && cv5Var.b() <= 2) {
                    gv5Var2.t1.e(false, true);
                    break;
                }
                break;
            case 4:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                zv1 zv1Var = (zv1) this.d;
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str = LaunchActivity.C1;
                if (tL_error3 == null) {
                    if (user2 != null && !nec.D(user2)) {
                        b10.v(nd6.a0(null, null, 2131747883, nec.k(user2, true)), d41.b0(zv1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    d41.b0(zv1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                hi5 hi5Var = (hi5) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str2 = LaunchActivity.C1;
                try {
                    hi5Var.run();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    jk.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                arb arbVar = (arb) this.d;
                String str3 = LaunchActivity.C1;
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.S0 = arbVar;
                    launchActivity2.Q0 = ad4.r(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    ad4.G(arbVar.F).X(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                hi5 hi5Var2 = (hi5) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str4 = LaunchActivity.C1;
                try {
                    hi5Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        jk.u0(launchActivity3, nd6.M0(2131743443, null), true);
                    } else {
                        launchActivity3.F0(jk.K(launchActivity3, null, nd6.M0(2131751038, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 8:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.C1;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    op7.f(launchActivity4.P).k(op7.y5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                arb arbVar2 = (arb) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.C1;
                arbVar2.b(file, arbVar2.c);
                hm.c3(new p16(launchActivity5, b5));
                break;
            case 10:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                TLRPC.User user3 = (TLRPC.User) this.c;
                g36 g36Var = (g36) this.d;
                String str7 = LaunchActivity.C1;
                ye7.t1(launchActivity6.P).j4(user3, true, false);
                g36Var.a(user3);
                break;
            case 11:
                al alVar = (al) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) alVar.b;
                String str10 = LaunchActivity.C1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (brb.O0(string) != null && !brb.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (brb.O0(string2) != null && brb.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || brb.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        arb O02 = brb.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(O02.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                op7.e().k(op7.w4, O02, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                brb.I1(O02, false, -1, null);
                                break;
                            }
                        } else {
                            op7.e().k(op7.w4, O02, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = asb.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(n3f.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (hm.O1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        fd4.g(e3, true);
                        return;
                    }
                }
                break;
            case 12:
                c86 c86Var = (c86) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                c86Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        jk.u0(c86Var.a, nd6.M0(2131743443, null), true);
                    }
                    u76 u76Var = new u76(c86Var, str13, (byte) 2);
                    if (!password.has_password) {
                        rac racVar = new rac(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        racVar.k0 = u76Var;
                        c86Var.u(racVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.J = password;
                        twoStepVerificationActivity.K = false;
                        c86Var.u(twoStepVerificationActivity, false);
                        u76Var.run();
                        break;
                    }
                }
                break;
            case 13:
                y76 y76Var = (y76) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.User user4 = (TLRPC.User) this.c;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    y76Var.getMessagesController().k4(tL_users_userFull.users, false);
                    y76Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                } else {
                    userFull = null;
                }
                aoc.m(user4, false, userFull != null && userFull.video_calls_available, y76Var.getParentActivity(), userFull, y76Var.getAccountInstance());
                break;
            case 14:
                n86 n86Var = (n86) this.b;
                o86 o86Var = (o86) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                m86 m86Var = n86Var.h;
                if (m86Var != null && n86Var.e == o86Var) {
                    m86Var.a(clickableSpan);
                    n86Var.e = null;
                    n86Var.b.e(true);
                    break;
                }
                break;
            case 15:
                wb6 wb6Var = (wb6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i10 = wb6Var.e;
                if (!wb6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        ye7.t1(i10).k4(groupcall.users, false);
                        ye7.t1(i10).d4(groupcall.chats, false);
                        wb6Var.s = groupcall.call;
                        op7.f(i10).k(op7.F2, Long.valueOf(wb6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        hm.c3(new ub6(wb6Var, (byte) 4));
                    }
                    if (wb6Var.I) {
                        Runnable runnable = wb6Var.K;
                        if (runnable != null) {
                            hm.r(runnable);
                        }
                        ub6 ub6Var = new ub6(wb6Var, (byte) 5);
                        wb6Var.K = ub6Var;
                        hm.d3(ub6Var, wb6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 16:
                int[] iArr2 = (int[]) this.b;
                int[] iArr3 = (int[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                int i11 = iArr2[0] + 1;
                iArr2[0] = i11;
                if (i11 >= iArr3[0] && runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 17:
                te6 te6Var = (te6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(te6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    fd4.g(e4, true);
                }
                hm.d3(new gu5((Object) te6Var, (Object) viewGroup, (Object) gLSurfaceView, (byte) 18), 100L);
                break;
            case 18:
                te6 te6Var2 = (te6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    fd4.g(e5, true);
                }
                te6Var2.J = true;
                te6Var2.finishFragment();
                break;
            case 19:
                te6 te6Var3 = (te6) this.b;
                ie[] ieVarArr = (ie[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ieVarArr[0] = null;
                te6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                te6Var3.finishFragment();
                break;
            case 20:
                hf6 hf6Var = (hf6) this.b;
                gf6 gf6Var = (gf6) this.c;
                gf6 gf6Var2 = (gf6) this.d;
                ArrayList arrayList4 = hf6Var.J;
                if (gf6Var != null) {
                    arrayList4.remove(gf6Var);
                }
                arrayList4.add(gf6Var2);
                hf6Var.K.k(gf6Var2.a, gf6Var2);
                hf6.q();
                op7.e().k(op7.G4, new Object[0]);
                break;
            case 21:
                ((rj6) this.b).F1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 22:
                ((rj6) this.b).q1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                break;
            case 23:
                qz qzVar = (qz) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(qzVar);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 24:
                dh6 dh6Var = (dh6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                rj6 rj6Var = dh6Var.a0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || rj6Var.G != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            rj6Var.C1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        rj6Var.q1(bundle2, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    rj6Var.finishFragment();
                    rj6Var.e0.run();
                    break;
                }
                break;
            case 25:
                di6 di6Var = (di6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                di6Var.O = fileLocation;
                di6Var.P = photoSize2.location;
                di6Var.e.n(ep5.e(fileLocation), "50_50", di6Var.f, null);
                break;
            case 26:
                vi6 vi6Var = (vi6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b7 = vi6Var.i0;
                rj6 rj6Var2 = vi6Var.v0;
                vi6Var.y(false);
                vi6Var.g0 = false;
                if (tL_error6 == null) {
                    Activity parentActivity = rj6Var2.getParentActivity();
                    if (parentActivity != null) {
                        vi6Var.o(new x56(vi6Var, parentActivity, (byte) 19));
                        break;
                    }
                } else {
                    vi6Var.h0 = tL_error6.text;
                    if (b7 == 3) {
                        int i12 = vi6Var.j0;
                        if (i12 != 4) {
                            b = 2;
                            if (i12 != 2) {
                                if (i12 != 17) {
                                }
                            }
                        }
                        vi6Var.r();
                        if (b7 == 15) {
                            op7.e().a(vi6Var, op7.j4);
                        } else if (b7 == 2) {
                            hm.y3(true);
                            op7.e().a(vi6Var, op7.j4);
                        } else if (b7 == 3) {
                            hm.x3(true);
                            op7.e().a(vi6Var, op7.k4);
                        }
                        vi6Var.f0 = true;
                        if (b7 != 3) {
                            i2 = ((e) rj6Var2).currentAccount;
                            jk.c0(i2, tL_error6, rj6Var2, confirmphone, new Object[0]);
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                                vi6Var.c(true);
                                rj6Var2.J1(0, true, null, true);
                                break;
                            }
                        } else {
                            vi6Var.x();
                            break;
                        }
                    } else {
                        b = 2;
                    }
                    if (b7 == b) {
                        int i13 = vi6Var.j0;
                        b2 = 4;
                        if (i13 != 4) {
                        }
                        vi6Var.r();
                        if (b7 == 15) {
                        }
                        vi6Var.f0 = true;
                        if (b7 != 3) {
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        vi6Var.x();
                    } else {
                        b2 = 4;
                    }
                    if (b7 == b2) {
                        int i14 = vi6Var.j0;
                        if (i14 != b) {
                            if (i14 != 17) {
                            }
                        }
                        vi6Var.r();
                    }
                    if (b7 == 15) {
                    }
                    vi6Var.f0 = true;
                    if (b7 != 3) {
                    }
                    if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    vi6Var.x();
                }
                break;
            case 27:
                vi6 vi6Var2 = (vi6) this.b;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                byte b8 = vi6Var2.i0;
                rj6 rj6Var3 = vi6Var2.v0;
                vi6Var2.y(false);
                vi6Var2.g0 = false;
                if (tL_error7 == null) {
                    TLRPC.User user5 = (TLRPC.User) tLObject9;
                    vi6Var2.t();
                    vi6Var2.s();
                    i3 = ((e) rj6Var3).currentAccount;
                    aec.h(i3).v(user5);
                    i4 = ((e) rj6Var3).currentAccount;
                    aec.h(i4).u(true);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(user5);
                    i5 = ((e) rj6Var3).currentAccount;
                    nh7.a0(i5).n1(arrayList5, null, true, true);
                    i6 = ((e) rj6Var3).currentAccount;
                    ye7.t1(i6).j4(user5, false, false);
                    i7 = ((e) rj6Var3).currentAccount;
                    op7.f(i7).k(47, new Object[0]);
                    rj6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b8 == 3) {
                        hm.T();
                    }
                    vi6Var2.o(new hi6(vi6Var2, (byte) 5));
                    break;
                } else {
                    vi6Var2.h0 = tL_error7.text;
                    vi6Var2.g0 = false;
                    rj6Var3.K1(false, true);
                    if (b8 == 3) {
                        int i15 = vi6Var2.j0;
                        if (i15 != 4) {
                            b3 = 2;
                            if (i15 != 2) {
                                if (i15 != 17) {
                                }
                            }
                        }
                        vi6Var2.r();
                        if (b8 == 15) {
                            op7.e().a(vi6Var2, op7.j4);
                        } else if (b8 == 2) {
                            hm.y3(true);
                            op7.e().a(vi6Var2, op7.j4);
                        } else if (b8 == 3) {
                            hm.x3(true);
                            op7.e().a(vi6Var2, op7.k4);
                        }
                        vi6Var2.f0 = true;
                        if (b8 != 3) {
                            if (tL_error7.text.contains("PHONE_NUMBER_INVALID")) {
                                rj6Var3.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, "InvalidPhoneNumber"));
                            } else if (tL_error7.text.contains("PHONE_CODE_EMPTY") || tL_error7.text.contains("PHONE_CODE_INVALID")) {
                                vi6Var2.x();
                                break;
                            } else if (tL_error7.text.contains("PHONE_CODE_EXPIRED")) {
                                vi6Var2.c(true);
                                rj6Var3.J1(0, true, null, true);
                                rj6Var3.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                            } else if (tL_error7.text.startsWith("FLOOD_WAIT")) {
                                rj6Var3.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                            } else {
                                rj6Var3.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, "ErrorOccurred") + "\n" + tL_error7.text);
                            }
                            int i16 = 0;
                            while (true) {
                                il2 il2Var = vi6Var2.f;
                                vl2[] vl2VarArr = il2Var.f;
                                if (i16 >= vl2VarArr.length) {
                                    il2Var.e = false;
                                    vl2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    vl2VarArr[i16].setText("");
                                    i16++;
                                }
                            }
                        }
                    } else {
                        b3 = 2;
                    }
                    if (b8 == b3) {
                        int i17 = vi6Var2.j0;
                        b4 = 4;
                        if (i17 != 4) {
                        }
                        vi6Var2.r();
                        if (b8 == 15) {
                        }
                        vi6Var2.f0 = true;
                        if (b8 != 3) {
                        }
                    } else {
                        b4 = 4;
                    }
                    if (b8 == b4) {
                        int i18 = vi6Var2.j0;
                        if (i18 != b3) {
                            if (i18 != 17) {
                            }
                        }
                        vi6Var2.r();
                    }
                    if (b8 == 15) {
                    }
                    vi6Var2.f0 = true;
                    if (b8 != 3) {
                    }
                }
                break;
            case 28:
                vi6 vi6Var3 = (vi6) this.b;
                Bundle bundle3 = (Bundle) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                vi6Var3.r0 = bundle3;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject10;
                vi6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    vi6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    vi6Var3.j0 = 16;
                }
                vi6Var3.v0.q1(bundle3, tL_auth_sentCode, true);
                break;
            default:
                bj6 bj6Var = (bj6) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                c61 c61Var = bj6Var.b;
                rj6 rj6Var4 = bj6Var.w;
                bj6Var.s = -1;
                if (!(tLObject11 instanceof TLRPC.auth_SentCode)) {
                    if (tL_error8 != null) {
                        String str14 = tL_error8.text;
                        if (str14 != null && str14.startsWith("FLOOD_WAIT_")) {
                            hm.d3(new wi6(bj6Var, b6), Integer.parseInt(tL_error8.text.substring(11)) * 1000);
                            break;
                        } else {
                            String str15 = tL_error8.text;
                            if (str15 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str15)) {
                                rj6Var4.J1(0, true, null, true);
                                rj6Var4.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, null));
                                break;
                            } else {
                                bj6Var.e = tL_error8.text;
                                bj6Var.f = false;
                                c61Var.setLoading(false);
                                new d41(rj6Var4.a0, null).H(R.raw.error, nd6.a0(null, null, 2131743501, tL_error8.text));
                                break;
                            }
                        }
                    }
                } else {
                    bj6Var.f = false;
                    c61Var.setLoading(false);
                    qm5 parentLayout = rj6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar2 = fragmentStack.isEmpty() ? null : (e) bq1.m(1, fragmentStack);
                        ArrayList arrayList6 = new ArrayList(fragmentStack);
                        int size3 = arrayList6.size();
                        int i19 = 0;
                        while (i19 < size3) {
                            Object obj = arrayList6.get(i19);
                            i19++;
                            e eVar3 = (e) obj;
                            if ((eVar3 instanceof p) && eVar3 != eVar2) {
                                eVar3.removeSelfFromStack();
                            }
                        }
                        if (eVar2 instanceof p) {
                            ((ActionBarLayout) parentLayout).j(true, false);
                        }
                    }
                    rj6Var4.q1(bj6Var.d, (TLRPC.auth_SentCode) tLObject11, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gu5(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
