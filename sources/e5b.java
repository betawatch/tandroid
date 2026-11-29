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
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e5b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0332 A[Catch: all -> 0x035c, TryCatch #1 {all -> 0x035c, blocks: (B:160:0x0279, B:163:0x0289, B:165:0x02a9, B:167:0x02b3, B:169:0x02c3, B:171:0x02c9, B:174:0x031a, B:176:0x0332, B:177:0x0336, B:182:0x02ed, B:184:0x02f1), top: B:159:0x0279 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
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
        l84 l84Var;
        byte b = this.a;
        int i2 = 4;
        String str = null;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                d5b d5bVar = (d5b) obj;
                ci4 ci4Var = ((g5b) ((e29) obj2).b).e;
                ci4Var.getClass();
                oi5 oi5Var = (oi5) ci4Var.b;
                kze.p(oi5Var.k);
                kq5 kq5Var = d5bVar.e;
                HashSet hashSet = oi5Var.h;
                iq5 listIterator = kq5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    b5b b5bVar = (b5b) listIterator.next();
                    Object obj3 = b5bVar.a;
                    c5b c5bVar = b5bVar.c;
                    String str2 = b5bVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        hq5 hq5Var = new hq5(i2);
                        hq5 hq5Var2 = new hq5(i2);
                        kq5 kq5Var2 = oi5Var.d;
                        oq5 oq5Var = c5bVar.c;
                        int size = kq5Var2.size();
                        int i3 = b2;
                        while (i3 < size) {
                            Object obj4 = kq5Var2.get(i3);
                            i3++;
                            kj5 kj5Var = (kj5) obj4;
                            Uri uri = (Uri) kj5Var.b.get(obj3);
                            String str3 = kj5Var.a.b;
                            uri.getClass();
                            if (oq5Var.containsKey(str3)) {
                                build = (Uri) oq5Var.get(str3);
                                build.getClass();
                            } else {
                                build = oi5.b(uri, c5bVar).build();
                            }
                            if (build != null) {
                                hq5Var.c(build);
                                hq5Var2.c(uri);
                            }
                        }
                        oi5.d(b5bVar, oi5Var.e, hq5Var, hq5Var2);
                        oi5.d(b5bVar, oi5Var.f, hq5Var, hq5Var2);
                        oi5.d(b5bVar, oi5Var.g, hq5Var, hq5Var2);
                        hashSet.add(str2);
                        tp9 tp9Var = oi5Var.b;
                        bc9 f = hq5Var.f();
                        bc9 f2 = hq5Var2.f();
                        HashMap hashMap = ((uc3) tp9Var.b).d;
                        kze.p(f.d == f2.d);
                        for (int i4 = 0; i4 < f.d; i4++) {
                            tc3 tc3Var = (tc3) hashMap.get(f2.get(i4));
                            tc3Var.getClass();
                            Uri uri2 = (Uri) f.get(i4);
                            tc3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = tc3Var.b;
                            sc3 sc3Var = (sc3) hashMap2.get(uri2);
                            if (sc3Var == null) {
                                hashMap2.put(uri2, new sc3(tc3Var.d, uri2, str2));
                            } else {
                                sc3Var.b.add(str2);
                            }
                            hashMap.put(uri2, tc3Var);
                        }
                        i2 = 4;
                        b2 = 0;
                    }
                }
                oi5Var.m = d5bVar.d;
                oi5Var.e(-9223372036854775807L);
                break;
            case 1:
                h6b h6bVar = (h6b) obj2;
                h6bVar.H = false;
                e6b[] e6bVarArr = (e6b[]) ((ArrayList) obj).toArray(new e6b[0]);
                h6bVar.I = e6bVarArr;
                if (e6bVarArr.length > 0) {
                    h6bVar.c0.setScaleX(0.3f);
                    h6bVar.c0.setScaleY(0.3f);
                    h6bVar.c0.setAlpha(0.0f);
                    h6bVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(r53.f).start();
                    break;
                }
                break;
            case 2:
                m6b m6bVar = (m6b) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (m6bVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = m6bVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        m6bVar.d(m6bVar.r, m6bVar.f, m6bVar.s);
                        break;
                    }
                }
                break;
            case 3:
                ((StickersActivity) obj2).r0((m6b) obj);
                break;
            case 4:
                op7 f3 = op7.f(aec.t0);
                Boolean bool = Boolean.FALSE;
                f3.m(op7.t3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
                break;
            case 5:
                xw1 xw1Var = (xw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (xw1Var != null) {
                    xw1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 6:
                n8b n8bVar = (n8b) obj2;
                TLObject tLObject = (TLObject) obj;
                p8b p8bVar = n8bVar.q;
                int i5 = n8bVar.c;
                ArrayList arrayList = n8bVar.i;
                n8bVar.I = 0;
                if (tLObject instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject;
                    ye7.t1(i5).k4(tL_foundStories.users, false);
                    ye7.t1(i5).d4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList2 = tL_foundStories.stories;
                    int size2 = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList2.get(i6);
                        i6++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = fh3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList.size();
                        s67 s67Var = new s67(i5, tL_foundStory2.storyItem);
                        s67Var.r0(false);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(Integer.valueOf(arrayList.size()));
                        n8bVar.F.add(arrayList3);
                        arrayList.add(s67Var);
                    }
                    n8bVar.J = Math.max(arrayList.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        n8bVar.J = arrayList.size();
                    }
                    if (arrayList.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    n8bVar.H = str;
                    n8bVar.G = false;
                    hm.r(p8bVar);
                    hm.c3(p8bVar);
                    break;
                }
                break;
            case 7:
                o8b o8bVar = (o8b) obj2;
                ArrayList arrayList4 = o8bVar.h;
                arrayList4.clear();
                arrayList4.addAll((List) obj);
                o8bVar.d = true;
                o8bVar.e = false;
                o8bVar.d();
                op7.f(o8bVar.a).k(op7.k3, Long.valueOf(o8bVar.b), o8bVar);
                break;
            case 8:
                o8b o8bVar2 = (o8b) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = o8bVar2.g;
                ArrayList arrayList6 = o8bVar2.h;
                if (tLObject2 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject2;
                    ArrayList arrayList7 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = tL_albums.albums;
                    int size3 = arrayList8.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        arrayList7.add(t8b.a(tL_storyAlbum));
                    }
                    arrayList6.clear();
                    arrayList6.addAll(arrayList7);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList7);
                    o8bVar2.f = true;
                    o8bVar2.e = false;
                    o8bVar2.f(true);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList6.clear();
                    arrayList6.addAll(arrayList5);
                    o8bVar2.f = true;
                    o8bVar2.e = false;
                    op7.f(o8bVar2.a).k(op7.k3, Long.valueOf(o8bVar2.b), o8bVar2);
                    break;
                }
                break;
            case 9:
                ((rfc) obj).a((s8b) obj2);
                break;
            case 10:
                ye7.t1(((y8b) obj2).N.a).P1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 11:
                y8b y8bVar = (y8b) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                zab zabVar = y8bVar.c;
                zabVar.w = true;
                z8b z8bVar = y8bVar.N;
                if (z8bVar.m(tL_error2)) {
                    zabVar.x = null;
                } else {
                    zabVar.x = tL_error2;
                }
                y8bVar.d = true;
                y8bVar.J = true;
                y8bVar.I = true;
                z8bVar.w.d(zabVar);
                break;
            case 12:
                y8b y8bVar2 = (y8b) obj2;
                y8bVar2.c.c((File) obj);
                hm.c3(new w8b(y8bVar2, b2));
                break;
            case 13:
                l9b l9bVar = (l9b) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                nh7 nh7Var = l9bVar.b;
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                try {
                    long n = fh3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i8 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i8, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                tab.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i8).stepThis().dispose();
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
                            l9bVar.l(n, storyItem);
                            Locale locale3 = Locale.US;
                            SQLiteCursor queryFinalized3 = sQLiteDatabase.queryFinalized("SELECT story_id FROM stories WHERE dialog_id = " + n + " AND story_id = " + i8, new Object[0]);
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
                    nh7Var.p(th, true);
                    return;
                }
            case 14:
                ((l9b) obj2).j((ArrayList) obj);
                break;
            case 15:
                e8b e8bVar = (e8b) obj;
                nh7 nh7Var2 = ((l9b) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = nh7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    nh7Var2.p(e, true);
                }
                hm.c3(new e5b(e8bVar, longSparseIntArray, (byte) 16));
                break;
            case 16:
                ((e8b) obj2).a((LongSparseIntArray) obj);
                break;
            case 17:
                ((l9b) obj2).f((e8b) obj);
                break;
            case 18:
                ((e8b) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 19:
                Runnable runnable2 = (Runnable) obj;
                if (!((ow0) obj2).b) {
                    runnable2.run();
                    break;
                }
                break;
            case 20:
                ow0 ow0Var = (ow0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((e5b) ow0Var.d).run();
                m9b m9bVar = (m9b) ow0Var.e;
                if (m9bVar != null) {
                    m9bVar.K();
                    break;
                }
                break;
            case 21:
                n9b n9bVar = (n9b) obj2;
                View view = (View) obj;
                n9bVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                v51 v51Var = n9bVar.H;
                if (v51Var != null) {
                    v51Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                n9bVar.N = false;
                n9bVar.e();
                break;
            case 22:
                cab cabVar = (cab) obj2;
                o86 o86Var = (o86) obj;
                o86 o86Var2 = cabVar.a;
                if (o86Var == o86Var2 && o86Var2 != null) {
                    CharacterStyle characterStyle = o86Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        dab dabVar = cabVar.v;
                        k86 k86Var = cabVar.c;
                        Objects.requireNonNull(k86Var);
                        dabVar.L.H((URLSpan) characterStyle, dabVar, new bab(k86Var, b2));
                        cabVar.a = null;
                        break;
                    }
                }
                break;
            case 23:
                oab oabVar = (oab) obj2;
                wn3 wn3Var = (wn3) obj;
                if (wn3Var != null) {
                    oab.z = oabVar.b;
                    oab.A = wn3Var;
                }
                if (!oabVar.h) {
                    oabVar.f = wn3Var;
                    if (wn3Var != null && (runnable = oabVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 24:
                zab zabVar2 = (zab) obj2;
                TLObject tLObject3 = (TLObject) obj;
                zabVar2.e1 = 0;
                if (tLObject3 instanceof Vector) {
                    zabVar2.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject3;
                    for (int i9 = 0; i9 < vector.objects.size(); i9++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i9);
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
                            zabVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 25:
                pbb pbbVar = (pbb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    ye7.t1(pbbVar.a).k4(webpagepreview.users, false);
                    ye7.t1(pbbVar.a).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            pbbVar.b2 = webPage;
                            if (pbb.c1(webPage)) {
                                TLRPC.WebPage webPage2 = pbbVar.b2;
                                j = webPage2 == null ? 0L : webPage2.id;
                                pbbVar.a2 = j;
                                pbbVar.b2 = null;
                                pbbVar.c2 = j != 0;
                                l84Var = pbbVar.S1;
                                if (l84Var != null) {
                                    l84Var.O(true);
                                    break;
                                }
                            } else {
                                pbbVar.a2 = 0L;
                            }
                        } else {
                            pbbVar.b2 = null;
                            pbbVar.a2 = 0L;
                        }
                        j = 0;
                        pbbVar.c2 = j != 0;
                        l84Var = pbbVar.S1;
                        if (l84Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                pbbVar.c2 = j != 0;
                l84Var = pbbVar.S1;
                if (l84Var != null) {
                }
                break;
            case 26:
                pbb pbbVar2 = (pbb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) pbbVar2.getContext().getSystemService("clipboard");
                hv3 hv3Var = pbbVar2.T1.d;
                boolean z = (TextUtils.isEmpty(hv3Var.getText()) || TextUtils.equals(hv3Var.getText(), "https://") || TextUtils.isEmpty(hv3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip();
                um8.t(textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f), r53.h, 300L);
                break;
            case 27:
                sbb sbbVar = (sbb) obj2;
                ei5 ei5Var = (ei5) obj;
                sbbVar.d.removeView(ei5Var);
                if (ei5Var == sbbVar.c) {
                    sbbVar.b = null;
                    sbbVar.invalidate();
                    sbbVar.b(false);
                    break;
                }
                break;
            case 28:
                wcb wcbVar = (wcb) obj2;
                HashMap h0 = ((nh7) obj).h0();
                if (!h0.isEmpty()) {
                    hm.c3(new e5b(wcbVar, h0, (byte) 29));
                    break;
                }
                break;
            default:
                wcb wcbVar2 = (wcb) obj2;
                HashMap hashMap3 = (HashMap) obj;
                HashMap hashMap4 = wcbVar2.J1;
                if (hashMap4 == null) {
                    hashMap4 = new HashMap();
                    wcbVar2.J1 = hashMap4;
                }
                hashMap4.putAll(hashMap3);
                break;
        }
    }
}
