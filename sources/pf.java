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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ pf(f71 f71Var, TLObject tLObject, jz0[] jz0VarArr, f6c f6cVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = f71Var;
        this.d = tLObject;
        this.e = jz0VarArr;
        this.h = f6cVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0405  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 6;
        final int i = this.b;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new wia((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new ce(i, (jr7) obj3, b2), (f6c) obj2).show();
                break;
            case 1:
                bu5 bu5Var = (bu5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                dv dvVar = (dv) obj2;
                bu5Var.r = false;
                if (!((dy) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            dvVar.a(4, false);
                            break;
                        } else {
                            ep7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                            ep7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                            sr7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            bu5Var.n = chat;
                            if (!chat.left || chat.kicked) {
                                dvVar.a(4, false);
                                break;
                            } else {
                                dvVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        dvVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((sf0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (a36) obj3, this.b, (nee[]) obj2);
                break;
            case 3:
                nx0 nx0Var = (nx0) obj5;
                ix0 ix0Var = (ix0) obj;
                kx0 kx0Var = (kx0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z3 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        nx0.t(i2, ix0Var, kx0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    nx0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nx0Var.getContext());
                    String M0 = on6.M0(2131752873, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131752874, null);
                    alertDialog$Builder.j(on6.M0(2131752884, null), new n(nx0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(on6.M0(2131752879, null), new pn0((byte) 9));
                    nx0Var.W(3, eeVar, new dw0(strArr, i2, ix0Var, kx0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                ee eeVar2 = (ee) obj4;
                Context context = (Context) obj;
                f6c f6cVar = (f6c) obj2;
                mn5 mn5Var = (mn5) obj3;
                boolean z4 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z4) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    ep7.s1(i3).k4(updates.users, false);
                    ep7.s1(i3).d4(updates.chats, false);
                    ArrayList z0 = ep7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj6 = z0.get(i4);
                        i4++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    eeVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        nb1.t0(context, i3, tL_inputGroupCall, groupCall.invite_link, f6cVar, true, true);
                        cm.f3(mn5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    ep7.s1(i3).k4(groupcall.users, false);
                    ep7.s1(i3).d4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(exportgroupcallinvite, new qu(eeVar2, context, i3, exportgroupcallinvite, f6cVar, mn5Var));
                    break;
                } else {
                    eeVar2.dismiss();
                    cm.f3(mn5Var);
                    break;
                }
                break;
            case 5:
                bg2 bg2Var = (bg2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                mu0 mu0Var = (mu0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = bg2Var.n;
                ArrayList arrayList2 = bg2Var.e;
                if (bg2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        ep7.s1(bg2Var.C.a).k4(groupparticipants.users, false);
                        ep7.s1(bg2Var.C.a).d4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long C1 = ug7.C1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) bg2Var.d.f(C1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                bg2Var.o(groupCallParticipant2, false);
                            }
                            bg2Var.d.k(C1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            bg2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(C1))) {
                                Long valueOf = Long.valueOf(C1);
                                hashSet2.remove(valueOf);
                                bg2Var.j.remove(valueOf);
                            }
                        }
                        if (bg2Var.b.participants_count < bg2Var.d.m()) {
                            bg2Var.b.participants_count = bg2Var.d.m();
                        }
                        bg2Var.B();
                        v18.f(bg2Var.C.a).k(v18.x2, Long.valueOf(bg2Var.c), Long.valueOf(bg2Var.b.id), Boolean.FALSE);
                        if (mu0Var != null) {
                            ((VoIPService) mu0Var.c).lambda$createGroupInstance$73(mu0Var.b, (int[]) mu0Var.d, arrayList);
                        } else {
                            bg2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                pb7 pb7Var = (pb7) obj5;
                mqa mqaVar = (mqa) obj;
                String str = mqaVar.b;
                w97 w97Var = (w97) obj3;
                int i6 = this.b;
                kv5 kv5Var = (kv5) obj2;
                p97 p97Var = pb7Var.b;
                v87 Q = p97Var.Q((IBinder) obj4);
                if (Q != null && p97Var.b0(Q)) {
                    try {
                        rq2 c = rq2.c(mqaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            v0e.g("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            pb7.W(w97Var, Q, i6, new lra(-6));
                            break;
                        } else {
                            mqa mqaVar2 = c.a;
                            if (mqaVar2 != null) {
                                nif.q(mqaVar2.a == 40010);
                                pb7Var.d(kv5Var, i6, null, 40010, new eb7(new hb7(c), (byte) 1));
                                break;
                            } else {
                                w97Var.t();
                                cw8 cw8Var = w97Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!cw8Var.s()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        pb7Var.Q(Q, i6);
                                    } else if (i7 == 31) {
                                        obj7.getClass();
                                        pb7Var.S(Q, i6, 31, new eb7(new mt6(new vw6((g57) obj7, (byte) 9), new bb7((byte) 15), b3), (byte) 1));
                                    } else {
                                        pb7Var.S(Q, i6, i7, pb7.X(new hb7(c)));
                                    }
                                    p97Var.D(Q);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                p97Var.D(Q);
                            }
                        }
                    } catch (RuntimeException e2) {
                        v0e.h("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        pb7.W(w97Var, Q, i6, new lra(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                c58 c58Var = (c58) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    c58Var.run();
                    break;
                } else {
                    e58.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new cd5(strArr2, c58Var, (byte) 15), true, new vc((byte) 10), eVar.getResourceProvider());
                    break;
                }
                break;
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                av1 av1Var = (av1) obj3;
                aw5 aw5Var = (aw5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    ep7.s1(i).k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(ztc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = kj4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = kj4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x == null || photoSize == null || photoSize.location == null) {
                            z2 = true;
                        } else {
                            kj4.H(i);
                            File L = kj4.L(x, null, true, true);
                            kj4.H(i);
                            kj4.L(photoSize.location, null, true, true).renameTo(L);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String h = cyb.h(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            String h2 = cyb.h(sb2, x.location.local_id, "@50_50");
                            z2 = true;
                            py5.z().P(h, h2, qy5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            kj4.H(i);
                            File L2 = kj4.L(x2, null, z2, z2);
                            kj4.H(i);
                            kj4.L(photoSize2.location, null, z2, z2).renameTo(L2);
                        }
                        cp8.a(tL_photos_photo.photo, X1, false);
                        ztc.h(i).v(X1);
                        ztc.h(i).u(z2);
                        av1Var.run();
                        d51.b0(aw5Var.getLastFragment()).V(Collections.singletonList(X1), cm.V2(on6.M0(2131754204, null)), cm.Q2(on6.M0(2131754205, null), -1, 0, new do7(i, aw5Var, (byte) 9), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                jy8 jy8Var = (jy8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                fy8 fy8Var = jy8Var.l1;
                ArrayList arrayList4 = jy8Var.v1;
                dy8 dy8Var = jy8Var.k1;
                ArrayList arrayList5 = jy8Var.y1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    ep7.s1(jy8Var.a).k4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new iy8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            iy8 iy8Var = (iy8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    iy8 iy8Var2 = (iy8) arrayList4.get(i9);
                                    if (Arrays.equals(iy8Var.d, iy8Var2.d)) {
                                        iy8Var2.c = iy8Var.c;
                                        if (iy8Var2.a != iy8Var.a || iy8Var2.b.size() != iy8Var.b.size()) {
                                            z5 = true;
                                        }
                                        iy8Var2.a = iy8Var.a;
                                        iy8Var2.b = iy8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        jy8Var.E1 = false;
                        if (dy8Var != null) {
                            if (jy8Var.C0 != 0 || jy8Var.J != null || z5) {
                                if (z5) {
                                    jy8Var.A0();
                                }
                                fy8Var.X(false);
                                break;
                            } else {
                                int childCount = dy8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = dy8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View I = dy8Var.I(childAt);
                                        co9 W = I == null ? null : dy8Var.W(I);
                                        if (W != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.H = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            fy8Var.y(W);
                                            pollVotesAlert$UserCell.H = null;
                                        }
                                    }
                                }
                                if (!arrayList6.isEmpty()) {
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(arrayList6);
                                    animatorSet.setDuration(180L);
                                    animatorSet.start();
                                }
                                jy8Var.E1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    jy8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                p5e p5eVar = (p5e) obj3;
                k19 k19Var = (k19) obj2;
                if (((bk0) obj5).a == 0) {
                    sh0 sh0Var = new sh0(eVar2, b3);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !ztc.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (p5eVar != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new gi(i11, sh0Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    yj0.h().c("telegram_premium", new fx(sh0Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (p5eVar != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new qu(eVar2, tL_inputStorePaymentPremiumSubscription2, k19Var, p5eVar, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                jz0[] jz0VarArr = (jz0[]) obj;
                f6c f6cVar2 = (f6c) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((f71) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new d51(jz0VarArr[0].H, f6cVar2).t(on6.M0(2131743401, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        afb.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new rvc() { // from class: cfb
                            @Override // rvc
                            public final void a(Object obj8, Object obj9) {
                                Long l = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l.longValue() == 0) {
                                    return;
                                }
                                cm.f3(new k02((Object) l, i, j, (byte) 7));
                            }
                        });
                        break;
                    }
                } else {
                    new d51(jz0VarArr[0].H, f6cVar2).t(on6.M0(2131748595, null), null).k(false);
                    break;
                }
            default:
                ((spb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ pf(spb spbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = spbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ pf(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
        this.h = tLObject;
    }

    public /* synthetic */ pf(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ pf(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ pf(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ pf(TLObject tLObject, int i, ee eeVar, Context context, f6c f6cVar, mn5 mn5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = eeVar;
        this.e = context;
        this.h = f6cVar;
        this.f = mn5Var;
    }
}
