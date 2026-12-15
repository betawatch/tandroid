// default package

import android.content.ClipboardManager;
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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class seb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ seb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0372 A[Catch: all -> 0x039c, TryCatch #1 {all -> 0x039c, blocks: (B:172:0x02b9, B:175:0x02c9, B:177:0x02e9, B:179:0x02f3, B:181:0x0303, B:183:0x0309, B:186:0x035a, B:188:0x0372, B:189:0x0376, B:194:0x032d, B:196:0x0331), top: B:171:0x02b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0161  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        ga4 ga4Var;
        ke8 ke8Var;
        k40 k40Var;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                rv7 f = rv7.f(dlc.t0);
                Boolean bool = Boolean.FALSE;
                f.m(rv7.v3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
                break;
            case 1:
                ex1 ex1Var = (ex1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (ex1Var != null) {
                    ex1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 2:
                pfb pfbVar = (pfb) obj;
                TLObject tLObject = (TLObject) obj2;
                rfb rfbVar = pfbVar.q;
                int i2 = pfbVar.c;
                ArrayList arrayList = pfbVar.i;
                pfbVar.I = 0;
                if (tLObject instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject;
                    lj7.s1(i2).k4(tL_foundStories.users, false);
                    lj7.s1(i2).d4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList2 = tL_foundStories.stories;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList2.get(i3);
                        i3++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = si3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList.size();
                        ab7 ab7Var = new ab7(i2, tL_foundStory2.storyItem);
                        ab7Var.r0(false);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(Integer.valueOf(arrayList.size()));
                        pfbVar.F.add(arrayList3);
                        arrayList.add(ab7Var);
                    }
                    pfbVar.J = Math.max(arrayList.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        pfbVar.J = arrayList.size();
                    }
                    if (arrayList.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    pfbVar.H = str;
                    pfbVar.G = false;
                    bm.r(rfbVar);
                    bm.f3(rfbVar);
                    break;
                }
                break;
            case 3:
                qfb qfbVar = (qfb) obj2;
                ArrayList arrayList4 = qfbVar.h;
                arrayList4.clear();
                arrayList4.addAll((List) obj);
                qfbVar.d = true;
                qfbVar.e = false;
                qfbVar.d();
                rv7.f(qfbVar.a).k(rv7.m3, Long.valueOf(qfbVar.b), qfbVar);
                break;
            case 4:
                qfb qfbVar2 = (qfb) obj;
                TLObject tLObject2 = (TLObject) obj2;
                ArrayList arrayList5 = qfbVar2.g;
                ArrayList arrayList6 = qfbVar2.h;
                if (tLObject2 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject2;
                    ArrayList arrayList7 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = tL_albums.albums;
                    int size2 = arrayList8.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i4);
                        i4++;
                        arrayList7.add(vfb.a(tL_storyAlbum));
                    }
                    arrayList6.clear();
                    arrayList6.addAll(arrayList7);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList7);
                    qfbVar2.f = true;
                    qfbVar2.e = false;
                    qfbVar2.g(true);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList6.clear();
                    arrayList6.addAll(arrayList5);
                    qfbVar2.f = true;
                    qfbVar2.e = false;
                    rv7.f(qfbVar2.a).k(rv7.m3, Long.valueOf(qfbVar2.b), qfbVar2);
                    break;
                }
                break;
            case 5:
                ((xmc) obj).a((ufb) obj2);
                break;
            case 6:
                lj7.s1(((agb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 7:
                agb agbVar = (agb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                dib dibVar = agbVar.c;
                dibVar.w = true;
                bgb bgbVar = agbVar.N;
                if (bgbVar.m(tL_error2)) {
                    dibVar.x = null;
                } else {
                    dibVar.x = tL_error2;
                }
                agbVar.d = true;
                agbVar.J = true;
                agbVar.I = true;
                bgbVar.w.d(dibVar);
                break;
            case 8:
                agb agbVar2 = (agb) obj2;
                agbVar2.c.c((File) obj);
                bm.f3(new yfb(agbVar2, r5));
                break;
            case 9:
                mgb mgbVar = (mgb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                zl7 zl7Var = mgbVar.b;
                SQLiteDatabase sQLiteDatabase = zl7Var.b;
                try {
                    long n = si3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i5 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i5, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                xhb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
                                byteBufferValue.reuse();
                            }
                            if (byteBufferValue2 != null) {
                                byteBufferValue2.reuse();
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                        queryFinalized.dispose();
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i5).stepThis().dispose();
                        if (z) {
                            i = -1;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                            r5 = queryFinalized2.next() ? queryFinalized2.intValue(1) : (byte) 0;
                            queryFinalized2.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r5 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i = 0;
                        SQLiteCursor queryFinalized22 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized22.next()) {
                        }
                        queryFinalized22.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r5 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            mgbVar.l(n, storyItem);
                            Locale locale3 = Locale.US;
                            SQLiteCursor queryFinalized3 = sQLiteDatabase.queryFinalized("SELECT story_id FROM stories WHERE dialog_id = " + n + " AND story_id = " + i5, new Object[0]);
                            boolean next = queryFinalized3.next();
                            queryFinalized3.dispose();
                            if (!next) {
                                i = 1;
                                SQLiteCursor queryFinalized222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                                if (queryFinalized222.next()) {
                                }
                                queryFinalized222.dispose();
                                Locale locale222 = Locale.US;
                                sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r5 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i = 0;
                        SQLiteCursor queryFinalized2222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized2222.next()) {
                        }
                        queryFinalized2222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r5 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    zl7Var.p(th, true);
                    return;
                }
            case 10:
                ((mgb) obj2).j((ArrayList) obj);
                break;
            case 11:
                gfb gfbVar = (gfb) obj;
                zl7 zl7Var2 = ((mgb) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = zl7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    zl7Var2.p(e, true);
                }
                bm.f3(new seb((Object) gfbVar, (Object) longSparseIntArray, (byte) 12));
                break;
            case 12:
                ((gfb) obj2).a((LongSparseIntArray) obj);
                break;
            case 13:
                ((mgb) obj2).f((gfb) obj);
                break;
            case 14:
                ((gfb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 15:
                Runnable runnable = (Runnable) obj;
                if (!((ww0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 16:
                ww0 ww0Var = (ww0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((seb) ww0Var.d).run();
                ngb ngbVar = (ngb) ww0Var.e;
                if (ngbVar != null) {
                    ngbVar.K();
                    break;
                }
                break;
            case 17:
                ogb ogbVar = (ogb) obj2;
                View view = (View) obj;
                ogbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                e61 e61Var = ogbVar.H;
                if (e61Var != null) {
                    e61Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                ogbVar.N = false;
                ogbVar.e();
                break;
            case 18:
                chb chbVar = (chb) obj2;
                gd6 gd6Var = (gd6) obj;
                gd6 gd6Var2 = chbVar.a;
                if (gd6Var == gd6Var2 && gd6Var2 != null) {
                    CharacterStyle characterStyle = gd6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        dhb dhbVar = chbVar.v;
                        cd6 cd6Var = chbVar.c;
                        Objects.requireNonNull(cd6Var);
                        dhbVar.L.H((URLSpan) characterStyle, dhbVar, new x8b((Object) cd6Var, (byte) 14));
                        chbVar.a = null;
                        break;
                    }
                }
                break;
            case 19:
                dib dibVar2 = (dib) obj;
                TLObject tLObject3 = (TLObject) obj2;
                dibVar2.e1 = 0;
                if (tLObject3 instanceof Vector) {
                    dibVar2.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject3;
                    for (int i6 = 0; i6 < vector.objects.size(); i6++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i6);
                        TLRPC.Document document = stickerSetCovered.cover;
                        if (document == null && !stickerSetCovered.covers.isEmpty()) {
                            document = stickerSetCovered.covers.get(0);
                        }
                        if (document == null && (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered)) {
                            TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                            if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                                document = tL_stickerSetFullCovered.documents.get(0);
                            }
                        }
                        if (document != null) {
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = document.id;
                            tL_inputDocument.access_hash = document.access_hash;
                            tL_inputDocument.file_reference = document.file_reference;
                            dibVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 20:
                sib sibVar = (sib) obj;
                TLObject tLObject4 = (TLObject) obj2;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    lj7.s1(sibVar.a).k4(webpagepreview.users, false);
                    lj7.s1(sibVar.a).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            sibVar.X1 = webPage;
                            if (sib.W0(webPage)) {
                                TLRPC.WebPage webPage2 = sibVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                sibVar.W1 = j;
                                sibVar.X1 = null;
                                sibVar.Y1 = j != 0;
                                ga4Var = sibVar.O1;
                                if (ga4Var != null) {
                                    ga4Var.O(true);
                                    break;
                                }
                            } else {
                                sibVar.W1 = 0L;
                            }
                        } else {
                            sibVar.X1 = null;
                            sibVar.W1 = 0L;
                        }
                        j = 0;
                        sibVar.Y1 = j != 0;
                        ga4Var = sibVar.O1;
                        if (ga4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                sibVar.Y1 = j != 0;
                ga4Var = sibVar.O1;
                if (ga4Var != null) {
                }
                break;
            case 21:
                sib sibVar2 = (sib) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) sibVar2.getContext().getSystemService("clipboard");
                yw3 yw3Var = sibVar2.P1.d;
                boolean z2 = (TextUtils.isEmpty(yw3Var.getText()) || TextUtils.equals(yw3Var.getText(), "https://") || TextUtils.isEmpty(yw3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip();
                ct8.u(textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.7f).scaleY(z2 ? 1.0f : 0.7f), f73.h, 300L);
                break;
            case 22:
                vib vibVar = (vib) obj2;
                um5 um5Var = (um5) obj;
                vibVar.d.removeView(um5Var);
                if (um5Var == vibVar.c) {
                    vibVar.b = null;
                    vibVar.invalidate();
                    vibVar.b(false);
                    break;
                }
                break;
            case 23:
                yjb yjbVar = (yjb) obj2;
                HashMap h0 = ((zl7) obj).h0();
                if (!h0.isEmpty()) {
                    bm.f3(new seb((Object) yjbVar, (Object) h0, (byte) 24));
                    break;
                }
                break;
            case 24:
                yjb yjbVar2 = (yjb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = yjbVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    yjbVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 25:
                o61 o61Var = (o61) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (o61Var != null) {
                    o61Var.setLoading(false);
                }
                runnable2.run();
                break;
            case 26:
                ulb ulbVar = (ulb) obj2;
                ulbVar.d(false);
                bm.r(ulbVar.h2);
                ulbVar.h2 = null;
                ulbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 27:
                ((seb) obj).run();
                ((ulb) obj2).p0();
                break;
            case 28:
                mmb mmbVar = (mmb) obj;
                nmb nmbVar = ((emb) obj2).d;
                ef8 currentPeerView = nmbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (ke8Var = currentPeerView.D0) != null && (k40Var = nmbVar.G0) != null && ((mmb) k40Var.c) == mmbVar) {
                    ke8Var.invalidate();
                    break;
                }
                break;
            default:
                lj7.s1(((xob) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                break;
        }
    }

    public /* synthetic */ seb(Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tLObject;
    }
}
