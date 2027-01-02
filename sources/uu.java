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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        byte b2 = 15;
        ave aveVar = null;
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
                    T.presentFragment(new ku1(s98.i(j, "user_id")));
                    break;
                }
                break;
            case 1:
                d50 d50Var = (d50) ((h40) obj).c;
                if (j == d50Var.o && (i = d50Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    d50Var.w = false;
                    d50Var.u(3);
                    d50Var.i.removeCallbacks(d50Var.D);
                    d50Var.h.b("recording started: retainedDurationMs=" + d50.t(d50Var.p));
                    break;
                }
                break;
            case 2:
                k50 k50Var = (k50) ((xy6) obj).c;
                String str = ojf.a;
                p93 p93Var = ((g64) k50Var).a.s;
                cl U = p93Var.U();
                p93Var.V(U, 1010, new o93(U, j));
                break;
            case 3:
                ((tv0) obj).presentFragment(ku1.ra(j));
                break;
            case 4:
                ((f01) obj).a(j);
                break;
            case 5:
                b81 b81Var = (b81) obj;
                b81Var.getClass();
                w31 Q = d41.b0(b81Var).Q(R.raw.ic_delete, 36, md6.a0(null, null, 2131752588, pm.j0(j, false, false)));
                Q.s = false;
                Q.j();
                break;
            case 6:
                ((zx1) obj).presentFragment(ku1.ra(j));
                break;
            case 7:
                w32 w32Var = (w32) obj;
                f12 f12Var = w32Var.d;
                if (w32Var.c0 || !w32Var.Z0 || !w32Var.isShown()) {
                    w32Var.c1 = null;
                    break;
                } else {
                    p02 p02Var = f12Var.B2;
                    e eVar = f12Var.n1;
                    if ((p02Var.J() > pm.M(20.0f) && !w32Var.P0 && !w32Var.Y0) || SystemClock.uptimeMillis() >= j) {
                        w32Var.c1 = null;
                        ave aveVar2 = w32Var.c;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? w32Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar2, context);
                            String M0 = md6.M0(2131742550, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            u32 u32Var = new u32(w32Var, context);
                            u32Var.setTextSize(1, 18.0f);
                            fwe.X(u32Var, eve.d5, aveVar2);
                            fwe.D(u32Var, eve.n5, aveVar2);
                            u32Var.setHint(md6.M0(2131742513, null));
                            u32Var.setText(w32Var.H0);
                            u32Var.setSelection(u32Var.length());
                            u32Var.setInputType(147457);
                            u32Var.setMaxLines(5);
                            u32Var.setImeOptions(6);
                            fwe.F(u32Var, eve.e6, eve.f6, eve.j7, aveVar2);
                            u32Var.setBackground(null);
                            u32Var.setPadding(0, pm.M(10.0f), pm.M(48.0f), pm.M(10.0f));
                            gg2 gg2Var = new gg2(1, aveVar2, context);
                            int i4 = eve.c6;
                            km9 d0 = eve.d0(eve.u0(i4, aveVar2), 7, pm.M(12.0f));
                            bwe M = fwe.M(i4);
                            gg2Var.setBackground(d0);
                            fwe.j(gg2Var, d0, null, M, aveVar2);
                            gg2Var.e(md6.M0(2131742420, null), "", !w32Var.I0 || w32Var.getPublicKey() == null, false, false);
                            gg2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gg2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (md6.a0 ? 5 : 3) | 16;
                            gg2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            gg2Var.setPadding(md6.a0 ? pm.M(4.0f) : 0, pm.M(12.0f), md6.a0 ? 0 : pm.M(4.0f), pm.M(12.0f));
                            gg2Var.setEnabled(w32Var.getPublicKey() != null);
                            gg2Var.setOnClickListener(new cj(gg2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(u32Var, f2i.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(gg2Var, f2i.t(-1, -2, 83, 8, 0, 8, 0));
                            bfVar.K = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            bfVar.a = pm.M(292.0f);
                            alertDialog$Builder.g(md6.M0(2131752532, null), new nw1((byte) 9));
                            alertDialog$Builder.j(md6.M0(2131754479, null), new eg((Object) w32Var, (Object) u32Var, (Object) gg2Var, (byte) 22));
                            w32Var.h1 = bfVar;
                            bfVar.n0 = false;
                            bfVar.setOnShowListener(new gi(u32Var, (byte) 3));
                            bfVar.setOnDismissListener(new n1(w32Var, (byte) 15));
                            bfVar.create();
                            Window window = bfVar.getWindow();
                            int i5 = f12Var.j0;
                            int i6 = f12Var.k0;
                            rz rzVar = f12Var.W;
                            int max = (i6 - rzVar.c) - Math.max(rzVar.g, rzVar.e);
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
                            if ((d instanceof TextView) && !TextUtils.isEmpty(w32Var.H0)) {
                                u32Var.addTextChangedListener(new v32(u32Var, (TextView) d));
                                break;
                            }
                        }
                    } else {
                        w32Var.postDelayed(w32Var.c1, 32L);
                        break;
                    }
                }
                break;
            case 8:
                k72 k72Var = (k72) obj;
                sk.I(k72Var.d.n1.getParentActivity(), j, new pk6(k72Var, (byte) 21), k72Var.c);
                break;
            case 9:
                pm.h3(new x92((tu0) obj, nfi.b(nfi.c(j)), (byte) 14));
                break;
            case 10:
                jo2 jo2Var = (jo2) obj;
                rd7.w1(jo2Var.a).b3(this.b, jo2Var.n1, true, false, new yn2(jo2Var, b3));
                break;
            case 11:
                ro2 ro2Var = (ro2) obj;
                ro2Var.i = null;
                ro2Var.g.l(j);
                ro2Var.l++;
                ro2Var.a();
                qo2 qo2Var = ro2Var.h;
                if (qo2Var != null) {
                    qo2Var.X();
                    break;
                }
                break;
            case 12:
                ((gh3) obj).s.g0(j, false);
                break;
            case 13:
                dk3 dk3Var = (dk3) obj;
                dk3Var.c5(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(gg7.a(j, 0L));
                dk3Var.H2.s(dk3Var, arrayList, null, false, dk3Var.O2, dk3Var.P2, dk3Var.Q2, null);
                break;
            case 14:
                uw9 uw9Var = (uw9) obj;
                uw9Var.getClass();
                try {
                    hg7.c0(uw9Var.w0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 15:
                pr4 pr4Var = (pr4) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    pr4Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 16:
                ((vb5) obj).a1(j, false);
                break;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                break;
            case 18:
                ((tv0) obj).presentFragment(ku1.ra(j));
                break;
            case 19:
                df6 df6Var = (df6) obj;
                ArrayList arrayList2 = df6Var.b;
                xj6 xj6Var = df6Var.a;
                cf6 cf6Var = (cf6) xj6Var.f(j);
                xj6Var.l(j);
                if (cf6Var != null) {
                    d9e d9eVar = new d9e();
                    d9eVar.peer = df6Var.getMessagesController().n1(cf6Var.a);
                    d9eVar.id = cf6Var.b;
                    j1c j1cVar = new j1c();
                    j1cVar.stopped = true;
                    j1cVar.geo_point = new i0c();
                    d9eVar.media = j1cVar;
                    df6Var.getConnectionsManager().sendRequest(d9eVar, new we6(df6Var, b3));
                    arrayList2.remove(cf6Var);
                    df6Var.l(cf6Var, 1);
                    pm.h3(new ye6(df6Var, cf6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        df6Var.r(true);
                        break;
                    }
                }
                break;
            case 20:
                ku1 ku1Var = ((dq1) obj).f;
                ku1Var.T5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == ku1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                ku1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 21:
                ((ho7) obj).a(Long.valueOf(j));
                break;
            case 22:
                iu7 iu7Var = (iu7) obj;
                iu7Var.e = b50.k(new StringBuilder("cleared "), pm.j0(j, false, false), ", restart the screen");
                iu7Var.i0();
                break;
            case 23:
                ew7.b.add(Long.valueOf(j));
                ew7.j(j, 60000L);
                ((uv7) obj).run();
                w31 Q2 = ew7.h().Q(R.raw.contact_check, 36, md6.M0(2131749408, null));
                Q2.u = true;
                Q2.j();
                break;
            case 24:
                ((f88) obj).a.U(j <= 0);
                break;
            case 25:
                pm.i3((r88) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                break;
            case 26:
                dg8 dg8Var = (dg8) obj;
                dg8Var.getClass();
                dg8Var.g("seekTo(" + Math.round(j / 1000.0f) + ", true);");
                pm.i3(new yf8(dg8Var, (byte) 1), 100L);
                break;
            case 27:
                fh8 fh8Var = (fh8) obj;
                ou4 ou4Var = kh8.b;
                if (fh8Var != null) {
                    ou4Var.put(Long.valueOf(j), fh8Var);
                }
                if (ou4Var.get(Long.valueOf(j)) == null) {
                    kh8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                kh8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) kh8.d.remove(Long.valueOf(j));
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
                ul8 ul8Var = (ul8) obj;
                Activity v0 = pm.v0();
                e T3 = LaunchActivity.T();
                if (!PhotoViewer.s0().W0()) {
                    if (T3 != null) {
                        if (!T3.hasShownSheet()) {
                            aveVar = T3.getResourceProvider();
                        }
                    }
                    new dxa(v0, aveVar, this.b, 15, "", new rl8(ul8Var, (byte) 0), 0L).show();
                    break;
                }
                aveVar = new e53();
                new dxa(v0, aveVar, this.b, 15, "", new rl8(ul8Var, (byte) 0), 0L).show();
            default:
                ch9 ch9Var = (ch9) obj;
                sk.I(ch9Var.getParentActivity(), j, new vm7(ch9Var, b2), ch9Var.getResourceProvider());
                break;
        }
    }

    public /* synthetic */ uu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
