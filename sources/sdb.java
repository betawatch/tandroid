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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class sdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sdb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x038c A[Catch: all -> 0x03b6, TryCatch #2 {all -> 0x03b6, blocks: (B:186:0x02d3, B:189:0x02e3, B:191:0x0303, B:193:0x030d, B:195:0x031d, B:197:0x0323, B:200:0x0374, B:202:0x038c, B:203:0x0390, B:208:0x0347, B:210:0x034b), top: B:185:0x02d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0163  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        Runnable runnable;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        q94 q94Var;
        fd8 fd8Var;
        k40 k40Var;
        byte b = this.a;
        byte b2 = 11;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ex1 ex1Var = (ex1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (ex1Var != null) {
                    ex1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 1:
                aeb aebVar = (aeb) obj2;
                TLObject tLObject = (TLObject) obj;
                ceb cebVar = aebVar.q;
                int i2 = aebVar.c;
                ArrayList arrayList = aebVar.i;
                aebVar.I = 0;
                if (tLObject instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject;
                    li7.s1(i2).k4(tL_foundStories.users, false);
                    li7.s1(i2).d4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList2 = tL_foundStories.stories;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList2.get(i3);
                        i3++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = fi3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList.size();
                        ca7 ca7Var = new ca7(i2, tL_foundStory2.storyItem);
                        ca7Var.r0(false);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(Integer.valueOf(arrayList.size()));
                        aebVar.F.add(arrayList3);
                        arrayList.add(ca7Var);
                    }
                    aebVar.J = Math.max(arrayList.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        aebVar.J = arrayList.size();
                    }
                    if (arrayList.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    aebVar.H = str;
                    aebVar.G = false;
                    am.r(cebVar);
                    am.f3(cebVar);
                    break;
                }
                break;
            case 2:
                beb bebVar = (beb) obj2;
                ArrayList arrayList4 = bebVar.h;
                arrayList4.clear();
                arrayList4.addAll((List) obj);
                bebVar.d = true;
                bebVar.e = false;
                bebVar.d();
                ru7.f(bebVar.a).k(ru7.m3, Long.valueOf(bebVar.b), bebVar);
                break;
            case 3:
                beb bebVar2 = (beb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = bebVar2.g;
                ArrayList arrayList6 = bebVar2.h;
                if (tLObject2 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject2;
                    ArrayList arrayList7 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = tL_albums.albums;
                    int size2 = arrayList8.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i4);
                        i4++;
                        arrayList7.add(geb.a(tL_storyAlbum));
                    }
                    arrayList6.clear();
                    arrayList6.addAll(arrayList7);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList7);
                    bebVar2.f = true;
                    bebVar2.e = false;
                    bebVar2.g(true);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList6.clear();
                    arrayList6.addAll(arrayList5);
                    bebVar2.f = true;
                    bebVar2.e = false;
                    ru7.f(bebVar2.a).k(ru7.m3, Long.valueOf(bebVar2.b), bebVar2);
                    break;
                }
                break;
            case 4:
                ((xkc) obj).a((feb) obj2);
                break;
            case 5:
                li7.s1(((leb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 6:
                leb lebVar = (leb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                kgb kgbVar = lebVar.c;
                kgbVar.w = true;
                meb mebVar = lebVar.N;
                if (mebVar.m(tL_error2)) {
                    kgbVar.x = null;
                } else {
                    kgbVar.x = tL_error2;
                }
                lebVar.d = true;
                lebVar.J = true;
                lebVar.I = true;
                mebVar.w.d(kgbVar);
                break;
            case 7:
                leb lebVar2 = (leb) obj2;
                lebVar2.c.c((File) obj);
                am.f3(new jeb(lebVar2, r6));
                break;
            case 8:
                xeb xebVar = (xeb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                zk7 zk7Var = xebVar.b;
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
                try {
                    long n = fi3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i5 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i5, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                egb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            r6 = queryFinalized2.next() ? queryFinalized2.intValue(1) : (byte) 0;
                            queryFinalized2.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r6 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i = 0;
                        SQLiteCursor queryFinalized22 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized22.next()) {
                        }
                        queryFinalized22.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r6 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            xebVar.l(n, storyItem);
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
                                sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r6 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i = 0;
                        SQLiteCursor queryFinalized2222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized2222.next()) {
                        }
                        queryFinalized2222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r6 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    zk7Var.p(th, true);
                    return;
                }
            case 9:
                ((xeb) obj2).j((ArrayList) obj);
                break;
            case 10:
                qdb qdbVar = (qdb) obj;
                zk7 zk7Var2 = ((xeb) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = zk7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    zk7Var2.p(e, true);
                }
                am.f3(new sdb(qdbVar, longSparseIntArray, b2));
                break;
            case 11:
                ((qdb) obj2).a((LongSparseIntArray) obj);
                break;
            case 12:
                ((xeb) obj2).f((qdb) obj);
                break;
            case 13:
                ((qdb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 14:
                Runnable runnable2 = (Runnable) obj;
                if (!((ww0) obj2).b) {
                    runnable2.run();
                    break;
                }
                break;
            case 15:
                ww0 ww0Var = (ww0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((sdb) ww0Var.d).run();
                yeb yebVar = (yeb) ww0Var.e;
                if (yebVar != null) {
                    yebVar.K();
                    break;
                }
                break;
            case 16:
                zeb zebVar = (zeb) obj2;
                View view = (View) obj;
                zebVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                e61 e61Var = zebVar.H;
                if (e61Var != null) {
                    e61Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                zebVar.N = false;
                zebVar.e();
                break;
            case 17:
                nfb nfbVar = (nfb) obj2;
                ic6 ic6Var = (ic6) obj;
                ic6 ic6Var2 = nfbVar.a;
                if (ic6Var == ic6Var2 && ic6Var2 != null) {
                    CharacterStyle characterStyle = ic6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        ofb ofbVar = nfbVar.v;
                        ec6 ec6Var = nfbVar.c;
                        Objects.requireNonNull(ec6Var);
                        ofbVar.L.H((URLSpan) characterStyle, ofbVar, new lab(ec6Var, b2));
                        nfbVar.a = null;
                        break;
                    }
                }
                break;
            case 18:
                zfb zfbVar = (zfb) obj2;
                wo3 wo3Var = (wo3) obj;
                if (wo3Var != null) {
                    zfb.z = zfbVar.b;
                    zfb.A = wo3Var;
                }
                if (!zfbVar.h) {
                    zfbVar.f = wo3Var;
                    if (wo3Var != null && (runnable = zfbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 19:
                kgb kgbVar2 = (kgb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                kgbVar2.e1 = 0;
                if (tLObject3 instanceof Vector) {
                    kgbVar2.V0 = new ArrayList();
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
                            kgbVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 20:
                zgb zgbVar = (zgb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    li7.s1(zgbVar.a).k4(webpagepreview.users, false);
                    li7.s1(zgbVar.a).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            zgbVar.X1 = webPage;
                            if (zgb.W0(webPage)) {
                                TLRPC.WebPage webPage2 = zgbVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                zgbVar.W1 = j;
                                zgbVar.X1 = null;
                                zgbVar.Y1 = j != 0;
                                q94Var = zgbVar.O1;
                                if (q94Var != null) {
                                    q94Var.O(true);
                                    break;
                                }
                            } else {
                                zgbVar.W1 = 0L;
                            }
                        } else {
                            zgbVar.X1 = null;
                            zgbVar.W1 = 0L;
                        }
                        j = 0;
                        zgbVar.Y1 = j != 0;
                        q94Var = zgbVar.O1;
                        if (q94Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                zgbVar.Y1 = j != 0;
                q94Var = zgbVar.O1;
                if (q94Var != null) {
                }
                break;
            case 21:
                zgb zgbVar2 = (zgb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) zgbVar2.getContext().getSystemService("clipboard");
                iw3 iw3Var = zgbVar2.P1.d;
                boolean z2 = (TextUtils.isEmpty(iw3Var.getText()) || TextUtils.equals(iw3Var.getText(), "https://") || TextUtils.isEmpty(iw3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip();
                zr8.t(textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.7f).scaleY(z2 ? 1.0f : 0.7f), r63.h, 300L);
                break;
            case 22:
                chb chbVar = (chb) obj2;
                xl5 xl5Var = (xl5) obj;
                chbVar.d.removeView(xl5Var);
                if (xl5Var == chbVar.c) {
                    chbVar.b = null;
                    chbVar.invalidate();
                    chbVar.b(false);
                    break;
                }
                break;
            case 23:
                eib eibVar = (eib) obj2;
                HashMap h0 = ((zk7) obj).h0();
                if (!h0.isEmpty()) {
                    am.f3(new sdb(eibVar, h0, (byte) 24));
                    break;
                }
                break;
            case 24:
                eib eibVar2 = (eib) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = eibVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    eibVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 25:
                l61 l61Var = (l61) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (l61Var != null) {
                    l61Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 26:
                bkb bkbVar = (bkb) obj2;
                bkbVar.d(false);
                am.r(bkbVar.h2);
                bkbVar.h2 = null;
                bkbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 27:
                ((sdb) obj).run();
                ((bkb) obj2).p0();
                break;
            case 28:
                tkb tkbVar = (tkb) obj;
                ukb ukbVar = ((lkb) obj2).d;
                zd8 currentPeerView = ukbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (fd8Var = currentPeerView.C0) != null && (k40Var = ukbVar.G0) != null && ((tkb) k40Var.c) == tkbVar) {
                    fd8Var.invalidate();
                    break;
                }
                break;
            default:
                li7.s1(((fnb) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                break;
        }
    }
}
