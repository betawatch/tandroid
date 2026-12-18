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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ju(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        f6c f6cVar = null;
        int i3 = 0;
        byte b2 = 1;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                rx rxVar = (rx) obj;
                if (rxVar != null) {
                    rxVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new zw1(ny6.i(j, "user_id")));
                    break;
                }
                break;
            case 1:
                a50 a50Var = (a50) ((d40) obj).c;
                if (j == a50Var.o && (i = a50Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    a50Var.w = false;
                    a50Var.u(3);
                    a50Var.i.removeCallbacks(a50Var.D);
                    a50Var.h.b("recording started: retainedDurationMs=" + a50.t(a50Var.p));
                    break;
                }
                break;
            case 2:
                h50 h50Var = (h50) ((yk2) obj).c;
                String str = ovc.a;
                je3 je3Var = ((pc4) h50Var).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1010, new ie3(U, j));
                break;
            case 3:
                ((ow0) obj).presentFragment(zw1.ka(j));
                break;
            case 4:
                ((c11) obj).a(j);
                break;
            case 5:
                c91 c91Var = (c91) obj;
                c91Var.getClass();
                w41 Q = d51.b0(c91Var).Q(R.raw.ic_delete, 36, on6.a0(null, null, 2131752620, cm.j0(j, false, false)));
                Q.s = false;
                Q.j();
                break;
            case 6:
                ((r02) obj).presentFragment(zw1.ka(j));
                break;
            case 7:
                w62 w62Var = (w62) obj;
                d42 d42Var = w62Var.d;
                if (w62Var.c0 || !w62Var.Z0 || !w62Var.isShown()) {
                    w62Var.c1 = null;
                    break;
                } else {
                    m32 m32Var = d42Var.B2;
                    e eVar = d42Var.n1;
                    if ((m32Var.J() > cm.M(20.0f) && !w62Var.P0 && !w62Var.Y0) || SystemClock.uptimeMillis() >= j) {
                        w62Var.c1 = null;
                        f6c f6cVar2 = w62Var.c;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? w62Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, context);
                            String M0 = on6.M0(2131742722, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            u62 u62Var = new u62(w62Var, context);
                            u62Var.setTextSize(1, 18.0f);
                            m7c.X(u62Var, j6c.d5, f6cVar2);
                            m7c.D(u62Var, j6c.n5, f6cVar2);
                            u62Var.setHint(on6.M0(2131742685, null));
                            u62Var.setText(w62Var.H0);
                            u62Var.setSelection(u62Var.length());
                            u62Var.setInputType(147457);
                            u62Var.setMaxLines(5);
                            u62Var.setImeOptions(6);
                            m7c.F(u62Var, j6c.e6, j6c.f6, j6c.j7, f6cVar2);
                            u62Var.setBackground(null);
                            u62Var.setPadding(0, cm.M(10.0f), cm.M(48.0f), cm.M(10.0f));
                            gk2 gk2Var = new gk2(1, f6cVar2, context);
                            int i4 = j6c.c6;
                            w2a c0 = j6c.c0(j6c.u0(i4, f6cVar2), 7, cm.M(12.0f));
                            i7c M = m7c.M(i4);
                            gk2Var.setBackground(c0);
                            m7c.j(gk2Var, c0, null, M, f6cVar2);
                            gk2Var.e(on6.M0(2131742592, null), "", !w62Var.I0 || w62Var.getPublicKey() == null, false, false);
                            gk2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gk2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (on6.a0 ? 5 : 3) | 16;
                            gk2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            gk2Var.setPadding(on6.a0 ? cm.M(4.0f) : 0, cm.M(12.0f), on6.a0 ? 0 : cm.M(4.0f), cm.M(12.0f));
                            gk2Var.setEnabled(w62Var.getPublicKey() != null);
                            gk2Var.setOnClickListener(new me(gk2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(u62Var, zdf.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(gk2Var, zdf.t(-1, -2, 83, 8, 0, 8, 0));
                            eeVar.K = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            eeVar.a = cm.M(292.0f);
                            alertDialog$Builder.g(on6.M0(2131752564, null), new dz1((byte) 9));
                            alertDialog$Builder.j(on6.M0(2131754479, null), new df((Object) w62Var, (Object) u62Var, (Object) gk2Var, (byte) 22));
                            w62Var.h1 = eeVar;
                            eeVar.n0 = false;
                            eeVar.setOnShowListener(new dh(u62Var, (byte) 3));
                            eeVar.setOnDismissListener(new n1(w62Var, (byte) 15));
                            eeVar.create();
                            Window window = eeVar.getWindow();
                            int i5 = d42Var.j0;
                            int i6 = d42Var.k0;
                            lz lzVar = d42Var.W;
                            int max = (i6 - lzVar.c) - Math.max(lzVar.g, lzVar.e);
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
                            eeVar.show();
                            View d = eeVar.d(-1);
                            if ((d instanceof TextView) && !TextUtils.isEmpty(w62Var.H0)) {
                                u62Var.addTextChangedListener(new v62(u62Var, (TextView) d));
                                break;
                            }
                        }
                    } else {
                        w62Var.postDelayed(w62Var.c1, 32L);
                        break;
                    }
                }
                break;
            case 8:
                ta2 ta2Var = (ta2) obj;
                ek.I(ta2Var.d.n1.getParentActivity(), j, new uu6(ta2Var), ta2Var.c);
                break;
            case 9:
                cm.f3(new nd2((nv0) obj, fpf.b(fpf.c(j)), (byte) 13));
                break;
            case 10:
                ns2 ns2Var = (ns2) obj;
                ep7.s1(ns2Var.a).Z2(this.b, ns2Var.n1, true, false, new bs2(ns2Var, b2));
                break;
            case 11:
                vs2 vs2Var = (vs2) obj;
                vs2Var.i = null;
                vs2Var.g.l(j);
                vs2Var.l++;
                vs2Var.a();
                us2 us2Var = vs2Var.h;
                if (us2Var != null) {
                    us2Var.y();
                    break;
                }
                break;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                break;
            case 13:
                ((zl3) obj).s.g0(j, false);
                break;
            case 14:
                bp3 bp3Var = (bp3) obj;
                bp3Var.c5(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(rr7.a(j, 0L));
                bp3Var.H2.t(bp3Var, arrayList, null, false, bp3Var.O2, bp3Var.P2, bp3Var.Q2, null);
                break;
            case 15:
                wda wdaVar = (wda) obj;
                wdaVar.getClass();
                try {
                    sr7.a0(wdaVar.w0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 16:
                jz0 jz0Var = (jz0) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    jz0Var.dismiss();
                    S2.presentFragment(ProfileActivity.i3(j));
                    break;
                }
                break;
            case 17:
                ((rk5) obj).Z0(j, false);
                break;
            case 18:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                break;
            case 19:
                ((ai6) obj).presentFragment(zw1.ka(j));
                break;
            case 20:
                jp6 jp6Var = (jp6) obj;
                ArrayList arrayList2 = jp6Var.b;
                cu6 cu6Var = jp6Var.a;
                ip6 ip6Var = (ip6) cu6Var.f(j);
                cu6Var.l(j);
                if (ip6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = jp6Var.getMessagesController().j1(ip6Var.a);
                    tL_messages_editMessage.id = ip6Var.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    jp6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new bp6(jp6Var, b2));
                    arrayList2.remove(ip6Var);
                    jp6Var.l(ip6Var, 1);
                    cm.f3(new ep6(jp6Var, ip6Var, r9 ? (byte) 1 : (byte) 0));
                    if (arrayList2.isEmpty()) {
                        jp6Var.r(true);
                        break;
                    }
                }
                break;
            case 21:
                zw1 zw1Var = ((tr1) obj).f;
                zw1Var.S5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == zw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                zw1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 22:
                ((tz7) obj).a(Long.valueOf(j));
                break;
            case 23:
                v58 v58Var = (v58) obj;
                v58Var.e = y40.k(new StringBuilder("cleared "), cm.j0(j, false, false), ", restart the screen");
                v58Var.j0();
                break;
            case 24:
                r78.b.add(Long.valueOf(j));
                r78.j(j, 60000L);
                ((ln7) obj).run();
                w41 Q2 = r78.h().Q(R.raw.contact_check, 36, on6.M0(2131749451, null));
                Q2.u = true;
                Q2.j();
                break;
            case 25:
                ((sk8) obj).a.U(j <= 0);
                break;
            case 26:
                cm.g3((jl8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                break;
            case 27:
                bt8 bt8Var = (bt8) obj;
                bt8Var.getClass();
                bt8Var.h("seekTo(" + Math.round(j / 1000.0f) + ", true);");
                cm.g3(new xs8(bt8Var, (byte) 1), 100L);
                break;
            case 28:
                du8 du8Var = (du8) obj;
                z15 z15Var = iu8.b;
                if (du8Var != null) {
                    z15Var.put(Long.valueOf(j), du8Var);
                }
                if (z15Var.get(Long.valueOf(j)) == null) {
                    iu8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                iu8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) iu8.d.remove(Long.valueOf(j));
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
            default:
                az8 az8Var = (az8) obj;
                Activity v0 = cm.v0();
                e S3 = LaunchActivity.S();
                if (!PhotoViewer.q0().V0()) {
                    if (S3 != null) {
                        if (!S3.hasShownSheet()) {
                            f6cVar = S3.getResourceProvider();
                        }
                    }
                    new ugb(v0, f6cVar, this.b, 15, "", new xy8(az8Var, (byte) 0), 0L).show();
                    break;
                }
                f6cVar = new y93();
                new ugb(v0, f6cVar, this.b, 15, "", new xy8(az8Var, (byte) 0), 0L).show();
        }
    }

    public /* synthetic */ ju(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
