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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ug3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x0687  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        rc9 W;
        yjf yjfVar;
        ArrayList<h4c> arrayList;
        ArrayList arrayList2;
        byte b = 7;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                xg3 xg3Var = (xg3) this.b;
                l81 l81Var = (l81) this.c;
                wg3 wg3Var = xg3Var.R1;
                k85[] k85VarArr = xg3Var.V1;
                for (k85 k85Var : k85VarArr) {
                    if (k85Var != null) {
                        boolean z = k85Var.b;
                    }
                }
                bh2 bh2Var = (bh2) view;
                int intValue = ((Integer) bh2Var.getTag()).intValue();
                k85 k85Var2 = k85VarArr[intValue];
                boolean z2 = k85Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    k85Var2.b = z3;
                    k85Var2.c = true;
                    z2 = z3;
                }
                bh2Var.c(z2, true);
                boolean z4 = k85VarArr[intValue].b;
                ArrayList arrayList4 = l81Var.d;
                HashSet hashSet = l81Var.j;
                if (intValue == 0) {
                    l81Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = l81Var.e;
                        l81Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = l81Var.f;
                        l81Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = l81Var.g;
                        l81Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = l81Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((k81) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((k81) arrayList3.get(i));
                                        l81Var.g((k81) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    l81Var.g((k81) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    xg3Var.Y1.d();
                    xg3Var.U1.a(wg3Var.d(), true);
                    wg3Var.c(true);
                    break;
                } else {
                    l81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                xg3Var.Y1.d();
                xg3Var.U1.a(wg3Var.d(), true);
                wg3Var.c(true);
            case 1:
                jl3 jl3Var = (jl3) this.b;
                ((wx5) this.c).v();
                jl3Var.presentFragment(new ProxyListActivity());
                break;
            case 2:
                ((jl3) this.b).Z3((bf[]) this.c);
                break;
            case 3:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 4:
                jl3 jl3Var2 = (jl3) this.b;
                jl3Var2.S4((ArrayList) this.c, ws7.m1, false, false, null);
                jl3Var2.finishPreviewFragment();
                break;
            case 5:
                ((jl3) this.b).v4((r7g) this.c);
                break;
            case 6:
                hm3 hm3Var = (hm3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (hm3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 7:
                x71 x71Var = (x71) this.b;
                e eVar = (e) this.c;
                x71Var.dismiss();
                eVar.presentFragment(new h81());
                break;
            case 8:
                l04 l04Var = (l04) this.b;
                pn pnVar = (pn) this.c;
                o8 o8Var = l04Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    l04Var.z1 = null;
                    SpannableString spannableString = new SpannableString(z77.V(en.e(l04Var.a, pnVar.getDocumentId())));
                    spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                    if (pm.g(spannableString)) {
                        new j41((FrameLayout) l04Var.b, l04Var.K0).i(rf6.M0(2131751107, null)).j();
                        break;
                    }
                }
                break;
            case 9:
                p34 p34Var = (p34) this.b;
                n6b n6bVar = (n6b) this.c;
                w34 w34Var = p34Var.w;
                q14 q14Var = w34Var.H0;
                if (q14Var.indexOfChild(n6bVar) != -1 && (W = q14Var.W(n6bVar)) != null) {
                    if (W.b() == w34Var.j1) {
                        if (w34Var.l1 != null) {
                            a34 a34Var = w34Var.x1;
                            if (a34Var != null) {
                                a34Var.x(w34Var.N1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = gg7.w1(w34Var.g1).e4.edit();
                            String str = "group_hide_stickers_" + w34Var.N1.id;
                            rzc rzcVar = w34Var.N1.stickerset;
                            edit.putLong(str, rzcVar != null ? rzcVar.id : 0L).apply();
                            w34Var.X(false);
                            p34 p34Var2 = w34Var.C0;
                            if (p34Var2 != null) {
                                p34Var2.f();
                                break;
                            }
                        }
                    } else if (p34Var.h.get(W.b()) == w34Var.n1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(p34Var.c);
                        alertDialog$Builder.a.V = rf6.M0(2131751986, null);
                        alertDialog$Builder.a.X = rf6.M0(2131751987, null);
                        alertDialog$Builder.j(rf6.M0(2131752022, null), new et3(p34Var, b));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.show();
                        TextView textView = (TextView) bfVar.d(-1);
                        if (textView != null) {
                            bwe.X(textView, ave.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 10:
                ((ib4) this.b).c.a(Integer.valueOf(((cjd) this.c).id));
                break;
            case 11:
                mc4 mc4Var = (mc4) this.b;
                ic4 ic4Var = (ic4) this.c;
                mc4.S = view;
                kc4 kc4Var = mc4Var.O;
                if (kc4Var != null && (yjfVar = kc4Var.k) != null) {
                    yjfVar.a(ic4Var.a);
                    break;
                }
                break;
            case 12:
                rj4 rj4Var = (rj4) this.b;
                sub suggestedFilter = ((sj4) this.c).getSuggestedFilter();
                mf7 mf7Var = new mf7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                mf7Var.b = tL_textWithEntities.text;
                mf7Var.c = tL_textWithEntities.entities;
                mf7Var.a = 2;
                while (rj4Var.e.getMessagesController().O0.get(mf7Var.a) != null) {
                    mf7Var.a++;
                }
                mf7Var.f = rj4Var.e.getMessagesController().V0().size();
                mf7Var.d = -1;
                mf7Var.e = -1;
                int i2 = 0;
                while (true) {
                    rub rubVar = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (rubVar.groups) {
                            int i3 = mf7Var.g;
                            int i4 = gg7.A5;
                            mf7Var.g = i3 | 4;
                        }
                        if (rubVar.bots) {
                            int i5 = mf7Var.g;
                            int i6 = gg7.A5;
                            mf7Var.g = i5 | 16;
                        }
                        if (rubVar.contacts) {
                            int i7 = mf7Var.g;
                            int i8 = gg7.A5;
                            mf7Var.g = i7 | 1;
                        }
                        if (rubVar.non_contacts) {
                            int i9 = mf7Var.g;
                            int i10 = gg7.A5;
                            mf7Var.g = i9 | 2;
                        }
                        byte b5 = 8;
                        if (rubVar.broadcasts) {
                            int i11 = mf7Var.g;
                            int i12 = gg7.A5;
                            mf7Var.g = i11 | 8;
                        }
                        if (rubVar.exclude_archived) {
                            int i13 = mf7Var.g;
                            int i14 = gg7.A5;
                            mf7Var.g = i13 | 128;
                        }
                        if (rubVar.exclude_read) {
                            int i15 = mf7Var.g;
                            int i16 = gg7.A5;
                            mf7Var.g = i15 | 64;
                        }
                        if (rubVar.exclude_muted) {
                            int i17 = mf7Var.g;
                            int i18 = gg7.A5;
                            mf7Var.g = i17 | 32;
                        }
                        yh4.H0(mf7Var, mf7Var.g, mf7Var.b, mf7Var.c, mf7Var.n, mf7Var.m, mf7Var.h, mf7Var.i, mf7Var.j, true, true, true, true, true, rj4Var.e, new hh4(rj4Var, suggestedFilter, b5));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = rubVar.include_peers;
                            arrayList2 = mf7Var.h;
                        } else {
                            arrayList = rubVar.exclude_peers;
                            arrayList2 = mf7Var.i;
                        }
                        int size = arrayList.size();
                        int i19 = 0;
                        while (i19 < size) {
                            h4c h4cVar = arrayList.get(i19);
                            long j = h4cVar.user_id;
                            if (j == 0) {
                                long j2 = h4cVar.chat_id;
                                if (j2 == 0) {
                                    j2 = h4cVar.channel_id;
                                }
                                j = -j2;
                            }
                            i19 = emg.f(i19, 1, j, arrayList2);
                        }
                        i2++;
                    }
                }
            case 13:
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
                    yj5 yj5Var = yj5.w;
                    if (yj5Var.c()) {
                        yj5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.F0 != null) {
                            wj5 wj5Var = new wj5(fragmentContextView.getContext(), 1);
                            wj5Var.r(true);
                            wj5Var.d = 2300L;
                            wj5Var.a0 = true;
                            wj5Var.e = true;
                            wj5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                            wj5Var.y0 = -pm.M(6.0f);
                            fragmentContextView.E0 = wj5Var;
                            wj5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            if (eVar2 instanceof wu1) {
                                wj5Var.l(((wu1) eVar2).P, null);
                            }
                            wj5Var.v(rf6.M0(2131744687, null));
                            wj5Var.u0 = new pi(wj5Var, b2);
                            fragmentContextView.F0.addView(wj5Var, g2i.e(-1, ws7.f2, 55));
                            wj5Var.A(fragmentContextView.J, true);
                        }
                    }
                }
                fragmentContextView.G0 = currentTimeMillis;
                break;
            case 14:
                vs4 vs4Var = (vs4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = vs4Var.K.indexOf(s7Var.getFilter());
                if (vs4Var.N != indexOf) {
                    vs4Var.N = indexOf;
                    vs4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        yj4 filter = s7Var.getFilter();
                        vs4Var.g(filter);
                        us4 us4Var = vs4Var.M;
                        if (us4Var != null) {
                            ((rk3) us4Var).a(filter);
                            break;
                        }
                    } else {
                        s7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 15:
                j4h.u((Activity) this.b, ((gjd) this.c).url);
                break;
            case 16:
                gi giVar = (gi) this.b;
                sy0 sy0Var = (sy0) this.c;
                giVar.run();
                sy0Var.dismiss();
                break;
            case 17:
                ((af2) this.c).a(Long.valueOf(((yv4) this.b).d));
                break;
            case 18:
                nw4 nw4Var = (nw4) this.b;
                nw4Var.f((ur6) this.c, false);
                nw4Var.J.p();
                break;
            case 19:
                final yy4 yy4Var = (yy4) this.b;
                final p8 p8Var = (p8) this.c;
                if (yy4Var.d) {
                    if (!p8Var.a.U) {
                        p8Var.b(true);
                        String str2 = yy4Var.h;
                        yjf yjfVar2 = new yjf() { // from class: xy4
                            @Override // yjf
                            public final void a(Object obj) {
                                byte b6 = b4;
                                p8 p8Var2 = p8Var;
                                yy4 yy4Var2 = yy4Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        zy4 zy4Var = (zy4) yy4Var2;
                                        pm.i3(new lj4(zy4Var, (byte) 20), 200L);
                                        zy4Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        x3h.c((jxb) obj, yy4Var2.n, yy4Var2.c, new wy4(yy4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        yjf yjfVar3 = new yjf() { // from class: xy4
                            @Override // yjf
                            public final void a(Object obj) {
                                byte b6 = b3;
                                p8 p8Var2 = p8Var;
                                yy4 yy4Var2 = yy4Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        zy4 zy4Var = (zy4) yy4Var2;
                                        pm.i3(new lj4(zy4Var, (byte) 20), 200L);
                                        zy4Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        x3h.c((jxb) obj, yy4Var2.n, yy4Var2.c, new wy4(yy4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
                        mge mgeVar = new mge();
                        mgeVar.slug = str2;
                        connectionsManager.sendRequest(mgeVar, new xo0(yjfVar3, yjfVar2, b4), 2);
                        break;
                    }
                } else {
                    ((zy4) yy4Var).r.dismiss();
                    break;
                }
                break;
            case 20:
                h05 h05Var = (h05) this.b;
                String str3 = (String) this.c;
                xz4 xz4Var = (xz4) h05Var.a.b;
                xz4Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = xz4Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                xz4Var.y = str3;
                xz4Var.f();
                xz4Var.z = null;
                xz4Var.i(str3);
                pm.x1(xz4Var.m);
                xz4Var.g();
                break;
            case 21:
                h05 h05Var2 = (h05) this.b;
                e05 e05Var = (e05) this.c;
                ej4 ej4Var = h05Var2.a;
                long j3 = e05Var.a;
                xz4 xz4Var2 = (xz4) ej4Var.b;
                xz4Var2.x.a(j3);
                xz4Var2.j();
                pm.x1(xz4Var2.m);
                xz4Var2.g();
                g88 g88Var = xz4Var2.f;
                g88Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                uh9 uh9Var = (uh9) g88Var.b;
                uh9Var.O = null;
                kh9 kh9Var = uh9Var.d;
                kh9Var.w(null);
                kh9Var.u(arrayList5);
                uh9Var.D0();
                break;
            case 22:
                final i15 i15Var = (i15) this.b;
                final s8d s8dVar = (s8d) this.c;
                wx5 I = wx5.I(i15Var.c, i15Var.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, rf6.M0(2131745124, null), new Runnable() { // from class: b15
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        s8d s8dVar2 = s8dVar;
                        i15 i15Var2 = i15Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", s8dVar2.id);
                                wu1 wu1Var = new wu1(bundle);
                                e eVar3 = i15Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        uh0 uh0Var = new uh0();
                                        uh0Var.a = true;
                                        T.showAsSheet(wu1Var, uh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(wu1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", s8dVar2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = i15Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        uh0 uh0Var2 = new uh0();
                                        uh0Var2.a = true;
                                        T2.showAsSheet(profileActivity, uh0Var2);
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
                I.b(R.drawable.msg_openprofile, rf6.M0(2131747318, null), new Runnable() { // from class: b15
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b3;
                        s8d s8dVar2 = s8dVar;
                        i15 i15Var2 = i15Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", s8dVar2.id);
                                wu1 wu1Var = new wu1(bundle);
                                e eVar3 = i15Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        uh0 uh0Var = new uh0();
                                        uh0Var.a = true;
                                        T.showAsSheet(wu1Var, uh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(wu1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", s8dVar2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = i15Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        uh0 uh0Var2 = new uh0();
                                        uh0Var2.a = true;
                                        T2.showAsSheet(profileActivity, uh0Var2);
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
                I.Z(i15Var.m1.c1((View) view.getParent(), false));
                I.c0();
                break;
            case 23:
                k61 k61Var = (k61) this.b;
                ep7 ep7Var = (ep7) this.c;
                if (!k61Var.U) {
                    ep7Var.dismiss();
                    break;
                }
                break;
            case 24:
                x95 x95Var = (x95) this.b;
                no7 no7Var = (no7) this.c;
                if (!x95Var.m) {
                    no7Var.dismiss();
                    break;
                }
                break;
            case 25:
                bc5 bc5Var = (bc5) this.b;
                TextView textView2 = (TextView) this.c;
                rd5 rd5Var = (rd5) bc5Var.J;
                ed2 ed2Var = rd5Var.S2;
                if (ed2Var != null && ed2Var.w) {
                    rd5Var.x1(textView2);
                    break;
                }
                break;
            case 26:
                new ed5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 27:
                dc5 dc5Var = (dc5) this.b;
                rd5 rd5Var2 = (rd5) this.c;
                ed2 ed2Var2 = dc5Var.m0;
                if (ed2Var2 == null || !ed2Var2.b.rtmp_stream) {
                    we5.j0 = false;
                    rd5Var2.dismiss();
                    break;
                } else {
                    iv9.d(rd5Var2.a2);
                    break;
                }
                break;
            case 28:
                lh5 lh5Var = (lh5) this.b;
                ((ud2) this.c).run();
                lh5Var.dismiss();
                break;
            default:
                pv5 pv5Var = (pv5) this.b;
                d79 d79Var = (d79) this.c;
                if (!jl3.I4) {
                    jl3.I4 = true;
                    boolean o = ave.I.o();
                    boolean z5 = !o;
                    zue Q0 = !o ? ave.Q0("Night") : ave.Q0("Blue");
                    ave.o = 0;
                    ave.v1();
                    ave.x();
                    a79 a79Var = pv5Var.w;
                    a79Var.L(!o ? a79Var.e[0] - 1 : 0);
                    d79Var.d();
                    int[] iArr = {(d79Var.getMeasuredWidth() / 2) + r5, (d79Var.getMeasuredHeight() / 2) + r5};
                    d79Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    ws7.e().k(ws7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z5), d79Var);
                    d79Var.setContentDescription(rf6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
        }
    }
}
