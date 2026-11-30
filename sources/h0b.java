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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h0b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0308 A[Catch: all -> 0x0332, TryCatch #0 {all -> 0x0332, blocks: (B:150:0x024f, B:153:0x025f, B:155:0x027f, B:157:0x0289, B:159:0x0299, B:161:0x029f, B:164:0x02f0, B:166:0x0308, B:167:0x030c, B:172:0x02c3, B:174:0x02c7), top: B:149:0x024f }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00db  */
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
        r74 r74Var;
        byte b = this.a;
        int i2 = 4;
        byte b2 = 2;
        String str = null;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                new e31(((nx0[]) obj2)[0].F, (kqb) obj).Q(R.raw.copy, 36, sc6.M0(2131744596, null)).k(false);
                break;
            case 1:
                s2b s2bVar = (s2b) obj2;
                s2bVar.N1 = true;
                s2bVar.F0(new sza((uza) obj, b2));
                gl.e3(new c2b(s2bVar, (byte) 1), 240L);
                break;
            case 2:
                x4b x4bVar = (x4b) obj;
                e44 e44Var = ((z4b) ((t29) obj2).b).e;
                e44Var.getClass();
                th5 th5Var = (th5) e44Var.b;
                yye.p(th5Var.k);
                op5 op5Var = x4bVar.e;
                HashSet hashSet = th5Var.h;
                mp5 listIterator = op5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    v4b v4bVar = (v4b) listIterator.next();
                    Object obj3 = v4bVar.a;
                    w4b w4bVar = v4bVar.c;
                    String str2 = v4bVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        lp5 lp5Var = new lp5(i2);
                        lp5 lp5Var2 = new lp5(i2);
                        op5 op5Var2 = th5Var.d;
                        sp5 sp5Var = w4bVar.c;
                        int size = op5Var2.size();
                        int i3 = b3;
                        while (i3 < size) {
                            Object obj4 = op5Var2.get(i3);
                            i3++;
                            byte b4 = b3;
                            pi5 pi5Var = (pi5) obj4;
                            Uri uri = (Uri) pi5Var.b.get(obj3);
                            String str3 = pi5Var.a.b;
                            uri.getClass();
                            if (sp5Var.containsKey(str3)) {
                                build = (Uri) sp5Var.get(str3);
                                build.getClass();
                            } else {
                                build = th5.b(uri, w4bVar).build();
                            }
                            if (build != null) {
                                lp5Var.c(build);
                                lp5Var2.c(uri);
                            }
                            b3 = b4;
                        }
                        byte b5 = b3;
                        th5.d(v4bVar, th5Var.e, lp5Var, lp5Var2);
                        th5.d(v4bVar, th5Var.f, lp5Var, lp5Var2);
                        th5.d(v4bVar, th5Var.g, lp5Var, lp5Var2);
                        hashSet.add(str2);
                        kp9 kp9Var = th5Var.b;
                        rb9 f = lp5Var.f();
                        rb9 f2 = lp5Var2.f();
                        HashMap hashMap = ((vb3) kp9Var.b).d;
                        yye.p(f.d == f2.d ? 1 : b5);
                        for (int i4 = b5; i4 < f.d; i4++) {
                            ub3 ub3Var = (ub3) hashMap.get(f2.get(i4));
                            ub3Var.getClass();
                            Uri uri2 = (Uri) f.get(i4);
                            ub3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = ub3Var.b;
                            tb3 tb3Var = (tb3) hashMap2.get(uri2);
                            if (tb3Var == null) {
                                hashMap2.put(uri2, new tb3(ub3Var.d, uri2, str2));
                            } else {
                                tb3Var.b.add(str2);
                            }
                            hashMap.put(uri2, ub3Var);
                        }
                        b3 = b5;
                        i2 = 4;
                    }
                }
                th5Var.m = x4bVar.d;
                th5Var.e(-9223372036854775807L);
                break;
            case 3:
                a6b a6bVar = (a6b) obj2;
                a6bVar.H = false;
                x5b[] x5bVarArr = (x5b[]) ((ArrayList) obj).toArray(new x5b[0]);
                a6bVar.I = x5bVarArr;
                if (x5bVarArr.length > 0) {
                    a6bVar.c0.setScaleX(0.3f);
                    a6bVar.c0.setScaleY(0.3f);
                    a6bVar.c0.setAlpha(0.0f);
                    a6bVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(t43.f).start();
                    break;
                }
                break;
            case 4:
                f6b f6bVar = (f6b) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (f6bVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = f6bVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        f6bVar.d(f6bVar.r, f6bVar.f, f6bVar.s);
                        break;
                    }
                }
                break;
            case 5:
                ((StickersActivity) obj2).p0((f6b) obj);
                break;
            case 6:
                ep7 f3 = ep7.f(pdc.t0);
                Boolean bool = Boolean.FALSE;
                f3.m(ep7.u3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
                break;
            case 7:
                zv1 zv1Var = (zv1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (zv1Var != null) {
                    zv1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 8:
                g8b g8bVar = (g8b) obj2;
                TLObject tLObject = (TLObject) obj;
                i8b i8bVar = g8bVar.q;
                int i5 = g8bVar.c;
                ArrayList arrayList = g8bVar.i;
                g8bVar.I = 0;
                if (tLObject instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject;
                    ce7.s1(i5).j4(tL_foundStories.users, false);
                    ce7.s1(i5).c4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList2 = tL_foundStories.stories;
                    int size2 = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList2.get(i6);
                        i6++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = fg3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList.size();
                        y57 y57Var = new y57(i5, tL_foundStory2.storyItem);
                        y57Var.r0(false);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(Integer.valueOf(arrayList.size()));
                        g8bVar.F.add(arrayList3);
                        arrayList.add(y57Var);
                    }
                    g8bVar.J = Math.max(arrayList.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        g8bVar.J = arrayList.size();
                    }
                    if (arrayList.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    g8bVar.H = str;
                    g8bVar.G = false;
                    gl.r(i8bVar);
                    gl.d3(i8bVar);
                    break;
                }
                break;
            case 9:
                h8b h8bVar = (h8b) obj2;
                ArrayList arrayList4 = h8bVar.h;
                arrayList4.clear();
                arrayList4.addAll((List) obj);
                h8bVar.d = true;
                h8bVar.e = false;
                h8bVar.d();
                ep7.f(h8bVar.a).k(ep7.l3, Long.valueOf(h8bVar.b), h8bVar);
                break;
            case 10:
                h8b h8bVar2 = (h8b) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = h8bVar2.g;
                ArrayList arrayList6 = h8bVar2.h;
                if (tLObject2 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject2;
                    ArrayList arrayList7 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = tL_albums.albums;
                    int size3 = arrayList8.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        arrayList7.add(m8b.a(tL_storyAlbum));
                    }
                    arrayList6.clear();
                    arrayList6.addAll(arrayList7);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList7);
                    h8bVar2.f = true;
                    h8bVar2.e = false;
                    h8bVar2.f(true);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList6.clear();
                    arrayList6.addAll(arrayList5);
                    h8bVar2.f = true;
                    h8bVar2.e = false;
                    ep7.f(h8bVar2.a).k(ep7.l3, Long.valueOf(h8bVar2.b), h8bVar2);
                    break;
                }
                break;
            case 11:
                ((gfc) obj).a((l8b) obj2);
                break;
            case 12:
                ce7.s1(((r8b) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 13:
                r8b r8bVar = (r8b) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                rab rabVar = r8bVar.c;
                rabVar.w = true;
                s8b s8bVar = r8bVar.N;
                if (s8bVar.m(tL_error2)) {
                    rabVar.x = null;
                } else {
                    rabVar.x = tL_error2;
                }
                r8bVar.d = true;
                r8bVar.J = true;
                r8bVar.I = true;
                s8bVar.w.d(rabVar);
                break;
            case 14:
                r8b r8bVar2 = (r8b) obj2;
                r8bVar2.c.c((File) obj);
                gl.d3(new p8b(r8bVar2, b3));
                break;
            case 15:
                d9b d9bVar = (d9b) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                rg7 rg7Var = d9bVar.b;
                SQLiteDatabase sQLiteDatabase = rg7Var.b;
                try {
                    long n = fg3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i8 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i8, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                lab.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            d9bVar.l(n, storyItem);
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
                    rg7Var.p(th, true);
                    return;
                }
            case 16:
                ((d9b) obj2).j((ArrayList) obj);
                break;
            case 17:
                x7b x7bVar = (x7b) obj;
                rg7 rg7Var2 = ((d9b) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = rg7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    rg7Var2.p(e, true);
                }
                gl.d3(new h0b(x7bVar, longSparseIntArray, (byte) 18));
                break;
            case 18:
                ((x7b) obj2).a((LongSparseIntArray) obj);
                break;
            case 19:
                ((d9b) obj2).f((x7b) obj);
                break;
            case 20:
                ((x7b) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 21:
                Runnable runnable2 = (Runnable) obj;
                if (!((pv0) obj2).b) {
                    runnable2.run();
                    break;
                }
                break;
            case 22:
                pv0 pv0Var = (pv0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((h0b) pv0Var.d).run();
                e9b e9bVar = (e9b) pv0Var.e;
                if (e9bVar != null) {
                    e9bVar.K();
                    break;
                }
                break;
            case 23:
                f9b f9bVar = (f9b) obj2;
                View view = (View) obj;
                f9bVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                w41 w41Var = f9bVar.H;
                if (w41Var != null) {
                    w41Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                f9bVar.N = false;
                f9bVar.e();
                break;
            case 24:
                t9b t9bVar = (t9b) obj2;
                t76 t76Var = (t76) obj;
                t76 t76Var2 = t9bVar.a;
                if (t76Var == t76Var2 && t76Var2 != null) {
                    CharacterStyle characterStyle = t76Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        u9b u9bVar = t9bVar.v;
                        p76 p76Var = t9bVar.c;
                        Objects.requireNonNull(p76Var);
                        u9bVar.L.H((URLSpan) characterStyle, u9bVar, new epa((Object) p76Var, (byte) 28));
                        t9bVar.a = null;
                        break;
                    }
                }
                break;
            case 25:
                gab gabVar = (gab) obj2;
                zm3 zm3Var = (zm3) obj;
                if (zm3Var != null) {
                    gab.z = gabVar.b;
                    gab.A = zm3Var;
                }
                if (!gabVar.h) {
                    gabVar.f = zm3Var;
                    if (zm3Var != null && (runnable = gabVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 26:
                rab rabVar2 = (rab) obj2;
                TLObject tLObject3 = (TLObject) obj;
                rabVar2.e1 = 0;
                if (tLObject3 instanceof Vector) {
                    rabVar2.V0 = new ArrayList();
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
                            rabVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 27:
                hbb hbbVar = (hbb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    ce7.s1(hbbVar.a).j4(webpagepreview.users, false);
                    ce7.s1(hbbVar.a).c4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            hbbVar.b2 = webPage;
                            if (hbb.c1(webPage)) {
                                TLRPC.WebPage webPage2 = hbbVar.b2;
                                j = webPage2 == null ? 0L : webPage2.id;
                                hbbVar.a2 = j;
                                hbbVar.b2 = null;
                                hbbVar.c2 = j != 0;
                                r74Var = hbbVar.S1;
                                if (r74Var != null) {
                                    r74Var.O(true);
                                    break;
                                }
                            } else {
                                hbbVar.a2 = 0L;
                            }
                        } else {
                            hbbVar.b2 = null;
                            hbbVar.a2 = 0L;
                        }
                        j = 0;
                        hbbVar.c2 = j != 0;
                        r74Var = hbbVar.S1;
                        if (r74Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                hbbVar.c2 = j != 0;
                r74Var = hbbVar.S1;
                if (r74Var != null) {
                }
                break;
            case 28:
                hbb hbbVar2 = (hbb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) hbbVar2.getContext().getSystemService("clipboard");
                iu3 iu3Var = hbbVar2.T1.d;
                boolean z = (TextUtils.isEmpty(iu3Var.getText()) || TextUtils.equals(iu3Var.getText(), "https://") || TextUtils.isEmpty(iu3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip();
                km8.t(textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f), t43.h, 300L);
                break;
            default:
                lbb lbbVar = (lbb) obj2;
                jh5 jh5Var = (jh5) obj;
                lbbVar.d.removeView(jh5Var);
                if (jh5Var == lbbVar.c) {
                    lbbVar.b = null;
                    lbbVar.invalidate();
                    lbbVar.b(false);
                    break;
                }
                break;
        }
    }
}
