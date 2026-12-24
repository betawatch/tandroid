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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        cqc cqcVar;
        qw9 V2;
        tw9 q;
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.EncryptedChat encryptedChat;
        boolean z;
        byte b = this.a;
        String str = "";
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        byte b2 = 2;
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
                mbVar.z0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((gw1) obj).b[b3];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                f61 f61Var = ((v02) obj).h;
                if (f61Var != null) {
                    f61Var.f(b3);
                    break;
                }
                break;
            case 3:
                o46 o46Var = (o46) obj;
                o46Var.R.dismiss();
                int i = o46Var.d0;
                if (i >= 0) {
                    f71 f71Var = o46Var.e0;
                    int[] iArr = f71Var.c;
                    if (!f71Var.b) {
                        f71Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = hqa.q().getInt(nu9.k(i2, "keep_media_type_"), f71.b(i2));
                        }
                    }
                    iArr[i] = b3;
                    hqa.q().edit().putInt("keep_media_type_" + i, b3).apply();
                    l46 l46Var = o46Var.f0;
                    if (l46Var != null) {
                        l46Var.a(b3);
                        break;
                    }
                } else {
                    l46 l46Var2 = o46Var.f0;
                    if (l46Var2 != null) {
                        l46Var2.a(b3);
                        break;
                    }
                }
                break;
            case 4:
                jb8 jb8Var = (jb8) obj;
                ma8 ma8Var = jb8Var.E1;
                jb8Var.T0 = b3;
                if (b3 == 1) {
                    jb8Var.j0 = jb8Var.h0;
                } else if (b3 == 4) {
                    jb8Var.j0 = jb8Var.i0;
                } else if (b3 == 2) {
                    jb8Var.j0 = jb8Var.f0;
                } else if (b3 == 3) {
                    jb8Var.j0 = jb8Var.g0;
                } else {
                    jb8Var.j0 = jb8Var.e0;
                }
                i9a i9aVar = (i9a) view.getTag();
                PhotoViewer.s0().U1(null, jb8Var, null);
                if (b3 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(jb8Var.k1);
                    PhotoViewer.s0().k1(arrayList, 0, ma8Var);
                    break;
                } else if (b3 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(jb8Var.m1);
                    PhotoViewer.s0().k1(arrayList2, 0, ma8Var);
                    break;
                } else if (b3 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(jb8Var.n1);
                    PhotoViewer.s0().k1(arrayList3, 0, ma8Var);
                    break;
                } else if (b3 == 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    ArrayList arrayList4 = jb8Var.j1;
                    s0.k1(arrayList4, arrayList4.indexOf(i9aVar), ma8Var);
                    break;
                } else {
                    PhotoViewer s02 = PhotoViewer.s0();
                    ArrayList arrayList5 = jb8Var.l1;
                    s02.k1(arrayList5, arrayList5.indexOf(i9aVar), ma8Var);
                    break;
                }
            case 5:
                yw8 yw8Var = ((ww8) obj).b;
                if (yw8Var.r && (cqcVar = yw8Var.f) != null) {
                    cqcVar.a(Integer.valueOf(b3));
                    break;
                }
                break;
            case 6:
                final l92 l92Var = ((mt9) obj).a.a;
                k0c k0cVar = l92Var.c;
                ht9 ht9Var = l92Var.K;
                vl0 U2 = ht9Var.U2();
                byte b4 = 9;
                byte b5 = 7;
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 != 4) {
                            if (b3 != 7) {
                                if (b3 == 9) {
                                    ht9Var.x3();
                                    break;
                                }
                            } else {
                                if (U2 != null) {
                                    TL_iv.PageBlock pageBlock = U2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = l92Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                l92.p0(context, str, new nx1(l92Var, pageblockmath, b5), k0cVar);
                                break;
                            }
                        } else {
                            qw9 qw9Var = ht9Var.q4;
                            if (qw9Var == null && (V2 = ht9Var.V2()) != null && V2.getModel() != null) {
                                View findFocus = ht9Var.findFocus();
                                if ((findFocus instanceof wq9) && (q = V2.q((wq9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    ht9Var.j2(V2);
                                    if (V2.I.add(pagetablecell)) {
                                        V2.w.invalidate();
                                        V2.v();
                                    }
                                    qw9Var = V2;
                                }
                            }
                            if (qw9Var != null && qw9Var.getModel() != null && !qw9Var.I.isEmpty()) {
                                ht9Var.P4(qw9Var);
                                break;
                            } else {
                                ht9Var.V1(dx9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        g16 g16Var = l92Var.T;
                        if (g16Var != null) {
                            g16Var.v();
                        }
                        final g16 I = g16.I(l92Var, k0cVar, view);
                        I.h0 = true;
                        I.i(U2 == null || !U2.b(), R.drawable.field_carret_empty, null, wi6.M0(2131753984, null), new w82(l92Var, U2, r12 ? (byte) 1 : (byte) 0));
                        I.i((U2 == null || !U2.b() || U2.a() || U2.c()) ? false : true, R.drawable.iv_list, null, wi6.M0(2131753991, null), new w82(l92Var, U2, b2));
                        I.i(U2 != null && U2.b() && !U2.a() && U2.c(), R.drawable.iv_ordered_list, null, wi6.M0(2131753988, null), new w82(l92Var, U2, (byte) 3));
                        I.i(U2 != null && U2.b() && U2.a() && !U2.c(), R.drawable.iv_todo, null, wi6.M0(2131753986, null), new w82(l92Var, U2, (byte) 4));
                        I.i(U2 != null && (U2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, wi6.M0(2131753972, null), new d92(ht9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean p2 = ht9Var.p2();
                        boolean s2 = ht9Var.s2();
                        if (p2 || s2) {
                            I.k();
                            if (p2) {
                                String M02 = wi6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: e92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        g16 g16Var2 = I;
                                        l92 l92Var2 = l92Var;
                                        switch (b6) {
                                            case 0:
                                                l92Var2.K.v3(false);
                                                g16Var2.v();
                                                break;
                                            default:
                                                l92Var2.K.v3(true);
                                                g16Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (s2) {
                                String M03 = wi6.M0(2131753983, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: e92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        g16 g16Var2 = I;
                                        l92 l92Var2 = l92Var;
                                        switch (b62) {
                                            case 0:
                                                l92Var2.K.v3(false);
                                                g16Var2.v();
                                                break;
                                            default:
                                                l92Var2.K.v3(true);
                                                g16Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        l92Var.T = I;
                        break;
                    }
                } else {
                    int i3 = l92Var.J;
                    g16 g16Var2 = l92Var.T;
                    if (g16Var2 != null) {
                        g16Var2.v();
                    }
                    g16 J = g16.J(l92Var, k0cVar, view, true);
                    J.h0 = true;
                    g16 M = J.M();
                    boolean z5 = (pk7.u1(i3).G4() || znc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, wi6.M0(2131753742, null), new mo1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    l92Var.d0(M, U2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, wi6.M0(2131754015, null), hqa.T0 + 2, J);
                    l92Var.d0(M, U2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, wi6.M0(2131754014, null), hqa.T0 + 1, J);
                    l92Var.d0(M, U2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, wi6.M0(2131754013, null), hqa.T0, J);
                    l92Var.d0(M, U2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, wi6.M0(2131754012, null), hqa.T0 - 1, J);
                    l92Var.d0(M, U2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, wi6.M0(2131754011, null), hqa.T0 - 2, J);
                    l92Var.d0(M, U2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, wi6.M0(2131754010, null), hqa.T0 - 3, J);
                    boolean z6 = U2 != null && ht9.G3(U2.b);
                    qr9 qr9Var = new qr9(l92Var.getContext(), R.drawable.iv_h1);
                    qr9Var.a(z5);
                    J.i(z6, 0, qr9Var, wi6.M0(2131754016, null), new j20(J, M, (byte) 5));
                    J.i(U2 != null && (U2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, wi6.M0(2131753973, null), new w82(l92Var, U2, (byte) 5));
                    J.i(U2 != null && (U2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, wi6.M0(2131753981, null), new w82(l92Var, U2, (byte) 6));
                    boolean z7 = U2 != null && (U2.b instanceof TL_iv.pageBlockPullquote);
                    qr9 qr9Var2 = new qr9(l92Var.getContext(), R.drawable.iv_pullquote);
                    qr9Var2.a(z5);
                    J.i(z7, 0, qr9Var2, wi6.M0(2131753982, null), new w82(l92Var, U2, b5));
                    J.i(U2 != null && (U2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, wi6.M0(2131754040, null), new w82(l92Var, U2, (byte) 8));
                    boolean z8 = U2 != null && (U2.b instanceof TL_iv.pageBlockFooter);
                    qr9 qr9Var3 = new qr9(l92Var.getContext(), R.drawable.iv_footer);
                    qr9Var3.a(z5);
                    J.i(z8, 0, qr9Var3, wi6.M0(2131754017, null), new w82(l92Var, U2, b4));
                    J.c0();
                    l92Var.T = J;
                    break;
                }
                break;
            default:
                final kua kuaVar = (kua) obj;
                lra lraVar = kuaVar.K;
                vta vtaVar = kuaVar.H;
                k0c k0cVar2 = kuaVar.r1;
                long j = kuaVar.Z0;
                SparseArray[] sparseArrayArr = kuaVar.P0;
                e eVar = kuaVar.h1;
                if (b3 == 101) {
                    byte b7 = 13;
                    if (!kua.m0(kuaVar.getSelectedTab()) && kuaVar.getSelectedTab() != 13) {
                        if (kuaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().H1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((g4a) arrayList6.get(i4)).a;
                                if (vtaVar.x.contains(Long.valueOf(j2))) {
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
                                    TLRPC.User Z1 = eVar.getMessagesController().Z1(l);
                                    z = z9;
                                    if (Z1 != null) {
                                        if (moc.u(Z1)) {
                                            str = wi6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = moc.r(Z1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, kuaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? wi6.a0(null, null, z ? 2131752037 : 2131752033, str) : wi6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = a0;
                            deVar.U = arrayList7.size() == 1 ? wi6.a0(null, null, z ? 2131752038 : 2131752039, str) : wi6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = wi6.M0(2131745913, null);
                            final byte b8 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new vd() { // from class: bra
                                @Override // vd
                                public final void u(de deVar2, int i5) {
                                    byte b9 = b8;
                                    ArrayList arrayList8 = arrayList7;
                                    kua kuaVar2 = kuaVar;
                                    switch (b9) {
                                        case 0:
                                            e eVar2 = kuaVar2.h1;
                                            eVar2.getMessagesController().Q1().r(arrayList8, kuaVar2.Z0);
                                            j41.b0(eVar2).Q(R.raw.ic_delete, 36, wi6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            kuaVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                kuaVar2.h1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            kuaVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            eVar.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, null);
                                break;
                            }
                        } else {
                            if (qi3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (qi3.D(j)) {
                                user = eVar.getMessagesController().Z1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            dk.y(eVar, user, M0, encryptedChat, null, kuaVar.S0, null, kuaVar.P0, null, 0, 0, null, new qqa(kuaVar, (byte) 14), null, kuaVar.r1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (kuaVar.o0() && lraVar != null && lraVar.getCurrentList() != null) {
                            lhb currentList = lraVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((fc7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, k0cVar2, kuaVar.getContext());
                                String M06 = wi6.M0(arrayList8.size() > 1 ? 2131751516 : 2131751520, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M06;
                                deVar2.U = wi6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(wi6.M0(2131751554, null), new ve8(kuaVar, currentList, arrayList8, b7));
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), new ila((byte) 4));
                                deVar2.show();
                                deVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((fc7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, k0cVar2, kuaVar.getContext());
                                String M07 = wi6.M0(arrayList9.size() > 1 ? 2131751445 : 2131751443, null);
                                de deVar3 = alertDialog$Builder3.a;
                                deVar3.S = M07;
                                deVar3.U = wi6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = wi6.M0(2131751554, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new vd() { // from class: bra
                                    @Override // vd
                                    public final void u(de deVar22, int i52) {
                                        byte b9 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        kua kuaVar2 = kuaVar;
                                        switch (b9) {
                                            case 0:
                                                e eVar2 = kuaVar2.h1;
                                                eVar2.getMessagesController().Q1().r(arrayList82, kuaVar2.Z0);
                                                j41.b0(eVar2).Q(R.raw.ic_delete, 36, wi6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                kuaVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    kuaVar2.h1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                kuaVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(wi6.M0(2131752564, null), new ila((byte) 5));
                                deVar3.show();
                                deVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b3 == 100) {
                    if (kuaVar.U0 != null) {
                        pk7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = kuaVar.U0;
                        messagesController.getClass();
                        if (pk7.R2(userFull)) {
                            in5 in5Var = kuaVar.q1;
                            if (in5Var != null) {
                                in5Var.u(wi6.M0(2131750485, null));
                                kuaVar.q1.z(view, true);
                                break;
                            }
                        }
                    }
                    if (kuaVar.T0 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(kuaVar.T0.id));
                        if (eVar.getMessagesController().o2(M09)) {
                            in5 in5Var2 = kuaVar.q1;
                            if (in5Var2 != null) {
                                in5Var2.u((!bf2.T(M09) || M09.megagroup) ? wi6.M0(2131750486, null) : wi6.M0(2131750487, null));
                                kuaVar.q1.z(view, true);
                                break;
                            }
                        }
                    }
                    if (kuaVar.g0()) {
                        in5 in5Var3 = kuaVar.q1;
                        if (in5Var3 != null) {
                            in5Var3.u(wi6.M0(2131750488, "ForwardsRestrictedInfoBot"));
                            kuaVar.q1.z(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        om3 om3Var = new om3(bundle);
                        om3Var.E2 = new rqa(kuaVar);
                        eVar.presentFragment(om3Var);
                        break;
                    }
                } else if (b3 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        fc7 fc7Var = (fc7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = fc7.E0(fc7Var.k);
                        if (qi3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (qi3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-E0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", fc7Var.i1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        zv1 zv1Var = new zv1(bundle2);
                        zv1Var.g8 = fc7Var.i1();
                        long j3 = kuaVar.d;
                        if (j3 != 0) {
                            ps4.a(zv1Var, dn7.a(E0, j3));
                            bundle2.putInt("message_id", fc7Var.i1());
                        }
                        eVar.presentFragment(zv1Var, false);
                        break;
                    }
                } else if (b3 == 103 || b3 == 104) {
                    if (kuaVar.getClosestTab() != 8) {
                        h4a H1 = eVar.getMessagesController().H1();
                        ArrayList arrayList10 = H1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((g4a) arrayList10.get(i7)).a;
                            if (vtaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (H1.m(arrayList11, b3 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                gta[] gtaVarArr = kuaVar.V;
                                if (i8 < gtaVarArr.length) {
                                    gta gtaVar = gtaVarArr[i8];
                                    if (gtaVar.y == 11) {
                                        gtaVar.s.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new qb6(33, eVar.getCurrentAccount(), null, kuaVar.getContext(), eVar));
                        }
                        kuaVar.E(true);
                        break;
                    } else {
                        tsa tsaVar = kuaVar.P;
                        if (tsaVar != null && tsaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((fc7) sparseArrayArr[0].valueAt(i9)).i1()));
                            }
                            kuaVar.g1(arrayList12, b3 == 103);
                            kuaVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
