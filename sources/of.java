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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ of(l61 l61Var, TLObject tLObject, vy0[] vy0VarArr, iwb iwbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = l61Var;
        this.d = tLObject;
        this.e = vy0VarArr;
        this.h = iwbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03f9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 4;
        final int i = this.b;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new aaa((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new be(i, (dl7) obj3, b2), (iwb) obj2).show();
                break;
            case 1:
                ko5 ko5Var = (ko5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                bv bvVar = (bv) obj2;
                ko5Var.r = false;
                if (!((ay) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            bvVar.a(4, false);
                            break;
                        } else {
                            xi7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                            xi7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                            ml7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            ko5Var.n = chat;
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
                ((gf0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (yw5) obj3, this.b, (w1e[]) obj2);
                break;
            case 3:
                zw0 zw0Var = (zw0) obj5;
                vw0 vw0Var = (vw0) obj;
                xw0 xw0Var = (xw0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z3 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        zw0.t(i2, vw0Var, xw0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    zw0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zw0Var.getContext());
                    String M0 = kh6.M0(2131752872, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(2131752873, null);
                    alertDialog$Builder.j(kh6.M0(2131752883, null), new o(zw0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(kh6.M0(2131752878, null), new zn0((byte) 7));
                    zw0Var.W(3, deVar, new pv0(strArr, i2, vw0Var, xw0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                de deVar2 = (de) obj4;
                Context context = (Context) obj;
                iwb iwbVar = (iwb) obj2;
                th5 th5Var = (th5) obj3;
                boolean z4 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z4) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    xi7.s1(i3).k4(updates.users, false);
                    xi7.s1(i3).d4(updates.chats, false);
                    ArrayList z0 = xi7.z0(updates, TL_update.TL_updateGroupCall.class);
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
                        ta1.m0(context, i3, tL_inputGroupCall, groupCall.invite_link, iwbVar, true, true);
                        bm.f3(th5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    xi7.s1(i3).k4(groupcall.users, false);
                    xi7.s1(i3).d4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(exportgroupcallinvite, new nu(deVar2, context, i3, exportgroupcallinvite, iwbVar, th5Var));
                    break;
                } else {
                    deVar2.dismiss();
                    bm.f3(th5Var);
                    break;
                }
                break;
            case 5:
                ue2 ue2Var = (ue2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                yt0 yt0Var = (yt0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = ue2Var.n;
                ArrayList arrayList2 = ue2Var.e;
                if (ue2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        xi7.s1(ue2Var.C.a).k4(groupparticipants.users, false);
                        xi7.s1(ue2Var.C.a).d4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long C1 = pa7.C1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) ue2Var.d.f(C1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                ue2Var.o(groupCallParticipant2, false);
                            }
                            ue2Var.d.k(C1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            ue2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(C1))) {
                                Long valueOf = Long.valueOf(C1);
                                hashSet2.remove(valueOf);
                                ue2Var.j.remove(valueOf);
                            }
                        }
                        if (ue2Var.b.participants_count < ue2Var.d.m()) {
                            ue2Var.b.participants_count = ue2Var.d.m();
                        }
                        ue2Var.B();
                        dv7.f(ue2Var.C.a).k(dv7.x2, Long.valueOf(ue2Var.c), Long.valueOf(ue2Var.b.id), Boolean.FALSE);
                        if (yt0Var != null) {
                            ((VoIPService) yt0Var.c).lambda$createGroupInstance$73(yt0Var.b, (int[]) yt0Var.d, arrayList);
                        } else {
                            ue2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                k57 k57Var = (k57) obj5;
                hha hhaVar = (hha) obj;
                String str = hhaVar.b;
                q37 q37Var = (q37) obj3;
                int i6 = this.b;
                tp5 tp5Var = (tp5) obj2;
                j37 j37Var = k57Var.b;
                p27 Q = j37Var.Q((IBinder) obj4);
                if (Q != null && j37Var.b0(Q)) {
                    try {
                        bp2 c = bp2.c(hhaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            ood.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            k57.W(q37Var, Q, i6, new gia(-6));
                            break;
                        } else {
                            hha hhaVar2 = c.a;
                            if (hhaVar2 != null) {
                                p5f.p(hhaVar2.a == 40010);
                                k57Var.d(tp5Var, i6, null, 40010, new z47(new c57(c), (byte) 1));
                                break;
                            } else {
                                q37Var.t();
                                po8 po8Var = q37Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!po8Var.s()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        k57Var.Q(Q, i6);
                                    } else if (i7 == 31) {
                                        obj7.getClass();
                                        k57Var.S(Q, i6, 31, new z47(new ns6(new dp6((yy6) obj7, (byte) 9), new w47((byte) 10), b3), (byte) 1));
                                    } else {
                                        k57Var.S(Q, i6, i7, k57.X(new c57(c)));
                                    }
                                    j37Var.G(Q);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                j37Var.G(Q);
                            }
                        }
                    } catch (RuntimeException e2) {
                        ood.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        k57.W(q37Var, Q, i6, new gia(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                ly7 ly7Var = (ly7) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    ly7Var.run();
                    break;
                } else {
                    ny7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new u75(strArr2, ly7Var, (byte) 14), true, new vc((byte) 10), eVar.getResourceProvider());
                    break;
                }
                break;
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                mu1 mu1Var = (mu1) obj3;
                jq5 jq5Var = (jq5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    xi7.s1(i).k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(njc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = hf4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = hf4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x == null || photoSize == null || photoSize.location == null) {
                            z2 = true;
                        } else {
                            hf4.H(i);
                            File L = hf4.L(x, null, true, true);
                            hf4.H(i);
                            hf4.L(photoSize.location, null, true, true).renameTo(L);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String l = op9.l(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            String l2 = op9.l(sb2, x.location.local_id, "@50_50");
                            z2 = true;
                            vs5.z().P(l, l2, ws5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            hf4.H(i);
                            File L2 = hf4.L(x2, null, z2, z2);
                            hf4.H(i);
                            hf4.L(photoSize2.location, null, z2, z2).renameTo(L2);
                        }
                        oh8.a(tL_photos_photo.photo, X1, false);
                        njc.h(i).v(X1);
                        njc.h(i).u(z2);
                        mu1Var.run();
                        m41.b0(jq5Var.getLastFragment()).V(Collections.singletonList(X1), bm.V2(kh6.M0(2131754204, null)), bm.Q2(kh6.M0(2131754205, null), -1, 0, new xh7(i, jq5Var, (byte) 9), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                wq8 wq8Var = (wq8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                sq8 sq8Var = wq8Var.i1;
                ArrayList arrayList4 = wq8Var.s1;
                qq8 qq8Var = wq8Var.h1;
                ArrayList arrayList5 = wq8Var.v1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    xi7.s1(wq8Var.a).k4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new vq8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            vq8 vq8Var = (vq8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    vq8 vq8Var2 = (vq8) arrayList4.get(i9);
                                    if (Arrays.equals(vq8Var.d, vq8Var2.d)) {
                                        vq8Var2.c = vq8Var.c;
                                        if (vq8Var2.a != vq8Var.a || vq8Var2.b.size() != vq8Var.b.size()) {
                                            z5 = true;
                                        }
                                        vq8Var2.a = vq8Var.a;
                                        vq8Var2.b = vq8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        wq8Var.B1 = false;
                        if (qq8Var != null) {
                            if (wq8Var.z0 != 0 || wq8Var.G != null || z5) {
                                if (z5) {
                                    wq8Var.A0();
                                }
                                sq8Var.X(false);
                                break;
                            } else {
                                int childCount = qq8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = qq8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View G = qq8Var.G(childAt);
                                        ig9 U = G == null ? null : qq8Var.U(G);
                                        if (U != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            sq8Var.y(U);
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
                                wq8Var.B1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    wq8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                nj0 nj0Var = (nj0) obj3;
                vt8 vt8Var = (vt8) obj2;
                if (((pj0) obj5).a == 0) {
                    jx1 jx1Var = new jx1(eVar2, (byte) 5);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !njc.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (nj0Var != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new fi(i11, jx1Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    lj0.h().c("telegram_premium", new dx(jx1Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (nj0Var != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new nu(eVar2, tL_inputStorePaymentPremiumSubscription2, vt8Var, nj0Var, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                vy0[] vy0VarArr = (vy0[]) obj;
                iwb iwbVar2 = (iwb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((l61) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new m41(vy0VarArr[0].E, iwbVar2).t(kh6.M0(2131743467, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        s5b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new zkc() { // from class: u5b
                            @Override // zkc
                            public final void a(Object obj8, Object obj9) {
                                Long l3 = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l3.longValue() == 0) {
                                    return;
                                }
                                bm.f3(new id2((Object) l3, i, j, (byte) 7));
                            }
                        });
                        break;
                    }
                } else {
                    new m41(vy0VarArr[0].E, iwbVar2).t(kh6.M0(2131748648, null), null).k(false);
                    break;
                }
            default:
                ((hgb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ of(hgb hgbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = hgbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ of(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
        this.h = tLObject;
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

    public /* synthetic */ of(TLObject tLObject, int i, de deVar, Context context, iwb iwbVar, th5 th5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = deVar;
        this.e = context;
        this.h = iwbVar;
        this.f = th5Var;
    }
}
