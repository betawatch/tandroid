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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ry5(TLRPC.TL_error tL_error, kw1 kw1Var, TLRPC.User user) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.b = kw1Var;
        this.d = user;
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
        ActionBarLayout actionBarLayout;
        TLRPC.UserFull userFull;
        byte b;
        int i;
        byte b2;
        byte b3;
        byte b4;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b5 = 11;
        byte b6 = 17;
        byte b7 = 0;
        switch (this.a) {
            case 0:
                az5 az5Var = (az5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    az5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = xi7.s1(az5Var.a).N0(az5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = az5Var.p2;
                    }
                    if (az5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", az5Var.p2.link));
                        m41.j(az5Var.g2).j();
                        az5Var.dismiss();
                    }
                }
                az5Var.o2 = false;
                break;
            case 1:
                wy5 wy5Var = (wy5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                wy5Var.h = null;
                wy5Var.c = arrayList;
                wy5Var.d = arrayList2;
                p3a p3aVar = wy5Var.e;
                p3aVar.f(arrayList, null);
                az5 az5Var2 = wy5Var.n;
                az5Var2.E0(wy5Var.f - 1);
                wy5Var.f();
                if (!p3aVar.e() && wy5Var.b() <= 2) {
                    az5Var2.p1.e(false, true);
                    break;
                }
                break;
            case 2:
                wz5 wz5Var = (wz5) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (wz5Var.E != null && overScroller.computeScrollOffset()) {
                    wz5Var.e0 = Math.max(0.0f, Math.min(wz5Var.d0, overScroller.getCurrY()));
                    wz5Var.E.invalidate();
                    wz5Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                kw1 kw1Var = (kw1) this.b;
                TLRPC.User user = (TLRPC.User) this.d;
                String str = LaunchActivity.C1;
                if (tL_error2 == null) {
                    if (user != null && !bkc.D(user)) {
                        k10.v(kh6.a0(null, null, 2131747854, bkc.k(user, true)), m41.b0(kw1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    m41.b0(kw1Var).g0(tL_error2, false);
                    break;
                }
                break;
            case 4:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                g76 g76Var = (g76) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = LaunchActivity.C1;
                try {
                    g76Var.run();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                if (tLObject2 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject2;
                    dk.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                mwb mwbVar = (mwb) this.c;
                String str3 = LaunchActivity.C1;
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject3;
                    launchActivity2.S0 = mwbVar;
                    launchActivity2.Q0 = hf4.s(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    hf4.H(mwbVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                g76 g76Var2 = (g76) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                String str4 = LaunchActivity.C1;
                try {
                    g76Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error3.text)) {
                        dk.u0(launchActivity3, kh6.M0(2131743408, null), true);
                    } else {
                        launchActivity3.F0(dk.K(launchActivity3, null, kh6.M0(2131751063, null) + "\n" + tL_error3.text));
                    }
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 7:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.C1;
                int i8 = iArr[0] - 1;
                iArr[0] = i8;
                if (i8 == 0) {
                    dv7.f(launchActivity4.P).k(dv7.A5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 8:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                mwb mwbVar2 = (mwb) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.C1;
                mwbVar2.b(file, mwbVar2.c);
                bm.f3(new k56(launchActivity5, b5));
                break;
            case 9:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                c76 c76Var = (c76) this.d;
                String str7 = LaunchActivity.C1;
                xi7.s1(launchActivity6.P).j4(user2, true, false);
                c76Var.a(user2);
                break;
            case 10:
                uk ukVar = (uk) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) ukVar.b;
                String str10 = LaunchActivity.C1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (nwb.P0(string) != null && !nwb.P0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (nwb.P0(string2) != null && nwb.P0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z = "night".equals(str8) || !("day".equals(str8) || nwb.I.o());
                        if (z) {
                            str11 = str12;
                        }
                        mwb P0 = nwb.P0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z ? "night" : "day");
                        sb.append(" (");
                        sb.append(P0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                dv7.e().k(dv7.y4, P0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z), null);
                                break;
                            } else {
                                nwb.K1(P0, false, -1, null);
                                break;
                            }
                        } else {
                            dv7.e().k(dv7.y4, P0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = lxb.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(s9f.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (bm.R1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        mf4.g(e3, true);
                        return;
                    }
                }
                break;
            case 11:
                xb6 xb6Var = (xb6) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str13 = (String) this.c;
                xb6Var.c();
                if (tLObject4 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject4;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        dk.u0(xb6Var.a, kh6.M0(2131743408, null), true);
                    }
                    qb6 qb6Var = new qb6(xb6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        fgc fgcVar = new fgc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        fgcVar.k0 = qb6Var;
                        xb6Var.u(fgcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.J = password;
                        twoStepVerificationActivity.K = false;
                        xb6Var.u(twoStepVerificationActivity, false);
                        qb6Var.run();
                        break;
                    }
                }
                break;
            case 12:
                ub6 ub6Var = (ub6) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.User user3 = (TLRPC.User) this.c;
                if (tLObject5 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject5;
                    ub6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    ub6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                } else {
                    userFull = null;
                }
                ptc.m(user3, false, userFull != null && userFull.video_calls_available, ub6Var.getParentActivity(), userFull, ub6Var.getAccountInstance());
                break;
            case 13:
                ic6 ic6Var = (ic6) this.b;
                jc6 jc6Var = (jc6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                hc6 hc6Var = ic6Var.h;
                if (hc6Var != null && ic6Var.e == jc6Var) {
                    hc6Var.a(clickableSpan);
                    ic6Var.e = null;
                    ic6Var.b.e(true);
                    break;
                }
                break;
            case 14:
                sf6 sf6Var = (sf6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                int i9 = sf6Var.e;
                if (!sf6Var.w) {
                    if (tLObject6 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject6;
                        xi7.s1(i9).k4(groupcall.users, false);
                        xi7.s1(i9).d4(groupcall.chats, false);
                        sf6Var.s = groupcall.call;
                        dv7.f(i9).k(dv7.H2, Long.valueOf(sf6Var.s.id));
                    } else if (tL_error4 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error4.text)) {
                        bm.f3(new qf6(sf6Var, (byte) 4));
                    }
                    if (sf6Var.I) {
                        Runnable runnable = sf6Var.K;
                        if (runnable != null) {
                            bm.r(runnable);
                        }
                        qf6 qf6Var = new qf6(sf6Var, (byte) 5);
                        sf6Var.K = qf6Var;
                        bm.g3(qf6Var, sf6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 15:
                int[] iArr2 = (int[]) this.b;
                int[] iArr3 = (int[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                int i10 = iArr2[0] + 1;
                iArr2[0] = i10;
                if (i10 >= iArr3[0] && runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 16:
                qi6 qi6Var = (qi6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(qi6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    mf4.g(e4, true);
                }
                bm.g3(new ry5(qi6Var, viewGroup, gLSurfaceView, b6), 100L);
                break;
            case 17:
                qi6 qi6Var2 = (qi6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    mf4.g(e5, true);
                }
                qi6Var2.J = true;
                qi6Var2.finishFragment();
                break;
            case 18:
                qi6 qi6Var3 = (qi6) this.b;
                de[] deVarArr = (de[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                qi6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                qi6Var3.finishFragment();
                break;
            case 19:
                ej6 ej6Var = (ej6) this.b;
                dj6 dj6Var = (dj6) this.c;
                dj6 dj6Var2 = (dj6) this.d;
                ArrayList arrayList3 = ej6Var.J;
                if (dj6Var != null) {
                    arrayList3.remove(dj6Var);
                }
                arrayList3.add(dj6Var2);
                ej6Var.K.k(dj6Var2.a, dj6Var2);
                ej6.q();
                dv7.e().k(dv7.I4, new Object[0]);
                break;
            case 20:
                ((nn6) this.b).G1((String) this.c, (TLRPC.auth_SentCode) this.d);
                break;
            case 21:
                ((nn6) this.b).q1((Bundle) this.c, (TLRPC.auth_SentCode) ((TLObject) this.d), true);
                break;
            case 22:
                b00 b00Var = (b00) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(b00Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 23:
                al6 al6Var = (al6) this.b;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.c;
                nn6 nn6Var = al6Var.a0;
                if (!(tLObject7 instanceof TL_account.TL_emailVerified) || nn6Var.G != 3) {
                    if (!(tLObject7 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject7 instanceof TLRPC.TL_auth_authorization) {
                            nn6Var.C1((TLRPC.TL_auth_authorization) tLObject7, false);
                            break;
                        }
                    } else {
                        nn6Var.q1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject7).sent_code, true);
                        break;
                    }
                } else {
                    nn6Var.finishFragment();
                    nn6Var.g0.run();
                    break;
                }
                break;
            case 24:
                am6 am6Var = (am6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                am6Var.O = fileLocation;
                am6Var.P = photoSize2.location;
                am6Var.e.n(ws5.e(fileLocation), "50_50", am6Var.f, null);
                break;
            case 25:
                rm6 rm6Var = (rm6) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.d;
                byte b8 = rm6Var.i0;
                nn6 nn6Var2 = rm6Var.v0;
                rm6Var.x(false);
                rm6Var.g0 = false;
                if (tL_error5 == null) {
                    Activity parentActivity = nn6Var2.getParentActivity();
                    if (parentActivity != null) {
                        rm6Var.o(new g76(rm6Var, parentActivity, (byte) 23));
                        break;
                    }
                } else {
                    rm6Var.h0 = tL_error5.text;
                    if (b8 == 3) {
                        int i11 = rm6Var.j0;
                        if (i11 != 4) {
                            b = 2;
                            if (i11 != 2) {
                                if (i11 != 17) {
                                }
                            }
                        }
                        rm6Var.r();
                        if (b8 == 15) {
                            dv7.e().a(rm6Var, dv7.l4);
                        } else if (b8 == 2) {
                            bm.B3(true);
                            dv7.e().a(rm6Var, dv7.l4);
                        } else if (b8 == 3) {
                            bm.A3(true);
                            dv7.e().a(rm6Var, dv7.m4);
                        }
                        rm6Var.f0 = true;
                        if (b8 != 3) {
                            i = ((e) nn6Var2).currentAccount;
                            dk.c0(i, tL_error5, nn6Var2, confirmphone, new Object[0]);
                        }
                        if (tL_error5.text.contains("PHONE_CODE_EMPTY") && !tL_error5.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error5.text.contains("PHONE_CODE_EXPIRED")) {
                                rm6Var.c(true);
                                nn6Var2.K1(0, true, null, true);
                                break;
                            }
                        } else {
                            rm6Var.w();
                            break;
                        }
                    } else {
                        b = 2;
                    }
                    if (b8 == b) {
                        int i12 = rm6Var.j0;
                        b2 = 4;
                        if (i12 != 4) {
                        }
                        rm6Var.r();
                        if (b8 == 15) {
                        }
                        rm6Var.f0 = true;
                        if (b8 != 3) {
                        }
                        if (tL_error5.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        rm6Var.w();
                    } else {
                        b2 = 4;
                    }
                    if (b8 == b2) {
                        int i13 = rm6Var.j0;
                        if (i13 != b) {
                            if (i13 != 17) {
                            }
                        }
                        rm6Var.r();
                    }
                    if (b8 == 15) {
                    }
                    rm6Var.f0 = true;
                    if (b8 != 3) {
                    }
                    if (tL_error5.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    rm6Var.w();
                }
                break;
            case 26:
                rm6 rm6Var2 = (rm6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                byte b9 = rm6Var2.i0;
                nn6 nn6Var3 = rm6Var2.v0;
                rm6Var2.x(false);
                rm6Var2.g0 = false;
                if (tL_error6 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject8;
                    rm6Var2.t();
                    rm6Var2.s();
                    i2 = ((e) nn6Var3).currentAccount;
                    njc.h(i2).v(user4);
                    i3 = ((e) nn6Var3).currentAccount;
                    njc.h(i3).u(true);
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(user4);
                    i4 = ((e) nn6Var3).currentAccount;
                    ml7.a0(i4).o1(arrayList4, null, true, true);
                    i5 = ((e) nn6Var3).currentAccount;
                    xi7.s1(i5).j4(user4, false, false);
                    i6 = ((e) nn6Var3).currentAccount;
                    dv7.f(i6).k(49, new Object[0]);
                    nn6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b9 == 3) {
                        bm.U();
                    }
                    rm6Var2.o(new em6(rm6Var2, (byte) 5));
                    break;
                } else {
                    rm6Var2.h0 = tL_error6.text;
                    rm6Var2.g0 = false;
                    nn6Var3.L1(false, true);
                    if (b9 == 3) {
                        int i14 = rm6Var2.j0;
                        if (i14 != 4) {
                            b3 = 2;
                            if (i14 != 2) {
                                if (i14 != 17) {
                                }
                            }
                        }
                        rm6Var2.r();
                        if (b9 == 15) {
                            dv7.e().a(rm6Var2, dv7.l4);
                        } else if (b9 == 2) {
                            bm.B3(true);
                            dv7.e().a(rm6Var2, dv7.l4);
                        } else if (b9 == 3) {
                            bm.A3(true);
                            dv7.e().a(rm6Var2, dv7.m4);
                        }
                        rm6Var2.f0 = true;
                        if (b9 != 3) {
                            if (tL_error6.text.contains("PHONE_NUMBER_INVALID")) {
                                nn6Var3.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, "InvalidPhoneNumber"));
                            } else if (tL_error6.text.contains("PHONE_CODE_EMPTY") || tL_error6.text.contains("PHONE_CODE_INVALID")) {
                                rm6Var2.w();
                                break;
                            } else if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                                rm6Var2.c(true);
                                nn6Var3.K1(0, true, null, true);
                                nn6Var3.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                            } else if (tL_error6.text.startsWith("FLOOD_WAIT")) {
                                nn6Var3.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, "FloodWait"));
                            } else {
                                nn6Var3.z1(kh6.M0(2131745734, null), kh6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error6.text);
                            }
                            int i15 = 0;
                            while (true) {
                                zl2 zl2Var = rm6Var2.f;
                                nm2[] nm2VarArr = zl2Var.f;
                                if (i15 >= nm2VarArr.length) {
                                    zl2Var.e = false;
                                    nm2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    nm2VarArr[i15].setText("");
                                    i15++;
                                }
                            }
                        }
                    } else {
                        b3 = 2;
                    }
                    if (b9 == b3) {
                        int i16 = rm6Var2.j0;
                        b4 = 4;
                        if (i16 != 4) {
                        }
                        rm6Var2.r();
                        if (b9 == 15) {
                        }
                        rm6Var2.f0 = true;
                        if (b9 != 3) {
                        }
                    } else {
                        b4 = 4;
                    }
                    if (b9 == b4) {
                        int i17 = rm6Var2.j0;
                        if (i17 != b3) {
                            if (i17 != 17) {
                            }
                        }
                        rm6Var2.r();
                    }
                    if (b9 == 15) {
                    }
                    rm6Var2.f0 = true;
                    if (b9 != 3) {
                    }
                }
                break;
            case 27:
                rm6 rm6Var3 = (rm6) this.b;
                Bundle bundle2 = (Bundle) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                rm6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject9;
                rm6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    rm6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    rm6Var3.j0 = 16;
                }
                rm6Var3.v0.q1(bundle2, tL_auth_sentCode, true);
                break;
            case 28:
                wm6 wm6Var = (wm6) this.b;
                TLObject tLObject10 = (TLObject) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                l61 l61Var = wm6Var.b;
                nn6 nn6Var4 = wm6Var.w;
                wm6Var.s = -1;
                if (!(tLObject10 instanceof TLRPC.auth_SentCode)) {
                    if (tL_error7 != null) {
                        String str14 = tL_error7.text;
                        if (str14 != null && str14.startsWith("FLOOD_WAIT_")) {
                            bm.g3(new sm6(wm6Var, b7), Integer.parseInt(tL_error7.text.substring(11)) * 1000);
                            break;
                        } else {
                            String str15 = tL_error7.text;
                            if (str15 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str15)) {
                                nn6Var4.K1(0, true, null, true);
                                nn6Var4.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, null));
                                break;
                            } else {
                                wm6Var.e = tL_error7.text;
                                wm6Var.f = false;
                                l61Var.setLoading(false);
                                new m41(nn6Var4.a0, null).H(R.raw.error, kh6.a0(null, null, 2131743466, tL_error7.text));
                                break;
                            }
                        }
                    }
                } else {
                    wm6Var.f = false;
                    l61Var.setLoading(false);
                    jq5 parentLayout = nn6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) nq1.o(1, fragmentStack);
                        ArrayList arrayList5 = new ArrayList(fragmentStack);
                        int size = arrayList5.size();
                        int i18 = 0;
                        while (i18 < size) {
                            Object obj = arrayList5.get(i18);
                            i18++;
                            e eVar2 = (e) obj;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            ((ActionBarLayout) parentLayout).j(true, false);
                        }
                    }
                    nn6Var4.q1(wm6Var.d, (TLRPC.auth_SentCode) tLObject10, true);
                    break;
                }
                break;
            default:
                wm6 wm6Var2 = (wm6) this.b;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.c;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                nn6 nn6Var5 = wm6Var2.w;
                nn6Var5.e = true;
                nn6 nn6Var6 = (nn6) LaunchActivity.M();
                if (nn6Var6 == null) {
                    i7 = ((e) nn6Var5).currentAccount;
                    nn6Var6 = new nn6(i7);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(nn6Var6);
                    }
                }
                nn6Var6.G1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
        }
    }

    public /* synthetic */ ry5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    public /* synthetic */ ry5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
