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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        byte b2 = 8;
        trb trbVar = null;
        int i2 = 0;
        byte b3 = 1;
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
                o30 o30Var = (o30) ((uh2) obj).c;
                String str = egc.a;
                qa3 qa3Var = ((y64) o30Var).a.s;
                uj U = qa3Var.U();
                qa3Var.V(U, 1010, new pa3(U, j));
                break;
            case 3:
                ((ru0) obj).presentFragment(cv1.fa(j));
                break;
            case 4:
                ((ez0) obj).a(j);
                break;
            case 5:
                a71 a71Var = (a71) obj;
                a71Var.getClass();
                w21 Q = e31.b0(a71Var).Q(R.raw.ic_delete, 36, xd6.a0(null, null, 2131752618, hl.j0(j, false, false)));
                Q.s = false;
                Q.j();
                break;
            case 6:
                ((oy1) obj).presentFragment(cv1.fa(j));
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
                    if ((f12Var.Q() > hl.M(20.0f) && !m42Var.C0 && !m42Var.L0) || SystemClock.uptimeMillis() >= j) {
                        m42Var.P0 = null;
                        trb trbVar2 = m42Var.a;
                        Context context = (eVar == null || eVar.getParentActivity() == null) ? m42Var.getContext() : eVar.getParentActivity();
                        if (context != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, context);
                            String M0 = xd6.M0(2131742848, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M0;
                            k42 k42Var = new k42(m42Var, context);
                            k42Var.setTextSize(1, 18.0f);
                            vsb.X(k42Var, xrb.j5, trbVar2);
                            vsb.D(k42Var, xrb.t5, trbVar2);
                            k42Var.setHint(xd6.M0(2131742812, null));
                            k42Var.setText(m42Var.t0);
                            k42Var.setSelection(k42Var.length());
                            k42Var.setInputType(147457);
                            k42Var.setMaxLines(5);
                            k42Var.setImeOptions(6);
                            vsb.F(k42Var, xrb.k6, xrb.l6, xrb.p7, trbVar2);
                            k42Var.setBackground(null);
                            k42Var.setPadding(0, hl.M(10.0f), hl.M(48.0f), hl.M(10.0f));
                            ch2 ch2Var = new ch2(1, trbVar2, context);
                            int i3 = xrb.i6;
                            hf0 f0 = xrb.f0(xrb.v0(i3, trbVar2), 7, hl.M(12.0f));
                            rsb M = vsb.M(i3);
                            ch2Var.setBackground(f0);
                            vsb.j(ch2Var, f0, null, M, trbVar2);
                            ch2Var.e(xd6.M0(2131742719, null), "", !m42Var.u0 || m42Var.getPublicKey() == null, false, false);
                            ch2Var.setMultiline(true);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ch2Var.getCheckBoxView().getLayoutParams();
                            layoutParams.topMargin = 0;
                            layoutParams.gravity = (xd6.a0 ? 5 : 3) | 16;
                            ch2Var.getCheckBoxView().setLayoutParams(layoutParams);
                            ch2Var.setPadding(xd6.a0 ? hl.M(4.0f) : 0, hl.M(12.0f), xd6.a0 ? 0 : hl.M(4.0f), hl.M(12.0f));
                            ch2Var.setEnabled(m42Var.getPublicKey() != null);
                            ch2Var.setOnClickListener(new qd(ch2Var, (byte) 1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            linearLayout.addView(k42Var, rwe.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                            linearLayout.addView(ch2Var, rwe.t(-1, -2, 83, 8, 0, 8, 0));
                            idVar.H = (byte) 6;
                            alertDialog$Builder.n(linearLayout);
                            idVar.a = hl.M(292.0f);
                            alertDialog$Builder.g(xd6.M0(2131752562, null), new h22((byte) 6));
                            alertDialog$Builder.j(xd6.M0(2131754479, null), new ie((Object) m42Var, (Object) k42Var, (Object) ch2Var, (byte) 22));
                            m42Var.U0 = idVar;
                            idVar.k0 = false;
                            idVar.setOnShowListener(new ig(k42Var, (byte) 3));
                            idVar.setOnDismissListener(new o1(m42Var, (byte) 15));
                            idVar.create();
                            Window window = idVar.getWindow();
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
                            idVar.show();
                            View c = idVar.c(-1);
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
                c82 c82Var = (c82) obj;
                jj.J(c82Var.b.Z1.getParentActivity(), j, new al6(c82Var, (byte) 17), c82Var.a);
                break;
            case 9:
                hl.d3(new ma2((qt0) obj, n7f.b(n7f.c(j)), (byte) 14));
                break;
            case 10:
                hp2 hp2Var = (hp2) obj;
                ef7.s1(hp2Var.a).Z2(this.b, hp2Var.o1, true, false, new vo2(hp2Var, b3));
                break;
            case 11:
                pp2 pp2Var = (pp2) obj;
                pp2Var.i = null;
                pp2Var.g.l(j);
                pp2Var.l++;
                pp2Var.a();
                op2 op2Var = pp2Var.h;
                if (op2Var != null) {
                    op2Var.V();
                    break;
                }
                break;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                break;
            case 13:
                ((bh3) obj).s.g0(j, false);
                break;
            case 14:
                gk3 gk3Var = (gk3) obj;
                gk3Var.T4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(th7.a(j, 0L));
                gk3Var.E2.q(gk3Var, arrayList, null, false, gk3Var.L2, gk3Var.M2, gk3Var.N2, null);
                break;
            case 15:
                z0a z0aVar = (z0a) obj;
                z0aVar.getClass();
                try {
                    uh7.a0(z0aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 16:
                ((lb5) obj).f1(j, false);
                break;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                break;
            case 18:
                ((j86) obj).presentFragment(cv1.fa(j));
                break;
            case 19:
                rf6 rf6Var = (rf6) obj;
                ArrayList arrayList2 = rf6Var.b;
                ik6 ik6Var = rf6Var.a;
                qf6 qf6Var = (qf6) ik6Var.f(j);
                ik6Var.l(j);
                if (qf6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = rf6Var.getMessagesController().j1(qf6Var.a);
                    tL_messages_editMessage.id = qf6Var.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    rf6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new jf6(rf6Var, b3));
                    arrayList2.remove(qf6Var);
                    rf6Var.l(qf6Var, 1);
                    hl.d3(new mf6(rf6Var, qf6Var, r9 ? (byte) 1 : (byte) 0));
                    if (arrayList2.isEmpty()) {
                        rf6Var.r(true);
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
                ((pw7) obj).a(Long.valueOf(j));
                break;
            case 22:
                yv7.b.add(Long.valueOf(j));
                yv7.j(j, 60000L);
                ((qf7) obj).run();
                w21 Q2 = yv7.h().Q(R.raw.contact_check, 36, xd6.M0(2131749500, null));
                Q2.u = true;
                Q2.j();
                break;
            case 23:
                ((n88) obj).a.a0(j <= 0);
                break;
            case 24:
                hl.e3((e98) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                break;
            case 25:
                yg8 yg8Var = (yg8) obj;
                yg8Var.getClass();
                yg8Var.h("seekTo(" + Math.round(j / 1000.0f) + ", true);");
                hl.e3(new ug8(yg8Var, (byte) 1), 100L);
                break;
            case 26:
                ai8 ai8Var = (ai8) obj;
                xu4 xu4Var = fi8.b;
                if (ai8Var != null) {
                    xu4Var.put(Long.valueOf(j), ai8Var);
                }
                if (xu4Var.get(Long.valueOf(j)) == null) {
                    fi8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                ArrayList arrayList3 = (ArrayList) fi8.d.remove(Long.valueOf(j));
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
                xm8 xm8Var = (xm8) obj;
                Activity v0 = hl.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            trbVar = S2.getResourceProvider();
                        }
                    }
                    new x2b(v0, trbVar, this.b, 15, "", new um8(xm8Var, (byte) 0), 0L).show();
                    break;
                }
                trbVar = new j63();
                new x2b(v0, trbVar, this.b, 15, "", new um8(xm8Var, (byte) 0), 0L).show();
            case 28:
                nk9 nk9Var = (nk9) obj;
                jj.J(nk9Var.getParentActivity(), j, new es8(nk9Var, b2), nk9Var.getResourceProvider());
                break;
            default:
                l6a l6aVar = (l6a) obj;
                HashSet hashSet = l6aVar.Z1;
                hashSet.remove(Long.valueOf(j));
                l6aVar.T1.b(true, hashSet, new g6a(l6aVar, (byte) 4), null);
                l6aVar.j1(true, false);
                break;
        }
    }

    public /* synthetic */ jt(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
