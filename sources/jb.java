// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jb(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ubf ubfVar;
        ov9 W2;
        rv9 q;
        bxb O0;
        k2d k2dVar;
        TLRPC.EncryptedChat encryptedChat;
        boolean z;
        byte b = this.a;
        String str = "";
        ikc ikcVar = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        ikcVar = null;
        byte b2 = 4;
        byte b3 = 2;
        boolean z2 = false;
        boolean z3 = false;
        byte b4 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                kb kbVar = (kb) obj;
                if (b4 == 0) {
                    kbVar.X1 = !kbVar.X1;
                } else if (b4 == 1) {
                    kbVar.Y1 = !kbVar.Y1;
                } else if (b4 == 2) {
                    kbVar.Z1 = !kbVar.Z1;
                }
                kbVar.R1.O(true);
                kbVar.z0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((fw1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                q61 q61Var = ((a12) obj).h;
                if (q61Var != null) {
                    q61Var.g(b4);
                    break;
                }
                break;
            case 3:
                l46 l46Var = (l46) obj;
                l46Var.U.dismiss();
                int i = l46Var.g0;
                if (i >= 0) {
                    q71 q71Var = l46Var.h0;
                    int[] iArr = q71Var.c;
                    if (!q71Var.b) {
                        q71Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = apa.q().getInt(mob.j(i2, "keep_media_type_"), q71.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    apa.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    i46 i46Var = l46Var.i0;
                    if (i46Var != null) {
                        i46Var.a(b4);
                        break;
                    }
                } else {
                    i46 i46Var2 = l46Var.i0;
                    if (i46Var2 != null) {
                        i46Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                mb8 mb8Var = (mb8) obj;
                ra8 ra8Var = mb8Var.H1;
                mb8Var.W0 = b4;
                if (b4 == 1) {
                    mb8Var.m0 = mb8Var.k0;
                } else if (b4 == 4) {
                    mb8Var.m0 = mb8Var.l0;
                } else if (b4 == 2) {
                    mb8Var.m0 = mb8Var.i0;
                } else if (b4 == 3) {
                    mb8Var.m0 = mb8Var.j0;
                } else {
                    mb8Var.m0 = mb8Var.h0;
                }
                n8a n8aVar = (n8a) view.getTag();
                PhotoViewer.s0().U1(null, mb8Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mb8Var.n1);
                    PhotoViewer.s0().k1(arrayList, 0, ra8Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(mb8Var.p1);
                    PhotoViewer.s0().k1(arrayList2, 0, ra8Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(mb8Var.q1);
                    PhotoViewer.s0().k1(arrayList3, 0, ra8Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    ArrayList arrayList4 = mb8Var.m1;
                    s0.k1(arrayList4, arrayList4.indexOf(n8aVar), ra8Var);
                    break;
                } else {
                    PhotoViewer s02 = PhotoViewer.s0();
                    ArrayList arrayList5 = mb8Var.o1;
                    s02.k1(arrayList5, arrayList5.indexOf(n8aVar), ra8Var);
                    break;
                }
            case 5:
                pw8 pw8Var = ((nw8) obj).b;
                if (pw8Var.r && (ubfVar = pw8Var.f) != null) {
                    ubfVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final i92 i92Var = (i92) ((ks9) obj).a.b;
                ule uleVar = i92Var.c;
                fs9 fs9Var = i92Var.N;
                nm0 V2 = fs9Var.V2();
                byte b5 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    fs9Var.y3();
                                    break;
                                }
                            } else {
                                if (V2 != null) {
                                    TL_iv.PageBlock pageBlock = V2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = i92Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                i92.p0(context, str, new ox1(i92Var, pageblockmath, b5), uleVar);
                                break;
                            }
                        } else {
                            ov9 ov9Var = fs9Var.t4;
                            if (ov9Var == null && (W2 = fs9Var.W2()) != null && W2.getModel() != null) {
                                View findFocus = fs9Var.findFocus();
                                if ((findFocus instanceof wp9) && (q = W2.q((wp9) findFocus)) != null) {
                                    ikcVar = q.b;
                                }
                                if (ikcVar != null) {
                                    fs9Var.k2(W2);
                                    if (W2.L.add(ikcVar)) {
                                        W2.w.invalidate();
                                        W2.v();
                                    }
                                    ov9Var = W2;
                                }
                            }
                            if (ov9Var != null && ov9Var.getModel() != null && !ov9Var.L.isEmpty()) {
                                fs9Var.Q4(ov9Var);
                                break;
                            } else {
                                fs9Var.W1(bw9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        h16 h16Var = i92Var.W;
                        if (h16Var != null) {
                            h16Var.v();
                        }
                        final h16 I = h16.I(i92Var, uleVar, view);
                        I.h0 = true;
                        I.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, fj6.M0(2131753952, null), new v82(i92Var, V2, r12 ? (byte) 1 : (byte) 0));
                        I.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, fj6.M0(2131753959, null), new v82(i92Var, V2, b3));
                        I.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, fj6.M0(2131753956, null), new v82(i92Var, V2, (byte) 3));
                        I.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, fj6.M0(2131753954, null), new v82(i92Var, V2, b2));
                        I.i(V2 != null && (V2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, fj6.M0(2131753940, null), new c92(fs9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean q2 = fs9Var.q2();
                        boolean t2 = fs9Var.t2();
                        if (q2 || t2) {
                            I.k();
                            if (q2) {
                                String M0 = fj6.M0(2131753966, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M0, new Runnable() { // from class: d92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        h16 h16Var2 = I;
                                        i92 i92Var2 = i92Var;
                                        switch (b6) {
                                            case 0:
                                                i92Var2.N.w3(false);
                                                h16Var2.v();
                                                break;
                                            default:
                                                i92Var2.N.w3(true);
                                                h16Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (t2) {
                                String M02 = fj6.M0(2131753951, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M02, new Runnable() { // from class: d92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        h16 h16Var2 = I;
                                        i92 i92Var2 = i92Var;
                                        switch (b62) {
                                            case 0:
                                                i92Var2.N.w3(false);
                                                h16Var2.v();
                                                break;
                                            default:
                                                i92Var2.N.w3(true);
                                                h16Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        i92Var.W = I;
                        break;
                    }
                } else {
                    int i3 = i92Var.M;
                    h16 h16Var2 = i92Var.W;
                    if (h16Var2 != null) {
                        h16Var2.v();
                    }
                    h16 J = h16.J(i92Var, uleVar, view, true);
                    J.h0 = true;
                    h16 M = J.M();
                    boolean z5 = (mk7.w1(i3).I4() || t9f.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, fj6.M0(2131753710, null), new hp1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    i92Var.e0(M, V2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, fj6.M0(2131753983, null), apa.S0 + 2, J);
                    i92Var.e0(M, V2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, fj6.M0(2131753982, null), apa.S0 + 1, J);
                    i92Var.e0(M, V2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, fj6.M0(2131753981, null), apa.S0, J);
                    i92Var.e0(M, V2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, fj6.M0(2131753980, null), apa.S0 - 1, J);
                    i92Var.e0(M, V2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, fj6.M0(2131753979, null), apa.S0 - 2, J);
                    i92Var.e0(M, V2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, fj6.M0(2131753978, null), apa.S0 - 3, J);
                    boolean z6 = V2 != null && fs9.H3(V2.b);
                    oq9 oq9Var = new oq9(i92Var.getContext(), R.drawable.iv_h1);
                    oq9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, oq9Var, fj6.M0(2131753984, null), new d30(J, M, b7));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, fj6.M0(2131753941, null), new v82(i92Var, V2, b7));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, fj6.M0(2131753949, null), new v82(i92Var, V2, (byte) 6));
                    boolean z7 = V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote);
                    oq9 oq9Var2 = new oq9(i92Var.getContext(), R.drawable.iv_pullquote);
                    oq9Var2.a(z5);
                    J.i(z7, 0, oq9Var2, fj6.M0(2131753950, null), new v82(i92Var, V2, b5));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, fj6.M0(2131754008, null), new v82(i92Var, V2, (byte) 8));
                    boolean z8 = V2 != null && (V2.b instanceof TL_iv.pageBlockFooter);
                    oq9 oq9Var3 = new oq9(i92Var.getContext(), R.drawable.iv_footer);
                    oq9Var3.a(z5);
                    J.i(z8, 0, oq9Var3, fj6.M0(2131753985, null), new v82(i92Var, V2, (byte) 9));
                    J.c0();
                    i92Var.W = J;
                    break;
                }
                break;
            default:
                final nsa nsaVar = (nsa) obj;
                dqa dqaVar = nsaVar.N;
                zra zraVar = nsaVar.K;
                ule uleVar2 = nsaVar.u1;
                long j = nsaVar.c1;
                SparseArray[] sparseArrayArr = nsaVar.S0;
                e eVar = nsaVar.k1;
                if (b4 == 101) {
                    byte b8 = 13;
                    if (!nsa.n0(nsaVar.getSelectedTab()) && nsaVar.getSelectedTab() != 13) {
                        if (nsaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((m3a) arrayList6.get(i4)).a;
                                if (zraVar.x.contains(Long.valueOf(j2))) {
                                    arrayList7.add(Long.valueOf(j2));
                                }
                            }
                            if (arrayList7.isEmpty()) {
                                z = false;
                            } else {
                                Long l = (Long) arrayList7.get(0);
                                long longValue = l.longValue();
                                boolean z9 = longValue == eVar.getUserConfig().e();
                                z = z9;
                                if (longValue < 0) {
                                    bxb O02 = eVar.getMessagesController().O0(Long.valueOf(-longValue));
                                    z = z9;
                                    if (O02 != null) {
                                        str = O02.title;
                                        z = z9;
                                    }
                                } else if (longValue >= 0) {
                                    k2d b22 = eVar.getMessagesController().b2(l);
                                    z = z9;
                                    if (b22 != null) {
                                        if (faf.u(b22)) {
                                            str = fj6.M0(2131754205, null);
                                            z = z9;
                                        } else {
                                            str = faf.r(b22);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, nsaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? fj6.a0(null, null, z ? 2131752004 : 2131752000, str) : fj6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = a0;
                            zeVar.X = arrayList7.size() == 1 ? fj6.a0(null, null, z ? 2131752005 : 2131752006, str) : fj6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M03 = fj6.M0(2131745852, null);
                            final byte b9 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M03, new re() { // from class: upa
                                @Override // re
                                public final void u(ze zeVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    nsa nsaVar2 = nsaVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = nsaVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, nsaVar2.c1);
                                            v41.b0(eVar2).Q(R.raw.ic_delete, 36, fj6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            nsaVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                nsaVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            nsaVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            eVar.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                break;
                            }
                        } else {
                            if (gj3.B(j)) {
                                encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                                k2dVar = null;
                                O0 = null;
                            } else if (gj3.D(j)) {
                                k2dVar = eVar.getMessagesController().b2(Long.valueOf(j));
                                O0 = null;
                                encryptedChat = null;
                            } else {
                                O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                                k2dVar = null;
                                encryptedChat = null;
                            }
                            qk.y(eVar, k2dVar, O0, encryptedChat, null, nsaVar.V0, null, nsaVar.S0, null, 0, 0, null, new jpa(nsaVar, (byte) 14), null, nsaVar.u1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (nsaVar.p0() && dqaVar != null && dqaVar.getCurrentList() != null) {
                            jfb currentList = dqaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((dc7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, uleVar2, nsaVar.getContext());
                                String M04 = fj6.M0(arrayList8.size() > 1 ? 2131751483 : 2131751487, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M04;
                                zeVar2.X = fj6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(fj6.M0(2131751521, null), new ue8(nsaVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), new xha((byte) 8));
                                zeVar2.show();
                                zeVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((dc7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, uleVar2, nsaVar.getContext());
                                String M05 = fj6.M0(arrayList9.size() > 1 ? 2131751412 : 2131751410, null);
                                ze zeVar3 = alertDialog$Builder3.a;
                                zeVar3.V = M05;
                                zeVar3.X = fj6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M06 = fj6.M0(2131751521, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M06, new re() { // from class: upa
                                    @Override // re
                                    public final void u(ze zeVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        nsa nsaVar2 = nsaVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = nsaVar2.k1;
                                                eVar2.getMessagesController().S1().r(arrayList82, nsaVar2.c1);
                                                v41.b0(eVar2).Q(R.raw.ic_delete, 36, fj6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                nsaVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    nsaVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                nsaVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(fj6.M0(2131752532, null), new xha((byte) 9));
                                zeVar3.show();
                                zeVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (nsaVar.X0 != null) {
                        mk7 messagesController = eVar.getMessagesController();
                        l2d l2dVar = nsaVar.X0;
                        messagesController.getClass();
                        if (mk7.S2(l2dVar)) {
                            an5 an5Var = nsaVar.t1;
                            if (an5Var != null) {
                                an5Var.v(fj6.M0(2131750452, null));
                                nsaVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (nsaVar.W0 != null) {
                        bxb O03 = eVar.getMessagesController().O0(Long.valueOf(nsaVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            an5 an5Var2 = nsaVar.t1;
                            if (an5Var2 != null) {
                                an5Var2.v((!qe2.T(O03) || O03.megagroup) ? fj6.M0(2131750453, null) : fj6.M0(2131750454, null));
                                nsaVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (nsaVar.h0()) {
                        an5 an5Var3 = nsaVar.t1;
                        if (an5Var3 != null) {
                            an5Var3.v(fj6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            nsaVar.t1.A(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        an3 an3Var = new an3(bundle);
                        an3Var.H2 = new kpa(nsaVar);
                        eVar.presentFragment(an3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        dc7 dc7Var = (dc7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = dc7.E0(dc7Var.k);
                        if (gj3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (gj3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            bxb O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", dc7Var.j1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        yv1 yv1Var = new yv1(bundle2);
                        yv1Var.k8 = dc7Var.j1();
                        long j3 = nsaVar.d;
                        if (j3 != 0) {
                            lt4.a(yv1Var, bn7.a(E0, j3));
                            bundle2.putInt("message_id", dc7Var.j1());
                        }
                        eVar.presentFragment(yv1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (nsaVar.getClosestTab() != 8) {
                        n3a J1 = eVar.getMessagesController().J1();
                        ArrayList arrayList10 = J1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((m3a) arrayList10.get(i7)).a;
                            if (zraVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (J1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                lra[] lraVarArr = nsaVar.b0;
                                if (i8 < lraVarArr.length) {
                                    lra lraVar = lraVarArr[i8];
                                    if (lraVar.y == 11) {
                                        lraVar.s.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new kb6(33, eVar.getCurrentAccount(), null, nsaVar.getContext(), eVar));
                        }
                        nsaVar.E(true);
                        break;
                    } else {
                        ara araVar = nsaVar.S;
                        if (araVar != null && araVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((dc7) sparseArrayArr[0].valueAt(i9)).j1()));
                            }
                            nsaVar.h1(arrayList12, b4 == 103);
                            nsaVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
