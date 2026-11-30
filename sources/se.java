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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ se(d51 d51Var, TLObject tLObject, nx0[] nx0VarArr, kqb kqbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = d51Var;
        this.d = tLObject;
        this.e = nx0VarArr;
        this.h = kqbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03ec  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 12;
        final int i = this.b;
        byte b4 = 1;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new m4a((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new yd(i, (jg7) obj3, b4), (kqb) obj2).show();
                break;
            case 1:
                wj5 wj5Var = (wj5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                eu euVar = (eu) obj2;
                wj5Var.r = false;
                if (!((dx) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            euVar.a(4, false);
                            break;
                        } else {
                            ce7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                            ce7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
                            rg7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            wj5Var.n = chat;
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
                ((yd0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (ls5) obj3, this.b, (hvd[]) obj2);
                break;
            case 3:
                rv0 rv0Var = (rv0) obj5;
                nv0 nv0Var = (nv0) obj;
                pv0 pv0Var = (pv0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z2 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z2) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        rv0.t(i2, nv0Var, pv0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    rv0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rv0Var.getContext());
                    String M0 = sc6.M0(2131752871, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = sc6.M0(2131752872, null);
                    alertDialog$Builder.j(sc6.M0(2131752882, null), new o(rv0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(sc6.M0(2131752877, null), new rm0((byte) 7));
                    rv0Var.W(3, hdVar, new gu0(strArr, i2, nv0Var, pv0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                hd hdVar2 = (hd) obj4;
                Context context = (Context) obj;
                kqb kqbVar = (kqb) obj2;
                ed5 ed5Var = (ed5) obj3;
                boolean z3 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z3) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    ce7.s1(i3).j4(updates.users, false);
                    ce7.s1(i3).c4(updates.chats, false);
                    ArrayList z0 = ce7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    int i4 = 0;
                    TLRPC.GroupCall groupCall = null;
                    while (i4 < size) {
                        Object obj6 = z0.get(i4);
                        i4++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    hdVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        k91.k0(context, i3, tL_inputGroupCall, groupCall.invite_link, kqbVar, true, true);
                        gl.d3(ed5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    ce7.s1(i3).j4(groupcall.users, false);
                    ce7.s1(i3).c4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(exportgroupcallinvite, new qt(hdVar2, context, i3, exportgroupcallinvite, kqbVar, ed5Var));
                    break;
                } else {
                    hdVar2.dismiss();
                    gl.d3(ed5Var);
                    break;
                }
                break;
            case 5:
                dd2 dd2Var = (dd2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                ps0 ps0Var = (ps0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = dd2Var.n;
                ArrayList arrayList2 = dd2Var.e;
                if (dd2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        ce7.s1(dd2Var.C.a).j4(groupparticipants.users, false);
                        ce7.s1(dd2Var.C.a).c4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long B1 = y57.B1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) dd2Var.d.f(B1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                dd2Var.o(groupCallParticipant2, false);
                            }
                            dd2Var.d.k(B1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            dd2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(B1))) {
                                Long valueOf = Long.valueOf(B1);
                                hashSet2.remove(valueOf);
                                dd2Var.j.remove(valueOf);
                            }
                        }
                        if (dd2Var.b.participants_count < dd2Var.d.m()) {
                            dd2Var.b.participants_count = dd2Var.d.m();
                        }
                        dd2Var.B();
                        ep7.f(dd2Var.C.a).k(ep7.w2, Long.valueOf(dd2Var.c), Long.valueOf(dd2Var.b.id), Boolean.FALSE);
                        if (ps0Var != null) {
                            ((VoIPService) ps0Var.c).lambda$createGroupInstance$73(ps0Var.b, (int[]) ps0Var.d, arrayList);
                        } else {
                            dd2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                w07 w07Var = (w07) obj5;
                uba ubaVar = (uba) obj;
                String str = ubaVar.b;
                cz6 cz6Var = (cz6) obj3;
                int i6 = this.b;
                fl5 fl5Var = (fl5) obj2;
                vy6 vy6Var = w07Var.b;
                by6 M = vy6Var.M((IBinder) obj4);
                if (M != null && vy6Var.Y(M)) {
                    try {
                        kn2 c = kn2.c(ubaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            bid.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            w07.W(cz6Var, M, i6, new tca(-6));
                            break;
                        } else {
                            uba ubaVar2 = c.a;
                            if (ubaVar2 != null) {
                                yye.p(ubaVar2.a == 40010);
                                w07Var.d(fl5Var, i6, null, 40010, new k07(new o07(c), b4));
                                break;
                            } else {
                                cz6Var.t();
                                qi8 qi8Var = cz6Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!qi8Var.s()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        w07Var.Q(M, i6);
                                    } else if (i7 == 31) {
                                        obj7.getClass();
                                        w07Var.S(M, i6, 31, new k07(new wn6(new gn6((ju6) obj7, (byte) 8), new l07((byte) 0), b2), b4));
                                    } else {
                                        w07Var.S(M, i6, i7, w07.X(new o07(c)));
                                    }
                                    vy6Var.F(M);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                vy6Var.F(M);
                            }
                        }
                    } catch (RuntimeException e2) {
                        bid.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        w07.W(cz6Var, M, i6, new tca(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                ns7 ns7Var = (ns7) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    ns7Var.run();
                    break;
                } else {
                    ps7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new s45(strArr2, ns7Var, (byte) 12), true, new jc((byte) 10), eVar.getResourceProvider());
                    break;
                }
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                et1 et1Var = (et1) obj3;
                vl5 vl5Var = (vl5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    ce7.s1(i).j4(tL_photos_photo.users, false);
                    TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(pdc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = tc4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = tc4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x != null && photoSize != null && photoSize.location != null) {
                            tc4.H(i);
                            File K = tc4.K(x, null, true, true);
                            tc4.H(i);
                            tc4.K(photoSize.location, null, true, true).renameTo(K);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String l = ck9.l(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            ho5.z().O(l, ck9.l(sb2, x.location.local_id, "@50_50"), io5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            tc4.H(i);
                            File K2 = tc4.K(x2, null, true, true);
                            tc4.H(i);
                            tc4.K(photoSize2.location, null, true, true).renameTo(K2);
                        }
                        tb8.a(tL_photos_photo.photo, X1, false);
                        pdc.h(i).v(X1);
                        pdc.h(i).u(true);
                        et1Var.run();
                        e31.b0(vl5Var.getLastFragment()).V(Collections.singletonList(X1), gl.T2(sc6.M0(2131754204, null)), gl.O2(sc6.M0(2131754205, null), -1, 0, new vf7(i, vl5Var, (byte) 6), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                wk8 wk8Var = (wk8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                sk8 sk8Var = wk8Var.m1;
                ArrayList arrayList4 = wk8Var.w1;
                qk8 qk8Var = wk8Var.l1;
                ArrayList arrayList5 = wk8Var.z1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    ce7.s1(wk8Var.a).j4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new vk8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z4 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            vk8 vk8Var = (vk8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    vk8 vk8Var2 = (vk8) arrayList4.get(i9);
                                    if (Arrays.equals(vk8Var.d, vk8Var2.d)) {
                                        vk8Var2.c = vk8Var.c;
                                        if (vk8Var2.a != vk8Var.a || vk8Var2.b.size() != vk8Var.b.size()) {
                                            z4 = true;
                                        }
                                        vk8Var2.a = vk8Var.a;
                                        vk8Var2.b = vk8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        wk8Var.F1 = false;
                        if (qk8Var != null) {
                            if (wk8Var.B0 != 0 || wk8Var.H != null || z4) {
                                if (z4) {
                                    wk8Var.G0();
                                }
                                sk8Var.X(false);
                                break;
                            } else {
                                int childCount = qk8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = qk8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View G = qk8Var.G(childAt);
                                        na9 U = G == null ? null : qk8Var.U(G);
                                        if (U != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            sk8Var.y(U);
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
                                wk8Var.F1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    wk8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                bnd bndVar = (bnd) obj3;
                yn8 yn8Var = (yn8) obj2;
                if (((gi0) obj5).a == 0) {
                    bw1 bw1Var = new bw1(eVar2, (byte) 5);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !pdc.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (bndVar != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new kh(i11, bw1Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    di0.h().c("telegram_premium", new gw(bw1Var, b3));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (bndVar != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new qt(eVar2, tL_inputStorePaymentPremiumSubscription2, yn8Var, bndVar, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                nx0[] nx0VarArr = (nx0[]) obj;
                kqb kqbVar2 = (kqb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((d51) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new e31(nx0VarArr[0].F, kqbVar2).t(sc6.M0(2131743526, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        wza.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new zec() { // from class: yza
                            @Override // zec
                            public final void a(Object obj8, Object obj9) {
                                Long l2 = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l2.longValue() == 0) {
                                    return;
                                }
                                gl.d3(new sb2((Object) l2, i, j, (byte) 6));
                            }
                        });
                        break;
                    }
                } else {
                    new e31(nx0VarArr[0].F, kqbVar2).t(sc6.M0(2131748659, null), null).k(false);
                    break;
                }
            default:
                ((jab) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ se(jab jabVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = jabVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ se(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
        this.h = tLObject;
    }

    public /* synthetic */ se(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ se(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ se(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ se(TLObject tLObject, int i, hd hdVar, Context context, kqb kqbVar, ed5 ed5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = hdVar;
        this.e = context;
        this.h = kqbVar;
        this.f = ed5Var;
    }
}
