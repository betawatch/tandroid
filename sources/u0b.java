// default package

import android.content.ClipboardManager;
import android.net.Uri;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u0b(TLObject tLObject, TLRPC.Document document) {
        this.a = (byte) 7;
        this.c = tLObject;
        this.b = document;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02f2 A[Catch: all -> 0x031c, TryCatch #1 {all -> 0x031c, blocks: (B:145:0x0239, B:148:0x0249, B:150:0x0269, B:152:0x0273, B:154:0x0283, B:156:0x0289, B:159:0x02da, B:161:0x02f2, B:162:0x02f6, B:167:0x02ad, B:169:0x02b1), top: B:144:0x0239 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri build;
        int i;
        Object[] objArr;
        Runnable runnable;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        t74 t74Var;
        byte b = this.a;
        int i2 = 4;
        byte b2 = 2;
        String str = null;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                v0b v0bVar = (v0b) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = v0bVar.l;
                int i3 = v0bVar.a;
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    ef7.s1(i3).j4(tL_payments_savedStarGifts.users, false);
                    ef7.s1(i3).c4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList.size() && ((TL_stars.SavedStarGift) arrayList.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList.add(i4, savedStarGift);
                        lq7.f(i3).k(lq7.H3, Long.valueOf(v0bVar.b), v0bVar);
                        break;
                    }
                }
                break;
            case 1:
                new e31(((nx0[]) obj2)[0].F, (trb) obj).Q(R.raw.copy, 36, xd6.M0(2131744596, null)).k(false);
                break;
            case 2:
                y3b y3bVar = (y3b) obj2;
                y3bVar.N1 = true;
                y3bVar.F0(new a1b((c1b) obj, b2));
                hl.e3(new i3b(y3bVar, (byte) 1), 240L);
                break;
            case 3:
                d6b d6bVar = (d6b) obj;
                zh4 zh4Var = ((f6b) ((d39) obj2).b).e;
                zh4Var.getClass();
                xi5 xi5Var = (xi5) zh4Var.b;
                u0f.p(xi5Var.k);
                sq5 sq5Var = d6bVar.e;
                HashSet hashSet = xi5Var.h;
                qq5 listIterator = sq5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    b6b b6bVar = (b6b) listIterator.next();
                    Object obj3 = b6bVar.a;
                    c6b c6bVar = b6bVar.c;
                    String str2 = b6bVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        pq5 pq5Var = new pq5(i2);
                        pq5 pq5Var2 = new pq5(i2);
                        sq5 sq5Var2 = xi5Var.d;
                        wq5 wq5Var = c6bVar.c;
                        int size = sq5Var2.size();
                        int i5 = b3;
                        while (i5 < size) {
                            Object obj4 = sq5Var2.get(i5);
                            i5++;
                            byte b4 = b3;
                            tj5 tj5Var = (tj5) obj4;
                            Uri uri = (Uri) tj5Var.b.get(obj3);
                            String str3 = tj5Var.a.b;
                            uri.getClass();
                            if (wq5Var.containsKey(str3)) {
                                build = (Uri) wq5Var.get(str3);
                                build.getClass();
                            } else {
                                build = xi5.b(uri, c6bVar).build();
                            }
                            if (build != null) {
                                pq5Var.c(build);
                                pq5Var2.c(uri);
                            }
                            b3 = b4;
                        }
                        byte b5 = b3;
                        xi5.d(b6bVar, xi5Var.e, pq5Var, pq5Var2);
                        xi5.d(b6bVar, xi5Var.f, pq5Var, pq5Var2);
                        xi5.d(b6bVar, xi5Var.g, pq5Var, pq5Var2);
                        hashSet.add(str2);
                        rq9 rq9Var = xi5Var.b;
                        yc9 f = pq5Var.f();
                        yc9 f2 = pq5Var2.f();
                        HashMap hashMap = ((yb3) rq9Var.b).d;
                        u0f.p(f.d == f2.d ? 1 : b5);
                        for (int i6 = b5; i6 < f.d; i6++) {
                            xb3 xb3Var = (xb3) hashMap.get(f2.get(i6));
                            xb3Var.getClass();
                            Uri uri2 = (Uri) f.get(i6);
                            xb3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = xb3Var.b;
                            wb3 wb3Var = (wb3) hashMap2.get(uri2);
                            if (wb3Var == null) {
                                hashMap2.put(uri2, new wb3(xb3Var.d, uri2, str2));
                            } else {
                                wb3Var.b.add(str2);
                            }
                            hashMap.put(uri2, xb3Var);
                        }
                        b3 = b5;
                        i2 = 4;
                    }
                }
                xi5Var.m = d6bVar.d;
                xi5Var.e(-9223372036854775807L);
                break;
            case 4:
                g7b g7bVar = (g7b) obj2;
                g7bVar.H = false;
                d7b[] d7bVarArr = (d7b[]) ((ArrayList) obj).toArray(new d7b[0]);
                g7bVar.I = d7bVarArr;
                if (d7bVarArr.length > 0) {
                    g7bVar.c0.setScaleX(0.3f);
                    g7bVar.c0.setScaleY(0.3f);
                    g7bVar.c0.setAlpha(0.0f);
                    g7bVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(v43.f).start();
                    break;
                }
                break;
            case 5:
                l7b l7bVar = (l7b) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (l7bVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = l7bVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        l7bVar.d(l7bVar.r, l7bVar.f, l7bVar.s);
                        break;
                    }
                }
                break;
            case 6:
                ((StickersActivity) obj2).q0((l7b) obj);
                break;
            case 7:
                lq7 f3 = lq7.f(wec.t0);
                Boolean bool = Boolean.FALSE;
                f3.m(lq7.t3, bool, (TLObject) obj, (TLRPC.Document) obj2, null, bool);
                break;
            case 8:
                zv1 zv1Var = (zv1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (zv1Var != null) {
                    zv1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 9:
                n9b n9bVar = (n9b) obj2;
                TLObject tLObject2 = (TLObject) obj;
                p9b p9bVar = n9bVar.q;
                int i7 = n9bVar.c;
                ArrayList arrayList2 = n9bVar.i;
                n9bVar.I = 0;
                if (tLObject2 instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject2;
                    ef7.s1(i7).j4(tL_foundStories.users, false);
                    ef7.s1(i7).c4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList3 = tL_foundStories.stories;
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList3.get(i8);
                        i8++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = ig3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList2.size();
                        a77 a77Var = new a77(i7, tL_foundStory2.storyItem);
                        a77Var.r0(false);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(Integer.valueOf(arrayList2.size()));
                        n9bVar.F.add(arrayList4);
                        arrayList2.add(a77Var);
                    }
                    n9bVar.J = Math.max(arrayList2.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        n9bVar.J = arrayList2.size();
                    }
                    if (arrayList2.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    n9bVar.H = str;
                    n9bVar.G = false;
                    hl.r(p9bVar);
                    hl.d3(p9bVar);
                    break;
                }
                break;
            case 10:
                o9b o9bVar = (o9b) obj2;
                ArrayList arrayList5 = o9bVar.h;
                arrayList5.clear();
                arrayList5.addAll((List) obj);
                o9bVar.d = true;
                o9bVar.e = false;
                o9bVar.d();
                lq7.f(o9bVar.a).k(lq7.k3, Long.valueOf(o9bVar.b), o9bVar);
                break;
            case 11:
                o9b o9bVar2 = (o9b) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList6 = o9bVar2.g;
                ArrayList arrayList7 = o9bVar2.h;
                if (tLObject3 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject3;
                    ArrayList arrayList8 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList9 = tL_albums.albums;
                    int size3 = arrayList9.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList9.get(i9);
                        i9++;
                        arrayList8.add(t9b.a(tL_storyAlbum));
                    }
                    arrayList7.clear();
                    arrayList7.addAll(arrayList8);
                    arrayList6.clear();
                    arrayList6.addAll(arrayList8);
                    o9bVar2.f = true;
                    o9bVar2.e = false;
                    o9bVar2.f(true);
                    break;
                } else if (tLObject3 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList7.clear();
                    arrayList7.addAll(arrayList6);
                    o9bVar2.f = true;
                    o9bVar2.e = false;
                    lq7.f(o9bVar2.a).k(lq7.k3, Long.valueOf(o9bVar2.b), o9bVar2);
                    break;
                }
                break;
            case 12:
                ((ngc) obj).a((s9b) obj2);
                break;
            case 13:
                ef7.s1(((y9b) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 14:
                y9b y9bVar = (y9b) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                zbb zbbVar = y9bVar.c;
                zbbVar.w = true;
                z9b z9bVar = y9bVar.N;
                if (z9bVar.m(tL_error2)) {
                    zbbVar.x = null;
                } else {
                    zbbVar.x = tL_error2;
                }
                y9bVar.d = true;
                y9bVar.J = true;
                y9bVar.I = true;
                z9bVar.w.d(zbbVar);
                break;
            case 15:
                y9b y9bVar2 = (y9b) obj2;
                y9bVar2.c.c((File) obj);
                hl.d3(new w9b(y9bVar2, b3));
                break;
            case 16:
                kab kabVar = (kab) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                uh7 uh7Var = kabVar.b;
                SQLiteDatabase sQLiteDatabase = uh7Var.b;
                try {
                    long n = ig3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i10 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                tbb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            kabVar.l(n, storyItem);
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
                    uh7Var.p(th, true);
                    return;
                }
            case 17:
                ((kab) obj2).j((ArrayList) obj);
                break;
            case 18:
                e9b e9bVar = (e9b) obj;
                uh7 uh7Var2 = ((kab) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = uh7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    uh7Var2.p(e, true);
                }
                hl.d3(new u0b(e9bVar, longSparseIntArray, (byte) 19));
                break;
            case 19:
                ((e9b) obj2).a((LongSparseIntArray) obj);
                break;
            case 20:
                ((kab) obj2).f((e9b) obj);
                break;
            case 21:
                ((e9b) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 22:
                Runnable runnable2 = (Runnable) obj;
                if (!((pv0) obj2).b) {
                    runnable2.run();
                    break;
                }
                break;
            case 23:
                pv0 pv0Var = (pv0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((u0b) pv0Var.d).run();
                lab labVar = (lab) pv0Var.e;
                if (labVar != null) {
                    labVar.K();
                    break;
                }
                break;
            case 24:
                mab mabVar = (mab) obj2;
                View view = (View) obj;
                mabVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                w41 w41Var = mabVar.H;
                if (w41Var != null) {
                    w41Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                mabVar.N = false;
                mabVar.e();
                break;
            case 25:
                abb abbVar = (abb) obj2;
                w86 w86Var = (w86) obj;
                w86 w86Var2 = abbVar.a;
                if (w86Var == w86Var2 && w86Var2 != null) {
                    CharacterStyle characterStyle = w86Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        bbb bbbVar = abbVar.v;
                        s86 s86Var = abbVar.c;
                        Objects.requireNonNull(s86Var);
                        bbbVar.L.H((URLSpan) characterStyle, bbbVar, new lqa((Object) s86Var, (byte) 29));
                        abbVar.a = null;
                        break;
                    }
                }
                break;
            case 26:
                nbb nbbVar = (nbb) obj2;
                cn3 cn3Var = (cn3) obj;
                if (cn3Var != null) {
                    nbb.z = nbbVar.b;
                    nbb.A = cn3Var;
                }
                if (!nbbVar.h) {
                    nbbVar.f = cn3Var;
                    if (cn3Var != null && (runnable = nbbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 27:
                zbb zbbVar2 = (zbb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                zbbVar2.e1 = 0;
                if (tLObject4 instanceof Vector) {
                    zbbVar2.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject4;
                    for (int i11 = 0; i11 < vector.objects.size(); i11++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i11);
                        TLRPC.Document document2 = stickerSetCovered.cover;
                        if (document2 == null && !stickerSetCovered.covers.isEmpty()) {
                            document2 = stickerSetCovered.covers.get(0);
                        }
                        if (document2 == null && (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered)) {
                            TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                            if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                                document2 = tL_stickerSetFullCovered.documents.get(0);
                            }
                        }
                        if (document2 != null) {
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            zbbVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 28:
                ocb ocbVar = (ocb) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (tLObject5 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject5;
                    ef7.s1(ocbVar.a).j4(webpagepreview.users, false);
                    ef7.s1(ocbVar.a).c4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            ocbVar.b2 = webPage;
                            if (ocb.c1(webPage)) {
                                TLRPC.WebPage webPage2 = ocbVar.b2;
                                j = webPage2 == null ? 0L : webPage2.id;
                                ocbVar.a2 = j;
                                ocbVar.b2 = null;
                                ocbVar.c2 = j != 0;
                                t74Var = ocbVar.S1;
                                if (t74Var != null) {
                                    t74Var.O(true);
                                    break;
                                }
                            } else {
                                ocbVar.a2 = 0L;
                            }
                        } else {
                            ocbVar.b2 = null;
                            ocbVar.a2 = 0L;
                        }
                        j = 0;
                        ocbVar.c2 = j != 0;
                        t74Var = ocbVar.S1;
                        if (t74Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                ocbVar.c2 = j != 0;
                t74Var = ocbVar.S1;
                if (t74Var != null) {
                }
                break;
            default:
                ocb ocbVar2 = (ocb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) ocbVar2.getContext().getSystemService("clipboard");
                mu3 mu3Var = ocbVar2.T1.d;
                boolean z = (TextUtils.isEmpty(mu3Var.getText()) || TextUtils.equals(mu3Var.getText(), "https://") || TextUtils.isEmpty(mu3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip();
                tn8.t(textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f), v43.h, 300L);
                break;
        }
    }

    public /* synthetic */ u0b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
