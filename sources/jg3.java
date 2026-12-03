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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jg3(Object obj, Object obj2, byte b) {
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
                mg3 mg3Var = (mg3) this.b;
                lfc lfcVar = (lfc) this.c;
                mg3Var.s2 = !mg3Var.s2;
                lfcVar.O(true);
                break;
            case 1:
                ch3 ch3Var = (ch3) this.b;
                c81 c81Var = (c81) this.c;
                bh3 bh3Var = ch3Var.O1;
                d75[] d75VarArr = ch3Var.S1;
                for (d75 d75Var : d75VarArr) {
                    if (d75Var != null) {
                        boolean z = d75Var.b;
                    }
                }
                ji2 ji2Var = (ji2) view;
                int intValue = ((Integer) ji2Var.getTag()).intValue();
                d75 d75Var2 = d75VarArr[intValue];
                boolean z2 = d75Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    d75Var2.b = z3;
                    d75Var2.c = true;
                    z2 = z3;
                }
                ji2Var.c(z2, true);
                boolean z4 = d75VarArr[intValue].b;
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
                    ch3Var.V1.d();
                    ch3Var.R1.a(bh3Var.d(), true);
                    bh3Var.c(true);
                    break;
                } else {
                    c81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                ch3Var.V1.d();
                ch3Var.R1.a(bh3Var.d(), true);
                bh3Var.c(true);
            case 2:
                sl3 sl3Var = (sl3) this.b;
                ((dy5) this.c).v();
                sl3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((sl3) this.b).R3((qd[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                sl3 sl3Var2 = (sl3) this.b;
                sl3Var2.K4((ArrayList) this.c, es7.m1, false, false, null);
                sl3Var2.finishPreviewFragment();
                break;
            case 6:
                ((sl3) this.b).n4((mk0) this.c);
                break;
            case 7:
                rm3 rm3Var = (rm3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (rm3Var.getAlpha() > 0.5f && onClickListener != null) {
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
                m8 m8Var = p04Var.w1;
                if (m8Var != null) {
                    m8Var.d(true);
                    p04Var.w1 = null;
                    SpannableString spannableString = new SpannableString(u87.U(em.e(p04Var.a, pmVar.getDocumentId())));
                    spannableString.setSpan(pmVar, 0, spannableString.length(), 33);
                    if (pl.g(spannableString)) {
                        new c41((FrameLayout) p04Var.b, p04Var.H0).i(qf6.M0(2131751141, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                k44 k44Var = (k44) this.b;
                o9b o9bVar = (o9b) this.c;
                s44 s44Var = k44Var.w;
                a24 a24Var = s44Var.E0;
                if (a24Var.indexOfChild(o9bVar) != -1 && (U = a24Var.U(o9bVar)) != null) {
                    if (U.b() == s44Var.g1) {
                        if (s44Var.i1 != null) {
                            t34 t34Var = s44Var.u1;
                            if (t34Var != null) {
                                t34Var.y(s44Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = ah7.s1(s44Var.d1).b4.edit();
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
                        alertDialog$Builder.a.S = qf6.M0(2131752020, null);
                        alertDialog$Builder.a.U = qf6.M0(2131752021, null);
                        alertDialog$Builder.j(qf6.M0(2131752056, null), new jw3(k44Var, b));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.show();
                        TextView textView = (TextView) qdVar.c(-1);
                        if (textView != null) {
                            uub.X(textView, wtb.q7, null);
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
                gg7 gg7Var = new gg7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                gg7Var.b = tL_textWithEntities.text;
                gg7Var.c = tL_textWithEntities.entities;
                gg7Var.a = 2;
                while (dk4Var.e.getMessagesController().L0.get(gg7Var.a) != null) {
                    gg7Var.a++;
                }
                gg7Var.f = dk4Var.e.getMessagesController().T0().size();
                gg7Var.d = -1;
                gg7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = gg7Var.g;
                            int i4 = ah7.u5;
                            gg7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = gg7Var.g;
                            int i6 = ah7.u5;
                            gg7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = gg7Var.g;
                            int i8 = ah7.u5;
                            gg7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = gg7Var.g;
                            int i10 = ah7.u5;
                            gg7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = gg7Var.g;
                            int i12 = ah7.u5;
                            gg7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = gg7Var.g;
                            int i14 = ah7.u5;
                            gg7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = gg7Var.g;
                            int i16 = ah7.u5;
                            gg7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = gg7Var.g;
                            int i18 = ah7.u5;
                            gg7Var.g = i17 | 32;
                        }
                        hi4.z0(gg7Var, gg7Var.g, gg7Var.b, gg7Var.c, gg7Var.n, gg7Var.m, gg7Var.h, gg7Var.i, gg7Var.j, true, true, true, true, true, dk4Var.e, new ji4(dk4Var, suggestedFilter, b2));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = gg7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = gg7Var.i;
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
                    ik5 ik5Var = ik5.w;
                    if (ik5Var.c()) {
                        ik5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            gk5 gk5Var = new gk5(fragmentContextView.getContext(), 1);
                            gk5Var.q(true);
                            gk5Var.d = 2300L;
                            gk5Var.U = true;
                            gk5Var.e = true;
                            gk5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            gk5Var.v0 = -pl.M(6.0f);
                            fragmentContextView.B0 = gk5Var;
                            gk5Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            if (eVar2 instanceof cw1) {
                                gk5Var.l(((cw1) eVar2).L);
                            }
                            gk5Var.u(qf6.M0(2131744909, null));
                            gk5Var.r0 = new ch(gk5Var, b2);
                            fragmentContextView.C0.addView(gk5Var, sye.e(-1, es7.f2, 55));
                            gk5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 14:
                kt4 kt4Var = (kt4) this.b;
                q7 q7Var = (q7) this.c;
                int indexOf = kt4Var.H.indexOf(q7Var.getFilter());
                if (kt4Var.K != indexOf) {
                    kt4Var.K = indexOf;
                    kt4Var.f();
                    break;
                } else if (q7Var.getFilter().h) {
                    if (q7Var.a.f) {
                        kk4 filter = q7Var.getFilter();
                        kt4Var.g(filter);
                        jt4 jt4Var = kt4Var.J;
                        if (jt4Var != null) {
                            ((wk3) jt4Var).a(filter);
                            break;
                        }
                    } else {
                        q7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 15:
                l11.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 16:
                tg tgVar = (tg) this.b;
                ly0 ly0Var = (ly0) this.c;
                tgVar.run();
                ly0Var.dismiss();
                break;
            case 17:
                ((kg2) this.c).a(Long.valueOf(((ew4) this.b).d));
                break;
            case 18:
                tw4 tw4Var = (tw4) this.b;
                tw4Var.f((cs6) this.c, false);
                tw4Var.G.p();
                break;
            case 19:
                final bz4 bz4Var = (bz4) this.b;
                final n8 n8Var = (n8) this.c;
                if (bz4Var.d) {
                    if (!n8Var.a.R) {
                        n8Var.b(true);
                        String str2 = bz4Var.h;
                        qic qicVar = new qic() { // from class: az4
                            @Override // qic
                            public final void a(Object obj) {
                                byte b5 = b4;
                                n8 n8Var2 = n8Var;
                                bz4 bz4Var2 = bz4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        cz4 cz4Var = (cz4) bz4Var2;
                                        pl.f3(new vl4(cz4Var, (byte) 15), 200L);
                                        cz4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        wn0.c((TLRPC.TL_error) obj, bz4Var2.n, bz4Var2.c, new zy4(bz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        qic qicVar2 = new qic() { // from class: az4
                            @Override // qic
                            public final void a(Object obj) {
                                byte b5 = b3;
                                n8 n8Var2 = n8Var;
                                bz4 bz4Var2 = bz4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        cz4 cz4Var = (cz4) bz4Var2;
                                        pl.f3(new vl4(cz4Var, (byte) 15), 200L);
                                        cz4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        wn0.c((TLRPC.TL_error) obj, bz4Var2.n, bz4Var2.c, new zy4(bz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new fo0(qicVar2, qicVar, b4), 2);
                        break;
                    }
                } else {
                    ((cz4) bz4Var).r.dismiss();
                    break;
                }
                break;
            case 20:
                final l05 l05Var = (l05) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                dy5 I = dy5.I(l05Var.c, l05Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, qf6.M0(2131745313, null), new Runnable() { // from class: c05
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        l05 l05Var2 = l05Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                cw1 cw1Var = new cw1(bundle);
                                e eVar3 = l05Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        zg0 zg0Var = new zg0();
                                        zg0Var.a = true;
                                        S.showAsSheet(cw1Var, zg0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(cw1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = l05Var2.n1;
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
                I.b(R.drawable.msg_openprofile, qf6.M0(2131747500, null), new Runnable() { // from class: c05
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        l05 l05Var2 = l05Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                cw1 cw1Var = new cw1(bundle);
                                e eVar3 = l05Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        zg0 zg0Var = new zg0();
                                        zg0Var.a = true;
                                        S.showAsSheet(cw1Var, zg0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(cw1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = l05Var2.n1;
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
            case 21:
                b61 b61Var = (b61) this.b;
                mp7 mp7Var = (mp7) this.c;
                if (!b61Var.R) {
                    mp7Var.dismiss();
                    break;
                }
                break;
            case 22:
                p85 p85Var = (p85) this.b;
                vo7 vo7Var = (vo7) this.c;
                if (!p85Var.m) {
                    vo7Var.dismiss();
                    break;
                }
                break;
            case 23:
                ra5 ra5Var = (ra5) this.b;
                TextView textView2 = (TextView) this.c;
                fd5 fd5Var = ra5Var.F;
                me2 me2Var = fd5Var.P2;
                if (me2Var != null && me2Var.w) {
                    fd5Var.w1(textView2);
                    break;
                }
                break;
            case 24:
                new rc5((LaunchActivity) this.c, (tb) this.b).show();
                break;
            case 25:
                ab5 ab5Var = (ab5) this.b;
                fd5 fd5Var2 = (fd5) this.c;
                me2 me2Var2 = ab5Var.j0;
                if (me2Var2 == null || !me2Var2.b.rtmp_stream) {
                    ne5.g0 = false;
                    fd5Var2.dismiss();
                    break;
                } else {
                    tw9.f(fd5Var2.X1);
                    break;
                }
                break;
            case 26:
                sh5 sh5Var = (sh5) this.b;
                ((ze2) this.c).run();
                sh5Var.dismiss();
                break;
            case 27:
                uv5 uv5Var = (uv5) this.b;
                o79 o79Var = (o79) this.c;
                if (!sl3.F4) {
                    sl3.F4 = true;
                    boolean o = wtb.I.o();
                    boolean z5 = !o;
                    vtb O0 = !o ? wtb.O0("Night") : wtb.O0("Blue");
                    wtb.o = 0;
                    wtb.u1();
                    wtb.A();
                    l79 l79Var = uv5Var.w;
                    l79Var.L(!o ? l79Var.e[0] - 1 : 0);
                    o79Var.d();
                    int[] iArr = {(o79Var.getMeasuredWidth() / 2) + r13, (o79Var.getMeasuredHeight() / 2) + r13};
                    o79Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    es7.e().k(es7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z5), o79Var);
                    o79Var.setContentDescription(qf6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 28:
                dy5 dy5Var = (dy5) this.b;
                ((ui3) this.c).run();
                if (dy5Var.O) {
                    dy5Var.v();
                    break;
                }
                break;
            default:
                dy5 dy5Var2 = (dy5) this.b;
                au6 au6Var = (au6) this.c;
                dy5Var2.v();
                au6Var.run();
                break;
        }
    }
}
