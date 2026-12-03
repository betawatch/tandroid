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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        pic picVar;
        gr9 U2;
        jr9 q;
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
                jb jbVar = (jb) obj;
                if (b4 == 0) {
                    jbVar.U1 = !jbVar.U1;
                } else if (b4 == 1) {
                    jbVar.V1 = !jbVar.V1;
                } else if (b4 == 2) {
                    jbVar.W1 = !jbVar.W1;
                }
                jbVar.O1.O(true);
                jbVar.y0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((hw1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                u51 u51Var = ((w02) obj).h;
                if (u51Var != null) {
                    u51Var.h(b4);
                    break;
                }
                break;
            case 3:
                j16 j16Var = (j16) obj;
                j16Var.R.dismiss();
                int i = j16Var.d0;
                if (i >= 0) {
                    u61 u61Var = j16Var.e0;
                    int[] iArr = u61Var.c;
                    if (!u61Var.b) {
                        u61Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = lka.q().getInt(cn9.k(i2, "keep_media_type_"), u61.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    lka.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    g16 g16Var = j16Var.f0;
                    if (g16Var != null) {
                        g16Var.a(b4);
                        break;
                    }
                } else {
                    g16 g16Var2 = j16Var.f0;
                    if (g16Var2 != null) {
                        g16Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                a68 a68Var = (a68) obj;
                d58 d58Var = a68Var.E1;
                a68Var.T0 = b4;
                if (b4 == 1) {
                    a68Var.j0 = a68Var.h0;
                } else if (b4 == 4) {
                    a68Var.j0 = a68Var.i0;
                } else if (b4 == 2) {
                    a68Var.j0 = a68Var.f0;
                } else if (b4 == 3) {
                    a68Var.j0 = a68Var.g0;
                } else {
                    a68Var.j0 = a68Var.e0;
                }
                y3a y3aVar = (y3a) view.getTag();
                PhotoViewer.r0().T1(null, a68Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(a68Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, d58Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(a68Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, d58Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(a68Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, d58Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = a68Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(y3aVar), d58Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = a68Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(y3aVar), d58Var);
                    break;
                }
            case 5:
                or8 or8Var = ((mr8) obj).b;
                if (or8Var.r && (picVar = or8Var.f) != null) {
                    picVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final j92 j92Var = ((co9) obj).a.a;
                rtb rtbVar = j92Var.c;
                xn9 xn9Var = j92Var.K;
                jl0 T2 = xn9Var.T2();
                byte b5 = 6;
                byte b6 = 9;
                byte b7 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    xn9Var.w3();
                                    break;
                                }
                            } else {
                                if (T2 != null) {
                                    TL_iv.PageBlock pageBlock = T2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = j92Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                j92.o0(context, str, new ty1(j92Var, pageblockmath, b5), rtbVar);
                                break;
                            }
                        } else {
                            gr9 gr9Var = xn9Var.q4;
                            if (gr9Var == null && (U2 = xn9Var.U2()) != null && U2.getModel() != null) {
                                View findFocus = xn9Var.findFocus();
                                if ((findFocus instanceof ml9) && (q = U2.q((ml9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    xn9Var.i2(U2);
                                    if (U2.I.add(pagetablecell)) {
                                        U2.w.invalidate();
                                        U2.v();
                                    }
                                    gr9Var = U2;
                                }
                            }
                            if (gr9Var != null && gr9Var.getModel() != null && !gr9Var.I.isEmpty()) {
                                xn9Var.O4(gr9Var);
                                break;
                            } else {
                                xn9Var.U1(tr9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        by5 by5Var = j92Var.T;
                        if (by5Var != null) {
                            by5Var.v();
                        }
                        final by5 I = by5.I(j92Var, rtbVar, view);
                        I.b0 = true;
                        I.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, of6.M0(2131753984, null), new u82(j92Var, T2, r11 ? (byte) 1 : (byte) 0));
                        I.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, of6.M0(2131753991, null), new u82(j92Var, T2, b3));
                        I.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, of6.M0(2131753988, null), new u82(j92Var, T2, (byte) 3));
                        I.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, of6.M0(2131753986, null), new u82(j92Var, T2, b2));
                        I.i(T2 != null && (T2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, of6.M0(2131753972, null), new b92(xn9Var, r11 ? (byte) 1 : (byte) 0));
                        boolean o2 = xn9Var.o2();
                        boolean r2 = xn9Var.r2();
                        if (o2 || r2) {
                            I.k();
                            if (o2) {
                                String M02 = of6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: c92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = z4;
                                        by5 by5Var2 = I;
                                        j92 j92Var2 = j92Var;
                                        switch (b8) {
                                            case 0:
                                                j92Var2.K.u3(false);
                                                by5Var2.v();
                                                break;
                                            default:
                                                j92Var2.K.u3(true);
                                                by5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (r2) {
                                String M03 = of6.M0(2131753983, null);
                                final byte b8 = r11 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: c92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b82 = b8;
                                        by5 by5Var2 = I;
                                        j92 j92Var2 = j92Var;
                                        switch (b82) {
                                            case 0:
                                                j92Var2.K.u3(false);
                                                by5Var2.v();
                                                break;
                                            default:
                                                j92Var2.K.u3(true);
                                                by5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.f0 = true;
                        I.c0();
                        j92Var.T = I;
                        break;
                    }
                } else {
                    int i3 = j92Var.J;
                    by5 by5Var2 = j92Var.T;
                    if (by5Var2 != null) {
                        by5Var2.v();
                    }
                    by5 J = by5.J(j92Var, rtbVar, view, true);
                    J.b0 = true;
                    by5 M = J.M();
                    boolean z5 = (yg7.s1(i3).C4() || xgc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, of6.M0(2131753741, null), new wo1(J, r11 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    j92Var.d0(M, T2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, of6.M0(2131754015, null), lka.R0 + 2, J);
                    j92Var.d0(M, T2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, of6.M0(2131754014, null), lka.R0 + 1, J);
                    j92Var.d0(M, T2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, of6.M0(2131754013, null), lka.R0, J);
                    j92Var.d0(M, T2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, of6.M0(2131754012, null), lka.R0 - 1, J);
                    j92Var.d0(M, T2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, of6.M0(2131754011, null), lka.R0 - 2, J);
                    j92Var.d0(M, T2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, of6.M0(2131754010, null), lka.R0 - 3, J);
                    boolean z6 = T2 != null && xn9.F3(T2.b);
                    em9 em9Var = new em9(j92Var.getContext(), R.drawable.iv_h1);
                    em9Var.a(z5);
                    byte b9 = 5;
                    J.i(z6, 0, em9Var, of6.M0(2131754016, null), new z10(J, M, b9));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, of6.M0(2131753973, null), new u82(j92Var, T2, b9));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, of6.M0(2131753981, null), new u82(j92Var, T2, b5));
                    boolean z7 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
                    em9 em9Var2 = new em9(j92Var.getContext(), R.drawable.iv_pullquote);
                    em9Var2.a(z5);
                    J.i(z7, 0, em9Var2, of6.M0(2131753982, null), new u82(j92Var, T2, b7));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, of6.M0(2131754040, null), new u82(j92Var, T2, (byte) 8));
                    boolean z8 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
                    em9 em9Var3 = new em9(j92Var.getContext(), R.drawable.iv_footer);
                    em9Var3.a(z5);
                    J.i(z8, 0, em9Var3, of6.M0(2131754017, null), new u82(j92Var, T2, b6));
                    J.c0();
                    j92Var.T = J;
                    break;
                }
                break;
            default:
                final toa toaVar = (toa) obj;
                pla plaVar = toaVar.a0;
                doa doaVar = toaVar.U;
                rtb rtbVar2 = toaVar.I1;
                long j = toaVar.m1;
                SparseArray[] sparseArrayArr = toaVar.c1;
                e eVar = toaVar.y1;
                if (b4 == 101) {
                    byte b10 = 13;
                    if (!toa.j0(toaVar.getSelectedTab()) && toaVar.getSelectedTab() != 13) {
                        if (toaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((vy9) arrayList6.get(i4)).a;
                                if (doaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (lhc.u(X1)) {
                                            str = of6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = lhc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar2, toaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? of6.a0(null, null, z ? 2131752038 : 2131752034, str) : of6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = a0;
                            pdVar.U = arrayList7.size() == 1 ? of6.a0(null, null, z ? 2131752039 : 2131752040, str) : of6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = of6.M0(2131746035, null);
                            final byte b11 = r11 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new md() { // from class: ela
                                @Override // md
                                public final void n(pd pdVar2, int i5) {
                                    byte b12 = b11;
                                    ArrayList arrayList8 = arrayList7;
                                    toa toaVar2 = toaVar;
                                    switch (b12) {
                                        case 0:
                                            e eVar2 = toaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, toaVar2.m1);
                                            b41.b0(eVar2).Q(R.raw.ic_delete, 36, of6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            toaVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                toaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            toaVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            eVar.showDialog(pdVar);
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, null);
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
                            qj.y(eVar, user, M0, encryptedChat, null, toaVar.f1, null, toaVar.c1, null, 0, 0, null, new uka(toaVar, b10), null, toaVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (toaVar.l0() && plaVar != null && plaVar.getCurrentList() != null) {
                            jbb currentList = plaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((s87) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rtbVar2, toaVar.getContext());
                                String M06 = of6.M0(arrayList8.size() > 1 ? 2131751517 : 2131751521, null);
                                pd pdVar2 = alertDialog$Builder2.a;
                                pdVar2.S = M06;
                                pdVar2.U = of6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(of6.M0(2131751555, null), new n98(toaVar, currentList, arrayList8, b10));
                                alertDialog$Builder2.g(of6.M0(2131752562, null), new cx9((byte) 27));
                                pdVar2.show();
                                pdVar2.h();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((s87) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, rtbVar2, toaVar.getContext());
                                String M07 = of6.M0(arrayList9.size() > 1 ? 2131751446 : 2131751444, null);
                                pd pdVar3 = alertDialog$Builder3.a;
                                pdVar3.S = M07;
                                pdVar3.U = of6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = of6.M0(2131751555, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new md() { // from class: ela
                                    @Override // md
                                    public final void n(pd pdVar22, int i52) {
                                        byte b12 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        toa toaVar2 = toaVar;
                                        switch (b12) {
                                            case 0:
                                                e eVar2 = toaVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, toaVar2.m1);
                                                b41.b0(eVar2).Q(R.raw.ic_delete, 36, of6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                toaVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    toaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                toaVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(of6.M0(2131752562, null), new cx9((byte) 28));
                                pdVar3.show();
                                pdVar3.h();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (toaVar.h1 != null) {
                        yg7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = toaVar.h1;
                        messagesController.getClass();
                        if (yg7.P2(userFull)) {
                            ek5 ek5Var = toaVar.H1;
                            if (ek5Var != null) {
                                ek5Var.u(of6.M0(2131750486, null));
                                toaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (toaVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(toaVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            ek5 ek5Var2 = toaVar.H1;
                            if (ek5Var2 != null) {
                                ek5Var2.u((!ne2.T(M09) || M09.megagroup) ? of6.M0(2131750487, null) : of6.M0(2131750488, null));
                                toaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (toaVar.e0()) {
                        ek5 ek5Var3 = toaVar.H1;
                        if (ek5Var3 != null) {
                            ek5Var3.u(of6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            toaVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        rl3 rl3Var = new rl3(bundle);
                        rl3Var.E2 = new vka(toaVar);
                        eVar.presentFragment(rl3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        s87 s87Var = (s87) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = s87.B0(s87Var.k);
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
                        bundle2.putInt("message_id", s87Var.e1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        bw1 bw1Var = new bw1(bundle2);
                        bw1Var.e8 = s87Var.e1();
                        long j3 = toaVar.G;
                        if (j3 != 0) {
                            jr4.a(bw1Var, nj7.a(B0, j3));
                            bundle2.putInt("message_id", s87Var.e1());
                        }
                        eVar.presentFragment(bw1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (toaVar.getClosestTab() != 8) {
                        wy9 F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((vy9) arrayList10.get(i7)).a;
                            if (doaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                nna[] nnaVarArr = toaVar.n0;
                                if (i8 < nnaVarArr.length) {
                                    nna nnaVar = nnaVarArr[i8];
                                    if (nnaVar.F == 11) {
                                        nnaVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new i86(33, eVar.getCurrentAccount(), null, toaVar.getContext(), eVar));
                        }
                        toaVar.E(true);
                        break;
                    } else {
                        cna cnaVar = toaVar.f0;
                        if (cnaVar != null && cnaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((s87) sparseArrayArr[0].valueAt(i9)).e1()));
                            }
                            toaVar.a1(arrayList12, b4 == 103);
                            toaVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
