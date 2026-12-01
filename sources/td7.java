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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td7 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ td7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ad  */
    @Override // lhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList<TLRPC.Chat> arrayList;
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        tya tyaVar;
        tya tyaVar2;
        tya tyaVar3;
        byte b = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                fg7 fg7Var = (fg7) obj4;
                wf2 wf2Var = (wf2) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                if (messages_chats != null) {
                    fg7Var.c4(messages_chats.chats, false);
                    arrayList = messages_chats.chats;
                    fg7Var.G4 = arrayList;
                } else {
                    arrayList = null;
                }
                wf2Var.a(arrayList);
                break;
            case 1:
                fg7 fg7Var2 = (fg7) obj4;
                fq2 fq2Var = (fq2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    fg7Var2.c4(peerLinkRequests.chats, false);
                    fg7Var2.j4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList2 = peerLinkRequests.requests;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList2.get(i4);
                        i4++;
                        long j = -bh3.n(communityPeerRequest.peer);
                        if (fg7Var2.N0(j) == null) {
                            fg7Var2.e3(0, j, true);
                        }
                    }
                    fq2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    fq2Var.a(null, tL_error);
                    break;
                }
            case 2:
                fg7 fg7Var3 = (fg7) obj4;
                lf3 lf3Var = (lf3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    fg7Var3.c4(participantJoinedChats.chats, false);
                    fg7Var3.j4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList3 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Long l = arrayList3.get(i5);
                        i5++;
                        long longValue = l.longValue();
                        if (fg7Var3.N0(longValue) == null) {
                            fg7Var3.e3(0, longValue, true);
                        }
                    }
                }
                lf3Var.a(participantJoinedChats, tL_error2);
                break;
            case 3:
                iq7 iq7Var = (iq7) obj4;
                ip7 ip7Var = (ip7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = iq7Var.a;
                iq7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    iq7Var.h = true;
                    break;
                } else {
                    fg7.s1(i6).j4(messages_sponsoredmessages.users, false);
                    fg7.s1(i6).c4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    iq7Var.f = i;
                    if (!iq7Var.i) {
                        iq7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        iq7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList4 = messages_sponsoredmessages.messages;
                    int size3 = arrayList4.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList4.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            iq7Var.c.add(new hq7(tL_sponsoredMessage2));
                        }
                    }
                    ip7Var.run();
                    break;
                }
                break;
            case 4:
                ((boolean[]) obj4)[0] = true;
                ((yx0) obj3).dismiss();
                break;
            case 5:
                l18 l18Var = (l18) obj4;
                p54 p54Var = (p54) obj3;
                ((ah6) p54Var).r(l18Var.v1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                l18Var.a0(p54Var);
                break;
            case 6:
                lhc lhcVar = (lhc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((hd) obj4).dismiss();
                if (tL_error3 != null) {
                    lhcVar.a(null, tL_error3.text);
                    break;
                } else {
                    lhcVar.a(passkey, null);
                    break;
                }
            case 7:
                ((x01) obj4).b();
                ((n78) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                op8 op8Var = (op8) obj3;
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
                op8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                vy8 vy8Var = (vy8) obj4;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = ((z1b) obj3).l;
                int size4 = arrayList6.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList6.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = v78.b;
                        fdc L = fdc.L(v78.class);
                        L.H = savedStarGift;
                        L.M(vy8Var.h1 == savedStarGift.gift.id);
                        L.v = 1;
                        arrayList5.add(L);
                    }
                }
                break;
            case 10:
                mv5 mv5Var = (mv5) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                gl.r((bca) obj4);
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        r10 = j2;
                    }
                }
                mv5Var.a(Long.valueOf(r10));
                break;
            case 11:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(ve6.V(null, null, 2131742714, c.w(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 12:
                vya vyaVar = (vya) obj4;
                ArrayList arrayList7 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                tya[] tyaVarArr = vyaVar.n;
                lj5 lj5Var = vyaVar.U;
                if (lj5Var != null) {
                    lj5Var.f(true);
                    vyaVar.U = null;
                }
                vyaVar.j0 = true;
                vyaVar.k0 = starGift == null;
                vyaVar.l0 = runnable;
                oya oyaVar = new oya(vyaVar.h);
                ArrayList arrayList8 = new ArrayList();
                for (int i9 = 0; i9 < tyaVarArr.length; i9++) {
                    tya tyaVar4 = tyaVarArr[i9];
                    if (tyaVar4 != null) {
                        TL_stars.StarGift starGift2 = tyaVar4.h;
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
                    oyaVar.e(tyaVarArr[((Integer) arrayList8.get(0)).intValue()], 5, 0.0f);
                    oyaVar.d(false);
                    oyaVar.c(26.0f, -26.0f);
                    oyaVar.a(90);
                    oyaVar.d(true);
                    oyaVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    tya tyaVar5 = tyaVarArr[0];
                    if (tyaVar5 != null) {
                        TL_stars.StarGift starGift3 = tyaVar5.h;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            oyaVar.e(tyaVar5, iArr[0], 0.0f);
                            oyaVar.c(25.0f, -22.0f);
                            i2 = 1;
                            tyaVar = tyaVarArr[1];
                            if (tyaVar != null) {
                                TL_stars.StarGift starGift4 = tyaVar.h;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        oyaVar.a(42);
                                    }
                                    oyaVar.e(tyaVarArr[1], iArr[i2], 0.0f);
                                    oyaVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            tyaVar2 = tyaVarArr[2];
                            if (tyaVar2 != null) {
                                TL_stars.StarGift starGift5 = tyaVar2.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        oyaVar.a(42);
                                    }
                                    oyaVar.e(tyaVarArr[2], iArr[i2], 180.0f);
                                    oyaVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            tyaVar3 = tyaVarArr[3];
                            if (tyaVar3 != null) {
                                TL_stars.StarGift starGift6 = tyaVar3.h;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        oyaVar.a(42);
                                    }
                                    oyaVar.e(tyaVarArr[3], iArr[i2], 0.0f);
                                    oyaVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            oyaVar.d(false);
                            oyaVar.a(40);
                            oyaVar.d(true);
                            oyaVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    tyaVar = tyaVarArr[1];
                    if (tyaVar != null) {
                    }
                    tyaVar2 = tyaVarArr[2];
                    if (tyaVar2 != null) {
                    }
                    tyaVar3 = tyaVarArr[3];
                    if (tyaVar3 != null) {
                    }
                    oyaVar.d(false);
                    oyaVar.a(40);
                    oyaVar.d(true);
                    oyaVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                nya nyaVar = new nya(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new q79(vyaVar, i10, starGift, (byte) 12));
                ArrayList arrayList9 = oyaVar.b;
                arrayList9.add(nyaVar);
                arrayList9.add(new nya(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                oyaVar.d = new gxa((Object) vyaVar, (Object) starGift, (Object) arrayList7, (Object) runnable, (byte) 1);
                oyaVar.e = false;
                oyaVar.c = 0;
                oyaVar.l = false;
                int size5 = arrayList9.size();
                while (true) {
                    pya pyaVar = oyaVar.a;
                    if (i3 >= size5) {
                        pyaVar.I = oyaVar;
                        oyaVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList9.get(i3);
                        i3++;
                        nya nyaVar2 = (nya) obj6;
                        int i13 = nyaVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = nyaVar2.f;
                            if (f != 0.0f) {
                                pyaVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((l4b) obj4).P0((fdc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                b4b b4bVar = (b4b) obj4;
                fdc fdcVar = (fdc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (b4bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new p31((FrameLayout) b4bVar.b, b4bVar.H0).I(R.raw.stars_topup, ve6.M0(2131744808, null), gl.T2(ve6.G((int) fdcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        b4bVar.R1.c(true);
                        i2b.v(b4bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new p31((FrameLayout) b4bVar.b, b4bVar.H0).Q(R.raw.error, 36, ve6.a0(null, null, 2131743525, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                c4b c4bVar = (c4b) obj4;
                fdc fdcVar2 = (fdc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (c4bVar.getContext() != null) {
                    c4bVar.dismiss();
                    i2b.v(c4bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            p31.b0(S).I(R.raw.stars_topup, ve6.M0(2131744808, null), gl.T2(ve6.G((int) fdcVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            p31.b0(S).Q(R.raw.error, 36, ve6.a0(null, null, 2131743525, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                u8c u8cVar = (u8c) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                e8c e8cVar = u8cVar.u1;
                t8c t8cVar = u8cVar.D1;
                u8cVar.h1 = null;
                if (tL_error4 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error4.text)) {
                    if (tL_textWithEntities2 != null) {
                        u8cVar.K1 = false;
                        TLRPC.TL_textWithEntities G0 = u8c.G0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                        a87.b(valueOf, G0.entities, false, true, false, false, 0);
                        u8cVar.v1.setText(u8cVar.H0(valueOf));
                        t8cVar.D(e8cVar);
                        break;
                    } else if (u8cVar.K1) {
                        u8cVar.dismiss();
                        nr7.e().k(nr7.S4, 1, ve6.M0(2131743593, null));
                        break;
                    } else {
                        nsb.y(null, 2131743593, new p31((FrameLayout) u8cVar.b, u8cVar.H0), null);
                        p8c p8cVar = u8cVar.s1.e;
                        String str3 = u8cVar.r1;
                        u8cVar.q1 = str3;
                        p8cVar.setText(u8c.E0(str3, null, null));
                        t8cVar.D(e8cVar);
                        break;
                    }
                } else {
                    u8cVar.O0();
                    break;
                }
                break;
            case 17:
                u61 u61Var = (u61) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ydc ydcVar = ((xdc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error5 != null) {
                    ydcVar.getClass();
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                ydcVar.getClass();
                break;
            case 18:
                ArrayList arrayList10 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((kgc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList10.get(i15)).longValue() > 0) {
                            TLRPC.User X1 = fg7.s1(i14).X1((Long) arrayList10.get(i15));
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
                            TLRPC.Chat M0 = fg7.s1(i14).M0((Long) arrayList10.get(i15));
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
                    vi7.a0(i14).n1(arrayList11, arrayList12, true, true);
                    nr7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((ryc) obj4).f0((shc) obj3, (s55) obj, (String) obj2);
                break;
            case 20:
                vzc vzcVar = (vzc) obj4;
                lq7 lq7Var = (lq7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    vzcVar.a0.setLoading(false);
                    break;
                } else {
                    lq7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                p3d p3dVar = (p3d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                int i18 = p3dVar.a;
                if (webpagepreview != null) {
                    fg7.s1(i18).j4(webpagepreview.users, false);
                    fg7.s1(i18).c4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                p3dVar.b.put(str4, r12);
                ArrayList arrayList13 = (ArrayList) p3dVar.c.remove(str4);
                if (arrayList13 != null) {
                    int size6 = arrayList13.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList13.get(i3);
                        i3++;
                        ((lhc) obj7).a(r12, tL_error6);
                    }
                    break;
                }
                break;
        }
    }
}
