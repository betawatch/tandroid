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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        ngc ngcVar;
        np9 Q2;
        qp9 q;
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
                    jbVar.Y1 = !jbVar.Y1;
                } else if (b4 == 1) {
                    jbVar.Z1 = !jbVar.Z1;
                } else if (b4 == 2) {
                    jbVar.a2 = !jbVar.a2;
                }
                jbVar.S1.O(true);
                jbVar.E0();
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
                sz5 sz5Var = (sz5) obj;
                sz5Var.R.dismiss();
                int i = sz5Var.d0;
                if (i >= 0) {
                    x51 x51Var = sz5Var.e0;
                    int[] iArr = x51Var.c;
                    if (!x51Var.b) {
                        x51Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = qia.q().getInt(jl9.j(i2, "keep_media_type_"), x51.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    qia.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    pz5 pz5Var = sz5Var.f0;
                    if (pz5Var != null) {
                        pz5Var.a(b4);
                        break;
                    }
                } else {
                    pz5 pz5Var2 = sz5Var.f0;
                    if (pz5Var2 != null) {
                        pz5Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                g48 g48Var = (g48) obj;
                k38 k38Var = g48Var.E1;
                g48Var.T0 = b4;
                if (b4 == 1) {
                    g48Var.j0 = g48Var.h0;
                } else if (b4 == 4) {
                    g48Var.j0 = g48Var.i0;
                } else if (b4 == 2) {
                    g48Var.j0 = g48Var.f0;
                } else if (b4 == 3) {
                    g48Var.j0 = g48Var.g0;
                } else {
                    g48Var.j0 = g48Var.e0;
                }
                g2a g2aVar = (g2a) view.getTag();
                PhotoViewer.r0().T1(null, g48Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(g48Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, k38Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(g48Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, k38Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(g48Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, k38Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = g48Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(g2aVar), k38Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = g48Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(g2aVar), k38Var);
                    break;
                }
            case 5:
                vp8 vp8Var = ((tp8) obj).b;
                if (vp8Var.r && (ngcVar = vp8Var.f) != null) {
                    ngcVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final c82 c82Var = ((jm9) obj).a.a;
                trb trbVar = c82Var.a;
                em9 em9Var = c82Var.r;
                mk0 P2 = em9Var.P2();
                byte b5 = 6;
                byte b6 = 9;
                byte b7 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    em9Var.s3();
                                    break;
                                }
                            } else {
                                if (P2 != null) {
                                    TL_iv.PageBlock pageBlock = P2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = c82Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                c82.W(context, str, new ux1(c82Var, pageblockmath, b5), trbVar);
                                break;
                            }
                        } else {
                            np9 np9Var = em9Var.q4;
                            if (np9Var == null && (Q2 = em9Var.Q2()) != null && Q2.getModel() != null) {
                                View findFocus = em9Var.findFocus();
                                if ((findFocus instanceof tj9) && (q = Q2.q((tj9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    em9Var.e2(Q2);
                                    if (Q2.I.add(pagetablecell)) {
                                        Q2.w.invalidate();
                                        Q2.v();
                                    }
                                    np9Var = Q2;
                                }
                            }
                            if (np9Var != null && np9Var.getModel() != null && !np9Var.I.isEmpty()) {
                                em9Var.K4(np9Var);
                                break;
                            } else {
                                em9Var.Q1(aq9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        jw5 jw5Var = c82Var.I;
                        if (jw5Var != null) {
                            jw5Var.v();
                        }
                        final jw5 I = jw5.I(c82Var, trbVar, view);
                        I.b0 = true;
                        I.i(P2 == null || !P2.b(), R.drawable.field_carret_empty, null, xd6.M0(2131753984, null), new n72(c82Var, P2, r11 ? (byte) 1 : (byte) 0));
                        I.i((P2 == null || !P2.b() || P2.a() || P2.c()) ? false : true, R.drawable.iv_list, null, xd6.M0(2131753991, null), new n72(c82Var, P2, b3));
                        I.i(P2 != null && P2.b() && !P2.a() && P2.c(), R.drawable.iv_ordered_list, null, xd6.M0(2131753988, null), new n72(c82Var, P2, (byte) 3));
                        I.i(P2 != null && P2.b() && P2.a() && !P2.c(), R.drawable.iv_todo, null, xd6.M0(2131753986, null), new n72(c82Var, P2, b2));
                        I.i(P2 != null && (P2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, xd6.M0(2131753972, null), new t72(em9Var, r11 ? (byte) 1 : (byte) 0));
                        boolean k2 = em9Var.k2();
                        boolean n2 = em9Var.n2();
                        if (k2 || n2) {
                            I.k();
                            if (k2) {
                                String M02 = xd6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: u72
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = z4;
                                        jw5 jw5Var2 = I;
                                        c82 c82Var2 = c82Var;
                                        switch (b8) {
                                            case 0:
                                                c82Var2.r.q3(false);
                                                jw5Var2.v();
                                                break;
                                            default:
                                                c82Var2.r.q3(true);
                                                jw5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (n2) {
                                String M03 = xd6.M0(2131753983, null);
                                final byte b8 = r11 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: u72
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b82 = b8;
                                        jw5 jw5Var2 = I;
                                        c82 c82Var2 = c82Var;
                                        switch (b82) {
                                            case 0:
                                                c82Var2.r.q3(false);
                                                jw5Var2.v();
                                                break;
                                            default:
                                                c82Var2.r.q3(true);
                                                jw5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.f0 = true;
                        I.c0();
                        c82Var.I = I;
                        break;
                    }
                } else {
                    int i3 = c82Var.n;
                    jw5 jw5Var2 = c82Var.I;
                    if (jw5Var2 != null) {
                        jw5Var2.v();
                    }
                    jw5 J = jw5.J(c82Var, trbVar, view, true);
                    J.b0 = true;
                    jw5 M = J.M();
                    boolean z5 = (ef7.s1(i3).D4() || wec.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, xd6.M0(2131753741, null), new xn1(J, r11 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    c82Var.O(M, P2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, xd6.M0(2131754015, null), qia.S0 + 2, J);
                    c82Var.O(M, P2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, xd6.M0(2131754014, null), qia.S0 + 1, J);
                    c82Var.O(M, P2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, xd6.M0(2131754013, null), qia.S0, J);
                    c82Var.O(M, P2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, xd6.M0(2131754012, null), qia.S0 - 1, J);
                    c82Var.O(M, P2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, xd6.M0(2131754011, null), qia.S0 - 2, J);
                    c82Var.O(M, P2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, xd6.M0(2131754010, null), qia.S0 - 3, J);
                    boolean z6 = P2 != null && em9.B3(P2.b);
                    lk9 lk9Var = new lk9(c82Var.getContext(), R.drawable.iv_h1);
                    lk9Var.a(z5);
                    byte b9 = 5;
                    J.i(z6, 0, lk9Var, xd6.M0(2131754016, null), new b10(J, M, b9));
                    J.i(P2 != null && (P2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, xd6.M0(2131753973, null), new n72(c82Var, P2, b9));
                    J.i(P2 != null && (P2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, xd6.M0(2131753981, null), new n72(c82Var, P2, b5));
                    boolean z7 = P2 != null && (P2.b instanceof TL_iv.pageBlockPullquote);
                    lk9 lk9Var2 = new lk9(c82Var.getContext(), R.drawable.iv_pullquote);
                    lk9Var2.a(z5);
                    J.i(z7, 0, lk9Var2, xd6.M0(2131753982, null), new n72(c82Var, P2, b7));
                    J.i(P2 != null && (P2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, xd6.M0(2131754040, null), new n72(c82Var, P2, (byte) 8));
                    boolean z8 = P2 != null && (P2.b instanceof TL_iv.pageBlockFooter);
                    lk9 lk9Var3 = new lk9(c82Var.getContext(), R.drawable.iv_footer);
                    lk9Var3.a(z5);
                    J.i(z8, 0, lk9Var3, xd6.M0(2131754017, null), new n72(c82Var, P2, b6));
                    J.c0();
                    c82Var.I = J;
                    break;
                }
                break;
            default:
                final yma ymaVar = (yma) obj;
                vja vjaVar = ymaVar.a0;
                jma jmaVar = ymaVar.U;
                trb trbVar2 = ymaVar.I1;
                long j = ymaVar.m1;
                SparseArray[] sparseArrayArr = ymaVar.c1;
                e eVar = ymaVar.y1;
                if (b4 == 101) {
                    byte b10 = 13;
                    if (!yma.j0(ymaVar.getSelectedTab()) && ymaVar.getSelectedTab() != 13) {
                        if (ymaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((dx9) arrayList6.get(i4)).a;
                                if (jmaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (jfc.u(X1)) {
                                            str = xd6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = jfc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, ymaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? xd6.a0(null, null, z ? 2131752038 : 2131752034, str) : xd6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = a0;
                            idVar.U = arrayList7.size() == 1 ? xd6.a0(null, null, z ? 2131752039 : 2131752040, str) : xd6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = xd6.M0(2131746040, null);
                            final byte b11 = r11 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new fd() { // from class: ija
                                @Override // fd
                                public final void u(id idVar2, int i5) {
                                    byte b12 = b11;
                                    ArrayList arrayList8 = arrayList7;
                                    yma ymaVar2 = ymaVar;
                                    switch (b12) {
                                        case 0:
                                            e eVar2 = ymaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, ymaVar2.m1);
                                            e31.b0(eVar2).Q(R.raw.ic_delete, 36, xd6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            ymaVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                ymaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            ymaVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            eVar.showDialog(idVar);
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, null);
                                break;
                            }
                        } else {
                            if (ig3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (ig3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            jj.y(eVar, user, M0, encryptedChat, null, ymaVar.f1, null, ymaVar.c1, null, 0, 0, null, new yia(ymaVar, b10), null, ymaVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (ymaVar.l0() && vjaVar != null && vjaVar.getCurrentList() != null) {
                            m9b currentList = vjaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((a77) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, trbVar2, ymaVar.getContext());
                                String M06 = xd6.M0(arrayList8.size() > 1 ? 2131751517 : 2131751521, null);
                                id idVar2 = alertDialog$Builder2.a;
                                idVar2.S = M06;
                                idVar2.U = xd6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(xd6.M0(2131751555, null), new u78(ymaVar, currentList, arrayList8, b10));
                                alertDialog$Builder2.g(xd6.M0(2131752562, null), new bv9((byte) 28));
                                idVar2.show();
                                idVar2.h();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((a77) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, trbVar2, ymaVar.getContext());
                                String M07 = xd6.M0(arrayList9.size() > 1 ? 2131751446 : 2131751444, null);
                                id idVar3 = alertDialog$Builder3.a;
                                idVar3.S = M07;
                                idVar3.U = xd6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = xd6.M0(2131751555, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new fd() { // from class: ija
                                    @Override // fd
                                    public final void u(id idVar22, int i52) {
                                        byte b12 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        yma ymaVar2 = ymaVar;
                                        switch (b12) {
                                            case 0:
                                                e eVar2 = ymaVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, ymaVar2.m1);
                                                e31.b0(eVar2).Q(R.raw.ic_delete, 36, xd6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                ymaVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    ymaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                ymaVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(xd6.M0(2131752562, null), new bv9((byte) 29));
                                idVar3.show();
                                idVar3.h();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (ymaVar.h1 != null) {
                        ef7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = ymaVar.h1;
                        messagesController.getClass();
                        if (ef7.Q2(userFull)) {
                            ni5 ni5Var = ymaVar.H1;
                            if (ni5Var != null) {
                                ni5Var.u(xd6.M0(2131750486, null));
                                ymaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (ymaVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(ymaVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            ni5 ni5Var2 = ymaVar.H1;
                            if (ni5Var2 != null) {
                                ni5Var2.u((!gd2.T(M09) || M09.megagroup) ? xd6.M0(2131750487, null) : xd6.M0(2131750488, null));
                                ymaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (ymaVar.e0()) {
                        ni5 ni5Var3 = ymaVar.H1;
                        if (ni5Var3 != null) {
                            ni5Var3.u(xd6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            ymaVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        gk3 gk3Var = new gk3(bundle);
                        gk3Var.E2 = new zia(ymaVar);
                        eVar.presentFragment(gk3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        a77 a77Var = (a77) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = a77.B0(a77Var.k);
                        if (ig3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (ig3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", a77Var.e1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        cv1 cv1Var = new cv1(bundle2);
                        cv1Var.e8 = a77Var.e1();
                        long j3 = ymaVar.G;
                        if (j3 != 0) {
                            up4.a(cv1Var, th7.a(B0, j3));
                            bundle2.putInt("message_id", a77Var.e1());
                        }
                        eVar.presentFragment(cv1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (ymaVar.getClosestTab() != 8) {
                        ex9 F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((dx9) arrayList10.get(i7)).a;
                            if (jmaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                tla[] tlaVarArr = ymaVar.n0;
                                if (i8 < tlaVarArr.length) {
                                    tla tlaVar = tlaVarArr[i8];
                                    if (tlaVar.F == 11) {
                                        tlaVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new s66(33, eVar.getCurrentAccount(), null, ymaVar.getContext(), eVar));
                        }
                        ymaVar.E(true);
                        break;
                    } else {
                        ila ilaVar = ymaVar.f0;
                        if (ilaVar != null && ilaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((a77) sparseArrayArr[0].valueAt(i9)).e1()));
                            }
                            ymaVar.a1(arrayList12, b4 == 103);
                            ymaVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
