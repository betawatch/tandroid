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
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eh3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x05f8  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        eh9 V;
        xmc xmcVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 4;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                hh3 hh3Var = (hh3) this.b;
                rjc rjcVar = (rjc) this.c;
                hh3Var.s2 = !hh3Var.s2;
                rjcVar.O(true);
                break;
            case 1:
                yh3 yh3Var = (yh3) this.b;
                p81 p81Var = (p81) this.c;
                xh3 xh3Var = yh3Var.O1;
                o95[] o95VarArr = yh3Var.S1;
                for (o95 o95Var : o95VarArr) {
                    if (o95Var != null) {
                        boolean z = o95Var.b;
                    }
                }
                dj2 dj2Var = (dj2) view;
                int intValue = ((Integer) dj2Var.getTag()).intValue();
                o95 o95Var2 = o95VarArr[intValue];
                boolean z2 = o95Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    o95Var2.b = z3;
                    o95Var2.c = true;
                    z2 = z3;
                }
                dj2Var.c(z2, true);
                boolean z4 = o95VarArr[intValue].b;
                ArrayList arrayList4 = p81Var.d;
                HashSet hashSet = p81Var.j;
                if (intValue == 0) {
                    p81Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = p81Var.e;
                        p81Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = p81Var.f;
                        p81Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = p81Var.g;
                        p81Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = p81Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((o81) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((o81) arrayList3.get(i));
                                        p81Var.g((o81) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    p81Var.g((o81) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    yh3Var.V1.d();
                    yh3Var.R1.a(xh3Var.d(), true);
                    xh3Var.c(true);
                    break;
                } else {
                    p81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                yh3Var.V1.d();
                yh3Var.R1.a(xh3Var.d(), true);
                xh3Var.c(true);
            case 2:
                om3 om3Var = (om3) this.b;
                ((s06) this.c).v();
                om3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((om3) this.b).S3((de[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                om3 om3Var2 = (om3) this.b;
                om3Var2.L4((ArrayList) this.c, rv7.m1, false, false, null);
                om3Var2.finishPreviewFragment();
                break;
            case 6:
                ((om3) this.b).o4((xk0) this.c);
                break;
            case 7:
                mn3 mn3Var = (mn3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (mn3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                c81 c81Var = (c81) this.b;
                e eVar = (e) this.c;
                c81Var.dismiss();
                eVar.presentFragment(new l81());
                break;
            case 9:
                l14 l14Var = (l14) this.b;
                bn bnVar = (bn) this.c;
                o8 o8Var = l14Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    l14Var.w1 = null;
                    SpannableString spannableString = new SpannableString(ab7.U(qm.e(l14Var.a, bnVar.getDocumentId())));
                    spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                    if (bm.g(spannableString)) {
                        new m41((FrameLayout) l14Var.b, l14Var.H0).i(hi6.M0(2131751143, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                g54 g54Var = (g54) this.b;
                rdb rdbVar = (rdb) this.c;
                o54 o54Var = g54Var.w;
                w24 w24Var = o54Var.E0;
                if (w24Var.indexOfChild(rdbVar) != -1 && (V = w24Var.V(rdbVar)) != null) {
                    if (V.b() == o54Var.g1) {
                        if (o54Var.i1 != null) {
                            p44 p44Var = o54Var.u1;
                            if (p44Var != null) {
                                p44Var.y(o54Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = lj7.s1(o54Var.d1).b4.edit();
                            String str = "group_hide_stickers_" + o54Var.K1.id;
                            TLRPC.StickerSet stickerSet = o54Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            o54Var.Y(false);
                            g54 g54Var2 = o54Var.z0;
                            if (g54Var2 != null) {
                                g54Var2.f();
                                break;
                            }
                        }
                    } else if (g54Var.h.get(V.b()) == o54Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(g54Var.c);
                        alertDialog$Builder.a.S = hi6.M0(2131752022, null);
                        alertDialog$Builder.a.U = hi6.M0(2131752023, null);
                        alertDialog$Builder.j(hi6.M0(2131752058, null), new gx3(g54Var, (byte) 5));
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                        de deVar = alertDialog$Builder.a;
                        deVar.show();
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            ezb.X(textView, cyb.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((qc4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                ud4 ud4Var = (ud4) this.b;
                qd4 qd4Var = (qd4) this.c;
                ud4.P = view;
                sd4 sd4Var = ud4Var.L;
                if (sd4Var != null && (xmcVar = sd4Var.k) != null) {
                    xmcVar.a(qd4Var.a);
                    break;
                }
                break;
            case 13:
                hl4 hl4Var = (hl4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((il4) this.c).getSuggestedFilter();
                qi7 qi7Var = new qi7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                qi7Var.b = tL_textWithEntities.text;
                qi7Var.c = tL_textWithEntities.entities;
                qi7Var.a = 2;
                while (hl4Var.e.getMessagesController().L0.get(qi7Var.a) != null) {
                    qi7Var.a++;
                }
                qi7Var.f = hl4Var.e.getMessagesController().T0().size();
                qi7Var.d = -1;
                qi7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = qi7Var.g;
                            int i4 = lj7.w5;
                            qi7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = qi7Var.g;
                            int i6 = lj7.w5;
                            qi7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = qi7Var.g;
                            int i8 = lj7.w5;
                            qi7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = qi7Var.g;
                            int i10 = lj7.w5;
                            qi7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = qi7Var.g;
                            int i12 = lj7.w5;
                            qi7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = qi7Var.g;
                            int i14 = lj7.w5;
                            qi7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = qi7Var.g;
                            int i16 = lj7.w5;
                            qi7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = qi7Var.g;
                            int i18 = lj7.w5;
                            qi7Var.g = i17 | 32;
                        }
                        mj4.A0(qi7Var, qi7Var.g, qi7Var.b, qi7Var.c, qi7Var.n, qi7Var.m, qi7Var.h, qi7Var.i, qi7Var.j, true, true, true, true, true, hl4Var.e, new ri4(hl4Var, suggestedFilter, b));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = qi7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = qi7Var.i;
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
                            i19 = caf.c(i19, 1, j, arrayList2);
                        }
                        i2++;
                    }
                }
            case 14:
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
                MediaController.y().k0(fragmentContextView.W, f);
                fragmentContextView.l(z5, f, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (fragmentContextView.B0 == null && currentTimeMillis - fragmentContextView.D0 > 300) {
                    wm5 wm5Var = wm5.w;
                    if (wm5Var.c()) {
                        wm5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            um5 um5Var = new um5(fragmentContextView.getContext(), 1);
                            um5Var.q(true);
                            um5Var.d = 2300L;
                            um5Var.U = true;
                            um5Var.e = true;
                            um5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            um5Var.v0 = -bm.M(6.0f);
                            fragmentContextView.B0 = um5Var;
                            um5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            if (eVar2 instanceof gw1) {
                                um5Var.l(((gw1) eVar2).L);
                            }
                            um5Var.u(hi6.M0(2131744829, null));
                            um5Var.r0 = new oh(um5Var, b2);
                            fragmentContextView.C0.addView(um5Var, h3f.e(-1, rv7.f2, 55));
                            um5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 15:
                ou4 ou4Var = (ou4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = ou4Var.H.indexOf(s7Var.getFilter());
                if (ou4Var.K != indexOf) {
                    ou4Var.K = indexOf;
                    ou4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        pl4 filter = s7Var.getFilter();
                        ou4Var.g(filter);
                        nu4 nu4Var = ou4Var.J;
                        if (nu4Var != null) {
                            ((sl3) nu4Var).a(filter);
                            break;
                        }
                    } else {
                        s7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                v11.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 17:
                fh fhVar = (fh) this.b;
                vy0 vy0Var = (vy0) this.c;
                fhVar.run();
                vy0Var.dismiss();
                break;
            case 18:
                ((ah2) this.c).a(Long.valueOf(((jx4) this.b).d));
                break;
            case 19:
                ay4 ay4Var = (ay4) this.b;
                ay4Var.f((iu6) this.c, false);
                ay4Var.G.p();
                break;
            case 20:
                final j05 j05Var = (j05) this.b;
                final p8 p8Var = (p8) this.c;
                if (j05Var.d) {
                    if (!p8Var.a.R) {
                        p8Var.b(true);
                        String str2 = j05Var.h;
                        xmc xmcVar2 = new xmc() { // from class: i05
                            @Override // xmc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                p8 p8Var2 = p8Var;
                                j05 j05Var2 = j05Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        k05 k05Var = (k05) j05Var2;
                                        bm.g3(new kl4(k05Var, (byte) 16), 200L);
                                        k05Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        ho0.c((TLRPC.TL_error) obj, j05Var2.n, j05Var2.c, new h05(j05Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        xmc xmcVar3 = new xmc() { // from class: i05
                            @Override // xmc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                p8 p8Var2 = p8Var;
                                j05 j05Var2 = j05Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        k05 k05Var = (k05) j05Var2;
                                        bm.g3(new kl4(k05Var, (byte) 16), 200L);
                                        k05Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        ho0.c((TLRPC.TL_error) obj, j05Var2.n, j05Var2.c, new h05(j05Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dlc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new qo0(xmcVar3, xmcVar2, b4), 2);
                        break;
                    }
                } else {
                    ((k05) j05Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                s15 s15Var = (s15) this.b;
                String str3 = (String) this.c;
                i15 i15Var = (i15) s15Var.a.b;
                i15Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = i15Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                i15Var.y = str3;
                i15Var.f();
                i15Var.z = null;
                i15Var.i(str3);
                bm.w1(i15Var.m);
                i15Var.g();
                break;
            case 22:
                s15 s15Var2 = (s15) this.b;
                p15 p15Var = (p15) this.c;
                pd3 pd3Var = s15Var2.a;
                long j3 = p15Var.a;
                i15 i15Var2 = (i15) pd3Var.b;
                i15Var2.x.q(j3);
                i15Var2.j();
                bm.w1(i15Var2.m);
                i15Var2.g();
                il9 il9Var = i15Var2.f;
                il9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                hm9 hm9Var = il9Var.a;
                hm9Var.M = null;
                hm9Var.O = null;
                xl9 xl9Var = hm9Var.d;
                xl9Var.v(null);
                xl9Var.t(arrayList5);
                hm9Var.B0();
                break;
            case 23:
                final t25 t25Var = (t25) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                s06 I = s06.I(t25Var.c, t25Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, hi6.M0(2131745235, null), new Runnable() { // from class: k25
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        t25 t25Var2 = t25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                gw1 gw1Var = new gw1(bundle);
                                e eVar3 = t25Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        S.showAsSheet(gw1Var, kh0Var);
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
                                e eVar4 = t25Var2.n1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        kh0 kh0Var2 = new kh0();
                                        kh0Var2.a = true;
                                        S2.showAsSheet(profileActivity, kh0Var2);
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
                I.b(R.drawable.msg_openprofile, hi6.M0(2131747428, null), new Runnable() { // from class: k25
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        t25 t25Var2 = t25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                gw1 gw1Var = new gw1(bundle);
                                e eVar3 = t25Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        S.showAsSheet(gw1Var, kh0Var);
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
                                e eVar4 = t25Var2.n1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        kh0 kh0Var2 = new kh0();
                                        kh0Var2.a = true;
                                        S2.showAsSheet(profileActivity, kh0Var2);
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
                I.Z(t25Var.j1.b1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                o61 o61Var = (o61) this.b;
                xr7 xr7Var = (xr7) this.c;
                if (!o61Var.R) {
                    xr7Var.dismiss();
                    break;
                }
                break;
            case 25:
                ab5 ab5Var = (ab5) this.b;
                gr7 gr7Var = (gr7) this.c;
                if (!ab5Var.m) {
                    gr7Var.dismiss();
                    break;
                }
                break;
            case 26:
                hd5 hd5Var = (hd5) this.b;
                TextView textView2 = (TextView) this.c;
                uf5 uf5Var = hd5Var.F;
                ze2 ze2Var = uf5Var.P2;
                if (ze2Var != null && ze2Var.w) {
                    uf5Var.w1(textView2);
                    break;
                }
                break;
            case 27:
                new hf5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                qd5 qd5Var = (qd5) this.b;
                uf5 uf5Var2 = (uf5) this.c;
                ze2 ze2Var2 = qd5Var.j0;
                if (ze2Var2 == null || !ze2Var2.b.rtmp_stream) {
                    ch5.g0 = false;
                    uf5Var2.dismiss();
                    break;
                } else {
                    g0a.d(uf5Var2.X1);
                    break;
                }
            default:
                gk5 gk5Var = (gk5) this.b;
                ((pf2) this.c).run();
                gk5Var.dismiss();
                break;
        }
    }
}
