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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sf3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x068b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        z89 W;
        xjf xjfVar;
        ArrayList<r2c> arrayList;
        ArrayList arrayList2;
        byte b = 7;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                vf3 vf3Var = (vf3) this.b;
                f81 f81Var = (f81) this.c;
                uf3 uf3Var = vf3Var.R1;
                o65[] o65VarArr = vf3Var.V1;
                for (o65 o65Var : o65VarArr) {
                    if (o65Var != null) {
                        boolean z = o65Var.b;
                    }
                }
                gg2 gg2Var = (gg2) view;
                int intValue = ((Integer) gg2Var.getTag()).intValue();
                o65 o65Var2 = o65VarArr[intValue];
                boolean z2 = o65Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    o65Var2.b = z3;
                    o65Var2.c = true;
                    z2 = z3;
                }
                gg2Var.c(z2, true);
                boolean z4 = o65VarArr[intValue].b;
                ArrayList arrayList4 = f81Var.d;
                HashSet hashSet = f81Var.j;
                if (intValue == 0) {
                    f81Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = f81Var.e;
                        f81Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = f81Var.f;
                        f81Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = f81Var.g;
                        f81Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = f81Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((e81) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((e81) arrayList3.get(i));
                                        f81Var.g((e81) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    f81Var.g((e81) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    vf3Var.Y1.d();
                    vf3Var.U1.a(uf3Var.d(), true);
                    uf3Var.c(true);
                    break;
                } else {
                    f81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                vf3Var.Y1.d();
                vf3Var.U1.a(uf3Var.d(), true);
                uf3Var.c(true);
            case 1:
                dk3 dk3Var = (dk3) this.b;
                ((uv5) this.c).v();
                dk3Var.presentFragment(new ProxyListActivity());
                break;
            case 2:
                ((dk3) this.b).Z3((bf[]) this.c);
                break;
            case 3:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 4:
                dk3 dk3Var2 = (dk3) this.b;
                dk3Var2.S4((ArrayList) this.c, jq7.m1, false, false, null);
                dk3Var2.finishPreviewFragment();
                break;
            case 5:
                ((dk3) this.b).v4((m7g) this.c);
                break;
            case 6:
                bl3 bl3Var = (bl3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (bl3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 7:
                r71 r71Var = (r71) this.b;
                e eVar = (e) this.c;
                r71Var.dismiss();
                eVar.presentFragment(new b81());
                break;
            case 8:
                wy3 wy3Var = (wy3) this.b;
                pn pnVar = (pn) this.c;
                o8 o8Var = wy3Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    wy3Var.z1 = null;
                    SpannableString spannableString = new SpannableString(n57.V(en.e(wy3Var.a, pnVar.getDocumentId())));
                    spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                    if (pm.g(spannableString)) {
                        new d41((FrameLayout) wy3Var.b, wy3Var.K0).i(md6.M0(2131751107, null)).j();
                        break;
                    }
                }
                break;
            case 9:
                w14 w14Var = (w14) this.b;
                n1b n1bVar = (n1b) this.c;
                d24 d24Var = w14Var.w;
                a04 a04Var = d24Var.H0;
                if (a04Var.indexOfChild(n1bVar) != -1 && (W = a04Var.W(n1bVar)) != null) {
                    if (W.b() == d24Var.j1) {
                        if (d24Var.l1 != null) {
                            i14 i14Var = d24Var.x1;
                            if (i14Var != null) {
                                i14Var.H2(d24Var.N1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = rd7.w1(d24Var.g1).e4.edit();
                            String str = "group_hide_stickers_" + d24Var.N1.id;
                            uzc uzcVar = d24Var.N1.stickerset;
                            edit.putLong(str, uzcVar != null ? uzcVar.id : 0L).apply();
                            d24Var.X(false);
                            w14 w14Var2 = d24Var.C0;
                            if (w14Var2 != null) {
                                w14Var2.f();
                                break;
                            }
                        }
                    } else if (w14Var.h.get(W.b()) == d24Var.n1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w14Var.c);
                        alertDialog$Builder.a.V = md6.M0(2131751986, null);
                        alertDialog$Builder.a.X = md6.M0(2131751987, null);
                        alertDialog$Builder.j(md6.M0(2131752022, null), new ur3(w14Var, b));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.show();
                        TextView textView = (TextView) bfVar.d(-1);
                        if (textView != null) {
                            fwe.X(textView, eve.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 10:
                ((q94) this.b).c.a(Integer.valueOf(((gjd) this.c).id));
                break;
            case 11:
                ta4 ta4Var = (ta4) this.b;
                pa4 pa4Var = (pa4) this.c;
                ta4.S = view;
                ra4 ra4Var = ta4Var.O;
                if (ra4Var != null && (xjfVar = ra4Var.k) != null) {
                    xjfVar.a(pa4Var.a);
                    break;
                }
                break;
            case 12:
                z71 z71Var = (z71) this.b;
                mrb suggestedFilter = ((yh4) this.c).getSuggestedFilter();
                xc7 xc7Var = new xc7();
                h1d h1dVar = suggestedFilter.filter.title;
                xc7Var.b = h1dVar.text;
                xc7Var.c = h1dVar.entities;
                xc7Var.a = 2;
                while (((FiltersSetupActivity) z71Var.f).getMessagesController().O0.get(xc7Var.a) != null) {
                    xc7Var.a++;
                }
                xc7Var.f = ((FiltersSetupActivity) z71Var.f).getMessagesController().V0().size();
                xc7Var.d = -1;
                xc7Var.e = -1;
                int i2 = 0;
                while (true) {
                    lrb lrbVar = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (lrbVar.groups) {
                            int i3 = xc7Var.g;
                            int i4 = rd7.A5;
                            xc7Var.g = i3 | 4;
                        }
                        if (lrbVar.bots) {
                            int i5 = xc7Var.g;
                            int i6 = rd7.A5;
                            xc7Var.g = i5 | 16;
                        }
                        if (lrbVar.contacts) {
                            int i7 = xc7Var.g;
                            int i8 = rd7.A5;
                            xc7Var.g = i7 | 1;
                        }
                        if (lrbVar.non_contacts) {
                            int i9 = xc7Var.g;
                            int i10 = rd7.A5;
                            xc7Var.g = i9 | 2;
                        }
                        byte b5 = 8;
                        if (lrbVar.broadcasts) {
                            int i11 = xc7Var.g;
                            int i12 = rd7.A5;
                            xc7Var.g = i11 | 8;
                        }
                        if (lrbVar.exclude_archived) {
                            int i13 = xc7Var.g;
                            int i14 = rd7.A5;
                            xc7Var.g = i13 | 128;
                        }
                        if (lrbVar.exclude_read) {
                            int i15 = xc7Var.g;
                            int i16 = rd7.A5;
                            xc7Var.g = i15 | 64;
                        }
                        if (lrbVar.exclude_muted) {
                            int i17 = xc7Var.g;
                            int i18 = rd7.A5;
                            xc7Var.g = i17 | 32;
                        }
                        fg4.H0(xc7Var, xc7Var.g, xc7Var.b, xc7Var.c, xc7Var.n, xc7Var.m, xc7Var.h, xc7Var.i, xc7Var.j, true, true, true, true, true, (FiltersSetupActivity) z71Var.f, new of4(z71Var, suggestedFilter, b5));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = lrbVar.include_peers;
                            arrayList2 = xc7Var.h;
                        } else {
                            arrayList = lrbVar.exclude_peers;
                            arrayList2 = xc7Var.i;
                        }
                        int size = arrayList.size();
                        int i19 = 0;
                        while (i19 < size) {
                            r2c r2cVar = arrayList.get(i19);
                            long j = r2cVar.user_id;
                            if (j == 0) {
                                long j2 = r2cVar.chat_id;
                                if (j2 == 0) {
                                    j2 = r2cVar.channel_id;
                                }
                                j = -j2;
                            }
                            i19 = zlg.f(i19, 1, j, arrayList2);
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
                    ai5 ai5Var = ai5.w;
                    if (ai5Var.c()) {
                        ai5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.F0 != null) {
                            yh5 yh5Var = new yh5(fragmentContextView.getContext(), 1);
                            yh5Var.r(true);
                            yh5Var.d = 2300L;
                            yh5Var.a0 = true;
                            yh5Var.e = true;
                            yh5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                            yh5Var.y0 = -pm.M(6.0f);
                            fragmentContextView.E0 = yh5Var;
                            yh5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            if (eVar2 instanceof ku1) {
                                yh5Var.l(((ku1) eVar2).P, null);
                            }
                            yh5Var.v(md6.M0(2131744686, null));
                            yh5Var.u0 = new qi(yh5Var, b2);
                            fragmentContextView.F0.addView(yh5Var, f2i.e(-1, jq7.f2, 55));
                            yh5Var.A(fragmentContextView.J, true);
                        }
                    }
                }
                fragmentContextView.G0 = currentTimeMillis;
                break;
            case 14:
                br4 br4Var = (br4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = br4Var.K.indexOf(s7Var.getFilter());
                if (br4Var.N != indexOf) {
                    br4Var.N = indexOf;
                    br4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        ei4 filter = s7Var.getFilter();
                        br4Var.g(filter);
                        ar4 ar4Var = br4Var.M;
                        if (ar4Var != null) {
                            ((lj3) ar4Var).a(filter);
                            break;
                        }
                    } else {
                        s7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 15:
                i4h.u((Activity) this.b, ((kjd) this.c).url);
                break;
            case 16:
                hi hiVar = (hi) this.b;
                ny0 ny0Var = (ny0) this.c;
                hiVar.run();
                ny0Var.dismiss();
                break;
            case 17:
                ((fe2) this.c).a(Long.valueOf(((eu4) this.b).d));
                break;
            case 18:
                tu4 tu4Var = (tu4) this.b;
                tu4Var.f((mp6) this.c, false);
                tu4Var.J.p();
                break;
            case 19:
                final ex4 ex4Var = (ex4) this.b;
                final p8 p8Var = (p8) this.c;
                if (ex4Var.d) {
                    if (!p8Var.a.U) {
                        p8Var.b(true);
                        String str2 = ex4Var.h;
                        xjf xjfVar2 = new xjf() { // from class: dx4
                            @Override // xjf
                            public final void a(Object obj) {
                                byte b6 = b4;
                                p8 p8Var2 = p8Var;
                                ex4 ex4Var2 = ex4Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        pm.i3(new cx4(ex4Var2, (byte) 2), 200L);
                                        ex4Var2.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        q3h.c((bvb) obj, ex4Var2.n, ex4Var2.c, new cx4(ex4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        xjf xjfVar3 = new xjf() { // from class: dx4
                            @Override // xjf
                            public final void a(Object obj) {
                                byte b6 = b3;
                                p8 p8Var2 = p8Var;
                                ex4 ex4Var2 = ex4Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        pm.i3(new cx4(ex4Var2, (byte) 2), 200L);
                                        ex4Var2.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        q3h.c((bvb) obj, ex4Var2.n, ex4Var2.c, new cx4(ex4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
                        uge ugeVar = new uge();
                        ugeVar.slug = str2;
                        connectionsManager.sendRequest(ugeVar, new uo0(xjfVar3, xjfVar2, b4), 2);
                        break;
                    }
                } else {
                    ex4Var.r.dismiss();
                    break;
                }
                break;
            case 20:
                my4 my4Var = (my4) this.b;
                String str3 = (String) this.c;
                cy4 cy4Var = (cy4) my4Var.a.b;
                cy4Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = cy4Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                cy4Var.y = str3;
                cy4Var.f();
                cy4Var.z = null;
                cy4Var.i(str3);
                pm.x1(cy4Var.m);
                cy4Var.g();
                break;
            case 21:
                my4 my4Var2 = (my4) this.b;
                jy4 jy4Var = (jy4) this.c;
                se3 se3Var = my4Var2.a;
                long j3 = jy4Var.a;
                cy4 cy4Var2 = (cy4) se3Var.b;
                cy4Var2.x.a(j3);
                cy4Var2.j();
                pm.x1(cy4Var2.m);
                cy4Var2.g();
                i88 i88Var = cy4Var2.f;
                i88Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                zd9 zd9Var = (zd9) i88Var.b;
                zd9Var.O = null;
                pd9 pd9Var = zd9Var.d;
                pd9Var.w(null);
                pd9Var.u(arrayList5);
                zd9Var.E0();
                break;
            case 22:
                final mz4 mz4Var = (mz4) this.b;
                final w8d w8dVar = (w8d) this.c;
                uv5 I = uv5.I(mz4Var.c, mz4Var.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, md6.M0(2131745124, null), new Runnable() { // from class: fz4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        w8d w8dVar2 = w8dVar;
                        mz4 mz4Var2 = mz4Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", w8dVar2.id);
                                ku1 ku1Var = new ku1(bundle);
                                e eVar3 = mz4Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        th0 th0Var = new th0();
                                        th0Var.a = true;
                                        T.showAsSheet(ku1Var, th0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(ku1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", w8dVar2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = mz4Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        th0 th0Var2 = new th0();
                                        th0Var2.a = true;
                                        T2.showAsSheet(profileActivity, th0Var2);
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
                I.b(R.drawable.msg_openprofile, md6.M0(2131747318, null), new Runnable() { // from class: fz4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b3;
                        w8d w8dVar2 = w8dVar;
                        mz4 mz4Var2 = mz4Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", w8dVar2.id);
                                ku1 ku1Var = new ku1(bundle);
                                e eVar3 = mz4Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        th0 th0Var = new th0();
                                        th0Var.a = true;
                                        T.showAsSheet(ku1Var, th0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(ku1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", w8dVar2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = mz4Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        th0 th0Var2 = new th0();
                                        th0Var2.a = true;
                                        T2.showAsSheet(profileActivity, th0Var2);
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
                I.Z(mz4Var.m1.c1((View) view.getParent(), false));
                I.c0();
                break;
            case 23:
                e61 e61Var = (e61) this.b;
                qm7 qm7Var = (qm7) this.c;
                if (!e61Var.U) {
                    qm7Var.dismiss();
                    break;
                }
                break;
            case 24:
                b85 b85Var = (b85) this.b;
                zl7 zl7Var = (zl7) this.c;
                if (!b85Var.m) {
                    zl7Var.dismiss();
                    break;
                }
                break;
            case 25:
                fa5 fa5Var = (fa5) this.b;
                TextView textView2 = (TextView) this.c;
                vb5 vb5Var = (vb5) fa5Var.J;
                jc2 jc2Var = vb5Var.S2;
                if (jc2Var != null && jc2Var.w) {
                    vb5Var.x1(textView2);
                    break;
                }
                break;
            case 26:
                new ib5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 27:
                ha5 ha5Var = (ha5) this.b;
                vb5 vb5Var2 = (vb5) this.c;
                jc2 jc2Var2 = ha5Var.m0;
                if (jc2Var2 == null || !jc2Var2.b.rtmp_stream) {
                    ad5.j0 = false;
                    vb5Var2.dismiss();
                    break;
                } else {
                    ar9.e(vb5Var2.a2);
                    break;
                }
                break;
            case 28:
                pf5 pf5Var = (pf5) this.b;
                ((zc2) this.c).run();
                pf5Var.dismiss();
                break;
            default:
                qt5 qt5Var = (qt5) this.b;
                p39 p39Var = (p39) this.c;
                if (!dk3.I4) {
                    dk3.I4 = true;
                    boolean o = eve.I.o();
                    boolean z5 = !o;
                    dve Q0 = !o ? eve.Q0("Night") : eve.Q0("Blue");
                    eve.o = 0;
                    eve.v1();
                    eve.x();
                    n39 n39Var = qt5Var.w;
                    n39Var.L(!o ? n39Var.e[0] - 1 : 0);
                    p39Var.d();
                    int[] iArr = {(p39Var.getMeasuredWidth() / 2) + r5, (p39Var.getMeasuredHeight() / 2) + r5};
                    p39Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    jq7.e().k(jq7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z5), p39Var);
                    p39Var.setContentDescription(md6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
        }
    }
}
