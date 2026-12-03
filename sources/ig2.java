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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ig2(g30 g30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = g30Var;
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
        n65 n65Var;
        d75 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        n65 n65Var2 = null;
        switch (this.a) {
            case 0:
                rg2 rg2Var = (rg2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = rg2Var.currentAccount;
                    if (j >= 0) {
                        userFull = ah7.s1(i).Y1(j);
                        N0 = null;
                    } else {
                        N0 = ah7.s1(i).N0(-j);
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
                                            rg2Var.p(j, wallPaper2);
                                            rg2Var.getMessagesStorage().m2(userFull, false);
                                            es7.f(rg2Var.currentAccount).k(68, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            rg2Var.p(j, wallPaper3);
                                            rg2Var.getMessagesStorage().Q1(N0, false);
                                            es7 f = es7.f(rg2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(31, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    ah7.s1(rg2Var.currentAccount).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    es7.f(rg2Var.currentAccount).k(es7.x5, new Object[0]);
                    return;
                }
                return;
            case 1:
                l11.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (k11) this.f);
                return;
            case 2:
                g30 g30Var = (g30) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = ah7.s1(g30Var.a).G1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = ygc.h(g30Var.a).e();
                TLRPC.UserFull Y1 = ah7.s1(g30Var.a).Y1(e);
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
                    pj7.a0(g30Var.a).m2(Y1, true);
                    es7.f(g30Var.a).k(es7.X3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                e75 e75Var = (e75) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                qic qicVar = (qic) this.f;
                try {
                    e75Var.f = null;
                    Object obj = e75.g;
                    synchronized (obj) {
                        e75Var.c(j3);
                        s = e75Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        n65Var = e75Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                e75Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(e75Var.b).getCurrentTime();
                                        if (e75Var.d.exists()) {
                                            e75Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!e75Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            pl.e3(new ho3((byte) 11));
                                        }
                                    } catch (Exception e2) {
                                        e75Var.m(e2);
                                    }
                                }
                            }
                            n65Var2 = n65Var;
                        } catch (Exception e3) {
                            exc = e3;
                            e75Var.m(exc);
                            if (n65Var != null) {
                                n65Var.close();
                            }
                            pl.e3(new ae7(e75Var, n65Var2, qicVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    n65Var = null;
                }
                pl.e3(new ae7(e75Var, n65Var2, qicVar, j3));
                return;
            default:
                pj7 pj7Var = (pj7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = pj7Var.b;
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
                    pj7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ ig2(rg2 rg2Var, TLObject tLObject, long j, boolean z, String str, sc scVar) {
        this.e = rg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ ig2(e75 e75Var, long j, String str, boolean z, qic qicVar) {
        this.e = e75Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = qicVar;
    }

    public /* synthetic */ ig2(pj7 pj7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = pj7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ ig2(Context context, String str, long j, boolean z, k11 k11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = k11Var;
    }
}
