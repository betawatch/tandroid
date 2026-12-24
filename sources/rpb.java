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
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rpb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0409 A[Catch: all -> 0x0433, TryCatch #0 {all -> 0x0433, blocks: (B:205:0x0350, B:208:0x0360, B:210:0x0380, B:212:0x038a, B:214:0x039a, B:216:0x03a0, B:219:0x03f1, B:221:0x0409, B:222:0x040d, B:227:0x03c4, B:229:0x03c8), top: B:204:0x0350 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        re4 re4Var;
        qm8 qm8Var;
        u50 u50Var;
        eo9 eo9Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pq7.v1(((tpb) obj2).Q.a).R1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 1:
                tpb tpbVar = (tpb) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                bsb bsbVar = tpbVar.c;
                bsbVar.w = true;
                upb upbVar = tpbVar.Q;
                if (upbVar.m(tL_error)) {
                    bsbVar.x = null;
                } else {
                    bsbVar.x = tL_error;
                }
                tpbVar.d = true;
                tpbVar.M = true;
                tpbVar.L = true;
                upbVar.w.d(bsbVar);
                break;
            case 2:
                tpb tpbVar2 = (tpb) obj2;
                tpbVar2.c.c((File) obj);
                cn.g3(new qpb(tpbVar2, r3));
                break;
            case 3:
                fqb fqbVar = (fqb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                et7 et7Var = fqbVar.b;
                SQLiteDatabase sQLiteDatabase = et7Var.b;
                try {
                    long n = km3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i2 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                vrb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2).stepThis().dispose();
                        if (z) {
                            i = -1;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                            r3 = queryFinalized2.next() ? queryFinalized2.intValue(1) : (byte) 0;
                            queryFinalized2.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r3 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i = 0;
                        SQLiteCursor queryFinalized22 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized22.next()) {
                        }
                        queryFinalized22.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r3 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            fqbVar.l(n, storyItem);
                            Locale locale3 = Locale.US;
                            SQLiteCursor queryFinalized3 = sQLiteDatabase.queryFinalized("SELECT story_id FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2, new Object[0]);
                            boolean next = queryFinalized3.next();
                            queryFinalized3.dispose();
                            if (!next) {
                                i = 1;
                                SQLiteCursor queryFinalized222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                                if (queryFinalized222.next()) {
                                }
                                queryFinalized222.dispose();
                                Locale locale222 = Locale.US;
                                sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r3 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i = 0;
                        SQLiteCursor queryFinalized2222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized2222.next()) {
                        }
                        queryFinalized2222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (r3 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    et7Var.p(th, true);
                    return;
                }
            case 4:
                ((fqb) obj2).j((ArrayList) obj);
                break;
            case 5:
                yob yobVar = (yob) obj;
                et7 et7Var2 = ((fqb) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = et7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    et7Var2.p(e, true);
                }
                cn.g3(new rpb(yobVar, longSparseIntArray, (byte) 6));
                break;
            case 6:
                ((yob) obj2).a((LongSparseIntArray) obj);
                break;
            case 7:
                ((fqb) obj2).f((yob) obj);
                break;
            case 8:
                ((yob) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 9:
                Runnable runnable = (Runnable) obj;
                if (!((jy0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 10:
                jy0 jy0Var = (jy0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((rpb) jy0Var.d).run();
                gqb gqbVar = (gqb) jy0Var.e;
                if (gqbVar != null) {
                    gqbVar.J();
                    break;
                }
                break;
            case 11:
                hqb hqbVar = (hqb) obj2;
                View view = (View) obj;
                hqbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                v71 v71Var = hqbVar.H;
                if (v71Var != null) {
                    v71Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                hqbVar.N = false;
                hqbVar.e();
                break;
            case 12:
                vqb vqbVar = (vqb) obj2;
                wj6 wj6Var = (wj6) obj;
                wj6 wj6Var2 = vqbVar.a;
                if (wj6Var == wj6Var2 && wj6Var2 != null) {
                    CharacterStyle characterStyle = wj6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        wqb wqbVar = vqbVar.v;
                        sj6 sj6Var = vqbVar.c;
                        Objects.requireNonNull(sj6Var);
                        wqbVar.O.H((URLSpan) characterStyle, wqbVar, new adb((Object) sj6Var, (byte) 23));
                        vqbVar.a = null;
                        break;
                    }
                }
                break;
            case 13:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                pp1 pp1Var = (pp1) obj;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                pp1Var.run();
                break;
            case 14:
                Runnable runnable2 = (Runnable) obj;
                if (!((qrb) obj2).i) {
                    runnable2.run();
                    break;
                }
                break;
            case 15:
                bsb bsbVar2 = (bsb) obj2;
                TLObject tLObject = (TLObject) obj;
                bsbVar2.e1 = 0;
                if (tLObject instanceof Vector) {
                    bsbVar2.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    for (int i3 = 0; i3 < vector.objects.size(); i3++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i3);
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
                            bsbVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 16:
                qsb qsbVar = (qsb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject2;
                    pq7.v1(qsbVar.a).o4(webpagepreview.users, false);
                    pq7.v1(qsbVar.a).h4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            qsbVar.a2 = webPage;
                            if (qsb.X0(webPage)) {
                                TLRPC.WebPage webPage2 = qsbVar.a2;
                                j = webPage2 == null ? 0L : webPage2.id;
                                qsbVar.Z1 = j;
                                qsbVar.a2 = null;
                                qsbVar.b2 = j != 0;
                                re4Var = qsbVar.R1;
                                if (re4Var != null) {
                                    re4Var.O(true);
                                    break;
                                }
                            } else {
                                qsbVar.Z1 = 0L;
                            }
                        } else {
                            qsbVar.a2 = null;
                            qsbVar.Z1 = 0L;
                        }
                        j = 0;
                        qsbVar.b2 = j != 0;
                        re4Var = qsbVar.R1;
                        if (re4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                qsbVar.b2 = j != 0;
                re4Var = qsbVar.R1;
                if (re4Var != null) {
                }
                break;
            case 17:
                qsb qsbVar2 = (qsb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) qsbVar2.getContext().getSystemService("clipboard");
                u04 u04Var = qsbVar2.S1.d;
                r2 = ((TextUtils.isEmpty(u04Var.getText()) || TextUtils.equals(u04Var.getText(), "https://") || TextUtils.isEmpty(u04Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                j19.u(textView.animate().alpha(r2 != 0 ? 1.0f : 0.0f).scaleX(r2 != 0 ? 1.0f : 0.7f).scaleY(r2 == 0 ? 0.7f : 1.0f), m93.h, 300L);
                break;
            case 18:
                tsb tsbVar = (tsb) obj2;
                ws5 ws5Var = (ws5) obj;
                tsbVar.d.removeView(ws5Var);
                if (ws5Var == tsbVar.c) {
                    tsbVar.b = null;
                    tsbVar.invalidate();
                    tsbVar.b(false);
                    break;
                }
                break;
            case 19:
                wtb wtbVar = (wtb) obj2;
                HashMap h0 = ((et7) obj).h0();
                if (!h0.isEmpty()) {
                    cn.g3(new rpb(wtbVar, h0, (byte) 20));
                    break;
                }
                break;
            case 20:
                wtb wtbVar2 = (wtb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = wtbVar2.I1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    wtbVar2.I1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 21:
                f81 f81Var = (f81) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (f81Var != null) {
                    f81Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 22:
                svb svbVar = (svb) obj2;
                svbVar.d(false);
                cn.r(svbVar.k2);
                svbVar.k2 = null;
                svbVar.W1 = false;
                ((Runnable) obj).run();
                break;
            case 23:
                ((rpb) obj).run();
                ((svb) obj2).p0();
                break;
            case 24:
                kwb kwbVar = (kwb) obj;
                lwb lwbVar = ((cwb) obj2).d;
                jn8 currentPeerView = lwbVar.r0.getCurrentPeerView();
                if (currentPeerView != null && (qm8Var = currentPeerView.G0) != null && (u50Var = lwbVar.J0) != null && ((kwb) u50Var.c) == kwbVar) {
                    qm8Var.invalidate();
                    break;
                }
                break;
            case 25:
                pq7.v1(((ezb) obj2).a.a).A5((TLRPC.EmojiStatus) obj, null);
                break;
            case 26:
                ((lq3) obj2).a((TLRPC.Chat) obj);
                break;
            case 27:
                k8c k8cVar = (k8c) obj2;
                k8cVar.b((File) obj, k8cVar.l0);
                cn.g3(new bu4(k8cVar, r2));
                break;
            case 28:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                l8c.w = str;
                if (str == null) {
                    l8c.w = String.format("(%.06f, %.06f)", Double.valueOf(l8c.x), Double.valueOf(l8c.y));
                }
                l8c.v1();
                uo9 uo9Var = themeActivity.b;
                if (uo9Var != null && (eo9Var = (eo9) uo9Var.N(themeActivity.c0)) != null) {
                    View view2 = eo9Var.a;
                    if (view2 instanceof b7c) {
                        ((b7c) view2).c(xo6.M0(2131753735, "AutoNightUpdateLocation"), l8c.w, false, false);
                        break;
                    }
                }
                break;
            default:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().X4(true);
                if (view3 instanceof g5c) {
                    ((g5c) view3).setChecked(themeActivity2.getMessagesController().l5());
                    break;
                }
                break;
        }
    }
}
