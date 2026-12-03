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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ af(a61 a61Var, TLObject tLObject, ky0[] ky0VarArr, rtb rtbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = a61Var;
        this.d = tLObject;
        this.e = ky0VarArr;
        this.h = rtbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x01a3, code lost:
    
        if (r14.b.size() != r9.b.size()) goto L53;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        final int i = this.b;
        int i2 = 0;
        r7 = false;
        boolean z = false;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new m7a((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new ge(i, (fj7) obj3, b3), (rtb) obj2).show();
                break;
            case 1:
                rm5 rm5Var = (rm5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                qu quVar = (qu) obj2;
                rm5Var.r = false;
                if (!((px) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            quVar.a(4, false);
                            break;
                        } else {
                            yg7.s1(i).i4(tL_contacts_resolvedPeer.users, false);
                            yg7.s1(i).b4(tL_contacts_resolvedPeer.chats, false);
                            oj7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            rm5Var.n = chat;
                            if (!chat.left || chat.kicked) {
                                quVar.a(4, false);
                                break;
                            } else {
                                quVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        quVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((ve0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (fv5) obj3, this.b, (jzd[]) obj2);
                break;
            case 3:
                ow0 ow0Var = (ow0) obj5;
                kw0 kw0Var = (kw0) obj;
                mw0 mw0Var = (mw0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z2 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i3 = this.b;
                if (z2) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        ow0.t(i3, kw0Var, mw0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    ow0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ow0Var.getContext());
                    String M0 = of6.M0(2131752871, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = of6.M0(2131752872, null);
                    alertDialog$Builder.j(of6.M0(2131752882, null), new o(ow0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(of6.M0(2131752877, null), new on0((byte) 7));
                    ow0Var.W(3, pdVar, new ev0(strArr, i3, kw0Var, mw0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                pd pdVar2 = (pd) obj4;
                Context context = (Context) obj;
                rtb rtbVar = (rtb) obj2;
                ag5 ag5Var = (ag5) obj3;
                boolean z3 = tLObject2 instanceof TLRPC.Updates;
                int i4 = this.b;
                if (z3) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    yg7.s1(i4).i4(updates.users, false);
                    yg7.s1(i4).b4(updates.chats, false);
                    ArrayList z0 = yg7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    pdVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        ia1.m0(context, i4, tL_inputGroupCall, groupCall.invite_link, rtbVar, true, true);
                        ol.d3(ag5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    yg7.s1(i4).i4(groupcall.users, false);
                    yg7.s1(i4).b4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i4).sendRequest(exportgroupcallinvite, new cu(pdVar2, context, i4, exportgroupcallinvite, rtbVar, ag5Var));
                    break;
                } else {
                    pdVar2.dismiss();
                    ol.d3(ag5Var);
                    break;
                }
                break;
            case 5:
                le2 le2Var = (le2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                nt0 nt0Var = (nt0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = le2Var.n;
                ArrayList arrayList2 = le2Var.e;
                if (le2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        yg7.s1(le2Var.C.a).i4(groupparticipants.users, false);
                        yg7.s1(le2Var.C.a).b4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long B1 = s87.B1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) le2Var.d.f(B1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                le2Var.o(groupCallParticipant2, false);
                            }
                            le2Var.d.k(B1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            le2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(B1))) {
                                Long valueOf = Long.valueOf(B1);
                                hashSet2.remove(valueOf);
                                le2Var.j.remove(valueOf);
                            }
                        }
                        if (le2Var.b.participants_count < le2Var.d.m()) {
                            le2Var.b.participants_count = le2Var.d.m();
                        }
                        le2Var.B();
                        ds7.f(le2Var.C.a).k(ds7.v2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
                        if (nt0Var != null) {
                            ((VoIPService) nt0Var.c).lambda$createGroupInstance$73(nt0Var.b, (int[]) nt0Var.d, arrayList);
                        } else {
                            le2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                o37 o37Var = (o37) obj5;
                tea teaVar = (tea) obj;
                String str = teaVar.b;
                u17 u17Var = (u17) obj3;
                int i6 = this.b;
                ao5 ao5Var = (ao5) obj2;
                n17 n17Var = o37Var.b;
                t07 N = n17Var.N((IBinder) obj4);
                if (N != null && n17Var.Y(N)) {
                    try {
                        ro2 c = ro2.c(teaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (c.a()) {
                            tea teaVar2 = c.a;
                            if (teaVar2 != null) {
                                v2f.p(teaVar2.a == 40010);
                                o37Var.d(ao5Var, i6, null, 40010, new d37(new g37(c), b3));
                                break;
                            } else {
                                u17Var.t();
                                tl8 tl8Var = u17Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!tl8Var.s()) {
                                        z = true;
                                    }
                                }
                                if (z) {
                                    o37Var.Q(N, i6);
                                } else if (i7 == 31) {
                                    obj7.getClass();
                                    o37Var.S(N, i6, 31, new d37(new pq6(new zp6((bx6) obj7, (byte) 8), new a37((byte) 10), b2), b3));
                                } else {
                                    o37Var.S(N, i6, i7, o37.X(new g37(c)));
                                }
                                n17Var.G(N);
                                break;
                            }
                        } else {
                            amd.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            o37.W(u17Var, N, i6, new sfa(-6));
                            break;
                        }
                    } catch (RuntimeException e2) {
                        amd.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        o37.W(u17Var, N, i6, new sfa(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                pv7 pv7Var = (pv7) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    pv7Var.run();
                    break;
                } else {
                    rv7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new t65(strArr2, pv7Var, (byte) 13), true, new rc((byte) 10), eVar.getResourceProvider());
                    break;
                }
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                du1 du1Var = (du1) obj3;
                qo5 qo5Var = (qo5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    yg7.s1(i).i4(tL_photos_photo.users, false);
                    TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(xgc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = pe4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = pe4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x != null && photoSize != null && photoSize.location != null) {
                            pe4.H(i);
                            File L = pe4.L(x, null, true, true);
                            pe4.H(i);
                            pe4.L(photoSize.location, null, true, true).renameTo(L);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String l = cn9.l(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            br5.z().P(l, cn9.l(sb2, x.location.local_id, "@50_50"), cr5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            pe4.H(i);
                            File L2 = pe4.L(x2, null, true, true);
                            pe4.H(i);
                            pe4.L(photoSize2.location, null, true, true).renameTo(L2);
                        }
                        te8.a(tL_photos_photo.photo, X1, false);
                        xgc.h(i).v(X1);
                        xgc.h(i).u(true);
                        du1Var.run();
                        b41.b0(qo5Var.getLastFragment()).V(Collections.singletonList(X1), ol.T2(of6.M0(2131754204, null)), ol.O2(of6.M0(2131754205, null), -1, 0, new mi7(i, qo5Var, (byte) 6), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                ao8 ao8Var = (ao8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                wn8 wn8Var = ao8Var.i1;
                ArrayList arrayList4 = ao8Var.s1;
                un8 un8Var = ao8Var.h1;
                ArrayList arrayList5 = ao8Var.v1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    yg7.s1(ao8Var.a).i4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new zn8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        int i8 = 0;
                        boolean z4 = false;
                        while (i8 < size3) {
                            zn8 zn8Var = (zn8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    zn8 zn8Var2 = (zn8) arrayList4.get(i9);
                                    if (Arrays.equals(zn8Var.d, zn8Var2.d)) {
                                        zn8Var2.c = zn8Var.c;
                                        if (zn8Var2.a == zn8Var.a) {
                                            z4 = z4;
                                            break;
                                        }
                                        z4 = true;
                                        zn8Var2.a = zn8Var.a;
                                        zn8Var2.b = zn8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                            i8++;
                            z4 = z4;
                        }
                        ao8Var.B1 = false;
                        if (un8Var != null) {
                            if (ao8Var.z0 != 0 || ao8Var.G != null || z4) {
                                if (z4) {
                                    ao8Var.A0();
                                }
                                wn8Var.X(false);
                                break;
                            } else {
                                int childCount = un8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = un8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View G = un8Var.G(childAt);
                                        od9 U = G == null ? null : un8Var.U(G);
                                        if (U != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            wn8Var.y(U);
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
                                ao8Var.B1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    ao8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                cj0 cj0Var = (cj0) obj3;
                zq8 zq8Var = (zq8) obj2;
                if (((ej0) obj5).a == 0) {
                    ax1 ax1Var = new ax1(eVar2, (byte) 5);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !xgc.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (cj0Var != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new sh(i11, ax1Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    aj0.h().c("telegram_premium", new sw(ax1Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (cj0Var != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new cu(eVar2, tL_inputStorePaymentPremiumSubscription2, zq8Var, cj0Var, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                ky0[] ky0VarArr = (ky0[]) obj;
                rtb rtbVar2 = (rtb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((a61) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new b41(ky0VarArr[0].E, rtbVar2).t(of6.M0(2131743520, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        b3b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new iic() { // from class: d3b
                            @Override // iic
                            public final void a(Object obj8, Object obj9) {
                                Long l2 = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l2.longValue() == 0) {
                                    return;
                                }
                                ol.d3(new yc2((Object) l2, i, j, (byte) 6));
                            }
                        });
                        break;
                    }
                } else {
                    new b41(ky0VarArr[0].E, rtbVar2).t(of6.M0(2131748656, null), null).k(false);
                    break;
                }
            default:
                ((ndb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ af(ndb ndbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = ndbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ af(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
        this.h = tLObject;
    }

    public /* synthetic */ af(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ af(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ af(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ af(TLObject tLObject, int i, pd pdVar, Context context, rtb rtbVar, ag5 ag5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = pdVar;
        this.e = context;
        this.h = rtbVar;
        this.f = ag5Var;
    }
}
