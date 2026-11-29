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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        rfc rfcVar;
        po9 P2;
        so9 q;
        TLRPC.Chat N0;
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
                View.OnClickListener onClickListener = ((fw1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                w51 w51Var = ((u02) obj).h;
                if (w51Var != null) {
                    w51Var.h(b4);
                    break;
                }
                break;
            case 3:
                kz5 kz5Var = (kz5) obj;
                kz5Var.R.dismiss();
                int i = kz5Var.d0;
                if (i >= 0) {
                    w61 w61Var = kz5Var.e0;
                    int[] iArr = w61Var.c;
                    if (!w61Var.b) {
                        w61Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = rha.q().getInt(mk9.k(i2, "keep_media_type_"), w61.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    rha.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    hz5 hz5Var = kz5Var.f0;
                    if (hz5Var != null) {
                        hz5Var.a(b4);
                        break;
                    }
                } else {
                    hz5 hz5Var2 = kz5Var.f0;
                    if (hz5Var2 != null) {
                        hz5Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                j38 j38Var = (j38) obj;
                n28 n28Var = j38Var.E1;
                j38Var.T0 = b4;
                if (b4 == 1) {
                    j38Var.j0 = j38Var.h0;
                } else if (b4 == 4) {
                    j38Var.j0 = j38Var.i0;
                } else if (b4 == 2) {
                    j38Var.j0 = j38Var.f0;
                } else if (b4 == 3) {
                    j38Var.j0 = j38Var.g0;
                } else {
                    j38Var.j0 = j38Var.e0;
                }
                h1a h1aVar = (h1a) view.getTag();
                PhotoViewer.r0().T1(null, j38Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(j38Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, n28Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(j38Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, n28Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(j38Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, n28Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = j38Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(h1aVar), n28Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = j38Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(h1aVar), n28Var);
                    break;
                }
            case 5:
                wo8 wo8Var = ((to8) obj).b;
                if (wo8Var.r && (rfcVar = wo8Var.f) != null) {
                    rfcVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final y82 y82Var = ((ml9) obj).a.a;
                wqb wqbVar = y82Var.a;
                hl9 hl9Var = y82Var.r;
                ml0 O2 = hl9Var.O2();
                byte b5 = 9;
                byte b6 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    hl9Var.r3();
                                    break;
                                }
                            } else {
                                if (O2 != null) {
                                    TL_iv.PageBlock pageBlock = O2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = y82Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                y82.W(context, str, new ox1(y82Var, pageblockmath, b6), wqbVar);
                                break;
                            }
                        } else {
                            po9 po9Var = hl9Var.q4;
                            if (po9Var == null && (P2 = hl9Var.P2()) != null && P2.getModel() != null) {
                                View findFocus = hl9Var.findFocus();
                                if ((findFocus instanceof vi9) && (q = P2.q((vi9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    hl9Var.d2(P2);
                                    if (P2.I.add(pagetablecell)) {
                                        P2.w.invalidate();
                                        P2.v();
                                    }
                                    po9Var = P2;
                                }
                            }
                            if (po9Var != null && po9Var.getModel() != null && !po9Var.I.isEmpty()) {
                                hl9Var.J4(po9Var);
                                break;
                            } else {
                                hl9Var.P1(cp9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        bw5 bw5Var = y82Var.I;
                        if (bw5Var != null) {
                            bw5Var.u();
                        }
                        final bw5 G = bw5.G(y82Var, wqbVar, view);
                        G.W = true;
                        G.i(O2 == null || !O2.b(), R.drawable.field_carret_empty, null, nd6.M0(2131753960, null), new j82(y82Var, O2, r11 ? (byte) 1 : (byte) 0));
                        G.i((O2 == null || !O2.b() || O2.a() || O2.c()) ? false : true, R.drawable.iv_list, null, nd6.M0(2131753967, null), new j82(y82Var, O2, b3));
                        G.i(O2 != null && O2.b() && !O2.a() && O2.c(), R.drawable.iv_ordered_list, null, nd6.M0(2131753964, null), new j82(y82Var, O2, (byte) 3));
                        G.i(O2 != null && O2.b() && O2.a() && !O2.c(), R.drawable.iv_todo, null, nd6.M0(2131753962, null), new j82(y82Var, O2, b2));
                        G.i(O2 != null && (O2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, nd6.M0(2131753948, null), new p82(hl9Var, r11 ? (byte) 1 : (byte) 0));
                        boolean j2 = hl9Var.j2();
                        boolean m2 = hl9Var.m2();
                        if (j2 || m2) {
                            G.j();
                            if (j2) {
                                String M0 = nd6.M0(2131753974, null);
                                final boolean z4 = z2 ? 1 : 0;
                                G.b(R.drawable.iv_list_tab, M0, new Runnable() { // from class: q82
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b7 = z4;
                                        bw5 bw5Var2 = G;
                                        y82 y82Var2 = y82Var;
                                        switch (b7) {
                                            case 0:
                                                y82Var2.r.p3(false);
                                                bw5Var2.u();
                                                break;
                                            default:
                                                y82Var2.r.p3(true);
                                                bw5Var2.u();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (m2) {
                                String M02 = nd6.M0(2131753959, null);
                                final byte b7 = r11 ? (byte) 1 : (byte) 0;
                                G.b(R.drawable.iv_list_untab, M02, new Runnable() { // from class: q82
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b72 = b7;
                                        bw5 bw5Var2 = G;
                                        y82 y82Var2 = y82Var;
                                        switch (b72) {
                                            case 0:
                                                y82Var2.r.p3(false);
                                                bw5Var2.u();
                                                break;
                                            default:
                                                y82Var2.r.p3(true);
                                                bw5Var2.u();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        G.a0 = true;
                        G.a0();
                        y82Var.I = G;
                        break;
                    }
                } else {
                    int i3 = y82Var.n;
                    bw5 bw5Var2 = y82Var.I;
                    if (bw5Var2 != null) {
                        bw5Var2.u();
                    }
                    bw5 H = bw5.H(y82Var, wqbVar, view, true);
                    H.W = true;
                    bw5 K = H.K();
                    boolean z5 = (ye7.t1(i3).E4() || aec.h(i3).p()) ? false : true;
                    K.b(R.drawable.ic_ab_back, nd6.M0(2131753717, null), new vo1(H, r11 ? (byte) 1 : (byte) 0), false);
                    K.j();
                    y82Var.O(K, O2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, nd6.M0(2131753991, null), rha.S0 + 2, H);
                    y82Var.O(K, O2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, nd6.M0(2131753990, null), rha.S0 + 1, H);
                    y82Var.O(K, O2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, nd6.M0(2131753989, null), rha.S0, H);
                    y82Var.O(K, O2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, nd6.M0(2131753988, null), rha.S0 - 1, H);
                    y82Var.O(K, O2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, nd6.M0(2131753987, null), rha.S0 - 2, H);
                    y82Var.O(K, O2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, nd6.M0(2131753986, null), rha.S0 - 3, H);
                    boolean z6 = O2 != null && hl9.A3(O2.b);
                    oj9 oj9Var = new oj9(y82Var.getContext(), R.drawable.iv_h1);
                    oj9Var.a(z5);
                    byte b8 = 5;
                    H.i(z6, 0, oj9Var, nd6.M0(2131753992, null), new b20(H, K, b8));
                    H.i(O2 != null && (O2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, nd6.M0(2131753949, null), new j82(y82Var, O2, b8));
                    H.i(O2 != null && (O2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, nd6.M0(2131753957, null), new j82(y82Var, O2, (byte) 6));
                    boolean z7 = O2 != null && (O2.b instanceof TL_iv.pageBlockPullquote);
                    oj9 oj9Var2 = new oj9(y82Var.getContext(), R.drawable.iv_pullquote);
                    oj9Var2.a(z5);
                    H.i(z7, 0, oj9Var2, nd6.M0(2131753958, null), new j82(y82Var, O2, b6));
                    H.i(O2 != null && (O2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, nd6.M0(2131754016, null), new j82(y82Var, O2, (byte) 8));
                    boolean z8 = O2 != null && (O2.b instanceof TL_iv.pageBlockFooter);
                    oj9 oj9Var3 = new oj9(y82Var.getContext(), R.drawable.iv_footer);
                    oj9Var3.a(z5);
                    H.i(z8, 0, oj9Var3, nd6.M0(2131753993, null), new j82(y82Var, O2, b5));
                    H.a0();
                    y82Var.I = H;
                    break;
                }
                break;
            default:
                final zla zlaVar = (zla) obj;
                wia wiaVar = zlaVar.a0;
                kla klaVar = zlaVar.U;
                wqb wqbVar2 = zlaVar.I1;
                long j = zlaVar.m1;
                SparseArray[] sparseArrayArr = zlaVar.c1;
                e eVar = zlaVar.y1;
                if (b4 == 101) {
                    byte b9 = 13;
                    if (!zla.j0(zlaVar.getSelectedTab()) && zlaVar.getSelectedTab() != 13) {
                        if (zlaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().G1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j3 = ((fw9) arrayList6.get(i4)).a;
                                if (klaVar.x.contains(Long.valueOf(j3))) {
                                    arrayList7.add(Long.valueOf(j3));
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
                                    TLRPC.Chat N02 = eVar.getMessagesController().N0(Long.valueOf(-longValue));
                                    z = z9;
                                    if (N02 != null) {
                                        str = N02.title;
                                        z = z9;
                                    }
                                } else if (longValue >= 0) {
                                    TLRPC.User Y1 = eVar.getMessagesController().Y1(l);
                                    z = z9;
                                    if (Y1 != null) {
                                        if (nec.u(Y1)) {
                                            str = nd6.M0(2131754213, null);
                                            z = z9;
                                        } else {
                                            str = nec.r(Y1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, zlaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? nd6.a0(null, null, z ? 2131752014 : 2131752010, str) : nd6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = a0;
                            ieVar.U = arrayList7.size() == 1 ? nd6.a0(null, null, z ? 2131752015 : 2131752016, str) : nd6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M03 = nd6.M0(2131746016, null);
                            final byte b10 = r11 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M03, new fe() { // from class: kia
                                @Override // fe
                                public final void v(ie ieVar2, int i5) {
                                    byte b11 = b10;
                                    ArrayList arrayList8 = arrayList7;
                                    zla zlaVar2 = zlaVar;
                                    switch (b11) {
                                        case 0:
                                            e eVar2 = zlaVar2.y1;
                                            eVar2.getMessagesController().P1().r(arrayList8, zlaVar2.m1);
                                            d41.b0(eVar2).Q(R.raw.ic_delete, 36, nd6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            zlaVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                zlaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            zlaVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            eVar.showDialog(ieVar);
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, null);
                                break;
                            }
                        } else {
                            if (fh3.B(j)) {
                                encryptedChat = eVar.getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                N0 = null;
                            } else if (fh3.D(j)) {
                                user = eVar.getMessagesController().Y1(Long.valueOf(j));
                                N0 = null;
                                encryptedChat = null;
                            } else {
                                N0 = eVar.getMessagesController().N0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            jk.y(eVar, user, N0, encryptedChat, null, zlaVar.f1, null, zlaVar.c1, null, 0, 0, null, new aia(zlaVar, b9), null, zlaVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (zlaVar.l0() && wiaVar != null && wiaVar.getCurrentList() != null) {
                            m8b currentList = wiaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((s67) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wqbVar2, zlaVar.getContext());
                                String M04 = nd6.M0(arrayList8.size() > 1 ? 2131751493 : 2131751497, null);
                                ie ieVar2 = alertDialog$Builder2.a;
                                ieVar2.S = M04;
                                ieVar2.U = nd6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(nd6.M0(2131751531, null), new w68(zlaVar, currentList, arrayList8, b9));
                                alertDialog$Builder2.g(nd6.M0(2131752538, null), new ou9((byte) 23));
                                ieVar2.show();
                                ieVar2.h();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((s67) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wqbVar2, zlaVar.getContext());
                                String M05 = nd6.M0(arrayList9.size() > 1 ? 2131751422 : 2131751420, null);
                                ie ieVar3 = alertDialog$Builder3.a;
                                ieVar3.S = M05;
                                ieVar3.U = nd6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M06 = nd6.M0(2131751531, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M06, new fe() { // from class: kia
                                    @Override // fe
                                    public final void v(ie ieVar22, int i52) {
                                        byte b11 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        zla zlaVar2 = zlaVar;
                                        switch (b11) {
                                            case 0:
                                                e eVar2 = zlaVar2.y1;
                                                eVar2.getMessagesController().P1().r(arrayList82, zlaVar2.m1);
                                                d41.b0(eVar2).Q(R.raw.ic_delete, 36, nd6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                zlaVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    zlaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                zlaVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(nd6.M0(2131752538, null), new ou9((byte) 24));
                                ieVar3.show();
                                ieVar3.h();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (zlaVar.h1 != null) {
                        ye7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = zlaVar.h1;
                        messagesController.getClass();
                        if (ye7.R2(userFull)) {
                            ei5 ei5Var = zlaVar.H1;
                            if (ei5Var != null) {
                                ei5Var.u(nd6.M0(2131750462, null));
                                zlaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (zlaVar.g1 != null) {
                        TLRPC.Chat N03 = eVar.getMessagesController().N0(Long.valueOf(zlaVar.g1.id));
                        if (eVar.getMessagesController().n2(N03)) {
                            ei5 ei5Var2 = zlaVar.H1;
                            if (ei5Var2 != null) {
                                ei5Var2.u((!de2.T(N03) || N03.megagroup) ? nd6.M0(2131750463, null) : nd6.M0(2131750464, null));
                                zlaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (zlaVar.e0()) {
                        ei5 ei5Var3 = zlaVar.H1;
                        if (ei5Var3 != null) {
                            ei5Var3.u(nd6.M0(2131750465, "ForwardsRestrictedInfoBot"));
                            zlaVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        bl3 bl3Var = new bl3(bundle);
                        bl3Var.E2 = new bia(zlaVar);
                        eVar.presentFragment(bl3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        s67 s67Var = (s67) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = s67.B0(s67Var.k);
                        if (fh3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (fh3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat N04 = eVar.getMessagesController().N0(Long.valueOf(-B0));
                            if (N04 != null && N04.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -N04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", s67Var.e1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        zv1 zv1Var = new zv1(bundle2);
                        zv1Var.d8 = s67Var.e1();
                        long j4 = zlaVar.G;
                        if (j4 != 0) {
                            up4.a(zv1Var, mh7.a(B0, j4));
                            bundle2.putInt("message_id", s67Var.e1());
                        }
                        eVar.presentFragment(zv1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (zlaVar.getClosestTab() != 8) {
                        gw9 G1 = eVar.getMessagesController().G1();
                        ArrayList arrayList10 = G1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j5 = ((fw9) arrayList10.get(i7)).a;
                            if (klaVar.x.contains(Long.valueOf(j5))) {
                                arrayList11.add(Long.valueOf(j5));
                            }
                        }
                        if (G1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                uka[] ukaVarArr = zlaVar.n0;
                                if (i8 < ukaVarArr.length) {
                                    uka ukaVar = ukaVarArr[i8];
                                    if (ukaVar.F == 11) {
                                        ukaVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new j66(33, eVar.getCurrentAccount(), null, zlaVar.getContext(), eVar));
                        }
                        zlaVar.E(true);
                        break;
                    } else {
                        jka jkaVar = zlaVar.f0;
                        if (jkaVar != null && jkaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((s67) sparseArrayArr[0].valueAt(i9)).e1()));
                            }
                            zlaVar.a1(arrayList12, b4 == 103);
                            zlaVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
