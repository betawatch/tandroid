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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne7 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ne7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ad  */
    @Override // jic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList<TLRPC.Chat> arrayList;
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        nza nzaVar;
        nza nzaVar2;
        nza nzaVar3;
        byte b = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ah7 ah7Var = (ah7) obj4;
                kg2 kg2Var = (kg2) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                if (messages_chats != null) {
                    ah7Var.d4(messages_chats.chats, false);
                    arrayList = messages_chats.chats;
                    ah7Var.I4 = arrayList;
                } else {
                    arrayList = null;
                }
                kg2Var.a(arrayList);
                break;
            case 1:
                ah7 ah7Var2 = (ah7) obj4;
                tq2 tq2Var = (tq2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    ah7Var2.d4(peerLinkRequests.chats, false);
                    ah7Var2.k4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList2 = peerLinkRequests.requests;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList2.get(i4);
                        i4++;
                        long j = -vh3.n(communityPeerRequest.peer);
                        if (ah7Var2.N0(j) == null) {
                            ah7Var2.e3(0, j, true);
                        }
                    }
                    tq2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    tq2Var.a(null, tL_error);
                    break;
                }
            case 2:
                ah7 ah7Var3 = (ah7) obj4;
                fg3 fg3Var = (fg3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    ah7Var3.d4(participantJoinedChats.chats, false);
                    ah7Var3.k4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList3 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Long l = arrayList3.get(i5);
                        i5++;
                        long longValue = l.longValue();
                        if (ah7Var3.N0(longValue) == null) {
                            ah7Var3.e3(0, longValue, true);
                        }
                    }
                }
                fg3Var.a(participantJoinedChats, tL_error2);
                break;
            case 3:
                zq7 zq7Var = (zq7) obj4;
                bq7 bq7Var = (bq7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = zq7Var.a;
                zq7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    zq7Var.h = true;
                    break;
                } else {
                    ah7.s1(i6).k4(messages_sponsoredmessages.users, false);
                    ah7.s1(i6).d4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    zq7Var.f = i;
                    if (!zq7Var.i) {
                        zq7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        zq7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList4 = messages_sponsoredmessages.messages;
                    int size3 = arrayList4.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList4.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            zq7Var.c.add(new yq7(tL_sponsoredMessage2));
                        }
                    }
                    bq7Var.run();
                    break;
                }
                break;
            case 4:
                ((boolean[]) obj4)[0] = true;
                ((ly0) obj3).dismiss();
                break;
            case 5:
                c28 c28Var = (c28) obj4;
                k64 k64Var = (k64) obj3;
                ((vh6) k64Var).r(c28Var.z1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                c28Var.c0(k64Var);
                break;
            case 6:
                jic jicVar = (jic) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((qd) obj4).dismiss();
                if (tL_error3 != null) {
                    jicVar.a(null, tL_error3.text);
                    break;
                } else {
                    jicVar.a(passkey, null);
                    break;
                }
            case 7:
                ((k11) obj4).b();
                ((e88) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                eq8 eq8Var = (eq8) obj3;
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
                premiumPreviewFragment.getMessagesController().w5(emojiStatus, null);
                eq8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                oz8 oz8Var = (oz8) obj4;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = ((t2b) obj3).l;
                int size4 = arrayList6.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList6.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = m88.b;
                        cec L = cec.L(m88.class);
                        L.H = savedStarGift;
                        L.M(oz8Var.h1 == savedStarGift.gift.id);
                        L.v = 1;
                        arrayList5.add(L);
                    }
                }
                break;
            case 10:
                hw5 hw5Var = (hw5) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                pl.r((kca) obj4);
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        r10 = j2;
                    }
                }
                hw5Var.a(Long.valueOf(r10));
                break;
            case 11:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(qf6.V(null, null, 2131742706, c.w(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 12:
                pza pzaVar = (pza) obj4;
                ArrayList arrayList7 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                nza[] nzaVarArr = pzaVar.n;
                gk5 gk5Var = pzaVar.U;
                if (gk5Var != null) {
                    gk5Var.f(true);
                    pzaVar.U = null;
                }
                pzaVar.j0 = true;
                pzaVar.k0 = starGift == null;
                pzaVar.l0 = runnable;
                iza izaVar = new iza(pzaVar.h);
                ArrayList arrayList8 = new ArrayList();
                for (int i9 = 0; i9 < nzaVarArr.length; i9++) {
                    nza nzaVar4 = nzaVarArr[i9];
                    if (nzaVar4 != null) {
                        TL_stars.StarGift starGift2 = nzaVar4.h;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 != null) {
                            arrayList8.add(Integer.valueOf(i9));
                        }
                    }
                }
                int i10 = 4;
                int i11 = 40;
                if (arrayList8.size() == 1) {
                    izaVar.e(nzaVarArr[((Integer) arrayList8.get(0)).intValue()], 5, 0.0f);
                    izaVar.d(false);
                    izaVar.c(26.0f, -26.0f);
                    izaVar.a(90);
                    izaVar.d(true);
                    izaVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    nza nzaVar5 = nzaVarArr[0];
                    if (nzaVar5 != null) {
                        TL_stars.StarGift starGift3 = nzaVar5.h;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            izaVar.e(nzaVar5, iArr[0], 0.0f);
                            izaVar.c(25.0f, -22.0f);
                            i2 = 1;
                            nzaVar = nzaVarArr[1];
                            if (nzaVar != null) {
                                TL_stars.StarGift starGift4 = nzaVar.h;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        izaVar.a(42);
                                    }
                                    izaVar.e(nzaVarArr[1], iArr[i2], 0.0f);
                                    izaVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            nzaVar2 = nzaVarArr[2];
                            if (nzaVar2 != null) {
                                TL_stars.StarGift starGift5 = nzaVar2.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        izaVar.a(42);
                                    }
                                    izaVar.e(nzaVarArr[2], iArr[i2], 180.0f);
                                    izaVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            nzaVar3 = nzaVarArr[3];
                            if (nzaVar3 != null) {
                                TL_stars.StarGift starGift6 = nzaVar3.h;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        izaVar.a(42);
                                    }
                                    izaVar.e(nzaVarArr[3], iArr[i2], 0.0f);
                                    izaVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            izaVar.d(false);
                            izaVar.a(40);
                            izaVar.d(true);
                            izaVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    nzaVar = nzaVarArr[1];
                    if (nzaVar != null) {
                    }
                    nzaVar2 = nzaVarArr[2];
                    if (nzaVar2 != null) {
                    }
                    nzaVar3 = nzaVarArr[3];
                    if (nzaVar3 != null) {
                    }
                    izaVar.d(false);
                    izaVar.a(40);
                    izaVar.d(true);
                    izaVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                hza hzaVar = new hza(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new q49(pzaVar, i10, starGift, (byte) 13));
                ArrayList arrayList9 = izaVar.b;
                arrayList9.add(hzaVar);
                arrayList9.add(new hza(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                izaVar.d = new aya((Object) pzaVar, (Object) starGift, (Object) arrayList7, (Object) runnable, (byte) 1);
                izaVar.e = false;
                izaVar.c = 0;
                izaVar.l = false;
                int size5 = arrayList9.size();
                while (true) {
                    jza jzaVar = izaVar.a;
                    if (i3 >= size5) {
                        jzaVar.I = izaVar;
                        izaVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList9.get(i3);
                        i3++;
                        hza hzaVar2 = (hza) obj6;
                        int i13 = hzaVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = hzaVar2.f;
                            if (f != 0.0f) {
                                jzaVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((f5b) obj4).Q0((cec) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                v4b v4bVar = (v4b) obj4;
                cec cecVar = (cec) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (v4bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new c41((FrameLayout) v4bVar.b, v4bVar.H0).I(R.raw.stars_topup, qf6.M0(2131744800, null), pl.U2(qf6.G((int) cecVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        v4bVar.R1.c(true);
                        c3b.v(v4bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new c41((FrameLayout) v4bVar.b, v4bVar.H0).Q(R.raw.error, 36, qf6.a0(null, null, 2131743517, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                w4b w4bVar = (w4b) obj4;
                cec cecVar2 = (cec) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (w4bVar.getContext() != null) {
                    w4bVar.dismiss();
                    c3b.v(w4bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            c41.b0(S).I(R.raw.stars_topup, qf6.M0(2131744800, null), pl.U2(qf6.G((int) cecVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            c41.b0(S).Q(R.raw.error, 36, qf6.a0(null, null, 2131743517, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                p9c p9cVar = (p9c) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                z8c z8cVar = p9cVar.u1;
                o9c o9cVar = p9cVar.D1;
                p9cVar.h1 = null;
                if (tL_error4 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error4.text)) {
                    if (tL_textWithEntities2 != null) {
                        p9cVar.K1 = false;
                        TLRPC.TL_textWithEntities G0 = p9c.G0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                        u87.b(valueOf, G0.entities, false, true, false, false, 0);
                        p9cVar.v1.setText(p9cVar.H0(valueOf));
                        o9cVar.D(z8cVar);
                        break;
                    } else if (p9cVar.K1) {
                        p9cVar.dismiss();
                        es7.e().k(es7.S4, 1, qf6.M0(2131743585, null));
                        break;
                    } else {
                        zzb.x(null, 2131743585, new c41((FrameLayout) p9cVar.b, p9cVar.H0), null);
                        k9c k9cVar = p9cVar.s1.e;
                        String str3 = p9cVar.r1;
                        p9cVar.q1 = str3;
                        k9cVar.setText(p9c.E0(str3, null, null));
                        o9cVar.D(z8cVar);
                        break;
                    }
                } else {
                    p9cVar.O0();
                    break;
                }
                break;
            case 17:
                h71 h71Var = (h71) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                vec vecVar = ((uec) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error5 != null) {
                    vecVar.getClass();
                    z = false;
                }
                h71Var.a(Boolean.valueOf(z));
                vecVar.getClass();
                break;
            case 18:
                ArrayList arrayList10 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((hhc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList10.get(i15)).longValue() > 0) {
                            TLRPC.User X1 = ah7.s1(i14).X1((Long) arrayList10.get(i15));
                            if (X1 != null) {
                                TLRPC.TL_recentStory tL_recentStory = (TLRPC.TL_recentStory) vector.objects.get(i15);
                                X1.stories_max_id = tL_recentStory;
                                int i16 = X1.flags2;
                                if (tL_recentStory != null) {
                                    X1.flags2 = i16 | 32;
                                } else {
                                    X1.flags2 = i16 & (-33);
                                }
                                arrayList11.add(X1);
                            }
                        } else {
                            TLRPC.Chat M0 = ah7.s1(i14).M0((Long) arrayList10.get(i15));
                            if (M0 != null) {
                                TLRPC.TL_recentStory tL_recentStory2 = (TLRPC.TL_recentStory) vector.objects.get(i15);
                                M0.stories_max_id = tL_recentStory2;
                                int i17 = M0.flags2;
                                if (tL_recentStory2 != null) {
                                    M0.flags2 = i17 | 16;
                                } else {
                                    M0.flags2 = i17 & (-17);
                                }
                                arrayList12.add(M0);
                            }
                        }
                    }
                    pj7.a0(i14).o1(arrayList11, arrayList12, true, true);
                    es7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((nzc) obj4).g0((qic) obj3, (n65) obj, (String) obj2);
                break;
            case 20:
                s0d s0dVar = (s0d) obj4;
                cr7 cr7Var = (cr7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    s0dVar.a0.setLoading(false);
                    break;
                } else {
                    cr7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                p4d p4dVar = (p4d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                int i18 = p4dVar.a;
                if (webpagepreview != null) {
                    ah7.s1(i18).k4(webpagepreview.users, false);
                    ah7.s1(i18).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                p4dVar.b.put(str4, r12);
                ArrayList arrayList13 = (ArrayList) p4dVar.c.remove(str4);
                if (arrayList13 != null) {
                    int size6 = arrayList13.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList13.get(i3);
                        i3++;
                        ((jic) obj7).a(r12, tL_error6);
                    }
                    break;
                }
                break;
        }
    }
}
