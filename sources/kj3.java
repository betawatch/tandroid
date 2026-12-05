// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        aj3 aj3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        yk3 yk3Var;
        byte b = this.a;
        UndoView undoView = null;
        boolean z = false;
        final byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    break;
                }
                break;
            case 1:
                cm3 cm3Var = (cm3) obj;
                kh7.s1(cm3Var.G).s.clear();
                kh7.e1().edit().remove("installReferer").commit();
                cm3Var.f();
                break;
            case 2:
                x89 x89Var = ((pm3) obj).f;
                if (!x89Var.b()) {
                    x89Var.setProgress(0.0f);
                    x89Var.d();
                    break;
                }
                break;
            case 3:
                ((bf3) obj).run();
                break;
            case 4:
                ((is3) obj).a();
                break;
            case 5:
                ((p04) obj).C0();
                break;
            case 6:
                Runnable runnable = ((b14) obj).R;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 7:
                c34 c34Var = (c34) obj;
                s44 s44Var = c34Var.G;
                ArrayList arrayList = s44Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    kh7.s1(s44Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    c34 c34Var2 = s44Var.S;
                    if (c34Var2 != null) {
                        c34Var2.q(1, 3);
                    }
                    x24 x24Var = s44Var.J;
                    if (x24Var != null) {
                        x24Var.p(s44Var.getEmojipacks());
                    }
                    c34Var.H();
                    break;
                }
                break;
            case 8:
                hb4 hb4Var = (hb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = hb4Var.getStickerSet();
                s44 s44Var2 = ((n44) obj).R;
                LongSparseArray longSparseArray = s44Var2.z1;
                LongSparseArray longSparseArray2 = s44Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (hb4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        s44Var2.u1.i(hb4Var.getStickerSet());
                        break;
                    } else {
                        hb4Var.b(true, true);
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        s44Var2.u1.q(hb4Var.getStickerSet());
                        break;
                    }
                }
                break;
            case 9:
                ((ai5) obj).dismiss();
                break;
            case 10:
                ((yb0) obj).y0();
                break;
            case 11:
                ((ei4) obj).T0();
                break;
            case 12:
                ((ei4) ((hd) obj).b).dismiss();
                break;
            case 13:
                x89 x89Var2 = (x89) ((hd) obj).b;
                if (!x89Var2.b()) {
                    x89Var2.setProgress(0.0f);
                    x89Var2.d();
                    break;
                }
                break;
            case 14:
                ((li4) obj).c();
                break;
            case 15:
                kj4 kj4Var = (kj4) ((hp0) obj).e;
                if (kj4Var.B0 && (aj3Var = kj4Var.E0) != null) {
                    aj3Var.run();
                    break;
                }
                break;
            case 16:
                jk4 jk4Var = (jk4) obj;
                gf6 gf6Var = jk4Var.s;
                if ((!jk4Var.r || gf6Var.c()) && jk4Var.y != null) {
                    jk4Var.r = true;
                    gf6Var.b = -1L;
                    gf6Var.c = -1L;
                    jk4Var.n.invalidate();
                    ei4.V0(jk4Var.I, jk4Var.y, new zx3((Object) jk4Var, (byte) 29));
                    break;
                }
                break;
            case 17:
                x89 x89Var3 = ((kk4) obj).a;
                if (!x89Var3.b()) {
                    x89Var3.setProgress(0.0f);
                    x89Var3.d();
                    break;
                }
                break;
            case 18:
                final nk4 nk4Var = (nk4) obj;
                jk4 jk4Var2 = (jk4) view.getParent();
                final qg7 currentFilter = jk4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = nk4Var.e;
                ny5 K = ny5.K(filtersSetupActivity, jk4Var2);
                String M0 = ag6.M0(2131750736, null);
                final boolean z2 = z ? 1 : 0;
                K.b(R.drawable.msg_edit, M0, new Runnable() { // from class: mk4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = z2;
                        qg7 qg7Var = currentFilter;
                        nk4 nk4Var2 = nk4Var;
                        switch (b3) {
                            case 0:
                                boolean z3 = qg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = nk4Var2.e;
                                if (!z3) {
                                    filtersSetupActivity2.presentFragment(new ri4(qg7Var, null));
                                    break;
                                } else {
                                    Context context = nk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new u86(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = qg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = nk4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = ag6.M0(2131750747, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M02;
                                    qdVar.U = ag6.M0(2131750746, null);
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ag6.M0(2131751555, null), new y54(nk4Var2, qg7Var, (byte) 3));
                                    filtersSetupActivity3.showDialog(qdVar);
                                    TextView textView = (TextView) qdVar.c(-1);
                                    if (textView != null) {
                                        jwb.X(textView, lvb.q7, null);
                                        break;
                                    }
                                } else {
                                    rq4.W0(filtersSetupActivity3, qg7Var.a, new wl3(nk4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_delete, ag6.M0(2131750744, null), new Runnable() { // from class: mk4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        qg7 qg7Var = currentFilter;
                        nk4 nk4Var2 = nk4Var;
                        switch (b3) {
                            case 0:
                                boolean z3 = qg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = nk4Var2.e;
                                if (!z3) {
                                    filtersSetupActivity2.presentFragment(new ri4(qg7Var, null));
                                    break;
                                } else {
                                    Context context = nk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new u86(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = qg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = nk4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = ag6.M0(2131750747, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M02;
                                    qdVar.U = ag6.M0(2131750746, null);
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ag6.M0(2131751555, null), new y54(nk4Var2, qg7Var, (byte) 3));
                                    filtersSetupActivity3.showDialog(qdVar);
                                    TextView textView = (TextView) qdVar.c(-1);
                                    if (textView != null) {
                                        jwb.X(textView, lvb.q7, null);
                                        break;
                                    }
                                } else {
                                    rq4.W0(filtersSetupActivity3, qg7Var.a, new wl3(nk4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, true);
                if (ag6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.Z0(jk4Var2, false));
                K.c0();
                break;
            case 19:
                rq4 rq4Var = (rq4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = rq4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = rq4Var.Q1;
                ArrayList arrayList2 = rq4Var.Z1;
                boolean z3 = rq4Var.S1;
                ArrayList arrayList3 = rq4Var.X1;
                int i = rq4Var.P1;
                e eVar = rq4Var.n1;
                nq4 nq4Var = rq4Var.c2;
                if (nq4Var == null || !nq4Var.r) {
                    if (arrayList3 == null) {
                        rq4Var.dismiss();
                        break;
                    } else if (!arrayList3.isEmpty() || z3) {
                        if (!arrayList2.isEmpty() || !(chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                long n = uh3.n((TLRPC.Peer) arrayList3.get(i2));
                                if (arrayList2.contains(Long.valueOf(n))) {
                                    arrayList4.add(eVar.getMessagesController().j1(n));
                                }
                            }
                            if (z3) {
                                TL_chatlists.TL_chatlists_leaveChatlist tL_chatlists_leaveChatlist = new TL_chatlists.TL_chatlists_leaveChatlist();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_leaveChatlist.chatlist = tL_inputChatlistDialogFilter;
                                tL_inputChatlistDialogFilter.filter_id = i;
                                tL_chatlists_leaveChatlist.peers.addAll(arrayList4);
                                tL_chatlists_joinChatlistInvite = tL_chatlists_leaveChatlist;
                            } else if (tL_chatlists_chatlistUpdates == null) {
                                if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                                    rq4Var.dismiss();
                                    break;
                                } else {
                                    TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                                    tL_chatlists_joinChatlistInvite2.slug = rq4Var.O1;
                                    tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                                    tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                                }
                            } else if (arrayList4.isEmpty()) {
                                TL_chatlists.TL_chatlists_hideChatlistUpdates tL_chatlists_hideChatlistUpdates = new TL_chatlists.TL_chatlists_hideChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter2 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_hideChatlistUpdates.chatlist = tL_inputChatlistDialogFilter2;
                                tL_inputChatlistDialogFilter2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(tL_chatlists_hideChatlistUpdates, null);
                                eVar.getMessagesController().i2(i);
                                rq4Var.dismiss();
                                break;
                            } else {
                                TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                                tL_inputChatlistDialogFilter3.filter_id = i;
                                tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                                tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                            }
                            zo5 parentLayout = eVar.getParentLayout();
                            if (z3) {
                                if (parentLayout != null) {
                                    e lastFragment = parentLayout.getLastFragment();
                                    byte b3 = 2;
                                    if (lastFragment instanceof bw1) {
                                        bw1 bw1Var = (bw1) lastFragment;
                                        bw1Var.i6();
                                        undoView = bw1Var.N3;
                                    } else if (lastFragment instanceof rl3) {
                                        undoView = ((rl3) lastFragment).w3();
                                    } else if (lastFragment instanceof FiltersSetupActivity) {
                                        undoView = ((FiltersSetupActivity) lastFragment).d0();
                                    } else if (lastFragment instanceof ri4) {
                                        List fragmentStack = parentLayout.getFragmentStack();
                                        if (fragmentStack.size() >= 2 && (cq1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                            FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) cq1.n(2, fragmentStack);
                                            lastFragment.finishFragment();
                                            undoView = filtersSetupActivity2.d0();
                                        }
                                    }
                                    UndoView undoView2 = undoView;
                                    if (undoView2 == null) {
                                        rq4Var.c2.a(true);
                                        rq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new do0((Object) rq4Var, (Object) lastFragment, (Object) arrayList4, (byte) 26));
                                        break;
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                            arrayList5.add(Long.valueOf(uh3.m((TLRPC.InputPeer) arrayList4.get(i3))));
                                        }
                                        kh7 messagesController = eVar.getMessagesController();
                                        ArrayList arrayList6 = messagesController.K0;
                                        messagesController.J0 = new ArrayList(messagesController.I0);
                                        int i4 = 0;
                                        while (i4 < messagesController.J0.size()) {
                                            if (((qg7) messagesController.J0.get(i4)).a == i) {
                                                messagesController.J0.remove(i4);
                                                i4--;
                                            }
                                            i4++;
                                        }
                                        arrayList6.clear();
                                        arrayList6.addAll(arrayList5);
                                        boolean isEmpty = arrayList6.isEmpty();
                                        boolean z4 = !isEmpty;
                                        messagesController.getNotificationCenter().k(rt7.P2, new Object[0]);
                                        if (!isEmpty) {
                                            messagesController.getNotificationCenter().k(3, new Object[0]);
                                        }
                                        Pair pair = new Pair(new u84(messagesController, i, z4, b3), new mic((byte) 28, messagesController, z4));
                                        undoView2.k(0L, 88, rq4Var.T1, Integer.valueOf(arrayList4.size()), new ai4((Object) rq4Var, (TLObject) tL_chatlists_joinChatlistInvite, (Object) pair, (byte) 5), (Runnable) pair.second);
                                        rq4Var.r2 = true;
                                        rq4Var.dismiss();
                                        eVar.getMessagesController().i2(i);
                                        break;
                                    }
                                }
                            } else if (parentLayout != null) {
                                ty1 ty1Var = new ty1((Object) rq4Var, (Object) arrayList4, (byte) 22);
                                jq4 jq4Var = tL_chatlists_chatlistUpdates != null ? new jq4(ty1Var, parentLayout) : new jq4(parentLayout, ty1Var);
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList4.size()) {
                                        if (rq4Var.Y1.contains(Long.valueOf(uh3.m((TLRPC.InputPeer) arrayList4.get(i5))))) {
                                            i5++;
                                        } else {
                                            boolean[] zArr = new boolean[1];
                                            eVar.getMessagesController().q0(1, zArr);
                                            if (zArr[0]) {
                                                eVar.getNotificationCenter().k(3, new Object[0]);
                                            }
                                        }
                                    }
                                }
                                rq4Var.c2.a(true);
                                rq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new ry3(rq4Var, jq4Var, (byte) 5));
                                break;
                            }
                        } else {
                            nq4 nq4Var2 = rq4Var.c2;
                            int i6 = -rq4Var.t2;
                            rq4Var.t2 = i6;
                            pl.C3(i6, nq4Var2, null);
                            wx0.E.a();
                            break;
                        }
                    } else {
                        rq4Var.dismiss();
                        break;
                    }
                }
                break;
            case 20:
                st4 st4Var = (st4) obj;
                ArrayList arrayList7 = st4Var.H;
                if (st4Var.e()) {
                    rt4 rt4Var = st4Var.J;
                    if (rt4Var != null && (yk3Var = ((vk3) rt4Var).a.D0) != null) {
                        yk3Var.Q(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (st4Var.J != null && ((vk4) arrayList7.get(i7)).h) {
                            ((vk3) st4Var.J).a((vk4) arrayList7.get(i7));
                        }
                    }
                    st4Var.d();
                    break;
                } else {
                    Runnable runnable2 = st4Var.E;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    } else {
                        st4Var.r.getText().clear();
                        break;
                    }
                }
                break;
            case 21:
                ((f62) obj).run();
                break;
            case 22:
                ((f62) obj).run();
                break;
            case 23:
                ((kz4) ((jz4) obj)).r.dismiss();
                break;
            case 24:
                g05 g05Var = (g05) obj;
                TextView textView = g05Var.p1;
                ny5 I = ny5.I(g05Var.c, g05Var.H0, textView);
                int[] iArr = g05.C1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    I.h(new en3((Object) g05Var, i9, (byte) 11), ag6.G(i9 / 3600, "GiftOfferHours", new Object[0]), i9 == g05Var.x1);
                }
                I.Y(5);
                g05Var.w0(textView, I, true);
                break;
            case 25:
                t05 t05Var = (t05) obj;
                LinkedHashMap linkedHashMap = t05Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    t05Var.dismiss();
                    t05Var.Q1.c.a(arrayList8);
                    break;
                }
                break;
            case 26:
                t15 t15Var = (t15) obj;
                t15Var.y0();
                t15Var.dismiss();
                break;
            case 27:
                ((ad5) obj).dismiss();
                break;
            case 28:
                ne5 ne5Var = (ne5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                ne5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            default:
                ((ue5) obj).f(false);
                break;
        }
    }
}
