// default package

import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb7 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qb7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ab  */
    @Override // zec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList<TLRPC.Chat> arrayList;
        TLRPC.EmojiStatus emojiStatus;
        int i;
        hwa hwaVar;
        hwa hwaVar2;
        hwa hwaVar3;
        byte b = this.a;
        boolean z = true;
        int i2 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ce7 ce7Var = (ce7) obj4;
                cf2 cf2Var = (cf2) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                if (messages_chats != null) {
                    ce7Var.c4(messages_chats.chats, false);
                    arrayList = messages_chats.chats;
                    ce7Var.G4 = arrayList;
                } else {
                    arrayList = null;
                }
                cf2Var.a(arrayList);
                break;
            case 1:
                ce7 ce7Var2 = (ce7) obj4;
                lp2 lp2Var = (lp2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    ce7Var2.c4(peerLinkRequests.chats, false);
                    ce7Var2.j4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList2 = peerLinkRequests.requests;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList2.get(i3);
                        i3++;
                        long j = -fg3.n(communityPeerRequest.peer);
                        if (ce7Var2.N0(j) == null) {
                            ce7Var2.e3(0, j, true);
                        }
                    }
                    lp2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    lp2Var.a(null, tL_error);
                    break;
                }
            case 2:
                ce7 ce7Var3 = (ce7) obj4;
                oe3 oe3Var = (oe3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    ce7Var3.c4(participantJoinedChats.chats, false);
                    ce7Var3.j4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList3 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Long l = arrayList3.get(i4);
                        i4++;
                        long longValue = l.longValue();
                        if (ce7Var3.N0(longValue) == null) {
                            ce7Var3.e3(0, longValue, true);
                        }
                    }
                }
                oe3Var.a(participantJoinedChats, tL_error2);
                break;
            case 3:
                ((boolean[]) obj4)[0] = true;
                ((nx0) obj3).dismiss();
                break;
            case 4:
                az7 az7Var = (az7) obj4;
                q44 q44Var = (q44) obj3;
                ((xe6) q44Var).r(az7Var.p1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                az7Var.a0(q44Var);
                break;
            case 5:
                zec zecVar = (zec) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((hd) obj4).dismiss();
                if (tL_error3 != null) {
                    zecVar.a(null, tL_error3.text);
                    break;
                } else {
                    zecVar.a(passkey, null);
                    break;
                }
            case 6:
                ((m01) obj4).b();
                ((c58) obj3).a((Boolean) obj);
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                bn8 bn8Var = (bn8) obj3;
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
                bn8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 8:
                jw8 jw8Var = (jw8) obj4;
                ArrayList arrayList4 = (ArrayList) obj;
                ArrayList arrayList5 = ((nza) obj3).l;
                int size3 = arrayList5.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = arrayList5.get(i5);
                    i5++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i6 = l58.b;
                        tac K = tac.K(l58.class);
                        K.H = savedStarGift;
                        K.L(jw8Var.l1 == savedStarGift.gift.id);
                        K.v = 1;
                        arrayList4.add(K);
                    }
                }
                break;
            case 9:
                kt5 kt5Var = (kt5) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                gl.r((x9a) obj4);
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        r9 = j2;
                    }
                }
                kt5Var.a(Long.valueOf(r9));
                break;
            case 10:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(sc6.V(null, null, 2131742714, c.w(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 11:
                jwa jwaVar = (jwa) obj4;
                ArrayList arrayList6 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                hwa[] hwaVarArr = jwaVar.n;
                jh5 jh5Var = jwaVar.U;
                if (jh5Var != null) {
                    jh5Var.f(true);
                    jwaVar.U = null;
                }
                jwaVar.j0 = true;
                jwaVar.k0 = starGift == null;
                jwaVar.l0 = runnable;
                cwa cwaVar = new cwa(jwaVar.h);
                ArrayList arrayList7 = new ArrayList();
                for (int i7 = 0; i7 < hwaVarArr.length; i7++) {
                    hwa hwaVar4 = hwaVarArr[i7];
                    if (hwaVar4 != null) {
                        TL_stars.StarGift starGift2 = hwaVar4.h;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 != null) {
                            arrayList7.add(Integer.valueOf(i7));
                        }
                    }
                }
                int i8 = 4;
                int i9 = 40;
                if (arrayList7.size() == 1) {
                    cwaVar.e(hwaVarArr[((Integer) arrayList7.get(0)).intValue()], 5, 0.0f);
                    cwaVar.d(false);
                    cwaVar.c(26.0f, -26.0f);
                    cwaVar.a(90);
                    cwaVar.d(true);
                    cwaVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    hwa hwaVar5 = hwaVarArr[0];
                    if (hwaVar5 != null) {
                        TL_stars.StarGift starGift3 = hwaVar5.h;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            cwaVar.e(hwaVar5, iArr[0], 0.0f);
                            cwaVar.c(25.0f, -22.0f);
                            i = 1;
                            hwaVar = hwaVarArr[1];
                            if (hwaVar != null) {
                                TL_stars.StarGift starGift4 = hwaVar.h;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i > 0) {
                                        cwaVar.a(42);
                                    }
                                    cwaVar.e(hwaVarArr[1], iArr[i], 0.0f);
                                    cwaVar.c(25.0f, 31.0f);
                                    i++;
                                }
                            }
                            hwaVar2 = hwaVarArr[2];
                            if (hwaVar2 != null) {
                                TL_stars.StarGift starGift5 = hwaVar2.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i > 0) {
                                        cwaVar.a(42);
                                    }
                                    cwaVar.e(hwaVarArr[2], iArr[i], 180.0f);
                                    cwaVar.c(-36.0f, -36.0f);
                                    i++;
                                }
                            }
                            hwaVar3 = hwaVarArr[3];
                            if (hwaVar3 != null) {
                                TL_stars.StarGift starGift6 = hwaVar3.h;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i > 0) {
                                        cwaVar.a(42);
                                    }
                                    cwaVar.e(hwaVarArr[3], iArr[i], 0.0f);
                                    cwaVar.c(-31.0f, 31.0f);
                                    i++;
                                }
                            }
                            cwaVar.d(false);
                            cwaVar.a(40);
                            cwaVar.d(true);
                            cwaVar.a(40);
                            i8 = iArr[i];
                            i9 = 80;
                        }
                    }
                    i = 0;
                    hwaVar = hwaVarArr[1];
                    if (hwaVar != null) {
                    }
                    hwaVar2 = hwaVarArr[2];
                    if (hwaVar2 != null) {
                    }
                    hwaVar3 = hwaVarArr[3];
                    if (hwaVar3 != null) {
                    }
                    cwaVar.d(false);
                    cwaVar.a(40);
                    cwaVar.d(true);
                    cwaVar.a(40);
                    i8 = iArr[i];
                    i9 = 80;
                }
                int i10 = i9;
                bwa bwaVar = new bwa(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new i59(jwaVar, i8, starGift, (byte) 12));
                ArrayList arrayList8 = cwaVar.b;
                arrayList8.add(bwaVar);
                arrayList8.add(new bwa(4, 0.0f, 0.0f, i10, i8, -90.0f, null, null));
                cwaVar.d = new uua((Object) jwaVar, (Object) starGift, (Object) arrayList6, (Object) runnable, (byte) 1);
                cwaVar.e = false;
                cwaVar.c = 0;
                cwaVar.l = false;
                int size4 = arrayList8.size();
                while (true) {
                    dwa dwaVar = cwaVar.a;
                    if (i2 >= size4) {
                        dwaVar.I = cwaVar;
                        cwaVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList8.get(i2);
                        i2++;
                        bwa bwaVar2 = (bwa) obj6;
                        int i11 = bwaVar2.e;
                        if (i11 >= 0 && i11 < 6) {
                            float f = bwaVar2.f;
                            if (f != 0.0f) {
                                dwaVar.E[i11] = f;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((b2b) obj4).P0((tac) obj3, (Boolean) obj, (String) obj2);
                break;
            case 13:
                r1b r1bVar = (r1b) obj4;
                tac tacVar = (tac) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (r1bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new e31((FrameLayout) r1bVar.b, r1bVar.J0).I(R.raw.stars_topup, sc6.M0(2131744808, null), gl.T2(sc6.G((int) tacVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        r1bVar.V1.c(true);
                        wza.v(r1bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new e31((FrameLayout) r1bVar.b, r1bVar.J0).Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, str)).j();
                        break;
                    }
                }
                break;
            case 14:
                s1b s1bVar = (s1b) obj4;
                tac tacVar2 = (tac) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (s1bVar.getContext() != null) {
                    s1bVar.dismiss();
                    wza.v(s1bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            e31.b0(S).I(R.raw.stars_topup, sc6.M0(2131744808, null), gl.T2(sc6.G((int) tacVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            e31.b0(S).Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 15:
                i6c i6cVar = (i6c) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                s5c s5cVar = i6cVar.y1;
                h6c h6cVar = i6cVar.H1;
                i6cVar.l1 = null;
                if (tL_error4 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error4.text)) {
                    if (tL_textWithEntities2 != null) {
                        i6cVar.O1 = false;
                        TLRPC.TL_textWithEntities M0 = i6c.M0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0.text);
                        y57.b(valueOf, M0.entities, false, true, false, false, 0);
                        i6cVar.z1.setText(i6cVar.N0(valueOf));
                        h6cVar.D(s5cVar);
                        break;
                    } else if (i6cVar.O1) {
                        i6cVar.dismiss();
                        ep7.e().k(ep7.S4, 1, sc6.M0(2131743593, null));
                        break;
                    } else {
                        mqb.x(null, 2131743593, new e31((FrameLayout) i6cVar.b, i6cVar.J0), null);
                        d6c d6cVar = i6cVar.w1.e;
                        String str3 = i6cVar.v1;
                        i6cVar.u1 = str3;
                        d6cVar.setText(i6c.K0(str3, null, null));
                        h6cVar.D(s5cVar);
                        break;
                    }
                } else {
                    i6cVar.U0();
                    break;
                }
            case 16:
                j61 j61Var = (j61) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                mbc mbcVar = ((lbc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error5 != null) {
                    mbcVar.getClass();
                    z = false;
                }
                j61Var.a(Boolean.valueOf(z));
                mbcVar.getClass();
                break;
            case 17:
                ArrayList arrayList9 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i12 = ((ydc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    for (int i13 = 0; i13 < vector.objects.size(); i13++) {
                        if (((Long) arrayList9.get(i13)).longValue() > 0) {
                            TLRPC.User X1 = ce7.s1(i12).X1((Long) arrayList9.get(i13));
                            if (X1 != null) {
                                TLRPC.TL_recentStory tL_recentStory = (TLRPC.TL_recentStory) vector.objects.get(i13);
                                X1.stories_max_id = tL_recentStory;
                                int i14 = X1.flags2;
                                if (tL_recentStory != null) {
                                    X1.flags2 = i14 | 32;
                                } else {
                                    X1.flags2 = i14 & (-33);
                                }
                                arrayList10.add(X1);
                            }
                        } else {
                            TLRPC.Chat M02 = ce7.s1(i12).M0((Long) arrayList9.get(i13));
                            if (M02 != null) {
                                TLRPC.TL_recentStory tL_recentStory2 = (TLRPC.TL_recentStory) vector.objects.get(i13);
                                M02.stories_max_id = tL_recentStory2;
                                int i15 = M02.flags2;
                                if (tL_recentStory2 != null) {
                                    M02.flags2 = i15 | 16;
                                } else {
                                    M02.flags2 = i15 & (-17);
                                }
                                arrayList11.add(M02);
                            }
                        }
                    }
                    rg7.a0(i12).n1(arrayList10, arrayList11, true, true);
                    ep7.f(i12).k(2, 0);
                    break;
                }
                break;
            case 18:
                ((cwc) obj4).e0((gfc) obj3, (z35) obj, (String) obj2);
                break;
            case 19:
                hxc hxcVar = (hxc) obj4;
                uu7 uu7Var = (uu7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    hxcVar.a0.setLoading(false);
                    break;
                } else {
                    uu7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                u0d u0dVar = (u0d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                int i16 = u0dVar.a;
                if (webpagepreview != null) {
                    ce7.s1(i16).j4(webpagepreview.users, false);
                    ce7.s1(i16).c4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r11 = messageMedia.webpage;
                    }
                }
                u0dVar.b.put(str4, r11);
                ArrayList arrayList12 = (ArrayList) u0dVar.c.remove(str4);
                if (arrayList12 != null) {
                    int size5 = arrayList12.size();
                    while (i2 < size5) {
                        Object obj7 = arrayList12.get(i2);
                        i2++;
                        ((zec) obj7).a(r11, tL_error6);
                    }
                    break;
                }
                break;
        }
    }
}
