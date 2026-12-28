// default package

import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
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
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oeb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x040a A[Catch: all -> 0x0434, TryCatch #0 {all -> 0x0434, blocks: (B:204:0x0351, B:207:0x0361, B:209:0x0381, B:211:0x038b, B:213:0x039b, B:215:0x03a1, B:218:0x03f2, B:220:0x040a, B:221:0x040e, B:226:0x03c5, B:228:0x03c9), top: B:203:0x0351 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        Object[] objArr;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        va4 va4Var;
        ie8 ie8Var;
        d50 d50Var;
        ue9 ue9Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((idb) obj2).a((LongSparseIntArray) obj);
                break;
            case 1:
                ((peb) obj2).f((idb) obj);
                break;
            case 2:
                ((idb) obj2).a((phd) obj);
                break;
            case 3:
                peb pebVar = (peb) obj2;
                lyc lycVar = (lyc) obj;
                xl7 xl7Var = pebVar.b;
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                try {
                    long n = fj3.n(lycVar.peer);
                    TL_stories.StoryItem storyItem = lycVar.story;
                    int i2 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2, new Object[0]);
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
                            objArr = true;
                        } else {
                            objArr = false;
                        }
                        queryFinalized.dispose();
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2).stepThis().dispose();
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
                            pebVar.l(n, storyItem);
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
                    xl7Var.p(th, true);
                    return;
                }
            case 4:
                Runnable runnable = (Runnable) obj;
                if (!((ex0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 5:
                ex0 ex0Var = (ex0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((oeb) ex0Var.d).run();
                wab wabVar = (wab) ex0Var.e;
                if (wabVar != null) {
                    wabVar.J();
                    break;
                }
                break;
            case 6:
                qeb qebVar = (qeb) obj2;
                View view = (View) obj;
                qebVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                l61 l61Var = qebVar.H;
                if (l61Var != null) {
                    l61Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                qebVar.N = false;
                qebVar.e();
                break;
            case 7:
                efb efbVar = (efb) obj2;
                ld6 ld6Var = (ld6) obj;
                ld6 ld6Var2 = efbVar.a;
                if (ld6Var == ld6Var2 && ld6Var2 != null) {
                    CharacterStyle characterStyle = ld6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        ffb ffbVar = efbVar.v;
                        hd6 hd6Var = efbVar.c;
                        Objects.requireNonNull(hd6Var);
                        ffbVar.O.H((URLSpan) characterStyle, ffbVar, new zya((Object) hd6Var, (byte) 26));
                        efbVar.a = null;
                        break;
                    }
                }
                break;
            case 8:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                yn1 yn1Var = (yn1) obj;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                yn1Var.run();
                break;
            case 9:
                Runnable runnable2 = (Runnable) obj;
                if (!((zfb) obj2).i) {
                    runnable2.run();
                    break;
                }
                break;
            case 10:
                kgb kgbVar = (kgb) obj2;
                TLObject tLObject = (TLObject) obj;
                kgbVar.e1 = 0;
                if (tLObject instanceof Vector) {
                    kgbVar.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    for (int i3 = 0; i3 < vector.objects.size(); i3++) {
                        rrc rrcVar = (rrc) vector.objects.get(i3);
                        TLRPC.Document document = rrcVar.cover;
                        if (document == null && !rrcVar.covers.isEmpty()) {
                            document = rrcVar.covers.get(0);
                        }
                        if (document == null && (rrcVar instanceof trc)) {
                            trc trcVar = (trc) rrcVar;
                            if (!trcVar.documents.isEmpty()) {
                                document = trcVar.documents.get(0);
                            }
                        }
                        if (document != null) {
                            i3c i3cVar = new i3c((byte) 0);
                            i3cVar.id = document.id;
                            i3cVar.access_hash = document.access_hash;
                            i3cVar.file_reference = document.file_reference;
                            kgbVar.V0.add(i3cVar);
                        }
                    }
                    break;
                }
                break;
            case 11:
                zgb zgbVar = (zgb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof led) {
                    led ledVar = (led) tLObject2;
                    gj7.w1(zgbVar.a).q4(ledVar.users, false);
                    gj7.w1(zgbVar.a).j4(ledVar.chats, false);
                    TLRPC.MessageMedia messageMedia = ledVar.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            j2d j2dVar = tL_messageMediaWebPage.webpage;
                            zgbVar.a2 = j2dVar;
                            if (zgb.X0(j2dVar)) {
                                j2d j2dVar2 = zgbVar.a2;
                                j = j2dVar2 == null ? 0L : j2dVar2.id;
                                zgbVar.Z1 = j;
                                zgbVar.a2 = null;
                                zgbVar.b2 = j != 0;
                                va4Var = zgbVar.R1;
                                if (va4Var != null) {
                                    va4Var.O(true);
                                    break;
                                }
                            } else {
                                zgbVar.Z1 = 0L;
                            }
                        } else {
                            zgbVar.a2 = null;
                            zgbVar.Z1 = 0L;
                        }
                        j = 0;
                        zgbVar.b2 = j != 0;
                        va4Var = zgbVar.R1;
                        if (va4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                zgbVar.b2 = j != 0;
                va4Var = zgbVar.R1;
                if (va4Var != null) {
                }
                break;
            case 12:
                zgb zgbVar2 = (zgb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) zgbVar2.getContext().getSystemService("clipboard");
                ox3 ox3Var = zgbVar2.S1.d;
                r2 = ((TextUtils.isEmpty(ox3Var.getText()) || TextUtils.equals(ox3Var.getText(), "https://") || TextUtils.isEmpty(ox3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                vs8.u(textView.animate().alpha(r2 != 0 ? 1.0f : 0.0f).scaleX(r2 != 0 ? 1.0f : 0.7f).scaleY(r2 == 0 ? 0.7f : 1.0f), h63.h, 300L);
                break;
            case 13:
                chb chbVar = (chb) obj2;
                ym5 ym5Var = (ym5) obj;
                chbVar.d.removeView(ym5Var);
                if (ym5Var == chbVar.c) {
                    chbVar.b = null;
                    chbVar.invalidate();
                    chbVar.b(false);
                    break;
                }
                break;
            case 14:
                cib cibVar = (cib) obj2;
                HashMap i0 = ((xl7) obj).i0();
                if (!i0.isEmpty()) {
                    nm.h3(new oeb(cibVar, i0, (byte) 15));
                    break;
                }
                break;
            case 15:
                cib cibVar2 = (cib) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = cibVar2.I1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    cibVar2.I1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 16:
                v61 v61Var = (v61) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (v61Var != null) {
                    v61Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 17:
                xjb xjbVar = (xjb) obj2;
                xjbVar.d(false);
                nm.r(xjbVar.k2);
                xjbVar.k2 = null;
                xjbVar.W1 = false;
                ((Runnable) obj).run();
                break;
            case 18:
                ((oeb) obj).run();
                ((xjb) obj2).p0();
                break;
            case 19:
                pkb pkbVar = (pkb) obj;
                qkb qkbVar = ((hkb) obj2).d;
                bf8 currentPeerView = qkbVar.r0.getCurrentPeerView();
                if (currentPeerView != null && (ie8Var = currentPeerView.G0) != null && (d50Var = qkbVar.J0) != null && ((pkb) d50Var.c) == pkbVar) {
                    ie8Var.invalidate();
                    break;
                }
                break;
            case 20:
                gj7.w1(((bnb) obj2).a.a).C5((TLRPC.EmojiStatus) obj, null);
                break;
            case 21:
                ((en3) obj2).a((tub) obj);
                break;
            case 22:
                zie zieVar = (zie) obj2;
                zieVar.b((File) obj, zieVar.l0);
                nm.h3(new wp4(zieVar, r2));
                break;
            case 23:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                aje.w = str;
                if (str == null) {
                    aje.w = String.format("(%.06f, %.06f)", Double.valueOf(aje.x), Double.valueOf(aje.y));
                }
                aje.v1();
                kf9 kf9Var = themeActivity.b;
                if (kf9Var != null && (ue9Var = (ue9) kf9Var.N(themeActivity.c0)) != null) {
                    View view2 = ue9Var.a;
                    if (view2 instanceof rhe) {
                        ((rhe) view2).c(ki6.M0(2131753735, "AutoNightUpdateLocation"), aje.w, false, false);
                        break;
                    }
                }
                break;
            case 24:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().Z4(true);
                if (view3 instanceof xfe) {
                    ((xfe) view3).setChecked(themeActivity2.getMessagesController().n5());
                    break;
                }
                break;
            case 25:
                ple pleVar = (ple) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (pleVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    pleVar.F0.c(pleVar.P0[0]);
                    break;
                }
                break;
            case 26:
                ((zle) obj2).j0((TLRPC.TL_theme) obj);
                break;
            case 27:
                ((zle) obj2).i0((String) obj);
                break;
            case 28:
                ((f) obj2).I1((zie) obj);
                break;
            default:
                one oneVar = (one) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (oneVar.n && !oneVar.l) {
                    oneVar.d.add(new nne(oneVar, bitmap));
                    oneVar.n = false;
                    oneVar.q.invalidate();
                    break;
                }
                break;
        }
    }
}
