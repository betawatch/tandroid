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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        d8f d8fVar;
        ut9 W2;
        xt9 q;
        tub O0;
        qzc qzcVar;
        TLRPC.EncryptedChat encryptedChat;
        boolean z;
        byte b = this.a;
        String str = "";
        qhc qhcVar = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        qhcVar = null;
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
                p61 p61Var = ((z02) obj).h;
                if (p61Var != null) {
                    p61Var.h(b4);
                    break;
                }
                break;
            case 3:
                k46 k46Var = (k46) obj;
                k46Var.U.dismiss();
                int i = k46Var.g0;
                if (i >= 0) {
                    p71 p71Var = k46Var.h0;
                    int[] iArr = p71Var.c;
                    if (!p71Var.b) {
                        p71Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = fna.q().getInt(emb.j(i2, "keep_media_type_"), p71.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    fna.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    h46 h46Var = k46Var.i0;
                    if (h46Var != null) {
                        h46Var.a(b4);
                        break;
                    }
                } else {
                    h46 h46Var2 = k46Var.i0;
                    if (h46Var2 != null) {
                        h46Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                u98 u98Var = (u98) obj;
                z88 z88Var = u98Var.H1;
                u98Var.W0 = b4;
                if (b4 == 1) {
                    u98Var.m0 = u98Var.k0;
                } else if (b4 == 4) {
                    u98Var.m0 = u98Var.l0;
                } else if (b4 == 2) {
                    u98Var.m0 = u98Var.i0;
                } else if (b4 == 3) {
                    u98Var.m0 = u98Var.j0;
                } else {
                    u98Var.m0 = u98Var.h0;
                }
                r6a r6aVar = (r6a) view.getTag();
                PhotoViewer.s0().U1(null, u98Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(u98Var.n1);
                    PhotoViewer.s0().k1(arrayList, 0, z88Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(u98Var.p1);
                    PhotoViewer.s0().k1(arrayList2, 0, z88Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(u98Var.q1);
                    PhotoViewer.s0().k1(arrayList3, 0, z88Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    ArrayList arrayList4 = u98Var.m1;
                    s0.k1(arrayList4, arrayList4.indexOf(r6aVar), z88Var);
                    break;
                } else {
                    PhotoViewer s02 = PhotoViewer.s0();
                    ArrayList arrayList5 = u98Var.o1;
                    s02.k1(arrayList5, arrayList5.indexOf(r6aVar), z88Var);
                    break;
                }
            case 5:
                wu8 wu8Var = ((uu8) obj).b;
                if (wu8Var.r && (d8fVar = wu8Var.f) != null) {
                    d8fVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final h92 h92Var = (h92) ((rq9) obj).a.b;
                wie wieVar = h92Var.c;
                mq9 mq9Var = h92Var.N;
                nm0 V2 = mq9Var.V2();
                byte b5 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    mq9Var.y3();
                                    break;
                                }
                            } else {
                                if (V2 != null) {
                                    TL_iv.PageBlock pageBlock = V2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = h92Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                h92.p0(context, str, new av1(h92Var, pageblockmath, (byte) 8), wieVar);
                                break;
                            }
                        } else {
                            ut9 ut9Var = mq9Var.t4;
                            if (ut9Var == null && (W2 = mq9Var.W2()) != null && W2.getModel() != null) {
                                View findFocus = mq9Var.findFocus();
                                if ((findFocus instanceof do9) && (q = W2.q((do9) findFocus)) != null) {
                                    qhcVar = q.b;
                                }
                                if (qhcVar != null) {
                                    mq9Var.k2(W2);
                                    if (W2.L.add(qhcVar)) {
                                        W2.w.invalidate();
                                        W2.v();
                                    }
                                    ut9Var = W2;
                                }
                            }
                            if (ut9Var != null && ut9Var.getModel() != null && !ut9Var.L.isEmpty()) {
                                mq9Var.Q4(ut9Var);
                                break;
                            } else {
                                mq9Var.W1(hu9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        g16 g16Var = h92Var.W;
                        if (g16Var != null) {
                            g16Var.v();
                        }
                        final g16 I = g16.I(h92Var, wieVar, view);
                        I.h0 = true;
                        I.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, ki6.M0(2131753952, null), new u82(h92Var, V2, r12 ? (byte) 1 : (byte) 0));
                        I.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, ki6.M0(2131753959, null), new u82(h92Var, V2, b3));
                        I.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, ki6.M0(2131753956, null), new u82(h92Var, V2, (byte) 3));
                        I.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, ki6.M0(2131753954, null), new u82(h92Var, V2, b2));
                        I.i(V2 != null && (V2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, ki6.M0(2131753940, null), new b92(mq9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean q2 = mq9Var.q2();
                        boolean t2 = mq9Var.t2();
                        if (q2 || t2) {
                            I.k();
                            if (q2) {
                                String M0 = ki6.M0(2131753966, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M0, new Runnable() { // from class: c92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        g16 g16Var2 = I;
                                        h92 h92Var2 = h92Var;
                                        switch (b6) {
                                            case 0:
                                                h92Var2.N.w3(false);
                                                g16Var2.v();
                                                break;
                                            default:
                                                h92Var2.N.w3(true);
                                                g16Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (t2) {
                                String M02 = ki6.M0(2131753951, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M02, new Runnable() { // from class: c92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        g16 g16Var2 = I;
                                        h92 h92Var2 = h92Var;
                                        switch (b62) {
                                            case 0:
                                                h92Var2.N.w3(false);
                                                g16Var2.v();
                                                break;
                                            default:
                                                h92Var2.N.w3(true);
                                                g16Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        h92Var.W = I;
                        break;
                    }
                } else {
                    int i3 = h92Var.M;
                    g16 g16Var2 = h92Var.W;
                    if (g16Var2 != null) {
                        g16Var2.v();
                    }
                    g16 J = g16.J(h92Var, wieVar, view, true);
                    J.h0 = true;
                    g16 M = J.M();
                    boolean z5 = (gj7.w1(i3).K4() || b6f.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, ki6.M0(2131753710, null), new dp1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    h92Var.e0(M, V2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, ki6.M0(2131753983, null), fna.S0 + 2, J);
                    h92Var.e0(M, V2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, ki6.M0(2131753982, null), fna.S0 + 1, J);
                    h92Var.e0(M, V2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, ki6.M0(2131753981, null), fna.S0, J);
                    h92Var.e0(M, V2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, ki6.M0(2131753980, null), fna.S0 - 1, J);
                    h92Var.e0(M, V2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, ki6.M0(2131753979, null), fna.S0 - 2, J);
                    h92Var.e0(M, V2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, ki6.M0(2131753978, null), fna.S0 - 3, J);
                    boolean z6 = V2 != null && mq9.H3(V2.b);
                    vo9 vo9Var = new vo9(h92Var.getContext(), R.drawable.iv_h1);
                    vo9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, vo9Var, ki6.M0(2131753984, null), new d30(J, M, b7));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, ki6.M0(2131753941, null), new u82(h92Var, V2, b7));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, ki6.M0(2131753949, null), new u82(h92Var, V2, (byte) 6));
                    boolean z7 = V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote);
                    vo9 vo9Var2 = new vo9(h92Var.getContext(), R.drawable.iv_pullquote);
                    vo9Var2.a(z5);
                    J.i(z7, 0, vo9Var2, ki6.M0(2131753950, null), new u82(h92Var, V2, b5));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, ki6.M0(2131754008, null), new u82(h92Var, V2, (byte) 8));
                    boolean z8 = V2 != null && (V2.b instanceof TL_iv.pageBlockFooter);
                    vo9 vo9Var3 = new vo9(h92Var.getContext(), R.drawable.iv_footer);
                    vo9Var3.a(z5);
                    J.i(z8, 0, vo9Var3, ki6.M0(2131753985, null), new u82(h92Var, V2, (byte) 9));
                    J.c0();
                    h92Var.W = J;
                    break;
                }
                break;
            default:
                final uqa uqaVar = (uqa) obj;
                koa koaVar = uqaVar.N;
                gqa gqaVar = uqaVar.K;
                wie wieVar2 = uqaVar.u1;
                long j = uqaVar.c1;
                SparseArray[] sparseArrayArr = uqaVar.S0;
                e eVar = uqaVar.k1;
                if (b4 == 101) {
                    byte b8 = 13;
                    if (!uqa.n0(uqaVar.getSelectedTab()) && uqaVar.getSelectedTab() != 13) {
                        if (uqaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((r1a) arrayList6.get(i4)).a;
                                if (gqaVar.x.contains(Long.valueOf(j2))) {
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
                                    tub O02 = eVar.getMessagesController().O0(Long.valueOf(-longValue));
                                    z = z9;
                                    if (O02 != null) {
                                        str = O02.title;
                                        z = z9;
                                    }
                                } else if (longValue >= 0) {
                                    qzc b22 = eVar.getMessagesController().b2(l);
                                    z = z9;
                                    if (b22 != null) {
                                        if (n6f.u(b22)) {
                                            str = ki6.M0(2131754205, null);
                                            z = z9;
                                        } else {
                                            str = n6f.r(b22);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, uqaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? ki6.a0(null, null, z ? 2131752004 : 2131752000, str) : ki6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = a0;
                            zeVar.X = arrayList7.size() == 1 ? ki6.a0(null, null, z ? 2131752005 : 2131752006, str) : ki6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M03 = ki6.M0(2131745885, null);
                            final byte b9 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M03, new re() { // from class: aoa
                                @Override // re
                                public final void u(ze zeVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    uqa uqaVar2 = uqaVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = uqaVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, uqaVar2.c1);
                                            u41.b0(eVar2).Q(R.raw.ic_delete, 36, ki6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            uqaVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                uqaVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            uqaVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            eVar.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
                                break;
                            }
                        } else {
                            if (fj3.B(j)) {
                                encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                                qzcVar = null;
                                O0 = null;
                            } else if (fj3.D(j)) {
                                qzcVar = eVar.getMessagesController().b2(Long.valueOf(j));
                                O0 = null;
                                encryptedChat = null;
                            } else {
                                O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                                qzcVar = null;
                                encryptedChat = null;
                            }
                            qk.y(eVar, qzcVar, O0, encryptedChat, null, uqaVar.V0, null, uqaVar.S0, null, 0, 0, null, new ona(uqaVar, (byte) 14), null, uqaVar.u1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (uqaVar.p0() && koaVar != null && koaVar.getCurrentList() != null) {
                            qdb currentList = koaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((xa7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wieVar2, uqaVar.getContext());
                                String M04 = ki6.M0(arrayList8.size() > 1 ? 2131751483 : 2131751487, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M04;
                                zeVar2.X = ki6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(ki6.M0(2131751521, null), new bd8(uqaVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), new t6a((byte) 9));
                                zeVar2.show();
                                zeVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((xa7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wieVar2, uqaVar.getContext());
                                String M05 = ki6.M0(arrayList9.size() > 1 ? 2131751412 : 2131751410, null);
                                ze zeVar3 = alertDialog$Builder3.a;
                                zeVar3.V = M05;
                                zeVar3.X = ki6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M06 = ki6.M0(2131751521, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M06, new re() { // from class: aoa
                                    @Override // re
                                    public final void u(ze zeVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        uqa uqaVar2 = uqaVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = uqaVar2.k1;
                                                eVar2.getMessagesController().S1().r(arrayList82, uqaVar2.c1);
                                                u41.b0(eVar2).Q(R.raw.ic_delete, 36, ki6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                uqaVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    uqaVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                uqaVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(ki6.M0(2131752532, null), new t6a((byte) 10));
                                zeVar3.show();
                                zeVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (uqaVar.X0 != null) {
                        gj7 messagesController = eVar.getMessagesController();
                        rzc rzcVar = uqaVar.X0;
                        messagesController.getClass();
                        if (gj7.U2(rzcVar)) {
                            ym5 ym5Var = uqaVar.t1;
                            if (ym5Var != null) {
                                ym5Var.v(ki6.M0(2131750452, null));
                                uqaVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (uqaVar.W0 != null) {
                        tub O03 = eVar.getMessagesController().O0(Long.valueOf(uqaVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            ym5 ym5Var2 = uqaVar.t1;
                            if (ym5Var2 != null) {
                                ym5Var2.v((!pe2.T(O03) || O03.megagroup) ? ki6.M0(2131750453, null) : ki6.M0(2131750454, null));
                                uqaVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (uqaVar.h0()) {
                        ym5 ym5Var3 = uqaVar.t1;
                        if (ym5Var3 != null) {
                            ym5Var3.v(ki6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            uqaVar.t1.A(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        zm3 zm3Var = new zm3(bundle);
                        zm3Var.H2 = new pna(uqaVar);
                        eVar.presentFragment(zm3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        xa7 xa7Var = (xa7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = xa7.E0(xa7Var.k);
                        if (fj3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (fj3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            tub O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", xa7Var.j1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        yv1 yv1Var = new yv1(bundle2);
                        yv1Var.k8 = xa7Var.j1();
                        long j3 = uqaVar.d;
                        if (j3 != 0) {
                            kt4.a(yv1Var, wl7.a(E0, j3));
                            bundle2.putInt("message_id", xa7Var.j1());
                        }
                        eVar.presentFragment(yv1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (uqaVar.getClosestTab() != 8) {
                        s1a J1 = eVar.getMessagesController().J1();
                        ArrayList arrayList10 = J1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((r1a) arrayList10.get(i7)).a;
                            if (gqaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (J1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                spa[] spaVarArr = uqaVar.b0;
                                if (i8 < spaVarArr.length) {
                                    spa spaVar = spaVarArr[i8];
                                    if (spaVar.y == 11) {
                                        spaVar.s.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new gb6(33, eVar.getCurrentAccount(), null, uqaVar.getContext(), eVar));
                        }
                        uqaVar.E(true);
                        break;
                    } else {
                        hpa hpaVar = uqaVar.S;
                        if (hpaVar != null && hpaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((xa7) sparseArrayArr[0].valueAt(i9)).j1()));
                            }
                            uqaVar.h1(arrayList12, b4 == 103);
                            uqaVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
