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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ af2(i20 i20Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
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
        z35 z35Var;
        g45 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        z35 z35Var2 = null;
        switch (this.a) {
            case 0:
                jf2 jf2Var = (jf2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = jf2Var.currentAccount;
                    if (j >= 0) {
                        userFull = ce7.s1(i).Y1(j);
                        N0 = null;
                    } else {
                        N0 = ce7.s1(i).N0(-j);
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
                                            jf2Var.p(j, wallPaper2);
                                            jf2Var.getMessagesStorage().l2(userFull, false);
                                            ep7.f(jf2Var.currentAccount).k(68, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            jf2Var.p(j, wallPaper3);
                                            jf2Var.getMessagesStorage().P1(N0, false);
                                            ep7 f = ep7.f(jf2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(31, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    ce7.s1(jf2Var.currentAccount).X3(updates.updates, updates.users, updates.chats, false, updates.date);
                    ep7.f(jf2Var.currentAccount).k(ep7.x5, new Object[0]);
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
                HashSet hashSet = ce7.s1(i20Var.a).G1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = pdc.h(i20Var.a).e();
                TLRPC.UserFull Y1 = ce7.s1(i20Var.a).Y1(e);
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
                    rg7.a0(i20Var.a).l2(Y1, true);
                    ep7.f(i20Var.a).k(ep7.Y3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                h45 h45Var = (h45) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                gfc gfcVar = (gfc) this.f;
                try {
                    h45Var.f = null;
                    Object obj = h45.g;
                    synchronized (obj) {
                        h45Var.c(j3);
                        s = h45Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        z35Var = h45Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                h45Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(h45Var.b).getCurrentTime();
                                        if (h45Var.d.exists()) {
                                            h45Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!h45Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            gl.d3(new tm3((byte) 11));
                                        }
                                    } catch (Exception e2) {
                                        h45Var.m(e2);
                                    }
                                }
                            }
                            z35Var2 = z35Var;
                        } catch (Exception e3) {
                            exc = e3;
                            h45Var.m(exc);
                            if (z35Var != null) {
                                z35Var.close();
                            }
                            gl.d3(new jb7(h45Var, z35Var2, gfcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    z35Var = null;
                }
                gl.d3(new jb7(h45Var, z35Var2, gfcVar, j3));
                return;
            default:
                rg7 rg7Var = (rg7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = rg7Var.b;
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
                    rg7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ af2(jf2 jf2Var, TLObject tLObject, long j, boolean z, String str, jc jcVar) {
        this.e = jf2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ af2(h45 h45Var, long j, String str, boolean z, gfc gfcVar) {
        this.e = h45Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = gfcVar;
    }

    public /* synthetic */ af2(rg7 rg7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = rg7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ af2(Context context, String str, long j, boolean z, m01 m01Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = m01Var;
    }
}
