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
import org.telegram.tlgen.TLMethod_payments_applyGiftCode;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bh3(Object obj, Object obj2, byte b) {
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
        cj9 W;
        cqc cqcVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 4;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                eh3 eh3Var = (eh3) this.b;
                jmc jmcVar = (jmc) this.c;
                eh3Var.s2 = !eh3Var.s2;
                jmcVar.O(true);
                break;
            case 1:
                wh3 wh3Var = (wh3) this.b;
                m81 m81Var = (m81) this.c;
                vh3 vh3Var = wh3Var.O1;
                x95[] x95VarArr = wh3Var.S1;
                for (x95 x95Var : x95VarArr) {
                    if (x95Var != null) {
                        boolean z = x95Var.b;
                    }
                }
                dj2 dj2Var = (dj2) view;
                int intValue = ((Integer) dj2Var.getTag()).intValue();
                x95 x95Var2 = x95VarArr[intValue];
                boolean z2 = x95Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    x95Var2.b = z3;
                    x95Var2.c = true;
                    z2 = z3;
                }
                dj2Var.c(z2, true);
                boolean z4 = x95VarArr[intValue].b;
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
                    wh3Var.V1.d();
                    wh3Var.R1.a(vh3Var.d(), true);
                    vh3Var.c(true);
                    break;
                } else {
                    m81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                wh3Var.V1.d();
                wh3Var.R1.a(vh3Var.d(), true);
                vh3Var.c(true);
            case 2:
                om3 om3Var = (om3) this.b;
                ((g16) this.c).v();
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
                om3Var2.L4((ArrayList) this.c, xw7.m1, false, false, null);
                om3Var2.finishPreviewFragment();
                break;
            case 6:
                ((om3) this.b).o4((wk0) this.c);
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
                z71 z71Var = (z71) this.b;
                e eVar = (e) this.c;
                z71Var.dismiss();
                eVar.presentFragment(new i81());
                break;
            case 9:
                l14 l14Var = (l14) this.b;
                bn bnVar = (bn) this.c;
                o8 o8Var = l14Var.w1;
                if (o8Var != null) {
                    o8Var.d(true);
                    l14Var.w1 = null;
                    SpannableString spannableString = new SpannableString(fc7.V(qm.e(l14Var.a, bnVar.getDocumentId())));
                    spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                    if (bm.g(spannableString)) {
                        new j41((FrameLayout) l14Var.b, l14Var.H0).i(wi6.M0(2131751140, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                f54 f54Var = (f54) this.b;
                pfb pfbVar = (pfb) this.c;
                n54 n54Var = f54Var.w;
                w24 w24Var = n54Var.E0;
                if (w24Var.indexOfChild(pfbVar) != -1 && (W = w24Var.W(pfbVar)) != null) {
                    if (W.b() == n54Var.g1) {
                        if (n54Var.i1 != null) {
                            o44 o44Var = n54Var.u1;
                            if (o44Var != null) {
                                o44Var.y(n54Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = pk7.u1(n54Var.d1).b4.edit();
                            String str = "group_hide_stickers_" + n54Var.K1.id;
                            TLRPC.StickerSet stickerSet = n54Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            n54Var.X(false);
                            f54 f54Var2 = n54Var.z0;
                            if (f54Var2 != null) {
                                f54Var2.f();
                                break;
                            }
                        }
                    } else if (f54Var.h.get(W.b()) == n54Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(f54Var.c);
                        alertDialog$Builder.a.S = wi6.M0(2131752019, null);
                        alertDialog$Builder.a.U = wi6.M0(2131752020, null);
                        alertDialog$Builder.j(wi6.M0(2131752055, null), new dx3(f54Var, (byte) 6));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        de deVar = alertDialog$Builder.a;
                        deVar.show();
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            r1c.X(textView, p0c.k7, null);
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
                if (qd4Var != null && (cqcVar = qd4Var.k) != null) {
                    cqcVar.a(od4Var.a);
                    break;
                }
                break;
            case 13:
                fl4 fl4Var = (fl4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((gl4) this.c).getSuggestedFilter();
                vj7 vj7Var = new vj7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                vj7Var.b = tL_textWithEntities.text;
                vj7Var.c = tL_textWithEntities.entities;
                vj7Var.a = 2;
                while (fl4Var.e.getMessagesController().L0.get(vj7Var.a) != null) {
                    vj7Var.a++;
                }
                vj7Var.f = fl4Var.e.getMessagesController().T0().size();
                vj7Var.d = -1;
                vj7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = vj7Var.g;
                            int i4 = pk7.w5;
                            vj7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = vj7Var.g;
                            int i6 = pk7.w5;
                            vj7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = vj7Var.g;
                            int i8 = pk7.w5;
                            vj7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = vj7Var.g;
                            int i10 = pk7.w5;
                            vj7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = vj7Var.g;
                            int i12 = pk7.w5;
                            vj7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = vj7Var.g;
                            int i14 = pk7.w5;
                            vj7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = vj7Var.g;
                            int i16 = pk7.w5;
                            vj7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = vj7Var.g;
                            int i18 = pk7.w5;
                            vj7Var.g = i17 | 32;
                        }
                        kj4.A0(vj7Var, vj7Var.g, vj7Var.b, vj7Var.c, vj7Var.n, vj7Var.m, vj7Var.h, vj7Var.i, vj7Var.j, true, true, true, true, true, fl4Var.e, new pi4(fl4Var, suggestedFilter, b));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = vj7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = vj7Var.i;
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
                            i19 = pdf.c(i19, 1, j, arrayList2);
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
                    kn5 kn5Var = kn5.w;
                    if (kn5Var.c()) {
                        kn5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            in5 in5Var = new in5(fragmentContextView.getContext(), 1);
                            in5Var.q(true);
                            in5Var.d = 2300L;
                            in5Var.U = true;
                            in5Var.e = true;
                            in5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            in5Var.v0 = -bm.M(6.0f);
                            fragmentContextView.B0 = in5Var;
                            in5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            if (eVar2 instanceof zv1) {
                                in5Var.l(((zv1) eVar2).M);
                            }
                            in5Var.u(wi6.M0(2131744750, null));
                            in5Var.r0 = new oh(in5Var, b2);
                            fragmentContextView.C0.addView(in5Var, o6f.e(-1, xw7.f2, 55));
                            in5Var.z(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 15:
                ou4 ou4Var = (ou4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = ou4Var.H.indexOf(s7Var.getFilter());
                if (ou4Var.K != indexOf) {
                    ou4Var.K = indexOf;
                    ou4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        ml4 filter = s7Var.getFilter();
                        ou4Var.g(filter);
                        nu4 nu4Var = ou4Var.J;
                        if (nu4Var != null) {
                            ((rl3) nu4Var).a(filter);
                            break;
                        }
                    } else {
                        s7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                s11.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 17:
                fh fhVar = (fh) this.b;
                ry0 ry0Var = (ry0) this.c;
                fhVar.run();
                ry0Var.dismiss();
                break;
            case 18:
                ((ah2) this.c).a(Long.valueOf(((rx4) this.b).d));
                break;
            case 19:
                hy4 hy4Var = (hy4) this.b;
                hy4Var.f((mv6) this.c, false);
                hy4Var.G.p();
                break;
            case 20:
                final s05 s05Var = (s05) this.b;
                final p8 p8Var = (p8) this.c;
                if (s05Var.d) {
                    if (!p8Var.a.R) {
                        p8Var.b(true);
                        String str2 = s05Var.h;
                        cqc cqcVar2 = new cqc() { // from class: r05
                            @Override // cqc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                p8 p8Var2 = p8Var;
                                s05 s05Var2 = s05Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        t05 t05Var = (t05) s05Var2;
                                        bm.h3(new mn4(t05Var, (byte) 16), 200L);
                                        t05Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        fo0.c((TLRPC.TL_error) obj, s05Var2.n, s05Var2.c, new q05(s05Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        cqc cqcVar3 = new cqc() { // from class: r05
                            @Override // cqc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                p8 p8Var2 = p8Var;
                                s05 s05Var2 = s05Var;
                                switch (b5) {
                                    case 0:
                                        p8Var2.b(false);
                                        t05 t05Var = (t05) s05Var2;
                                        bm.h3(new mn4(t05Var, (byte) 16), 200L);
                                        t05Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        fo0.c((TLRPC.TL_error) obj, s05Var2.n, s05Var2.c, new q05(s05Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
                        TLMethod_payments_applyGiftCode tLMethod_payments_applyGiftCode = new TLMethod_payments_applyGiftCode();
                        tLMethod_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tLMethod_payments_applyGiftCode, new oo0(cqcVar3, cqcVar2, b4), 2);
                        break;
                    }
                } else {
                    ((t05) s05Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                c25 c25Var = (c25) this.b;
                String str3 = (String) this.c;
                s15 s15Var = (s15) c25Var.a.b;
                s15Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = s15Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                s15Var.y = str3;
                s15Var.f();
                s15Var.z = null;
                s15Var.i(str3);
                bm.x1(s15Var.m);
                s15Var.g();
                break;
            case 22:
                c25 c25Var2 = (c25) this.b;
                z15 z15Var = (z15) this.c;
                en4 en4Var = c25Var2.a;
                long j3 = z15Var.a;
                s15 s15Var2 = (s15) en4Var.b;
                s15Var2.x.r(j3);
                s15Var2.j();
                bm.x1(s15Var2.m);
                s15Var2.g();
                fn9 fn9Var = s15Var2.f;
                fn9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                ho9 ho9Var = fn9Var.a;
                ho9Var.M = null;
                ho9Var.O = null;
                wn9 wn9Var = ho9Var.d;
                wn9Var.v(null);
                wn9Var.t(arrayList5);
                ho9Var.E0();
                break;
            case 23:
                final e35 e35Var = (e35) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                g16 I = g16.I(e35Var.c, e35Var.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, wi6.M0(2131745185, null), new Runnable() { // from class: w25
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        e35 e35Var2 = e35Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                zv1 zv1Var = new zv1(bundle);
                                e eVar3 = e35Var2.n1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        T.showAsSheet(zv1Var, kh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(zv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = e35Var2.n1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        kh0 kh0Var2 = new kh0();
                                        kh0Var2.a = true;
                                        T2.showAsSheet(profileActivity, kh0Var2);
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
                I.b(R.drawable.msg_openprofile, wi6.M0(2131747379, null), new Runnable() { // from class: w25
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        e35 e35Var2 = e35Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                zv1 zv1Var = new zv1(bundle);
                                e eVar3 = e35Var2.n1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        T.showAsSheet(zv1Var, kh0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(zv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = e35Var2.n1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        kh0 kh0Var2 = new kh0();
                                        kh0Var2.a = true;
                                        T2.showAsSheet(profileActivity, kh0Var2);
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
                I.Z(e35Var.j1.c1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                l61 l61Var = (l61) this.b;
                ct7 ct7Var = (ct7) this.c;
                if (!l61Var.R) {
                    ct7Var.dismiss();
                    break;
                }
                break;
            case 25:
                lb5 lb5Var = (lb5) this.b;
                ls7 ls7Var = (ls7) this.c;
                if (!lb5Var.m) {
                    ls7Var.dismiss();
                    break;
                }
                break;
            case 26:
                ud5 ud5Var = (ud5) this.b;
                TextView textView2 = (TextView) this.c;
                jg5 jg5Var = ud5Var.F;
                ze2 ze2Var = jg5Var.P2;
                if (ze2Var != null && ze2Var.w) {
                    jg5Var.x1(textView2);
                    break;
                }
                break;
            case 27:
                new wf5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                de5 de5Var = (de5) this.b;
                jg5 jg5Var2 = (jg5) this.c;
                ze2 ze2Var2 = de5Var.j0;
                if (ze2Var2 == null || !ze2Var2.b.rtmp_stream) {
                    qh5.g0 = false;
                    jg5Var2.dismiss();
                    break;
                } else {
                    c2a.f(jg5Var2.X1);
                    break;
                }
            default:
                uk5 uk5Var = (uk5) this.b;
                ((pf2) this.c).run();
                uk5Var.dismiss();
                break;
        }
    }
}
