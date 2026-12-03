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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ow5(TLRPC.TL_error tL_error, bw1 bw1Var, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = tL_error;
        this.d = bw1Var;
        this.c = user;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x0302, code lost:
    
        if (r10 != 16) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x030d, code lost:
    
        if (r10 != 3) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0319, code lost:
    
        if (r10 == 16) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d3, code lost:
    
        if (r0 != 16) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01de, code lost:
    
        if (r0 != 3) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01ea, code lost:
    
        if (r0 == 16) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021f  */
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
        int i8;
        byte b5 = 11;
        byte b6 = 17;
        byte b7 = 0;
        switch (this.a) {
            case 0:
                qw5 qw5Var = (qw5) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                rw5 rw5Var = qw5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    ww5 ww5Var = rw5Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = ww5Var.j1;
                        if (chatFull != null) {
                            int i9 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i9;
                            if (i9 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            oj7.a0(ww5Var.a).x1(ww5Var.j1.invitesCount, ww5Var.W1);
                        }
                        mg1 mg1Var = ww5Var.Z1;
                        if (mg1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = ww5Var.h1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            xg1 xg1Var = mg1Var.a;
                            ArrayList arrayList = xg1Var.q0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = xgc.h(xg1Var.getAccountInstance().a).n;
                            i = ((e) xg1Var).currentAccount;
                            if (new s87(i, tL_channelAdminLogEvent, xg1Var.p0, xg1Var.o0, xg1Var.f, xg1Var.U, true).U >= 0) {
                                xg1Var.O0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    xg1Var.E0.N = true;
                                    ug1 ug1Var = xg1Var.F;
                                    ug1Var.p(ug1Var.h, size2);
                                    xg1Var.Y0();
                                }
                                xg1Var.A0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull2 = ww5Var.j1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (ww5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 1:
                gx5 gx5Var = (gx5) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error2 == null) {
                    gx5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull N0 = yg7.s1(gx5Var.a).N0(gx5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = gx5Var.p2;
                    }
                    if (gx5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gx5Var.p2.link));
                        b41.j(gx5Var.g2).j();
                        gx5Var.dismiss();
                    }
                }
                gx5Var.o2 = false;
                break;
            case 2:
                cx5 cx5Var = (cx5) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                cx5Var.h = null;
                cx5Var.c = arrayList2;
                cx5Var.d = arrayList3;
                b1a b1aVar = cx5Var.e;
                b1aVar.f(arrayList2, null);
                gx5 gx5Var2 = cx5Var.n;
                gx5Var2.E0(cx5Var.f - 1);
                cx5Var.f();
                if (!b1aVar.e() && cx5Var.b() <= 2) {
                    gx5Var2.p1.e(false, true);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                bw1 bw1Var = (bw1) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                String str = LaunchActivity.C1;
                if (tL_error3 == null) {
                    if (user != null && !lhc.D(user)) {
                        z00.v(of6.a0(null, null, 2131747902, lhc.k(user, true)), b41.b0(bw1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    b41.b0(bw1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 4:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                nk5 nk5Var = (nk5) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = LaunchActivity.C1;
                try {
                    nk5Var.run();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    qj.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity2 = (LaunchActivity) this.d;
                TLObject tLObject4 = (TLObject) this.c;
                vtb vtbVar = (vtb) this.b;
                String str3 = LaunchActivity.C1;
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.S0 = vtbVar;
                    launchActivity2.Q0 = pe4.s(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    pe4.H(vtbVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.d;
                nk5 nk5Var2 = (nk5) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str4 = LaunchActivity.C1;
                try {
                    nk5Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        qj.u0(launchActivity3, of6.M0(2131743461, null), true);
                    } else {
                        launchActivity3.F0(qj.K(launchActivity3, null, of6.M0(2131751062, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 7:
                LaunchActivity launchActivity4 = (LaunchActivity) this.d;
                int[] iArr = (int[]) this.b;
                long[] jArr = (long[]) this.c;
                String str5 = LaunchActivity.C1;
                int i10 = iArr[0] - 1;
                iArr[0] = i10;
                if (i10 == 0) {
                    ds7.f(launchActivity4.P).k(ds7.y5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 8:
                LaunchActivity launchActivity5 = (LaunchActivity) this.d;
                vtb vtbVar2 = (vtb) this.b;
                File file = (File) this.c;
                String str6 = LaunchActivity.C1;
                vtbVar2.b(file, vtbVar2.c);
                ol.d3(new o36(launchActivity5, b5));
                break;
            case 9:
                LaunchActivity launchActivity6 = (LaunchActivity) this.d;
                TLRPC.User user2 = (TLRPC.User) this.b;
                f56 f56Var = (f56) this.c;
                String str7 = LaunchActivity.C1;
                yg7.s1(launchActivity6.P).h4(user2, true, false);
                f56Var.a(user2);
                break;
            case 10:
                hk hkVar = (hk) this.d;
                String str8 = (String) this.b;
                String str9 = (String) this.c;
                LaunchActivity launchActivity7 = (LaunchActivity) hkVar.b;
                String str10 = LaunchActivity.C1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (wtb.O0(string) != null && !wtb.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (wtb.O0(string2) != null && wtb.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || wtb.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        vtb O0 = wtb.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(O0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                ds7.e().k(ds7.w4, O0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                wtb.I1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            ds7.e().k(ds7.w4, O0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = uub.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(y6f.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (ol.P1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        ue4.g(e3, true);
                        return;
                    }
                }
                break;
            case 11:
                ba6 ba6Var = (ba6) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.b;
                ba6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        qj.u0(ba6Var.a, of6.M0(2131743461, null), true);
                    }
                    t96 t96Var = new t96(ba6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        odc odcVar = new odc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        odcVar.k0 = t96Var;
                        ba6Var.u(odcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.J = password;
                        twoStepVerificationActivity.K = false;
                        ba6Var.u(twoStepVerificationActivity, false);
                        t96Var.run();
                        break;
                    }
                }
                break;
            case 12:
                y96 y96Var = (y96) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.b;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    y96Var.getMessagesController().i4(tL_users_userFull.users, false);
                    y96Var.getMessagesController().b4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                } else {
                    userFull = null;
                }
                arc.m(user3, false, userFull != null && userFull.video_calls_available, y96Var.getParentActivity(), userFull, y96Var.getAccountInstance());
                break;
            case 13:
                ma6 ma6Var = (ma6) this.d;
                na6 na6Var = (na6) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.c;
                la6 la6Var = ma6Var.h;
                if (la6Var != null && ma6Var.e == na6Var) {
                    la6Var.a(clickableSpan);
                    ma6Var.e = null;
                    ma6Var.b.e(true);
                    break;
                }
                break;
            case 14:
                wd6 wd6Var = (wd6) this.d;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                int i11 = wd6Var.e;
                if (!wd6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        yg7.s1(i11).i4(groupcall.users, false);
                        yg7.s1(i11).b4(groupcall.chats, false);
                        wd6Var.s = groupcall.call;
                        ds7.f(i11).k(ds7.F2, Long.valueOf(wd6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        ol.d3(new ud6(wd6Var, (byte) 4));
                    }
                    if (wd6Var.I) {
                        Runnable runnable = wd6Var.K;
                        if (runnable != null) {
                            ol.r(runnable);
                        }
                        ud6 ud6Var = new ud6(wd6Var, (byte) 5);
                        wd6Var.K = ud6Var;
                        ol.e3(ud6Var, wd6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 15:
                int[] iArr2 = (int[]) this.d;
                int[] iArr3 = (int[]) this.b;
                Runnable runnable2 = (Runnable) this.c;
                int i12 = iArr2[0] + 1;
                iArr2[0] = i12;
                if (i12 >= iArr3[0] && runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 16:
                ug6 ug6Var = (ug6) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                ImageView imageView = new ImageView(ug6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    ue4.g(e4, true);
                }
                ol.e3(new ow5(ug6Var, viewGroup, gLSurfaceView, b6), 100L);
                break;
            case 17:
                ug6 ug6Var2 = (ug6) this.d;
                try {
                    ((ViewGroup) this.b).removeView((GLSurfaceView) this.c);
                } catch (Exception e5) {
                    ue4.g(e5, true);
                }
                ug6Var2.J = true;
                ug6Var2.finishFragment();
                break;
            case 18:
                ug6 ug6Var3 = (ug6) this.d;
                pd[] pdVarArr = (pd[]) this.b;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.c;
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                pdVarArr[0] = null;
                ug6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                ug6Var3.finishFragment();
                break;
            case 19:
                ih6 ih6Var = (ih6) this.d;
                hh6 hh6Var = (hh6) this.b;
                hh6 hh6Var2 = (hh6) this.c;
                ArrayList arrayList4 = ih6Var.J;
                if (hh6Var != null) {
                    arrayList4.remove(hh6Var);
                }
                arrayList4.add(hh6Var2);
                ih6Var.K.k(hh6Var2.a, hh6Var2);
                ih6.q();
                ds7.e().k(ds7.G4, new Object[0]);
                break;
            case 20:
                ((rl6) this.d).F1((String) this.b, (TLRPC.auth_SentCode) this.c);
                break;
            case 21:
                ((rl6) this.d).q1((Bundle) this.b, (TLRPC.auth_SentCode) ((TLObject) this.c), true);
                break;
            case 22:
                pz pzVar = (pz) this.d;
                EditText editText = (EditText) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                editText.removeTextChangedListener(pzVar);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 23:
                ej6 ej6Var = (ej6) this.d;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.b;
                rl6 rl6Var = ej6Var.a0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || rl6Var.G != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            rl6Var.C1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        rl6Var.q1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    rl6Var.finishFragment();
                    rl6Var.e0.run();
                    break;
                }
                break;
            case 24:
                dk6 dk6Var = (dk6) this.d;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.b;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.c;
                TLRPC.FileLocation fileLocation = photoSize.location;
                dk6Var.O = fileLocation;
                dk6Var.P = photoSize2.location;
                dk6Var.e.n(cr5.e(fileLocation), "50_50", dk6Var.f, null);
                break;
            case 25:
                uk6 uk6Var = (uk6) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.c;
                byte b8 = uk6Var.i0;
                rl6 rl6Var2 = uk6Var.v0;
                uk6Var.y(false);
                uk6Var.g0 = false;
                if (tL_error6 == null) {
                    Activity parentActivity = rl6Var2.getParentActivity();
                    if (parentActivity != null) {
                        uk6Var.o(new w96(uk6Var, parentActivity, (byte) 18));
                        break;
                    }
                } else {
                    uk6Var.h0 = tL_error6.text;
                    if (b8 == 3) {
                        int i13 = uk6Var.j0;
                        if (i13 != 4) {
                            b = 2;
                            if (i13 != 2) {
                                if (i13 != 17) {
                                }
                            }
                        }
                        uk6Var.r();
                        if (b8 == 15) {
                            ds7.e().a(uk6Var, ds7.j4);
                        } else if (b8 == 2) {
                            ol.z3(true);
                            ds7.e().a(uk6Var, ds7.j4);
                        } else if (b8 == 3) {
                            ol.y3(true);
                            ds7.e().a(uk6Var, ds7.k4);
                        }
                        uk6Var.f0 = true;
                        if (b8 != 3) {
                            i2 = ((e) rl6Var2).currentAccount;
                            qj.c0(i2, tL_error6, rl6Var2, confirmphone, new Object[0]);
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                                uk6Var.c(true);
                                rl6Var2.J1(0, true, null, true);
                                break;
                            }
                        } else {
                            uk6Var.w();
                            break;
                        }
                    } else {
                        b = 2;
                    }
                    if (b8 == b) {
                        int i14 = uk6Var.j0;
                        b2 = 4;
                        if (i14 != 4) {
                        }
                        uk6Var.r();
                        if (b8 == 15) {
                        }
                        uk6Var.f0 = true;
                        if (b8 != 3) {
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        uk6Var.w();
                    } else {
                        b2 = 4;
                    }
                    if (b8 == b2) {
                        int i15 = uk6Var.j0;
                        if (i15 != b) {
                            if (i15 != 17) {
                            }
                        }
                        uk6Var.r();
                    }
                    if (b8 == 15) {
                    }
                    uk6Var.f0 = true;
                    if (b8 != 3) {
                    }
                    if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    uk6Var.w();
                }
                break;
            case 26:
                uk6 uk6Var2 = (uk6) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                byte b9 = uk6Var2.i0;
                rl6 rl6Var3 = uk6Var2.v0;
                uk6Var2.y(false);
                uk6Var2.g0 = false;
                if (tL_error7 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject9;
                    uk6Var2.t();
                    uk6Var2.s();
                    i3 = ((e) rl6Var3).currentAccount;
                    xgc.h(i3).v(user4);
                    i4 = ((e) rl6Var3).currentAccount;
                    xgc.h(i4).u(true);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(user4);
                    i5 = ((e) rl6Var3).currentAccount;
                    oj7.a0(i5).n1(arrayList5, null, true, true);
                    i6 = ((e) rl6Var3).currentAccount;
                    yg7.s1(i6).h4(user4, false, false);
                    i7 = ((e) rl6Var3).currentAccount;
                    ds7.f(i7).k(47, new Object[0]);
                    rl6Var3.getMessagesController().u4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b9 == 3) {
                        ol.U();
                    }
                    uk6Var2.o(new hk6(uk6Var2, (byte) 5));
                    break;
                } else {
                    uk6Var2.h0 = tL_error7.text;
                    uk6Var2.g0 = false;
                    rl6Var3.K1(false, true);
                    if (b9 == 3) {
                        int i16 = uk6Var2.j0;
                        if (i16 != 4) {
                            b3 = 2;
                            if (i16 != 2) {
                                if (i16 != 17) {
                                }
                            }
                        }
                        uk6Var2.r();
                        if (b9 == 15) {
                            ds7.e().a(uk6Var2, ds7.j4);
                        } else if (b9 == 2) {
                            ol.z3(true);
                            ds7.e().a(uk6Var2, ds7.j4);
                        } else if (b9 == 3) {
                            ol.y3(true);
                            ds7.e().a(uk6Var2, ds7.k4);
                        }
                        uk6Var2.f0 = true;
                        if (b9 != 3) {
                            if (tL_error7.text.contains("PHONE_NUMBER_INVALID")) {
                                rl6Var3.z1(of6.M0(2131745785, null), of6.M0(2131748925, "InvalidPhoneNumber"));
                            } else if (tL_error7.text.contains("PHONE_CODE_EMPTY") || tL_error7.text.contains("PHONE_CODE_INVALID")) {
                                uk6Var2.w();
                                break;
                            } else if (tL_error7.text.contains("PHONE_CODE_EXPIRED")) {
                                uk6Var2.c(true);
                                rl6Var3.J1(0, true, null, true);
                                rl6Var3.z1(of6.M0(2131745785, null), of6.M0(2131751978, "CodeExpired"));
                            } else if (tL_error7.text.startsWith("FLOOD_WAIT")) {
                                rl6Var3.z1(of6.M0(2131745785, null), of6.M0(2131750639, "FloodWait"));
                            } else {
                                rl6Var3.z1(of6.M0(2131745785, null), of6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error7.text);
                            }
                            int i17 = 0;
                            while (true) {
                                ql2 ql2Var = uk6Var2.f;
                                em2[] em2VarArr = ql2Var.f;
                                if (i17 >= em2VarArr.length) {
                                    ql2Var.e = false;
                                    em2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    em2VarArr[i17].setText("");
                                    i17++;
                                }
                            }
                        }
                    } else {
                        b3 = 2;
                    }
                    if (b9 == b3) {
                        int i18 = uk6Var2.j0;
                        b4 = 4;
                        if (i18 != 4) {
                        }
                        uk6Var2.r();
                        if (b9 == 15) {
                        }
                        uk6Var2.f0 = true;
                        if (b9 != 3) {
                        }
                    } else {
                        b4 = 4;
                    }
                    if (b9 == b4) {
                        int i19 = uk6Var2.j0;
                        if (i19 != b3) {
                            if (i19 != 17) {
                            }
                        }
                        uk6Var2.r();
                    }
                    if (b9 == 15) {
                    }
                    uk6Var2.f0 = true;
                    if (b9 != 3) {
                    }
                }
                break;
            case 27:
                uk6 uk6Var3 = (uk6) this.d;
                Bundle bundle2 = (Bundle) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                uk6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject10;
                uk6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    uk6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    uk6Var3.j0 = 16;
                }
                uk6Var3.v0.q1(bundle2, tL_auth_sentCode, true);
                break;
            case 28:
                zk6 zk6Var = (zk6) this.d;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                a61 a61Var = zk6Var.b;
                rl6 rl6Var4 = zk6Var.w;
                zk6Var.s = -1;
                if (!(tLObject11 instanceof TLRPC.auth_SentCode)) {
                    if (tL_error8 != null) {
                        String str14 = tL_error8.text;
                        if (str14 != null && str14.startsWith("FLOOD_WAIT_")) {
                            ol.e3(new vk6(zk6Var, b7), Integer.parseInt(tL_error8.text.substring(11)) * 1000);
                            break;
                        } else {
                            String str15 = tL_error8.text;
                            if (str15 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str15)) {
                                rl6Var4.J1(0, true, null, true);
                                rl6Var4.z1(of6.M0(2131745785, null), of6.M0(2131751978, null));
                                break;
                            } else {
                                zk6Var.e = tL_error8.text;
                                zk6Var.f = false;
                                a61Var.setLoading(false);
                                new b41(rl6Var4.a0, null).H(R.raw.error, of6.a0(null, null, 2131743519, tL_error8.text));
                                break;
                            }
                        }
                    }
                } else {
                    zk6Var.f = false;
                    a61Var.setLoading(false);
                    qo5 parentLayout = rl6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) cq1.m(1, fragmentStack);
                        ArrayList arrayList6 = new ArrayList(fragmentStack);
                        int size3 = arrayList6.size();
                        int i20 = 0;
                        while (i20 < size3) {
                            Object obj = arrayList6.get(i20);
                            i20++;
                            e eVar2 = (e) obj;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            ((ActionBarLayout) parentLayout).j(true, false);
                        }
                    }
                    rl6Var4.q1(zk6Var.d, (TLRPC.auth_SentCode) tLObject11, true);
                    break;
                }
                break;
            default:
                zk6 zk6Var2 = (zk6) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.c;
                rl6 rl6Var5 = zk6Var2.w;
                rl6Var5.e = true;
                rl6 rl6Var6 = (rl6) LaunchActivity.M();
                if (rl6Var6 == null) {
                    i8 = ((e) rl6Var5).currentAccount;
                    rl6Var6 = new rl6(i8);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(rl6Var6);
                    }
                }
                rl6Var6.F1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
        }
    }

    public /* synthetic */ ow5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = obj3;
    }

    public /* synthetic */ ow5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
