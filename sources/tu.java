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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tu(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        xx9 c;
        char c2;
        iz6 iz6Var;
        File file;
        rs1 rs1Var;
        fy1 fy1Var;
        byte b = 15;
        wie wieVar = null;
        switch (this.a) {
            case 0:
                ay ayVar = (ay) this.c;
                long j = this.b;
                if (ayVar != null) {
                    ayVar.a(true);
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new yv1(ss6.k(j, "user_id")));
                    break;
                }
                break;
            case 1:
                n40 n40Var = (n40) this.c;
                long j2 = this.b;
                j50 j50Var = (j50) n40Var.c;
                if (j2 == j50Var.o && (i = j50Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    j50Var.w = false;
                    j50Var.u(3);
                    j50Var.i.removeCallbacks(j50Var.D);
                    j50Var.h.b("recording started: retainedDurationMs=" + j50.t(j50Var.p));
                    break;
                }
                break;
            case 2:
                v37 v37Var = (v37) this.c;
                long j3 = this.b;
                q50 q50Var = (q50) v37Var.c;
                String str = t7f.a;
                ic3 ic3Var = ((y94) q50Var).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1010, new hc3(U, j3));
                break;
            case 3:
                ((iw0) this.c).presentFragment(yv1.ra(this.b));
                break;
            case 4:
                ((u01) this.c).a(this.b);
                break;
            case 5:
                s81 s81Var = (s81) this.c;
                long j4 = this.b;
                s81Var.getClass();
                n41 Q = u41.b0(s81Var).Q(R.raw.ic_delete, 36, ki6.a0(null, null, 2131752588, nm.j0(j4, false, false)));
                Q.s = false;
                Q.j();
                break;
            case 6:
                ((nz1) this.c).presentFragment(yv1.ra(this.b));
                break;
            case 7:
                byte b2 = 3;
                m52 m52Var = (m52) this.c;
                long j5 = this.b;
                v22 v22Var = m52Var.d;
                if (m52Var.c0 || !m52Var.Z0 || !m52Var.isShown()) {
                    m52Var.c1 = null;
                    break;
                } else {
                    f22 f22Var = v22Var.B2;
                    e eVar = v22Var.n1;
                    if ((f22Var.J() > nm.M(20.0f) && !m52Var.P0 && !m52Var.Y0) || SystemClock.uptimeMillis() >= j5) {
                        m52Var.c1 = null;
                        wie wieVar2 = m52Var.c;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? m52Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, context);
                            alertDialog$Builder.a.V = ki6.M0(2131742649, null);
                            k52 k52Var = new k52(m52Var, context);
                            k52Var.setTextSize(1, 18.0f);
                            cke.X(k52Var, aje.d5, wieVar2);
                            cke.D(k52Var, aje.n5, wieVar2);
                            k52Var.setHint(ki6.M0(2131742612, null));
                            k52Var.setText(m52Var.H0);
                            k52Var.setSelection(k52Var.length());
                            k52Var.setInputType(147457);
                            k52Var.setMaxLines(5);
                            k52Var.setImeOptions(6);
                            cke.F(k52Var, aje.e6, aje.f6, aje.j7, wieVar2);
                            k52Var.setBackground(null);
                            k52Var.setPadding(0, nm.M(10.0f), nm.M(48.0f), nm.M(10.0f));
                            ni2 ni2Var = new ni2(1, wieVar2, context);
                            int i3 = aje.c6;
                            wu9 d0 = aje.d0(aje.u0(i3, wieVar2), 7, nm.M(12.0f));
                            yje M = cke.M(i3);
                            ni2Var.setBackground(d0);
                            cke.j(ni2Var, d0, null, M, wieVar2);
                            ni2Var.e(ki6.M0(2131742519, null), "", !m52Var.I0 || m52Var.getPublicKey() == null, false, false);
                            ni2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (ki6.a0 ? 5 : 3) | 16;
                            ni2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            ni2Var.setPadding(ki6.a0 ? nm.M(4.0f) : 0, nm.M(12.0f), ki6.a0 ? 0 : nm.M(4.0f), nm.M(12.0f));
                            ni2Var.setEnabled(m52Var.getPublicKey() != null);
                            ni2Var.setOnClickListener(new aj(ni2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(k52Var, nqh.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(ni2Var, nqh.t(-1, -2, 83, 8, 0, 8, 0));
                            alertDialog$Builder.a.K = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            alertDialog$Builder.a.a = nm.M(292.0f);
                            alertDialog$Builder.g(ki6.M0(2131752532, null), new zx1((byte) 9));
                            alertDialog$Builder.j(ki6.M0(2131754479, null), new ag((Object) m52Var, (Object) k52Var, (Object) ni2Var, (byte) 22));
                            ze zeVar = alertDialog$Builder.a;
                            m52Var.h1 = zeVar;
                            zeVar.n0 = false;
                            zeVar.setOnShowListener(new ci(k52Var, b2));
                            zeVar.setOnDismissListener(new n1(m52Var, b));
                            zeVar.create();
                            Window window = zeVar.getWindow();
                            int i4 = v22Var.j0;
                            int i5 = v22Var.k0;
                            wz wzVar = v22Var.W;
                            int max = (i5 - wzVar.c) - Math.max(wzVar.g, wzVar.e);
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
                            zeVar.show();
                            View d = zeVar.d(-1);
                            if ((d instanceof TextView) && !TextUtils.isEmpty(m52Var.H0)) {
                                k52Var.addTextChangedListener(new l52(k52Var, (TextView) d));
                                break;
                            }
                        }
                    } else {
                        m52Var.postDelayed(m52Var.c1, 32L);
                        break;
                    }
                }
                break;
            case 8:
                h92 h92Var = (h92) this.c;
                qk.I(h92Var.d.n1.getParentActivity(), this.b, new u6g(h92Var), h92Var.c);
                break;
            case 9:
                nm.h3(new zb2((hv0) this.c, n2i.b(n2i.c(this.b)), (byte) 14));
                break;
            case 10:
                tq2 tq2Var = (tq2) this.c;
                gj7.w1(tq2Var.a).d3(this.b, tq2Var.n1, true, false, new iq2(tq2Var, (byte) 1));
                break;
            case 11:
                br2 br2Var = (br2) this.c;
                long j6 = this.b;
                br2Var.i = null;
                br2Var.g.l(j6);
                br2Var.l++;
                br2Var.a();
                ar2 ar2Var = br2Var.h;
                if (ar2Var != null) {
                    ar2Var.O();
                    break;
                }
                break;
            case 12:
                ((zj3) this.c).s.g0(this.b, false);
                break;
            case 13:
                zm3 zm3Var = (zm3) this.c;
                long j7 = this.b;
                zm3Var.c5(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(wl7.a(j7, 0L));
                zm3Var.H2.t(zm3Var, arrayList, null, false, zm3Var.O2, zm3Var.P2, zm3Var.Q2, null);
                break;
            case 14:
                i5a i5aVar = (i5a) this.c;
                long j8 = this.b;
                i5aVar.getClass();
                try {
                    xl7.b0(i5aVar.w0).b.executeFast("DELETE FROM search_recent WHERE did = " + j8).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 15:
                wv4 wv4Var = (wv4) this.c;
                long j9 = this.b;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    wv4Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j9));
                    break;
                }
                break;
            case 16:
                ((mg5) this.c).a1(this.b, false);
                break;
            case 17:
                ((GroupCallMessagesController) this.c).lambda$pushMessageToList$7(this.b);
                break;
            case 18:
                ((iw0) this.c).presentFragment(yv1.ra(this.b));
                break;
            case 19:
                ek6 ek6Var = (ek6) this.c;
                long j10 = this.b;
                ArrayList arrayList2 = ek6Var.b;
                xo6 xo6Var = ek6Var.a;
                dk6 dk6Var = (dk6) xo6Var.f(j10);
                xo6Var.l(j10);
                if (dk6Var != null) {
                    cxd cxdVar = new cxd();
                    cxdVar.peer = ek6Var.getMessagesController().n1(dk6Var.a);
                    cxdVar.id = dk6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    cxdVar.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new g4c((byte) 1);
                    ek6Var.getConnectionsManager().sendRequest(cxdVar, new wj6(ek6Var, (byte) 1));
                    arrayList2.remove(dk6Var);
                    ek6Var.l(dk6Var, 1);
                    nm.h3(new zj6(ek6Var, dk6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        ek6Var.r(true);
                        break;
                    }
                }
                break;
            case 20:
                br1 br1Var = (br1) this.c;
                long j11 = this.b;
                yv1 yv1Var = br1Var.f;
                yv1Var.T5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j11);
                if (j11 == yv1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                yv1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 21:
                ((wt7) this.c).a(Long.valueOf(this.b));
                break;
            case 22:
                long j12 = this.b;
                jg7 jg7Var = (jg7) this.c;
                l18.b.add(Long.valueOf(j12));
                l18.j(j12, 60000L);
                jg7Var.run();
                n41 Q2 = l18.h().Q(R.raw.contact_check, 36, ki6.M0(2131749408, null));
                Q2.u = true;
                Q2.j();
                break;
            case 23:
                ((wd8) this.c).a.U(this.b <= 0);
                break;
            case 24:
                nm.i3((ne8) this.c, Math.max(0L, 500 - (System.currentTimeMillis() - this.b)));
                break;
            case 25:
                zl8 zl8Var = (zl8) this.c;
                long j13 = this.b;
                zl8Var.getClass();
                zl8Var.g("seekTo(" + Math.round(j13 / 1000.0f) + ", true);");
                nm.i3(new vl8(zl8Var, (byte) 1), 100L);
                break;
            case 26:
                bn8 bn8Var = (bn8) this.c;
                long j14 = this.b;
                xy4 xy4Var = gn8.b;
                if (bn8Var != null) {
                    xy4Var.put(Long.valueOf(j14), bn8Var);
                }
                if (xy4Var.get(Long.valueOf(j14)) == null) {
                    gn8.c.put(Long.valueOf(j14), Boolean.TRUE);
                }
                gn8.e.remove(Long.valueOf(j14));
                ArrayList arrayList3 = (ArrayList) gn8.d.remove(Long.valueOf(j14));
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
                zr8 zr8Var = (zr8) this.c;
                long j15 = this.b;
                Activity v0 = nm.v0();
                e T3 = LaunchActivity.T();
                if (!PhotoViewer.s0().W0()) {
                    if (T3 != null) {
                        if (!T3.hasShownSheet()) {
                            wieVar = T3.getResourceProvider();
                        }
                    }
                    new h7b(v0, wieVar, j15, 15, "", new wr8(zr8Var, (byte) 0), 0L).show();
                    break;
                }
                wieVar = new x73();
                new h7b(v0, wieVar, j15, 15, "", new wr8(zr8Var, (byte) 0), 0L).show();
            case 28:
                xo9 xo9Var = (xo9) this.c;
                qk.I(xo9Var.getParentActivity(), this.b, new f98(xo9Var, b), xo9Var.getResourceProvider());
                break;
            default:
                ox9 ox9Var = (ox9) this.c;
                long j16 = this.b;
                if (ox9Var.l0 == 4) {
                    ox9Var.W = j16;
                    long min = Math.min(ox9Var.t, j16);
                    ox9Var.N = min;
                    ox9Var.S = 0L;
                    ox9Var.T = min;
                    ox9Var.b.setSurfaceTextureListener(null);
                    ox9Var.b.setTransform(ox9Var.h);
                    o94 o94Var = new o94(ox9Var.a);
                    int i8 = ccf.s0;
                    o94Var.b();
                    ea4 a = o94Var.a();
                    ox9Var.e0 = a;
                    a.v1(ox9Var.b);
                    if (ox9Var.n == null) {
                        c = null;
                    } else {
                        int j17 = ox9Var.c0.j();
                        int i9 = ox9Var.c0.i();
                        c = xx9.c(ox9Var.n.b(j17, i9), j17, i9, 90000);
                    }
                    boolean z = c != null;
                    ox9Var.j0 = z;
                    if (z) {
                        ox9Var.e0.r1(Collections.singletonList(new vv9(c, 0L, false)));
                    }
                    ea4 ea4Var = ox9Var.e0;
                    Uri fromFile = Uri.fromFile(ox9Var.d0);
                    bz6 bz6Var = new bz6();
                    ez6 ez6Var = new ez6();
                    List list = Collections.EMPTY_LIST;
                    xr4 xr4Var = dv5.b;
                    oh9 oh9Var = oh9.e;
                    gz6 gz6Var = new gz6();
                    jz6 jz6Var = jz6.d;
                    evh.q(ez6Var.b == null || ez6Var.a != null);
                    if (fromFile != null) {
                        c2 = 2;
                        iz6Var = new iz6(fromFile, null, ez6Var.a != null ? new fz6(ez6Var) : null, null, list, null, oh9Var, -9223372036854775807L);
                    } else {
                        c2 = 2;
                        iz6Var = null;
                    }
                    ea4Var.q0(new nz6("", new dz6(bz6Var), iz6Var, new hz6(gz6Var), vz6.M, jz6Var));
                    ox9Var.e0.n0(0);
                    ox9Var.e0.R(1.0f);
                    ox9Var.e0.y(ox9Var.k0);
                    ox9Var.e0.a();
                    ox9Var.e0.l1(ox9Var.S);
                    ox9Var.o.b("preview player prepared: durationMs=" + ox9Var.N + ", trim=" + ox9Var.S + ".." + ox9Var.T);
                    ox9Var.F(5);
                    mk4 mk4Var = ox9Var.d;
                    long j18 = ox9Var.N;
                    long j19 = ox9Var.S;
                    long j20 = ox9Var.T;
                    s sVar = (s) mk4Var.a;
                    sVar.S0 = false;
                    sVar.R0 = false;
                    sVar.Q0 = false;
                    sVar.y.setProgress(j18 / 60000.0f);
                    s sVar2 = (s) mk4Var.a;
                    sVar2.m0 = false;
                    sVar2.N.setAlpha(0.0f);
                    s sVar3 = (s) mk4Var.a;
                    if (sVar3.e0 == null) {
                        ox9 ox9Var2 = sVar3.V;
                        if (ox9Var2 == null) {
                            file = null;
                        } else {
                            ox9.E();
                            file = ox9Var2.d0;
                        }
                        if (file != null) {
                            s sVar4 = (s) mk4Var.a;
                            sVar4.d0 = sVar4.o(file, j18, null);
                            s sVar5 = (s) mk4Var.a;
                            daf dafVar = sVar5.d0;
                            dafVar.a = j19 > 0 ? j19 : -1L;
                            dafVar.b = j20 < j18 ? j20 : -1L;
                            yv7 f = yv7.f(sVar5.n);
                            Integer valueOf = Integer.valueOf(((s) mk4Var.a).r);
                            daf dafVar2 = ((s) mk4Var.a).d0;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList n = ((s) mk4Var.a).V.n(j18);
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[1] = dafVar2;
                            objArr[c2] = absolutePath;
                            objArr[3] = n;
                            f.k(yv7.t2, objArr);
                            float max2 = Math.max(1L, j18);
                            float f2 = j19 / max2;
                            float f3 = j20 / max2;
                            by5 by5Var = ((s) mk4Var.a).b;
                            if (by5Var != null && (rs1Var = ((qm1) by5Var).b.e0) != null && (fy1Var = rs1Var.j1) != null) {
                                float max3 = Math.max(0.0f, Math.min(1.0f, f2));
                                fy1Var.b = max3;
                                fy1Var.c = Math.max(max3, Math.min(1.0f, f3));
                                fy1Var.invalidate();
                            }
                        }
                    }
                    ox9Var.z();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
