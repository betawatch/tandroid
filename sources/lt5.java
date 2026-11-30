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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lt5(Object obj, Object obj2, Object obj3, byte b) {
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
                bu5 bu5Var = (bu5) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                bu5Var.f2 = true;
                break;
            case 1:
                vt5 vt5Var = (vt5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                wt5 wt5Var = vt5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    bu5 bu5Var2 = wt5Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = bu5Var2.n1;
                        if (chatFull != null) {
                            int i8 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i8;
                            if (i8 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            rg7.a0(bu5Var2.a).x1(bu5Var2.n1.invitesCount, bu5Var2.a2);
                        }
                        nf1 nf1Var = bu5Var2.d2;
                        if (nf1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = bu5Var2.l1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            yf1 yf1Var = nf1Var.a;
                            ArrayList arrayList = yf1Var.q0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = pdc.h(yf1Var.getAccountInstance().a).n;
                            i = ((e) yf1Var).currentAccount;
                            if (new y57(i, tL_channelAdminLogEvent, yf1Var.p0, yf1Var.o0, yf1Var.f, yf1Var.U, true).U >= 0) {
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
                        TLRPC.ChatFull chatFull2 = bu5Var2.n1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (bu5Var2.d2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 2:
                lu5 lu5Var = (lu5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    lu5Var.t2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull N0 = ce7.s1(lu5Var.a).N0(lu5Var.p2);
                    if (N0 != null) {
                        N0.exported_invite = lu5Var.t2;
                    }
                    if (lu5Var.t2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lu5Var.t2.link));
                        e31.j(lu5Var.k2).j();
                        lu5Var.dismiss();
                    }
                }
                lu5Var.s2 = false;
                break;
            case 3:
                hu5 hu5Var = (hu5) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                hu5Var.h = null;
                hu5Var.c = arrayList2;
                hu5Var.d = arrayList3;
                cy9 cy9Var = hu5Var.e;
                cy9Var.f(arrayList2, null);
                lu5 lu5Var2 = hu5Var.n;
                lu5Var2.K0(hu5Var.f - 1);
                hu5Var.f();
                if (!cy9Var.e() && hu5Var.b() <= 2) {
                    lu5Var2.t1.e(false, true);
                    break;
                }
                break;
            case 4:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                cv1 cv1Var = (cv1) this.d;
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str = LaunchActivity.C1;
                if (tL_error3 == null) {
                    if (user2 != null && !cec.D(user2)) {
                        b00.v(sc6.a0(null, null, 2131747907, cec.k(user2, true)), e31.b0(cv1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    e31.b0(cv1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                sh5 sh5Var = (sh5) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str2 = LaunchActivity.C1;
                try {
                    sh5Var.run();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    ij.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                oqb oqbVar = (oqb) this.d;
                String str3 = LaunchActivity.C1;
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.S0 = oqbVar;
                    launchActivity2.Q0 = tc4.s(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    tc4.H(oqbVar.F).Y(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                sh5 sh5Var2 = (sh5) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str4 = LaunchActivity.C1;
                try {
                    sh5Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        ij.u0(launchActivity3, sc6.M0(2131743467, null), true);
                    } else {
                        launchActivity3.F0(ij.K(launchActivity3, null, sc6.M0(2131751062, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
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
                    ep7.f(launchActivity4.P).k(ep7.y5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                oqb oqbVar2 = (oqb) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.C1;
                oqbVar2.b(file, oqbVar2.c);
                gl.d3(new u06(launchActivity5, b5));
                break;
            case 10:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                TLRPC.User user3 = (TLRPC.User) this.c;
                l26 l26Var = (l26) this.d;
                String str7 = LaunchActivity.C1;
                ce7.s1(launchActivity6.P).i4(user3, true, false);
                l26Var.a(user3);
                break;
            case 11:
                zj zjVar = (zj) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) zjVar.b;
                String str10 = LaunchActivity.C1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (pqb.O0(string) != null && !pqb.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (pqb.O0(string2) != null && pqb.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || pqb.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        oqb O0 = pqb.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(O0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                ep7.e().k(ep7.w4, O0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                pqb.I1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            ep7.e().k(ep7.w4, O0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = nrb.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(b3f.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (gl.P1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        yc4.g(e3, true);
                        return;
                    }
                }
                break;
            case 12:
                h76 h76Var = (h76) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                h76Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.Z(password, false)) {
                        ij.u0(h76Var.a, sc6.M0(2131743467, null), true);
                    }
                    z66 z66Var = new z66(h76Var, str13, (byte) 2);
                    if (!password.has_password) {
                        gac gacVar = new gac(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        gacVar.k0 = z66Var;
                        h76Var.u(gacVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.J = password;
                        twoStepVerificationActivity.K = false;
                        h76Var.u(twoStepVerificationActivity, false);
                        z66Var.run();
                        break;
                    }
                }
                break;
            case 13:
                e76 e76Var = (e76) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.User user4 = (TLRPC.User) this.c;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    e76Var.getMessagesController().j4(tL_users_userFull.users, false);
                    e76Var.getMessagesController().c4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                } else {
                    userFull = null;
                }
                pnc.m(user4, false, userFull != null && userFull.video_calls_available, e76Var.getParentActivity(), userFull, e76Var.getAccountInstance());
                break;
            case 14:
                s76 s76Var = (s76) this.b;
                t76 t76Var = (t76) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                r76 r76Var = s76Var.h;
                if (r76Var != null && s76Var.e == t76Var) {
                    r76Var.a(clickableSpan);
                    s76Var.e = null;
                    s76Var.b.e(true);
                    break;
                }
                break;
            case 15:
                ab6 ab6Var = (ab6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i10 = ab6Var.e;
                if (!ab6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        ce7.s1(i10).j4(groupcall.users, false);
                        ce7.s1(i10).c4(groupcall.chats, false);
                        ab6Var.s = groupcall.call;
                        ep7.f(i10).k(ep7.G2, Long.valueOf(ab6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        gl.d3(new ya6(ab6Var, (byte) 4));
                    }
                    if (ab6Var.I) {
                        Runnable runnable = ab6Var.K;
                        if (runnable != null) {
                            gl.r(runnable);
                        }
                        ya6 ya6Var = new ya6(ab6Var, (byte) 5);
                        ab6Var.K = ya6Var;
                        gl.e3(ya6Var, ab6Var.o() ? 5000 : 20000);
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
                yd6 yd6Var = (yd6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(yd6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    yc4.g(e4, true);
                }
                gl.e3(new lt5((Object) yd6Var, (Object) viewGroup, (Object) gLSurfaceView, (byte) 18), 100L);
                break;
            case 18:
                yd6 yd6Var2 = (yd6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    yc4.g(e5, true);
                }
                yd6Var2.J = true;
                yd6Var2.finishFragment();
                break;
            case 19:
                yd6 yd6Var3 = (yd6) this.b;
                hd[] hdVarArr = (hd[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                hdVarArr[0] = null;
                yd6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                yd6Var3.finishFragment();
                break;
            case 20:
                me6 me6Var = (me6) this.b;
                le6 le6Var = (le6) this.c;
                le6 le6Var2 = (le6) this.d;
                ArrayList arrayList4 = me6Var.J;
                if (le6Var != null) {
                    arrayList4.remove(le6Var);
                }
                arrayList4.add(le6Var2);
                me6Var.K.k(le6Var2.a, le6Var2);
                me6.q();
                ep7.e().k(ep7.G4, new Object[0]);
                break;
            case 21:
                ((vi6) this.b).E1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 22:
                ((vi6) this.b).p1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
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
                ig6 ig6Var = (ig6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                vi6 vi6Var = ig6Var.a0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || vi6Var.G != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            vi6Var.B1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        vi6Var.p1(bundle2, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    vi6Var.finishFragment();
                    vi6Var.e0.run();
                    break;
                }
                break;
            case 25:
                hh6 hh6Var = (hh6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                hh6Var.O = fileLocation;
                hh6Var.P = photoSize2.location;
                hh6Var.e.n(io5.e(fileLocation), "50_50", hh6Var.f, null);
                break;
            case 26:
                yh6 yh6Var = (yh6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b7 = yh6Var.i0;
                vi6 vi6Var2 = yh6Var.v0;
                yh6Var.y(false);
                yh6Var.g0 = false;
                if (tL_error6 == null) {
                    Activity parentActivity = vi6Var2.getParentActivity();
                    if (parentActivity != null) {
                        yh6Var.o(new c76(yh6Var, parentActivity, (byte) 18));
                        break;
                    }
                } else {
                    yh6Var.h0 = tL_error6.text;
                    if (b7 == 3) {
                        int i12 = yh6Var.j0;
                        if (i12 != 4) {
                            b = 2;
                            if (i12 != 2) {
                                if (i12 != 17) {
                                }
                            }
                        }
                        yh6Var.r();
                        if (b7 == 15) {
                            ep7.e().a(yh6Var, ep7.j4);
                        } else if (b7 == 2) {
                            gl.z3(true);
                            ep7.e().a(yh6Var, ep7.j4);
                        } else if (b7 == 3) {
                            gl.y3(true);
                            ep7.e().a(yh6Var, ep7.k4);
                        }
                        yh6Var.f0 = true;
                        if (b7 != 3) {
                            i2 = ((e) vi6Var2).currentAccount;
                            ij.c0(i2, tL_error6, vi6Var2, confirmphone, new Object[0]);
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                                yh6Var.c(true);
                                vi6Var2.I1(0, true, null, true);
                                break;
                            }
                        } else {
                            yh6Var.w();
                            break;
                        }
                    } else {
                        b = 2;
                    }
                    if (b7 == b) {
                        int i13 = yh6Var.j0;
                        b2 = 4;
                        if (i13 != 4) {
                        }
                        yh6Var.r();
                        if (b7 == 15) {
                        }
                        yh6Var.f0 = true;
                        if (b7 != 3) {
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        yh6Var.w();
                    } else {
                        b2 = 4;
                    }
                    if (b7 == b2) {
                        int i14 = yh6Var.j0;
                        if (i14 != b) {
                            if (i14 != 17) {
                            }
                        }
                        yh6Var.r();
                    }
                    if (b7 == 15) {
                    }
                    yh6Var.f0 = true;
                    if (b7 != 3) {
                    }
                    if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    yh6Var.w();
                }
                break;
            case 27:
                yh6 yh6Var2 = (yh6) this.b;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                byte b8 = yh6Var2.i0;
                vi6 vi6Var3 = yh6Var2.v0;
                yh6Var2.y(false);
                yh6Var2.g0 = false;
                if (tL_error7 == null) {
                    TLRPC.User user5 = (TLRPC.User) tLObject9;
                    yh6Var2.t();
                    yh6Var2.s();
                    i3 = ((e) vi6Var3).currentAccount;
                    pdc.h(i3).v(user5);
                    i4 = ((e) vi6Var3).currentAccount;
                    pdc.h(i4).u(true);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(user5);
                    i5 = ((e) vi6Var3).currentAccount;
                    rg7.a0(i5).n1(arrayList5, null, true, true);
                    i6 = ((e) vi6Var3).currentAccount;
                    ce7.s1(i6).i4(user5, false, false);
                    i7 = ((e) vi6Var3).currentAccount;
                    ep7.f(i7).k(47, new Object[0]);
                    vi6Var3.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b8 == 3) {
                        gl.U();
                    }
                    yh6Var2.o(new lh6(yh6Var2, (byte) 5));
                    break;
                } else {
                    yh6Var2.h0 = tL_error7.text;
                    yh6Var2.g0 = false;
                    vi6Var3.J1(false, true);
                    if (b8 == 3) {
                        int i15 = yh6Var2.j0;
                        if (i15 != 4) {
                            b3 = 2;
                            if (i15 != 2) {
                                if (i15 != 17) {
                                }
                            }
                        }
                        yh6Var2.r();
                        if (b8 == 15) {
                            ep7.e().a(yh6Var2, ep7.j4);
                        } else if (b8 == 2) {
                            gl.z3(true);
                            ep7.e().a(yh6Var2, ep7.j4);
                        } else if (b8 == 3) {
                            gl.y3(true);
                            ep7.e().a(yh6Var2, ep7.k4);
                        }
                        yh6Var2.f0 = true;
                        if (b8 != 3) {
                            if (tL_error7.text.contains("PHONE_NUMBER_INVALID")) {
                                vi6Var3.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, "InvalidPhoneNumber"));
                            } else if (tL_error7.text.contains("PHONE_CODE_EMPTY") || tL_error7.text.contains("PHONE_CODE_INVALID")) {
                                yh6Var2.w();
                                break;
                            } else if (tL_error7.text.contains("PHONE_CODE_EXPIRED")) {
                                yh6Var2.c(true);
                                vi6Var3.I1(0, true, null, true);
                                vi6Var3.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                            } else if (tL_error7.text.startsWith("FLOOD_WAIT")) {
                                vi6Var3.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, "FloodWait"));
                            } else {
                                vi6Var3.y1(sc6.M0(2131745790, null), sc6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error7.text);
                            }
                            int i16 = 0;
                            while (true) {
                                jk2 jk2Var = yh6Var2.f;
                                xk2[] xk2VarArr = jk2Var.f;
                                if (i16 >= xk2VarArr.length) {
                                    jk2Var.e = false;
                                    xk2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    xk2VarArr[i16].setText("");
                                    i16++;
                                }
                            }
                        }
                    } else {
                        b3 = 2;
                    }
                    if (b8 == b3) {
                        int i17 = yh6Var2.j0;
                        b4 = 4;
                        if (i17 != 4) {
                        }
                        yh6Var2.r();
                        if (b8 == 15) {
                        }
                        yh6Var2.f0 = true;
                        if (b8 != 3) {
                        }
                    } else {
                        b4 = 4;
                    }
                    if (b8 == b4) {
                        int i18 = yh6Var2.j0;
                        if (i18 != b3) {
                            if (i18 != 17) {
                            }
                        }
                        yh6Var2.r();
                    }
                    if (b8 == 15) {
                    }
                    yh6Var2.f0 = true;
                    if (b8 != 3) {
                    }
                }
                break;
            case 28:
                yh6 yh6Var3 = (yh6) this.b;
                Bundle bundle3 = (Bundle) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                yh6Var3.r0 = bundle3;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject10;
                yh6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    yh6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    yh6Var3.j0 = 16;
                }
                yh6Var3.v0.p1(bundle3, tL_auth_sentCode, true);
                break;
            default:
                ei6 ei6Var = (ei6) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                d51 d51Var = ei6Var.b;
                vi6 vi6Var4 = ei6Var.w;
                ei6Var.s = -1;
                if (!(tLObject11 instanceof TLRPC.auth_SentCode)) {
                    if (tL_error8 != null) {
                        String str14 = tL_error8.text;
                        if (str14 != null && str14.startsWith("FLOOD_WAIT_")) {
                            gl.e3(new zh6(ei6Var, b6), Integer.parseInt(tL_error8.text.substring(11)) * 1000);
                            break;
                        } else {
                            String str15 = tL_error8.text;
                            if (str15 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str15)) {
                                vi6Var4.I1(0, true, null, true);
                                vi6Var4.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, null));
                                break;
                            } else {
                                ei6Var.e = tL_error8.text;
                                ei6Var.f = false;
                                d51Var.setLoading(false);
                                new e31(vi6Var4.a0, null).H(R.raw.error, sc6.a0(null, null, 2131743525, tL_error8.text));
                                break;
                            }
                        }
                    }
                } else {
                    ei6Var.f = false;
                    d51Var.setLoading(false);
                    vl5 parentLayout = vi6Var4.getParentLayout();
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
                    vi6Var4.p1(ei6Var.d, (TLRPC.auth_SentCode) tLObject11, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lt5(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
