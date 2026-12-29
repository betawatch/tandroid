// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class mz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz6 b;

    public /* synthetic */ mz6(zz6 zz6Var, byte b) {
        this.a = b;
        this.b = zz6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0194  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [org.telegram.tgnet.TLRPC$TL_help_premiumPromo] */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ph0, zz6] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo;
        SQLiteCursor queryFinalized;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        int i2;
        ArrayList arrayList3;
        int i3;
        int i4;
        lsb lsbVar;
        esb esbVar;
        int i5;
        long j;
        int i6;
        SQLiteCursor queryFinalized2;
        int i7;
        long j2;
        byte b = this.a;
        ?? r5 = 0;
        r5 = null;
        esb esbVar2 = null;
        r5 = null;
        SQLiteCursor sQLiteCursor = null;
        r5 = null;
        r5 = null;
        ArrayList arrayList4 = null;
        r5 = null;
        SQLiteCursor sQLiteCursor2 = null;
        r5 = null;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo2 = null;
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo3 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i8 = 0;
        ?? r9 = this.b;
        try {
            switch (b) {
                case 0:
                    ex7.f(r9.currentAccount).k(ex7.f5, new Object[0]);
                    return;
                case 1:
                    r9.getNotificationCenter().k(ex7.E1, new Object[0]);
                    return;
                case 2:
                    r9.getNotificationCenter().k(ex7.E1, new Object[0]);
                    return;
                case 3:
                    r9.getNotificationCenter().k(ex7.p5, new Object[0]);
                    return;
                case 4:
                    try {
                        long currentTimeMillis = System.currentTimeMillis() - 604800000;
                        r9.getMessagesStorage().b.executeFast("DELETE FROM stickersets2 WHERE date < " + currentTimeMillis).stepThis().dispose();
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                case 5:
                    r9.getNotificationCenter().k(84, new Object[0]);
                    r9.getNotificationCenter().k(85, new Object[0]);
                    r9.getNotificationCenter().k(86, new Object[0]);
                    r9.getNotificationCenter().k(87, new Object[0]);
                    return;
                case 6:
                    r9.getMediaDataController().Z0(false, false, true, 2);
                    return;
                case 7:
                    r9.n1();
                    ex7.e().k(ex7.e5, new Object[0]);
                    return;
                case 8:
                    try {
                        r9.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = 0").stepThis().dispose();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                case 9:
                    r9.getUserConfig().Z = true;
                    r9.getUserConfig().s = (int) (System.currentTimeMillis() / 1000);
                    r9.getUserConfig().u(false);
                    return;
                case 10:
                    r9.getNotificationCenter().k(ex7.r3, new Object[0]);
                    return;
                case 11:
                    r9.A1 = false;
                    return;
                case 12:
                    r9.A1 = false;
                    t9f userConfig = r9.getUserConfig();
                    userConfig.w = true;
                    userConfig.u(false);
                    return;
                case 13:
                    try {
                        r9.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE type = 3").stepThis().dispose();
                        return;
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                        return;
                    }
                case 14:
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    zz6 zz6Var = this.b;
                    long e3 = zz6Var.getUserConfig().e();
                    try {
                        ArrayList arrayList11 = new ArrayList();
                        ArrayList arrayList12 = new ArrayList();
                        SQLiteCursor queryFinalized3 = zz6Var.getMessagesStorage().b.queryFinalized("SELECT did, type, rating FROM chat_hints WHERE 1 ORDER BY rating DESC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long j3 = e3;
                            long longValue = queryFinalized3.longValue(i8);
                            if (longValue == j3) {
                                e3 = j3;
                            } else {
                                int intValue = queryFinalized3.intValue(1);
                                mvc mvcVar = new mvc();
                                zz6 zz6Var2 = zz6Var;
                                ArrayList arrayList13 = arrayList9;
                                mvcVar.rating = queryFinalized3.doubleValue(2);
                                if (longValue > 0) {
                                    llc llcVar = new llc();
                                    mvcVar.peer = llcVar;
                                    llcVar.user_id = longValue;
                                    arrayList11.add(Long.valueOf(longValue));
                                } else {
                                    jlc jlcVar = new jlc();
                                    mvcVar.peer = jlcVar;
                                    long j4 = -longValue;
                                    jlcVar.chat_id = j4;
                                    arrayList12.add(Long.valueOf(j4));
                                }
                                if (intValue == 0) {
                                    arrayList5.add(mvcVar);
                                } else if (intValue == 1) {
                                    arrayList6.add(mvcVar);
                                } else if (intValue == 2) {
                                    arrayList8.add(mvcVar);
                                } else if (intValue == 3) {
                                    arrayList7.add(mvcVar);
                                }
                                i8 = 0;
                                zz6Var = zz6Var2;
                                e3 = j3;
                                arrayList9 = arrayList13;
                            }
                        }
                        zz6 zz6Var3 = zz6Var;
                        ArrayList arrayList14 = arrayList9;
                        queryFinalized3.dispose();
                        if (arrayList11.isEmpty()) {
                            arrayList = arrayList14;
                        } else {
                            arrayList = arrayList14;
                            zz6Var3.getMessagesStorage().o0(arrayList11, arrayList, false);
                        }
                        if (!arrayList12.isEmpty()) {
                            zz6Var3.getMessagesStorage().T(TextUtils.join(",", arrayList12), arrayList10);
                        }
                        nm.h3(new di7((Object) zz6Var3, (Object) arrayList, (Object) arrayList10, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (Object) arrayList8, (byte) 14));
                        return;
                    } catch (Exception e4) {
                        ug4.g(e4, true);
                        return;
                    }
                case 15:
                    zz6 zz6Var4 = this.b;
                    try {
                        try {
                            SQLiteCursor queryFinalized4 = zz6Var4.getMessagesStorage().b.queryFinalized("SELECT data, hash, date FROM reactions", new Object[0]);
                            try {
                                try {
                                    if (queryFinalized4.next()) {
                                        NativeByteBuffer byteBufferValue = queryFinalized4.byteBufferValue(0);
                                        if (byteBufferValue != null) {
                                            int readInt32 = byteBufferValue.readInt32(false);
                                            arrayList2 = new ArrayList(readInt32);
                                            for (int i9 = 0; i9 < readInt32; i9++) {
                                                try {
                                                    int readInt322 = byteBufferValue.readInt32(false);
                                                    if (-1065882623 != readInt322) {
                                                        int i10 = lsb.a;
                                                        lsbVar = null;
                                                    } else {
                                                        lsbVar = new lsb();
                                                    }
                                                    arrayList2.add((lsb) TLObject.TLdeserialize("availableReaction", lsbVar, (InputSerializedData) byteBufferValue, readInt322, true));
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    sQLiteCursor2 = queryFinalized4;
                                                    i3 = 0;
                                                    ug4.g(e, false);
                                                    if (sQLiteCursor2 != null) {
                                                        sQLiteCursor2.dispose();
                                                    }
                                                    i2 = i3;
                                                    i = 0;
                                                    arrayList3 = arrayList2;
                                                    nm.h3(new jx6(zz6Var4, arrayList3, i2, i, (byte) 0));
                                                    return;
                                                }
                                            }
                                            byteBufferValue.reuse();
                                            arrayList4 = arrayList2;
                                        }
                                        i3 = queryFinalized4.intValue(1);
                                        try {
                                            i4 = queryFinalized4.intValue(2);
                                            i8 = i3;
                                        } catch (Exception e6) {
                                            e = e6;
                                            arrayList2 = arrayList4;
                                            sQLiteCursor2 = queryFinalized4;
                                            ug4.g(e, false);
                                            if (sQLiteCursor2 != null) {
                                            }
                                            i2 = i3;
                                            i = 0;
                                            arrayList3 = arrayList2;
                                            nm.h3(new jx6(zz6Var4, arrayList3, i2, i, (byte) 0));
                                            return;
                                        }
                                    } else {
                                        i4 = 0;
                                    }
                                    queryFinalized4.dispose();
                                    i = i4;
                                    i2 = i8;
                                    arrayList3 = arrayList4;
                                } catch (Throwable th) {
                                    th = th;
                                    sQLiteCursor2 = queryFinalized4;
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Exception e7) {
                                e = e7;
                                arrayList2 = arrayList4;
                                i3 = 0;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            arrayList2 = null;
                        }
                        nm.h3(new jx6(zz6Var4, arrayList3, i2, i, (byte) 0));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                case 16:
                    zz6 zz6Var5 = this.b;
                    try {
                        try {
                            queryFinalized2 = zz6Var5.getMessagesStorage().b.queryFinalized("SELECT data, hash, date FROM attach_menu_bots", new Object[0]);
                        } catch (Exception e9) {
                            e = e9;
                            esbVar = null;
                            i5 = 0;
                            j = 0;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        try {
                            if (queryFinalized2.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    csb a = csb.a(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                    esbVar2 = a instanceof esb ? (esb) a : null;
                                    byteBufferValue2.reuse();
                                }
                                j = queryFinalized2.longValue(1);
                                try {
                                    esbVar = esbVar2;
                                    j2 = j;
                                    i7 = queryFinalized2.intValue(2);
                                } catch (Exception e10) {
                                    e = e10;
                                    esbVar = esbVar2;
                                    sQLiteCursor = queryFinalized2;
                                    i5 = 0;
                                    ug4.g(e, false);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    i6 = i5;
                                    zz6Var5.y1(esbVar, j, i6, true);
                                    return;
                                }
                            } else {
                                esbVar = null;
                                i7 = 0;
                                j2 = 0;
                            }
                            if (esbVar != null) {
                                try {
                                    ArrayList arrayList15 = new ArrayList();
                                    for (int i11 = 0; i11 < esbVar.bots.size(); i11++) {
                                        arrayList15.add(Long.valueOf(esbVar.bots.get(i11).bot_id));
                                    }
                                    esbVar.users.addAll(zz6Var5.getMessagesStorage().m0(arrayList15));
                                } catch (Exception e11) {
                                    e = e11;
                                    sQLiteCursor = queryFinalized2;
                                    i5 = i7;
                                    j = j2;
                                    ug4.g(e, false);
                                    if (sQLiteCursor != null) {
                                    }
                                    i6 = i5;
                                    zz6Var5.y1(esbVar, j, i6, true);
                                    return;
                                }
                            }
                            queryFinalized2.dispose();
                            i6 = i7;
                            j = j2;
                        } catch (Exception e12) {
                            e = e12;
                            esbVar = esbVar2;
                            j = 0;
                        }
                        zz6Var5.y1(esbVar, j, i6, true);
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLiteCursor = queryFinalized2;
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th;
                    }
                case 17:
                    try {
                        r9.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                default:
                    try {
                        queryFinalized = r9.getMessagesStorage().b.queryFinalized("SELECT data, date FROM premium_promo", new Object[0]);
                    } catch (Exception e13) {
                        e = e13;
                        tL_help_premiumPromo = null;
                    }
                    try {
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(0);
                            if (byteBufferValue3 != null) {
                                TLRPC.TL_help_premiumPromo TLdeserialize = TLRPC.TL_help_premiumPromo.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), true);
                                byteBufferValue3.reuse();
                                tL_help_premiumPromo3 = TLdeserialize;
                            }
                            i8 = queryFinalized.intValue(1);
                            tL_help_premiumPromo2 = tL_help_premiumPromo3;
                        }
                        queryFinalized.dispose();
                        r5 = tL_help_premiumPromo2;
                    } catch (Exception e14) {
                        e = e14;
                        TLRPC.TL_help_premiumPromo tL_help_premiumPromo4 = tL_help_premiumPromo3;
                        sQLiteCursor3 = queryFinalized;
                        tL_help_premiumPromo = tL_help_premiumPromo4;
                        ug4.g(e, false);
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                        }
                        r5 = tL_help_premiumPromo;
                        r9.z1(r5, i8, true);
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        r5 = queryFinalized;
                        if (r5 != 0) {
                            r5.dispose();
                        }
                        throw th;
                    }
                    r9.z1(r5, i8, true);
                    return;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
