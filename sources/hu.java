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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        ayb aybVar = null;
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
                    S.presentFragment(new gw1(e37.k(j, "user_id")));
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
                String str = pmc.a;
                zc3 zc3Var = ((m94) x40Var).a.s;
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
                e41 Q = m41.b0(l81Var).Q(R.raw.ic_delete, 36, ii6.a0(null, null, 2131752620, bm.j0(j, false, false)));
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
                        ayb aybVar2 = u52Var.c;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? u52Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar2, context);
                            String M0 = ii6.M0(2131742758, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            s52 s52Var = new s52(u52Var, context);
                            s52Var.setTextSize(1, 18.0f);
                            gzb.X(s52Var, eyb.d5, aybVar2);
                            gzb.D(s52Var, eyb.n5, aybVar2);
                            s52Var.setHint(ii6.M0(2131742722, null));
                            s52Var.setText(u52Var.E0);
                            s52Var.setSelection(s52Var.length());
                            s52Var.setInputType(147457);
                            s52Var.setMaxLines(5);
                            s52Var.setImeOptions(6);
                            gzb.F(s52Var, eyb.e6, eyb.f6, eyb.j7, aybVar2);
                            s52Var.setBackground(null);
                            s52Var.setPadding(0, bm.M(10.0f), bm.M(48.0f), bm.M(10.0f));
                            dj2 dj2Var = new dj2(1, aybVar2, context);
                            int i4 = eyb.c6;
                            xv9 c0 = eyb.c0(eyb.u0(i4, aybVar2), 7, bm.M(12.0f));
                            czb M = gzb.M(i4);
                            dj2Var.setBackground(c0);
                            gzb.j(dj2Var, c0, null, M, aybVar2);
                            dj2Var.e(ii6.M0(2131742629, null), "", !u52Var.F0 || u52Var.getPublicKey() == null, false, false);
                            dj2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (ii6.a0 ? 5 : 3) | 16;
                            dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            dj2Var.setPadding(ii6.a0 ? bm.M(4.0f) : 0, bm.M(12.0f), ii6.a0 ? 0 : bm.M(4.0f), bm.M(12.0f));
                            dj2Var.setEnabled(u52Var.getPublicKey() != null);
                            dj2Var.setOnClickListener(new le(dj2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(s52Var, j3f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(dj2Var, j3f.t(-1, -2, 83, 8, 0, 8, 0));
                            deVar.H = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            deVar.a = bm.M(292.0f);
                            alertDialog$Builder.g(ii6.M0(2131752564, null), new p32((byte) 6));
                            alertDialog$Builder.j(ii6.M0(2131754479, null), new cf((Object) u52Var, (Object) s52Var, (Object) dj2Var, (byte) 22));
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
                bm.f3(new kc2((zu0) obj, ief.b(ief.c(j)), (byte) 12));
                break;
            case 10:
                ir2 ir2Var = (ir2) obj;
                mj7.s1(ir2Var.a).Z2(this.b, ir2Var.k1, true, false, new wq2(ir2Var, b3));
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
                arrayList.add(zl7.a(j, 0L));
                om3Var.E2.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, null);
                break;
            case 15:
                d6a d6aVar = (d6a) obj;
                d6aVar.getClass();
                try {
                    am7.a0(d6aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 16:
                ((vf5) obj).Z0(j, false);
                break;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                break;
            case 18:
                ((uc6) obj).presentFragment(gw1.da(j));
                break;
            case 19:
                ck6 ck6Var = (ck6) obj;
                ArrayList arrayList2 = ck6Var.b;
                uo6 uo6Var = ck6Var.a;
                bk6 bk6Var = (bk6) uo6Var.f(j);
                uo6Var.l(j);
                if (bk6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = ck6Var.getMessagesController().j1(bk6Var.a);
                    tL_messages_editMessage.id = bk6Var.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    ck6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new uj6(ck6Var, b3));
                    arrayList2.remove(bk6Var);
                    ck6Var.l(bk6Var, 1);
                    bm.f3(new xj6(ck6Var, bk6Var, r9 ? (byte) 1 : (byte) 0));
                    if (arrayList2.isEmpty()) {
                        ck6Var.r(true);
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
                ((rt7) obj).a(Long.valueOf(j));
                break;
            case 22:
                e18.b.add(Long.valueOf(j));
                e18.j(j, 60000L);
                ((gj7) obj).run();
                e41 Q2 = e18.h().Q(R.raw.contact_check, 36, ii6.M0(2131749475, null));
                Q2.u = true;
                Q2.j();
                break;
            case 23:
                ((zd8) obj).a.U(j <= 0);
                break;
            case 24:
                bm.g3((re8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                break;
            case 25:
                km8 km8Var = (km8) obj;
                km8Var.getClass();
                km8Var.h("seekTo(" + Math.round(j / 1000.0f) + ", true);");
                bm.g3(new gm8(km8Var, (byte) 1), 100L);
                break;
            case 26:
                ln8 ln8Var = (ln8) obj;
                wx4 wx4Var = qn8.b;
                if (ln8Var != null) {
                    wx4Var.put(Long.valueOf(j), ln8Var);
                }
                if (wx4Var.get(Long.valueOf(j)) == null) {
                    qn8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                qn8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) qn8.d.remove(Long.valueOf(j));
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
                hs8 hs8Var = (hs8) obj;
                Activity v0 = bm.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            aybVar = S2.getResourceProvider();
                        }
                    }
                    new z8b(v0, aybVar, this.b, 15, "", new es8(hs8Var, (byte) 0), 0L).show();
                    break;
                }
                aybVar = new s83();
                new z8b(v0, aybVar, this.b, 15, "", new es8(hs8Var, (byte) 0), 0L).show();
            case 28:
                up9 up9Var = (up9) obj;
                dk.I(up9Var.getParentActivity(), j, new jv8(up9Var, b2), up9Var.getResourceProvider());
                break;
            default:
                sba sbaVar = (sba) obj;
                HashSet hashSet = sbaVar.V1;
                hashSet.remove(Long.valueOf(j));
                sbaVar.P1.b(true, hashSet, new nba(sbaVar, (byte) 4), null);
                sbaVar.d1(true, false);
                break;
        }
    }

    public /* synthetic */ hu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
