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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gu(long j, Object obj, byte b) {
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
        ewb ewbVar = null;
        int i3 = 0;
        byte b3 = 1;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ox oxVar = (ox) obj;
                if (oxVar != null) {
                    oxVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new hw1(xz6.k(j, "user_id")));
                    break;
                }
                break;
            case 1:
                p40 p40Var = (p40) ((t30) obj).c;
                if (j == p40Var.o && (i = p40Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    p40Var.w = false;
                    p40Var.u(3);
                    p40Var.i.removeCallbacks(p40Var.D);
                    p40Var.h.b("recording started: retainedDurationMs=" + p40.t(p40Var.p));
                    break;
                }
                break;
            case 2:
                w40 w40Var = (w40) ((jj2) obj).c;
                String str = nkc.a;
                lc3 lc3Var = ((v84) w40Var).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1010, new kc3(U, j));
                break;
            case 3:
                ((aw0) obj).presentFragment(hw1.ha(j));
                break;
            case 4:
                ((m01) obj).a(j);
                break;
            case 5:
                i81 i81Var = (i81) obj;
                i81Var.getClass();
                e41 Q = m41.b0(i81Var).Q(R.raw.ic_delete, 36, jh6.a0(null, null, 2131752620, am.j0(j, false, false)));
                Q.s = false;
                Q.j();
                break;
            case 6:
                ((sz1) obj).presentFragment(hw1.ha(j));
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
                    if ((k22Var.J() > am.M(20.0f) && !u52Var.M0 && !u52Var.V0) || SystemClock.uptimeMillis() >= j) {
                        u52Var.Z0 = null;
                        ewb ewbVar2 = u52Var.c;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? u52Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, context);
                            String M0 = jh6.M0(2131742775, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            s52 s52Var = new s52(u52Var, context);
                            s52Var.setTextSize(1, 18.0f);
                            hxb.X(s52Var, jwb.j5, ewbVar2);
                            hxb.D(s52Var, jwb.t5, ewbVar2);
                            s52Var.setHint(jh6.M0(2131742739, null));
                            s52Var.setText(u52Var.E0);
                            s52Var.setSelection(s52Var.length());
                            s52Var.setInputType(147457);
                            s52Var.setMaxLines(5);
                            s52Var.setImeOptions(6);
                            hxb.F(s52Var, jwb.k6, jwb.l6, jwb.p7, ewbVar2);
                            s52Var.setBackground(null);
                            s52Var.setPadding(0, am.M(10.0f), am.M(48.0f), am.M(10.0f));
                            ri2 ri2Var = new ri2(1, ewbVar2, context);
                            int i4 = jwb.i6;
                            pg0 f0 = jwb.f0(jwb.w0(i4, ewbVar2), 7, am.M(12.0f));
                            dxb M = hxb.M(i4);
                            ri2Var.setBackground(f0);
                            hxb.j(ri2Var, f0, null, M, ewbVar2);
                            ri2Var.e(jh6.M0(2131742646, null), "", !u52Var.F0 || u52Var.getPublicKey() == null, false, false);
                            ri2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (jh6.a0 ? 5 : 3) | 16;
                            ri2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            ri2Var.setPadding(jh6.a0 ? am.M(4.0f) : 0, am.M(12.0f), jh6.a0 ? 0 : am.M(4.0f), am.M(12.0f));
                            ri2Var.setEnabled(u52Var.getPublicKey() != null);
                            ri2Var.setOnClickListener(new ke(ri2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(s52Var, b1f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(ri2Var, b1f.t(-1, -2, 83, 8, 0, 8, 0));
                            ceVar.H = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            ceVar.a = am.M(292.0f);
                            alertDialog$Builder.g(jh6.M0(2131752564, null), new p32((byte) 6));
                            alertDialog$Builder.j(jh6.M0(2131754479, null), new bf((Object) u52Var, (Object) s52Var, (Object) ri2Var, (byte) 22));
                            u52Var.e1 = ceVar;
                            ceVar.k0 = false;
                            ceVar.setOnShowListener(new bh(s52Var, (byte) 3));
                            ceVar.setOnDismissListener(new o1(u52Var, (byte) 15));
                            ceVar.create();
                            Window window = ceVar.getWindow();
                            int i5 = b32Var.g0;
                            int i6 = b32Var.h0;
                            fz fzVar = b32Var.T;
                            int max = (i6 - fzVar.c) - Math.max(fzVar.g, fzVar.e);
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
                            ceVar.show();
                            View d = ceVar.d(-1);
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
                ck.I(q92Var.d.k1.getParentActivity(), j, new ou9((Object) q92Var, (byte) 23), q92Var.c);
                break;
            case 9:
                am.f3(new bc2((zu0) obj, ccf.b(ccf.c(j)), (byte) 14));
                break;
            case 10:
                wq2 wq2Var = (wq2) obj;
                li7.s1(wq2Var.a).Z2(this.b, wq2Var.k1, true, false, new kq2(wq2Var, b3));
                break;
            case 11:
                er2 er2Var = (er2) obj;
                er2Var.i = null;
                er2Var.g.l(j);
                er2Var.l++;
                er2Var.a();
                dr2 dr2Var = er2Var.h;
                if (dr2Var != null) {
                    dr2Var.Z();
                    break;
                }
                break;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                break;
            case 13:
                ((yi3) obj).s.g0(j, false);
                break;
            case 14:
                am3 am3Var = (am3) obj;
                am3Var.V4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(yk7.a(j, 0L));
                am3Var.E2.t(am3Var, arrayList, null, false, am3Var.L2, am3Var.M2, am3Var.N2, null);
                break;
            case 15:
                v4a v4aVar = (v4a) obj;
                v4aVar.getClass();
                try {
                    zk7.a0(v4aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 16:
                ((xe5) obj).Z0(j, false);
                break;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                break;
            case 18:
                ((vb6) obj).presentFragment(hw1.ha(j));
                break;
            case 19:
                dj6 dj6Var = (dj6) obj;
                ArrayList arrayList2 = dj6Var.b;
                vn6 vn6Var = dj6Var.a;
                cj6 cj6Var = (cj6) vn6Var.f(j);
                vn6Var.l(j);
                if (cj6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = dj6Var.getMessagesController().j1(cj6Var.a);
                    tL_messages_editMessage.id = cj6Var.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    dj6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new vi6(dj6Var, b3));
                    arrayList2.remove(cj6Var);
                    dj6Var.l(cj6Var, 1);
                    am.f3(new yi6(dj6Var, cj6Var, r9 ? (byte) 1 : (byte) 0));
                    if (arrayList2.isEmpty()) {
                        dj6Var.r(true);
                        break;
                    }
                }
                break;
            case 20:
                hw1 hw1Var = ((yq1) obj).f;
                hw1Var.N5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == hw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                hw1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 21:
                ((qs7) obj).a(Long.valueOf(j));
                break;
            case 22:
                b08.b.add(Long.valueOf(j));
                b08.j(j, 60000L);
                ((fi7) obj).run();
                e41 Q2 = b08.h().Q(R.raw.contact_check, 36, jh6.M0(2131749484, null));
                Q2.u = true;
                Q2.j();
                break;
            case 23:
                ((tc8) obj).a.U(j <= 0);
                break;
            case 24:
                am.g3((kd8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                break;
            case 25:
                gl8 gl8Var = (gl8) obj;
                gl8Var.getClass();
                gl8Var.h("seekTo(" + Math.round(j / 1000.0f) + ", true);");
                am.g3(new cl8(gl8Var, (byte) 1), 100L);
                break;
            case 26:
                hm8 hm8Var = (hm8) obj;
                fx4 fx4Var = mm8.b;
                if (hm8Var != null) {
                    fx4Var.put(Long.valueOf(j), hm8Var);
                }
                if (fx4Var.get(Long.valueOf(j)) == null) {
                    mm8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                mm8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) mm8.d.remove(Long.valueOf(j));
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
                dr8 dr8Var = (dr8) obj;
                Activity v0 = am.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            ewbVar = S2.getResourceProvider();
                        }
                    }
                    new i7b(v0, ewbVar, this.b, 15, "", new ar8(dr8Var, (byte) 0), 0L).show();
                    break;
                }
                ewbVar = new e83();
                new i7b(v0, ewbVar, this.b, 15, "", new ar8(dr8Var, (byte) 0), 0L).show();
            case 28:
                ko9 ko9Var = (ko9) obj;
                ck.I(ko9Var.getParentActivity(), j, new q79(ko9Var, b2), ko9Var.getResourceProvider());
                break;
            default:
                jaa jaaVar = (jaa) obj;
                HashSet hashSet = jaaVar.V1;
                hashSet.remove(Long.valueOf(j));
                jaaVar.P1.b(true, hashSet, new eaa(jaaVar, (byte) 4), null);
                jaaVar.d1(true, false);
                break;
        }
    }

    public /* synthetic */ gu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
