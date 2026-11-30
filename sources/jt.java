// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jt(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        kqb kqbVar = null;
        int i2 = 0;
        byte b2 = 1;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                sw swVar = (sw) obj;
                if (swVar != null) {
                    swVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new cv1(uv6.k(j, "user_id")));
                    break;
                }
                break;
            case 1:
                h30 h30Var = (h30) ((m20) obj).c;
                if (j == h30Var.o && (i = h30Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    h30Var.w = false;
                    h30Var.s(3);
                    h30Var.i.removeCallbacks(h30Var.D);
                    h30Var.h.b("recording started: retainedDurationMs=" + h30.r(h30Var.p));
                    break;
                }
                break;
            case 2:
                o30 o30Var = (o30) ((th2) obj).c;
                String str = xec.a;
                na3 na3Var = ((w64) o30Var).a.s;
                tj U = na3Var.U();
                na3Var.V(U, 1010, new ma3(U, j));
                break;
            case 3:
                ((ru0) obj).presentFragment(cv1.ga(j));
                break;
            case 4:
                ((ez0) obj).a(j);
                break;
            case 5:
                a71 a71Var = (a71) obj;
                a71Var.getClass();
                w21 Q = e31.b0(a71Var).Q(R.raw.ic_delete, 36, sc6.a0(null, null, 2131752618, gl.j0(j, false, false)));
                Q.s = false;
                Q.j();
                break;
            case 6:
                ((oy1) obj).presentFragment(cv1.ga(j));
                break;
            case 7:
                m42 m42Var = (m42) obj;
                s12 s12Var = m42Var.b;
                if (m42Var.L || !m42Var.M0 || !m42Var.isShown()) {
                    m42Var.P0 = null;
                    break;
                } else {
                    f12 f12Var = s12Var.o3;
                    e eVar = s12Var.Z1;
                    if ((f12Var.Q() > gl.M(20.0f) && !m42Var.C0 && !m42Var.L0) || SystemClock.uptimeMillis() >= j) {
                        m42Var.P0 = null;
                        kqb kqbVar2 = m42Var.a;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? m42Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar2, context);
                            String M0 = sc6.M0(2131742848, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            k42 k42Var = new k42(m42Var, context);
                            k42Var.setTextSize(1, 18.0f);
                            nrb.X(k42Var, pqb.j5, kqbVar2);
                            nrb.D(k42Var, pqb.t5, kqbVar2);
                            k42Var.setHint(sc6.M0(2131742812, null));
                            k42Var.setText(m42Var.t0);
                            k42Var.setSelection(k42Var.length());
                            k42Var.setInputType(147457);
                            k42Var.setMaxLines(5);
                            k42Var.setImeOptions(6);
                            nrb.F(k42Var, pqb.k6, pqb.l6, pqb.p7, kqbVar2);
                            k42Var.setBackground(null);
                            k42Var.setPadding(0, gl.M(10.0f), gl.M(48.0f), gl.M(10.0f));
                            bh2 bh2Var = new bh2(1, kqbVar2, context);
                            int i3 = pqb.i6;
                            hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar2), 7, gl.M(12.0f));
                            jrb M = nrb.M(i3);
                            bh2Var.setBackground(f0);
                            nrb.j(bh2Var, f0, null, M, kqbVar2);
                            bh2Var.e(sc6.M0(2131742719, null), "", !m42Var.u0 || m42Var.getPublicKey() == null, false, false);
                            bh2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (sc6.a0 ? 5 : 3) | 16;
                            bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            bh2Var.setPadding(sc6.a0 ? gl.M(4.0f) : 0, gl.M(12.0f), sc6.a0 ? 0 : gl.M(4.0f), gl.M(12.0f));
                            bh2Var.setEnabled(m42Var.getPublicKey() != null);
                            bh2Var.setOnClickListener(new pd(bh2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(k42Var, que.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(bh2Var, que.t(-1, -2, 83, 8, 0, 8, 0));
                            hdVar.H = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            hdVar.a = gl.M(292.0f);
                            alertDialog$Builder.g(sc6.M0(2131752562, null), new h22((byte) 5));
                            alertDialog$Builder.j(sc6.M0(2131754479, null), new he((Object) m42Var, (Object) k42Var, (Object) bh2Var, (byte) 22));
                            m42Var.U0 = hdVar;
                            hdVar.k0 = false;
                            hdVar.setOnShowListener(new hg(k42Var, (byte) 3));
                            hdVar.setOnDismissListener(new o1(m42Var, (byte) 15));
                            hdVar.create();
                            Window window = hdVar.getWindow();
                            Rect rect = new Rect();
                            s12Var.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                            if (window != null && rect.height() > 0) {
                                WindowManager.LayoutParams attributes = window.getAttributes();
                                View decorView = window.getDecorView();
                                int i4 = attributes.width;
                                if (i4 <= 0) {
                                    i4 = rect.width();
                                }
                                decorView.measure(View.MeasureSpec.makeMeasureSpec(i4, attributes.width > 0 ? TLObject.FLAG_30 : Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(rect.height(), TLObject.FLAG_31));
                                attributes.gravity = 49;
                                attributes.y = Math.max(0, (rect.height() - decorView.getMeasuredHeight()) / 2);
                                window.setAttributes(attributes);
                            }
                            hdVar.show();
                            View c = hdVar.c(-1);
                            if ((c instanceof TextView) && !TextUtils.isEmpty(m42Var.t0)) {
                                k42Var.addTextChangedListener(new l42(k42Var, (TextView) c));
                                break;
                            }
                        }
                    } else {
                        m42Var.postDelayed(m42Var.P0, 32L);
                        break;
                    }
                }
                break;
            case 8:
                b82 b82Var = (b82) obj;
                ij.J(b82Var.b.Z1.getParentActivity(), j, new wj6(b82Var, (byte) 18), b82Var.a);
                break;
            case 9:
                gl.d3(new la2((qt0) obj, u5f.b(u5f.c(j)), (byte) 14));
                break;
            case 10:
                gp2 gp2Var = (gp2) obj;
                ce7.s1(gp2Var.a).Z2(this.b, gp2Var.o1, true, false, new uo2(gp2Var, b2));
                break;
            case 11:
                op2 op2Var = (op2) obj;
                op2Var.i = null;
                op2Var.g.l(j);
                op2Var.l++;
                op2Var.a();
                np2 np2Var = op2Var.h;
                if (np2Var != null) {
                    np2Var.W();
                    break;
                }
                break;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                break;
            case 13:
                ((yg3) obj).s.g0(j, false);
                break;
            case 14:
                dk3 dk3Var = (dk3) obj;
                dk3Var.T4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(qg7.a(j, 0L));
                dk3Var.E2.q(dk3Var, arrayList, null, false, dk3Var.L2, dk3Var.M2, dk3Var.N2, null);
                break;
            case 15:
                sz9 sz9Var = (sz9) obj;
                sz9Var.getClass();
                try {
                    rg7.a0(sz9Var.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 16:
                ((ha5) obj).f1(j, false);
                break;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                break;
            case 18:
                ((g76) obj).presentFragment(cv1.ga(j));
                break;
            case 19:
                me6 me6Var = (me6) obj;
                ArrayList arrayList2 = me6Var.b;
                ej6 ej6Var = me6Var.a;
                le6 le6Var = (le6) ej6Var.f(j);
                ej6Var.l(j);
                if (le6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = me6Var.getMessagesController().j1(le6Var.a);
                    tL_messages_editMessage.id = le6Var.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    me6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ee6(me6Var, b2));
                    arrayList2.remove(le6Var);
                    me6Var.l(le6Var, 1);
                    gl.d3(new he6(me6Var, le6Var, r8 ? (byte) 1 : (byte) 0));
                    if (arrayList2.isEmpty()) {
                        me6Var.r(true);
                        break;
                    }
                }
                break;
            case 20:
                cv1 cv1Var = ((qp1) obj).f;
                cv1Var.L5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == cv1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                cv1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 21:
                ((iv7) obj).a(Long.valueOf(j));
                break;
            case 22:
                qu7.b.add(Long.valueOf(j));
                qu7.j(j, 60000L);
                ((oe7) obj).run();
                w21 Q2 = qu7.h().Q(R.raw.contact_check, 36, sc6.M0(2131749500, null));
                Q2.u = true;
                Q2.j();
                break;
            case 23:
                ((g78) obj).a.a0(j <= 0);
                break;
            case 24:
                gl.e3((x78) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                break;
            case 25:
                qf8 qf8Var = (qf8) obj;
                qf8Var.getClass();
                qf8Var.h("seekTo(" + Math.round(j / 1000.0f) + ", true);");
                gl.e3(new mf8(qf8Var, (byte) 1), 100L);
                break;
            case 26:
                sg8 sg8Var = (sg8) obj;
                ou4 ou4Var = xg8.b;
                if (sg8Var != null) {
                    ou4Var.put(Long.valueOf(j), sg8Var);
                }
                if (ou4Var.get(Long.valueOf(j)) == null) {
                    xg8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                ArrayList arrayList3 = (ArrayList) xg8.d.remove(Long.valueOf(j));
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((Runnable) obj2).run();
                    }
                    break;
                }
                break;
            case 27:
                ol8 ol8Var = (ol8) obj;
                Activity v0 = gl.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.q0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            kqbVar = S2.getResourceProvider();
                        }
                    }
                    new r1b(v0, kqbVar, this.b, 15, "", new ll8(ol8Var, (byte) 0), 0L).show();
                    break;
                }
                kqbVar = new g63();
                new r1b(v0, kqbVar, this.b, 15, "", new ll8(ol8Var, (byte) 0), 0L).show();
            case 28:
                gj9 gj9Var = (gj9) obj;
                ij.J(gj9Var.getParentActivity(), j, new gh9(gj9Var, b2), gj9Var.getResourceProvider());
                break;
            default:
                e5a e5aVar = (e5a) obj;
                HashSet hashSet = e5aVar.Z1;
                hashSet.remove(Long.valueOf(j));
                e5aVar.T1.b(true, hashSet, new z4a(e5aVar, (byte) 4), null);
                e5aVar.j1(true, false);
                break;
        }
    }

    public /* synthetic */ jt(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
