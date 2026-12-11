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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sg3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x05fb  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        zf9 U;
        xkc xkcVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 6;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                vg3 vg3Var = (vg3) this.b;
                rhc rhcVar = (rhc) this.c;
                vg3Var.s2 = !vg3Var.s2;
                rhcVar.O(true);
                break;
            case 1:
                mh3 mh3Var = (mh3) this.b;
                m81 m81Var = (m81) this.c;
                lh3 lh3Var = mh3Var.O1;
                v85[] v85VarArr = mh3Var.S1;
                for (v85 v85Var : v85VarArr) {
                    if (v85Var != null) {
                        boolean z = v85Var.b;
                    }
                }
                ri2 ri2Var = (ri2) view;
                int intValue = ((Integer) ri2Var.getTag()).intValue();
                v85 v85Var2 = v85VarArr[intValue];
                boolean z2 = v85Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    v85Var2.b = z3;
                    v85Var2.c = true;
                    z2 = z3;
                }
                ri2Var.c(z2, true);
                boolean z4 = v85VarArr[intValue].b;
                ArrayList arrayList4 = m81Var.d;
                HashSet hashSet = m81Var.j;
                if (intValue == 0) {
                    m81Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = m81Var.e;
                        m81Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = m81Var.f;
                        m81Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = m81Var.g;
                        m81Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = m81Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((l81) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((l81) arrayList3.get(i));
                                        m81Var.g((l81) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    m81Var.g((l81) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    mh3Var.V1.d();
                    mh3Var.R1.a(lh3Var.d(), true);
                    lh3Var.c(true);
                    break;
                } else {
                    m81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                mh3Var.V1.d();
                mh3Var.R1.a(lh3Var.d(), true);
                lh3Var.c(true);
            case 2:
                am3 am3Var = (am3) this.b;
                ((uz5) this.c).v();
                am3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((am3) this.b).S3((ce[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                am3 am3Var2 = (am3) this.b;
                am3Var2.L4((ArrayList) this.c, ru7.m1, false, false, null);
                am3Var2.finishPreviewFragment();
                break;
            case 6:
                ((am3) this.b).o4((xk0) this.c);
                break;
            case 7:
                zm3 zm3Var = (zm3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (zm3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                z71 z71Var = (z71) this.b;
                e eVar = (e) this.c;
                z71Var.dismiss();
                eVar.presentFragment(new i81());
                break;
            case 9:
                w04 w04Var = (w04) this.b;
                an anVar = (an) this.c;
                o8 o8Var = w04Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    w04Var.w1 = null;
                    SpannableString spannableString = new SpannableString(ca7.U(pm.e(w04Var.a, anVar.getDocumentId())));
                    spannableString.setSpan(anVar, 0, spannableString.length(), 33);
                    if (am.g(spannableString)) {
                        new m41((FrameLayout) w04Var.b, w04Var.H0).i(jh6.M0(2131751143, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                q44 q44Var = (q44) this.b;
                bcb bcbVar = (bcb) this.c;
                y44 y44Var = q44Var.w;
                h24 h24Var = y44Var.E0;
                if (h24Var.indexOfChild(bcbVar) != -1 && (U = h24Var.U(bcbVar)) != null) {
                    if (U.b() == y44Var.g1) {
                        if (y44Var.i1 != null) {
                            z34 z34Var = y44Var.u1;
                            if (z34Var != null) {
                                z34Var.y(y44Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = li7.s1(y44Var.d1).b4.edit();
                            String str = "group_hide_stickers_" + y44Var.K1.id;
                            TLRPC.StickerSet stickerSet = y44Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            y44Var.Y(false);
                            q44 q44Var2 = y44Var.z0;
                            if (q44Var2 != null) {
                                q44Var2.f();
                                break;
                            }
                        }
                    } else if (q44Var.h.get(U.b()) == y44Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q44Var.c);
                        alertDialog$Builder.a.S = jh6.M0(2131752022, null);
                        alertDialog$Builder.a.U = jh6.M0(2131752023, null);
                        alertDialog$Builder.j(jh6.M0(2131752058, null), new lw3(q44Var, b));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.show();
                        TextView textView = (TextView) ceVar.d(-1);
                        if (textView != null) {
                            hxb.X(textView, jwb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((ac4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                ed4 ed4Var = (ed4) this.b;
                ad4 ad4Var = (ad4) this.c;
                ed4.P = view;
                cd4 cd4Var = ed4Var.L;
                if (cd4Var != null && (xkcVar = cd4Var.k) != null) {
                    xkcVar.a(ad4Var.a);
                    break;
                }
                break;
            case 13:
                tk4 tk4Var = (tk4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((uk4) this.c).getSuggestedFilter();
                qh7 qh7Var = new qh7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                qh7Var.b = tL_textWithEntities.text;
                qh7Var.c = tL_textWithEntities.entities;
                qh7Var.a = 2;
                while (tk4Var.e.getMessagesController().L0.get(qh7Var.a) != null) {
                    qh7Var.a++;
                }
                qh7Var.f = tk4Var.e.getMessagesController().T0().size();
                qh7Var.d = -1;
                qh7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = qh7Var.g;
                            int i4 = li7.w5;
                            qh7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = qh7Var.g;
                            int i6 = li7.w5;
                            qh7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = qh7Var.g;
                            int i8 = li7.w5;
                            qh7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = qh7Var.g;
                            int i10 = li7.w5;
                            qh7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = qh7Var.g;
                            int i12 = li7.w5;
                            qh7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = qh7Var.g;
                            int i14 = li7.w5;
                            qh7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = qh7Var.g;
                            int i16 = li7.w5;
                            qh7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = qh7Var.g;
                            int i18 = li7.w5;
                            qh7Var.g = i17 | 32;
                        }
                        yi4.A0(qh7Var, qh7Var.g, qh7Var.b, qh7Var.c, qh7Var.n, qh7Var.m, qh7Var.h, qh7Var.i, qh7Var.j, true, true, true, true, true, tk4Var.e, new ci4(tk4Var, suggestedFilter, b));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = qh7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = qh7Var.i;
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
                            i19 = z7f.c(i19, 1, j, arrayList2);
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
                MediaController.y().l0(fragmentContextView.W, f);
                fragmentContextView.l(z5, f, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (fragmentContextView.B0 == null && currentTimeMillis - fragmentContextView.D0 > 300) {
                    zl5 zl5Var = zl5.w;
                    if (zl5Var.c()) {
                        zl5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            xl5 xl5Var = new xl5(fragmentContextView.getContext(), 1);
                            xl5Var.q(true);
                            xl5Var.d = 2300L;
                            xl5Var.U = true;
                            xl5Var.e = true;
                            xl5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            xl5Var.v0 = -am.M(6.0f);
                            fragmentContextView.B0 = xl5Var;
                            xl5Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                            if (eVar2 instanceof hw1) {
                                xl5Var.l(((hw1) eVar2).L);
                            }
                            xl5Var.u(jh6.M0(2131744845, null));
                            xl5Var.r0 = new nh(xl5Var, b2);
                            fragmentContextView.C0.addView(xl5Var, b1f.e(-1, ru7.f2, 55));
                            xl5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 15:
                zt4 zt4Var = (zt4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = zt4Var.H.indexOf(s7Var.getFilter());
                if (zt4Var.K != indexOf) {
                    zt4Var.K = indexOf;
                    zt4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        bl4 filter = s7Var.getFilter();
                        zt4Var.g(filter);
                        yt4 yt4Var = zt4Var.J;
                        if (yt4Var != null) {
                            ((el3) yt4Var).a(filter);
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
                eh ehVar = (eh) this.b;
                vy0 vy0Var = (vy0) this.c;
                ehVar.run();
                vy0Var.dismiss();
                break;
            case 18:
                ((rg2) this.c).a(Long.valueOf(((uw4) this.b).d));
                break;
            case 19:
                kx4 kx4Var = (kx4) this.b;
                kx4Var.f((lt6) this.c, false);
                kx4Var.G.p();
                break;
            case 20:
                final rz4 rz4Var = (rz4) this.b;
                final p8 p8Var = (p8) this.c;
                if (rz4Var.d) {
                    if (!p8Var.a.R) {
                        p8Var.b(true);
                        String str2 = rz4Var.h;
                        xkc xkcVar2 = new xkc() { // from class: qz4
                            @Override // xkc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                p8 p8Var2 = p8Var;
                                rz4 rz4Var2 = rz4Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        sz4 sz4Var = (sz4) rz4Var2;
                                        am.g3(new wk4(sz4Var, (byte) 16), 200L);
                                        sz4Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        ho0.c((TLRPC.TL_error) obj, rz4Var2.n, rz4Var2.c, new pz4(rz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        xkc xkcVar3 = new xkc() { // from class: qz4
                            @Override // xkc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                p8 p8Var2 = p8Var;
                                rz4 rz4Var2 = rz4Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        sz4 sz4Var = (sz4) rz4Var2;
                                        am.g3(new wk4(sz4Var, (byte) 16), 200L);
                                        sz4Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        ho0.c((TLRPC.TL_error) obj, rz4Var2.n, rz4Var2.c, new pz4(rz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(djc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new qo0(xkcVar3, xkcVar2, b4), 2);
                        break;
                    }
                } else {
                    ((sz4) rz4Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                b15 b15Var = (b15) this.b;
                String str3 = (String) this.c;
                q05 q05Var = (q05) b15Var.a.b;
                q05Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = q05Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                q05Var.y = str3;
                q05Var.f();
                q05Var.z = null;
                q05Var.i(str3);
                am.w1(q05Var.m);
                q05Var.g();
                break;
            case 22:
                b15 b15Var2 = (b15) this.b;
                x05 x05Var = (x05) this.c;
                w64 w64Var = b15Var2.a;
                long j3 = x05Var.a;
                q05 q05Var2 = (q05) w64Var.b;
                q05Var2.x.a(j3);
                q05Var2.j();
                am.w1(q05Var2.m);
                q05Var2.g();
                dk9 dk9Var = q05Var2.f;
                dk9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                bl9 bl9Var = dk9Var.a;
                bl9Var.K = null;
                bl9Var.M = null;
                sk9 sk9Var = bl9Var.d;
                sk9Var.u(null);
                sk9Var.s(arrayList5);
                bl9Var.C0();
                break;
            case 23:
                final d25 d25Var = (d25) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                uz5 I = uz5.I(d25Var.c, d25Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, jh6.M0(2131745251, null), new Runnable() { // from class: u15
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        d25 d25Var2 = d25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                hw1 hw1Var = new hw1(bundle);
                                e eVar3 = d25Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        S.showAsSheet(hw1Var, kh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(hw1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = d25Var2.n1;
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
                I.b(R.drawable.msg_openprofile, jh6.M0(2131747444, null), new Runnable() { // from class: u15
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        d25 d25Var2 = d25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                hw1 hw1Var = new hw1(bundle);
                                e eVar3 = d25Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        S.showAsSheet(hw1Var, kh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(hw1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = d25Var2.n1;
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
                I.Z(d25Var.j1.a1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                l61 l61Var = (l61) this.b;
                yq7 yq7Var = (yq7) this.c;
                if (!l61Var.R) {
                    yq7Var.dismiss();
                    break;
                }
                break;
            case 25:
                ha5 ha5Var = (ha5) this.b;
                hq7 hq7Var = (hq7) this.c;
                if (!ha5Var.m) {
                    hq7Var.dismiss();
                    break;
                }
                break;
            case 26:
                kc5 kc5Var = (kc5) this.b;
                TextView textView2 = (TextView) this.c;
                xe5 xe5Var = kc5Var.F;
                te2 te2Var = xe5Var.P2;
                if (te2Var != null && te2Var.w) {
                    xe5Var.w1(textView2);
                    break;
                }
                break;
            case 27:
                new ke5((LaunchActivity) this.c, (vb) this.b).show();
                break;
            case 28:
                tc5 tc5Var = (tc5) this.b;
                xe5 xe5Var2 = (xe5) this.c;
                te2 te2Var2 = tc5Var.j0;
                if (te2Var2 == null || !te2Var2.b.rtmp_stream) {
                    fg5.g0 = false;
                    xe5Var2.dismiss();
                    break;
                } else {
                    yy9.g(xe5Var2.X1);
                    break;
                }
            default:
                jj5 jj5Var = (jj5) this.b;
                ((gf2) this.c).run();
                jj5Var.dismiss();
                break;
        }
    }
}
