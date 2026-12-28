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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uh3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x05fe  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        kg9 W;
        d8f d8fVar;
        ArrayList<p5c> arrayList;
        ArrayList arrayList2;
        byte b = 7;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                xh3 xh3Var = (xh3) this.b;
                o4f o4fVar = (o4f) this.c;
                xh3Var.v2 = !xh3Var.v2;
                o4fVar.O(true);
                break;
            case 1:
                ni3 ni3Var = (ni3) this.b;
                w81 w81Var = (w81) this.c;
                mi3 mi3Var = ni3Var.R1;
                cb5[] cb5VarArr = ni3Var.V1;
                for (cb5 cb5Var : cb5VarArr) {
                    if (cb5Var != null) {
                        boolean z = cb5Var.b;
                    }
                }
                ni2 ni2Var = (ni2) view;
                int intValue = ((Integer) ni2Var.getTag()).intValue();
                cb5 cb5Var2 = cb5VarArr[intValue];
                boolean z2 = cb5Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    cb5Var2.b = z3;
                    cb5Var2.c = true;
                    z2 = z3;
                }
                ni2Var.c(z2, true);
                boolean z4 = cb5VarArr[intValue].b;
                ArrayList arrayList4 = w81Var.d;
                HashSet hashSet = w81Var.j;
                if (intValue == 0) {
                    w81Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = w81Var.e;
                        w81Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = w81Var.f;
                        w81Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = w81Var.g;
                        w81Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = w81Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((v81) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((v81) arrayList3.get(i));
                                        w81Var.g((v81) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    w81Var.g((v81) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    ni3Var.Y1.d();
                    ni3Var.U1.a(mi3Var.d(), true);
                    mi3Var.c(true);
                    break;
                } else {
                    w81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                ni3Var.Y1.d();
                ni3Var.U1.a(mi3Var.d(), true);
                mi3Var.c(true);
            case 2:
                zm3 zm3Var = (zm3) this.b;
                ((g16) this.c).v();
                zm3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((zm3) this.b).Z3((ze[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                zm3 zm3Var2 = (zm3) this.b;
                zm3Var2.S4((ArrayList) this.c, yv7.m1, false, false, null);
                zm3Var2.finishPreviewFragment();
                break;
            case 6:
                ((zm3) this.b).v4((ewf) this.c);
                break;
            case 7:
                yn3 yn3Var = (yn3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (yn3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                i81 i81Var = (i81) this.b;
                e eVar = (e) this.c;
                i81Var.dismiss();
                eVar.presentFragment(new s81());
                break;
            case 9:
                e24 e24Var = (e24) this.b;
                nn nnVar = (nn) this.c;
                m8 m8Var = e24Var.z1;
                if (m8Var != null) {
                    m8Var.d(true);
                    e24Var.z1 = null;
                    SpannableString spannableString = new SpannableString(xa7.V(cn.e(e24Var.a, nnVar.getDocumentId())));
                    spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
                    if (nm.g(spannableString)) {
                        new u41((FrameLayout) e24Var.b, e24Var.K0).i(ki6.M0(2131751107, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                l54 l54Var = (l54) this.b;
                vbb vbbVar = (vbb) this.c;
                t54 t54Var = l54Var.w;
                j34 j34Var = t54Var.H0;
                if (j34Var.indexOfChild(vbbVar) != -1 && (W = j34Var.W(vbbVar)) != null) {
                    if (W.b() == t54Var.j1) {
                        if (t54Var.l1 != null) {
                            v44 v44Var = t54Var.x1;
                            if (v44Var != null) {
                                v44Var.x(t54Var.N1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = gj7.w1(t54Var.g1).e4.edit();
                            String str = "group_hide_stickers_" + t54Var.N1.id;
                            TLRPC.StickerSet stickerSet = t54Var.N1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            t54Var.X(false);
                            l54 l54Var2 = t54Var.C0;
                            if (l54Var2 != null) {
                                l54Var2.f();
                                break;
                            }
                        }
                    } else if (l54Var.h.get(W.b()) == t54Var.n1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l54Var.c);
                        alertDialog$Builder.a.V = ki6.M0(2131751986, null);
                        alertDialog$Builder.a.X = ki6.M0(2131751987, null);
                        alertDialog$Builder.j(ki6.M0(2131752022, null), new tu3(l54Var, b));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.show();
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            cke.X(textView, aje.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((id4) this.b).c.a(Integer.valueOf(((f8d) this.c).id));
                break;
            case 12:
                me4 me4Var = (me4) this.b;
                ie4 ie4Var = (ie4) this.c;
                me4.S = view;
                ke4 ke4Var = me4Var.O;
                if (ke4Var != null && (d8fVar = ke4Var.k) != null) {
                    d8fVar.a(ie4Var.a);
                    break;
                }
                break;
            case 13:
                dm4 dm4Var = (dm4) this.b;
                ayb suggestedFilter = ((em4) this.c).getSuggestedFilter();
                ni7 ni7Var = new ni7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                ni7Var.b = tL_textWithEntities.text;
                ni7Var.c = tL_textWithEntities.entities;
                ni7Var.a = 2;
                while (dm4Var.e.getMessagesController().O0.get(ni7Var.a) != null) {
                    ni7Var.a++;
                }
                ni7Var.f = dm4Var.e.getMessagesController().V0().size();
                ni7Var.d = -1;
                ni7Var.e = -1;
                int i2 = 0;
                while (true) {
                    zxb zxbVar = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (zxbVar.groups) {
                            int i3 = ni7Var.g;
                            int i4 = gj7.A5;
                            ni7Var.g = i3 | 4;
                        }
                        if (zxbVar.bots) {
                            int i5 = ni7Var.g;
                            int i6 = gj7.A5;
                            ni7Var.g = i5 | 16;
                        }
                        if (zxbVar.contacts) {
                            int i7 = ni7Var.g;
                            int i8 = gj7.A5;
                            ni7Var.g = i7 | 1;
                        }
                        if (zxbVar.non_contacts) {
                            int i9 = ni7Var.g;
                            int i10 = gj7.A5;
                            ni7Var.g = i9 | 2;
                        }
                        byte b5 = 8;
                        if (zxbVar.broadcasts) {
                            int i11 = ni7Var.g;
                            int i12 = gj7.A5;
                            ni7Var.g = i11 | 8;
                        }
                        if (zxbVar.exclude_archived) {
                            int i13 = ni7Var.g;
                            int i14 = gj7.A5;
                            ni7Var.g = i13 | 128;
                        }
                        if (zxbVar.exclude_read) {
                            int i15 = ni7Var.g;
                            int i16 = gj7.A5;
                            ni7Var.g = i15 | 64;
                        }
                        if (zxbVar.exclude_muted) {
                            int i17 = ni7Var.g;
                            int i18 = gj7.A5;
                            ni7Var.g = i17 | 32;
                        }
                        hk4.H0(ni7Var, ni7Var.g, ni7Var.b, ni7Var.c, ni7Var.n, ni7Var.m, ni7Var.h, ni7Var.i, ni7Var.j, true, true, true, true, true, dm4Var.e, new mj4(dm4Var, suggestedFilter, b5));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = zxbVar.include_peers;
                            arrayList2 = ni7Var.h;
                        } else {
                            arrayList = zxbVar.exclude_peers;
                            arrayList2 = ni7Var.i;
                        }
                        int size = arrayList.size();
                        int i19 = 0;
                        while (i19 < size) {
                            p5c p5cVar = arrayList.get(i19);
                            long j = p5cVar.user_id;
                            if (j == 0) {
                                long j2 = p5cVar.chat_id;
                                if (j2 == 0) {
                                    j2 = p5cVar.channel_id;
                                }
                                j = -j2;
                            }
                            i19 = fhg.f(i19, 1, j, arrayList2);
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
                    an5 an5Var = an5.w;
                    if (an5Var.c()) {
                        an5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.F0 != null) {
                            ym5 ym5Var = new ym5(fragmentContextView.getContext(), 1);
                            ym5Var.r(true);
                            ym5Var.d = 2300L;
                            ym5Var.a0 = true;
                            ym5Var.e = true;
                            ym5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                            ym5Var.y0 = -nm.M(6.0f);
                            fragmentContextView.E0 = ym5Var;
                            ym5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            if (eVar2 instanceof yv1) {
                                ym5Var.l(((yv1) eVar2).P, null);
                            }
                            ym5Var.v(ki6.M0(2131744722, null));
                            ym5Var.u0 = new ni(ym5Var, b2);
                            fragmentContextView.F0.addView(ym5Var, nqh.e(-1, yv7.f2, 55));
                            ym5Var.A(fragmentContextView.J, true);
                        }
                    }
                }
                fragmentContextView.G0 = currentTimeMillis;
                break;
            case 15:
                iv4 iv4Var = (iv4) this.b;
                q7 q7Var = (q7) this.c;
                int indexOf = iv4Var.K.indexOf(q7Var.getFilter());
                if (iv4Var.N != indexOf) {
                    iv4Var.N = indexOf;
                    iv4Var.f();
                    break;
                } else if (q7Var.getFilter().h) {
                    if (q7Var.a.f) {
                        km4 filter = q7Var.getFilter();
                        iv4Var.g(filter);
                        hv4 hv4Var = iv4Var.M;
                        if (hv4Var != null) {
                            ((gm3) hv4Var).a(filter);
                            break;
                        }
                    } else {
                        q7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                e21.u((Activity) this.b, ((j8d) this.c).url);
                break;
            case 17:
                di diVar = (di) this.b;
                dz0 dz0Var = (dz0) this.c;
                diVar.run();
                dz0Var.dismiss();
                break;
            case 18:
                ((mg2) this.c).a(Long.valueOf(((ny4) this.b).d));
                break;
            case 19:
                cz4 cz4Var = (cz4) this.b;
                cz4Var.f((lu6) this.c, false);
                cz4Var.J.p();
                break;
            case 20:
                final n15 n15Var = (n15) this.b;
                final n8 n8Var = (n8) this.c;
                if (n15Var.d) {
                    if (!n8Var.a.U) {
                        n8Var.b(true);
                        String str2 = n15Var.h;
                        d8f d8fVar2 = new d8f() { // from class: m15
                            @Override // d8f
                            public final void a(Object obj) {
                                byte b6 = b4;
                                n8 n8Var2 = n8Var;
                                n15 n15Var2 = n15Var;
                                switch (b6) {
                                    case 0:
                                        n8Var2.b(false);
                                        o15 o15Var = (o15) n15Var2;
                                        nm.i3(new zk4(o15Var, (byte) 23), 200L);
                                        o15Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        xo0.c((TLRPC.TL_error) obj, n15Var2.n, n15Var2.c, new l15(n15Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        d8f d8fVar3 = new d8f() { // from class: m15
                            @Override // d8f
                            public final void a(Object obj) {
                                byte b6 = b3;
                                n8 n8Var2 = n8Var;
                                n15 n15Var2 = n15Var;
                                switch (b6) {
                                    case 0:
                                        n8Var2.b(false);
                                        o15 o15Var = (o15) n15Var2;
                                        nm.i3(new zk4(o15Var, (byte) 23), 200L);
                                        o15Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        xo0.c((TLRPC.TL_error) obj, n15Var2.n, n15Var2.c, new l15(n15Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
                        o4e o4eVar = new o4e();
                        o4eVar.slug = str2;
                        connectionsManager.sendRequest(o4eVar, new ep0(d8fVar3, d8fVar2, b4), 2);
                        break;
                    }
                } else {
                    ((o15) n15Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                w25 w25Var = (w25) this.b;
                String str3 = (String) this.c;
                m25 m25Var = (m25) w25Var.a.b;
                m25Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = m25Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                m25Var.y = str3;
                m25Var.f();
                m25Var.z = null;
                m25Var.i(str3);
                nm.x1(m25Var.m);
                m25Var.g();
                break;
            case 22:
                w25 w25Var2 = (w25) this.b;
                t25 t25Var = (t25) this.c;
                ae3 ae3Var = w25Var2.a;
                long j3 = t25Var.a;
                m25 m25Var2 = (m25) ae3Var.b;
                m25Var2.x.a(j3);
                m25Var2.j();
                nm.x1(m25Var2.m);
                m25Var2.g();
                p77 p77Var = m25Var2.f;
                p77Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                ol9 ol9Var = (ol9) p77Var.b;
                ol9Var.O = null;
                ol9Var.Q = null;
                dl9 dl9Var = ol9Var.d;
                dl9Var.v(null);
                dl9Var.t(arrayList5);
                ol9Var.H0();
                break;
            case 23:
                final z35 z35Var = (z35) this.b;
                final qzc qzcVar = (qzc) this.c;
                g16 I = g16.I(z35Var.c, z35Var.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, ki6.M0(2131745157, null), new Runnable() { // from class: r35
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        qzc qzcVar2 = qzcVar;
                        z35 z35Var2 = z35Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", qzcVar2.id);
                                yv1 yv1Var = new yv1(bundle);
                                e eVar3 = z35Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        ai0 ai0Var = new ai0();
                                        ai0Var.a = true;
                                        T.showAsSheet(yv1Var, ai0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(yv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", qzcVar2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = z35Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        ai0 ai0Var2 = new ai0();
                                        ai0Var2.a = true;
                                        T2.showAsSheet(profileActivity, ai0Var2);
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
                I.b(R.drawable.msg_openprofile, ki6.M0(2131747351, null), new Runnable() { // from class: r35
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b3;
                        qzc qzcVar2 = qzcVar;
                        z35 z35Var2 = z35Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", qzcVar2.id);
                                yv1 yv1Var = new yv1(bundle);
                                e eVar3 = z35Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        ai0 ai0Var = new ai0();
                                        ai0Var.a = true;
                                        T.showAsSheet(yv1Var, ai0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(yv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", qzcVar2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = z35Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        ai0 ai0Var2 = new ai0();
                                        ai0Var2.a = true;
                                        T2.showAsSheet(profileActivity, ai0Var2);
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
                I.Z(z35Var.m1.c1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                v61 v61Var = (v61) this.b;
                fs7 fs7Var = (fs7) this.c;
                if (!v61Var.U) {
                    fs7Var.dismiss();
                    break;
                }
                break;
            case 25:
                pc5 pc5Var = (pc5) this.b;
                or7 or7Var = (or7) this.c;
                if (!pc5Var.m) {
                    or7Var.dismiss();
                    break;
                }
                break;
            case 26:
                ue5 ue5Var = (ue5) this.b;
                TextView textView2 = (TextView) this.c;
                mg5 mg5Var = (mg5) ue5Var.J;
                ne2 ne2Var = mg5Var.S2;
                if (ne2Var != null && ne2Var.w) {
                    mg5Var.x1(textView2);
                    break;
                }
                break;
            case 27:
                new zf5((LaunchActivity) this.c, (ub) this.b).show();
                break;
            case 28:
                we5 we5Var = (we5) this.b;
                mg5 mg5Var2 = (mg5) this.c;
                ne2 ne2Var2 = we5Var.m0;
                if (ne2Var2 == null || !ne2Var2.b.rtmp_stream) {
                    rh5.j0 = false;
                    mg5Var2.dismiss();
                    break;
                } else {
                    oz9.f(mg5Var2.a2);
                    break;
                }
            default:
                lk5 lk5Var = (lk5) this.b;
                ((df2) this.c).run();
                lk5Var.dismiss();
                break;
        }
    }
}
