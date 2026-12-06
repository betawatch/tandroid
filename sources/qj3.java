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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qj3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gj3 gj3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        el3 el3Var;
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
                im3 im3Var = (im3) obj;
                qh7.s1(im3Var.G).s.clear();
                qh7.e1().edit().remove("installReferer").commit();
                im3Var.f();
                break;
            case 2:
                g99 g99Var = ((vm3) obj).f;
                if (!g99Var.b()) {
                    g99Var.setProgress(0.0f);
                    g99Var.d();
                    break;
                }
                break;
            case 3:
                ((hf3) obj).run();
                break;
            case 4:
                ((ms3) obj).a();
                break;
            case 5:
                ((t04) obj).C0();
                break;
            case 6:
                Runnable runnable = ((f14) obj).R;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 7:
                g34 g34Var = (g34) obj;
                w44 w44Var = g34Var.G;
                ArrayList arrayList = w44Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    qh7.s1(w44Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    g34 g34Var2 = w44Var.S;
                    if (g34Var2 != null) {
                        g34Var2.q(1, 3);
                    }
                    b34 b34Var = w44Var.J;
                    if (b34Var != null) {
                        b34Var.p(w44Var.getEmojipacks());
                    }
                    g34Var.H();
                    break;
                }
                break;
            case 8:
                lb4 lb4Var = (lb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = lb4Var.getStickerSet();
                w44 w44Var2 = ((r44) obj).R;
                LongSparseArray longSparseArray = w44Var2.z1;
                LongSparseArray longSparseArray2 = w44Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (lb4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        w44Var2.u1.i(lb4Var.getStickerSet());
                        break;
                    } else {
                        lb4Var.b(true, true);
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        w44Var2.u1.q(lb4Var.getStickerSet());
                        break;
                    }
                }
                break;
            case 9:
                ((gi5) obj).dismiss();
                break;
            case 10:
                ((dc0) obj).y0();
                break;
            case 11:
                ((ii4) obj).T0();
                break;
            case 12:
                ((ii4) ((ld) obj).b).dismiss();
                break;
            case 13:
                g99 g99Var2 = (g99) ((ld) obj).b;
                if (!g99Var2.b()) {
                    g99Var2.setProgress(0.0f);
                    g99Var2.d();
                    break;
                }
                break;
            case 14:
                ((pi4) obj).c();
                break;
            case 15:
                nj4 nj4Var = (nj4) ((mp0) obj).e;
                if (nj4Var.B0 && (gj3Var = nj4Var.E0) != null) {
                    gj3Var.run();
                    break;
                }
                break;
            case 16:
                lk4 lk4Var = (lk4) obj;
                lf6 lf6Var = lk4Var.s;
                if ((!lk4Var.r || lf6Var.c()) && lk4Var.y != null) {
                    lk4Var.r = true;
                    lf6Var.b = -1L;
                    lf6Var.c = -1L;
                    lk4Var.n.invalidate();
                    ii4.V0(lk4Var.I, lk4Var.y, new dy3((Object) lk4Var, (byte) 29));
                    break;
                }
                break;
            case 17:
                g99 g99Var3 = ((mk4) obj).a;
                if (!g99Var3.b()) {
                    g99Var3.setProgress(0.0f);
                    g99Var3.d();
                    break;
                }
                break;
            case 18:
                final pk4 pk4Var = (pk4) obj;
                lk4 lk4Var2 = (lk4) view.getParent();
                final wg7 currentFilter = lk4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = pk4Var.e;
                sy5 K = sy5.K(filtersSetupActivity, lk4Var2);
                String M0 = fg6.M0(2131750737, null);
                final boolean z2 = z ? 1 : 0;
                K.b(R.drawable.msg_edit, M0, new Runnable() { // from class: ok4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = z2;
                        wg7 wg7Var = currentFilter;
                        pk4 pk4Var2 = pk4Var;
                        switch (b3) {
                            case 0:
                                boolean z3 = wg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = pk4Var2.e;
                                if (!z3) {
                                    filtersSetupActivity2.presentFragment(new vi4(wg7Var, null));
                                    break;
                                } else {
                                    Context context = pk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new z86(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = wg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = pk4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = fg6.M0(2131750748, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M02;
                                    wdVar.U = fg6.M0(2131750747, null);
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                    alertDialog$Builder.j(fg6.M0(2131751556, null), new c64(pk4Var2, wg7Var, (byte) 3));
                                    filtersSetupActivity3.showDialog(wdVar);
                                    TextView textView = (TextView) wdVar.f(-1);
                                    if (textView != null) {
                                        qwb.X(textView, svb.q7, null);
                                        break;
                                    }
                                } else {
                                    tq4.W0(filtersSetupActivity3, wg7Var.a, new cm3(pk4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_delete, fg6.M0(2131750745, null), new Runnable() { // from class: ok4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        wg7 wg7Var = currentFilter;
                        pk4 pk4Var2 = pk4Var;
                        switch (b3) {
                            case 0:
                                boolean z3 = wg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = pk4Var2.e;
                                if (!z3) {
                                    filtersSetupActivity2.presentFragment(new vi4(wg7Var, null));
                                    break;
                                } else {
                                    Context context = pk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new z86(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = wg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = pk4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = fg6.M0(2131750748, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M02;
                                    wdVar.U = fg6.M0(2131750747, null);
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                    alertDialog$Builder.j(fg6.M0(2131751556, null), new c64(pk4Var2, wg7Var, (byte) 3));
                                    filtersSetupActivity3.showDialog(wdVar);
                                    TextView textView = (TextView) wdVar.f(-1);
                                    if (textView != null) {
                                        qwb.X(textView, svb.q7, null);
                                        break;
                                    }
                                } else {
                                    tq4.W0(filtersSetupActivity3, wg7Var.a, new cm3(pk4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, true);
                if (fg6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.a1(lk4Var2, false));
                K.c0();
                break;
            case 19:
                tq4 tq4Var = (tq4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = tq4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = tq4Var.Q1;
                ArrayList arrayList2 = tq4Var.Z1;
                boolean z3 = tq4Var.S1;
                ArrayList arrayList3 = tq4Var.X1;
                int i = tq4Var.P1;
                e eVar = tq4Var.n1;
                pq4 pq4Var = tq4Var.c2;
                if (pq4Var == null || !pq4Var.r) {
                    if (arrayList3 == null) {
                        tq4Var.dismiss();
                        break;
                    } else if (!arrayList3.isEmpty() || z3) {
                        if (!arrayList2.isEmpty() || !(chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                long n = ai3.n((TLRPC.Peer) arrayList3.get(i2));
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
                                    tq4Var.dismiss();
                                    break;
                                } else {
                                    TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                                    tL_chatlists_joinChatlistInvite2.slug = tq4Var.O1;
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
                                tq4Var.dismiss();
                                break;
                            } else {
                                TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                                tL_inputChatlistDialogFilter3.filter_id = i;
                                tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                                tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                            }
                            fp5 parentLayout = eVar.getParentLayout();
                            if (z3) {
                                if (parentLayout != null) {
                                    e lastFragment = parentLayout.getLastFragment();
                                    byte b3 = 2;
                                    if (lastFragment instanceof gw1) {
                                        gw1 gw1Var = (gw1) lastFragment;
                                        gw1Var.i6();
                                        undoView = gw1Var.N3;
                                    } else if (lastFragment instanceof xl3) {
                                        undoView = ((xl3) lastFragment).v3();
                                    } else if (lastFragment instanceof FiltersSetupActivity) {
                                        undoView = ((FiltersSetupActivity) lastFragment).d0();
                                    } else if (lastFragment instanceof vi4) {
                                        List fragmentStack = parentLayout.getFragmentStack();
                                        if (fragmentStack.size() >= 2 && (iq1.o(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                            FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) iq1.o(2, fragmentStack);
                                            lastFragment.finishFragment();
                                            undoView = filtersSetupActivity2.d0();
                                        }
                                    }
                                    UndoView undoView2 = undoView;
                                    if (undoView2 == null) {
                                        tq4Var.c2.a(true);
                                        tq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new io0((Object) tq4Var, (Object) lastFragment, (Object) arrayList4, (byte) 26));
                                        break;
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                            arrayList5.add(Long.valueOf(ai3.m((TLRPC.InputPeer) arrayList4.get(i3))));
                                        }
                                        qh7 messagesController = eVar.getMessagesController();
                                        ArrayList arrayList6 = messagesController.K0;
                                        messagesController.J0 = new ArrayList(messagesController.I0);
                                        int i4 = 0;
                                        while (i4 < messagesController.J0.size()) {
                                            if (((wg7) messagesController.J0.get(i4)).a == i) {
                                                messagesController.J0.remove(i4);
                                                i4--;
                                            }
                                            i4++;
                                        }
                                        arrayList6.clear();
                                        arrayList6.addAll(arrayList5);
                                        boolean isEmpty = arrayList6.isEmpty();
                                        boolean z4 = !isEmpty;
                                        messagesController.getNotificationCenter().k(yt7.P2, new Object[0]);
                                        if (!isEmpty) {
                                            messagesController.getNotificationCenter().k(3, new Object[0]);
                                        }
                                        Pair pair = new Pair(new y84(messagesController, i, z4, b3), new tic((byte) 28, messagesController, z4));
                                        undoView2.k(0L, 88, tq4Var.T1, Integer.valueOf(arrayList4.size()), new ei4((Object) tq4Var, (TLObject) tL_chatlists_joinChatlistInvite, (Object) pair, (byte) 5), (Runnable) pair.second);
                                        tq4Var.r2 = true;
                                        tq4Var.dismiss();
                                        eVar.getMessagesController().i2(i);
                                        break;
                                    }
                                }
                            } else if (parentLayout != null) {
                                yy1 yy1Var = new yy1((Object) tq4Var, (Object) arrayList4, (byte) 22);
                                lq4 lq4Var = tL_chatlists_chatlistUpdates != null ? new lq4(yy1Var, parentLayout) : new lq4(parentLayout, yy1Var);
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList4.size()) {
                                        if (tq4Var.Y1.contains(Long.valueOf(ai3.m((TLRPC.InputPeer) arrayList4.get(i5))))) {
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
                                tq4Var.c2.a(true);
                                tq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new vy3(tq4Var, lq4Var, (byte) 5));
                                break;
                            }
                        } else {
                            pq4 pq4Var2 = tq4Var.c2;
                            int i6 = -tq4Var.t2;
                            tq4Var.t2 = i6;
                            ul.C3(i6, pq4Var2, null);
                            by0.E.a();
                            break;
                        }
                    } else {
                        tq4Var.dismiss();
                        break;
                    }
                }
                break;
            case 20:
                wt4 wt4Var = (wt4) obj;
                ArrayList arrayList7 = wt4Var.H;
                if (wt4Var.e()) {
                    vt4 vt4Var = wt4Var.J;
                    if (vt4Var != null && (el3Var = ((bl3) vt4Var).a.D0) != null) {
                        el3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (wt4Var.J != null && ((xk4) arrayList7.get(i7)).h) {
                            ((bl3) wt4Var.J).a((xk4) arrayList7.get(i7));
                        }
                    }
                    wt4Var.d();
                    break;
                } else {
                    Runnable runnable2 = wt4Var.E;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    } else {
                        wt4Var.r.getText().clear();
                        break;
                    }
                }
                break;
            case 21:
                ((k62) obj).run();
                break;
            case 22:
                ((k62) obj).run();
                break;
            case 23:
                ((qz4) ((pz4) obj)).r.dismiss();
                break;
            case 24:
                m05 m05Var = (m05) obj;
                TextView textView = m05Var.p1;
                sy5 I = sy5.I(m05Var.c, m05Var.H0, textView);
                int[] iArr = m05.C1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    I.h(new kn3((Object) m05Var, i9, (byte) 11), fg6.G(i9 / 3600, "GiftOfferHours", new Object[0]), i9 == m05Var.x1);
                }
                I.Y(5);
                m05Var.w0(textView, I, true);
                break;
            case 25:
                z05 z05Var = (z05) obj;
                LinkedHashMap linkedHashMap = z05Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    z05Var.dismiss();
                    z05Var.Q1.c.a(arrayList8);
                    break;
                }
                break;
            case 26:
                z15 z15Var = (z15) obj;
                z15Var.y0();
                z15Var.dismiss();
                break;
            case 27:
                ((gd5) obj).dismiss();
                break;
            case 28:
                te5 te5Var = (te5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                te5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                break;
            default:
                ((af5) obj).f(false);
                break;
        }
    }
}
