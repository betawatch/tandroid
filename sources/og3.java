// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class og3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ og3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0626  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ef9 U;
        mkc mkcVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 5;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                rg3 rg3Var = (rg3) this.b;
                hhc hhcVar = (hhc) this.c;
                rg3Var.s2 = !rg3Var.s2;
                hhcVar.O(true);
                break;
            case 1:
                hh3 hh3Var = (hh3) this.b;
                h81 h81Var = (h81) this.c;
                gh3 gh3Var = hh3Var.O1;
                r75[] r75VarArr = hh3Var.S1;
                for (r75 r75Var : r75VarArr) {
                    if (r75Var != null) {
                        boolean z = r75Var.b;
                    }
                }
                ni2 ni2Var = (ni2) view;
                int intValue = ((Integer) ni2Var.getTag()).intValue();
                r75 r75Var2 = r75VarArr[intValue];
                boolean z2 = r75Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    r75Var2.b = z3;
                    r75Var2.c = true;
                    z2 = z3;
                }
                ni2Var.c(z2, true);
                boolean z4 = r75VarArr[intValue].b;
                ArrayList arrayList4 = h81Var.d;
                HashSet hashSet = h81Var.j;
                if (intValue == 0) {
                    h81Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = h81Var.e;
                        h81Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = h81Var.f;
                        h81Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = h81Var.g;
                        h81Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = h81Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((g81) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((g81) arrayList3.get(i));
                                        h81Var.g((g81) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    h81Var.g((g81) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    hh3Var.V1.d();
                    hh3Var.R1.a(gh3Var.d(), true);
                    gh3Var.c(true);
                    break;
                } else {
                    h81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                hh3Var.V1.d();
                hh3Var.R1.a(gh3Var.d(), true);
                gh3Var.c(true);
            case 2:
                xl3 xl3Var = (xl3) this.b;
                ((sy5) this.c).v();
                xl3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((xl3) this.b).R3((wd[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                xl3 xl3Var2 = (xl3) this.b;
                xl3Var2.K4((ArrayList) this.c, yt7.m1, false, false, null);
                xl3Var2.finishPreviewFragment();
                break;
            case 6:
                ((xl3) this.b).n4((rk0) this.c);
                break;
            case 7:
                wm3 wm3Var = (wm3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (wm3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                u71 u71Var = (u71) this.b;
                e eVar = (e) this.c;
                u71Var.dismiss();
                eVar.presentFragment(new d81());
                break;
            case 9:
                t04 t04Var = (t04) this.b;
                um umVar = (um) this.c;
                o8 o8Var = t04Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    t04Var.w1 = null;
                    SpannableString spannableString = new SpannableString(k97.U(jm.e(t04Var.a, umVar.getDocumentId())));
                    spannableString.setSpan(umVar, 0, spannableString.length(), 33);
                    if (ul.g(spannableString)) {
                        new h41((FrameLayout) t04Var.b, t04Var.H0).i(fg6.M0(2131751142, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                o44 o44Var = (o44) this.b;
                kbb kbbVar = (kbb) this.c;
                w44 w44Var = o44Var.w;
                e24 e24Var = w44Var.E0;
                if (e24Var.indexOfChild(kbbVar) != -1 && (U = e24Var.U(kbbVar)) != null) {
                    if (U.b() == w44Var.g1) {
                        if (w44Var.i1 != null) {
                            x34 x34Var = w44Var.u1;
                            if (x34Var != null) {
                                x34Var.y(w44Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = qh7.s1(w44Var.d1).b4.edit();
                            String str = "group_hide_stickers_" + w44Var.K1.id;
                            TLRPC.StickerSet stickerSet = w44Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            w44Var.Y(false);
                            o44 o44Var2 = w44Var.z0;
                            if (o44Var2 != null) {
                                o44Var2.f();
                                break;
                            }
                        }
                    } else if (o44Var.h.get(U.b()) == w44Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(o44Var.c);
                        alertDialog$Builder.a.S = fg6.M0(2131752021, null);
                        alertDialog$Builder.a.U = fg6.M0(2131752022, null);
                        alertDialog$Builder.j(fg6.M0(2131752057, null), new ow3(o44Var, b));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.show();
                        TextView textView = (TextView) wdVar.f(-1);
                        if (textView != null) {
                            qwb.X(textView, svb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((xb4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                bd4 bd4Var = (bd4) this.b;
                xc4 xc4Var = (xc4) this.c;
                bd4.P = view;
                zc4 zc4Var = bd4Var.L;
                if (zc4Var != null && (mkcVar = zc4Var.k) != null) {
                    mkcVar.a(xc4Var.a);
                    break;
                }
                break;
            case 13:
                pk4 pk4Var = (pk4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((qk4) this.c).getSuggestedFilter();
                wg7 wg7Var = new wg7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                wg7Var.b = tL_textWithEntities.text;
                wg7Var.c = tL_textWithEntities.entities;
                wg7Var.a = 2;
                while (pk4Var.e.getMessagesController().L0.get(wg7Var.a) != null) {
                    wg7Var.a++;
                }
                wg7Var.f = pk4Var.e.getMessagesController().T0().size();
                wg7Var.d = -1;
                wg7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = wg7Var.g;
                            int i4 = qh7.w5;
                            wg7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = wg7Var.g;
                            int i6 = qh7.w5;
                            wg7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = wg7Var.g;
                            int i8 = qh7.w5;
                            wg7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = wg7Var.g;
                            int i10 = qh7.w5;
                            wg7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = wg7Var.g;
                            int i12 = qh7.w5;
                            wg7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = wg7Var.g;
                            int i14 = qh7.w5;
                            wg7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = wg7Var.g;
                            int i16 = qh7.w5;
                            wg7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = wg7Var.g;
                            int i18 = qh7.w5;
                            wg7Var.g = i17 | 32;
                        }
                        vi4.z0(wg7Var, wg7Var.g, wg7Var.b, wg7Var.c, wg7Var.n, wg7Var.m, wg7Var.h, wg7Var.i, wg7Var.j, true, true, true, true, true, pk4Var.e, new zh4(pk4Var, suggestedFilter, b));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = wg7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = wg7Var.i;
                        }
                        int size = arrayList.size();
                        int i19 = 0;
                        while (i19 < size) {
                            TLRPC.InputPeer inputPeer = arrayList.get(i19);
                            long j = inputPeer.user_id;
                            if (j == 0) {
                                long j2 = inputPeer.chat_id;
                                if (j2 == 0) {
                                    j2 = inputPeer.channel_id;
                                }
                                j = -j2;
                            }
                            i19 = o7f.c(i19, 1, j, arrayList2);
                        }
                        i2++;
                    }
                }
            case 14:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = (float[]) this.c;
                float[] fArr2 = FragmentContextView.W0;
                float A = MediaController.z().A(fragmentContextView.W);
                int i20 = 0;
                while (true) {
                    if (i20 >= 3) {
                        i20 = -1;
                    } else if (A - 0.1f > fArr[i20]) {
                        i20++;
                    }
                }
                int i21 = i20 + 1;
                if (i21 >= 3) {
                    i21 = 0;
                }
                float f = fArr[i21];
                MediaController.z().o0(fragmentContextView.W, f);
                fragmentContextView.l(A, f, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (fragmentContextView.B0 == null && currentTimeMillis - fragmentContextView.D0 > 300) {
                    wk5 wk5Var = wk5.w;
                    if (wk5Var.c()) {
                        wk5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            uk5 uk5Var = new uk5(fragmentContextView.getContext(), 1);
                            uk5Var.q(true);
                            uk5Var.d = 2300L;
                            uk5Var.U = true;
                            uk5Var.e = true;
                            uk5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            uk5Var.v0 = -ul.M(6.0f);
                            fragmentContextView.B0 = uk5Var;
                            uk5Var.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            if (eVar2 instanceof gw1) {
                                uk5Var.l(((gw1) eVar2).L);
                            }
                            uk5Var.u(fg6.M0(2131744868, null));
                            uk5Var.r0 = new ih(uk5Var, b2);
                            fragmentContextView.C0.addView(uk5Var, n0f.e(-1, yt7.f2, 55));
                            uk5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 15:
                wt4 wt4Var = (wt4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = wt4Var.H.indexOf(s7Var.getFilter());
                if (wt4Var.K != indexOf) {
                    wt4Var.K = indexOf;
                    wt4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        xk4 filter = s7Var.getFilter();
                        wt4Var.g(filter);
                        vt4 vt4Var = wt4Var.J;
                        if (vt4Var != null) {
                            ((bl3) vt4Var).a(filter);
                            break;
                        }
                    } else {
                        s7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                q11.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 17:
                zg zgVar = (zg) this.b;
                qy0 qy0Var = (qy0) this.c;
                zgVar.run();
                qy0Var.dismiss();
                break;
            case 18:
                ((og2) this.c).a(Long.valueOf(((rw4) this.b).d));
                break;
            case 19:
                hx4 hx4Var = (hx4) this.b;
                hx4Var.f((ss6) this.c, false);
                hx4Var.G.p();
                break;
            case 20:
                final pz4 pz4Var = (pz4) this.b;
                final p8 p8Var = (p8) this.c;
                if (pz4Var.d) {
                    if (!p8Var.a.R) {
                        p8Var.b(true);
                        String str2 = pz4Var.h;
                        mkc mkcVar2 = new mkc() { // from class: oz4
                            @Override // mkc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                p8 p8Var2 = p8Var;
                                pz4 pz4Var2 = pz4Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        qz4 qz4Var = (qz4) pz4Var2;
                                        ul.f3(new sk4(qz4Var, (byte) 16), 200L);
                                        qz4Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        bo0.c((TLRPC.TL_error) obj, pz4Var2.n, pz4Var2.c, new nz4(pz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        mkc mkcVar3 = new mkc() { // from class: oz4
                            @Override // mkc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                p8 p8Var2 = p8Var;
                                pz4 pz4Var2 = pz4Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        qz4 qz4Var = (qz4) pz4Var2;
                                        ul.f3(new sk4(qz4Var, (byte) 16), 200L);
                                        qz4Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        bo0.c((TLRPC.TL_error) obj, pz4Var2.n, pz4Var2.c, new nz4(pz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(uic.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new ko0(mkcVar3, mkcVar2, b4), 2);
                        break;
                    }
                } else {
                    ((qz4) pz4Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                final z05 z05Var = (z05) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                sy5 I = sy5.I(z05Var.c, z05Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, fg6.M0(2131745274, null), new Runnable() { // from class: q05
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        z05 z05Var2 = z05Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                gw1 gw1Var = new gw1(bundle);
                                e eVar3 = z05Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        eh0 eh0Var = new eh0();
                                        eh0Var.a = true;
                                        S.showAsSheet(gw1Var, eh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(gw1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = z05Var2.n1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        eh0 eh0Var2 = new eh0();
                                        eh0Var2.a = true;
                                        S2.showAsSheet(profileActivity, eh0Var2);
                                        break;
                                    }
                                } else {
                                    eVar4.presentFragment(profileActivity);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, fg6.M0(2131747461, null), new Runnable() { // from class: q05
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        z05 z05Var2 = z05Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                gw1 gw1Var = new gw1(bundle);
                                e eVar3 = z05Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        eh0 eh0Var = new eh0();
                                        eh0Var.a = true;
                                        S.showAsSheet(gw1Var, eh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(gw1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = z05Var2.n1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        eh0 eh0Var2 = new eh0();
                                        eh0Var2.a = true;
                                        S2.showAsSheet(profileActivity, eh0Var2);
                                        break;
                                    }
                                } else {
                                    eVar4.presentFragment(profileActivity);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                I.Z(z05Var.j1.a1((View) view.getParent(), false));
                I.c0();
                break;
            case 22:
                g61 g61Var = (g61) this.b;
                dq7 dq7Var = (dq7) this.c;
                if (!g61Var.R) {
                    dq7Var.dismiss();
                    break;
                }
                break;
            case 23:
                d95 d95Var = (d95) this.b;
                mp7 mp7Var = (mp7) this.c;
                if (!d95Var.m) {
                    mp7Var.dismiss();
                    break;
                }
                break;
            case 24:
                fb5 fb5Var = (fb5) this.b;
                TextView textView2 = (TextView) this.c;
                td5 td5Var = fb5Var.F;
                qe2 qe2Var = td5Var.P2;
                if (qe2Var != null && qe2Var.w) {
                    td5Var.w1(textView2);
                    break;
                }
                break;
            case 25:
                new gd5((LaunchActivity) this.c, (vb) this.b).show();
                break;
            case 26:
                ob5 ob5Var = (ob5) this.b;
                td5 td5Var2 = (td5) this.c;
                qe2 qe2Var2 = ob5Var.j0;
                if (qe2Var2 == null || !qe2Var2.b.rtmp_stream) {
                    af5.g0 = false;
                    td5Var2.dismiss();
                    break;
                } else {
                    my9.e(td5Var2.X1);
                    break;
                }
                break;
            case 27:
                gi5 gi5Var = (gi5) this.b;
                ((df2) this.c).run();
                gi5Var.dismiss();
                break;
            case 28:
                hw5 hw5Var = (hw5) this.b;
                g99 g99Var = (g99) this.c;
                if (!xl3.F4) {
                    xl3.F4 = true;
                    boolean o = svb.I.o();
                    boolean z5 = !o;
                    rvb P0 = !o ? svb.P0("Night") : svb.P0("Blue");
                    svb.o = 0;
                    svb.w1();
                    svb.A();
                    d99 d99Var = hw5Var.w;
                    d99Var.L(!o ? d99Var.e[0] - 1 : 0);
                    g99Var.d();
                    int[] iArr = {(g99Var.getMeasuredWidth() / 2) + r13, (g99Var.getMeasuredHeight() / 2) + r13};
                    g99Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    yt7.e().k(yt7.y4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z5), g99Var);
                    g99Var.setContentDescription(fg6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            default:
                sy5 sy5Var = (sy5) this.b;
                ((zi3) this.c).run();
                if (sy5Var.Q) {
                    sy5Var.v();
                    break;
                }
                break;
        }
    }
}
