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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pw5(TLRPC.TL_error tL_error, bw1 bw1Var, TLRPC.User user) {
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
                rw5 rw5Var = (rw5) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                sw5 sw5Var = rw5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    xw5 xw5Var = sw5Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = xw5Var.j1;
                        if (chatFull != null) {
                            int i9 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i9;
                            if (i9 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            pj7.a0(xw5Var.a).x1(xw5Var.j1.invitesCount, xw5Var.W1);
                        }
                        mg1 mg1Var = xw5Var.Z1;
                        if (mg1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = xw5Var.h1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            xg1 xg1Var = mg1Var.a;
                            ArrayList arrayList = xg1Var.q0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = ygc.h(xg1Var.getAccountInstance().a).n;
                            i = ((e) xg1Var).currentAccount;
                            if (new t87(i, tL_channelAdminLogEvent, xg1Var.p0, xg1Var.o0, xg1Var.f, xg1Var.U, true).U >= 0) {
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
                        TLRPC.ChatFull chatFull2 = xw5Var.j1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (xw5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 1:
                hx5 hx5Var = (hx5) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error2 == null) {
                    hx5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull N0 = zg7.s1(hx5Var.a).N0(hx5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = hx5Var.p2;
                    }
                    if (hx5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", hx5Var.p2.link));
                        b41.j(hx5Var.g2).j();
                        hx5Var.dismiss();
                    }
                }
                hx5Var.o2 = false;
                break;
            case 2:
                dx5 dx5Var = (dx5) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                dx5Var.h = null;
                dx5Var.c = arrayList2;
                dx5Var.d = arrayList3;
                c1a c1aVar = dx5Var.e;
                c1aVar.f(arrayList2, null);
                hx5 hx5Var2 = dx5Var.n;
                hx5Var2.E0(dx5Var.f - 1);
                dx5Var.f();
                if (!c1aVar.e() && dx5Var.b() <= 2) {
                    hx5Var2.p1.e(false, true);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                bw1 bw1Var = (bw1) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                String str = LaunchActivity.C1;
                if (tL_error3 == null) {
                    if (user != null && !mhc.D(user)) {
                        z00.v(pf6.a0(null, null, 2131747902, mhc.k(user, true)), b41.b0(bw1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    b41.b0(bw1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 4:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                ok5 ok5Var = (ok5) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = LaunchActivity.C1;
                try {
                    ok5Var.run();
                } catch (Exception e) {
                    ve4.g(e, true);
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
                wtb wtbVar = (wtb) this.b;
                String str3 = LaunchActivity.C1;
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.S0 = wtbVar;
                    launchActivity2.Q0 = qe4.s(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    qe4.H(wtbVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.d;
                ok5 ok5Var2 = (ok5) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str4 = LaunchActivity.C1;
                try {
                    ok5Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        qj.u0(launchActivity3, pf6.M0(2131743461, null), true);
                    } else {
                        launchActivity3.F0(qj.K(launchActivity3, null, pf6.M0(2131751062, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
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
                    es7.f(launchActivity4.P).k(es7.y5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 8:
                LaunchActivity launchActivity5 = (LaunchActivity) this.d;
                wtb wtbVar2 = (wtb) this.b;
                File file = (File) this.c;
                String str6 = LaunchActivity.C1;
                wtbVar2.b(file, wtbVar2.c);
                ol.d3(new p36(launchActivity5, b5));
                break;
            case 9:
                LaunchActivity launchActivity6 = (LaunchActivity) this.d;
                TLRPC.User user2 = (TLRPC.User) this.b;
                g56 g56Var = (g56) this.c;
                String str7 = LaunchActivity.C1;
                zg7.s1(launchActivity6.P).h4(user2, true, false);
                g56Var.a(user2);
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
                        if (xtb.O0(string) != null && !xtb.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (xtb.O0(string2) != null && xtb.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || xtb.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        wtb O0 = xtb.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(O0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                es7.e().k(es7.w4, O0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                xtb.I1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            es7.e().k(es7.w4, O0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = vub.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(z6f.c(intValue));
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
                        ve4.g(e3, true);
                        return;
                    }
                }
                break;
            case 11:
                ca6 ca6Var = (ca6) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.b;
                ca6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        qj.u0(ca6Var.a, pf6.M0(2131743461, null), true);
                    }
                    u96 u96Var = new u96(ca6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        pdc pdcVar = new pdc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        pdcVar.k0 = u96Var;
                        ca6Var.u(pdcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.J = password;
                        twoStepVerificationActivity.K = false;
                        ca6Var.u(twoStepVerificationActivity, false);
                        u96Var.run();
                        break;
                    }
                }
                break;
            case 12:
                z96 z96Var = (z96) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.b;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    z96Var.getMessagesController().i4(tL_users_userFull.users, false);
                    z96Var.getMessagesController().b4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                } else {
                    userFull = null;
                }
                brc.m(user3, false, userFull != null && userFull.video_calls_available, z96Var.getParentActivity(), userFull, z96Var.getAccountInstance());
                break;
            case 13:
                na6 na6Var = (na6) this.d;
                oa6 oa6Var = (oa6) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.c;
                ma6 ma6Var = na6Var.h;
                if (ma6Var != null && na6Var.e == oa6Var) {
                    ma6Var.a(clickableSpan);
                    na6Var.e = null;
                    na6Var.b.e(true);
                    break;
                }
                break;
            case 14:
                xd6 xd6Var = (xd6) this.d;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                int i11 = xd6Var.e;
                if (!xd6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        zg7.s1(i11).i4(groupcall.users, false);
                        zg7.s1(i11).b4(groupcall.chats, false);
                        xd6Var.s = groupcall.call;
                        es7.f(i11).k(es7.F2, Long.valueOf(xd6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        ol.d3(new vd6(xd6Var, (byte) 4));
                    }
                    if (xd6Var.I) {
                        Runnable runnable = xd6Var.K;
                        if (runnable != null) {
                            ol.r(runnable);
                        }
                        vd6 vd6Var = new vd6(xd6Var, (byte) 5);
                        xd6Var.K = vd6Var;
                        ol.e3(vd6Var, xd6Var.o() ? 5000 : 20000);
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
                vg6 vg6Var = (vg6) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                ImageView imageView = new ImageView(vg6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
                ol.e3(new pw5(vg6Var, viewGroup, gLSurfaceView, b6), 100L);
                break;
            case 17:
                vg6 vg6Var2 = (vg6) this.d;
                try {
                    ((ViewGroup) this.b).removeView((GLSurfaceView) this.c);
                } catch (Exception e5) {
                    ve4.g(e5, true);
                }
                vg6Var2.J = true;
                vg6Var2.finishFragment();
                break;
            case 18:
                vg6 vg6Var3 = (vg6) this.d;
                pd[] pdVarArr = (pd[]) this.b;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.c;
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                pdVarArr[0] = null;
                vg6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                vg6Var3.finishFragment();
                break;
            case 19:
                jh6 jh6Var = (jh6) this.d;
                ih6 ih6Var = (ih6) this.b;
                ih6 ih6Var2 = (ih6) this.c;
                ArrayList arrayList4 = jh6Var.J;
                if (ih6Var != null) {
                    arrayList4.remove(ih6Var);
                }
                arrayList4.add(ih6Var2);
                jh6Var.K.k(ih6Var2.a, ih6Var2);
                jh6.q();
                es7.e().k(es7.G4, new Object[0]);
                break;
            case 20:
                ((sl6) this.d).F1((String) this.b, (TLRPC.auth_SentCode) this.c);
                break;
            case 21:
                ((sl6) this.d).q1((Bundle) this.b, (TLRPC.auth_SentCode) ((TLObject) this.c), true);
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
                fj6 fj6Var = (fj6) this.d;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.b;
                sl6 sl6Var = fj6Var.a0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || sl6Var.G != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            sl6Var.C1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        sl6Var.q1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    sl6Var.finishFragment();
                    sl6Var.e0.run();
                    break;
                }
                break;
            case 24:
                ek6 ek6Var = (ek6) this.d;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.b;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.c;
                TLRPC.FileLocation fileLocation = photoSize.location;
                ek6Var.O = fileLocation;
                ek6Var.P = photoSize2.location;
                ek6Var.e.n(dr5.e(fileLocation), "50_50", ek6Var.f, null);
                break;
            case 25:
                vk6 vk6Var = (vk6) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.c;
                byte b8 = vk6Var.i0;
                sl6 sl6Var2 = vk6Var.v0;
                vk6Var.y(false);
                vk6Var.g0 = false;
                if (tL_error6 == null) {
                    Activity parentActivity = sl6Var2.getParentActivity();
                    if (parentActivity != null) {
                        vk6Var.o(new x96(vk6Var, parentActivity, (byte) 18));
                        break;
                    }
                } else {
                    vk6Var.h0 = tL_error6.text;
                    if (b8 == 3) {
                        int i13 = vk6Var.j0;
                        if (i13 != 4) {
                            b = 2;
                            if (i13 != 2) {
                                if (i13 != 17) {
                                }
                            }
                        }
                        vk6Var.r();
                        if (b8 == 15) {
                            es7.e().a(vk6Var, es7.j4);
                        } else if (b8 == 2) {
                            ol.z3(true);
                            es7.e().a(vk6Var, es7.j4);
                        } else if (b8 == 3) {
                            ol.y3(true);
                            es7.e().a(vk6Var, es7.k4);
                        }
                        vk6Var.f0 = true;
                        if (b8 != 3) {
                            i2 = ((e) sl6Var2).currentAccount;
                            qj.c0(i2, tL_error6, sl6Var2, confirmphone, new Object[0]);
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                                vk6Var.c(true);
                                sl6Var2.J1(0, true, null, true);
                                break;
                            }
                        } else {
                            vk6Var.w();
                            break;
                        }
                    } else {
                        b = 2;
                    }
                    if (b8 == b) {
                        int i14 = vk6Var.j0;
                        b2 = 4;
                        if (i14 != 4) {
                        }
                        vk6Var.r();
                        if (b8 == 15) {
                        }
                        vk6Var.f0 = true;
                        if (b8 != 3) {
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        vk6Var.w();
                    } else {
                        b2 = 4;
                    }
                    if (b8 == b2) {
                        int i15 = vk6Var.j0;
                        if (i15 != b) {
                            if (i15 != 17) {
                            }
                        }
                        vk6Var.r();
                    }
                    if (b8 == 15) {
                    }
                    vk6Var.f0 = true;
                    if (b8 != 3) {
                    }
                    if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    vk6Var.w();
                }
                break;
            case 26:
                vk6 vk6Var2 = (vk6) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                byte b9 = vk6Var2.i0;
                sl6 sl6Var3 = vk6Var2.v0;
                vk6Var2.y(false);
                vk6Var2.g0 = false;
                if (tL_error7 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject9;
                    vk6Var2.t();
                    vk6Var2.s();
                    i3 = ((e) sl6Var3).currentAccount;
                    ygc.h(i3).v(user4);
                    i4 = ((e) sl6Var3).currentAccount;
                    ygc.h(i4).u(true);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(user4);
                    i5 = ((e) sl6Var3).currentAccount;
                    pj7.a0(i5).n1(arrayList5, null, true, true);
                    i6 = ((e) sl6Var3).currentAccount;
                    zg7.s1(i6).h4(user4, false, false);
                    i7 = ((e) sl6Var3).currentAccount;
                    es7.f(i7).k(47, new Object[0]);
                    sl6Var3.getMessagesController().u4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b9 == 3) {
                        ol.U();
                    }
                    vk6Var2.o(new ik6(vk6Var2, (byte) 5));
                    break;
                } else {
                    vk6Var2.h0 = tL_error7.text;
                    vk6Var2.g0 = false;
                    sl6Var3.K1(false, true);
                    if (b9 == 3) {
                        int i16 = vk6Var2.j0;
                        if (i16 != 4) {
                            b3 = 2;
                            if (i16 != 2) {
                                if (i16 != 17) {
                                }
                            }
                        }
                        vk6Var2.r();
                        if (b9 == 15) {
                            es7.e().a(vk6Var2, es7.j4);
                        } else if (b9 == 2) {
                            ol.z3(true);
                            es7.e().a(vk6Var2, es7.j4);
                        } else if (b9 == 3) {
                            ol.y3(true);
                            es7.e().a(vk6Var2, es7.k4);
                        }
                        vk6Var2.f0 = true;
                        if (b9 != 3) {
                            if (tL_error7.text.contains("PHONE_NUMBER_INVALID")) {
                                sl6Var3.z1(pf6.M0(2131745785, null), pf6.M0(2131748925, "InvalidPhoneNumber"));
                            } else if (tL_error7.text.contains("PHONE_CODE_EMPTY") || tL_error7.text.contains("PHONE_CODE_INVALID")) {
                                vk6Var2.w();
                                break;
                            } else if (tL_error7.text.contains("PHONE_CODE_EXPIRED")) {
                                vk6Var2.c(true);
                                sl6Var3.J1(0, true, null, true);
                                sl6Var3.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                            } else if (tL_error7.text.startsWith("FLOOD_WAIT")) {
                                sl6Var3.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, "FloodWait"));
                            } else {
                                sl6Var3.z1(pf6.M0(2131745785, null), pf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error7.text);
                            }
                            int i17 = 0;
                            while (true) {
                                ql2 ql2Var = vk6Var2.f;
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
                        int i18 = vk6Var2.j0;
                        b4 = 4;
                        if (i18 != 4) {
                        }
                        vk6Var2.r();
                        if (b9 == 15) {
                        }
                        vk6Var2.f0 = true;
                        if (b9 != 3) {
                        }
                    } else {
                        b4 = 4;
                    }
                    if (b9 == b4) {
                        int i19 = vk6Var2.j0;
                        if (i19 != b3) {
                            if (i19 != 17) {
                            }
                        }
                        vk6Var2.r();
                    }
                    if (b9 == 15) {
                    }
                    vk6Var2.f0 = true;
                    if (b9 != 3) {
                    }
                }
                break;
            case 27:
                vk6 vk6Var3 = (vk6) this.d;
                Bundle bundle2 = (Bundle) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                vk6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject10;
                vk6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    vk6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    vk6Var3.j0 = 16;
                }
                vk6Var3.v0.q1(bundle2, tL_auth_sentCode, true);
                break;
            case 28:
                al6 al6Var = (al6) this.d;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                a61 a61Var = al6Var.b;
                sl6 sl6Var4 = al6Var.w;
                al6Var.s = -1;
                if (!(tLObject11 instanceof TLRPC.auth_SentCode)) {
                    if (tL_error8 != null) {
                        String str14 = tL_error8.text;
                        if (str14 != null && str14.startsWith("FLOOD_WAIT_")) {
                            ol.e3(new wk6(al6Var, b7), Integer.parseInt(tL_error8.text.substring(11)) * 1000);
                            break;
                        } else {
                            String str15 = tL_error8.text;
                            if (str15 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str15)) {
                                sl6Var4.J1(0, true, null, true);
                                sl6Var4.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, null));
                                break;
                            } else {
                                al6Var.e = tL_error8.text;
                                al6Var.f = false;
                                a61Var.setLoading(false);
                                new b41(sl6Var4.a0, null).H(R.raw.error, pf6.a0(null, null, 2131743519, tL_error8.text));
                                break;
                            }
                        }
                    }
                } else {
                    al6Var.f = false;
                    a61Var.setLoading(false);
                    ro5 parentLayout = sl6Var4.getParentLayout();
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
                    sl6Var4.q1(al6Var.d, (TLRPC.auth_SentCode) tLObject11, true);
                    break;
                }
                break;
            default:
                al6 al6Var2 = (al6) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.c;
                sl6 sl6Var5 = al6Var2.w;
                sl6Var5.e = true;
                sl6 sl6Var6 = (sl6) LaunchActivity.M();
                if (sl6Var6 == null) {
                    i8 = ((e) sl6Var5).currentAccount;
                    sl6Var6 = new sl6(i8);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(sl6Var6);
                    }
                }
                sl6Var6.F1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
        }
    }

    public /* synthetic */ pw5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = obj3;
    }

    public /* synthetic */ pw5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
