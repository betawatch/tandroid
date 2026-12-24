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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji7 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ji7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ad  */
    @Override // vpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        l5b l5bVar;
        l5b l5bVar2;
        l5b l5bVar3;
        byte b = this.a;
        byte b2 = 2;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) obj4;
                lr2 lr2Var = (lr2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    pk7Var.f4(peerLinkRequests.chats, false);
                    pk7Var.m4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList = peerLinkRequests.requests;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList.get(i4);
                        i4++;
                        long j = -qi3.n(communityPeerRequest.peer);
                        if (pk7Var.N0(j) == null) {
                            pk7Var.g3(0, j, true);
                        }
                    }
                    lr2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    lr2Var.a(null, tL_error);
                    break;
                }
            case 1:
                pk7 pk7Var2 = (pk7) obj4;
                xg3 xg3Var = (xg3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    pk7Var2.f4(participantJoinedChats.chats, false);
                    pk7Var2.m4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList2 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Long l = arrayList2.get(i5);
                        i5++;
                        long longValue = l.longValue();
                        if (pk7Var2.N0(longValue) == null) {
                            pk7Var2.g3(0, longValue, true);
                        }
                    }
                }
                xg3Var.a(participantJoinedChats, tL_error2);
                break;
            case 2:
                uu7 uu7Var = (uu7) obj4;
                pt7 pt7Var = (pt7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = uu7Var.a;
                uu7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    uu7Var.h = true;
                    break;
                } else {
                    pk7.u1(i6).m4(messages_sponsoredmessages.users, false);
                    pk7.u1(i6).f4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    uu7Var.f = i;
                    if (!uu7Var.i) {
                        uu7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        uu7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList3 = messages_sponsoredmessages.messages;
                    int size3 = arrayList3.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList3.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            uu7Var.c.add(new tu7(tL_sponsoredMessage2));
                        }
                    }
                    pt7Var.run();
                    break;
                }
                break;
            case 3:
                ((boolean[]) obj4)[0] = true;
                ((ry0) obj3).dismiss();
                break;
            case 4:
                u08 u08Var = (u08) obj4;
                e eVar = (e) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    pk7.u1(u08Var.c).b4(updates, false);
                }
                if (tL_error3 != null) {
                    bm.g3(new b08(eVar, tL_error3, b2));
                    break;
                }
                break;
            case 5:
                l78 l78Var = (l78) obj4;
                e74 e74Var = (e74) obj3;
                ((bl6) e74Var).r(l78Var.i1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                l78Var.U(e74Var);
                break;
            case 6:
                vpc vpcVar = (vpc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((de) obj4).dismiss();
                if (tL_error4 != null) {
                    vpcVar.a(null, tL_error4.text);
                    break;
                } else {
                    vpcVar.a(passkey, null);
                    break;
                }
            case 7:
                ((r11) obj4).b();
                ((md8) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                mv8 mv8Var = (mv8) obj3;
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
                premiumPreviewFragment.getMessagesController().y5(emojiStatus, null);
                mv8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                a59 a59Var = (a59) obj4;
                ArrayList arrayList4 = (ArrayList) obj;
                ArrayList arrayList5 = ((r8b) obj3).l;
                int size4 = arrayList5.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = ud8.b;
                        ykc M = ykc.M(ud8.class);
                        M.H = savedStarGift;
                        M.N(a59Var.h1 == savedStarGift.gift.id);
                        M.v = 1;
                        arrayList4.add(M);
                    }
                }
                break;
            case 10:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        jArr[0] = j2;
                        textView.setText(wi6.V(null, null, 2131742542, c.y(j2, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 11:
                jz5 jz5Var = (jz5) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                bm.r((qma) obj4);
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        r10 = j3;
                    }
                }
                jz5Var.a(Long.valueOf(r10));
                break;
            case 12:
                n5b n5bVar = (n5b) obj4;
                ArrayList arrayList6 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                l5b[] l5bVarArr = n5bVar.n;
                in5 in5Var = n5bVar.U;
                if (in5Var != null) {
                    in5Var.f(true);
                    n5bVar.U = null;
                }
                n5bVar.k0 = true;
                n5bVar.l0 = starGift == null;
                n5bVar.m0 = runnable;
                g5b g5bVar = new g5b(n5bVar.h);
                ArrayList arrayList7 = new ArrayList();
                for (int i9 = 0; i9 < l5bVarArr.length; i9++) {
                    l5b l5bVar4 = l5bVarArr[i9];
                    if (l5bVar4 != null) {
                        TL_stars.StarGift starGift2 = l5bVar4.r;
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
                    g5bVar.e(l5bVarArr[((Integer) arrayList7.get(0)).intValue()], 5, 0.0f);
                    g5bVar.d(false);
                    g5bVar.c(26.0f, -26.0f);
                    g5bVar.a(90);
                    g5bVar.d(true);
                    g5bVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    l5b l5bVar5 = l5bVarArr[0];
                    if (l5bVar5 != null) {
                        TL_stars.StarGift starGift3 = l5bVar5.r;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            g5bVar.e(l5bVar5, iArr[0], 0.0f);
                            g5bVar.c(25.0f, -22.0f);
                            i2 = 1;
                            l5bVar = l5bVarArr[1];
                            if (l5bVar != null) {
                                TL_stars.StarGift starGift4 = l5bVar.r;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        g5bVar.a(42);
                                    }
                                    g5bVar.e(l5bVarArr[1], iArr[i2], 0.0f);
                                    g5bVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            l5bVar2 = l5bVarArr[2];
                            if (l5bVar2 != null) {
                                TL_stars.StarGift starGift5 = l5bVar2.r;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        g5bVar.a(42);
                                    }
                                    g5bVar.e(l5bVarArr[2], iArr[i2], 180.0f);
                                    g5bVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            l5bVar3 = l5bVarArr[3];
                            if (l5bVar3 != null) {
                                TL_stars.StarGift starGift6 = l5bVar3.r;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        g5bVar.a(42);
                                    }
                                    g5bVar.e(l5bVarArr[3], iArr[i2], 0.0f);
                                    g5bVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            g5bVar.d(false);
                            g5bVar.a(40);
                            g5bVar.d(true);
                            g5bVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    l5bVar = l5bVarArr[1];
                    if (l5bVar != null) {
                    }
                    l5bVar2 = l5bVarArr[2];
                    if (l5bVar2 != null) {
                    }
                    l5bVar3 = l5bVarArr[3];
                    if (l5bVar3 != null) {
                    }
                    g5bVar.d(false);
                    g5bVar.a(40);
                    g5bVar.d(true);
                    g5bVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                f5b f5bVar = new f5b(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new b29(n5bVar, i10, starGift, (byte) 15));
                ArrayList arrayList8 = g5bVar.b;
                arrayList8.add(f5bVar);
                arrayList8.add(new f5b(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                g5bVar.d = new x3b((Object) n5bVar, (Object) starGift, (Object) arrayList6, (Object) runnable, (byte) 3);
                g5bVar.e = false;
                g5bVar.c = 0;
                g5bVar.l = false;
                int size5 = arrayList8.size();
                while (true) {
                    h5b h5bVar = g5bVar.a;
                    if (i3 >= size5) {
                        h5bVar.I = g5bVar;
                        g5bVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList8.get(i3);
                        i3++;
                        f5b f5bVar2 = (f5b) obj6;
                        int i13 = f5bVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = f5bVar2.f;
                            if (f != 0.0f) {
                                h5bVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((fbb) obj4).R0((ykc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                uab uabVar = (uab) obj4;
                ykc ykcVar = (ykc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (uabVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new j41((FrameLayout) uabVar.b, uabVar.H0).I(R.raw.stars_topup, wi6.M0(2131744640, null), bm.W2(wi6.G((int) ykcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        uabVar.R1.c(true);
                        a9b.v(uabVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new j41((FrameLayout) uabVar.b, uabVar.H0).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                vab vabVar = (vab) obj4;
                ykc ykcVar2 = (ykc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (vabVar.getContext() != null) {
                    vabVar.dismiss();
                    a9b.v(vabVar.a, false).Q(true);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if (bool2.booleanValue()) {
                            j41.b0(T).I(R.raw.stars_topup, wi6.M0(2131744640, null), bm.W2(wi6.G((int) ykcVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.L1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            j41.b0(T).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                qgc qgcVar = (qgc) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                agc agcVar = qgcVar.u1;
                pgc pgcVar = qgcVar.D1;
                qgcVar.h1 = null;
                if (tL_error5 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error5.text)) {
                    if (tL_textWithEntities2 != null) {
                        qgcVar.K1 = false;
                        TLRPC.TL_textWithEntities I0 = qgc.I0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                        fc7.b(valueOf, I0.entities, false, true, false, false, 0);
                        qgcVar.v1.setText(qgcVar.J0(valueOf));
                        pgcVar.D(agcVar);
                        break;
                    } else if (qgcVar.K1) {
                        qgcVar.dismiss();
                        xw7.e().k(xw7.X4, 1, wi6.M0(2131743423, null));
                        break;
                    } else {
                        m0c.x(null, 2131743423, new j41((FrameLayout) qgcVar.b, qgcVar.H0), null);
                        lgc lgcVar = qgcVar.s1.e;
                        String str3 = qgcVar.r1;
                        qgcVar.q1 = str3;
                        lgcVar.setText(qgc.G0(str3, null, null));
                        pgcVar.D(agcVar);
                        break;
                    }
                } else {
                    qgcVar.Q0();
                    break;
                }
                break;
            case 17:
                r71 r71Var = (r71) obj3;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                rlc rlcVar = ((qlc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error6 != null) {
                    rlcVar.getClass();
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                rlcVar.getClass();
                break;
            case 18:
                ArrayList arrayList9 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((ioc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList9.get(i15)).longValue() > 0) {
                            TLRPC.User Z1 = pk7.u1(i14).Z1((Long) arrayList9.get(i15));
                            if (Z1 != null) {
                                TLRPC.TL_recentStory tL_recentStory = (TLRPC.TL_recentStory) vector.objects.get(i15);
                                Z1.stories_max_id = tL_recentStory;
                                int i16 = Z1.flags2;
                                if (tL_recentStory != null) {
                                    Z1.flags2 = i16 | 32;
                                } else {
                                    Z1.flags2 = i16 & (-33);
                                }
                                arrayList10.add(Z1);
                            }
                        } else {
                            TLRPC.Chat M0 = pk7.u1(i14).M0((Long) arrayList9.get(i15));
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
                    en7.a0(i14).q1(arrayList10, arrayList11, true, true);
                    xw7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((h7d) obj4).g0((cqc) obj3, (j95) obj, (String) obj2);
                break;
            case 20:
                m8d m8dVar = (m8d) obj4;
                dv7 dv7Var = (dv7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    m8dVar.a0.setLoading(false);
                    break;
                } else {
                    dv7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                jcd jcdVar = (jcd) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                int i18 = jcdVar.a;
                if (webpagepreview != null) {
                    pk7.u1(i18).m4(webpagepreview.users, false);
                    pk7.u1(i18).f4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                jcdVar.b.put(str4, r12);
                ArrayList arrayList12 = (ArrayList) jcdVar.c.remove(str4);
                if (arrayList12 != null) {
                    int size6 = arrayList12.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList12.get(i3);
                        i3++;
                        ((vpc) obj7).a(r12, tL_error7);
                    }
                    break;
                }
                break;
        }
    }
}
