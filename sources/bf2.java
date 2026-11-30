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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bf2(i20 i20Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = i20Var;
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
        u45 u45Var;
        k55 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        u45 u45Var2 = null;
        switch (this.a) {
            case 0:
                kf2 kf2Var = (kf2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = kf2Var.currentAccount;
                    if (j >= 0) {
                        userFull = ef7.s1(i).Y1(j);
                        N0 = null;
                    } else {
                        N0 = ef7.s1(i).N0(-j);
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
                                            kf2Var.p(j, wallPaper2);
                                            kf2Var.getMessagesStorage().l2(userFull, false);
                                            lq7.f(kf2Var.currentAccount).k(68, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            kf2Var.p(j, wallPaper3);
                                            kf2Var.getMessagesStorage().P1(N0, false);
                                            lq7 f = lq7.f(kf2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(31, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    ef7.s1(kf2Var.currentAccount).X3(updates.updates, updates.users, updates.chats, false, updates.date);
                    lq7.f(kf2Var.currentAccount).k(lq7.x5, new Object[0]);
                    return;
                }
                return;
            case 1:
                n01.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (m01) this.f);
                return;
            case 2:
                i20 i20Var = (i20) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = ef7.s1(i20Var.a).G1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = wec.h(i20Var.a).e();
                TLRPC.UserFull Y1 = ef7.s1(i20Var.a).Y1(e);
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
                    uh7.a0(i20Var.a).l2(Y1, true);
                    lq7.f(i20Var.a).k(lq7.X3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                l55 l55Var = (l55) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                ngc ngcVar = (ngc) this.f;
                try {
                    l55Var.f = null;
                    Object obj = l55.g;
                    synchronized (obj) {
                        l55Var.c(j3);
                        s = l55Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        u45Var = l55Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                l55Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(l55Var.b).getCurrentTime();
                                        if (l55Var.d.exists()) {
                                            l55Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!l55Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            hl.d3(new wm3((byte) 11));
                                        }
                                    } catch (Exception e2) {
                                        l55Var.m(e2);
                                    }
                                }
                            }
                            u45Var2 = u45Var;
                        } catch (Exception e3) {
                            exc = e3;
                            l55Var.m(exc);
                            if (u45Var != null) {
                                u45Var.close();
                            }
                            hl.d3(new lc7(l55Var, u45Var2, ngcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    u45Var = null;
                }
                hl.d3(new lc7(l55Var, u45Var2, ngcVar, j3));
                return;
            default:
                uh7 uh7Var = (uh7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = uh7Var.b;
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
                    uh7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ bf2(kf2 kf2Var, TLObject tLObject, long j, boolean z, String str, kc kcVar) {
        this.e = kf2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ bf2(l55 l55Var, long j, String str, boolean z, ngc ngcVar) {
        this.e = l55Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = ngcVar;
    }

    public /* synthetic */ bf2(uh7 uh7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = uh7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ bf2(Context context, String str, long j, boolean z, m01 m01Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = m01Var;
    }
}
