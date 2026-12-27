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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm7 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pm7(Object obj, Object obj2, byte b) {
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
    @Override // xfe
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
        ecb ecbVar;
        ecb ecbVar2;
        ecb ecbVar3;
        byte b = this.a;
        byte b2 = 10;
        b2 = 10;
        boolean z = true;
        int i4 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) obj4;
                zs2 zs2Var = (zs2) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ArrayList<p8c> arrayList2 = updates.updates;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            p8c p8cVar = arrayList2.get(i5);
                            i5++;
                            p8c p8cVar2 = p8cVar;
                            if (p8cVar2 instanceof wbc) {
                                TLRPC.MessageAction messageAction = ((wbc) p8cVar2).message.action;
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
                    wp7Var.f4(updates, false);
                    an.h3(new bk4(wp7Var, zs2Var, i, b2));
                    break;
                } else if (zs2Var != null) {
                    an.h3(new md7(zs2Var, tL_error, (byte) 23));
                    break;
                }
                break;
            case 1:
                wp7 wp7Var2 = (wp7) obj4;
                xi2 xi2Var = (xi2) obj3;
                yjc yjcVar = (yjc) obj;
                if (yjcVar != null) {
                    wp7Var2.j4(yjcVar.chats, false);
                    arrayList = yjcVar.chats;
                    wp7Var2.O4 = arrayList;
                } else {
                    arrayList = null;
                }
                xi2Var.a(arrayList);
                break;
            case 2:
                wp7 wp7Var3 = (wp7) obj4;
                mt2 mt2Var = (mt2) obj3;
                rhc rhcVar = (rhc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (rhcVar != null) {
                    wp7Var3.j4(rhcVar.chats, false);
                    wp7Var3.q4(rhcVar.users, false);
                    ArrayList<b1c> arrayList3 = rhcVar.requests;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        b1c b1cVar = arrayList3.get(i6);
                        i6++;
                        long j2 = -cm3.n(b1cVar.peer);
                        if (wp7Var3.P0(j2) == null) {
                            wp7Var3.j3(0, j2, true);
                        }
                    }
                    mt2Var.a(rhcVar, null);
                    break;
                } else {
                    mt2Var.a(null, tL_error2);
                    break;
                }
            case 3:
                wp7 wp7Var4 = (wp7) obj4;
                kk3 kk3Var = (kk3) obj3;
                qhc qhcVar = (qhc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (qhcVar != null) {
                    wp7Var4.j4(qhcVar.chats, false);
                    wp7Var4.q4(qhcVar.users, false);
                    ArrayList<Long> arrayList4 = qhcVar.creator_chat_ids;
                    int size3 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Long l = arrayList4.get(i7);
                        i7++;
                        long longValue = l.longValue();
                        if (wp7Var4.P0(longValue) == null) {
                            wp7Var4.j3(0, longValue, true);
                        }
                    }
                }
                kk3Var.a(qhcVar, tL_error3);
                break;
            case 4:
                m08 m08Var = (m08) obj4;
                jz7 jz7Var = (jz7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i8 = m08Var.a;
                m08Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    m08Var.h = true;
                    break;
                } else {
                    wp7.w1(i8).q4(messages_sponsoredmessages.users, false);
                    wp7.w1(i8).j4(messages_sponsoredmessages.chats, false);
                    if (TLObject.hasFlag(messages_sponsoredmessages.flags, 1) && (i2 = messages_sponsoredmessages.posts_between) > 0) {
                        b2 = i2;
                    }
                    m08Var.f = b2;
                    if (!m08Var.i) {
                        m08Var.i = true;
                        int i9 = b2;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i9 = messages_sponsoredmessages.first_after_posts;
                        }
                        m08Var.e = Math.max(1, i9);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList5 = messages_sponsoredmessages.messages;
                    int size4 = arrayList5.size();
                    while (i4 < size4) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList5.get(i4);
                        i4++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            m08Var.c.add(new l08(tL_sponsoredMessage2));
                        }
                    }
                    jz7Var.run();
                    break;
                }
                break;
            case 5:
                ((boolean[]) obj4)[0] = true;
                ((d01) obj3).dismiss();
                break;
            case 6:
                n68 n68Var = (n68) obj4;
                e eVar = (e) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    wp7.w1(n68Var.c).f4(updates2, false);
                }
                if (tL_error4 != null) {
                    an.h3(new n18(eVar, tL_error4, (byte) 11));
                    break;
                }
                break;
            case 7:
                sc8 sc8Var = (sc8) obj4;
                cb4 cb4Var = (cb4) obj3;
                ((uq6) cb4Var).r(sc8Var.l1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                sc8Var.U(cb4Var);
                break;
            case 8:
                xfe xfeVar = (xfe) obj3;
                e5c e5cVar = (e5c) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ((df) obj4).dismiss();
                if (tL_error5 != null) {
                    xfeVar.a(null, tL_error5.text);
                    break;
                } else {
                    xfeVar.a(e5cVar, null);
                    break;
                }
            case 9:
                ((e31) obj4).b();
                ((ui8) obj3).a((Boolean) obj);
                break;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                x09 x09Var = (x09) obj3;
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
                x09Var.b(l2 == null ? 0L : l2.longValue(), true);
                break;
            case 11:
                oa9 oa9Var = (oa9) obj4;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = ((kfb) obj3).l;
                int size5 = arrayList7.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj5 = arrayList7.get(i10);
                    i10++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i11 = cj8.b;
                        zae M = zae.M(cj8.class);
                        M.H = savedStarGift;
                        M.N(oa9Var.k1 == savedStarGift.gift.id);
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
                        textView.setText(oo6.V(null, null, 2131742514, c.y(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 13:
                z46 z46Var = (z46) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                an.r((oma) obj4);
                if (wallettransaction2 != null) {
                    j = wallettransaction2.fee;
                    break;
                }
                j = 0;
                z46Var.a(Long.valueOf(j));
                break;
            case 14:
                gcb gcbVar = (gcb) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                ecb[] ecbVarArr = gcbVar.n;
                ls5 ls5Var = gcbVar.a0;
                if (ls5Var != null) {
                    ls5Var.f(true);
                    gcbVar.a0 = null;
                }
                gcbVar.n0 = true;
                gcbVar.o0 = starGift == null;
                gcbVar.p0 = runnable;
                zbb zbbVar = new zbb(gcbVar.h);
                ArrayList arrayList9 = new ArrayList();
                for (int i12 = 0; i12 < ecbVarArr.length; i12++) {
                    ecb ecbVar4 = ecbVarArr[i12];
                    if (ecbVar4 != null) {
                        TL_stars.StarGift starGift2 = ecbVar4.r;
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
                    zbbVar.e(ecbVarArr[((Integer) arrayList9.get(0)).intValue()], 5, 0.0f);
                    zbbVar.d(false);
                    zbbVar.c(26.0f, -26.0f);
                    zbbVar.a(90);
                    zbbVar.d(true);
                    zbbVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    ecb ecbVar5 = ecbVarArr[0];
                    if (ecbVar5 != null) {
                        TL_stars.StarGift starGift3 = ecbVar5.r;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            zbbVar.e(ecbVar5, iArr[0], 0.0f);
                            zbbVar.c(25.0f, -22.0f);
                            i3 = 1;
                            ecbVar = ecbVarArr[1];
                            if (ecbVar != null) {
                                TL_stars.StarGift starGift4 = ecbVar.r;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i3 > 0) {
                                        zbbVar.a(42);
                                    }
                                    zbbVar.e(ecbVarArr[1], iArr[i3], 0.0f);
                                    zbbVar.c(25.0f, 31.0f);
                                    i3++;
                                }
                            }
                            ecbVar2 = ecbVarArr[2];
                            if (ecbVar2 != null) {
                                TL_stars.StarGift starGift5 = ecbVar2.r;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i3 > 0) {
                                        zbbVar.a(42);
                                    }
                                    zbbVar.e(ecbVarArr[2], iArr[i3], 180.0f);
                                    zbbVar.c(-36.0f, -36.0f);
                                    i3++;
                                }
                            }
                            ecbVar3 = ecbVarArr[3];
                            if (ecbVar3 != null) {
                                TL_stars.StarGift starGift6 = ecbVar3.r;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i3 > 0) {
                                        zbbVar.a(42);
                                    }
                                    zbbVar.e(ecbVarArr[3], iArr[i3], 0.0f);
                                    zbbVar.c(-31.0f, 31.0f);
                                    i3++;
                                }
                            }
                            zbbVar.d(false);
                            zbbVar.a(40);
                            zbbVar.d(true);
                            zbbVar.a(40);
                            i13 = iArr[i3];
                            i14 = 80;
                        }
                    }
                    i3 = 0;
                    ecbVar = ecbVarArr[1];
                    if (ecbVar != null) {
                    }
                    ecbVar2 = ecbVarArr[2];
                    if (ecbVar2 != null) {
                    }
                    ecbVar3 = ecbVarArr[3];
                    if (ecbVar3 != null) {
                    }
                    zbbVar.d(false);
                    zbbVar.a(40);
                    zbbVar.d(true);
                    zbbVar.a(40);
                    i13 = iArr[i3];
                    i14 = 80;
                }
                int i15 = i14;
                ybb ybbVar = new ybb(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new q79(gcbVar, i13, starGift, (byte) 17));
                ArrayList arrayList10 = zbbVar.b;
                arrayList10.add(ybbVar);
                arrayList10.add(new ybb(4, 0.0f, 0.0f, i15, i13, -90.0f, null, null));
                zbbVar.d = new nab((Object) gcbVar, (Object) starGift, (Object) arrayList8, (Object) runnable, (byte) 3);
                zbbVar.e = false;
                zbbVar.c = 0;
                zbbVar.l = false;
                int size6 = arrayList10.size();
                while (true) {
                    acb acbVar = zbbVar.a;
                    if (i4 >= size6) {
                        acbVar.L = zbbVar;
                        zbbVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList10.get(i4);
                        i4++;
                        ybb ybbVar2 = (ybb) obj6;
                        int i16 = ybbVar2.e;
                        if (i16 >= 0 && i16 < 6) {
                            float f = ybbVar2.f;
                            if (f != 0.0f) {
                                acbVar.H[i16] = f;
                            }
                        }
                    }
                }
                break;
            case 15:
                ((xhb) obj4).Y0((zae) obj3, (Boolean) obj, (String) obj2);
                break;
            case 16:
                mhb mhbVar = (mhb) obj4;
                zae zaeVar = (zae) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (mhbVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new w51((FrameLayout) mhbVar.b, mhbVar.K0).I(R.raw.stars_topup, oo6.M0(2131744612, null), an.X2(oo6.G((int) zaeVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        mhbVar.U1.c(true);
                        tfb.v(mhbVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new w51((FrameLayout) mhbVar.b, mhbVar.K0).Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, str)).j();
                        break;
                    }
                }
                break;
            case 17:
                nhb nhbVar = (nhb) obj4;
                zae zaeVar2 = (zae) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (nhbVar.getContext() != null) {
                    nhbVar.dismiss();
                    tfb.v(nhbVar.a, false).Q(true);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if (bool2.booleanValue()) {
                            w51.b0(T).I(R.raw.stars_topup, oo6.M0(2131744612, null), an.X2(oo6.G((int) zaeVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                launchActivity.z0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            w51.b0(T).Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 18:
                o6e o6eVar = (o6e) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                y5e y5eVar = o6eVar.x1;
                n6e n6eVar = o6eVar.G1;
                o6eVar.k1 = null;
                if (tL_error6 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error6.text)) {
                    if (tL_textWithEntities2 != null) {
                        o6eVar.N1 = false;
                        TLRPC.TL_textWithEntities I0 = o6e.I0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                        hh7.b(valueOf, I0.entities, false, true, false, false, 0);
                        o6eVar.y1.setText(o6eVar.J0(valueOf));
                        n6eVar.D(y5eVar);
                        break;
                    } else if (o6eVar.N1) {
                        o6eVar.dismiss();
                        q28.e().k(q28.Y4, 1, oo6.M0(2131743395, null));
                        break;
                    } else {
                        uwb.v(null, 2131743395, new w51((FrameLayout) o6eVar.b, o6eVar.K0), null);
                        j6e j6eVar = o6eVar.v1.e;
                        String str3 = o6eVar.u1;
                        o6eVar.t1 = str3;
                        j6eVar.setText(o6e.G0(str3, null, null));
                        n6eVar.D(y5eVar);
                        break;
                    }
                } else {
                    o6eVar.Q0();
                    break;
                }
                break;
            case 19:
                e91 e91Var = (e91) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                sbe sbeVar = ((rbe) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error7 != null) {
                    sbeVar.getClass();
                    z = false;
                }
                e91Var.a(Boolean.valueOf(z));
                sbeVar.getClass();
                break;
            case 20:
                ArrayList arrayList11 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i17 = ((jee) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    for (int i18 = 0; i18 < vector.objects.size(); i18++) {
                        if (((Long) arrayList11.get(i18)).longValue() > 0) {
                            TLRPC.User b22 = wp7.w1(i17).b2((Long) arrayList11.get(i18));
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
                            TLRPC.Chat O0 = wp7.w1(i17).O0((Long) arrayList11.get(i18));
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
                    ms7.b0(i17).r1(arrayList12, arrayList13, true, true);
                    q28.f(i17).k(2, 0);
                    break;
                }
                break;
            case 21:
                ((rye) obj4).o0((ege) obj3, (qe5) obj, (String) obj2);
                break;
            case 22:
                vze vzeVar = (vze) obj4;
                xm7 xm7Var = (xm7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    vzeVar.d0.setLoading(false);
                    break;
                } else {
                    xm7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                q3f q3fVar = (q3f) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                int i21 = q3fVar.a;
                if (webpagepreview != null) {
                    wp7.w1(i21).q4(webpagepreview.users, false);
                    wp7.w1(i21).j4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r13 = messageMedia.webpage;
                    }
                }
                q3fVar.b.put(str4, r13);
                ArrayList arrayList14 = (ArrayList) q3fVar.c.remove(str4);
                if (arrayList14 != null) {
                    int size7 = arrayList14.size();
                    while (i4 < size7) {
                        Object obj7 = arrayList14.get(i4);
                        i4++;
                        ((xfe) obj7).a(r13, tL_error8);
                    }
                    break;
                }
                break;
        }
    }
}
