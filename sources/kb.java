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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kb(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        xkc xkcVar;
        kt9 U2;
        nt9 q;
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.EncryptedChat encryptedChat;
        boolean z;
        byte b = this.a;
        String str = "";
        TL_iv.pageTableCell pagetablecell = null;
        r5 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        byte b2 = 4;
        boolean z2 = false;
        boolean z3 = false;
        byte b3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                lb lbVar = (lb) obj;
                if (b3 == 0) {
                    lbVar.U1 = !lbVar.U1;
                } else if (b3 == 1) {
                    lbVar.V1 = !lbVar.V1;
                } else if (b3 == 2) {
                    lbVar.W1 = !lbVar.W1;
                }
                lbVar.O1.O(true);
                lbVar.y0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((nw1) obj).b[b3];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                f61 f61Var = ((c12) obj).h;
                if (f61Var != null) {
                    f61Var.c(b3);
                    break;
                }
                break;
            case 3:
                c36 c36Var = (c36) obj;
                c36Var.R.dismiss();
                int i = c36Var.d0;
                if (i >= 0) {
                    f71 f71Var = c36Var.e0;
                    int[] iArr = f71Var.c;
                    if (!f71Var.b) {
                        f71Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = uma.q().getInt(gp9.k(i2, "keep_media_type_"), f71.b(i2));
                        }
                    }
                    iArr[i] = b3;
                    uma.q().edit().putInt("keep_media_type_" + i, b3).apply();
                    z26 z26Var = c36Var.f0;
                    if (z26Var != null) {
                        z26Var.a(b3);
                        break;
                    }
                } else {
                    z26 z26Var2 = c36Var.f0;
                    if (z26Var2 != null) {
                        z26Var2.a(b3);
                        break;
                    }
                }
                break;
            case 4:
                m88 m88Var = (m88) obj;
                p78 p78Var = m88Var.E1;
                m88Var.T0 = b3;
                if (b3 == 1) {
                    m88Var.j0 = m88Var.h0;
                } else if (b3 == 4) {
                    m88Var.j0 = m88Var.i0;
                } else if (b3 == 2) {
                    m88Var.j0 = m88Var.f0;
                } else if (b3 == 3) {
                    m88Var.j0 = m88Var.g0;
                } else {
                    m88Var.j0 = m88Var.e0;
                }
                d6a d6aVar = (d6a) view.getTag();
                PhotoViewer.r0().T1(null, m88Var, null);
                if (b3 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(m88Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, p78Var);
                    break;
                } else if (b3 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(m88Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, p78Var);
                    break;
                } else if (b3 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(m88Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, p78Var);
                    break;
                } else if (b3 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = m88Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(d6aVar), p78Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = m88Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(d6aVar), p78Var);
                    break;
                }
            case 5:
                bu8 bu8Var = ((zt8) obj).b;
                if (bu8Var.r && (xkcVar = bu8Var.f) != null) {
                    xkcVar.a(Integer.valueOf(b3));
                    break;
                }
                break;
            case 6:
                final q92 q92Var = ((hq9) obj).a.a;
                ewb ewbVar = q92Var.c;
                cq9 cq9Var = q92Var.K;
                wl0 T2 = cq9Var.T2();
                byte b4 = 9;
                byte b5 = 7;
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 != 4) {
                            if (b3 != 7) {
                                if (b3 == 9) {
                                    cq9Var.w3();
                                    break;
                                }
                            } else {
                                if (T2 != null) {
                                    TL_iv.PageBlock pageBlock = T2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = q92Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                q92.o0(context, str, new tx1(q92Var, pageblockmath, b5), ewbVar);
                                break;
                            }
                        } else {
                            kt9 kt9Var = cq9Var.r4;
                            if (kt9Var == null && (U2 = cq9Var.U2()) != null && U2.getModel() != null) {
                                View findFocus = cq9Var.findFocus();
                                if ((findFocus instanceof pn9) && (q = U2.q((pn9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    cq9Var.i2(U2);
                                    if (U2.I.add(pagetablecell)) {
                                        U2.w.invalidate();
                                        U2.v();
                                    }
                                    kt9Var = U2;
                                }
                            }
                            if (kt9Var != null && kt9Var.getModel() != null && !kt9Var.I.isEmpty()) {
                                cq9Var.O4(kt9Var);
                                break;
                            } else {
                                cq9Var.U1(xt9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        uz5 uz5Var = q92Var.T;
                        if (uz5Var != null) {
                            uz5Var.v();
                        }
                        final uz5 I = uz5.I(q92Var, ewbVar, view);
                        I.h0 = true;
                        I.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, jh6.M0(2131753984, null), new b92(q92Var, T2, r11 ? (byte) 1 : (byte) 0));
                        I.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, jh6.M0(2131753991, null), new b92(q92Var, T2, (byte) 2));
                        I.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, jh6.M0(2131753988, null), new b92(q92Var, T2, (byte) 3));
                        I.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, jh6.M0(2131753986, null), new b92(q92Var, T2, b2));
                        I.i(T2 != null && (T2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, jh6.M0(2131753972, null), new i92(cq9Var, r11 ? (byte) 1 : (byte) 0));
                        boolean o2 = cq9Var.o2();
                        boolean r2 = cq9Var.r2();
                        if (o2 || r2) {
                            I.k();
                            if (o2) {
                                String M02 = jh6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: j92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        uz5 uz5Var2 = I;
                                        q92 q92Var2 = q92Var;
                                        switch (b6) {
                                            case 0:
                                                q92Var2.K.u3(false);
                                                uz5Var2.v();
                                                break;
                                            default:
                                                q92Var2.K.u3(true);
                                                uz5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (r2) {
                                String M03 = jh6.M0(2131753983, null);
                                final byte b6 = r11 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: j92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        uz5 uz5Var2 = I;
                                        q92 q92Var2 = q92Var;
                                        switch (b62) {
                                            case 0:
                                                q92Var2.K.u3(false);
                                                uz5Var2.v();
                                                break;
                                            default:
                                                q92Var2.K.u3(true);
                                                uz5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        q92Var.T = I;
                        break;
                    }
                } else {
                    int i3 = q92Var.J;
                    uz5 uz5Var2 = q92Var.T;
                    if (uz5Var2 != null) {
                        uz5Var2.v();
                    }
                    uz5 J = uz5.J(q92Var, ewbVar, view, true);
                    J.h0 = true;
                    uz5 M = J.M();
                    boolean z5 = (li7.s1(i3).E4() || djc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, jh6.M0(2131753742, null), new vo1(J, r11 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    q92Var.d0(M, T2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, jh6.M0(2131754015, null), uma.R0 + 2, J);
                    q92Var.d0(M, T2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, jh6.M0(2131754014, null), uma.R0 + 1, J);
                    q92Var.d0(M, T2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, jh6.M0(2131754013, null), uma.R0, J);
                    q92Var.d0(M, T2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, jh6.M0(2131754012, null), uma.R0 - 1, J);
                    q92Var.d0(M, T2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, jh6.M0(2131754011, null), uma.R0 - 2, J);
                    q92Var.d0(M, T2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, jh6.M0(2131754010, null), uma.R0 - 3, J);
                    boolean z6 = T2 != null && cq9.F3(T2.b);
                    io9 io9Var = new io9(q92Var.getContext(), R.drawable.iv_h1);
                    io9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, io9Var, jh6.M0(2131754016, null), new j20(J, M, b7));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, jh6.M0(2131753973, null), new b92(q92Var, T2, b7));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, jh6.M0(2131753981, null), new b92(q92Var, T2, (byte) 6));
                    boolean z7 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
                    io9 io9Var2 = new io9(q92Var.getContext(), R.drawable.iv_pullquote);
                    io9Var2.a(z5);
                    J.i(z7, 0, io9Var2, jh6.M0(2131753982, null), new b92(q92Var, T2, b5));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, jh6.M0(2131754040, null), new b92(q92Var, T2, (byte) 8));
                    boolean z8 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
                    io9 io9Var3 = new io9(q92Var.getContext(), R.drawable.iv_footer);
                    io9Var3.a(z5);
                    J.i(z8, 0, io9Var3, jh6.M0(2131754017, null), new b92(q92Var, T2, b4));
                    J.c0();
                    q92Var.T = J;
                    break;
                }
                break;
            default:
                final era eraVar = (era) obj;
                zna znaVar = eraVar.a0;
                pqa pqaVar = eraVar.U;
                ewb ewbVar2 = eraVar.I1;
                long j = eraVar.m1;
                SparseArray[] sparseArrayArr = eraVar.c1;
                e eVar = eraVar.y1;
                if (b3 == 101) {
                    byte b8 = 13;
                    if (!era.m0(eraVar.getSelectedTab()) && eraVar.getSelectedTab() != 13) {
                        if (eraVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((a1a) arrayList6.get(i4)).a;
                                if (pqaVar.x.contains(Long.valueOf(j2))) {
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
                                    TLRPC.Chat M04 = eVar.getMessagesController().M0(Long.valueOf(-longValue));
                                    z = z9;
                                    if (M04 != null) {
                                        str = M04.title;
                                        z = z9;
                                    }
                                } else if (longValue >= 0) {
                                    TLRPC.User X1 = eVar.getMessagesController().X1(l);
                                    z = z9;
                                    if (X1 != null) {
                                        if (rjc.u(X1)) {
                                            str = jh6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = rjc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eraVar.getContext());
                            String a0 = arrayList7.size() == 1 ? jh6.a0(null, null, z ? 2131752040 : 2131752036, str) : jh6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = a0;
                            ceVar.U = arrayList7.size() == 1 ? jh6.a0(null, null, z ? 2131752041 : 2131752042, str) : jh6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = jh6.M0(2131745979, null);
                            final byte b9 = r11 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new ud() { // from class: ona
                                @Override // ud
                                public final void p(ce ceVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    era eraVar2 = eraVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = eraVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, eraVar2.m1);
                                            m41.b0(eVar2).Q(R.raw.ic_delete, 36, jh6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            eraVar2.F(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                eraVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            eraVar2.F(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            eVar.showDialog(ceVar);
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, null);
                                break;
                            }
                        } else {
                            if (fi3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (fi3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            ck.y(eVar, user, M0, encryptedChat, null, eraVar.f1, null, eraVar.c1, null, 0, 0, null, new cna(eraVar, (byte) 15), null, eraVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (eraVar.o0() && znaVar != null && znaVar.getCurrentList() != null) {
                            zdb currentList = znaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((ca7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ewbVar2, eraVar.getContext());
                                String M06 = jh6.M0(arrayList8.size() > 1 ? 2131751519 : 2131751523, null);
                                ce ceVar2 = alertDialog$Builder2.a;
                                ceVar2.S = M06;
                                ceVar2.U = jh6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(jh6.M0(2131751557, null), new zb8(eraVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(jh6.M0(2131752564, null), new sma((byte) 2));
                                ceVar2.show();
                                ceVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((ca7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ewbVar2, eraVar.getContext());
                                String M07 = jh6.M0(arrayList9.size() > 1 ? 2131751448 : 2131751446, null);
                                ce ceVar3 = alertDialog$Builder3.a;
                                ceVar3.S = M07;
                                ceVar3.U = jh6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = jh6.M0(2131751557, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new ud() { // from class: ona
                                    @Override // ud
                                    public final void p(ce ceVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        era eraVar2 = eraVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = eraVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, eraVar2.m1);
                                                m41.b0(eVar2).Q(R.raw.ic_delete, 36, jh6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                eraVar2.F(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    eraVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                eraVar2.F(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(jh6.M0(2131752564, null), new sma((byte) 3));
                                ceVar3.show();
                                ceVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b3 == 100) {
                    if (eraVar.h1 != null) {
                        li7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = eraVar.h1;
                        messagesController.getClass();
                        if (li7.Q2(userFull)) {
                            xl5 xl5Var = eraVar.H1;
                            if (xl5Var != null) {
                                xl5Var.u(jh6.M0(2131750488, null));
                                eraVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (eraVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(eraVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            xl5 xl5Var2 = eraVar.H1;
                            if (xl5Var2 != null) {
                                xl5Var2.u((!ve2.T(M09) || M09.megagroup) ? jh6.M0(2131750489, null) : jh6.M0(2131750490, null));
                                eraVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (eraVar.g0()) {
                        xl5 xl5Var3 = eraVar.H1;
                        if (xl5Var3 != null) {
                            xl5Var3.u(jh6.M0(2131750491, "ForwardsRestrictedInfoBot"));
                            eraVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        am3 am3Var = new am3(bundle);
                        am3Var.E2 = new ena(eraVar);
                        eVar.presentFragment(am3Var);
                        break;
                    }
                } else if (b3 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        ca7 ca7Var = (ca7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = ca7.B0(ca7Var.k);
                        if (fi3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (fi3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", ca7Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        hw1 hw1Var = new hw1(bundle2);
                        hw1Var.e8 = ca7Var.f1();
                        long j3 = eraVar.G;
                        if (j3 != 0) {
                            zr4.a(hw1Var, yk7.a(B0, j3));
                            bundle2.putInt("message_id", ca7Var.f1());
                        }
                        eVar.presentFragment(hw1Var, false);
                        break;
                    }
                } else if (b3 == 103 || b3 == 104) {
                    if (eraVar.getClosestTab() != 8) {
                        b1a F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((a1a) arrayList10.get(i7)).a;
                            if (pqaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b3 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                ypa[] ypaVarArr = eraVar.n0;
                                if (i8 < ypaVarArr.length) {
                                    ypa ypaVar = ypaVarArr[i8];
                                    if (ypaVar.F == 11) {
                                        ypaVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new da6(33, eVar.getCurrentAccount(), null, eraVar.getContext(), eVar));
                        }
                        eraVar.F(true);
                        break;
                    } else {
                        mpa mpaVar = eraVar.f0;
                        if (mpaVar != null && mpaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((ca7) sparseArrayArr[0].valueAt(i9)).f1()));
                            }
                            eraVar.e1(arrayList12, b3 == 103);
                            eraVar.F(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
