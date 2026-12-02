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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ se(o51 o51Var, TLObject tLObject, yx0[] yx0VarArr, atb atbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = o51Var;
        this.d = tLObject;
        this.e = yx0VarArr;
        this.h = atbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0403  */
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
                new x6a((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new yd(i, obj3, (byte) 1), (atb) obj2).show();
                break;
            case 1:
                xl5 xl5Var = (xl5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                du duVar = (du) obj2;
                xl5Var.r = false;
                if (!((cx) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        if (tL_contacts_resolvedPeer.chats.isEmpty()) {
                            duVar.a(4, false);
                            break;
                        } else {
                            fg7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                            fg7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
                            vi7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                            TLRPC.Chat chat = tL_contacts_resolvedPeer.chats.get(0);
                            xl5Var.n = chat;
                            if (!chat.left || chat.kicked) {
                                duVar.a(4, false);
                                break;
                            } else {
                                duVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        duVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((ie0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (lu5) obj3, this.b, (kyd[]) obj2);
                break;
            case 3:
                cw0 cw0Var = (cw0) obj5;
                yv0 yv0Var = (yv0) obj;
                aw0 aw0Var = (aw0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z3 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i2 = this.b;
                if (z3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        cw0.t(i2, yv0Var, aw0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    cw0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cw0Var.getContext());
                    String M0 = ue6.M0(2131752871, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(2131752872, null);
                    alertDialog$Builder.j(ue6.M0(2131752882, null), new o(cw0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(ue6.M0(2131752877, null), new cn0((byte) 7));
                    cw0Var.W(3, hdVar, new su0(strArr, i2, yv0Var, aw0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                hd hdVar2 = (hd) obj4;
                Context context = (Context) obj;
                atb atbVar = (atb) obj2;
                gf5 gf5Var = (gf5) obj3;
                boolean z4 = tLObject2 instanceof TLRPC.Updates;
                int i3 = this.b;
                if (z4) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    fg7.s1(i3).j4(updates.users, false);
                    fg7.s1(i3).c4(updates.chats, false);
                    ArrayList z0 = fg7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i4 = 0;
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
                        w91.m0(context, i3, tL_inputGroupCall, groupCall.invite_link, atbVar, true, true);
                        gl.d3(gf5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    fg7.s1(i3).j4(groupcall.users, false);
                    fg7.s1(i3).c4(groupcall.chats, false);
                    TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    exportgroupcallinvite.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i3).sendRequest(exportgroupcallinvite, new pt(hdVar2, context, i3, exportgroupcallinvite, atbVar, gf5Var));
                    break;
                } else {
                    hdVar2.dismiss();
                    gl.d3(gf5Var);
                    break;
                }
                break;
            case 5:
                yd2 yd2Var = (yd2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                bt0 bt0Var = (bt0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = yd2Var.n;
                ArrayList arrayList2 = yd2Var.e;
                if (yd2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        fg7.s1(yd2Var.C.a).j4(groupparticipants.users, false);
                        fg7.s1(yd2Var.C.a).c4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            long B1 = z77.B1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) yd2Var.d.f(B1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                yd2Var.o(groupCallParticipant2, false);
                            }
                            yd2Var.d.k(B1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            yd2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(B1))) {
                                Long valueOf = Long.valueOf(B1);
                                hashSet2.remove(valueOf);
                                yd2Var.j.remove(valueOf);
                            }
                        }
                        if (yd2Var.b.participants_count < yd2Var.d.m()) {
                            yd2Var.b.participants_count = yd2Var.d.m();
                        }
                        yd2Var.B();
                        or7.f(yd2Var.C.a).k(or7.v2, Long.valueOf(yd2Var.c), Long.valueOf(yd2Var.b.id), Boolean.FALSE);
                        if (bt0Var != null) {
                            ((VoIPService) bt0Var.c).lambda$createGroupInstance$73(bt0Var.b, (int[]) bt0Var.d, arrayList);
                        } else {
                            yd2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                v27 v27Var = (v27) obj5;
                fea feaVar = (fea) obj;
                String str = feaVar.b;
                b17 b17Var = (b17) obj3;
                int i6 = this.b;
                gn5 gn5Var = (gn5) obj2;
                u07 u07Var = v27Var.b;
                a07 O = u07Var.O((IBinder) obj4);
                if (O != null && u07Var.Y(O)) {
                    try {
                        eo2 c = eo2.c(feaVar);
                        Object obj7 = c.g;
                        int i7 = c.b;
                        if (!c.a()) {
                            bld.f("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            v27.W(b17Var, O, i6, new efa(-6));
                            break;
                        } else {
                            fea feaVar2 = c.a;
                            if (feaVar2 != null) {
                                y1f.p(feaVar2.a == 40010);
                                v27Var.d(gn5Var, i6, null, 40010, new k27(new n27(c), (byte) 1));
                                break;
                            } else {
                                b17Var.t();
                                el8 el8Var = b17Var.t;
                                if (i7 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!el8Var.s()) {
                                        z = true;
                                    }
                                    if (!z) {
                                        v27Var.Q(O, i6);
                                    } else if (i7 == 31) {
                                        obj7.getClass();
                                        v27Var.S(O, i6, 31, new k27(new wp6(new gp6((iw6) obj7, (byte) 8), new h27((byte) 10), b2), (byte) 1));
                                    } else {
                                        v27Var.S(O, i6, i7, v27.X(new n27(c)));
                                    }
                                    u07Var.G(O);
                                    break;
                                }
                                z = false;
                                if (!z) {
                                }
                                u07Var.G(O);
                            }
                        }
                    } catch (RuntimeException e2) {
                        bld.g("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        v27.W(b17Var, O, i6, new efa(-3));
                        return;
                    }
                }
                break;
            case 7:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                av7 av7Var = (av7) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    av7Var.run();
                    break;
                } else {
                    cv7.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new z55(strArr2, av7Var, (byte) 13), true, new jc((byte) 10), eVar.getResourceProvider());
                    break;
                }
                break;
            case 8:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                qt1 qt1Var = (qt1) obj3;
                wn5 wn5Var = (wn5) obj2;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    fg7.s1(i).j4(tL_photos_photo.users, false);
                    TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(dgc.h(i).n));
                    TLRPC.Photo photo = tL_photos_photo.photo;
                    if ((photo instanceof TLRPC.TL_photo) && X1 != null) {
                        TLRPC.PhotoSize x = ud4.x(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize x2 = ud4.x(tL_photos_photo.photo.sizes, 1000, false, null, false);
                        if (x == null || photoSize == null || photoSize.location == null) {
                            z2 = true;
                        } else {
                            ud4.H(i);
                            File L = ud4.L(x, null, true, true);
                            ud4.H(i);
                            ud4.L(photoSize.location, null, true, true).renameTo(L);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String k = nm9.k(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(x.location.volume_id);
                            sb2.append("_");
                            String k2 = nm9.k(sb2, x.location.local_id, "@50_50");
                            z2 = true;
                            hq5.z().O(k, k2, iq5.l(i, 1, X1));
                        }
                        if (x2 != null && photoSize2 != null && photoSize2.location != null) {
                            ud4.H(i);
                            File L2 = ud4.L(x2, null, z2, z2);
                            ud4.H(i);
                            ud4.L(photoSize2.location, null, z2, z2).renameTo(L2);
                        }
                        ee8.a(tL_photos_photo.photo, X1, false);
                        dgc.h(i).v(X1);
                        dgc.h(i).u(z2);
                        qt1Var.run();
                        p31.b0(wn5Var.getLastFragment()).V(Collections.singletonList(X1), gl.T2(ue6.M0(2131754204, null)), gl.O2(ue6.M0(2131754205, null), -1, 0, new xh7(i, wn5Var, (byte) 5), null), null).j();
                        break;
                    }
                }
                break;
            case 9:
                mn8 mn8Var = (mn8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                in8 in8Var = mn8Var.i1;
                ArrayList arrayList4 = mn8Var.s1;
                gn8 gn8Var = mn8Var.h1;
                ArrayList arrayList5 = mn8Var.v1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    fg7.s1(mn8Var.a).j4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new ln8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        boolean z5 = false;
                        for (int i8 = 0; i8 < size3; i8++) {
                            ln8 ln8Var = (ln8) arrayList3.get(i8);
                            int size4 = arrayList4.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    ln8 ln8Var2 = (ln8) arrayList4.get(i9);
                                    if (Arrays.equals(ln8Var.d, ln8Var2.d)) {
                                        ln8Var2.c = ln8Var.c;
                                        if (ln8Var2.a != ln8Var.a || ln8Var2.b.size() != ln8Var.b.size()) {
                                            z5 = true;
                                        }
                                        ln8Var2.a = ln8Var.a;
                                        ln8Var2.b = ln8Var.b;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                        mn8Var.B1 = false;
                        if (gn8Var != null) {
                            if (mn8Var.z0 != 0 || mn8Var.G != null || z5) {
                                if (z5) {
                                    mn8Var.A0();
                                }
                                in8Var.X(false);
                                break;
                            } else {
                                int childCount = gn8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i10 = 0; i10 < childCount; i10++) {
                                    View childAt = gn8Var.getChildAt(i10);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View G = gn8Var.G(childAt);
                                        zc9 U = G == null ? null : gn8Var.U(G);
                                        if (U != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.E = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            in8Var.y(U);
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
                                mn8Var.B1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    mn8Var.dismiss();
                    break;
                }
                break;
            case 10:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                pi0 pi0Var = (pi0) obj3;
                lq8 lq8Var = (lq8) obj2;
                if (((ri0) obj5).a == 0) {
                    nw1 nw1Var = new nw1(eVar2, b3);
                    int i11 = this.b;
                    if (list != null && !list.isEmpty() && !dgc.h(i11).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON;
                                tL_dataJSON.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (pi0Var != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i11).sendRequest(tL_payments_assignPlayMarketTransaction, new kh(i11, nw1Var, eVar2, tL_payments_assignPlayMarketTransaction), 66);
                                break;
                            }
                        }
                    }
                    ni0.h().c("telegram_premium", new fw(nw1Var, (byte) 12));
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (pi0Var != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i11).sendRequest(tL_payments_canPurchaseStore, new pt(eVar2, tL_inputStorePaymentPremiumSubscription2, lq8Var, pi0Var, i11, tL_payments_canPurchaseStore));
                    break;
                }
                break;
            case 11:
                TLObject tLObject6 = (TLObject) obj4;
                yx0[] yx0VarArr = (yx0[]) obj;
                atb atbVar2 = (atb) obj2;
                TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = (TLRPC.TL_messages_checkChatInvite) obj3;
                ((o51) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                    if (tL_starsSubscriptionPricing == null) {
                        new p31(yx0VarArr[0].E, atbVar2).t(ue6.M0(2131743521, null), null).k(false);
                        break;
                    } else {
                        final long j = tL_starsSubscriptionPricing.amount;
                        j2b.v(i, false).i0(tL_messages_checkChatInvite.hash, chatInvite, new ohc() { // from class: l2b
                            @Override // ohc
                            public final void a(Object obj8, Object obj9) {
                                Long l = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l.longValue() == 0) {
                                    return;
                                }
                                gl.d3(new mc2((Object) l, i, j, (byte) 6));
                            }
                        });
                        break;
                    }
                } else {
                    new p31(yx0VarArr[0].E, atbVar2).t(ue6.M0(2131748656, null), null).k(false);
                    break;
                }
            default:
                ((vcb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ se(vcb vcbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 12;
        this.c = vcbVar;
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

    public /* synthetic */ se(TLObject tLObject, int i, hd hdVar, Context context, atb atbVar, gf5 gf5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = hdVar;
        this.e = context;
        this.h = atbVar;
        this.f = gf5Var;
    }
}
