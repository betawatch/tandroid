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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hb(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gfc gfcVar;
        fo9 Q2;
        io9 q;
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
        byte b3 = 2;
        boolean z2 = false;
        boolean z3 = false;
        byte b4 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ib ibVar = (ib) obj;
                if (b4 == 0) {
                    ibVar.Y1 = !ibVar.Y1;
                } else if (b4 == 1) {
                    ibVar.Z1 = !ibVar.Z1;
                } else if (b4 == 2) {
                    ibVar.a2 = !ibVar.a2;
                }
                ibVar.S1.O(true);
                ibVar.E0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((iv1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                x41 x41Var = ((yz1) obj).h;
                if (x41Var != null) {
                    x41Var.h(b4);
                    break;
                }
                break;
            case 3:
                py5 py5Var = (py5) obj;
                py5Var.R.dismiss();
                int i = py5Var.d0;
                if (i >= 0) {
                    x51 x51Var = py5Var.e0;
                    int[] iArr = x51Var.c;
                    if (!x51Var.b) {
                        x51Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = kha.q().getInt(ck9.k(i2, "keep_media_type_"), x51.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    kha.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    my5 my5Var = py5Var.f0;
                    if (my5Var != null) {
                        my5Var.a(b4);
                        break;
                    }
                } else {
                    my5 my5Var2 = py5Var.f0;
                    if (my5Var2 != null) {
                        my5Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                z28 z28Var = (z28) obj;
                d28 d28Var = z28Var.E1;
                z28Var.T0 = b4;
                if (b4 == 1) {
                    z28Var.j0 = z28Var.h0;
                } else if (b4 == 4) {
                    z28Var.j0 = z28Var.i0;
                } else if (b4 == 2) {
                    z28Var.j0 = z28Var.f0;
                } else if (b4 == 3) {
                    z28Var.j0 = z28Var.g0;
                } else {
                    z28Var.j0 = z28Var.e0;
                }
                z0a z0aVar = (z0a) view.getTag();
                PhotoViewer.q0().T1(null, z28Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(z28Var.k1);
                    PhotoViewer.q0().j1(arrayList, 0, d28Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(z28Var.m1);
                    PhotoViewer.q0().j1(arrayList2, 0, d28Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(z28Var.n1);
                    PhotoViewer.q0().j1(arrayList3, 0, d28Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    ArrayList arrayList4 = z28Var.j1;
                    q0.j1(arrayList4, arrayList4.indexOf(z0aVar), d28Var);
                    break;
                } else {
                    PhotoViewer q02 = PhotoViewer.q0();
                    ArrayList arrayList5 = z28Var.l1;
                    q02.j1(arrayList5, arrayList5.indexOf(z0aVar), d28Var);
                    break;
                }
            case 5:
                no8 no8Var = ((lo8) obj).b;
                if (no8Var.r && (gfcVar = no8Var.f) != null) {
                    gfcVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final b82 b82Var = ((cl9) obj).a.a;
                kqb kqbVar = b82Var.a;
                xk9 xk9Var = b82Var.r;
                mk0 P2 = xk9Var.P2();
                byte b5 = 6;
                byte b6 = 9;
                byte b7 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    xk9Var.s3();
                                    break;
                                }
                            } else {
                                if (P2 != null) {
                                    TL_iv.PageBlock pageBlock = P2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = b82Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                b82.W(context, str, new ux1(b82Var, pageblockmath, b5), kqbVar);
                                break;
                            }
                        } else {
                            fo9 fo9Var = xk9Var.q4;
                            if (fo9Var == null && (Q2 = xk9Var.Q2()) != null && Q2.getModel() != null) {
                                View findFocus = xk9Var.findFocus();
                                if ((findFocus instanceof mi9) && (q = Q2.q((mi9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    xk9Var.e2(Q2);
                                    if (Q2.I.add(pagetablecell)) {
                                        Q2.w.invalidate();
                                        Q2.v();
                                    }
                                    fo9Var = Q2;
                                }
                            }
                            if (fo9Var != null && fo9Var.getModel() != null && !fo9Var.I.isEmpty()) {
                                xk9Var.K4(fo9Var);
                                break;
                            } else {
                                xk9Var.Q1(so9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        gv5 gv5Var = b82Var.I;
                        if (gv5Var != null) {
                            gv5Var.v();
                        }
                        final gv5 I = gv5.I(b82Var, kqbVar, view);
                        I.b0 = true;
                        I.i(P2 == null || !P2.b(), R.drawable.field_carret_empty, null, sc6.M0(2131753984, null), new m72(b82Var, P2, r11 ? (byte) 1 : (byte) 0));
                        I.i((P2 == null || !P2.b() || P2.a() || P2.c()) ? false : true, R.drawable.iv_list, null, sc6.M0(2131753991, null), new m72(b82Var, P2, b3));
                        I.i(P2 != null && P2.b() && !P2.a() && P2.c(), R.drawable.iv_ordered_list, null, sc6.M0(2131753988, null), new m72(b82Var, P2, (byte) 3));
                        I.i(P2 != null && P2.b() && P2.a() && !P2.c(), R.drawable.iv_todo, null, sc6.M0(2131753986, null), new m72(b82Var, P2, b2));
                        I.i(P2 != null && (P2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, sc6.M0(2131753972, null), new s72(xk9Var, r11 ? (byte) 1 : (byte) 0));
                        boolean k2 = xk9Var.k2();
                        boolean n2 = xk9Var.n2();
                        if (k2 || n2) {
                            I.k();
                            if (k2) {
                                String M02 = sc6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: t72
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = z4;
                                        gv5 gv5Var2 = I;
                                        b82 b82Var2 = b82Var;
                                        switch (b8) {
                                            case 0:
                                                b82Var2.r.q3(false);
                                                gv5Var2.v();
                                                break;
                                            default:
                                                b82Var2.r.q3(true);
                                                gv5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (n2) {
                                String M03 = sc6.M0(2131753983, null);
                                final byte b8 = r11 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: t72
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b82 = b8;
                                        gv5 gv5Var2 = I;
                                        b82 b82Var2 = b82Var;
                                        switch (b82) {
                                            case 0:
                                                b82Var2.r.q3(false);
                                                gv5Var2.v();
                                                break;
                                            default:
                                                b82Var2.r.q3(true);
                                                gv5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.f0 = true;
                        I.c0();
                        b82Var.I = I;
                        break;
                    }
                } else {
                    int i3 = b82Var.n;
                    gv5 gv5Var2 = b82Var.I;
                    if (gv5Var2 != null) {
                        gv5Var2.v();
                    }
                    gv5 J = gv5.J(b82Var, kqbVar, view, true);
                    J.b0 = true;
                    gv5 M = J.M();
                    boolean z5 = (ce7.s1(i3).D4() || pdc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, sc6.M0(2131753741, null), new xn1(J, r11 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    b82Var.O(M, P2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, sc6.M0(2131754015, null), kha.S0 + 2, J);
                    b82Var.O(M, P2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, sc6.M0(2131754014, null), kha.S0 + 1, J);
                    b82Var.O(M, P2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, sc6.M0(2131754013, null), kha.S0, J);
                    b82Var.O(M, P2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, sc6.M0(2131754012, null), kha.S0 - 1, J);
                    b82Var.O(M, P2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, sc6.M0(2131754011, null), kha.S0 - 2, J);
                    b82Var.O(M, P2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, sc6.M0(2131754010, null), kha.S0 - 3, J);
                    boolean z6 = P2 != null && xk9.B3(P2.b);
                    ej9 ej9Var = new ej9(b82Var.getContext(), R.drawable.iv_h1);
                    ej9Var.a(z5);
                    byte b9 = 5;
                    J.i(z6, 0, ej9Var, sc6.M0(2131754016, null), new b10(J, M, b9));
                    J.i(P2 != null && (P2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, sc6.M0(2131753973, null), new m72(b82Var, P2, b9));
                    J.i(P2 != null && (P2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, sc6.M0(2131753981, null), new m72(b82Var, P2, b5));
                    boolean z7 = P2 != null && (P2.b instanceof TL_iv.pageBlockPullquote);
                    ej9 ej9Var2 = new ej9(b82Var.getContext(), R.drawable.iv_pullquote);
                    ej9Var2.a(z5);
                    J.i(z7, 0, ej9Var2, sc6.M0(2131753982, null), new m72(b82Var, P2, b7));
                    J.i(P2 != null && (P2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, sc6.M0(2131754040, null), new m72(b82Var, P2, (byte) 8));
                    boolean z8 = P2 != null && (P2.b instanceof TL_iv.pageBlockFooter);
                    ej9 ej9Var3 = new ej9(b82Var.getContext(), R.drawable.iv_footer);
                    ej9Var3.a(z5);
                    J.i(z8, 0, ej9Var3, sc6.M0(2131754017, null), new m72(b82Var, P2, b6));
                    J.c0();
                    b82Var.I = J;
                    break;
                }
                break;
            default:
                final sla slaVar = (sla) obj;
                oia oiaVar = slaVar.a0;
                dla dlaVar = slaVar.U;
                kqb kqbVar2 = slaVar.I1;
                long j = slaVar.m1;
                SparseArray[] sparseArrayArr = slaVar.c1;
                e eVar = slaVar.y1;
                if (b4 == 101) {
                    byte b10 = 13;
                    if (!sla.j0(slaVar.getSelectedTab()) && slaVar.getSelectedTab() != 13) {
                        if (slaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((vv9) arrayList6.get(i4)).a;
                                if (dlaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (cec.u(X1)) {
                                            str = sc6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = cec.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar2, slaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? sc6.a0(null, null, z ? 2131752038 : 2131752034, str) : sc6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = a0;
                            hdVar.U = arrayList7.size() == 1 ? sc6.a0(null, null, z ? 2131752039 : 2131752040, str) : sc6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = sc6.M0(2131746040, null);
                            final byte b11 = r11 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new ed() { // from class: cia
                                @Override // ed
                                public final void w(hd hdVar2, int i5) {
                                    byte b12 = b11;
                                    ArrayList arrayList8 = arrayList7;
                                    sla slaVar2 = slaVar;
                                    switch (b12) {
                                        case 0:
                                            e eVar2 = slaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, slaVar2.m1);
                                            e31.b0(eVar2).Q(R.raw.ic_delete, 36, sc6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            slaVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                slaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            slaVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            eVar.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                nrb.X(textView, pqb.q7, null);
                                break;
                            }
                        } else {
                            if (fg3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (fg3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            ij.y(eVar, user, M0, encryptedChat, null, slaVar.f1, null, slaVar.c1, null, 0, 0, null, new sha(slaVar, b10), null, slaVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (slaVar.l0() && oiaVar != null && oiaVar.getCurrentList() != null) {
                            f8b currentList = oiaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((y57) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, kqbVar2, slaVar.getContext());
                                String M06 = sc6.M0(arrayList8.size() > 1 ? 2131751517 : 2131751521, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.S = M06;
                                hdVar2.U = sc6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(sc6.M0(2131751555, null), new n68(slaVar, currentList, arrayList8, b10));
                                alertDialog$Builder2.g(sc6.M0(2131752562, null), new eu9((byte) 17));
                                hdVar2.show();
                                hdVar2.h();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((y57) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, kqbVar2, slaVar.getContext());
                                String M07 = sc6.M0(arrayList9.size() > 1 ? 2131751446 : 2131751444, null);
                                hd hdVar3 = alertDialog$Builder3.a;
                                hdVar3.S = M07;
                                hdVar3.U = sc6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = sc6.M0(2131751555, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new ed() { // from class: cia
                                    @Override // ed
                                    public final void w(hd hdVar22, int i52) {
                                        byte b12 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        sla slaVar2 = slaVar;
                                        switch (b12) {
                                            case 0:
                                                e eVar2 = slaVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, slaVar2.m1);
                                                e31.b0(eVar2).Q(R.raw.ic_delete, 36, sc6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                slaVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    slaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                slaVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(sc6.M0(2131752562, null), new eu9((byte) 18));
                                hdVar3.show();
                                hdVar3.h();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (slaVar.h1 != null) {
                        ce7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = slaVar.h1;
                        messagesController.getClass();
                        if (ce7.Q2(userFull)) {
                            jh5 jh5Var = slaVar.H1;
                            if (jh5Var != null) {
                                jh5Var.u(sc6.M0(2131750486, null));
                                slaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (slaVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(slaVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            jh5 jh5Var2 = slaVar.H1;
                            if (jh5Var2 != null) {
                                jh5Var2.u((!fd2.T(M09) || M09.megagroup) ? sc6.M0(2131750487, null) : sc6.M0(2131750488, null));
                                slaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (slaVar.e0()) {
                        jh5 jh5Var3 = slaVar.H1;
                        if (jh5Var3 != null) {
                            jh5Var3.u(sc6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            slaVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        dk3 dk3Var = new dk3(bundle);
                        dk3Var.E2 = new tha(slaVar);
                        eVar.presentFragment(dk3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        y57 y57Var = (y57) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = y57.B0(y57Var.k);
                        if (fg3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (fg3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", y57Var.e1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        cv1 cv1Var = new cv1(bundle2);
                        cv1Var.d8 = y57Var.e1();
                        long j3 = slaVar.G;
                        if (j3 != 0) {
                            pp4.a(cv1Var, qg7.a(B0, j3));
                            bundle2.putInt("message_id", y57Var.e1());
                        }
                        eVar.presentFragment(cv1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (slaVar.getClosestTab() != 8) {
                        wv9 F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((vv9) arrayList10.get(i7)).a;
                            if (dlaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                nka[] nkaVarArr = slaVar.n0;
                                if (i8 < nkaVarArr.length) {
                                    nka nkaVar = nkaVarArr[i8];
                                    if (nkaVar.F == 11) {
                                        nkaVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new o56(33, eVar.getCurrentAccount(), null, slaVar.getContext(), eVar));
                        }
                        slaVar.E(true);
                        break;
                    } else {
                        cka ckaVar = slaVar.f0;
                        if (ckaVar != null && ckaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((y57) sparseArrayArr[0].valueAt(i9)).e1()));
                            }
                            slaVar.a1(arrayList12, b4 == 103);
                            slaVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
