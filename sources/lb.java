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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
        yvc yvcVar;
        t1a U2;
        w1a q;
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
        byte b2 = 4;
        byte b3 = 2;
        boolean z2 = false;
        boolean z3 = false;
        byte b4 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                mb mbVar = (mb) obj;
                if (b4 == 0) {
                    mbVar.X1 = !mbVar.X1;
                } else if (b4 == 1) {
                    mbVar.Y1 = !mbVar.Y1;
                } else if (b4 == 2) {
                    mbVar.Z1 = !mbVar.Z1;
                }
                mbVar.R1.O(true);
                mbVar.x0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((gx1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                z61 z61Var = ((e22) obj).h;
                if (z61Var != null) {
                    z61Var.e(b4);
                    break;
                }
                break;
            case 3:
                h96 h96Var = (h96) obj;
                h96Var.U.dismiss();
                int i = h96Var.g0;
                if (i >= 0) {
                    z71 z71Var = h96Var.h0;
                    int[] iArr = z71Var.c;
                    if (!z71Var.b) {
                        z71Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = hwa.q().getInt(le9.l(i2, "keep_media_type_"), z71.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    hwa.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    e96 e96Var = h96Var.i0;
                    if (e96Var != null) {
                        e96Var.a(b4);
                        break;
                    }
                } else {
                    e96 e96Var2 = h96Var.i0;
                    if (e96Var2 != null) {
                        e96Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                lg8 lg8Var = (lg8) obj;
                mf8 mf8Var = lg8Var.H1;
                lg8Var.W0 = b4;
                if (b4 == 1) {
                    lg8Var.m0 = lg8Var.k0;
                } else if (b4 == 4) {
                    lg8Var.m0 = lg8Var.l0;
                } else if (b4 == 2) {
                    lg8Var.m0 = lg8Var.i0;
                } else if (b4 == 3) {
                    lg8Var.m0 = lg8Var.j0;
                } else {
                    lg8Var.m0 = lg8Var.h0;
                }
                dfa dfaVar = (dfa) view.getTag();
                PhotoViewer.q0().T1(null, lg8Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(lg8Var.n1);
                    PhotoViewer.q0().j1(arrayList, 0, mf8Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(lg8Var.p1);
                    PhotoViewer.q0().j1(arrayList2, 0, mf8Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(lg8Var.q1);
                    PhotoViewer.q0().j1(arrayList3, 0, mf8Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    ArrayList arrayList4 = lg8Var.m1;
                    q0.j1(arrayList4, arrayList4.indexOf(dfaVar), mf8Var);
                    break;
                } else {
                    PhotoViewer q02 = PhotoViewer.q0();
                    ArrayList arrayList5 = lg8Var.o1;
                    q02.j1(arrayList5, arrayList5.indexOf(dfaVar), mf8Var);
                    break;
                }
            case 5:
                a29 a29Var = ((y19) obj).b;
                if (a29Var.r && (yvcVar = a29Var.f) != null) {
                    yvcVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final ta2 ta2Var = ((py9) obj).a.a;
                f6c f6cVar = ta2Var.c;
                ky9 ky9Var = ta2Var.N;
                mm0 T2 = ky9Var.T2();
                byte b5 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    ky9Var.w3();
                                    break;
                                }
                            } else {
                                if (T2 != null) {
                                    TL_iv.PageBlock pageBlock = T2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = ta2Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                ta2.o0(context, str, new py1(ta2Var, pageblockmath, b5), f6cVar);
                                break;
                            }
                        } else {
                            t1a t1aVar = ky9Var.u4;
                            if (t1aVar == null && (U2 = ky9Var.U2()) != null && U2.getModel() != null) {
                                View findFocus = ky9Var.findFocus();
                                if ((findFocus instanceof yv9) && (q = U2.q((yv9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    ky9Var.i2(U2);
                                    if (U2.L.add(pagetablecell)) {
                                        U2.w.invalidate();
                                        U2.v();
                                    }
                                    t1aVar = U2;
                                }
                            }
                            if (t1aVar != null && t1aVar.getModel() != null && !t1aVar.L.isEmpty()) {
                                ky9Var.O4(t1aVar);
                                break;
                            } else {
                                ky9Var.U1(g2a.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        y56 y56Var = ta2Var.W;
                        if (y56Var != null) {
                            y56Var.v();
                        }
                        final y56 I = y56.I(ta2Var, f6cVar, view);
                        I.h0 = true;
                        I.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, on6.M0(2131753984, null), new ea2(ta2Var, T2, r12 ? (byte) 1 : (byte) 0));
                        I.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, on6.M0(2131753991, null), new ea2(ta2Var, T2, b3));
                        I.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, on6.M0(2131753988, null), new ea2(ta2Var, T2, (byte) 3));
                        I.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, on6.M0(2131753986, null), new ea2(ta2Var, T2, b2));
                        I.i(T2 != null && (T2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, on6.M0(2131753972, null), new la2(ky9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean o2 = ky9Var.o2();
                        boolean r2 = ky9Var.r2();
                        if (o2 || r2) {
                            I.k();
                            if (o2) {
                                String M02 = on6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: ma2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        y56 y56Var2 = I;
                                        ta2 ta2Var2 = ta2Var;
                                        switch (b6) {
                                            case 0:
                                                ta2Var2.N.u3(false);
                                                y56Var2.v();
                                                break;
                                            default:
                                                ta2Var2.N.u3(true);
                                                y56Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (r2) {
                                String M03 = on6.M0(2131753983, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: ma2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        y56 y56Var2 = I;
                                        ta2 ta2Var2 = ta2Var;
                                        switch (b62) {
                                            case 0:
                                                ta2Var2.N.u3(false);
                                                y56Var2.v();
                                                break;
                                            default:
                                                ta2Var2.N.u3(true);
                                                y56Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        ta2Var.W = I;
                        break;
                    }
                } else {
                    int i3 = ta2Var.M;
                    y56 y56Var2 = ta2Var.W;
                    if (y56Var2 != null) {
                        y56Var2.v();
                    }
                    y56 J = y56.J(ta2Var, f6cVar, view, true);
                    J.h0 = true;
                    y56 M = J.M();
                    boolean z5 = (ep7.s1(i3).E4() || ztc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, on6.M0(2131753742, null), new aq1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    ta2Var.d0(M, T2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, on6.M0(2131754015, null), hwa.S0 + 2, J);
                    ta2Var.d0(M, T2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, on6.M0(2131754014, null), hwa.S0 + 1, J);
                    ta2Var.d0(M, T2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, on6.M0(2131754013, null), hwa.S0, J);
                    ta2Var.d0(M, T2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, on6.M0(2131754012, null), hwa.S0 - 1, J);
                    ta2Var.d0(M, T2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, on6.M0(2131754011, null), hwa.S0 - 2, J);
                    ta2Var.d0(M, T2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, on6.M0(2131754010, null), hwa.S0 - 3, J);
                    boolean z6 = T2 != null && ky9.F3(T2.b);
                    rw9 rw9Var = new rw9(ta2Var.getContext(), R.drawable.iv_h1);
                    rw9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, rw9Var, on6.M0(2131754016, null), new t20(J, M, b7));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, on6.M0(2131753973, null), new ea2(ta2Var, T2, b7));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, on6.M0(2131753981, null), new ea2(ta2Var, T2, (byte) 6));
                    boolean z7 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
                    rw9 rw9Var2 = new rw9(ta2Var.getContext(), R.drawable.iv_pullquote);
                    rw9Var2.a(z5);
                    J.i(z7, 0, rw9Var2, on6.M0(2131753982, null), new ea2(ta2Var, T2, b5));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, on6.M0(2131754040, null), new ea2(ta2Var, T2, (byte) 8));
                    boolean z8 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
                    rw9 rw9Var3 = new rw9(ta2Var.getContext(), R.drawable.iv_footer);
                    rw9Var3.a(z5);
                    J.i(z8, 0, rw9Var3, on6.M0(2131754017, null), new ea2(ta2Var, T2, (byte) 9));
                    J.c0();
                    ta2Var.W = J;
                    break;
                }
                break;
            default:
                final m0b m0bVar = (m0b) obj;
                lxa lxaVar = m0bVar.N;
                xza xzaVar = m0bVar.K;
                f6c f6cVar2 = m0bVar.s1;
                long j = m0bVar.a1;
                SparseArray[] sparseArrayArr = m0bVar.Q0;
                e eVar = m0bVar.i1;
                if (b4 == 101) {
                    byte b8 = 13;
                    if (!m0b.l0(m0bVar.getSelectedTab()) && m0bVar.getSelectedTab() != 13) {
                        if (m0bVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((baa) arrayList6.get(i4)).a;
                                if (xzaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (muc.u(X1)) {
                                            str = on6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = muc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, m0bVar.getContext());
                            String a0 = arrayList7.size() == 1 ? on6.a0(null, null, z ? 2131752040 : 2131752036, str) : on6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = a0;
                            eeVar.X = arrayList7.size() == 1 ? on6.a0(null, null, z ? 2131752041 : 2131752042, str) : on6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = on6.M0(2131745927, null);
                            final byte b9 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new wd() { // from class: bxa
                                @Override // wd
                                public final void p(ee eeVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    m0b m0bVar2 = m0bVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = m0bVar2.i1;
                                            eVar2.getMessagesController().O1().r(arrayList8, m0bVar2.a1);
                                            d51.b0(eVar2).Q(R.raw.ic_delete, 36, on6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            m0bVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                m0bVar2.i1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            m0bVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            eVar.showDialog(eeVar);
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, null);
                                break;
                            }
                        } else {
                            if (gl3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (gl3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            ek.y(eVar, user, M0, encryptedChat, null, m0bVar.T0, null, m0bVar.Q0, null, 0, 0, null, new pwa(m0bVar, (byte) 15), null, m0bVar.s1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (m0bVar.n0() && lxaVar != null && lxaVar.getCurrentList() != null) {
                            inb currentList = lxaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((ug7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, f6cVar2, m0bVar.getContext());
                                String M06 = on6.M0(arrayList8.size() > 1 ? 2131751519 : 2131751523, null);
                                ee eeVar2 = alertDialog$Builder2.a;
                                eeVar2.V = M06;
                                eeVar2.X = on6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(on6.M0(2131751557, null), new xj8(m0bVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(on6.M0(2131752564, null), new ffa((byte) 9));
                                eeVar2.show();
                                eeVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((ug7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, f6cVar2, m0bVar.getContext());
                                String M07 = on6.M0(arrayList9.size() > 1 ? 2131751448 : 2131751446, null);
                                ee eeVar3 = alertDialog$Builder3.a;
                                eeVar3.V = M07;
                                eeVar3.X = on6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = on6.M0(2131751557, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new wd() { // from class: bxa
                                    @Override // wd
                                    public final void p(ee eeVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        m0b m0bVar2 = m0bVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = m0bVar2.i1;
                                                eVar2.getMessagesController().O1().r(arrayList82, m0bVar2.a1);
                                                d51.b0(eVar2).Q(R.raw.ic_delete, 36, on6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                m0bVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    m0bVar2.i1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                m0bVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(on6.M0(2131752564, null), new ffa((byte) 10));
                                eeVar3.show();
                                eeVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (m0bVar.V0 != null) {
                        ep7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = m0bVar.V0;
                        messagesController.getClass();
                        if (ep7.Q2(userFull)) {
                            pr5 pr5Var = m0bVar.r1;
                            if (pr5Var != null) {
                                pr5Var.v(on6.M0(2131750488, null));
                                m0bVar.r1.z(view, true);
                                break;
                            }
                        }
                    }
                    if (m0bVar.U0 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(m0bVar.U0.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            pr5 pr5Var2 = m0bVar.r1;
                            if (pr5Var2 != null) {
                                pr5Var2.v((!dg2.T(M09) || M09.megagroup) ? on6.M0(2131750489, null) : on6.M0(2131750490, null));
                                m0bVar.r1.z(view, true);
                                break;
                            }
                        }
                    }
                    if (m0bVar.f0()) {
                        pr5 pr5Var3 = m0bVar.r1;
                        if (pr5Var3 != null) {
                            pr5Var3.v(on6.M0(2131750491, "ForwardsRestrictedInfoBot"));
                            m0bVar.r1.z(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        bp3 bp3Var = new bp3(bundle);
                        bp3Var.H2 = new rwa(m0bVar);
                        eVar.presentFragment(bp3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        ug7 ug7Var = (ug7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = ug7.B0(ug7Var.k);
                        if (gl3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (gl3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", ug7Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        zw1 zw1Var = new zw1(bundle2);
                        zw1Var.h8 = ug7Var.f1();
                        long j3 = m0bVar.d;
                        if (j3 != 0) {
                            lw4.a(zw1Var, rr7.a(B0, j3));
                            bundle2.putInt("message_id", ug7Var.f1());
                        }
                        eVar.presentFragment(zw1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (m0bVar.getClosestTab() != 8) {
                        caa F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((baa) arrayList10.get(i7)).a;
                            if (xzaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                hza[] hzaVarArr = m0bVar.b0;
                                if (i8 < hzaVarArr.length) {
                                    hza hzaVar = hzaVarArr[i8];
                                    if (hzaVar.y == 11) {
                                        hzaVar.s.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new ig6(33, eVar.getCurrentAccount(), null, m0bVar.getContext(), eVar));
                        }
                        m0bVar.E(true);
                        break;
                    } else {
                        tya tyaVar = m0bVar.S;
                        if (tyaVar != null && tyaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((ug7) sparseArrayArr[0].valueAt(i9)).f1()));
                            }
                            m0bVar.f1(arrayList12, b4 == 103);
                            m0bVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
