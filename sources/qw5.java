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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qw5(TLRPC.TL_error tL_error, cw1 cw1Var, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = tL_error;
        this.d = cw1Var;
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
                sw5 sw5Var = (sw5) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                tw5 tw5Var = sw5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    yw5 yw5Var = tw5Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = yw5Var.j1;
                        if (chatFull != null) {
                            int i9 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i9;
                            if (i9 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            pj7.a0(yw5Var.a).y1(yw5Var.j1.invitesCount, yw5Var.W1);
                        }
                        ng1 ng1Var = yw5Var.Z1;
                        if (ng1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = yw5Var.h1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            yg1 yg1Var = ng1Var.a;
                            ArrayList arrayList = yg1Var.q0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = ygc.h(yg1Var.getAccountInstance().a).n;
                            i = ((e) yg1Var).currentAccount;
                            if (new u87(i, tL_channelAdminLogEvent, yg1Var.p0, yg1Var.o0, yg1Var.f, yg1Var.U, true).U >= 0) {
                                yg1Var.O0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    yg1Var.E0.N = true;
                                    vg1 vg1Var = yg1Var.F;
                                    vg1Var.p(vg1Var.h, size2);
                                    yg1Var.Y0();
                                }
                                yg1Var.A0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull2 = yw5Var.j1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (yw5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 1:
                ix5 ix5Var = (ix5) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error2 == null) {
                    ix5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull N0 = ah7.s1(ix5Var.a).N0(ix5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = ix5Var.p2;
                    }
                    if (ix5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ix5Var.p2.link));
                        c41.j(ix5Var.g2).j();
                        ix5Var.dismiss();
                    }
                }
                ix5Var.o2 = false;
                break;
            case 2:
                ex5 ex5Var = (ex5) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ex5Var.h = null;
                ex5Var.c = arrayList2;
                ex5Var.d = arrayList3;
                c1a c1aVar = ex5Var.e;
                c1aVar.f(arrayList2, null);
                ix5 ix5Var2 = ex5Var.n;
                ix5Var2.E0(ex5Var.f - 1);
                ex5Var.f();
                if (!c1aVar.e() && ex5Var.b() <= 2) {
                    ix5Var2.p1.e(false, true);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                cw1 cw1Var = (cw1) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                String str = LaunchActivity.C1;
                if (tL_error3 == null) {
                    if (user != null && !mhc.D(user)) {
                        a10.v(qf6.a0(null, null, 2131747902, mhc.k(user, true)), c41.b0(cw1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    c41.b0(cw1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 4:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                pk5 pk5Var = (pk5) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = LaunchActivity.C1;
                try {
                    pk5Var.run();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    rj.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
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
                    launchActivity2.Q0 = qe4.s(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    qe4.H(vtbVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.d;
                pk5 pk5Var2 = (pk5) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str4 = LaunchActivity.C1;
                try {
                    pk5Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        rj.u0(launchActivity3, qf6.M0(2131743458, null), true);
                    } else {
                        launchActivity3.F0(rj.K(launchActivity3, null, qf6.M0(2131751062, null) + "\n" + tL_error4.text));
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
                vtb vtbVar2 = (vtb) this.b;
                File file = (File) this.c;
                String str6 = LaunchActivity.C1;
                vtbVar2.b(file, vtbVar2.c);
                pl.e3(new q36(launchActivity5, b5));
                break;
            case 9:
                LaunchActivity launchActivity6 = (LaunchActivity) this.d;
                TLRPC.User user2 = (TLRPC.User) this.b;
                h56 h56Var = (h56) this.c;
                String str7 = LaunchActivity.C1;
                ah7.s1(launchActivity6.P).j4(user2, true, false);
                h56Var.a(user2);
                break;
            case 10:
                ik ikVar = (ik) this.d;
                String str8 = (String) this.b;
                String str9 = (String) this.c;
                LaunchActivity launchActivity7 = (LaunchActivity) ikVar.b;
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
                                es7.e().k(es7.w4, O0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                wtb.I1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            es7.e().k(es7.w4, O0, Boolean.FALSE, null, -1);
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
                        if (pl.Q1() && (actionBarLayout = launchActivity7.r0) != null) {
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
                da6 da6Var = (da6) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.b;
                da6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        rj.u0(da6Var.a, qf6.M0(2131743458, null), true);
                    }
                    v96 v96Var = new v96(da6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        pdc pdcVar = new pdc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        pdcVar.k0 = v96Var;
                        da6Var.u(pdcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.J = password;
                        twoStepVerificationActivity.K = false;
                        da6Var.u(twoStepVerificationActivity, false);
                        v96Var.run();
                        break;
                    }
                }
                break;
            case 12:
                aa6 aa6Var = (aa6) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.b;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    aa6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    aa6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                } else {
                    userFull = null;
                }
                brc.m(user3, false, userFull != null && userFull.video_calls_available, aa6Var.getParentActivity(), userFull, aa6Var.getAccountInstance());
                break;
            case 13:
                oa6 oa6Var = (oa6) this.d;
                pa6 pa6Var = (pa6) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.c;
                na6 na6Var = oa6Var.h;
                if (na6Var != null && oa6Var.e == pa6Var) {
                    na6Var.a(clickableSpan);
                    oa6Var.e = null;
                    oa6Var.b.e(true);
                    break;
                }
                break;
            case 14:
                yd6 yd6Var = (yd6) this.d;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                int i11 = yd6Var.e;
                if (!yd6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        ah7.s1(i11).k4(groupcall.users, false);
                        ah7.s1(i11).d4(groupcall.chats, false);
                        yd6Var.s = groupcall.call;
                        es7.f(i11).k(es7.F2, Long.valueOf(yd6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        pl.e3(new wd6(yd6Var, (byte) 4));
                    }
                    if (yd6Var.I) {
                        Runnable runnable = yd6Var.K;
                        if (runnable != null) {
                            pl.r(runnable);
                        }
                        wd6 wd6Var = new wd6(yd6Var, (byte) 5);
                        yd6Var.K = wd6Var;
                        pl.f3(wd6Var, yd6Var.o() ? 5000 : 20000);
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
                wg6 wg6Var = (wg6) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                ImageView imageView = new ImageView(wg6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
                pl.f3(new qw5(wg6Var, viewGroup, gLSurfaceView, b6), 100L);
                break;
            case 17:
                wg6 wg6Var2 = (wg6) this.d;
                try {
                    ((ViewGroup) this.b).removeView((GLSurfaceView) this.c);
                } catch (Exception e5) {
                    ve4.g(e5, true);
                }
                wg6Var2.J = true;
                wg6Var2.finishFragment();
                break;
            case 18:
                wg6 wg6Var3 = (wg6) this.d;
                qd[] qdVarArr = (qd[]) this.b;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.c;
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                qdVarArr[0] = null;
                wg6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                wg6Var3.finishFragment();
                break;
            case 19:
                kh6 kh6Var = (kh6) this.d;
                jh6 jh6Var = (jh6) this.b;
                jh6 jh6Var2 = (jh6) this.c;
                ArrayList arrayList4 = kh6Var.J;
                if (jh6Var != null) {
                    arrayList4.remove(jh6Var);
                }
                arrayList4.add(jh6Var2);
                kh6Var.K.k(jh6Var2.a, jh6Var2);
                kh6.q();
                es7.e().k(es7.G4, new Object[0]);
                break;
            case 20:
                ((tl6) this.d).F1((String) this.b, (TLRPC.auth_SentCode) this.c);
                break;
            case 21:
                ((tl6) this.d).q1((Bundle) this.b, (TLRPC.auth_SentCode) ((TLObject) this.c), true);
                break;
            case 22:
                qz qzVar = (qz) this.d;
                EditText editText = (EditText) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                editText.removeTextChangedListener(qzVar);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 23:
                gj6 gj6Var = (gj6) this.d;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.b;
                tl6 tl6Var = gj6Var.a0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || tl6Var.G != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            tl6Var.C1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        tl6Var.q1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    tl6Var.finishFragment();
                    tl6Var.e0.run();
                    break;
                }
                break;
            case 24:
                fk6 fk6Var = (fk6) this.d;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.b;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.c;
                TLRPC.FileLocation fileLocation = photoSize.location;
                fk6Var.O = fileLocation;
                fk6Var.P = photoSize2.location;
                fk6Var.e.n(er5.e(fileLocation), "50_50", fk6Var.f, null);
                break;
            case 25:
                wk6 wk6Var = (wk6) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.c;
                byte b8 = wk6Var.i0;
                tl6 tl6Var2 = wk6Var.v0;
                wk6Var.y(false);
                wk6Var.g0 = false;
                if (tL_error6 == null) {
                    Activity parentActivity = tl6Var2.getParentActivity();
                    if (parentActivity != null) {
                        wk6Var.o(new y96(wk6Var, parentActivity, (byte) 18));
                        break;
                    }
                } else {
                    wk6Var.h0 = tL_error6.text;
                    if (b8 == 3) {
                        int i13 = wk6Var.j0;
                        if (i13 != 4) {
                            b = 2;
                            if (i13 != 2) {
                                if (i13 != 17) {
                                }
                            }
                        }
                        wk6Var.r();
                        if (b8 == 15) {
                            es7.e().a(wk6Var, es7.j4);
                        } else if (b8 == 2) {
                            pl.A3(true);
                            es7.e().a(wk6Var, es7.j4);
                        } else if (b8 == 3) {
                            pl.z3(true);
                            es7.e().a(wk6Var, es7.k4);
                        }
                        wk6Var.f0 = true;
                        if (b8 != 3) {
                            i2 = ((e) tl6Var2).currentAccount;
                            rj.c0(i2, tL_error6, tl6Var2, confirmphone, new Object[0]);
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                                wk6Var.c(true);
                                tl6Var2.J1(0, true, null, true);
                                break;
                            }
                        } else {
                            wk6Var.w();
                            break;
                        }
                    } else {
                        b = 2;
                    }
                    if (b8 == b) {
                        int i14 = wk6Var.j0;
                        b2 = 4;
                        if (i14 != 4) {
                        }
                        wk6Var.r();
                        if (b8 == 15) {
                        }
                        wk6Var.f0 = true;
                        if (b8 != 3) {
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        wk6Var.w();
                    } else {
                        b2 = 4;
                    }
                    if (b8 == b2) {
                        int i15 = wk6Var.j0;
                        if (i15 != b) {
                            if (i15 != 17) {
                            }
                        }
                        wk6Var.r();
                    }
                    if (b8 == 15) {
                    }
                    wk6Var.f0 = true;
                    if (b8 != 3) {
                    }
                    if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    wk6Var.w();
                }
                break;
            case 26:
                wk6 wk6Var2 = (wk6) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                byte b9 = wk6Var2.i0;
                tl6 tl6Var3 = wk6Var2.v0;
                wk6Var2.y(false);
                wk6Var2.g0 = false;
                if (tL_error7 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject9;
                    wk6Var2.t();
                    wk6Var2.s();
                    i3 = ((e) tl6Var3).currentAccount;
                    ygc.h(i3).v(user4);
                    i4 = ((e) tl6Var3).currentAccount;
                    ygc.h(i4).u(true);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(user4);
                    i5 = ((e) tl6Var3).currentAccount;
                    pj7.a0(i5).o1(arrayList5, null, true, true);
                    i6 = ((e) tl6Var3).currentAccount;
                    ah7.s1(i6).j4(user4, false, false);
                    i7 = ((e) tl6Var3).currentAccount;
                    es7.f(i7).k(47, new Object[0]);
                    tl6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b9 == 3) {
                        pl.U();
                    }
                    wk6Var2.o(new jk6(wk6Var2, (byte) 5));
                    break;
                } else {
                    wk6Var2.h0 = tL_error7.text;
                    wk6Var2.g0 = false;
                    tl6Var3.K1(false, true);
                    if (b9 == 3) {
                        int i16 = wk6Var2.j0;
                        if (i16 != 4) {
                            b3 = 2;
                            if (i16 != 2) {
                                if (i16 != 17) {
                                }
                            }
                        }
                        wk6Var2.r();
                        if (b9 == 15) {
                            es7.e().a(wk6Var2, es7.j4);
                        } else if (b9 == 2) {
                            pl.A3(true);
                            es7.e().a(wk6Var2, es7.j4);
                        } else if (b9 == 3) {
                            pl.z3(true);
                            es7.e().a(wk6Var2, es7.k4);
                        }
                        wk6Var2.f0 = true;
                        if (b9 != 3) {
                            if (tL_error7.text.contains("PHONE_NUMBER_INVALID")) {
                                tl6Var3.z1(qf6.M0(2131745782, null), qf6.M0(2131748925, "InvalidPhoneNumber"));
                            } else if (tL_error7.text.contains("PHONE_CODE_EMPTY") || tL_error7.text.contains("PHONE_CODE_INVALID")) {
                                wk6Var2.w();
                                break;
                            } else if (tL_error7.text.contains("PHONE_CODE_EXPIRED")) {
                                wk6Var2.c(true);
                                tl6Var3.J1(0, true, null, true);
                                tl6Var3.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, "CodeExpired"));
                            } else if (tL_error7.text.startsWith("FLOOD_WAIT")) {
                                tl6Var3.z1(qf6.M0(2131745782, null), qf6.M0(2131750639, "FloodWait"));
                            } else {
                                tl6Var3.z1(qf6.M0(2131745782, null), qf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error7.text);
                            }
                            int i17 = 0;
                            while (true) {
                                rl2 rl2Var = wk6Var2.f;
                                fm2[] fm2VarArr = rl2Var.f;
                                if (i17 >= fm2VarArr.length) {
                                    rl2Var.e = false;
                                    fm2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    fm2VarArr[i17].setText("");
                                    i17++;
                                }
                            }
                        }
                    } else {
                        b3 = 2;
                    }
                    if (b9 == b3) {
                        int i18 = wk6Var2.j0;
                        b4 = 4;
                        if (i18 != 4) {
                        }
                        wk6Var2.r();
                        if (b9 == 15) {
                        }
                        wk6Var2.f0 = true;
                        if (b9 != 3) {
                        }
                    } else {
                        b4 = 4;
                    }
                    if (b9 == b4) {
                        int i19 = wk6Var2.j0;
                        if (i19 != b3) {
                            if (i19 != 17) {
                            }
                        }
                        wk6Var2.r();
                    }
                    if (b9 == 15) {
                    }
                    wk6Var2.f0 = true;
                    if (b9 != 3) {
                    }
                }
                break;
            case 27:
                wk6 wk6Var3 = (wk6) this.d;
                Bundle bundle2 = (Bundle) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                wk6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject10;
                wk6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    wk6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    wk6Var3.j0 = 16;
                }
                wk6Var3.v0.q1(bundle2, tL_auth_sentCode, true);
                break;
            case 28:
                bl6 bl6Var = (bl6) this.d;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                b61 b61Var = bl6Var.b;
                tl6 tl6Var4 = bl6Var.w;
                bl6Var.s = -1;
                if (!(tLObject11 instanceof TLRPC.auth_SentCode)) {
                    if (tL_error8 != null) {
                        String str14 = tL_error8.text;
                        if (str14 != null && str14.startsWith("FLOOD_WAIT_")) {
                            pl.f3(new xk6(bl6Var, b7), Integer.parseInt(tL_error8.text.substring(11)) * 1000);
                            break;
                        } else {
                            String str15 = tL_error8.text;
                            if (str15 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str15)) {
                                tl6Var4.J1(0, true, null, true);
                                tl6Var4.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, null));
                                break;
                            } else {
                                bl6Var.e = tL_error8.text;
                                bl6Var.f = false;
                                b61Var.setLoading(false);
                                new c41(tl6Var4.a0, null).H(R.raw.error, qf6.a0(null, null, 2131743516, tL_error8.text));
                                break;
                            }
                        }
                    }
                } else {
                    bl6Var.f = false;
                    b61Var.setLoading(false);
                    so5 parentLayout = tl6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) dq1.n(1, fragmentStack);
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
                    tl6Var4.q1(bl6Var.d, (TLRPC.auth_SentCode) tLObject11, true);
                    break;
                }
                break;
            default:
                bl6 bl6Var2 = (bl6) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.c;
                tl6 tl6Var5 = bl6Var2.w;
                tl6Var5.e = true;
                tl6 tl6Var6 = (tl6) LaunchActivity.M();
                if (tl6Var6 == null) {
                    i8 = ((e) tl6Var5).currentAccount;
                    tl6Var6 = new tl6(i8);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(tl6Var6);
                    }
                }
                tl6Var6.F1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
        }
    }

    public /* synthetic */ qw5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = obj3;
    }

    public /* synthetic */ qw5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
