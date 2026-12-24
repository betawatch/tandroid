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
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jv(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        h8c h8cVar = null;
        int i3 = 0;
        byte b2 = 1;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                sy syVar = (sy) obj;
                if (syVar != null) {
                    syVar.a(true);
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new yx1(yz6.i(j, "user_id")));
                    break;
                }
                break;
            case 1:
                a60 a60Var = (a60) ((e50) obj).c;
                if (j == a60Var.o && (i = a60Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    a60Var.w = false;
                    a60Var.u(3);
                    a60Var.i.removeCallbacks(a60Var.D);
                    a60Var.h.b("recording started: retainedDurationMs=" + a60.t(a60Var.p));
                    break;
                }
                break;
            case 2:
                h60 h60Var = (h60) ((ab7) obj).c;
                String str = ayc.a;
                nf3 nf3Var = ((ud4) h60Var).a.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 1010, new mf3(U, j));
                break;
            case 3:
                ((nx0) obj).presentFragment(yx1.na(j));
                break;
            case 4:
                ((c21) obj).a(j);
                break;
            case 5:
                da1 da1Var = (da1) obj;
                da1Var.getClass();
                w51 Q = d61.b0(da1Var).Q(R.raw.ic_delete, 36, xo6.a0(null, null, 2131752588, cn.j0(j, false, false)));
                Q.s = false;
                Q.j();
                break;
            case 6:
                ((p12) obj).presentFragment(yx1.na(j));
                break;
            case 7:
                t72 t72Var = (t72) obj;
                a52 a52Var = t72Var.d;
                if (t72Var.c0 || !t72Var.Z0 || !t72Var.isShown()) {
                    t72Var.c1 = null;
                    break;
                } else {
                    j42 j42Var = a52Var.B2;
                    e eVar = a52Var.n1;
                    if ((j42Var.J() > cn.M(20.0f) && !t72Var.P0 && !t72Var.Y0) || SystemClock.uptimeMillis() >= j) {
                        t72Var.c1 = null;
                        h8c h8cVar2 = t72Var.c;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? t72Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, context);
                            String M0 = xo6.M0(2131742646, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            r72 r72Var = new r72(t72Var, context);
                            r72Var.setTextSize(1, 18.0f);
                            n9c.X(r72Var, l8c.d5, h8cVar2);
                            n9c.D(r72Var, l8c.n5, h8cVar2);
                            r72Var.setHint(xo6.M0(2131742609, null));
                            r72Var.setText(t72Var.H0);
                            r72Var.setSelection(r72Var.length());
                            r72Var.setInputType(147457);
                            r72Var.setMaxLines(5);
                            r72Var.setImeOptions(6);
                            n9c.F(r72Var, l8c.e6, l8c.f6, l8c.j7, h8cVar2);
                            r72Var.setBackground(null);
                            r72Var.setPadding(0, cn.M(10.0f), cn.M(48.0f), cn.M(10.0f));
                            jl2 jl2Var = new jl2(1, h8cVar2, context);
                            int i4 = l8c.c6;
                            l4a d0 = l8c.d0(l8c.u0(i4, h8cVar2), 7, cn.M(12.0f));
                            j9c M = n9c.M(i4);
                            jl2Var.setBackground(d0);
                            n9c.j(jl2Var, d0, null, M, h8cVar2);
                            jl2Var.e(xo6.M0(2131742516, null), "", !t72Var.I0 || t72Var.getPublicKey() == null, false, false);
                            jl2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jl2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (xo6.a0 ? 5 : 3) | 16;
                            jl2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            jl2Var.setPadding(xo6.a0 ? cn.M(4.0f) : 0, cn.M(12.0f), xo6.a0 ? 0 : cn.M(4.0f), cn.M(12.0f));
                            jl2Var.setEnabled(t72Var.getPublicKey() != null);
                            jl2Var.setOnClickListener(new nf(jl2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(r72Var, mgf.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(jl2Var, mgf.t(-1, -2, 83, 8, 0, 8, 0));
                            efVar.K = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            efVar.a = cn.M(292.0f);
                            alertDialog$Builder.g(xo6.M0(2131752532, null), new b02((byte) 9));
                            alertDialog$Builder.j(xo6.M0(2131754479, null), new eg((Object) t72Var, (Object) r72Var, (Object) jl2Var, (byte) 22));
                            t72Var.h1 = efVar;
                            efVar.n0 = false;
                            efVar.setOnShowListener(new di(r72Var, (byte) 3));
                            efVar.setOnDismissListener(new n1(t72Var, (byte) 15));
                            efVar.create();
                            Window window = efVar.getWindow();
                            int i5 = a52Var.j0;
                            int i6 = a52Var.k0;
                            n00 n00Var = a52Var.W;
                            int max = (i6 - n00Var.c) - Math.max(n00Var.g, n00Var.e);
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
                            efVar.show();
                            View d = efVar.d(-1);
                            if ((d instanceof TextView) && !TextUtils.isEmpty(t72Var.H0)) {
                                r72Var.addTextChangedListener(new s72(r72Var, (TextView) d));
                                break;
                            }
                        }
                    } else {
                        t72Var.postDelayed(t72Var.c1, 32L);
                        break;
                    }
                }
                break;
            case 8:
                qb2 qb2Var = (qb2) obj;
                el.I(qb2Var.d.n1.getParentActivity(), j, new ew6(qb2Var), qb2Var.c);
                break;
            case 9:
                cn.g3(new ke2((mw0) obj, srf.b(srf.c(j)), (byte) 14));
                break;
            case 10:
                qt2 qt2Var = (qt2) obj;
                pq7.v1(qt2Var.a).c3(this.b, qt2Var.n1, true, false, new ft2(qt2Var, b2));
                break;
            case 11:
                yt2 yt2Var = (yt2) obj;
                yt2Var.i = null;
                yt2Var.g.l(j);
                yt2Var.l++;
                yt2Var.a();
                xt2 xt2Var = yt2Var.h;
                if (xt2Var != null) {
                    xt2Var.y();
                    break;
                }
                break;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                break;
            case 13:
                ((en3) obj).s.g0(j, false);
                break;
            case 14:
                gq3 gq3Var = (gq3) obj;
                gq3Var.c5(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(dt7.a(j, 0L));
                gq3Var.H2.t(gq3Var, arrayList, null, false, gq3Var.O2, gq3Var.P2, gq3Var.Q2, null);
                break;
            case 15:
                lfa lfaVar = (lfa) obj;
                lfaVar.getClass();
                try {
                    et7.a0(lfaVar.w0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 16:
                c05 c05Var = (c05) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    c05Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 17:
                ((yl5) obj).a1(j, false);
                break;
            case 18:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                break;
            case 19:
                ((jj6) obj).presentFragment(yx1.na(j));
                break;
            case 20:
                sq6 sq6Var = (sq6) obj;
                ArrayList arrayList2 = sq6Var.b;
                mv6 mv6Var = sq6Var.a;
                rq6 rq6Var = (rq6) mv6Var.f(j);
                mv6Var.l(j);
                if (rq6Var != null) {
                    TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                    tLMethod_messages_editMessage.peer = sq6Var.getMessagesController().m1(rq6Var.a);
                    tLMethod_messages_editMessage.id = rq6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    sq6Var.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new kq6(sq6Var, b2));
                    arrayList2.remove(rq6Var);
                    sq6Var.l(rq6Var, 1);
                    cn.g3(new nq6(sq6Var, rq6Var, r9 ? (byte) 1 : (byte) 0));
                    if (arrayList2.isEmpty()) {
                        sq6Var.r(true);
                        break;
                    }
                }
                break;
            case 21:
                yx1 yx1Var = ((ss1) obj).f;
                yx1Var.S5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == yx1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                yx1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 22:
                ((g18) obj).a(Long.valueOf(j));
                break;
            case 23:
                k78 k78Var = (k78) obj;
                k78Var.e = y50.k(new StringBuilder("cleared "), cn.j0(j, false, false), ", restart the screen");
                k78Var.j0();
                break;
            case 24:
                g98.b.add(Long.valueOf(j));
                g98.j(j, 60000L);
                ((vn7) obj).run();
                w51 Q2 = g98.h().Q(R.raw.contact_check, 36, xo6.M0(2131749405, null));
                Q2.u = true;
                Q2.j();
                break;
            case 25:
                ((em8) obj).a.U(j <= 0);
                break;
            case 26:
                cn.h3((vm8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                break;
            case 27:
                ou8 ou8Var = (ou8) obj;
                ou8Var.getClass();
                ou8Var.h("seekTo(" + Math.round(j / 1000.0f) + ", true);");
                cn.h3(new ku8(ou8Var, (byte) 1), 100L);
                break;
            case 28:
                pv8 pv8Var = (pv8) obj;
                d35 d35Var = uv8.b;
                if (pv8Var != null) {
                    d35Var.put(Long.valueOf(j), pv8Var);
                }
                if (d35Var.get(Long.valueOf(j)) == null) {
                    uv8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                uv8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) uv8.d.remove(Long.valueOf(j));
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
                n09 n09Var = (n09) obj;
                Activity v0 = cn.v0();
                e T3 = LaunchActivity.T();
                if (!PhotoViewer.r0().W0()) {
                    if (T3 != null) {
                        if (!T3.hasShownSheet()) {
                            h8cVar = T3.getResourceProvider();
                        }
                    }
                    new sib(v0, h8cVar, this.b, 15, "", new k09(n09Var, (byte) 0), 0L).show();
                    break;
                }
                h8cVar = new cb3();
                new sib(v0, h8cVar, this.b, 15, "", new k09(n09Var, (byte) 0), 0L).show();
        }
    }

    public /* synthetic */ jv(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
