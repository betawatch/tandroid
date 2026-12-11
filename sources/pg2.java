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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pg2(p30 p30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = p30Var;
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
        g85 g85Var;
        v85 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        g85 g85Var2 = null;
        switch (this.a) {
            case 0:
                yg2 yg2Var = (yg2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = yg2Var.currentAccount;
                    if (j >= 0) {
                        userFull = li7.s1(i).Y1(j);
                        N0 = null;
                    } else {
                        N0 = li7.s1(i).N0(-j);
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
                                            yg2Var.p(j, wallPaper2);
                                            yg2Var.getMessagesStorage().m2(userFull, false);
                                            ru7.f(yg2Var.currentAccount).k(70, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            yg2Var.p(j, wallPaper3);
                                            yg2Var.getMessagesStorage().Q1(N0, false);
                                            ru7 f = ru7.f(yg2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    li7.s1(yg2Var.currentAccount).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    ru7.f(yg2Var.currentAccount).k(ru7.z5, new Object[0]);
                    return;
                }
                return;
            case 1:
                v11.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (u11) this.f);
                return;
            case 2:
                p30 p30Var = (p30) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = li7.s1(p30Var.a).G1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = djc.h(p30Var.a).e();
                TLRPC.UserFull Y1 = li7.s1(p30Var.a).Y1(e);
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
                    zk7.a0(p30Var.a).m2(Y1, true);
                    ru7.f(p30Var.a).k(ru7.Z3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                w85 w85Var = (w85) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                xkc xkcVar = (xkc) this.f;
                try {
                    w85Var.f = null;
                    Object obj = w85.g;
                    synchronized (obj) {
                        w85Var.c(j3);
                        s = w85Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        g85Var = w85Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                w85Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(w85Var.b).getCurrentTime();
                                        if (w85Var.d.exists()) {
                                            w85Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!w85Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            am.f3(new po3((byte) 11));
                                        }
                                    } catch (Exception e2) {
                                        w85Var.m(e2);
                                    }
                                }
                            }
                            g85Var2 = g85Var;
                        } catch (Exception e3) {
                            exc = e3;
                            w85Var.m(exc);
                            if (g85Var != null) {
                                g85Var.close();
                            }
                            am.f3(new rf7(w85Var, g85Var2, xkcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    g85Var = null;
                }
                am.f3(new rf7(w85Var, g85Var2, xkcVar, j3));
                return;
            default:
                zk7 zk7Var = (zk7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = zk7Var.b;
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
                    zk7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ pg2(yg2 yg2Var, TLObject tLObject, long j, boolean z, String str, uc ucVar) {
        this.e = yg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ pg2(w85 w85Var, long j, String str, boolean z, xkc xkcVar) {
        this.e = w85Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = xkcVar;
    }

    public /* synthetic */ pg2(zk7 zk7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = zk7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ pg2(Context context, String str, long j, boolean z, u11 u11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = u11Var;
    }
}
