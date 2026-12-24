// default package

import android.net.Uri;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class abb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ abb(ygb ygbVar, boolean[] zArr, dyc dycVar) {
        this.a = (byte) 16;
        this.b = zArr;
        this.c = dycVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:260:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0718  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean isEmpty;
        boolean z2;
        String a0;
        TLRPC.Chat N0;
        fi7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        byte b = this.a;
        int i = 4;
        byte b2 = 3;
        byte b3 = 2;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        r12 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                meb mebVar = (meb) obj2;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj;
                ut9 ut9Var = mebVar.Q2;
                if (ut9Var != null) {
                    mebVar.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) mebVar.q1();
                    zu9 zu9Var = ut9Var.a;
                    pu9 pu9Var = zu9Var.d;
                    if (tL_starGiftUnique != null && starGiftAttribute != null) {
                        t65 t65Var = zu9Var.y;
                        if (t65Var != null) {
                            t65Var.x.F0(tL_starGiftUnique.gift_id);
                            zu9Var.y.j();
                        }
                        pu9Var.l.clear();
                        pu9Var.m.clear();
                        pu9Var.n.clear();
                        pu9Var.v(null);
                        zu9Var.P = null;
                        zu9Var.R = null;
                        if (pu9Var.m() || !pu9Var.k(tL_starGiftUnique.gift_id)) {
                            zu9Var.P = starGiftAttribute;
                            zu9Var.Q = tL_starGiftUnique.gift_id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(Long.valueOf(tL_starGiftUnique.gift_id));
                            pu9Var.t(arrayList2);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = pu9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = pu9Var.i.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                isEmpty = pu9Var.j.isEmpty();
                            } else {
                                z = false;
                                if (z) {
                                    zu9Var.P = starGiftAttribute;
                                    zu9Var.Q = tL_starGiftUnique.gift_id;
                                    pu9Var.r();
                                } else if (!zu9Var.h0(starGiftAttribute)) {
                                    pu9Var.r();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        zu9Var.L0();
                        break;
                    }
                }
                break;
            case 1:
                meb mebVar2 = (meb) obj2;
                Long l = (Long) obj;
                String str2 = (l.longValue() >= 0 || (N0 = pq7.v1(mebVar2.a).N0(Long.valueOf(-l.longValue()))) == null) ? "" : N0.title;
                d61 j = mebVar2.j();
                if (TextUtils.isEmpty(str2)) {
                    a0 = xo6.M0(2131749302, null);
                    z2 = true;
                } else {
                    z2 = true;
                    a0 = xo6.a0(null, null, 2131749303, str2);
                }
                w51 Q = j.Q(R.raw.contact_check, 36, cn.W2(a0));
                Q.u = z2;
                Q.j();
                break;
            case 2:
                j56 j56Var = (j56) obj;
                Runnable runnable = ((Runnable[]) obj2)[0];
                if (runnable != null) {
                    runnable.run();
                }
                j56Var.a(0L);
                break;
            case 3:
                meb mebVar3 = (meb) obj2;
                if (((ygb) obj).e) {
                    mebVar3.e2.setLoading(false);
                    mebVar3.k1();
                    break;
                } else {
                    w51 Q2 = mebVar3.j().Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 4:
                TextView textView = (TextView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    c81[] c81VarArr = (c81[]) spanned.getSpans(0, spanned.length(), c81.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (c81VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(c81VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - cn.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        break;
                    }
                }
                break;
            case 5:
                Boolean bool = Boolean.FALSE;
                ((st2) obj2).a(bool);
                ((n18) obj).a(bool);
                break;
            case 6:
                pq7.v1(((meb) obj2).a).d4((TLRPC.Updates) ((TLObject) obj), false);
                break;
            case 7:
                ((meb) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 8:
                meb mebVar4 = (meb) obj2;
                d61.b0((yx1) obj).L(R.raw.gift, xo6.M0(2131744546, null), cn.W2(xo6.a0(null, null, 2131744544, km3.s(mebVar4.R1))), xo6.M0(2131744545, null), new fcb(mebVar4, b2)).k(true);
                break;
            case 9:
                meb mebVar5 = (meb) obj2;
                ((boolean[]) obj)[0] = true;
                mebVar5.e2.setLoading(false);
                mebVar5.k1();
                break;
            case 10:
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj;
                y50.w(xo6.a0(null, null, 2131749304, tL_starGiftUnique2.title + " #" + tL_starGiftUnique2.num), ((meb) obj2).j(), R.raw.ic_delete, 36);
                break;
            case 11:
                ((meb) obj2).v2((CharSequence) obj);
                break;
            case 12:
                ((meb) obj2).J1((TL_stars.TL_payments_uniqueStarGift) obj);
                break;
            case 13:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((ef) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        ax2.v(null, 2131743327, d61.b0(T), R.raw.error, 36);
                        break;
                    } else {
                        ax2.v(null, 2131743326, d61.b0(T), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 14:
                afb afbVar = (afb) obj2;
                yx1 yx1Var = (yx1) obj;
                di0 di0Var = afbVar.b;
                if (di0Var != null) {
                    try {
                        di0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    afbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    di0 di0Var2 = afbVar.b;
                    if (di0Var2 instanceof eg2) {
                        messageObject = ((eg2) di0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((di0Var2 instanceof fo1) && (messageObject = ((fo1) di0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList3 = arrayList;
                    wgb wgbVar = ygb.v(messageObject.K1, false).B;
                    if (wgbVar != null) {
                        wgbVar.b();
                    }
                    TLRPC.ChatFull chatFull = yx1Var.x8;
                    fi7 fi7Var = messageObject;
                    ujb ujbVar = new ujb(afbVar.getContext(), yx1Var.getCurrentAccount(), yx1Var.a(), yx1Var, fi7Var, arrayList3, chatFull == null || chatFull.paid_reactions_available, false, 0L, yx1Var.getResourceProvider());
                    fi7Var.i1();
                    di0 di0Var3 = afbVar.b;
                    ujbVar.O1 = yx1Var;
                    ujbVar.P1 = di0Var3;
                    ujbVar.show();
                    break;
                }
                break;
            case 15:
                TLObject tLObject = (TLObject) obj2;
                fz9 fz9Var = (fz9) obj;
                if (tLObject instanceof TL_stars.StarGifts) {
                    fz9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    fz9Var.a(null);
                    break;
                }
            case 16:
                boolean[] zArr = (boolean[]) obj2;
                dyc dycVar = (dyc) obj;
                if (!zArr[0]) {
                    dycVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 17:
                pgb pgbVar = (pgb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = pgbVar.l;
                int i3 = pgbVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    pq7.v1(i3).o4(tL_payments_savedStarGifts.users, false);
                    pq7.v1(i3).h4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList4.size() && ((TL_stars.SavedStarGift) arrayList4.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList4.add(i4, savedStarGift);
                        j38.f(i3).k(j38.M3, Long.valueOf(pgbVar.b), pgbVar);
                        break;
                    }
                }
                break;
            case 18:
                new d61(((i01[]) obj2)[0].H, (h8c) obj).Q(R.raw.copy, 36, xo6.M0(2131744397, null)).k(false);
                break;
            case 19:
                ujb ujbVar2 = (ujb) obj2;
                ujbVar2.M1 = true;
                ujbVar2.A0(new ugb((wgb) obj, b3));
                cn.h3(new ejb(ujbVar2, (byte) 1), 240L);
                break;
            case 20:
                ylb ylbVar = (ylb) obj;
                up4 up4Var = (up4) ((a36) ((zp8) obj2).b).f;
                up4Var.getClass();
                ft5 ft5Var = (ft5) up4Var.b;
                alf.q(ft5Var.k);
                b16 b16Var = ylbVar.e;
                HashSet hashSet = ft5Var.h;
                bw4 listIterator = b16Var.listIterator(0);
                while (listIterator.hasNext()) {
                    wlb wlbVar = (wlb) listIterator.next();
                    Object obj3 = wlbVar.a;
                    xlb xlbVar = wlbVar.c;
                    String str3 = wlbVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str3)) {
                        z06 z06Var = new z06(i);
                        z06 z06Var2 = new z06(i);
                        b16 b16Var2 = ft5Var.d;
                        f16 f16Var = xlbVar.c;
                        int size = b16Var2.size();
                        int i5 = i2;
                        while (i5 < size) {
                            Object obj4 = b16Var2.get(i5);
                            i5++;
                            int i6 = i2;
                            bu5 bu5Var = (bu5) obj4;
                            Uri uri = (Uri) bu5Var.b.get(obj3);
                            String str4 = bu5Var.a.b;
                            uri.getClass();
                            if (f16Var.containsKey(str4)) {
                                build = (Uri) f16Var.get(str4);
                                build.getClass();
                            } else {
                                build = ft5.b(uri, xlbVar).build();
                            }
                            if (build != null) {
                                z06Var.c(build);
                                z06Var2.c(uri);
                            }
                            i2 = i6;
                        }
                        int i7 = i2;
                        ft5.d(wlbVar, ft5Var.e, z06Var, z06Var2);
                        ft5.d(wlbVar, ft5Var.f, z06Var, z06Var2);
                        ft5.d(wlbVar, ft5Var.g, z06Var, z06Var2);
                        hashSet.add(str3);
                        ew6 ew6Var = ft5Var.b;
                        zq9 g = z06Var.g();
                        zq9 g2 = z06Var2.g();
                        HashMap hashMap = ((hh3) ew6Var.a).d;
                        alf.q(g.d == g2.d ? 1 : i7);
                        for (int i8 = i7; i8 < g.d; i8++) {
                            gh3 gh3Var = (gh3) hashMap.get(g2.get(i8));
                            gh3Var.getClass();
                            Uri uri2 = (Uri) g.get(i8);
                            gh3Var.a.b.put(str3, uri2);
                            HashMap hashMap2 = gh3Var.b;
                            fh3 fh3Var = (fh3) hashMap2.get(uri2);
                            if (fh3Var == null) {
                                hashMap2.put(uri2, new fh3(gh3Var.d, uri2, str3));
                            } else {
                                fh3Var.b.add(str3);
                            }
                            hashMap.put(uri2, gh3Var);
                        }
                        i2 = i7;
                        i = 4;
                    }
                }
                ft5Var.m = ylbVar.d;
                ft5Var.e(-9223372036854775807L);
                break;
            case 21:
                bnb bnbVar = (bnb) obj2;
                bnbVar.K = false;
                ymb[] ymbVarArr = (ymb[]) ((ArrayList) obj).toArray(new ymb[0]);
                bnbVar.L = ymbVarArr;
                if (ymbVarArr.length > 0) {
                    bnbVar.f0.setScaleX(0.3f);
                    bnbVar.f0.setScaleY(0.3f);
                    bnbVar.f0.setAlpha(0.0f);
                    bnbVar.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(m93.f).start();
                    break;
                }
                break;
            case 22:
                gnb gnbVar = (gnb) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (gnbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = gnbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        gnbVar.d(gnbVar.r, gnbVar.f, gnbVar.s);
                        break;
                    }
                }
                break;
            case 23:
                ((StickersActivity) obj2).z0((gnb) obj);
                break;
            case 24:
                j38 f2 = j38.f(hwc.w0);
                Boolean bool2 = Boolean.FALSE;
                f2.m(j38.y3, bool2, (TLObject) obj2, (TLRPC.Document) obj, null, bool2);
                break;
            case 25:
                yy1 yy1Var = (yy1) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                if (yy1Var != null) {
                    yy1Var.a(Boolean.valueOf(tL_error2 == null));
                    break;
                }
                break;
            case 26:
                hpb hpbVar = (hpb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                jpb jpbVar = hpbVar.q;
                int i9 = hpbVar.c;
                ArrayList arrayList5 = hpbVar.i;
                hpbVar.I = 0;
                if (tLObject3 instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject3;
                    pq7.v1(i9).o4(tL_foundStories.users, false);
                    pq7.v1(i9).h4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList6 = tL_foundStories.stories;
                    int size2 = arrayList6.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList6.get(i10);
                        i10++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = km3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList5.size();
                        fi7 fi7Var2 = new fi7(i9, tL_foundStory2.storyItem);
                        fi7Var2.s0(false);
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(Integer.valueOf(arrayList5.size()));
                        hpbVar.F.add(arrayList7);
                        arrayList5.add(fi7Var2);
                    }
                    hpbVar.J = Math.max(arrayList5.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        hpbVar.J = arrayList5.size();
                    }
                    if (arrayList5.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    hpbVar.H = str;
                    hpbVar.G = false;
                    cn.r(jpbVar);
                    cn.g3(jpbVar);
                    break;
                }
                break;
            case 27:
                ipb ipbVar = (ipb) obj2;
                ArrayList arrayList8 = ipbVar.h;
                arrayList8.clear();
                arrayList8.addAll((List) obj);
                ipbVar.d = true;
                ipbVar.e = false;
                ipbVar.d();
                j38.f(ipbVar.a).k(j38.p3, Long.valueOf(ipbVar.b), ipbVar);
                break;
            case 28:
                ipb ipbVar2 = (ipb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList9 = ipbVar2.g;
                ArrayList arrayList10 = ipbVar2.h;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject4;
                    ArrayList arrayList11 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList12 = tL_albums.albums;
                    int size3 = arrayList12.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList12.get(i11);
                        i11++;
                        arrayList11.add(npb.a(tL_storyAlbum));
                    }
                    arrayList10.clear();
                    arrayList10.addAll(arrayList11);
                    arrayList9.clear();
                    arrayList9.addAll(arrayList11);
                    ipbVar2.f = true;
                    ipbVar2.e = false;
                    ipbVar2.g(true);
                    break;
                } else if (tLObject4 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList10.clear();
                    arrayList10.addAll(arrayList9);
                    ipbVar2.f = true;
                    ipbVar2.e = false;
                    j38.f(ipbVar2.a).k(j38.p3, Long.valueOf(ipbVar2.b), ipbVar2);
                    break;
                }
                break;
            default:
                ((kyc) obj).a((mpb) obj2);
                break;
        }
    }

    public /* synthetic */ abb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
