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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pf3(Object obj, Object obj2, byte b) {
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
        zc9 U;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 5;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                sf3 sf3Var = (sf3) this.b;
                qec qecVar = (qec) this.c;
                sf3Var.s2 = !sf3Var.s2;
                qecVar.O(true);
                break;
            case 1:
                ig3 ig3Var = (ig3) this.b;
                p71 p71Var = (p71) this.c;
                hg3 hg3Var = ig3Var.O1;
                h65[] h65VarArr = ig3Var.S1;
                for (h65 h65Var : h65VarArr) {
                    if (h65Var != null) {
                        boolean z = h65Var.b;
                    }
                }
                vh2 vh2Var = (vh2) view;
                int intValue = ((Integer) vh2Var.getTag()).intValue();
                h65 h65Var2 = h65VarArr[intValue];
                boolean z2 = h65Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    h65Var2.b = z3;
                    h65Var2.c = true;
                    z2 = z3;
                }
                vh2Var.c(z2, true);
                boolean z4 = h65VarArr[intValue].b;
                ArrayList arrayList4 = p71Var.d;
                HashSet hashSet = p71Var.j;
                if (intValue == 0) {
                    p71Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = p71Var.e;
                        p71Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = p71Var.f;
                        p71Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = p71Var.g;
                        p71Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = p71Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((o71) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((o71) arrayList3.get(i));
                                        p71Var.g((o71) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    p71Var.g((o71) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    ig3Var.V1.d();
                    ig3Var.R1.a(hg3Var.d(), true);
                    hg3Var.c(true);
                    break;
                } else {
                    p71Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                ig3Var.V1.d();
                ig3Var.R1.a(hg3Var.d(), true);
                hg3Var.c(true);
            case 2:
                yk3 yk3Var = (yk3) this.b;
                ((hx5) this.c).v();
                yk3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((yk3) this.b).R3((hd[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                yk3 yk3Var2 = (yk3) this.b;
                yk3Var2.K4((ArrayList) this.c, or7.m1, false, false, null);
                yk3Var2.finishPreviewFragment();
                break;
            case 6:
                ((yk3) this.b).n4((yj0) this.c);
                break;
            case 7:
                xl3 xl3Var = (xl3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (xl3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                c71 c71Var = (c71) this.b;
                e eVar = (e) this.c;
                c71Var.dismiss();
                eVar.presentFragment(new l71());
                break;
            case 9:
                tz3 tz3Var = (tz3) this.b;
                gm gmVar = (gm) this.c;
                m8 m8Var = tz3Var.w1;
                if (m8Var != null) {
                    m8Var.d(true);
                    tz3Var.w1 = null;
                    SpannableString spannableString = new SpannableString(z77.U(vl.e(tz3Var.a, gmVar.getDocumentId())));
                    spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                    if (gl.g(spannableString)) {
                        new p31((FrameLayout) tz3Var.b, tz3Var.H0).i(ue6.M0(2131751141, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                o34 o34Var = (o34) this.b;
                v8b v8bVar = (v8b) this.c;
                w34 w34Var = o34Var.w;
                e14 e14Var = w34Var.E0;
                if (e14Var.indexOfChild(v8bVar) != -1 && (U = e14Var.U(v8bVar)) != null) {
                    if (U.b() == w34Var.g1) {
                        if (w34Var.i1 != null) {
                            x24 x24Var = w34Var.u1;
                            if (x24Var != null) {
                                x24Var.y(w34Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = fg7.s1(w34Var.d1).Z3.edit();
                            String str = "group_hide_stickers_" + w34Var.K1.id;
                            TLRPC.StickerSet stickerSet = w34Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            w34Var.Y(false);
                            o34 o34Var2 = w34Var.z0;
                            if (o34Var2 != null) {
                                o34Var2.f();
                                break;
                            }
                        }
                    } else if (o34Var.h.get(U.b()) == w34Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(o34Var.c);
                        alertDialog$Builder.a.S = ue6.M0(2131752020, null);
                        alertDialog$Builder.a.U = ue6.M0(2131752021, null);
                        alertDialog$Builder.j(ue6.M0(2131752056, null), new ov3(o34Var, b));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.show();
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            cub.X(textView, etb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((za4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                ij4 ij4Var = (ij4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((jj4) this.c).getSuggestedFilter();
                lf7 lf7Var = new lf7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                lf7Var.b = tL_textWithEntities.text;
                lf7Var.c = tL_textWithEntities.entities;
                lf7Var.a = 2;
                while (ij4Var.e.getMessagesController().J0.get(lf7Var.a) != null) {
                    lf7Var.a++;
                }
                lf7Var.f = ij4Var.e.getMessagesController().T0().size();
                lf7Var.d = -1;
                lf7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = lf7Var.g;
                            int i4 = fg7.s5;
                            lf7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = lf7Var.g;
                            int i6 = fg7.s5;
                            lf7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = lf7Var.g;
                            int i8 = fg7.s5;
                            lf7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = lf7Var.g;
                            int i10 = fg7.s5;
                            lf7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = lf7Var.g;
                            int i12 = fg7.s5;
                            lf7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = lf7Var.g;
                            int i14 = fg7.s5;
                            lf7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = lf7Var.g;
                            int i16 = fg7.s5;
                            lf7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = lf7Var.g;
                            int i18 = fg7.s5;
                            lf7Var.g = i17 | 32;
                        }
                        lh4.z0(lf7Var, lf7Var.g, lf7Var.b, lf7Var.c, lf7Var.n, lf7Var.m, lf7Var.h, lf7Var.i, lf7Var.j, true, true, true, true, true, ij4Var.e, new nh4(ij4Var, suggestedFilter, b2));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = lf7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = lf7Var.i;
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
                            i19 = ute.c(i19, 1, j, arrayList2);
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
                    mj5 mj5Var = mj5.w;
                    if (mj5Var.c()) {
                        mj5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            kj5 kj5Var = new kj5(fragmentContextView.getContext(), 1);
                            kj5Var.q(true);
                            kj5Var.d = 2300L;
                            kj5Var.U = true;
                            kj5Var.e = true;
                            kj5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            kj5Var.v0 = -gl.M(6.0f);
                            fragmentContextView.B0 = kj5Var;
                            kj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            if (eVar2 instanceof ov1) {
                                kj5Var.l(((ov1) eVar2).L);
                            }
                            kj5Var.u(ue6.M0(2131744916, null));
                            kj5Var.r0 = new tg(kj5Var, b2);
                            fragmentContextView.C0.addView(kj5Var, vxe.e(-1, or7.f2, 55));
                            kj5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 14:
                ps4 ps4Var = (ps4) this.b;
                q7 q7Var = (q7) this.c;
                int indexOf = ps4Var.H.indexOf(q7Var.getFilter());
                if (ps4Var.K != indexOf) {
                    ps4Var.K = indexOf;
                    ps4Var.f();
                    break;
                } else if (q7Var.getFilter().h) {
                    if (q7Var.a.f) {
                        qj4 filter = q7Var.getFilter();
                        ps4Var.g(filter);
                        os4 os4Var = ps4Var.J;
                        if (os4Var != null) {
                            ((ck3) os4Var).a(filter);
                            break;
                        }
                    } else {
                        q7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 15:
                y01.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 16:
                kg kgVar = (kg) this.b;
                yx0 yx0Var = (yx0) this.c;
                kgVar.run();
                yx0Var.dismiss();
                break;
            case 17:
                ((wf2) this.c).a(Long.valueOf(((jv4) this.b).d));
                break;
            case 18:
                yv4 yv4Var = (yv4) this.b;
                yv4Var.f((hr6) this.c, false);
                yv4Var.G.p();
                break;
            case 19:
                final fy4 fy4Var = (fy4) this.b;
                final n8 n8Var = (n8) this.c;
                if (fy4Var.d) {
                    if (!n8Var.a.R) {
                        n8Var.b(true);
                        String str2 = fy4Var.h;
                        vhc vhcVar = new vhc() { // from class: ey4
                            @Override // vhc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                n8 n8Var2 = n8Var;
                                fy4 fy4Var2 = fy4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        gy4 gy4Var = (gy4) fy4Var2;
                                        gl.e3(new lj4(gy4Var, (byte) 16), 200L);
                                        gy4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        jn0.c((TLRPC.TL_error) obj, fy4Var2.n, fy4Var2.c, new dy4(fy4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        vhc vhcVar2 = new vhc() { // from class: ey4
                            @Override // vhc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                n8 n8Var2 = n8Var;
                                fy4 fy4Var2 = fy4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        gy4 gy4Var = (gy4) fy4Var2;
                                        gl.e3(new lj4(gy4Var, (byte) 16), 200L);
                                        gy4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        jn0.c((TLRPC.TL_error) obj, fy4Var2.n, fy4Var2.c, new dy4(fy4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dgc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new sn0(vhcVar2, vhcVar, b4), 2);
                        break;
                    }
                } else {
                    ((gy4) fy4Var).r.dismiss();
                    break;
                }
                break;
            case 20:
                final pz4 pz4Var = (pz4) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                hx5 I = hx5.I(pz4Var.c, pz4Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ue6.M0(2131745319, null), new Runnable() { // from class: gz4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        pz4 pz4Var2 = pz4Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                ov1 ov1Var = new ov1(bundle);
                                e eVar3 = pz4Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        lg0 lg0Var = new lg0();
                                        lg0Var.a = true;
                                        S.showAsSheet(ov1Var, lg0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(ov1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = pz4Var2.n1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        lg0 lg0Var2 = new lg0();
                                        lg0Var2.a = true;
                                        S2.showAsSheet(profileActivity, lg0Var2);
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
                I.b(R.drawable.msg_openprofile, ue6.M0(2131747503, null), new Runnable() { // from class: gz4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        pz4 pz4Var2 = pz4Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                ov1 ov1Var = new ov1(bundle);
                                e eVar3 = pz4Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        lg0 lg0Var = new lg0();
                                        lg0Var.a = true;
                                        S.showAsSheet(ov1Var, lg0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(ov1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = pz4Var2.n1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        lg0 lg0Var2 = new lg0();
                                        lg0Var2.a = true;
                                        S2.showAsSheet(profileActivity, lg0Var2);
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
                o51 o51Var = (o51) this.b;
                wo7 wo7Var = (wo7) this.c;
                if (!o51Var.R) {
                    wo7Var.dismiss();
                    break;
                }
                break;
            case 22:
                t75 t75Var = (t75) this.b;
                fo7 fo7Var = (fo7) this.c;
                if (!t75Var.m) {
                    fo7Var.dismiss();
                    break;
                }
                break;
            case 23:
                v95 v95Var = (v95) this.b;
                TextView textView2 = (TextView) this.c;
                jc5 jc5Var = v95Var.F;
                yd2 yd2Var = jc5Var.P2;
                if (yd2Var != null && yd2Var.w) {
                    jc5Var.w1(textView2);
                    break;
                }
                break;
            case 24:
                new wb5((LaunchActivity) this.c, (sb) this.b).show();
                break;
            case 25:
                ea5 ea5Var = (ea5) this.b;
                jc5 jc5Var2 = (jc5) this.c;
                yd2 yd2Var2 = ea5Var.j0;
                if (yd2Var2 == null || !yd2Var2.b.rtmp_stream) {
                    rd5.g0 = false;
                    jc5Var2.dismiss();
                    break;
                } else {
                    dw9.f(jc5Var2.X1);
                    break;
                }
                break;
            case 26:
                wg5 wg5Var = (wg5) this.b;
                ((le2) this.c).run();
                wg5Var.dismiss();
                break;
            case 27:
                yu5 yu5Var = (yu5) this.b;
                w69 w69Var = (w69) this.c;
                if (!yk3.E4) {
                    yk3.E4 = true;
                    boolean o = etb.I.o();
                    boolean z5 = !o;
                    dtb O0 = !o ? etb.O0("Night") : etb.O0("Blue");
                    etb.o = 0;
                    etb.u1();
                    etb.A();
                    t69 t69Var = yu5Var.w;
                    t69Var.K(!o ? t69Var.e[0] - 1 : 0);
                    w69Var.d();
                    int[] iArr = {(w69Var.getMeasuredWidth() / 2) + r13, (w69Var.getMeasuredHeight() / 2) + r13};
                    w69Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    or7.e().k(or7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z5), w69Var);
                    w69Var.setContentDescription(ue6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 28:
                hx5 hx5Var = (hx5) this.b;
                ((ai3) this.c).run();
                if (hx5Var.O) {
                    hx5Var.v();
                    break;
                }
                break;
            default:
                hx5 hx5Var2 = (hx5) this.b;
                ft6 ft6Var = (ft6) this.c;
                hx5Var2.v();
                ft6Var.run();
                break;
        }
    }
}
