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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj2 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dj2(a50 a50Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = a50Var;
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
        TLRPC.ChatFull P0;
        TLRPC.UserFull userFull;
        String str;
        Exception exc;
        ue5 ue5Var;
        kf5 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        ue5 ue5Var2 = null;
        switch (this.a) {
            case 0:
                mj2 mj2Var = (mj2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = mj2Var.currentAccount;
                    if (j >= 0) {
                        userFull = cq7.w1(i).c2(j);
                        P0 = null;
                    } else {
                        P0 = cq7.w1(i).P0(-j);
                        userFull = null;
                    }
                    if (userFull != null) {
                        wallPaper = userFull.wallpaper;
                    } else if (P0 != null) {
                        wallPaper = P0.wallpaper;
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
                                            mj2Var.p(j, wallPaper2);
                                            mj2Var.getMessagesStorage().p2(userFull, false);
                                            v28.f(mj2Var.currentAccount).k(70, Long.valueOf(j), userFull);
                                        } else if (P0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            P0.wallpaper = wallPaper3;
                                            P0.flags2 |= 128;
                                            mj2Var.p(j, wallPaper3);
                                            mj2Var.getMessagesStorage().S1(P0, false);
                                            v28 f = v28.f(mj2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, P0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    cq7.w1(mj2Var.currentAccount).d4(updates.updates, updates.users, updates.chats, false, updates.date);
                    v28.f(mj2Var.currentAccount).k(v28.D5, new Object[0]);
                    return;
                }
                return;
            case 1:
                k31.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (j31) this.f);
                return;
            case 2:
                a50 a50Var = (a50) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = cq7.w1(a50Var.a).K1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = yuc.h(a50Var.a).e();
                TLRPC.UserFull c2 = cq7.w1(a50Var.a).c2(e);
                if (c2 != null) {
                    if (z2) {
                        c2.flags2 |= TLObject.FLAG_21;
                        c2.saved_music = document;
                    } else {
                        TLRPC.Document document2 = c2.saved_music;
                        if (document2 != null && document2.id == j2) {
                            c2.flags2 &= -2097153;
                            c2.saved_music = null;
                        }
                    }
                    qs7.a0(a50Var.a).p2(c2, true);
                    v28.f(a50Var.a).k(v28.c4, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                lf5 lf5Var = (lf5) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                cxc cxcVar = (cxc) this.f;
                try {
                    lf5Var.f = null;
                    Object obj = lf5.g;
                    synchronized (obj) {
                        lf5Var.c(j3);
                        s = lf5Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        ue5Var = lf5Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                lf5Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(lf5Var.b).getCurrentTime();
                                        if (lf5Var.d.exists()) {
                                            lf5Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!lf5Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            cn.g3(new vs3((byte) 10));
                                        }
                                    } catch (Exception e2) {
                                        lf5Var.m(e2);
                                    }
                                }
                            }
                            ue5Var2 = ue5Var;
                        } catch (Exception e3) {
                            exc = e3;
                            lf5Var.m(exc);
                            if (ue5Var != null) {
                                ue5Var.close();
                            }
                            cn.g3(new bn7(lf5Var, ue5Var2, cxcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    ue5Var = null;
                }
                cn.g3(new bn7(lf5Var, ue5Var2, cxcVar, j3));
                return;
            default:
                qs7 qs7Var = (qs7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = qs7Var.b;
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
                    qs7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ dj2(mj2 mj2Var, TLObject tLObject, long j, boolean z, String str, wd wdVar) {
        this.e = mj2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ dj2(lf5 lf5Var, long j, String str, boolean z, cxc cxcVar) {
        this.e = lf5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = cxcVar;
    }

    public /* synthetic */ dj2(qs7 qs7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = qs7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ dj2(Context context, String str, long j, boolean z, j31 j31Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = j31Var;
    }
}
