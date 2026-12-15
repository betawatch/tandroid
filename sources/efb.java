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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class efb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ efb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x038e A[Catch: all -> 0x03b8, TryCatch #2 {all -> 0x03b8, blocks: (B:186:0x02d5, B:189:0x02e5, B:191:0x0305, B:193:0x030f, B:195:0x031f, B:197:0x0325, B:200:0x0376, B:202:0x038e, B:203:0x0392, B:208:0x0349, B:210:0x034d), top: B:185:0x02d5 }] */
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
        Runnable runnable;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        ea4 ea4Var;
        he8 he8Var;
        k40 k40Var;
        byte b = this.a;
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
                mfb mfbVar = (mfb) obj2;
                TLObject tLObject = (TLObject) obj;
                ofb ofbVar = mfbVar.q;
                int i2 = mfbVar.c;
                ArrayList arrayList = mfbVar.i;
                mfbVar.I = 0;
                if (tLObject instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject;
                    ij7.s1(i2).k4(tL_foundStories.users, false);
                    ij7.s1(i2).d4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList2 = tL_foundStories.stories;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList2.get(i3);
                        i3++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = ri3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList.size();
                        xa7 xa7Var = new xa7(i2, tL_foundStory2.storyItem);
                        xa7Var.r0(false);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(Integer.valueOf(arrayList.size()));
                        mfbVar.F.add(arrayList3);
                        arrayList.add(xa7Var);
                    }
                    mfbVar.J = Math.max(arrayList.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        mfbVar.J = arrayList.size();
                    }
                    if (arrayList.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    mfbVar.H = str;
                    mfbVar.G = false;
                    bm.r(ofbVar);
                    bm.f3(ofbVar);
                    break;
                }
                break;
            case 2:
                nfb nfbVar = (nfb) obj2;
                ArrayList arrayList4 = nfbVar.h;
                arrayList4.clear();
                arrayList4.addAll((List) obj);
                nfbVar.d = true;
                nfbVar.e = false;
                nfbVar.d();
                ov7.f(nfbVar.a).k(ov7.m3, Long.valueOf(nfbVar.b), nfbVar);
                break;
            case 3:
                nfb nfbVar2 = (nfb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = nfbVar2.g;
                ArrayList arrayList6 = nfbVar2.h;
                if (tLObject2 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject2;
                    ArrayList arrayList7 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = tL_albums.albums;
                    int size2 = arrayList8.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i4);
                        i4++;
                        arrayList7.add(sfb.a(tL_storyAlbum));
                    }
                    arrayList6.clear();
                    arrayList6.addAll(arrayList7);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList7);
                    nfbVar2.f = true;
                    nfbVar2.e = false;
                    nfbVar2.g(true);
                    break;
                } else if (tLObject2 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList6.clear();
                    arrayList6.addAll(arrayList5);
                    nfbVar2.f = true;
                    nfbVar2.e = false;
                    ov7.f(nfbVar2.a).k(ov7.m3, Long.valueOf(nfbVar2.b), nfbVar2);
                    break;
                }
                break;
            case 4:
                ((qmc) obj).a((rfb) obj2);
                break;
            case 5:
                ij7.s1(((xfb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 6:
                xfb xfbVar = (xfb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                whb whbVar = xfbVar.c;
                whbVar.w = true;
                yfb yfbVar = xfbVar.N;
                if (yfbVar.m(tL_error2)) {
                    whbVar.x = null;
                } else {
                    whbVar.x = tL_error2;
                }
                xfbVar.d = true;
                xfbVar.J = true;
                xfbVar.I = true;
                yfbVar.w.d(whbVar);
                break;
            case 7:
                xfb xfbVar2 = (xfb) obj2;
                xfbVar2.c.c((File) obj);
                bm.f3(new vfb(xfbVar2, r5));
                break;
            case 8:
                jgb jgbVar = (jgb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                wl7 wl7Var = jgbVar.b;
                SQLiteDatabase sQLiteDatabase = wl7Var.b;
                try {
                    long n = ri3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i5 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i5, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                qhb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            jgbVar.l(n, storyItem);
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
                    wl7Var.p(th, true);
                    return;
                }
            case 9:
                ((jgb) obj2).j((ArrayList) obj);
                break;
            case 10:
                cfb cfbVar = (cfb) obj;
                wl7 wl7Var2 = ((jgb) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = wl7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    wl7Var2.p(e, true);
                }
                bm.f3(new efb(cfbVar, longSparseIntArray, (byte) 11));
                break;
            case 11:
                ((cfb) obj2).a((LongSparseIntArray) obj);
                break;
            case 12:
                ((jgb) obj2).f((cfb) obj);
                break;
            case 13:
                ((cfb) obj2).a((TL_stories.TL_stories_allStories) obj);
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
                ((efb) ww0Var.d).run();
                kgb kgbVar = (kgb) ww0Var.e;
                if (kgbVar != null) {
                    kgbVar.K();
                    break;
                }
                break;
            case 16:
                lgb lgbVar = (lgb) obj2;
                View view = (View) obj;
                lgbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                e61 e61Var = lgbVar.H;
                if (e61Var != null) {
                    e61Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                lgbVar.N = false;
                lgbVar.e();
                break;
            case 17:
                zgb zgbVar = (zgb) obj2;
                ed6 ed6Var = (ed6) obj;
                ed6 ed6Var2 = zgbVar.a;
                if (ed6Var == ed6Var2 && ed6Var2 != null) {
                    CharacterStyle characterStyle = ed6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        ahb ahbVar = zgbVar.v;
                        ad6 ad6Var = zgbVar.c;
                        Objects.requireNonNull(ad6Var);
                        ahbVar.L.H((URLSpan) characterStyle, ahbVar, new u8b((Object) ad6Var, (byte) 14));
                        zgbVar.a = null;
                        break;
                    }
                }
                break;
            case 18:
                lhb lhbVar = (lhb) obj2;
                jp3 jp3Var = (jp3) obj;
                if (jp3Var != null) {
                    lhb.z = lhbVar.b;
                    lhb.A = jp3Var;
                }
                if (!lhbVar.h) {
                    lhbVar.f = jp3Var;
                    if (jp3Var != null && (runnable = lhbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 19:
                whb whbVar2 = (whb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                whbVar2.e1 = 0;
                if (tLObject3 instanceof Vector) {
                    whbVar2.V0 = new ArrayList();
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
                            whbVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 20:
                lib libVar = (lib) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    ij7.s1(libVar.a).k4(webpagepreview.users, false);
                    ij7.s1(libVar.a).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            libVar.X1 = webPage;
                            if (lib.W0(webPage)) {
                                TLRPC.WebPage webPage2 = libVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                libVar.W1 = j;
                                libVar.X1 = null;
                                libVar.Y1 = j != 0;
                                ea4Var = libVar.O1;
                                if (ea4Var != null) {
                                    ea4Var.O(true);
                                    break;
                                }
                            } else {
                                libVar.W1 = 0L;
                            }
                        } else {
                            libVar.X1 = null;
                            libVar.W1 = 0L;
                        }
                        j = 0;
                        libVar.Y1 = j != 0;
                        ea4Var = libVar.O1;
                        if (ea4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                libVar.Y1 = j != 0;
                ea4Var = libVar.O1;
                if (ea4Var != null) {
                }
                break;
            case 21:
                lib libVar2 = (lib) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) libVar2.getContext().getSystemService("clipboard");
                ww3 ww3Var = libVar2.P1.d;
                boolean z2 = (TextUtils.isEmpty(ww3Var.getText()) || TextUtils.equals(ww3Var.getText(), "https://") || TextUtils.isEmpty(ww3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip();
                zs8.u(textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.7f).scaleY(z2 ? 1.0f : 0.7f), f73.h, 300L);
                break;
            case 22:
                oib oibVar = (oib) obj2;
                sm5 sm5Var = (sm5) obj;
                oibVar.d.removeView(sm5Var);
                if (sm5Var == oibVar.c) {
                    oibVar.b = null;
                    oibVar.invalidate();
                    oibVar.b(false);
                    break;
                }
                break;
            case 23:
                rjb rjbVar = (rjb) obj2;
                HashMap h0 = ((wl7) obj).h0();
                if (!h0.isEmpty()) {
                    bm.f3(new efb(rjbVar, h0, (byte) 24));
                    break;
                }
                break;
            case 24:
                rjb rjbVar2 = (rjb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = rjbVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    rjbVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 25:
                o61 o61Var = (o61) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (o61Var != null) {
                    o61Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 26:
                nlb nlbVar = (nlb) obj2;
                nlbVar.d(false);
                bm.r(nlbVar.h2);
                nlbVar.h2 = null;
                nlbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 27:
                ((efb) obj).run();
                ((nlb) obj2).p0();
                break;
            case 28:
                fmb fmbVar = (fmb) obj;
                gmb gmbVar = ((xlb) obj2).d;
                bf8 currentPeerView = gmbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (he8Var = currentPeerView.D0) != null && (k40Var = gmbVar.G0) != null && ((fmb) k40Var.c) == fmbVar) {
                    he8Var.invalidate();
                    break;
                }
                break;
            default:
                ij7.s1(((qob) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                break;
        }
    }
}
