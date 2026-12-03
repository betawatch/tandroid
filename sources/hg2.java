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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hg2(f30 f30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = f30Var;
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
        l65 l65Var;
        b75 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        l65 l65Var2 = null;
        switch (this.a) {
            case 0:
                qg2 qg2Var = (qg2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = qg2Var.currentAccount;
                    if (j >= 0) {
                        userFull = yg7.s1(i).Y1(j);
                        N0 = null;
                    } else {
                        N0 = yg7.s1(i).N0(-j);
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
                                            qg2Var.p(j, wallPaper2);
                                            qg2Var.getMessagesStorage().l2(userFull, false);
                                            ds7.f(qg2Var.currentAccount).k(68, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            qg2Var.p(j, wallPaper3);
                                            qg2Var.getMessagesStorage().P1(N0, false);
                                            ds7 f = ds7.f(qg2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(31, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    yg7.s1(qg2Var.currentAccount).W3(updates.updates, updates.users, updates.chats, false, updates.date);
                    ds7.f(qg2Var.currentAccount).k(ds7.x5, new Object[0]);
                    return;
                }
                return;
            case 1:
                k11.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (j11) this.f);
                return;
            case 2:
                f30 f30Var = (f30) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = yg7.s1(f30Var.a).G1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = xgc.h(f30Var.a).e();
                TLRPC.UserFull Y1 = yg7.s1(f30Var.a).Y1(e);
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
                    oj7.a0(f30Var.a).l2(Y1, true);
                    ds7.f(f30Var.a).k(ds7.X3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                c75 c75Var = (c75) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                pic picVar = (pic) this.f;
                try {
                    c75Var.f = null;
                    Object obj = c75.g;
                    synchronized (obj) {
                        c75Var.c(j3);
                        s = c75Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        l65Var = c75Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                c75Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(c75Var.b).getCurrentTime();
                                        if (c75Var.d.exists()) {
                                            c75Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!c75Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            ol.d3(new go3((byte) 11));
                                        }
                                    } catch (Exception e2) {
                                        c75Var.m(e2);
                                    }
                                }
                            }
                            l65Var2 = l65Var;
                        } catch (Exception e3) {
                            exc = e3;
                            c75Var.m(exc);
                            if (l65Var != null) {
                                l65Var.close();
                            }
                            ol.d3(new ee7(c75Var, l65Var2, picVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    l65Var = null;
                }
                ol.d3(new ee7(c75Var, l65Var2, picVar, j3));
                return;
            default:
                oj7 oj7Var = (oj7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = oj7Var.b;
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
                    oj7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ hg2(qg2 qg2Var, TLObject tLObject, long j, boolean z, String str, rc rcVar) {
        this.e = qg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ hg2(c75 c75Var, long j, String str, boolean z, pic picVar) {
        this.e = c75Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = picVar;
    }

    public /* synthetic */ hg2(oj7 oj7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = oj7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ hg2(Context context, String str, long j, boolean z, j11 j11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = j11Var;
    }
}
