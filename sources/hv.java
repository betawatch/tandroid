// default package

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hv(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        h6a c;
        char c2;
        s57 s57Var;
        File file;
        du1 du1Var;
        zz1 zz1Var;
        byte b = 7;
        bqd bqdVar = null;
        switch (this.a) {
            case 0:
                qy qyVar = (qy) this.c;
                long j = this.b;
                if (qyVar != null) {
                    qyVar.a(true);
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new qx1(cz6.j(j, "user_id")));
                    break;
                }
                break;
            case 1:
                c50 c50Var = (c50) this.c;
                long j2 = this.b;
                y50 y50Var = (y50) c50Var.c;
                if (j2 == y50Var.o && (i = y50Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    y50Var.w = false;
                    y50Var.u(3);
                    y50Var.i.removeCallbacks(y50Var.D);
                    y50Var.h.b("recording started: retainedDurationMs=" + y50.t(y50Var.p));
                    break;
                }
                break;
            case 2:
                ea7 ea7Var = (ea7) this.c;
                long j3 = this.b;
                f60 f60Var = (f60) ea7Var.c;
                String str = ufe.a;
                ef3 ef3Var = ((md4) f60Var).a.s;
                nl U = ef3Var.U();
                ef3Var.V(U, 1010, new df3(U, j3));
                break;
            case 3:
                ((ix0) this.c).presentFragment(qx1.ra(this.b));
                break;
            case 4:
                ((v11) this.c).a(this.b);
                break;
            case 5:
                w91 w91Var = (w91) this.c;
                long j4 = this.b;
                w91Var.getClass();
                p51 Q = w51.b0(w91Var).Q(R.raw.ic_delete, 36, oo6.a0(null, null, 2131752588, an.j0(j4, false, false)));
                Q.s = false;
                Q.j();
                break;
            case 6:
                ((h12) this.c).presentFragment(qx1.ra(this.b));
                break;
            case 7:
                byte b2 = 3;
                l72 l72Var = (l72) this.c;
                long j5 = this.b;
                s42 s42Var = l72Var.d;
                if (l72Var.c0 || !l72Var.Z0 || !l72Var.isShown()) {
                    l72Var.c1 = null;
                    break;
                } else {
                    b42 b42Var = s42Var.B2;
                    e eVar = s42Var.n1;
                    if ((b42Var.J() > an.M(20.0f) && !l72Var.P0 && !l72Var.Y0) || SystemClock.uptimeMillis() >= j5) {
                        l72Var.c1 = null;
                        bqd bqdVar2 = l72Var.c;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? l72Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, context);
                            alertDialog$Builder.a.V = oo6.M0(2131742649, null);
                            j72 j72Var = new j72(l72Var, context);
                            j72Var.setTextSize(1, 18.0f);
                            hrd.X(j72Var, fqd.d5, bqdVar2);
                            hrd.D(j72Var, fqd.n5, bqdVar2);
                            j72Var.setHint(oo6.M0(2131742612, null));
                            j72Var.setText(l72Var.H0);
                            j72Var.setSelection(j72Var.length());
                            j72Var.setInputType(147457);
                            j72Var.setMaxLines(5);
                            j72Var.setImeOptions(6);
                            hrd.F(j72Var, fqd.e6, fqd.f6, fqd.j7, bqdVar2);
                            j72Var.setBackground(null);
                            j72Var.setPadding(0, an.M(10.0f), an.M(48.0f), an.M(10.0f));
                            zk2 zk2Var = new zk2(1, bqdVar2, context);
                            int i3 = fqd.c6;
                            f3a d0 = fqd.d0(fqd.u0(i3, bqdVar2), 7, an.M(12.0f));
                            drd M = hrd.M(i3);
                            zk2Var.setBackground(d0);
                            hrd.j(zk2Var, d0, null, M, bqdVar2);
                            zk2Var.e(oo6.M0(2131742519, null), "", !l72Var.I0 || l72Var.getPublicKey() == null, false, false);
                            zk2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zk2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (oo6.a0 ? 5 : 3) | 16;
                            zk2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            zk2Var.setPadding(oo6.a0 ? an.M(4.0f) : 0, an.M(12.0f), oo6.a0 ? 0 : an.M(4.0f), an.M(12.0f));
                            zk2Var.setEnabled(l72Var.getPublicKey() != null);
                            zk2Var.setOnClickListener(new mf(zk2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(j72Var, hyg.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(zk2Var, hyg.t(-1, -2, 83, 8, 0, 8, 0));
                            alertDialog$Builder.a.K = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            alertDialog$Builder.a.a = an.M(292.0f);
                            alertDialog$Builder.g(oo6.M0(2131752532, null), new tz1((byte) 9));
                            alertDialog$Builder.j(oo6.M0(2131754479, null), new dg((Object) l72Var, (Object) j72Var, (Object) zk2Var, (byte) 22));
                            df dfVar = alertDialog$Builder.a;
                            l72Var.h1 = dfVar;
                            dfVar.n0 = false;
                            dfVar.setOnShowListener(new ci(j72Var, b2));
                            dfVar.setOnDismissListener(new n1(l72Var, (byte) 15));
                            dfVar.create();
                            Window window = dfVar.getWindow();
                            int i4 = s42Var.j0;
                            int i5 = s42Var.k0;
                            l00 l00Var = s42Var.W;
                            int max = (i5 - l00Var.c) - Math.max(l00Var.g, l00Var.e);
                            if (window != null && i4 > 0 && max > 0) {
                                WindowManager.LayoutParams attributes = window.getAttributes();
                                View decorView = window.getDecorView();
                                int i6 = attributes.width;
                                if (i6 > 0) {
                                    i2 = TLObject.FLAG_30;
                                } else {
                                    i6 = i4;
                                    i2 = Integer.MIN_VALUE;
                                }
                                decorView.measure(View.MeasureSpec.makeMeasureSpec(i6, i2), View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31));
                                attributes.gravity = 49;
                                attributes.y = Math.max(0, (max - decorView.getMeasuredHeight()) / 2);
                                window.setAttributes(attributes);
                            }
                            dfVar.show();
                            View d = dfVar.d(-1);
                            if ((d instanceof TextView) && !TextUtils.isEmpty(l72Var.H0)) {
                                j72Var.addTextChangedListener(new k72(j72Var, (TextView) d));
                                break;
                            }
                        }
                    } else {
                        l72Var.postDelayed(l72Var.c1, 32L);
                        break;
                    }
                }
                break;
            case 8:
                hb2 hb2Var = (hb2) this.c;
                dl.I(hb2Var.d.n1.getParentActivity(), this.b, new xef((Object) hb2Var, (byte) 20), hb2Var.c);
                break;
            case 9:
                an.h3(new be2((hw0) this.c, t9h.b(t9h.c(this.b)), (byte) 14));
                break;
            case 10:
                ht2 ht2Var = (ht2) this.c;
                wp7.w1(ht2Var.a).d3(this.b, ht2Var.n1, true, false, new ws2(ht2Var, (byte) 1));
                break;
            case 11:
                pt2 pt2Var = (pt2) this.c;
                long j6 = this.b;
                pt2Var.i = null;
                pt2Var.g.l(j6);
                pt2Var.l++;
                pt2Var.a();
                ot2 ot2Var = pt2Var.h;
                if (ot2Var != null) {
                    ot2Var.T();
                    break;
                }
                break;
            case 12:
                ((wm3) this.c).s.g0(this.b, false);
                break;
            case 13:
                yp3 yp3Var = (yp3) this.c;
                long j7 = this.b;
                yp3Var.c5(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ls7.a(j7, 0L));
                yp3Var.H2.s(yp3Var, arrayList, null, false, yp3Var.O2, yp3Var.P2, yp3Var.Q2, null);
                break;
            case 14:
                eea eeaVar = (eea) this.c;
                long j8 = this.b;
                eeaVar.getClass();
                try {
                    ms7.b0(eeaVar.w0).b.executeFast("DELETE FROM search_recent WHERE did = " + j8).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 15:
                vz4 vz4Var = (vz4) this.c;
                long j9 = this.b;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    vz4Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j9));
                    break;
                }
                break;
            case 16:
                ((nl5) this.c).a1(this.b, false);
                break;
            case 17:
                ((GroupCallMessagesController) this.c).lambda$pushMessageToList$7(this.b);
                break;
            case 18:
                ((bj6) this.c).presentFragment(qx1.ra(this.b));
                break;
            case 19:
                jq6 jq6Var = (jq6) this.c;
                long j10 = this.b;
                ArrayList arrayList2 = jq6Var.b;
                dv6 dv6Var = jq6Var.a;
                iq6 iq6Var = (iq6) dv6Var.f(j10);
                dv6Var.l(j10);
                if (iq6Var != null) {
                    s3d s3dVar = new s3d();
                    s3dVar.peer = jq6Var.getMessagesController().n1(iq6Var.a);
                    s3dVar.id = iq6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    s3dVar.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    jq6Var.getConnectionsManager().sendRequest(s3dVar, new bq6(jq6Var, (byte) 1));
                    arrayList2.remove(iq6Var);
                    jq6Var.l(iq6Var, 1);
                    an.h3(new eq6(jq6Var, iq6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        jq6Var.r(true);
                        break;
                    }
                }
                break;
            case 20:
                ls1 ls1Var = (ls1) this.c;
                long j11 = this.b;
                qx1 qx1Var = ls1Var.f;
                qx1Var.T5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j11);
                if (j11 == qx1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                qx1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 21:
                ((o08) this.c).a(Long.valueOf(this.b));
                break;
            case 22:
                long j12 = this.b;
                cn7 cn7Var = (cn7) this.c;
                e88.b.add(Long.valueOf(j12));
                e88.j(j12, 60000L);
                cn7Var.run();
                p51 Q2 = e88.h().Q(R.raw.contact_check, 36, oo6.M0(2131749408, null));
                Q2.u = true;
                Q2.j();
                break;
            case 23:
                ((al8) this.c).a.U(this.b <= 0);
                break;
            case 24:
                an.i3((rl8) this.c, Math.max(0L, 500 - (System.currentTimeMillis() - this.b)));
                break;
            case 25:
                kt8 kt8Var = (kt8) this.c;
                long j13 = this.b;
                kt8Var.getClass();
                kt8Var.h("seekTo(" + Math.round(j13 / 1000.0f) + ", true);");
                an.i3(new gt8(kt8Var, (byte) 1), 100L);
                break;
            case 26:
                lu8 lu8Var = (lu8) this.c;
                long j14 = this.b;
                w25 w25Var = qu8.b;
                if (lu8Var != null) {
                    w25Var.put(Long.valueOf(j14), lu8Var);
                }
                if (w25Var.get(Long.valueOf(j14)) == null) {
                    qu8.c.put(Long.valueOf(j14), Boolean.TRUE);
                }
                qu8.e.remove(Long.valueOf(j14));
                ArrayList arrayList3 = (ArrayList) qu8.d.remove(Long.valueOf(j14));
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList3.get(i7);
                        i7++;
                        ((Runnable) obj).run();
                    }
                    break;
                }
                break;
            case 27:
                kz8 kz8Var = (kz8) this.c;
                long j15 = this.b;
                Activity v0 = an.v0();
                e T3 = LaunchActivity.T();
                if (!PhotoViewer.s0().W0()) {
                    if (T3 != null) {
                        if (!T3.hasShownSheet()) {
                            bqdVar = T3.getResourceProvider();
                        }
                    }
                    new mhb(v0, bqdVar, j15, 15, "", new hz8(kz8Var, (byte) 0), 0L).show();
                    break;
                }
                bqdVar = new ta3();
                new mhb(v0, bqdVar, j15, 15, "", new hz8(kz8Var, (byte) 0), 0L).show();
            case 28:
                fx9 fx9Var = (fx9) this.c;
                dl.I(fx9Var.getParentActivity(), this.b, new d79(fx9Var, b), fx9Var.getResourceProvider());
                break;
            default:
                y5a y5aVar = (y5a) this.c;
                long j16 = this.b;
                if (y5aVar.l0 == 4) {
                    y5aVar.W = j16;
                    long min = Math.min(y5aVar.t, j16);
                    y5aVar.N = min;
                    y5aVar.S = 0L;
                    y5aVar.T = min;
                    y5aVar.b.setSurfaceTextureListener(null);
                    y5aVar.b.setTransform(y5aVar.h);
                    cd4 cd4Var = new cd4(y5aVar.a);
                    int i8 = cke.s0;
                    cd4Var.b();
                    sd4 a = cd4Var.a();
                    y5aVar.e0 = a;
                    a.v1(y5aVar.b);
                    if (y5aVar.n == null) {
                        c = null;
                    } else {
                        int j17 = y5aVar.c0.j();
                        int i9 = y5aVar.c0.i();
                        c = h6a.c(y5aVar.n.b(j17, i9), j17, i9, 90000);
                    }
                    boolean z = c != null;
                    y5aVar.j0 = z;
                    if (z) {
                        y5aVar.e0.r1(Collections.singletonList(new e4a(c, 0L, false)));
                    }
                    sd4 sd4Var = y5aVar.e0;
                    Uri fromFile = Uri.fromFile(y5aVar.d0);
                    l57 l57Var = new l57();
                    o57 o57Var = new o57();
                    List list = Collections.EMPTY_LIST;
                    uv4 uv4Var = r06.b;
                    up9 up9Var = up9.e;
                    q57 q57Var = new q57();
                    t57 t57Var = t57.d;
                    v2h.q(o57Var.b == null || o57Var.a != null);
                    if (fromFile != null) {
                        c2 = 2;
                        s57Var = new s57(fromFile, null, o57Var.a != null ? new p57(o57Var) : null, null, list, null, up9Var, -9223372036854775807L);
                    } else {
                        c2 = 2;
                        s57Var = null;
                    }
                    sd4Var.q0(new x57("", new n57(l57Var), s57Var, new r57(q57Var), f67.M, t57Var));
                    y5aVar.e0.n0(0);
                    y5aVar.e0.R(1.0f);
                    y5aVar.e0.y(y5aVar.k0);
                    y5aVar.e0.d();
                    y5aVar.e0.l1(y5aVar.S);
                    y5aVar.o.b("preview player prepared: durationMs=" + y5aVar.N + ", trim=" + y5aVar.S + ".." + y5aVar.T);
                    y5aVar.F(5);
                    gk3 gk3Var = y5aVar.d;
                    long j18 = y5aVar.N;
                    long j19 = y5aVar.S;
                    long j20 = y5aVar.T;
                    s sVar = (s) gk3Var.b;
                    sVar.S0 = false;
                    sVar.R0 = false;
                    sVar.Q0 = false;
                    sVar.y.setProgress(j18 / 60000.0f);
                    s sVar2 = (s) gk3Var.b;
                    sVar2.m0 = false;
                    sVar2.N.setAlpha(0.0f);
                    s sVar3 = (s) gk3Var.b;
                    if (sVar3.e0 == null) {
                        y5a y5aVar2 = sVar3.V;
                        if (y5aVar2 == null) {
                            file = null;
                        } else {
                            y5a.E();
                            file = y5aVar2.d0;
                        }
                        if (file != null) {
                            s sVar4 = (s) gk3Var.b;
                            sVar4.d0 = sVar4.o(file, j18, null);
                            s sVar5 = (s) gk3Var.b;
                            die dieVar = sVar5.d0;
                            dieVar.a = j19 > 0 ? j19 : -1L;
                            dieVar.b = j20 < j18 ? j20 : -1L;
                            q28 f = q28.f(sVar5.n);
                            Integer valueOf = Integer.valueOf(((s) gk3Var.b).r);
                            die dieVar2 = ((s) gk3Var.b).d0;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList n = ((s) gk3Var.b).V.n(j18);
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[1] = dieVar2;
                            objArr[c2] = absolutePath;
                            objArr[3] = n;
                            f.k(q28.t2, objArr);
                            float max2 = Math.max(1L, j18);
                            float f2 = j19 / max2;
                            float f3 = j20 / max2;
                            n36 n36Var = ((s) gk3Var.b).b;
                            if (n36Var != null && (du1Var = ((ao1) n36Var).b.e0) != null && (zz1Var = du1Var.j1) != null) {
                                float max3 = Math.max(0.0f, Math.min(1.0f, f2));
                                zz1Var.b = max3;
                                zz1Var.c = Math.max(max3, Math.min(1.0f, f3));
                                zz1Var.invalidate();
                            }
                        }
                    }
                    y5aVar.z();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hv(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
