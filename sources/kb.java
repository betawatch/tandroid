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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        mkc mkcVar;
        ws9 U2;
        zs9 q;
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
                View.OnClickListener onClickListener = ((mw1) obj).b[b3];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                a61 a61Var = ((b12) obj).h;
                if (a61Var != null) {
                    a61Var.c(b3);
                    break;
                }
                break;
            case 3:
                z16 z16Var = (z16) obj;
                z16Var.R.dismiss();
                int i = z16Var.d0;
                if (i >= 0) {
                    a71 a71Var = z16Var.e0;
                    int[] iArr = a71Var.c;
                    if (!a71Var.b) {
                        a71Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = fma.q().getInt(to9.k(i2, "keep_media_type_"), a71.b(i2));
                        }
                    }
                    iArr[i] = b3;
                    fma.q().edit().putInt("keep_media_type_" + i, b3).apply();
                    w16 w16Var = z16Var.f0;
                    if (w16Var != null) {
                        w16Var.a(b3);
                        break;
                    }
                } else {
                    w16 w16Var2 = z16Var.f0;
                    if (w16Var2 != null) {
                        w16Var2.a(b3);
                        break;
                    }
                }
                break;
            case 4:
                r78 r78Var = (r78) obj;
                v68 v68Var = r78Var.E1;
                r78Var.T0 = b3;
                if (b3 == 1) {
                    r78Var.j0 = r78Var.h0;
                } else if (b3 == 4) {
                    r78Var.j0 = r78Var.i0;
                } else if (b3 == 2) {
                    r78Var.j0 = r78Var.f0;
                } else if (b3 == 3) {
                    r78Var.j0 = r78Var.g0;
                } else {
                    r78Var.j0 = r78Var.e0;
                }
                r5a r5aVar = (r5a) view.getTag();
                PhotoViewer.r0().T1(null, r78Var, null);
                if (b3 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(r78Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, v68Var);
                    break;
                } else if (b3 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(r78Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, v68Var);
                    break;
                } else if (b3 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(r78Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, v68Var);
                    break;
                } else if (b3 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = r78Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(r5aVar), v68Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = r78Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(r5aVar), v68Var);
                    break;
                }
            case 5:
                ft8 ft8Var = ((dt8) obj).b;
                if (ft8Var.r && (mkcVar = ft8Var.f) != null) {
                    mkcVar.a(Integer.valueOf(b3));
                    break;
                }
                break;
            case 6:
                final o92 o92Var = ((tp9) obj).a.a;
                nvb nvbVar = o92Var.c;
                op9 op9Var = o92Var.K;
                ql0 T2 = op9Var.T2();
                byte b4 = 6;
                byte b5 = 9;
                byte b6 = 7;
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 != 4) {
                            if (b3 != 7) {
                                if (b3 == 9) {
                                    op9Var.w3();
                                    break;
                                }
                            } else {
                                if (T2 != null) {
                                    TL_iv.PageBlock pageBlock = T2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = o92Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                o92.o0(context, str, new yy1(o92Var, pageblockmath, b4), nvbVar);
                                break;
                            }
                        } else {
                            ws9 ws9Var = op9Var.r4;
                            if (ws9Var == null && (U2 = op9Var.U2()) != null && U2.getModel() != null) {
                                View findFocus = op9Var.findFocus();
                                if ((findFocus instanceof en9) && (q = U2.q((en9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    op9Var.i2(U2);
                                    if (U2.I.add(pagetablecell)) {
                                        U2.w.invalidate();
                                        U2.v();
                                    }
                                    ws9Var = U2;
                                }
                            }
                            if (ws9Var != null && ws9Var.getModel() != null && !ws9Var.I.isEmpty()) {
                                op9Var.O4(ws9Var);
                                break;
                            } else {
                                op9Var.U1(kt9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        sy5 sy5Var = o92Var.T;
                        if (sy5Var != null) {
                            sy5Var.v();
                        }
                        final sy5 I = sy5.I(o92Var, nvbVar, view);
                        I.h0 = true;
                        I.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, fg6.M0(2131753984, null), new z82(o92Var, T2, r11 ? (byte) 1 : (byte) 0));
                        I.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, fg6.M0(2131753991, null), new z82(o92Var, T2, (byte) 2));
                        I.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, fg6.M0(2131753988, null), new z82(o92Var, T2, (byte) 3));
                        I.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, fg6.M0(2131753986, null), new z82(o92Var, T2, b2));
                        I.i(T2 != null && (T2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, fg6.M0(2131753972, null), new g92(op9Var, r11 ? (byte) 1 : (byte) 0));
                        boolean o2 = op9Var.o2();
                        boolean r2 = op9Var.r2();
                        if (o2 || r2) {
                            I.k();
                            if (o2) {
                                String M02 = fg6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: h92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = z4;
                                        sy5 sy5Var2 = I;
                                        o92 o92Var2 = o92Var;
                                        switch (b7) {
                                            case 0:
                                                o92Var2.K.u3(false);
                                                sy5Var2.v();
                                                break;
                                            default:
                                                o92Var2.K.u3(true);
                                                sy5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (r2) {
                                String M03 = fg6.M0(2131753983, null);
                                final byte b7 = r11 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: h92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b7;
                                        sy5 sy5Var2 = I;
                                        o92 o92Var2 = o92Var;
                                        switch (b72) {
                                            case 0:
                                                o92Var2.K.u3(false);
                                                sy5Var2.v();
                                                break;
                                            default:
                                                o92Var2.K.u3(true);
                                                sy5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        o92Var.T = I;
                        break;
                    }
                } else {
                    int i3 = o92Var.J;
                    sy5 sy5Var2 = o92Var.T;
                    if (sy5Var2 != null) {
                        sy5Var2.v();
                    }
                    sy5 J = sy5.J(o92Var, nvbVar, view, true);
                    J.h0 = true;
                    sy5 M = J.M();
                    boolean z5 = (qh7.s1(i3).E4() || uic.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, fg6.M0(2131753741, null), new uo1(J, r11 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    o92Var.d0(M, T2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, fg6.M0(2131754015, null), fma.R0 + 2, J);
                    o92Var.d0(M, T2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, fg6.M0(2131754014, null), fma.R0 + 1, J);
                    o92Var.d0(M, T2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, fg6.M0(2131754013, null), fma.R0, J);
                    o92Var.d0(M, T2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, fg6.M0(2131754012, null), fma.R0 - 1, J);
                    o92Var.d0(M, T2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, fg6.M0(2131754011, null), fma.R0 - 2, J);
                    o92Var.d0(M, T2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, fg6.M0(2131754010, null), fma.R0 - 3, J);
                    boolean z6 = T2 != null && op9.F3(T2.b);
                    wn9 wn9Var = new wn9(o92Var.getContext(), R.drawable.iv_h1);
                    wn9Var.a(z5);
                    byte b8 = 5;
                    J.i(z6, 0, wn9Var, fg6.M0(2131754016, null), new f20(J, M, b8));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, fg6.M0(2131753973, null), new z82(o92Var, T2, b8));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, fg6.M0(2131753981, null), new z82(o92Var, T2, b4));
                    boolean z7 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
                    wn9 wn9Var2 = new wn9(o92Var.getContext(), R.drawable.iv_pullquote);
                    wn9Var2.a(z5);
                    J.i(z7, 0, wn9Var2, fg6.M0(2131753982, null), new z82(o92Var, T2, b6));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, fg6.M0(2131754040, null), new z82(o92Var, T2, (byte) 8));
                    boolean z8 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
                    wn9 wn9Var3 = new wn9(o92Var.getContext(), R.drawable.iv_footer);
                    wn9Var3.a(z5);
                    J.i(z8, 0, wn9Var3, fg6.M0(2131754017, null), new z82(o92Var, T2, b5));
                    J.c0();
                    o92Var.T = J;
                    break;
                }
                break;
            default:
                final oqa oqaVar = (oqa) obj;
                lna lnaVar = oqaVar.a0;
                zpa zpaVar = oqaVar.U;
                nvb nvbVar2 = oqaVar.I1;
                long j = oqaVar.m1;
                SparseArray[] sparseArrayArr = oqaVar.c1;
                e eVar = oqaVar.y1;
                if (b3 == 101) {
                    byte b9 = 13;
                    if (!oqa.m0(oqaVar.getSelectedTab()) && oqaVar.getSelectedTab() != 13) {
                        if (oqaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((o0a) arrayList6.get(i4)).a;
                                if (zpaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (ijc.u(X1)) {
                                            str = fg6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = ijc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, oqaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? fg6.a0(null, null, z ? 2131752039 : 2131752035, str) : fg6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = a0;
                            wdVar.U = arrayList7.size() == 1 ? fg6.a0(null, null, z ? 2131752040 : 2131752041, str) : fg6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = fg6.M0(2131745996, null);
                            final byte b10 = r11 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new td() { // from class: zma
                                @Override // td
                                public final void r(wd wdVar2, int i5) {
                                    byte b11 = b10;
                                    ArrayList arrayList8 = arrayList7;
                                    oqa oqaVar2 = oqaVar;
                                    switch (b11) {
                                        case 0:
                                            e eVar2 = oqaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, oqaVar2.m1);
                                            h41.b0(eVar2).Q(R.raw.ic_delete, 36, fg6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            oqaVar2.F(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                oqaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            oqaVar2.F(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            eVar.showDialog(wdVar);
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, null);
                                break;
                            }
                        } else {
                            if (ai3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (ai3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            xj.y(eVar, user, M0, encryptedChat, null, oqaVar.f1, null, oqaVar.c1, null, 0, 0, null, new nma(oqaVar, (byte) 15), null, oqaVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (oqaVar.o0() && lnaVar != null && lnaVar.getCurrentList() != null) {
                            idb currentList = lnaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((k97) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, nvbVar2, oqaVar.getContext());
                                String M06 = fg6.M0(arrayList8.size() > 1 ? 2131751518 : 2131751522, null);
                                wd wdVar2 = alertDialog$Builder2.a;
                                wdVar2.S = M06;
                                wdVar2.U = fg6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(fg6.M0(2131751556, null), new db8(oqaVar, currentList, arrayList8, b9));
                                alertDialog$Builder2.g(fg6.M0(2131752563, null), new dma((byte) 1));
                                wdVar2.show();
                                wdVar2.k();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((k97) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, nvbVar2, oqaVar.getContext());
                                String M07 = fg6.M0(arrayList9.size() > 1 ? 2131751447 : 2131751445, null);
                                wd wdVar3 = alertDialog$Builder3.a;
                                wdVar3.S = M07;
                                wdVar3.U = fg6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = fg6.M0(2131751556, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new td() { // from class: zma
                                    @Override // td
                                    public final void r(wd wdVar22, int i52) {
                                        byte b11 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        oqa oqaVar2 = oqaVar;
                                        switch (b11) {
                                            case 0:
                                                e eVar2 = oqaVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, oqaVar2.m1);
                                                h41.b0(eVar2).Q(R.raw.ic_delete, 36, fg6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                oqaVar2.F(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    oqaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                oqaVar2.F(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(fg6.M0(2131752563, null), new dma((byte) 2));
                                wdVar3.show();
                                wdVar3.k();
                                break;
                            }
                        }
                    }
                } else if (b3 == 100) {
                    if (oqaVar.h1 != null) {
                        qh7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = oqaVar.h1;
                        messagesController.getClass();
                        if (qh7.Q2(userFull)) {
                            uk5 uk5Var = oqaVar.H1;
                            if (uk5Var != null) {
                                uk5Var.u(fg6.M0(2131750487, null));
                                oqaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (oqaVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(oqaVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            uk5 uk5Var2 = oqaVar.H1;
                            if (uk5Var2 != null) {
                                uk5Var2.u((!se2.T(M09) || M09.megagroup) ? fg6.M0(2131750488, null) : fg6.M0(2131750489, null));
                                oqaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (oqaVar.g0()) {
                        uk5 uk5Var3 = oqaVar.H1;
                        if (uk5Var3 != null) {
                            uk5Var3.u(fg6.M0(2131750490, "ForwardsRestrictedInfoBot"));
                            oqaVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        xl3 xl3Var = new xl3(bundle);
                        xl3Var.E2 = new pma(oqaVar);
                        eVar.presentFragment(xl3Var);
                        break;
                    }
                } else if (b3 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        k97 k97Var = (k97) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = k97.B0(k97Var.k);
                        if (ai3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (ai3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", k97Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        gw1 gw1Var = new gw1(bundle2);
                        gw1Var.e8 = k97Var.f1();
                        long j3 = oqaVar.G;
                        if (j3 != 0) {
                            vr4.a(gw1Var, fk7.a(B0, j3));
                            bundle2.putInt("message_id", k97Var.f1());
                        }
                        eVar.presentFragment(gw1Var, false);
                        break;
                    }
                } else if (b3 == 103 || b3 == 104) {
                    if (oqaVar.getClosestTab() != 8) {
                        p0a F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((o0a) arrayList10.get(i7)).a;
                            if (zpaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b3 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                jpa[] jpaVarArr = oqaVar.n0;
                                if (i8 < jpaVarArr.length) {
                                    jpa jpaVar = jpaVarArr[i8];
                                    if (jpaVar.F == 11) {
                                        jpaVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new z86(33, eVar.getCurrentAccount(), null, oqaVar.getContext(), eVar));
                        }
                        oqaVar.F(true);
                        break;
                    } else {
                        yoa yoaVar = oqaVar.f0;
                        if (yoaVar != null && yoaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((k97) sparseArrayArr[0].valueAt(i9)).f1()));
                            }
                            oqaVar.e1(arrayList12, b3 == 103);
                            oqaVar.F(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
