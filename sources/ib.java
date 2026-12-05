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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ib implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ib(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fkc fkcVar;
        ls9 T2;
        os9 q;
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
                jb jbVar = (jb) obj;
                if (b3 == 0) {
                    jbVar.U1 = !jbVar.U1;
                } else if (b3 == 1) {
                    jbVar.V1 = !jbVar.V1;
                } else if (b3 == 2) {
                    jbVar.W1 = !jbVar.W1;
                }
                jbVar.O1.O(true);
                jbVar.y0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((hw1) obj).b[b3];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                v51 v51Var = ((w02) obj).h;
                if (v51Var != null) {
                    v51Var.h(b3);
                    break;
                }
                break;
            case 3:
                u16 u16Var = (u16) obj;
                u16Var.R.dismiss();
                int i = u16Var.d0;
                if (i >= 0) {
                    v61 v61Var = u16Var.e0;
                    int[] iArr = v61Var.c;
                    if (!v61Var.b) {
                        v61Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = tla.q().getInt(io9.j(i2, "keep_media_type_"), v61.b(i2));
                        }
                    }
                    iArr[i] = b3;
                    tla.q().edit().putInt("keep_media_type_" + i, b3).apply();
                    r16 r16Var = u16Var.f0;
                    if (r16Var != null) {
                        r16Var.a(b3);
                        break;
                    }
                } else {
                    r16 r16Var2 = u16Var.f0;
                    if (r16Var2 != null) {
                        r16Var2.a(b3);
                        break;
                    }
                }
                break;
            case 4:
                k78 k78Var = (k78) obj;
                o68 o68Var = k78Var.E1;
                k78Var.T0 = b3;
                if (b3 == 1) {
                    k78Var.j0 = k78Var.h0;
                } else if (b3 == 4) {
                    k78Var.j0 = k78Var.i0;
                } else if (b3 == 2) {
                    k78Var.j0 = k78Var.f0;
                } else if (b3 == 3) {
                    k78Var.j0 = k78Var.g0;
                } else {
                    k78Var.j0 = k78Var.e0;
                }
                h5a h5aVar = (h5a) view.getTag();
                PhotoViewer.r0().T1(null, k78Var, null);
                if (b3 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(k78Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, o68Var);
                    break;
                } else if (b3 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(k78Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, o68Var);
                    break;
                } else if (b3 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(k78Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, o68Var);
                    break;
                } else if (b3 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = k78Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(h5aVar), o68Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = k78Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(h5aVar), o68Var);
                    break;
                }
            case 5:
                ys8 ys8Var = ((ws8) obj).b;
                if (ys8Var.r && (fkcVar = ys8Var.f) != null) {
                    fkcVar.a(Integer.valueOf(b3));
                    break;
                }
                break;
            case 6:
                final j92 j92Var = ((ip9) obj).a.a;
                hvb hvbVar = j92Var.c;
                dp9 dp9Var = j92Var.K;
                kl0 S2 = dp9Var.S2();
                byte b4 = 6;
                byte b5 = 9;
                byte b6 = 7;
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 != 4) {
                            if (b3 != 7) {
                                if (b3 == 9) {
                                    dp9Var.v3();
                                    break;
                                }
                            } else {
                                if (S2 != null) {
                                    TL_iv.PageBlock pageBlock = S2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = j92Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                j92.o0(context, str, new ty1(j92Var, pageblockmath, b4), hvbVar);
                                break;
                            }
                        } else {
                            ls9 ls9Var = dp9Var.q4;
                            if (ls9Var == null && (T2 = dp9Var.T2()) != null && T2.getModel() != null) {
                                View findFocus = dp9Var.findFocus();
                                if ((findFocus instanceof tm9) && (q = T2.q((tm9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    dp9Var.h2(T2);
                                    if (T2.I.add(pagetablecell)) {
                                        T2.w.invalidate();
                                        T2.v();
                                    }
                                    ls9Var = T2;
                                }
                            }
                            if (ls9Var != null && ls9Var.getModel() != null && !ls9Var.I.isEmpty()) {
                                dp9Var.N4(ls9Var);
                                break;
                            } else {
                                dp9Var.T1(zs9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        ny5 ny5Var = j92Var.T;
                        if (ny5Var != null) {
                            ny5Var.v();
                        }
                        final ny5 I = ny5.I(j92Var, hvbVar, view);
                        I.g0 = true;
                        I.i(S2 == null || !S2.b(), R.drawable.field_carret_empty, null, ag6.M0(2131753984, null), new u82(j92Var, S2, r11 ? (byte) 1 : (byte) 0));
                        I.i((S2 == null || !S2.b() || S2.a() || S2.c()) ? false : true, R.drawable.iv_list, null, ag6.M0(2131753991, null), new u82(j92Var, S2, (byte) 2));
                        I.i(S2 != null && S2.b() && !S2.a() && S2.c(), R.drawable.iv_ordered_list, null, ag6.M0(2131753988, null), new u82(j92Var, S2, (byte) 3));
                        I.i(S2 != null && S2.b() && S2.a() && !S2.c(), R.drawable.iv_todo, null, ag6.M0(2131753986, null), new u82(j92Var, S2, b2));
                        I.i(S2 != null && (S2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, ag6.M0(2131753972, null), new b92(dp9Var, r11 ? (byte) 1 : (byte) 0));
                        boolean n2 = dp9Var.n2();
                        boolean q2 = dp9Var.q2();
                        if (n2 || q2) {
                            I.k();
                            if (n2) {
                                String M02 = ag6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: c92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = z4;
                                        ny5 ny5Var2 = I;
                                        j92 j92Var2 = j92Var;
                                        switch (b7) {
                                            case 0:
                                                j92Var2.K.t3(false);
                                                ny5Var2.v();
                                                break;
                                            default:
                                                j92Var2.K.t3(true);
                                                ny5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (q2) {
                                String M03 = ag6.M0(2131753983, null);
                                final byte b7 = r11 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: c92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b7;
                                        ny5 ny5Var2 = I;
                                        j92 j92Var2 = j92Var;
                                        switch (b72) {
                                            case 0:
                                                j92Var2.K.t3(false);
                                                ny5Var2.v();
                                                break;
                                            default:
                                                j92Var2.K.t3(true);
                                                ny5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.k0 = true;
                        I.c0();
                        j92Var.T = I;
                        break;
                    }
                } else {
                    int i3 = j92Var.J;
                    ny5 ny5Var2 = j92Var.T;
                    if (ny5Var2 != null) {
                        ny5Var2.v();
                    }
                    ny5 J = ny5.J(j92Var, hvbVar, view, true);
                    J.g0 = true;
                    ny5 M = J.M();
                    boolean z5 = (kh7.s1(i3).E4() || nic.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, ag6.M0(2131753741, null), new oo1(J, r11 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    j92Var.d0(M, S2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, ag6.M0(2131754015, null), tla.R0 + 2, J);
                    j92Var.d0(M, S2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, ag6.M0(2131754014, null), tla.R0 + 1, J);
                    j92Var.d0(M, S2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, ag6.M0(2131754013, null), tla.R0, J);
                    j92Var.d0(M, S2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, ag6.M0(2131754012, null), tla.R0 - 1, J);
                    j92Var.d0(M, S2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, ag6.M0(2131754011, null), tla.R0 - 2, J);
                    j92Var.d0(M, S2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, ag6.M0(2131754010, null), tla.R0 - 3, J);
                    boolean z6 = S2 != null && dp9.E3(S2.b);
                    ln9 ln9Var = new ln9(j92Var.getContext(), R.drawable.iv_h1);
                    ln9Var.a(z5);
                    byte b8 = 5;
                    J.i(z6, 0, ln9Var, ag6.M0(2131754016, null), new a20(J, M, b8));
                    J.i(S2 != null && (S2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, ag6.M0(2131753973, null), new u82(j92Var, S2, b8));
                    J.i(S2 != null && (S2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, ag6.M0(2131753981, null), new u82(j92Var, S2, b4));
                    boolean z7 = S2 != null && (S2.b instanceof TL_iv.pageBlockPullquote);
                    ln9 ln9Var2 = new ln9(j92Var.getContext(), R.drawable.iv_pullquote);
                    ln9Var2.a(z5);
                    J.i(z7, 0, ln9Var2, ag6.M0(2131753982, null), new u82(j92Var, S2, b6));
                    J.i(S2 != null && (S2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, ag6.M0(2131754040, null), new u82(j92Var, S2, (byte) 8));
                    boolean z8 = S2 != null && (S2.b instanceof TL_iv.pageBlockFooter);
                    ln9 ln9Var3 = new ln9(j92Var.getContext(), R.drawable.iv_footer);
                    ln9Var3.a(z5);
                    J.i(z8, 0, ln9Var3, ag6.M0(2131754017, null), new u82(j92Var, S2, b5));
                    J.c0();
                    j92Var.T = J;
                    break;
                }
                break;
            default:
                final bqa bqaVar = (bqa) obj;
                zma zmaVar = bqaVar.a0;
                mpa mpaVar = bqaVar.U;
                hvb hvbVar2 = bqaVar.I1;
                long j = bqaVar.m1;
                SparseArray[] sparseArrayArr = bqaVar.c1;
                e eVar = bqaVar.y1;
                if (b3 == 101) {
                    byte b9 = 13;
                    if (!bqa.m0(bqaVar.getSelectedTab()) && bqaVar.getSelectedTab() != 13) {
                        if (bqaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((d0a) arrayList6.get(i4)).a;
                                if (mpaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (bjc.u(X1)) {
                                            str = ag6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = bjc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, bqaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? ag6.a0(null, null, z ? 2131752038 : 2131752034, str) : ag6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = a0;
                            qdVar.U = arrayList7.size() == 1 ? ag6.a0(null, null, z ? 2131752039 : 2131752040, str) : ag6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = ag6.M0(2131745995, null);
                            final byte b10 = r11 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new nd() { // from class: nma
                                @Override // nd
                                public final void n(qd qdVar2, int i5) {
                                    byte b11 = b10;
                                    ArrayList arrayList8 = arrayList7;
                                    bqa bqaVar2 = bqaVar;
                                    switch (b11) {
                                        case 0:
                                            e eVar2 = bqaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, bqaVar2.m1);
                                            c41.b0(eVar2).Q(R.raw.ic_delete, 36, ag6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            bqaVar2.F(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                bqaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            bqaVar2.F(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            eVar.showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, null);
                                break;
                            }
                        } else {
                            if (uh3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (uh3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            rj.y(eVar, user, M0, encryptedChat, null, bqaVar.f1, null, bqaVar.c1, null, 0, 0, null, new cma(bqaVar, b9), null, bqaVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (bqaVar.o0() && zmaVar != null && zmaVar.getCurrentList() != null) {
                            zcb currentList = zmaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((e97) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, hvbVar2, bqaVar.getContext());
                                String M06 = ag6.M0(arrayList8.size() > 1 ? 2131751517 : 2131751521, null);
                                qd qdVar2 = alertDialog$Builder2.a;
                                qdVar2.S = M06;
                                qdVar2.U = ag6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(ag6.M0(2131751555, null), new wa8(bqaVar, currentList, arrayList8, b9));
                                alertDialog$Builder2.g(ag6.M0(2131752562, null), new rla((byte) 2));
                                qdVar2.show();
                                qdVar2.h();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((e97) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, hvbVar2, bqaVar.getContext());
                                String M07 = ag6.M0(arrayList9.size() > 1 ? 2131751446 : 2131751444, null);
                                qd qdVar3 = alertDialog$Builder3.a;
                                qdVar3.S = M07;
                                qdVar3.U = ag6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = ag6.M0(2131751555, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new nd() { // from class: nma
                                    @Override // nd
                                    public final void n(qd qdVar22, int i52) {
                                        byte b11 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        bqa bqaVar2 = bqaVar;
                                        switch (b11) {
                                            case 0:
                                                e eVar2 = bqaVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, bqaVar2.m1);
                                                c41.b0(eVar2).Q(R.raw.ic_delete, 36, ag6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                bqaVar2.F(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    bqaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                bqaVar2.F(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(ag6.M0(2131752562, null), new rla((byte) 3));
                                qdVar3.show();
                                qdVar3.h();
                                break;
                            }
                        }
                    }
                } else if (b3 == 100) {
                    if (bqaVar.h1 != null) {
                        kh7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = bqaVar.h1;
                        messagesController.getClass();
                        if (kh7.Q2(userFull)) {
                            ok5 ok5Var = bqaVar.H1;
                            if (ok5Var != null) {
                                ok5Var.u(ag6.M0(2131750486, null));
                                bqaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (bqaVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(bqaVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            ok5 ok5Var2 = bqaVar.H1;
                            if (ok5Var2 != null) {
                                ok5Var2.u((!ne2.T(M09) || M09.megagroup) ? ag6.M0(2131750487, null) : ag6.M0(2131750488, null));
                                bqaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (bqaVar.g0()) {
                        ok5 ok5Var3 = bqaVar.H1;
                        if (ok5Var3 != null) {
                            ok5Var3.u(ag6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            bqaVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        rl3 rl3Var = new rl3(bundle);
                        rl3Var.E2 = new dma(bqaVar);
                        eVar.presentFragment(rl3Var);
                        break;
                    }
                } else if (b3 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        e97 e97Var = (e97) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = e97.B0(e97Var.k);
                        if (uh3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (uh3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", e97Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        bw1 bw1Var = new bw1(bundle2);
                        bw1Var.e8 = e97Var.f1();
                        long j3 = bqaVar.G;
                        if (j3 != 0) {
                            tr4.a(bw1Var, zj7.a(B0, j3));
                            bundle2.putInt("message_id", e97Var.f1());
                        }
                        eVar.presentFragment(bw1Var, false);
                        break;
                    }
                } else if (b3 == 103 || b3 == 104) {
                    if (bqaVar.getClosestTab() != 8) {
                        e0a F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((d0a) arrayList10.get(i7)).a;
                            if (mpaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b3 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                xoa[] xoaVarArr = bqaVar.n0;
                                if (i8 < xoaVarArr.length) {
                                    xoa xoaVar = xoaVarArr[i8];
                                    if (xoaVar.F == 11) {
                                        xoaVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new u86(33, eVar.getCurrentAccount(), null, bqaVar.getContext(), eVar));
                        }
                        bqaVar.F(true);
                        break;
                    } else {
                        moa moaVar = bqaVar.f0;
                        if (moaVar != null && moaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((e97) sparseArrayArr[0].valueAt(i9)).f1()));
                            }
                            bqaVar.e1(arrayList12, b3 == 103);
                            bqaVar.F(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
