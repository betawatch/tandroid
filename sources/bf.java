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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ bf(b61 b61Var, TLObject tLObject, ly0[] ly0VarArr, hvb hvbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = b61Var;
        this.d = tLObject;
        this.e = ly0VarArr;
        this.h = hvbVar;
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
        byte b2 = 4;
        final int i = this.b;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new u8a((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new he(i, obj3, (byte) 1), (hvb) obj2).show();
                break;
            case 1:
                an5 an5Var = (an5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                ru ruVar = (ru) obj2;
                an5Var.r = false;
                if (!((qx) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            ruVar.a(4, false);
                            break;
                        } else {
                            kh7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                            kh7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                            ak7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            an5Var.n = chat;
                            if (!chat.left || chat.kicked) {
                                ruVar.a(4, false);
                                break;
                            } else {
                                ruVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        ruVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((we0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (pv5) obj3, this.b, (z0e[]) obj2);
                break;
            case 3:
                pw0 pw0Var = (pw0) obj5;
                lw0 lw0Var = (lw0) obj;
                nw0 nw0Var = (nw0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z3 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        pw0.t(i2, lw0Var, nw0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    pw0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pw0Var.getContext());
                    String M0 = ag6.M0(2131752871, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131752872, null);
                    alertDialog$Builder.j(ag6.M0(2131752882, null), new o(pw0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(ag6.M0(2131752877, null), new pn0((byte) 7));
                    pw0Var.W(3, qdVar, new fv0(strArr, i2, lw0Var, nw0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                qd qdVar2 = (qd) obj4;
                Context context = (Context) obj;
                hvb hvbVar = (hvb) obj2;
                jg5 jg5Var = (jg5) obj3;
                boolean z4 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z4) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    kh7.s1(i3).k4(updates.users, false);
                    kh7.s1(i3).d4(updates.chats, false);
                    ArrayList z0 = kh7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj6 = z0.get(i4);
                        i4++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    qdVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        ja1.m0(context, i3, tL_inputGroupCall, groupCall.invite_link, hvbVar, true, true);
                        pl.e3(jg5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    kh7.s1(i3).k4(groupcall.users, false);
                    kh7.s1(i3).d4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(exportgroupcallinvite, new du(qdVar2, context, i3, exportgroupcallinvite, hvbVar, jg5Var));
                    break;
                } else {
                    qdVar2.dismiss();
                    pl.e3(jg5Var);
                    break;
                }
                break;
            case 5:
                le2 le2Var = (le2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                ot0 ot0Var = (ot0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = le2Var.n;
                ArrayList arrayList2 = le2Var.e;
                if (le2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        kh7.s1(le2Var.C.a).k4(groupparticipants.users, false);
                        kh7.s1(le2Var.C.a).d4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long C1 = e97.C1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) le2Var.d.f(C1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                le2Var.o(groupCallParticipant2, false);
                            }
                            le2Var.d.k(C1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            le2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(C1))) {
                                Long valueOf = Long.valueOf(C1);
                                hashSet2.remove(valueOf);
                                le2Var.j.remove(valueOf);
                            }
                        }
                        if (le2Var.b.participants_count < le2Var.d.m()) {
                            le2Var.b.participants_count = le2Var.d.m();
                        }
                        le2Var.B();
                        rt7.f(le2Var.C.a).k(rt7.x2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
                        if (ot0Var != null) {
                            ((VoIPService) ot0Var.c).lambda$createGroupInstance$73(ot0Var.b, (int[]) ot0Var.d, arrayList);
                        } else {
                            le2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                a47 a47Var = (a47) obj5;
                bga bgaVar = (bga) obj;
                String str = bgaVar.b;
                g27 g27Var = (g27) obj3;
                int i6 = this.b;
                jo5 jo5Var = (jo5) obj2;
                z17 z17Var = a47Var.b;
                f17 O = z17Var.O((IBinder) obj4);
                if (O != null && z17Var.Y(O)) {
                    try {
                        so2 c = so2.c(bgaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            qnd.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            a47.W(g27Var, O, i6, new aha(-6));
                            break;
                        } else {
                            bga bgaVar2 = c.a;
                            if (bgaVar2 != null) {
                                q4f.p(bgaVar2.a == 40010);
                                a47Var.d(jo5Var, i6, null, 40010, new p37(new s37(c), (byte) 1));
                                break;
                            } else {
                                g27Var.t();
                                bn8 bn8Var = g27Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!bn8Var.s()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        a47Var.Q(O, i6);
                                    } else if (i7 == 31) {
                                        obj7.getClass();
                                        a47Var.S(O, i6, 31, new p37(new cr6(new mq6((nx6) obj7, (byte) 8), new m37((byte) 10), b2), (byte) 1));
                                    } else {
                                        a47Var.S(O, i6, i7, a47.X(new s37(c)));
                                    }
                                    z17Var.G(O);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                z17Var.G(O);
                            }
                        }
                    } catch (RuntimeException e2) {
                        qnd.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        a47.W(g27Var, O, i6, new aha(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                zw7 zw7Var = (zw7) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    zw7Var.run();
                    break;
                } else {
                    bx7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new d75(strArr2, zw7Var, (byte) 13), true, new sc((byte) 10), eVar.getResourceProvider());
                    break;
                }
                break;
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                du1 du1Var = (du1) obj3;
                zo5 zo5Var = (zo5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    kh7.s1(i).k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(nic.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = ze4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = ze4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x == null || photoSize == null || photoSize.location == null) {
                            z2 = true;
                        } else {
                            ze4.H(i);
                            File L = ze4.L(x, null, true, true);
                            ze4.H(i);
                            ze4.L(photoSize.location, null, true, true).renameTo(L);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String k = io9.k(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            String k2 = io9.k(sb2, x.location.local_id, "@50_50");
                            z2 = true;
                            kr5.z().P(k, k2, lr5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            ze4.H(i);
                            File L2 = ze4.L(x2, null, z2, z2);
                            ze4.H(i);
                            ze4.L(photoSize2.location, null, z2, z2).renameTo(L2);
                        }
                        cg8.a(tL_photos_photo.photo, X1, false);
                        nic.h(i).v(X1);
                        nic.h(i).u(z2);
                        du1Var.run();
                        c41.b0(zo5Var.getLastFragment()).V(Collections.singletonList(X1), pl.U2(ag6.M0(2131754204, null)), pl.P2(ag6.M0(2131754205, null), -1, 0, new yi7(i, zo5Var, (byte) 8), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                jp8 jp8Var = (jp8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                fp8 fp8Var = jp8Var.i1;
                ArrayList arrayList4 = jp8Var.s1;
                dp8 dp8Var = jp8Var.h1;
                ArrayList arrayList5 = jp8Var.v1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    kh7.s1(jp8Var.a).k4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new ip8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            ip8 ip8Var = (ip8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    ip8 ip8Var2 = (ip8) arrayList4.get(i9);
                                    if (Arrays.equals(ip8Var.d, ip8Var2.d)) {
                                        ip8Var2.c = ip8Var.c;
                                        if (ip8Var2.a != ip8Var.a || ip8Var2.b.size() != ip8Var.b.size()) {
                                            z5 = true;
                                        }
                                        ip8Var2.a = ip8Var.a;
                                        ip8Var2.b = ip8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        jp8Var.B1 = false;
                        if (dp8Var != null) {
                            if (jp8Var.z0 != 0 || jp8Var.G != null || z5) {
                                if (z5) {
                                    jp8Var.A0();
                                }
                                fp8Var.X(false);
                                break;
                            } else {
                                int childCount = dp8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = dp8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View G = dp8Var.G(childAt);
                                        ue9 U = G == null ? null : dp8Var.U(G);
                                        if (U != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            fp8Var.y(U);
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
                                jp8Var.B1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    jp8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                dj0 dj0Var = (dj0) obj3;
                js8 js8Var = (js8) obj2;
                if (((fj0) obj5).a == 0) {
                    ax1 ax1Var = new ax1(eVar2, (byte) 5);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !nic.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (dj0Var != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new th(i11, ax1Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    bj0.h().c("telegram_premium", new tw(ax1Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (dj0Var != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new du(eVar2, tL_inputStorePaymentPremiumSubscription2, js8Var, dj0Var, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                ly0[] ly0VarArr = (ly0[]) obj;
                hvb hvbVar2 = (hvb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((b61) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new c41(ly0VarArr[0].E, hvbVar2).t(ag6.M0(2131743475, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        o4b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new yjc() { // from class: q4b
                            @Override // yjc
                            public final void a(Object obj8, Object obj9) {
                                Long l = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l.longValue() == 0) {
                                    return;
                                }
                                pl.e3(new yc2((Object) l, i, j, (byte) 6));
                            }
                        });
                        break;
                    }
                } else {
                    new c41(ly0VarArr[0].E, hvbVar2).t(ag6.M0(2131748656, null), null).k(false);
                    break;
                }
            default:
                ((dfb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ bf(dfb dfbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = dfbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ bf(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
        this.h = tLObject;
    }

    public /* synthetic */ bf(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ bf(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ bf(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ bf(TLObject tLObject, int i, qd qdVar, Context context, hvb hvbVar, jg5 jg5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = qdVar;
        this.e = context;
        this.h = hvbVar;
        this.f = jg5Var;
    }
}
