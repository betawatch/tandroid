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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ef2(e40 e40Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = e40Var;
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
        lqb P0;
        t8d t8dVar;
        String str;
        Exception exc;
        v75 v75Var;
        k85 s;
        ibd ibdVar = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        v75 v75Var2 = null;
        switch (this.a) {
            case 0:
                gf2 gf2Var = (gf2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof g8d) {
                    g8d g8dVar = (g8d) tLObject;
                    int i = gf2Var.currentAccount;
                    if (j >= 0) {
                        t8dVar = gg7.w1(i).c2(j);
                        P0 = null;
                    } else {
                        P0 = gg7.w1(i).P0(-j);
                        t8dVar = null;
                    }
                    if (t8dVar != null) {
                        ibdVar = t8dVar.wallpaper;
                    } else if (P0 != null) {
                        ibdVar = P0.wallpaper;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 < g8dVar.updates.size()) {
                            if (g8dVar.updates.get(i2) instanceof h5d) {
                                gac gacVar = ((h5d) g8dVar.updates.get(i2)).message.action;
                                if (gacVar instanceof cdc) {
                                    if (z) {
                                        cdc cdcVar = (cdc) gacVar;
                                        cdcVar.wallpaper.uploadingImage = str2;
                                        if (ibdVar != null && (str = ibdVar.uploadingImage) != null && str.equals(str2)) {
                                            cdcVar.wallpaper.stripedThumb = ibdVar.stripedThumb;
                                        }
                                        if (t8dVar != null) {
                                            ibd ibdVar2 = cdcVar.wallpaper;
                                            t8dVar.wallpaper = ibdVar2;
                                            t8dVar.flags |= 16777216;
                                            gf2Var.p(j, ibdVar2);
                                            gf2Var.getMessagesStorage().r2(t8dVar, false);
                                            ws7.f(gf2Var.currentAccount).k(70, Long.valueOf(j), t8dVar);
                                        } else if (P0 != null) {
                                            ibd ibdVar3 = cdcVar.wallpaper;
                                            P0.wallpaper = ibdVar3;
                                            P0.flags2 |= 128;
                                            gf2Var.p(j, ibdVar3);
                                            gf2Var.getMessagesStorage().U1(P0, false);
                                            ws7 f = ws7.f(gf2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, P0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    gg7.w1(gf2Var.currentAccount).c4(g8dVar.updates, g8dVar.users, g8dVar.chats, false, g8dVar.date);
                    ws7.f(gf2Var.currentAccount).k(ws7.D5, new Object[0]);
                    return;
                }
                return;
            case 1:
                j4h.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (t11) this.f);
                return;
            case 2:
                e40 e40Var = (e40) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = gg7.w1(e40Var.a).K1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = zhf.h(e40Var.a).e();
                t8d c2 = gg7.w1(e40Var.a).c2(e);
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
                    wi7.c0(e40Var.a).r2(c2, true);
                    ws7.f(e40Var.a).k(ws7.c4, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                l85 l85Var = (l85) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                yjf yjfVar = (yjf) this.f;
                try {
                    l85Var.f = null;
                    Object obj = l85.g;
                    synchronized (obj) {
                        l85Var.c(j3);
                        s = l85Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        v75Var = l85Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                l85Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(l85Var.b).getCurrentTime();
                                        if (l85Var.d.exists()) {
                                            l85Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!l85Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            pm.h3(new hp3((byte) 9));
                                        }
                                    } catch (Exception e2) {
                                        l85Var.m(e2);
                                    }
                                }
                            }
                            v75Var2 = v75Var;
                        } catch (Exception e3) {
                            exc = e3;
                            l85Var.m(exc);
                            if (v75Var != null) {
                                v75Var.close();
                            }
                            pm.h3(new dd7(l85Var, v75Var2, yjfVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    v75Var = null;
                }
                pm.h3(new dd7(l85Var, v75Var2, yjfVar, j3));
                return;
            default:
                wi7 wi7Var = (wi7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = wi7Var.b;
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
                    wi7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ ef2(gf2 gf2Var, TLObject tLObject, long j, boolean z, String str, ud udVar) {
        this.e = gf2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ ef2(l85 l85Var, long j, String str, boolean z, yjf yjfVar) {
        this.e = l85Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = yjfVar;
    }

    public /* synthetic */ ef2(wi7 wi7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = wi7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ ef2(Context context, String str, long j, boolean z, t11 t11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = t11Var;
    }
}
