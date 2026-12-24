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
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sz5(TLRPC.TL_error tL_error, zv1 zv1Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = tL_error;
        this.d = zv1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ActionBarLayout actionBarLayout;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        byte b = 5;
        byte b2 = 4;
        byte b3 = 3;
        TLRPC.UserFull userFull = null;
        switch (this.a) {
            case 0:
                uz5 uz5Var = (uz5) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                vz5 vz5Var = uz5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    a06 a06Var = vz5Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = a06Var.j1;
                        if (chatFull != null) {
                            int i10 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i10;
                            if (i10 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            en7.a0(a06Var.a).A1(a06Var.j1.invitesCount, a06Var.W1);
                        }
                        vg1 vg1Var = a06Var.Z1;
                        if (vg1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = a06Var.h1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            fh1 fh1Var = vg1Var.a;
                            ArrayList arrayList = fh1Var.q0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = znc.h(fh1Var.getAccountInstance().a).n;
                            i = ((e) fh1Var).currentAccount;
                            if (new fc7(i, tL_channelAdminLogEvent, fh1Var.p0, fh1Var.o0, fh1Var.f, fh1Var.U, true).U != ac2.y) {
                                fh1Var.P0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    fh1Var.E0.N = true;
                                    ch1 ch1Var = fh1Var.F;
                                    ch1Var.p(ch1Var.h, size2);
                                    fh1Var.Z0();
                                }
                                fh1Var.A0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull2 = a06Var.j1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (a06Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 1:
                k06 k06Var = (k06) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error2 == null) {
                    k06Var.p2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull N0 = pk7.u1(k06Var.a).N0(k06Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = k06Var.p2;
                    }
                    if (k06Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", k06Var.p2.link));
                        j41.j(k06Var.g2).j();
                        k06Var.dismiss();
                    }
                }
                k06Var.o2 = false;
                break;
            case 2:
                g06 g06Var = (g06) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                g06Var.h = null;
                g06Var.c = arrayList2;
                g06Var.d = arrayList3;
                m6a m6aVar = g06Var.e;
                m6aVar.f(arrayList2, null);
                k06 k06Var2 = g06Var.n;
                k06Var2.F0(g06Var.f - 1);
                g06Var.f();
                if (!m6aVar.e() && g06Var.b() <= 2) {
                    k06Var2.p1.e(false, true);
                    break;
                }
                break;
            case 3:
                g16 g16Var = (g16) this.d;
                OverScroller overScroller = (OverScroller) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (g16Var.E != null && overScroller.computeScrollOffset()) {
                    g16Var.e0 = Math.max(0.0f, Math.min(g16Var.d0, overScroller.getCurrY()));
                    g16Var.E.invalidate();
                    g16Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 4:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                n86 n86Var = (n86) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str = LaunchActivity.G1;
                try {
                    n86Var.run();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    dk.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity2 = (LaunchActivity) this.d;
                TLObject tLObject4 = (TLObject) this.c;
                o0c o0cVar = (o0c) this.b;
                String str2 = LaunchActivity.G1;
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.j0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.S0 = o0cVar;
                    launchActivity2.Q0 = uf4.t(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    uf4.I(o0cVar.F).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.d;
                n86 n86Var2 = (n86) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                String str3 = LaunchActivity.G1;
                try {
                    n86Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error3.text)) {
                        dk.u0(launchActivity3, wi6.M0(2131743297, null), true);
                    } else {
                        launchActivity3.G0(dk.K(launchActivity3, null, wi6.M0(2131751061, null) + "\n" + tL_error3.text));
                    }
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 7:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                zv1 zv1Var = (zv1) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                String str4 = LaunchActivity.G1;
                if (tL_error4 == null) {
                    if (user != null && !moc.D(user)) {
                        o40.w(wi6.a0(null, null, 2131747781, moc.k(user, true)), j41.b0(zv1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    j41.b0(zv1Var).g0(tL_error4, false);
                    break;
                }
                break;
            case 8:
                LaunchActivity launchActivity4 = (LaunchActivity) this.d;
                TLRPC.User user2 = (TLRPC.User) this.b;
                j86 j86Var = (j86) this.c;
                String str5 = LaunchActivity.G1;
                pk7.u1(launchActivity4.P).l4(user2, true, false);
                j86Var.a(user2);
                break;
            case 9:
                LaunchActivity launchActivity5 = (LaunchActivity) this.d;
                int[] iArr = (int[]) this.b;
                long[] jArr = (long[]) this.c;
                String str6 = LaunchActivity.G1;
                int i11 = iArr[0] - 1;
                iArr[0] = i11;
                if (i11 == 0) {
                    xw7.f(launchActivity5.P).k(xw7.D5, new Object[0]);
                    launchActivity5.q0(jArr, false);
                    break;
                }
                break;
            case 10:
                LaunchActivity launchActivity6 = (LaunchActivity) this.d;
                o0c o0cVar2 = (o0c) this.b;
                File file = (File) this.c;
                String str7 = LaunchActivity.G1;
                o0cVar2.b(file, o0cVar2.c);
                bm.g3(new x66(launchActivity6, b3));
                break;
            case 11:
                uk ukVar = (uk) this.d;
                String str8 = (String) this.b;
                String str9 = (String) this.c;
                LaunchActivity launchActivity7 = (LaunchActivity) ukVar.b;
                String str10 = LaunchActivity.G1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (p0c.P0(string) != null && !p0c.P0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (p0c.P0(string2) != null && p0c.P0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || p0c.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        o0c P0 = p0c.P0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(P0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                xw7.e().k(xw7.B4, P0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                p0c.J1(P0, false, -1, null);
                                break;
                            }
                        } else {
                            xw7.e().k(xw7.B4, P0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = r1c.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(xef.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.z0(true);
                        if (bm.S1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.V(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        zf4.g(e3, true);
                        return;
                    }
                }
                break;
            case 12:
                xw7 xw7Var = (xw7) this.d;
                tw7[] tw7VarArr = (tw7[]) this.b;
                n86 n86Var3 = (n86) this.c;
                xw7Var.n(tw7VarArr[0], xw7.j4);
                n86Var3.run();
                break;
            case 13:
                jd6 jd6Var = (jd6) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.b;
                jd6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        dk.u0(jd6Var.a, wi6.M0(2131743297, null), true);
                    }
                    cd6 cd6Var = new cd6(jd6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        lkc lkcVar = new lkc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        lkcVar.g0 = cd6Var;
                        jd6Var.v(lkcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.E = password;
                        twoStepVerificationActivity.F = false;
                        jd6Var.v(twoStepVerificationActivity, false);
                        cd6Var.run();
                        break;
                    }
                }
                break;
            case 14:
                jd6 jd6Var2 = (jd6) this.d;
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                Runnable runnable = (Runnable) this.c;
                if (jd6.m == runnableArr2[0]) {
                    jd6.m = null;
                    jd6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 15:
                jd6 jd6Var3 = (jd6) this.d;
                Runnable[] runnableArr3 = (Runnable[]) this.b;
                sz5 sz5Var = (sz5) this.c;
                if (jd6.m == runnableArr3[0]) {
                    jd6.m = null;
                    bm.r(sz5Var);
                    jd6Var3.c();
                    jd6Var3.n();
                    break;
                }
                break;
            case 16:
                gd6 gd6Var = (gd6) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.b;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    gd6Var.getMessagesController().m4(tL_users_userFull.users, false);
                    gd6Var.getMessagesController().f4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull2 = userFull;
                syc.m(user3, false, userFull2 != null && userFull2.video_calls_available, gd6Var.getParentActivity(), userFull2, gd6Var.getAccountInstance());
                break;
            case 17:
                ud6 ud6Var = (ud6) this.d;
                vd6 vd6Var = (vd6) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.c;
                td6 td6Var = ud6Var.h;
                if (td6Var != null && ud6Var.e == vd6Var) {
                    td6Var.a(clickableSpan);
                    ud6Var.e = null;
                    ud6Var.b.e(true);
                    break;
                }
                break;
            case 18:
                eh6 eh6Var = (eh6) this.d;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                int i12 = eh6Var.e;
                if (!eh6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        pk7.u1(i12).m4(groupcall.users, false);
                        pk7.u1(i12).f4(groupcall.chats, false);
                        eh6Var.s = groupcall.call;
                        xw7.f(i12).k(xw7.H2, Long.valueOf(eh6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        bm.g3(new ch6(eh6Var, b2));
                    }
                    if (eh6Var.I) {
                        Runnable runnable2 = eh6Var.K;
                        if (runnable2 != null) {
                            bm.r(runnable2);
                        }
                        ch6 ch6Var = new ch6(eh6Var, b);
                        eh6Var.K = ch6Var;
                        bm.h3(ch6Var, eh6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 19:
                int[] iArr2 = (int[]) this.d;
                int[] iArr3 = (int[]) this.b;
                Runnable runnable3 = (Runnable) this.c;
                int i13 = iArr2[0] + 1;
                iArr2[0] = i13;
                if (i13 >= iArr3[0] && runnable3 != null) {
                    runnable3.run();
                    break;
                }
                break;
            case 20:
                ck6 ck6Var = (ck6) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                ImageView imageView = new ImageView(ck6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
                bm.h3(new sz5(ck6Var, viewGroup, gLSurfaceView, (byte) 21), 100L);
                break;
            case 21:
                ck6 ck6Var2 = (ck6) this.d;
                try {
                    ((ViewGroup) this.b).removeView((GLSurfaceView) this.c);
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                ck6Var2.J = true;
                ck6Var2.finishFragment();
                break;
            case 22:
                ck6 ck6Var3 = (ck6) this.d;
                de[] deVarArr = (de[]) this.b;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.c;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                ck6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                ck6Var3.finishFragment();
                break;
            case 23:
                qk6 qk6Var = (qk6) this.d;
                pk6 pk6Var = (pk6) this.b;
                pk6 pk6Var2 = (pk6) this.c;
                ArrayList arrayList4 = qk6Var.J;
                if (pk6Var != null) {
                    arrayList4.remove(pk6Var);
                }
                arrayList4.add(pk6Var2);
                qk6Var.K.k(pk6Var2.a, pk6Var2);
                qk6.q();
                xw7.e().k(xw7.L4, new Object[0]);
                break;
            case 24:
                ((cp6) this.d).P1((String) this.b, (TLRPC.auth_SentCode) this.c);
                break;
            case 25:
                ((cp6) this.d).y1((Bundle) this.b, (TLRPC.auth_SentCode) ((TLObject) this.c), true);
                break;
            case 26:
                c00 c00Var = (c00) this.d;
                EditText editText = (EditText) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                editText.removeTextChangedListener(c00Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 27:
                nm6 nm6Var = (nm6) this.d;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.b;
                cp6 cp6Var = nm6Var.a0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || cp6Var.G != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            cp6Var.L1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        cp6Var.y1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    cp6Var.finishFragment();
                    cp6Var.g0.run();
                    break;
                }
                break;
            case 28:
                nn6 nn6Var = (nn6) this.d;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.b;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.c;
                TLRPC.FileLocation fileLocation = photoSize.location;
                nn6Var.P = fileLocation;
                nn6Var.Q = photoSize2.location;
                nn6Var.e.n(gu5.e(fileLocation), "50_50", nn6Var.f, null);
                break;
            default:
                fo6 fo6Var = (fo6) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                byte b4 = fo6Var.i0;
                cp6 cp6Var2 = fo6Var.v0;
                fo6Var.z(false);
                fo6Var.g0 = false;
                if (tL_error6 != null) {
                    fo6Var.h0 = tL_error6.text;
                    fo6Var.g0 = false;
                    cp6Var2.U1(false, true);
                    if ((b4 == 3 && ((i4 = fo6Var.j0) == 4 || i4 == 2 || i4 == 17 || i4 == 16)) || ((b4 == 2 && ((i3 = fo6Var.j0) == 4 || i3 == 3)) || (b4 == 4 && ((i2 = fo6Var.j0) == 2 || i2 == 17 || i2 == 16)))) {
                        fo6Var.r();
                    }
                    if (b4 == 15) {
                        xw7.e().a(fo6Var, xw7.o4);
                    } else if (b4 == 2) {
                        bm.C3(true);
                        xw7.e().a(fo6Var, xw7.o4);
                    } else if (b4 == 3) {
                        bm.B3(true);
                        xw7.e().a(fo6Var, xw7.p4);
                    }
                    fo6Var.f0 = true;
                    if (b4 != 3) {
                        if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, "InvalidPhoneNumber"));
                        } else if (tL_error6.text.contains("PHONE_CODE_EMPTY") || tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            fo6Var.y();
                            break;
                        } else if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                            fo6Var.c(true);
                            cp6Var2.T1(0, true, null, true);
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                        } else if (tL_error6.text.startsWith("FLOOD_WAIT")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, "FloodWait"));
                        } else {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751061, "ErrorOccurred") + "\n" + tL_error6.text);
                        }
                        int i14 = 0;
                        while (true) {
                            lm2 lm2Var = fo6Var.f;
                            ym2[] ym2VarArr = lm2Var.f;
                            if (i14 >= ym2VarArr.length) {
                                lm2Var.e = false;
                                ym2VarArr[0].requestFocus();
                                break;
                            } else {
                                ym2VarArr[i14].setText("");
                                i14++;
                            }
                        }
                    }
                } else {
                    TLRPC.User user4 = (TLRPC.User) tLObject9;
                    fo6Var.t();
                    fo6Var.s();
                    i5 = ((e) cp6Var2).currentAccount;
                    znc.h(i5).v(user4);
                    i6 = ((e) cp6Var2).currentAccount;
                    znc.h(i6).u(true);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(user4);
                    i7 = ((e) cp6Var2).currentAccount;
                    en7.a0(i7).q1(arrayList5, null, true, true);
                    i8 = ((e) cp6Var2).currentAccount;
                    pk7.u1(i8).l4(user4, false, false);
                    i9 = ((e) cp6Var2).currentAccount;
                    xw7.f(i9).k(49, new Object[0]);
                    cp6Var2.getMessagesController().y4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b4 == 3) {
                        bm.U();
                    }
                    fo6Var.o(new rn6(fo6Var, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sz5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = obj3;
    }

    public /* synthetic */ sz5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
