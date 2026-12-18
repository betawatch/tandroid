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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tm7 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tm7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ad  */
    @Override // rvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        mbb mbbVar;
        mbb mbbVar2;
        mbb mbbVar3;
        byte b = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ep7 ep7Var = (ep7) obj4;
                ss2 ss2Var = (ss2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    ep7Var.d4(peerLinkRequests.chats, false);
                    ep7Var.k4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList = peerLinkRequests.requests;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList.get(i4);
                        i4++;
                        long j = -gl3.n(communityPeerRequest.peer);
                        if (ep7Var.N0(j) == null) {
                            ep7Var.e3(0, j, true);
                        }
                    }
                    ss2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    ss2Var.a(null, tL_error);
                    break;
                }
            case 1:
                ep7 ep7Var2 = (ep7) obj4;
                pj3 pj3Var = (pj3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    ep7Var2.d4(participantJoinedChats.chats, false);
                    ep7Var2.k4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList2 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Long l = arrayList2.get(i5);
                        i5++;
                        long longValue = l.longValue();
                        if (ep7Var2.N0(longValue) == null) {
                            ep7Var2.e3(0, longValue, true);
                        }
                    }
                }
                pj3Var.a(participantJoinedChats, tL_error2);
                break;
            case 2:
                rz7 rz7Var = (rz7) obj4;
                py7 py7Var = (py7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = rz7Var.a;
                rz7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    rz7Var.h = true;
                    break;
                } else {
                    ep7.s1(i6).k4(messages_sponsoredmessages.users, false);
                    ep7.s1(i6).d4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    rz7Var.f = i;
                    if (!rz7Var.i) {
                        rz7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        rz7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList3 = messages_sponsoredmessages.messages;
                    int size3 = arrayList3.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList3.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            rz7Var.c.add(new qz7(tL_sponsoredMessage2));
                        }
                    }
                    py7Var.run();
                    break;
                }
                break;
            case 3:
                ((boolean[]) obj4)[0] = true;
                ((jz0) obj3).dismiss();
                break;
            case 4:
                r58 r58Var = (r58) obj4;
                e eVar = (e) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ep7.s1(r58Var.c).Z3(updates, false);
                }
                if (tL_error3 != null) {
                    cm.f3(new j18(eVar, tL_error3, (byte) 9));
                    break;
                }
                break;
            case 5:
                ic8 ic8Var = (ic8) obj4;
                ca4 ca4Var = (ca4) obj3;
                ((up6) ca4Var).r(ic8Var.j1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                ic8Var.U(ca4Var);
                break;
            case 6:
                rvc rvcVar = (rvc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ee) obj4).dismiss();
                if (tL_error4 != null) {
                    rvcVar.a(null, tL_error4.text);
                    break;
                } else {
                    rvcVar.a(passkey, null);
                    break;
                }
            case 7:
                ((k21) obj4).b();
                ((oi8) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                n09 n09Var = (n09) obj3;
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
                n09Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                da9 da9Var = (da9) obj4;
                ArrayList arrayList4 = (ArrayList) obj;
                ArrayList arrayList5 = ((reb) obj3).l;
                int size4 = arrayList5.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = wi8.b;
                        zqc M = zqc.M(wi8.class);
                        M.H = savedStarGift;
                        M.N(da9Var.k1 == savedStarGift.gift.id);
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
                        textView.setText(on6.V(null, null, 2131742587, c.w(j2, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 11:
                b46 b46Var = (b46) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                cm.r((gka) obj4);
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        r10 = j3;
                    }
                }
                b46Var.a(Long.valueOf(r10));
                break;
            case 12:
                obb obbVar = (obb) obj4;
                ArrayList arrayList6 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                mbb[] mbbVarArr = obbVar.n;
                pr5 pr5Var = obbVar.a0;
                if (pr5Var != null) {
                    pr5Var.f(true);
                    obbVar.a0 = null;
                }
                obbVar.n0 = true;
                obbVar.o0 = starGift == null;
                obbVar.p0 = runnable;
                gbb gbbVar = new gbb(obbVar.h);
                ArrayList arrayList7 = new ArrayList();
                for (int i9 = 0; i9 < mbbVarArr.length; i9++) {
                    mbb mbbVar4 = mbbVarArr[i9];
                    if (mbbVar4 != null) {
                        TL_stars.StarGift starGift2 = mbbVar4.r;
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
                    gbbVar.e(mbbVarArr[((Integer) arrayList7.get(0)).intValue()], 5, 0.0f);
                    gbbVar.d(false);
                    gbbVar.c(26.0f, -26.0f);
                    gbbVar.a(90);
                    gbbVar.d(true);
                    gbbVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    mbb mbbVar5 = mbbVarArr[0];
                    if (mbbVar5 != null) {
                        TL_stars.StarGift starGift3 = mbbVar5.r;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            gbbVar.e(mbbVar5, iArr[0], 0.0f);
                            gbbVar.c(25.0f, -22.0f);
                            i2 = 1;
                            mbbVar = mbbVarArr[1];
                            if (mbbVar != null) {
                                TL_stars.StarGift starGift4 = mbbVar.r;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        gbbVar.a(42);
                                    }
                                    gbbVar.e(mbbVarArr[1], iArr[i2], 0.0f);
                                    gbbVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            mbbVar2 = mbbVarArr[2];
                            if (mbbVar2 != null) {
                                TL_stars.StarGift starGift5 = mbbVar2.r;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        gbbVar.a(42);
                                    }
                                    gbbVar.e(mbbVarArr[2], iArr[i2], 180.0f);
                                    gbbVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            mbbVar3 = mbbVarArr[3];
                            if (mbbVar3 != null) {
                                TL_stars.StarGift starGift6 = mbbVar3.r;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        gbbVar.a(42);
                                    }
                                    gbbVar.e(mbbVarArr[3], iArr[i2], 0.0f);
                                    gbbVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            gbbVar.d(false);
                            gbbVar.a(40);
                            gbbVar.d(true);
                            gbbVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    mbbVar = mbbVarArr[1];
                    if (mbbVar != null) {
                    }
                    mbbVar2 = mbbVarArr[2];
                    if (mbbVar2 != null) {
                    }
                    mbbVar3 = mbbVarArr[3];
                    if (mbbVar3 != null) {
                    }
                    gbbVar.d(false);
                    gbbVar.a(40);
                    gbbVar.d(true);
                    gbbVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                fbb fbbVar = new fbb(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new e59(obbVar, i10, starGift, (byte) 16));
                ArrayList arrayList8 = gbbVar.b;
                arrayList8.add(fbbVar);
                arrayList8.add(new fbb(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                gbbVar.d = new r9b((Object) obbVar, (Object) starGift, (Object) arrayList6, (Object) runnable, (byte) 3);
                gbbVar.e = false;
                gbbVar.c = 0;
                gbbVar.l = false;
                int size5 = arrayList8.size();
                while (true) {
                    hbb hbbVar = gbbVar.a;
                    if (i3 >= size5) {
                        hbbVar.L = gbbVar;
                        gbbVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList8.get(i3);
                        i3++;
                        fbb fbbVar2 = (fbb) obj6;
                        int i13 = fbbVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = fbbVar2.f;
                            if (f != 0.0f) {
                                hbbVar.H[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((fhb) obj4).Y0((zqc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                ugb ugbVar = (ugb) obj4;
                zqc zqcVar = (zqc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (ugbVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new d51((FrameLayout) ugbVar.b, ugbVar.K0).I(R.raw.stars_topup, on6.M0(2131744683, null), cm.V2(on6.G((int) zqcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        ugbVar.U1.c(true);
                        afb.v(ugbVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new d51((FrameLayout) ugbVar.b, ugbVar.K0).Q(R.raw.error, 36, on6.a0(null, null, 2131743400, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                vgb vgbVar = (vgb) obj4;
                zqc zqcVar2 = (zqc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (vgbVar.getContext() != null) {
                    vgbVar.dismiss();
                    afb.v(vgbVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            d51.b0(S).I(R.raw.stars_topup, on6.M0(2131744683, null), cm.V2(on6.G((int) zqcVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.L1;
                            if (launchActivity != null) {
                                launchActivity.z0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            d51.b0(S).Q(R.raw.error, 36, on6.a0(null, null, 2131743400, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                rmc rmcVar = (rmc) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                bmc bmcVar = rmcVar.x1;
                qmc qmcVar = rmcVar.G1;
                rmcVar.k1 = null;
                if (tL_error5 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error5.text)) {
                    if (tL_textWithEntities2 != null) {
                        rmcVar.N1 = false;
                        TLRPC.TL_textWithEntities H0 = rmc.H0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                        ug7.b(valueOf, H0.entities, false, true, false, false, 0);
                        rmcVar.y1.setText(rmcVar.I0(valueOf));
                        qmcVar.D(bmcVar);
                        break;
                    } else if (rmcVar.N1) {
                        rmcVar.dismiss();
                        v18.e().k(v18.U4, 1, on6.M0(2131743468, null));
                        break;
                    } else {
                        cyb.v(null, 2131743468, new d51((FrameLayout) rmcVar.b, rmcVar.K0), null);
                        mmc mmcVar = rmcVar.v1.e;
                        String str3 = rmcVar.u1;
                        rmcVar.t1 = str3;
                        mmcVar.setText(rmc.F0(str3, null, null, false));
                        qmcVar.D(bmcVar);
                        break;
                    }
                } else {
                    rmcVar.P0();
                    break;
                }
                break;
            case 17:
                l81 l81Var = (l81) obj3;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                src srcVar = ((rrc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error6 != null) {
                    srcVar.getClass();
                    z = false;
                }
                l81Var.a(Boolean.valueOf(z));
                srcVar.getClass();
                break;
            case 18:
                ArrayList arrayList9 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((iuc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList9.get(i15)).longValue() > 0) {
                            TLRPC.User X1 = ep7.s1(i14).X1((Long) arrayList9.get(i15));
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
                            TLRPC.Chat M0 = ep7.s1(i14).M0((Long) arrayList9.get(i15));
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
                    sr7.a0(i14).q1(arrayList10, arrayList11, true, true);
                    v18.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((jed) obj4).n0((yvc) obj3, (pd5) obj, (String) obj2);
                break;
            case 20:
                nfd nfdVar = (nfd) obj4;
                a08 a08Var = (a08) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    nfdVar.d0.setLoading(false);
                    break;
                } else {
                    a08Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                ljd ljdVar = (ljd) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                int i18 = ljdVar.a;
                if (webpagepreview != null) {
                    ep7.s1(i18).k4(webpagepreview.users, false);
                    ep7.s1(i18).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                ljdVar.b.put(str4, r12);
                ArrayList arrayList12 = (ArrayList) ljdVar.c.remove(str4);
                if (arrayList12 != null) {
                    int size6 = arrayList12.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList12.get(i3);
                        i3++;
                        ((rvc) obj7).a(r12, tL_error7);
                    }
                    break;
                }
                break;
        }
    }
}
