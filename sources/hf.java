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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ hf(g61 g61Var, TLObject tLObject, qy0[] qy0VarArr, nvb nvbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = g61Var;
        this.d = tLObject;
        this.e = qy0VarArr;
        this.h = nvbVar;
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
                new f9a((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new ne(i, obj3, (byte) 1), (nvb) obj2).show();
                break;
            case 1:
                gn5 gn5Var = (gn5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                wu wuVar = (wu) obj2;
                gn5Var.r = false;
                if (!((vx) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            wuVar.a(4, false);
                            break;
                        } else {
                            qh7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                            qh7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                            gk7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            gn5Var.n = chat;
                            if (!chat.left || chat.kicked) {
                                wuVar.a(4, false);
                                break;
                            } else {
                                wuVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        wuVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((bf0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (uv5) obj3, this.b, (d1e[]) obj2);
                break;
            case 3:
                uw0 uw0Var = (uw0) obj5;
                qw0 qw0Var = (qw0) obj;
                sw0 sw0Var = (sw0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z3 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        uw0.t(i2, qw0Var, sw0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    uw0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uw0Var.getContext());
                    String M0 = fg6.M0(2131752872, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131752873, null);
                    alertDialog$Builder.j(fg6.M0(2131752883, null), new o(uw0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(fg6.M0(2131752878, null), new un0((byte) 7));
                    uw0Var.W(3, wdVar, new kv0(strArr, i2, qw0Var, sw0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                wd wdVar2 = (wd) obj4;
                Context context = (Context) obj;
                nvb nvbVar = (nvb) obj2;
                pg5 pg5Var = (pg5) obj3;
                boolean z4 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z4) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    qh7.s1(i3).k4(updates.users, false);
                    qh7.s1(i3).d4(updates.chats, false);
                    ArrayList z0 = qh7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj6 = z0.get(i4);
                        i4++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    wdVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        oa1.m0(context, i3, tL_inputGroupCall, groupCall.invite_link, nvbVar, true, true);
                        ul.e3(pg5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    qh7.s1(i3).k4(groupcall.users, false);
                    qh7.s1(i3).d4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(exportgroupcallinvite, new iu(wdVar2, context, i3, exportgroupcallinvite, nvbVar, pg5Var));
                    break;
                } else {
                    wdVar2.dismiss();
                    ul.e3(pg5Var);
                    break;
                }
                break;
            case 5:
                qe2 qe2Var = (qe2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                tt0 tt0Var = (tt0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = qe2Var.n;
                ArrayList arrayList2 = qe2Var.e;
                if (qe2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        qh7.s1(qe2Var.C.a).k4(groupparticipants.users, false);
                        qh7.s1(qe2Var.C.a).d4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long C1 = k97.C1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) qe2Var.d.f(C1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                qe2Var.o(groupCallParticipant2, false);
                            }
                            qe2Var.d.k(C1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            qe2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(C1))) {
                                Long valueOf = Long.valueOf(C1);
                                hashSet2.remove(valueOf);
                                qe2Var.j.remove(valueOf);
                            }
                        }
                        if (qe2Var.b.participants_count < qe2Var.d.m()) {
                            qe2Var.b.participants_count = qe2Var.d.m();
                        }
                        qe2Var.B();
                        yt7.f(qe2Var.C.a).k(yt7.x2, Long.valueOf(qe2Var.c), Long.valueOf(qe2Var.b.id), Boolean.FALSE);
                        if (tt0Var != null) {
                            ((VoIPService) tt0Var.c).lambda$createGroupInstance$73(tt0Var.b, (int[]) tt0Var.d, arrayList);
                        } else {
                            qe2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                g47 g47Var = (g47) obj5;
                mga mgaVar = (mga) obj;
                String str = mgaVar.b;
                m27 m27Var = (m27) obj3;
                int i6 = this.b;
                po5 po5Var = (po5) obj2;
                f27 f27Var = g47Var.b;
                l17 N = f27Var.N((IBinder) obj4);
                if (N != null && f27Var.Y(N)) {
                    try {
                        wo2 c = wo2.c(mgaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            vnd.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            g47.W(m27Var, N, i6, new lha(-6));
                            break;
                        } else {
                            mga mgaVar2 = c.a;
                            if (mgaVar2 != null) {
                                u4f.p(mgaVar2.a == 40010);
                                g47Var.d(po5Var, i6, null, 40010, new v37(new y37(c), (byte) 1));
                                break;
                            } else {
                                m27Var.t();
                                in8 in8Var = m27Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!in8Var.s()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        g47Var.Q(N, i6);
                                    } else if (i7 == 31) {
                                        obj7.getClass();
                                        g47Var.S(N, i6, 31, new v37(new ir6(new sq6((tx6) obj7, (byte) 8), new s37((byte) 10), b2), (byte) 1));
                                    } else {
                                        g47Var.S(N, i6, i7, g47.X(new y37(c)));
                                    }
                                    f27Var.G(N);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                f27Var.G(N);
                            }
                        }
                    } catch (RuntimeException e2) {
                        vnd.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        g47.W(m27Var, N, i6, new lha(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                gx7 gx7Var = (gx7) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    gx7Var.run();
                    break;
                } else {
                    ix7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new j75(strArr2, gx7Var, (byte) 13), true, new uc((byte) 10), eVar.getResourceProvider());
                    break;
                }
                break;
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                iu1 iu1Var = (iu1) obj3;
                fp5 fp5Var = (fp5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    qh7.s1(i).k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(uic.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = df4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = df4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x == null || photoSize == null || photoSize.location == null) {
                            z2 = true;
                        } else {
                            df4.H(i);
                            File L = df4.L(x, null, true, true);
                            df4.H(i);
                            df4.L(photoSize.location, null, true, true).renameTo(L);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String l = to9.l(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            String l2 = to9.l(sb2, x.location.local_id, "@50_50");
                            z2 = true;
                            rr5.z().P(l, l2, sr5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            df4.H(i);
                            File L2 = df4.L(x2, null, z2, z2);
                            df4.H(i);
                            df4.L(photoSize2.location, null, z2, z2).renameTo(L2);
                        }
                        jg8.a(tL_photos_photo.photo, X1, false);
                        uic.h(i).v(X1);
                        uic.h(i).u(z2);
                        iu1Var.run();
                        h41.b0(fp5Var.getLastFragment()).V(Collections.singletonList(X1), ul.U2(fg6.M0(2131754204, null)), ul.P2(fg6.M0(2131754205, null), -1, 0, new ej7(i, fp5Var, (byte) 8), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                rp8 rp8Var = (rp8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                np8 np8Var = rp8Var.i1;
                ArrayList arrayList4 = rp8Var.s1;
                lp8 lp8Var = rp8Var.h1;
                ArrayList arrayList5 = rp8Var.v1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    qh7.s1(rp8Var.a).k4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new qp8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            qp8 qp8Var = (qp8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    qp8 qp8Var2 = (qp8) arrayList4.get(i9);
                                    if (Arrays.equals(qp8Var.d, qp8Var2.d)) {
                                        qp8Var2.c = qp8Var.c;
                                        if (qp8Var2.a != qp8Var.a || qp8Var2.b.size() != qp8Var.b.size()) {
                                            z5 = true;
                                        }
                                        qp8Var2.a = qp8Var.a;
                                        qp8Var2.b = qp8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        rp8Var.B1 = false;
                        if (lp8Var != null) {
                            if (rp8Var.z0 != 0 || rp8Var.G != null || z5) {
                                if (z5) {
                                    rp8Var.A0();
                                }
                                np8Var.X(false);
                                break;
                            } else {
                                int childCount = lp8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = lp8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View G = lp8Var.G(childAt);
                                        ef9 U = G == null ? null : lp8Var.U(G);
                                        if (U != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            np8Var.y(U);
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
                                rp8Var.B1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    rp8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                ij0 ij0Var = (ij0) obj3;
                qs8 qs8Var = (qs8) obj2;
                if (((kj0) obj5).a == 0) {
                    fx1 fx1Var = new fx1(eVar2, (byte) 5);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !uic.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (ij0Var != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new zh(i11, fx1Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    gj0.h().c("telegram_premium", new yw(fx1Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (ij0Var != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new iu(eVar2, tL_inputStorePaymentPremiumSubscription2, qs8Var, ij0Var, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                qy0[] qy0VarArr = (qy0[]) obj;
                nvb nvbVar2 = (nvb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((g61) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new h41(qy0VarArr[0].E, nvbVar2).t(fg6.M0(2131743476, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        x4b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new fkc() { // from class: z4b
                            @Override // fkc
                            public final void a(Object obj8, Object obj9) {
                                Long l3 = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l3.longValue() == 0) {
                                    return;
                                }
                                ul.e3(new dd2((Object) l3, i, j, (byte) 7));
                            }
                        });
                        break;
                    }
                } else {
                    new h41(qy0VarArr[0].E, nvbVar2).t(fg6.M0(2131748657, null), null).k(false);
                    break;
                }
            default:
                ((mfb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ hf(mfb mfbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = mfbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ hf(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
        this.h = tLObject;
    }

    public /* synthetic */ hf(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ hf(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ hf(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ hf(TLObject tLObject, int i, wd wdVar, Context context, nvb nvbVar, pg5 pg5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = wdVar;
        this.e = context;
        this.h = nvbVar;
        this.f = pg5Var;
    }
}
