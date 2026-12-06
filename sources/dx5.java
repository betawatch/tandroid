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
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dx5(TLRPC.TL_error tL_error, gw1 gw1Var, TLRPC.User user) {
        this.a = (byte) 4;
        this.b = tL_error;
        this.d = gw1Var;
        this.c = user;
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
                fx5 fx5Var = (fx5) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                gx5 gx5Var = fx5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    lx5 lx5Var = gx5Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = lx5Var.j1;
                        if (chatFull != null) {
                            int i8 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i8;
                            if (i8 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            gk7.a0(lx5Var.a).y1(lx5Var.j1.invitesCount, lx5Var.W1);
                        }
                        sg1 sg1Var = lx5Var.Z1;
                        if (sg1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = lx5Var.h1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            dh1 dh1Var = sg1Var.a;
                            ArrayList arrayList = dh1Var.q0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = uic.h(dh1Var.getAccountInstance().a).n;
                            i = ((e) dh1Var).currentAccount;
                            if (new k97(i, tL_channelAdminLogEvent, dh1Var.p0, dh1Var.o0, dh1Var.f, dh1Var.U, true).U >= 0) {
                                dh1Var.O0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    dh1Var.E0.N = true;
                                    ah1 ah1Var = dh1Var.F;
                                    ah1Var.p(ah1Var.h, size2);
                                    dh1Var.Y0();
                                }
                                dh1Var.A0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull2 = lx5Var.j1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (lx5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 1:
                vx5 vx5Var = (vx5) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error2 == null) {
                    vx5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull N0 = qh7.s1(vx5Var.a).N0(vx5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = vx5Var.p2;
                    }
                    if (vx5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", vx5Var.p2.link));
                        h41.j(vx5Var.g2).j();
                        vx5Var.dismiss();
                    }
                }
                vx5Var.o2 = false;
                break;
            case 2:
                rx5 rx5Var = (rx5) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                rx5Var.h = null;
                rx5Var.c = arrayList2;
                rx5Var.d = arrayList3;
                u2a u2aVar = rx5Var.e;
                u2aVar.f(arrayList2, null);
                vx5 vx5Var2 = rx5Var.n;
                vx5Var2.E0(rx5Var.f - 1);
                rx5Var.f();
                if (!u2aVar.e() && rx5Var.b() <= 2) {
                    vx5Var2.p1.e(false, true);
                    break;
                }
                break;
            case 3:
                sy5 sy5Var = (sy5) this.d;
                OverScroller overScroller = (OverScroller) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (sy5Var.E != null && overScroller.computeScrollOffset()) {
                    sy5Var.e0 = Math.max(0.0f, Math.min(sy5Var.d0, overScroller.getCurrY()));
                    sy5Var.E.invalidate();
                    sy5Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 4:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                gw1 gw1Var = (gw1) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                String str = LaunchActivity.C1;
                if (tL_error3 == null) {
                    if (user != null && !ijc.D(user)) {
                        f10.v(fg6.a0(null, null, 2131747863, ijc.k(user, true)), h41.b0(gw1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    h41.b0(gw1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                uh5 uh5Var = (uh5) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = LaunchActivity.C1;
                try {
                    uh5Var.run();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    xj.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.d;
                TLObject tLObject4 = (TLObject) this.c;
                rvb rvbVar = (rvb) this.b;
                String str3 = LaunchActivity.C1;
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.S0 = rvbVar;
                    launchActivity2.Q0 = df4.s(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    df4.H(rvbVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.d;
                uh5 uh5Var2 = (uh5) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str4 = LaunchActivity.C1;
                try {
                    uh5Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        xj.u0(launchActivity3, fg6.M0(2131743417, null), true);
                    } else {
                        launchActivity3.F0(xj.K(launchActivity3, null, fg6.M0(2131751063, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 8:
                LaunchActivity launchActivity4 = (LaunchActivity) this.d;
                int[] iArr = (int[]) this.b;
                long[] jArr = (long[]) this.c;
                String str5 = LaunchActivity.C1;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    yt7.f(launchActivity4.P).k(yt7.A5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity5 = (LaunchActivity) this.d;
                rvb rvbVar2 = (rvb) this.b;
                File file = (File) this.c;
                String str6 = LaunchActivity.C1;
                rvbVar2.b(file, rvbVar2.c);
                ul.e3(new e46(launchActivity5, b5));
                break;
            case 10:
                LaunchActivity launchActivity6 = (LaunchActivity) this.d;
                TLRPC.User user2 = (TLRPC.User) this.b;
                v56 v56Var = (v56) this.c;
                String str7 = LaunchActivity.C1;
                qh7.s1(launchActivity6.P).j4(user2, true, false);
                v56Var.a(user2);
                break;
            case 11:
                ok okVar = (ok) this.d;
                String str8 = (String) this.b;
                String str9 = (String) this.c;
                LaunchActivity launchActivity7 = (LaunchActivity) okVar.b;
                String str10 = LaunchActivity.C1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (svb.P0(string) != null && !svb.P0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (svb.P0(string2) != null && svb.P0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || svb.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        rvb P0 = svb.P0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(P0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                yt7.e().k(yt7.y4, P0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                svb.K1(P0, false, -1, null);
                                break;
                            }
                        } else {
                            yt7.e().k(yt7.y4, P0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = qwb.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(x8f.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (ul.Q1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        if4.g(e3, true);
                        return;
                    }
                }
                break;
            case 12:
                sa6 sa6Var = (sa6) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.b;
                sa6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        xj.u0(sa6Var.a, fg6.M0(2131743417, null), true);
                    }
                    ka6 ka6Var = new ka6(sa6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        lfc lfcVar = new lfc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        lfcVar.k0 = ka6Var;
                        sa6Var.u(lfcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.J = password;
                        twoStepVerificationActivity.K = false;
                        sa6Var.u(twoStepVerificationActivity, false);
                        ka6Var.run();
                        break;
                    }
                }
                break;
            case 13:
                oa6 oa6Var = (oa6) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.b;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    oa6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    oa6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                } else {
                    userFull = null;
                }
                xsc.m(user3, false, userFull != null && userFull.video_calls_available, oa6Var.getParentActivity(), userFull, oa6Var.getAccountInstance());
                break;
            case 14:
                db6 db6Var = (db6) this.d;
                eb6 eb6Var = (eb6) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.c;
                cb6 cb6Var = db6Var.h;
                if (cb6Var != null && db6Var.e == eb6Var) {
                    cb6Var.a(clickableSpan);
                    db6Var.e = null;
                    db6Var.b.e(true);
                    break;
                }
                break;
            case 15:
                ne6 ne6Var = (ne6) this.d;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                int i10 = ne6Var.e;
                if (!ne6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        qh7.s1(i10).k4(groupcall.users, false);
                        qh7.s1(i10).d4(groupcall.chats, false);
                        ne6Var.s = groupcall.call;
                        yt7.f(i10).k(yt7.H2, Long.valueOf(ne6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        ul.e3(new le6(ne6Var, (byte) 4));
                    }
                    if (ne6Var.I) {
                        Runnable runnable = ne6Var.K;
                        if (runnable != null) {
                            ul.r(runnable);
                        }
                        le6 le6Var = new le6(ne6Var, (byte) 5);
                        ne6Var.K = le6Var;
                        ul.f3(le6Var, ne6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 16:
                int[] iArr2 = (int[]) this.d;
                int[] iArr3 = (int[]) this.b;
                Runnable runnable2 = (Runnable) this.c;
                int i11 = iArr2[0] + 1;
                iArr2[0] = i11;
                if (i11 >= iArr3[0] && runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 17:
                lh6 lh6Var = (lh6) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                ImageView imageView = new ImageView(lh6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    if4.g(e4, true);
                }
                ul.f3(new dx5(lh6Var, viewGroup, gLSurfaceView, (byte) 18), 100L);
                break;
            case 18:
                lh6 lh6Var2 = (lh6) this.d;
                try {
                    ((ViewGroup) this.b).removeView((GLSurfaceView) this.c);
                } catch (Exception e5) {
                    if4.g(e5, true);
                }
                lh6Var2.J = true;
                lh6Var2.finishFragment();
                break;
            case 19:
                lh6 lh6Var3 = (lh6) this.d;
                wd[] wdVarArr = (wd[]) this.b;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.c;
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                wdVarArr[0] = null;
                lh6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                lh6Var3.finishFragment();
                break;
            case 20:
                zh6 zh6Var = (zh6) this.d;
                yh6 yh6Var = (yh6) this.b;
                yh6 yh6Var2 = (yh6) this.c;
                ArrayList arrayList4 = zh6Var.J;
                if (yh6Var != null) {
                    arrayList4.remove(yh6Var);
                }
                arrayList4.add(yh6Var2);
                zh6Var.K.k(yh6Var2.a, yh6Var2);
                zh6.q();
                yt7.e().k(yt7.I4, new Object[0]);
                break;
            case 21:
                ((im6) this.d).F1((String) this.b, (TLRPC.auth_SentCode) this.c);
                break;
            case 22:
                ((im6) this.d).q1((Bundle) this.b, (TLRPC.auth_SentCode) ((TLObject) this.c), true);
                break;
            case 23:
                vz vzVar = (vz) this.d;
                EditText editText = (EditText) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                editText.removeTextChangedListener(vzVar);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 24:
                vj6 vj6Var = (vj6) this.d;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.b;
                im6 im6Var = vj6Var.a0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || im6Var.G != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            im6Var.C1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        im6Var.q1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    im6Var.finishFragment();
                    im6Var.e0.run();
                    break;
                }
                break;
            case 25:
                uk6 uk6Var = (uk6) this.d;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.b;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.c;
                TLRPC.FileLocation fileLocation = photoSize.location;
                uk6Var.O = fileLocation;
                uk6Var.P = photoSize2.location;
                uk6Var.e.n(sr5.e(fileLocation), "50_50", uk6Var.f, null);
                break;
            case 26:
                ll6 ll6Var = (ll6) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.c;
                byte b7 = ll6Var.i0;
                im6 im6Var2 = ll6Var.v0;
                ll6Var.x(false);
                ll6Var.g0 = false;
                if (tL_error6 == null) {
                    Activity parentActivity = im6Var2.getParentActivity();
                    if (parentActivity != null) {
                        ll6Var.o(new j86(ll6Var, parentActivity, (byte) 20));
                        break;
                    }
                } else {
                    ll6Var.h0 = tL_error6.text;
                    if (b7 == 3) {
                        int i12 = ll6Var.j0;
                        if (i12 != 4) {
                            b = 2;
                            if (i12 != 2) {
                                if (i12 != 17) {
                                }
                            }
                        }
                        ll6Var.r();
                        if (b7 == 15) {
                            yt7.e().a(ll6Var, yt7.l4);
                        } else if (b7 == 2) {
                            ul.A3(true);
                            yt7.e().a(ll6Var, yt7.l4);
                        } else if (b7 == 3) {
                            ul.z3(true);
                            yt7.e().a(ll6Var, yt7.m4);
                        }
                        ll6Var.f0 = true;
                        if (b7 != 3) {
                            i2 = ((e) im6Var2).currentAccount;
                            xj.c0(i2, tL_error6, im6Var2, confirmphone, new Object[0]);
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                                ll6Var.c(true);
                                im6Var2.J1(0, true, null, true);
                                break;
                            }
                        } else {
                            ll6Var.w();
                            break;
                        }
                    } else {
                        b = 2;
                    }
                    if (b7 == b) {
                        int i13 = ll6Var.j0;
                        b2 = 4;
                        if (i13 != 4) {
                        }
                        ll6Var.r();
                        if (b7 == 15) {
                        }
                        ll6Var.f0 = true;
                        if (b7 != 3) {
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        ll6Var.w();
                    } else {
                        b2 = 4;
                    }
                    if (b7 == b2) {
                        int i14 = ll6Var.j0;
                        if (i14 != b) {
                            if (i14 != 17) {
                            }
                        }
                        ll6Var.r();
                    }
                    if (b7 == 15) {
                    }
                    ll6Var.f0 = true;
                    if (b7 != 3) {
                    }
                    if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    ll6Var.w();
                }
                break;
            case 27:
                ll6 ll6Var2 = (ll6) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                byte b8 = ll6Var2.i0;
                im6 im6Var3 = ll6Var2.v0;
                ll6Var2.x(false);
                ll6Var2.g0 = false;
                if (tL_error7 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject9;
                    ll6Var2.t();
                    ll6Var2.s();
                    i3 = ((e) im6Var3).currentAccount;
                    uic.h(i3).v(user4);
                    i4 = ((e) im6Var3).currentAccount;
                    uic.h(i4).u(true);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(user4);
                    i5 = ((e) im6Var3).currentAccount;
                    gk7.a0(i5).o1(arrayList5, null, true, true);
                    i6 = ((e) im6Var3).currentAccount;
                    qh7.s1(i6).j4(user4, false, false);
                    i7 = ((e) im6Var3).currentAccount;
                    yt7.f(i7).k(49, new Object[0]);
                    im6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b8 == 3) {
                        ul.U();
                    }
                    ll6Var2.o(new yk6(ll6Var2, (byte) 5));
                    break;
                } else {
                    ll6Var2.h0 = tL_error7.text;
                    ll6Var2.g0 = false;
                    im6Var3.K1(false, true);
                    if (b8 == 3) {
                        int i15 = ll6Var2.j0;
                        if (i15 != 4) {
                            b3 = 2;
                            if (i15 != 2) {
                                if (i15 != 17) {
                                }
                            }
                        }
                        ll6Var2.r();
                        if (b8 == 15) {
                            yt7.e().a(ll6Var2, yt7.l4);
                        } else if (b8 == 2) {
                            ul.A3(true);
                            yt7.e().a(ll6Var2, yt7.l4);
                        } else if (b8 == 3) {
                            ul.z3(true);
                            yt7.e().a(ll6Var2, yt7.m4);
                        }
                        ll6Var2.f0 = true;
                        if (b8 != 3) {
                            if (tL_error7.text.contains("PHONE_NUMBER_INVALID")) {
                                im6Var3.z1(fg6.M0(2131745743, null), fg6.M0(2131748926, "InvalidPhoneNumber"));
                            } else if (tL_error7.text.contains("PHONE_CODE_EMPTY") || tL_error7.text.contains("PHONE_CODE_INVALID")) {
                                ll6Var2.w();
                                break;
                            } else if (tL_error7.text.contains("PHONE_CODE_EXPIRED")) {
                                ll6Var2.c(true);
                                im6Var3.J1(0, true, null, true);
                                im6Var3.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                            } else if (tL_error7.text.startsWith("FLOOD_WAIT")) {
                                im6Var3.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, "FloodWait"));
                            } else {
                                im6Var3.z1(fg6.M0(2131745743, null), fg6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error7.text);
                            }
                            int i16 = 0;
                            while (true) {
                                vl2 vl2Var = ll6Var2.f;
                                jm2[] jm2VarArr = vl2Var.f;
                                if (i16 >= jm2VarArr.length) {
                                    vl2Var.e = false;
                                    jm2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    jm2VarArr[i16].setText("");
                                    i16++;
                                }
                            }
                        }
                    } else {
                        b3 = 2;
                    }
                    if (b8 == b3) {
                        int i17 = ll6Var2.j0;
                        b4 = 4;
                        if (i17 != 4) {
                        }
                        ll6Var2.r();
                        if (b8 == 15) {
                        }
                        ll6Var2.f0 = true;
                        if (b8 != 3) {
                        }
                    } else {
                        b4 = 4;
                    }
                    if (b8 == b4) {
                        int i18 = ll6Var2.j0;
                        if (i18 != b3) {
                            if (i18 != 17) {
                            }
                        }
                        ll6Var2.r();
                    }
                    if (b8 == 15) {
                    }
                    ll6Var2.f0 = true;
                    if (b8 != 3) {
                    }
                }
                break;
            case 28:
                ll6 ll6Var3 = (ll6) this.d;
                Bundle bundle2 = (Bundle) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                ll6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject10;
                ll6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    ll6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    ll6Var3.j0 = 16;
                }
                ll6Var3.v0.q1(bundle2, tL_auth_sentCode, true);
                break;
            default:
                rl6 rl6Var = (rl6) this.d;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                g61 g61Var = rl6Var.b;
                im6 im6Var4 = rl6Var.w;
                rl6Var.s = -1;
                if (!(tLObject11 instanceof TLRPC.auth_SentCode)) {
                    if (tL_error8 != null) {
                        String str14 = tL_error8.text;
                        if (str14 != null && str14.startsWith("FLOOD_WAIT_")) {
                            ul.f3(new ml6(rl6Var, b6), Integer.parseInt(tL_error8.text.substring(11)) * 1000);
                            break;
                        } else {
                            String str15 = tL_error8.text;
                            if (str15 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str15)) {
                                im6Var4.J1(0, true, null, true);
                                im6Var4.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, null));
                                break;
                            } else {
                                rl6Var.e = tL_error8.text;
                                rl6Var.f = false;
                                g61Var.setLoading(false);
                                new h41(im6Var4.a0, null).H(R.raw.error, fg6.a0(null, null, 2131743475, tL_error8.text));
                                break;
                            }
                        }
                    }
                } else {
                    rl6Var.f = false;
                    g61Var.setLoading(false);
                    fp5 parentLayout = im6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) iq1.o(1, fragmentStack);
                        ArrayList arrayList6 = new ArrayList(fragmentStack);
                        int size3 = arrayList6.size();
                        int i19 = 0;
                        while (i19 < size3) {
                            Object obj = arrayList6.get(i19);
                            i19++;
                            e eVar2 = (e) obj;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            ((ActionBarLayout) parentLayout).j(true, false);
                        }
                    }
                    im6Var4.q1(rl6Var.d, (TLRPC.auth_SentCode) tLObject11, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dx5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = obj3;
    }

    public /* synthetic */ dx5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
