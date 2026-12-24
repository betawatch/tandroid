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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj2 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fj2(a50 a50Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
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
        TLRPC.ChatFull O0;
        TLRPC.UserFull userFull;
        String str;
        Exception exc;
        ye5 ye5Var;
        of5 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        ye5 ye5Var2 = null;
        switch (this.a) {
            case 0:
                oj2 oj2Var = (oj2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = oj2Var.currentAccount;
                    if (j >= 0) {
                        userFull = pq7.v1(i).b2(j);
                        O0 = null;
                    } else {
                        O0 = pq7.v1(i).O0(-j);
                        userFull = null;
                    }
                    if (userFull != null) {
                        wallPaper = userFull.wallpaper;
                    } else if (O0 != null) {
                        wallPaper = O0.wallpaper;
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
                                            oj2Var.p(j, wallPaper2);
                                            oj2Var.getMessagesStorage().p2(userFull, false);
                                            j38.f(oj2Var.currentAccount).k(70, Long.valueOf(j), userFull);
                                        } else if (O0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            O0.wallpaper = wallPaper3;
                                            O0.flags2 |= 128;
                                            oj2Var.p(j, wallPaper3);
                                            oj2Var.getMessagesStorage().S1(O0, false);
                                            j38 f = j38.f(oj2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, O0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    pq7.v1(oj2Var.currentAccount).c4(updates.updates, updates.users, updates.chats, false, updates.date);
                    j38.f(oj2Var.currentAccount).k(j38.D5, new Object[0]);
                    return;
                }
                return;
            case 1:
                m31.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (l31) this.f);
                return;
            case 2:
                a50 a50Var = (a50) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = pq7.v1(a50Var.a).J1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = hwc.h(a50Var.a).e();
                TLRPC.UserFull b2 = pq7.v1(a50Var.a).b2(e);
                if (b2 != null) {
                    if (z2) {
                        b2.flags2 |= TLObject.FLAG_21;
                        b2.saved_music = document;
                    } else {
                        TLRPC.Document document2 = b2.saved_music;
                        if (document2 != null && document2.id == j2) {
                            b2.flags2 &= -2097153;
                            b2.saved_music = null;
                        }
                    }
                    et7.a0(a50Var.a).p2(b2, true);
                    j38.f(a50Var.a).k(j38.c4, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                pf5 pf5Var = (pf5) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                kyc kycVar = (kyc) this.f;
                try {
                    pf5Var.f = null;
                    Object obj = pf5.g;
                    synchronized (obj) {
                        pf5Var.c(j3);
                        s = pf5Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        ye5Var = pf5Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                pf5Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(pf5Var.b).getCurrentTime();
                                        if (pf5Var.d.exists()) {
                                            pf5Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!pf5Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            cn.g3(new xs3((byte) 10));
                                        }
                                    } catch (Exception e2) {
                                        pf5Var.m(e2);
                                    }
                                }
                            }
                            ye5Var2 = ye5Var;
                        } catch (Exception e3) {
                            exc = e3;
                            pf5Var.m(exc);
                            if (ye5Var != null) {
                                ye5Var.close();
                            }
                            cn.g3(new qn7(pf5Var, ye5Var2, kycVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    ye5Var = null;
                }
                cn.g3(new qn7(pf5Var, ye5Var2, kycVar, j3));
                return;
            default:
                et7 et7Var = (et7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = et7Var.b;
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
                    et7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ fj2(oj2 oj2Var, TLObject tLObject, long j, boolean z, String str, wd wdVar) {
        this.e = oj2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ fj2(pf5 pf5Var, long j, String str, boolean z, kyc kycVar) {
        this.e = pf5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = kycVar;
    }

    public /* synthetic */ fj2(et7 et7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = et7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ fj2(Context context, String str, long j, boolean z, l31 l31Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = l31Var;
    }
}
