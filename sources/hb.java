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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        vhc vhcVar;
        rq9 T2;
        uq9 q;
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
                    ibVar.U1 = !ibVar.U1;
                } else if (b4 == 1) {
                    ibVar.V1 = !ibVar.V1;
                } else if (b4 == 2) {
                    ibVar.W1 = !ibVar.W1;
                }
                ibVar.O1.O(true);
                ibVar.y0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((uv1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                i51 i51Var = ((j02) obj).h;
                if (i51Var != null) {
                    i51Var.h(b4);
                    break;
                }
                break;
            case 3:
                p06 p06Var = (p06) obj;
                p06Var.R.dismiss();
                int i = p06Var.d0;
                if (i >= 0) {
                    i61 i61Var = p06Var.e0;
                    int[] iArr = i61Var.c;
                    if (!i61Var.b) {
                        i61Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = wja.q().getInt(nm9.j(i2, "keep_media_type_"), i61.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    wja.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    m06 m06Var = p06Var.f0;
                    if (m06Var != null) {
                        m06Var.a(b4);
                        break;
                    }
                } else {
                    m06 m06Var2 = p06Var.f0;
                    if (m06Var2 != null) {
                        m06Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                l58 l58Var = (l58) obj;
                o48 o48Var = l58Var.E1;
                l58Var.T0 = b4;
                if (b4 == 1) {
                    l58Var.j0 = l58Var.h0;
                } else if (b4 == 4) {
                    l58Var.j0 = l58Var.i0;
                } else if (b4 == 2) {
                    l58Var.j0 = l58Var.f0;
                } else if (b4 == 3) {
                    l58Var.j0 = l58Var.g0;
                } else {
                    l58Var.j0 = l58Var.e0;
                }
                j3a j3aVar = (j3a) view.getTag();
                PhotoViewer.r0().T1(null, l58Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(l58Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, o48Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(l58Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, o48Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(l58Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, o48Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = l58Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(j3aVar), o48Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = l58Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(j3aVar), o48Var);
                    break;
                }
            case 5:
                ar8 ar8Var = ((yq8) obj).b;
                if (ar8Var.r && (vhcVar = ar8Var.f) != null) {
                    vhcVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final w82 w82Var = ((nn9) obj).a.a;
                atb atbVar = w82Var.c;
                in9 in9Var = w82Var.K;
                xk0 S2 = in9Var.S2();
                byte b5 = 6;
                byte b6 = 9;
                byte b7 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    in9Var.v3();
                                    break;
                                }
                            } else {
                                if (S2 != null) {
                                    TL_iv.PageBlock pageBlock = S2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = w82Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                w82.o0(context, str, new gy1(w82Var, pageblockmath, b5), atbVar);
                                break;
                            }
                        } else {
                            rq9 rq9Var = in9Var.q4;
                            if (rq9Var == null && (T2 = in9Var.T2()) != null && T2.getModel() != null) {
                                View findFocus = in9Var.findFocus();
                                if ((findFocus instanceof xk9) && (q = T2.q((xk9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    in9Var.h2(T2);
                                    if (T2.I.add(pagetablecell)) {
                                        T2.w.invalidate();
                                        T2.v();
                                    }
                                    rq9Var = T2;
                                }
                            }
                            if (rq9Var != null && rq9Var.getModel() != null && !rq9Var.I.isEmpty()) {
                                in9Var.N4(rq9Var);
                                break;
                            } else {
                                in9Var.T1(er9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        hx5 hx5Var = w82Var.T;
                        if (hx5Var != null) {
                            hx5Var.v();
                        }
                        final hx5 I = hx5.I(w82Var, atbVar, view);
                        I.b0 = true;
                        I.i(S2 == null || !S2.b(), R.drawable.field_carret_empty, null, ue6.M0(2131753984, null), new h82(w82Var, S2, r11 ? (byte) 1 : (byte) 0));
                        I.i((S2 == null || !S2.b() || S2.a() || S2.c()) ? false : true, R.drawable.iv_list, null, ue6.M0(2131753991, null), new h82(w82Var, S2, b3));
                        I.i(S2 != null && S2.b() && !S2.a() && S2.c(), R.drawable.iv_ordered_list, null, ue6.M0(2131753988, null), new h82(w82Var, S2, (byte) 3));
                        I.i(S2 != null && S2.b() && S2.a() && !S2.c(), R.drawable.iv_todo, null, ue6.M0(2131753986, null), new h82(w82Var, S2, b2));
                        I.i(S2 != null && (S2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, ue6.M0(2131753972, null), new o82(in9Var, r11 ? (byte) 1 : (byte) 0));
                        boolean n2 = in9Var.n2();
                        boolean q2 = in9Var.q2();
                        if (n2 || q2) {
                            I.k();
                            if (n2) {
                                String M02 = ue6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: p82
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = z4;
                                        hx5 hx5Var2 = I;
                                        w82 w82Var2 = w82Var;
                                        switch (b8) {
                                            case 0:
                                                w82Var2.K.t3(false);
                                                hx5Var2.v();
                                                break;
                                            default:
                                                w82Var2.K.t3(true);
                                                hx5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (q2) {
                                String M03 = ue6.M0(2131753983, null);
                                final byte b8 = r11 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: p82
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b82 = b8;
                                        hx5 hx5Var2 = I;
                                        w82 w82Var2 = w82Var;
                                        switch (b82) {
                                            case 0:
                                                w82Var2.K.t3(false);
                                                hx5Var2.v();
                                                break;
                                            default:
                                                w82Var2.K.t3(true);
                                                hx5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.f0 = true;
                        I.c0();
                        w82Var.T = I;
                        break;
                    }
                } else {
                    int i3 = w82Var.J;
                    hx5 hx5Var2 = w82Var.T;
                    if (hx5Var2 != null) {
                        hx5Var2.v();
                    }
                    hx5 J = hx5.J(w82Var, atbVar, view, true);
                    J.b0 = true;
                    hx5 M = J.M();
                    boolean z5 = (fg7.s1(i3).D4() || dgc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, ue6.M0(2131753741, null), new jo1(J, r11 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    w82Var.d0(M, S2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, ue6.M0(2131754015, null), wja.S0 + 2, J);
                    w82Var.d0(M, S2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, ue6.M0(2131754014, null), wja.S0 + 1, J);
                    w82Var.d0(M, S2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, ue6.M0(2131754013, null), wja.S0, J);
                    w82Var.d0(M, S2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, ue6.M0(2131754012, null), wja.S0 - 1, J);
                    w82Var.d0(M, S2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, ue6.M0(2131754011, null), wja.S0 - 2, J);
                    w82Var.d0(M, S2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, ue6.M0(2131754010, null), wja.S0 - 3, J);
                    boolean z6 = S2 != null && in9.E3(S2.b);
                    pl9 pl9Var = new pl9(w82Var.getContext(), R.drawable.iv_h1);
                    pl9Var.a(z5);
                    byte b9 = 5;
                    J.i(z6, 0, pl9Var, ue6.M0(2131754016, null), new m10(J, M, b9));
                    J.i(S2 != null && (S2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, ue6.M0(2131753973, null), new h82(w82Var, S2, b9));
                    J.i(S2 != null && (S2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, ue6.M0(2131753981, null), new h82(w82Var, S2, b5));
                    boolean z7 = S2 != null && (S2.b instanceof TL_iv.pageBlockPullquote);
                    pl9 pl9Var2 = new pl9(w82Var.getContext(), R.drawable.iv_pullquote);
                    pl9Var2.a(z5);
                    J.i(z7, 0, pl9Var2, ue6.M0(2131753982, null), new h82(w82Var, S2, b7));
                    J.i(S2 != null && (S2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, ue6.M0(2131754040, null), new h82(w82Var, S2, (byte) 8));
                    boolean z8 = S2 != null && (S2.b instanceof TL_iv.pageBlockFooter);
                    pl9 pl9Var3 = new pl9(w82Var.getContext(), R.drawable.iv_footer);
                    pl9Var3.a(z5);
                    J.i(z8, 0, pl9Var3, ue6.M0(2131754017, null), new h82(w82Var, S2, b6));
                    J.c0();
                    w82Var.T = J;
                    break;
                }
                break;
            default:
                final foa foaVar = (foa) obj;
                bla blaVar = foaVar.a0;
                qna qnaVar = foaVar.U;
                atb atbVar2 = foaVar.I1;
                long j = foaVar.m1;
                SparseArray[] sparseArrayArr = foaVar.c1;
                e eVar = foaVar.y1;
                if (b4 == 101) {
                    byte b10 = 13;
                    if (!foa.j0(foaVar.getSelectedTab()) && foaVar.getSelectedTab() != 13) {
                        if (foaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((gy9) arrayList6.get(i4)).a;
                                if (qnaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (rgc.u(X1)) {
                                            str = ue6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = rgc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, foaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? ue6.a0(null, null, z ? 2131752038 : 2131752034, str) : ue6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = a0;
                            hdVar.U = arrayList7.size() == 1 ? ue6.a0(null, null, z ? 2131752039 : 2131752040, str) : ue6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = ue6.M0(2131746035, null);
                            final byte b11 = r11 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new ed() { // from class: pka
                                @Override // ed
                                public final void r(hd hdVar2, int i5) {
                                    byte b12 = b11;
                                    ArrayList arrayList8 = arrayList7;
                                    foa foaVar2 = foaVar;
                                    switch (b12) {
                                        case 0:
                                            e eVar2 = foaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, foaVar2.m1);
                                            p31.b0(eVar2).Q(R.raw.ic_delete, 36, ue6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            foaVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                foaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            foaVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            eVar.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                cub.X(textView, etb.q7, null);
                                break;
                            }
                        } else {
                            if (bh3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (bh3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            ij.y(eVar, user, M0, encryptedChat, null, foaVar.f1, null, foaVar.c1, null, 0, 0, null, new fka(foaVar, b10), null, foaVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (foaVar.l0() && blaVar != null && blaVar.getCurrentList() != null) {
                            rab currentList = blaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((z77) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, atbVar2, foaVar.getContext());
                                String M06 = ue6.M0(arrayList8.size() > 1 ? 2131751517 : 2131751521, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.S = M06;
                                hdVar2.U = ue6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(ue6.M0(2131751555, null), new y88(foaVar, currentList, arrayList8, b10));
                                alertDialog$Builder2.g(ue6.M0(2131752562, null), new ew9((byte) 28));
                                hdVar2.show();
                                hdVar2.h();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((z77) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, atbVar2, foaVar.getContext());
                                String M07 = ue6.M0(arrayList9.size() > 1 ? 2131751446 : 2131751444, null);
                                hd hdVar3 = alertDialog$Builder3.a;
                                hdVar3.S = M07;
                                hdVar3.U = ue6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = ue6.M0(2131751555, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new ed() { // from class: pka
                                    @Override // ed
                                    public final void r(hd hdVar22, int i52) {
                                        byte b12 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        foa foaVar2 = foaVar;
                                        switch (b12) {
                                            case 0:
                                                e eVar2 = foaVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, foaVar2.m1);
                                                p31.b0(eVar2).Q(R.raw.ic_delete, 36, ue6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                foaVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    foaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                foaVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(ue6.M0(2131752562, null), new ew9((byte) 29));
                                hdVar3.show();
                                hdVar3.h();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (foaVar.h1 != null) {
                        fg7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = foaVar.h1;
                        messagesController.getClass();
                        if (fg7.Q2(userFull)) {
                            kj5 kj5Var = foaVar.H1;
                            if (kj5Var != null) {
                                kj5Var.u(ue6.M0(2131750486, null));
                                foaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (foaVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(foaVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            kj5 kj5Var2 = foaVar.H1;
                            if (kj5Var2 != null) {
                                kj5Var2.u((!ae2.T(M09) || M09.megagroup) ? ue6.M0(2131750487, null) : ue6.M0(2131750488, null));
                                foaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (foaVar.e0()) {
                        kj5 kj5Var3 = foaVar.H1;
                        if (kj5Var3 != null) {
                            kj5Var3.u(ue6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            foaVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        yk3 yk3Var = new yk3(bundle);
                        yk3Var.E2 = new gka(foaVar);
                        eVar.presentFragment(yk3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        z77 z77Var = (z77) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = z77.B0(z77Var.k);
                        if (bh3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (bh3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", z77Var.e1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        ov1 ov1Var = new ov1(bundle2);
                        ov1Var.e8 = z77Var.e1();
                        long j3 = foaVar.G;
                        if (j3 != 0) {
                            qq4.a(ov1Var, ui7.a(B0, j3));
                            bundle2.putInt("message_id", z77Var.e1());
                        }
                        eVar.presentFragment(ov1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (foaVar.getClosestTab() != 8) {
                        hy9 F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((gy9) arrayList10.get(i7)).a;
                            if (qnaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                zma[] zmaVarArr = foaVar.n0;
                                if (i8 < zmaVarArr.length) {
                                    zma zmaVar = zmaVarArr[i8];
                                    if (zmaVar.F == 11) {
                                        zmaVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new o76(33, eVar.getCurrentAccount(), null, foaVar.getContext(), eVar));
                        }
                        foaVar.E(true);
                        break;
                    } else {
                        oma omaVar = foaVar.f0;
                        if (omaVar != null && omaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((z77) sparseArrayArr[0].valueAt(i9)).e1()));
                            }
                            foaVar.a1(arrayList12, b4 == 103);
                            foaVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
