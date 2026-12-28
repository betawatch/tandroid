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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oz5(Object obj, Object obj2, qzc qzcVar, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = qzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ActionBarLayout actionBarLayout;
        byte b = 5;
        byte b2 = 4;
        byte b3 = 2;
        rzc rzcVar = null;
        switch (this.a) {
            case 0:
                b06 b06Var = (b06) this.b;
                qzc qzcVar = (qzc) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", qzcVar.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                b06Var.e2 = true;
                break;
            case 1:
                vz5 vz5Var = (vz5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                wz5 wz5Var = vz5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof sbd;
                    b06 b06Var2 = wz5Var.c;
                    if (!z) {
                        vub vubVar = b06Var2.m1;
                        if (vubVar != null) {
                            int i2 = vubVar.invitesCount - 1;
                            vubVar.invitesCount = i2;
                            if (i2 < 0) {
                                vubVar.invitesCount = 0;
                            }
                            xl7.b0(b06Var2.a).B1(b06Var2.m1.invitesCount, b06Var2.Z1);
                        }
                        i75 i75Var = b06Var2.c2;
                        if (i75Var != null) {
                            xzb xzbVar = b06Var2.k1;
                            dsb dsbVar = new dsb();
                            jh1 jh1Var = (jh1) i75Var.b;
                            ArrayList arrayList = jh1Var.t0;
                            int size = arrayList.size();
                            xzbVar.revoked = true;
                            ftb ftbVar = new ftb();
                            ftbVar.invite = xzbVar;
                            dsbVar.action = ftbVar;
                            dsbVar.date = (int) (System.currentTimeMillis() / 1000);
                            dsbVar.user_id = b6f.h(jh1Var.getAccountInstance().a).n;
                            i = ((e) jh1Var).currentAccount;
                            if (new xa7(i, dsbVar, jh1Var.s0, jh1Var.r0, jh1Var.f, jh1Var.X, true).U != ub2.y) {
                                jh1Var.W0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    jh1Var.H0.N = true;
                                    hh1 hh1Var = jh1Var.I;
                                    hh1Var.p(hh1Var.h, size2);
                                    jh1Var.g1();
                                }
                                jh1Var.D0.remove(xzbVar.link);
                                break;
                            }
                        }
                    } else {
                        sbd sbdVar = (sbd) tLObject;
                        vub vubVar2 = b06Var2.m1;
                        if (vubVar2 != null) {
                            vubVar2.exported_invite = sbdVar.new_invite;
                        }
                        if (b06Var2.c2 != null) {
                            xzb xzbVar2 = vubVar2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 2:
                k06 k06Var = (k06) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    k06Var.s2 = (xzb) tLObject2;
                    vub P0 = gj7.w1(k06Var.a).P0(k06Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = k06Var.s2;
                    }
                    if (k06Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", k06Var.s2.link));
                        u41.j(k06Var.j2).j();
                        k06Var.dismiss();
                    }
                }
                k06Var.r2 = false;
                break;
            case 3:
                e42 e42Var = (e42) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                e42Var.n = null;
                e42Var.d = arrayList2;
                e42Var.e = arrayList3;
                v3a v3aVar = (v3a) e42Var.h;
                v3aVar.f(arrayList2, null);
                k06 k06Var2 = (k06) e42Var.r;
                k06Var2.F0(e42Var.f - 1);
                e42Var.f();
                if (!v3aVar.e() && e42Var.b() <= 2) {
                    k06Var2.s1.e(false, true);
                    break;
                }
                break;
            case 4:
                g16 g16Var = (g16) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (g16Var.E != null && overScroller.computeScrollOffset()) {
                    g16Var.e0 = Math.max(0.0f, Math.min(g16Var.d0, overScroller.getCurrY()));
                    g16Var.E.invalidate();
                    g16Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                zie zieVar = (zie) this.d;
                String str = LaunchActivity.I1;
                if (!(tLObject3 instanceof w1d)) {
                    launchActivity.j0();
                    break;
                } else {
                    w1d w1dVar = (w1d) tLObject3;
                    launchActivity.V0 = zieVar;
                    launchActivity.T0 = og4.t(null, w1dVar.document);
                    launchActivity.U0 = w1dVar;
                    og4.I(zieVar.I).a0(w1dVar.document, w1dVar, 1, 1);
                    break;
                }
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                j66 j66Var = (j66) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str2 = LaunchActivity.I1;
                try {
                    j66Var.run();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                if (tLObject4 instanceof w8d) {
                    w8d w8dVar = (w8d) tLObject4;
                    qk.u0(launchActivity2, w8dVar.message, w8dVar.update_app);
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                qzc qzcVar2 = (qzc) this.c;
                h86 h86Var = (h86) this.d;
                String str3 = LaunchActivity.I1;
                gj7.w1(launchActivity3.S).p4(qzcVar2, true, false);
                h86Var.a(qzcVar2);
                break;
            case 8:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                yv1 yv1Var = (yv1) this.d;
                qzc qzcVar3 = (qzc) this.c;
                String str4 = LaunchActivity.I1;
                if (tL_error3 == null) {
                    if (qzcVar3 != null && !n6f.D(qzcVar3)) {
                        h50.w(ki6.a0(null, null, 2131747753, n6f.k(qzcVar3, true)), u41.b0(yv1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    u41.b0(yv1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                j66 j66Var2 = (j66) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                String str5 = LaunchActivity.I1;
                try {
                    j66Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        qk.u0(launchActivity4, ki6.M0(2131743269, null), true);
                    } else {
                        launchActivity4.G0(qk.K(launchActivity4, null, ki6.M0(2131751028, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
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
                    yv7.f(launchActivity5.S).k(yv7.E5, new Object[0]);
                    launchActivity5.q0(jArr, false);
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                zie zieVar2 = (zie) this.c;
                File file = (File) this.d;
                String str7 = LaunchActivity.I1;
                zieVar2.b(file, zieVar2.c);
                nm.h3(new q66(launchActivity6, b3));
                break;
            case 12:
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
                        if (aje.Q0(string) != null && !aje.Q0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (aje.Q0(string2) != null && aje.Q0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || aje.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        zie Q0 = aje.Q0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(Q0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                yv7.e().k(yv7.C4, Q0, Boolean.FALSE, new int[]{launchActivity7.B0.getMeasuredWidth() / 2, launchActivity7.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                aje.K1(Q0, false, -1, null);
                                break;
                            }
                        } else {
                            yv7.e().k(yv7.C4, Q0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = cke.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(g0i.c(intValue));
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
                        tg4.g(e3, true);
                        return;
                    }
                }
                break;
            case 13:
                yv7 yv7Var = (yv7) this.b;
                uv7[] uv7VarArr = (uv7[]) this.c;
                j66 j66Var3 = (j66) this.d;
                yv7Var.n(uv7VarArr[0], yv7.k4);
                j66Var3.run();
                break;
            case 14:
                zc6 zc6Var = (zc6) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                zc6Var.c();
                if (tLObject5 != null) {
                    p3d p3dVar = (p3d) tLObject5;
                    if (!TwoStepVerificationActivity.j0(p3dVar, false)) {
                        qk.u0(zc6Var.a, ki6.M0(2131743269, null), true);
                    }
                    tc6 tc6Var = new tc6(zc6Var, str13, (byte) 1);
                    if (!p3dVar.has_password) {
                        q2f q2fVar = new q2f(TextUtils.isEmpty(p3dVar.email_unconfirmed_pattern) ? 6 : 5, p3dVar);
                        q2fVar.j0 = tc6Var;
                        zc6Var.v(q2fVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = p3dVar;
                        twoStepVerificationActivity.I = false;
                        zc6Var.v(twoStepVerificationActivity, false);
                        tc6Var.run();
                        break;
                    }
                }
                break;
            case 15:
                zc6 zc6Var2 = (zc6) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (zc6.m == runnableArr2[0]) {
                    zc6.m = null;
                    zc6Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 16:
                zc6 zc6Var3 = (zc6) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                oz5 oz5Var = (oz5) this.d;
                if (zc6.m == runnableArr3[0]) {
                    zc6.m = null;
                    nm.r(oz5Var);
                    zc6Var3.c();
                    zc6Var3.n();
                    break;
                }
                break;
            case 17:
                xc6 xc6Var = (xc6) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                qzc qzcVar4 = (qzc) this.c;
                if (tLObject6 instanceof vid) {
                    vid vidVar = (vid) tLObject6;
                    xc6Var.getMessagesController().q4(vidVar.users, false);
                    xc6Var.getMessagesController().j4(vidVar.chats, false);
                    rzcVar = vidVar.full_user;
                }
                rzc rzcVar2 = rzcVar;
                yhf.m(qzcVar4, false, rzcVar2 != null && rzcVar2.video_calls_available, xc6Var.getParentActivity(), rzcVar2, xc6Var.getAccountInstance());
                break;
            case 18:
                kd6 kd6Var = (kd6) this.b;
                ld6 ld6Var = (ld6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                jd6 jd6Var = kd6Var.h;
                if (jd6Var != null && kd6Var.e == ld6Var) {
                    jd6Var.a(clickableSpan);
                    kd6Var.e = null;
                    kd6Var.b.e(true);
                    break;
                }
                break;
            case 19:
                sg6 sg6Var = (sg6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i4 = sg6Var.e;
                if (!sg6Var.w) {
                    if (tLObject7 instanceof ogd) {
                        ogd ogdVar = (ogd) tLObject7;
                        gj7.w1(i4).q4(ogdVar.users, false);
                        gj7.w1(i4).j4(ogdVar.chats, false);
                        sg6Var.s = ogdVar.call;
                        yv7.f(i4).k(yv7.H2, Long.valueOf(sg6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        nm.h3(new qg6(sg6Var, b2));
                    }
                    if (sg6Var.L) {
                        Runnable runnable2 = sg6Var.N;
                        if (runnable2 != null) {
                            nm.r(runnable2);
                        }
                        qg6 qg6Var = new qg6(sg6Var, b);
                        sg6Var.N = qg6Var;
                        nm.i3(qg6Var, sg6Var.o() ? 5000 : 20000);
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
                qj6 qj6Var = (qj6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(qj6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    tg4.g(e4, true);
                }
                nm.i3(new oz5((Object) qj6Var, (Object) viewGroup, (Object) gLSurfaceView, (byte) 22), 100L);
                break;
            case 22:
                qj6 qj6Var2 = (qj6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    tg4.g(e5, true);
                }
                qj6Var2.M = true;
                qj6Var2.finishFragment();
                break;
            case 23:
                qj6 qj6Var3 = (qj6) this.b;
                ze[] zeVarArr = (ze[]) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                qj6Var3.P0.c(tL_messageMediaVenue, 4, true, 0, 0L);
                qj6Var3.finishFragment();
                break;
            case 24:
                ek6 ek6Var = (ek6) this.b;
                dk6 dk6Var = (dk6) this.c;
                dk6 dk6Var2 = (dk6) this.d;
                ArrayList arrayList4 = ek6Var.M;
                if (dk6Var != null) {
                    arrayList4.remove(dk6Var);
                }
                arrayList4.add(dk6Var2);
                ek6Var.N.k(dk6Var2.a, dk6Var2);
                ek6.q();
                yv7.e().k(yv7.M4, new Object[0]);
                break;
            case 25:
                ((po6) this.b).W1((String) this.c, (r5d) this.d);
                break;
            case 26:
                ((po6) this.b).F1((Bundle) this.c, (r5d) ((TLObject) this.d), true);
                break;
            case 27:
                q00 q00Var = (q00) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(q00Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 28:
                bm6 bm6Var = (bm6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                po6 po6Var = bm6Var.d0;
                if (!(tLObject8 instanceof h3d) || po6Var.J != 3) {
                    if (!(tLObject8 instanceof i3d)) {
                        if (tLObject8 instanceof j5d) {
                            po6Var.S1((j5d) tLObject8, false);
                            break;
                        }
                    } else {
                        po6Var.F1(bundle2, ((i3d) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    po6Var.finishFragment();
                    po6Var.j0.run();
                    break;
                }
                break;
            default:
                bn6 bn6Var = (bn6) this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.c;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.d;
                TLRPC.FileLocation fileLocation = photoSize.location;
                bn6Var.S = fileLocation;
                bn6Var.T = photoSize2.location;
                bn6Var.e.m(yt5.e(fileLocation), "50_50", bn6Var.f, null);
                break;
        }
    }

    public /* synthetic */ oz5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
