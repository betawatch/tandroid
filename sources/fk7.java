// default package

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fk7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        cn7 cn7Var = (cn7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (bn7 bn7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(bn7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                Locale locale = Locale.US;
                long j = bn7Var.a;
                long j2 = bn7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                cn7Var.p(e, true);
            }
        }
    }

    private final void b() {
        gl glVar = (gl) this.b;
        Context context = (Context) this.c;
        wx2 wx2Var = (wx2) glVar.b;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    int type = activeNetworkInfo.getType();
                    if (type != 0) {
                        if (type != 1) {
                            if (type != 4 && type != 5) {
                                if (type != 6) {
                                    i = type != 9 ? 8 : 7;
                                }
                                i = 5;
                            }
                        }
                        i = 2;
                    }
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                            i = 3;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            i = 4;
                            break;
                        case 13:
                            i = 5;
                            break;
                        case 16:
                        case 19:
                        default:
                            i = 6;
                            break;
                        case 18:
                            i = 2;
                            break;
                        case 20:
                            if (Build.VERSION.SDK_INT >= 29) {
                                i = 9;
                                break;
                            }
                            break;
                    }
                } else {
                    i = 1;
                }
            } catch (SecurityException unused) {
            }
        }
        if (Build.VERSION.SDK_INT < 31 || i != 5) {
            wx2Var.i(i);
        } else {
            vz.i(context, wx2Var);
        }
    }

    private final void c() {
        qt7 qt7Var = (qt7) this.b;
        String str = (String) this.c;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("sms:+" + str));
        intent.putExtra("sms_body", fj6.a0(null, null, 2131748758, "https://telegram.org/dl"));
        qt7Var.getContext().startActivity(intent);
    }

    private final void d() {
        ((xu7) this.b).m1((TLObject) this.c);
    }

    private final void e() {
        WeakReference weakReference = (WeakReference) this.b;
        int[] iArr = (int[]) this.c;
        xu7 xu7Var = (xu7) weakReference.get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || xu7Var == null) {
            return;
        }
        tu7 tu7Var = xu7Var.b[0];
        if (xu7Var.h) {
            return;
        }
        boolean z = tu7Var.E;
        ArrayList arrayList = tu7Var.a;
        if (z) {
            boolean z2 = tu7Var.t;
            if (z2 && tu7Var.y) {
                tu7Var.A = true;
                tu7Var.x = true;
                return;
            }
            if (!tu7Var.u) {
                tu7Var.B = z2;
                return;
            }
            xu7Var.B1();
            int size = arrayList.size() - 1;
            while (size >= 0 && (!(arrayList.get(size) instanceof dc7) || !tu7Var.g.contains(xu7.M1(((dc7) arrayList.get(size)).k)))) {
                size--;
            }
            HashSet hashSet = new HashSet();
            for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                if (arrayList.get(size2) instanceof dc7) {
                    hashSet.add(xu7.N1(tu7Var, size2));
                } else {
                    arrayList.remove(size2);
                }
            }
            zu7 o0 = xu7Var.o0(0);
            if (o0 != null) {
                ArrayList arrayList2 = o0.d;
                int i2 = 0;
                int i3 = 0;
                while (i2 < arrayList2.size()) {
                    yu7 yu7Var = (yu7) arrayList2.get(i2);
                    if (hashSet.contains(yu7Var.i)) {
                        int i4 = i2 - 1;
                        arrayList2.remove(i2);
                        yu7Var.i = null;
                        if (yu7Var.k || yu7Var.j) {
                            i2 = i4;
                        } else {
                            o0.c.add(i3, yu7Var);
                            i2 = i4;
                            i3++;
                        }
                    }
                    i2++;
                }
            }
            tu7Var.v = false;
            tu7Var.w = false;
            tu7Var.A = false;
            xu7Var.z0(0);
            xu7Var.h2(true);
            xu7Var.Q1(0);
            if (!tu7Var.t) {
                xu7Var.y1(0, false);
            } else {
                tu7Var.B = true;
                xu7Var.g2(tu7Var);
            }
        }
    }

    private final void f() {
        ((xu7) this.b).g1((su7) this.c);
    }

    private final void g() {
        e eVar = (e) this.b;
        v41.b0(eVar).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void h() {
        ov7 ov7Var = (ov7) this.b;
        msb msbVar = (msb) this.c;
        ov7Var.a();
        f21.r(ov7Var.a.getContext(), Uri.parse(msbVar.url), true, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:339:0x055e, code lost:
    
        if (r7 == null) goto L285;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04b2  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r19v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v1, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v3, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v24, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v63 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [dxb, org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r9v15 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        SQLiteCursor sQLiteCursor;
        boolean z2;
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        int i2;
        int i3;
        int i4;
        ?? r19;
        int i5;
        SQLiteCursor queryFinalized;
        yxb yxbVar;
        NativeByteBuffer byteBufferValue;
        byte b = 4;
        int i6 = 2;
        SQLiteCursor sQLiteCursor2 = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r7 = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        SQLiteCursor sQLiteCursor3 = null;
        ?? r7 = 0;
        byte b2 = 1;
        int i7 = 0;
        switch (this.a) {
            case 0:
                gk7 gk7Var = (gk7) this.b;
                TLObject tLObject = (TLObject) this.c;
                gk7Var.c = false;
                gk7Var.d = true;
                if (tLObject instanceof v6d) {
                    gk7Var.b.addAll(((v6d) tLObject).ids);
                }
                ex7.f(gk7Var.a).k(ex7.b4, new Object[0]);
                return;
            case 1:
                cn7 cn7Var = (cn7) this.b;
                ng2 ng2Var = (ng2) this.c;
                try {
                    try {
                        try {
                            try {
                                ArrayList arrayList = new ArrayList();
                                ?? r15 = 0;
                                ?? queryFinalized2 = cn7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                                while (queryFinalized2.next()) {
                                    try {
                                        ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r15);
                                        if (byteBufferValue2 != 0) {
                                            czb a = czb.a(byteBufferValue2, byteBufferValue2.readInt32(r15), r15);
                                            byteBufferValue2.reuse();
                                            if (a instanceof ezb) {
                                                arrayList.add((ezb) a);
                                            }
                                        }
                                        r15 = 0;
                                    } catch (SQLiteException e) {
                                        e = e;
                                        sQLiteCursor2 = queryFinalized2;
                                        z = true;
                                        cn7Var.p(e, z);
                                        break;
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor2 = queryFinalized2;
                                        ug4.g(e, true);
                                        if (sQLiteCursor2 != null) {
                                            sQLiteCursor2.dispose();
                                        }
                                        nm.h3(new yv6(ng2Var, (byte) 16));
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        sQLiteCursor2 = queryFinalized2;
                                        if (sQLiteCursor2 != null) {
                                            sQLiteCursor2.dispose();
                                        }
                                        throw th;
                                    }
                                }
                                queryFinalized2.dispose();
                                nm.h3(new fk7(ng2Var, arrayList, b));
                                return;
                            } catch (SQLiteException e3) {
                                e = e3;
                                sQLiteCursor2 = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        z = true;
                        sQLiteCursor2 = null;
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLiteCursor2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor2 = null;
                }
            case 2:
                ((th7) this.b).a(((int[]) this.c)[0]);
                return;
            case 3:
                cn7 cn7Var2 = (cn7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = cn7Var2.j();
                        synchronized (cn7Var2.Y) {
                            if (cn7Var2.Z != sQLiteDatabase3) {
                                return;
                            }
                            if (!j) {
                                try {
                                    sQLiteDatabase3.interrupt();
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    } catch (InterruptedException unused2) {
                        return;
                    }
                }
            case 4:
                ((ng2) this.b).a((ArrayList) this.c);
                return;
            case 5:
                cn7 cn7Var3 = (cn7) this.b;
                ta taVar = (ta) this.c;
                try {
                    try {
                        cn7Var3.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i8 = 0;
                        i = 0;
                        while (i8 < i6) {
                            try {
                                String str = strArr[i8];
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                SQLiteCursor queryFinalized3 = cn7Var3.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i7]);
                                int i9 = i7;
                                while (queryFinalized3.next()) {
                                    try {
                                        try {
                                            NativeByteBuffer byteBufferValue3 = queryFinalized3.byteBufferValue(i6);
                                            if (byteBufferValue3 != null) {
                                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                                bb7.b(tL_message, byteBufferValue3);
                                                byteBufferValue3.reuse();
                                                boolean z3 = tL_message.voiceTranscriptionLocal;
                                                if (!z3) {
                                                    try {
                                                        try {
                                                            if (tL_message.videoSpeechLanguage == null) {
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            sQLitePreparedStatement = r7;
                                                            sQLiteCursor = queryFinalized3;
                                                            sQLiteDatabase = cn7Var3.b;
                                                            if (sQLiteDatabase != null) {
                                                            }
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            if (sQLitePreparedStatement != null) {
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        sQLitePreparedStatement = r7;
                                                        z2 = true;
                                                        sQLiteCursor = queryFinalized3;
                                                        try {
                                                            cn7Var3.p(e, z2);
                                                            sQLiteDatabase2 = cn7Var3.b;
                                                            if (sQLiteDatabase2 != null) {
                                                            }
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            if (sQLitePreparedStatement != null) {
                                                            }
                                                            nm.h3(new yl7((Object) taVar, i, (byte) 0));
                                                            return;
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            sQLiteDatabase = cn7Var3.b;
                                                            if (sQLiteDatabase != null) {
                                                                sQLiteDatabase.commitTransaction();
                                                            }
                                                            if (sQLiteCursor != null) {
                                                                sQLiteCursor.dispose();
                                                            }
                                                            if (sQLitePreparedStatement != null) {
                                                                sQLitePreparedStatement.dispose();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                try {
                                                    if (tL_message.videoSpeechLanguage != null) {
                                                        tL_message.videoSpeechLanguage = r7;
                                                        if (!z3) {
                                                            int i10 = i7;
                                                            i4 = i;
                                                            long intValue = queryFinalized3.intValue(i7);
                                                            try {
                                                                long longValue = queryFinalized3.longValue(1);
                                                                i3 = i10;
                                                                long[] jArr = new long[2];
                                                                jArr[i3] = intValue;
                                                                jArr[1] = longValue;
                                                                arrayList2.add(jArr);
                                                                arrayList3.add(tL_message);
                                                                i = i4;
                                                                i7 = i3;
                                                                i6 = 2;
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                i = i4;
                                                                sQLitePreparedStatement = r7;
                                                                z2 = true;
                                                                sQLiteCursor = queryFinalized3;
                                                                cn7Var3.p(e, z2);
                                                                sQLiteDatabase2 = cn7Var3.b;
                                                                if (sQLiteDatabase2 != null) {
                                                                }
                                                                if (sQLiteCursor != null) {
                                                                }
                                                                if (sQLitePreparedStatement != null) {
                                                                }
                                                                nm.h3(new yl7((Object) taVar, i, (byte) 0));
                                                                return;
                                                            }
                                                        }
                                                    }
                                                    tL_message.voiceTranscription = r7;
                                                    tL_message.voiceTranscriptionWords = r7;
                                                    tL_message.voiceTranscriptionLocal = r19;
                                                    tL_message.voiceTranscriptionOpen = r19;
                                                    tL_message.voiceTranscriptionFinal = r19;
                                                    tL_message.voiceTranscriptionId = 0L;
                                                    long intValue2 = queryFinalized3.intValue(r19 == true ? 1 : 0);
                                                    long longValue2 = queryFinalized3.longValue(1);
                                                    long[] jArr2 = new long[2];
                                                    jArr2[r19 == true ? 1 : 0] = intValue2;
                                                    jArr2[1] = longValue2;
                                                    arrayList2.add(jArr2);
                                                    arrayList3.add(tL_message);
                                                    i6 = 2;
                                                    i = i5;
                                                    r7 = 0;
                                                    i7 = 0;
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    i = i5;
                                                    sQLiteCursor = queryFinalized3;
                                                    z2 = true;
                                                    sQLitePreparedStatement = null;
                                                    cn7Var3.p(e, z2);
                                                    sQLiteDatabase2 = cn7Var3.b;
                                                    if (sQLiteDatabase2 != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    nm.h3(new yl7((Object) taVar, i, (byte) 0));
                                                    return;
                                                }
                                                r19 = i7;
                                                i5 = i;
                                                i9++;
                                            }
                                            i3 = i7;
                                            i4 = i;
                                            i = i4;
                                            i7 = i3;
                                            i6 = 2;
                                        } catch (Exception e9) {
                                            e = e9;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        sQLiteCursor = queryFinalized3;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = cn7Var3.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                i2 = i;
                                queryFinalized3.dispose();
                                try {
                                    SQLitePreparedStatement executeFast = cn7Var3.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                    for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                                        try {
                                            try {
                                                executeFast.requery();
                                                NativeByteBuffer c = bb7.c((TLRPC.Message) arrayList3.get(i11));
                                                if (c != null) {
                                                    z2 = true;
                                                    try {
                                                        executeFast.bindByteBuffer(1, c);
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        i = i2;
                                                        sQLitePreparedStatement = executeFast;
                                                        sQLiteCursor = null;
                                                        cn7Var3.p(e, z2);
                                                        sQLiteDatabase2 = cn7Var3.b;
                                                        if (sQLiteDatabase2 != null) {
                                                        }
                                                        if (sQLiteCursor != null) {
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                        }
                                                        nm.h3(new yl7((Object) taVar, i, (byte) 0));
                                                        return;
                                                    }
                                                } else {
                                                    executeFast.bindNull(1);
                                                }
                                                executeFast.bindInteger(2, (int) ((long[]) arrayList2.get(i11))[0]);
                                                executeFast.bindLong(3, ((long[]) arrayList2.get(i11))[1]);
                                                executeFast.step();
                                                if (c != null) {
                                                    c.reuse();
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                sQLitePreparedStatement = executeFast;
                                                sQLiteCursor = null;
                                                sQLiteDatabase = cn7Var3.b;
                                                if (sQLiteDatabase != null) {
                                                }
                                                if (sQLiteCursor != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e11) {
                                            e = e11;
                                            i = i2;
                                            sQLitePreparedStatement = executeFast;
                                            sQLiteCursor = null;
                                            z2 = true;
                                        }
                                    }
                                    executeFast.dispose();
                                    i = str.equals("messages_v2") ? i9 : i2;
                                    i8++;
                                    i6 = 2;
                                    r7 = 0;
                                    i7 = 0;
                                } catch (Exception e12) {
                                    e = e12;
                                    i = i2;
                                    sQLiteCursor = null;
                                    z2 = true;
                                    sQLitePreparedStatement = null;
                                    cn7Var3.p(e, z2);
                                    sQLiteDatabase2 = cn7Var3.b;
                                    if (sQLiteDatabase2 != null) {
                                        sQLiteDatabase2.commitTransaction();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    nm.h3(new yl7((Object) taVar, i, (byte) 0));
                                    return;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                sQLiteCursor = null;
                                z2 = true;
                                sQLitePreparedStatement = null;
                                cn7Var3.p(e, z2);
                                sQLiteDatabase2 = cn7Var3.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                nm.h3(new yl7((Object) taVar, i, (byte) 0));
                                return;
                            }
                        }
                        i2 = i;
                        cn7Var3.b.executeFast("DELETE FROM video_captions").stepThis().dispose();
                        SQLiteDatabase sQLiteDatabase4 = cn7Var3.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                        i = i2;
                    } catch (Throwable th8) {
                        th = th8;
                        sQLiteCursor = null;
                    }
                } catch (Exception e14) {
                    e = e14;
                    sQLiteCursor = null;
                    z2 = true;
                    i = 0;
                }
                nm.h3(new yl7((Object) taVar, i, (byte) 0));
                return;
            case 6:
                cn7 cn7Var4 = (cn7) this.b;
                tyb tybVar = (tyb) this.c;
                try {
                    try {
                        queryFinalized = cn7Var4.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + tybVar.chat_id, new Object[0]);
                    } catch (Throwable th9) {
                        th = th9;
                    }
                } catch (Exception e15) {
                    e = e15;
                }
                try {
                    if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        yxbVar = 0;
                    } else {
                        dxb TLdeserialize = dxb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                        TLdeserialize.online_count = queryFinalized.intValue(2);
                        TLdeserialize.inviterId = queryFinalized.longValue(3);
                        yxbVar = TLdeserialize;
                    }
                    queryFinalized.dispose();
                    if (yxbVar instanceof yxb) {
                        yxbVar.participants = tybVar;
                        nm.h3(new wl7(cn7Var4, yxbVar, b2));
                        SQLitePreparedStatement executeFast2 = cn7Var4.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(yxbVar.getObjectSize());
                        yxbVar.serializeToStream(nativeByteBuffer);
                        executeFast2.bindLong(1, yxbVar.id);
                        executeFast2.bindByteBuffer(2, nativeByteBuffer);
                        executeFast2.bindInteger(3, yxbVar.pinned_msg_id);
                        executeFast2.bindInteger(4, yxbVar.online_count);
                        executeFast2.bindLong(5, yxbVar.inviterId);
                        executeFast2.bindInteger(6, yxbVar.invitesCount);
                        executeFast2.bindInteger(7, yxbVar.participants_count);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                    }
                } catch (Exception e16) {
                    e = e16;
                    sQLiteCursor3 = queryFinalized;
                    cn7Var4.p(e, true);
                    if (sQLiteCursor3 != null) {
                        sQLiteCursor3.dispose();
                    }
                    return;
                } catch (Throwable th10) {
                    th = th10;
                    sQLiteCursor3 = queryFinalized;
                    if (sQLiteCursor3 != null) {
                        sQLiteCursor3.dispose();
                    }
                    throw th;
                }
                return;
            case 7:
                ((cn7) this.b).getMessagesController().d4((d2d) this.c, false);
                return;
            case 8:
                ((i3f) this.b).a((ArrayList) this.c);
                return;
            case 9:
                wqe wqeVar = (wqe) this.b;
                em7 em7Var = (em7) this.c;
                xqe.a(wqeVar);
                em7Var.run();
                return;
            case 10:
                ((cn7) this.b).F((sj7) this.c);
                return;
            case 11:
                cn7 cn7Var5 = (cn7) this.b;
                List<czb> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement3 = cn7Var5.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
                        for (czb czbVar : list) {
                            if (czbVar instanceof ezb) {
                                ezb ezbVar = (ezb) czbVar;
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindString(1, ezbVar.gift.slug);
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(ezbVar.getObjectSize());
                                ezbVar.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement3.bindByteBuffer(2, nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                sQLitePreparedStatement3.step();
                            }
                        }
                        sQLitePreparedStatement3.dispose();
                        return;
                    } catch (Throwable th11) {
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        throw th11;
                    }
                } catch (SQLiteException e17) {
                    cn7Var5.p(e17, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                    sQLitePreparedStatement3.dispose();
                    return;
                } catch (Exception e18) {
                    ug4.g(e18, true);
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                        return;
                    }
                    return;
                }
            case 12:
                ((av1) this.b).a(((int[]) this.c)[0]);
                return;
            case 13:
                ((b81) this.b).a((xm7) this.c);
                return;
            case 14:
                cn7 cn7Var6 = (cn7) this.b;
                String str2 = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = cn7Var6.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Throwable th12) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th12;
                    }
                } catch (Exception e19) {
                    cn7Var6.p(e19, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 15:
                cn7 cn7Var7 = (cn7) this.b;
                cz7 cz7Var = (cz7) this.c;
                long j2 = cz7Var.a;
                try {
                    cn7Var7.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast3 = cn7Var7.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : cz7Var.c.entrySet()) {
                        int intValue3 = ((Integer) entry.getKey()).intValue();
                        long longValue3 = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue4 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast3.requery();
                        executeFast3.bindLong(1, j2);
                        executeFast3.bindInteger(2, intValue3);
                        executeFast3.bindLong(3, longValue3);
                        String str3 = cz7Var.b;
                        if (str3 == null) {
                            str3 = "";
                            cz7Var.b = "";
                        }
                        executeFast3.bindString(4, str3);
                        executeFast3.bindInteger(5, cz7Var.d ? 1 : 0);
                        executeFast3.bindLong(6, longValue4);
                        executeFast3.step();
                    }
                    executeFast3.dispose();
                    return;
                } catch (Exception e20) {
                    cn7Var7.p(e20, true);
                    return;
                }
            case 16:
                a();
                return;
            case 17:
                ((cr7) this.b).d.d((hef) this.c);
                return;
            case 18:
                wx2 wx2Var = (wx2) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new gl(wx2Var, (byte) 10), intentFilter);
                return;
            case 19:
                b();
                return;
            case 20:
                ((ca5) this.b).a((k2d) this.c);
                return;
            case 21:
                c();
                return;
            case 22:
                qt7 qt7Var = (qt7) this.b;
                k2d k2dVar = (k2d) this.c;
                qt7Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(k2dVar.id));
                    return;
                }
                return;
            case 23:
                xu7 xu7Var = (xu7) this.b;
                an5 an5Var = (an5) this.c;
                xu7Var.getClass();
                nm.F2(an5Var);
                if (xu7Var.F0 == an5Var) {
                    xu7Var.F0 = null;
                    return;
                }
                return;
            case 24:
                d();
                return;
            case 25:
                e();
                return;
            case 26:
                f();
                return;
            case 27:
                g();
                return;
            case 28:
                h();
                return;
            default:
                ((ov7) this.b).k(ProfileActivity.m3(((k2d[]) this.c)[0].id));
                return;
        }
    }
}
