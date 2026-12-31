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
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class q8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q8b(Object obj, Object obj2, byte b) {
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
        ogc ogcVar;
        long j;
        v84 v84Var;
        eb8 eb8Var;
        y40 y40Var;
        bb9 bb9Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gg7.w1(((s8b) obj2).Q.a).S1().b0((m7d) obj);
                break;
            case 1:
                s8b s8bVar = (s8b) obj2;
                jxb jxbVar = (jxb) obj;
                bbb bbbVar = s8bVar.c;
                bbbVar.w = true;
                t8b t8bVar = s8bVar.Q;
                if (t8bVar.m(jxbVar)) {
                    bbbVar.x = null;
                } else {
                    bbbVar.x = jxbVar;
                }
                s8bVar.d = true;
                s8bVar.M = true;
                s8bVar.L = true;
                t8bVar.w.d(bbbVar);
                break;
            case 2:
                s8b s8bVar2 = (s8b) obj2;
                s8bVar2.c.c((File) obj);
                pm.h3(new p8b(s8bVar2, r3));
                break;
            case 3:
                ((e9b) obj2).j((ArrayList) obj);
                break;
            case 4:
                z7b z7bVar = (z7b) obj;
                wi7 wi7Var = ((e9b) obj2).b;
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized.next()) {
                        longSparseIntArray.put(queryFinalized.longValue(0), queryFinalized.intValue(1));
                    }
                } catch (Exception e) {
                    wi7Var.p(e, true);
                }
                pm.h3(new q8b(z7bVar, longSparseIntArray, (byte) 5));
                break;
            case 5:
                ((z7b) obj2).a((LongSparseIntArray) obj);
                break;
            case 6:
                ((e9b) obj2).f((z7b) obj);
                break;
            case 7:
                ((z7b) obj2).a((dtd) obj);
                break;
            case 8:
                e9b e9bVar = (e9b) obj2;
                m7d m7dVar = (m7d) obj;
                wi7 wi7Var2 = e9bVar.b;
                SQLiteDatabase sQLiteDatabase2 = wi7Var2.b;
                try {
                    long n = nth.n(m7dVar.peer);
                    e0d e0dVar = m7dVar.story;
                    int i2 = e0dVar.id;
                    if (e0dVar instanceof g0d) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2, new Object[0]);
                        if (queryFinalized2.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized2.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                vab.a(e0d.a(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                        if (e0dVar instanceof f0d) {
                            e9bVar.l(n, e0dVar);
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
                    wi7Var2.p(th, true);
                    return;
                }
            case 9:
                Runnable runnable = (Runnable) obj;
                if (!((uw0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 10:
                uw0 uw0Var = (uw0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((q8b) uw0Var.d).run();
                o5b o5bVar = (o5b) uw0Var.e;
                if (o5bVar != null) {
                    o5bVar.J();
                    break;
                }
                break;
            case 11:
                f9b f9bVar = (f9b) obj2;
                View view = (View) obj;
                f9bVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                a61 a61Var = f9bVar.H;
                if (a61Var != null) {
                    a61Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                f9bVar.N = false;
                f9bVar.e();
                break;
            case 12:
                t9b t9bVar = (t9b) obj2;
                ba6 ba6Var = (ba6) obj;
                ba6 ba6Var2 = t9bVar.a;
                if (ba6Var == ba6Var2 && ba6Var2 != null) {
                    CharacterStyle characterStyle = ba6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        u9b u9bVar = t9bVar.v;
                        x96 x96Var = t9bVar.c;
                        Objects.requireNonNull(x96Var);
                        u9bVar.O.H((URLSpan) characterStyle, u9bVar, new jva((Object) x96Var, (byte) 25));
                        t9bVar.a = null;
                        break;
                    }
                }
                break;
            case 13:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                an1 an1Var = (an1) obj;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                an1Var.run();
                break;
            case 14:
                Runnable runnable2 = (Runnable) obj;
                if (!((qab) obj2).i) {
                    runnable2.run();
                    break;
                }
                break;
            case 15:
                bbb bbbVar2 = (bbb) obj2;
                TLObject tLObject = (TLObject) obj;
                bbbVar2.e1 = 0;
                if (tLObject instanceof Vector) {
                    bbbVar2.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    for (int i3 = 0; i3 < vector.objects.size(); i3++) {
                        szc szcVar = (szc) vector.objects.get(i3);
                        TLRPC.Document document = szcVar.cover;
                        if (document == null && !szcVar.covers.isEmpty()) {
                            document = szcVar.covers.get(0);
                        }
                        if (document == null && (szcVar instanceof uzc)) {
                            uzc uzcVar = (uzc) szcVar;
                            if (!uzcVar.documents.isEmpty()) {
                                document = uzcVar.documents.get(0);
                            }
                        }
                        if (document != null) {
                            d1c d1cVar = new d1c((byte) 0);
                            d1cVar.id = document.id;
                            d1cVar.access_hash = document.access_hash;
                            d1cVar.file_reference = document.file_reference;
                            bbbVar2.V0.add(d1cVar);
                        }
                    }
                    break;
                }
                break;
            case 16:
                qbb qbbVar = (qbb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof tpd) {
                    tpd tpdVar = (tpd) tLObject2;
                    gg7.w1(qbbVar.a).o4(tpdVar.users, false);
                    gg7.w1(qbbVar.a).h4(tpdVar.chats, false);
                    mfc mfcVar = tpdVar.media;
                    if (mfcVar instanceof ogc) {
                        ogcVar = (ogc) mfcVar;
                        if (ogcVar == null) {
                            tcd tcdVar = ogcVar.webpage;
                            qbbVar.a2 = tcdVar;
                            if (qbb.X0(tcdVar)) {
                                tcd tcdVar2 = qbbVar.a2;
                                j = tcdVar2 == null ? 0L : tcdVar2.id;
                                qbbVar.Z1 = j;
                                qbbVar.a2 = null;
                                qbbVar.b2 = j != 0;
                                v84Var = qbbVar.R1;
                                if (v84Var != null) {
                                    v84Var.O(true);
                                    break;
                                }
                            } else {
                                qbbVar.Z1 = 0L;
                            }
                        } else {
                            qbbVar.a2 = null;
                            qbbVar.Z1 = 0L;
                        }
                        j = 0;
                        qbbVar.b2 = j != 0;
                        v84Var = qbbVar.R1;
                        if (v84Var != null) {
                        }
                    }
                }
                ogcVar = null;
                if (ogcVar == null) {
                }
                j = 0;
                qbbVar.b2 = j != 0;
                v84Var = qbbVar.R1;
                if (v84Var != null) {
                }
                break;
            case 17:
                qbb qbbVar2 = (qbb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) qbbVar2.getContext().getSystemService("clipboard");
                yv3 yv3Var = qbbVar2.S1.d;
                r2 = ((TextUtils.isEmpty(yv3Var.getText()) || TextUtils.equals(yv3Var.getText(), "https://") || TextUtils.isEmpty(yv3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                qp8.u(textView.animate().alpha(r2 != 0 ? 1.0f : 0.0f).scaleX(r2 != 0 ? 1.0f : 0.7f).scaleY(r2 == 0 ? 0.7f : 1.0f), t43.h, 300L);
                break;
            case 18:
                tbb tbbVar = (tbb) obj2;
                wj5 wj5Var = (wj5) obj;
                tbbVar.d.removeView(wj5Var);
                if (wj5Var == tbbVar.c) {
                    tbbVar.b = null;
                    tbbVar.invalidate();
                    tbbVar.b(false);
                    break;
                }
                break;
            case 19:
                tcb tcbVar = (tcb) obj2;
                HashMap j0 = ((wi7) obj).j0();
                if (!j0.isEmpty()) {
                    pm.h3(new q8b(tcbVar, j0, (byte) 20));
                    break;
                }
                break;
            case 20:
                tcb tcbVar2 = (tcb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = tcbVar2.I1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    tcbVar2.I1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 21:
                k61 k61Var = (k61) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (k61Var != null) {
                    k61Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 22:
                neb nebVar = (neb) obj2;
                nebVar.d(false);
                pm.r(nebVar.k2);
                nebVar.k2 = null;
                nebVar.W1 = false;
                ((Runnable) obj).run();
                break;
            case 23:
                ((q8b) obj).run();
                ((neb) obj2).p0();
                break;
            case 24:
                dfb dfbVar = (dfb) obj;
                efb efbVar = ((web) obj2).d;
                xb8 currentPeerView = efbVar.r0.getCurrentPeerView();
                if (currentPeerView != null && (eb8Var = currentPeerView.G0) != null && (y40Var = efbVar.J0) != null && ((dfb) y40Var.c) == dfbVar) {
                    eb8Var.invalidate();
                    break;
                }
                break;
            case 25:
                gg7.w1(((xhb) obj2).a.a).A5((rwb) obj, null);
                break;
            case 26:
                ((ol3) obj2).a((iqb) obj);
                break;
            case 27:
                zue zueVar = (zue) obj2;
                zueVar.b((File) obj, zueVar.l0);
                pm.h3(new ln4(zueVar, r2));
                break;
            case 28:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                ave.w = str;
                if (str == null) {
                    ave.w = String.format("(%.06f, %.06f)", Double.valueOf(ave.x), Double.valueOf(ave.y));
                }
                ave.v1();
                rb9 rb9Var = themeActivity.b;
                if (rb9Var != null && (bb9Var = (bb9) rb9Var.N(themeActivity.c0)) != null) {
                    View view2 = bb9Var.a;
                    if (view2 instanceof pte) {
                        ((pte) view2).c(rf6.M0(2131753735, "AutoNightUpdateLocation"), ave.w, false, false);
                        break;
                    }
                }
                break;
            default:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().X4(true);
                if (view3 instanceof vre) {
                    ((vre) view3).setChecked(themeActivity2.getMessagesController().l5());
                    break;
                }
                break;
        }
    }
}
