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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qq7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        WeakReference weakReference = (WeakReference) this.b;
        int[] iArr = (int[]) this.c;
        k08 k08Var = (k08) weakReference.get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || k08Var == null) {
            return;
        }
        g08 g08Var = k08Var.b[0];
        if (k08Var.h) {
            return;
        }
        boolean z = g08Var.E;
        ArrayList arrayList = g08Var.a;
        if (z) {
            boolean z2 = g08Var.t;
            if (z2 && g08Var.y) {
                g08Var.A = true;
                g08Var.x = true;
                return;
            }
            if (!g08Var.u) {
                g08Var.B = z2;
                return;
            }
            k08Var.B1();
            int size = arrayList.size() - 1;
            while (size >= 0 && (!(arrayList.get(size) instanceof hh7) || !g08Var.g.contains(k08.M1(((hh7) arrayList.get(size)).k)))) {
                size--;
            }
            HashSet hashSet = new HashSet();
            for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                if (arrayList.get(size2) instanceof hh7) {
                    hashSet.add(k08.N1(g08Var, size2));
                } else {
                    arrayList.remove(size2);
                }
            }
            m08 o0 = k08Var.o0(0);
            if (o0 != null) {
                ArrayList arrayList2 = o0.d;
                int i2 = 0;
                int i3 = 0;
                while (i2 < arrayList2.size()) {
                    l08 l08Var = (l08) arrayList2.get(i2);
                    if (hashSet.contains(l08Var.i)) {
                        int i4 = i2 - 1;
                        arrayList2.remove(i2);
                        l08Var.i = null;
                        if (l08Var.k || l08Var.j) {
                            i2 = i4;
                        } else {
                            o0.c.add(i3, l08Var);
                            i2 = i4;
                            i3++;
                        }
                    }
                    i2++;
                }
            }
            g08Var.v = false;
            g08Var.w = false;
            g08Var.A = false;
            k08Var.z0(0);
            k08Var.h2(true);
            k08Var.Q1(0);
            if (!g08Var.t) {
                k08Var.y1(0, false);
            } else {
                g08Var.B = true;
                k08Var.g2(g08Var);
            }
        }
    }

    private final void b() {
        ((k08) this.b).g1((f08) this.c);
    }

    private final void c() {
        e eVar = (e) this.b;
        w51.b0(eVar).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void d() {
        ((y08) this.b).a.presentFragment(qx1.ra(((TLRPC.User) this.c).id));
    }

    private final void e() {
        ((y08) this.b).a.presentFragment(ProfileActivity.m3(((TLRPC.User[]) this.c)[0].id));
    }

    private final void f() {
        f31.r(((y08) this.b).a.getParentActivity(), Uri.parse(((h0c) this.c).url), true, false);
    }

    private final void g() {
        ((jg5) this.b).a((TLRPC.User) this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05bb  */
    /* JADX WARN: Type inference failed for: r20v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r9v33 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        boolean z;
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        int i2;
        String str;
        int i3;
        String[] strArr;
        int i4;
        NativeByteBuffer c;
        String[] strArr2;
        int i5;
        int i6;
        int i7;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        int i8 = 7;
        ?? r7 = 0;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r7 = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r7 = null;
        SQLiteCursor sQLiteCursor2 = null;
        int i9 = 2;
        int i10 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                ms7 ms7Var = (ms7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = ms7Var.j();
                        synchronized (ms7Var.Y) {
                            if (ms7Var.Z != sQLiteDatabase3) {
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
            case 1:
                ((xi2) this.b).a((ArrayList) this.c);
                return;
            case 2:
                ms7 ms7Var2 = (ms7) this.b;
                va vaVar = (va) this.c;
                try {
                    try {
                        ms7Var2.b.beginTransaction();
                        String[] strArr3 = {"messages_v2", "messages_topics"};
                        int i11 = 0;
                        i = 0;
                        while (i11 < i9) {
                            try {
                                str = strArr3[i11];
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                SQLiteCursor queryFinalized2 = ms7Var2.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i10]);
                                i3 = i10;
                                while (queryFinalized2.next()) {
                                    try {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i9);
                                        if (byteBufferValue2 != null) {
                                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                            fg7.b(tL_message, byteBufferValue2);
                                            byteBufferValue2.reuse();
                                            boolean z2 = tL_message.voiceTranscriptionLocal;
                                            if (!z2) {
                                                try {
                                                    if (tL_message.videoSpeechLanguage == null) {
                                                    }
                                                } catch (Exception e) {
                                                    e = e;
                                                    sQLitePreparedStatement = r7;
                                                    z = true;
                                                    sQLiteCursor = queryFinalized2;
                                                    try {
                                                        ms7Var2.p(e, z);
                                                        sQLiteDatabase2 = ms7Var2.b;
                                                        if (sQLiteDatabase2 != null) {
                                                        }
                                                        if (sQLiteCursor != null) {
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                        }
                                                        an.h3(new jr7((Object) vaVar, i, (byte) 0));
                                                        return;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        sQLiteDatabase = ms7Var2.b;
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
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    sQLitePreparedStatement = r7;
                                                    sQLiteCursor = queryFinalized2;
                                                    sQLiteDatabase = ms7Var2.b;
                                                    if (sQLiteDatabase != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                            if (tL_message.videoSpeechLanguage != null) {
                                                tL_message.videoSpeechLanguage = r7;
                                                if (!z2) {
                                                    int i12 = i10;
                                                    long intValue = queryFinalized2.intValue(i10);
                                                    i7 = i12;
                                                    long longValue = queryFinalized2.longValue(1);
                                                    long[] jArr = new long[2];
                                                    jArr[i7] = intValue;
                                                    jArr[1] = longValue;
                                                    arrayList.add(jArr);
                                                    arrayList2.add(tL_message);
                                                    r7 = 0;
                                                    i9 = 2;
                                                    i10 = i7;
                                                }
                                            }
                                            ?? r20 = i10;
                                            i3++;
                                            tL_message.voiceTranscription = null;
                                            tL_message.voiceTranscriptionWords = null;
                                            tL_message.voiceTranscriptionLocal = r20;
                                            tL_message.voiceTranscriptionOpen = r20;
                                            tL_message.voiceTranscriptionFinal = r20;
                                            tL_message.voiceTranscriptionId = 0L;
                                            long intValue2 = queryFinalized2.intValue(r20 == true ? 1 : 0);
                                            long longValue2 = queryFinalized2.longValue(1);
                                            long[] jArr2 = new long[2];
                                            jArr2[r20 == true ? 1 : 0] = intValue2;
                                            jArr2[1] = longValue2;
                                            arrayList.add(jArr2);
                                            arrayList2.add(tL_message);
                                            r7 = 0;
                                            i9 = 2;
                                            i10 = 0;
                                        }
                                        i7 = i10;
                                        r7 = 0;
                                        i9 = 2;
                                        i10 = i7;
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor = queryFinalized2;
                                        z = true;
                                        sQLitePreparedStatement = null;
                                        ms7Var2.p(e, z);
                                        sQLiteDatabase2 = ms7Var2.b;
                                        if (sQLiteDatabase2 != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        an.h3(new jr7((Object) vaVar, i, (byte) 0));
                                        return;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        sQLiteCursor = queryFinalized2;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = ms7Var2.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                queryFinalized2.dispose();
                                SQLitePreparedStatement executeFast = ms7Var2.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                int i13 = 0;
                                while (i13 < arrayList.size()) {
                                    try {
                                        try {
                                            executeFast.requery();
                                            c = fg7.c((TLRPC.Message) arrayList2.get(i13));
                                            if (c != null) {
                                                try {
                                                    executeFast.bindByteBuffer(1, c);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    sQLitePreparedStatement = executeFast;
                                                    z = true;
                                                    sQLiteCursor = null;
                                                    ms7Var2.p(e, z);
                                                    sQLiteDatabase2 = ms7Var2.b;
                                                    if (sQLiteDatabase2 != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    an.h3(new jr7((Object) vaVar, i, (byte) 0));
                                                    return;
                                                }
                                            } else {
                                                executeFast.bindNull(1);
                                            }
                                            strArr2 = strArr3;
                                            i5 = i11;
                                            executeFast.bindInteger(2, (int) ((long[]) arrayList.get(i13))[0]);
                                            i6 = i;
                                        } catch (Exception e4) {
                                            e = e4;
                                            sQLitePreparedStatement = executeFast;
                                        }
                                        try {
                                            executeFast.bindLong(3, ((long[]) arrayList.get(i13))[1]);
                                            executeFast.step();
                                            if (c != null) {
                                                c.reuse();
                                            }
                                            i13++;
                                            strArr3 = strArr2;
                                            i11 = i5;
                                            i = i6;
                                        } catch (Exception e5) {
                                            e = e5;
                                            sQLitePreparedStatement = executeFast;
                                            i = i6;
                                            z = true;
                                            sQLiteCursor = null;
                                            ms7Var2.p(e, z);
                                            sQLiteDatabase2 = ms7Var2.b;
                                            if (sQLiteDatabase2 != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            an.h3(new jr7((Object) vaVar, i, (byte) 0));
                                            return;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        sQLiteDatabase = ms7Var2.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                strArr = strArr3;
                                i4 = i11;
                                i2 = i;
                                executeFast.dispose();
                            } catch (Exception e6) {
                                e = e6;
                                z = true;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                ms7Var2.p(e, z);
                                sQLiteDatabase2 = ms7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                an.h3(new jr7((Object) vaVar, i, (byte) 0));
                                return;
                            }
                            try {
                                i = str.equals("messages_v2") ? i3 : i2;
                                i11 = i4 + 1;
                                r7 = 0;
                                i9 = 2;
                                i10 = 0;
                                strArr3 = strArr;
                            } catch (Exception e7) {
                                e = e7;
                                i = i2;
                                z = true;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                ms7Var2.p(e, z);
                                sQLiteDatabase2 = ms7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                an.h3(new jr7((Object) vaVar, i, (byte) 0));
                                return;
                            }
                        }
                        i2 = i;
                        ms7Var2.b.executeFast("DELETE FROM video_captions").stepThis().dispose();
                        SQLiteDatabase sQLiteDatabase4 = ms7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                        i = i2;
                    } catch (Exception e8) {
                        e = e8;
                        z = true;
                        i = 0;
                    }
                    an.h3(new jr7((Object) vaVar, i, (byte) 0));
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteCursor = null;
                }
            case 3:
                ms7 ms7Var3 = (ms7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = ms7Var3.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
                    } catch (Exception e9) {
                        e = e9;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
                try {
                    if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_chatFull = 0;
                    } else {
                        TLRPC.ChatFull TLdeserialize = TLRPC.ChatFull.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                        TLdeserialize.online_count = queryFinalized.intValue(2);
                        TLdeserialize.inviterId = queryFinalized.longValue(3);
                        tL_chatFull = TLdeserialize;
                    }
                    queryFinalized.dispose();
                    if (tL_chatFull instanceof TLRPC.TL_chatFull) {
                        tL_chatFull.participants = chatParticipants;
                        an.h3(new hr7(ms7Var3, tL_chatFull, b));
                        SQLitePreparedStatement executeFast2 = ms7Var3.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_chatFull.getObjectSize());
                        tL_chatFull.serializeToStream(nativeByteBuffer);
                        executeFast2.bindLong(1, tL_chatFull.id);
                        executeFast2.bindByteBuffer(2, nativeByteBuffer);
                        executeFast2.bindInteger(3, tL_chatFull.pinned_msg_id);
                        executeFast2.bindInteger(4, tL_chatFull.online_count);
                        executeFast2.bindLong(5, tL_chatFull.inviterId);
                        executeFast2.bindInteger(6, tL_chatFull.invitesCount);
                        executeFast2.bindInteger(7, tL_chatFull.participants_count);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    e = e10;
                    sQLiteCursor2 = queryFinalized;
                    ms7Var3.p(e, true);
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor2 = queryFinalized;
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
                    }
                    throw th;
                }
            case 4:
                ((ms7) this.b).getMessagesController().f4((TLRPC.TL_updates) this.c, false);
                return;
            case 5:
                ((n7e) this.b).a((ArrayList) this.c);
                return;
            case 6:
                gvd gvdVar = (gvd) this.b;
                or7 or7Var = (or7) this.c;
                hvd.a(gvdVar);
                or7Var.run();
                return;
            case 7:
                ((ms7) this.b).E((cp7) this.c);
                return;
            case 8:
                ms7 ms7Var4 = (ms7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement3 = ms7Var4.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
                        for (TLRPC.ChatTheme chatTheme : list) {
                            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                                TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindString(1, tL_chatThemeUniqueGift.gift.slug);
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_chatThemeUniqueGift.getObjectSize());
                                tL_chatThemeUniqueGift.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement3.bindByteBuffer(2, nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                sQLitePreparedStatement3.step();
                            }
                        }
                        sQLitePreparedStatement3.dispose();
                        return;
                    } catch (Throwable th8) {
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        throw th8;
                    }
                } catch (SQLiteException e11) {
                    ms7Var4.p(e11, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                    sQLitePreparedStatement3.dispose();
                    return;
                } catch (Exception e12) {
                    lk4.g(e12, true);
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                        return;
                    }
                    return;
                }
            case 9:
                ((mw1) this.b).a(((int[]) this.c)[0]);
                return;
            case 10:
                ((e91) this.b).a((hs7) this.c);
                return;
            case 11:
                ms7 ms7Var5 = (ms7) this.b;
                String str2 = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = ms7Var5.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Exception e13) {
                        ms7Var5.p(e13, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Throwable th9) {
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th9;
                }
            case 12:
                ms7 ms7Var6 = (ms7) this.b;
                n48 n48Var = (n48) this.c;
                long j2 = n48Var.a;
                try {
                    ms7Var6.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast3 = ms7Var6.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : n48Var.c.entrySet()) {
                        int intValue3 = ((Integer) entry.getKey()).intValue();
                        long longValue3 = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue4 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast3.requery();
                        executeFast3.bindLong(1, j2);
                        executeFast3.bindInteger(2, intValue3);
                        executeFast3.bindLong(3, longValue3);
                        String str3 = n48Var.b;
                        if (str3 == null) {
                            str3 = "";
                            n48Var.b = "";
                        }
                        executeFast3.bindString(4, str3);
                        executeFast3.bindInteger(5, n48Var.d ? 1 : 0);
                        executeFast3.bindLong(6, longValue4);
                        executeFast3.step();
                    }
                    executeFast3.dispose();
                    return;
                } catch (Exception e14) {
                    ms7Var6.p(e14, true);
                    return;
                }
            case 13:
                ms7 ms7Var7 = (ms7) this.b;
                HashMap hashMap = (HashMap) this.c;
                for (ls7 ls7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(ls7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase5 = ms7Var7.b;
                        Locale locale = Locale.US;
                        long j3 = ls7Var.a;
                        long j4 = ls7Var.b;
                        sQLiteDatabase5.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j3 + " AND topic_id = " + j4 + "), " + num + ") WHERE did = " + j3 + " AND topic_id = " + j4).stepThis().dispose();
                    } catch (SQLiteException e15) {
                        ms7Var7.p(e15, true);
                    }
                }
                return;
            case 14:
                ((nw7) this.b).d.c((lie) this.c);
                return;
            case 15:
                n03 n03Var = (n03) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new tl(n03Var, (byte) 10), intentFilter);
                return;
            case 16:
                tl tlVar = (tl) this.b;
                Context context2 = (Context) this.c;
                n03 n03Var2 = (n03) tlVar.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            if (type != 9) {
                                                i8 = 8;
                                            }
                                        }
                                        i8 = 5;
                                    }
                                }
                                i8 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i8 = 3;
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
                                    i8 = 4;
                                    break;
                                case 13:
                                    i8 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i8 = 6;
                                    break;
                                case 18:
                                    i8 = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i8 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i8 = 1;
                        }
                    } catch (SecurityException unused3) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i8 != 5) {
                        n03Var2.i(i8);
                        return;
                    } else {
                        k00.i(context2, n03Var2);
                        return;
                    }
                }
                i8 = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                n03Var2.i(i8);
                return;
            case 17:
                dz7 dz7Var = (dz7) this.b;
                String str4 = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str4));
                intent.putExtra("sms_body", oo6.a0(null, null, 2131748758, "https://telegram.org/dl"));
                dz7Var.getContext().startActivity(intent);
                return;
            case 18:
                dz7 dz7Var2 = (dz7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                dz7Var2.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(user.id));
                    return;
                }
                return;
            case 19:
                ((de5) this.b).a((TLRPC.User) this.c);
                return;
            case 20:
                k08 k08Var = (k08) this.b;
                ls5 ls5Var = (ls5) this.c;
                k08Var.getClass();
                an.F2(ls5Var);
                if (k08Var.F0 == ls5Var) {
                    k08Var.F0 = null;
                    return;
                }
                return;
            case 21:
                ((k08) this.b).m1((TLObject) this.c);
                return;
            case 22:
                a();
                return;
            case 23:
                b();
                return;
            case 24:
                c();
                return;
            case 25:
                d();
                return;
            case 26:
                e();
                return;
            case 27:
                f();
                return;
            case 28:
                g();
                return;
            default:
                ((bx0) this.b).a((String) this.c);
                return;
        }
    }
}
