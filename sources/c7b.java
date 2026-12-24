// default package

import android.net.Uri;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c7b(a9b a9bVar, boolean[] zArr, vpc vpcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = vpcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01af A[Catch: all -> 0x01d9, TryCatch #2 {all -> 0x01d9, blocks: (B:64:0x00f6, B:67:0x0106, B:69:0x0126, B:71:0x0130, B:73:0x0140, B:75:0x0146, B:78:0x0197, B:80:0x01af, B:81:0x01b3, B:86:0x016a, B:88:0x016e), top: B:63:0x00f6 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        fc7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        int i;
        Object[] objArr;
        byte b = this.a;
        int i2 = 4;
        byte b2 = 2;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        r5 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                d7b d7bVar = (d7b) obj2;
                zv1 zv1Var = (zv1) obj;
                rg0 rg0Var = d7bVar.b;
                if (rg0Var != null) {
                    try {
                        rg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    d7bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    rg0 rg0Var2 = d7bVar.b;
                    if (rg0Var2 instanceof yd2) {
                        messageObject = ((yd2) rg0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((rg0Var2 instanceof im1) && (messageObject = ((im1) rg0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList2 = arrayList;
                    y8b y8bVar = a9b.v(messageObject.K1, false).B;
                    if (y8bVar != null) {
                        y8bVar.b();
                    }
                    TLRPC.ChatFull chatFull = zv1Var.u8;
                    fc7 fc7Var = messageObject;
                    wbb wbbVar = new wbb(d7bVar.getContext(), zv1Var.getCurrentAccount(), zv1Var.a(), zv1Var, fc7Var, arrayList2, chatFull == null || chatFull.paid_reactions_available, false, 0L, zv1Var.getResourceProvider());
                    fc7Var.i1();
                    rg0 rg0Var3 = d7bVar.b;
                    wbbVar.L1 = zv1Var;
                    wbbVar.M1 = rg0Var3;
                    wbbVar.show();
                    break;
                }
                break;
            case 1:
                TLObject tLObject = (TLObject) obj2;
                gr9 gr9Var = (gr9) obj;
                if (tLObject instanceof TL_stars.StarGifts) {
                    gr9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    gr9Var.a(null);
                    break;
                }
            case 2:
                boolean[] zArr = (boolean[]) obj2;
                vpc vpcVar = (vpc) obj;
                if (!zArr[0]) {
                    vpcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 3:
                r8b r8bVar = (r8b) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList3 = r8bVar.l;
                int i3 = r8bVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    pk7.u1(i3).m4(tL_payments_savedStarGifts.users, false);
                    pk7.u1(i3).f4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList3.size() && ((TL_stars.SavedStarGift) arrayList3.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList3.add(i4, savedStarGift);
                        xw7.f(i3).k(xw7.M3, Long.valueOf(r8bVar.b), r8bVar);
                        break;
                    }
                }
                break;
            case 4:
                new j41(((ry0[]) obj2)[0].E, (k0c) obj).Q(R.raw.copy, 36, wi6.M0(2131744428, null)).k(false);
                break;
            case 5:
                wbb wbbVar2 = (wbb) obj2;
                wbbVar2.J1 = true;
                wbbVar2.A0(new w8b((y8b) obj, b2));
                bm.h3(new gbb(wbbVar2, (byte) 1), 240L);
                break;
            case 6:
                beb bebVar = (beb) obj;
                en4 en4Var = ((deb) ((k59) obj2).b).e;
                en4Var.getClass();
                rn5 rn5Var = (rn5) en4Var.b;
                uaf.p(rn5Var.k);
                lv5 lv5Var = bebVar.e;
                HashSet hashSet = rn5Var.h;
                jv5 listIterator = lv5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    zdb zdbVar = (zdb) listIterator.next();
                    Object obj3 = zdbVar.a;
                    aeb aebVar = zdbVar.c;
                    String str2 = zdbVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        iv5 iv5Var = new iv5(i2);
                        iv5 iv5Var2 = new iv5(i2);
                        lv5 lv5Var2 = rn5Var.d;
                        pv5 pv5Var = aebVar.c;
                        int size = lv5Var2.size();
                        int i5 = b3;
                        while (i5 < size) {
                            Object obj4 = lv5Var2.get(i5);
                            i5++;
                            byte b4 = b3;
                            no5 no5Var = (no5) obj4;
                            Uri uri = (Uri) no5Var.b.get(obj3);
                            String str3 = no5Var.a.b;
                            uri.getClass();
                            if (pv5Var.containsKey(str3)) {
                                build = (Uri) pv5Var.get(str3);
                                build.getClass();
                            } else {
                                build = rn5.b(uri, aebVar).build();
                            }
                            if (build != null) {
                                iv5Var.c(build);
                                iv5Var2.c(uri);
                            }
                            b3 = b4;
                        }
                        byte b5 = b3;
                        rn5.d(zdbVar, rn5Var.e, iv5Var, iv5Var2);
                        rn5.d(zdbVar, rn5Var.f, iv5Var, iv5Var2);
                        rn5.d(zdbVar, rn5Var.g, iv5Var, iv5Var2);
                        hashSet.add(str2);
                        zd3 zd3Var = rn5Var.b;
                        gk9 f = iv5Var.f();
                        gk9 f2 = iv5Var2.f();
                        HashMap hashMap = ((de3) zd3Var.a).d;
                        uaf.p(f.d == f2.d ? 1 : b5);
                        for (int i6 = b5; i6 < f.d; i6++) {
                            ce3 ce3Var = (ce3) hashMap.get(f2.get(i6));
                            ce3Var.getClass();
                            Uri uri2 = (Uri) f.get(i6);
                            ce3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = ce3Var.b;
                            be3 be3Var = (be3) hashMap2.get(uri2);
                            if (be3Var == null) {
                                hashMap2.put(uri2, new be3(ce3Var.d, uri2, str2));
                            } else {
                                be3Var.b.add(str2);
                            }
                            hashMap.put(uri2, ce3Var);
                        }
                        b3 = b5;
                        i2 = 4;
                    }
                }
                rn5Var.m = bebVar.d;
                rn5Var.e(-9223372036854775807L);
                break;
            case 7:
                gfb gfbVar = (gfb) obj2;
                gfbVar.H = false;
                dfb[] dfbVarArr = (dfb[]) ((ArrayList) obj).toArray(new dfb[0]);
                gfbVar.I = dfbVarArr;
                if (dfbVarArr.length > 0) {
                    gfbVar.c0.setScaleX(0.3f);
                    gfbVar.c0.setScaleY(0.3f);
                    gfbVar.c0.setAlpha(0.0f);
                    gfbVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(a73.f).start();
                    break;
                }
                break;
            case 8:
                lfb lfbVar = (lfb) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (lfbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = lfbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        lfbVar.d(lfbVar.r, lfbVar.f, lfbVar.s);
                        break;
                    }
                }
                break;
            case 9:
                ((StickersActivity) obj2).s0((lfb) obj);
                break;
            case 10:
                xw7 f3 = xw7.f(znc.t0);
                Boolean bool = Boolean.FALSE;
                f3.m(xw7.y3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
                break;
            case 11:
                xw1 xw1Var = (xw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (xw1Var != null) {
                    xw1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 12:
                mhb mhbVar = (mhb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ohb ohbVar = mhbVar.q;
                int i7 = mhbVar.c;
                ArrayList arrayList4 = mhbVar.i;
                mhbVar.I = 0;
                if (tLObject3 instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject3;
                    pk7.u1(i7).m4(tL_foundStories.users, false);
                    pk7.u1(i7).f4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList5 = tL_foundStories.stories;
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList5.get(i8);
                        i8++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = qi3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList4.size();
                        fc7 fc7Var2 = new fc7(i7, tL_foundStory2.storyItem);
                        fc7Var2.s0(false);
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(Integer.valueOf(arrayList4.size()));
                        mhbVar.F.add(arrayList6);
                        arrayList4.add(fc7Var2);
                    }
                    mhbVar.J = Math.max(arrayList4.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        mhbVar.J = arrayList4.size();
                    }
                    if (arrayList4.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    mhbVar.H = str;
                    mhbVar.G = false;
                    bm.r(ohbVar);
                    bm.g3(ohbVar);
                    break;
                }
                break;
            case 13:
                nhb nhbVar = (nhb) obj2;
                ArrayList arrayList7 = nhbVar.h;
                arrayList7.clear();
                arrayList7.addAll((List) obj);
                nhbVar.d = true;
                nhbVar.e = false;
                nhbVar.d();
                xw7.f(nhbVar.a).k(xw7.p3, Long.valueOf(nhbVar.b), nhbVar);
                break;
            case 14:
                nhb nhbVar2 = (nhb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = nhbVar2.g;
                ArrayList arrayList9 = nhbVar2.h;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject4;
                    ArrayList arrayList10 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList11 = tL_albums.albums;
                    int size3 = arrayList11.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList11.get(i9);
                        i9++;
                        arrayList10.add(shb.a(tL_storyAlbum));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    nhbVar2.f = true;
                    nhbVar2.e = false;
                    nhbVar2.g(true);
                    break;
                } else if (tLObject4 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    nhbVar2.f = true;
                    nhbVar2.e = false;
                    xw7.f(nhbVar2.a).k(xw7.p3, Long.valueOf(nhbVar2.b), nhbVar2);
                    break;
                }
                break;
            case 15:
                ((cqc) obj).a((rhb) obj2);
                break;
            case 16:
                pk7.u1(((xhb) obj2).N.a).Q1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 17:
                xhb xhbVar = (xhb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                hkb hkbVar = xhbVar.c;
                hkbVar.w = true;
                yhb yhbVar = xhbVar.N;
                if (yhbVar.m(tL_error2)) {
                    hkbVar.x = null;
                } else {
                    hkbVar.x = tL_error2;
                }
                xhbVar.d = true;
                xhbVar.J = true;
                xhbVar.I = true;
                yhbVar.w.d(hkbVar);
                break;
            case 18:
                xhb xhbVar2 = (xhb) obj2;
                xhbVar2.c.c((File) obj);
                bm.g3(new vhb(xhbVar2, b3));
                break;
            case 19:
                jib jibVar = (jib) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                en7 en7Var = jibVar.b;
                SQLiteDatabase sQLiteDatabase = en7Var.b;
                try {
                    long n = qi3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i10 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                bkb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
                                byteBufferValue.reuse();
                            }
                            if (byteBufferValue2 != null) {
                                byteBufferValue2.reuse();
                            }
                            objArr = true;
                        } else {
                            objArr = false;
                        }
                        queryFinalized.dispose();
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10).stepThis().dispose();
                        if (objArr != false) {
                            i = -1;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                            int intValue = queryFinalized2.next() ? queryFinalized2.intValue(1) : 0;
                            queryFinalized2.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i = 0;
                        SQLiteCursor queryFinalized22 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized22.next()) {
                        }
                        queryFinalized22.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            jibVar.l(n, storyItem);
                            Locale locale3 = Locale.US;
                            SQLiteCursor queryFinalized3 = sQLiteDatabase.queryFinalized("SELECT story_id FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10, new Object[0]);
                            boolean next = queryFinalized3.next();
                            queryFinalized3.dispose();
                            if (!next) {
                                i = 1;
                                SQLiteCursor queryFinalized222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                                if (queryFinalized222.next()) {
                                }
                                queryFinalized222.dispose();
                                Locale locale222 = Locale.US;
                                sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i = 0;
                        SQLiteCursor queryFinalized2222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized2222.next()) {
                        }
                        queryFinalized2222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    en7Var.p(th, true);
                    return;
                }
            case 20:
                ((jib) obj2).j((ArrayList) obj);
                break;
            case 21:
                dhb dhbVar = (dhb) obj;
                en7 en7Var2 = ((jib) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = en7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    en7Var2.p(e, true);
                }
                bm.g3(new c7b((Object) dhbVar, (Object) longSparseIntArray, (byte) 22));
                break;
            case 22:
                ((dhb) obj2).a((LongSparseIntArray) obj);
                break;
            case 23:
                ((jib) obj2).f((dhb) obj);
                break;
            case 24:
                ((dhb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 25:
                Runnable runnable = (Runnable) obj;
                if (!((sw0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 26:
                sw0 sw0Var = (sw0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((c7b) sw0Var.d).run();
                kib kibVar = (kib) sw0Var.e;
                if (kibVar != null) {
                    kibVar.J();
                    break;
                }
                break;
            case 27:
                lib libVar = (lib) obj2;
                View view = (View) obj;
                libVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                b61 b61Var = libVar.H;
                if (b61Var != null) {
                    b61Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                libVar.N = false;
                libVar.e();
                break;
            case 28:
                zib zibVar = (zib) obj2;
                vd6 vd6Var = (vd6) obj;
                vd6 vd6Var2 = zibVar.a;
                if (vd6Var == vd6Var2 && vd6Var2 != null) {
                    CharacterStyle characterStyle = vd6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        ajb ajbVar = zibVar.v;
                        rd6 rd6Var = zibVar.c;
                        Objects.requireNonNull(rd6Var);
                        ajbVar.L.H((URLSpan) characterStyle, ajbVar, new mcb((Object) rd6Var, (byte) 12));
                        zibVar.a = null;
                        break;
                    }
                }
                break;
            default:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                sn1 sn1Var = (sn1) obj;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                sn1Var.run();
                break;
        }
    }

    public /* synthetic */ c7b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
