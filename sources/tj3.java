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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tj3(Object obj, Object obj2, byte b) {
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
        co9 W;
        yvc yvcVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 7;
        byte b2 = 4;
        byte b3 = 3;
        ArrayList arrayList3 = null;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                wj3 wj3Var = (wj3) this.b;
                ksc kscVar = (ksc) this.c;
                wj3Var.v2 = !wj3Var.v2;
                kscVar.O(true);
                break;
            case 1:
                nk3 nk3Var = (nk3) this.b;
                g91 g91Var = (g91) this.c;
                mk3 mk3Var = nk3Var.R1;
                fe5[] fe5VarArr = nk3Var.V1;
                for (fe5 fe5Var : fe5VarArr) {
                    if (fe5Var != null) {
                        boolean z = fe5Var.b;
                    }
                }
                gk2 gk2Var = (gk2) view;
                int intValue = ((Integer) gk2Var.getTag()).intValue();
                fe5 fe5Var2 = fe5VarArr[intValue];
                boolean z2 = fe5Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    fe5Var2.b = z3;
                    fe5Var2.c = true;
                    z2 = z3;
                }
                gk2Var.c(z2, true);
                boolean z4 = fe5VarArr[intValue].b;
                ArrayList arrayList4 = g91Var.d;
                HashSet hashSet = g91Var.j;
                if (intValue == 0) {
                    g91Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = g91Var.e;
                        g91Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = g91Var.f;
                        g91Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = g91Var.g;
                        g91Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = g91Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((f91) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((f91) arrayList3.get(i));
                                        g91Var.g((f91) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    g91Var.g((f91) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    nk3Var.Y1.d();
                    nk3Var.U1.a(mk3Var.d(), true);
                    mk3Var.c(true);
                    break;
                } else {
                    g91Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                nk3Var.Y1.d();
                nk3Var.U1.a(mk3Var.d(), true);
                mk3Var.c(true);
            case 2:
                bp3 bp3Var = (bp3) this.b;
                ((y56) this.c).v();
                bp3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((bp3) this.b).Z3((ee[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                bp3 bp3Var2 = (bp3) this.b;
                bp3Var2.S4((ArrayList) this.c, v18.m1, false, false, null);
                bp3Var2.finishPreviewFragment();
                break;
            case 6:
                ((bp3) this.b).v4((il0) this.c);
                break;
            case 7:
                aq3 aq3Var = (aq3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (aq3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                t81 t81Var = (t81) this.b;
                e eVar = (e) this.c;
                t81Var.dismiss();
                eVar.presentFragment(new c91());
                break;
            case 9:
                h44 h44Var = (h44) this.b;
                cn cnVar = (cn) this.c;
                o8 o8Var = h44Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    h44Var.z1 = null;
                    SpannableString spannableString = new SpannableString(ug7.U(rm.e(h44Var.a, cnVar.getDocumentId())));
                    spannableString.setSpan(cnVar, 0, spannableString.length(), 33);
                    if (cm.g(spannableString)) {
                        new d51((FrameLayout) h44Var.b, h44Var.K0).i(on6.M0(2131751143, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                a84 a84Var = (a84) this.b;
                mlb mlbVar = (mlb) this.c;
                i84 i84Var = a84Var.w;
                s54 s54Var = i84Var.H0;
                if (s54Var.indexOfChild(mlbVar) != -1 && (W = s54Var.W(mlbVar)) != null) {
                    if (W.b() == i84Var.j1) {
                        if (i84Var.l1 != null) {
                            j74 j74Var = i84Var.x1;
                            if (j74Var != null) {
                                j74Var.y(i84Var.N1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = ep7.s1(i84Var.g1).e4.edit();
                            String str = "group_hide_stickers_" + i84Var.N1.id;
                            TLRPC.StickerSet stickerSet = i84Var.N1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            i84Var.X(false);
                            a84 a84Var2 = i84Var.C0;
                            if (a84Var2 != null) {
                                a84Var2.f();
                                break;
                            }
                        }
                    } else if (a84Var.h.get(W.b()) == i84Var.n1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a84Var.c);
                        alertDialog$Builder.a.V = on6.M0(2131752022, null);
                        alertDialog$Builder.a.X = on6.M0(2131752023, null);
                        alertDialog$Builder.j(on6.M0(2131752058, null), new b04(a84Var, b2));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.show();
                        TextView textView = (TextView) eeVar.d(-1);
                        if (textView != null) {
                            m7c.X(textView, j6c.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((eg4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                ih4 ih4Var = (ih4) this.b;
                eh4 eh4Var = (eh4) this.c;
                ih4.S = view;
                gh4 gh4Var = ih4Var.O;
                if (gh4Var != null && (yvcVar = gh4Var.k) != null) {
                    yvcVar.a(eh4Var.a);
                    break;
                }
                break;
            case 13:
                zo4 zo4Var = (zo4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((ap4) this.c).getSuggestedFilter();
                ko7 ko7Var = new ko7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                ko7Var.b = tL_textWithEntities.text;
                ko7Var.c = tL_textWithEntities.entities;
                ko7Var.a = 2;
                while (zo4Var.e.getMessagesController().O0.get(ko7Var.a) != null) {
                    ko7Var.a++;
                }
                ko7Var.f = zo4Var.e.getMessagesController().T0().size();
                ko7Var.d = -1;
                ko7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = ko7Var.g;
                            int i4 = ep7.z5;
                            ko7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = ko7Var.g;
                            int i6 = ep7.z5;
                            ko7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = ko7Var.g;
                            int i8 = ep7.z5;
                            ko7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = ko7Var.g;
                            int i10 = ep7.z5;
                            ko7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = ko7Var.g;
                            int i12 = ep7.z5;
                            ko7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = ko7Var.g;
                            int i14 = ep7.z5;
                            ko7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = ko7Var.g;
                            int i16 = ep7.z5;
                            ko7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = ko7Var.g;
                            int i18 = ep7.z5;
                            ko7Var.g = i17 | 32;
                        }
                        bn4.H0(ko7Var, ko7Var.g, ko7Var.b, ko7Var.c, ko7Var.n, ko7Var.m, ko7Var.h, ko7Var.i, ko7Var.j, true, true, true, true, true, zo4Var.e, new hm4(zo4Var, suggestedFilter, b));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = ko7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = ko7Var.i;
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
                            i19 = mke.f(i19, 1, j, arrayList2);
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
                    rr5 rr5Var = rr5.w;
                    if (rr5Var.c()) {
                        rr5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.F0 != null) {
                            pr5 pr5Var = new pr5(fragmentContextView.getContext(), 1);
                            pr5Var.r(true);
                            pr5Var.d = 2300L;
                            pr5Var.a0 = true;
                            pr5Var.e = true;
                            pr5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                            pr5Var.y0 = -cm.M(6.0f);
                            fragmentContextView.E0 = pr5Var;
                            pr5Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                            if (eVar2 instanceof zw1) {
                                pr5Var.l(((zw1) eVar2).O, null);
                            }
                            pr5Var.v(on6.M0(2131744793, null));
                            pr5Var.u0 = new ph(pr5Var, b3);
                            fragmentContextView.F0.addView(pr5Var, zdf.e(-1, v18.f2, 55));
                            pr5Var.z(fragmentContextView.J, true);
                        }
                    }
                }
                fragmentContextView.G0 = currentTimeMillis;
                break;
            case 15:
                ky4 ky4Var = (ky4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = ky4Var.K.indexOf(s7Var.getFilter());
                if (ky4Var.N != indexOf) {
                    ky4Var.N = indexOf;
                    ky4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        hp4 filter = s7Var.getFilter();
                        ky4Var.g(filter);
                        jy4 jy4Var = ky4Var.M;
                        if (jy4Var != null) {
                            ((fo3) jy4Var).a(filter);
                            break;
                        }
                    } else {
                        s7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                gh ghVar = (gh) this.b;
                jz0 jz0Var = (jz0) this.c;
                ghVar.run();
                jz0Var.dismiss();
                break;
            case 17:
                l21.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 18:
                ((di2) this.c).a(Long.valueOf(((p15) this.b).d));
                break;
            case 19:
                e25 e25Var = (e25) this.b;
                e25Var.f((f07) this.c, false);
                e25Var.J.p();
                break;
            case 20:
                final n45 n45Var = (n45) this.b;
                final p8 p8Var = (p8) this.c;
                if (n45Var.d) {
                    if (!p8Var.a.U) {
                        p8Var.b(true);
                        String str2 = n45Var.h;
                        yvc yvcVar2 = new yvc() { // from class: m45
                            @Override // yvc
                            public final void a(Object obj) {
                                byte b6 = b5;
                                p8 p8Var2 = p8Var;
                                n45 n45Var2 = n45Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        o45 o45Var = (o45) n45Var2;
                                        cm.g3(new cp4(o45Var, (byte) 17), 200L);
                                        o45Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        xo0.c((TLRPC.TL_error) obj, n45Var2.n, n45Var2.c, new l45(n45Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        yvc yvcVar3 = new yvc() { // from class: m45
                            @Override // yvc
                            public final void a(Object obj) {
                                byte b6 = b4;
                                p8 p8Var2 = p8Var;
                                n45 n45Var2 = n45Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        o45 o45Var = (o45) n45Var2;
                                        cm.g3(new cp4(o45Var, (byte) 17), 200L);
                                        o45Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        xo0.c((TLRPC.TL_error) obj, n45Var2.n, n45Var2.c, new l45(n45Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new gp0(yvcVar3, yvcVar2, b5), 2);
                        break;
                    }
                } else {
                    ((o45) n45Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                w55 w55Var = (w55) this.b;
                String str3 = (String) this.c;
                m55 m55Var = (m55) w55Var.a.b;
                m55Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = m55Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                m55Var.y = str3;
                m55Var.f();
                m55Var.z = null;
                m55Var.i(str3);
                cm.w1(m55Var.m);
                m55Var.g();
                break;
            case 22:
                w55 w55Var2 = (w55) this.b;
                t55 t55Var = (t55) this.c;
                br4 br4Var = w55Var2.a;
                long j3 = t55Var.a;
                m55 m55Var2 = (m55) br4Var.b;
                m55Var2.x.H0(j3);
                m55Var2.j();
                cm.w1(m55Var2.m);
                m55Var2.g();
                is9 is9Var = m55Var2.f;
                is9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                it9 it9Var = is9Var.a;
                it9Var.P = null;
                it9Var.R = null;
                ys9 ys9Var = it9Var.d;
                ys9Var.v(null);
                ys9Var.t(arrayList5);
                it9Var.L0();
                break;
            case 23:
                final y65 y65Var = (y65) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                y56 I = y56.I(y65Var.c, y65Var.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, on6.M0(2131745199, null), new Runnable() { // from class: p65
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b5;
                        TLRPC.User user2 = user;
                        y65 y65Var2 = y65Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                zw1 zw1Var = new zw1(bundle);
                                e eVar3 = y65Var2.q1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        vh0 vh0Var = new vh0();
                                        vh0Var.a = true;
                                        S.showAsSheet(zw1Var, vh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(zw1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = y65Var2.q1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        vh0 vh0Var2 = new vh0();
                                        vh0Var2.a = true;
                                        S2.showAsSheet(profileActivity, vh0Var2);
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
                I.b(R.drawable.msg_openprofile, on6.M0(2131747392, null), new Runnable() { // from class: p65
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        TLRPC.User user2 = user;
                        y65 y65Var2 = y65Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                zw1 zw1Var = new zw1(bundle);
                                e eVar3 = y65Var2.q1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        vh0 vh0Var = new vh0();
                                        vh0Var.a = true;
                                        S.showAsSheet(zw1Var, vh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(zw1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = y65Var2.q1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        vh0 vh0Var2 = new vh0();
                                        vh0Var2.a = true;
                                        S2.showAsSheet(profileActivity, vh0Var2);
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
                I.Z(y65Var.m1.b1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                f71 f71Var = (f71) this.b;
                dy7 dy7Var = (dy7) this.c;
                if (!f71Var.U) {
                    dy7Var.dismiss();
                    break;
                }
                break;
            case 25:
                sf5 sf5Var = (sf5) this.b;
                mx7 mx7Var = (mx7) this.c;
                if (!sf5Var.m) {
                    mx7Var.dismiss();
                    break;
                }
                break;
            case 26:
                di5 di5Var = (di5) this.b;
                TextView textView2 = (TextView) this.c;
                rk5 rk5Var = di5Var.I;
                bg2 bg2Var = rk5Var.S2;
                if (bg2Var != null && bg2Var.w) {
                    rk5Var.w1(textView2);
                    break;
                }
                break;
            case 27:
                new ek5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                mi5 mi5Var = (mi5) this.b;
                rk5 rk5Var2 = (rk5) this.c;
                bg2 bg2Var2 = mi5Var.m0;
                if (bg2Var2 == null || !bg2Var2.b.rtmp_stream) {
                    yl5.j0 = false;
                    rk5Var2.dismiss();
                    break;
                } else {
                    v7a.f(rk5Var2.a2);
                    break;
                }
            default:
                bp5 bp5Var = (bp5) this.b;
                ((sg2) this.c).run();
                bp5Var.dismiss();
                break;
        }
    }
}
