// default package

import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn7 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nn7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:195:0x0467, code lost:
    
        if (r0 <= 0) goto L163;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03af  */
    @Override // dyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList<TLRPC.Chat> arrayList;
        int i2;
        TLRPC.EmojiStatus emojiStatus;
        long j;
        int i3;
        jdb jdbVar;
        jdb jdbVar2;
        jdb jdbVar3;
        byte b = this.a;
        byte b2 = 10;
        b2 = 10;
        boolean z = true;
        int i4 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                pq7 pq7Var = (pq7) obj4;
                it2 it2Var = (it2) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ArrayList<TLRPC.Update> arrayList2 = updates.updates;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            TLRPC.Update update = arrayList2.get(i5);
                            i5++;
                            TLRPC.Update update2 = update;
                            if (update2 instanceof TL_update.TL_updateNewMessage) {
                                TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewMessage) update2).message.action;
                                if (messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                    i = 2;
                                } else if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                                    i = 1;
                                }
                            }
                        } else {
                            i = 0;
                        }
                    }
                    pq7Var.d4(updates, false);
                    cn.g3(new jk4(pq7Var, it2Var, i, b2));
                    break;
                } else if (it2Var != null) {
                    cn.g3(new fe7(it2Var, tL_error, (byte) 21));
                    break;
                }
                break;
            case 1:
                pq7 pq7Var2 = (pq7) obj4;
                hj2 hj2Var = (hj2) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                if (messages_chats != null) {
                    pq7Var2.h4(messages_chats.chats, false);
                    arrayList = messages_chats.chats;
                    pq7Var2.O4 = arrayList;
                } else {
                    arrayList = null;
                }
                hj2Var.a(arrayList);
                break;
            case 2:
                pq7 pq7Var3 = (pq7) obj4;
                vt2 vt2Var = (vt2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    pq7Var3.h4(peerLinkRequests.chats, false);
                    pq7Var3.o4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList3 = peerLinkRequests.requests;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList3.get(i6);
                        i6++;
                        long j2 = -km3.n(communityPeerRequest.peer);
                        if (pq7Var3.O0(j2) == null) {
                            pq7Var3.i3(0, j2, true);
                        }
                    }
                    vt2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    vt2Var.a(null, tL_error2);
                    break;
                }
            case 3:
                pq7 pq7Var4 = (pq7) obj4;
                tk3 tk3Var = (tk3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    pq7Var4.h4(participantJoinedChats.chats, false);
                    pq7Var4.o4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList4 = participantJoinedChats.creator_chat_ids;
                    int size3 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Long l = arrayList4.get(i7);
                        i7++;
                        long longValue = l.longValue();
                        if (pq7Var4.O0(longValue) == null) {
                            pq7Var4.i3(0, longValue, true);
                        }
                    }
                }
                tk3Var.a(participantJoinedChats, tL_error3);
                break;
            case 4:
                e18 e18Var = (e18) obj4;
                b08 b08Var = (b08) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i8 = e18Var.a;
                e18Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    e18Var.h = true;
                    break;
                } else {
                    pq7.v1(i8).o4(messages_sponsoredmessages.users, false);
                    pq7.v1(i8).h4(messages_sponsoredmessages.chats, false);
                    if (TLObject.hasFlag(messages_sponsoredmessages.flags, 1) && (i2 = messages_sponsoredmessages.posts_between) > 0) {
                        b2 = i2;
                    }
                    e18Var.f = b2;
                    if (!e18Var.i) {
                        e18Var.i = true;
                        int i9 = b2;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i9 = messages_sponsoredmessages.first_after_posts;
                        }
                        e18Var.e = Math.max(1, i9);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList5 = messages_sponsoredmessages.messages;
                    int size4 = arrayList5.size();
                    while (i4 < size4) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList5.get(i4);
                        i4++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            e18Var.c.add(new d18(tL_sponsoredMessage2));
                        }
                    }
                    b08Var.run();
                    break;
                }
                break;
            case 5:
                ((boolean[]) obj4)[0] = true;
                ((i01) obj3).dismiss();
                break;
            case 6:
                g78 g78Var = (g78) obj4;
                e eVar = (e) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    pq7.v1(g78Var.c).d4(updates2, false);
                }
                if (tL_error4 != null) {
                    cn.g3(new d28(eVar, tL_error4, (byte) 12));
                    break;
                }
                break;
            case 7:
                xd8 xd8Var = (xd8) obj4;
                jb4 jb4Var = (jb4) obj3;
                ((dr6) jb4Var).r(xd8Var.l1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                xd8Var.U(jb4Var);
                break;
            case 8:
                dyc dycVar = (dyc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ((ef) obj4).dismiss();
                if (tL_error5 != null) {
                    dycVar.a(null, tL_error5.text);
                    break;
                } else {
                    dycVar.a(passkey, null);
                    break;
                }
            case 9:
                ((l31) obj4).b();
                ((bk8) obj3).a((Boolean) obj);
                break;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                a29 a29Var = (a29) obj3;
                Long l2 = (Long) obj;
                Integer num = (Integer) obj2;
                premiumPreviewFragment.getClass();
                if (l2 == null) {
                    emojiStatus = new TLRPC.TL_emojiStatusEmpty();
                } else {
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    tL_emojiStatus.document_id = l2.longValue();
                    if (num != null) {
                        tL_emojiStatus.flags |= 1;
                        tL_emojiStatus.until = num.intValue();
                    }
                    emojiStatus = tL_emojiStatus;
                }
                premiumPreviewFragment.getMessagesController().A5(emojiStatus, null);
                a29Var.b(l2 == null ? 0L : l2.longValue(), true);
                break;
            case 11:
                rb9 rb9Var = (rb9) obj4;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = ((pgb) obj3).l;
                int size5 = arrayList7.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj5 = arrayList7.get(i10);
                    i10++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i11 = jk8.b;
                        htc M = htc.M(jk8.class);
                        M.H = savedStarGift;
                        M.N(rb9Var.k1 == savedStarGift.gift.id);
                        M.v = 1;
                        arrayList6.add(M);
                    }
                }
                break;
            case 12:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(xo6.V(null, null, 2131742511, c.y(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 13:
                j56 j56Var = (j56) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                cn.r((abb) obj4);
                if (wallettransaction2 != null) {
                    j = wallettransaction2.fee;
                    break;
                }
                j = 0;
                j56Var.a(Long.valueOf(j));
                break;
            case 14:
                ldb ldbVar = (ldb) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                jdb[] jdbVarArr = ldbVar.n;
                ws5 ws5Var = ldbVar.a0;
                if (ws5Var != null) {
                    ws5Var.f(true);
                    ldbVar.a0 = null;
                }
                ldbVar.n0 = true;
                ldbVar.o0 = starGift == null;
                ldbVar.p0 = runnable;
                edb edbVar = new edb(ldbVar.h);
                ArrayList arrayList9 = new ArrayList();
                for (int i12 = 0; i12 < jdbVarArr.length; i12++) {
                    jdb jdbVar4 = jdbVarArr[i12];
                    if (jdbVar4 != null) {
                        TL_stars.StarGift starGift2 = jdbVar4.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 != null) {
                            arrayList9.add(Integer.valueOf(i12));
                        }
                    }
                }
                int i13 = 4;
                int i14 = 40;
                if (arrayList9.size() == 1) {
                    edbVar.e(jdbVarArr[((Integer) arrayList9.get(0)).intValue()], 5, 0.0f);
                    edbVar.d(false);
                    edbVar.c(26.0f, -26.0f);
                    edbVar.a(90);
                    edbVar.d(true);
                    edbVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    jdb jdbVar5 = jdbVarArr[0];
                    if (jdbVar5 != null) {
                        TL_stars.StarGift starGift3 = jdbVar5.r;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            edbVar.e(jdbVar5, iArr[0], 0.0f);
                            edbVar.c(25.0f, -22.0f);
                            i3 = 1;
                            jdbVar = jdbVarArr[1];
                            if (jdbVar != null) {
                                TL_stars.StarGift starGift4 = jdbVar.r;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i3 > 0) {
                                        edbVar.a(42);
                                    }
                                    edbVar.e(jdbVarArr[1], iArr[i3], 0.0f);
                                    edbVar.c(25.0f, 31.0f);
                                    i3++;
                                }
                            }
                            jdbVar2 = jdbVarArr[2];
                            if (jdbVar2 != null) {
                                TL_stars.StarGift starGift5 = jdbVar2.r;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i3 > 0) {
                                        edbVar.a(42);
                                    }
                                    edbVar.e(jdbVarArr[2], iArr[i3], 180.0f);
                                    edbVar.c(-36.0f, -36.0f);
                                    i3++;
                                }
                            }
                            jdbVar3 = jdbVarArr[3];
                            if (jdbVar3 != null) {
                                TL_stars.StarGift starGift6 = jdbVar3.r;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i3 > 0) {
                                        edbVar.a(42);
                                    }
                                    edbVar.e(jdbVarArr[3], iArr[i3], 0.0f);
                                    edbVar.c(-31.0f, 31.0f);
                                    i3++;
                                }
                            }
                            edbVar.d(false);
                            edbVar.a(40);
                            edbVar.d(true);
                            edbVar.a(40);
                            i13 = iArr[i3];
                            i14 = 80;
                        }
                    }
                    i3 = 0;
                    jdbVar = jdbVarArr[1];
                    if (jdbVar != null) {
                    }
                    jdbVar2 = jdbVarArr[2];
                    if (jdbVar2 != null) {
                    }
                    jdbVar3 = jdbVarArr[3];
                    if (jdbVar3 != null) {
                    }
                    edbVar.d(false);
                    edbVar.a(40);
                    edbVar.d(true);
                    edbVar.a(40);
                    i13 = iArr[i3];
                    i14 = 80;
                }
                int i15 = i14;
                ddb ddbVar = new ddb(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new s89(ldbVar, i13, starGift, (byte) 15));
                ArrayList arrayList10 = edbVar.b;
                arrayList10.add(ddbVar);
                arrayList10.add(new ddb(4, 0.0f, 0.0f, i15, i13, -90.0f, null, null));
                edbVar.d = new bbb(ldbVar, starGift, arrayList8, runnable, (byte) 4);
                edbVar.e = false;
                edbVar.c = 0;
                edbVar.l = false;
                int size6 = arrayList10.size();
                while (true) {
                    fdb fdbVar = edbVar.a;
                    if (i4 >= size6) {
                        fdbVar.L = edbVar;
                        edbVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList10.get(i4);
                        i4++;
                        ddb ddbVar2 = (ddb) obj6;
                        int i16 = ddbVar2.e;
                        if (i16 >= 0 && i16 < 6) {
                            float f = ddbVar2.f;
                            if (f != 0.0f) {
                                fdbVar.H[i16] = f;
                            }
                        }
                    }
                }
                break;
            case 15:
                ((djb) obj4).Y0((htc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 16:
                sib sibVar = (sib) obj4;
                htc htcVar = (htc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (sibVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new d61((FrameLayout) sibVar.b, sibVar.K0).I(R.raw.stars_topup, xo6.M0(2131744609, null), cn.W2(xo6.G((int) htcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        sibVar.U1.c(true);
                        ygb.v(sibVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new d61((FrameLayout) sibVar.b, sibVar.K0).Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, str)).j();
                        break;
                    }
                }
                break;
            case 17:
                tib tibVar = (tib) obj4;
                htc htcVar2 = (htc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (tibVar.getContext() != null) {
                    tibVar.dismiss();
                    ygb.v(tibVar.a, false).Q(true);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if (bool2.booleanValue()) {
                            d61.b0(T).I(R.raw.stars_topup, xo6.M0(2131744609, null), cn.W2(xo6.G((int) htcVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.O1;
                            if (launchActivity != null) {
                                launchActivity.z0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            d61.b0(T).Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 18:
                voc vocVar = (voc) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                foc focVar = vocVar.x1;
                uoc uocVar = vocVar.G1;
                vocVar.k1 = null;
                if (tL_error6 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error6.text)) {
                    if (tL_textWithEntities2 != null) {
                        vocVar.N1 = false;
                        TLRPC.TL_textWithEntities I0 = voc.I0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                        fi7.b(valueOf, I0.entities, false, true, false, false, 0);
                        vocVar.y1.setText(vocVar.J0(valueOf));
                        uocVar.D(focVar);
                        break;
                    } else if (vocVar.N1) {
                        vocVar.dismiss();
                        j38.e().k(j38.Y4, 1, xo6.M0(2131743392, null));
                        break;
                    } else {
                        xyb.v(null, 2131743392, new d61((FrameLayout) vocVar.b, vocVar.K0), null);
                        qoc qocVar = vocVar.v1.e;
                        String str3 = vocVar.u1;
                        vocVar.t1 = str3;
                        qocVar.setText(voc.G0(str3, null, null));
                        uocVar.D(focVar);
                        break;
                    }
                } else {
                    vocVar.Q0();
                    break;
                }
                break;
            case 19:
                l91 l91Var = (l91) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                auc aucVar = ((ztc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error7 != null) {
                    aucVar.getClass();
                    z = false;
                }
                l91Var.a(Boolean.valueOf(z));
                aucVar.getClass();
                break;
            case 20:
                ArrayList arrayList11 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i17 = ((qwc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    for (int i18 = 0; i18 < vector.objects.size(); i18++) {
                        if (((Long) arrayList11.get(i18)).longValue() > 0) {
                            TLRPC.User a2 = pq7.v1(i17).a2((Long) arrayList11.get(i18));
                            if (a2 != null) {
                                TLRPC.TL_recentStory tL_recentStory = (TLRPC.TL_recentStory) vector.objects.get(i18);
                                a2.stories_max_id = tL_recentStory;
                                int i19 = a2.flags2;
                                if (tL_recentStory != null) {
                                    a2.flags2 = i19 | 32;
                                } else {
                                    a2.flags2 = i19 & (-33);
                                }
                                arrayList12.add(a2);
                            }
                        } else {
                            TLRPC.Chat N0 = pq7.v1(i17).N0((Long) arrayList11.get(i18));
                            if (N0 != null) {
                                TLRPC.TL_recentStory tL_recentStory2 = (TLRPC.TL_recentStory) vector.objects.get(i18);
                                N0.stories_max_id = tL_recentStory2;
                                int i20 = N0.flags2;
                                if (tL_recentStory2 != null) {
                                    N0.flags2 = i20 | 16;
                                } else {
                                    N0.flags2 = i20 & (-17);
                                }
                                arrayList13.add(N0);
                            }
                        }
                    }
                    et7.a0(i17).q1(arrayList12, arrayList13, true, true);
                    j38.f(i17).k(2, 0);
                    break;
                }
                break;
            case 21:
                ((wgd) obj4).n0((kyc) obj3, (ye5) obj, (String) obj2);
                break;
            case 22:
                cid cidVar = (cid) obj4;
                n18 n18Var = (n18) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    cidVar.d0.setLoading(false);
                    break;
                } else {
                    n18Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                amd amdVar = (amd) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                int i21 = amdVar.a;
                if (webpagepreview != null) {
                    pq7.v1(i21).o4(webpagepreview.users, false);
                    pq7.v1(i21).h4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r13 = messageMedia.webpage;
                    }
                }
                amdVar.b.put(str4, r13);
                ArrayList arrayList14 = (ArrayList) amdVar.c.remove(str4);
                if (arrayList14 != null) {
                    int size7 = arrayList14.size();
                    while (i4 < size7) {
                        Object obj7 = arrayList14.get(i4);
                        i4++;
                        ((dyc) obj7).a(r13, tL_error8);
                    }
                    break;
                }
                break;
        }
    }
}
