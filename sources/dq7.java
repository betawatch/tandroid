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
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dq7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        ((pz7) this.b).o1((TLObject) this.c);
    }

    private final void b() {
        ((pz7) this.b).j1((kz7) this.c);
    }

    private final void c() {
        e eVar = (e) this.b;
        d51.b0(eVar).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void d() {
        ((e08) this.b).a.presentFragment(zw1.ka(((TLRPC.User) this.c).id));
    }

    private final void e() {
        ((e08) this.b).a.presentFragment(ProfileActivity.i3(((TLRPC.User[]) this.c)[0].id));
    }

    private final void f() {
        l21.r(((e08) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
    }

    private final void g() {
        ((kf5) this.b).a((TLRPC.User) this.c);
    }

    private final void h() {
        ((hw0) this.b).a((String) this.c);
    }

    private final void i() {
        t08 t08Var = (t08) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        try {
            SerializedData serializedData = new SerializedData();
            serializedData.writeInt32(1);
            serializedData.writeInt32(arrayList.size());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Map.Entry entry = (Map.Entry) obj;
                serializedData.writeString((String) entry.getKey());
                serializedData.writeString(((u08) entry.getValue()).a);
                ((u08) entry.getValue()).b.serializeToStream(serializedData);
            }
            File file = new File(t08Var.a().getPath() + ".tmp");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(serializedData.toByteArray());
                fileOutputStream.close();
                serializedData.cleanup();
                if (file.renameTo(t08Var.a())) {
                    return;
                }
                pj4.b("news translations: can't save");
            } finally {
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(7:226|227|(8:229|(3:245|246|(1:248))|231|(2:233|(5:240|241|242|243|239)(1:235))(1:244)|236|237|238|239)(1:277)|249|242|243|239)|223|224) */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x056a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x056b, code lost:
    
        r7 = r6;
        r9 = r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:257:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05c5  */
    /* JADX WARN: Type inference failed for: r20v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        SQLiteDatabase sQLiteDatabase;
        int i;
        SQLiteDatabase sQLiteDatabase2;
        int i2;
        String str;
        int i3;
        int i4;
        String[] strArr;
        int i5;
        NativeByteBuffer c;
        String[] strArr2;
        int i6;
        int i7;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        int i8 = 7;
        ?? r7 = 0;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r7 = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        SQLiteCursor sQLiteCursor2 = null;
        int i9 = 2;
        int i10 = 0;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                sr7 sr7Var = (sr7) obj2;
                va vaVar = (va) obj;
                try {
                    try {
                        sr7Var.b.beginTransaction();
                        String[] strArr3 = {"messages_v2", "messages_topics"};
                        int i11 = 0;
                        int i12 = 0;
                        while (i11 < i9) {
                            try {
                                str = strArr3[i11];
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                SQLiteCursor queryFinalized2 = sr7Var.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i10]);
                                i3 = i10;
                                while (queryFinalized2.next()) {
                                    try {
                                        try {
                                            NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i9);
                                            if (byteBufferValue2 != null) {
                                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                                qf7.b(tL_message, byteBufferValue2);
                                                byteBufferValue2.reuse();
                                                boolean z2 = tL_message.voiceTranscriptionLocal;
                                                if (!z2) {
                                                    try {
                                                        if (tL_message.videoSpeechLanguage == null) {
                                                        }
                                                    } catch (Exception e) {
                                                        e = e;
                                                        i10 = i12;
                                                        sQLitePreparedStatement = r7;
                                                        z = true;
                                                        sQLiteCursor = queryFinalized2;
                                                        try {
                                                            sr7Var.p(e, z);
                                                            sQLiteDatabase2 = sr7Var.b;
                                                            if (sQLiteDatabase2 != null) {
                                                            }
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            if (sQLitePreparedStatement != null) {
                                                            }
                                                            i = i10;
                                                            cm.f3(new do7((Object) vaVar, i, (byte) 1));
                                                            return;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            sQLiteDatabase = sr7Var.b;
                                                            if (sQLiteDatabase != null) {
                                                            }
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            if (sQLitePreparedStatement != null) {
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        sQLitePreparedStatement = r7;
                                                        sQLiteCursor = queryFinalized2;
                                                        sQLiteDatabase = sr7Var.b;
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
                                                        int i13 = i10;
                                                        long intValue = queryFinalized2.intValue(i10);
                                                        i7 = i13;
                                                        long longValue = queryFinalized2.longValue(1);
                                                        long[] jArr = new long[2];
                                                        jArr[i7] = intValue;
                                                        jArr[1] = longValue;
                                                        arrayList.add(jArr);
                                                        arrayList2.add(tL_message);
                                                        i10 = i7;
                                                        r7 = 0;
                                                        i9 = 2;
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
                                            i10 = i7;
                                            r7 = 0;
                                            i9 = 2;
                                        } catch (Exception e2) {
                                            e = e2;
                                            i10 = i12;
                                            sQLiteCursor = queryFinalized2;
                                            z = true;
                                            sQLitePreparedStatement = null;
                                            sr7Var.p(e, z);
                                            sQLiteDatabase2 = sr7Var.b;
                                            if (sQLiteDatabase2 != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            i = i10;
                                            cm.f3(new do7((Object) vaVar, i, (byte) 1));
                                            return;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        sQLiteCursor = queryFinalized2;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = sr7Var.b;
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
                                queryFinalized2.dispose();
                                SQLitePreparedStatement executeFast = sr7Var.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                int i14 = 0;
                                while (i14 < arrayList.size()) {
                                    try {
                                        try {
                                            executeFast.requery();
                                            c = qf7.c((TLRPC.Message) arrayList2.get(i14));
                                            if (c != null) {
                                                z = true;
                                                try {
                                                    executeFast.bindByteBuffer(1, c);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    i10 = i12;
                                                    sQLitePreparedStatement = executeFast;
                                                    sQLiteCursor = null;
                                                    sr7Var.p(e, z);
                                                    sQLiteDatabase2 = sr7Var.b;
                                                    if (sQLiteDatabase2 != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    i = i10;
                                                    cm.f3(new do7((Object) vaVar, i, (byte) 1));
                                                    return;
                                                }
                                            } else {
                                                executeFast.bindNull(1);
                                            }
                                            strArr2 = strArr3;
                                            i6 = i11;
                                            executeFast.bindInteger(2, (int) ((long[]) arrayList.get(i14))[0]);
                                            i4 = i12;
                                        } catch (Exception e4) {
                                            e = e4;
                                            i4 = i12;
                                        }
                                        try {
                                            executeFast.bindLong(3, ((long[]) arrayList.get(i14))[1]);
                                            executeFast.step();
                                            if (c != null) {
                                                c.reuse();
                                            }
                                            i14++;
                                            strArr3 = strArr2;
                                            i11 = i6;
                                            i12 = i4;
                                        } catch (Exception e5) {
                                            e = e5;
                                            sQLitePreparedStatement = executeFast;
                                            i10 = i4;
                                            sQLiteCursor = null;
                                            z = true;
                                            sr7Var.p(e, z);
                                            sQLiteDatabase2 = sr7Var.b;
                                            if (sQLiteDatabase2 != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            i = i10;
                                            cm.f3(new do7((Object) vaVar, i, (byte) 1));
                                            return;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        sQLiteDatabase = sr7Var.b;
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
                                i5 = i11;
                                i2 = i12;
                                executeFast.dispose();
                            } catch (Exception e6) {
                                e = e6;
                                i2 = i12;
                                i10 = i2;
                                sQLiteCursor = null;
                                z = true;
                                sQLitePreparedStatement = null;
                                sr7Var.p(e, z);
                                sQLiteDatabase2 = sr7Var.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                i = i10;
                                cm.f3(new do7((Object) vaVar, i, (byte) 1));
                                return;
                            }
                            try {
                                i12 = str.equals("messages_v2") ? i3 : i2;
                                i11 = i5 + 1;
                                i10 = 0;
                                r7 = 0;
                                i9 = 2;
                                strArr3 = strArr;
                            } catch (Exception e7) {
                                e = e7;
                                i10 = i2;
                                sQLiteCursor = null;
                                z = true;
                                sQLitePreparedStatement = null;
                                sr7Var.p(e, z);
                                sQLiteDatabase2 = sr7Var.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                i = i10;
                                cm.f3(new do7((Object) vaVar, i, (byte) 1));
                                return;
                            }
                        }
                        i2 = i12;
                        sr7Var.b.executeFast("DELETE FROM video_captions").stepThis().dispose();
                        SQLiteDatabase sQLiteDatabase3 = sr7Var.b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.commitTransaction();
                        }
                        i = i2;
                    } catch (Exception e8) {
                        e = e8;
                    }
                    cm.f3(new do7((Object) vaVar, i, (byte) 1));
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteCursor = null;
                }
            case 1:
                sr7 sr7Var2 = (sr7) obj2;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) obj;
                try {
                    try {
                        queryFinalized = sr7Var2.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Exception e9) {
                    e = e9;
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
                        cm.f3(new qq7(sr7Var2, tL_chatFull, b2));
                        SQLitePreparedStatement executeFast2 = sr7Var2.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                    }
                } catch (Exception e10) {
                    e = e10;
                    sQLiteCursor2 = queryFinalized;
                    sr7Var2.p(e, true);
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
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
                return;
            case 2:
                ((di2) obj2).a((ArrayList) obj);
                return;
            case 3:
                ((sr7) obj2).getMessagesController().Z3((TLRPC.TL_updates) obj, false);
                return;
            case 4:
                ((pnc) obj2).a((ArrayList) obj);
                return;
            case 5:
                lbc.a((kbc) obj2);
                ((wq7) obj).run();
                return;
            case 6:
                ((sr7) obj2).D((ko7) obj);
                return;
            case 7:
                sr7 sr7Var3 = (sr7) obj2;
                List<TLRPC.ChatTheme> list = (List) obj;
                try {
                    try {
                        sQLitePreparedStatement3 = sr7Var3.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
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
                    sr7Var3.p(e11, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                    sQLitePreparedStatement3.dispose();
                    return;
                } catch (Exception e12) {
                    pj4.g(e12, true);
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                        return;
                    }
                    return;
                }
            case 8:
                ((is0) obj2).a((nr7) obj);
                return;
            case 9:
                ((wv1) obj2).a(((int[]) obj)[0]);
                return;
            case 10:
                sr7 sr7Var4 = (sr7) obj2;
                String str2 = (String) obj;
                try {
                    try {
                        sQLitePreparedStatement2 = sr7Var4.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Exception e13) {
                        sr7Var4.p(e13, true);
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
            case 11:
                sr7 sr7Var5 = (sr7) obj2;
                s38 s38Var = (s38) obj;
                long j = s38Var.a;
                try {
                    sr7Var5.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j).stepThis().dispose();
                    SQLitePreparedStatement executeFast3 = sr7Var5.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : s38Var.c.entrySet()) {
                        int intValue3 = ((Integer) entry.getKey()).intValue();
                        long longValue3 = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue4 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast3.requery();
                        executeFast3.bindLong(1, j);
                        executeFast3.bindInteger(2, intValue3);
                        executeFast3.bindLong(3, longValue3);
                        String str3 = s38Var.b;
                        if (str3 == null) {
                            str3 = "";
                            s38Var.b = "";
                        }
                        executeFast3.bindString(4, str3);
                        executeFast3.bindInteger(5, s38Var.d ? 1 : 0);
                        executeFast3.bindLong(6, longValue4);
                        executeFast3.step();
                    }
                    executeFast3.dispose();
                    return;
                } catch (Exception e14) {
                    sr7Var5.p(e14, true);
                    return;
                }
            case 12:
                sr7 sr7Var6 = (sr7) obj2;
                HashMap hashMap = (HashMap) obj;
                for (rr7 rr7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(rr7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase4 = sr7Var6.b;
                        Locale locale = Locale.US;
                        long j2 = rr7Var.a;
                        long j3 = rr7Var.b;
                        sQLiteDatabase4.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j2 + " AND topic_id = " + j3 + "), " + num + ") WHERE did = " + j2 + " AND topic_id = " + j3).stepThis().dispose();
                    } catch (SQLiteException e15) {
                        sr7Var6.p(e15, true);
                    }
                }
                return;
            case 13:
                ((uv7) obj2).d.c((kyc) obj);
                return;
            case 14:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) obj).registerReceiver(new vk((uz2) obj2, (byte) 10), intentFilter);
                return;
            case 15:
                Context context = (Context) obj;
                uz2 uz2Var = (uz2) ((vk) obj2).b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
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
                    } catch (SecurityException unused) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i8 != 5) {
                        uz2Var.i(i8);
                        return;
                    } else {
                        kz.i(context, uz2Var);
                        return;
                    }
                }
                i8 = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                uz2Var.i(i8);
                return;
            case 16:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + ((String) obj)));
                intent.putExtra("sms_body", on6.a0(null, null, 2131748801, "https://telegram.org/dl"));
                ((jy7) obj2).getContext().startActivity(intent);
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                ((jy7) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.i3(user.id));
                    return;
                }
                return;
            case 18:
                ((cd5) obj2).a((TLRPC.User) obj);
                return;
            case 19:
                pz7 pz7Var = (pz7) obj2;
                pr5 pr5Var = (pr5) obj;
                pz7Var.getClass();
                cm.E2(pr5Var);
                if (pz7Var.C0 == pr5Var) {
                    pz7Var.C0 = null;
                    return;
                }
                return;
            case 20:
                a();
                return;
            case 21:
                b();
                return;
            case 22:
                c();
                return;
            case 23:
                d();
                return;
            case 24:
                e();
                return;
            case 25:
                f();
                return;
            case 26:
                g();
                return;
            case 27:
                h();
                return;
            case 28:
                i();
                return;
            default:
                t08 t08Var = (t08) obj2;
                ArrayList arrayList3 = t08Var.e;
                uz4 uz4Var = t08Var.b;
                for (Map.Entry entry2 : ((LinkedHashMap) obj).entrySet()) {
                    if (!uz4Var.containsKey(entry2.getKey())) {
                        uz4Var.put((String) entry2.getKey(), (u08) entry2.getValue());
                    }
                }
                t08Var.c = true;
                t08Var.d = false;
                ArrayList arrayList4 = new ArrayList(arrayList3);
                arrayList3.clear();
                int size = arrayList4.size();
                while (i10 < size) {
                    Object obj3 = arrayList4.get(i10);
                    i10++;
                    ((Runnable) obj3).run();
                }
                return;
        }
    }
}
