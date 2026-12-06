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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff7 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ff7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ad  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList<TLRPC.Chat> arrayList;
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        j1b j1bVar;
        j1b j1bVar2;
        j1b j1bVar3;
        byte b = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                qh7 qh7Var = (qh7) obj4;
                og2 og2Var = (og2) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                if (messages_chats != null) {
                    qh7Var.d4(messages_chats.chats, false);
                    arrayList = messages_chats.chats;
                    qh7Var.K4 = arrayList;
                } else {
                    arrayList = null;
                }
                og2Var.a(arrayList);
                break;
            case 1:
                qh7 qh7Var2 = (qh7) obj4;
                xq2 xq2Var = (xq2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    qh7Var2.d4(peerLinkRequests.chats, false);
                    qh7Var2.k4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList2 = peerLinkRequests.requests;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList2.get(i4);
                        i4++;
                        long j = -ai3.n(communityPeerRequest.peer);
                        if (qh7Var2.N0(j) == null) {
                            qh7Var2.e3(0, j, true);
                        }
                    }
                    xq2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    xq2Var.a(null, tL_error);
                    break;
                }
            case 2:
                qh7 qh7Var3 = (qh7) obj4;
                kg3 kg3Var = (kg3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    qh7Var3.d4(participantJoinedChats.chats, false);
                    qh7Var3.k4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList3 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Long l = arrayList3.get(i5);
                        i5++;
                        long longValue = l.longValue();
                        if (qh7Var3.N0(longValue) == null) {
                            qh7Var3.e3(0, longValue, true);
                        }
                    }
                }
                kg3Var.a(participantJoinedChats, tL_error2);
                break;
            case 3:
                tr7 tr7Var = (tr7) obj4;
                qq7 qq7Var = (qq7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = tr7Var.a;
                tr7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    tr7Var.h = true;
                    break;
                } else {
                    qh7.s1(i6).k4(messages_sponsoredmessages.users, false);
                    qh7.s1(i6).d4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    tr7Var.f = i;
                    if (!tr7Var.i) {
                        tr7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        tr7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList4 = messages_sponsoredmessages.messages;
                    int size3 = arrayList4.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList4.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            tr7Var.c.add(new sr7(tL_sponsoredMessage2));
                        }
                    }
                    qq7Var.run();
                    break;
                }
                break;
            case 4:
                ((boolean[]) obj4)[0] = true;
                ((qy0) obj3).dismiss();
                break;
            case 5:
                q38 q38Var = (q38) obj4;
                n64 n64Var = (n64) obj3;
                ((ki6) n64Var).r(q38Var.f1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                q38Var.U(n64Var);
                break;
            case 6:
                fkc fkcVar = (fkc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((wd) obj4).dismiss();
                if (tL_error3 != null) {
                    fkcVar.a(null, tL_error3.text);
                    break;
                } else {
                    fkcVar.a(passkey, null);
                    break;
                }
            case 7:
                ((p11) obj4).b();
                ((t98) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                ur8 ur8Var = (ur8) obj3;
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
                ur8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                e19 e19Var = (e19) obj4;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = ((o4b) obj3).l;
                int size4 = arrayList6.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList6.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = ba8.b;
                        yfc L = yfc.L(ba8.class);
                        L.H = savedStarGift;
                        L.M(e19Var.h1 == savedStarGift.gift.id);
                        L.v = 1;
                        arrayList5.add(L);
                    }
                }
                break;
            case 10:
                uw5 uw5Var = (uw5) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                ul.r((b4a) obj4);
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        r10 = j2;
                    }
                }
                uw5Var.a(Long.valueOf(r10));
                break;
            case 11:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(fg6.V(null, null, 2131742664, c.w(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 12:
                l1b l1bVar = (l1b) obj4;
                ArrayList arrayList7 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                j1b[] j1bVarArr = l1bVar.n;
                uk5 uk5Var = l1bVar.U;
                if (uk5Var != null) {
                    uk5Var.f(true);
                    l1bVar.U = null;
                }
                l1bVar.j0 = true;
                l1bVar.k0 = starGift == null;
                l1bVar.l0 = runnable;
                e1b e1bVar = new e1b(l1bVar.h);
                ArrayList arrayList8 = new ArrayList();
                for (int i9 = 0; i9 < j1bVarArr.length; i9++) {
                    j1b j1bVar4 = j1bVarArr[i9];
                    if (j1bVar4 != null) {
                        TL_stars.StarGift starGift2 = j1bVar4.h;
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
                    e1bVar.e(j1bVarArr[((Integer) arrayList8.get(0)).intValue()], 5, 0.0f);
                    e1bVar.d(false);
                    e1bVar.c(26.0f, -26.0f);
                    e1bVar.a(90);
                    e1bVar.d(true);
                    e1bVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    j1b j1bVar5 = j1bVarArr[0];
                    if (j1bVar5 != null) {
                        TL_stars.StarGift starGift3 = j1bVar5.h;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            e1bVar.e(j1bVar5, iArr[0], 0.0f);
                            e1bVar.c(25.0f, -22.0f);
                            i2 = 1;
                            j1bVar = j1bVarArr[1];
                            if (j1bVar != null) {
                                TL_stars.StarGift starGift4 = j1bVar.h;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        e1bVar.a(42);
                                    }
                                    e1bVar.e(j1bVarArr[1], iArr[i2], 0.0f);
                                    e1bVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            j1bVar2 = j1bVarArr[2];
                            if (j1bVar2 != null) {
                                TL_stars.StarGift starGift5 = j1bVar2.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        e1bVar.a(42);
                                    }
                                    e1bVar.e(j1bVarArr[2], iArr[i2], 180.0f);
                                    e1bVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            j1bVar3 = j1bVarArr[3];
                            if (j1bVar3 != null) {
                                TL_stars.StarGift starGift6 = j1bVar3.h;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        e1bVar.a(42);
                                    }
                                    e1bVar.e(j1bVarArr[3], iArr[i2], 0.0f);
                                    e1bVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            e1bVar.d(false);
                            e1bVar.a(40);
                            e1bVar.d(true);
                            e1bVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    j1bVar = j1bVarArr[1];
                    if (j1bVar != null) {
                    }
                    j1bVar2 = j1bVarArr[2];
                    if (j1bVar2 != null) {
                    }
                    j1bVar3 = j1bVarArr[3];
                    if (j1bVar3 != null) {
                    }
                    e1bVar.d(false);
                    e1bVar.a(40);
                    e1bVar.d(true);
                    e1bVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                d1b d1bVar = new d1b(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new j69(l1bVar, i10, starGift, (byte) 13));
                ArrayList arrayList9 = e1bVar.b;
                arrayList9.add(d1bVar);
                arrayList9.add(new d1b(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                e1bVar.d = new zza((Object) l1bVar, (Object) starGift, (Object) arrayList7, (Object) runnable, (byte) 1);
                e1bVar.e = false;
                e1bVar.c = 0;
                e1bVar.l = false;
                int size5 = arrayList9.size();
                while (true) {
                    f1b f1bVar = e1bVar.a;
                    if (i3 >= size5) {
                        f1bVar.I = e1bVar;
                        e1bVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList9.get(i3);
                        i3++;
                        d1b d1bVar2 = (d1b) obj6;
                        int i13 = d1bVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = d1bVar2.f;
                            if (f != 0.0f) {
                                f1bVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((c7b) obj4).Q0((yfc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                q6b q6bVar = (q6b) obj4;
                yfc yfcVar = (yfc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (q6bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new h41((FrameLayout) q6bVar.b, q6bVar.H0).I(R.raw.stars_topup, fg6.M0(2131744758, null), ul.U2(fg6.G((int) yfcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        q6bVar.R1.c(true);
                        x4b.v(q6bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new h41((FrameLayout) q6bVar.b, q6bVar.H0).Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                r6b r6bVar = (r6b) obj4;
                yfc yfcVar2 = (yfc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (r6bVar.getContext() != null) {
                    r6bVar.dismiss();
                    x4b.v(r6bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            h41.b0(S).I(R.raw.stars_topup, fg6.M0(2131744758, null), ul.U2(fg6.G((int) yfcVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            h41.b0(S).Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                jbc jbcVar = (jbc) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                tac tacVar = jbcVar.u1;
                ibc ibcVar = jbcVar.D1;
                jbcVar.h1 = null;
                if (tL_error4 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error4.text)) {
                    if (tL_textWithEntities2 != null) {
                        jbcVar.K1 = false;
                        TLRPC.TL_textWithEntities H0 = jbc.H0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                        k97.b(valueOf, H0.entities, false, true, false, false, 0);
                        jbcVar.v1.setText(jbcVar.I0(valueOf));
                        ibcVar.D(tacVar);
                        break;
                    } else if (jbcVar.K1) {
                        jbcVar.dismiss();
                        yt7.e().k(yt7.U4, 1, fg6.M0(2131743543, null));
                        break;
                    } else {
                        pvb.x(null, 2131743543, new h41((FrameLayout) jbcVar.b, jbcVar.H0), null);
                        ebc ebcVar = jbcVar.s1.e;
                        String str3 = jbcVar.r1;
                        jbcVar.q1 = str3;
                        ebcVar.setText(jbc.F0(str3, null, null, false));
                        ibcVar.D(tacVar);
                        break;
                    }
                } else {
                    jbcVar.P0();
                    break;
                }
                break;
            case 17:
                m71 m71Var = (m71) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                rgc rgcVar = ((qgc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error5 != null) {
                    rgcVar.getClass();
                    z = false;
                }
                m71Var.a(Boolean.valueOf(z));
                rgcVar.getClass();
                break;
            case 18:
                ArrayList arrayList10 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((djc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList10.get(i15)).longValue() > 0) {
                            TLRPC.User X1 = qh7.s1(i14).X1((Long) arrayList10.get(i15));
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
                            TLRPC.Chat M0 = qh7.s1(i14).M0((Long) arrayList10.get(i15));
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
                    gk7.a0(i14).o1(arrayList11, arrayList12, true, true);
                    yt7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((j1d) obj4).g0((mkc) obj3, (b75) obj, (String) obj2);
                break;
            case 20:
                m2d m2dVar = (m2d) obj4;
                ds7 ds7Var = (ds7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    m2dVar.a0.setLoading(false);
                    break;
                } else {
                    ds7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                l6d l6dVar = (l6d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                int i18 = l6dVar.a;
                if (webpagepreview != null) {
                    qh7.s1(i18).k4(webpagepreview.users, false);
                    qh7.s1(i18).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                l6dVar.b.put(str4, r12);
                ArrayList arrayList13 = (ArrayList) l6dVar.c.remove(str4);
                if (arrayList13 != null) {
                    int size6 = arrayList13.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList13.get(i3);
                        i3++;
                        ((fkc) obj7).a(r12, tL_error6);
                    }
                    break;
                }
                break;
        }
    }
}
