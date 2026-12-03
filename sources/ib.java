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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        qic qicVar;
        hr9 U2;
        kr9 q;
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
                View.OnClickListener onClickListener = ((iw1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                v51 v51Var = ((x02) obj).h;
                if (v51Var != null) {
                    v51Var.h(b4);
                    break;
                }
                break;
            case 3:
                l16 l16Var = (l16) obj;
                l16Var.R.dismiss();
                int i = l16Var.d0;
                if (i >= 0) {
                    v61 v61Var = l16Var.e0;
                    int[] iArr = v61Var.c;
                    if (!v61Var.b) {
                        v61Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = mka.q().getInt(ep9.j(i2, "keep_media_type_"), v61.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    mka.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    i16 i16Var = l16Var.f0;
                    if (i16Var != null) {
                        i16Var.a(b4);
                        break;
                    }
                } else {
                    i16 i16Var2 = l16Var.f0;
                    if (i16Var2 != null) {
                        i16Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                b68 b68Var = (b68) obj;
                e58 e58Var = b68Var.E1;
                b68Var.T0 = b4;
                if (b4 == 1) {
                    b68Var.j0 = b68Var.h0;
                } else if (b4 == 4) {
                    b68Var.j0 = b68Var.i0;
                } else if (b4 == 2) {
                    b68Var.j0 = b68Var.f0;
                } else if (b4 == 3) {
                    b68Var.j0 = b68Var.g0;
                } else {
                    b68Var.j0 = b68Var.e0;
                }
                z3a z3aVar = (z3a) view.getTag();
                PhotoViewer.r0().T1(null, b68Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b68Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, e58Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(b68Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, e58Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(b68Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, e58Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = b68Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(z3aVar), e58Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = b68Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(z3aVar), e58Var);
                    break;
                }
            case 5:
                pr8 pr8Var = ((nr8) obj).b;
                if (pr8Var.r && (qicVar = pr8Var.f) != null) {
                    qicVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final k92 k92Var = ((co9) obj).a.a;
                stb stbVar = k92Var.c;
                xn9 xn9Var = k92Var.K;
                kl0 T2 = xn9Var.T2();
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
                                Context context = k92Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                k92.o0(context, str, new uy1(k92Var, pageblockmath, b5), stbVar);
                                break;
                            }
                        } else {
                            hr9 hr9Var = xn9Var.q4;
                            if (hr9Var == null && (U2 = xn9Var.U2()) != null && U2.getModel() != null) {
                                View findFocus = xn9Var.findFocus();
                                if ((findFocus instanceof nl9) && (q = U2.q((nl9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    xn9Var.i2(U2);
                                    if (U2.I.add(pagetablecell)) {
                                        U2.w.invalidate();
                                        U2.v();
                                    }
                                    hr9Var = U2;
                                }
                            }
                            if (hr9Var != null && hr9Var.getModel() != null && !hr9Var.I.isEmpty()) {
                                xn9Var.O4(hr9Var);
                                break;
                            } else {
                                xn9Var.U1(ur9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        dy5 dy5Var = k92Var.T;
                        if (dy5Var != null) {
                            dy5Var.v();
                        }
                        final dy5 I = dy5.I(k92Var, stbVar, view);
                        I.b0 = true;
                        I.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, qf6.M0(2131753984, null), new v82(k92Var, T2, r11 ? (byte) 1 : (byte) 0));
                        I.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, qf6.M0(2131753991, null), new v82(k92Var, T2, b3));
                        I.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, qf6.M0(2131753988, null), new v82(k92Var, T2, (byte) 3));
                        I.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, qf6.M0(2131753986, null), new v82(k92Var, T2, b2));
                        I.i(T2 != null && (T2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, qf6.M0(2131753972, null), new c92(xn9Var, r11 ? (byte) 1 : (byte) 0));
                        boolean o2 = xn9Var.o2();
                        boolean r2 = xn9Var.r2();
                        if (o2 || r2) {
                            I.k();
                            if (o2) {
                                String M02 = qf6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: d92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = z4;
                                        dy5 dy5Var2 = I;
                                        k92 k92Var2 = k92Var;
                                        switch (b8) {
                                            case 0:
                                                k92Var2.K.u3(false);
                                                dy5Var2.v();
                                                break;
                                            default:
                                                k92Var2.K.u3(true);
                                                dy5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (r2) {
                                String M03 = qf6.M0(2131753983, null);
                                final byte b8 = r11 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: d92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b82 = b8;
                                        dy5 dy5Var2 = I;
                                        k92 k92Var2 = k92Var;
                                        switch (b82) {
                                            case 0:
                                                k92Var2.K.u3(false);
                                                dy5Var2.v();
                                                break;
                                            default:
                                                k92Var2.K.u3(true);
                                                dy5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.f0 = true;
                        I.c0();
                        k92Var.T = I;
                        break;
                    }
                } else {
                    int i3 = k92Var.J;
                    dy5 dy5Var2 = k92Var.T;
                    if (dy5Var2 != null) {
                        dy5Var2.v();
                    }
                    dy5 J = dy5.J(k92Var, stbVar, view, true);
                    J.b0 = true;
                    dy5 M = J.M();
                    boolean z5 = (ah7.s1(i3).E4() || ygc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, qf6.M0(2131753741, null), new jo1(J, r11 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    k92Var.d0(M, T2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, qf6.M0(2131754015, null), mka.R0 + 2, J);
                    k92Var.d0(M, T2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, qf6.M0(2131754014, null), mka.R0 + 1, J);
                    k92Var.d0(M, T2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, qf6.M0(2131754013, null), mka.R0, J);
                    k92Var.d0(M, T2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, qf6.M0(2131754012, null), mka.R0 - 1, J);
                    k92Var.d0(M, T2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, qf6.M0(2131754011, null), mka.R0 - 2, J);
                    k92Var.d0(M, T2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, qf6.M0(2131754010, null), mka.R0 - 3, J);
                    boolean z6 = T2 != null && xn9.F3(T2.b);
                    fm9 fm9Var = new fm9(k92Var.getContext(), R.drawable.iv_h1);
                    fm9Var.a(z5);
                    byte b9 = 5;
                    J.i(z6, 0, fm9Var, qf6.M0(2131754016, null), new a20(J, M, b9));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, qf6.M0(2131753973, null), new v82(k92Var, T2, b9));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, qf6.M0(2131753981, null), new v82(k92Var, T2, b5));
                    boolean z7 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
                    fm9 fm9Var2 = new fm9(k92Var.getContext(), R.drawable.iv_pullquote);
                    fm9Var2.a(z5);
                    J.i(z7, 0, fm9Var2, qf6.M0(2131753982, null), new v82(k92Var, T2, b7));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, qf6.M0(2131754040, null), new v82(k92Var, T2, (byte) 8));
                    boolean z8 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
                    fm9 fm9Var3 = new fm9(k92Var.getContext(), R.drawable.iv_footer);
                    fm9Var3.a(z5);
                    J.i(z8, 0, fm9Var3, qf6.M0(2131754017, null), new v82(k92Var, T2, b6));
                    J.c0();
                    k92Var.T = J;
                    break;
                }
                break;
            default:
                final uoa uoaVar = (uoa) obj;
                rla rlaVar = uoaVar.a0;
                foa foaVar = uoaVar.U;
                stb stbVar2 = uoaVar.I1;
                long j = uoaVar.m1;
                SparseArray[] sparseArrayArr = uoaVar.c1;
                e eVar = uoaVar.y1;
                if (b4 == 101) {
                    byte b10 = 13;
                    if (!uoa.m0(uoaVar.getSelectedTab()) && uoaVar.getSelectedTab() != 13) {
                        if (uoaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((wy9) arrayList6.get(i4)).a;
                                if (foaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (mhc.u(X1)) {
                                            str = qf6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = mhc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, uoaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? qf6.a0(null, null, z ? 2131752038 : 2131752034, str) : qf6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = a0;
                            qdVar.U = arrayList7.size() == 1 ? qf6.a0(null, null, z ? 2131752039 : 2131752040, str) : qf6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = qf6.M0(2131746035, null);
                            final byte b11 = r11 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new nd() { // from class: gla
                                @Override // nd
                                public final void n(qd qdVar2, int i5) {
                                    byte b12 = b11;
                                    ArrayList arrayList8 = arrayList7;
                                    uoa uoaVar2 = uoaVar;
                                    switch (b12) {
                                        case 0:
                                            e eVar2 = uoaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, uoaVar2.m1);
                                            c41.b0(eVar2).Q(R.raw.ic_delete, 36, qf6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            uoaVar2.F(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                uoaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            uoaVar2.F(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                            eVar.showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, null);
                                break;
                            }
                        } else {
                            if (vh3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (vh3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            rj.y(eVar, user, M0, encryptedChat, null, uoaVar.f1, null, uoaVar.c1, null, 0, 0, null, new vka(uoaVar, b10), null, uoaVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (uoaVar.o0() && rlaVar != null && rlaVar.getCurrentList() != null) {
                            kbb currentList = rlaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((u87) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, stbVar2, uoaVar.getContext());
                                String M06 = qf6.M0(arrayList8.size() > 1 ? 2131751517 : 2131751521, null);
                                qd qdVar2 = alertDialog$Builder2.a;
                                qdVar2.S = M06;
                                qdVar2.U = qf6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(qf6.M0(2131751555, null), new o98(uoaVar, currentList, arrayList8, b10));
                                alertDialog$Builder2.g(qf6.M0(2131752562, null), new dx9((byte) 27));
                                qdVar2.show();
                                qdVar2.h();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((u87) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, stbVar2, uoaVar.getContext());
                                String M07 = qf6.M0(arrayList9.size() > 1 ? 2131751446 : 2131751444, null);
                                qd qdVar3 = alertDialog$Builder3.a;
                                qdVar3.S = M07;
                                qdVar3.U = qf6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = qf6.M0(2131751555, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new nd() { // from class: gla
                                    @Override // nd
                                    public final void n(qd qdVar22, int i52) {
                                        byte b12 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        uoa uoaVar2 = uoaVar;
                                        switch (b12) {
                                            case 0:
                                                e eVar2 = uoaVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, uoaVar2.m1);
                                                c41.b0(eVar2).Q(R.raw.ic_delete, 36, qf6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                uoaVar2.F(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    uoaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                uoaVar2.F(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(qf6.M0(2131752562, null), new dx9((byte) 28));
                                qdVar3.show();
                                qdVar3.h();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (uoaVar.h1 != null) {
                        ah7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = uoaVar.h1;
                        messagesController.getClass();
                        if (ah7.Q2(userFull)) {
                            gk5 gk5Var = uoaVar.H1;
                            if (gk5Var != null) {
                                gk5Var.u(qf6.M0(2131750486, null));
                                uoaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (uoaVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(uoaVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            gk5 gk5Var2 = uoaVar.H1;
                            if (gk5Var2 != null) {
                                gk5Var2.u((!oe2.T(M09) || M09.megagroup) ? qf6.M0(2131750487, null) : qf6.M0(2131750488, null));
                                uoaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (uoaVar.g0()) {
                        gk5 gk5Var3 = uoaVar.H1;
                        if (gk5Var3 != null) {
                            gk5Var3.u(qf6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            uoaVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        sl3 sl3Var = new sl3(bundle);
                        sl3Var.E2 = new wka(uoaVar);
                        eVar.presentFragment(sl3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        u87 u87Var = (u87) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = u87.B0(u87Var.k);
                        if (vh3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (vh3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", u87Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        cw1 cw1Var = new cw1(bundle2);
                        cw1Var.e8 = u87Var.f1();
                        long j3 = uoaVar.G;
                        if (j3 != 0) {
                            lr4.a(cw1Var, oj7.a(B0, j3));
                            bundle2.putInt("message_id", u87Var.f1());
                        }
                        eVar.presentFragment(cw1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (uoaVar.getClosestTab() != 8) {
                        xy9 F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((wy9) arrayList10.get(i7)).a;
                            if (foaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                pna[] pnaVarArr = uoaVar.n0;
                                if (i8 < pnaVarArr.length) {
                                    pna pnaVar = pnaVarArr[i8];
                                    if (pnaVar.F == 11) {
                                        pnaVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new k86(33, eVar.getCurrentAccount(), null, uoaVar.getContext(), eVar));
                        }
                        uoaVar.F(true);
                        break;
                    } else {
                        ena enaVar = uoaVar.f0;
                        if (enaVar != null && enaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((u87) sparseArrayArr[0].valueAt(i9)).f1()));
                            }
                            uoaVar.e1(arrayList12, b4 == 103);
                            uoaVar.F(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
