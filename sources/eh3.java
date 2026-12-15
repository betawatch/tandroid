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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        fh9 V;
        zmc zmcVar;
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
                tjc tjcVar = (tjc) this.c;
                hh3Var.s2 = !hh3Var.s2;
                tjcVar.O(true);
                break;
            case 1:
                yh3 yh3Var = (yh3) this.b;
                p81 p81Var = (p81) this.c;
                xh3 xh3Var = yh3Var.O1;
                p95[] p95VarArr = yh3Var.S1;
                for (p95 p95Var : p95VarArr) {
                    if (p95Var != null) {
                        boolean z = p95Var.b;
                    }
                }
                dj2 dj2Var = (dj2) view;
                int intValue = ((Integer) dj2Var.getTag()).intValue();
                p95 p95Var2 = p95VarArr[intValue];
                boolean z2 = p95Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    p95Var2.b = z3;
                    p95Var2.c = true;
                    z2 = z3;
                }
                dj2Var.c(z2, true);
                boolean z4 = p95VarArr[intValue].b;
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
                ((t06) this.c).v();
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
                om3Var2.L4((ArrayList) this.c, sv7.m1, false, false, null);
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
                m14 m14Var = (m14) this.b;
                bn bnVar = (bn) this.c;
                o8 o8Var = m14Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    m14Var.w1 = null;
                    SpannableString spannableString = new SpannableString(bb7.U(qm.e(m14Var.a, bnVar.getDocumentId())));
                    spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                    if (bm.g(spannableString)) {
                        new m41((FrameLayout) m14Var.b, m14Var.H0).i(ii6.M0(2131751143, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                h54 h54Var = (h54) this.b;
                sdb sdbVar = (sdb) this.c;
                p54 p54Var = h54Var.w;
                x24 x24Var = p54Var.E0;
                if (x24Var.indexOfChild(sdbVar) != -1 && (V = x24Var.V(sdbVar)) != null) {
                    if (V.b() == p54Var.g1) {
                        if (p54Var.i1 != null) {
                            q44 q44Var = p54Var.u1;
                            if (q44Var != null) {
                                q44Var.y(p54Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = mj7.s1(p54Var.d1).b4.edit();
                            String str = "group_hide_stickers_" + p54Var.K1.id;
                            TLRPC.StickerSet stickerSet = p54Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            p54Var.Y(false);
                            h54 h54Var2 = p54Var.z0;
                            if (h54Var2 != null) {
                                h54Var2.f();
                                break;
                            }
                        }
                    } else if (h54Var.h.get(V.b()) == p54Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(h54Var.c);
                        alertDialog$Builder.a.S = ii6.M0(2131752022, null);
                        alertDialog$Builder.a.U = ii6.M0(2131752023, null);
                        alertDialog$Builder.j(ii6.M0(2131752058, null), new hx3(h54Var, (byte) 5));
                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                        de deVar = alertDialog$Builder.a;
                        deVar.show();
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            gzb.X(textView, eyb.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((rc4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                vd4 vd4Var = (vd4) this.b;
                rd4 rd4Var = (rd4) this.c;
                vd4.P = view;
                td4 td4Var = vd4Var.L;
                if (td4Var != null && (zmcVar = td4Var.k) != null) {
                    zmcVar.a(rd4Var.a);
                    break;
                }
                break;
            case 13:
                il4 il4Var = (il4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((jl4) this.c).getSuggestedFilter();
                ri7 ri7Var = new ri7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                ri7Var.b = tL_textWithEntities.text;
                ri7Var.c = tL_textWithEntities.entities;
                ri7Var.a = 2;
                while (il4Var.e.getMessagesController().L0.get(ri7Var.a) != null) {
                    ri7Var.a++;
                }
                ri7Var.f = il4Var.e.getMessagesController().T0().size();
                ri7Var.d = -1;
                ri7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = ri7Var.g;
                            int i4 = mj7.w5;
                            ri7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = ri7Var.g;
                            int i6 = mj7.w5;
                            ri7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = ri7Var.g;
                            int i8 = mj7.w5;
                            ri7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = ri7Var.g;
                            int i10 = mj7.w5;
                            ri7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = ri7Var.g;
                            int i12 = mj7.w5;
                            ri7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = ri7Var.g;
                            int i14 = mj7.w5;
                            ri7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = ri7Var.g;
                            int i16 = mj7.w5;
                            ri7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = ri7Var.g;
                            int i18 = mj7.w5;
                            ri7Var.g = i17 | 32;
                        }
                        nj4.A0(ri7Var, ri7Var.g, ri7Var.b, ri7Var.c, ri7Var.n, ri7Var.m, ri7Var.h, ri7Var.i, ri7Var.j, true, true, true, true, true, il4Var.e, new si4(il4Var, suggestedFilter, b));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = ri7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = ri7Var.i;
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
                            i19 = eaf.c(i19, 1, j, arrayList2);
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
                    xm5 xm5Var = xm5.w;
                    if (xm5Var.c()) {
                        xm5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            vm5 vm5Var = new vm5(fragmentContextView.getContext(), 1);
                            vm5Var.q(true);
                            vm5Var.d = 2300L;
                            vm5Var.U = true;
                            vm5Var.e = true;
                            vm5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            vm5Var.v0 = -bm.M(6.0f);
                            fragmentContextView.B0 = vm5Var;
                            vm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            if (eVar2 instanceof gw1) {
                                vm5Var.l(((gw1) eVar2).L);
                            }
                            vm5Var.u(ii6.M0(2131744829, null));
                            vm5Var.r0 = new oh(vm5Var, b2);
                            fragmentContextView.C0.addView(vm5Var, j3f.e(-1, sv7.f2, 55));
                            vm5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 15:
                pu4 pu4Var = (pu4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = pu4Var.H.indexOf(s7Var.getFilter());
                if (pu4Var.K != indexOf) {
                    pu4Var.K = indexOf;
                    pu4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        ql4 filter = s7Var.getFilter();
                        pu4Var.g(filter);
                        ou4 ou4Var = pu4Var.J;
                        if (ou4Var != null) {
                            ((sl3) ou4Var).a(filter);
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
                ((ah2) this.c).a(Long.valueOf(((kx4) this.b).d));
                break;
            case 19:
                by4 by4Var = (by4) this.b;
                by4Var.f((ju6) this.c, false);
                by4Var.G.p();
                break;
            case 20:
                final k05 k05Var = (k05) this.b;
                final p8 p8Var = (p8) this.c;
                if (k05Var.d) {
                    if (!p8Var.a.R) {
                        p8Var.b(true);
                        String str2 = k05Var.h;
                        zmc zmcVar2 = new zmc() { // from class: j05
                            @Override // zmc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                p8 p8Var2 = p8Var;
                                k05 k05Var2 = k05Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        l05 l05Var = (l05) k05Var2;
                                        bm.g3(new ll4(l05Var, (byte) 16), 200L);
                                        l05Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        ho0.c((TLRPC.TL_error) obj, k05Var2.n, k05Var2.c, new i05(k05Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        zmc zmcVar3 = new zmc() { // from class: j05
                            @Override // zmc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                p8 p8Var2 = p8Var;
                                k05 k05Var2 = k05Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        l05 l05Var = (l05) k05Var2;
                                        bm.g3(new ll4(l05Var, (byte) 16), 200L);
                                        l05Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        ho0.c((TLRPC.TL_error) obj, k05Var2.n, k05Var2.c, new i05(k05Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(glc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new qo0(zmcVar3, zmcVar2, b4), 2);
                        break;
                    }
                } else {
                    ((l05) k05Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                t15 t15Var = (t15) this.b;
                String str3 = (String) this.c;
                j15 j15Var = (j15) t15Var.a.b;
                j15Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = j15Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                j15Var.y = str3;
                j15Var.f();
                j15Var.z = null;
                j15Var.i(str3);
                bm.w1(j15Var.m);
                j15Var.g();
                break;
            case 22:
                t15 t15Var2 = (t15) this.b;
                q15 q15Var = (q15) this.c;
                pd3 pd3Var = t15Var2.a;
                long j3 = q15Var.a;
                j15 j15Var2 = (j15) pd3Var.b;
                j15Var2.x.q(j3);
                j15Var2.j();
                bm.w1(j15Var2.m);
                j15Var2.g();
                jl9 jl9Var = j15Var2.f;
                jl9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                im9 im9Var = jl9Var.a;
                im9Var.M = null;
                im9Var.O = null;
                yl9 yl9Var = im9Var.d;
                yl9Var.v(null);
                yl9Var.t(arrayList5);
                im9Var.B0();
                break;
            case 23:
                final u25 u25Var = (u25) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                t06 I = t06.I(u25Var.c, u25Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ii6.M0(2131745235, null), new Runnable() { // from class: l25
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        u25 u25Var2 = u25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                gw1 gw1Var = new gw1(bundle);
                                e eVar3 = u25Var2.n1;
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
                                e eVar4 = u25Var2.n1;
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
                I.b(R.drawable.msg_openprofile, ii6.M0(2131747428, null), new Runnable() { // from class: l25
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        u25 u25Var2 = u25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                gw1 gw1Var = new gw1(bundle);
                                e eVar3 = u25Var2.n1;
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
                                e eVar4 = u25Var2.n1;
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
                I.Z(u25Var.j1.b1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                o61 o61Var = (o61) this.b;
                yr7 yr7Var = (yr7) this.c;
                if (!o61Var.R) {
                    yr7Var.dismiss();
                    break;
                }
                break;
            case 25:
                bb5 bb5Var = (bb5) this.b;
                hr7 hr7Var = (hr7) this.c;
                if (!bb5Var.m) {
                    hr7Var.dismiss();
                    break;
                }
                break;
            case 26:
                id5 id5Var = (id5) this.b;
                TextView textView2 = (TextView) this.c;
                vf5 vf5Var = id5Var.F;
                ze2 ze2Var = vf5Var.P2;
                if (ze2Var != null && ze2Var.w) {
                    vf5Var.w1(textView2);
                    break;
                }
                break;
            case 27:
                new if5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                rd5 rd5Var = (rd5) this.b;
                vf5 vf5Var2 = (vf5) this.c;
                ze2 ze2Var2 = rd5Var.j0;
                if (ze2Var2 == null || !ze2Var2.b.rtmp_stream) {
                    dh5.g0 = false;
                    vf5Var2.dismiss();
                    break;
                } else {
                    h0a.d(vf5Var2.X1);
                    break;
                }
            default:
                hk5 hk5Var = (hk5) this.b;
                ((pf2) this.c).run();
                hk5Var.dismiss();
                break;
        }
    }
}
