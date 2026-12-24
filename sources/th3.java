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
import org.telegram.tlgen.TLMethod_chatlists_hideChatlistUpdates;
import org.telegram.tlgen.TLMethod_chatlists_joinChatlistInvite;
import org.telegram.tlgen.TLMethod_chatlists_joinChatlistUpdates;
import org.telegram.tlgen.TLMethod_chatlists_leaveChatlist;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ th3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        yj3 yj3Var;
        TLMethod_chatlists_joinChatlistInvite tLMethod_chatlists_joinChatlistInvite;
        ul3 ul3Var;
        byte b = this.a;
        UndoView undoView = null;
        boolean z = false;
        boolean z2 = false;
        final byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                final wh3 wh3Var = (wh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wh3Var.getContext());
                String M0 = wi6.M0(2131752054, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131752052, null);
                String M02 = wi6.M0(2131752564, null);
                final boolean z3 = z ? 1 : 0;
                alertDialog$Builder.g(M02, new vd() { // from class: uh3
                    @Override // vd
                    public final void u(de deVar2, int i) {
                        byte b3 = z3;
                        wh3 wh3Var2 = wh3Var;
                        switch (b3) {
                            case 0:
                                wh3Var2.dismiss();
                                break;
                            default:
                                wh3Var2.dismiss();
                                vj2 vj2Var = wh3Var2.Q1;
                                ((i81) vj2Var.c).f0(wh3Var2.P1, wh3Var2.S1, wh3Var2.X1);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(wi6.M0(2131752057, null), new vd() { // from class: uh3
                    @Override // vd
                    public final void u(de deVar2, int i) {
                        byte b3 = b2;
                        wh3 wh3Var2 = wh3Var;
                        switch (b3) {
                            case 0:
                                wh3Var2.dismiss();
                                break;
                            default:
                                wh3Var2.dismiss();
                                vj2 vj2Var = wh3Var2.Q1;
                                ((i81) vj2Var.c).f0(wh3Var2.P1, wh3Var2.S1, wh3Var2.X1);
                                break;
                        }
                    }
                });
                deVar.show();
                deVar.i();
                break;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    break;
                }
                break;
            case 2:
                ym3 ym3Var = (ym3) obj;
                pk7.u1(ym3Var.G).s.clear();
                pk7.e1().edit().remove("installReferer").commit();
                ym3Var.f();
                break;
            case 3:
                fd9 fd9Var = ((ln3) obj).f;
                if (!fd9Var.b()) {
                    fd9Var.setProgress(0.0f);
                    fd9Var.d();
                    break;
                }
                break;
            case 4:
                ((co3) obj).run();
                break;
            case 5:
                ((it3) obj).a();
                break;
            case 6:
                ((l14) obj).D0();
                break;
            case 7:
                Runnable runnable = ((x14) obj).R;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 8:
                y34 y34Var = (y34) obj;
                n54 n54Var = y34Var.G;
                ArrayList arrayList = n54Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    pk7.u1(n54Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    y34 y34Var2 = n54Var.S;
                    if (y34Var2 != null) {
                        y34Var2.q(1, 3);
                    }
                    t34 t34Var = n54Var.J;
                    if (t34Var != null) {
                        t34Var.p(n54Var.getEmojipacks());
                    }
                    y34Var.H();
                    break;
                }
                break;
            case 9:
                cc4 cc4Var = (cc4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = cc4Var.getStickerSet();
                n54 n54Var2 = ((i54) obj).R;
                LongSparseArray longSparseArray = n54Var2.z1;
                LongSparseArray longSparseArray2 = n54Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (cc4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        n54Var2.u1.i(cc4Var.getStickerSet());
                        break;
                    } else {
                        cc4Var.b(true, true);
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        n54Var2.u1.q(cc4Var.getStickerSet());
                        break;
                    }
                }
                break;
            case 10:
                ((uk5) obj).dismiss();
                break;
            case 11:
                ((kc0) obj).z0();
                break;
            case 12:
                ((yi4) obj).U0();
                break;
            case 13:
                ((yi4) ((kd) obj).b).dismiss();
                break;
            case 14:
                fd9 fd9Var2 = (fd9) ((kd) obj).b;
                if (!fd9Var2.b()) {
                    fd9Var2.setProgress(0.0f);
                    fd9Var2.d();
                    break;
                }
                break;
            case 15:
                ((ej4) obj).c();
                break;
            case 16:
                ck4 ck4Var = (ck4) ((qp0) obj).e;
                if (ck4Var.B0 && (yj3Var = ck4Var.E0) != null) {
                    yj3Var.run();
                    break;
                }
                break;
            case 17:
                bl4 bl4Var = (bl4) obj;
                ci6 ci6Var = bl4Var.s;
                if ((!bl4Var.r || ci6Var.c()) && bl4Var.y != null) {
                    bl4Var.r = true;
                    ci6Var.b = -1L;
                    ci6Var.c = -1L;
                    bl4Var.n.invalidate();
                    yi4.W0(bl4Var.I, bl4Var.y, new nz3((Object) bl4Var, (byte) 27));
                    break;
                }
                break;
            case 18:
                fd9 fd9Var3 = ((cl4) obj).a;
                if (!fd9Var3.b()) {
                    fd9Var3.setProgress(0.0f);
                    fd9Var3.d();
                    break;
                }
                break;
            case 19:
                final fl4 fl4Var = (fl4) obj;
                bl4 bl4Var2 = (bl4) view.getParent();
                final vj7 currentFilter = bl4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = fl4Var.e;
                g16 K = g16.K(filtersSetupActivity, bl4Var2);
                String M03 = wi6.M0(2131750735, null);
                final boolean z4 = z2 ? 1 : 0;
                K.b(R.drawable.msg_edit, M03, new Runnable() { // from class: el4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = z4;
                        vj7 vj7Var = currentFilter;
                        fl4 fl4Var2 = fl4Var;
                        switch (b3) {
                            case 0:
                                boolean z5 = vj7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = fl4Var2.e;
                                if (!z5) {
                                    filtersSetupActivity2.presentFragment(new kj4(vj7Var, null));
                                    break;
                                } else {
                                    Context context = fl4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new qb6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = vj7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = fl4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M04 = wi6.M0(2131750746, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = wi6.M0(2131750745, null);
                                    alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                    alertDialog$Builder2.j(wi6.M0(2131751554, null), new t64(fl4Var2, vj7Var, (byte) 3));
                                    filtersSetupActivity3.showDialog(deVar2);
                                    TextView textView = (TextView) deVar2.d(-1);
                                    if (textView != null) {
                                        r1c.X(textView, p0c.k7, null);
                                        break;
                                    }
                                } else {
                                    mr4.X0(filtersSetupActivity3, vj7Var.a, new zh3(fl4Var2, (byte) 9));
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_delete, wi6.M0(2131750743, null), new Runnable() { // from class: el4
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        vj7 vj7Var = currentFilter;
                        fl4 fl4Var2 = fl4Var;
                        switch (b3) {
                            case 0:
                                boolean z5 = vj7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = fl4Var2.e;
                                if (!z5) {
                                    filtersSetupActivity2.presentFragment(new kj4(vj7Var, null));
                                    break;
                                } else {
                                    Context context = fl4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new qb6(3, i, null, context, filtersSetupActivity2));
                                    break;
                                }
                            default:
                                boolean c = vj7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = fl4Var2.e;
                                if (!c) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                    String M04 = wi6.M0(2131750746, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = wi6.M0(2131750745, null);
                                    alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                    alertDialog$Builder2.j(wi6.M0(2131751554, null), new t64(fl4Var2, vj7Var, (byte) 3));
                                    filtersSetupActivity3.showDialog(deVar2);
                                    TextView textView = (TextView) deVar2.d(-1);
                                    if (textView != null) {
                                        r1c.X(textView, p0c.k7, null);
                                        break;
                                    }
                                } else {
                                    mr4.X0(filtersSetupActivity3, vj7Var.a, new zh3(fl4Var2, (byte) 9));
                                    break;
                                }
                                break;
                        }
                    }
                }, true);
                if (wi6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.c1(bl4Var2, false));
                K.c0();
                break;
            case 20:
                mr4 mr4Var = (mr4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = mr4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = mr4Var.Q1;
                ArrayList arrayList2 = mr4Var.Z1;
                boolean z5 = mr4Var.S1;
                ArrayList arrayList3 = mr4Var.X1;
                int i = mr4Var.P1;
                e eVar = mr4Var.n1;
                ir4 ir4Var = mr4Var.c2;
                if (ir4Var == null || !ir4Var.r) {
                    if (arrayList3 == null) {
                        mr4Var.dismiss();
                        break;
                    } else if (!arrayList3.isEmpty() || z5) {
                        if (!arrayList2.isEmpty() || !(chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                long n = qi3.n((TLRPC.Peer) arrayList3.get(i2));
                                if (arrayList2.contains(Long.valueOf(n))) {
                                    arrayList4.add(eVar.getMessagesController().l1(n));
                                }
                            }
                            if (z5) {
                                TLMethod_chatlists_leaveChatlist tLMethod_chatlists_leaveChatlist = new TLMethod_chatlists_leaveChatlist();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tLMethod_chatlists_leaveChatlist.chatlist = tL_inputChatlistDialogFilter;
                                tL_inputChatlistDialogFilter.filter_id = i;
                                tLMethod_chatlists_leaveChatlist.peers.addAll(arrayList4);
                                tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_leaveChatlist;
                            } else if (tL_chatlists_chatlistUpdates == null) {
                                if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                                    mr4Var.dismiss();
                                    break;
                                } else {
                                    TLMethod_chatlists_joinChatlistInvite tLMethod_chatlists_joinChatlistInvite2 = new TLMethod_chatlists_joinChatlistInvite();
                                    tLMethod_chatlists_joinChatlistInvite2.slug = mr4Var.O1;
                                    tLMethod_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                                    tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_joinChatlistInvite2;
                                }
                            } else if (arrayList4.isEmpty()) {
                                TLMethod_chatlists_hideChatlistUpdates tLMethod_chatlists_hideChatlistUpdates = new TLMethod_chatlists_hideChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter2 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tLMethod_chatlists_hideChatlistUpdates.chatlist = tL_inputChatlistDialogFilter2;
                                tL_inputChatlistDialogFilter2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_hideChatlistUpdates, null);
                                eVar.getMessagesController().k2(i);
                                mr4Var.dismiss();
                                break;
                            } else {
                                TLMethod_chatlists_joinChatlistUpdates tLMethod_chatlists_joinChatlistUpdates = new TLMethod_chatlists_joinChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tLMethod_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                                tL_inputChatlistDialogFilter3.filter_id = i;
                                tLMethod_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                                tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_joinChatlistUpdates;
                            }
                            tr5 parentLayout = eVar.getParentLayout();
                            if (z5) {
                                if (parentLayout != null) {
                                    e lastFragment = parentLayout.getLastFragment();
                                    byte b3 = 2;
                                    if (lastFragment instanceof zv1) {
                                        zv1 zv1Var = (zv1) lastFragment;
                                        zv1Var.h6();
                                        undoView = zv1Var.O3;
                                    } else if (lastFragment instanceof om3) {
                                        undoView = ((om3) lastFragment).w3();
                                    } else if (lastFragment instanceof FiltersSetupActivity) {
                                        undoView = ((FiltersSetupActivity) lastFragment).d0();
                                    } else if (lastFragment instanceof kj4) {
                                        List fragmentStack = parentLayout.getFragmentStack();
                                        if (fragmentStack.size() >= 2 && (xr1.p(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                            FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) xr1.p(2, fragmentStack);
                                            lastFragment.finishFragment();
                                            undoView = filtersSetupActivity2.d0();
                                        }
                                    }
                                    UndoView undoView2 = undoView;
                                    if (undoView2 == null) {
                                        mr4Var.c2.a(true);
                                        mr4Var.q2 = eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_joinChatlistInvite, new mo0((Object) mr4Var, (Object) lastFragment, (Object) arrayList4, (byte) 26));
                                        break;
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                                            arrayList5.add(Long.valueOf(qi3.m((TLRPC.InputPeer) arrayList4.get(i3))));
                                        }
                                        pk7 messagesController = eVar.getMessagesController();
                                        ArrayList arrayList6 = messagesController.K0;
                                        messagesController.J0 = new ArrayList(messagesController.I0);
                                        int i4 = 0;
                                        while (i4 < messagesController.J0.size()) {
                                            if (((vj7) messagesController.J0.get(i4)).a == i) {
                                                messagesController.J0.remove(i4);
                                                i4--;
                                            }
                                            i4++;
                                        }
                                        arrayList6.clear();
                                        arrayList6.addAll(arrayList5);
                                        boolean isEmpty = arrayList6.isEmpty();
                                        boolean z6 = !isEmpty;
                                        messagesController.getNotificationCenter().k(xw7.P2, new Object[0]);
                                        if (!isEmpty) {
                                            messagesController.getNotificationCenter().k(3, new Object[0]);
                                        }
                                        Pair pair = new Pair(new p94(messagesController, i, z6, b3), new ync((byte) 28, messagesController, z6));
                                        undoView2.k(0L, 88, mr4Var.T1, Integer.valueOf(arrayList4.size()), new ui4((Object) mr4Var, (Object) tLMethod_chatlists_joinChatlistInvite, (Object) pair, (byte) 5), (Runnable) pair.second);
                                        mr4Var.r2 = true;
                                        mr4Var.dismiss();
                                        eVar.getMessagesController().k2(i);
                                        break;
                                    }
                                }
                            } else if (parentLayout != null) {
                                nx1 nx1Var = new nx1(mr4Var, arrayList4, (byte) 24);
                                er4 er4Var = tL_chatlists_chatlistUpdates != null ? new er4(nx1Var, parentLayout) : new er4(parentLayout, nx1Var);
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList4.size()) {
                                        if (mr4Var.Y1.contains(Long.valueOf(qi3.m((TLRPC.InputPeer) arrayList4.get(i5))))) {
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
                                mr4Var.c2.a(true);
                                mr4Var.q2 = eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_joinChatlistInvite, new oz3(mr4Var, er4Var, (byte) 6));
                                break;
                            }
                        } else {
                            ir4 ir4Var2 = mr4Var.c2;
                            int i6 = -mr4Var.t2;
                            mr4Var.t2 = i6;
                            bm.E3(i6, ir4Var2, null);
                            cy0.E.a();
                            break;
                        }
                    } else {
                        mr4Var.dismiss();
                        break;
                    }
                }
                break;
            case 21:
                ou4 ou4Var = (ou4) obj;
                ArrayList arrayList7 = ou4Var.H;
                if (ou4Var.e()) {
                    nu4 nu4Var = ou4Var.J;
                    if (nu4Var != null && (ul3Var = ((rl3) nu4Var).a.D0) != null) {
                        ul3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (ou4Var.J != null && ((ml4) arrayList7.get(i7)).h) {
                            ((rl3) ou4Var.J).a((ml4) arrayList7.get(i7));
                        }
                    }
                    ou4Var.d();
                    break;
                } else {
                    Runnable runnable2 = ou4Var.E;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    } else {
                        ou4Var.r.getText().clear();
                        break;
                    }
                }
                break;
            case 22:
                ((hu) obj).run();
                break;
            case 23:
                ((f62) obj).run();
                break;
            case 24:
                ((f62) obj).run();
                break;
            case 25:
                ((t05) ((s05) obj)).r.dismiss();
                break;
            case 26:
                g15 g15Var = (g15) obj;
                i15 i15Var = g15Var.c;
                int i8 = (i15Var.w1 + 1) % 3;
                i15Var.w1 = i8;
                c15 c15Var = g15Var.b;
                if (c15Var != null) {
                    c15Var.b(i8, true);
                }
                i15Var.A0();
                break;
            case 27:
                s25 s25Var = (s25) obj;
                TextView textView = s25Var.p1;
                g16 I = g16.I(s25Var.c, s25Var.H0, textView);
                int[] iArr = s25.C1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    I.h(new d33((Object) s25Var, i10, (byte) 11), wi6.G(i10 / 3600, "GiftOfferHours", new Object[0]), i10 == s25Var.x1);
                }
                I.Y(5);
                s25Var.x0(textView, I, true);
                break;
            case 28:
                e35 e35Var = (e35) obj;
                LinkedHashMap linkedHashMap = e35Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    e35Var.dismiss();
                    e35Var.Q1.c.a(arrayList8);
                    break;
                }
                break;
            default:
                e45 e45Var = (e45) obj;
                e45Var.z0();
                e45Var.dismiss();
                break;
        }
    }
}
