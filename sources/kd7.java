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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kd7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        hg7 hg7Var = (hg7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (gg7 gg7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(gg7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                Locale locale = Locale.US;
                long j = gg7Var.a;
                long j2 = gg7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                hg7Var.p(e, true);
            }
        }
    }

    private final void b() {
        il ilVar = (il) this.b;
        Context context = (Context) this.c;
        jv2 jv2Var = (jv2) ilVar.b;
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
            jv2Var.i(i);
        } else {
            qz.i(context, jv2Var);
        }
    }

    private final void c() {
        xm7 xm7Var = (xm7) this.b;
        String str = (String) this.c;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("sms:+" + str));
        intent.putExtra("sms_body", md6.a0(null, null, 2131748758, "https://telegram.org/dl"));
        xm7Var.getContext().startActivity(intent);
    }

    private final void d() {
        eo7 eo7Var = (eo7) this.b;
        yh5 yh5Var = (yh5) this.c;
        eo7Var.getClass();
        pm.F2(yh5Var);
        if (eo7Var.F0 == yh5Var) {
            eo7Var.F0 = null;
        }
    }

    private final void e() {
        WeakReference weakReference = (WeakReference) this.b;
        int[] iArr = (int[]) this.c;
        eo7 eo7Var = (eo7) weakReference.get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || eo7Var == null) {
            return;
        }
        ao7 ao7Var = eo7Var.b[0];
        if (eo7Var.h) {
            return;
        }
        boolean z = ao7Var.E;
        ArrayList arrayList = ao7Var.a;
        if (z) {
            boolean z2 = ao7Var.t;
            if (z2 && ao7Var.y) {
                ao7Var.A = true;
                ao7Var.x = true;
                return;
            }
            if (!ao7Var.u) {
                ao7Var.B = z2;
                return;
            }
            eo7Var.B1();
            int size = arrayList.size() - 1;
            while (size >= 0 && (!(arrayList.get(size) instanceof n57) || !ao7Var.g.contains(eo7.M1(((n57) arrayList.get(size)).k)))) {
                size--;
            }
            HashSet hashSet = new HashSet();
            for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                if (arrayList.get(size2) instanceof n57) {
                    hashSet.add(eo7.N1(ao7Var, size2));
                } else {
                    arrayList.remove(size2);
                }
            }
            nja m0 = eo7Var.m0(0);
            if (m0 != null) {
                ArrayList arrayList2 = (ArrayList) m0.i;
                int i2 = 0;
                int i3 = 0;
                while (i2 < arrayList2.size()) {
                    fo7 fo7Var = (fo7) arrayList2.get(i2);
                    if (hashSet.contains(fo7Var.i)) {
                        int i4 = i2 - 1;
                        arrayList2.remove(i2);
                        fo7Var.i = null;
                        if (fo7Var.k || fo7Var.j) {
                            i2 = i4;
                        } else {
                            m0.c.add(i3, fo7Var);
                            i2 = i4;
                            i3++;
                        }
                    }
                    i2++;
                }
            }
            ao7Var.v = false;
            ao7Var.w = false;
            ao7Var.A = false;
            eo7Var.z0(0);
            eo7Var.h2(true);
            eo7Var.Q1(0);
            if (!ao7Var.t) {
                eo7Var.y1(0, false);
            } else {
                ao7Var.B = true;
                eo7Var.g2(ao7Var);
            }
        }
    }

    private final void f() {
        ((eo7) this.b).g1((zn7) this.c);
    }

    private final void g() {
        e eVar = (e) this.b;
        d41.b0(eVar).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void h() {
        ((m7g) this.b).V(ProfileActivity.m3(((w8d[]) this.c)[0].id));
    }

    /* JADX WARN: Code restructure failed: missing block: B:319:0x054f, code lost:
    
        if (r6 == null) goto L268;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04a3  */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r21v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v3, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v65 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [nlb, org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r8v25 */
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
        SQLiteCursor queryFinalized;
        rmb rmbVar;
        NativeByteBuffer byteBufferValue;
        byte b = 4;
        SQLiteCursor sQLiteCursor2 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        SQLiteCursor sQLiteCursor3 = null;
        ?? r6 = 0;
        int i3 = 2;
        int i4 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ld7 ld7Var = (ld7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ld7Var.c = false;
                ld7Var.d = true;
                if (tLObject instanceof afd) {
                    ld7Var.b.addAll(((afd) tLObject).ids);
                }
                jq7.f(ld7Var.a).k(jq7.b4, new Object[0]);
                return;
            case 1:
                hg7 hg7Var = (hg7) this.b;
                fe2 fe2Var = (fe2) this.c;
                try {
                    try {
                        try {
                            try {
                                ArrayList arrayList = new ArrayList();
                                ?? r15 = 0;
                                ?? queryFinalized2 = hg7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                                while (queryFinalized2.next()) {
                                    try {
                                        ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r15);
                                        if (byteBufferValue2 != 0) {
                                            job a = job.a(byteBufferValue2, byteBufferValue2.readInt32(r15), r15);
                                            byteBufferValue2.reuse();
                                            if (a instanceof lob) {
                                                arrayList.add((lob) a);
                                            }
                                        }
                                        r15 = 0;
                                    } catch (SQLiteException e) {
                                        e = e;
                                        sQLiteCursor2 = queryFinalized2;
                                        z = true;
                                        hg7Var.p(e, z);
                                        break;
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor2 = queryFinalized2;
                                        xc4.g(e, true);
                                        if (sQLiteCursor2 != null) {
                                            sQLiteCursor2.dispose();
                                        }
                                        pm.h3(new ht6(fe2Var, (byte) 12));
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
                                pm.h3(new kd7(fe2Var, arrayList, b));
                                return;
                            } catch (SQLiteException e3) {
                                e = e3;
                                sQLiteCursor2 = null;
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            z = true;
                            sQLiteCursor2 = null;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        sQLiteCursor2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor2 = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            case 2:
                ((bb7) this.b).a(((int[]) this.c)[0]);
                return;
            case 3:
                hg7 hg7Var2 = (hg7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = hg7Var2.j();
                        synchronized (hg7Var2.Y) {
                            if (hg7Var2.Z != sQLiteDatabase3) {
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
                ((fe2) this.b).a((ArrayList) this.c);
                return;
            case 5:
                hg7 hg7Var3 = (hg7) this.b;
                va vaVar = (va) this.c;
                try {
                    try {
                        hg7Var3.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i5 = 0;
                        i = 0;
                        while (i5 < i3) {
                            try {
                                String str = strArr[i5];
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                SQLiteCursor queryFinalized3 = hg7Var3.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i4]);
                                int i6 = i4;
                                while (queryFinalized3.next()) {
                                    try {
                                        NativeByteBuffer byteBufferValue3 = queryFinalized3.byteBufferValue(i3);
                                        if (byteBufferValue3 != null) {
                                            lgc lgcVar = new lgc();
                                            d4i.b(lgcVar, byteBufferValue3);
                                            byteBufferValue3.reuse();
                                            boolean z3 = lgcVar.voiceTranscriptionLocal;
                                            if (!z3) {
                                                try {
                                                    if (lgcVar.videoSpeechLanguage == null) {
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    sQLitePreparedStatement = r6;
                                                    z2 = true;
                                                    sQLiteCursor = queryFinalized3;
                                                    try {
                                                        hg7Var3.p(e, z2);
                                                        sQLiteDatabase2 = hg7Var3.b;
                                                        if (sQLiteDatabase2 != null) {
                                                        }
                                                        if (sQLiteCursor != null) {
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                        }
                                                        pm.h3(new ff7((Object) vaVar, i, (byte) 0));
                                                        return;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        sQLiteDatabase = hg7Var3.b;
                                                        if (sQLiteDatabase != null) {
                                                        }
                                                        if (sQLiteCursor != null) {
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    sQLitePreparedStatement = r6;
                                                    sQLiteCursor = queryFinalized3;
                                                    sQLiteDatabase = hg7Var3.b;
                                                    if (sQLiteDatabase != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                            if (lgcVar.videoSpeechLanguage != null) {
                                                lgcVar.videoSpeechLanguage = r6;
                                                if (!z3) {
                                                    int i7 = i4;
                                                    long intValue = queryFinalized3.intValue(i4);
                                                    i2 = i7;
                                                    long longValue = queryFinalized3.longValue(1);
                                                    long[] jArr = new long[2];
                                                    jArr[i2] = intValue;
                                                    jArr[1] = longValue;
                                                    arrayList2.add(jArr);
                                                    arrayList3.add(lgcVar);
                                                    r6 = 0;
                                                    i3 = 2;
                                                    i4 = i2;
                                                }
                                            }
                                            ?? r21 = i4;
                                            i6++;
                                            lgcVar.voiceTranscription = null;
                                            lgcVar.voiceTranscriptionWords = null;
                                            lgcVar.voiceTranscriptionLocal = r21;
                                            lgcVar.voiceTranscriptionOpen = r21;
                                            lgcVar.voiceTranscriptionFinal = r21;
                                            lgcVar.voiceTranscriptionId = 0L;
                                            long intValue2 = queryFinalized3.intValue(r21 == true ? 1 : 0);
                                            long longValue2 = queryFinalized3.longValue(1);
                                            long[] jArr2 = new long[2];
                                            jArr2[r21 == true ? 1 : 0] = intValue2;
                                            jArr2[1] = longValue2;
                                            arrayList2.add(jArr2);
                                            arrayList3.add(lgcVar);
                                            r6 = 0;
                                            i3 = 2;
                                            i4 = 0;
                                        }
                                        i2 = i4;
                                        r6 = 0;
                                        i3 = 2;
                                        i4 = i2;
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor = queryFinalized3;
                                        z2 = true;
                                        sQLitePreparedStatement = null;
                                        hg7Var3.p(e, z2);
                                        sQLiteDatabase2 = hg7Var3.b;
                                        if (sQLiteDatabase2 != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        pm.h3(new ff7((Object) vaVar, i, (byte) 0));
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        sQLiteCursor = queryFinalized3;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = hg7Var3.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                queryFinalized3.dispose();
                                SQLitePreparedStatement executeFast = hg7Var3.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                int i8 = 0;
                                while (i8 < arrayList2.size()) {
                                    try {
                                        try {
                                            executeFast.requery();
                                            NativeByteBuffer c = d4i.c((a9c) arrayList3.get(i8));
                                            if (c != null) {
                                                try {
                                                    executeFast.bindByteBuffer(1, c);
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    sQLitePreparedStatement = executeFast;
                                                    z2 = true;
                                                    sQLiteCursor = null;
                                                    hg7Var3.p(e, z2);
                                                    sQLiteDatabase2 = hg7Var3.b;
                                                    if (sQLiteDatabase2 != null) {
                                                        sQLiteDatabase2.commitTransaction();
                                                    }
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                        sQLitePreparedStatement.dispose();
                                                    }
                                                    pm.h3(new ff7((Object) vaVar, i, (byte) 0));
                                                    return;
                                                }
                                            } else {
                                                executeFast.bindNull(1);
                                            }
                                            String[] strArr2 = strArr;
                                            int i9 = i5;
                                            executeFast.bindInteger(2, (int) ((long[]) arrayList2.get(i8))[0]);
                                            int i10 = i8;
                                            executeFast.bindLong(3, ((long[]) arrayList2.get(i8))[1]);
                                            executeFast.step();
                                            if (c != null) {
                                                c.reuse();
                                            }
                                            i8 = i10 + 1;
                                            strArr = strArr2;
                                            i5 = i9;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            sQLitePreparedStatement = executeFast;
                                            sQLiteCursor = null;
                                            sQLiteDatabase = hg7Var3.b;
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
                                    } catch (Exception e9) {
                                        e = e9;
                                        sQLitePreparedStatement = executeFast;
                                        z2 = true;
                                    }
                                }
                                String[] strArr3 = strArr;
                                int i11 = i5;
                                executeFast.dispose();
                                if (str.equals("messages_v2")) {
                                    i = i6;
                                }
                                i3 = 2;
                                i5 = i11 + 1;
                                r6 = 0;
                                i4 = 0;
                                strArr = strArr3;
                            } catch (Exception e10) {
                                e = e10;
                                z2 = true;
                                sQLiteCursor = null;
                            }
                        }
                        hg7Var3.b.executeFast("DELETE FROM video_captions").stepThis().dispose();
                        SQLiteDatabase sQLiteDatabase4 = hg7Var3.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Exception e11) {
                        e = e11;
                        z2 = true;
                        sQLiteCursor = null;
                        i = 0;
                    }
                    pm.h3(new ff7((Object) vaVar, i, (byte) 0));
                    return;
                } catch (Throwable th8) {
                    th = th8;
                    sQLiteCursor = null;
                }
            case 6:
                hg7 hg7Var4 = (hg7) this.b;
                xnb xnbVar = (xnb) this.c;
                try {
                    try {
                        queryFinalized = hg7Var4.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + xnbVar.chat_id, new Object[0]);
                    } catch (Throwable th9) {
                        th = th9;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
                try {
                    if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        rmbVar = 0;
                    } else {
                        nlb TLdeserialize = nlb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                        TLdeserialize.online_count = queryFinalized.intValue(2);
                        TLdeserialize.inviterId = queryFinalized.longValue(3);
                        rmbVar = TLdeserialize;
                    }
                    queryFinalized.dispose();
                    if (rmbVar instanceof rmb) {
                        rmbVar.participants = xnbVar;
                        pm.h3(new cf7(hg7Var4, rmbVar, b2));
                        SQLitePreparedStatement executeFast2 = hg7Var4.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(rmbVar.getObjectSize());
                        rmbVar.serializeToStream(nativeByteBuffer);
                        executeFast2.bindLong(1, rmbVar.id);
                        executeFast2.bindByteBuffer(2, nativeByteBuffer);
                        executeFast2.bindInteger(3, rmbVar.pinned_msg_id);
                        executeFast2.bindInteger(4, rmbVar.online_count);
                        executeFast2.bindLong(5, rmbVar.inviterId);
                        executeFast2.bindInteger(6, rmbVar.invitesCount);
                        executeFast2.bindInteger(7, rmbVar.participants_count);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                    }
                } catch (Exception e13) {
                    e = e13;
                    sQLiteCursor3 = queryFinalized;
                    hg7Var4.p(e, true);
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
                ((hg7) this.b).getMessagesController().d4((p8d) this.c, false);
                return;
            case 8:
                ((rbf) this.b).a((ArrayList) this.c);
                return;
            case 9:
                xze xzeVar = (xze) this.b;
                kf7 kf7Var = (kf7) this.c;
                yze.a(xzeVar);
                kf7Var.run();
                return;
            case 10:
                hg7 hg7Var5 = (hg7) this.b;
                List<job> list = (List) this.c;
                try {
                    try {
                        try {
                            sQLitePreparedStatement3 = hg7Var5.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
                            for (job jobVar : list) {
                                if (jobVar instanceof lob) {
                                    lob lobVar = (lob) jobVar;
                                    sQLitePreparedStatement3.requery();
                                    sQLitePreparedStatement3.bindString(1, lobVar.gift.slug);
                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(lobVar.getObjectSize());
                                    lobVar.serializeToStream(nativeByteBuffer2);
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
                    } catch (Exception e14) {
                        xc4.g(e14, true);
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                            return;
                        }
                        return;
                    }
                } catch (SQLiteException e15) {
                    hg7Var5.p(e15, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                    sQLitePreparedStatement3.dispose();
                    return;
                }
            case 11:
                ((hg7) this.b).F((xc7) this.c);
                return;
            case 12:
                ((rt1) this.b).a(((int[]) this.c)[0]);
                return;
            case 13:
                ((j71) this.b).a((cg7) this.c);
                return;
            case 14:
                hg7 hg7Var6 = (hg7) this.b;
                String str2 = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = hg7Var6.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Throwable th12) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th12;
                    }
                } catch (Exception e16) {
                    hg7Var6.p(e16, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 15:
                hg7 hg7Var7 = (hg7) this.b;
                hs7 hs7Var = (hs7) this.c;
                long j2 = hs7Var.a;
                try {
                    hg7Var7.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast3 = hg7Var7.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : hs7Var.c.entrySet()) {
                        int intValue3 = ((Integer) entry.getKey()).intValue();
                        long longValue3 = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue4 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast3.requery();
                        executeFast3.bindLong(1, j2);
                        executeFast3.bindInteger(2, intValue3);
                        executeFast3.bindLong(3, longValue3);
                        String str3 = hs7Var.b;
                        if (str3 == null) {
                            str3 = "";
                            hs7Var.b = "";
                        }
                        executeFast3.bindString(4, str3);
                        executeFast3.bindInteger(5, hs7Var.d ? 1 : 0);
                        executeFast3.bindLong(6, longValue4);
                        executeFast3.step();
                    }
                    executeFast3.dispose();
                    return;
                } catch (Exception e17) {
                    hg7Var7.p(e17, true);
                    return;
                }
            case 16:
                a();
                return;
            case 17:
                ((ik7) this.b).d.d((kmf) this.c);
                return;
            case 18:
                jv2 jv2Var = (jv2) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new il(jv2Var, (byte) 10), intentFilter);
                return;
            case 19:
                b();
                return;
            case 20:
                ((m55) this.b).a((w8d) this.c);
                return;
            case 21:
                c();
                return;
            case 22:
                xm7 xm7Var = (xm7) this.b;
                w8d w8dVar = (w8d) this.c;
                xm7Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(w8dVar.id));
                    return;
                }
                return;
            case 23:
                d();
                return;
            case 24:
                ((eo7) this.b).m1((TLObject) this.c);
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
                m7g m7gVar = (m7g) this.b;
                ufb ufbVar = (ufb) this.c;
                m7gVar.n();
                i4h.r(((e) m7gVar.b).getContext(), Uri.parse(ufbVar.url), true, false);
                return;
        }
    }
}
