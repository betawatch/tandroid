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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        hh9 V;
        cnc cncVar;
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
                vjc vjcVar = (vjc) this.c;
                hh3Var.s2 = !hh3Var.s2;
                vjcVar.O(true);
                break;
            case 1:
                yh3 yh3Var = (yh3) this.b;
                p81 p81Var = (p81) this.c;
                xh3 xh3Var = yh3Var.O1;
                r95[] r95VarArr = yh3Var.S1;
                for (r95 r95Var : r95VarArr) {
                    if (r95Var != null) {
                        boolean z = r95Var.b;
                    }
                }
                dj2 dj2Var = (dj2) view;
                int intValue = ((Integer) dj2Var.getTag()).intValue();
                r95 r95Var2 = r95VarArr[intValue];
                boolean z2 = r95Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    r95Var2.b = z3;
                    r95Var2.c = true;
                    z2 = z3;
                }
                dj2Var.c(z2, true);
                boolean z4 = r95VarArr[intValue].b;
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
                ((v06) this.c).v();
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
                om3Var2.L4((ArrayList) this.c, uv7.m1, false, false, null);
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
                    SpannableString spannableString = new SpannableString(db7.U(qm.e(m14Var.a, bnVar.getDocumentId())));
                    spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                    if (bm.g(spannableString)) {
                        new m41((FrameLayout) m14Var.b, m14Var.H0).i(ki6.M0(2131751143, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                h54 h54Var = (h54) this.b;
                udb udbVar = (udb) this.c;
                p54 p54Var = h54Var.w;
                x24 x24Var = p54Var.E0;
                if (x24Var.indexOfChild(udbVar) != -1 && (V = x24Var.V(udbVar)) != null) {
                    if (V.b() == p54Var.g1) {
                        if (p54Var.i1 != null) {
                            q44 q44Var = p54Var.u1;
                            if (q44Var != null) {
                                q44Var.y(p54Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = oj7.s1(p54Var.d1).b4.edit();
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
                        alertDialog$Builder.a.S = ki6.M0(2131752022, null);
                        alertDialog$Builder.a.U = ki6.M0(2131752023, null);
                        alertDialog$Builder.j(ki6.M0(2131752058, null), new hx3(h54Var, (byte) 5));
                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                        de deVar = alertDialog$Builder.a;
                        deVar.show();
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            izb.X(textView, gyb.k7, null);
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
                if (td4Var != null && (cncVar = td4Var.k) != null) {
                    cncVar.a(rd4Var.a);
                    break;
                }
                break;
            case 13:
                il4 il4Var = (il4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((jl4) this.c).getSuggestedFilter();
                ti7 ti7Var = new ti7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                ti7Var.b = tL_textWithEntities.text;
                ti7Var.c = tL_textWithEntities.entities;
                ti7Var.a = 2;
                while (il4Var.e.getMessagesController().L0.get(ti7Var.a) != null) {
                    ti7Var.a++;
                }
                ti7Var.f = il4Var.e.getMessagesController().T0().size();
                ti7Var.d = -1;
                ti7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = ti7Var.g;
                            int i4 = oj7.w5;
                            ti7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = ti7Var.g;
                            int i6 = oj7.w5;
                            ti7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = ti7Var.g;
                            int i8 = oj7.w5;
                            ti7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = ti7Var.g;
                            int i10 = oj7.w5;
                            ti7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = ti7Var.g;
                            int i12 = oj7.w5;
                            ti7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = ti7Var.g;
                            int i14 = oj7.w5;
                            ti7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = ti7Var.g;
                            int i16 = oj7.w5;
                            ti7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = ti7Var.g;
                            int i18 = oj7.w5;
                            ti7Var.g = i17 | 32;
                        }
                        nj4.A0(ti7Var, ti7Var.g, ti7Var.b, ti7Var.c, ti7Var.n, ti7Var.m, ti7Var.h, ti7Var.i, ti7Var.j, true, true, true, true, true, il4Var.e, new si4(il4Var, suggestedFilter, b));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = ti7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = ti7Var.i;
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
                            i19 = gaf.c(i19, 1, j, arrayList2);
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
                    zm5 zm5Var = zm5.w;
                    if (zm5Var.c()) {
                        zm5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            xm5 xm5Var = new xm5(fragmentContextView.getContext(), 1);
                            xm5Var.q(true);
                            xm5Var.d = 2300L;
                            xm5Var.U = true;
                            xm5Var.e = true;
                            xm5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            xm5Var.v0 = -bm.M(6.0f);
                            fragmentContextView.B0 = xm5Var;
                            xm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            if (eVar2 instanceof gw1) {
                                xm5Var.l(((gw1) eVar2).L);
                            }
                            xm5Var.u(ki6.M0(2131744829, null));
                            xm5Var.r0 = new oh(xm5Var, b2);
                            fragmentContextView.C0.addView(xm5Var, l3f.e(-1, uv7.f2, 55));
                            xm5Var.y(fragmentContextView.G, true);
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
                ((ah2) this.c).a(Long.valueOf(((mx4) this.b).d));
                break;
            case 19:
                dy4 dy4Var = (dy4) this.b;
                dy4Var.f((lu6) this.c, false);
                dy4Var.G.p();
                break;
            case 20:
                final m05 m05Var = (m05) this.b;
                final p8 p8Var = (p8) this.c;
                if (m05Var.d) {
                    if (!p8Var.a.R) {
                        p8Var.b(true);
                        String str2 = m05Var.h;
                        cnc cncVar2 = new cnc() { // from class: l05
                            @Override // cnc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                p8 p8Var2 = p8Var;
                                m05 m05Var2 = m05Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        n05 n05Var = (n05) m05Var2;
                                        bm.g3(new ll4(n05Var, (byte) 17), 200L);
                                        n05Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        ho0.c((TLRPC.TL_error) obj, m05Var2.n, m05Var2.c, new k05(m05Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        cnc cncVar3 = new cnc() { // from class: l05
                            @Override // cnc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                p8 p8Var2 = p8Var;
                                m05 m05Var2 = m05Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        n05 n05Var = (n05) m05Var2;
                                        bm.g3(new ll4(n05Var, (byte) 17), 200L);
                                        n05Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        ho0.c((TLRPC.TL_error) obj, m05Var2.n, m05Var2.c, new k05(m05Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ilc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new qo0(cncVar3, cncVar2, b4), 2);
                        break;
                    }
                } else {
                    ((n05) m05Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                v15 v15Var = (v15) this.b;
                String str3 = (String) this.c;
                l15 l15Var = (l15) v15Var.a.b;
                l15Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = l15Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                l15Var.y = str3;
                l15Var.f();
                l15Var.z = null;
                l15Var.i(str3);
                bm.w1(l15Var.m);
                l15Var.g();
                break;
            case 22:
                v15 v15Var2 = (v15) this.b;
                s15 s15Var = (s15) this.c;
                pd3 pd3Var = v15Var2.a;
                long j3 = s15Var.a;
                l15 l15Var2 = (l15) pd3Var.b;
                l15Var2.x.q(j3);
                l15Var2.j();
                bm.w1(l15Var2.m);
                l15Var2.g();
                ll9 ll9Var = l15Var2.f;
                ll9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                km9 km9Var = ll9Var.a;
                km9Var.M = null;
                km9Var.O = null;
                am9 am9Var = km9Var.d;
                am9Var.v(null);
                am9Var.t(arrayList5);
                km9Var.B0();
                break;
            case 23:
                final w25 w25Var = (w25) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                v06 I = v06.I(w25Var.c, w25Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ki6.M0(2131745235, null), new Runnable() { // from class: n25
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        w25 w25Var2 = w25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                gw1 gw1Var = new gw1(bundle);
                                e eVar3 = w25Var2.n1;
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
                                e eVar4 = w25Var2.n1;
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
                I.b(R.drawable.msg_openprofile, ki6.M0(2131747428, null), new Runnable() { // from class: n25
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        w25 w25Var2 = w25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                gw1 gw1Var = new gw1(bundle);
                                e eVar3 = w25Var2.n1;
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
                                e eVar4 = w25Var2.n1;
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
                I.Z(w25Var.j1.b1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                o61 o61Var = (o61) this.b;
                as7 as7Var = (as7) this.c;
                if (!o61Var.R) {
                    as7Var.dismiss();
                    break;
                }
                break;
            case 25:
                eb5 eb5Var = (eb5) this.b;
                jr7 jr7Var = (jr7) this.c;
                if (!eb5Var.m) {
                    jr7Var.dismiss();
                    break;
                }
                break;
            case 26:
                kd5 kd5Var = (kd5) this.b;
                TextView textView2 = (TextView) this.c;
                xf5 xf5Var = kd5Var.F;
                ze2 ze2Var = xf5Var.P2;
                if (ze2Var != null && ze2Var.w) {
                    xf5Var.w1(textView2);
                    break;
                }
                break;
            case 27:
                new kf5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                td5 td5Var = (td5) this.b;
                xf5 xf5Var2 = (xf5) this.c;
                ze2 ze2Var2 = td5Var.j0;
                if (ze2Var2 == null || !ze2Var2.b.rtmp_stream) {
                    fh5.g0 = false;
                    xf5Var2.dismiss();
                    break;
                } else {
                    j0a.d(xf5Var2.X1);
                    break;
                }
            default:
                jk5 jk5Var = (jk5) this.b;
                ((pf2) this.c).run();
                jk5Var.dismiss();
                break;
        }
    }
}
