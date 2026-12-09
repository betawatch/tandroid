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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tg3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x05f9  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ig9 U;
        glc glcVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 6;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                wg3 wg3Var = (wg3) this.b;
                bic bicVar = (bic) this.c;
                wg3Var.s2 = !wg3Var.s2;
                bicVar.O(true);
                break;
            case 1:
                nh3 nh3Var = (nh3) this.b;
                m81 m81Var = (m81) this.c;
                mh3 mh3Var = nh3Var.O1;
                w85[] w85VarArr = nh3Var.S1;
                for (w85 w85Var : w85VarArr) {
                    if (w85Var != null) {
                        boolean z = w85Var.b;
                    }
                }
                ri2 ri2Var = (ri2) view;
                int intValue = ((Integer) ri2Var.getTag()).intValue();
                w85 w85Var2 = w85VarArr[intValue];
                boolean z2 = w85Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    w85Var2.b = z3;
                    w85Var2.c = true;
                    z2 = z3;
                }
                ri2Var.c(z2, true);
                boolean z4 = w85VarArr[intValue].b;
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
                    nh3Var.V1.d();
                    nh3Var.R1.a(mh3Var.d(), true);
                    mh3Var.c(true);
                    break;
                } else {
                    m81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                nh3Var.V1.d();
                nh3Var.R1.a(mh3Var.d(), true);
                mh3Var.c(true);
            case 2:
                bm3 bm3Var = (bm3) this.b;
                ((wz5) this.c).v();
                bm3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((bm3) this.b).R3((de[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                bm3 bm3Var2 = (bm3) this.b;
                bm3Var2.K4((ArrayList) this.c, dv7.m1, false, false, null);
                bm3Var2.finishPreviewFragment();
                break;
            case 6:
                ((bm3) this.b).n4((wk0) this.c);
                break;
            case 7:
                an3 an3Var = (an3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (an3Var.getAlpha() > 0.5f && onClickListener != null) {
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
                y04 y04Var = (y04) this.b;
                bn bnVar = (bn) this.c;
                o8 o8Var = y04Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    y04Var.w1 = null;
                    SpannableString spannableString = new SpannableString(pa7.U(qm.e(y04Var.a, bnVar.getDocumentId())));
                    spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                    if (bm.g(spannableString)) {
                        new m41((FrameLayout) y04Var.b, y04Var.H0).i(kh6.M0(2131751142, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                s44 s44Var = (s44) this.b;
                fcb fcbVar = (fcb) this.c;
                a54 a54Var = s44Var.w;
                j24 j24Var = a54Var.E0;
                if (j24Var.indexOfChild(fcbVar) != -1 && (U = j24Var.U(fcbVar)) != null) {
                    if (U.b() == a54Var.g1) {
                        if (a54Var.i1 != null) {
                            b44 b44Var = a54Var.u1;
                            if (b44Var != null) {
                                b44Var.y(a54Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = xi7.s1(a54Var.d1).b4.edit();
                            String str = "group_hide_stickers_" + a54Var.K1.id;
                            TLRPC.StickerSet stickerSet = a54Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            a54Var.Y(false);
                            s44 s44Var2 = a54Var.z0;
                            if (s44Var2 != null) {
                                s44Var2.f();
                                break;
                            }
                        }
                    } else if (s44Var.h.get(U.b()) == a54Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(s44Var.c);
                        alertDialog$Builder.a.S = kh6.M0(2131752021, null);
                        alertDialog$Builder.a.U = kh6.M0(2131752022, null);
                        alertDialog$Builder.j(kh6.M0(2131752057, null), new nw3(s44Var, b));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        de deVar = alertDialog$Builder.a;
                        deVar.show();
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            lxb.X(textView, nwb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((bc4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                fd4 fd4Var = (fd4) this.b;
                bd4 bd4Var = (bd4) this.c;
                fd4.P = view;
                dd4 dd4Var = fd4Var.L;
                if (dd4Var != null && (glcVar = dd4Var.k) != null) {
                    glcVar.a(bd4Var.a);
                    break;
                }
                break;
            case 13:
                uk4 uk4Var = (uk4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((vk4) this.c).getSuggestedFilter();
                di7 di7Var = new di7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                di7Var.b = tL_textWithEntities.text;
                di7Var.c = tL_textWithEntities.entities;
                di7Var.a = 2;
                while (uk4Var.e.getMessagesController().L0.get(di7Var.a) != null) {
                    di7Var.a++;
                }
                di7Var.f = uk4Var.e.getMessagesController().T0().size();
                di7Var.d = -1;
                di7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = di7Var.g;
                            int i4 = xi7.w5;
                            di7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = di7Var.g;
                            int i6 = xi7.w5;
                            di7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = di7Var.g;
                            int i8 = xi7.w5;
                            di7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = di7Var.g;
                            int i10 = xi7.w5;
                            di7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = di7Var.g;
                            int i12 = xi7.w5;
                            di7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = di7Var.g;
                            int i14 = xi7.w5;
                            di7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = di7Var.g;
                            int i16 = xi7.w5;
                            di7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = di7Var.g;
                            int i18 = xi7.w5;
                            di7Var.g = i17 | 32;
                        }
                        zi4.z0(di7Var, di7Var.g, di7Var.b, di7Var.c, di7Var.n, di7Var.m, di7Var.h, di7Var.i, di7Var.j, true, true, true, true, true, uk4Var.e, new di4(uk4Var, suggestedFilter, b));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = di7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = di7Var.i;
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
                            i19 = i8f.c(i19, 1, j, arrayList2);
                        }
                        i2++;
                    }
                }
            case 14:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = (float[]) this.c;
                float[] fArr2 = FragmentContextView.W0;
                float A = MediaController.z().A(fragmentContextView.W);
                int i20 = 0;
                while (true) {
                    if (i20 >= 3) {
                        i20 = -1;
                    } else if (A - 0.1f > fArr[i20]) {
                        i20++;
                    }
                }
                int i21 = i20 + 1;
                if (i21 >= 3) {
                    i21 = 0;
                }
                float f = fArr[i21];
                MediaController.z().o0(fragmentContextView.W, f);
                fragmentContextView.l(A, f, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (fragmentContextView.B0 == null && currentTimeMillis - fragmentContextView.D0 > 300) {
                    am5 am5Var = am5.w;
                    if (am5Var.c()) {
                        am5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            yl5 yl5Var = new yl5(fragmentContextView.getContext(), 1);
                            yl5Var.q(true);
                            yl5Var.d = 2300L;
                            yl5Var.U = true;
                            yl5Var.e = true;
                            yl5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            yl5Var.v0 = -bm.M(6.0f);
                            fragmentContextView.B0 = yl5Var;
                            yl5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            if (eVar2 instanceof kw1) {
                                yl5Var.l(((kw1) eVar2).L);
                            }
                            yl5Var.u(kh6.M0(2131744859, null));
                            yl5Var.r0 = new oh(yl5Var, b2);
                            fragmentContextView.C0.addView(yl5Var, k1f.e(-1, dv7.f2, 55));
                            yl5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 15:
                bu4 bu4Var = (bu4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = bu4Var.H.indexOf(s7Var.getFilter());
                if (bu4Var.K != indexOf) {
                    bu4Var.K = indexOf;
                    bu4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        bl4 filter = s7Var.getFilter();
                        bu4Var.g(filter);
                        au4 au4Var = bu4Var.J;
                        if (au4Var != null) {
                            ((fl3) au4Var).a(filter);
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
                ((sg2) this.c).a(Long.valueOf(((ww4) this.b).d));
                break;
            case 19:
                mx4 mx4Var = (mx4) this.b;
                mx4Var.f((xt6) this.c, false);
                mx4Var.G.p();
                break;
            case 20:
                final tz4 tz4Var = (tz4) this.b;
                final p8 p8Var = (p8) this.c;
                if (tz4Var.d) {
                    if (!p8Var.a.R) {
                        p8Var.b(true);
                        String str2 = tz4Var.h;
                        glc glcVar2 = new glc() { // from class: sz4
                            @Override // glc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                p8 p8Var2 = p8Var;
                                tz4 tz4Var2 = tz4Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        uz4 uz4Var = (uz4) tz4Var2;
                                        bm.g3(new ok4(uz4Var, (byte) 18), 200L);
                                        uz4Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        go0.c((TLRPC.TL_error) obj, tz4Var2.n, tz4Var2.c, new rz4(tz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        glc glcVar3 = new glc() { // from class: sz4
                            @Override // glc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                p8 p8Var2 = p8Var;
                                tz4 tz4Var2 = tz4Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        uz4 uz4Var = (uz4) tz4Var2;
                                        bm.g3(new ok4(uz4Var, (byte) 18), 200L);
                                        uz4Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        go0.c((TLRPC.TL_error) obj, tz4Var2.n, tz4Var2.c, new rz4(tz4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(njc.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new po0(glcVar3, glcVar2, b4), 2);
                        break;
                    }
                } else {
                    ((uz4) tz4Var).r.dismiss();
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
                bm.w1(q05Var.m);
                q05Var.g();
                break;
            case 22:
                b15 b15Var2 = (b15) this.b;
                x05 x05Var = (x05) this.c;
                tm4 tm4Var = b15Var2.a;
                long j3 = x05Var.a;
                q05 q05Var2 = (q05) tm4Var.b;
                q05Var2.x.a(j3);
                q05Var2.j();
                bm.w1(q05Var2.m);
                q05Var2.g();
                lk9 lk9Var = q05Var2.f;
                lk9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                jl9 jl9Var = lk9Var.a;
                jl9Var.M = null;
                al9 al9Var = jl9Var.d;
                al9Var.w(null);
                al9Var.u(arrayList5);
                jl9Var.w0();
                break;
            case 23:
                final d25 d25Var = (d25) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                wz5 I = wz5.I(d25Var.c, d25Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, kh6.M0(2131745265, null), new Runnable() { // from class: u15
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        d25 d25Var2 = d25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                kw1 kw1Var = new kw1(bundle);
                                e eVar3 = d25Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        jh0 jh0Var = new jh0();
                                        jh0Var.a = true;
                                        S.showAsSheet(kw1Var, jh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(kw1Var);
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
                                        jh0 jh0Var2 = new jh0();
                                        jh0Var2.a = true;
                                        S2.showAsSheet(profileActivity, jh0Var2);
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
                I.b(R.drawable.msg_openprofile, kh6.M0(2131747452, null), new Runnable() { // from class: u15
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        d25 d25Var2 = d25Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                kw1 kw1Var = new kw1(bundle);
                                e eVar3 = d25Var2.n1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        jh0 jh0Var = new jh0();
                                        jh0Var.a = true;
                                        S.showAsSheet(kw1Var, jh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(kw1Var);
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
                                        jh0 jh0Var2 = new jh0();
                                        jh0Var2.a = true;
                                        S2.showAsSheet(profileActivity, jh0Var2);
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
                lr7 lr7Var = (lr7) this.c;
                if (!l61Var.R) {
                    lr7Var.dismiss();
                    break;
                }
                break;
            case 25:
                ia5 ia5Var = (ia5) this.b;
                uq7 uq7Var = (uq7) this.c;
                if (!ia5Var.m) {
                    uq7Var.dismiss();
                    break;
                }
                break;
            case 26:
                kc5 kc5Var = (kc5) this.b;
                TextView textView2 = (TextView) this.c;
                xe5 xe5Var = kc5Var.F;
                ue2 ue2Var = xe5Var.P2;
                if (ue2Var != null && ue2Var.w) {
                    xe5Var.w1(textView2);
                    break;
                }
                break;
            case 27:
                new ke5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                tc5 tc5Var = (tc5) this.b;
                xe5 xe5Var2 = (xe5) this.c;
                ue2 ue2Var2 = tc5Var.j0;
                if (ue2Var2 == null || !ue2Var2.b.rtmp_stream) {
                    fg5.g0 = false;
                    xe5Var2.dismiss();
                    break;
                } else {
                    hz9.e(xe5Var2.X1);
                    break;
                }
            default:
                kj5 kj5Var = (kj5) this.b;
                ((hf2) this.c).run();
                kj5Var.dismiss();
                break;
        }
    }
}
