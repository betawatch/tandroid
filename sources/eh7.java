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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eh7 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eh7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ab  */
    @Override // vmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        r3b r3bVar;
        r3b r3bVar2;
        r3b r3bVar3;
        byte b = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                oj7 oj7Var = (oj7) obj4;
                nr2 nr2Var = (nr2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    oj7Var.d4(peerLinkRequests.chats, false);
                    oj7Var.k4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList = peerLinkRequests.requests;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList.get(i4);
                        i4++;
                        long j = -si3.n(communityPeerRequest.peer);
                        if (oj7Var.N0(j) == null) {
                            oj7Var.e3(0, j, true);
                        }
                    }
                    nr2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    nr2Var.a(null, tL_error);
                    break;
                }
            case 1:
                oj7 oj7Var2 = (oj7) obj4;
                ah3 ah3Var = (ah3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    oj7Var2.d4(participantJoinedChats.chats, false);
                    oj7Var2.k4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList2 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Long l = arrayList2.get(i5);
                        i5++;
                        long longValue = l.longValue();
                        if (oj7Var2.N0(longValue) == null) {
                            oj7Var2.e3(0, longValue, true);
                        }
                    }
                }
                ah3Var.a(participantJoinedChats, tL_error2);
                break;
            case 2:
                rt7 rt7Var = (rt7) obj4;
                ns7 ns7Var = (ns7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = rt7Var.a;
                rt7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    rt7Var.h = true;
                    break;
                } else {
                    oj7.s1(i6).k4(messages_sponsoredmessages.users, false);
                    oj7.s1(i6).d4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    rt7Var.f = i;
                    if (!rt7Var.i) {
                        rt7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        rt7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList3 = messages_sponsoredmessages.messages;
                    int size3 = arrayList3.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList3.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            rt7Var.c.add(new qt7(tL_sponsoredMessage2));
                        }
                    }
                    ns7Var.run();
                    break;
                }
                break;
            case 3:
                ((boolean[]) obj4)[0] = true;
                ((vy0) obj3).dismiss();
                break;
            case 4:
                qz7 qz7Var = (qz7) obj4;
                e eVar = (e) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    oj7.s1(qz7Var.c).Z3(updates, false);
                }
                if (tL_error3 != null) {
                    bm.f3(new il7(eVar, tL_error3, (byte) 29));
                    break;
                }
                break;
            case 5:
                u58 u58Var = (u58) obj4;
                h74 h74Var = (h74) obj3;
                ((pk6) h74Var).r(u58Var.g1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                u58Var.U(h74Var);
                break;
            case 6:
                vmc vmcVar = (vmc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((de) obj4).dismiss();
                if (tL_error4 != null) {
                    vmcVar.a(null, tL_error4.text);
                    break;
                } else {
                    vmcVar.a(passkey, null);
                    break;
                }
            case 7:
                ((u11) obj4).b();
                ((xb8) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                vt8 vt8Var = (vt8) obj3;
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
                vt8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                l39 l39Var = (l39) obj4;
                ArrayList arrayList4 = (ArrayList) obj;
                ArrayList arrayList5 = ((x6b) obj3).l;
                int size4 = arrayList5.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = fc8.b;
                        kic M = kic.M(fc8.class);
                        M.H = savedStarGift;
                        M.N(l39Var.h1 == savedStarGift.gift.id);
                        M.v = 1;
                        arrayList4.add(M);
                    }
                }
                break;
            case 10:
                yy5 yy5Var = (yy5) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                bm.r((dra) obj4);
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        r10 = j2;
                    }
                }
                yy5Var.a(Long.valueOf(r10));
                break;
            case 11:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(ki6.V(null, null, 2131742624, c.w(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 12:
                t3b t3bVar = (t3b) obj4;
                ArrayList arrayList6 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                r3b[] r3bVarArr = t3bVar.n;
                xm5 xm5Var = t3bVar.U;
                if (xm5Var != null) {
                    xm5Var.f(true);
                    t3bVar.U = null;
                }
                t3bVar.k0 = true;
                t3bVar.l0 = starGift == null;
                t3bVar.m0 = runnable;
                m3b m3bVar = new m3b(t3bVar.h);
                ArrayList arrayList7 = new ArrayList();
                for (int i9 = 0; i9 < r3bVarArr.length; i9++) {
                    r3b r3bVar4 = r3bVarArr[i9];
                    if (r3bVar4 != null) {
                        TL_stars.StarGift starGift2 = r3bVar4.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 != null) {
                            arrayList7.add(Integer.valueOf(i9));
                        }
                    }
                }
                int i10 = 4;
                int i11 = 40;
                if (arrayList7.size() == 1) {
                    m3bVar.e(r3bVarArr[((Integer) arrayList7.get(0)).intValue()], 5, 0.0f);
                    m3bVar.d(false);
                    m3bVar.c(26.0f, -26.0f);
                    m3bVar.a(90);
                    m3bVar.d(true);
                    m3bVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    r3b r3bVar5 = r3bVarArr[0];
                    if (r3bVar5 != null) {
                        TL_stars.StarGift starGift3 = r3bVar5.r;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            m3bVar.e(r3bVar5, iArr[0], 0.0f);
                            m3bVar.c(25.0f, -22.0f);
                            i2 = 1;
                            r3bVar = r3bVarArr[1];
                            if (r3bVar != null) {
                                TL_stars.StarGift starGift4 = r3bVar.r;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        m3bVar.a(42);
                                    }
                                    m3bVar.e(r3bVarArr[1], iArr[i2], 0.0f);
                                    m3bVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            r3bVar2 = r3bVarArr[2];
                            if (r3bVar2 != null) {
                                TL_stars.StarGift starGift5 = r3bVar2.r;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        m3bVar.a(42);
                                    }
                                    m3bVar.e(r3bVarArr[2], iArr[i2], 180.0f);
                                    m3bVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            r3bVar3 = r3bVarArr[3];
                            if (r3bVar3 != null) {
                                TL_stars.StarGift starGift6 = r3bVar3.r;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        m3bVar.a(42);
                                    }
                                    m3bVar.e(r3bVarArr[3], iArr[i2], 0.0f);
                                    m3bVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            m3bVar.d(false);
                            m3bVar.a(40);
                            m3bVar.d(true);
                            m3bVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    r3bVar = r3bVarArr[1];
                    if (r3bVar != null) {
                    }
                    r3bVar2 = r3bVarArr[2];
                    if (r3bVar2 != null) {
                    }
                    r3bVar3 = r3bVarArr[3];
                    if (r3bVar3 != null) {
                    }
                    m3bVar.d(false);
                    m3bVar.a(40);
                    m3bVar.d(true);
                    m3bVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                l3b l3bVar = new l3b(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new ly8(t3bVar, i10, starGift, (byte) 16));
                ArrayList arrayList8 = m3bVar.b;
                arrayList8.add(l3bVar);
                arrayList8.add(new l3b(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                m3bVar.d = new d2b(t3bVar, starGift, arrayList6, runnable);
                m3bVar.e = false;
                m3bVar.c = 0;
                m3bVar.l = false;
                int size5 = arrayList8.size();
                while (true) {
                    n3b n3bVar = m3bVar.a;
                    if (i3 >= size5) {
                        n3bVar.I = m3bVar;
                        m3bVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList8.get(i3);
                        i3++;
                        l3b l3bVar2 = (l3b) obj6;
                        int i13 = l3bVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = l3bVar2.f;
                            if (f != 0.0f) {
                                n3bVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((m9b) obj4).R0((kic) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                b9b b9bVar = (b9b) obj4;
                kic kicVar = (kic) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (b9bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new m41((FrameLayout) b9bVar.b, b9bVar.H0).I(R.raw.stars_topup, ki6.M0(2131744719, null), bm.V2(ki6.G((int) kicVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        b9bVar.R1.c(true);
                        g7b.v(b9bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new m41((FrameLayout) b9bVar.b, b9bVar.H0).Q(R.raw.error, 36, ki6.a0(null, null, 2131743436, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                c9b c9bVar = (c9b) obj4;
                kic kicVar2 = (kic) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (c9bVar.getContext() != null) {
                    c9bVar.dismiss();
                    g7b.v(c9bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            m41.b0(S).I(R.raw.stars_topup, ki6.M0(2131744719, null), bm.V2(ki6.G((int) kicVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            m41.b0(S).Q(R.raw.error, 36, ki6.a0(null, null, 2131743436, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                bec becVar = (bec) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ldc ldcVar = becVar.u1;
                aec aecVar = becVar.D1;
                becVar.h1 = null;
                if (tL_error5 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error5.text)) {
                    if (tL_textWithEntities2 != null) {
                        becVar.K1 = false;
                        TLRPC.TL_textWithEntities H0 = bec.H0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                        db7.b(valueOf, H0.entities, false, true, false, false, 0);
                        becVar.v1.setText(becVar.I0(valueOf));
                        aecVar.D(ldcVar);
                        break;
                    } else if (becVar.K1) {
                        becVar.dismiss();
                        uv7.e().k(uv7.U4, 1, ki6.M0(2131743504, null));
                        break;
                    } else {
                        n4c.x(null, 2131743504, new m41((FrameLayout) becVar.b, becVar.H0), null);
                        wdc wdcVar = becVar.s1.e;
                        String str3 = becVar.r1;
                        becVar.q1 = str3;
                        wdcVar.setText(bec.F0(str3, null, null, false));
                        aecVar.D(ldcVar);
                        break;
                    }
                } else {
                    becVar.P0();
                    break;
                }
                break;
            case 17:
                u71 u71Var = (u71) obj3;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                djc djcVar = ((cjc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error6 != null) {
                    djcVar.getClass();
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                djcVar.getClass();
                break;
            case 18:
                ArrayList arrayList9 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((rlc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList9.get(i15)).longValue() > 0) {
                            TLRPC.User X1 = oj7.s1(i14).X1((Long) arrayList9.get(i15));
                            if (X1 != null) {
                                TLRPC.TL_recentStory tL_recentStory = (TLRPC.TL_recentStory) vector.objects.get(i15);
                                X1.stories_max_id = tL_recentStory;
                                int i16 = X1.flags2;
                                if (tL_recentStory != null) {
                                    X1.flags2 = i16 | 32;
                                } else {
                                    X1.flags2 = i16 & (-33);
                                }
                                arrayList10.add(X1);
                            }
                        } else {
                            TLRPC.Chat M0 = oj7.s1(i14).M0((Long) arrayList9.get(i15));
                            if (M0 != null) {
                                TLRPC.TL_recentStory tL_recentStory2 = (TLRPC.TL_recentStory) vector.objects.get(i15);
                                M0.stories_max_id = tL_recentStory2;
                                int i17 = M0.flags2;
                                if (tL_recentStory2 != null) {
                                    M0.flags2 = i17 | 16;
                                } else {
                                    M0.flags2 = i17 & (-17);
                                }
                                arrayList11.add(M0);
                            }
                        }
                    }
                    cm7.a0(i14).q1(arrayList10, arrayList11, true, true);
                    uv7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((b4d) obj4).h0((cnc) obj3, (b95) obj, (String) obj2);
                break;
            case 20:
                f5d f5dVar = (f5d) obj4;
                au7 au7Var = (au7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    f5dVar.a0.setLoading(false);
                    break;
                } else {
                    au7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                e9d e9dVar = (e9d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                int i18 = e9dVar.a;
                if (webpagepreview != null) {
                    oj7.s1(i18).k4(webpagepreview.users, false);
                    oj7.s1(i18).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                e9dVar.b.put(str4, r12);
                ArrayList arrayList12 = (ArrayList) e9dVar.c.remove(str4);
                if (arrayList12 != null) {
                    int size6 = arrayList12.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList12.get(i3);
                        i3++;
                        ((vmc) obj7).a(r12, tL_error7);
                    }
                    break;
                }
                break;
        }
    }
}
