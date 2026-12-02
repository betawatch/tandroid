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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td7 implements ohc {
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
    @Override // ohc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList<TLRPC.Chat> arrayList;
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        uya uyaVar;
        uya uyaVar2;
        uya uyaVar3;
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
                jq7 jq7Var = (jq7) obj4;
                lp7 lp7Var = (lp7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = jq7Var.a;
                jq7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    jq7Var.h = true;
                    break;
                } else {
                    fg7.s1(i6).j4(messages_sponsoredmessages.users, false);
                    fg7.s1(i6).c4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    jq7Var.f = i;
                    if (!jq7Var.i) {
                        jq7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        jq7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList4 = messages_sponsoredmessages.messages;
                    int size3 = arrayList4.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList4.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            jq7Var.c.add(new iq7(tL_sponsoredMessage2));
                        }
                    }
                    lp7Var.run();
                    break;
                }
                break;
            case 4:
                ((boolean[]) obj4)[0] = true;
                ((yx0) obj3).dismiss();
                break;
            case 5:
                m18 m18Var = (m18) obj4;
                o54 o54Var = (o54) obj3;
                ((zg6) o54Var).r(m18Var.v1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                m18Var.a0(o54Var);
                break;
            case 6:
                ohc ohcVar = (ohc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((hd) obj4).dismiss();
                if (tL_error3 != null) {
                    ohcVar.a(null, tL_error3.text);
                    break;
                } else {
                    ohcVar.a(passkey, null);
                    break;
                }
            case 7:
                ((x01) obj4).b();
                ((o78) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                pp8 pp8Var = (pp8) obj3;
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
                pp8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                wy8 wy8Var = (wy8) obj4;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = ((a2b) obj3).l;
                int size4 = arrayList6.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList6.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = w78.b;
                        hdc L = hdc.L(w78.class);
                        L.H = savedStarGift;
                        L.M(wy8Var.h1 == savedStarGift.gift.id);
                        L.v = 1;
                        arrayList5.add(L);
                    }
                }
                break;
            case 10:
                lv5 lv5Var = (lv5) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                gl.r((vba) obj4);
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        r10 = j2;
                    }
                }
                lv5Var.a(Long.valueOf(r10));
                break;
            case 11:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(ue6.V(null, null, 2131742709, c.w(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 12:
                wya wyaVar = (wya) obj4;
                ArrayList arrayList7 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                uya[] uyaVarArr = wyaVar.n;
                kj5 kj5Var = wyaVar.U;
                if (kj5Var != null) {
                    kj5Var.f(true);
                    wyaVar.U = null;
                }
                wyaVar.j0 = true;
                wyaVar.k0 = starGift == null;
                wyaVar.l0 = runnable;
                pya pyaVar = new pya(wyaVar.h);
                ArrayList arrayList8 = new ArrayList();
                for (int i9 = 0; i9 < uyaVarArr.length; i9++) {
                    uya uyaVar4 = uyaVarArr[i9];
                    if (uyaVar4 != null) {
                        TL_stars.StarGift starGift2 = uyaVar4.h;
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
                    pyaVar.e(uyaVarArr[((Integer) arrayList8.get(0)).intValue()], 5, 0.0f);
                    pyaVar.d(false);
                    pyaVar.c(26.0f, -26.0f);
                    pyaVar.a(90);
                    pyaVar.d(true);
                    pyaVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    uya uyaVar5 = uyaVarArr[0];
                    if (uyaVar5 != null) {
                        TL_stars.StarGift starGift3 = uyaVar5.h;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            pyaVar.e(uyaVar5, iArr[0], 0.0f);
                            pyaVar.c(25.0f, -22.0f);
                            i2 = 1;
                            uyaVar = uyaVarArr[1];
                            if (uyaVar != null) {
                                TL_stars.StarGift starGift4 = uyaVar.h;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        pyaVar.a(42);
                                    }
                                    pyaVar.e(uyaVarArr[1], iArr[i2], 0.0f);
                                    pyaVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            uyaVar2 = uyaVarArr[2];
                            if (uyaVar2 != null) {
                                TL_stars.StarGift starGift5 = uyaVar2.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        pyaVar.a(42);
                                    }
                                    pyaVar.e(uyaVarArr[2], iArr[i2], 180.0f);
                                    pyaVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            uyaVar3 = uyaVarArr[3];
                            if (uyaVar3 != null) {
                                TL_stars.StarGift starGift6 = uyaVar3.h;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        pyaVar.a(42);
                                    }
                                    pyaVar.e(uyaVarArr[3], iArr[i2], 0.0f);
                                    pyaVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            pyaVar.d(false);
                            pyaVar.a(40);
                            pyaVar.d(true);
                            pyaVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    uyaVar = uyaVarArr[1];
                    if (uyaVar != null) {
                    }
                    uyaVar2 = uyaVarArr[2];
                    if (uyaVar2 != null) {
                    }
                    uyaVar3 = uyaVarArr[3];
                    if (uyaVar3 != null) {
                    }
                    pyaVar.d(false);
                    pyaVar.a(40);
                    pyaVar.d(true);
                    pyaVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                oya oyaVar = new oya(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new z39(wyaVar, i10, starGift, (byte) 13));
                ArrayList arrayList9 = pyaVar.b;
                arrayList9.add(oyaVar);
                arrayList9.add(new oya(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                pyaVar.d = new hxa((Object) wyaVar, (Object) starGift, (Object) arrayList7, (Object) runnable, (byte) 1);
                pyaVar.e = false;
                pyaVar.c = 0;
                pyaVar.l = false;
                int size5 = arrayList9.size();
                while (true) {
                    qya qyaVar = pyaVar.a;
                    if (i3 >= size5) {
                        qyaVar.I = pyaVar;
                        pyaVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList9.get(i3);
                        i3++;
                        oya oyaVar2 = (oya) obj6;
                        int i13 = oyaVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = oyaVar2.f;
                            if (f != 0.0f) {
                                qyaVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((m4b) obj4).Q0((hdc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                c4b c4bVar = (c4b) obj4;
                hdc hdcVar = (hdc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (c4bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new p31((FrameLayout) c4bVar.b, c4bVar.H0).I(R.raw.stars_topup, ue6.M0(2131744803, null), gl.T2(ue6.G((int) hdcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        c4bVar.R1.c(true);
                        j2b.v(c4bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new p31((FrameLayout) c4bVar.b, c4bVar.H0).Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                d4b d4bVar = (d4b) obj4;
                hdc hdcVar2 = (hdc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (d4bVar.getContext() != null) {
                    d4bVar.dismiss();
                    j2b.v(d4bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            p31.b0(S).I(R.raw.stars_topup, ue6.M0(2131744803, null), gl.T2(ue6.G((int) hdcVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            p31.b0(S).Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                w8c w8cVar = (w8c) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                g8c g8cVar = w8cVar.u1;
                v8c v8cVar = w8cVar.D1;
                w8cVar.h1 = null;
                if (tL_error4 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error4.text)) {
                    if (tL_textWithEntities2 != null) {
                        w8cVar.K1 = false;
                        TLRPC.TL_textWithEntities G0 = w8c.G0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                        z77.b(valueOf, G0.entities, false, true, false, false, 0);
                        w8cVar.v1.setText(w8cVar.H0(valueOf));
                        v8cVar.D(g8cVar);
                        break;
                    } else if (w8cVar.K1) {
                        w8cVar.dismiss();
                        or7.e().k(or7.S4, 1, ue6.M0(2131743588, null));
                        break;
                    } else {
                        psb.y(null, 2131743588, new p31((FrameLayout) w8cVar.b, w8cVar.H0), null);
                        r8c r8cVar = w8cVar.s1.e;
                        String str3 = w8cVar.r1;
                        w8cVar.q1 = str3;
                        r8cVar.setText(w8c.E0(str3, null, null));
                        v8cVar.D(g8cVar);
                        break;
                    }
                } else {
                    w8cVar.O0();
                    break;
                }
                break;
            case 17:
                u61 u61Var = (u61) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                aec aecVar = ((zdc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error5 != null) {
                    aecVar.getClass();
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                aecVar.getClass();
                break;
            case 18:
                ArrayList arrayList10 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((mgc) obj4).a.a;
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
                    or7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((syc) obj4).g0((vhc) obj3, (r55) obj, (String) obj2);
                break;
            case 20:
                xzc xzcVar = (xzc) obj4;
                mq7 mq7Var = (mq7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    xzcVar.a0.setLoading(false);
                    break;
                } else {
                    mq7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                q3d q3dVar = (q3d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                int i18 = q3dVar.a;
                if (webpagepreview != null) {
                    fg7.s1(i18).j4(webpagepreview.users, false);
                    fg7.s1(i18).c4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                q3dVar.b.put(str4, r12);
                ArrayList arrayList13 = (ArrayList) q3dVar.c.remove(str4);
                if (arrayList13 != null) {
                    int size6 = arrayList13.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList13.get(i3);
                        i3++;
                        ((ohc) obj7).a(r12, tL_error6);
                    }
                    break;
                }
                break;
        }
    }
}
