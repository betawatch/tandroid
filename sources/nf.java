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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ nf(l61 l61Var, TLObject tLObject, vy0[] vy0VarArr, ewb ewbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = l61Var;
        this.d = tLObject;
        this.e = vy0VarArr;
        this.h = ewbVar;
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
                new s9a((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new ae(i, (qk7) obj3, b2), (ewb) obj2).show();
                break;
            case 1:
                jo5 jo5Var = (jo5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                av avVar = (av) obj2;
                jo5Var.r = false;
                if (!((zx) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            avVar.a(4, false);
                            break;
                        } else {
                            li7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                            li7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                            zk7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            jo5Var.n = chat;
                            if (!chat.left || chat.kicked) {
                                avVar.a(4, false);
                                break;
                            } else {
                                avVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        avVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((gf0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (ww5) obj3, this.b, (p1e[]) obj2);
                break;
            case 3:
                zw0 zw0Var = (zw0) obj5;
                uw0 uw0Var = (uw0) obj;
                ww0 ww0Var = (ww0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z3 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        zw0.t(i2, uw0Var, ww0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    zw0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zw0Var.getContext());
                    String M0 = jh6.M0(2131752873, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = jh6.M0(2131752874, null);
                    alertDialog$Builder.j(jh6.M0(2131752884, null), new o(zw0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(jh6.M0(2131752879, null), new ao0((byte) 7));
                    zw0Var.W(3, ceVar, new pv0(strArr, i2, uw0Var, ww0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                ce ceVar2 = (ce) obj4;
                Context context = (Context) obj;
                ewb ewbVar = (ewb) obj2;
                th5 th5Var = (th5) obj3;
                boolean z4 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z4) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    li7.s1(i3).k4(updates.users, false);
                    li7.s1(i3).d4(updates.chats, false);
                    ArrayList z0 = li7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj6 = z0.get(i4);
                        i4++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj6).call;
                    }
                    ceVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        ta1.n0(context, i3, tL_inputGroupCall, groupCall.invite_link, ewbVar, true, true);
                        am.f3(th5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    li7.s1(i3).k4(groupcall.users, false);
                    li7.s1(i3).d4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(exportgroupcallinvite, new nu(ceVar2, context, i3, exportgroupcallinvite, ewbVar, th5Var));
                    break;
                } else {
                    ceVar2.dismiss();
                    am.f3(th5Var);
                    break;
                }
                break;
            case 5:
                te2 te2Var = (te2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                yt0 yt0Var = (yt0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = te2Var.n;
                ArrayList arrayList2 = te2Var.e;
                if (te2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        li7.s1(te2Var.C.a).k4(groupparticipants.users, false);
                        li7.s1(te2Var.C.a).d4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long C1 = ca7.C1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) te2Var.d.f(C1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                te2Var.o(groupCallParticipant2, false);
                            }
                            te2Var.d.k(C1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            te2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(C1))) {
                                Long valueOf = Long.valueOf(C1);
                                hashSet2.remove(valueOf);
                                te2Var.j.remove(valueOf);
                            }
                        }
                        if (te2Var.b.participants_count < te2Var.d.m()) {
                            te2Var.b.participants_count = te2Var.d.m();
                        }
                        te2Var.B();
                        ru7.f(te2Var.C.a).k(ru7.x2, Long.valueOf(te2Var.c), Long.valueOf(te2Var.b.id), Boolean.FALSE);
                        if (yt0Var != null) {
                            ((VoIPService) yt0Var.c).lambda$createGroupInstance$73(yt0Var.b, (int[]) yt0Var.d, arrayList);
                        } else {
                            te2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                y47 y47Var = (y47) obj5;
                zga zgaVar = (zga) obj;
                String str = zgaVar.b;
                e37 e37Var = (e37) obj3;
                int i6 = this.b;
                sp5 sp5Var = (sp5) obj2;
                x27 x27Var = y47Var.b;
                d27 N = x27Var.N((IBinder) obj4);
                if (N != null && x27Var.X(N)) {
                    try {
                        bp2 c = bp2.c(zgaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            hod.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            y47.W(e37Var, N, i6, new yha(-6));
                            break;
                        } else {
                            zga zgaVar2 = c.a;
                            if (zgaVar2 != null) {
                                g5f.p(zgaVar2.a == 40010);
                                y47Var.d(sp5Var, i6, null, 40010, new n47(new q47(c), (byte) 1));
                                break;
                            } else {
                                e37Var.t();
                                fo8 fo8Var = e37Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!fo8Var.s()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        y47Var.Q(N, i6);
                                    } else if (i7 == 31) {
                                        obj7.getClass();
                                        y47Var.S(N, i6, 31, new n47(new ms6(new cp6((my6) obj7, (byte) 9), new k47((byte) 10), b3), (byte) 1));
                                    } else {
                                        y47Var.S(N, i6, i7, y47.X(new q47(c)));
                                    }
                                    x27Var.G(N);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                x27Var.G(N);
                            }
                        }
                    } catch (RuntimeException e2) {
                        hod.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        y47.W(e37Var, N, i6, new yha(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                yx7 yx7Var = (yx7) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    yx7Var.run();
                    break;
                } else {
                    ay7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new t75(strArr2, yx7Var, (byte) 15), true, new uc((byte) 10), eVar.getResourceProvider());
                    break;
                }
                break;
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                ju1 ju1Var = (ju1) obj3;
                iq5 iq5Var = (iq5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    li7.s1(i).k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(djc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = gf4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = gf4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x == null || photoSize == null || photoSize.location == null) {
                            z2 = true;
                        } else {
                            gf4.H(i);
                            File L = gf4.L(x, null, true, true);
                            gf4.H(i);
                            gf4.L(photoSize.location, null, true, true).renameTo(L);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String l = gp9.l(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            String l2 = gp9.l(sb2, x.location.local_id, "@50_50");
                            z2 = true;
                            us5.z().P(l, l2, vs5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            gf4.H(i);
                            File L2 = gf4.L(x2, null, z2, z2);
                            gf4.H(i);
                            gf4.L(photoSize2.location, null, z2, z2).renameTo(L2);
                        }
                        fh8.a(tL_photos_photo.photo, X1, false);
                        djc.h(i).v(X1);
                        djc.h(i).u(z2);
                        ju1Var.run();
                        m41.b0(iq5Var.getLastFragment()).V(Collections.singletonList(X1), am.V2(jh6.M0(2131754204, null)), am.Q2(jh6.M0(2131754205, null), -1, 0, new jh7(i, iq5Var, (byte) 9), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                mq8 mq8Var = (mq8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                iq8 iq8Var = mq8Var.i1;
                ArrayList arrayList4 = mq8Var.s1;
                gq8 gq8Var = mq8Var.h1;
                ArrayList arrayList5 = mq8Var.v1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    li7.s1(mq8Var.a).k4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new lq8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            lq8 lq8Var = (lq8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    lq8 lq8Var2 = (lq8) arrayList4.get(i9);
                                    if (Arrays.equals(lq8Var.d, lq8Var2.d)) {
                                        lq8Var2.c = lq8Var.c;
                                        if (lq8Var2.a != lq8Var.a || lq8Var2.b.size() != lq8Var.b.size()) {
                                            z5 = true;
                                        }
                                        lq8Var2.a = lq8Var.a;
                                        lq8Var2.b = lq8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        mq8Var.B1 = false;
                        if (gq8Var != null) {
                            if (mq8Var.z0 != 0 || mq8Var.G != null || z5) {
                                if (z5) {
                                    mq8Var.A0();
                                }
                                iq8Var.X(false);
                                break;
                            } else {
                                int childCount = gq8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = gq8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View G = gq8Var.G(childAt);
                                        zf9 U = G == null ? null : gq8Var.U(G);
                                        if (U != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            iq8Var.y(U);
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
                                mq8Var.B1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    mq8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                oj0 oj0Var = (oj0) obj3;
                lt8 lt8Var = (lt8) obj2;
                if (((qj0) obj5).a == 0) {
                    hh0 hh0Var = new hh0(eVar2, (byte) 6);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !djc.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (oj0Var != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new ei(i11, hh0Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    mj0.h().c("telegram_premium", new cx(hh0Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (oj0Var != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new nu(eVar2, tL_inputStorePaymentPremiumSubscription2, lt8Var, oj0Var, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                vy0[] vy0VarArr = (vy0[]) obj;
                ewb ewbVar2 = (ewb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((l61) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new m41(vy0VarArr[0].E, ewbVar2).t(jh6.M0(2131743453, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        o5b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new qkc() { // from class: q5b
                            @Override // qkc
                            public final void a(Object obj8, Object obj9) {
                                Long l3 = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l3.longValue() == 0) {
                                    return;
                                }
                                am.f3(new gd2((Object) l3, i, j, (byte) 6));
                            }
                        });
                        break;
                    }
                } else {
                    new m41(vy0VarArr[0].E, ewbVar2).t(jh6.M0(2131748640, null), null).k(false);
                    break;
                }
            default:
                ((cgb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ nf(cgb cgbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = cgbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ nf(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
        this.h = tLObject;
    }

    public /* synthetic */ nf(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ nf(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ nf(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ nf(TLObject tLObject, int i, ce ceVar, Context context, ewb ewbVar, th5 th5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = ceVar;
        this.e = context;
        this.h = ewbVar;
        this.f = th5Var;
    }
}
