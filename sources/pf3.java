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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        yc9 U;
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
                oec oecVar = (oec) this.c;
                sf3Var.s2 = !sf3Var.s2;
                oecVar.O(true);
                break;
            case 1:
                ig3 ig3Var = (ig3) this.b;
                p71 p71Var = (p71) this.c;
                hg3 hg3Var = ig3Var.O1;
                i65[] i65VarArr = ig3Var.S1;
                for (i65 i65Var : i65VarArr) {
                    if (i65Var != null) {
                        boolean z = i65Var.b;
                    }
                }
                vh2 vh2Var = (vh2) view;
                int intValue = ((Integer) vh2Var.getTag()).intValue();
                i65 i65Var2 = i65VarArr[intValue];
                boolean z2 = i65Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    i65Var2.b = z3;
                    i65Var2.c = true;
                    z2 = z3;
                }
                vh2Var.c(z2, true);
                boolean z4 = i65VarArr[intValue].b;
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
                ((ix5) this.c).v();
                yk3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((yk3) this.b).Q3((hd[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                yk3 yk3Var2 = (yk3) this.b;
                yk3Var2.J4((ArrayList) this.c, nr7.m1, false, false, null);
                yk3Var2.finishPreviewFragment();
                break;
            case 6:
                ((yk3) this.b).m4((yj0) this.c);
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
                uz3 uz3Var = (uz3) this.b;
                gm gmVar = (gm) this.c;
                m8 m8Var = uz3Var.w1;
                if (m8Var != null) {
                    m8Var.d(true);
                    uz3Var.w1 = null;
                    SpannableString spannableString = new SpannableString(a87.U(vl.e(uz3Var.a, gmVar.getDocumentId())));
                    spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                    if (gl.g(spannableString)) {
                        new p31((FrameLayout) uz3Var.b, uz3Var.H0).i(ve6.M0(2131751141, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                p34 p34Var = (p34) this.b;
                u8b u8bVar = (u8b) this.c;
                x34 x34Var = p34Var.w;
                f14 f14Var = x34Var.E0;
                if (f14Var.indexOfChild(u8bVar) != -1 && (U = f14Var.U(u8bVar)) != null) {
                    if (U.b() == x34Var.g1) {
                        if (x34Var.i1 != null) {
                            y24 y24Var = x34Var.u1;
                            if (y24Var != null) {
                                y24Var.y(x34Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = fg7.s1(x34Var.d1).Z3.edit();
                            String str = "group_hide_stickers_" + x34Var.K1.id;
                            TLRPC.StickerSet stickerSet = x34Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            x34Var.Y(false);
                            p34 p34Var2 = x34Var.z0;
                            if (p34Var2 != null) {
                                p34Var2.f();
                                break;
                            }
                        }
                    } else if (p34Var.h.get(U.b()) == x34Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(p34Var.c);
                        alertDialog$Builder.a.S = ve6.M0(2131752020, null);
                        alertDialog$Builder.a.U = ve6.M0(2131752021, null);
                        alertDialog$Builder.j(ve6.M0(2131752056, null), new pv3(p34Var, b));
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.show();
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            aub.X(textView, ctb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((ab4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                jj4 jj4Var = (jj4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((kj4) this.c).getSuggestedFilter();
                lf7 lf7Var = new lf7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                lf7Var.b = tL_textWithEntities.text;
                lf7Var.c = tL_textWithEntities.entities;
                lf7Var.a = 2;
                while (jj4Var.e.getMessagesController().J0.get(lf7Var.a) != null) {
                    lf7Var.a++;
                }
                lf7Var.f = jj4Var.e.getMessagesController().T0().size();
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
                        mh4.y0(lf7Var, lf7Var.g, lf7Var.b, lf7Var.c, lf7Var.n, lf7Var.m, lf7Var.h, lf7Var.i, lf7Var.j, true, true, true, true, true, jj4Var.e, new oh4(jj4Var, suggestedFilter, b2));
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
                            i19 = tte.c(i19, 1, j, arrayList2);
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
                    nj5 nj5Var = nj5.w;
                    if (nj5Var.c()) {
                        nj5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            lj5 lj5Var = new lj5(fragmentContextView.getContext(), 1);
                            lj5Var.q(true);
                            lj5Var.d = 2300L;
                            lj5Var.U = true;
                            lj5Var.e = true;
                            lj5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            lj5Var.v0 = -gl.M(6.0f);
                            fragmentContextView.B0 = lj5Var;
                            lj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            if (eVar2 instanceof ov1) {
                                lj5Var.l(((ov1) eVar2).L);
                            }
                            lj5Var.u(ve6.M0(2131744918, null));
                            lj5Var.r0 = new tg(lj5Var, b2);
                            fragmentContextView.C0.addView(lj5Var, uxe.e(-1, nr7.f2, 55));
                            lj5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 14:
                qs4 qs4Var = (qs4) this.b;
                q7 q7Var = (q7) this.c;
                int indexOf = qs4Var.H.indexOf(q7Var.getFilter());
                if (qs4Var.K != indexOf) {
                    qs4Var.K = indexOf;
                    qs4Var.f();
                    break;
                } else if (q7Var.getFilter().h) {
                    if (q7Var.a.f) {
                        qj4 filter = q7Var.getFilter();
                        qs4Var.g(filter);
                        ps4 ps4Var = qs4Var.J;
                        if (ps4Var != null) {
                            ((ck3) ps4Var).a(filter);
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
                ((wf2) this.c).a(Long.valueOf(((kv4) this.b).d));
                break;
            case 18:
                zv4 zv4Var = (zv4) this.b;
                zv4Var.f((ir6) this.c, false);
                zv4Var.G.p();
                break;
            case 19:
                final gy4 gy4Var = (gy4) this.b;
                final n8 n8Var = (n8) this.c;
                if (gy4Var.d) {
                    if (!n8Var.a.R) {
                        n8Var.b(true);
                        String str2 = gy4Var.h;
                        shc shcVar = new shc() { // from class: fy4
                            @Override // shc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                n8 n8Var2 = n8Var;
                                gy4 gy4Var2 = gy4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        hy4 hy4Var = (hy4) gy4Var2;
                                        gl.e3(new ql4(hy4Var, (byte) 14), 200L);
                                        hy4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        jn0.c((TLRPC.TL_error) obj, gy4Var2.n, gy4Var2.c, new ey4(gy4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        shc shcVar2 = new shc() { // from class: fy4
                            @Override // shc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                n8 n8Var2 = n8Var;
                                gy4 gy4Var2 = gy4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        hy4 hy4Var = (hy4) gy4Var2;
                                        gl.e3(new ql4(hy4Var, (byte) 14), 200L);
                                        hy4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        jn0.c((TLRPC.TL_error) obj, gy4Var2.n, gy4Var2.c, new ey4(gy4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(bgc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new sn0(shcVar2, shcVar, b4), 2);
                        break;
                    }
                } else {
                    ((hy4) gy4Var).r.dismiss();
                    break;
                }
                break;
            case 20:
                final qz4 qz4Var = (qz4) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                ix5 I = ix5.I(qz4Var.c, qz4Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ve6.M0(2131745321, null), new Runnable() { // from class: hz4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        qz4 qz4Var2 = qz4Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                ov1 ov1Var = new ov1(bundle);
                                e eVar3 = qz4Var2.n1;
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
                                e eVar4 = qz4Var2.n1;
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
                I.b(R.drawable.msg_openprofile, ve6.M0(2131747505, null), new Runnable() { // from class: hz4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        qz4 qz4Var2 = qz4Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                ov1 ov1Var = new ov1(bundle);
                                e eVar3 = qz4Var2.n1;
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
                                e eVar4 = qz4Var2.n1;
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
                u75 u75Var = (u75) this.b;
                fo7 fo7Var = (fo7) this.c;
                if (!u75Var.m) {
                    fo7Var.dismiss();
                    break;
                }
                break;
            case 23:
                w95 w95Var = (w95) this.b;
                TextView textView2 = (TextView) this.c;
                jc5 jc5Var = w95Var.F;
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
                fa5 fa5Var = (fa5) this.b;
                jc5 jc5Var2 = (jc5) this.c;
                yd2 yd2Var2 = fa5Var.j0;
                if (yd2Var2 == null || !yd2Var2.b.rtmp_stream) {
                    sd5.g0 = false;
                    jc5Var2.dismiss();
                    break;
                } else {
                    cw9.f(jc5Var2.X1);
                    break;
                }
                break;
            case 26:
                xg5 xg5Var = (xg5) this.b;
                ((le2) this.c).run();
                xg5Var.dismiss();
                break;
            case 27:
                zu5 zu5Var = (zu5) this.b;
                u69 u69Var = (u69) this.c;
                if (!yk3.E4) {
                    yk3.E4 = true;
                    boolean o = ctb.I.o();
                    boolean z5 = !o;
                    btb O0 = !o ? ctb.O0("Night") : ctb.O0("Blue");
                    ctb.o = 0;
                    ctb.u1();
                    ctb.A();
                    r69 r69Var = zu5Var.w;
                    r69Var.K(!o ? r69Var.e[0] - 1 : 0);
                    u69Var.d();
                    int[] iArr = {(u69Var.getMeasuredWidth() / 2) + r13, (u69Var.getMeasuredHeight() / 2) + r13};
                    u69Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    nr7.e().k(nr7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z5), u69Var);
                    u69Var.setContentDescription(ve6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 28:
                ix5 ix5Var = (ix5) this.b;
                ((ai3) this.c).run();
                if (ix5Var.O) {
                    ix5Var.v();
                    break;
                }
                break;
            default:
                ix5 ix5Var2 = (ix5) this.b;
                gt6 gt6Var = (gt6) this.c;
                ix5Var2.v();
                gt6Var.run();
                break;
        }
    }
}
