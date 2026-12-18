// default package

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bi2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bi2(z30 z30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = z30Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if (r3 == null) goto L21;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.UserFull userFull;
        String str;
        Exception exc;
        pd5 pd5Var;
        fe5 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        pd5 pd5Var2 = null;
        switch (this.a) {
            case 0:
                ki2 ki2Var = (ki2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = ki2Var.currentAccount;
                    if (j >= 0) {
                        userFull = ep7.s1(i).Y1(j);
                        N0 = null;
                    } else {
                        N0 = ep7.s1(i).N0(-j);
                        userFull = null;
                    }
                    if (userFull != null) {
                        wallPaper = userFull.wallpaper;
                    } else if (N0 != null) {
                        wallPaper = N0.wallpaper;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 < updates.updates.size()) {
                            if (updates.updates.get(i2) instanceof TL_update.TL_updateNewMessage) {
                                TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewMessage) updates.updates.get(i2)).message.action;
                                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                                    if (z) {
                                        TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) messageAction;
                                        tL_messageActionSetChatWallPaper.wallpaper.uploadingImage = str2;
                                        if (wallPaper != null && (str = wallPaper.uploadingImage) != null && str.equals(str2)) {
                                            tL_messageActionSetChatWallPaper.wallpaper.stripedThumb = wallPaper.stripedThumb;
                                        }
                                        if (userFull != null) {
                                            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
                                            userFull.wallpaper = wallPaper2;
                                            userFull.flags |= 16777216;
                                            ki2Var.p(j, wallPaper2);
                                            ki2Var.getMessagesStorage().p2(userFull, false);
                                            v18.f(ki2Var.currentAccount).k(70, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            ki2Var.p(j, wallPaper3);
                                            ki2Var.getMessagesStorage().S1(N0, false);
                                            v18 f = v18.f(ki2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    ep7.s1(ki2Var.currentAccount).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    v18.f(ki2Var.currentAccount).k(v18.z5, new Object[0]);
                    return;
                }
                return;
            case 1:
                l21.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (k21) this.f);
                return;
            case 2:
                z30 z30Var = (z30) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = ep7.s1(z30Var.a).G1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = ztc.h(z30Var.a).e();
                TLRPC.UserFull Y1 = ep7.s1(z30Var.a).Y1(e);
                if (Y1 != null) {
                    if (z2) {
                        Y1.flags2 |= TLObject.FLAG_21;
                        Y1.saved_music = document;
                    } else {
                        TLRPC.Document document2 = Y1.saved_music;
                        if (document2 != null && document2.id == j2) {
                            Y1.flags2 &= -2097153;
                            Y1.saved_music = null;
                        }
                    }
                    sr7.a0(z30Var.a).p2(Y1, true);
                    v18.f(z30Var.a).k(v18.Z3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                ge5 ge5Var = (ge5) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                yvc yvcVar = (yvc) this.f;
                try {
                    ge5Var.f = null;
                    Object obj = ge5.g;
                    synchronized (obj) {
                        ge5Var.c(j3);
                        s = ge5Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        pd5Var = ge5Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                ge5Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(ge5Var.b).getCurrentTime();
                                        if (ge5Var.d.exists()) {
                                            ge5Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!ge5Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            cm.f3(new ur3((byte) 10));
                                        }
                                    } catch (Exception e2) {
                                        ge5Var.m(e2);
                                    }
                                }
                            }
                            pd5Var2 = pd5Var;
                        } catch (Exception e3) {
                            exc = e3;
                            ge5Var.m(exc);
                            if (pd5Var != null) {
                                pd5Var.close();
                            }
                            cm.f3(new jm7(ge5Var, pd5Var2, yvcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    pd5Var = null;
                }
                cm.f3(new jm7(ge5Var, pd5Var2, yvcVar, j3));
                return;
            default:
                sr7 sr7Var = (sr7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = sr7Var.b;
                        if (z4) {
                            sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT outbox_max FROM dialogs WHERE did = " + j4, new Object[0]);
                            if (sQLiteCursor.next()) {
                                numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                            }
                        } else {
                            sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid, inbox_max FROM dialogs WHERE did = " + j4, new Object[0]);
                            if (sQLiteCursor.next()) {
                                int intValue = sQLiteCursor.intValue(0);
                                int intValue2 = sQLiteCursor.intValue(1);
                                if (intValue2 > intValue) {
                                    numArr[0] = 0;
                                } else {
                                    numArr[0] = Integer.valueOf(intValue2);
                                }
                            }
                        }
                    } finally {
                    }
                } catch (Exception e5) {
                    sr7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ bi2(ki2 ki2Var, TLObject tLObject, long j, boolean z, String str, vc vcVar) {
        this.e = ki2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ bi2(ge5 ge5Var, long j, String str, boolean z, yvc yvcVar) {
        this.e = ge5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = yvcVar;
    }

    public /* synthetic */ bi2(sr7 sr7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = sr7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ bi2(Context context, String str, long j, boolean z, k21 k21Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = k21Var;
    }
}
