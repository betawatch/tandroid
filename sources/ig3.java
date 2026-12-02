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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        pd9 U;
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
                lfc lfcVar = (lfc) this.c;
                lg3Var.s2 = !lg3Var.s2;
                lfcVar.O(true);
                break;
            case 1:
                bh3 bh3Var = (bh3) this.b;
                b81 b81Var = (b81) this.c;
                ah3 ah3Var = bh3Var.O1;
                c75[] c75VarArr = bh3Var.S1;
                for (c75 c75Var : c75VarArr) {
                    if (c75Var != null) {
                        boolean z = c75Var.b;
                    }
                }
                ii2 ii2Var = (ii2) view;
                int intValue = ((Integer) ii2Var.getTag()).intValue();
                c75 c75Var2 = c75VarArr[intValue];
                boolean z2 = c75Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    c75Var2.b = z3;
                    c75Var2.c = true;
                    z2 = z3;
                }
                ii2Var.c(z2, true);
                boolean z4 = c75VarArr[intValue].b;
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
                ((cy5) this.c).v();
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
                rl3Var2.K4((ArrayList) this.c, es7.m1, false, false, null);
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
                    SpannableString spannableString = new SpannableString(t87.U(dm.e(o04Var.a, omVar.getDocumentId())));
                    spannableString.setSpan(omVar, 0, spannableString.length(), 33);
                    if (ol.g(spannableString)) {
                        new b41((FrameLayout) o04Var.b, o04Var.H0).i(pf6.M0(2131751141, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                j44 j44Var = (j44) this.b;
                o9b o9bVar = (o9b) this.c;
                r44 r44Var = j44Var.w;
                z14 z14Var = r44Var.E0;
                if (z14Var.indexOfChild(o9bVar) != -1 && (U = z14Var.U(o9bVar)) != null) {
                    if (U.b() == r44Var.g1) {
                        if (r44Var.i1 != null) {
                            s34 s34Var = r44Var.u1;
                            if (s34Var != null) {
                                s34Var.y(r44Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = zg7.s1(r44Var.d1).Z3.edit();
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
                        alertDialog$Builder.a.S = pf6.M0(2131752020, null);
                        alertDialog$Builder.a.U = pf6.M0(2131752021, null);
                        alertDialog$Builder.j(pf6.M0(2131752056, null), new iw3(j44Var, b));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.show();
                        TextView textView = (TextView) pdVar.c(-1);
                        if (textView != null) {
                            vub.X(textView, xtb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((ub4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                dk4 dk4Var = (dk4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((ek4) this.c).getSuggestedFilter();
                fg7 fg7Var = new fg7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                fg7Var.b = tL_textWithEntities.text;
                fg7Var.c = tL_textWithEntities.entities;
                fg7Var.a = 2;
                while (dk4Var.e.getMessagesController().J0.get(fg7Var.a) != null) {
                    fg7Var.a++;
                }
                fg7Var.f = dk4Var.e.getMessagesController().T0().size();
                fg7Var.d = -1;
                fg7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = fg7Var.g;
                            int i4 = zg7.s5;
                            fg7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = fg7Var.g;
                            int i6 = zg7.s5;
                            fg7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = fg7Var.g;
                            int i8 = zg7.s5;
                            fg7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = fg7Var.g;
                            int i10 = zg7.s5;
                            fg7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = fg7Var.g;
                            int i12 = zg7.s5;
                            fg7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = fg7Var.g;
                            int i14 = zg7.s5;
                            fg7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = fg7Var.g;
                            int i16 = zg7.s5;
                            fg7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = fg7Var.g;
                            int i18 = zg7.s5;
                            fg7Var.g = i17 | 32;
                        }
                        hi4.z0(fg7Var, fg7Var.g, fg7Var.b, fg7Var.c, fg7Var.n, fg7Var.m, fg7Var.h, fg7Var.i, fg7Var.j, true, true, true, true, true, dk4Var.e, new ji4(dk4Var, suggestedFilter, b2));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = fg7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = fg7Var.i;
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
                            i19 = u5f.c(i19, 1, j, arrayList2);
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
                    hk5 hk5Var = hk5.w;
                    if (hk5Var.c()) {
                        hk5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            fk5 fk5Var = new fk5(fragmentContextView.getContext(), 1);
                            fk5Var.q(true);
                            fk5Var.d = 2300L;
                            fk5Var.U = true;
                            fk5Var.e = true;
                            fk5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            fk5Var.v0 = -ol.M(6.0f);
                            fragmentContextView.B0 = fk5Var;
                            fk5Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            if (eVar2 instanceof bw1) {
                                fk5Var.l(((bw1) eVar2).L);
                            }
                            fk5Var.u(pf6.M0(2131744912, null));
                            fk5Var.r0 = new bh(fk5Var, b2);
                            fragmentContextView.C0.addView(fk5Var, tye.e(-1, es7.f2, 55));
                            fk5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 14:
                jt4 jt4Var = (jt4) this.b;
                q7 q7Var = (q7) this.c;
                int indexOf = jt4Var.H.indexOf(q7Var.getFilter());
                if (jt4Var.K != indexOf) {
                    jt4Var.K = indexOf;
                    jt4Var.f();
                    break;
                } else if (q7Var.getFilter().h) {
                    if (q7Var.a.f) {
                        kk4 filter = q7Var.getFilter();
                        jt4Var.g(filter);
                        it4 it4Var = jt4Var.J;
                        if (it4Var != null) {
                            ((vk3) it4Var).a(filter);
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
                ((jg2) this.c).a(Long.valueOf(((dw4) this.b).d));
                break;
            case 18:
                sw4 sw4Var = (sw4) this.b;
                sw4Var.f((bs6) this.c, false);
                sw4Var.G.p();
                break;
            case 19:
                final az4 az4Var = (az4) this.b;
                final n8 n8Var = (n8) this.c;
                if (az4Var.d) {
                    if (!n8Var.a.R) {
                        n8Var.b(true);
                        String str2 = az4Var.h;
                        qic qicVar = new qic() { // from class: zy4
                            @Override // qic
                            public final void a(Object obj) {
                                byte b5 = b4;
                                n8 n8Var2 = n8Var;
                                az4 az4Var2 = az4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        bz4 bz4Var = (bz4) az4Var2;
                                        ol.e3(new vl4(bz4Var, (byte) 15), 200L);
                                        bz4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        vn0.c((TLRPC.TL_error) obj, az4Var2.n, az4Var2.c, new yy4(az4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        qic qicVar2 = new qic() { // from class: zy4
                            @Override // qic
                            public final void a(Object obj) {
                                byte b5 = b3;
                                n8 n8Var2 = n8Var;
                                az4 az4Var2 = az4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        bz4 bz4Var = (bz4) az4Var2;
                                        ol.e3(new vl4(bz4Var, (byte) 15), 200L);
                                        bz4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        vn0.c((TLRPC.TL_error) obj, az4Var2.n, az4Var2.c, new yy4(az4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new eo0(qicVar2, qicVar, b4), 2);
                        break;
                    }
                } else {
                    ((bz4) az4Var).r.dismiss();
                    break;
                }
                break;
            case 20:
                final k05 k05Var = (k05) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                cy5 I = cy5.I(k05Var.c, k05Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, pf6.M0(2131745316, null), new Runnable() { // from class: b05
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        k05 k05Var2 = k05Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                bw1 bw1Var = new bw1(bundle);
                                e eVar3 = k05Var2.n1;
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
                                e eVar4 = k05Var2.n1;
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
                I.b(R.drawable.msg_openprofile, pf6.M0(2131747500, null), new Runnable() { // from class: b05
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        k05 k05Var2 = k05Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                bw1 bw1Var = new bw1(bundle);
                                e eVar3 = k05Var2.n1;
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
                                e eVar4 = k05Var2.n1;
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
                mp7 mp7Var = (mp7) this.c;
                if (!a61Var.R) {
                    mp7Var.dismiss();
                    break;
                }
                break;
            case 22:
                o85 o85Var = (o85) this.b;
                vo7 vo7Var = (vo7) this.c;
                if (!o85Var.m) {
                    vo7Var.dismiss();
                    break;
                }
                break;
            case 23:
                qa5 qa5Var = (qa5) this.b;
                TextView textView2 = (TextView) this.c;
                ed5 ed5Var = qa5Var.F;
                le2 le2Var = ed5Var.P2;
                if (le2Var != null && le2Var.w) {
                    ed5Var.w1(textView2);
                    break;
                }
                break;
            case 24:
                new qc5((LaunchActivity) this.c, (tb) this.b).show();
                break;
            case 25:
                za5 za5Var = (za5) this.b;
                ed5 ed5Var2 = (ed5) this.c;
                le2 le2Var2 = za5Var.j0;
                if (le2Var2 == null || !le2Var2.b.rtmp_stream) {
                    me5.g0 = false;
                    ed5Var2.dismiss();
                    break;
                } else {
                    tw9.f(ed5Var2.X1);
                    break;
                }
                break;
            case 26:
                rh5 rh5Var = (rh5) this.b;
                ((ye2) this.c).run();
                rh5Var.dismiss();
                break;
            case 27:
                tv5 tv5Var = (tv5) this.b;
                o79 o79Var = (o79) this.c;
                if (!rl3.E4) {
                    rl3.E4 = true;
                    boolean o = xtb.I.o();
                    boolean z6 = !o;
                    wtb O0 = !o ? xtb.O0("Night") : xtb.O0("Blue");
                    xtb.o = 0;
                    xtb.u1();
                    xtb.A();
                    l79 l79Var = tv5Var.w;
                    l79Var.K(!o ? l79Var.e[0] - 1 : 0);
                    o79Var.d();
                    int[] iArr = {(o79Var.getMeasuredWidth() / 2) + r13, (o79Var.getMeasuredHeight() / 2) + r13};
                    o79Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    es7.e().k(es7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z6), o79Var);
                    o79Var.setContentDescription(pf6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 28:
                cy5 cy5Var = (cy5) this.b;
                ((ti3) this.c).run();
                if (cy5Var.O) {
                    cy5Var.v();
                    break;
                }
                break;
            default:
                cy5 cy5Var2 = (cy5) this.b;
                zt6 zt6Var = (zt6) this.c;
                cy5Var2.v();
                zt6Var.run();
                break;
        }
    }
}
