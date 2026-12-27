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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a56(Object obj, Object obj2, Object obj3, byte b) {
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
                q56 q56Var = (q56) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                q56Var.e2 = true;
                break;
            case 1:
                k56 k56Var = (k56) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                l56 l56Var = k56Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof lkc;
                    q56 q56Var2 = l56Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = q56Var2.m1;
                        if (chatFull != null) {
                            int i2 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i2;
                            if (i2 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            ms7.b0(q56Var2.a).B1(q56Var2.m1.invitesCount, q56Var2.Z1);
                        }
                        ji1 ji1Var = q56Var2.c2;
                        if (ji1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = q56Var2.k1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            ti1 ti1Var = ji1Var.a;
                            ArrayList arrayList = ti1Var.t0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = aee.h(ti1Var.getAccountInstance().a).n;
                            i = ((e) ti1Var).currentAccount;
                            if (new hh7(i, tL_channelAdminLogEvent, ti1Var.s0, ti1Var.r0, ti1Var.f, ti1Var.X, true).U != wd2.y) {
                                ti1Var.W0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    ti1Var.H0.N = true;
                                    qi1 qi1Var = ti1Var.I;
                                    qi1Var.p(qi1Var.h, size2);
                                    ti1Var.g1();
                                }
                                ti1Var.D0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        lkc lkcVar = (lkc) tLObject;
                        TLRPC.ChatFull chatFull2 = q56Var2.m1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = lkcVar.new_invite;
                        }
                        if (q56Var2.c2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 2:
                a66 a66Var = (a66) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    a66Var.s2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull P0 = wp7.w1(a66Var.a).P0(a66Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = a66Var.s2;
                    }
                    if (a66Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", a66Var.s2.link));
                        w51.j(a66Var.j2).j();
                        a66Var.dismiss();
                    }
                }
                a66Var.r2 = false;
                break;
            case 3:
                w56 w56Var = (w56) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                w56Var.h = null;
                w56Var.c = arrayList2;
                w56Var.d = arrayList3;
                pca pcaVar = w56Var.e;
                pcaVar.f(arrayList2, null);
                a66 a66Var2 = w56Var.n;
                a66Var2.F0(w56Var.f - 1);
                w56Var.f();
                if (!pcaVar.e() && w56Var.b() <= 2) {
                    a66Var2.s1.e(false, true);
                    break;
                }
                break;
            case 4:
                w66 w66Var = (w66) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (w66Var.E != null && overScroller.computeScrollOffset()) {
                    w66Var.e0 = Math.max(0.0f, Math.min(w66Var.d0, overScroller.getCurrY()));
                    w66Var.E.invalidate();
                    w66Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                eqd eqdVar = (eqd) this.d;
                String str = LaunchActivity.I1;
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.j0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject3;
                    launchActivity.V0 = eqdVar;
                    launchActivity.T0 = gk4.t(null, tL_wallPaper.document);
                    launchActivity.U0 = tL_wallPaper;
                    gk4.I(eqdVar.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                fc6 fc6Var = (fc6) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str2 = LaunchActivity.I1;
                try {
                    fc6Var.run();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                if (tLObject4 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject4;
                    dl.u0(launchActivity2, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                ee6 ee6Var = (ee6) this.d;
                String str3 = LaunchActivity.I1;
                wp7.w1(launchActivity3.S).p4(user2, true, false);
                ee6Var.a(user2);
                break;
            case 8:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                qx1 qx1Var = (qx1) this.d;
                TLRPC.User user3 = (TLRPC.User) this.c;
                String str4 = LaunchActivity.I1;
                if (tL_error3 == null) {
                    if (user3 != null && !nee.D(user3)) {
                        w50.w(oo6.a0(null, null, 2131747753, nee.k(user3, true)), w51.b0(qx1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    w51.b0(qx1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                fc6 fc6Var2 = (fc6) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str5 = LaunchActivity.I1;
                try {
                    fc6Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        dl.u0(launchActivity4, oo6.M0(2131743269, null), true);
                    } else {
                        launchActivity4.G0(dl.K(launchActivity4, null, oo6.M0(2131751028, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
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
                    q28.f(launchActivity5.S).k(q28.E5, new Object[0]);
                    launchActivity5.q0(jArr, false);
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                eqd eqdVar2 = (eqd) this.c;
                File file = (File) this.d;
                String str7 = LaunchActivity.I1;
                eqdVar2.b(file, eqdVar2.c);
                an.h3(new tc6(launchActivity6, b3));
                break;
            case 12:
                tl tlVar = (tl) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) tlVar.b;
                String str10 = LaunchActivity.I1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (fqd.Q0(string) != null && !fqd.Q0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (fqd.Q0(string2) != null && fqd.Q0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || fqd.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        eqd Q0 = fqd.Q0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(Q0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                q28.e().k(q28.C4, Q0, Boolean.FALSE, new int[]{launchActivity7.B0.getMeasuredWidth() / 2, launchActivity7.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                fqd.K1(Q0, false, -1, null);
                                break;
                            }
                        } else {
                            q28.e().k(q28.C4, Q0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = hrd.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(v7h.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.z0(true);
                        if (an.S1() && (actionBarLayout = launchActivity7.u0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        lk4.g(e3, true);
                        return;
                    }
                }
                break;
            case 13:
                q28 q28Var = (q28) this.b;
                m28[] m28VarArr = (m28[]) this.c;
                fc6 fc6Var3 = (fc6) this.d;
                q28Var.n(m28VarArr[0], q28.k4);
                fc6Var3.run();
                break;
            case 14:
                cj6 cj6Var = (cj6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                cj6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.j0(password, false)) {
                        dl.u0(cj6Var.a, oo6.M0(2131743269, null), true);
                    }
                    vi6 vi6Var = new vi6(cj6Var, str13, (byte) 1);
                    if (!password.has_password) {
                        mae maeVar = new mae(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        maeVar.j0 = vi6Var;
                        cj6Var.v(maeVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = password;
                        twoStepVerificationActivity.I = false;
                        cj6Var.v(twoStepVerificationActivity, false);
                        vi6Var.run();
                        break;
                    }
                }
                break;
            case 15:
                cj6 cj6Var2 = (cj6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (cj6.m == runnableArr2[0]) {
                    cj6.m = null;
                    cj6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 16:
                cj6 cj6Var3 = (cj6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                a56 a56Var = (a56) this.d;
                if (cj6.m == runnableArr3[0]) {
                    cj6.m = null;
                    an.r(a56Var);
                    cj6Var3.c();
                    cj6Var3.n();
                    break;
                }
                break;
            case 17:
                zi6 zi6Var = (zi6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.User user4 = (TLRPC.User) this.c;
                if (tLObject6 instanceof epc) {
                    epc epcVar = (epc) tLObject6;
                    zi6Var.getMessagesController().q4(epcVar.users, false);
                    zi6Var.getMessagesController().j4(epcVar.chats, false);
                    userFull = epcVar.full_user;
                }
                TLRPC.UserFull userFull2 = userFull;
                wpe.m(user4, false, userFull2 != null && userFull2.video_calls_available, zi6Var.getParentActivity(), userFull2, zi6Var.getAccountInstance());
                break;
            case 18:
                nj6 nj6Var = (nj6) this.b;
                oj6 oj6Var = (oj6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                mj6 mj6Var = nj6Var.h;
                if (mj6Var != null && nj6Var.e == oj6Var) {
                    mj6Var.a(clickableSpan);
                    nj6Var.e = null;
                    nj6Var.b.e(true);
                    break;
                }
                break;
            case 19:
                wm6 wm6Var = (wm6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i4 = wm6Var.e;
                if (!wm6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        wp7.w1(i4).q4(groupcall.users, false);
                        wp7.w1(i4).j4(groupcall.chats, false);
                        wm6Var.s = groupcall.call;
                        q28.f(i4).k(q28.H2, Long.valueOf(wm6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        an.h3(new um6(wm6Var, b2));
                    }
                    if (wm6Var.L) {
                        Runnable runnable2 = wm6Var.N;
                        if (runnable2 != null) {
                            an.r(runnable2);
                        }
                        um6 um6Var = new um6(wm6Var, b);
                        wm6Var.N = um6Var;
                        an.i3(um6Var, wm6Var.o() ? 5000 : 20000);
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
                vp6 vp6Var = (vp6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(vp6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    lk4.g(e4, true);
                }
                an.i3(new a56((Object) vp6Var, (Object) viewGroup, (Object) gLSurfaceView, (byte) 22), 100L);
                break;
            case 22:
                vp6 vp6Var2 = (vp6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    lk4.g(e5, true);
                }
                vp6Var2.M = true;
                vp6Var2.finishFragment();
                break;
            case 23:
                vp6 vp6Var3 = (vp6) this.b;
                df[] dfVarArr = (df[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                dfVarArr[0] = null;
                vp6Var3.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                vp6Var3.finishFragment();
                break;
            case 24:
                jq6 jq6Var = (jq6) this.b;
                iq6 iq6Var = (iq6) this.c;
                iq6 iq6Var2 = (iq6) this.d;
                ArrayList arrayList4 = jq6Var.M;
                if (iq6Var != null) {
                    arrayList4.remove(iq6Var);
                }
                arrayList4.add(iq6Var2);
                jq6Var.N.k(iq6Var2.a, iq6Var2);
                jq6.q();
                q28.e().k(q28.M4, new Object[0]);
                break;
            case 25:
                ((vu6) this.b).W1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 26:
                ((vu6) this.b).F1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                break;
            case 27:
                f10 f10Var = (f10) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(f10Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 28:
                hs6 hs6Var = (hs6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                vu6 vu6Var = hs6Var.d0;
                if (!(tLObject8 instanceof ufc) || vu6Var.J != 3) {
                    if (!(tLObject8 instanceof vfc)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            vu6Var.S1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        vu6Var.F1(bundle2, ((vfc) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    vu6Var.finishFragment();
                    vu6Var.j0.run();
                    break;
                }
                break;
            default:
                ht6 ht6Var = (ht6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                ht6Var.S = fileLocation;
                ht6Var.T = photoSize2.location;
                ht6Var.e.m(mz5.e(fileLocation), "50_50", ht6Var.f, null);
                break;
        }
    }

    public /* synthetic */ a56(Object obj, Object obj2, TLRPC.User user, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = user;
    }
}
