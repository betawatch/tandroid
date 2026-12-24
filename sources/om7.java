// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_requestSimBind;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class om7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ om7(en7 en7Var, int i, ArrayList arrayList, int i2, kp6 kp6Var, kp6 kp6Var2, ArrayList arrayList2, ArrayList arrayList3, CountDownLatch countDownLatch) {
        this.d = en7Var;
        this.c = i;
        this.e = arrayList;
        this.b = i2;
        this.n = kp6Var;
        this.r = kp6Var2;
        this.f = arrayList2;
        this.h = arrayList3;
        this.s = countDownLatch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d1  */
    /* JADX WARN: Type inference failed for: r1v2, types: [en7, zg0] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v3, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r7v2, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r8v1, types: [kp6] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        CountDownLatch countDownLatch;
        ?? r2;
        ArrayList arrayList;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor;
        ?? queryFinalized;
        boolean z;
        byte b = this.a;
        ?? r22 = 0;
        int i = 1;
        SQLiteCursor sQLiteCursor2 = null;
        Object obj = this.s;
        int i2 = this.c;
        Object obj2 = this.r;
        boolean z2 = this.b;
        Object obj3 = this.n;
        Cloneable cloneable = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                ?? r1 = (en7) obj6;
                ArrayList arrayList3 = (ArrayList) obj5;
                kp6 kp6Var = (kp6) obj3;
                ?? r8 = (kp6) obj2;
                ArrayList arrayList4 = (ArrayList) obj4;
                ArrayList arrayList5 = (ArrayList) cloneable;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj;
                try {
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    try {
                        SQLiteDatabase sQLiteDatabase = r1.b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT did FROM shortcut_widget WHERE id = " + i2 + " ORDER BY ord ASC", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                countDownLatch = countDownLatch2;
                                try {
                                    try {
                                        long longValue = queryFinalized.longValue(0);
                                        if (longValue != -1) {
                                            arrayList3.add(Long.valueOf(longValue));
                                            if (qi3.D(longValue)) {
                                                arrayList.add(Long.valueOf(longValue));
                                            } else {
                                                arrayList2.add(Long.valueOf(-longValue));
                                            }
                                        }
                                        countDownLatch2 = countDownLatch;
                                    } catch (Exception e) {
                                        e = e;
                                        r2 = i;
                                        sQLiteCursor2 = queryFinalized;
                                        try {
                                            r1.p(e, r2);
                                            if (sQLiteCursor2 != null) {
                                                sQLiteCursor2.dispose();
                                            }
                                            countDownLatch.countDown();
                                            return;
                                        } catch (Throwable th) {
                                            th = th;
                                            if (sQLiteCursor2 != null) {
                                            }
                                            countDownLatch.countDown();
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteCursor2 = queryFinalized;
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
                                    }
                                    countDownLatch.countDown();
                                    throw th;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                countDownLatch = countDownLatch2;
                            } catch (Throwable th3) {
                                th = th3;
                                countDownLatch = countDownLatch2;
                            }
                        }
                        countDownLatch = countDownLatch2;
                        try {
                            queryFinalized.dispose();
                        } catch (Exception e3) {
                            e = e3;
                            sQLiteCursor2 = queryFinalized;
                            r2 = 1;
                            r1.p(e, r2);
                            if (sQLiteCursor2 != null) {
                            }
                            countDownLatch.countDown();
                            return;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        countDownLatch = countDownLatch2;
                    } catch (Throwable th4) {
                        th = th4;
                        countDownLatch = countDownLatch2;
                    }
                } catch (Exception e5) {
                    e = e5;
                    countDownLatch = countDownLatch2;
                } catch (Throwable th5) {
                    th = th5;
                    countDownLatch = countDownLatch2;
                }
                try {
                    if (arrayList3.isEmpty() && z2) {
                        try {
                            SQLiteCursor queryFinalized2 = r1.getMessagesStorage().b.queryFinalized("SELECT did FROM chat_hints WHERE type = 0 ORDER BY rating DESC LIMIT 4", new Object[0]);
                            while (queryFinalized2.next()) {
                                long longValue2 = queryFinalized2.longValue(0);
                                arrayList3.add(Long.valueOf(longValue2));
                                if (qi3.D(longValue2)) {
                                    arrayList.add(Long.valueOf(longValue2));
                                } else {
                                    arrayList2.add(Long.valueOf(-longValue2));
                                }
                            }
                            queryFinalized2.dispose();
                        } catch (Exception e6) {
                            e = e6;
                            r2 = 1;
                            sQLiteCursor2 = null;
                            r1.p(e, r2);
                            if (sQLiteCursor2 != null) {
                            }
                            countDownLatch.countDown();
                            return;
                        } catch (Throwable th6) {
                            th = th6;
                            sQLiteCursor2 = null;
                            if (sQLiteCursor2 != null) {
                            }
                            countDownLatch.countDown();
                            throw th;
                        }
                    }
                    boolean isEmpty = arrayList3.isEmpty();
                    SQLiteDatabase sQLiteDatabase2 = r1.b;
                    if (isEmpty) {
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT d.did, d.last_mid, d.unread_count, d.date, m.data, m.read_state, m.mid, m.send_state, m.date FROM dialogs as d LEFT JOIN messages_v2 as m ON d.last_mid = m.mid AND d.did = m.uid WHERE d.folder_id = 0 ORDER BY d.pinned DESC, d.date DESC LIMIT 0,10", new Object[0]);
                        z = true;
                    } else {
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT d.did, d.last_mid, d.unread_count, d.date, m.data, m.read_state, m.mid, m.send_state, m.date FROM dialogs as d LEFT JOIN messages_v2 as m ON d.last_mid = m.mid AND d.did = m.uid WHERE d.did IN(" + TextUtils.join(",", arrayList3) + ")", new Object[0]);
                        z = false;
                    }
                    while (queryFinalized.next()) {
                        long longValue3 = queryFinalized.longValue(r22);
                        if (!qi3.C(longValue3)) {
                            if (z) {
                                arrayList3.add(Long.valueOf(longValue3));
                            }
                            TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                            tL_dialog.id = longValue3;
                            tL_dialog.top_message = queryFinalized.intValue(i);
                            tL_dialog.unread_count = queryFinalized.intValue(2);
                            tL_dialog.last_message_date = queryFinalized.intValue(3);
                            kp6Var.k(tL_dialog.id, tL_dialog);
                            ?? byteBufferValue = queryFinalized.byteBufferValue(4);
                            if (byteBufferValue != 0) {
                                ?? TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r22), r22);
                                TLdeserialize.readAttachPath(byteBufferValue, r1.getUserConfig().n);
                                byteBufferValue.reuse();
                                fc7.Y5(queryFinalized.intValue(5), TLdeserialize);
                                TLdeserialize.id = queryFinalized.intValue(6);
                                TLdeserialize.send_state = queryFinalized.intValue(7);
                                int intValue = queryFinalized.intValue(8);
                                if (intValue != 0) {
                                    tL_dialog.last_message_date = intValue;
                                }
                                long j = tL_dialog.id;
                                TLdeserialize.dialog_id = j;
                                r8.k(j, TLdeserialize);
                                en7.d(TLdeserialize, arrayList, arrayList2, null);
                            }
                        }
                        r22 = 0;
                        i = 1;
                    }
                    sQLiteCursor = null;
                    queryFinalized.dispose();
                    if (!z) {
                        try {
                            if (arrayList3.size() > kp6Var.m()) {
                                int size = arrayList3.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    Long l = (Long) arrayList3.get(i3);
                                    long longValue4 = l.longValue();
                                    if (kp6Var.f(((Long) arrayList3.get(i3)).longValue()) == null) {
                                        TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                                        tL_dialog2.id = longValue4;
                                        kp6Var.k(longValue4, tL_dialog2);
                                        if (qi3.y(longValue4)) {
                                            long j2 = -longValue4;
                                            if (arrayList2.contains(Long.valueOf(j2))) {
                                                arrayList2.add(Long.valueOf(j2));
                                            }
                                        } else if (arrayList.contains(l)) {
                                            arrayList.add(l);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e7) {
                            e = e7;
                            sQLiteCursor2 = sQLiteCursor;
                            r2 = 1;
                            r1.p(e, r2);
                            if (sQLiteCursor2 != null) {
                            }
                            countDownLatch.countDown();
                            return;
                        } catch (Throwable th7) {
                            th = th7;
                            sQLiteCursor2 = sQLiteCursor;
                            if (sQLiteCursor2 != null) {
                            }
                            countDownLatch.countDown();
                            throw th;
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        r1.R(TextUtils.join(",", arrayList2), arrayList4);
                    }
                    if (!arrayList.isEmpty()) {
                        r1.m0(arrayList, arrayList5, false);
                    }
                } catch (Exception e8) {
                    e = e8;
                    sQLiteCursor = null;
                    sQLiteCursor2 = sQLiteCursor;
                    r2 = 1;
                    r1.p(e, r2);
                    if (sQLiteCursor2 != null) {
                    }
                    countDownLatch.countDown();
                    return;
                } catch (Throwable th8) {
                    th = th8;
                    sQLiteCursor = null;
                    sQLiteCursor2 = sQLiteCursor;
                    if (sQLiteCursor2 != null) {
                    }
                    countDownLatch.countDown();
                    throw th;
                }
                countDownLatch.countDown();
                return;
            default:
                TLObject tLObject = (TLObject) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                Bundle bundle = (Bundle) cloneable;
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLMethod_account_requestSimBind tLMethod_account_requestSimBind = (TLMethod_account_requestSimBind) obj;
                ((Runnable) obj6).run();
                if (!(tLObject instanceof TLRPC.TL_auth_sentCode)) {
                    if (tL_error != null) {
                        if ("SIM_BIND_NOT_IN_SCOPE".equals(tL_error.text) || "SIM_BIND_MOBILE_REQUIRED".equals(tL_error.text)) {
                            dk.r0(eVar, wi6.M0(2131744881, null), wi6.M0(2131744896, null), null);
                            return;
                        } else if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(tL_error.text)) {
                            dk.r0(eVar, wi6.M0(2131744890, null), wi6.M0(2131744886, null), null);
                            return;
                        } else {
                            dk.c0(i2, tL_error, eVar, tLMethod_account_requestSimBind, new Object[0]);
                            return;
                        }
                    }
                    return;
                }
                cp6 cp6Var = new cp6();
                cp6Var.H = user.phone;
                cp6Var.I = bundle;
                cp6Var.J = (TLRPC.TL_auth_sentCode) tLObject;
                cp6Var.G = (byte) 4;
                tr5 parentLayout = eVar.getParentLayout();
                if (!z2 || parentLayout == null) {
                    eVar.presentFragment(cp6Var);
                    return;
                }
                eVar.removeSelfFromStack(true);
                e lastFragment = parentLayout.getLastFragment();
                if (lastFragment != null) {
                    lastFragment.presentFragment(cp6Var);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ om7(Runnable runnable, TLObject tLObject, TLRPC.User user, Bundle bundle, e eVar, boolean z, TLRPC.TL_error tL_error, int i, TLMethod_account_requestSimBind tLMethod_account_requestSimBind) {
        this.d = runnable;
        this.e = tLObject;
        this.f = user;
        this.h = bundle;
        this.n = eVar;
        this.b = z;
        this.r = tL_error;
        this.c = i;
        this.s = tLMethod_account_requestSimBind;
    }
}
