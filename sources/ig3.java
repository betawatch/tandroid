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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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

    /* JADX WARN: Removed duplicated region for block: B:250:0x060e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        od9 U;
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
                kfc kfcVar = (kfc) this.c;
                lg3Var.s2 = !lg3Var.s2;
                kfcVar.O(true);
                break;
            case 1:
                bh3 bh3Var = (bh3) this.b;
                b81 b81Var = (b81) this.c;
                ah3 ah3Var = bh3Var.O1;
                b75[] b75VarArr = bh3Var.S1;
                for (b75 b75Var : b75VarArr) {
                    if (b75Var != null) {
                        boolean z = b75Var.b;
                    }
                }
                ii2 ii2Var = (ii2) view;
                int intValue = ((Integer) ii2Var.getTag()).intValue();
                b75 b75Var2 = b75VarArr[intValue];
                boolean z2 = b75Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    b75Var2.b = z3;
                    b75Var2.c = true;
                    z2 = z3;
                }
                ii2Var.c(z2, true);
                boolean z4 = b75VarArr[intValue].b;
                ArrayList arrayList4 = b81Var.d;
                HashSet hashSet = b81Var.j;
                if (intValue == 0) {
                    b81Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = b81Var.e;
                        b81Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = b81Var.f;
                        b81Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = b81Var.g;
                        b81Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = b81Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((a81) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((a81) arrayList3.get(i));
                                        b81Var.g((a81) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    b81Var.g((a81) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    bh3Var.V1.d();
                    bh3Var.R1.a(ah3Var.d(), true);
                    ah3Var.c(true);
                    break;
                } else {
                    b81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                bh3Var.V1.d();
                bh3Var.R1.a(ah3Var.d(), true);
                ah3Var.c(true);
            case 2:
                rl3 rl3Var = (rl3) this.b;
                ((by5) this.c).v();
                rl3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((rl3) this.b).R3((pd[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                rl3 rl3Var2 = (rl3) this.b;
                rl3Var2.K4((ArrayList) this.c, ds7.m1, false, false, null);
                rl3Var2.finishPreviewFragment();
                break;
            case 6:
                ((rl3) this.b).n4((lk0) this.c);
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
                o71 o71Var = (o71) this.b;
                e eVar = (e) this.c;
                o71Var.dismiss();
                eVar.presentFragment(new x71());
                break;
            case 9:
                o04 o04Var = (o04) this.b;
                om omVar = (om) this.c;
                m8 m8Var = o04Var.w1;
                if (m8Var != null) {
                    m8Var.d(true);
                    o04Var.w1 = null;
                    SpannableString spannableString = new SpannableString(s87.U(dm.e(o04Var.a, omVar.getDocumentId())));
                    spannableString.setSpan(omVar, 0, spannableString.length(), 33);
                    if (ol.g(spannableString)) {
                        new b41((FrameLayout) o04Var.b, o04Var.H0).i(of6.M0(2131751141, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                j44 j44Var = (j44) this.b;
                n9b n9bVar = (n9b) this.c;
                r44 r44Var = j44Var.w;
                z14 z14Var = r44Var.E0;
                if (z14Var.indexOfChild(n9bVar) != -1 && (U = z14Var.U(n9bVar)) != null) {
                    if (U.b() == r44Var.g1) {
                        if (r44Var.i1 != null) {
                            s34 s34Var = r44Var.u1;
                            if (s34Var != null) {
                                s34Var.y(r44Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = yg7.s1(r44Var.d1).Z3.edit();
                            String str = "group_hide_stickers_" + r44Var.K1.id;
                            TLRPC.StickerSet stickerSet = r44Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            r44Var.Y(false);
                            j44 j44Var2 = r44Var.z0;
                            if (j44Var2 != null) {
                                j44Var2.f();
                                break;
                            }
                        }
                    } else if (j44Var.h.get(U.b()) == r44Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j44Var.c);
                        alertDialog$Builder.a.S = of6.M0(2131752020, null);
                        alertDialog$Builder.a.U = of6.M0(2131752021, null);
                        alertDialog$Builder.j(of6.M0(2131752056, null), new iw3(j44Var, b));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.show();
                        TextView textView = (TextView) pdVar.c(-1);
                        if (textView != null) {
                            uub.X(textView, wtb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((tb4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                ck4 ck4Var = (ck4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((dk4) this.c).getSuggestedFilter();
                eg7 eg7Var = new eg7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                eg7Var.b = tL_textWithEntities.text;
                eg7Var.c = tL_textWithEntities.entities;
                eg7Var.a = 2;
                while (ck4Var.e.getMessagesController().J0.get(eg7Var.a) != null) {
                    eg7Var.a++;
                }
                eg7Var.f = ck4Var.e.getMessagesController().T0().size();
                eg7Var.d = -1;
                eg7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = eg7Var.g;
                            int i4 = yg7.s5;
                            eg7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = eg7Var.g;
                            int i6 = yg7.s5;
                            eg7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = eg7Var.g;
                            int i8 = yg7.s5;
                            eg7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = eg7Var.g;
                            int i10 = yg7.s5;
                            eg7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = eg7Var.g;
                            int i12 = yg7.s5;
                            eg7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = eg7Var.g;
                            int i14 = yg7.s5;
                            eg7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = eg7Var.g;
                            int i16 = yg7.s5;
                            eg7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = eg7Var.g;
                            int i18 = yg7.s5;
                            eg7Var.g = i17 | 32;
                        }
                        gi4.z0(eg7Var, eg7Var.g, eg7Var.b, eg7Var.c, eg7Var.n, eg7Var.m, eg7Var.h, eg7Var.i, eg7Var.j, true, true, true, true, true, ck4Var.e, new ii4(ck4Var, suggestedFilter, b2));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = eg7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = eg7Var.i;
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
                            i19 = t5f.c(i19, 1, j, arrayList2);
                        }
                        i2++;
                    }
                }
            case 13:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = (float[]) this.c;
                float[] fArr2 = FragmentContextView.W0;
                float z5 = MediaController.y().z(fragmentContextView.W);
                int i20 = 0;
                while (true) {
                    if (i20 >= 3) {
                        i20 = -1;
                    } else if (z5 - 0.1f > fArr[i20]) {
                        i20++;
                    }
                }
                int i21 = i20 + 1;
                if (i21 >= 3) {
                    i21 = 0;
                }
                float f = fArr[i21];
                MediaController.y().n0(fragmentContextView.W, f);
                fragmentContextView.l(z5, f, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (fragmentContextView.B0 == null && currentTimeMillis - fragmentContextView.D0 > 300) {
                    gk5 gk5Var = gk5.w;
                    if (gk5Var.c()) {
                        gk5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            ek5 ek5Var = new ek5(fragmentContextView.getContext(), 1);
                            ek5Var.q(true);
                            ek5Var.d = 2300L;
                            ek5Var.U = true;
                            ek5Var.e = true;
                            ek5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            ek5Var.v0 = -ol.M(6.0f);
                            fragmentContextView.B0 = ek5Var;
                            ek5Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            if (eVar2 instanceof bw1) {
                                ek5Var.l(((bw1) eVar2).L);
                            }
                            ek5Var.u(of6.M0(2131744912, null));
                            ek5Var.r0 = new bh(ek5Var, b2);
                            fragmentContextView.C0.addView(ek5Var, sye.e(-1, ds7.f2, 55));
                            ek5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 14:
                it4 it4Var = (it4) this.b;
                q7 q7Var = (q7) this.c;
                int indexOf = it4Var.H.indexOf(q7Var.getFilter());
                if (it4Var.K != indexOf) {
                    it4Var.K = indexOf;
                    it4Var.f();
                    break;
                } else if (q7Var.getFilter().h) {
                    if (q7Var.a.f) {
                        jk4 filter = q7Var.getFilter();
                        it4Var.g(filter);
                        ht4 ht4Var = it4Var.J;
                        if (ht4Var != null) {
                            ((vk3) ht4Var).a(filter);
                            break;
                        }
                    } else {
                        q7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 15:
                k11.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 16:
                sg sgVar = (sg) this.b;
                ky0 ky0Var = (ky0) this.c;
                sgVar.run();
                ky0Var.dismiss();
                break;
            case 17:
                ((jg2) this.c).a(Long.valueOf(((cw4) this.b).d));
                break;
            case 18:
                rw4 rw4Var = (rw4) this.b;
                rw4Var.f((as6) this.c, false);
                rw4Var.G.p();
                break;
            case 19:
                final zy4 zy4Var = (zy4) this.b;
                final n8 n8Var = (n8) this.c;
                if (zy4Var.d) {
                    if (!n8Var.a.R) {
                        n8Var.b(true);
                        String str2 = zy4Var.h;
                        pic picVar = new pic() { // from class: yy4
                            @Override // pic
                            public final void a(Object obj) {
                                byte b5 = b4;
                                n8 n8Var2 = n8Var;
                                zy4 zy4Var2 = zy4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        az4 az4Var = (az4) zy4Var2;
                                        ol.e3(new ul4(az4Var, (byte) 15), 200L);
                                        az4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        vn0.c((TLRPC.TL_error) obj, zy4Var2.n, zy4Var2.c, new xy4(zy4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        pic picVar2 = new pic() { // from class: yy4
                            @Override // pic
                            public final void a(Object obj) {
                                byte b5 = b3;
                                n8 n8Var2 = n8Var;
                                zy4 zy4Var2 = zy4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        az4 az4Var = (az4) zy4Var2;
                                        ol.e3(new ul4(az4Var, (byte) 15), 200L);
                                        az4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        vn0.c((TLRPC.TL_error) obj, zy4Var2.n, zy4Var2.c, new xy4(zy4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xgc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new eo0(picVar2, picVar, b4), 2);
                        break;
                    }
                } else {
                    ((az4) zy4Var).r.dismiss();
                    break;
                }
                break;
            case 20:
                final j05 j05Var = (j05) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                by5 I = by5.I(j05Var.c, j05Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, of6.M0(2131745316, null), new Runnable() { // from class: a05
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        j05 j05Var2 = j05Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                bw1 bw1Var = new bw1(bundle);
                                e eVar3 = j05Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        yg0 yg0Var = new yg0();
                                        yg0Var.a = true;
                                        S.showAsSheet(bw1Var, yg0Var);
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
                                e eVar4 = j05Var2.n1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        yg0 yg0Var2 = new yg0();
                                        yg0Var2.a = true;
                                        S2.showAsSheet(profileActivity, yg0Var2);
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
                I.b(R.drawable.msg_openprofile, of6.M0(2131747500, null), new Runnable() { // from class: a05
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        j05 j05Var2 = j05Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                bw1 bw1Var = new bw1(bundle);
                                e eVar3 = j05Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        yg0 yg0Var = new yg0();
                                        yg0Var.a = true;
                                        S.showAsSheet(bw1Var, yg0Var);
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
                                e eVar4 = j05Var2.n1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        yg0 yg0Var2 = new yg0();
                                        yg0Var2.a = true;
                                        S2.showAsSheet(profileActivity, yg0Var2);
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
            case 21:
                a61 a61Var = (a61) this.b;
                lp7 lp7Var = (lp7) this.c;
                if (!a61Var.R) {
                    lp7Var.dismiss();
                    break;
                }
                break;
            case 22:
                n85 n85Var = (n85) this.b;
                uo7 uo7Var = (uo7) this.c;
                if (!n85Var.m) {
                    uo7Var.dismiss();
                    break;
                }
                break;
            case 23:
                pa5 pa5Var = (pa5) this.b;
                TextView textView2 = (TextView) this.c;
                dd5 dd5Var = pa5Var.F;
                le2 le2Var = dd5Var.P2;
                if (le2Var != null && le2Var.w) {
                    dd5Var.w1(textView2);
                    break;
                }
                break;
            case 24:
                new pc5((LaunchActivity) this.c, (tb) this.b).show();
                break;
            case 25:
                ya5 ya5Var = (ya5) this.b;
                dd5 dd5Var2 = (dd5) this.c;
                le2 le2Var2 = ya5Var.j0;
                if (le2Var2 == null || !le2Var2.b.rtmp_stream) {
                    le5.g0 = false;
                    dd5Var2.dismiss();
                    break;
                } else {
                    sw9.f(dd5Var2.X1);
                    break;
                }
                break;
            case 26:
                qh5 qh5Var = (qh5) this.b;
                ((ye2) this.c).run();
                qh5Var.dismiss();
                break;
            case 27:
                sv5 sv5Var = (sv5) this.b;
                n79 n79Var = (n79) this.c;
                if (!rl3.E4) {
                    rl3.E4 = true;
                    boolean o = wtb.I.o();
                    boolean z6 = !o;
                    vtb O0 = !o ? wtb.O0("Night") : wtb.O0("Blue");
                    wtb.o = 0;
                    wtb.u1();
                    wtb.A();
                    k79 k79Var = sv5Var.w;
                    k79Var.L(!o ? k79Var.e[0] - 1 : 0);
                    n79Var.d();
                    int[] iArr = {(n79Var.getMeasuredWidth() / 2) + r13, (n79Var.getMeasuredHeight() / 2) + r13};
                    n79Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    ds7.e().k(ds7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z6), n79Var);
                    n79Var.setContentDescription(of6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 28:
                by5 by5Var = (by5) this.b;
                ((ti3) this.c).run();
                if (by5Var.O) {
                    by5Var.v();
                    break;
                }
                break;
            default:
                by5 by5Var2 = (by5) this.b;
                yt6 yt6Var = (yt6) this.c;
                by5Var2.v();
                yt6Var.run();
                break;
        }
    }
}
