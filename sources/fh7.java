// default package

import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh7 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fh7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:217:0x04d0, code lost:
    
        if (r0 <= 0) goto L178;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0418  */
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList<bxb> arrayList;
        int i2;
        TLRPC.EmojiStatus emojiStatus;
        long j;
        int i3;
        s3b s3bVar;
        s3b s3bVar2;
        s3b s3bVar3;
        byte b = this.a;
        byte b2 = 10;
        b2 = 10;
        boolean z = true;
        int i4 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) obj4;
                mq2 mq2Var = (mq2) obj3;
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (y1dVar != null) {
                    ArrayList<rvc> arrayList2 = y1dVar.updates;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            rvc rvcVar = arrayList2.get(i5);
                            i5++;
                            rvc rvcVar2 = rvcVar;
                            if (rvcVar2 instanceof zyc) {
                                aec aecVar = ((zyc) rvcVar2).message.action;
                                if (aecVar instanceof vfc) {
                                    i = 2;
                                } else if (aecVar instanceof wfc) {
                                    i = 1;
                                }
                            }
                        } else {
                            i = 0;
                        }
                    }
                    mk7Var.d4(y1dVar, false);
                    nm.h3(new lg4(mk7Var, mq2Var, i, b2));
                    break;
                } else if (mq2Var != null) {
                    nm.h3(new y57(mq2Var, tL_error, (byte) 28));
                    break;
                }
                break;
            case 1:
                mk7 mk7Var2 = (mk7) obj4;
                ng2 ng2Var = (ng2) obj3;
                odd oddVar = (odd) obj;
                if (oddVar != null) {
                    mk7Var2.h4(oddVar.chats, false);
                    arrayList = oddVar.chats;
                    mk7Var2.O4 = arrayList;
                } else {
                    arrayList = null;
                }
                ng2Var.a(arrayList);
                break;
            case 2:
                mk7 mk7Var3 = (mk7) obj4;
                zq2 zq2Var = (zq2) obj3;
                v9d v9dVar = (v9d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (v9dVar != null) {
                    mk7Var3.h4(v9dVar.chats, false);
                    mk7Var3.o4(v9dVar.users, false);
                    ArrayList<vzb> arrayList3 = v9dVar.requests;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        vzb vzbVar = arrayList3.get(i6);
                        i6++;
                        long j2 = -gj3.n(vzbVar.peer);
                        if (mk7Var3.P0(j2) == null) {
                            mk7Var3.h3(0, j2, true);
                        }
                    }
                    zq2Var.a(v9dVar, null);
                    break;
                } else {
                    zq2Var.a(null, tL_error2);
                    break;
                }
            case 3:
                mk7 mk7Var4 = (mk7) obj4;
                qh3 qh3Var = (qh3) obj3;
                t9d t9dVar = (t9d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (t9dVar != null) {
                    mk7Var4.h4(t9dVar.chats, false);
                    mk7Var4.o4(t9dVar.users, false);
                    ArrayList<Long> arrayList4 = t9dVar.creator_chat_ids;
                    int size3 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Long l = arrayList4.get(i7);
                        i7++;
                        long longValue = l.longValue();
                        if (mk7Var4.P0(longValue) == null) {
                            mk7Var4.h3(0, longValue, true);
                        }
                    }
                }
                qh3Var.a(t9dVar, tL_error3);
                break;
            case 4:
                zu7 zu7Var = (zu7) obj4;
                wt7 wt7Var = (wt7) obj3;
                qgd qgdVar = (qgd) obj;
                int i8 = zu7Var.a;
                zu7Var.g = false;
                if (!(qgdVar instanceof rgd) || qgdVar.messages.isEmpty()) {
                    zu7Var.h = true;
                    break;
                } else {
                    mk7.w1(i8).o4(qgdVar.users, false);
                    mk7.w1(i8).h4(qgdVar.chats, false);
                    if (TLObject.hasFlag(qgdVar.flags, 1) && (i2 = qgdVar.posts_between) > 0) {
                        b2 = i2;
                    }
                    zu7Var.f = b2;
                    if (!zu7Var.i) {
                        zu7Var.i = true;
                        int i9 = b2;
                        if (TLObject.hasFlag(qgdVar.flags, 8)) {
                            i9 = qgdVar.first_after_posts;
                        }
                        zu7Var.e = Math.max(1, i9);
                    }
                    ArrayList<trc> arrayList5 = qgdVar.messages;
                    int size4 = arrayList5.size();
                    while (i4 < size4) {
                        trc trcVar = arrayList5.get(i4);
                        i4++;
                        trc trcVar2 = trcVar;
                        if (trcVar2 != null) {
                            zu7Var.c.add(new yu7(trcVar2));
                        }
                    }
                    wt7Var.run();
                    break;
                }
            case 5:
                ((boolean[]) obj4)[0] = true;
                ((dz0) obj3).dismiss();
                break;
            case 6:
                a18 a18Var = (a18) obj4;
                e eVar = (e) obj3;
                y1d y1dVar2 = (y1d) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (y1dVar2 != null) {
                    mk7.w1(a18Var.c).d4(y1dVar2, false);
                }
                if (tL_error4 != null) {
                    nm.h3(new lv7(eVar, tL_error4, (byte) 14));
                    break;
                }
                break;
            case 7:
                q78 q78Var = (q78) obj4;
                o74 o74Var = (o74) obj3;
                ((kl6) o74Var).r(q78Var.l1, (TLRPC.MessageMedia) obj, (mdc) obj2);
                q78Var.U(o74Var);
                break;
            case 8:
                nbf nbfVar = (nbf) obj3;
                mkc mkcVar = (mkc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ((ze) obj4).dismiss();
                if (tL_error5 != null) {
                    nbfVar.a(null, tL_error5.text);
                    break;
                } else {
                    nbfVar.a(mkcVar, null);
                    break;
                }
            case 9:
                ((e21) obj4).b();
                ((kd8) obj3).a((Boolean) obj);
                break;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                ev8 ev8Var = (ev8) obj3;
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
                premiumPreviewFragment.getMessagesController().A5(emojiStatus, null);
                ev8Var.b(l2 == null ? 0L : l2.longValue(), true);
                break;
            case 11:
                k49 k49Var = (k49) obj4;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = ((y6b) obj3).l;
                int size5 = arrayList7.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj5 = arrayList7.get(i10);
                    i10++;
                    voc vocVar = (voc) obj5;
                    if (vocVar.pinned_to_top) {
                        int i11 = sd8.b;
                        v6f M = v6f.M(sd8.class);
                        M.H = vocVar;
                        M.N(k49Var.k1 == vocVar.gift.id);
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
                        textView.setText(fj6.V(null, null, 2131742479, c.y(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 13:
                pz5 pz5Var = (pz5) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                nm.r((o1b) obj4);
                if (wallettransaction2 != null) {
                    j = wallettransaction2.fee;
                    break;
                }
                j = 0;
                pz5Var.a(Long.valueOf(j));
                break;
            case 14:
                u3b u3bVar = (u3b) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                s3b[] s3bVarArr = u3bVar.n;
                an5 an5Var = u3bVar.a0;
                if (an5Var != null) {
                    an5Var.f(true);
                    u3bVar.a0 = null;
                }
                u3bVar.n0 = true;
                u3bVar.o0 = starGift == null;
                u3bVar.p0 = runnable;
                n3b n3bVar = new n3b(u3bVar.h);
                ArrayList arrayList9 = new ArrayList();
                for (int i12 = 0; i12 < s3bVarArr.length; i12++) {
                    s3b s3bVar4 = s3bVarArr[i12];
                    if (s3bVar4 != null) {
                        TL_stars.StarGift starGift2 = s3bVar4.r;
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
                    n3bVar.e(s3bVarArr[((Integer) arrayList9.get(0)).intValue()], 5, 0.0f);
                    n3bVar.d(false);
                    n3bVar.c(26.0f, -26.0f);
                    n3bVar.a(90);
                    n3bVar.d(true);
                    n3bVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    s3b s3bVar5 = s3bVarArr[0];
                    if (s3bVar5 != null) {
                        TL_stars.StarGift starGift3 = s3bVar5.r;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            n3bVar.e(s3bVar5, iArr[0], 0.0f);
                            n3bVar.c(25.0f, -22.0f);
                            i3 = 1;
                            s3bVar = s3bVarArr[1];
                            if (s3bVar != null) {
                                TL_stars.StarGift starGift4 = s3bVar.r;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i3 > 0) {
                                        n3bVar.a(42);
                                    }
                                    n3bVar.e(s3bVarArr[1], iArr[i3], 0.0f);
                                    n3bVar.c(25.0f, 31.0f);
                                    i3++;
                                }
                            }
                            s3bVar2 = s3bVarArr[2];
                            if (s3bVar2 != null) {
                                TL_stars.StarGift starGift5 = s3bVar2.r;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i3 > 0) {
                                        n3bVar.a(42);
                                    }
                                    n3bVar.e(s3bVarArr[2], iArr[i3], 180.0f);
                                    n3bVar.c(-36.0f, -36.0f);
                                    i3++;
                                }
                            }
                            s3bVar3 = s3bVarArr[3];
                            if (s3bVar3 != null) {
                                TL_stars.StarGift starGift6 = s3bVar3.r;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i3 > 0) {
                                        n3bVar.a(42);
                                    }
                                    n3bVar.e(s3bVarArr[3], iArr[i3], 0.0f);
                                    n3bVar.c(-31.0f, 31.0f);
                                    i3++;
                                }
                            }
                            n3bVar.d(false);
                            n3bVar.a(40);
                            n3bVar.d(true);
                            n3bVar.a(40);
                            i13 = iArr[i3];
                            i14 = 80;
                        }
                    }
                    i3 = 0;
                    s3bVar = s3bVarArr[1];
                    if (s3bVar != null) {
                    }
                    s3bVar2 = s3bVarArr[2];
                    if (s3bVar2 != null) {
                    }
                    s3bVar3 = s3bVarArr[3];
                    if (s3bVar3 != null) {
                    }
                    n3bVar.d(false);
                    n3bVar.a(40);
                    n3bVar.d(true);
                    n3bVar.a(40);
                    i13 = iArr[i3];
                    i14 = 80;
                }
                int i15 = i14;
                m3b m3bVar = new m3b(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new n19((Object) u3bVar, i13, (Object) starGift, (byte) 15));
                ArrayList arrayList10 = n3bVar.b;
                arrayList10.add(m3bVar);
                arrayList10.add(new m3b(4, 0.0f, 0.0f, i15, i13, -90.0f, null, null));
                n3bVar.d = new p1b(u3bVar, starGift, arrayList8, runnable, (byte) 4);
                n3bVar.e = false;
                n3bVar.c = 0;
                n3bVar.l = false;
                int size6 = arrayList10.size();
                while (true) {
                    o3b o3bVar = n3bVar.a;
                    if (i4 >= size6) {
                        o3bVar.L = n3bVar;
                        n3bVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList10.get(i4);
                        i4++;
                        m3b m3bVar2 = (m3b) obj6;
                        int i16 = m3bVar2.e;
                        if (i16 >= 0 && i16 < 6) {
                            float f = m3bVar2.f;
                            if (f != 0.0f) {
                                o3bVar.H[i16] = f;
                            }
                        }
                    }
                }
                break;
            case 15:
                ((l9b) obj4).Y0((v6f) obj3, (Boolean) obj, (String) obj2);
                break;
            case 16:
                a9b a9bVar = (a9b) obj4;
                v6f v6fVar = (v6f) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (a9bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new v41((FrameLayout) a9bVar.b, a9bVar.K0).I(R.raw.stars_topup, fj6.M0(2131744579, null), nm.X2(fj6.G((int) v6fVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        a9bVar.U1.c(true);
                        h7b.v(a9bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new v41((FrameLayout) a9bVar.b, a9bVar.K0).Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, str)).j();
                        break;
                    }
                }
                break;
            case 17:
                b9b b9bVar = (b9b) obj4;
                v6f v6fVar2 = (v6f) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (b9bVar.getContext() != null) {
                    b9bVar.dismiss();
                    h7b.v(b9bVar.a, false).Q(true);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if (bool2.booleanValue()) {
                            v41.b0(T).I(R.raw.stars_topup, fj6.M0(2131744579, null), nm.X2(fj6.G((int) v6fVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                launchActivity.z0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            v41.b0(T).Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 18:
                h2f h2fVar = (h2f) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                sn8 sn8Var = h2fVar.x1;
                g2f g2fVar = h2fVar.G1;
                h2fVar.k1 = null;
                if (tL_error6 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error6.text)) {
                    if (tL_textWithEntities2 != null) {
                        h2fVar.N1 = false;
                        TLRPC.TL_textWithEntities L0 = h2f.L0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(L0.text);
                        dc7.b(valueOf, L0.entities, false, true, false, false, 0);
                        h2fVar.y1.setText(h2fVar.M0(valueOf));
                        h2fVar.S0();
                        g2fVar.D(sn8Var);
                        break;
                    } else if (h2fVar.N1) {
                        h2fVar.dismiss();
                        ex7.e().k(ex7.Y4, 1, fj6.M0(2131743361, null));
                        break;
                    } else {
                        mob.w(null, 2131743361, new v41((FrameLayout) h2fVar.b, h2fVar.K0), null);
                        a2f a2fVar = h2fVar.v1.f;
                        String str3 = h2fVar.u1;
                        h2fVar.t1 = str3;
                        a2fVar.setText(h2f.H0(str3, null, null));
                        h2fVar.S0();
                        g2fVar.D(sn8Var);
                        break;
                    }
                } else {
                    h2fVar.V0();
                    break;
                }
                break;
            case 19:
                n3f n3fVar = (n3f) obj4;
                o3f o3fVar = (o3f) obj3;
                String str4 = (String) obj;
                n3fVar.d = true;
                n3fVar.a = null;
                n3fVar.f = ((Float) obj2).floatValue();
                String i17 = LocalTranslate.i(str4);
                if (i17 != null) {
                    str4 = i17;
                }
                n3fVar.e = str4;
                HashMap hashMap = o3fVar.a;
                HashMap hashMap2 = o3fVar.b;
                for (n3f n3fVar2 : hashMap.values()) {
                    if (n3fVar2.c && !n3fVar2.d) {
                        break;
                    }
                }
                ArrayList arrayList11 = new ArrayList(hashMap2.values());
                hashMap2.clear();
                int size7 = arrayList11.size();
                while (i4 < size7) {
                    Object obj7 = arrayList11.get(i4);
                    i4++;
                    ((Runnable) obj7).run();
                }
                break;
            case 20:
                b81 b81Var = (b81) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                o7f o7fVar = ((n7f) obj4).i;
                if (!mob.d(psb.b, (TLEnumObject) obj) || tL_error7 != null) {
                    o7fVar.getClass();
                    z = false;
                }
                b81Var.a(Boolean.valueOf(z));
                o7fVar.getClass();
                break;
            case 21:
                ArrayList arrayList12 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i18 = ((caf) obj4).a.b;
                if (vector != null) {
                    ArrayList arrayList13 = new ArrayList();
                    ArrayList arrayList14 = new ArrayList();
                    for (int i19 = 0; i19 < vector.objects.size(); i19++) {
                        if (((Long) arrayList12.get(i19)).longValue() > 0) {
                            k2d b22 = mk7.w1(i18).b2((Long) arrayList12.get(i19));
                            if (b22 != null) {
                                doc docVar = (doc) vector.objects.get(i19);
                                b22.stories_max_id = docVar;
                                int i20 = b22.flags2;
                                if (docVar != null) {
                                    b22.flags2 = i20 | 32;
                                } else {
                                    b22.flags2 = i20 & (-33);
                                }
                                arrayList13.add(b22);
                            }
                        } else {
                            bxb O0 = mk7.w1(i18).O0((Long) arrayList12.get(i19));
                            if (O0 != null) {
                                doc docVar2 = (doc) vector.objects.get(i19);
                                O0.stories_max_id = docVar2;
                                int i21 = O0.flags2;
                                if (docVar2 != null) {
                                    O0.flags2 = i21 | 16;
                                } else {
                                    O0.flags2 = i21 & (-17);
                                }
                                arrayList14.add(O0);
                            }
                        }
                    }
                    cn7.c0(i18).s1(arrayList13, arrayList14, true, true);
                    ex7.f(i18).k(2, 0);
                    break;
                }
                break;
            case 22:
                ((luf) obj4).o0((ubf) obj3, (pa5) obj, (String) obj2);
                break;
            case 23:
                pvf pvfVar = (pvf) obj4;
                wy6 wy6Var = (wy6) obj3;
                x4d x4dVar = (x4d) obj;
                if (((String) obj2) != null) {
                    pvfVar.d0.setLoading(false);
                    break;
                } else {
                    wy6Var.a(x4dVar != null ? x4dVar.address : null);
                    break;
                }
            default:
                lzf lzfVar = (lzf) obj4;
                String str5 = (String) obj3;
                fhd fhdVar = (fhd) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                int i22 = lzfVar.a;
                if (fhdVar != null) {
                    mk7.w1(i22).o4(fhdVar.users, false);
                    mk7.w1(i22).h4(fhdVar.chats, false);
                    TLRPC.MessageMedia messageMedia = fhdVar.media;
                    if (messageMedia != null) {
                        r13 = messageMedia.webpage;
                    }
                }
                lzfVar.b.put(str5, r13);
                ArrayList arrayList15 = (ArrayList) lzfVar.c.remove(str5);
                if (arrayList15 != null) {
                    int size8 = arrayList15.size();
                    while (i4 < size8) {
                        Object obj8 = arrayList15.get(i4);
                        i4++;
                        ((nbf) obj8).a(r13, tL_error8);
                    }
                    break;
                }
                break;
        }
    }
}
