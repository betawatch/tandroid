// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hu(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        byte b2 = 7;
        yxb yxbVar = null;
        int i3 = 0;
        byte b3 = 1;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                px pxVar = (px) obj;
                if (pxVar != null) {
                    pxVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new gw1(d37.k(j, "user_id")));
                    break;
                }
                break;
            case 1:
                q40 q40Var = (q40) ((t30) obj).c;
                if (j == q40Var.o && (i = q40Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    q40Var.w = false;
                    q40Var.u(3);
                    q40Var.i.removeCallbacks(q40Var.D);
                    q40Var.h.b("recording started: retainedDurationMs=" + q40.t(q40Var.p));
                    break;
                }
                break;
            case 2:
                x40 x40Var = (x40) ((vj2) obj).c;
                String str = nmc.a;
                zc3 zc3Var = ((l94) x40Var).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1010, new yc3(U, j));
                break;
            case 3:
                ((aw0) obj).presentFragment(gw1.da(j));
                break;
            case 4:
                ((m01) obj).a(j);
                break;
            case 5:
                l81 l81Var = (l81) obj;
                l81Var.getClass();
                e41 Q = m41.b0(l81Var).Q(R.raw.ic_delete, 36, hi6.a0(null, null, 2131752620, bm.j0(j, false, false)));
                Q.s = false;
                Q.j();
                break;
            case 6:
                ((sz1) obj).presentFragment(gw1.da(j));
                break;
            case 7:
                u52 u52Var = (u52) obj;
                b32 b32Var = u52Var.d;
                if (u52Var.W || !u52Var.W0 || !u52Var.isShown()) {
                    u52Var.Z0 = null;
                    break;
                } else {
                    k22 k22Var = b32Var.y2;
                    e eVar = b32Var.k1;
                    if ((k22Var.J() > bm.M(20.0f) && !u52Var.M0 && !u52Var.V0) || SystemClock.uptimeMillis() >= j) {
                        u52Var.Z0 = null;
                        yxb yxbVar2 = u52Var.c;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? u52Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar2, context);
                            String M0 = hi6.M0(2131742758, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            s52 s52Var = new s52(u52Var, context);
                            s52Var.setTextSize(1, 18.0f);
                            ezb.X(s52Var, cyb.d5, yxbVar2);
                            ezb.D(s52Var, cyb.n5, yxbVar2);
                            s52Var.setHint(hi6.M0(2131742722, null));
                            s52Var.setText(u52Var.E0);
                            s52Var.setSelection(s52Var.length());
                            s52Var.setInputType(147457);
                            s52Var.setMaxLines(5);
                            s52Var.setImeOptions(6);
                            ezb.F(s52Var, cyb.e6, cyb.f6, cyb.j7, yxbVar2);
                            s52Var.setBackground(null);
                            s52Var.setPadding(0, bm.M(10.0f), bm.M(48.0f), bm.M(10.0f));
                            dj2 dj2Var = new dj2(1, yxbVar2, context);
                            int i4 = cyb.c6;
                            wv9 c0 = cyb.c0(cyb.u0(i4, yxbVar2), 7, bm.M(12.0f));
                            azb M = ezb.M(i4);
                            dj2Var.setBackground(c0);
                            ezb.j(dj2Var, c0, null, M, yxbVar2);
                            dj2Var.e(hi6.M0(2131742629, null), "", !u52Var.F0 || u52Var.getPublicKey() == null, false, false);
                            dj2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (hi6.a0 ? 5 : 3) | 16;
                            dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            dj2Var.setPadding(hi6.a0 ? bm.M(4.0f) : 0, bm.M(12.0f), hi6.a0 ? 0 : bm.M(4.0f), bm.M(12.0f));
                            dj2Var.setEnabled(u52Var.getPublicKey() != null);
                            dj2Var.setOnClickListener(new le(dj2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(s52Var, h3f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(dj2Var, h3f.t(-1, -2, 83, 8, 0, 8, 0));
                            deVar.H = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            deVar.a = bm.M(292.0f);
                            alertDialog$Builder.g(hi6.M0(2131752564, null), new p32((byte) 6));
                            alertDialog$Builder.j(hi6.M0(2131754479, null), new cf((Object) u52Var, (Object) s52Var, (Object) dj2Var, (byte) 22));
                            u52Var.e1 = deVar;
                            deVar.k0 = false;
                            deVar.setOnShowListener(new ch(s52Var, (byte) 3));
                            deVar.setOnDismissListener(new o1(u52Var, (byte) 15));
                            deVar.create();
                            Window window = deVar.getWindow();
                            int i5 = b32Var.g0;
                            int i6 = b32Var.h0;
                            gz gzVar = b32Var.T;
                            int max = (i6 - gzVar.c) - Math.max(gzVar.g, gzVar.e);
                            if (window != null && i5 > 0 && max > 0) {
                                WindowManager.LayoutParams attributes = window.getAttributes();
                                View decorView = window.getDecorView();
                                int i7 = attributes.width;
                                if (i7 > 0) {
                                    i2 = TLObject.FLAG_30;
                                } else {
                                    i7 = i5;
                                    i2 = Integer.MIN_VALUE;
                                }
                                decorView.measure(View.MeasureSpec.makeMeasureSpec(i7, i2), View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31));
                                attributes.gravity = 49;
                                attributes.y = Math.max(0, (max - decorView.getMeasuredHeight()) / 2);
                                window.setAttributes(attributes);
                            }
                            deVar.show();
                            View d = deVar.d(-1);
                            if ((d instanceof TextView) && !TextUtils.isEmpty(u52Var.E0)) {
                                s52Var.addTextChangedListener(new t52(s52Var, (TextView) d));
                                break;
                            }
                        }
                    } else {
                        u52Var.postDelayed(u52Var.Z0, 32L);
                        break;
                    }
                }
                break;
            case 8:
                q92 q92Var = (q92) obj;
                dk.I(q92Var.d.k1.getParentActivity(), j, new pv2(q92Var), q92Var.c);
                break;
            case 9:
                bm.f3(new kc2((zu0) obj, gef.b(gef.c(j)), (byte) 12));
                break;
            case 10:
                ir2 ir2Var = (ir2) obj;
                lj7.s1(ir2Var.a).Z2(this.b, ir2Var.k1, true, false, new wq2(ir2Var, b3));
                break;
            case 11:
                qr2 qr2Var = (qr2) obj;
                qr2Var.i = null;
                qr2Var.g.l(j);
                qr2Var.l++;
                qr2Var.a();
                pr2 pr2Var = qr2Var.h;
                if (pr2Var != null) {
                    pr2Var.Y0();
                    break;
                }
                break;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                break;
            case 13:
                ((lj3) obj).s.g0(j, false);
                break;
            case 14:
                om3 om3Var = (om3) obj;
                om3Var.V4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(yl7.a(j, 0L));
                om3Var.E2.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, null);
                break;
            case 15:
                c6a c6aVar = (c6a) obj;
                c6aVar.getClass();
                try {
                    zl7.a0(c6aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 16:
                ((uf5) obj).Z0(j, false);
                break;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                break;
            case 18:
                ((tc6) obj).presentFragment(gw1.da(j));
                break;
            case 19:
                bk6 bk6Var = (bk6) obj;
                ArrayList arrayList2 = bk6Var.b;
                to6 to6Var = bk6Var.a;
                ak6 ak6Var = (ak6) to6Var.f(j);
                to6Var.l(j);
                if (ak6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = bk6Var.getMessagesController().j1(ak6Var.a);
                    tL_messages_editMessage.id = ak6Var.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    bk6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new tj6(bk6Var, b3));
                    arrayList2.remove(ak6Var);
                    bk6Var.l(ak6Var, 1);
                    bm.f3(new wj6(bk6Var, ak6Var, r9 ? (byte) 1 : (byte) 0));
                    if (arrayList2.isEmpty()) {
                        bk6Var.r(true);
                        break;
                    }
                }
                break;
            case 20:
                gw1 gw1Var = ((wq1) obj).f;
                gw1Var.L5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == gw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                gw1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 21:
                ((qt7) obj).a(Long.valueOf(j));
                break;
            case 22:
                d18.b.add(Long.valueOf(j));
                d18.j(j, 60000L);
                ((fj7) obj).run();
                e41 Q2 = d18.h().Q(R.raw.contact_check, 36, hi6.M0(2131749475, null));
                Q2.u = true;
                Q2.j();
                break;
            case 23:
                ((yd8) obj).a.U(j <= 0);
                break;
            case 24:
                bm.g3((qe8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                break;
            case 25:
                jm8 jm8Var = (jm8) obj;
                jm8Var.getClass();
                jm8Var.h("seekTo(" + Math.round(j / 1000.0f) + ", true);");
                bm.g3(new fm8(jm8Var, (byte) 1), 100L);
                break;
            case 26:
                kn8 kn8Var = (kn8) obj;
                vx4 vx4Var = pn8.b;
                if (kn8Var != null) {
                    vx4Var.put(Long.valueOf(j), kn8Var);
                }
                if (vx4Var.get(Long.valueOf(j)) == null) {
                    pn8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                pn8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) pn8.d.remove(Long.valueOf(j));
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i3 < size) {
                        Object obj2 = arrayList3.get(i3);
                        i3++;
                        ((Runnable) obj2).run();
                    }
                    break;
                }
                break;
            case 27:
                gs8 gs8Var = (gs8) obj;
                Activity v0 = bm.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            yxbVar = S2.getResourceProvider();
                        }
                    }
                    new y8b(v0, yxbVar, this.b, 15, "", new ds8(gs8Var, (byte) 0), 0L).show();
                    break;
                }
                yxbVar = new s83();
                new y8b(v0, yxbVar, this.b, 15, "", new ds8(gs8Var, (byte) 0), 0L).show();
            case 28:
                tp9 tp9Var = (tp9) obj;
                dk.I(tp9Var.getParentActivity(), j, new iv8(tp9Var, b2), tp9Var.getResourceProvider());
                break;
            default:
                rba rbaVar = (rba) obj;
                HashSet hashSet = rbaVar.V1;
                hashSet.remove(Long.valueOf(j));
                rbaVar.P1.b(true, hashSet, new mba(rbaVar, (byte) 4), null);
                rbaVar.d1(true, false);
                break;
        }
    }

    public /* synthetic */ hu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
