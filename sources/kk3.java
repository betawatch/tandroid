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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        lm3 lm3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        io3 io3Var;
        byte b = this.a;
        byte b2 = 5;
        UndoView undoView = null;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                final nk3 nk3Var = (nk3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nk3Var.getContext());
                String M0 = on6.M0(2131752057, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131752055, null);
                final byte b4 = 0;
                alertDialog$Builder.g(on6.M0(2131752564, null), new wd() { // from class: lk3
                    @Override // wd
                    public final void p(ee eeVar2, int i) {
                        byte b5 = b4;
                        nk3 nk3Var2 = nk3Var;
                        switch (b5) {
                            case 0:
                                nk3Var2.dismiss();
                                break;
                            default:
                                nk3Var2.dismiss();
                                yk2 yk2Var = nk3Var2.T1;
                                ((c91) yk2Var.c).m0(nk3Var2.S1, nk3Var2.V1, nk3Var2.a2);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(on6.M0(2131752060, null), new wd() { // from class: lk3
                    @Override // wd
                    public final void p(ee eeVar2, int i) {
                        byte b5 = b3;
                        nk3 nk3Var2 = nk3Var;
                        switch (b5) {
                            case 0:
                                nk3Var2.dismiss();
                                break;
                            default:
                                nk3Var2.dismiss();
                                yk2 yk2Var = nk3Var2.T1;
                                ((c91) yk2Var.c).m0(nk3Var2.S1, nk3Var2.V1, nk3Var2.a2);
                                break;
                        }
                    }
                });
                eeVar.show();
                eeVar.i();
                break;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    break;
                }
                break;
            case 2:
                mp3 mp3Var = (mp3) obj;
                ep7.s1(mp3Var.J).s.clear();
                ep7.e1().edit().remove("installReferer").commit();
                mp3Var.f();
                break;
            case 3:
                ei9 ei9Var = ((zp3) obj).f;
                if (!ei9Var.b()) {
                    ei9Var.setProgress(0.0f);
                    ei9Var.d();
                    break;
                }
                break;
            case 4:
                ((qq3) obj).run();
                break;
            case 5:
                ((vv3) obj).a();
                break;
            case 6:
                ((h44) obj).C0();
                break;
            case 7:
                Runnable runnable = ((t44) obj).U;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 8:
                t64 t64Var = (t64) obj;
                i84 i84Var = t64Var.J;
                ArrayList arrayList = i84Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    ep7.s1(i84Var.g1).e4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    t64 t64Var2 = i84Var.V;
                    if (t64Var2 != null) {
                        t64Var2.q(1, 3);
                    }
                    o64 o64Var = i84Var.M;
                    if (o64Var != null) {
                        o64Var.p(i84Var.getEmojipacks());
                    }
                    t64Var.H();
                    break;
                }
                break;
            case 9:
                sf4 sf4Var = (sf4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = sf4Var.getStickerSet();
                i84 i84Var2 = ((d84) obj).U;
                LongSparseArray longSparseArray = i84Var2.C1;
                LongSparseArray longSparseArray2 = i84Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (sf4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        i84Var2.x1.i(sf4Var.getStickerSet());
                        break;
                    } else {
                        sf4Var.b(true, true);
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        i84Var2.x1.q(sf4Var.getStickerSet());
                        break;
                    }
                }
                break;
            case 10:
                ((pd4) obj).dismiss();
                break;
            case 11:
                ((vc0) obj).x0();
                break;
            case 12:
                ((pm4) obj).T0();
                break;
            case 13:
                ((pm4) ((ld) obj).b).dismiss();
                break;
            case 14:
                ei9 ei9Var2 = (ei9) ((ld) obj).b;
                if (!ei9Var2.b()) {
                    ei9Var2.setProgress(0.0f);
                    ei9Var2.d();
                    break;
                }
                break;
            case 15:
                ((vm4) obj).c();
                break;
            case 16:
                wn4 wn4Var = (wn4) ((iq0) obj).e;
                if (wn4Var.E0 && (lm3Var = wn4Var.H0) != null) {
                    lm3Var.run();
                    break;
                }
                break;
            case 17:
                vo4 vo4Var = (vo4) obj;
                um6 um6Var = vo4Var.s;
                if ((!vo4Var.r || um6Var.c()) && vo4Var.y != null) {
                    vo4Var.r = true;
                    um6Var.b = -1L;
                    um6Var.c = -1L;
                    vo4Var.n.invalidate();
                    pm4.V0(vo4Var.L, vo4Var.y, new b24((Object) vo4Var, (byte) 29));
                    break;
                }
                break;
            case 18:
                ei9 ei9Var3 = ((wo4) obj).a;
                if (!ei9Var3.b()) {
                    ei9Var3.setProgress(0.0f);
                    ei9Var3.d();
                    break;
                }
                break;
            case 19:
                final zo4 zo4Var = (zo4) obj;
                vo4 vo4Var2 = (vo4) view.getParent();
                final ko7 currentFilter = vo4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = zo4Var.e;
                y56 K = y56.K(filtersSetupActivity, vo4Var2);
                final byte b5 = 0;
                K.b(R.drawable.msg_edit, on6.M0(2131750738, null), new Runnable() { // from class: yo4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b6 = b5;
                        ko7 ko7Var = currentFilter;
                        zo4 zo4Var2 = zo4Var;
                        switch (b6) {
                            case 0:
                                boolean z = ko7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = zo4Var2.e;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new bn4(ko7Var, null));
                                    break;
                                } else {
                                    Context context = zo4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new ig6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = ko7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = zo4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = on6.M0(2131750749, null);
                                    ee eeVar2 = alertDialog$Builder2.a;
                                    eeVar2.V = M02;
                                    eeVar2.X = on6.M0(2131750748, null);
                                    alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                    alertDialog$Builder2.j(on6.M0(2131751557, null), new p34(zo4Var2, ko7Var, (byte) 4));
                                    filtersSetupActivity3.showDialog(eeVar2);
                                    TextView textView = (TextView) eeVar2.d(-1);
                                    if (textView != null) {
                                        m7c.X(textView, j6c.k7, null);
                                        break;
                                    }
                                } else {
                                    jv4.W0(filtersSetupActivity3, ko7Var.a, new gp3(zo4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_delete, on6.M0(2131750746, null), new Runnable() { // from class: yo4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b6 = b3;
                        ko7 ko7Var = currentFilter;
                        zo4 zo4Var2 = zo4Var;
                        switch (b6) {
                            case 0:
                                boolean z = ko7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = zo4Var2.e;
                                if (!z) {
                                    filtersSetupActivity2.presentFragment(new bn4(ko7Var, null));
                                    break;
                                } else {
                                    Context context = zo4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new ig6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = ko7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = zo4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M02 = on6.M0(2131750749, null);
                                    ee eeVar2 = alertDialog$Builder2.a;
                                    eeVar2.V = M02;
                                    eeVar2.X = on6.M0(2131750748, null);
                                    alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                    alertDialog$Builder2.j(on6.M0(2131751557, null), new p34(zo4Var2, ko7Var, (byte) 4));
                                    filtersSetupActivity3.showDialog(eeVar2);
                                    TextView textView = (TextView) eeVar2.d(-1);
                                    if (textView != null) {
                                        m7c.X(textView, j6c.k7, null);
                                        break;
                                    }
                                } else {
                                    jv4.W0(filtersSetupActivity3, ko7Var.a, new gp3(zo4Var2, (byte) 8));
                                    break;
                                }
                                break;
                        }
                    }
                }, true);
                if (on6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.b1(vo4Var2, false));
                K.c0();
                break;
            case 20:
                jv4 jv4Var = (jv4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = jv4Var.U1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = jv4Var.T1;
                ArrayList arrayList2 = jv4Var.c2;
                boolean z = jv4Var.V1;
                ArrayList arrayList3 = jv4Var.a2;
                int i = jv4Var.S1;
                e eVar = jv4Var.q1;
                fv4 fv4Var = jv4Var.f2;
                if (fv4Var == null || !fv4Var.r) {
                    if (arrayList3 == null) {
                        jv4Var.dismiss();
                        break;
                    } else if (!arrayList3.isEmpty() || z) {
                        if (!arrayList2.isEmpty() || !(chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                long n = gl3.n((TLRPC.Peer) arrayList3.get(i2));
                                if (arrayList2.contains(Long.valueOf(n))) {
                                    arrayList4.add(eVar.getMessagesController().j1(n));
                                }
                            }
                            if (z) {
                                TL_chatlists.TL_chatlists_leaveChatlist tL_chatlists_leaveChatlist = new TL_chatlists.TL_chatlists_leaveChatlist();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_leaveChatlist.chatlist = tL_inputChatlistDialogFilter;
                                tL_inputChatlistDialogFilter.filter_id = i;
                                tL_chatlists_leaveChatlist.peers.addAll(arrayList4);
                                tL_chatlists_joinChatlistInvite = tL_chatlists_leaveChatlist;
                            } else if (tL_chatlists_chatlistUpdates == null) {
                                if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                                    jv4Var.dismiss();
                                    break;
                                } else {
                                    TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                                    tL_chatlists_joinChatlistInvite2.slug = jv4Var.R1;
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
                                jv4Var.dismiss();
                                break;
                            } else {
                                TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                                tL_inputChatlistDialogFilter3.filter_id = i;
                                tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                                tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                            }
                            aw5 parentLayout = eVar.getParentLayout();
                            if (z) {
                                if (parentLayout != null) {
                                    e lastFragment = parentLayout.getLastFragment();
                                    byte b6 = 2;
                                    if (lastFragment instanceof zw1) {
                                        zw1 zw1Var = (zw1) lastFragment;
                                        zw1Var.o6();
                                        undoView = zw1Var.Q3;
                                    } else if (lastFragment instanceof bp3) {
                                        undoView = ((bp3) lastFragment).D3();
                                    } else if (lastFragment instanceof FiltersSetupActivity) {
                                        undoView = ((FiltersSetupActivity) lastFragment).k0();
                                    } else if (lastFragment instanceof bn4) {
                                        List fragmentStack = parentLayout.getFragmentStack();
                                        if (fragmentStack.size() >= 2 && (fr1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                            FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) fr1.n(2, fragmentStack);
                                            lastFragment.finishFragment();
                                            undoView = filtersSetupActivity2.k0();
                                        }
                                    }
                                    UndoView undoView2 = undoView;
                                    if (undoView2 == null) {
                                        jv4Var.f2.a(true);
                                        jv4Var.t2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new ep0((Object) jv4Var, (Object) lastFragment, (Object) arrayList4, (byte) 26));
                                        break;
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                            arrayList5.add(Long.valueOf(gl3.m((TLRPC.InputPeer) arrayList4.get(i3))));
                                        }
                                        ep7 messagesController = eVar.getMessagesController();
                                        ArrayList arrayList6 = messagesController.N0;
                                        messagesController.M0 = new ArrayList(messagesController.L0);
                                        int i4 = 0;
                                        while (i4 < messagesController.M0.size()) {
                                            if (((ko7) messagesController.M0.get(i4)).a == i) {
                                                messagesController.M0.remove(i4);
                                                i4--;
                                            }
                                            i4++;
                                        }
                                        arrayList6.clear();
                                        arrayList6.addAll(arrayList5);
                                        boolean isEmpty = arrayList6.isEmpty();
                                        boolean z2 = !isEmpty;
                                        messagesController.getNotificationCenter().k(v18.P2, new Object[0]);
                                        if (!isEmpty) {
                                            messagesController.getNotificationCenter().k(3, new Object[0]);
                                        }
                                        Pair pair = new Pair(new wc4(messagesController, i, z2, b6), new ytc((byte) 28, messagesController, z2));
                                        undoView2.k(0L, 88, jv4Var.W1, Integer.valueOf(arrayList4.size()), new dn4((Object) jv4Var, (Object) tL_chatlists_joinChatlistInvite, (Object) pair, (byte) 3), (Runnable) pair.second);
                                        jv4Var.u2 = true;
                                        jv4Var.dismiss();
                                        eVar.getMessagesController().i2(i);
                                        break;
                                    }
                                }
                            } else if (parentLayout != null) {
                                py1 py1Var = new py1((Object) jv4Var, (Object) arrayList4, (byte) 23);
                                bv4 bv4Var = tL_chatlists_chatlistUpdates != null ? new bv4(py1Var, parentLayout) : new bv4(parentLayout, py1Var);
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList4.size()) {
                                        if (jv4Var.b2.contains(Long.valueOf(gl3.m((TLRPC.InputPeer) arrayList4.get(i5))))) {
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
                                jv4Var.f2.a(true);
                                jv4Var.t2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new i24(jv4Var, bv4Var, b2));
                                break;
                            }
                        } else {
                            fv4 fv4Var2 = jv4Var.f2;
                            int i6 = -jv4Var.w2;
                            jv4Var.w2 = i6;
                            cm.D3(i6, fv4Var2, null);
                            uy0.H.a();
                            break;
                        }
                    } else {
                        jv4Var.dismiss();
                        break;
                    }
                }
                break;
            case 21:
                ky4 ky4Var = (ky4) obj;
                ArrayList arrayList7 = ky4Var.K;
                if (ky4Var.e()) {
                    jy4 jy4Var = ky4Var.M;
                    if (jy4Var != null && (io3Var = ((fo3) jy4Var).a.G0) != null) {
                        io3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (ky4Var.M != null && ((hp4) arrayList7.get(i7)).h) {
                            ((fo3) ky4Var.M).a((hp4) arrayList7.get(i7));
                        }
                    }
                    ky4Var.d();
                    break;
                } else {
                    Runnable runnable2 = ky4Var.H;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    } else {
                        ky4Var.r.getText().clear();
                        break;
                    }
                }
                break;
            case 22:
                ((ju) obj).run();
                break;
            case 23:
                ((n72) obj).run();
                break;
            case 24:
                ((n72) obj).run();
                break;
            case 25:
                ((o45) ((n45) obj)).r.dismiss();
                break;
            case 26:
                a55 a55Var = (a55) obj;
                c55 c55Var = a55Var.c;
                int i8 = (c55Var.z1 + 1) % 3;
                c55Var.z1 = i8;
                w45 w45Var = a55Var.b;
                if (w45Var != null) {
                    w45Var.b(i8, true);
                }
                c55Var.y0();
                break;
            case 27:
                l65 l65Var = (l65) obj;
                TextView textView = l65Var.s1;
                y56 I = y56.I(l65Var.c, l65Var.K0, textView);
                int[] iArr = l65.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    I.h(new k43((Object) l65Var, i10, (byte) 12), on6.G(i10 / 3600, "GiftOfferHours", new Object[0]), i10 == l65Var.A1);
                }
                I.Y(5);
                l65Var.v0(textView, I, true);
                break;
            case 28:
                y65 y65Var = (y65) obj;
                LinkedHashMap linkedHashMap = y65Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    y65Var.dismiss();
                    y65Var.T1.c.a(arrayList8);
                    break;
                }
                break;
            default:
                x75 x75Var = (x75) obj;
                x75Var.x0();
                x75Var.dismiss();
                break;
        }
    }
}
