// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t implements o79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        ag4 ag4Var;
        fg4 fg4Var = (fg4) this.b;
        if (fg4Var.getParentActivity() == null || (ag4Var = (ag4) fg4Var.T.get(i)) == null) {
            return;
        }
        View.OnClickListener onClickListener = ag4Var.c;
        if (onClickListener != null) {
            onClickListener.onClick(view);
            return;
        }
        int i2 = ag4Var.a;
        if (i2 == 1) {
            vhf vhfVar = (vhf) view;
            fg4Var.J0(ag4Var, vhfVar.getName(), vhfVar.getCurrentObject(), ag4Var.g);
            return;
        }
        byte b = 0;
        if (i2 == 7) {
            of4 of4Var = new of4(fg4Var, ag4Var, b);
            if (fg4Var.c.x.f) {
                fg4Var.G0(of4Var, false);
                return;
            } else {
                of4Var.run();
                return;
            }
        }
        if (i2 == 8 || (i2 == 4 && ag4Var.k == R.drawable.msg2_link2)) {
            xc7 xc7Var = fg4Var.r;
            boolean z = fg4Var.s;
            yx0 yx0Var = yx0.H;
            if (z && fg4Var.c.x.f) {
                float f = -fg4Var.U;
                fg4Var.U = f;
                pm.F3(f, view, null);
                yx0Var.a();
                fg4Var.w = true;
                yh5 yh5Var = fg4Var.V;
                if ((yh5Var == null || !yh5Var.c0) && (fg4Var.fragmentView instanceof FrameLayout)) {
                    yh5 yh5Var2 = new yh5(fg4Var.getParentActivity(), 1);
                    yh5Var2.r(true);
                    yh5Var2.d = 2300L;
                    yh5Var2.a0 = true;
                    yh5Var2.e = true;
                    yh5Var2.o(11.0f, 6.0f, 11.0f, 7.0f);
                    yh5Var2.y0 = -pm.M(10.0f);
                    fg4Var.V = yh5Var2;
                    yh5Var2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                    yh5Var2.l(fg4Var.getBaseSimpleGlass().c, null);
                    yh5Var2.v(md6.M0(2131750698, null));
                    yh5Var2.u0 = new qi(yh5Var2, (byte) 2);
                    ((FrameLayout) fg4Var.fragmentView).addView(yh5Var2, f2i.e(-1, jq7.f2, 55));
                    yh5Var2.A(fg4Var.c, true);
                    return;
                }
                return;
            }
            if (!TextUtils.isEmpty(fg4Var.x) || !TextUtils.isEmpty(xc7Var.b)) {
                int i3 = fg4Var.H;
                int i4 = rd7.A5;
                if ((i3 & (-1537)) == 0 && fg4Var.K.isEmpty() && !fg4Var.J.isEmpty()) {
                    fg4Var.G0(new mf4(fg4Var, (byte) 1), false);
                    return;
                }
            }
            float f2 = -fg4Var.U;
            fg4Var.U = f2;
            pm.F3(f2, view, null);
            yx0Var.a();
            if (TextUtils.isEmpty(fg4Var.x) && TextUtils.isEmpty(xc7Var.b)) {
                dja.u(null, 2131750685, d41.b0(fg4Var), null);
                return;
            }
            int i5 = fg4Var.H;
            int i6 = rd7.A5;
            if ((i5 & (-1537)) != 0) {
                if (fg4Var.K.isEmpty()) {
                    dja.u(null, 2131750683, d41.b0(fg4Var), null);
                    return;
                } else {
                    dja.u(null, 2131750682, d41.b0(fg4Var), null);
                    return;
                }
            }
            if (fg4Var.J.isEmpty()) {
                dja.u(null, 2131750686, d41.b0(fg4Var), null);
            } else {
                dja.u(null, 2131750684, d41.b0(fg4Var), null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o79
    public final void f(int i, View view) {
        a5c m5cVar;
        uzc uzcVar;
        fd0 fd0Var;
        jlb jlbVar;
        String M0;
        String a0;
        x7b x7bVar;
        rx2 rx2Var;
        a aVar;
        dsb dsbVar;
        en enVar;
        uzc uzcVar2;
        int i2 = 3;
        byte b = 7;
        byte b2 = 2;
        int i3 = 4;
        int i4 = -1;
        Object obj = null;
        ghb ghbVar = null;
        r14 = null;
        r14 = null;
        ox2 O = null;
        obj = null;
        byte b3 = 0;
        b3 = 0;
        switch (this.a) {
            case 0:
                ((a1) this.b).P2.G(i - 1);
                break;
            case 1:
                ((e0) this.b).a2.G(i - 1);
                break;
            case 2:
                ((fc) this.b).P0(i);
                break;
            case 3:
                dd ddVar = ((zc) this.b).w;
                zc zcVar = ddVar.H;
                if (i >= 0) {
                    ArrayList arrayList = ddVar.V;
                    if (i < arrayList.size() && ((ad) arrayList.get(i)).b != null) {
                        wfd wfdVar = ((ad) arrayList.get(i)).b;
                        oc ocVar = ddVar.y;
                        bka bkaVar = ddVar.c;
                        if (bkaVar.L) {
                            dgd dgdVar = (dgd) ocVar.h;
                            int i5 = ocVar.a;
                            String str = ddVar.I;
                            if (!TextUtils.isEmpty(str) && wfdVar != null && !TextUtils.isEmpty(wfdVar.id)) {
                                ArrayList e = ocVar.e(str);
                                for (int size = e.size() - 1; size >= 0; size--) {
                                    if (TextUtils.equals(((wfd) e.get(size)).id, wfdVar.id)) {
                                        e.remove(size);
                                    }
                                }
                                e.add(0, wfdVar);
                                while (e.size() > 4) {
                                    vd4.w(1, e);
                                }
                                int size2 = e.size();
                                int i6 = 0;
                                while (i6 < size2) {
                                    Object obj2 = e.get(i6);
                                    i6++;
                                    i3 += ((wfd) obj2).getObjectSize();
                                }
                                SerializedData serializedData = new SerializedData(i3);
                                serializedData.writeInt32(e.size());
                                int size3 = e.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj3 = e.get(i7);
                                    i7++;
                                    ((wfd) obj3).serializeToStream(serializedData);
                                }
                                String f = Utilities.f(serializedData.toByteArray());
                                serializedData.cleanup();
                                rd7.w1(i5).d4.edit().putString("agentRecentModels_" + str, f).apply();
                            }
                            if (dgdVar == null || !TextUtils.equals(dgdVar.model, wfdVar.id)) {
                                ddVar.P = wfdVar.id;
                                zcVar.c.f();
                                dgd dgdVar2 = (dgd) ocVar.h;
                                if (dgdVar2 != null) {
                                    dgdVar2.model = wfdVar.id;
                                    dgdVar2.model_name = wfdVar.name;
                                    dgdVar2.effort_supported = wfdVar.effort_supported;
                                    ocVar.i();
                                }
                                c0e c0eVar = new c0e();
                                c0eVar.model = wfdVar.id;
                                ConnectionsManager.getInstance(i5).sendRequestTyped(c0eVar, new mc(b3), new nc(ocVar, (byte) 2));
                            }
                            if (zcVar.a.isFocused()) {
                                pm.x1(zcVar.a);
                            }
                            bkaVar.a(true);
                            break;
                        }
                    }
                }
                break;
            case 4:
                pt ptVar = (pt) this.b;
                if (i >= 0 && i < ptVar.h.size()) {
                    byte b4 = ((ot) ptVar.h.get(i)).d;
                    if (b4 == 1) {
                        iwb iwbVar = ptVar.d;
                        boolean z = !iwbVar.keep_archived_unmuted;
                        iwbVar.keep_archived_unmuted = z;
                        ((ase) view).setChecked(z);
                        ptVar.c = true;
                        break;
                    } else if (b4 == 4) {
                        iwb iwbVar2 = ptVar.d;
                        boolean z2 = !iwbVar2.keep_archived_folders;
                        iwbVar2.keep_archived_folders = z2;
                        ((ase) view).setChecked(z2);
                        ptVar.c = true;
                        break;
                    } else if (b4 == 7) {
                        if (!ptVar.getUserConfig().p() && !ptVar.getMessagesController().r4.d1.f && !ptVar.d.archive_and_mute_new_noncontact_peers) {
                            o31 o31Var = new o31(ptVar.getParentActivity(), ptVar.getResourceProvider());
                            o31Var.b.setText(pm.S2(md6.M0(2131743217, null), eve.pj, 0, new b1(ptVar, (byte) 21), null));
                            o31Var.b.setSingleLine(false);
                            o31Var.b.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
                            o31Var.a.setImageResource(R.drawable.msg_settings_premium);
                            w31.g(ptVar, o31Var, 3500).j();
                            int i8 = -ptVar.e;
                            ptVar.e = i8;
                            pm.F3(i8, view, null);
                            yx0.H.a();
                            break;
                        } else {
                            iwb iwbVar3 = ptVar.d;
                            boolean z3 = !iwbVar3.archive_and_mute_new_noncontact_peers;
                            iwbVar3.archive_and_mute_new_noncontact_peers = z3;
                            ((ase) view).setChecked(z3);
                            ptVar.c = true;
                            break;
                        }
                    }
                }
                break;
            case 5:
                tt ttVar = (tt) this.b;
                if (i >= ttVar.y && i < ttVar.H && ttVar.getParentActivity() != null) {
                    vzc vzcVar = (vzc) ttVar.h.get(i - ttVar.y);
                    if (vzcVar.set.id != 0) {
                        m5cVar = new k5c();
                        uzcVar = vzcVar.set;
                        m5cVar.id = uzcVar.id;
                    } else {
                        m5cVar = new m5c();
                        uzcVar = vzcVar.set;
                        m5cVar.short_name = uzcVar.short_name;
                    }
                    a5c a5cVar = m5cVar;
                    a5cVar.access_hash = uzcVar.access_hash;
                    i2b i2bVar = new i2b(ttVar.getParentActivity(), ttVar, a5cVar, null, null, null);
                    i2bVar.V1 = new yy6(ttVar, view, vzcVar, b);
                    ttVar.showDialog(i2bVar);
                    break;
                }
                break;
            case 6:
                cp9 cp9Var = (cp9) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp9Var.getParentActivity());
                    alertDialog$Builder.a.V = md6.M0(2131753875, null);
                    alertDialog$Builder.e(new CharSequence[]{md6.M0(2131753874, null), md6.M0(2131753873, null)}, new m40(cp9Var, b3));
                    cp9Var.showDialog(alertDialog$Builder.a);
                    break;
                }
                break;
            case 7:
                gd0 gd0Var = (gd0) this.b;
                xs xsVar = gd0Var.l3;
                kd0 kd0Var = gd0Var.n3;
                if (view instanceof hd0) {
                    hd0 hd0Var = (hd0) view;
                    if (!hd0Var.d) {
                        fd0 fd0Var2 = hd0Var.a;
                        gd0Var.k3 = fd0Var2.a;
                        kd0Var.a.b(fd0Var2, false);
                        if (xsVar != null) {
                            xsVar.f();
                        }
                        kd0Var.B0();
                        break;
                    }
                }
                if (gd0Var.k3 != 1 && (fd0Var = gd0Var.m3) != null) {
                    gd0Var.k3 = 1;
                    kd0Var.a.b(fd0Var, true);
                    if (xsVar != null) {
                        xsVar.f();
                    }
                    kd0Var.B0();
                    break;
                } else if (kd0Var.U == null) {
                    if (!kd0Var.a.w) {
                        kd0Var.v0(true, true, true);
                    }
                    fd0 fd0Var3 = kd0Var.a.h;
                    boolean[] zArr = {false};
                    pm.Z2(kd0Var.getParentActivity(), kd0Var.getClassGuid());
                    xc0 xc0Var = new xc0(kd0Var, kd0Var.getParentActivity());
                    kd0Var.U = xc0Var;
                    xc0Var.D();
                    kd0Var.U.M0 = false;
                    kd0Var.h = true;
                    kd0Var.e.setBackground(new BitmapDrawable(kd0Var.getParentActivity().getResources(), pm.l2(12.0f, 10, kd0Var.fragmentView)));
                    kd0Var.h = false;
                    kd0Var.e.setVisibility(0);
                    kd0Var.e.setAlpha(0.0f);
                    kd0Var.f = true;
                    kd0Var.fragmentView.invalidate();
                    kd0Var.e.animate().setListener(new yc0(kd0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    kd0Var.h0 = new fd0();
                    zc0 zc0Var = new zc0(kd0Var.getParentActivity(), false, new vc0(kd0Var, b2));
                    fd0 fd0Var4 = kd0Var.a.h;
                    if (fd0Var4 != null) {
                        fd0 fd0Var5 = kd0Var.h0;
                        int i9 = fd0Var4.f;
                        fd0Var5.f = i9;
                        zc0Var.e(i9, 3);
                        fd0 fd0Var6 = kd0Var.h0;
                        int i10 = kd0Var.a.h.e;
                        fd0Var6.e = i10;
                        zc0Var.e(i10, 2);
                        fd0 fd0Var7 = kd0Var.h0;
                        int i11 = kd0Var.a.h.d;
                        fd0Var7.d = i11;
                        zc0Var.e(i11, 1);
                        fd0 fd0Var8 = kd0Var.h0;
                        int i12 = kd0Var.a.h.c;
                        fd0Var8.c = i12;
                        zc0Var.e(i12, 0);
                    }
                    fd0 fd0Var9 = kd0Var.h0;
                    if (fd0Var9.f != 0) {
                        i2 = 4;
                    } else if (fd0Var9.e == 0) {
                        i2 = fd0Var9.d != 0 ? 2 : 1;
                    }
                    zc0Var.f(-1, 4, i2, false);
                    kd0Var.a.b(kd0Var.h0, true);
                    kd0Var.B0();
                    LinearLayout linearLayout = new LinearLayout(kd0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, pm.M(8.0f), 0, 0);
                    linearLayout.addView(zc0Var);
                    FrameLayout frameLayout = new FrameLayout(kd0Var.getParentActivity());
                    frameLayout.setBackground(wue.f(eve.xi, 8.0f));
                    TextView textView = new TextView(kd0Var.getParentActivity());
                    s98.l(14.0f, 1, 2131745061, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(pm.o());
                    fwe.X(textView, eve.Bi, null);
                    frameLayout.addView(textView, f2i.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, f2i.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new s(kd0Var, zArr, (byte) 22));
                    xc0 xc0Var2 = kd0Var.U;
                    xc0Var2.Q = linearLayout;
                    xc0Var2.R0 = true;
                    xc0Var2.q0 = false;
                    xc0Var2.show();
                    kd0Var.isLightStatusBar();
                    break;
                }
                break;
            case 8:
                ns0 ns0Var = (ns0) this.b;
                bfa bfaVar = ns0Var.J;
                e eVar = bfaVar.a;
                if (view instanceof bha) {
                    n57 messageObject = ((bha) view).getMessageObject();
                    if (bfaVar.L.r1) {
                        if (bfaVar.c(messageObject)) {
                            bfaVar.g(messageObject);
                            break;
                        } else {
                            bfaVar.e(messageObject);
                            break;
                        }
                    } else {
                        v9b orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = ns0Var.getContext();
                        int j1 = messageObject.j1();
                        a3b a3bVar = ns0Var.a;
                        w3b a = w3b.a(ns0Var.c);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                            b3 = pm.M(68.0f);
                        }
                        a.s += b3;
                        orCreateStoryViewer.G(context, j1, a3bVar, a);
                        break;
                    }
                }
                break;
            case 9:
                ki1 ki1Var = (ki1) this.b;
                ArrayList arrayList2 = ki1Var.c;
                tve tveVar = ki1Var.d;
                if (i >= 0 && i < arrayList2.size()) {
                    ae2 ae2Var = (ae2) arrayList2.get(i);
                    ki1Var.a(ae2Var.a(), true);
                    if (view.getLeft() < pm.M(24.0f) + tveVar.getPaddingLeft()) {
                        tveVar.C0(-((pm.M(48.0f) + tveVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (tveVar.getMeasuredWidth() - tveVar.getPaddingRight()) - pm.M(24.0f)) {
                        tveVar.C0(s98.e(48.0f, tveVar.getMeasuredWidth() - tveVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    xjf xjfVar = ki1Var.r;
                    if (xjfVar != null) {
                        xjfVar.a(ae2Var.a());
                        break;
                    }
                }
                break;
            case 10:
                x62 x62Var = (x62) this.b;
                u62 u62Var = x62Var.R;
                f12 f12Var = x62Var.d;
                d89 adapter = x62Var.O.getAdapter();
                v62 v62Var = x62Var.S;
                if (adapter == v62Var) {
                    ArrayList arrayList3 = (ArrayList) v62Var.e;
                    int i13 = i - 1;
                    if (i13 >= 0 && i13 < arrayList3.size()) {
                        obj = arrayList3.get(i13);
                    }
                } else {
                    int S = u62Var.S(i);
                    int Q = u62Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = u62Var.O(S, Q);
                    }
                }
                if (obj instanceof o29) {
                    if (yhf.h(f12Var.Q2).p()) {
                        o29 o29Var = (o29) obj;
                        sk.X(f12Var.Q2, f12Var.k0(), o29Var.a(), new aw1(x62Var, o29Var, (byte) 6));
                        break;
                    } else if (f12Var.n1 != null) {
                        new gn8(f12Var.n1, x62Var.getContext(), f12Var.Q2, true, 31, false, null).show();
                        break;
                    }
                }
                break;
            case 11:
                ba2 ba2Var = (ba2) this.b;
                boolean z4 = ba2Var.s;
                if (ba2Var.getParentActivity() != null) {
                    d89 adapter2 = ba2Var.b.getAdapter();
                    d32 d32Var = ba2Var.e;
                    if (adapter2 == d32Var) {
                        jlbVar = (jlb) d32Var.e.get(i);
                    } else {
                        int i14 = ba2Var.K;
                        jlbVar = (i < i14 || i >= ba2Var.L) ? null : (jlb) ba2Var.w.get(i - i14);
                    }
                    if (jlbVar != null) {
                        if (!z4 || ba2Var.h.linked_chat_id != 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", jlbVar.id);
                            ba2Var.presentFragment(new ku1(bundle));
                            break;
                        } else {
                            ba2Var.l0(true, jlbVar);
                            break;
                        }
                    } else if (i == ba2Var.J) {
                        if (!z4 || ba2Var.h.linked_chat_id != 0) {
                            if (!ba2Var.w.isEmpty()) {
                                jlb jlbVar2 = (jlb) ba2Var.w.get(0);
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ba2Var.getParentActivity());
                                if (z4) {
                                    M0 = md6.M0(2131751294, null);
                                    a0 = md6.a0("DiscussionUnlinkChannelAlert", null, 2131751295, jlbVar2.title);
                                } else {
                                    M0 = md6.M0(2131751296, null);
                                    a0 = md6.a0("DiscussionUnlinkGroupAlert", null, 2131751293, jlbVar2.title);
                                }
                                alertDialog$Builder2.a.V = M0;
                                alertDialog$Builder2.a.X = pm.X2(a0);
                                alertDialog$Builder2.j(md6.M0(2131751297, null), new rc1((Object) ba2Var, (byte) 25));
                                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                bf bfVar = alertDialog$Builder2.a;
                                ba2Var.showDialog(bfVar);
                                TextView textView2 = (TextView) bfVar.d(-1);
                                if (textView2 != null) {
                                    fwe.X(textView2, eve.k7, null);
                                    break;
                                }
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{ba2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            jlb jlbVar3 = ba2Var.f;
                            if (jlbVar3 != null) {
                                bundle2.putString("title", md6.a0("GroupCreateDiscussionDefaultName", null, 2131749096, jlbVar3.title));
                            }
                            ue5 ue5Var = new ue5(bundle2);
                            ue5Var.a0 = new t25(ba2Var);
                            ba2Var.presentFragment(ue5Var);
                            break;
                        }
                    }
                }
                break;
            case 12:
                vc2 vc2Var = (vc2) this.b;
                ArrayList arrayList4 = vc2Var.n;
                if (i > 2) {
                    tc0 tc0Var = (tc0) view;
                    tfb tfbVar = (tfb) arrayList4.get(i - 3);
                    boolean contains = vc2Var.d.contains(tfbVar.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList5 = vc2Var.d;
                    String str2 = tfbVar.reaction;
                    if (contains) {
                        arrayList5.remove(str2);
                        if (vc2Var.d.isEmpty()) {
                            uc2 uc2Var = vc2Var.h;
                            if (uc2Var != null) {
                                uc2Var.q(2, arrayList4.size() + 1);
                            }
                            vc2Var.g0(2, true);
                        }
                    } else {
                        arrayList5.add(str2);
                    }
                    Switch r0 = tc0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    cg2 cg2Var = tc0Var.d;
                    if (cg2Var != null) {
                        cg2Var.a(z5, true);
                        break;
                    }
                }
                break;
            case 13:
                be2 be2Var = (be2) this.b;
                a89 a89Var = be2Var.u1;
                zd2 zd2Var = be2Var.p1;
                if (zd2Var.d.get(i) != be2Var.E1 && be2Var.J1 == null) {
                    be2Var.E1 = (ae2) zd2Var.d.get(i);
                    be2Var.I0();
                    zd2Var.E(i);
                    be2Var.b.postDelayed(new yg0(be2Var, i, b2), 100L);
                    for (int i15 = 0; i15 < a89Var.getChildCount(); i15++) {
                        zxe zxeVar = (zxe) a89Var.getChildAt(i15);
                        if (zxeVar != view && (x7bVar = zxeVar.N) != null) {
                            pm.r(x7bVar);
                            zxeVar.N.run();
                        }
                    }
                    if (!((ae2) zd2Var.d.get(i)).a.a) {
                        ((zxe) view).e();
                    }
                    be2Var.Q0(true);
                    break;
                }
                break;
            case 14:
                rf2 rf2Var = (rf2) this.b;
                zef G = rf2Var.Y1.G(i - 1);
                if (G != null) {
                    t51 t51Var = rf2Var.T1;
                    if (!t51Var.h(G)) {
                        int i16 = G.d;
                        if (i16 == -1) {
                            rf2Var.Z1 = true;
                            t51Var.h = true;
                            rf2Var.Y1.O(true);
                            rf2Var.U0(true);
                            break;
                        } else {
                            int i17 = rf2.e2;
                            if (i16 == -2) {
                                rf2Var.Z1 = false;
                                t51Var.h = false;
                                rf2Var.Y1.O(true);
                                rf2Var.U0(true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 15:
                xjf xjfVar2 = ((qk2) this.b).c;
                if (xjfVar2 != null) {
                    xjfVar2.a((mk2) mk2.a().get(i));
                    break;
                }
                break;
            case 16:
                wm2 wm2Var = (wm2) this.b;
                int i18 = wm2Var.R1.G(i - 1).d;
                if (i18 == 151) {
                    wm2Var.V0(false);
                    break;
                } else if (i18 == 150) {
                    wm2Var.V0(true);
                    break;
                }
                break;
            case 17:
                o1 o1Var = (o1) this.b;
                vzc vzcVar2 = ((zv2) view).d;
                aw2 aw2Var = (aw2) o1Var.b;
                j43 reactionsWindow = aw2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (vzcVar2 instanceof a0d) {
                    hbi.c(null, aw2Var.c0, aw2Var.z.getContext(), new i82(o1Var, (byte) 12));
                    break;
                } else {
                    yv2 yv2Var = aw2Var.l;
                    if (yv2Var != null) {
                        yv2Var.m1(vzcVar2.set, TextUtils.join("", aw2Var.o));
                    }
                    aw2Var.d();
                    break;
                }
                break;
            case 18:
                sx2 sx2Var = (sx2) this.b;
                if (sx2Var.f && sx2Var.e) {
                    d32 d32Var2 = sx2Var.d;
                    ArrayList arrayList6 = d32Var2.e;
                    if (arrayList6 != null && i >= 0 && i < arrayList6.size()) {
                        O = (ox2) d32Var2.e.get(i);
                    }
                } else {
                    int S2 = sx2Var.c.S(i);
                    int Q2 = sx2Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = sx2Var.c.O(S2, Q2);
                    }
                }
                if (i >= 0) {
                    sx2Var.finishFragment();
                    if (O != null && (rx2Var = sx2Var.r) != null) {
                        rx2Var.d0(O);
                        break;
                    }
                }
                break;
            case 19:
                m03 m03Var = (m03) this.b;
                a89 a89Var2 = m03Var.m1;
                if (i > 3) {
                    m03Var.X1 = (ylc) m03Var.S1.get(i - 4);
                    if (view instanceof xe5) {
                        ((xe5) view).c(true, true);
                    }
                    for (int i19 = 0; i19 < a89Var2.getChildCount(); i19++) {
                        View childAt = a89Var2.getChildAt(i19);
                        if (childAt != view && (childAt instanceof xe5)) {
                            ((xe5) childAt).c(false, true);
                        }
                    }
                    break;
                }
                break;
            case 20:
                f83 f83Var = (f83) this.b;
                ArrayList arrayList7 = f83Var.n3;
                i83 i83Var = f83Var.z3;
                if (!(view instanceof y73) || i < 0 || i >= arrayList7.size()) {
                    if (view instanceof wre) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(i83Var.getParentActivity());
                        alertDialog$Builder3.a.V = md6.M0(2131745617, null);
                        alertDialog$Builder3.a.X = md6.M0(2131745618, null);
                        alertDialog$Builder3.j(md6.M0(2131745646, null), new b83(f83Var));
                        alertDialog$Builder3.g(md6.M0(2131752532, null), null);
                        bf bfVar2 = alertDialog$Builder3.a;
                        i83Var.showDialog(bfVar2);
                        TextView textView3 = (TextView) bfVar2.d(-1);
                        if (textView3 != null) {
                            fwe.X(textView3, eve.k7, null);
                            break;
                        }
                    }
                } else {
                    a83 a83Var = (a83) arrayList7.get(i);
                    if (a83Var != null) {
                        int i20 = a83Var.h;
                        if (i20 >= 0) {
                            f83Var.t3[i20] = !r2[i20];
                            f83Var.M1(true);
                            break;
                        } else if (i20 == -2) {
                            i83Var.presentFragment(new DataAutoDownloadActivity(f83Var.j3 - 1));
                            break;
                        }
                    }
                }
                break;
            case 21:
                ((xi3) this.b).i((fh3) view, false);
                break;
            case 22:
                uw9 uw9Var = (uw9) this.b;
                if (view instanceof sh5) {
                    sh5 sh5Var = (sh5) view;
                    if (sh5Var.I) {
                        ki3 ki3Var = uw9Var.Y;
                        if (ki3Var != null) {
                            ki3Var.a.r5(sh5Var.getDialogId(), view);
                            break;
                        }
                    }
                }
                ki3 ki3Var2 = uw9Var.Y;
                if (ki3Var2 != null) {
                    dk3 dk3Var = ki3Var2.a;
                    long longValue = ((Long) view.getTag()).longValue();
                    if (dk3Var.q2) {
                        if (dk3Var.R5(longValue)) {
                            if (dk3Var.N2.isEmpty()) {
                                dk3Var.r3(longValue, 0L, true, null);
                                break;
                            } else {
                                dk3Var.t3(longValue, dk3Var.H2(longValue, null));
                                dk3Var.I5();
                                aVar = ((e) dk3Var).actionBar;
                                aVar.t(true);
                                break;
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        if (pth.D(longValue)) {
                            bundle3.putLong("user_id", longValue);
                        } else {
                            bundle3.putLong("chat_id", -longValue);
                        }
                        dk3Var.m3();
                        if (pm.S1() && dk3Var.i0 != null) {
                            int i21 = 0;
                            while (true) {
                                ck3[] ck3VarArr = dk3Var.i0;
                                if (i21 < ck3VarArr.length) {
                                    ni3 ni3Var = ck3VarArr[i21].d;
                                    dk3Var.u2.a = longValue;
                                    ni3Var.s = longValue;
                                    i21++;
                                } else {
                                    int i22 = rd7.A5;
                                    dk3Var.Q5(512, true);
                                }
                            }
                        }
                        if (dk3Var.s2 != null) {
                            if (dk3Var.getMessagesController().C(bundle3, dk3Var, null, null)) {
                                dk3Var.getNotificationCenter().k(4, new Object[0]);
                                dk3Var.presentFragment(new ku1(bundle3));
                                break;
                            }
                        } else if (dk3Var.getMessagesController().C(bundle3, dk3Var, null, null)) {
                            dk3Var.presentFragment(new ku1(bundle3));
                            break;
                        }
                    }
                }
                break;
            case 23:
                bx3 bx3Var = (bx3) this.b;
                sx3 sx3Var = bx3Var.r;
                Object E = bx3Var.c.E(i);
                if (E instanceof ghb) {
                    ghbVar = (ghb) E;
                    dsbVar = ghbVar.document;
                } else if (E instanceof dsb) {
                    dsbVar = (dsb) E;
                }
                tjf tjfVar = sx3Var.x1;
                if (tjfVar != null) {
                    tjfVar.h(ghbVar, dsbVar, Boolean.TRUE);
                }
                sx3Var.dismiss();
                break;
            case 24:
                hx3 hx3Var = (hx3) this.b;
                sx3 sx3Var2 = hx3Var.s;
                gx3 gx3Var = hx3Var.c;
                if (i >= 0) {
                    hx3Var.d.getClass();
                    if (RecyclerView.X(view).f != 4) {
                        ArrayList arrayList8 = gx3Var.s;
                        ArrayList arrayList9 = gx3Var.w;
                        dsb dsbVar2 = i < arrayList8.size() ? (dsb) gx3Var.s.get(i) : null;
                        if (dsbVar2 == sx3Var2.n1) {
                            z41 z41Var = sx3Var2.y1;
                            if (z41Var != null) {
                                z41Var.run();
                            }
                            sx3Var2.dismiss();
                            break;
                        } else {
                            long longValue2 = i >= arrayList9.size() ? 0L : ((Long) arrayList9.get(i)).longValue();
                            if (dsbVar2 == null && (view instanceof ww3) && (enVar = ((ww3) view).d) != null) {
                                dsbVar2 = enVar.e;
                            }
                            if (dsbVar2 == null && longValue2 != 0) {
                                dsbVar2 = en.e(sx3Var2.a, longValue2);
                            }
                            if (dsbVar2 != null) {
                                tjf tjfVar2 = sx3Var2.x1;
                                if (tjfVar2 != null) {
                                    tjfVar2.h(gx3Var.f.get(Long.valueOf(dsbVar2.id)), dsbVar2, Boolean.FALSE);
                                }
                                sx3Var2.dismiss();
                                break;
                            }
                        }
                    }
                }
                break;
            case 25:
                d24 d24Var = ((u04) this.b).J;
                int i23 = d24Var.g1;
                if (view.getTag() instanceof vzc) {
                    vzc vzcVar3 = (vzc) view.getTag();
                    ArrayList arrayList10 = new ArrayList();
                    e eVar2 = d24Var.c2;
                    ArrayList arrayList11 = ut6.e0(i23).w0[1];
                    for (int i24 = 0; i24 < arrayList11.size(); i24++) {
                        vzc vzcVar4 = (vzc) arrayList11.get(i24);
                        if (vzcVar4 != null && vzcVar4.set != null) {
                            k5c k5cVar = new k5c();
                            uzc uzcVar3 = vzcVar4.set;
                            k5cVar.id = uzcVar3.id;
                            k5cVar.access_hash = uzcVar3.access_hash;
                            arrayList10.add(k5cVar);
                            if (vzcVar3 != null && (uzcVar2 = vzcVar3.set) != null && uzcVar2.id == vzcVar4.set.id) {
                                i4 = i24;
                            }
                        }
                    }
                    ut6.e0(i23).g1(true, true);
                    wy3 wy3Var = new wy3(eVar2, d24Var.getContext(), eVar2 == null ? d24Var.d2 : eVar2.getResourceProvider(), arrayList10);
                    if (i4 >= 0) {
                        wy3Var.H1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(wy3Var);
                        break;
                    } else {
                        wy3Var.show();
                        break;
                    }
                }
                break;
            case 26:
                d24 d24Var2 = ((w14) this.b).w;
                d24Var2.x1.R(new ddf(d24Var2.getContext(), new l04(d24Var2), d24Var2.B1, d24Var2.C1, d24Var2.D1, (vzc) view.getTag(), d24Var2.d2));
                break;
            case 27:
                ((gf4) this.b).l0(i, view);
                break;
            case 28:
                a(i, view);
                break;
            default:
                wf4 wf4Var = (wf4) this.b;
                ArrayList arrayList12 = wf4Var.Y1;
                int i25 = i - 1;
                if (i25 >= 0 && i25 < arrayList12.size()) {
                    ag4 ag4Var = (ag4) arrayList12.get(i25);
                    int i26 = ag4Var.a;
                    if (i26 == 7) {
                        wf4Var.dismiss();
                        wf4Var.q1.presentFragment(new gf4(wf4Var.S1, ag4Var.m));
                        break;
                    } else if (i26 == 8) {
                        wf4Var.U0();
                        break;
                    }
                }
                break;
        }
    }
}
