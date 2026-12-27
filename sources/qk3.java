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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qk3(Object obj, Object obj2, byte b) {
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
        pp9 W;
        qhe qheVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 7;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                tk3 tk3Var = (tk3) this.b;
                wde wdeVar = (wde) this.c;
                tk3Var.v2 = !tk3Var.v2;
                wdeVar.O(true);
                break;
            case 1:
                kl3 kl3Var = (kl3) this.b;
                ba1 ba1Var = (ba1) this.c;
                jl3 jl3Var = kl3Var.R1;
                gf5[] gf5VarArr = kl3Var.V1;
                for (gf5 gf5Var : gf5VarArr) {
                    if (gf5Var != null) {
                        boolean z = gf5Var.b;
                    }
                }
                al2 al2Var = (al2) view;
                int intValue = ((Integer) al2Var.getTag()).intValue();
                gf5 gf5Var2 = gf5VarArr[intValue];
                boolean z2 = gf5Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    gf5Var2.b = z3;
                    gf5Var2.c = true;
                    z2 = z3;
                }
                al2Var.c(z2, true);
                boolean z4 = gf5VarArr[intValue].b;
                ArrayList arrayList4 = ba1Var.d;
                HashSet hashSet = ba1Var.j;
                if (intValue == 0) {
                    ba1Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = ba1Var.e;
                        ba1Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = ba1Var.f;
                        ba1Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = ba1Var.g;
                        ba1Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = ba1Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((aa1) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((aa1) arrayList3.get(i));
                                        ba1Var.g((aa1) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    ba1Var.g((aa1) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    kl3Var.Y1.d();
                    kl3Var.U1.a(jl3Var.d(), true);
                    jl3Var.c(true);
                    break;
                } else {
                    ba1Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                kl3Var.Y1.d();
                kl3Var.U1.a(jl3Var.d(), true);
                jl3Var.c(true);
            case 2:
                zp3 zp3Var = (zp3) this.b;
                ((y66) this.c).v();
                zp3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((zp3) this.b).Z3((df[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                zp3 zp3Var2 = (zp3) this.b;
                zp3Var2.S4((ArrayList) this.c, e38.m1, false, false, null);
                zp3Var2.finishPreviewFragment();
                break;
            case 6:
                ((zp3) this.b).v4((fm0) this.c);
                break;
            case 7:
                yq3 yq3Var = (yq3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (yq3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                n91 n91Var = (n91) this.b;
                e eVar = (e) this.c;
                n91Var.dismiss();
                eVar.presentFragment(new x91());
                break;
            case 9:
                i54 i54Var = (i54) this.b;
                ao aoVar = (ao) this.c;
                o8 o8Var = i54Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    i54Var.z1 = null;
                    SpannableString spannableString = new SpannableString(vh7.V(pn.e(i54Var.a, aoVar.getDocumentId())));
                    spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
                    if (an.g(spannableString)) {
                        new x51((FrameLayout) i54Var.b, i54Var.K0).i(qo6.M0(2131751107, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                b94 b94Var = (b94) this.b;
                dnb dnbVar = (dnb) this.c;
                j94 j94Var = b94Var.w;
                t64 t64Var = j94Var.H0;
                if (t64Var.indexOfChild(dnbVar) != -1 && (W = t64Var.W(dnbVar)) != null) {
                    if (W.b() == j94Var.j1) {
                        if (j94Var.l1 != null) {
                            k84 k84Var = j94Var.x1;
                            if (k84Var != null) {
                                k84Var.y(j94Var.N1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = kq7.w1(j94Var.g1).e4.edit();
                            String str = "group_hide_stickers_" + j94Var.N1.id;
                            TLRPC.StickerSet stickerSet = j94Var.N1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            j94Var.X(false);
                            b94 b94Var2 = j94Var.C0;
                            if (b94Var2 != null) {
                                b94Var2.f();
                                break;
                            }
                        }
                    } else if (b94Var.h.get(W.b()) == j94Var.n1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b94Var.c);
                        alertDialog$Builder.a.V = qo6.M0(2131751986, null);
                        alertDialog$Builder.a.X = qo6.M0(2131751987, null);
                        alertDialog$Builder.j(qo6.M0(2131752022, null), new ux3(b94Var, b));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.show();
                        TextView textView = (TextView) dfVar.d(-1);
                        if (textView != null) {
                            qsd.X(textView, ord.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((bh4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                fi4 fi4Var = (fi4) this.b;
                bi4 bi4Var = (bi4) this.c;
                fi4.S = view;
                di4 di4Var = fi4Var.O;
                if (di4Var != null && (qheVar = di4Var.k) != null) {
                    qheVar.a(bi4Var.a);
                    break;
                }
                break;
            case 13:
                xp4 xp4Var = (xp4) this.b;
                n2c suggestedFilter = ((yp4) this.c).getSuggestedFilter();
                qp7 qp7Var = new qp7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                qp7Var.b = tL_textWithEntities.text;
                qp7Var.c = tL_textWithEntities.entities;
                qp7Var.a = 2;
                while (xp4Var.e.getMessagesController().O0.get(qp7Var.a) != null) {
                    qp7Var.a++;
                }
                qp7Var.f = xp4Var.e.getMessagesController().V0().size();
                qp7Var.d = -1;
                qp7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = qp7Var.g;
                            int i4 = kq7.A5;
                            qp7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = qp7Var.g;
                            int i6 = kq7.A5;
                            qp7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = qp7Var.g;
                            int i8 = kq7.A5;
                            qp7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = qp7Var.g;
                            int i10 = kq7.A5;
                            qp7Var.g = i9 | 2;
                        }
                        byte b5 = 8;
                        if (dialogFilter.broadcasts) {
                            int i11 = qp7Var.g;
                            int i12 = kq7.A5;
                            qp7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = qp7Var.g;
                            int i14 = kq7.A5;
                            qp7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = qp7Var.g;
                            int i16 = kq7.A5;
                            qp7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = qp7Var.g;
                            int i18 = kq7.A5;
                            qp7Var.g = i17 | 32;
                        }
                        zn4.H0(qp7Var, qp7Var.g, qp7Var.b, qp7Var.c, qp7Var.n, qp7Var.m, qp7Var.h, qp7Var.i, qp7Var.j, true, true, true, true, true, xp4Var.e, new en4(xp4Var, suggestedFilter, b5));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = qp7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = qp7Var.i;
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
                            i19 = kuf.f(i19, 1, j, arrayList2);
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
                    ps5 ps5Var = ps5.w;
                    if (ps5Var.c()) {
                        ps5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.F0 != null) {
                            ns5 ns5Var = new ns5(fragmentContextView.getContext(), 1);
                            ns5Var.r(true);
                            ns5Var.d = 2300L;
                            ns5Var.a0 = true;
                            ns5Var.e = true;
                            ns5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                            ns5Var.y0 = -an.M(6.0f);
                            fragmentContextView.E0 = ns5Var;
                            ns5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            if (eVar2 instanceof rx1) {
                                ns5Var.l(((rx1) eVar2).P, null);
                            }
                            ns5Var.v(qo6.M0(2131744722, null));
                            ns5Var.u0 = new oi(ns5Var, b2);
                            fragmentContextView.F0.addView(ns5Var, tzg.e(-1, e38.f2, 55));
                            ns5Var.A(fragmentContextView.J, true);
                        }
                    }
                }
                fragmentContextView.G0 = currentTimeMillis;
                break;
            case 15:
                iz4 iz4Var = (iz4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = iz4Var.K.indexOf(s7Var.getFilter());
                if (iz4Var.N != indexOf) {
                    iz4Var.N = indexOf;
                    iz4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        eq4 filter = s7Var.getFilter();
                        iz4Var.g(filter);
                        hz4 hz4Var = iz4Var.M;
                        if (hz4Var != null) {
                            ((dp3) hz4Var).a(filter);
                            break;
                        }
                    } else {
                        s7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                g31.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 17:
                fi fiVar = (fi) this.b;
                d01 d01Var = (d01) this.c;
                fiVar.run();
                d01Var.dismiss();
                break;
            case 18:
                ((yi2) this.c).a(Long.valueOf(((n25) this.b).d));
                break;
            case 19:
                c35 c35Var = (c35) this.b;
                c35Var.f((j17) this.c, false);
                c35Var.J.p();
                break;
            case 20:
                final o55 o55Var = (o55) this.b;
                final p8 p8Var = (p8) this.c;
                if (o55Var.d) {
                    if (!p8Var.a.U) {
                        p8Var.b(true);
                        String str2 = o55Var.h;
                        qhe qheVar2 = new qhe() { // from class: n55
                            @Override // qhe
                            public final void a(Object obj) {
                                byte b6 = b4;
                                p8 p8Var2 = p8Var;
                                o55 o55Var2 = o55Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        p55 p55Var = (p55) o55Var2;
                                        an.i3(new bp4(p55Var, (byte) 21), 200L);
                                        p55Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        tp0.c((TLRPC.TL_error) obj, o55Var2.n, o55Var2.c, new m55(o55Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        qhe qheVar3 = new qhe() { // from class: n55
                            @Override // qhe
                            public final void a(Object obj) {
                                byte b6 = b3;
                                p8 p8Var2 = p8Var;
                                o55 o55Var2 = o55Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        p55 p55Var = (p55) o55Var2;
                                        an.i3(new bp4(p55Var, (byte) 21), 200L);
                                        p55Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        tp0.c((TLRPC.TL_error) obj, o55Var2.n, o55Var2.c, new m55(o55Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
                        qcd qcdVar = new qcd();
                        qcdVar.slug = str2;
                        connectionsManager.sendRequest(qcdVar, new cq0(qheVar3, qheVar2, b4), 2);
                        break;
                    }
                } else {
                    ((p55) o55Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                x65 x65Var = (x65) this.b;
                String str3 = (String) this.c;
                n65 n65Var = (n65) x65Var.a.b;
                n65Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = n65Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                n65Var.y = str3;
                n65Var.f();
                n65Var.z = null;
                n65Var.i(str3);
                an.x1(n65Var.m);
                n65Var.g();
                break;
            case 22:
                x65 x65Var2 = (x65) this.b;
                u65 u65Var = (u65) this.c;
                zo4 zo4Var = x65Var2.a;
                long j3 = u65Var.a;
                n65 n65Var2 = (n65) zo4Var.b;
                n65Var2.x.a(j3);
                n65Var2.j();
                an.x1(n65Var2.m);
                n65Var2.g();
                st9 st9Var = n65Var2.f;
                st9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                uu9 uu9Var = st9Var.a;
                uu9Var.O = null;
                uu9Var.Q = null;
                ju9 ju9Var = uu9Var.d;
                ju9Var.v(null);
                ju9Var.t(arrayList5);
                uu9Var.H0();
                break;
            case 23:
                final b85 b85Var = (b85) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                y66 I = y66.I(b85Var.c, b85Var.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, qo6.M0(2131745157, null), new Runnable() { // from class: s75
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        TLRPC.User user2 = user;
                        b85 b85Var2 = b85Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                rx1 rx1Var = new rx1(bundle);
                                e eVar3 = b85Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        ti0 ti0Var = new ti0();
                                        ti0Var.a = true;
                                        T.showAsSheet(rx1Var, ti0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(rx1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = b85Var2.q1;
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
                I.b(R.drawable.msg_openprofile, qo6.M0(2131747351, null), new Runnable() { // from class: s75
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b3;
                        TLRPC.User user2 = user;
                        b85 b85Var2 = b85Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                rx1 rx1Var = new rx1(bundle);
                                e eVar3 = b85Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        ti0 ti0Var = new ti0();
                                        ti0Var.a = true;
                                        T.showAsSheet(rx1Var, ti0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(rx1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = b85Var2.q1;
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
                I.Z(b85Var.m1.c1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                z71 z71Var = (z71) this.b;
                lz7 lz7Var = (lz7) this.c;
                if (!z71Var.U) {
                    lz7Var.dismiss();
                    break;
                }
                break;
            case 25:
                tg5 tg5Var = (tg5) this.b;
                uy7 uy7Var = (uy7) this.c;
                if (!tg5Var.m) {
                    uy7Var.dismiss();
                    break;
                }
                break;
            case 26:
                bj5 bj5Var = (bj5) this.b;
                TextView textView2 = (TextView) this.c;
                pl5 pl5Var = bj5Var.I;
                wg2 wg2Var = pl5Var.S2;
                if (wg2Var != null && wg2Var.w) {
                    pl5Var.x1(textView2);
                    break;
                }
                break;
            case 27:
                new cl5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                kj5 kj5Var = (kj5) this.b;
                pl5 pl5Var2 = (pl5) this.c;
                wg2 wg2Var2 = kj5Var.m0;
                if (wg2Var2 == null || !wg2Var2.b.rtmp_stream) {
                    wm5.j0 = false;
                    pl5Var2.dismiss();
                    break;
                } else {
                    c9a.f(pl5Var2.a2);
                    break;
                }
            default:
                zp5 zp5Var = (zp5) this.b;
                ((mh2) this.c).run();
                zp5Var.dismiss();
                break;
        }
    }
}
