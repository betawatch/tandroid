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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc7 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sc7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ad  */
    @Override // ggc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList<TLRPC.Chat> arrayList;
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        pxa pxaVar;
        pxa pxaVar2;
        pxa pxaVar3;
        byte b = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ef7 ef7Var = (ef7) obj4;
                df2 df2Var = (df2) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                if (messages_chats != null) {
                    ef7Var.c4(messages_chats.chats, false);
                    arrayList = messages_chats.chats;
                    ef7Var.G4 = arrayList;
                } else {
                    arrayList = null;
                }
                df2Var.a(arrayList);
                break;
            case 1:
                ef7 ef7Var2 = (ef7) obj4;
                mp2 mp2Var = (mp2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    ef7Var2.c4(peerLinkRequests.chats, false);
                    ef7Var2.j4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList2 = peerLinkRequests.requests;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList2.get(i4);
                        i4++;
                        long j = -ig3.n(communityPeerRequest.peer);
                        if (ef7Var2.N0(j) == null) {
                            ef7Var2.e3(0, j, true);
                        }
                    }
                    mp2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    mp2Var.a(null, tL_error);
                    break;
                }
            case 2:
                ef7 ef7Var3 = (ef7) obj4;
                re3 re3Var = (re3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    ef7Var3.c4(participantJoinedChats.chats, false);
                    ef7Var3.j4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList3 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Long l = arrayList3.get(i5);
                        i5++;
                        long longValue = l.longValue();
                        if (ef7Var3.N0(longValue) == null) {
                            ef7Var3.e3(0, longValue, true);
                        }
                    }
                }
                re3Var.a(participantJoinedChats, tL_error2);
                break;
            case 3:
                gp7 gp7Var = (gp7) obj4;
                io7 io7Var = (io7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = gp7Var.a;
                gp7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    gp7Var.h = true;
                    break;
                } else {
                    ef7.s1(i6).j4(messages_sponsoredmessages.users, false);
                    ef7.s1(i6).c4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    gp7Var.f = i;
                    if (!gp7Var.i) {
                        gp7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        gp7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList4 = messages_sponsoredmessages.messages;
                    int size3 = arrayList4.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList4.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            gp7Var.c.add(new fp7(tL_sponsoredMessage2));
                        }
                    }
                    io7Var.run();
                    break;
                }
                break;
            case 4:
                ((boolean[]) obj4)[0] = true;
                ((nx0) obj3).dismiss();
                break;
            case 5:
                h08 h08Var = (h08) obj4;
                t44 t44Var = (t44) obj3;
                ((cg6) t44Var).r(h08Var.v1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                h08Var.a0(t44Var);
                break;
            case 6:
                ggc ggcVar = (ggc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((id) obj4).dismiss();
                if (tL_error3 != null) {
                    ggcVar.a(null, tL_error3.text);
                    break;
                } else {
                    ggcVar.a(passkey, null);
                    break;
                }
            case 7:
                ((m01) obj4).b();
                ((k68) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                jo8 jo8Var = (jo8) obj3;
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
                premiumPreviewFragment.getMessagesController().v5(emojiStatus, null);
                jo8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                sx8 sx8Var = (sx8) obj4;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = ((v0b) obj3).l;
                int size4 = arrayList6.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList6.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = s68.b;
                        acc K = acc.K(s68.class);
                        K.H = savedStarGift;
                        K.L(sx8Var.l1 == savedStarGift.gift.id);
                        K.v = 1;
                        arrayList5.add(K);
                    }
                }
                break;
            case 10:
                nu5 nu5Var = (nu5) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                hl.r((yaa) obj4);
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        r10 = j2;
                    }
                }
                nu5Var.a(Long.valueOf(r10));
                break;
            case 11:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(xd6.V(null, null, 2131742714, c.w(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 12:
                rxa rxaVar = (rxa) obj4;
                ArrayList arrayList7 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                pxa[] pxaVarArr = rxaVar.n;
                ni5 ni5Var = rxaVar.U;
                if (ni5Var != null) {
                    ni5Var.f(true);
                    rxaVar.U = null;
                }
                rxaVar.j0 = true;
                rxaVar.k0 = starGift == null;
                rxaVar.l0 = runnable;
                kxa kxaVar = new kxa(rxaVar.h);
                ArrayList arrayList8 = new ArrayList();
                for (int i9 = 0; i9 < pxaVarArr.length; i9++) {
                    pxa pxaVar4 = pxaVarArr[i9];
                    if (pxaVar4 != null) {
                        TL_stars.StarGift starGift2 = pxaVar4.h;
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
                    kxaVar.e(pxaVarArr[((Integer) arrayList8.get(0)).intValue()], 5, 0.0f);
                    kxaVar.d(false);
                    kxaVar.c(26.0f, -26.0f);
                    kxaVar.a(90);
                    kxaVar.d(true);
                    kxaVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    pxa pxaVar5 = pxaVarArr[0];
                    if (pxaVar5 != null) {
                        TL_stars.StarGift starGift3 = pxaVar5.h;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            kxaVar.e(pxaVar5, iArr[0], 0.0f);
                            kxaVar.c(25.0f, -22.0f);
                            i2 = 1;
                            pxaVar = pxaVarArr[1];
                            if (pxaVar != null) {
                                TL_stars.StarGift starGift4 = pxaVar.h;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        kxaVar.a(42);
                                    }
                                    kxaVar.e(pxaVarArr[1], iArr[i2], 0.0f);
                                    kxaVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            pxaVar2 = pxaVarArr[2];
                            if (pxaVar2 != null) {
                                TL_stars.StarGift starGift5 = pxaVar2.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        kxaVar.a(42);
                                    }
                                    kxaVar.e(pxaVarArr[2], iArr[i2], 180.0f);
                                    kxaVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            pxaVar3 = pxaVarArr[3];
                            if (pxaVar3 != null) {
                                TL_stars.StarGift starGift6 = pxaVar3.h;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        kxaVar.a(42);
                                    }
                                    kxaVar.e(pxaVarArr[3], iArr[i2], 0.0f);
                                    kxaVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            kxaVar.d(false);
                            kxaVar.a(40);
                            kxaVar.d(true);
                            kxaVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    pxaVar = pxaVarArr[1];
                    if (pxaVar != null) {
                    }
                    pxaVar2 = pxaVarArr[2];
                    if (pxaVar2 != null) {
                    }
                    pxaVar3 = pxaVarArr[3];
                    if (pxaVar3 != null) {
                    }
                    kxaVar.d(false);
                    kxaVar.a(40);
                    kxaVar.d(true);
                    kxaVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                jxa jxaVar = new jxa(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new o69(rxaVar, i10, starGift, (byte) 12));
                ArrayList arrayList9 = kxaVar.b;
                arrayList9.add(jxaVar);
                arrayList9.add(new jxa(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                kxaVar.d = new cwa((Object) rxaVar, (Object) starGift, (Object) arrayList7, (Object) runnable, (byte) 1);
                kxaVar.e = false;
                kxaVar.c = 0;
                kxaVar.l = false;
                int size5 = arrayList9.size();
                while (true) {
                    lxa lxaVar = kxaVar.a;
                    if (i3 >= size5) {
                        lxaVar.I = kxaVar;
                        kxaVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList9.get(i3);
                        i3++;
                        jxa jxaVar2 = (jxa) obj6;
                        int i13 = jxaVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = jxaVar2.f;
                            if (f != 0.0f) {
                                lxaVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((h3b) obj4).P0((acc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                x2b x2bVar = (x2b) obj4;
                acc accVar = (acc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (x2bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new e31((FrameLayout) x2bVar.b, x2bVar.J0).I(R.raw.stars_topup, xd6.M0(2131744808, null), hl.T2(xd6.G((int) accVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        x2bVar.V1.c(true);
                        e1b.v(x2bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new e31((FrameLayout) x2bVar.b, x2bVar.J0).Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                y2b y2bVar = (y2b) obj4;
                acc accVar2 = (acc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (y2bVar.getContext() != null) {
                    y2bVar.dismiss();
                    e1b.v(y2bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            e31.b0(S).I(R.raw.stars_topup, xd6.M0(2131744808, null), hl.T2(xd6.G((int) accVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            e31.b0(S).Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                p7c p7cVar = (p7c) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                z6c z6cVar = p7cVar.y1;
                o7c o7cVar = p7cVar.H1;
                p7cVar.l1 = null;
                if (tL_error4 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error4.text)) {
                    if (tL_textWithEntities2 != null) {
                        p7cVar.O1 = false;
                        TLRPC.TL_textWithEntities M0 = p7c.M0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0.text);
                        a77.b(valueOf, M0.entities, false, true, false, false, 0);
                        p7cVar.z1.setText(p7cVar.N0(valueOf));
                        o7cVar.D(z6cVar);
                        break;
                    } else if (p7cVar.O1) {
                        p7cVar.dismiss();
                        lq7.e().k(lq7.S4, 1, xd6.M0(2131743593, null));
                        break;
                    } else {
                        irb.y(null, 2131743593, new e31((FrameLayout) p7cVar.b, p7cVar.J0), null);
                        k7c k7cVar = p7cVar.w1.e;
                        String str3 = p7cVar.v1;
                        p7cVar.u1 = str3;
                        k7cVar.setText(p7c.K0(str3, null, null));
                        o7cVar.D(z6cVar);
                        break;
                    }
                } else {
                    p7cVar.U0();
                    break;
                }
                break;
            case 17:
                j61 j61Var = (j61) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                tcc tccVar = ((scc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error5 != null) {
                    tccVar.getClass();
                    z = false;
                }
                j61Var.a(Boolean.valueOf(z));
                tccVar.getClass();
                break;
            case 18:
                ArrayList arrayList10 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((ffc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList10.get(i15)).longValue() > 0) {
                            TLRPC.User X1 = ef7.s1(i14).X1((Long) arrayList10.get(i15));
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
                            TLRPC.Chat M02 = ef7.s1(i14).M0((Long) arrayList10.get(i15));
                            if (M02 != null) {
                                TLRPC.TL_recentStory tL_recentStory2 = (TLRPC.TL_recentStory) vector.objects.get(i15);
                                M02.stories_max_id = tL_recentStory2;
                                int i17 = M02.flags2;
                                if (tL_recentStory2 != null) {
                                    M02.flags2 = i17 | 16;
                                } else {
                                    M02.flags2 = i17 & (-17);
                                }
                                arrayList12.add(M02);
                            }
                        }
                    }
                    uh7.a0(i14).n1(arrayList11, arrayList12, true, true);
                    lq7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((nxc) obj4).f0((ngc) obj3, (u45) obj, (String) obj2);
                break;
            case 20:
                syc sycVar = (syc) obj4;
                jp7 jp7Var = (jp7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    sycVar.a0.setLoading(false);
                    break;
                } else {
                    jp7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                m2d m2dVar = (m2d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                int i18 = m2dVar.a;
                if (webpagepreview != null) {
                    ef7.s1(i18).j4(webpagepreview.users, false);
                    ef7.s1(i18).c4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                m2dVar.b.put(str4, r12);
                ArrayList arrayList13 = (ArrayList) m2dVar.c.remove(str4);
                if (arrayList13 != null) {
                    int size6 = arrayList13.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList13.get(i3);
                        i3++;
                        ((ggc) obj7).a(r12, tL_error6);
                    }
                    break;
                }
                break;
        }
    }
}
