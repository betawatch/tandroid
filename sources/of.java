// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.text.TextUtils;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_checkChatInvite;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ of(l61 l61Var, TLObject tLObject, ry0[] ry0VarArr, k0c k0cVar, int i, TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite) {
        this.a = (byte) 12;
        this.c = l61Var;
        this.d = tLObject;
        this.e = ry0VarArr;
        this.h = k0cVar;
        this.b = i;
        this.f = tLMethod_messages_checkChatInvite;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0433  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        byte b = this.a;
        byte b2 = 10;
        byte b3 = 6;
        byte b4 = 2;
        final int i = this.b;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new yca((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new be(i, (vm7) obj3, b4), (k0c) obj2).show();
                break;
            case 1:
                up5 up5Var = (up5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                bv bvVar = (bv) obj2;
                up5Var.r = false;
                if (!((ay) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            bvVar.a(4, false);
                            break;
                        } else {
                            pk7.u1(i).m4(tL_contacts_resolvedPeer.users, false);
                            pk7.u1(i).f4(tL_contacts_resolvedPeer.chats, false);
                            en7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            up5Var.n = chat;
                            if (!chat.left || chat.kicked) {
                                bvVar.a(4, false);
                                break;
                            } else {
                                bvVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        bvVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((hf0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (iy5) obj3, this.b, (z6e[]) obj2);
                break;
            case 3:
                vw0 vw0Var = (vw0) obj5;
                qw0 qw0Var = (qw0) obj;
                sw0 sw0Var = (sw0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z3 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        vw0.t(i2, qw0Var, sw0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    vw0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vw0Var.getContext());
                    String M0 = wi6.M0(2131752873, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131752874, null);
                    alertDialog$Builder.j(wi6.M0(2131752884, null), new o(vw0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(wi6.M0(2131752879, null), new yn0((byte) 7));
                    vw0Var.W(3, deVar, new lv0(strArr, i2, qw0Var, sw0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                de deVar2 = (de) obj4;
                Context context = (Context) obj;
                k0c k0cVar = (k0c) obj2;
                ej5 ej5Var = (ej5) obj3;
                boolean z4 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z4) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    pk7.u1(i3).m4(updates.users, false);
                    pk7.u1(i3).f4(updates.chats, false);
                    ArrayList z0 = pk7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj6 = z0.get(i4);
                        i4++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    deVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        ta1.m0(context, i3, tL_inputGroupCall, groupCall.invite_link, k0cVar, true, true);
                        bm.g3(ej5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    pk7.u1(i3).m4(groupcall.users, false);
                    pk7.u1(i3).f4(groupcall.chats, false);
                    TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    tLMethod_phone_exportGroupCallInvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_exportGroupCallInvite, new ou(deVar2, context, i3, tLMethod_phone_exportGroupCallInvite, k0cVar, ej5Var));
                    break;
                } else {
                    deVar2.dismiss();
                    bm.g3(ej5Var);
                    break;
                }
                break;
            case 5:
                ze2 ze2Var = (ze2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                ut0 ut0Var = (ut0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = ze2Var.n;
                ArrayList arrayList2 = ze2Var.e;
                if (ze2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        pk7.u1(ze2Var.C.a).m4(groupparticipants.users, false);
                        pk7.u1(ze2Var.C.a).f4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long F1 = fc7.F1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) ze2Var.d.f(F1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                ze2Var.o(groupCallParticipant2, false);
                            }
                            ze2Var.d.k(F1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            ze2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(F1))) {
                                Long valueOf = Long.valueOf(F1);
                                hashSet2.remove(valueOf);
                                ze2Var.j.remove(valueOf);
                            }
                        }
                        if (ze2Var.b.participants_count < ze2Var.d.m()) {
                            ze2Var.b.participants_count = ze2Var.d.m();
                        }
                        ze2Var.B();
                        xw7.f(ze2Var.C.a).k(xw7.x2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                        if (ut0Var != null) {
                            ((VoIPService) ut0Var.c).lambda$createGroupInstance$73(ut0Var.b, (int[]) ut0Var.d, arrayList);
                        } else {
                            ze2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                wf wfVar = (wf) obj3;
                int k = be4.k(((zd4) obj5).a, i, (TLMethod) obj, new oz3(wfVar, (ArrayList) obj2, (byte) 1), 0);
                ((int[]) obj4)[0] = k;
                if (k == 0) {
                    be4.e.postRunnable(new yd4(wfVar, (byte) 2), 0L);
                    break;
                }
                break;
            case 7:
                c77 c77Var = (c77) obj5;
                lka lkaVar = (lka) obj;
                String str = lkaVar.b;
                i57 i57Var = (i57) obj3;
                int i6 = this.b;
                dr5 dr5Var = (dr5) obj2;
                b57 b57Var = c77Var.b;
                g47 N = b57Var.N((IBinder) obj4);
                if (N != null && b57Var.Z(N)) {
                    try {
                        lp2 c = lp2.c(lkaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            rtd.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            c77.W(i57Var, N, i6, new mla(-6));
                            break;
                        } else {
                            lka lkaVar2 = c.a;
                            if (lkaVar2 != null) {
                                uaf.p(lkaVar2.a == 40010);
                                c77Var.d(dr5Var, i6, null, 40010, new r67(new u67(c), (byte) 1));
                                break;
                            } else {
                                i57Var.t();
                                br8 br8Var = i57Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!br8Var.s()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        c77Var.Q(N, i6);
                                    } else if (i7 == 31) {
                                        obj7.getClass();
                                        c77Var.S(N, i6, 31, new r67(new yo6(new rq6((p07) obj7, b2), new o67((byte) 11), b3), (byte) 1));
                                    } else {
                                        c77Var.S(N, i6, i7, c77.X(new u67(c)));
                                    }
                                    b57Var.F(N);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                b57Var.F(N);
                            }
                        }
                    } catch (RuntimeException e2) {
                        rtd.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        c77.W(i57Var, N, i6, new mla(-3));
                        return;
                    }
                }
                break;
            case 8:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                f08 f08Var = (f08) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    f08Var.run();
                    break;
                } else {
                    h08.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new w85((Object) strArr2, (Object) f08Var, (byte) 17), true, new vc((byte) 10), eVar.getResourceProvider());
                    break;
                }
                break;
            case 9:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                bu1 bu1Var = (bu1) obj3;
                tr5 tr5Var = (tr5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    pk7.u1(i).m4(tL_photos_photo.users, false);
                    TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(znc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && Z1 != null) {
                        TLRPC.PhotoSize y = uf4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y2 = uf4.y(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (y == null || photoSize == null || photoSize.location == null) {
                            z2 = true;
                        } else {
                            uf4.I(i);
                            File M = uf4.M(y, null, true, true);
                            uf4.I(i);
                            uf4.M(photoSize.location, null, true, true).renameTo(M);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String l = nu9.l(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(y.location.volume_id);
                            sb2.append("_");
                            String l2 = nu9.l(sb2, y.location.local_id, "@50_50");
                            z2 = true;
                            fu5.z().P(l, l2, gu5.l(i, 1, Z1));
                        }
                        if (y2 != null && photoSize2 != null && photoSize2.location != null) {
                            uf4.I(i);
                            File M2 = uf4.M(y2, null, z2, z2);
                            uf4.I(i);
                            uf4.M(photoSize2.location, null, z2, z2).renameTo(M2);
                        }
                        bk8.a(tL_photos_photo.photo, Z1, false);
                        znc.h(i).v(Z1);
                        znc.h(i).u(z2);
                        bu1Var.run();
                        j41.b0(tr5Var.getLastFragment()).V(Collections.singletonList(Z1), bm.W2(wi6.M0(2131754204, null)), bm.R2(wi6.M0(2131754205, null), -1, 0, new cm7(i, (Object) tr5Var, (byte) 8), null), null).j();
                        break;
                    }
                }
                break;
            case 10:
                it8 it8Var = (it8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                et8 et8Var = it8Var.i1;
                ArrayList arrayList4 = it8Var.s1;
                ct8 ct8Var = it8Var.h1;
                ArrayList arrayList5 = it8Var.v1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    pk7.u1(it8Var.a).m4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new ht8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            ht8 ht8Var = (ht8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    ht8 ht8Var2 = (ht8) arrayList4.get(i9);
                                    if (Arrays.equals(ht8Var.d, ht8Var2.d)) {
                                        ht8Var2.c = ht8Var.c;
                                        if (ht8Var2.a != ht8Var.a || ht8Var2.b.size() != ht8Var.b.size()) {
                                            z5 = true;
                                        }
                                        ht8Var2.a = ht8Var.a;
                                        ht8Var2.b = ht8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        it8Var.B1 = false;
                        if (ct8Var != null) {
                            if (it8Var.z0 != 0 || it8Var.G != null || z5) {
                                if (z5) {
                                    it8Var.B0();
                                }
                                et8Var.X(false);
                                break;
                            } else {
                                int childCount = ct8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = ct8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View I = ct8Var.I(childAt);
                                        cj9 W = I == null ? null : ct8Var.W(I);
                                        if (W != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            et8Var.y(W);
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
                                it8Var.B1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    it8Var.dismiss();
                    break;
                }
                break;
            case 11:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                syd sydVar = (syd) obj3;
                jw8 jw8Var = (jw8) obj2;
                if (((pj0) obj5).a == 0) {
                    hh0 hh0Var = new hh0(eVar2, b3);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !znc.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = new TLMethod_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tLMethod_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (sydVar != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tLMethod_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tLMethod_payments_assignPlayMarketTransaction, new fi(i11, hh0Var, eVar2, tLMethod_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    mj0.h().c("telegram_premium", new dx(hh0Var, (byte) 12));
                    TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (sydVar != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tLMethod_payments_canPurchaseStore, new ou(eVar2, tL_inputStorePaymentPremiumSubscription2, jw8Var, sydVar, i11, tLMethod_payments_canPurchaseStore));
                    break;
                }
                break;
            case 12:
                TLObject tLObject6 = (TLObject) obj4;
                ry0[] ry0VarArr = (ry0[]) obj;
                k0c k0cVar2 = (k0c) obj2;
                TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite = (TLMethod_messages_checkChatInvite) obj3;
                ((l61) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new j41(ry0VarArr[0].E, k0cVar2).t(wi6.M0(2131743356, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        a9b.v(i, false).i0(tLMethod_messages_checkChatInvite.hash, chatInvite, new vpc() { // from class: c9b
                            @Override // vpc
                            public final void a(Object obj8, Object obj9) {
                                Long l3 = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l3.longValue() == 0) {
                                    return;
                                }
                                bm.g3(new kd2((Object) l3, i, j, (byte) 6));
                            }
                        });
                        break;
                    }
                } else {
                    new j41(ry0VarArr[0].E, k0cVar2).t(wi6.M0(2131748582, null), null).k(false);
                    break;
                }
            case 13:
                ((zjb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
            default:
                e95 e95Var = (e95) obj5;
                cv4 cv4Var = (cv4) obj4;
                String str2 = (String) obj;
                Runnable[] runnableArr = (Runnable[]) obj3;
                jl0 jl0Var = (jl0) obj2;
                if (!e95Var.i || cv4Var.I) {
                    boolean z6 = epc.f(i, str2) != null;
                    if (!z6 && !cv4Var.I && !e95Var.g && e95Var.m == null) {
                        e95Var.f();
                        break;
                    } else {
                        e95Var.d.remove(runnableArr[0]);
                        if (z6 && !cv4Var.I) {
                            jl0Var.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ of(zjb zjbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 13;
        this.c = zjbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ of(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ of(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ of(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ of(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ of(TLObject tLObject, int i, de deVar, Context context, k0c k0cVar, ej5 ej5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = deVar;
        this.e = context;
        this.h = k0cVar;
        this.f = ej5Var;
    }
}
