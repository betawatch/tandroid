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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ig3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0617  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ue9 U;
        fkc fkcVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 5;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                lg3 lg3Var = (lg3) this.b;
                ahc ahcVar = (ahc) this.c;
                lg3Var.s2 = !lg3Var.s2;
                ahcVar.O(true);
                break;
            case 1:
                bh3 bh3Var = (bh3) this.b;
                c81 c81Var = (c81) this.c;
                ah3 ah3Var = bh3Var.O1;
                l75[] l75VarArr = bh3Var.S1;
                for (l75 l75Var : l75VarArr) {
                    if (l75Var != null) {
                        boolean z = l75Var.b;
                    }
                }
                ii2 ii2Var = (ii2) view;
                int intValue = ((Integer) ii2Var.getTag()).intValue();
                l75 l75Var2 = l75VarArr[intValue];
                boolean z2 = l75Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    l75Var2.b = z3;
                    l75Var2.c = true;
                    z2 = z3;
                }
                ii2Var.c(z2, true);
                boolean z4 = l75VarArr[intValue].b;
                ArrayList arrayList4 = c81Var.d;
                HashSet hashSet = c81Var.j;
                if (intValue == 0) {
                    c81Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = c81Var.e;
                        c81Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = c81Var.f;
                        c81Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = c81Var.g;
                        c81Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = c81Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((b81) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((b81) arrayList3.get(i));
                                        c81Var.g((b81) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    c81Var.g((b81) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    bh3Var.V1.d();
                    bh3Var.R1.a(ah3Var.d(), true);
                    ah3Var.c(true);
                    break;
                } else {
                    c81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                bh3Var.V1.d();
                bh3Var.R1.a(ah3Var.d(), true);
                ah3Var.c(true);
            case 2:
                rl3 rl3Var = (rl3) this.b;
                ((ny5) this.c).v();
                rl3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((rl3) this.b).R3((qd[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                rl3 rl3Var2 = (rl3) this.b;
                rl3Var2.K4((ArrayList) this.c, rt7.m1, false, false, null);
                rl3Var2.finishPreviewFragment();
                break;
            case 6:
                ((rl3) this.b).n4((mk0) this.c);
                break;
            case 7:
                qm3 qm3Var = (qm3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (qm3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                p71 p71Var = (p71) this.b;
                e eVar = (e) this.c;
                p71Var.dismiss();
                eVar.presentFragment(new y71());
                break;
            case 9:
                p04 p04Var = (p04) this.b;
                pm pmVar = (pm) this.c;
                n8 n8Var = p04Var.w1;
                if (n8Var != null) {
                    n8Var.d(true);
                    p04Var.w1 = null;
                    SpannableString spannableString = new SpannableString(e97.U(em.e(p04Var.a, pmVar.getDocumentId())));
                    spannableString.setSpan(pmVar, 0, spannableString.length(), 33);
                    if (pl.g(spannableString)) {
                        new c41((FrameLayout) p04Var.b, p04Var.H0).i(ag6.M0(2131751141, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                k44 k44Var = (k44) this.b;
                bbb bbbVar = (bbb) this.c;
                s44 s44Var = k44Var.w;
                a24 a24Var = s44Var.E0;
                if (a24Var.indexOfChild(bbbVar) != -1 && (U = a24Var.U(bbbVar)) != null) {
                    if (U.b() == s44Var.g1) {
                        if (s44Var.i1 != null) {
                            t34 t34Var = s44Var.u1;
                            if (t34Var != null) {
                                t34Var.y(s44Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = kh7.s1(s44Var.d1).b4.edit();
                            String str = "group_hide_stickers_" + s44Var.K1.id;
                            TLRPC.StickerSet stickerSet = s44Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            s44Var.Y(false);
                            k44 k44Var2 = s44Var.z0;
                            if (k44Var2 != null) {
                                k44Var2.f();
                                break;
                            }
                        }
                    } else if (k44Var.h.get(U.b()) == s44Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(k44Var.c);
                        alertDialog$Builder.a.S = ag6.M0(2131752020, null);
                        alertDialog$Builder.a.U = ag6.M0(2131752021, null);
                        alertDialog$Builder.j(ag6.M0(2131752056, null), new kw3(k44Var, b));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.show();
                        TextView textView = (TextView) qdVar.c(-1);
                        if (textView != null) {
                            jwb.X(textView, lvb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((tb4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                xc4 xc4Var = (xc4) this.b;
                tc4 tc4Var = (tc4) this.c;
                xc4.P = view;
                vc4 vc4Var = xc4Var.L;
                if (vc4Var != null && (fkcVar = vc4Var.k) != null) {
                    fkcVar.a(tc4Var.a);
                    break;
                }
                break;
            case 13:
                nk4 nk4Var = (nk4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((ok4) this.c).getSuggestedFilter();
                qg7 qg7Var = new qg7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                qg7Var.b = tL_textWithEntities.text;
                qg7Var.c = tL_textWithEntities.entities;
                qg7Var.a = 2;
                while (nk4Var.e.getMessagesController().L0.get(qg7Var.a) != null) {
                    qg7Var.a++;
                }
                qg7Var.f = nk4Var.e.getMessagesController().T0().size();
                qg7Var.d = -1;
                qg7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = qg7Var.g;
                            int i4 = kh7.u5;
                            qg7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = qg7Var.g;
                            int i6 = kh7.u5;
                            qg7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = qg7Var.g;
                            int i8 = kh7.u5;
                            qg7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = qg7Var.g;
                            int i10 = kh7.u5;
                            qg7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = qg7Var.g;
                            int i12 = kh7.u5;
                            qg7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = qg7Var.g;
                            int i14 = kh7.u5;
                            qg7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = qg7Var.g;
                            int i16 = kh7.u5;
                            qg7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = qg7Var.g;
                            int i18 = kh7.u5;
                            qg7Var.g = i17 | 32;
                        }
                        ri4.z0(qg7Var, qg7Var.g, qg7Var.b, qg7Var.c, qg7Var.n, qg7Var.m, qg7Var.h, qg7Var.i, qg7Var.j, true, true, true, true, true, nk4Var.e, new vh4(nk4Var, suggestedFilter, b));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = qg7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = qg7Var.i;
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
                            i19 = iwe.c(i19, 1, j, arrayList2);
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
                    qk5 qk5Var = qk5.w;
                    if (qk5Var.c()) {
                        qk5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            ok5 ok5Var = new ok5(fragmentContextView.getContext(), 1);
                            ok5Var.q(true);
                            ok5Var.d = 2300L;
                            ok5Var.U = true;
                            ok5Var.e = true;
                            ok5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            ok5Var.v0 = -pl.M(6.0f);
                            fragmentContextView.B0 = ok5Var;
                            ok5Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            if (eVar2 instanceof bw1) {
                                ok5Var.l(((bw1) eVar2).L);
                            }
                            ok5Var.u(ag6.M0(2131744867, null));
                            ok5Var.r0 = new ch(ok5Var, b2);
                            fragmentContextView.C0.addView(ok5Var, j0f.e(-1, rt7.f2, 55));
                            ok5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 15:
                st4 st4Var = (st4) this.b;
                r7 r7Var = (r7) this.c;
                int indexOf = st4Var.H.indexOf(r7Var.getFilter());
                if (st4Var.K != indexOf) {
                    st4Var.K = indexOf;
                    st4Var.f();
                    break;
                } else if (r7Var.getFilter().h) {
                    if (r7Var.a.f) {
                        vk4 filter = r7Var.getFilter();
                        st4Var.g(filter);
                        rt4 rt4Var = st4Var.J;
                        if (rt4Var != null) {
                            ((vk3) rt4Var).a(filter);
                            break;
                        }
                    } else {
                        r7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                l11.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 17:
                tg tgVar = (tg) this.b;
                ly0 ly0Var = (ly0) this.c;
                tgVar.run();
                ly0Var.dismiss();
                break;
            case 18:
                ((jg2) this.c).a(Long.valueOf(((mw4) this.b).d));
                break;
            case 19:
                cx4 cx4Var = (cx4) this.b;
                cx4Var.f((ms6) this.c, false);
                cx4Var.G.p();
                break;
            case 20:
                final jz4 jz4Var = (jz4) this.b;
                final o8 o8Var = (o8) this.c;
                if (jz4Var.d) {
                    if (!o8Var.a.R) {
                        o8Var.b(true);
                        String str2 = jz4Var.h;
                        fkc fkcVar2 = new fkc() { // from class: iz4
                            @Override // fkc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                o8 o8Var2 = o8Var;
                                jz4 jz4Var2 = jz4Var;
                                switch (b5) {
                                    case 0:
                                        o8Var2.b(false);
                                        kz4 kz4Var = (kz4) jz4Var2;
                                        pl.f3(new qk4(kz4Var, (byte) 16), 200L);
                                        kz4Var.r.dismiss();
                                        break;
                                    default:
                                        o8Var2.b(false);
                                        wn0.c((TLRPC.TL_error) obj, jz4Var2.n, jz4Var2.c, new hz4(jz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        fkc fkcVar3 = new fkc() { // from class: iz4
                            @Override // fkc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                o8 o8Var2 = o8Var;
                                jz4 jz4Var2 = jz4Var;
                                switch (b5) {
                                    case 0:
                                        o8Var2.b(false);
                                        kz4 kz4Var = (kz4) jz4Var2;
                                        pl.f3(new qk4(kz4Var, (byte) 16), 200L);
                                        kz4Var.r.dismiss();
                                        break;
                                    default:
                                        o8Var2.b(false);
                                        wn0.c((TLRPC.TL_error) obj, jz4Var2.n, jz4Var2.c, new hz4(jz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(nic.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new fo0(fkcVar3, fkcVar2, b4), 2);
                        break;
                    }
                } else {
                    ((kz4) jz4Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                final t05 t05Var = (t05) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                ny5 I = ny5.I(t05Var.c, t05Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ag6.M0(2131745273, null), new Runnable() { // from class: k05
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        t05 t05Var2 = t05Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                bw1 bw1Var = new bw1(bundle);
                                e eVar3 = t05Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        zg0 zg0Var = new zg0();
                                        zg0Var.a = true;
                                        S.showAsSheet(bw1Var, zg0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(bw1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = t05Var2.n1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        zg0 zg0Var2 = new zg0();
                                        zg0Var2.a = true;
                                        S2.showAsSheet(profileActivity, zg0Var2);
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
                I.b(R.drawable.msg_openprofile, ag6.M0(2131747460, null), new Runnable() { // from class: k05
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        t05 t05Var2 = t05Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                bw1 bw1Var = new bw1(bundle);
                                e eVar3 = t05Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        zg0 zg0Var = new zg0();
                                        zg0Var.a = true;
                                        S.showAsSheet(bw1Var, zg0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(bw1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = t05Var2.n1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        zg0 zg0Var2 = new zg0();
                                        zg0Var2.a = true;
                                        S2.showAsSheet(profileActivity, zg0Var2);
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
                I.c0();
                break;
            case 22:
                b61 b61Var = (b61) this.b;
                xp7 xp7Var = (xp7) this.c;
                if (!b61Var.R) {
                    xp7Var.dismiss();
                    break;
                }
                break;
            case 23:
                x85 x85Var = (x85) this.b;
                gp7 gp7Var = (gp7) this.c;
                if (!x85Var.m) {
                    gp7Var.dismiss();
                    break;
                }
                break;
            case 24:
                za5 za5Var = (za5) this.b;
                TextView textView2 = (TextView) this.c;
                nd5 nd5Var = za5Var.F;
                le2 le2Var = nd5Var.P2;
                if (le2Var != null && le2Var.w) {
                    nd5Var.w1(textView2);
                    break;
                }
                break;
            case 25:
                new ad5((LaunchActivity) this.c, (tb) this.b).show();
                break;
            case 26:
                ib5 ib5Var = (ib5) this.b;
                nd5 nd5Var2 = (nd5) this.c;
                le2 le2Var2 = ib5Var.j0;
                if (le2Var2 == null || !le2Var2.b.rtmp_stream) {
                    ue5.g0 = false;
                    nd5Var2.dismiss();
                    break;
                } else {
                    by9.f(nd5Var2.X1);
                    break;
                }
                break;
            case 27:
                ai5 ai5Var = (ai5) this.b;
                ((ye2) this.c).run();
                ai5Var.dismiss();
                break;
            case 28:
                cw5 cw5Var = (cw5) this.b;
                x89 x89Var = (x89) this.c;
                if (!rl3.F4) {
                    rl3.F4 = true;
                    boolean o = lvb.I.o();
                    boolean z5 = !o;
                    kvb O0 = !o ? lvb.O0("Night") : lvb.O0("Blue");
                    lvb.o = 0;
                    lvb.u1();
                    lvb.A();
                    u89 u89Var = cw5Var.w;
                    u89Var.L(!o ? u89Var.e[0] - 1 : 0);
                    x89Var.d();
                    int[] iArr = {(x89Var.getMeasuredWidth() / 2) + r13, (x89Var.getMeasuredHeight() / 2) + r13};
                    x89Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    rt7.e().k(rt7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z5), x89Var);
                    x89Var.setContentDescription(ag6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            default:
                ny5 ny5Var = (ny5) this.b;
                ((ti3) this.c).run();
                if (ny5Var.P) {
                    ny5Var.v();
                    break;
                }
                break;
        }
    }
}
