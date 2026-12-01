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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ uf2(s20 s20Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = s20Var;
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
        s55 s55Var;
        i65 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        s55 s55Var2 = null;
        switch (this.a) {
            case 0:
                dg2 dg2Var = (dg2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = dg2Var.currentAccount;
                    if (j >= 0) {
                        userFull = fg7.s1(i).Y1(j);
                        N0 = null;
                    } else {
                        N0 = fg7.s1(i).N0(-j);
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
                                            dg2Var.p(j, wallPaper2);
                                            dg2Var.getMessagesStorage().l2(userFull, false);
                                            nr7.f(dg2Var.currentAccount).k(68, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            dg2Var.p(j, wallPaper3);
                                            dg2Var.getMessagesStorage().P1(N0, false);
                                            nr7 f = nr7.f(dg2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(31, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    fg7.s1(dg2Var.currentAccount).X3(updates.updates, updates.users, updates.chats, false, updates.date);
                    nr7.f(dg2Var.currentAccount).k(nr7.x5, new Object[0]);
                    return;
                }
                return;
            case 1:
                y01.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (x01) this.f);
                return;
            case 2:
                s20 s20Var = (s20) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = fg7.s1(s20Var.a).G1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = bgc.h(s20Var.a).e();
                TLRPC.UserFull Y1 = fg7.s1(s20Var.a).Y1(e);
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
                    vi7.a0(s20Var.a).l2(Y1, true);
                    nr7.f(s20Var.a).k(nr7.X3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                j65 j65Var = (j65) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                shc shcVar = (shc) this.f;
                try {
                    j65Var.f = null;
                    Object obj = j65.g;
                    synchronized (obj) {
                        j65Var.c(j3);
                        s = j65Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        s55Var = j65Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                j65Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(j65Var.b).getCurrentTime();
                                        if (j65Var.d.exists()) {
                                            j65Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!j65Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            gl.d3(new pn3((byte) 11));
                                        }
                                    } catch (Exception e2) {
                                        j65Var.m(e2);
                                    }
                                }
                            }
                            s55Var2 = s55Var;
                        } catch (Exception e3) {
                            exc = e3;
                            j65Var.m(exc);
                            if (s55Var != null) {
                                s55Var.close();
                            }
                            gl.d3(new md7(j65Var, s55Var2, shcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    s55Var = null;
                }
                gl.d3(new md7(j65Var, s55Var2, shcVar, j3));
                return;
            default:
                vi7 vi7Var = (vi7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = vi7Var.b;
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
                    vi7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ uf2(dg2 dg2Var, TLObject tLObject, long j, boolean z, String str, jc jcVar) {
        this.e = dg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ uf2(j65 j65Var, long j, String str, boolean z, shc shcVar) {
        this.e = j65Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = shcVar;
    }

    public /* synthetic */ uf2(vi7 vi7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = vi7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ uf2(Context context, String str, long j, boolean z, x01 x01Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = x01Var;
    }
}
