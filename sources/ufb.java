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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ufb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ufb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03b4 A[Catch: all -> 0x03de, TryCatch #2 {all -> 0x03de, blocks: (B:185:0x02fb, B:188:0x030b, B:190:0x032b, B:192:0x0335, B:194:0x0345, B:196:0x034b, B:199:0x039c, B:201:0x03b4, B:202:0x03b8, B:207:0x036f, B:209:0x0373), top: B:184:0x02fb }] */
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
        wa4 wa4Var;
        ag8 ag8Var;
        d50 d50Var;
        mg9 mg9Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mk7.w1(((wfb) obj2).Q.a).S1().b0((e1d) obj);
                break;
            case 1:
                wfb wfbVar = (wfb) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                fib fibVar = wfbVar.c;
                fibVar.w = true;
                xfb xfbVar = wfbVar.Q;
                if (xfbVar.m(tL_error)) {
                    fibVar.x = null;
                } else {
                    fibVar.x = tL_error;
                }
                wfbVar.d = true;
                wfbVar.M = true;
                wfbVar.L = true;
                xfbVar.w.d(fibVar);
                break;
            case 2:
                wfb wfbVar2 = (wfb) obj2;
                wfbVar2.c.c((File) obj);
                nm.h3(new tfb(wfbVar2, r3));
                break;
            case 3:
                ((igb) obj2).j((ArrayList) obj);
                break;
            case 4:
                cfb cfbVar = (cfb) obj;
                cn7 cn7Var = ((igb) obj2).b;
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized.next()) {
                        longSparseIntArray.put(queryFinalized.longValue(0), queryFinalized.intValue(1));
                    }
                } catch (Exception e) {
                    cn7Var.p(e, true);
                }
                nm.h3(new ufb(cfbVar, longSparseIntArray, (byte) 5));
                break;
            case 5:
                ((cfb) obj2).a((LongSparseIntArray) obj);
                break;
            case 6:
                ((igb) obj2).f((cfb) obj);
                break;
            case 7:
                ((cfb) obj2).a((jkd) obj);
                break;
            case 8:
                igb igbVar = (igb) obj2;
                e1d e1dVar = (e1d) obj;
                cn7 cn7Var2 = igbVar.b;
                SQLiteDatabase sQLiteDatabase2 = cn7Var2.b;
                try {
                    long n = gj3.n(e1dVar.peer);
                    TL_stories.StoryItem storyItem = e1dVar.story;
                    int i2 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2, new Object[0]);
                        if (queryFinalized2.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized2.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                zhb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            r3 = queryFinalized3.next() ? queryFinalized3.intValue(1) : (byte) 0;
                            queryFinalized3.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase2.executeFast("UPDATE stories_counter SET count = " + (r3 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i = 0;
                        SQLiteCursor queryFinalized32 = sQLiteDatabase2.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized32.next()) {
                        }
                        queryFinalized32.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase2.executeFast("UPDATE stories_counter SET count = " + (r3 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            igbVar.l(n, storyItem);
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
                                sQLiteDatabase2.executeFast("UPDATE stories_counter SET count = " + (r3 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i = 0;
                        SQLiteCursor queryFinalized3222 = sQLiteDatabase2.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized3222.next()) {
                        }
                        queryFinalized3222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase2.executeFast("UPDATE stories_counter SET count = " + (r3 + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    cn7Var2.p(th, true);
                    return;
                }
            case 9:
                Runnable runnable = (Runnable) obj;
                if (!((fx0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 10:
                fx0 fx0Var = (fx0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((ufb) fx0Var.d).run();
                pcb pcbVar = (pcb) fx0Var.e;
                if (pcbVar != null) {
                    pcbVar.J();
                    break;
                }
                break;
            case 11:
                jgb jgbVar = (jgb) obj2;
                View view = (View) obj;
                jgbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                m61 m61Var = jgbVar.H;
                if (m61Var != null) {
                    m61Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                jgbVar.N = false;
                jgbVar.e();
                break;
            case 12:
                xgb xgbVar = (xgb) obj2;
                pd6 pd6Var = (pd6) obj;
                pd6 pd6Var2 = xgbVar.a;
                if (pd6Var == pd6Var2 && pd6Var2 != null) {
                    CharacterStyle characterStyle = pd6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        ygb ygbVar = xgbVar.v;
                        ld6 ld6Var = xgbVar.c;
                        Objects.requireNonNull(ld6Var);
                        ygbVar.O.H((URLSpan) characterStyle, ygbVar, new qwa((Object) ld6Var, (byte) 28));
                        xgbVar.a = null;
                        break;
                    }
                }
                break;
            case 13:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                zn1 zn1Var = (zn1) obj;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                zn1Var.run();
                break;
            case 14:
                Runnable runnable2 = (Runnable) obj;
                if (!((uhb) obj2).i) {
                    runnable2.run();
                    break;
                }
                break;
            case 15:
                fib fibVar2 = (fib) obj2;
                TLObject tLObject = (TLObject) obj;
                fibVar2.e1 = 0;
                if (tLObject instanceof Vector) {
                    fibVar2.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    for (int i3 = 0; i3 < vector.objects.size(); i3++) {
                        juc jucVar = (juc) vector.objects.get(i3);
                        TLRPC.Document document = jucVar.cover;
                        if (document == null && !jucVar.covers.isEmpty()) {
                            document = jucVar.covers.get(0);
                        }
                        if (document == null && (jucVar instanceof luc)) {
                            luc lucVar = (luc) jucVar;
                            if (!lucVar.documents.isEmpty()) {
                                document = lucVar.documents.get(0);
                            }
                        }
                        if (document != null) {
                            z5c z5cVar = new z5c((byte) 0);
                            z5cVar.id = document.id;
                            z5cVar.access_hash = document.access_hash;
                            z5cVar.file_reference = document.file_reference;
                            fibVar2.V0.add(z5cVar);
                        }
                    }
                    break;
                }
                break;
            case 16:
                uib uibVar = (uib) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof fhd) {
                    fhd fhdVar = (fhd) tLObject2;
                    mk7.w1(uibVar.a).o4(fhdVar.users, false);
                    mk7.w1(uibVar.a).h4(fhdVar.chats, false);
                    TLRPC.MessageMedia messageMedia = fhdVar.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            d5d d5dVar = tL_messageMediaWebPage.webpage;
                            uibVar.a2 = d5dVar;
                            if (uib.X0(d5dVar)) {
                                d5d d5dVar2 = uibVar.a2;
                                j = d5dVar2 == null ? 0L : d5dVar2.id;
                                uibVar.Z1 = j;
                                uibVar.a2 = null;
                                uibVar.b2 = j != 0;
                                wa4Var = uibVar.R1;
                                if (wa4Var != null) {
                                    wa4Var.O(true);
                                    break;
                                }
                            } else {
                                uibVar.Z1 = 0L;
                            }
                        } else {
                            uibVar.a2 = null;
                            uibVar.Z1 = 0L;
                        }
                        j = 0;
                        uibVar.b2 = j != 0;
                        wa4Var = uibVar.R1;
                        if (wa4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                uibVar.b2 = j != 0;
                wa4Var = uibVar.R1;
                if (wa4Var != null) {
                }
                break;
            case 17:
                uib uibVar2 = (uib) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) uibVar2.getContext().getSystemService("clipboard");
                px3 px3Var = uibVar2.S1.d;
                r2 = ((TextUtils.isEmpty(px3Var.getText()) || TextUtils.equals(px3Var.getText(), "https://") || TextUtils.isEmpty(px3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                nu8.u(textView.animate().alpha(r2 != 0 ? 1.0f : 0.0f).scaleX(r2 != 0 ? 1.0f : 0.7f).scaleY(r2 == 0 ? 0.7f : 1.0f), i63.h, 300L);
                break;
            case 18:
                yib yibVar = (yib) obj2;
                an5 an5Var = (an5) obj;
                yibVar.d.removeView(an5Var);
                if (an5Var == yibVar.c) {
                    yibVar.b = null;
                    yibVar.invalidate();
                    yibVar.b(false);
                    break;
                }
                break;
            case 19:
                xjb xjbVar = (xjb) obj2;
                HashMap j0 = ((cn7) obj).j0();
                if (!j0.isEmpty()) {
                    nm.h3(new ufb(xjbVar, j0, (byte) 20));
                    break;
                }
                break;
            case 20:
                xjb xjbVar2 = (xjb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = xjbVar2.I1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    xjbVar2.I1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 21:
                w61 w61Var = (w61) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (w61Var != null) {
                    w61Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 22:
                rlb rlbVar = (rlb) obj2;
                rlbVar.d(false);
                nm.r(rlbVar.k2);
                rlbVar.k2 = null;
                rlbVar.W1 = false;
                ((Runnable) obj).run();
                break;
            case 23:
                ((ufb) obj).run();
                ((rlb) obj2).p0();
                break;
            case 24:
                kmb kmbVar = (kmb) obj;
                lmb lmbVar = ((cmb) obj2).d;
                tg8 currentPeerView = lmbVar.r0.getCurrentPeerView();
                if (currentPeerView != null && (ag8Var = currentPeerView.G0) != null && (d50Var = lmbVar.J0) != null && ((kmb) d50Var.c) == kmbVar) {
                    ag8Var.invalidate();
                    break;
                }
                break;
            case 25:
                mk7.w1(((jpb) obj2).a.a).A5((TLRPC.EmojiStatus) obj, null);
                break;
            case 26:
                ((fn3) obj2).a((bxb) obj);
                break;
            case 27:
                xle xleVar = (xle) obj2;
                xleVar.b((File) obj, xleVar.l0);
                nm.h3(new xp4(xleVar, r2));
                break;
            case 28:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                yle.w = str;
                if (str == null) {
                    yle.w = String.format("(%.06f, %.06f)", Double.valueOf(yle.x), Double.valueOf(yle.y));
                }
                yle.v1();
                ch9 ch9Var = themeActivity.b;
                if (ch9Var != null && (mg9Var = (mg9) ch9Var.N(themeActivity.c0)) != null) {
                    View view2 = mg9Var.a;
                    if (view2 instanceof nke) {
                        ((nke) view2).c(fj6.M0(2131753735, "AutoNightUpdateLocation"), yle.w, false, false);
                        break;
                    }
                }
                break;
            default:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().X4(true);
                if (view3 instanceof tie) {
                    ((tie) view3).setChecked(themeActivity2.getMessagesController().l5());
                    break;
                }
                break;
        }
    }
}
