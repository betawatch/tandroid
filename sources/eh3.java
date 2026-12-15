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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        bh9 V;
        qmc qmcVar;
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
                kjc kjcVar = (kjc) this.c;
                hh3Var.s2 = !hh3Var.s2;
                kjcVar.O(true);
                break;
            case 1:
                yh3 yh3Var = (yh3) this.b;
                p81 p81Var = (p81) this.c;
                xh3 xh3Var = yh3Var.O1;
                m95[] m95VarArr = yh3Var.S1;
                for (m95 m95Var : m95VarArr) {
                    if (m95Var != null) {
                        boolean z = m95Var.b;
                    }
                }
                dj2 dj2Var = (dj2) view;
                int intValue = ((Integer) dj2Var.getTag()).intValue();
                m95 m95Var2 = m95VarArr[intValue];
                boolean z2 = m95Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    m95Var2.b = z3;
                    m95Var2.c = true;
                    z2 = z3;
                }
                dj2Var.c(z2, true);
                boolean z4 = m95VarArr[intValue].b;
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
                nm3 nm3Var = (nm3) this.b;
                ((q06) this.c).v();
                nm3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((nm3) this.b).S3((de[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                nm3 nm3Var2 = (nm3) this.b;
                nm3Var2.L4((ArrayList) this.c, ov7.m1, false, false, null);
                nm3Var2.finishPreviewFragment();
                break;
            case 6:
                ((nm3) this.b).o4((xk0) this.c);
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
                j14 j14Var = (j14) this.b;
                bn bnVar = (bn) this.c;
                o8 o8Var = j14Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    j14Var.w1 = null;
                    SpannableString spannableString = new SpannableString(xa7.U(qm.e(j14Var.a, bnVar.getDocumentId())));
                    spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                    if (bm.g(spannableString)) {
                        new m41((FrameLayout) j14Var.b, j14Var.H0).i(fi6.M0(2131751143, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                e54 e54Var = (e54) this.b;
                odb odbVar = (odb) this.c;
                m54 m54Var = e54Var.w;
                u24 u24Var = m54Var.E0;
                if (u24Var.indexOfChild(odbVar) != -1 && (V = u24Var.V(odbVar)) != null) {
                    if (V.b() == m54Var.g1) {
                        if (m54Var.i1 != null) {
                            n44 n44Var = m54Var.u1;
                            if (n44Var != null) {
                                n44Var.y(m54Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = ij7.s1(m54Var.d1).b4.edit();
                            String str = "group_hide_stickers_" + m54Var.K1.id;
                            TLRPC.StickerSet stickerSet = m54Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            m54Var.Y(false);
                            e54 e54Var2 = m54Var.z0;
                            if (e54Var2 != null) {
                                e54Var2.f();
                                break;
                            }
                        }
                    } else if (e54Var.h.get(V.b()) == m54Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(e54Var.c);
                        alertDialog$Builder.a.S = fi6.M0(2131752022, null);
                        alertDialog$Builder.a.U = fi6.M0(2131752023, null);
                        alertDialog$Builder.j(fi6.M0(2131752058, null), new ex3(e54Var, (byte) 5));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        de deVar = alertDialog$Builder.a;
                        deVar.show();
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            xyb.X(textView, vxb.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((oc4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                sd4 sd4Var = (sd4) this.b;
                od4 od4Var = (od4) this.c;
                sd4.P = view;
                qd4 qd4Var = sd4Var.L;
                if (qd4Var != null && (qmcVar = qd4Var.k) != null) {
                    qmcVar.a(od4Var.a);
                    break;
                }
                break;
            case 13:
                fl4 fl4Var = (fl4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((gl4) this.c).getSuggestedFilter();
                ni7 ni7Var = new ni7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                ni7Var.b = tL_textWithEntities.text;
                ni7Var.c = tL_textWithEntities.entities;
                ni7Var.a = 2;
                while (fl4Var.e.getMessagesController().L0.get(ni7Var.a) != null) {
                    ni7Var.a++;
                }
                ni7Var.f = fl4Var.e.getMessagesController().T0().size();
                ni7Var.d = -1;
                ni7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = ni7Var.g;
                            int i4 = ij7.w5;
                            ni7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = ni7Var.g;
                            int i6 = ij7.w5;
                            ni7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = ni7Var.g;
                            int i8 = ij7.w5;
                            ni7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = ni7Var.g;
                            int i10 = ij7.w5;
                            ni7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = ni7Var.g;
                            int i12 = ij7.w5;
                            ni7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = ni7Var.g;
                            int i14 = ij7.w5;
                            ni7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = ni7Var.g;
                            int i16 = ij7.w5;
                            ni7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = ni7Var.g;
                            int i18 = ij7.w5;
                            ni7Var.g = i17 | 32;
                        }
                        kj4.A0(ni7Var, ni7Var.g, ni7Var.b, ni7Var.c, ni7Var.n, ni7Var.m, ni7Var.h, ni7Var.i, ni7Var.j, true, true, true, true, true, fl4Var.e, new pi4(fl4Var, suggestedFilter, b));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = ni7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = ni7Var.i;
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
                            i19 = s9f.c(i19, 1, j, arrayList2);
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
                    um5 um5Var = um5.w;
                    if (um5Var.c()) {
                        um5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            sm5 sm5Var = new sm5(fragmentContextView.getContext(), 1);
                            sm5Var.q(true);
                            sm5Var.d = 2300L;
                            sm5Var.U = true;
                            sm5Var.e = true;
                            sm5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            sm5Var.v0 = -bm.M(6.0f);
                            fragmentContextView.B0 = sm5Var;
                            sm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            if (eVar2 instanceof gw1) {
                                sm5Var.l(((gw1) eVar2).L);
                            }
                            sm5Var.u(fi6.M0(2131744829, null));
                            sm5Var.r0 = new oh(sm5Var, b2);
                            fragmentContextView.C0.addView(sm5Var, x2f.e(-1, ov7.f2, 55));
                            sm5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 15:
                mu4 mu4Var = (mu4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = mu4Var.H.indexOf(s7Var.getFilter());
                if (mu4Var.K != indexOf) {
                    mu4Var.K = indexOf;
                    mu4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        nl4 filter = s7Var.getFilter();
                        mu4Var.g(filter);
                        lu4 lu4Var = mu4Var.J;
                        if (lu4Var != null) {
                            ((rl3) lu4Var).a(filter);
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
                ((ah2) this.c).a(Long.valueOf(((hx4) this.b).d));
                break;
            case 19:
                yx4 yx4Var = (yx4) this.b;
                yx4Var.f((gu6) this.c, false);
                yx4Var.G.p();
                break;
            case 20:
                final h05 h05Var = (h05) this.b;
                final p8 p8Var = (p8) this.c;
                if (h05Var.d) {
                    if (!p8Var.a.R) {
                        p8Var.b(true);
                        String str2 = h05Var.h;
                        qmc qmcVar2 = new qmc() { // from class: g05
                            @Override // qmc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                p8 p8Var2 = p8Var;
                                h05 h05Var2 = h05Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        i05 i05Var = (i05) h05Var2;
                                        bm.g3(new il4(i05Var, (byte) 16), 200L);
                                        i05Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        ho0.c((TLRPC.TL_error) obj, h05Var2.n, h05Var2.c, new f05(h05Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        qmc qmcVar3 = new qmc() { // from class: g05
                            @Override // qmc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                p8 p8Var2 = p8Var;
                                h05 h05Var2 = h05Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        i05 i05Var = (i05) h05Var2;
                                        bm.g3(new il4(i05Var, (byte) 16), 200L);
                                        i05Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        ho0.c((TLRPC.TL_error) obj, h05Var2.n, h05Var2.c, new f05(h05Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wkc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new qo0(qmcVar3, qmcVar2, b4), 2);
                        break;
                    }
                } else {
                    ((i05) h05Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                q15 q15Var = (q15) this.b;
                String str3 = (String) this.c;
                g15 g15Var = (g15) q15Var.a.b;
                g15Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = g15Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                g15Var.y = str3;
                g15Var.f();
                g15Var.z = null;
                g15Var.i(str3);
                bm.w1(g15Var.m);
                g15Var.g();
                break;
            case 22:
                q15 q15Var2 = (q15) this.b;
                n15 n15Var = (n15) this.c;
                pd3 pd3Var = q15Var2.a;
                long j3 = n15Var.a;
                g15 g15Var2 = (g15) pd3Var.b;
                g15Var2.x.q(j3);
                g15Var2.j();
                bm.w1(g15Var2.m);
                g15Var2.g();
                fl9 fl9Var = g15Var2.f;
                fl9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                em9 em9Var = fl9Var.a;
                em9Var.M = null;
                em9Var.O = null;
                ul9 ul9Var = em9Var.d;
                ul9Var.v(null);
                ul9Var.t(arrayList5);
                em9Var.B0();
                break;
            case 23:
                final r25 r25Var = (r25) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                q06 I = q06.I(r25Var.c, r25Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, fi6.M0(2131745235, null), new Runnable() { // from class: i25
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        r25 r25Var2 = r25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                gw1 gw1Var = new gw1(bundle);
                                e eVar3 = r25Var2.n1;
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
                                e eVar4 = r25Var2.n1;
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
                I.b(R.drawable.msg_openprofile, fi6.M0(2131747428, null), new Runnable() { // from class: i25
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        r25 r25Var2 = r25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                gw1 gw1Var = new gw1(bundle);
                                e eVar3 = r25Var2.n1;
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
                                e eVar4 = r25Var2.n1;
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
                I.Z(r25Var.j1.b1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                o61 o61Var = (o61) this.b;
                ur7 ur7Var = (ur7) this.c;
                if (!o61Var.R) {
                    ur7Var.dismiss();
                    break;
                }
                break;
            case 25:
                ya5 ya5Var = (ya5) this.b;
                dr7 dr7Var = (dr7) this.c;
                if (!ya5Var.m) {
                    dr7Var.dismiss();
                    break;
                }
                break;
            case 26:
                fd5 fd5Var = (fd5) this.b;
                TextView textView2 = (TextView) this.c;
                sf5 sf5Var = fd5Var.F;
                ze2 ze2Var = sf5Var.P2;
                if (ze2Var != null && ze2Var.w) {
                    sf5Var.w1(textView2);
                    break;
                }
                break;
            case 27:
                new ff5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                od5 od5Var = (od5) this.b;
                sf5 sf5Var2 = (sf5) this.c;
                ze2 ze2Var2 = od5Var.j0;
                if (ze2Var2 == null || !ze2Var2.b.rtmp_stream) {
                    ah5.g0 = false;
                    sf5Var2.dismiss();
                    break;
                } else {
                    d0a.d(sf5Var2.X1);
                    break;
                }
            default:
                ek5 ek5Var = (ek5) this.b;
                ((pf2) this.c).run();
                ek5Var.dismiss();
                break;
        }
    }
}
