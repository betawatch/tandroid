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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ou5(Object obj, Object obj2, Object obj3, byte b) {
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
                ev5 ev5Var = (ev5) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                ev5Var.f2 = true;
                break;
            case 1:
                yu5 yu5Var = (yu5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                zu5 zu5Var = yu5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    ev5 ev5Var2 = zu5Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = ev5Var2.n1;
                        if (chatFull != null) {
                            int i8 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i8;
                            if (i8 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            uh7.a0(ev5Var2.a).x1(ev5Var2.n1.invitesCount, ev5Var2.a2);
                        }
                        nf1 nf1Var = ev5Var2.d2;
                        if (nf1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = ev5Var2.l1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            yf1 yf1Var = nf1Var.a;
                            ArrayList arrayList = yf1Var.q0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = wec.h(yf1Var.getAccountInstance().a).n;
                            i = ((e) yf1Var).currentAccount;
                            if (new a77(i, tL_channelAdminLogEvent, yf1Var.p0, yf1Var.o0, yf1Var.f, yf1Var.U, true).U >= 0) {
                                yf1Var.N0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    yf1Var.E0.N = true;
                                    vf1 vf1Var = yf1Var.F;
                                    vf1Var.p(vf1Var.h, size2);
                                    yf1Var.X0();
                                }
                                yf1Var.A0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull2 = ev5Var2.n1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (ev5Var2.d2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 2:
                ov5 ov5Var = (ov5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    ov5Var.t2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull N0 = ef7.s1(ov5Var.a).N0(ov5Var.p2);
                    if (N0 != null) {
                        N0.exported_invite = ov5Var.t2;
                    }
                    if (ov5Var.t2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ov5Var.t2.link));
                        e31.j(ov5Var.k2).j();
                        ov5Var.dismiss();
                    }
                }
                ov5Var.s2 = false;
                break;
            case 3:
                kv5 kv5Var = (kv5) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                kv5Var.h = null;
                kv5Var.c = arrayList2;
                kv5Var.d = arrayList3;
                jz9 jz9Var = kv5Var.e;
                jz9Var.f(arrayList2, null);
                ov5 ov5Var2 = kv5Var.n;
                ov5Var2.K0(kv5Var.f - 1);
                kv5Var.f();
                if (!jz9Var.e() && kv5Var.b() <= 2) {
                    ov5Var2.t1.e(false, true);
                    break;
                }
                break;
            case 4:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                cv1 cv1Var = (cv1) this.d;
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str = LaunchActivity.C1;
                if (tL_error3 == null) {
                    if (user2 != null && !jfc.D(user2)) {
                        b00.v(xd6.a0(null, null, 2131747907, jfc.k(user2, true)), e31.b0(cv1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    e31.b0(cv1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                qi5 qi5Var = (qi5) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str2 = LaunchActivity.C1;
                try {
                    qi5Var.run();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    jj.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                wrb wrbVar = (wrb) this.d;
                String str3 = LaunchActivity.C1;
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.S0 = wrbVar;
                    launchActivity2.Q0 = zc4.s(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    zc4.H(wrbVar.F).Y(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                qi5 qi5Var2 = (qi5) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str4 = LaunchActivity.C1;
                try {
                    qi5Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        jj.u0(launchActivity3, xd6.M0(2131743467, null), true);
                    } else {
                        launchActivity3.F0(jj.K(launchActivity3, null, xd6.M0(2131751062, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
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
                    lq7.f(launchActivity4.P).k(lq7.y5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                wrb wrbVar2 = (wrb) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.C1;
                wrbVar2.b(file, wrbVar2.c);
                hl.d3(new x16(launchActivity5, b5));
                break;
            case 10:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                TLRPC.User user3 = (TLRPC.User) this.c;
                o36 o36Var = (o36) this.d;
                String str7 = LaunchActivity.C1;
                ef7.s1(launchActivity6.P).i4(user3, true, false);
                o36Var.a(user3);
                break;
            case 11:
                ak akVar = (ak) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) akVar.b;
                String str10 = LaunchActivity.C1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (xrb.O0(string) != null && !xrb.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (xrb.O0(string2) != null && xrb.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || xrb.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        wrb O0 = xrb.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(O0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                lq7.e().k(lq7.w4, O0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                xrb.I1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            lq7.e().k(lq7.w4, O0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = vsb.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(w4f.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (hl.P1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        ed4.g(e3, true);
                        return;
                    }
                }
                break;
            case 12:
                k86 k86Var = (k86) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                k86Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.a0(password, false)) {
                        jj.u0(k86Var.a, xd6.M0(2131743467, null), true);
                    }
                    d86 d86Var = new d86(k86Var, str13, (byte) 2);
                    if (!password.has_password) {
                        nbc nbcVar = new nbc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        nbcVar.k0 = d86Var;
                        k86Var.u(nbcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.J = password;
                        twoStepVerificationActivity.K = false;
                        k86Var.u(twoStepVerificationActivity, false);
                        d86Var.run();
                        break;
                    }
                }
                break;
            case 13:
                h86 h86Var = (h86) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.User user4 = (TLRPC.User) this.c;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    h86Var.getMessagesController().j4(tL_users_userFull.users, false);
                    h86Var.getMessagesController().c4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                } else {
                    userFull = null;
                }
                yoc.m(user4, false, userFull != null && userFull.video_calls_available, h86Var.getParentActivity(), userFull, h86Var.getAccountInstance());
                break;
            case 14:
                v86 v86Var = (v86) this.b;
                w86 w86Var = (w86) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                u86 u86Var = v86Var.h;
                if (u86Var != null && v86Var.e == w86Var) {
                    u86Var.a(clickableSpan);
                    v86Var.e = null;
                    v86Var.b.e(true);
                    break;
                }
                break;
            case 15:
                fc6 fc6Var = (fc6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i10 = fc6Var.e;
                if (!fc6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        ef7.s1(i10).j4(groupcall.users, false);
                        ef7.s1(i10).c4(groupcall.chats, false);
                        fc6Var.s = groupcall.call;
                        lq7.f(i10).k(lq7.F2, Long.valueOf(fc6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        hl.d3(new dc6(fc6Var, (byte) 4));
                    }
                    if (fc6Var.I) {
                        Runnable runnable = fc6Var.K;
                        if (runnable != null) {
                            hl.r(runnable);
                        }
                        dc6 dc6Var = new dc6(fc6Var, (byte) 5);
                        fc6Var.K = dc6Var;
                        hl.e3(dc6Var, fc6Var.o() ? 5000 : 20000);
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
                df6 df6Var = (df6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(df6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    ed4.g(e4, true);
                }
                hl.e3(new ou5((Object) df6Var, (Object) viewGroup, (Object) gLSurfaceView, (byte) 18), 100L);
                break;
            case 18:
                df6 df6Var2 = (df6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    ed4.g(e5, true);
                }
                df6Var2.J = true;
                df6Var2.finishFragment();
                break;
            case 19:
                df6 df6Var3 = (df6) this.b;
                id[] idVarArr = (id[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    idVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                idVarArr[0] = null;
                df6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                df6Var3.finishFragment();
                break;
            case 20:
                rf6 rf6Var = (rf6) this.b;
                qf6 qf6Var = (qf6) this.c;
                qf6 qf6Var2 = (qf6) this.d;
                ArrayList arrayList4 = rf6Var.J;
                if (qf6Var != null) {
                    arrayList4.remove(qf6Var);
                }
                arrayList4.add(qf6Var2);
                rf6Var.K.k(qf6Var2.a, qf6Var2);
                rf6.q();
                lq7.e().k(lq7.G4, new Object[0]);
                break;
            case 21:
                ((ak6) this.b).E1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 22:
                ((ak6) this.b).p1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                break;
            case 23:
                qy qyVar = (qy) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(qyVar);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 24:
                nh6 nh6Var = (nh6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                ak6 ak6Var = nh6Var.a0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || ak6Var.G != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            ak6Var.B1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        ak6Var.p1(bundle2, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    ak6Var.finishFragment();
                    ak6Var.e0.run();
                    break;
                }
                break;
            case 25:
                mi6 mi6Var = (mi6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                mi6Var.O = fileLocation;
                mi6Var.P = photoSize2.location;
                mi6Var.e.n(mp5.e(fileLocation), "50_50", mi6Var.f, null);
                break;
            case 26:
                dj6 dj6Var = (dj6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b7 = dj6Var.i0;
                ak6 ak6Var2 = dj6Var.v0;
                dj6Var.y(false);
                dj6Var.g0 = false;
                if (tL_error6 == null) {
                    Activity parentActivity = ak6Var2.getParentActivity();
                    if (parentActivity != null) {
                        dj6Var.o(new f66(dj6Var, parentActivity, (byte) 19));
                        break;
                    }
                } else {
                    dj6Var.h0 = tL_error6.text;
                    if (b7 == 3) {
                        int i12 = dj6Var.j0;
                        if (i12 != 4) {
                            b = 2;
                            if (i12 != 2) {
                                if (i12 != 17) {
                                }
                            }
                        }
                        dj6Var.r();
                        if (b7 == 15) {
                            lq7.e().a(dj6Var, lq7.j4);
                        } else if (b7 == 2) {
                            hl.z3(true);
                            lq7.e().a(dj6Var, lq7.j4);
                        } else if (b7 == 3) {
                            hl.y3(true);
                            lq7.e().a(dj6Var, lq7.k4);
                        }
                        dj6Var.f0 = true;
                        if (b7 != 3) {
                            i2 = ((e) ak6Var2).currentAccount;
                            jj.c0(i2, tL_error6, ak6Var2, confirmphone, new Object[0]);
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                                dj6Var.c(true);
                                ak6Var2.I1(0, true, null, true);
                                break;
                            }
                        } else {
                            dj6Var.x();
                            break;
                        }
                    } else {
                        b = 2;
                    }
                    if (b7 == b) {
                        int i13 = dj6Var.j0;
                        b2 = 4;
                        if (i13 != 4) {
                        }
                        dj6Var.r();
                        if (b7 == 15) {
                        }
                        dj6Var.f0 = true;
                        if (b7 != 3) {
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        dj6Var.x();
                    } else {
                        b2 = 4;
                    }
                    if (b7 == b2) {
                        int i14 = dj6Var.j0;
                        if (i14 != b) {
                            if (i14 != 17) {
                            }
                        }
                        dj6Var.r();
                    }
                    if (b7 == 15) {
                    }
                    dj6Var.f0 = true;
                    if (b7 != 3) {
                    }
                    if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    dj6Var.x();
                }
                break;
            case 27:
                dj6 dj6Var2 = (dj6) this.b;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                byte b8 = dj6Var2.i0;
                ak6 ak6Var3 = dj6Var2.v0;
                dj6Var2.y(false);
                dj6Var2.g0 = false;
                if (tL_error7 == null) {
                    TLRPC.User user5 = (TLRPC.User) tLObject9;
                    dj6Var2.t();
                    dj6Var2.s();
                    i3 = ((e) ak6Var3).currentAccount;
                    wec.h(i3).v(user5);
                    i4 = ((e) ak6Var3).currentAccount;
                    wec.h(i4).u(true);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(user5);
                    i5 = ((e) ak6Var3).currentAccount;
                    uh7.a0(i5).n1(arrayList5, null, true, true);
                    i6 = ((e) ak6Var3).currentAccount;
                    ef7.s1(i6).i4(user5, false, false);
                    i7 = ((e) ak6Var3).currentAccount;
                    lq7.f(i7).k(47, new Object[0]);
                    ak6Var3.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b8 == 3) {
                        hl.U();
                    }
                    dj6Var2.o(new qi6(dj6Var2, (byte) 5));
                    break;
                } else {
                    dj6Var2.h0 = tL_error7.text;
                    dj6Var2.g0 = false;
                    ak6Var3.J1(false, true);
                    if (b8 == 3) {
                        int i15 = dj6Var2.j0;
                        if (i15 != 4) {
                            b3 = 2;
                            if (i15 != 2) {
                                if (i15 != 17) {
                                }
                            }
                        }
                        dj6Var2.r();
                        if (b8 == 15) {
                            lq7.e().a(dj6Var2, lq7.j4);
                        } else if (b8 == 2) {
                            hl.z3(true);
                            lq7.e().a(dj6Var2, lq7.j4);
                        } else if (b8 == 3) {
                            hl.y3(true);
                            lq7.e().a(dj6Var2, lq7.k4);
                        }
                        dj6Var2.f0 = true;
                        if (b8 != 3) {
                            if (tL_error7.text.contains("PHONE_NUMBER_INVALID")) {
                                ak6Var3.y1(xd6.M0(2131745790, null), xd6.M0(2131748925, "InvalidPhoneNumber"));
                            } else if (tL_error7.text.contains("PHONE_CODE_EMPTY") || tL_error7.text.contains("PHONE_CODE_INVALID")) {
                                dj6Var2.x();
                                break;
                            } else if (tL_error7.text.contains("PHONE_CODE_EXPIRED")) {
                                dj6Var2.c(true);
                                ak6Var3.I1(0, true, null, true);
                                ak6Var3.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                            } else if (tL_error7.text.startsWith("FLOOD_WAIT")) {
                                ak6Var3.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, "FloodWait"));
                            } else {
                                ak6Var3.y1(xd6.M0(2131745790, null), xd6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error7.text);
                            }
                            int i16 = 0;
                            while (true) {
                                kk2 kk2Var = dj6Var2.f;
                                yk2[] yk2VarArr = kk2Var.f;
                                if (i16 >= yk2VarArr.length) {
                                    kk2Var.e = false;
                                    yk2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    yk2VarArr[i16].setText("");
                                    i16++;
                                }
                            }
                        }
                    } else {
                        b3 = 2;
                    }
                    if (b8 == b3) {
                        int i17 = dj6Var2.j0;
                        b4 = 4;
                        if (i17 != 4) {
                        }
                        dj6Var2.r();
                        if (b8 == 15) {
                        }
                        dj6Var2.f0 = true;
                        if (b8 != 3) {
                        }
                    } else {
                        b4 = 4;
                    }
                    if (b8 == b4) {
                        int i18 = dj6Var2.j0;
                        if (i18 != b3) {
                            if (i18 != 17) {
                            }
                        }
                        dj6Var2.r();
                    }
                    if (b8 == 15) {
                    }
                    dj6Var2.f0 = true;
                    if (b8 != 3) {
                    }
                }
                break;
            case 28:
                dj6 dj6Var3 = (dj6) this.b;
                Bundle bundle3 = (Bundle) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                dj6Var3.r0 = bundle3;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject10;
                dj6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    dj6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    dj6Var3.j0 = 16;
                }
                dj6Var3.v0.p1(bundle3, tL_auth_sentCode, true);
                break;
            default:
                jj6 jj6Var = (jj6) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                d51 d51Var = jj6Var.b;
                ak6 ak6Var4 = jj6Var.w;
                jj6Var.s = -1;
                if (!(tLObject11 instanceof TLRPC.auth_SentCode)) {
                    if (tL_error8 != null) {
                        String str14 = tL_error8.text;
                        if (str14 != null && str14.startsWith("FLOOD_WAIT_")) {
                            hl.e3(new ej6(jj6Var, b6), Integer.parseInt(tL_error8.text.substring(11)) * 1000);
                            break;
                        } else {
                            String str15 = tL_error8.text;
                            if (str15 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str15)) {
                                ak6Var4.I1(0, true, null, true);
                                ak6Var4.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, null));
                                break;
                            } else {
                                jj6Var.e = tL_error8.text;
                                jj6Var.f = false;
                                d51Var.setLoading(false);
                                new e31(ak6Var4.a0, null).H(R.raw.error, xd6.a0(null, null, 2131743525, tL_error8.text));
                                break;
                            }
                        }
                    }
                } else {
                    jj6Var.f = false;
                    d51Var.setLoading(false);
                    zm5 parentLayout = ak6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar2 = fragmentStack.isEmpty() ? null : (e) dp1.m(1, fragmentStack);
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
                    ak6Var4.p1(jj6Var.d, (TLRPC.auth_SentCode) tLObject11, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ou5(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
