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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pk3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x05fa  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        qo9 W;
        ege egeVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 7;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                sk3 sk3Var = (sk3) this.b;
                kce kceVar = (kce) this.c;
                sk3Var.v2 = !sk3Var.v2;
                kceVar.O(true);
                break;
            case 1:
                jl3 jl3Var = (jl3) this.b;
                aa1 aa1Var = (aa1) this.c;
                il3 il3Var = jl3Var.R1;
                ef5[] ef5VarArr = jl3Var.V1;
                for (ef5 ef5Var : ef5VarArr) {
                    if (ef5Var != null) {
                        boolean z = ef5Var.b;
                    }
                }
                zk2 zk2Var = (zk2) view;
                int intValue = ((Integer) zk2Var.getTag()).intValue();
                ef5 ef5Var2 = ef5VarArr[intValue];
                boolean z2 = ef5Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    ef5Var2.b = z3;
                    ef5Var2.c = true;
                    z2 = z3;
                }
                zk2Var.c(z2, true);
                boolean z4 = ef5VarArr[intValue].b;
                ArrayList arrayList4 = aa1Var.d;
                HashSet hashSet = aa1Var.j;
                if (intValue == 0) {
                    aa1Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = aa1Var.e;
                        aa1Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = aa1Var.f;
                        aa1Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = aa1Var.g;
                        aa1Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = aa1Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((z91) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((z91) arrayList3.get(i));
                                        aa1Var.g((z91) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    aa1Var.g((z91) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    jl3Var.Y1.d();
                    jl3Var.U1.a(il3Var.d(), true);
                    il3Var.c(true);
                    break;
                } else {
                    aa1Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                jl3Var.Y1.d();
                jl3Var.U1.a(il3Var.d(), true);
                il3Var.c(true);
            case 2:
                yp3 yp3Var = (yp3) this.b;
                ((w66) this.c).v();
                yp3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((yp3) this.b).Z3((df[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                yp3 yp3Var2 = (yp3) this.b;
                yp3Var2.S4((ArrayList) this.c, q28.m1, false, false, null);
                yp3Var2.finishPreviewFragment();
                break;
            case 6:
                ((yp3) this.b).v4((fm0) this.c);
                break;
            case 7:
                xq3 xq3Var = (xq3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (xq3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                m91 m91Var = (m91) this.b;
                e eVar = (e) this.c;
                m91Var.dismiss();
                eVar.presentFragment(new w91());
                break;
            case 9:
                h54 h54Var = (h54) this.b;
                ao aoVar = (ao) this.c;
                o8 o8Var = h54Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    h54Var.z1 = null;
                    SpannableString spannableString = new SpannableString(hh7.V(pn.e(h54Var.a, aoVar.getDocumentId())));
                    spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
                    if (an.g(spannableString)) {
                        new w51((FrameLayout) h54Var.b, h54Var.K0).i(oo6.M0(2131751107, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                a94 a94Var = (a94) this.b;
                emb embVar = (emb) this.c;
                i94 i94Var = a94Var.w;
                s64 s64Var = i94Var.H0;
                if (s64Var.indexOfChild(embVar) != -1 && (W = s64Var.W(embVar)) != null) {
                    if (W.b() == i94Var.j1) {
                        if (i94Var.l1 != null) {
                            j84 j84Var = i94Var.x1;
                            if (j84Var != null) {
                                j84Var.y(i94Var.N1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = wp7.w1(i94Var.g1).e4.edit();
                            String str = "group_hide_stickers_" + i94Var.N1.id;
                            TLRPC.StickerSet stickerSet = i94Var.N1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            i94Var.X(false);
                            a94 a94Var2 = i94Var.C0;
                            if (a94Var2 != null) {
                                a94Var2.f();
                                break;
                            }
                        }
                    } else if (a94Var.h.get(W.b()) == i94Var.n1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a94Var.c);
                        alertDialog$Builder.a.V = oo6.M0(2131751986, null);
                        alertDialog$Builder.a.X = oo6.M0(2131751987, null);
                        alertDialog$Builder.j(oo6.M0(2131752022, null), new tx3(a94Var, b));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.show();
                        TextView textView = (TextView) dfVar.d(-1);
                        if (textView != null) {
                            hrd.X(textView, fqd.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((ah4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                ei4 ei4Var = (ei4) this.b;
                ai4 ai4Var = (ai4) this.c;
                ei4.S = view;
                ci4 ci4Var = ei4Var.O;
                if (ci4Var != null && (egeVar = ci4Var.k) != null) {
                    egeVar.a(ai4Var.a);
                    break;
                }
                break;
            case 13:
                wp4 wp4Var = (wp4) this.b;
                g1c suggestedFilter = ((xp4) this.c).getSuggestedFilter();
                cp7 cp7Var = new cp7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                cp7Var.b = tL_textWithEntities.text;
                cp7Var.c = tL_textWithEntities.entities;
                cp7Var.a = 2;
                while (wp4Var.e.getMessagesController().O0.get(cp7Var.a) != null) {
                    cp7Var.a++;
                }
                cp7Var.f = wp4Var.e.getMessagesController().V0().size();
                cp7Var.d = -1;
                cp7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = cp7Var.g;
                            int i4 = wp7.A5;
                            cp7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = cp7Var.g;
                            int i6 = wp7.A5;
                            cp7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = cp7Var.g;
                            int i8 = wp7.A5;
                            cp7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = cp7Var.g;
                            int i10 = wp7.A5;
                            cp7Var.g = i9 | 2;
                        }
                        byte b5 = 8;
                        if (dialogFilter.broadcasts) {
                            int i11 = cp7Var.g;
                            int i12 = wp7.A5;
                            cp7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = cp7Var.g;
                            int i14 = wp7.A5;
                            cp7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = cp7Var.g;
                            int i16 = wp7.A5;
                            cp7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = cp7Var.g;
                            int i18 = wp7.A5;
                            cp7Var.g = i17 | 32;
                        }
                        yn4.H0(cp7Var, cp7Var.g, cp7Var.b, cp7Var.c, cp7Var.n, cp7Var.m, cp7Var.h, cp7Var.i, cp7Var.j, true, true, true, true, true, wp4Var.e, new dn4(wp4Var, suggestedFilter, b5));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = cp7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = cp7Var.i;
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
                            i19 = vsf.f(i19, 1, j, arrayList2);
                        }
                        i2++;
                    }
                }
            case 14:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = (float[]) this.c;
                float[] fArr2 = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                int i20 = 0;
                while (true) {
                    if (i20 >= 3) {
                        i20 = -1;
                    } else if (y - 0.1f > fArr[i20]) {
                        i20++;
                    }
                }
                int i21 = i20 + 1;
                if (i21 >= 3) {
                    i21 = 0;
                }
                float f = fArr[i21];
                MediaController.x().k0(fragmentContextView.c0, f);
                fragmentContextView.l(y, f, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (fragmentContextView.E0 == null && currentTimeMillis - fragmentContextView.G0 > 300) {
                    ns5 ns5Var = ns5.w;
                    if (ns5Var.c()) {
                        ns5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.F0 != null) {
                            ls5 ls5Var = new ls5(fragmentContextView.getContext(), 1);
                            ls5Var.r(true);
                            ls5Var.d = 2300L;
                            ls5Var.a0 = true;
                            ls5Var.e = true;
                            ls5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                            ls5Var.y0 = -an.M(6.0f);
                            fragmentContextView.E0 = ls5Var;
                            ls5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            if (eVar2 instanceof qx1) {
                                ls5Var.l(((qx1) eVar2).P, null);
                            }
                            ls5Var.v(oo6.M0(2131744722, null));
                            ls5Var.u0 = new oi(ls5Var, b2);
                            fragmentContextView.F0.addView(ls5Var, hyg.e(-1, q28.f2, 55));
                            ls5Var.A(fragmentContextView.J, true);
                        }
                    }
                }
                fragmentContextView.G0 = currentTimeMillis;
                break;
            case 15:
                hz4 hz4Var = (hz4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = hz4Var.K.indexOf(s7Var.getFilter());
                if (hz4Var.N != indexOf) {
                    hz4Var.N = indexOf;
                    hz4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        dq4 filter = s7Var.getFilter();
                        hz4Var.g(filter);
                        gz4 gz4Var = hz4Var.M;
                        if (gz4Var != null) {
                            ((cp3) gz4Var).a(filter);
                            break;
                        }
                    } else {
                        s7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                f31.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 17:
                fi fiVar = (fi) this.b;
                d01 d01Var = (d01) this.c;
                fiVar.run();
                d01Var.dismiss();
                break;
            case 18:
                ((xi2) this.c).a(Long.valueOf(((m25) this.b).d));
                break;
            case 19:
                b35 b35Var = (b35) this.b;
                b35Var.f((v07) this.c, false);
                b35Var.J.p();
                break;
            case 20:
                final n55 n55Var = (n55) this.b;
                final p8 p8Var = (p8) this.c;
                if (n55Var.d) {
                    if (!p8Var.a.U) {
                        p8Var.b(true);
                        String str2 = n55Var.h;
                        ege egeVar2 = new ege() { // from class: m55
                            @Override // ege
                            public final void a(Object obj) {
                                byte b6 = b4;
                                p8 p8Var2 = p8Var;
                                n55 n55Var2 = n55Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        o55 o55Var = (o55) n55Var2;
                                        an.i3(new ap4(o55Var, (byte) 21), 200L);
                                        o55Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        tp0.c((TLRPC.TL_error) obj, n55Var2.n, n55Var2.c, new l55(n55Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ege egeVar3 = new ege() { // from class: m55
                            @Override // ege
                            public final void a(Object obj) {
                                byte b6 = b3;
                                p8 p8Var2 = p8Var;
                                n55 n55Var2 = n55Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        o55 o55Var = (o55) n55Var2;
                                        an.i3(new ap4(o55Var, (byte) 21), 200L);
                                        o55Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        tp0.c((TLRPC.TL_error) obj, n55Var2.n, n55Var2.c, new l55(n55Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
                        gbd gbdVar = new gbd();
                        gbdVar.slug = str2;
                        connectionsManager.sendRequest(gbdVar, new cq0(egeVar3, egeVar2, b4), 2);
                        break;
                    }
                } else {
                    ((o55) n55Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                w65 w65Var = (w65) this.b;
                String str3 = (String) this.c;
                m65 m65Var = (m65) w65Var.a.b;
                m65Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = m65Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                m65Var.y = str3;
                m65Var.f();
                m65Var.z = null;
                m65Var.i(str3);
                an.x1(m65Var.m);
                m65Var.g();
                break;
            case 22:
                w65 w65Var2 = (w65) this.b;
                t65 t65Var = (t65) this.c;
                yo4 yo4Var = w65Var2.a;
                long j3 = t65Var.a;
                m65 m65Var2 = (m65) yo4Var.b;
                m65Var2.x.a(j3);
                m65Var2.j();
                an.x1(m65Var2.m);
                m65Var2.g();
                ts9 ts9Var = m65Var2.f;
                ts9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                vt9 vt9Var = ts9Var.a;
                vt9Var.O = null;
                vt9Var.Q = null;
                kt9 kt9Var = vt9Var.d;
                kt9Var.v(null);
                kt9Var.t(arrayList5);
                vt9Var.H0();
                break;
            case 23:
                final a85 a85Var = (a85) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                w66 I = w66.I(a85Var.c, a85Var.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, oo6.M0(2131745157, null), new Runnable() { // from class: r75
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        TLRPC.User user2 = user;
                        a85 a85Var2 = a85Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                qx1 qx1Var = new qx1(bundle);
                                e eVar3 = a85Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        ti0 ti0Var = new ti0();
                                        ti0Var.a = true;
                                        T.showAsSheet(qx1Var, ti0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(qx1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = a85Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        ti0 ti0Var2 = new ti0();
                                        ti0Var2.a = true;
                                        T2.showAsSheet(profileActivity, ti0Var2);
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
                I.b(R.drawable.msg_openprofile, oo6.M0(2131747351, null), new Runnable() { // from class: r75
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b3;
                        TLRPC.User user2 = user;
                        a85 a85Var2 = a85Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                qx1 qx1Var = new qx1(bundle);
                                e eVar3 = a85Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        ti0 ti0Var = new ti0();
                                        ti0Var.a = true;
                                        T.showAsSheet(qx1Var, ti0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(qx1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = a85Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        ti0 ti0Var2 = new ti0();
                                        ti0Var2.a = true;
                                        T2.showAsSheet(profileActivity, ti0Var2);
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
                I.Z(a85Var.m1.c1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                y71 y71Var = (y71) this.b;
                xy7 xy7Var = (xy7) this.c;
                if (!y71Var.U) {
                    xy7Var.dismiss();
                    break;
                }
                break;
            case 25:
                rg5 rg5Var = (rg5) this.b;
                gy7 gy7Var = (gy7) this.c;
                if (!rg5Var.m) {
                    gy7Var.dismiss();
                    break;
                }
                break;
            case 26:
                zi5 zi5Var = (zi5) this.b;
                TextView textView2 = (TextView) this.c;
                nl5 nl5Var = zi5Var.I;
                vg2 vg2Var = nl5Var.S2;
                if (vg2Var != null && vg2Var.w) {
                    nl5Var.x1(textView2);
                    break;
                }
                break;
            case 27:
                new al5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                ij5 ij5Var = (ij5) this.b;
                nl5 nl5Var2 = (nl5) this.c;
                vg2 vg2Var2 = ij5Var.m0;
                if (vg2Var2 == null || !vg2Var2.b.rtmp_stream) {
                    um5.j0 = false;
                    nl5Var2.dismiss();
                    break;
                } else {
                    d8a.f(nl5Var2.a2);
                    break;
                }
            default:
                xp5 xp5Var = (xp5) this.b;
                ((lh2) this.c).run();
                xp5Var.dismiss();
                break;
        }
    }
}
