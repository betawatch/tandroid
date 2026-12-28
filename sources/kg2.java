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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kg2(j40 j40Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = j40Var;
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
        vub P0;
        rzc rzcVar;
        String str;
        Exception exc;
        oa5 oa5Var;
        cb5 s;
        s1d s1dVar = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        oa5 oa5Var2 = null;
        switch (this.a) {
            case 0:
                sg2 sg2Var = (sg2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof ezc) {
                    ezc ezcVar = (ezc) tLObject;
                    int i = sg2Var.currentAccount;
                    if (j >= 0) {
                        rzcVar = gj7.w1(i).c2(j);
                        P0 = null;
                    } else {
                        P0 = gj7.w1(i).P0(-j);
                        rzcVar = null;
                    }
                    if (rzcVar != null) {
                        s1dVar = rzcVar.wallpaper;
                    } else if (P0 != null) {
                        s1dVar = P0.wallpaper;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 < ezcVar.updates.size()) {
                            if (ezcVar.updates.get(i2) instanceof gwc) {
                                ibc ibcVar = ((gwc) ezcVar.updates.get(i2)).message.action;
                                if (ibcVar instanceof ydc) {
                                    if (z) {
                                        ydc ydcVar = (ydc) ibcVar;
                                        ydcVar.wallpaper.uploadingImage = str2;
                                        if (s1dVar != null && (str = s1dVar.uploadingImage) != null && str.equals(str2)) {
                                            ydcVar.wallpaper.stripedThumb = s1dVar.stripedThumb;
                                        }
                                        if (rzcVar != null) {
                                            s1d s1dVar2 = ydcVar.wallpaper;
                                            rzcVar.wallpaper = s1dVar2;
                                            rzcVar.flags |= 16777216;
                                            sg2Var.p(j, s1dVar2);
                                            sg2Var.getMessagesStorage().q2(rzcVar, false);
                                            yv7.f(sg2Var.currentAccount).k(70, Long.valueOf(j), rzcVar);
                                        } else if (P0 != null) {
                                            s1d s1dVar3 = ydcVar.wallpaper;
                                            P0.wallpaper = s1dVar3;
                                            P0.flags2 |= 128;
                                            sg2Var.p(j, s1dVar3);
                                            sg2Var.getMessagesStorage().T1(P0, false);
                                            yv7 f = yv7.f(sg2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, P0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    gj7.w1(sg2Var.currentAccount).e4(ezcVar.updates, ezcVar.users, ezcVar.chats, false, ezcVar.date);
                    yv7.f(sg2Var.currentAccount).k(yv7.D5, new Object[0]);
                    return;
                }
                return;
            case 1:
                e21.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (d21) this.f);
                return;
            case 2:
                j40 j40Var = (j40) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = gj7.w1(j40Var.a).K1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = b6f.h(j40Var.a).e();
                rzc c2 = gj7.w1(j40Var.a).c2(e);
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
                    xl7.b0(j40Var.a).q2(c2, true);
                    yv7.f(j40Var.a).k(yv7.c4, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                db5 db5Var = (db5) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                d8f d8fVar = (d8f) this.f;
                try {
                    db5Var.f = null;
                    Object obj = db5.g;
                    synchronized (obj) {
                        db5Var.c(j3);
                        s = db5Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        oa5Var = db5Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                db5Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(db5Var.b).getCurrentTime();
                                        if (db5Var.d.exists()) {
                                            db5Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!db5Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            nm.h3(new wq3((byte) 9));
                                        }
                                    } catch (Exception e2) {
                                        db5Var.m(e2);
                                    }
                                }
                            }
                            oa5Var2 = oa5Var;
                        } catch (Exception e3) {
                            exc = e3;
                            db5Var.m(exc);
                            if (oa5Var != null) {
                                oa5Var.close();
                            }
                            nm.h3(new kg7(db5Var, oa5Var2, d8fVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    oa5Var = null;
                }
                nm.h3(new kg7(db5Var, oa5Var2, d8fVar, j3));
                return;
            default:
                xl7 xl7Var = (xl7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = xl7Var.b;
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
                    xl7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ kg2(sg2 sg2Var, TLObject tLObject, long j, boolean z, String str, sd sdVar) {
        this.e = sg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ kg2(db5 db5Var, long j, String str, boolean z, d8f d8fVar) {
        this.e = db5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = d8fVar;
    }

    public /* synthetic */ kg2(xl7 xl7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = xl7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ kg2(Context context, String str, long j, boolean z, d21 d21Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = d21Var;
    }
}
