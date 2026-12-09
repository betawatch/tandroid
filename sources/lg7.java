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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg7 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lg7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ad  */
    @Override // zkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList<TLRPC.Chat> arrayList;
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        e2b e2bVar;
        e2b e2bVar2;
        e2b e2bVar3;
        byte b = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                xi7 xi7Var = (xi7) obj4;
                sg2 sg2Var = (sg2) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                if (messages_chats != null) {
                    xi7Var.d4(messages_chats.chats, false);
                    arrayList = messages_chats.chats;
                    xi7Var.K4 = arrayList;
                } else {
                    arrayList = null;
                }
                sg2Var.a(arrayList);
                break;
            case 1:
                xi7 xi7Var2 = (xi7) obj4;
                cr2 cr2Var = (cr2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    xi7Var2.d4(peerLinkRequests.chats, false);
                    xi7Var2.k4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList2 = peerLinkRequests.requests;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList2.get(i4);
                        i4++;
                        long j = -gi3.n(communityPeerRequest.peer);
                        if (xi7Var2.N0(j) == null) {
                            xi7Var2.e3(0, j, true);
                        }
                    }
                    cr2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    cr2Var.a(null, tL_error);
                    break;
                }
            case 2:
                xi7 xi7Var3 = (xi7) obj4;
                pg3 pg3Var = (pg3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    xi7Var3.d4(participantJoinedChats.chats, false);
                    xi7Var3.k4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList3 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Long l = arrayList3.get(i5);
                        i5++;
                        long longValue = l.longValue();
                        if (xi7Var3.N0(longValue) == null) {
                            xi7Var3.e3(0, longValue, true);
                        }
                    }
                }
                pg3Var.a(participantJoinedChats, tL_error2);
                break;
            case 3:
                bt7 bt7Var = (bt7) obj4;
                yr7 yr7Var = (yr7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = bt7Var.a;
                bt7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    bt7Var.h = true;
                    break;
                } else {
                    xi7.s1(i6).k4(messages_sponsoredmessages.users, false);
                    xi7.s1(i6).d4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    bt7Var.f = i;
                    if (!bt7Var.i) {
                        bt7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        bt7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList4 = messages_sponsoredmessages.messages;
                    int size3 = arrayList4.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList4.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            bt7Var.c.add(new at7(tL_sponsoredMessage2));
                        }
                    }
                    yr7Var.run();
                    break;
                }
                break;
            case 4:
                ((boolean[]) obj4)[0] = true;
                ((vy0) obj3).dismiss();
                break;
            case 5:
                y48 y48Var = (y48) obj4;
                r64 r64Var = (r64) obj3;
                ((pj6) r64Var).r(y48Var.f1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                y48Var.U(r64Var);
                break;
            case 6:
                zkc zkcVar = (zkc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj4).dismiss();
                if (tL_error3 != null) {
                    zkcVar.a(null, tL_error3.text);
                    break;
                } else {
                    zkcVar.a(passkey, null);
                    break;
                }
            case 7:
                ((u11) obj4).b();
                ((ya8) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                zs8 zs8Var = (zs8) obj3;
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
                zs8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                n29 n29Var = (n29) obj4;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = ((j5b) obj3).l;
                int size4 = arrayList6.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList6.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = gb8.b;
                        sgc L = sgc.L(gb8.class);
                        L.H = savedStarGift;
                        L.M(n29Var.h1 == savedStarGift.gift.id);
                        L.v = 1;
                        arrayList5.add(L);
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
                        textView.setText(kh6.V(null, null, 2131742655, c.w(j2, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 11:
                zx5 zx5Var = (zx5) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                bm.r((fqa) obj4);
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        r10 = j3;
                    }
                }
                zx5Var.a(Long.valueOf(r10));
                break;
            case 12:
                g2b g2bVar = (g2b) obj4;
                ArrayList arrayList7 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                e2b[] e2bVarArr = g2bVar.n;
                yl5 yl5Var = g2bVar.U;
                if (yl5Var != null) {
                    yl5Var.f(true);
                    g2bVar.U = null;
                }
                g2bVar.j0 = true;
                g2bVar.k0 = starGift == null;
                g2bVar.l0 = runnable;
                z1b z1bVar = new z1b(g2bVar.h);
                ArrayList arrayList8 = new ArrayList();
                for (int i9 = 0; i9 < e2bVarArr.length; i9++) {
                    e2b e2bVar4 = e2bVarArr[i9];
                    if (e2bVar4 != null) {
                        TL_stars.StarGift starGift2 = e2bVar4.h;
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
                    z1bVar.e(e2bVarArr[((Integer) arrayList8.get(0)).intValue()], 5, 0.0f);
                    z1bVar.d(false);
                    z1bVar.c(26.0f, -26.0f);
                    z1bVar.a(90);
                    z1bVar.d(true);
                    z1bVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    e2b e2bVar5 = e2bVarArr[0];
                    if (e2bVar5 != null) {
                        TL_stars.StarGift starGift3 = e2bVar5.h;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            z1bVar.e(e2bVar5, iArr[0], 0.0f);
                            z1bVar.c(25.0f, -22.0f);
                            i2 = 1;
                            e2bVar = e2bVarArr[1];
                            if (e2bVar != null) {
                                TL_stars.StarGift starGift4 = e2bVar.h;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        z1bVar.a(42);
                                    }
                                    z1bVar.e(e2bVarArr[1], iArr[i2], 0.0f);
                                    z1bVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            e2bVar2 = e2bVarArr[2];
                            if (e2bVar2 != null) {
                                TL_stars.StarGift starGift5 = e2bVar2.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        z1bVar.a(42);
                                    }
                                    z1bVar.e(e2bVarArr[2], iArr[i2], 180.0f);
                                    z1bVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            e2bVar3 = e2bVarArr[3];
                            if (e2bVar3 != null) {
                                TL_stars.StarGift starGift6 = e2bVar3.h;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        z1bVar.a(42);
                                    }
                                    z1bVar.e(e2bVarArr[3], iArr[i2], 0.0f);
                                    z1bVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            z1bVar.d(false);
                            z1bVar.a(40);
                            z1bVar.d(true);
                            z1bVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    e2bVar = e2bVarArr[1];
                    if (e2bVar != null) {
                    }
                    e2bVar2 = e2bVarArr[2];
                    if (e2bVar2 != null) {
                    }
                    e2bVar3 = e2bVarArr[3];
                    if (e2bVar3 != null) {
                    }
                    z1bVar.d(false);
                    z1bVar.a(40);
                    z1bVar.d(true);
                    z1bVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                y1b y1bVar = new y1b(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new qz8(g2bVar, i10, starGift, (byte) 15));
                ArrayList arrayList9 = z1bVar.b;
                arrayList9.add(y1bVar);
                arrayList9.add(new y1b(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                z1bVar.d = new x0b((Object) g2bVar, (Object) starGift, (Object) arrayList7, (Object) runnable, (byte) 1);
                z1bVar.e = false;
                z1bVar.c = 0;
                z1bVar.l = false;
                int size5 = arrayList9.size();
                while (true) {
                    a2b a2bVar = z1bVar.a;
                    if (i3 >= size5) {
                        a2bVar.I = z1bVar;
                        z1bVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList9.get(i3);
                        i3++;
                        y1b y1bVar2 = (y1b) obj6;
                        int i13 = y1bVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = y1bVar2.f;
                            if (f != 0.0f) {
                                a2bVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((y7b) obj4).Q0((sgc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                m7b m7bVar = (m7b) obj4;
                sgc sgcVar = (sgc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (m7bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new m41((FrameLayout) m7bVar.b, m7bVar.H0).I(R.raw.stars_topup, kh6.M0(2131744749, null), bm.V2(kh6.G((int) sgcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        m7bVar.R1.c(true);
                        s5b.v(m7bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new m41((FrameLayout) m7bVar.b, m7bVar.H0).Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                o7b o7bVar = (o7b) obj4;
                sgc sgcVar2 = (sgc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (o7bVar.getContext() != null) {
                    o7bVar.dismiss();
                    s5b.v(o7bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            m41.b0(S).I(R.raw.stars_topup, kh6.M0(2131744749, null), bm.V2(kh6.G((int) sgcVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            m41.b0(S).Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                dcc dccVar = (dcc) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                nbc nbcVar = dccVar.u1;
                ccc cccVar = dccVar.D1;
                dccVar.h1 = null;
                if (tL_error4 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error4.text)) {
                    if (tL_textWithEntities2 != null) {
                        dccVar.K1 = false;
                        TLRPC.TL_textWithEntities H0 = dcc.H0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                        pa7.b(valueOf, H0.entities, false, true, false, false, 0);
                        dccVar.v1.setText(dccVar.I0(valueOf));
                        cccVar.D(nbcVar);
                        break;
                    } else if (dccVar.K1) {
                        dccVar.dismiss();
                        dv7.e().k(dv7.U4, 1, kh6.M0(2131743534, null));
                        break;
                    } else {
                        kwb.x(null, 2131743534, new m41((FrameLayout) dccVar.b, dccVar.H0), null);
                        ybc ybcVar = dccVar.s1.e;
                        String str3 = dccVar.r1;
                        dccVar.q1 = str3;
                        ybcVar.setText(dcc.F0(str3, null, null, false));
                        cccVar.D(nbcVar);
                        break;
                    }
                } else {
                    dccVar.P0();
                    break;
                }
                break;
            case 17:
                r71 r71Var = (r71) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                lhc lhcVar = ((khc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error5 != null) {
                    lhcVar.getClass();
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                lhcVar.getClass();
                break;
            case 18:
                ArrayList arrayList10 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((xjc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList10.get(i15)).longValue() > 0) {
                            TLRPC.User X1 = xi7.s1(i14).X1((Long) arrayList10.get(i15));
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
                            TLRPC.Chat M0 = xi7.s1(i14).M0((Long) arrayList10.get(i15));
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
                    ml7.a0(i14).o1(arrayList11, arrayList12, true, true);
                    dv7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((c2d) obj4).g0((glc) obj3, (h85) obj, (String) obj2);
                break;
            case 20:
                i3d i3dVar = (i3d) obj4;
                cg7 cg7Var = (cg7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    i3dVar.a0.setLoading(false);
                    break;
                } else {
                    cg7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                f7d f7dVar = (f7d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                int i18 = f7dVar.a;
                if (webpagepreview != null) {
                    xi7.s1(i18).k4(webpagepreview.users, false);
                    xi7.s1(i18).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                f7dVar.b.put(str4, r12);
                ArrayList arrayList13 = (ArrayList) f7dVar.c.remove(str4);
                if (arrayList13 != null) {
                    int size6 = arrayList13.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList13.get(i3);
                        i3++;
                        ((zkc) obj7).a(r12, tL_error6);
                    }
                    break;
                }
                break;
        }
    }
}
