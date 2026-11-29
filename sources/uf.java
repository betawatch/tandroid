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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ uf(c61 c61Var, TLObject tLObject, my0[] my0VarArr, wqb wqbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = c61Var;
        this.d = tLObject;
        this.e = my0VarArr;
        this.h = wqbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03f8  */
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
                new u4a((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new ze(i, obj3, (byte) 1), (wqb) obj2).show();
                break;
            case 1:
                rk5 rk5Var = (rk5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                ev evVar = (ev) obj2;
                rk5Var.r = false;
                if (!((ey) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            evVar.a(4, false);
                            break;
                        } else {
                            ye7.t1(i).k4(tL_contacts_resolvedPeer.users, false);
                            ye7.t1(i).d4(tL_contacts_resolvedPeer.chats, false);
                            nh7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            rk5Var.n = chat;
                            if (!chat.left || chat.kicked) {
                                evVar.a(4, false);
                                break;
                            } else {
                                evVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        evVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((ye0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (gt5) obj3, this.b, (vvd[]) obj2);
                break;
            case 3:
                qw0 qw0Var = (qw0) obj5;
                mw0 mw0Var = (mw0) obj;
                ow0 ow0Var = (ow0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z3 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        qw0.t(i2, mw0Var, ow0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    qw0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qw0Var.getContext());
                    String M0 = nd6.M0(2131752847, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131752848, null);
                    alertDialog$Builder.j(nd6.M0(2131752858, null), new o(qw0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(nd6.M0(2131752853, null), new rn0((byte) 7));
                    qw0Var.W(3, ieVar, new gv0(strArr, i2, mw0Var, ow0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                ie ieVar2 = (ie) obj4;
                Context context = (Context) obj;
                wqb wqbVar = (wqb) obj2;
                ae5 ae5Var = (ae5) obj3;
                boolean z4 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z4) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    ye7.t1(i3).k4(updates.users, false);
                    ye7.t1(i3).d4(updates.chats, false);
                    ArrayList z0 = ye7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj6 = z0.get(i4);
                        i4++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    ieVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        ka1.m0(context, i3, tL_inputGroupCall, groupCall.invite_link, wqbVar, true, true);
                        hm.c3(ae5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    ye7.t1(i3).k4(groupcall.users, false);
                    ye7.t1(i3).d4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(exportgroupcallinvite, new qu(ieVar2, context, i3, exportgroupcallinvite, wqbVar, ae5Var));
                    break;
                } else {
                    ieVar2.dismiss();
                    hm.c3(ae5Var);
                    break;
                }
                break;
            case 5:
                be2 be2Var = (be2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                qt0 qt0Var = (qt0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = be2Var.n;
                ArrayList arrayList2 = be2Var.e;
                if (be2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        ye7.t1(be2Var.C.a).k4(groupparticipants.users, false);
                        ye7.t1(be2Var.C.a).d4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long B1 = s67.B1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) be2Var.d.f(B1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                be2Var.o(groupCallParticipant2, false);
                            }
                            be2Var.d.k(B1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            be2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(B1))) {
                                Long valueOf = Long.valueOf(B1);
                                hashSet2.remove(valueOf);
                                be2Var.j.remove(valueOf);
                            }
                        }
                        if (be2Var.b.participants_count < be2Var.d.m()) {
                            be2Var.b.participants_count = be2Var.d.m();
                        }
                        be2Var.B();
                        op7.f(be2Var.C.a).k(op7.v2, Long.valueOf(be2Var.c), Long.valueOf(be2Var.b.id), Boolean.FALSE);
                        if (qt0Var != null) {
                            ((VoIPService) qt0Var.c).lambda$createGroupInstance$73(qt0Var.b, (int[]) qt0Var.d, arrayList);
                        } else {
                            be2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                p17 p17Var = (p17) obj5;
                aca acaVar = (aca) obj;
                String str = acaVar.b;
                vz6 vz6Var = (vz6) obj3;
                int i6 = this.b;
                am5 am5Var = (am5) obj2;
                oz6 oz6Var = p17Var.b;
                uy6 M = oz6Var.M((IBinder) obj4);
                if (M != null && oz6Var.W(M)) {
                    try {
                        io2 c = io2.c(acaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            rid.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            p17.W(vz6Var, M, i6, new zca(-6));
                            break;
                        } else {
                            aca acaVar2 = c.a;
                            if (acaVar2 != null) {
                                kze.p(acaVar2.a == 40010);
                                p17Var.d(am5Var, i6, null, 40010, new e17(new h17(c), (byte) 1));
                                break;
                            } else {
                                vz6Var.t();
                                zi8 zi8Var = vz6Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!zi8Var.s()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        p17Var.Q(M, i6);
                                    } else if (i7 == 31) {
                                        obj7.getClass();
                                        p17Var.S(M, i6, 31, new e17(new qo6(new lh6((dv6) obj7, (byte) 11), new c17((byte) 5), b2), (byte) 1));
                                    } else {
                                        p17Var.S(M, i6, i7, p17.X(new h17(c)));
                                    }
                                    oz6Var.E(M);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                oz6Var.E(M);
                            }
                        }
                    } catch (RuntimeException e2) {
                        rid.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        p17.W(vz6Var, M, i6, new zca(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                xs7 xs7Var = (xs7) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    xs7Var.run();
                    break;
                } else {
                    zs7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new i45(strArr2, xs7Var, (byte) 13), true, new kd((byte) 10), eVar.getResourceProvider());
                    break;
                }
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                bu1 bu1Var = (bu1) obj3;
                qm5 qm5Var = (qm5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    ye7.t1(i).k4(tL_photos_photo.users, false);
                    TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(aec.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && Y1 != null) {
                        TLRPC.PhotoSize w = ad4.w(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize w2 = ad4.w(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (w == null || photoSize == null || photoSize.location == null) {
                            z2 = true;
                        } else {
                            ad4.G(i);
                            File J = ad4.J(w, null, true, true);
                            ad4.G(i);
                            ad4.J(photoSize.location, null, true, true).renameTo(J);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String l = mk9.l(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(w.location.volume_id);
                            sb2.append("_");
                            z2 = true;
                            dp5.z().O(l, mk9.l(sb2, w.location.local_id, "@50_50"), ep5.l(i, 1, Y1));
                        }
                        if (w2 != null && photoSize2 != null && photoSize2.location != null) {
                            ad4.G(i);
                            File J2 = ad4.J(w2, null, z2, z2);
                            ad4.G(i);
                            ad4.J(photoSize2.location, null, z2, z2).renameTo(J2);
                        }
                        cc8.a(tL_photos_photo.photo, Y1, false);
                        aec.h(i).v(Y1);
                        aec.h(i).u(z2);
                        bu1Var.run();
                        d41.b0(qm5Var.getLastFragment()).V(Collections.singletonList(Y1), hm.S2(nd6.M0(2131754180, null)), hm.N2(nd6.M0(2131754181, null), -1, 0, new rg7(i, qm5Var, (byte) 5), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                gl8 gl8Var = (gl8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                cl8 cl8Var = gl8Var.m1;
                ArrayList arrayList4 = gl8Var.w1;
                al8 al8Var = gl8Var.l1;
                ArrayList arrayList5 = gl8Var.z1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    ye7.t1(gl8Var.a).k4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new fl8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            fl8 fl8Var = (fl8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    fl8 fl8Var2 = (fl8) arrayList4.get(i9);
                                    if (Arrays.equals(fl8Var.d, fl8Var2.d)) {
                                        fl8Var2.c = fl8Var.c;
                                        if (fl8Var2.a != fl8Var.a || fl8Var2.b.size() != fl8Var.b.size()) {
                                            z5 = true;
                                        }
                                        fl8Var2.a = fl8Var.a;
                                        fl8Var2.b = fl8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        gl8Var.F1 = false;
                        if (al8Var != null) {
                            if (gl8Var.B0 != 0 || gl8Var.H != null || z5) {
                                if (z5) {
                                    gl8Var.G0();
                                }
                                cl8Var.X(false);
                                break;
                            } else {
                                int childCount = al8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = al8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View G = al8Var.G(childAt);
                                        xa9 U = G == null ? null : al8Var.U(G);
                                        if (U != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            cl8Var.y(U);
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
                                gl8Var.F1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    gl8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                nnd nndVar = (nnd) obj3;
                go8 go8Var = (go8) obj2;
                if (((gj0) obj5).a == 0) {
                    bx1 bx1Var = new bx1(eVar2, b3);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !aec.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (nndVar != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new li(i11, bx1Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    dj0.h().c("telegram_premium", new gx(bx1Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (nndVar != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new qu(eVar2, tL_inputStorePaymentPremiumSubscription2, go8Var, nndVar, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                my0[] my0VarArr = (my0[]) obj;
                wqb wqbVar2 = (wqb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((c61) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new d41(my0VarArr[0].F, wqbVar2).t(nd6.M0(2131743502, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        e0b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new kfc() { // from class: g0b
                            @Override // kfc
                            public final void a(Object obj8, Object obj9) {
                                Long l2 = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l2.longValue() == 0) {
                                    return;
                                }
                                hm.c3(new pc2((Object) l2, i, j, (byte) 6));
                            }
                        });
                        break;
                    }
                } else {
                    new d41(my0VarArr[0].F, wqbVar2).t(nd6.M0(2131748635, null), null).k(false);
                    break;
                }
            default:
                ((rab) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ uf(rab rabVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = rabVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ uf(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
        this.h = tLObject;
    }

    public /* synthetic */ uf(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ uf(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ uf(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ uf(TLObject tLObject, int i, ie ieVar, Context context, wqb wqbVar, ae5 ae5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = ieVar;
        this.e = context;
        this.h = wqbVar;
        this.f = ae5Var;
    }
}
