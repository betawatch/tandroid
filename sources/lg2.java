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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lg2(j40 j40Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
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
        dxb P0;
        l2d l2dVar;
        String str;
        Exception exc;
        pa5 pa5Var;
        eb5 s;
        m4d m4dVar = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        pa5 pa5Var2 = null;
        switch (this.a) {
            case 0:
                tg2 tg2Var = (tg2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof y1d) {
                    y1d y1dVar = (y1d) tLObject;
                    int i = tg2Var.currentAccount;
                    if (j >= 0) {
                        l2dVar = mk7.w1(i).c2(j);
                        P0 = null;
                    } else {
                        P0 = mk7.w1(i).P0(-j);
                        l2dVar = null;
                    }
                    if (l2dVar != null) {
                        m4dVar = l2dVar.wallpaper;
                    } else if (P0 != null) {
                        m4dVar = P0.wallpaper;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 < y1dVar.updates.size()) {
                            if (y1dVar.updates.get(i2) instanceof zyc) {
                                aec aecVar = ((zyc) y1dVar.updates.get(i2)).message.action;
                                if (aecVar instanceof qgc) {
                                    if (z) {
                                        qgc qgcVar = (qgc) aecVar;
                                        qgcVar.wallpaper.uploadingImage = str2;
                                        if (m4dVar != null && (str = m4dVar.uploadingImage) != null && str.equals(str2)) {
                                            qgcVar.wallpaper.stripedThumb = m4dVar.stripedThumb;
                                        }
                                        if (l2dVar != null) {
                                            m4d m4dVar2 = qgcVar.wallpaper;
                                            l2dVar.wallpaper = m4dVar2;
                                            l2dVar.flags |= 16777216;
                                            tg2Var.p(j, m4dVar2);
                                            tg2Var.getMessagesStorage().r2(l2dVar, false);
                                            ex7.f(tg2Var.currentAccount).k(70, Long.valueOf(j), l2dVar);
                                        } else if (P0 != null) {
                                            m4d m4dVar3 = qgcVar.wallpaper;
                                            P0.wallpaper = m4dVar3;
                                            P0.flags2 |= 128;
                                            tg2Var.p(j, m4dVar3);
                                            tg2Var.getMessagesStorage().U1(P0, false);
                                            ex7 f = ex7.f(tg2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, P0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    mk7.w1(tg2Var.currentAccount).c4(y1dVar.updates, y1dVar.users, y1dVar.chats, false, y1dVar.date);
                    ex7.f(tg2Var.currentAccount).k(ex7.D5, new Object[0]);
                    return;
                }
                return;
            case 1:
                f21.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (e21) this.f);
                return;
            case 2:
                j40 j40Var = (j40) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = mk7.w1(j40Var.a).K1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = t9f.h(j40Var.a).e();
                l2d c2 = mk7.w1(j40Var.a).c2(e);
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
                    cn7.c0(j40Var.a).r2(c2, true);
                    ex7.f(j40Var.a).k(ex7.c4, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                fb5 fb5Var = (fb5) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                ubf ubfVar = (ubf) this.f;
                try {
                    fb5Var.f = null;
                    Object obj = fb5.g;
                    synchronized (obj) {
                        fb5Var.c(j3);
                        s = fb5Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        pa5Var = fb5Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                fb5Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(fb5Var.b).getCurrentTime();
                                        if (fb5Var.d.exists()) {
                                            fb5Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!fb5Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            nm.h3(new xq3((byte) 9));
                                        }
                                    } catch (Exception e2) {
                                        fb5Var.m(e2);
                                    }
                                }
                            }
                            pa5Var2 = pa5Var;
                        } catch (Exception e3) {
                            exc = e3;
                            fb5Var.m(exc);
                            if (pa5Var != null) {
                                pa5Var.close();
                            }
                            nm.h3(new qh7(fb5Var, pa5Var2, ubfVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    pa5Var = null;
                }
                nm.h3(new qh7(fb5Var, pa5Var2, ubfVar, j3));
                return;
            default:
                cn7 cn7Var = (cn7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = cn7Var.b;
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
                    cn7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ lg2(tg2 tg2Var, TLObject tLObject, long j, boolean z, String str, sd sdVar) {
        this.e = tg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ lg2(fb5 fb5Var, long j, String str, boolean z, ubf ubfVar) {
        this.e = fb5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = ubfVar;
    }

    public /* synthetic */ lg2(cn7 cn7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = cn7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ lg2(Context context, String str, long j, boolean z, e21 e21Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = e21Var;
    }
}
