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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ se3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x060d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        na9 U;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 5;
        byte b2 = 4;
        byte b3 = 3;
        ArrayList arrayList3 = null;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                ve3 ve3Var = (ve3) this.b;
                ccc cccVar = (ccc) this.c;
                ve3Var.w2 = !ve3Var.w2;
                cccVar.O(true);
                break;
            case 1:
                mf3 mf3Var = (mf3) this.b;
                e71 e71Var = (e71) this.c;
                lf3 lf3Var = mf3Var.S1;
                g45[] g45VarArr = mf3Var.W1;
                for (g45 g45Var : g45VarArr) {
                    if (g45Var != null) {
                        boolean z = g45Var.b;
                    }
                }
                bh2 bh2Var = (bh2) view;
                int intValue = ((Integer) bh2Var.getTag()).intValue();
                g45 g45Var2 = g45VarArr[intValue];
                boolean z2 = g45Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    g45Var2.b = z3;
                    g45Var2.c = true;
                    z2 = z3;
                }
                bh2Var.c(z2, true);
                boolean z4 = g45VarArr[intValue].b;
                ArrayList arrayList4 = e71Var.d;
                HashSet hashSet = e71Var.j;
                if (intValue == 0) {
                    e71Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = e71Var.e;
                        e71Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = e71Var.f;
                        e71Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = e71Var.g;
                        e71Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = e71Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((d71) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((d71) arrayList3.get(i));
                                        e71Var.g((d71) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    e71Var.g((d71) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    mf3Var.Z1.d();
                    mf3Var.V1.a(lf3Var.d(), true);
                    lf3Var.c(true);
                    break;
                } else {
                    e71Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                mf3Var.Z1.d();
                mf3Var.V1.a(lf3Var.d(), true);
                lf3Var.c(true);
            case 2:
                dk3 dk3Var = (dk3) this.b;
                ((gv5) this.c).v();
                dk3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((dk3) this.b).Q3((hd[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                dk3 dk3Var2 = (dk3) this.b;
                dk3Var2.J4((ArrayList) this.c, ep7.m1, false, false, null);
                dk3Var2.finishPreviewFragment();
                break;
            case 6:
                ((dk3) this.b).m4((nj0) this.c);
                break;
            case 7:
                dl3 dl3Var = (dl3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (dl3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                r61 r61Var = (r61) this.b;
                e eVar = (e) this.c;
                r61Var.dismiss();
                eVar.presentFragment(new a71());
                break;
            case 9:
                uy3 uy3Var = (uy3) this.b;
                gm gmVar = (gm) this.c;
                m8 m8Var = uy3Var.A1;
                if (m8Var != null) {
                    m8Var.d(true);
                    uy3Var.A1 = null;
                    SpannableString spannableString = new SpannableString(y57.U(vl.e(uy3Var.a, gmVar.getDocumentId())));
                    spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                    if (gl.g(spannableString)) {
                        new e31((FrameLayout) uy3Var.b, uy3Var.J0).i(sc6.M0(2131751141, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                p24 p24Var = (p24) this.b;
                j6b j6bVar = (j6b) this.c;
                x24 x24Var = p24Var.w;
                f04 f04Var = x24Var.E0;
                if (f04Var.indexOfChild(j6bVar) != -1 && (U = f04Var.U(j6bVar)) != null) {
                    if (U.b() == x24Var.g1) {
                        if (x24Var.i1 != null) {
                            y14 y14Var = x24Var.u1;
                            if (y14Var != null) {
                                y14Var.y(x24Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = ce7.s1(x24Var.d1).Z3.edit();
                            String str = "group_hide_stickers_" + x24Var.K1.id;
                            TLRPC.StickerSet stickerSet = x24Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            x24Var.X(false);
                            p24 p24Var2 = x24Var.z0;
                            if (p24Var2 != null) {
                                p24Var2.f();
                                break;
                            }
                        }
                    } else if (p24Var.h.get(U.b()) == x24Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(p24Var.c);
                        alertDialog$Builder.a.S = sc6.M0(2131752020, null);
                        alertDialog$Builder.a.U = sc6.M0(2131752021, null);
                        alertDialog$Builder.j(sc6.M0(2131752056, null), new ou3(p24Var, b));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.show();
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            nrb.X(textView, pqb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((y94) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                fi4 fi4Var = (fi4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((gi4) this.c).getSuggestedFilter();
                id7 id7Var = new id7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                id7Var.b = tL_textWithEntities.text;
                id7Var.c = tL_textWithEntities.entities;
                id7Var.a = 2;
                while (fi4Var.e.getMessagesController().J0.get(id7Var.a) != null) {
                    id7Var.a++;
                }
                id7Var.f = fi4Var.e.getMessagesController().T0().size();
                id7Var.d = -1;
                id7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = id7Var.g;
                            int i4 = ce7.s5;
                            id7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = id7Var.g;
                            int i6 = ce7.s5;
                            id7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = id7Var.g;
                            int i8 = ce7.s5;
                            id7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = id7Var.g;
                            int i10 = ce7.s5;
                            id7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = id7Var.g;
                            int i12 = ce7.s5;
                            id7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = id7Var.g;
                            int i14 = ce7.s5;
                            id7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = id7Var.g;
                            int i16 = ce7.s5;
                            id7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = id7Var.g;
                            int i18 = ce7.s5;
                            id7Var.g = i17 | 32;
                        }
                        kg4.y0(id7Var, id7Var.g, id7Var.b, id7Var.c, id7Var.n, id7Var.m, id7Var.h, id7Var.i, id7Var.j, true, true, true, true, true, fi4Var.e, new pf4(fi4Var, suggestedFilter, b2));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = id7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = id7Var.i;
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
                            i19 = a2f.c(i19, 1, j, arrayList2);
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
                MediaController.z().p0(fragmentContextView.W, f);
                fragmentContextView.l(A, f, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (fragmentContextView.B0 == null && currentTimeMillis - fragmentContextView.D0 > 300) {
                    lh5 lh5Var = lh5.w;
                    if (lh5Var.c()) {
                        lh5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            jh5 jh5Var = new jh5(fragmentContextView.getContext(), 1);
                            jh5Var.q(true);
                            jh5Var.d = 2300L;
                            jh5Var.U = true;
                            jh5Var.e = true;
                            jh5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            jh5Var.v0 = -gl.M(6.0f);
                            fragmentContextView.B0 = jh5Var;
                            jh5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            if (eVar2 instanceof cv1) {
                                jh5Var.l(((cv1) eVar2).L);
                            }
                            jh5Var.u(sc6.M0(2131744918, null));
                            jh5Var.r0 = new tg(jh5Var, b3);
                            fragmentContextView.C0.addView(jh5Var, que.e(-1, ep7.f2, 55));
                            jh5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 14:
                or4 or4Var = (or4) this.b;
                q7 q7Var = (q7) this.c;
                int indexOf = or4Var.H.indexOf(q7Var.getFilter());
                if (or4Var.K != indexOf) {
                    or4Var.K = indexOf;
                    or4Var.f();
                    break;
                } else if (q7Var.getFilter().h) {
                    if (q7Var.a.f) {
                        mi4 filter = q7Var.getFilter();
                        or4Var.g(filter);
                        nr4 nr4Var = or4Var.J;
                        if (nr4Var != null) {
                            ((gj3) nr4Var).a(filter);
                            break;
                        }
                    } else {
                        q7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 15:
                n01.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 16:
                kg kgVar = (kg) this.b;
                nx0 nx0Var = (nx0) this.c;
                kgVar.run();
                nx0Var.dismiss();
                break;
            case 17:
                ((cf2) this.c).a(Long.valueOf(((gu4) this.b).d));
                break;
            case 18:
                tu4 tu4Var = (tu4) this.b;
                tu4Var.e((hp6) this.c, false);
                tu4Var.G.p();
                break;
            case 19:
                final ow4 ow4Var = (ow4) this.b;
                final n8 n8Var = (n8) this.c;
                if (ow4Var.d) {
                    if (!n8Var.a.R) {
                        n8Var.b(true);
                        String str2 = ow4Var.h;
                        gfc gfcVar = new gfc() { // from class: nw4
                            @Override // gfc
                            public final void a(Object obj) {
                                byte b6 = b5;
                                n8 n8Var2 = n8Var;
                                ow4 ow4Var2 = ow4Var;
                                switch (b6) {
                                    case 0:
                                        n8Var2.b(false);
                                        pw4 pw4Var = (pw4) ow4Var2;
                                        gl.e3(new lm4(pw4Var, (byte) 11), 200L);
                                        pw4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        ym0.c((TLRPC.TL_error) obj, ow4Var2.n, ow4Var2.c, new mw4(ow4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        gfc gfcVar2 = new gfc() { // from class: nw4
                            @Override // gfc
                            public final void a(Object obj) {
                                byte b6 = b4;
                                n8 n8Var2 = n8Var;
                                ow4 ow4Var2 = ow4Var;
                                switch (b6) {
                                    case 0:
                                        n8Var2.b(false);
                                        pw4 pw4Var = (pw4) ow4Var2;
                                        gl.e3(new lm4(pw4Var, (byte) 11), 200L);
                                        pw4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        ym0.c((TLRPC.TL_error) obj, ow4Var2.n, ow4Var2.c, new mw4(ow4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pdc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new hn0(gfcVar2, gfcVar, b5), 2);
                        break;
                    }
                } else {
                    ((pw4) ow4Var).r.dismiss();
                    break;
                }
                break;
            case 20:
                final yx4 yx4Var = (yx4) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                gv5 I = gv5.I(yx4Var.c, yx4Var.J0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, sc6.M0(2131745321, null), new Runnable() { // from class: px4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b5;
                        TLRPC.User user2 = user;
                        yx4 yx4Var2 = yx4Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                cv1 cv1Var = new cv1(bundle);
                                e eVar3 = yx4Var2.r1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        bg0 bg0Var = new bg0();
                                        bg0Var.a = true;
                                        S.showAsSheet(cv1Var, bg0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(cv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = yx4Var2.r1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        bg0 bg0Var2 = new bg0();
                                        bg0Var2.a = true;
                                        S2.showAsSheet(profileActivity, bg0Var2);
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
                I.b(R.drawable.msg_openprofile, sc6.M0(2131747505, null), new Runnable() { // from class: px4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        TLRPC.User user2 = user;
                        yx4 yx4Var2 = yx4Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                cv1 cv1Var = new cv1(bundle);
                                e eVar3 = yx4Var2.r1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        bg0 bg0Var = new bg0();
                                        bg0Var.a = true;
                                        S.showAsSheet(cv1Var, bg0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(cv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = yx4Var2.r1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        bg0 bg0Var2 = new bg0();
                                        bg0Var2.a = true;
                                        S2.showAsSheet(profileActivity, bg0Var2);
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
                d51 d51Var = (d51) this.b;
                um7 um7Var = (um7) this.c;
                if (!d51Var.R) {
                    um7Var.dismiss();
                    break;
                }
                break;
            case 22:
                t55 t55Var = (t55) this.b;
                dm7 dm7Var = (dm7) this.c;
                if (!t55Var.m) {
                    dm7Var.dismiss();
                    break;
                }
                break;
            case 23:
                u75 u75Var = (u75) this.b;
                TextView textView2 = (TextView) this.c;
                ha5 ha5Var = u75Var.F;
                dd2 dd2Var = ha5Var.T2;
                if (dd2Var != null && dd2Var.w) {
                    ha5Var.C1(textView2);
                    break;
                }
                break;
            case 24:
                new u95((LaunchActivity) this.c, (sb) this.b).show();
                break;
            case 25:
                d85 d85Var = (d85) this.b;
                ha5 ha5Var2 = (ha5) this.c;
                dd2 dd2Var2 = d85Var.j0;
                if (dd2Var2 == null || !dd2Var2.b.rtmp_stream) {
                    pb5.g0 = false;
                    ha5Var2.dismiss();
                    break;
                } else {
                    st9.e(ha5Var2.b2);
                    break;
                }
                break;
            case 26:
                ve5 ve5Var = (ve5) this.b;
                ((qd2) this.c).run();
                ve5Var.dismiss();
                break;
            case 27:
                ys5 ys5Var = (ys5) this.b;
                m49 m49Var = (m49) this.c;
                if (!dk3.E4) {
                    dk3.E4 = true;
                    boolean o = pqb.I.o();
                    boolean z5 = !o;
                    oqb O0 = !o ? pqb.O0("Night") : pqb.O0("Blue");
                    pqb.o = 0;
                    pqb.u1();
                    pqb.A();
                    j49 j49Var = ys5Var.w;
                    j49Var.K(!o ? j49Var.e[0] - 1 : 0);
                    m49Var.d();
                    int[] iArr = {(m49Var.getMeasuredWidth() / 2) + r13, (m49Var.getMeasuredHeight() / 2) + r13};
                    m49Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    ep7.e().k(ep7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z5), m49Var);
                    m49Var.setContentDescription(sc6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 28:
                gv5 gv5Var = (gv5) this.b;
                ((eh3) this.c).run();
                if (gv5Var.O) {
                    gv5Var.v();
                    break;
                }
                break;
            default:
                gv5 gv5Var2 = (gv5) this.b;
                fr6 fr6Var = (fr6) this.c;
                gv5Var2.v();
                fr6Var.run();
                break;
        }
    }
}
