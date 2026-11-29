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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sf3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x0610  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        xa9 U;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 7;
        byte b2 = 5;
        byte b3 = 3;
        ArrayList arrayList3 = null;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                vf3 vf3Var = (vf3) this.b;
                ncc nccVar = (ncc) this.c;
                vf3Var.w2 = !vf3Var.w2;
                nccVar.O(true);
                break;
            case 1:
                mg3 mg3Var = (mg3) this.b;
                d81 d81Var = (d81) this.c;
                lg3 lg3Var = mg3Var.S1;
                c55[] c55VarArr = mg3Var.W1;
                for (c55 c55Var : c55VarArr) {
                    if (c55Var != null) {
                        boolean z = c55Var.b;
                    }
                }
                ai2 ai2Var = (ai2) view;
                int intValue = ((Integer) ai2Var.getTag()).intValue();
                c55 c55Var2 = c55VarArr[intValue];
                boolean z2 = c55Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    c55Var2.b = z3;
                    c55Var2.c = true;
                    z2 = z3;
                }
                ai2Var.c(z2, true);
                boolean z4 = c55VarArr[intValue].b;
                ArrayList arrayList4 = d81Var.d;
                HashSet hashSet = d81Var.j;
                if (intValue == 0) {
                    d81Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = d81Var.e;
                        d81Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = d81Var.f;
                        d81Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = d81Var.g;
                        d81Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = d81Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((c81) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((c81) arrayList3.get(i));
                                        d81Var.g((c81) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    d81Var.g((c81) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    mg3Var.Z1.d();
                    mg3Var.V1.a(lg3Var.d(), true);
                    lg3Var.c(true);
                    break;
                } else {
                    d81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                mg3Var.Z1.d();
                mg3Var.V1.a(lg3Var.d(), true);
                lg3Var.c(true);
            case 2:
                bl3 bl3Var = (bl3) this.b;
                ((bw5) this.c).u();
                bl3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((bl3) this.b).R3((ie[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                bl3 bl3Var2 = (bl3) this.b;
                bl3Var2.K4((ArrayList) this.c, op7.m1, false, false, null);
                bl3Var2.finishPreviewFragment();
                break;
            case 6:
                ((bl3) this.b).n4((nk0) this.c);
                break;
            case 7:
                am3 am3Var = (am3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (am3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                q71 q71Var = (q71) this.b;
                e eVar = (e) this.c;
                q71Var.dismiss();
                eVar.presentFragment(new z71());
                break;
            case 9:
                qz3 qz3Var = (qz3) this.b;
                hn hnVar = (hn) this.c;
                m8 m8Var = qz3Var.A1;
                if (m8Var != null) {
                    m8Var.d(true);
                    qz3Var.A1 = null;
                    SpannableString spannableString = new SpannableString(s67.U(wm.e(qz3Var.a, hnVar.getDocumentId())));
                    spannableString.setSpan(hnVar, 0, spannableString.length(), 33);
                    if (hm.g(spannableString)) {
                        new d41((FrameLayout) qz3Var.b, qz3Var.J0).i(nd6.M0(2131751117, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                l34 l34Var = (l34) this.b;
                q6b q6bVar = (q6b) this.c;
                t34 t34Var = l34Var.w;
                b14 b14Var = t34Var.E0;
                if (b14Var.indexOfChild(q6bVar) != -1 && (U = b14Var.U(q6bVar)) != null) {
                    if (U.b() == t34Var.g1) {
                        if (t34Var.i1 != null) {
                            u24 u24Var = t34Var.u1;
                            if (u24Var != null) {
                                u24Var.y(t34Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = ye7.t1(t34Var.d1).Z3.edit();
                            String str = "group_hide_stickers_" + t34Var.K1.id;
                            TLRPC.StickerSet stickerSet = t34Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            t34Var.Y(false);
                            l34 l34Var2 = t34Var.z0;
                            if (l34Var2 != null) {
                                l34Var2.f();
                                break;
                            }
                        }
                    } else if (l34Var.h.get(U.b()) == t34Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l34Var.c);
                        alertDialog$Builder.a.S = nd6.M0(2131751996, null);
                        alertDialog$Builder.a.U = nd6.M0(2131751997, null);
                        alertDialog$Builder.j(nd6.M0(2131752032, null), new ks3(l34Var, b));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.show();
                        TextView textView = (TextView) ieVar.c(-1);
                        if (textView != null) {
                            asb.X(textView, brb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((ra4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                ni4 ni4Var = (ni4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((oi4) this.c).getSuggestedFilter();
                ee7 ee7Var = new ee7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                ee7Var.b = tL_textWithEntities.text;
                ee7Var.c = tL_textWithEntities.entities;
                ee7Var.a = 2;
                while (ni4Var.e.getMessagesController().J0.get(ee7Var.a) != null) {
                    ee7Var.a++;
                }
                ee7Var.f = ni4Var.e.getMessagesController().U0().size();
                ee7Var.d = -1;
                ee7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = ee7Var.g;
                            int i4 = ye7.t5;
                            ee7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = ee7Var.g;
                            int i6 = ye7.t5;
                            ee7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = ee7Var.g;
                            int i8 = ye7.t5;
                            ee7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = ee7Var.g;
                            int i10 = ye7.t5;
                            ee7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = ee7Var.g;
                            int i12 = ye7.t5;
                            ee7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = ee7Var.g;
                            int i14 = ye7.t5;
                            ee7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = ee7Var.g;
                            int i16 = ye7.t5;
                            ee7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = ee7Var.g;
                            int i18 = ye7.t5;
                            ee7Var.g = i17 | 32;
                        }
                        rg4.z0(ee7Var, ee7Var.g, ee7Var.b, ee7Var.c, ee7Var.n, ee7Var.m, ee7Var.h, ee7Var.i, ee7Var.j, true, true, true, true, true, ni4Var.e, new vf4(ni4Var, suggestedFilter, b2));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = ee7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = ee7Var.i;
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
                            i19 = m2f.c(i19, 1, j, arrayList2);
                        }
                        i2++;
                    }
                }
            case 13:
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
                    gi5 gi5Var = gi5.w;
                    if (gi5Var.c()) {
                        gi5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            ei5 ei5Var = new ei5(fragmentContextView.getContext(), 1);
                            ei5Var.q(true);
                            ei5Var.d = 2300L;
                            ei5Var.U = true;
                            ei5Var.e = true;
                            ei5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            ei5Var.v0 = -hm.L(6.0f);
                            fragmentContextView.B0 = ei5Var;
                            ei5Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            if (eVar2 instanceof zv1) {
                                ei5Var.l(((zv1) eVar2).L);
                            }
                            ei5Var.u(nd6.M0(2131744894, null));
                            ei5Var.r0 = new uh(ei5Var, b3);
                            fragmentContextView.C0.addView(ei5Var, dve.e(-1, op7.f2, 55));
                            ei5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 14:
                tr4 tr4Var = (tr4) this.b;
                q7 q7Var = (q7) this.c;
                int indexOf = tr4Var.H.indexOf(q7Var.getFilter());
                if (tr4Var.K != indexOf) {
                    tr4Var.K = indexOf;
                    tr4Var.f();
                    break;
                } else if (q7Var.getFilter().h) {
                    if (q7Var.a.f) {
                        vi4 filter = q7Var.getFilter();
                        tr4Var.g(filter);
                        sr4 sr4Var = tr4Var.J;
                        if (sr4Var != null) {
                            ((ek3) sr4Var).a(filter);
                            break;
                        }
                    } else {
                        q7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 15:
                m11.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 16:
                lh lhVar = (lh) this.b;
                my0 my0Var = (my0) this.c;
                lhVar.run();
                my0Var.dismiss();
                break;
            case 17:
                ((zf2) this.c).a(Long.valueOf(((nu4) this.b).d));
                break;
            case 18:
                cv4 cv4Var = (cv4) this.b;
                cv4Var.f((bq6) this.c, false);
                cv4Var.G.p();
                break;
            case 19:
                final jx4 jx4Var = (jx4) this.b;
                final n8 n8Var = (n8) this.c;
                if (jx4Var.d) {
                    if (!n8Var.a.R) {
                        n8Var.b(true);
                        String str2 = jx4Var.h;
                        rfc rfcVar = new rfc() { // from class: ix4
                            @Override // rfc
                            public final void a(Object obj) {
                                byte b6 = b5;
                                n8 n8Var2 = n8Var;
                                jx4 jx4Var2 = jx4Var;
                                switch (b6) {
                                    case 0:
                                        n8Var2.b(false);
                                        kx4 kx4Var = (kx4) jx4Var2;
                                        hm.d3(new qi4(kx4Var, (byte) 16), 200L);
                                        kx4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        yn0.c((TLRPC.TL_error) obj, jx4Var2.n, jx4Var2.c, new hx4(jx4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        rfc rfcVar2 = new rfc() { // from class: ix4
                            @Override // rfc
                            public final void a(Object obj) {
                                byte b6 = b4;
                                n8 n8Var2 = n8Var;
                                jx4 jx4Var2 = jx4Var;
                                switch (b6) {
                                    case 0:
                                        n8Var2.b(false);
                                        kx4 kx4Var = (kx4) jx4Var2;
                                        hm.d3(new qi4(kx4Var, (byte) 16), 200L);
                                        kx4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        yn0.c((TLRPC.TL_error) obj, jx4Var2.n, jx4Var2.c, new hx4(jx4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aec.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new ho0(rfcVar2, rfcVar, b5), 2);
                        break;
                    }
                } else {
                    ((kx4) jx4Var).r.dismiss();
                    break;
                }
                break;
            case 20:
                final uy4 uy4Var = (uy4) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                bw5 G = bw5.G(uy4Var.c, uy4Var.J0, (View) view.getParent());
                G.b(R.drawable.profile_discuss, nd6.M0(2131745297, null), new Runnable() { // from class: ly4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b5;
                        TLRPC.User user2 = user;
                        uy4 uy4Var2 = uy4Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                zv1 zv1Var = new zv1(bundle);
                                e eVar3 = uy4Var2.r1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        ch0 ch0Var = new ch0();
                                        ch0Var.a = true;
                                        S.showAsSheet(zv1Var, ch0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(zv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = uy4Var2.r1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        ch0 ch0Var2 = new ch0();
                                        ch0Var2.a = true;
                                        S2.showAsSheet(profileActivity, ch0Var2);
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
                G.b(R.drawable.msg_openprofile, nd6.M0(2131747481, null), new Runnable() { // from class: ly4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        TLRPC.User user2 = user;
                        uy4 uy4Var2 = uy4Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                zv1 zv1Var = new zv1(bundle);
                                e eVar3 = uy4Var2.r1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        ch0 ch0Var = new ch0();
                                        ch0Var.a = true;
                                        S.showAsSheet(zv1Var, ch0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(zv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = uy4Var2.r1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        ch0 ch0Var2 = new ch0();
                                        ch0Var2.a = true;
                                        S2.showAsSheet(profileActivity, ch0Var2);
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
                G.a0();
                break;
            case 21:
                c61 c61Var = (c61) this.b;
                pn7 pn7Var = (pn7) this.c;
                if (!c61Var.R) {
                    pn7Var.dismiss();
                    break;
                }
                break;
            case 22:
                o65 o65Var = (o65) this.b;
                ym7 ym7Var = (ym7) this.c;
                if (!o65Var.m) {
                    ym7Var.dismiss();
                    break;
                }
                break;
            case 23:
                p85 p85Var = (p85) this.b;
                TextView textView2 = (TextView) this.c;
                db5 db5Var = p85Var.F;
                be2 be2Var = db5Var.T2;
                if (be2Var != null && be2Var.w) {
                    db5Var.C1(textView2);
                    break;
                }
                break;
            case 24:
                new qa5((LaunchActivity) this.c, (tb) this.b).show();
                break;
            case 25:
                y85 y85Var = (y85) this.b;
                db5 db5Var2 = (db5) this.c;
                be2 be2Var2 = y85Var.j0;
                if (be2Var2 == null || !be2Var2.b.rtmp_stream) {
                    mc5.g0 = false;
                    db5Var2.dismiss();
                    break;
                } else {
                    bu9.e(db5Var2.b2);
                    break;
                }
                break;
            case 26:
                qf5 qf5Var = (qf5) this.b;
                ((oe2) this.c).run();
                qf5Var.dismiss();
                break;
            case 27:
                tt5 tt5Var = (tt5) this.b;
                t49 t49Var = (t49) this.c;
                if (!bl3.E4) {
                    bl3.E4 = true;
                    boolean o = brb.I.o();
                    boolean z5 = !o;
                    arb O0 = !o ? brb.O0("Night") : brb.O0("Blue");
                    brb.o = 0;
                    brb.u1();
                    brb.A();
                    q49 q49Var = tt5Var.w;
                    q49Var.K(!o ? q49Var.e[0] - 1 : 0);
                    t49Var.d();
                    int[] iArr = {(t49Var.getMeasuredWidth() / 2) + r5, (t49Var.getMeasuredHeight() / 2) + r5};
                    t49Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    op7.e().k(op7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z5), t49Var);
                    t49Var.setContentDescription(nd6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 28:
                bw5 bw5Var = (bw5) this.b;
                ((ei3) this.c).run();
                if (bw5Var.J) {
                    bw5Var.u();
                    break;
                }
                break;
            default:
                bw5 bw5Var2 = (bw5) this.b;
                as6 as6Var = (as6) this.c;
                bw5Var2.u();
                as6Var.run();
                break;
        }
    }
}
