// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ te(d51 d51Var, TLObject tLObject, nx0[] nx0VarArr, trb trbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = d51Var;
        this.d = tLObject;
        this.e = nx0VarArr;
        this.h = trbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0406  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 5;
        final int i = this.b;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new u5a((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new zd(i, obj3, (byte) 1), (trb) obj2).show();
                break;
            case 1:
                al5 al5Var = (al5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                eu euVar = (eu) obj2;
                al5Var.r = false;
                if (!((dx) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            euVar.a(4, false);
                            break;
                        } else {
                            ef7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                            ef7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
                            uh7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            al5Var.n = chat;
                            if (!chat.left || chat.kicked) {
                                euVar.a(4, false);
                                break;
                            } else {
                                euVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        euVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((yd0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (ot5) obj3, this.b, (gxd[]) obj2);
                break;
            case 3:
                rv0 rv0Var = (rv0) obj5;
                nv0 nv0Var = (nv0) obj;
                pv0 pv0Var = (pv0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z3 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        rv0.t(i2, nv0Var, pv0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    rv0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rv0Var.getContext());
                    String M0 = xd6.M0(2131752871, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = xd6.M0(2131752872, null);
                    alertDialog$Builder.j(xd6.M0(2131752882, null), new o(rv0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(xd6.M0(2131752877, null), new rm0((byte) 7));
                    rv0Var.W(3, idVar, new gu0(strArr, i2, nv0Var, pv0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                id idVar2 = (id) obj4;
                Context context = (Context) obj;
                trb trbVar = (trb) obj2;
                ie5 ie5Var = (ie5) obj3;
                boolean z4 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z4) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    ef7.s1(i3).j4(updates.users, false);
                    ef7.s1(i3).c4(updates.chats, false);
                    ArrayList z0 = ef7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj6 = z0.get(i4);
                        i4++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    idVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        k91.l0(context, i3, tL_inputGroupCall, groupCall.invite_link, trbVar, true, true);
                        hl.d3(ie5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    ef7.s1(i3).j4(groupcall.users, false);
                    ef7.s1(i3).c4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(exportgroupcallinvite, new qt(idVar2, context, i3, exportgroupcallinvite, trbVar, ie5Var));
                    break;
                } else {
                    idVar2.dismiss();
                    hl.d3(ie5Var);
                    break;
                }
                break;
            case 5:
                ed2 ed2Var = (ed2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                ps0 ps0Var = (ps0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = ed2Var.n;
                ArrayList arrayList2 = ed2Var.e;
                if (ed2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        ef7.s1(ed2Var.C.a).j4(groupparticipants.users, false);
                        ef7.s1(ed2Var.C.a).c4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long B1 = a77.B1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) ed2Var.d.f(B1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                ed2Var.o(groupCallParticipant2, false);
                            }
                            ed2Var.d.k(B1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            ed2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(B1))) {
                                Long valueOf = Long.valueOf(B1);
                                hashSet2.remove(valueOf);
                                ed2Var.j.remove(valueOf);
                            }
                        }
                        if (ed2Var.b.participants_count < ed2Var.d.m()) {
                            ed2Var.b.participants_count = ed2Var.d.m();
                        }
                        ed2Var.B();
                        lq7.f(ed2Var.C.a).k(lq7.v2, Long.valueOf(ed2Var.c), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
                        if (ps0Var != null) {
                            ((VoIPService) ps0Var.c).lambda$createGroupInstance$73(ps0Var.b, (int[]) ps0Var.d, arrayList);
                        } else {
                            ed2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                x17 x17Var = (x17) obj5;
                ada adaVar = (ada) obj;
                String str = adaVar.b;
                d07 d07Var = (d07) obj3;
                int i6 = this.b;
                jm5 jm5Var = (jm5) obj2;
                wz6 wz6Var = x17Var.b;
                cz6 M = wz6Var.M((IBinder) obj4);
                if (M != null && wz6Var.W(M)) {
                    try {
                        ln2 c = ln2.c(adaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            xjd.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            x17.W(d07Var, M, i6, new zda(-6));
                            break;
                        } else {
                            ada adaVar2 = c.a;
                            if (adaVar2 != null) {
                                u0f.p(adaVar2.a == 40010);
                                x17Var.d(jm5Var, i6, null, 40010, new m17(new p17(c), (byte) 1));
                                break;
                            } else {
                                d07Var.t();
                                yj8 yj8Var = d07Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!yj8Var.s()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        x17Var.Q(M, i6);
                                    } else if (i7 == 31) {
                                        obj7.getClass();
                                        x17Var.S(M, i6, 31, new m17(new yo6(new fp6((lv6) obj7, (byte) 7), new j17((byte) 10), b2), (byte) 1));
                                    } else {
                                        x17Var.S(M, i6, i7, x17.X(new p17(c)));
                                    }
                                    wz6Var.E(M);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                wz6Var.E(M);
                            }
                        }
                    } catch (RuntimeException e2) {
                        xjd.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        x17.W(d07Var, M, i6, new zda(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                vt7 vt7Var = (vt7) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    vt7Var.run();
                    break;
                } else {
                    xt7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new c55(strArr2, vt7Var, (byte) 13), true, new kc((byte) 10), eVar.getResourceProvider());
                    break;
                }
                break;
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                et1 et1Var = (et1) obj3;
                zm5 zm5Var = (zm5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    ef7.s1(i).j4(tL_photos_photo.users, false);
                    TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(wec.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = zc4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = zc4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x == null || photoSize == null || photoSize.location == null) {
                            z2 = true;
                        } else {
                            zc4.H(i);
                            File K = zc4.K(x, null, true, true);
                            zc4.H(i);
                            zc4.K(photoSize.location, null, true, true).renameTo(K);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String k = jl9.k(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            String k2 = jl9.k(sb2, x.location.local_id, "@50_50");
                            z2 = true;
                            lp5.z().O(k, k2, mp5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            zc4.H(i);
                            File K2 = zc4.K(x2, null, z2, z2);
                            zc4.H(i);
                            zc4.K(photoSize2.location, null, z2, z2).renameTo(K2);
                        }
                        ad8.a(tL_photos_photo.photo, X1, false);
                        wec.h(i).v(X1);
                        wec.h(i).u(z2);
                        et1Var.run();
                        e31.b0(zm5Var.getLastFragment()).V(Collections.singletonList(X1), hl.T2(xd6.M0(2131754204, null)), hl.O2(xd6.M0(2131754205, null), -1, 0, new yg7(i, zm5Var, (byte) 5), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                gm8 gm8Var = (gm8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                cm8 cm8Var = gm8Var.m1;
                ArrayList arrayList4 = gm8Var.w1;
                am8 am8Var = gm8Var.l1;
                ArrayList arrayList5 = gm8Var.z1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    ef7.s1(gm8Var.a).j4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new fm8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            fm8 fm8Var = (fm8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    fm8 fm8Var2 = (fm8) arrayList4.get(i9);
                                    if (Arrays.equals(fm8Var.d, fm8Var2.d)) {
                                        fm8Var2.c = fm8Var.c;
                                        if (fm8Var2.a != fm8Var.a || fm8Var2.b.size() != fm8Var.b.size()) {
                                            z5 = true;
                                        }
                                        fm8Var2.a = fm8Var.a;
                                        fm8Var2.b = fm8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        gm8Var.F1 = false;
                        if (am8Var != null) {
                            if (gm8Var.B0 != 0 || gm8Var.H != null || z5) {
                                if (z5) {
                                    gm8Var.G0();
                                }
                                cm8Var.X(false);
                                break;
                            } else {
                                int childCount = am8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = am8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View G = am8Var.G(childAt);
                                        ub9 U = G == null ? null : am8Var.U(G);
                                        if (U != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            cm8Var.y(U);
                                            pollVotesAlert$UserCell.E = null;
                                        }
                                    }
                                }
                                if (!arrayList6.isEmpty()) {
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(arrayList6);
                                    animatorSet.setDuration(180L);
                                    animatorSet.start();
                                }
                                gm8Var.F1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    gm8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                tod todVar = (tod) obj3;
                gp8 gp8Var = (gp8) obj2;
                if (((gi0) obj5).a == 0) {
                    bw1 bw1Var = new bw1(eVar2, b3);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !wec.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (todVar != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new lh(i11, bw1Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    di0.h().c("telegram_premium", new gw(bw1Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (todVar != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new qt(eVar2, tL_inputStorePaymentPremiumSubscription2, gp8Var, todVar, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                nx0[] nx0VarArr = (nx0[]) obj;
                trb trbVar2 = (trb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((d51) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new e31(nx0VarArr[0].F, trbVar2).t(xd6.M0(2131743526, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        e1b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new ggc() { // from class: g1b
                            @Override // ggc
                            public final void a(Object obj8, Object obj9) {
                                Long l = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l.longValue() == 0) {
                                    return;
                                }
                                hl.d3(new tb2((Object) l, i, j, (byte) 6));
                            }
                        });
                        break;
                    }
                } else {
                    new e31(nx0VarArr[0].F, trbVar2).t(xd6.M0(2131748659, null), null).k(false);
                    break;
                }
            default:
                ((rbb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ te(rbb rbbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = rbbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ te(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
        this.h = tLObject;
    }

    public /* synthetic */ te(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ te(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ te(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ te(TLObject tLObject, int i, id idVar, Context context, trb trbVar, ie5 ie5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = idVar;
        this.e = context;
        this.h = trbVar;
        this.f = ie5Var;
    }
}
