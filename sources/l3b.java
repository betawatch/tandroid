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
import org.telegram.tgnet.Vector;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class l3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l3b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03b6 A[Catch: all -> 0x03e0, TryCatch #0 {all -> 0x03e0, blocks: (B:185:0x02fd, B:188:0x030d, B:190:0x032d, B:192:0x0337, B:194:0x0347, B:196:0x034d, B:199:0x039e, B:201:0x03b6, B:202:0x03ba, B:207:0x0371, B:209:0x0375), top: B:184:0x02fd }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        ifc ifcVar;
        long j;
        d74 d74Var;
        m88 m88Var;
        x40 x40Var;
        k79 k79Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                rd7.w1(((n3b) obj2).Q.a).S1().b0((q7d) obj);
                break;
            case 1:
                n3b n3bVar = (n3b) obj2;
                bvb bvbVar = (bvb) obj;
                s5b s5bVar = n3bVar.c;
                s5bVar.w = true;
                o3b o3bVar = n3bVar.Q;
                if (o3bVar.m(bvbVar)) {
                    s5bVar.x = null;
                } else {
                    s5bVar.x = bvbVar;
                }
                n3bVar.d = true;
                n3bVar.M = true;
                n3bVar.L = true;
                o3bVar.w.d(s5bVar);
                break;
            case 2:
                n3b n3bVar2 = (n3b) obj2;
                n3bVar2.c.c((File) obj);
                pm.h3(new k3b(n3bVar2, r3));
                break;
            case 3:
                ((z3b) obj2).j((ArrayList) obj);
                break;
            case 4:
                u2b u2bVar = (u2b) obj;
                hg7 hg7Var = ((z3b) obj2).b;
                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized.next()) {
                        longSparseIntArray.put(queryFinalized.longValue(0), queryFinalized.intValue(1));
                    }
                } catch (Exception e) {
                    hg7Var.p(e, true);
                }
                pm.h3(new l3b(u2bVar, longSparseIntArray, (byte) 5));
                break;
            case 5:
                ((u2b) obj2).a((LongSparseIntArray) obj);
                break;
            case 6:
                ((z3b) obj2).f((u2b) obj);
                break;
            case 7:
                ((u2b) obj2).a((itd) obj);
                break;
            case 8:
                z3b z3bVar = (z3b) obj2;
                q7d q7dVar = (q7d) obj;
                hg7 hg7Var2 = z3bVar.b;
                SQLiteDatabase sQLiteDatabase2 = hg7Var2.b;
                try {
                    long n = pth.n(q7dVar.peer);
                    i0d i0dVar = q7dVar.story;
                    int i2 = i0dVar.id;
                    if (i0dVar instanceof l0d) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i2, new Object[0]);
                        if (queryFinalized2.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized2.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                jbi.a(i0d.a(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                        if (i0dVar instanceof k0d) {
                            z3bVar.l(n, i0dVar);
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
                    hg7Var2.p(th, true);
                    return;
                }
            case 9:
                Runnable runnable = (Runnable) obj;
                if (!((qw0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 10:
                qw0 qw0Var = (qw0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((l3b) qw0Var.d).run();
                o0b o0bVar = (o0b) qw0Var.e;
                if (o0bVar != null) {
                    o0bVar.J();
                    break;
                }
                break;
            case 11:
                a4b a4bVar = (a4b) obj2;
                View view = (View) obj;
                a4bVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                u51 u51Var = a4bVar.H;
                if (u51Var != null) {
                    u51Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                a4bVar.N = false;
                a4bVar.e();
                break;
            case 12:
                n4b n4bVar = (n4b) obj2;
                y76 y76Var = (y76) obj;
                y76 y76Var2 = n4bVar.a;
                if (y76Var == y76Var2 && y76Var2 != null) {
                    CharacterStyle characterStyle = y76Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        o4b o4bVar = n4bVar.v;
                        u76 u76Var = n4bVar.c;
                        Objects.requireNonNull(u76Var);
                        o4bVar.O.H((URLSpan) characterStyle, o4bVar, new kqa((Object) u76Var, (byte) 24));
                        n4bVar.a = null;
                        break;
                    }
                }
                break;
            case 13:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                tm1 tm1Var = (tm1) obj;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                tm1Var.run();
                break;
            case 14:
                Runnable runnable2 = (Runnable) obj;
                if (!((j5b) obj2).i) {
                    runnable2.run();
                    break;
                }
                break;
            case 15:
                s5b s5bVar2 = (s5b) obj2;
                TLObject tLObject = (TLObject) obj;
                s5bVar2.e1 = 0;
                if (tLObject instanceof Vector) {
                    s5bVar2.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    for (int i3 = 0; i3 < vector.objects.size(); i3++) {
                        vzc vzcVar = (vzc) vector.objects.get(i3);
                        dsb dsbVar = vzcVar.cover;
                        if (dsbVar == null && !vzcVar.covers.isEmpty()) {
                            dsbVar = vzcVar.covers.get(0);
                        }
                        if (dsbVar == null && (vzcVar instanceof xzc)) {
                            xzc xzcVar = (xzc) vzcVar;
                            if (!xzcVar.documents.isEmpty()) {
                                dsbVar = xzcVar.documents.get(0);
                            }
                        }
                        if (dsbVar != null) {
                            izb izbVar = new izb((byte) 0);
                            izbVar.id = dsbVar.id;
                            izbVar.access_hash = dsbVar.access_hash;
                            izbVar.file_reference = dsbVar.file_reference;
                            s5bVar2.V0.add(izbVar);
                        }
                    }
                    break;
                }
                break;
            case 16:
                h6b h6bVar = (h6b) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof ypd) {
                    ypd ypdVar = (ypd) tLObject2;
                    rd7.w1(h6bVar.a).o4(ypdVar.users, false);
                    rd7.w1(h6bVar.a).h4(ypdVar.chats, false);
                    fec fecVar = ypdVar.media;
                    if (fecVar instanceof ifc) {
                        ifcVar = (ifc) fecVar;
                        if (ifcVar == null) {
                            xcd xcdVar = ifcVar.webpage;
                            h6bVar.a2 = xcdVar;
                            if (h6b.X0(xcdVar)) {
                                xcd xcdVar2 = h6bVar.a2;
                                j = xcdVar2 == null ? 0L : xcdVar2.id;
                                h6bVar.Z1 = j;
                                h6bVar.a2 = null;
                                h6bVar.b2 = j != 0;
                                d74Var = h6bVar.R1;
                                if (d74Var != null) {
                                    d74Var.O(true);
                                    break;
                                }
                            } else {
                                h6bVar.Z1 = 0L;
                            }
                        } else {
                            h6bVar.a2 = null;
                            h6bVar.Z1 = 0L;
                        }
                        j = 0;
                        h6bVar.b2 = j != 0;
                        d74Var = h6bVar.R1;
                        if (d74Var != null) {
                        }
                    }
                }
                ifcVar = null;
                if (ifcVar == null) {
                }
                j = 0;
                h6bVar.b2 = j != 0;
                d74Var = h6bVar.R1;
                if (d74Var != null) {
                }
                break;
            case 17:
                h6b h6bVar2 = (h6b) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) h6bVar2.getContext().getSystemService("clipboard");
                pu3 pu3Var = h6bVar2.S1.d;
                r2 = ((TextUtils.isEmpty(pu3Var.getText()) || TextUtils.equals(pu3Var.getText(), "https://") || TextUtils.isEmpty(pu3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                qm8.u(textView.animate().alpha(r2 != 0 ? 1.0f : 0.0f).scaleX(r2 != 0 ? 1.0f : 0.7f).scaleY(r2 == 0 ? 0.7f : 1.0f), q33.h, 300L);
                break;
            case 18:
                k6b k6bVar = (k6b) obj2;
                yh5 yh5Var = (yh5) obj;
                k6bVar.d.removeView(yh5Var);
                if (yh5Var == k6bVar.c) {
                    k6bVar.b = null;
                    k6bVar.invalidate();
                    k6bVar.b(false);
                    break;
                }
                break;
            case 19:
                j7b j7bVar = (j7b) obj2;
                HashMap j0 = ((hg7) obj).j0();
                if (!j0.isEmpty()) {
                    pm.h3(new l3b(j7bVar, j0, (byte) 20));
                    break;
                }
                break;
            case 20:
                j7b j7bVar2 = (j7b) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = j7bVar2.I1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    j7bVar2.I1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 21:
                e61 e61Var = (e61) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (e61Var != null) {
                    e61Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 22:
                e9b e9bVar = (e9b) obj2;
                e9bVar.d(false);
                pm.r(e9bVar.k2);
                e9bVar.k2 = null;
                e9bVar.W1 = false;
                ((Runnable) obj).run();
                break;
            case 23:
                ((l3b) obj).run();
                ((e9b) obj2).p0();
                break;
            case 24:
                u9b u9bVar = (u9b) obj;
                v9b v9bVar = ((n9b) obj2).d;
                f98 currentPeerView = v9bVar.r0.getCurrentPeerView();
                if (currentPeerView != null && (m88Var = currentPeerView.G0) != null && (x40Var = v9bVar.J0) != null && ((u9b) x40Var.c) == u9bVar) {
                    m88Var.invalidate();
                    break;
                }
                break;
            case 25:
                rd7.w1(((tcb) ((pcb) obj2).b).a).A5((xtb) obj, null);
                break;
            case 26:
                ((ik3) obj2).a((jlb) obj);
                break;
            case 27:
                dve dveVar = (dve) obj2;
                dveVar.b((File) obj, dveVar.l0);
                pm.h3(new rl4(dveVar, r2));
                break;
            case 28:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                eve.w = str;
                if (str == null) {
                    eve.w = String.format("(%.06f, %.06f)", Double.valueOf(eve.x), Double.valueOf(eve.y));
                }
                eve.v1();
                a89 a89Var = themeActivity.b;
                if (a89Var != null && (k79Var = (k79) a89Var.N(themeActivity.c0)) != null) {
                    View view2 = k79Var.a;
                    if (view2 instanceof tte) {
                        ((tte) view2).c(md6.M0(2131753735, "AutoNightUpdateLocation"), eve.w, false, false);
                        break;
                    }
                }
                break;
            default:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().X4(true);
                if (view3 instanceof ase) {
                    ((ase) view3).setChecked(themeActivity2.getMessagesController().l5());
                    break;
                }
                break;
        }
    }
}
