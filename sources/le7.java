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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le7 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ le7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ad  */
    @Override // iic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList<TLRPC.Chat> arrayList;
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        mza mzaVar;
        mza mzaVar2;
        mza mzaVar3;
        byte b = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                yg7 yg7Var = (yg7) obj4;
                jg2 jg2Var = (jg2) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                if (messages_chats != null) {
                    yg7Var.b4(messages_chats.chats, false);
                    arrayList = messages_chats.chats;
                    yg7Var.G4 = arrayList;
                } else {
                    arrayList = null;
                }
                jg2Var.a(arrayList);
                break;
            case 1:
                yg7 yg7Var2 = (yg7) obj4;
                sq2 sq2Var = (sq2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    yg7Var2.b4(peerLinkRequests.chats, false);
                    yg7Var2.i4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList2 = peerLinkRequests.requests;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList2.get(i4);
                        i4++;
                        long j = -uh3.n(communityPeerRequest.peer);
                        if (yg7Var2.N0(j) == null) {
                            yg7Var2.d3(0, j, true);
                        }
                    }
                    sq2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    sq2Var.a(null, tL_error);
                    break;
                }
            case 2:
                yg7 yg7Var3 = (yg7) obj4;
                eg3 eg3Var = (eg3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    yg7Var3.b4(participantJoinedChats.chats, false);
                    yg7Var3.i4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList3 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Long l = arrayList3.get(i5);
                        i5++;
                        long longValue = l.longValue();
                        if (yg7Var3.N0(longValue) == null) {
                            yg7Var3.d3(0, longValue, true);
                        }
                    }
                }
                eg3Var.a(participantJoinedChats, tL_error2);
                break;
            case 3:
                yq7 yq7Var = (yq7) obj4;
                aq7 aq7Var = (aq7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = yq7Var.a;
                yq7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    yq7Var.h = true;
                    break;
                } else {
                    yg7.s1(i6).i4(messages_sponsoredmessages.users, false);
                    yg7.s1(i6).b4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    yq7Var.f = i;
                    if (!yq7Var.i) {
                        yq7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        yq7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList4 = messages_sponsoredmessages.messages;
                    int size3 = arrayList4.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList4.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            yq7Var.c.add(new xq7(tL_sponsoredMessage2));
                        }
                    }
                    aq7Var.run();
                    break;
                }
                break;
            case 4:
                ((boolean[]) obj4)[0] = true;
                ((ky0) obj3).dismiss();
                break;
            case 5:
                b28 b28Var = (b28) obj4;
                j64 j64Var = (j64) obj3;
                ((th6) j64Var).r(b28Var.z1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                b28Var.c0(j64Var);
                break;
            case 6:
                iic iicVar = (iic) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((pd) obj4).dismiss();
                if (tL_error3 != null) {
                    iicVar.a(null, tL_error3.text);
                    break;
                } else {
                    iicVar.a(passkey, null);
                    break;
                }
            case 7:
                ((j11) obj4).b();
                ((d88) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                dq8 dq8Var = (dq8) obj3;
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
                premiumPreviewFragment.getMessagesController().u5(emojiStatus, null);
                dq8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                mz8 mz8Var = (mz8) obj4;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = ((s2b) obj3).l;
                int size4 = arrayList6.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList6.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = l88.b;
                        bec L = bec.L(l88.class);
                        L.H = savedStarGift;
                        L.M(mz8Var.h1 == savedStarGift.gift.id);
                        L.v = 1;
                        arrayList5.add(L);
                    }
                }
                break;
            case 10:
                fw5 fw5Var = (fw5) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ol.r((jca) obj4);
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        r10 = j2;
                    }
                }
                fw5Var.a(Long.valueOf(r10));
                break;
            case 11:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(of6.V(null, null, 2131742708, c.w(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 12:
                oza ozaVar = (oza) obj4;
                ArrayList arrayList7 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                mza[] mzaVarArr = ozaVar.n;
                ek5 ek5Var = ozaVar.U;
                if (ek5Var != null) {
                    ek5Var.f(true);
                    ozaVar.U = null;
                }
                ozaVar.j0 = true;
                ozaVar.k0 = starGift == null;
                ozaVar.l0 = runnable;
                hza hzaVar = new hza(ozaVar.h);
                ArrayList arrayList8 = new ArrayList();
                for (int i9 = 0; i9 < mzaVarArr.length; i9++) {
                    mza mzaVar4 = mzaVarArr[i9];
                    if (mzaVar4 != null) {
                        TL_stars.StarGift starGift2 = mzaVar4.h;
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
                    hzaVar.e(mzaVarArr[((Integer) arrayList8.get(0)).intValue()], 5, 0.0f);
                    hzaVar.d(false);
                    hzaVar.c(26.0f, -26.0f);
                    hzaVar.a(90);
                    hzaVar.d(true);
                    hzaVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    mza mzaVar5 = mzaVarArr[0];
                    if (mzaVar5 != null) {
                        TL_stars.StarGift starGift3 = mzaVar5.h;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            hzaVar.e(mzaVar5, iArr[0], 0.0f);
                            hzaVar.c(25.0f, -22.0f);
                            i2 = 1;
                            mzaVar = mzaVarArr[1];
                            if (mzaVar != null) {
                                TL_stars.StarGift starGift4 = mzaVar.h;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        hzaVar.a(42);
                                    }
                                    hzaVar.e(mzaVarArr[1], iArr[i2], 0.0f);
                                    hzaVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            mzaVar2 = mzaVarArr[2];
                            if (mzaVar2 != null) {
                                TL_stars.StarGift starGift5 = mzaVar2.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        hzaVar.a(42);
                                    }
                                    hzaVar.e(mzaVarArr[2], iArr[i2], 180.0f);
                                    hzaVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            mzaVar3 = mzaVarArr[3];
                            if (mzaVar3 != null) {
                                TL_stars.StarGift starGift6 = mzaVar3.h;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        hzaVar.a(42);
                                    }
                                    hzaVar.e(mzaVarArr[3], iArr[i2], 0.0f);
                                    hzaVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            hzaVar.d(false);
                            hzaVar.a(40);
                            hzaVar.d(true);
                            hzaVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    mzaVar = mzaVarArr[1];
                    if (mzaVar != null) {
                    }
                    mzaVar2 = mzaVarArr[2];
                    if (mzaVar2 != null) {
                    }
                    mzaVar3 = mzaVarArr[3];
                    if (mzaVar3 != null) {
                    }
                    hzaVar.d(false);
                    hzaVar.a(40);
                    hzaVar.d(true);
                    hzaVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                gza gzaVar = new gza(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new p49(ozaVar, i10, starGift, (byte) 13));
                ArrayList arrayList9 = hzaVar.b;
                arrayList9.add(gzaVar);
                arrayList9.add(new gza(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                hzaVar.d = new zxa((Object) ozaVar, (Object) starGift, (Object) arrayList7, (Object) runnable, (byte) 1);
                hzaVar.e = false;
                hzaVar.c = 0;
                hzaVar.l = false;
                int size5 = arrayList9.size();
                while (true) {
                    iza izaVar = hzaVar.a;
                    if (i3 >= size5) {
                        izaVar.I = hzaVar;
                        hzaVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList9.get(i3);
                        i3++;
                        gza gzaVar2 = (gza) obj6;
                        int i13 = gzaVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = gzaVar2.f;
                            if (f != 0.0f) {
                                izaVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((e5b) obj4).Q0((bec) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                u4b u4bVar = (u4b) obj4;
                bec becVar = (bec) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (u4bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new b41((FrameLayout) u4bVar.b, u4bVar.H0).I(R.raw.stars_topup, of6.M0(2131744802, null), ol.T2(of6.G((int) becVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        u4bVar.R1.c(true);
                        b3b.v(u4bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new b41((FrameLayout) u4bVar.b, u4bVar.H0).Q(R.raw.error, 36, of6.a0(null, null, 2131743519, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                v4b v4bVar = (v4b) obj4;
                bec becVar2 = (bec) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (v4bVar.getContext() != null) {
                    v4bVar.dismiss();
                    b3b.v(v4bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            b41.b0(S).I(R.raw.stars_topup, of6.M0(2131744802, null), ol.T2(of6.G((int) becVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            b41.b0(S).Q(R.raw.error, 36, of6.a0(null, null, 2131743519, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                o9c o9cVar = (o9c) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                y8c y8cVar = o9cVar.u1;
                n9c n9cVar = o9cVar.D1;
                o9cVar.h1 = null;
                if (tL_error4 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error4.text)) {
                    if (tL_textWithEntities2 != null) {
                        o9cVar.K1 = false;
                        TLRPC.TL_textWithEntities G0 = o9c.G0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                        s87.b(valueOf, G0.entities, false, true, false, false, 0);
                        o9cVar.v1.setText(o9cVar.H0(valueOf));
                        n9cVar.D(y8cVar);
                        break;
                    } else if (o9cVar.K1) {
                        o9cVar.dismiss();
                        ds7.e().k(ds7.S4, 1, of6.M0(2131743587, null));
                        break;
                    } else {
                        ttb.x(null, 2131743587, new b41((FrameLayout) o9cVar.b, o9cVar.H0), null);
                        j9c j9cVar = o9cVar.s1.e;
                        String str3 = o9cVar.r1;
                        o9cVar.q1 = str3;
                        j9cVar.setText(o9c.E0(str3, null, null));
                        n9cVar.D(y8cVar);
                        break;
                    }
                } else {
                    o9cVar.O0();
                    break;
                }
                break;
            case 17:
                g71 g71Var = (g71) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                uec uecVar = ((tec) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error5 != null) {
                    uecVar.getClass();
                    z = false;
                }
                g71Var.a(Boolean.valueOf(z));
                uecVar.getClass();
                break;
            case 18:
                ArrayList arrayList10 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((ghc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList10.get(i15)).longValue() > 0) {
                            TLRPC.User X1 = yg7.s1(i14).X1((Long) arrayList10.get(i15));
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
                            TLRPC.Chat M0 = yg7.s1(i14).M0((Long) arrayList10.get(i15));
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
                    oj7.a0(i14).n1(arrayList11, arrayList12, true, true);
                    ds7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((mzc) obj4).g0((pic) obj3, (l65) obj, (String) obj2);
                break;
            case 20:
                r0d r0dVar = (r0d) obj4;
                br7 br7Var = (br7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    r0dVar.a0.setLoading(false);
                    break;
                } else {
                    br7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                o4d o4dVar = (o4d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                int i18 = o4dVar.a;
                if (webpagepreview != null) {
                    yg7.s1(i18).i4(webpagepreview.users, false);
                    yg7.s1(i18).b4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                o4dVar.b.put(str4, r12);
                ArrayList arrayList13 = (ArrayList) o4dVar.c.remove(str4);
                if (arrayList13 != null) {
                    int size6 = arrayList13.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList13.get(i3);
                        i3++;
                        ((iic) obj7).a(r12, tL_error6);
                    }
                    break;
                }
                break;
        }
    }
}
