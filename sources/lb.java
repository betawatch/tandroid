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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lb(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        glc glcVar;
        rt9 U2;
        ut9 q;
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
                mb mbVar = (mb) obj;
                if (b3 == 0) {
                    mbVar.U1 = !mbVar.U1;
                } else if (b3 == 1) {
                    mbVar.V1 = !mbVar.V1;
                } else if (b3 == 2) {
                    mbVar.W1 = !mbVar.W1;
                }
                mbVar.O1.O(true);
                mbVar.y0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((qw1) obj).b[b3];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                f61 f61Var = ((f12) obj).h;
                if (f61Var != null) {
                    f61Var.c(b3);
                    break;
                }
                break;
            case 3:
                e36 e36Var = (e36) obj;
                e36Var.R.dismiss();
                int i = e36Var.d0;
                if (i >= 0) {
                    f71 f71Var = e36Var.e0;
                    int[] iArr = f71Var.c;
                    if (!f71Var.b) {
                        f71Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = bna.q().getInt(op9.k(i2, "keep_media_type_"), f71.b(i2));
                        }
                    }
                    iArr[i] = b3;
                    bna.q().edit().putInt("keep_media_type_" + i, b3).apply();
                    b36 b36Var = e36Var.f0;
                    if (b36Var != null) {
                        b36Var.a(b3);
                        break;
                    }
                } else {
                    b36 b36Var2 = e36Var.f0;
                    if (b36Var2 != null) {
                        b36Var2.a(b3);
                        break;
                    }
                }
                break;
            case 4:
                w88 w88Var = (w88) obj;
                a88 a88Var = w88Var.E1;
                w88Var.T0 = b3;
                if (b3 == 1) {
                    w88Var.j0 = w88Var.h0;
                } else if (b3 == 4) {
                    w88Var.j0 = w88Var.i0;
                } else if (b3 == 2) {
                    w88Var.j0 = w88Var.f0;
                } else if (b3 == 3) {
                    w88Var.j0 = w88Var.g0;
                } else {
                    w88Var.j0 = w88Var.e0;
                }
                l6a l6aVar = (l6a) view.getTag();
                PhotoViewer.r0().T1(null, w88Var, null);
                if (b3 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(w88Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, a88Var);
                    break;
                } else if (b3 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(w88Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, a88Var);
                    break;
                } else if (b3 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(w88Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, a88Var);
                    break;
                } else if (b3 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = w88Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(l6aVar), a88Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = w88Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(l6aVar), a88Var);
                    break;
                }
            case 5:
                lu8 lu8Var = ((ju8) obj).b;
                if (lu8Var.r && (glcVar = lu8Var.f) != null) {
                    glcVar.a(Integer.valueOf(b3));
                    break;
                }
                break;
            case 6:
                final s92 s92Var = ((oq9) obj).a.a;
                iwb iwbVar = s92Var.c;
                jq9 jq9Var = s92Var.K;
                vl0 T2 = jq9Var.T2();
                byte b4 = 9;
                byte b5 = 7;
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 != 4) {
                            if (b3 != 7) {
                                if (b3 == 9) {
                                    jq9Var.w3();
                                    break;
                                }
                            } else {
                                if (T2 != null) {
                                    TL_iv.PageBlock pageBlock = T2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = s92Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                s92.o0(context, str, new xx1(s92Var, pageblockmath, b5), iwbVar);
                                break;
                            }
                        } else {
                            rt9 rt9Var = jq9Var.r4;
                            if (rt9Var == null && (U2 = jq9Var.U2()) != null && U2.getModel() != null) {
                                View findFocus = jq9Var.findFocus();
                                if ((findFocus instanceof yn9) && (q = U2.q((yn9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    jq9Var.i2(U2);
                                    if (U2.I.add(pagetablecell)) {
                                        U2.w.invalidate();
                                        U2.v();
                                    }
                                    rt9Var = U2;
                                }
                            }
                            if (rt9Var != null && rt9Var.getModel() != null && !rt9Var.I.isEmpty()) {
                                jq9Var.O4(rt9Var);
                                break;
                            } else {
                                jq9Var.U1(fu9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        wz5 wz5Var = s92Var.T;
                        if (wz5Var != null) {
                            wz5Var.v();
                        }
                        final wz5 I = wz5.I(s92Var, iwbVar, view);
                        I.h0 = true;
                        I.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, kh6.M0(2131753984, null), new d92(s92Var, T2, r11 ? (byte) 1 : (byte) 0));
                        I.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, kh6.M0(2131753991, null), new d92(s92Var, T2, (byte) 2));
                        I.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, kh6.M0(2131753988, null), new d92(s92Var, T2, (byte) 3));
                        I.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, kh6.M0(2131753986, null), new d92(s92Var, T2, b2));
                        I.i(T2 != null && (T2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, kh6.M0(2131753972, null), new k92(jq9Var, r11 ? (byte) 1 : (byte) 0));
                        boolean o2 = jq9Var.o2();
                        boolean r2 = jq9Var.r2();
                        if (o2 || r2) {
                            I.k();
                            if (o2) {
                                String M02 = kh6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: l92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        wz5 wz5Var2 = I;
                                        s92 s92Var2 = s92Var;
                                        switch (b6) {
                                            case 0:
                                                s92Var2.K.u3(false);
                                                wz5Var2.v();
                                                break;
                                            default:
                                                s92Var2.K.u3(true);
                                                wz5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (r2) {
                                String M03 = kh6.M0(2131753983, null);
                                final byte b6 = r11 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: l92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        wz5 wz5Var2 = I;
                                        s92 s92Var2 = s92Var;
                                        switch (b62) {
                                            case 0:
                                                s92Var2.K.u3(false);
                                                wz5Var2.v();
                                                break;
                                            default:
                                                s92Var2.K.u3(true);
                                                wz5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        s92Var.T = I;
                        break;
                    }
                } else {
                    int i3 = s92Var.J;
                    wz5 wz5Var2 = s92Var.T;
                    if (wz5Var2 != null) {
                        wz5Var2.v();
                    }
                    wz5 J = wz5.J(s92Var, iwbVar, view, true);
                    J.h0 = true;
                    wz5 M = J.M();
                    boolean z5 = (xi7.s1(i3).E4() || njc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, kh6.M0(2131753741, null), new zo1(J, r11 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    s92Var.d0(M, T2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, kh6.M0(2131754015, null), bna.R0 + 2, J);
                    s92Var.d0(M, T2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, kh6.M0(2131754014, null), bna.R0 + 1, J);
                    s92Var.d0(M, T2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, kh6.M0(2131754013, null), bna.R0, J);
                    s92Var.d0(M, T2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, kh6.M0(2131754012, null), bna.R0 - 1, J);
                    s92Var.d0(M, T2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, kh6.M0(2131754011, null), bna.R0 - 2, J);
                    s92Var.d0(M, T2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, kh6.M0(2131754010, null), bna.R0 - 3, J);
                    boolean z6 = T2 != null && jq9.F3(T2.b);
                    qo9 qo9Var = new qo9(s92Var.getContext(), R.drawable.iv_h1);
                    qo9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, qo9Var, kh6.M0(2131754016, null), new k20(J, M, b7));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, kh6.M0(2131753973, null), new d92(s92Var, T2, b7));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, kh6.M0(2131753981, null), new d92(s92Var, T2, (byte) 6));
                    boolean z7 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
                    qo9 qo9Var2 = new qo9(s92Var.getContext(), R.drawable.iv_pullquote);
                    qo9Var2.a(z5);
                    J.i(z7, 0, qo9Var2, kh6.M0(2131753982, null), new d92(s92Var, T2, b5));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, kh6.M0(2131754040, null), new d92(s92Var, T2, (byte) 8));
                    boolean z8 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
                    qo9 qo9Var3 = new qo9(s92Var.getContext(), R.drawable.iv_footer);
                    qo9Var3.a(z5);
                    J.i(z8, 0, qo9Var3, kh6.M0(2131754017, null), new d92(s92Var, T2, b4));
                    J.c0();
                    s92Var.T = J;
                    break;
                }
                break;
            default:
                final kra kraVar = (kra) obj;
                foa foaVar = kraVar.a0;
                vqa vqaVar = kraVar.U;
                iwb iwbVar2 = kraVar.I1;
                long j = kraVar.m1;
                SparseArray[] sparseArrayArr = kraVar.c1;
                e eVar = kraVar.y1;
                if (b3 == 101) {
                    byte b8 = 13;
                    if (!kra.m0(kraVar.getSelectedTab()) && kraVar.getSelectedTab() != 13) {
                        if (kraVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((j1a) arrayList6.get(i4)).a;
                                if (vqaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (bkc.u(X1)) {
                                            str = kh6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = bkc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar2, kraVar.getContext());
                            String a0 = arrayList7.size() == 1 ? kh6.a0(null, null, z ? 2131752039 : 2131752035, str) : kh6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = a0;
                            deVar.U = arrayList7.size() == 1 ? kh6.a0(null, null, z ? 2131752040 : 2131752041, str) : kh6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = kh6.M0(2131745987, null);
                            final byte b9 = r11 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new vd() { // from class: vna
                                @Override // vd
                                public final void m(de deVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    kra kraVar2 = kraVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = kraVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, kraVar2.m1);
                                            m41.b0(eVar2).Q(R.raw.ic_delete, 36, kh6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            kraVar2.F(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                kraVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            kraVar2.F(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            eVar.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                lxb.X(textView, nwb.q7, null);
                                break;
                            }
                        } else {
                            if (gi3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (gi3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            dk.y(eVar, user, M0, encryptedChat, null, kraVar.f1, null, kraVar.c1, null, 0, 0, null, new jna(kraVar, (byte) 15), null, kraVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (kraVar.o0() && foaVar != null && foaVar.getCurrentList() != null) {
                            eeb currentList = foaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((pa7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, iwbVar2, kraVar.getContext());
                                String M06 = kh6.M0(arrayList8.size() > 1 ? 2131751518 : 2131751522, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M06;
                                deVar2.U = kh6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(kh6.M0(2131751556, null), new ic8(kraVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), new zma((byte) 1));
                                deVar2.show();
                                deVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((pa7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, iwbVar2, kraVar.getContext());
                                String M07 = kh6.M0(arrayList9.size() > 1 ? 2131751447 : 2131751445, null);
                                de deVar3 = alertDialog$Builder3.a;
                                deVar3.S = M07;
                                deVar3.U = kh6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = kh6.M0(2131751556, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new vd() { // from class: vna
                                    @Override // vd
                                    public final void m(de deVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        kra kraVar2 = kraVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = kraVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, kraVar2.m1);
                                                m41.b0(eVar2).Q(R.raw.ic_delete, 36, kh6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                kraVar2.F(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    kraVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                kraVar2.F(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(kh6.M0(2131752563, null), new zma((byte) 2));
                                deVar3.show();
                                deVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b3 == 100) {
                    if (kraVar.h1 != null) {
                        xi7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = kraVar.h1;
                        messagesController.getClass();
                        if (xi7.Q2(userFull)) {
                            yl5 yl5Var = kraVar.H1;
                            if (yl5Var != null) {
                                yl5Var.u(kh6.M0(2131750487, null));
                                kraVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (kraVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(kraVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            yl5 yl5Var2 = kraVar.H1;
                            if (yl5Var2 != null) {
                                yl5Var2.u((!we2.T(M09) || M09.megagroup) ? kh6.M0(2131750488, null) : kh6.M0(2131750489, null));
                                kraVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (kraVar.g0()) {
                        yl5 yl5Var3 = kraVar.H1;
                        if (yl5Var3 != null) {
                            yl5Var3.u(kh6.M0(2131750490, "ForwardsRestrictedInfoBot"));
                            kraVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        bm3 bm3Var = new bm3(bundle);
                        bm3Var.E2 = new lna(kraVar);
                        eVar.presentFragment(bm3Var);
                        break;
                    }
                } else if (b3 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        pa7 pa7Var = (pa7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = pa7.B0(pa7Var.k);
                        if (gi3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (gi3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", pa7Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        kw1 kw1Var = new kw1(bundle2);
                        kw1Var.e8 = pa7Var.f1();
                        long j3 = kraVar.G;
                        if (j3 != 0) {
                            bs4.a(kw1Var, ll7.a(B0, j3));
                            bundle2.putInt("message_id", pa7Var.f1());
                        }
                        eVar.presentFragment(kw1Var, false);
                        break;
                    }
                } else if (b3 == 103 || b3 == 104) {
                    if (kraVar.getClosestTab() != 8) {
                        k1a F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((j1a) arrayList10.get(i7)).a;
                            if (vqaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b3 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                eqa[] eqaVarArr = kraVar.n0;
                                if (i8 < eqaVarArr.length) {
                                    eqa eqaVar = eqaVarArr[i8];
                                    if (eqaVar.F == 11) {
                                        eqaVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new fa6(33, eVar.getCurrentAccount(), null, kraVar.getContext(), eVar));
                        }
                        kraVar.F(true);
                        break;
                    } else {
                        tpa tpaVar = kraVar.f0;
                        if (tpaVar != null && tpaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((pa7) sparseArrayArr[0].valueAt(i9)).f1()));
                            }
                            kraVar.e1(arrayList12, b3 == 103);
                            kraVar.F(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
