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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hz5(Object obj, Object obj2, Object obj3, byte b) {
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
        l2d l2dVar = null;
        switch (this.a) {
            case 0:
                jz5 jz5Var = (jz5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                if (jz5Var.h) {
                    jz5Var.d = arrayList;
                    jz5Var.e = arrayList2;
                    jz5Var.f();
                    jz5Var.n.r.e(false, true);
                    break;
                }
                break;
            case 1:
                c06 c06Var = (c06) this.b;
                k2d k2dVar = (k2d) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", k2dVar.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                c06Var.e2 = true;
                break;
            case 2:
                wz5 wz5Var = (wz5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                xz5 xz5Var = wz5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof med;
                    c06 c06Var2 = xz5Var.c;
                    if (!z) {
                        dxb dxbVar = c06Var2.m1;
                        if (dxbVar != null) {
                            int i2 = dxbVar.invitesCount - 1;
                            dxbVar.invitesCount = i2;
                            if (i2 < 0) {
                                dxbVar.invitesCount = 0;
                            }
                            cn7.c0(c06Var2.a).C1(c06Var2.m1.invitesCount, c06Var2.Z1);
                        }
                        j75 j75Var = c06Var2.c2;
                        if (j75Var != null) {
                            o2c o2cVar = c06Var2.k1;
                            lub lubVar = new lub();
                            kh1 kh1Var = (kh1) j75Var.b;
                            ArrayList arrayList3 = kh1Var.t0;
                            int size = arrayList3.size();
                            o2cVar.revoked = true;
                            nvb nvbVar = new nvb();
                            nvbVar.invite = o2cVar;
                            lubVar.action = nvbVar;
                            lubVar.date = (int) (System.currentTimeMillis() / 1000);
                            lubVar.user_id = t9f.h(kh1Var.getAccountInstance().a).n;
                            i = ((e) kh1Var).currentAccount;
                            if (new dc7(i, lubVar, kh1Var.s0, kh1Var.r0, kh1Var.f, kh1Var.X, true).U != vb2.y) {
                                kh1Var.W0();
                                int size2 = arrayList3.size() - size;
                                if (size2 > 0) {
                                    kh1Var.H0.N = true;
                                    ih1 ih1Var = kh1Var.I;
                                    ih1Var.p(ih1Var.h, size2);
                                    kh1Var.g1();
                                }
                                kh1Var.D0.remove(o2cVar.link);
                                break;
                            }
                        }
                    } else {
                        med medVar = (med) tLObject;
                        dxb dxbVar2 = c06Var2.m1;
                        if (dxbVar2 != null) {
                            dxbVar2.exported_invite = medVar.new_invite;
                        }
                        if (c06Var2.c2 != null) {
                            o2c o2cVar2 = dxbVar2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 3:
                l06 l06Var = (l06) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    l06Var.s2 = (o2c) tLObject2;
                    dxb P0 = mk7.w1(l06Var.a).P0(l06Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = l06Var.s2;
                    }
                    if (l06Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", l06Var.s2.link));
                        v41.j(l06Var.j2).j();
                        l06Var.dismiss();
                    }
                }
                l06Var.r2 = false;
                break;
            case 4:
                f42 f42Var = (f42) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                f42Var.n = null;
                f42Var.d = arrayList4;
                f42Var.e = arrayList5;
                q5a q5aVar = (q5a) f42Var.h;
                q5aVar.f(arrayList4, null);
                l06 l06Var2 = (l06) f42Var.r;
                l06Var2.F0(f42Var.f - 1);
                f42Var.f();
                if (!q5aVar.e() && f42Var.b() <= 2) {
                    l06Var2.s1.e(false, true);
                    break;
                }
                break;
            case 5:
                h16 h16Var = (h16) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (h16Var.E != null && overScroller.computeScrollOffset()) {
                    h16Var.e0 = Math.max(0.0f, Math.min(h16Var.d0, overScroller.getCurrY()));
                    h16Var.E.invalidate();
                    h16Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                xle xleVar = (xle) this.d;
                String str = LaunchActivity.I1;
                if (!(tLObject3 instanceof q4d)) {
                    launchActivity.j0();
                    break;
                } else {
                    q4d q4dVar = (q4d) tLObject3;
                    launchActivity.V0 = xleVar;
                    launchActivity.T0 = pg4.t(null, q4dVar.document);
                    launchActivity.U0 = q4dVar;
                    pg4.I(xleVar.I).a0(q4dVar.document, q4dVar, 1, 1);
                    break;
                }
            case 7:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                m66 m66Var = (m66) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str2 = LaunchActivity.I1;
                try {
                    m66Var.run();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                if (tLObject4 instanceof qbd) {
                    qbd qbdVar = (qbd) tLObject4;
                    qk.u0(launchActivity2, qbdVar.message, qbdVar.update_app);
                    break;
                }
                break;
            case 8:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                k2d k2dVar2 = (k2d) this.c;
                k86 k86Var = (k86) this.d;
                String str3 = LaunchActivity.I1;
                mk7.w1(launchActivity3.S).n4(k2dVar2, true, false);
                k86Var.a(k2dVar2);
                break;
            case 9:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                yv1 yv1Var = (yv1) this.c;
                k2d k2dVar3 = (k2d) this.d;
                String str4 = LaunchActivity.I1;
                if (tL_error3 == null) {
                    if (k2dVar3 != null && !faf.D(k2dVar3)) {
                        h50.w(fj6.a0(null, null, 2131747720, faf.k(k2dVar3, true)), v41.b0(yv1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    v41.b0(yv1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 10:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                m66 m66Var2 = (m66) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str5 = LaunchActivity.I1;
                try {
                    m66Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        qk.u0(launchActivity4, fj6.M0(2131743235, null), true);
                    } else {
                        launchActivity4.G0(qk.K(launchActivity4, null, fj6.M0(2131751028, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 11:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str6 = LaunchActivity.I1;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    ex7.f(launchActivity5.S).k(ex7.E5, new Object[0]);
                    launchActivity5.q0(jArr, false);
                    break;
                }
                break;
            case 12:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                xle xleVar2 = (xle) this.c;
                File file = (File) this.d;
                String str7 = LaunchActivity.I1;
                xleVar2.b(file, xleVar2.c);
                nm.h3(new t66(launchActivity6, b3));
                break;
            case 13:
                gl glVar = (gl) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) glVar.b;
                String str10 = LaunchActivity.I1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (yle.Q0(string) != null && !yle.Q0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (yle.Q0(string2) != null && yle.Q0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || yle.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        xle Q0 = yle.Q0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(Q0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                ex7.e().k(ex7.C4, Q0, Boolean.FALSE, new int[]{launchActivity7.B0.getMeasuredWidth() / 2, launchActivity7.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                yle.K1(Q0, false, -1, null);
                                break;
                            }
                        } else {
                            ex7.e().k(ex7.C4, Q0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = ane.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(y3i.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.z0(true);
                        if (nm.S1() && (actionBarLayout = launchActivity7.u0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        ug4.g(e3, true);
                        return;
                    }
                }
                break;
            case 14:
                ex7 ex7Var = (ex7) this.b;
                ax7[] ax7VarArr = (ax7[]) this.c;
                m66 m66Var3 = (m66) this.d;
                ex7Var.n(ax7VarArr[0], ex7.k4);
                m66Var3.run();
                break;
            case 15:
                dd6 dd6Var = (dd6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                dd6Var.c();
                if (tLObject5 != null) {
                    j6d j6dVar = (j6d) tLObject5;
                    if (!TwoStepVerificationActivity.j0(j6dVar, false)) {
                        qk.u0(dd6Var.a, fj6.M0(2131743235, null), true);
                    }
                    xc6 xc6Var = new xc6(dd6Var, str13, (byte) 1);
                    if (!j6dVar.has_password) {
                        i6f i6fVar = new i6f(TextUtils.isEmpty(j6dVar.email_unconfirmed_pattern) ? 6 : 5, j6dVar);
                        i6fVar.j0 = xc6Var;
                        dd6Var.v(i6fVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = j6dVar;
                        twoStepVerificationActivity.I = false;
                        dd6Var.v(twoStepVerificationActivity, false);
                        xc6Var.run();
                        break;
                    }
                }
                break;
            case 16:
                dd6 dd6Var2 = (dd6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (dd6.m == runnableArr2[0]) {
                    dd6.m = null;
                    dd6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 17:
                dd6 dd6Var3 = (dd6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                hz5 hz5Var = (hz5) this.d;
                if (dd6.m == runnableArr3[0]) {
                    dd6.m = null;
                    nm.r(hz5Var);
                    dd6Var3.c();
                    dd6Var3.n();
                    break;
                }
                break;
            case 18:
                bd6 bd6Var = (bd6) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                k2d k2dVar4 = (k2d) this.d;
                if (tLObject6 instanceof pld) {
                    pld pldVar = (pld) tLObject6;
                    bd6Var.getMessagesController().o4(pldVar.users, false);
                    bd6Var.getMessagesController().h4(pldVar.chats, false);
                    l2dVar = pldVar.full_user;
                }
                l2d l2dVar2 = l2dVar;
                ulf.m(k2dVar4, false, l2dVar2 != null && l2dVar2.video_calls_available, bd6Var.getParentActivity(), l2dVar2, bd6Var.getAccountInstance());
                break;
            case 19:
                od6 od6Var = (od6) this.b;
                pd6 pd6Var = (pd6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                nd6 nd6Var = od6Var.h;
                if (nd6Var != null && od6Var.e == pd6Var) {
                    nd6Var.a(clickableSpan);
                    od6Var.e = null;
                    od6Var.b.e(true);
                    break;
                }
                break;
            case 20:
                wg6 wg6Var = (wg6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i4 = wg6Var.e;
                if (!wg6Var.w) {
                    if (tLObject7 instanceof ijd) {
                        ijd ijdVar = (ijd) tLObject7;
                        mk7.w1(i4).o4(ijdVar.users, false);
                        mk7.w1(i4).h4(ijdVar.chats, false);
                        wg6Var.s = ijdVar.call;
                        ex7.f(i4).k(ex7.H2, Long.valueOf(wg6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        nm.h3(new ug6(wg6Var, b2));
                    }
                    if (wg6Var.L) {
                        Runnable runnable2 = wg6Var.N;
                        if (runnable2 != null) {
                            nm.r(runnable2);
                        }
                        ug6 ug6Var = new ug6(wg6Var, b);
                        wg6Var.N = ug6Var;
                        nm.i3(ug6Var, wg6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 21:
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
            case 22:
                lk6 lk6Var = (lk6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(lk6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    ug4.g(e4, true);
                }
                nm.i3(new hz5(lk6Var, viewGroup, gLSurfaceView, (byte) 23), 100L);
                break;
            case 23:
                lk6 lk6Var2 = (lk6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    ug4.g(e5, true);
                }
                lk6Var2.M = true;
                lk6Var2.finishFragment();
                break;
            case 24:
                lk6 lk6Var3 = (lk6) this.b;
                ze[] zeVarArr = (ze[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                lk6Var3.P0.c(tL_messageMediaVenue, 4, true, 0, 0L);
                lk6Var3.finishFragment();
                break;
            case 25:
                zk6 zk6Var = (zk6) this.b;
                yk6 yk6Var = (yk6) this.c;
                yk6 yk6Var2 = (yk6) this.d;
                ArrayList arrayList6 = zk6Var.M;
                if (yk6Var != null) {
                    arrayList6.remove(yk6Var);
                }
                arrayList6.add(yk6Var2);
                zk6Var.N.k(yk6Var2.a, yk6Var2);
                zk6.q();
                ex7.e().k(ex7.M4, new Object[0]);
                break;
            case 26:
                ((kp6) this.b).W1((String) this.c, (l8d) this.d);
                break;
            case 27:
                ((kp6) this.b).F1((Bundle) this.c, (l8d) ((TLObject) this.d), true);
                break;
            case 28:
                q00 q00Var = (q00) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(q00Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            default:
                vm6 vm6Var = (vm6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                kp6 kp6Var = vm6Var.d0;
                if (!(tLObject8 instanceof b6d) || kp6Var.J != 3) {
                    if (!(tLObject8 instanceof c6d)) {
                        if (tLObject8 instanceof d8d) {
                            kp6Var.S1((d8d) tLObject8, false);
                            break;
                        }
                    } else {
                        kp6Var.F1(bundle2, ((c6d) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    kp6Var.finishFragment();
                    kp6Var.j0.run();
                    break;
                }
                break;
        }
    }
}
