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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mg2(l30 l30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = l30Var;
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
        b75 b75Var;
        r75 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        b75 b75Var2 = null;
        switch (this.a) {
            case 0:
                vg2 vg2Var = (vg2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = vg2Var.currentAccount;
                    if (j >= 0) {
                        userFull = qh7.s1(i).Y1(j);
                        N0 = null;
                    } else {
                        N0 = qh7.s1(i).N0(-j);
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
                                            vg2Var.p(j, wallPaper2);
                                            vg2Var.getMessagesStorage().m2(userFull, false);
                                            yt7.f(vg2Var.currentAccount).k(70, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            vg2Var.p(j, wallPaper3);
                                            vg2Var.getMessagesStorage().Q1(N0, false);
                                            yt7 f = yt7.f(vg2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    qh7.s1(vg2Var.currentAccount).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    yt7.f(vg2Var.currentAccount).k(yt7.z5, new Object[0]);
                    return;
                }
                return;
            case 1:
                q11.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (p11) this.f);
                return;
            case 2:
                l30 l30Var = (l30) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = qh7.s1(l30Var.a).G1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = uic.h(l30Var.a).e();
                TLRPC.UserFull Y1 = qh7.s1(l30Var.a).Y1(e);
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
                    gk7.a0(l30Var.a).m2(Y1, true);
                    yt7.f(l30Var.a).k(yt7.Z3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                s75 s75Var = (s75) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                mkc mkcVar = (mkc) this.f;
                try {
                    s75Var.f = null;
                    Object obj = s75.g;
                    synchronized (obj) {
                        s75Var.c(j3);
                        s = s75Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        b75Var = s75Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                s75Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(s75Var.b).getCurrentTime();
                                        if (s75Var.d.exists()) {
                                            s75Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!s75Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            ul.e3(new no3((byte) 11));
                                        }
                                    } catch (Exception e2) {
                                        s75Var.m(e2);
                                    }
                                }
                            }
                            b75Var2 = b75Var;
                        } catch (Exception e3) {
                            exc = e3;
                            s75Var.m(exc);
                            if (b75Var != null) {
                                b75Var.close();
                            }
                            ul.e3(new ye7(s75Var, b75Var2, mkcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    b75Var = null;
                }
                ul.e3(new ye7(s75Var, b75Var2, mkcVar, j3));
                return;
            default:
                gk7 gk7Var = (gk7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = gk7Var.b;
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
                    gk7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ mg2(vg2 vg2Var, TLObject tLObject, long j, boolean z, String str, uc ucVar) {
        this.e = vg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ mg2(s75 s75Var, long j, String str, boolean z, mkc mkcVar) {
        this.e = s75Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = mkcVar;
    }

    public /* synthetic */ mg2(gk7 gk7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = gk7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ mg2(Context context, String str, long j, boolean z, p11 p11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = p11Var;
    }
}
