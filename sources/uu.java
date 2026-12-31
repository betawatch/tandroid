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
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uu(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        byte b2 = 5;
        wue wueVar = null;
        int i3 = 0;
        byte b3 = 1;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                wx wxVar = (wx) obj;
                if (wxVar != null) {
                    wxVar.a(true);
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new wu1(dd8.i(j, "user_id")));
                    break;
                }
                break;
            case 1:
                e50 e50Var = (e50) ((i40) obj).c;
                if (j == e50Var.o && (i = e50Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    e50Var.w = false;
                    e50Var.u(3);
                    e50Var.i.removeCallbacks(e50Var.D);
                    e50Var.h.b("recording started: retainedDurationMs=" + e50.t(e50Var.p));
                    break;
                }
                break;
            case 2:
                l50 l50Var = (l50) ((e17) obj).c;
                String str = pjf.a;
                ua3 ua3Var = ((y74) l50Var).a.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 1010, new ta3(U, j));
                break;
            case 3:
                ((xv0) obj).presentFragment(wu1.ra(j));
                break;
            case 4:
                ((k01) obj).a(j);
                break;
            case 5:
                h81 h81Var = (h81) obj;
                h81Var.getClass();
                c41 Q = j41.b0(h81Var).Q(R.raw.ic_delete, 36, rf6.a0(null, null, 2131752588, pm.j0(j, false, false)));
                Q.s = false;
                Q.j();
                break;
            case 6:
                ((my1) obj).presentFragment(wu1.ra(j));
                break;
            case 7:
                j42 j42Var = (j42) obj;
                s12 s12Var = j42Var.d;
                if (j42Var.c0 || !j42Var.Z0 || !j42Var.isShown()) {
                    j42Var.c1 = null;
                    break;
                } else {
                    c12 c12Var = s12Var.B2;
                    e eVar = s12Var.n1;
                    if ((c12Var.J() > pm.M(20.0f) && !j42Var.P0 && !j42Var.Y0) || SystemClock.uptimeMillis() >= j) {
                        j42Var.c1 = null;
                        wue wueVar2 = j42Var.c;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? j42Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, context);
                            String M0 = rf6.M0(2131742612, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            h42 h42Var = new h42(j42Var, context);
                            h42Var.setTextSize(1, 18.0f);
                            bwe.X(h42Var, ave.d5, wueVar2);
                            bwe.D(h42Var, ave.n5, wueVar2);
                            h42Var.setHint(rf6.M0(2131742575, null));
                            h42Var.setText(j42Var.H0);
                            h42Var.setSelection(h42Var.length());
                            h42Var.setInputType(147457);
                            h42Var.setMaxLines(5);
                            h42Var.setImeOptions(6);
                            bwe.F(h42Var, ave.e6, ave.f6, ave.j7, wueVar2);
                            h42Var.setBackground(null);
                            h42Var.setPadding(0, pm.M(10.0f), pm.M(48.0f), pm.M(10.0f));
                            bh2 bh2Var = new bh2(1, wueVar2, context);
                            int i4 = ave.c6;
                            rq9 d0 = ave.d0(ave.u0(i4, wueVar2), 7, pm.M(12.0f));
                            xve M = bwe.M(i4);
                            bh2Var.setBackground(d0);
                            bwe.j(bh2Var, d0, null, M, wueVar2);
                            bh2Var.e(rf6.M0(2131742482, null), "", !j42Var.I0 || j42Var.getPublicKey() == null, false, false);
                            bh2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (rf6.a0 ? 5 : 3) | 16;
                            bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            bh2Var.setPadding(rf6.a0 ? pm.M(4.0f) : 0, pm.M(12.0f), rf6.a0 ? 0 : pm.M(4.0f), pm.M(12.0f));
                            bh2Var.setEnabled(j42Var.getPublicKey() != null);
                            bh2Var.setOnClickListener(new dj(bh2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(h42Var, g2i.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(bh2Var, g2i.t(-1, -2, 83, 8, 0, 8, 0));
                            bfVar.K = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            bfVar.a = pm.M(292.0f);
                            alertDialog$Builder.g(rf6.M0(2131752532, null), new zw1((byte) 9));
                            alertDialog$Builder.j(rf6.M0(2131754479, null), new cg((Object) j42Var, (Object) h42Var, (Object) bh2Var, (byte) 22));
                            j42Var.h1 = bfVar;
                            bfVar.n0 = false;
                            bfVar.setOnShowListener(new fi(h42Var, (byte) 3));
                            bfVar.setOnDismissListener(new n1(j42Var, (byte) 15));
                            bfVar.create();
                            Window window = bfVar.getWindow();
                            int i5 = s12Var.j0;
                            int i6 = s12Var.k0;
                            sz szVar = s12Var.W;
                            int max = (i6 - szVar.c) - Math.max(szVar.g, szVar.e);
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
                            bfVar.show();
                            View d = bfVar.d(-1);
                            if ((d instanceof TextView) && !TextUtils.isEmpty(j42Var.H0)) {
                                h42Var.addTextChangedListener(new i42(h42Var, (TextView) d));
                                break;
                            }
                        }
                    } else {
                        j42Var.postDelayed(j42Var.c1, 32L);
                        break;
                    }
                }
                break;
            case 8:
                b82 b82Var = (b82) obj;
                sk.I(b82Var.d.n1.getParentActivity(), j, new tm6(b82Var, (byte) 19), b82Var.c);
                break;
            case 9:
                pm.h3(new sa2((wu0) obj, wei.b(wei.c(j)), (byte) 14));
                break;
            case 10:
                fp2 fp2Var = (fp2) obj;
                gg7.w1(fp2Var.a).b3(this.b, fp2Var.n1, true, false, new uo2(fp2Var, b3));
                break;
            case 11:
                np2 np2Var = (np2) obj;
                np2Var.i = null;
                np2Var.g.l(j);
                np2Var.l++;
                np2Var.a();
                mp2 mp2Var = np2Var.h;
                if (mp2Var != null) {
                    mp2Var.D0();
                    break;
                }
                break;
            case 12:
                ((ji3) obj).s.g0(j, false);
                break;
            case 13:
                jl3 jl3Var = (jl3) obj;
                jl3Var.c5(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(vi7.a(j, 0L));
                jl3Var.H2.t(jl3Var, arrayList, null, false, jl3Var.O2, jl3Var.P2, jl3Var.Q2, null);
                break;
            case 14:
                e1a e1aVar = (e1a) obj;
                e1aVar.getClass();
                try {
                    wi7.c0(e1aVar.w0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 15:
                jt4 jt4Var = (jt4) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    jt4Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 16:
                ((rd5) obj).a1(j, false);
                break;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                break;
            case 18:
                ((xv0) obj).presentFragment(wu1.ra(j));
                break;
            case 19:
                ih6 ih6Var = (ih6) obj;
                ArrayList arrayList2 = ih6Var.b;
                bm6 bm6Var = ih6Var.a;
                hh6 hh6Var = (hh6) bm6Var.f(j);
                bm6Var.l(j);
                if (hh6Var != null) {
                    y8e y8eVar = new y8e();
                    y8eVar.peer = ih6Var.getMessagesController().n1(hh6Var.a);
                    y8eVar.id = hh6Var.b;
                    w2c w2cVar = new w2c((byte) 1);
                    y8eVar.media = w2cVar;
                    w2cVar.stopped = true;
                    w2cVar.geo_point = new b2c((byte) 1);
                    ih6Var.getConnectionsManager().sendRequest(y8eVar, new bh6(ih6Var, b3));
                    arrayList2.remove(hh6Var);
                    ih6Var.l(hh6Var, 1);
                    pm.h3(new dh6(ih6Var, hh6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        ih6Var.r(true);
                        break;
                    }
                }
                break;
            case 20:
                wu1 wu1Var = ((kq1) obj).f;
                wu1Var.T5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == wu1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                wu1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 21:
                ((uq7) obj).a(Long.valueOf(j));
                break;
            case 22:
                yw7 yw7Var = (yw7) obj;
                yw7Var.e = c50.k(new StringBuilder("cleared "), pm.j0(j, false, false), ", restart the screen");
                yw7Var.j0();
                break;
            case 23:
                uy7.b.add(Long.valueOf(j));
                uy7.j(j, 60000L);
                ((ky7) obj).run();
                c41 Q2 = uy7.h().Q(R.raw.contact_check, 36, rf6.M0(2131749408, null));
                Q2.u = true;
                Q2.j();
                break;
            case 24:
                ((xb8) ((fx6) obj).b).U(j <= 0);
                break;
            case 25:
                pm.i3((jb8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                break;
            case 26:
                xi8 xi8Var = (xi8) obj;
                xi8Var.getClass();
                xi8Var.g("seekTo(" + Math.round(j / 1000.0f) + ", true);");
                pm.i3(new si8(xi8Var, (byte) 1), 100L);
                break;
            case 27:
                zj8 zj8Var = (zj8) obj;
                iw4 iw4Var = ek8.b;
                if (zj8Var != null) {
                    iw4Var.put(Long.valueOf(j), zj8Var);
                }
                if (iw4Var.get(Long.valueOf(j)) == null) {
                    ek8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                ek8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) ek8.d.remove(Long.valueOf(j));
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
            case 28:
                uo8 uo8Var = (uo8) obj;
                Activity v0 = pm.v0();
                e T3 = LaunchActivity.T();
                if (!PhotoViewer.q0().W0()) {
                    if (T3 != null) {
                        if (!T3.hasShownSheet()) {
                            wueVar = T3.getResourceProvider();
                        }
                    }
                    new c2b(v0, wueVar, this.b, 15, "", new ro8(uo8Var, (byte) 0), 0L).show();
                    break;
                }
                wueVar = new j63();
                new c2b(v0, wueVar, this.b, 15, "", new ro8(uo8Var, (byte) 0), 0L).show();
            default:
                zk9 zk9Var = (zk9) obj;
                sk.I(zk9Var.getParentActivity(), j, new m59(zk9Var, b2), zk9Var.getResourceProvider());
                break;
        }
    }

    public /* synthetic */ uu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
