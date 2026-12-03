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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ bf(b61 b61Var, TLObject tLObject, ly0[] ly0VarArr, stb stbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = b61Var;
        this.d = tLObject;
        this.e = ly0VarArr;
        this.h = stbVar;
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
                new n7a((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new he(i, (gj7) obj3, b3), (stb) obj2).show();
                break;
            case 1:
                tm5 tm5Var = (tm5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                ru ruVar = (ru) obj2;
                tm5Var.r = false;
                if (!((qx) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            ruVar.a(4, false);
                            break;
                        } else {
                            ah7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                            ah7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                            pj7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            tm5Var.n = chat;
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
                ((we0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (hv5) obj3, this.b, (jzd[]) obj2);
                break;
            case 3:
                pw0 pw0Var = (pw0) obj5;
                lw0 lw0Var = (lw0) obj;
                nw0 nw0Var = (nw0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z2 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i3 = this.b;
                if (z2) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        pw0.t(i3, lw0Var, nw0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    pw0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pw0Var.getContext());
                    String M0 = qf6.M0(2131752871, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = qf6.M0(2131752872, null);
                    alertDialog$Builder.j(qf6.M0(2131752882, null), new o(pw0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(qf6.M0(2131752877, null), new pn0((byte) 7));
                    pw0Var.W(3, qdVar, new fv0(strArr, i3, lw0Var, nw0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                qd qdVar2 = (qd) obj4;
                Context context = (Context) obj;
                stb stbVar = (stb) obj2;
                cg5 cg5Var = (cg5) obj3;
                boolean z3 = tLObject2 instanceof TLRPC.Updates;
                int i4 = this.b;
                if (z3) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    ah7.s1(i4).k4(updates.users, false);
                    ah7.s1(i4).d4(updates.chats, false);
                    ArrayList z0 = ah7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    while (i2 < size) {
                        Object obj6 = z0.get(i2);
                        i2++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    qdVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        ja1.m0(context, i4, tL_inputGroupCall, groupCall.invite_link, stbVar, true, true);
                        pl.e3(cg5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    ah7.s1(i4).k4(groupcall.users, false);
                    ah7.s1(i4).d4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i4).sendRequest(exportgroupcallinvite, new du(qdVar2, context, i4, exportgroupcallinvite, stbVar, cg5Var));
                    break;
                } else {
                    qdVar2.dismiss();
                    pl.e3(cg5Var);
                    break;
                }
                break;
            case 5:
                me2 me2Var = (me2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                ot0 ot0Var = (ot0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = me2Var.n;
                ArrayList arrayList2 = me2Var.e;
                if (me2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        ah7.s1(me2Var.C.a).k4(groupparticipants.users, false);
                        ah7.s1(me2Var.C.a).d4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long C1 = u87.C1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) me2Var.d.f(C1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                me2Var.o(groupCallParticipant2, false);
                            }
                            me2Var.d.k(C1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            me2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(C1))) {
                                Long valueOf = Long.valueOf(C1);
                                hashSet2.remove(valueOf);
                                me2Var.j.remove(valueOf);
                            }
                        }
                        if (me2Var.b.participants_count < me2Var.d.m()) {
                            me2Var.b.participants_count = me2Var.d.m();
                        }
                        me2Var.B();
                        es7.f(me2Var.C.a).k(es7.v2, Long.valueOf(me2Var.c), Long.valueOf(me2Var.b.id), Boolean.FALSE);
                        if (ot0Var != null) {
                            ((VoIPService) ot0Var.c).lambda$createGroupInstance$73(ot0Var.b, (int[]) ot0Var.d, arrayList);
                        } else {
                            me2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                q37 q37Var = (q37) obj5;
                uea ueaVar = (uea) obj;
                String str = ueaVar.b;
                w17 w17Var = (w17) obj3;
                int i6 = this.b;
                co5 co5Var = (co5) obj2;
                p17 p17Var = q37Var.b;
                u07 N = p17Var.N((IBinder) obj4);
                if (N != null && p17Var.Y(N)) {
                    try {
                        so2 c = so2.c(ueaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (c.a()) {
                            uea ueaVar2 = c.a;
                            if (ueaVar2 != null) {
                                v2f.p(ueaVar2.a == 40010);
                                q37Var.d(co5Var, i6, null, 40010, new f37(new i37(c), b3));
                                break;
                            } else {
                                w17Var.t();
                                ul8 ul8Var = w17Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!ul8Var.s()) {
                                        z = true;
                                    }
                                }
                                if (z) {
                                    q37Var.Q(N, i6);
                                } else if (i7 == 31) {
                                    obj7.getClass();
                                    q37Var.S(N, i6, 31, new f37(new rq6(new bq6((dx6) obj7, (byte) 8), new c37((byte) 10), b2), b3));
                                } else {
                                    q37Var.S(N, i6, i7, q37.X(new i37(c)));
                                }
                                p17Var.G(N);
                                break;
                            }
                        } else {
                            amd.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            q37.W(w17Var, N, i6, new tfa(-6));
                            break;
                        }
                    } catch (RuntimeException e2) {
                        amd.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        q37.W(w17Var, N, i6, new tfa(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                qv7 qv7Var = (qv7) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    qv7Var.run();
                    break;
                } else {
                    sv7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new v65(strArr2, qv7Var, (byte) 13), true, new sc((byte) 10), eVar.getResourceProvider());
                    break;
                }
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                eu1 eu1Var = (eu1) obj3;
                so5 so5Var = (so5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    ah7.s1(i).k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(ygc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = qe4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = qe4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x != null && photoSize != null && photoSize.location != null) {
                            qe4.H(i);
                            File L = qe4.L(x, null, true, true);
                            qe4.H(i);
                            qe4.L(photoSize.location, null, true, true).renameTo(L);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String k = ep9.k(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            dr5.z().P(k, ep9.k(sb2, x.location.local_id, "@50_50"), er5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            qe4.H(i);
                            File L2 = qe4.L(x2, null, true, true);
                            qe4.H(i);
                            qe4.L(photoSize2.location, null, true, true).renameTo(L2);
                        }
                        ue8.a(tL_photos_photo.photo, X1, false);
                        ygc.h(i).v(X1);
                        ygc.h(i).u(true);
                        eu1Var.run();
                        c41.b0(so5Var.getLastFragment()).V(Collections.singletonList(X1), pl.U2(qf6.M0(2131754204, null)), pl.P2(qf6.M0(2131754205, null), -1, 0, new oi7(i, so5Var, (byte) 6), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                bo8 bo8Var = (bo8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                xn8 xn8Var = bo8Var.i1;
                ArrayList arrayList4 = bo8Var.s1;
                vn8 vn8Var = bo8Var.h1;
                ArrayList arrayList5 = bo8Var.v1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    ah7.s1(bo8Var.a).k4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new ao8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        int i8 = 0;
                        boolean z4 = false;
                        while (i8 < size3) {
                            ao8 ao8Var = (ao8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    ao8 ao8Var2 = (ao8) arrayList4.get(i9);
                                    if (Arrays.equals(ao8Var.d, ao8Var2.d)) {
                                        ao8Var2.c = ao8Var.c;
                                        if (ao8Var2.a == ao8Var.a) {
                                            z4 = z4;
                                            break;
                                        }
                                        z4 = true;
                                        ao8Var2.a = ao8Var.a;
                                        ao8Var2.b = ao8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                            i8++;
                            z4 = z4;
                        }
                        bo8Var.B1 = false;
                        if (vn8Var != null) {
                            if (bo8Var.z0 != 0 || bo8Var.G != null || z4) {
                                if (z4) {
                                    bo8Var.A0();
                                }
                                xn8Var.X(false);
                                break;
                            } else {
                                int childCount = vn8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = vn8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View G = vn8Var.G(childAt);
                                        pd9 U = G == null ? null : vn8Var.U(G);
                                        if (U != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            xn8Var.y(U);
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
                                bo8Var.B1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    bo8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                dj0 dj0Var = (dj0) obj3;
                ar8 ar8Var = (ar8) obj2;
                if (((fj0) obj5).a == 0) {
                    bx1 bx1Var = new bx1(eVar2, (byte) 5);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !ygc.h(i11).p()) {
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
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new th(i11, bx1Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    bj0.h().c("telegram_premium", new tw(bx1Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (dj0Var != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new du(eVar2, tL_inputStorePaymentPremiumSubscription2, ar8Var, dj0Var, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                ly0[] ly0VarArr = (ly0[]) obj;
                stb stbVar2 = (stb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((b61) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new c41(ly0VarArr[0].E, stbVar2).t(qf6.M0(2131743518, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        c3b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new jic() { // from class: e3b
                            @Override // jic
                            public final void a(Object obj8, Object obj9) {
                                Long l = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l.longValue() == 0) {
                                    return;
                                }
                                pl.e3(new zc2((Object) l, i, j, (byte) 6));
                            }
                        });
                        break;
                    }
                } else {
                    new c41(ly0VarArr[0].E, stbVar2).t(qf6.M0(2131748656, null), null).k(false);
                    break;
                }
            default:
                ((odb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ bf(odb odbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = odbVar;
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

    public /* synthetic */ bf(TLObject tLObject, int i, qd qdVar, Context context, stb stbVar, cg5 cg5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = qdVar;
        this.e = context;
        this.h = stbVar;
        this.f = cg5Var;
    }
}
