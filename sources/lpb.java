// default package

import android.content.ClipboardManager;
import android.content.SharedPreferences;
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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lpb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03dc A[Catch: all -> 0x0406, TryCatch #1 {all -> 0x0406, blocks: (B:192:0x0323, B:195:0x0333, B:197:0x0353, B:199:0x035d, B:201:0x036d, B:203:0x0373, B:206:0x03c4, B:208:0x03dc, B:209:0x03e0, B:214:0x0397, B:216:0x039b), top: B:191:0x0323 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        ke4 ke4Var;
        mm8 mm8Var;
        s50 s50Var;
        yn9 yn9Var;
        byte b = this.a;
        byte b2 = 3;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mpb mpbVar = (mpb) obj2;
                mpbVar.c.c((File) obj);
                an.h3(new jpb(mpbVar, r4));
                break;
            case 1:
                ((ypb) obj2).j((ArrayList) obj);
                break;
            case 2:
                rob robVar = (rob) obj;
                at7 at7Var = ((ypb) obj2).b;
                SQLiteDatabase sQLiteDatabase = at7Var.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized.next()) {
                        longSparseIntArray.put(queryFinalized.longValue(0), queryFinalized.intValue(1));
                    }
                } catch (Exception e) {
                    at7Var.p(e, true);
                }
                an.h3(new lpb(robVar, longSparseIntArray, b2));
                break;
            case 3:
                ((rob) obj2).a((LongSparseIntArray) obj);
                break;
            case 4:
                ((ypb) obj2).f((rob) obj);
                break;
            case 5:
                ((rob) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 6:
                ypb ypbVar = (ypb) obj2;
                jfc jfcVar = (jfc) obj;
                at7 at7Var2 = ypbVar.b;
                SQLiteDatabase sQLiteDatabase2 = at7Var2.b;
                try {
                    long n = dm3.n(jfcVar.peer);
                    TL_stories.StoryItem storyItem = jfcVar.story;
                    int i2 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2, new Object[0]);
                        if (queryFinalized2.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized2.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                orb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
                                byteBufferValue.reuse();
                            }
                            if (byteBufferValue2 != null) {
                                byteBufferValue2.reuse();
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                        queryFinalized2.dispose();
                        sQLiteDatabase2.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2).stepThis().dispose();
                        if (z) {
                            i = -1;
                            SQLiteCursor queryFinalized3 = sQLiteDatabase2.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                            r4 = queryFinalized3.next() ? queryFinalized3.intValue(1) : (byte) 0;
                            queryFinalized3.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase2.executeFast("UPDATE stories_counter SET count = " + (r4 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i = 0;
                        SQLiteCursor queryFinalized32 = sQLiteDatabase2.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized32.next()) {
                        }
                        queryFinalized32.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase2.executeFast("UPDATE stories_counter SET count = " + (r4 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            ypbVar.l(n, storyItem);
                            Locale locale3 = Locale.US;
                            SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT story_id FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2, new Object[0]);
                            boolean next = queryFinalized4.next();
                            queryFinalized4.dispose();
                            if (!next) {
                                i = 1;
                                SQLiteCursor queryFinalized322 = sQLiteDatabase2.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                                if (queryFinalized322.next()) {
                                }
                                queryFinalized322.dispose();
                                Locale locale222 = Locale.US;
                                sQLiteDatabase2.executeFast("UPDATE stories_counter SET count = " + (r4 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i = 0;
                        SQLiteCursor queryFinalized3222 = sQLiteDatabase2.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized3222.next()) {
                        }
                        queryFinalized3222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase2.executeFast("UPDATE stories_counter SET count = " + (r4 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    at7Var2.p(th, true);
                    return;
                }
            case 7:
                Runnable runnable = (Runnable) obj;
                if (!((ey0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 8:
                ey0 ey0Var = (ey0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((lpb) ey0Var.d).run();
                zpb zpbVar = (zpb) ey0Var.e;
                if (zpbVar != null) {
                    zpbVar.J();
                    break;
                }
                break;
            case 9:
                aqb aqbVar = (aqb) obj2;
                View view = (View) obj;
                aqbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                p71 p71Var = aqbVar.H;
                if (p71Var != null) {
                    p71Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                aqbVar.N = false;
                aqbVar.e();
                break;
            case 10:
                oqb oqbVar = (oqb) obj2;
                qj6 qj6Var = (qj6) obj;
                qj6 qj6Var2 = oqbVar.a;
                if (qj6Var == qj6Var2 && qj6Var2 != null) {
                    CharacterStyle characterStyle = qj6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        pqb pqbVar = oqbVar.v;
                        mj6 mj6Var = oqbVar.c;
                        Objects.requireNonNull(mj6Var);
                        pqbVar.O.H((URLSpan) characterStyle, pqbVar, new tcb((Object) mj6Var, (byte) 23));
                        oqbVar.a = null;
                        break;
                    }
                }
                break;
            case 11:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                jp1 jp1Var = (jp1) obj;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                jp1Var.run();
                break;
            case 12:
                Runnable runnable2 = (Runnable) obj;
                if (!((jrb) obj2).i) {
                    runnable2.run();
                    break;
                }
                break;
            case 13:
                urb urbVar = (urb) obj2;
                TLObject tLObject = (TLObject) obj;
                urbVar.e1 = 0;
                if (tLObject instanceof Vector) {
                    urbVar.V0 = new ArrayList();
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
                            urbVar.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 14:
                ksb ksbVar = (ksb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject2;
                    kq7.w1(ksbVar.a).q4(webpagepreview.users, false);
                    kq7.w1(ksbVar.a).j4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            ksbVar.a2 = webPage;
                            if (ksb.X0(webPage)) {
                                TLRPC.WebPage webPage2 = ksbVar.a2;
                                j = webPage2 == null ? 0L : webPage2.id;
                                ksbVar.Z1 = j;
                                ksbVar.a2 = null;
                                ksbVar.b2 = j != 0;
                                ke4Var = ksbVar.R1;
                                if (ke4Var != null) {
                                    ke4Var.O(true);
                                    break;
                                }
                            } else {
                                ksbVar.Z1 = 0L;
                            }
                        } else {
                            ksbVar.a2 = null;
                            ksbVar.Z1 = 0L;
                        }
                        j = 0;
                        ksbVar.b2 = j != 0;
                        ke4Var = ksbVar.R1;
                        if (ke4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                ksbVar.b2 = j != 0;
                ke4Var = ksbVar.R1;
                if (ke4Var != null) {
                }
                break;
            case 15:
                ksb ksbVar2 = (ksb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) ksbVar2.getContext().getSystemService("clipboard");
                p04 p04Var = ksbVar2.S1.d;
                r3 = ((TextUtils.isEmpty(p04Var.getText()) || TextUtils.equals(p04Var.getText(), "https://") || TextUtils.isEmpty(p04Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                g19.u(textView.animate().alpha(r3 != 0 ? 1.0f : 0.0f).scaleX(r3 != 0 ? 1.0f : 0.7f).scaleY(r3 == 0 ? 0.7f : 1.0f), d93.h, 300L);
                break;
            case 16:
                nsb nsbVar = (nsb) obj2;
                ns5 ns5Var = (ns5) obj;
                nsbVar.d.removeView(ns5Var);
                if (ns5Var == nsbVar.c) {
                    nsbVar.b = null;
                    nsbVar.invalidate();
                    nsbVar.b(false);
                    break;
                }
                break;
            case 17:
                ptb ptbVar = (ptb) obj2;
                HashMap i0 = ((at7) obj).i0();
                if (!i0.isEmpty()) {
                    an.h3(new lpb(ptbVar, i0, (byte) 18));
                    break;
                }
                break;
            case 18:
                ptb ptbVar2 = (ptb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = ptbVar2.I1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    ptbVar2.I1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 19:
                z71 z71Var = (z71) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (z71Var != null) {
                    z71Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 20:
                lvb lvbVar = (lvb) obj2;
                lvbVar.d(false);
                an.r(lvbVar.k2);
                lvbVar.k2 = null;
                lvbVar.W1 = false;
                ((Runnable) obj).run();
                break;
            case 21:
                ((lpb) obj).run();
                ((lvb) obj2).p0();
                break;
            case 22:
                dwb dwbVar = (dwb) obj;
                ewb ewbVar = ((vvb) obj2).d;
                fn8 currentPeerView = ewbVar.r0.getCurrentPeerView();
                if (currentPeerView != null && (mm8Var = currentPeerView.G0) != null && (s50Var = ewbVar.J0) != null && ((dwb) s50Var.c) == dwbVar) {
                    mm8Var.invalidate();
                    break;
                }
                break;
            case 23:
                kq7.w1(((yyb) obj2).a.a).C5((TLRPC.EmojiStatus) obj, null);
                break;
            case 24:
                ((eq3) obj2).a((TLRPC.Chat) obj);
                break;
            case 25:
                nrd nrdVar = (nrd) obj2;
                nrdVar.b((File) obj, nrdVar.l0);
                an.h3(new ut4(nrdVar, r3));
                break;
            case 26:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                ord.w = str;
                if (str == null) {
                    ord.w = String.format("(%.06f, %.06f)", Double.valueOf(ord.x), Double.valueOf(ord.y));
                }
                ord.v1();
                oo9 oo9Var = themeActivity.b;
                if (oo9Var != null && (yn9Var = (yn9) oo9Var.N(themeActivity.c0)) != null) {
                    View view2 = yn9Var.a;
                    if (view2 instanceof fqd) {
                        ((fqd) view2).c(qo6.M0(2131753735, "AutoNightUpdateLocation"), ord.w, false, false);
                        break;
                    }
                }
                break;
            case 27:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().Z4(true);
                if (view3 instanceof lod) {
                    ((lod) view3).setChecked(themeActivity2.getMessagesController().n5());
                    break;
                }
                break;
            case 28:
                jud judVar = (jud) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (judVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    judVar.F0.c(judVar.P0[0]);
                    break;
                }
                break;
            default:
                ((tud) obj2).j0((TLRPC.TL_theme) obj);
                break;
        }
    }
}
