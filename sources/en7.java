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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en7 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ en7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:195:0x0467, code lost:
    
        if (r0 <= 0) goto L163;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03af  */
    @Override // jhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList<TLRPC.Chat> arrayList;
        int i2;
        TLRPC.EmojiStatus emojiStatus;
        long j;
        int i3;
        ddb ddbVar;
        ddb ddbVar2;
        ddb ddbVar3;
        byte b = this.a;
        byte b2 = 10;
        b2 = 10;
        boolean z = true;
        int i4 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj4;
                at2 at2Var = (at2) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ArrayList<x9c> arrayList2 = updates.updates;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            x9c x9cVar = arrayList2.get(i5);
                            i5++;
                            x9c x9cVar2 = x9cVar;
                            if (x9cVar2 instanceof edc) {
                                TLRPC.MessageAction messageAction = ((edc) x9cVar2).message.action;
                                if (messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                    i = 2;
                                } else if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                                    i = 1;
                                }
                            }
                        } else {
                            i = 0;
                        }
                    }
                    kq7Var.f4(updates, false);
                    an.h3(new ck4(kq7Var, at2Var, i, b2));
                    break;
                } else if (at2Var != null) {
                    an.h3(new xd7(at2Var, tL_error, (byte) 24));
                    break;
                }
                break;
            case 1:
                kq7 kq7Var2 = (kq7) obj4;
                yi2 yi2Var = (yi2) obj3;
                glc glcVar = (glc) obj;
                if (glcVar != null) {
                    kq7Var2.j4(glcVar.chats, false);
                    arrayList = glcVar.chats;
                    kq7Var2.O4 = arrayList;
                } else {
                    arrayList = null;
                }
                yi2Var.a(arrayList);
                break;
            case 2:
                kq7 kq7Var3 = (kq7) obj4;
                nt2 nt2Var = (nt2) obj3;
                zic zicVar = (zic) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (zicVar != null) {
                    kq7Var3.j4(zicVar.chats, false);
                    kq7Var3.q4(zicVar.users, false);
                    ArrayList<i2c> arrayList3 = zicVar.requests;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        i2c i2cVar = arrayList3.get(i6);
                        i6++;
                        long j2 = -dm3.n(i2cVar.peer);
                        if (kq7Var3.P0(j2) == null) {
                            kq7Var3.j3(0, j2, true);
                        }
                    }
                    nt2Var.a(zicVar, null);
                    break;
                } else {
                    nt2Var.a(null, tL_error2);
                    break;
                }
            case 3:
                kq7 kq7Var4 = (kq7) obj4;
                lk3 lk3Var = (lk3) obj3;
                yic yicVar = (yic) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (yicVar != null) {
                    kq7Var4.j4(yicVar.chats, false);
                    kq7Var4.q4(yicVar.users, false);
                    ArrayList<Long> arrayList4 = yicVar.creator_chat_ids;
                    int size3 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Long l = arrayList4.get(i7);
                        i7++;
                        long longValue = l.longValue();
                        if (kq7Var4.P0(longValue) == null) {
                            kq7Var4.j3(0, longValue, true);
                        }
                    }
                }
                lk3Var.a(yicVar, tL_error3);
                break;
            case 4:
                a18 a18Var = (a18) obj4;
                xz7 xz7Var = (xz7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i8 = a18Var.a;
                a18Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    a18Var.h = true;
                    break;
                } else {
                    kq7.w1(i8).q4(messages_sponsoredmessages.users, false);
                    kq7.w1(i8).j4(messages_sponsoredmessages.chats, false);
                    if (TLObject.hasFlag(messages_sponsoredmessages.flags, 1) && (i2 = messages_sponsoredmessages.posts_between) > 0) {
                        b2 = i2;
                    }
                    a18Var.f = b2;
                    if (!a18Var.i) {
                        a18Var.i = true;
                        int i9 = b2;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i9 = messages_sponsoredmessages.first_after_posts;
                        }
                        a18Var.e = Math.max(1, i9);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList5 = messages_sponsoredmessages.messages;
                    int size4 = arrayList5.size();
                    while (i4 < size4) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList5.get(i4);
                        i4++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            a18Var.c.add(new z08(tL_sponsoredMessage2));
                        }
                    }
                    xz7Var.run();
                    break;
                }
                break;
            case 5:
                ((boolean[]) obj4)[0] = true;
                ((d01) obj3).dismiss();
                break;
            case 6:
                b78 b78Var = (b78) obj4;
                e eVar = (e) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    kq7.w1(b78Var.c).f4(updates2, false);
                }
                if (tL_error4 != null) {
                    an.h3(new y18(eVar, tL_error4, (byte) 12));
                    break;
                }
                break;
            case 7:
                sd8 sd8Var = (sd8) obj4;
                db4 db4Var = (db4) obj3;
                ((wq6) db4Var).r(sd8Var.l1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                sd8Var.U(db4Var);
                break;
            case 8:
                jhe jheVar = (jhe) obj3;
                m6c m6cVar = (m6c) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ((df) obj4).dismiss();
                if (tL_error5 != null) {
                    jheVar.a(null, tL_error5.text);
                    break;
                } else {
                    jheVar.a(m6cVar, null);
                    break;
                }
            case 9:
                ((f31) obj4).b();
                ((wj8) obj3).a((Boolean) obj);
                break;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                x19 x19Var = (x19) obj3;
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
                premiumPreviewFragment.getMessagesController().C5(emojiStatus, null);
                x19Var.b(l2 == null ? 0L : l2.longValue(), true);
                break;
            case 11:
                nb9 nb9Var = (nb9) obj4;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = ((jgb) obj3).l;
                int size5 = arrayList7.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj5 = arrayList7.get(i10);
                    i10++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i11 = ek8.b;
                        lce M = lce.M(ek8.class);
                        M.H = savedStarGift;
                        M.N(nb9Var.k1 == savedStarGift.gift.id);
                        M.v = 1;
                        arrayList6.add(M);
                    }
                }
                break;
            case 12:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(qo6.V(null, null, 2131742514, c.y(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 13:
                b56 b56Var = (b56) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                an.r((jbb) obj4);
                if (wallettransaction2 != null) {
                    j = wallettransaction2.fee;
                    break;
                }
                j = 0;
                b56Var.a(Long.valueOf(j));
                break;
            case 14:
                fdb fdbVar = (fdb) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                ddb[] ddbVarArr = fdbVar.n;
                ns5 ns5Var = fdbVar.a0;
                if (ns5Var != null) {
                    ns5Var.f(true);
                    fdbVar.a0 = null;
                }
                fdbVar.n0 = true;
                fdbVar.o0 = starGift == null;
                fdbVar.p0 = runnable;
                ycb ycbVar = new ycb(fdbVar.h);
                ArrayList arrayList9 = new ArrayList();
                for (int i12 = 0; i12 < ddbVarArr.length; i12++) {
                    ddb ddbVar4 = ddbVarArr[i12];
                    if (ddbVar4 != null) {
                        TL_stars.StarGift starGift2 = ddbVar4.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 != null) {
                            arrayList9.add(Integer.valueOf(i12));
                        }
                    }
                }
                int i13 = 4;
                int i14 = 40;
                if (arrayList9.size() == 1) {
                    ycbVar.e(ddbVarArr[((Integer) arrayList9.get(0)).intValue()], 5, 0.0f);
                    ycbVar.d(false);
                    ycbVar.c(26.0f, -26.0f);
                    ycbVar.a(90);
                    ycbVar.d(true);
                    ycbVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    ddb ddbVar5 = ddbVarArr[0];
                    if (ddbVar5 != null) {
                        TL_stars.StarGift starGift3 = ddbVar5.r;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            ycbVar.e(ddbVar5, iArr[0], 0.0f);
                            ycbVar.c(25.0f, -22.0f);
                            i3 = 1;
                            ddbVar = ddbVarArr[1];
                            if (ddbVar != null) {
                                TL_stars.StarGift starGift4 = ddbVar.r;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i3 > 0) {
                                        ycbVar.a(42);
                                    }
                                    ycbVar.e(ddbVarArr[1], iArr[i3], 0.0f);
                                    ycbVar.c(25.0f, 31.0f);
                                    i3++;
                                }
                            }
                            ddbVar2 = ddbVarArr[2];
                            if (ddbVar2 != null) {
                                TL_stars.StarGift starGift5 = ddbVar2.r;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i3 > 0) {
                                        ycbVar.a(42);
                                    }
                                    ycbVar.e(ddbVarArr[2], iArr[i3], 180.0f);
                                    ycbVar.c(-36.0f, -36.0f);
                                    i3++;
                                }
                            }
                            ddbVar3 = ddbVarArr[3];
                            if (ddbVar3 != null) {
                                TL_stars.StarGift starGift6 = ddbVar3.r;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i3 > 0) {
                                        ycbVar.a(42);
                                    }
                                    ycbVar.e(ddbVarArr[3], iArr[i3], 0.0f);
                                    ycbVar.c(-31.0f, 31.0f);
                                    i3++;
                                }
                            }
                            ycbVar.d(false);
                            ycbVar.a(40);
                            ycbVar.d(true);
                            ycbVar.a(40);
                            i13 = iArr[i3];
                            i14 = 80;
                        }
                    }
                    i3 = 0;
                    ddbVar = ddbVarArr[1];
                    if (ddbVar != null) {
                    }
                    ddbVar2 = ddbVarArr[2];
                    if (ddbVar2 != null) {
                    }
                    ddbVar3 = ddbVarArr[3];
                    if (ddbVar3 != null) {
                    }
                    ycbVar.d(false);
                    ycbVar.a(40);
                    ycbVar.d(true);
                    ycbVar.a(40);
                    i13 = iArr[i3];
                    i14 = 80;
                }
                int i15 = i14;
                xcb xcbVar = new xcb(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new p89(fdbVar, i13, starGift, (byte) 17));
                ArrayList arrayList10 = ycbVar.b;
                arrayList10.add(xcbVar);
                arrayList10.add(new xcb(4, 0.0f, 0.0f, i15, i13, -90.0f, null, null));
                ycbVar.d = new nbb((Object) fdbVar, (Object) starGift, (Object) arrayList8, (Object) runnable, (byte) 3);
                ycbVar.e = false;
                ycbVar.c = 0;
                ycbVar.l = false;
                int size6 = arrayList10.size();
                while (true) {
                    zcb zcbVar = ycbVar.a;
                    if (i4 >= size6) {
                        zcbVar.L = ycbVar;
                        ycbVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList10.get(i4);
                        i4++;
                        xcb xcbVar2 = (xcb) obj6;
                        int i16 = xcbVar2.e;
                        if (i16 >= 0 && i16 < 6) {
                            float f = xcbVar2.f;
                            if (f != 0.0f) {
                                zcbVar.H[i16] = f;
                            }
                        }
                    }
                }
                break;
            case 15:
                ((wib) obj4).Y0((lce) obj3, (Boolean) obj, (String) obj2);
                break;
            case 16:
                lib libVar = (lib) obj4;
                lce lceVar = (lce) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (libVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new x51((FrameLayout) libVar.b, libVar.K0).I(R.raw.stars_topup, qo6.M0(2131744612, null), an.X2(qo6.G((int) lceVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        libVar.U1.c(true);
                        sgb.v(libVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new x51((FrameLayout) libVar.b, libVar.K0).Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, str)).j();
                        break;
                    }
                }
                break;
            case 17:
                mib mibVar = (mib) obj4;
                lce lceVar2 = (lce) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (mibVar.getContext() != null) {
                    mibVar.dismiss();
                    sgb.v(mibVar.a, false).Q(true);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if (bool2.booleanValue()) {
                            x51.b0(T).I(R.raw.stars_topup, qo6.M0(2131744612, null), an.X2(qo6.G((int) lceVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                launchActivity.z0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            x51.b0(T).Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 18:
                a8e a8eVar = (a8e) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                k7e k7eVar = a8eVar.x1;
                z7e z7eVar = a8eVar.G1;
                a8eVar.k1 = null;
                if (tL_error6 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error6.text)) {
                    if (tL_textWithEntities2 != null) {
                        a8eVar.N1 = false;
                        TLRPC.TL_textWithEntities I0 = a8e.I0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                        vh7.b(valueOf, I0.entities, false, true, false, false, 0);
                        a8eVar.y1.setText(a8eVar.J0(valueOf));
                        z7eVar.D(k7eVar);
                        break;
                    } else if (a8eVar.N1) {
                        a8eVar.dismiss();
                        e38.e().k(e38.Y4, 1, qo6.M0(2131743395, null));
                        break;
                    } else {
                        ayb.v(null, 2131743395, new x51((FrameLayout) a8eVar.b, a8eVar.K0), null);
                        v7e v7eVar = a8eVar.v1.e;
                        String str3 = a8eVar.u1;
                        a8eVar.t1 = str3;
                        v7eVar.setText(a8e.G0(str3, null, null));
                        z7eVar.D(k7eVar);
                        break;
                    }
                } else {
                    a8eVar.Q0();
                    break;
                }
                break;
            case 19:
                f91 f91Var = (f91) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                ede edeVar = ((dde) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error7 != null) {
                    edeVar.getClass();
                    z = false;
                }
                f91Var.a(Boolean.valueOf(z));
                edeVar.getClass();
                break;
            case 20:
                ArrayList arrayList11 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i17 = ((vfe) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    for (int i18 = 0; i18 < vector.objects.size(); i18++) {
                        if (((Long) arrayList11.get(i18)).longValue() > 0) {
                            TLRPC.User b22 = kq7.w1(i17).b2((Long) arrayList11.get(i18));
                            if (b22 != null) {
                                TLRPC.TL_recentStory tL_recentStory = (TLRPC.TL_recentStory) vector.objects.get(i18);
                                b22.stories_max_id = tL_recentStory;
                                int i19 = b22.flags2;
                                if (tL_recentStory != null) {
                                    b22.flags2 = i19 | 32;
                                } else {
                                    b22.flags2 = i19 & (-33);
                                }
                                arrayList12.add(b22);
                            }
                        } else {
                            TLRPC.Chat O0 = kq7.w1(i17).O0((Long) arrayList11.get(i18));
                            if (O0 != null) {
                                TLRPC.TL_recentStory tL_recentStory2 = (TLRPC.TL_recentStory) vector.objects.get(i18);
                                O0.stories_max_id = tL_recentStory2;
                                int i20 = O0.flags2;
                                if (tL_recentStory2 != null) {
                                    O0.flags2 = i20 | 16;
                                } else {
                                    O0.flags2 = i20 & (-17);
                                }
                                arrayList13.add(O0);
                            }
                        }
                    }
                    at7.b0(i17).r1(arrayList12, arrayList13, true, true);
                    e38.f(i17).k(2, 0);
                    break;
                }
                break;
            case 21:
                ((f0f) obj4).o0((qhe) obj3, (re5) obj, (String) obj2);
                break;
            case 22:
                k1f k1fVar = (k1f) obj4;
                mn7 mn7Var = (mn7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    k1fVar.d0.setLoading(false);
                    break;
                } else {
                    mn7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                f5f f5fVar = (f5f) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                int i21 = f5fVar.a;
                if (webpagepreview != null) {
                    kq7.w1(i21).q4(webpagepreview.users, false);
                    kq7.w1(i21).j4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r13 = messageMedia.webpage;
                    }
                }
                f5fVar.b.put(str4, r13);
                ArrayList arrayList14 = (ArrayList) f5fVar.c.remove(str4);
                if (arrayList14 != null) {
                    int size7 = arrayList14.size();
                    while (i4 < size7) {
                        Object obj7 = arrayList14.get(i4);
                        i4++;
                        ((jhe) obj7).a(r13, tL_error8);
                    }
                    break;
                }
                break;
        }
    }
}
