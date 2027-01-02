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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class je2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ je2(d40 d40Var, long j, boolean z, dsb dsbVar, Runnable runnable) {
        this.e = d40Var;
        this.c = j;
        this.d = z;
        this.f = dsbVar;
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
        nlb P0;
        x8d x8dVar;
        String str;
        Exception exc;
        z55 z55Var;
        o65 s;
        mbd mbdVar = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        z55 z55Var2 = null;
        switch (this.a) {
            case 0:
                le2 le2Var = (le2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof k8d) {
                    k8d k8dVar = (k8d) tLObject;
                    int i = le2Var.currentAccount;
                    if (j >= 0) {
                        x8dVar = rd7.w1(i).c2(j);
                        P0 = null;
                    } else {
                        P0 = rd7.w1(i).P0(-j);
                        x8dVar = null;
                    }
                    if (x8dVar != null) {
                        mbdVar = x8dVar.wallpaper;
                    } else if (P0 != null) {
                        mbdVar = P0.wallpaper;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 < k8dVar.updates.size()) {
                            if (k8dVar.updates.get(i2) instanceof l5d) {
                                b9c b9cVar = ((l5d) k8dVar.updates.get(i2)).message.action;
                                if (b9cVar instanceof xbc) {
                                    if (z) {
                                        xbc xbcVar = (xbc) b9cVar;
                                        xbcVar.wallpaper.uploadingImage = str2;
                                        if (mbdVar != null && (str = mbdVar.uploadingImage) != null && str.equals(str2)) {
                                            xbcVar.wallpaper.stripedThumb = mbdVar.stripedThumb;
                                        }
                                        if (x8dVar != null) {
                                            mbd mbdVar2 = xbcVar.wallpaper;
                                            x8dVar.wallpaper = mbdVar2;
                                            x8dVar.flags |= 16777216;
                                            le2Var.p(j, mbdVar2);
                                            le2Var.getMessagesStorage().r2(x8dVar, false);
                                            jq7.f(le2Var.currentAccount).k(70, Long.valueOf(j), x8dVar);
                                        } else if (P0 != null) {
                                            mbd mbdVar3 = xbcVar.wallpaper;
                                            P0.wallpaper = mbdVar3;
                                            P0.flags2 |= 128;
                                            le2Var.p(j, mbdVar3);
                                            le2Var.getMessagesStorage().U1(P0, false);
                                            jq7 f = jq7.f(le2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, P0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    rd7.w1(le2Var.currentAccount).c4(k8dVar.updates, k8dVar.users, k8dVar.chats, false, k8dVar.date);
                    jq7.f(le2Var.currentAccount).k(jq7.D5, new Object[0]);
                    return;
                }
                return;
            case 1:
                i4h.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (o11) this.f);
                return;
            case 2:
                d40 d40Var = (d40) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                dsb dsbVar = (dsb) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = rd7.w1(d40Var.a).K1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = yhf.h(d40Var.a).e();
                x8d c2 = rd7.w1(d40Var.a).c2(e);
                if (c2 != null) {
                    if (z2) {
                        c2.flags2 |= TLObject.FLAG_21;
                        c2.saved_music = dsbVar;
                    } else {
                        dsb dsbVar2 = c2.saved_music;
                        if (dsbVar2 != null && dsbVar2.id == j2) {
                            c2.flags2 &= -2097153;
                            c2.saved_music = null;
                        }
                    }
                    hg7.c0(d40Var.a).r2(c2, true);
                    jq7.f(d40Var.a).k(jq7.c4, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                p65 p65Var = (p65) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                xjf xjfVar = (xjf) this.f;
                try {
                    p65Var.f = null;
                    Object obj = p65.g;
                    synchronized (obj) {
                        p65Var.c(j3);
                        s = p65Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        z55Var = p65Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                p65Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(p65Var.b).getCurrentTime();
                                        if (p65Var.d.exists()) {
                                            p65Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!p65Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            pm.h3(new yn3((byte) 9));
                                        }
                                    } catch (Exception e2) {
                                        p65Var.m(e2);
                                    }
                                }
                            }
                            z55Var2 = z55Var;
                        } catch (Exception e3) {
                            exc = e3;
                            p65Var.m(exc);
                            if (z55Var != null) {
                                z55Var.close();
                            }
                            pm.h3(new qa7(p65Var, z55Var2, xjfVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    z55Var = null;
                }
                pm.h3(new qa7(p65Var, z55Var2, xjfVar, j3));
                return;
            default:
                hg7 hg7Var = (hg7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = hg7Var.b;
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
                    hg7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ je2(le2 le2Var, TLObject tLObject, long j, boolean z, String str, ud udVar) {
        this.e = le2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ je2(p65 p65Var, long j, String str, boolean z, xjf xjfVar) {
        this.e = p65Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = xjfVar;
    }

    public /* synthetic */ je2(hg7 hg7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = hg7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ je2(Context context, String str, long j, boolean z, o11 o11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = o11Var;
    }
}
