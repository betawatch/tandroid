// default package

import android.content.Context;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ sc2(wx5 wx5Var, int i, long j, long j2, wu1 wu1Var, wue wueVar) {
        this.a = (byte) 0;
        this.e = wx5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = wu1Var;
        this.h = wueVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ba  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v7 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ox9 ox9Var;
        SQLiteCursor sQLiteCursor;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        StringBuilder sb;
        SQLitePreparedStatement executeFast;
        SQLiteCursor sQLiteCursor2;
        SQLiteDatabase sQLiteDatabase2;
        boolean z2;
        String str;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        long j = this.d;
        int i2 = 2;
        long j2 = this.c;
        int i3 = this.b;
        int i4 = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                int i5 = 4;
                wu1 wu1Var = (wu1) obj2;
                wue wueVar = (wue) obj;
                ((wx5) obj3).v();
                gg7 w1 = gg7.w1(i3);
                long j3 = this.c;
                long j4 = this.d;
                boolean t2 = w1.t2(j3, j4, null);
                vu7.o(i3).J(j3, j4, !t2);
                if (j41.a(wu1Var)) {
                    if (t2) {
                        i = 0;
                    } else {
                        i5 = 3;
                        i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                    j41.z(wu1Var, i5, i, wueVar).j();
                    return;
                }
                return;
            case 1:
                ad6 ad6Var = (ad6) obj3;
                jxb jxbVar = (jxb) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                ad6Var.b(i3);
                if ("BALANCE_TOO_LOW".equalsIgnoreCase(jxbVar.text)) {
                    Context context = ad6Var.getContext();
                    j63 j63Var = new j63();
                    long j5 = this.d;
                    long j6 = this.c;
                    new c2b(context, j63Var, j6, 17, "", new k50((Object) ad6Var, j5, (TLObject) tL_textWithEntities, j6, (byte) 6), ad6Var.Q).show();
                    return;
                }
                if (!"GROUPCALL_INVALID".equalsIgnoreCase(jxbVar.text)) {
                    new j41(ad6Var.b, new j63()).f0(jxbVar, true);
                    return;
                }
                id6 id6Var = ad6Var.T;
                if (id6Var != null) {
                    id6Var.G();
                    return;
                }
                return;
            case 2:
                cw6 cw6Var = (cw6) obj3;
                qlb qlbVar = (qlb) obj2;
                dc7 dc7Var = (dc7) obj;
                qlb qlbVar2 = (qlb) cw6Var.B1.get(j2 + "_" + j);
                if (qlbVar2 != null) {
                    qlbVar = qlbVar2;
                }
                if (dc7Var != null) {
                    dc7Var.a(qlbVar);
                }
                cw6Var.getNotificationCenter().k(69, qlbVar, Integer.valueOf(i3));
                return;
            case 3:
                gg7 gg7Var = (gg7) obj3;
                h4c h4cVar = (h4c) obj2;
                int[] iArr = (int[]) obj;
                long j7 = this.d;
                if (j2 == 0) {
                    wi7 messagesStorage = gg7Var.getMessagesStorage();
                    messagesStorage.a.b(new yh7(messagesStorage, j7, (byte) 2));
                }
                l8e l8eVar = new l8e();
                l8eVar.peer = gg7Var.n1(j7);
                l8eVar.parent_peer = h4cVar;
                if (i3 == 0 && j2 == 0) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= gg7Var.J1().j.size()) {
                            ox9Var = null;
                        } else if (((ox9) gg7Var.J1().j.get(i6)).a == j7) {
                            ox9Var = (ox9) gg7Var.J1().j.get(i6);
                        } else {
                            i6++;
                        }
                    }
                    if (ox9Var != null) {
                        iArr[0] = Math.max(iArr[0], ox9Var.c);
                        px9 J1 = gg7Var.J1();
                        J1.g -= J1.i(j7);
                        J1.k();
                    }
                    int i7 = iArr[0];
                    if (i7 <= 0) {
                        i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                    l8eVar.max_id = i7;
                }
                gg7Var.getConnectionsManager().sendRequest(l8eVar, new lu0((Object) gg7Var, j7, (Object) iArr, (Object) h4cVar, (byte) 5), 64);
                return;
            case 4:
                wi7 wi7Var = (wi7) obj3;
                String str2 = (String) obj2;
                uq7 uq7Var = (uq7) obj;
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        sQLiteDatabase = wi7Var.b;
                        sb = new StringBuilder("DELETE FROM onchain_offer_intents WHERE used_at < ");
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        sb.append(currentTimeMillis - 1800000);
                        sb.append(" OR used_at > ");
                        sb.append(currentTimeMillis);
                        sQLiteDatabase.executeFast(sb.toString()).stepThis().dispose();
                        wi7Var = wi7Var;
                        SQLiteCursor queryFinalized = wi7Var.b.queryFinalized("SELECT random_id FROM onchain_offer_intents WHERE slug = ? AND amount = ? AND duration = ?", str2, Long.valueOf(j), Integer.valueOf(i3));
                        try {
                            try {
                                if (queryFinalized.next()) {
                                    try {
                                        j2 = queryFinalized.longValue(0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor = queryFinalized;
                                        z = true;
                                        sQLitePreparedStatement = null;
                                        try {
                                            wi7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            pm.h3(new uu(uq7Var, j2, (byte) 21));
                                            return;
                                        } catch (Throwable th) {
                                            th = th;
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                queryFinalized.dispose();
                                executeFast = wi7Var.b.executeFast("REPLACE INTO onchain_offer_intents VALUES(?, ?, ?, ?, ?)");
                            } catch (Exception e3) {
                                e = e3;
                                sQLiteCursor = queryFinalized;
                                z = true;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor = queryFinalized;
                            sQLitePreparedStatement = null;
                            if (sQLiteCursor != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        wi7Var = wi7Var;
                        z = true;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = null;
                        wi7Var.p(e, z);
                        if (sQLiteCursor != null) {
                        }
                        if (sQLitePreparedStatement != null) {
                        }
                        pm.h3(new uu(uq7Var, j2, (byte) 21));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                try {
                    executeFast.bindString(1, str2);
                    executeFast.bindLong(2, j);
                    executeFast.bindInteger(3, i3);
                    executeFast.bindLong(4, j2);
                    executeFast.bindLong(5, currentTimeMillis);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast;
                    z = true;
                    sQLiteCursor = null;
                    wi7Var.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    pm.h3(new uu(uq7Var, j2, (byte) 21));
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = executeFast;
                    sQLiteCursor = null;
                    if (sQLiteCursor != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                pm.h3(new uu(uq7Var, j2, (byte) 21));
                return;
            case 5:
                wi7 wi7Var2 = (wi7) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                try {
                    wi7Var2.b.beginTransaction();
                    int i8 = 0;
                    while (true) {
                        SQLiteDatabase sQLiteDatabase3 = wi7Var2.b;
                        if (i8 >= i2) {
                            sQLiteDatabase3.commitTransaction();
                            SQLiteDatabase sQLiteDatabase4 = wi7Var2.b;
                            if (sQLiteDatabase4 != null) {
                                sQLiteDatabase4.commitTransaction();
                                return;
                            }
                            return;
                        }
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase3.queryFinalized("SELECT data FROM " + (i8 == 0 ? "messages_v2" : "messages_topics") + " WHERE mid = " + i3 + " AND uid = " + j2, new Object[i4]);
                        try {
                            if (!queryFinalized2.next() || (byteBufferValue = queryFinalized2.byteBufferValue(i4)) == null) {
                                z2 = i4;
                                str = str4;
                            } else {
                                fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(i4), i4);
                                if (TLdeserialize != null) {
                                    z2 = i4;
                                    str = str4;
                                    kvd.b(TLdeserialize, byteBufferValue, wi7Var2.getUserConfig().n);
                                } else {
                                    z2 = i4;
                                    str = str4;
                                }
                                byteBufferValue.reuse();
                                if (TLdeserialize != null) {
                                    mfc mfcVar = TLdeserialize.media;
                                    if (mfcVar instanceof qgc) {
                                        qgc qgcVar = (qgc) mfcVar;
                                        if (str3 != null) {
                                            qgcVar.public_data = str3.isEmpty() ? null : str3;
                                            qgcVar.public_data_hash = j;
                                        }
                                        if (str != null) {
                                            qgcVar.chat_data = str.isEmpty() ? null : str;
                                        }
                                        SQLitePreparedStatement executeFast2 = wi7Var2.b.executeFast("UPDATE " + (i8 == 0 ? "messages_v2" : "messages_topics") + " SET data = ? WHERE mid = ? AND uid = ?");
                                        z77.G5(TLdeserialize);
                                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                        TLdeserialize.serializeToStream(nativeByteBuffer);
                                        executeFast2.requery();
                                        executeFast2.bindByteBuffer(1, nativeByteBuffer);
                                        executeFast2.bindInteger(2, i3);
                                        executeFast2.bindLong(3, j2);
                                        executeFast2.step();
                                        nativeByteBuffer.reuse();
                                        executeFast2.dispose();
                                    }
                                }
                            }
                            queryFinalized2.dispose();
                            i8++;
                            str4 = str;
                            i4 = z2;
                            i2 = 2;
                        } catch (Exception e6) {
                            e = e6;
                            sQLiteCursor2 = queryFinalized2;
                            try {
                                wi7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase5 = wi7Var2.b;
                                if (sQLiteDatabase5 != null) {
                                    sQLiteDatabase5.commitTransaction();
                                }
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th5) {
                                th = th5;
                                sQLiteDatabase2 = wi7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            sQLiteCursor2 = queryFinalized2;
                            sQLiteDatabase2 = wi7Var2.b;
                            if (sQLiteDatabase2 != null) {
                            }
                            if (sQLiteCursor2 != null) {
                            }
                            throw th;
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                    sQLiteCursor2 = null;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor2 = null;
                }
                break;
            case 6:
                nxc nxcVar = (nxc) obj3;
                hva hvaVar = (hva) obj2;
                String str5 = (String) obj;
                String str6 = nxcVar.slug;
                int i9 = this.b;
                mz7.q(i9, str6, true);
                String str7 = nxcVar.slug;
                long j8 = j2 != 0 ? j2 : j;
                ws7 f = ws7.f(i9);
                iz7 iz7Var = new iz7(new ss7[]{r19}, f);
                kz7 kz7Var = new kz7(str7, i9, j8, iz7Var);
                f.a(kz7Var, 1);
                pm.i3(iz7Var, 600000L);
                hvaVar.run();
                mz7.x(nxcVar, rf6.a0(null, null, 2131749281, str5), null);
                return;
            default:
                Context context2 = (Context) obj3;
                int i10 = this.b;
                qu0 g = qu0.g(i10);
                long j9 = this.c;
                g.f(context2, j9, this.d, new xg1((sy0[]) obj2, context2, i10, j9, (wue) obj, (byte) 2));
                return;
        }
    }

    public /* synthetic */ sc2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public /* synthetic */ sc2(ad6 ad6Var, int i, jxb jxbVar, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = ad6Var;
        this.b = i;
        this.f = jxbVar;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public /* synthetic */ sc2(cw6 cw6Var, long j, long j2, qlb qlbVar, dc7 dc7Var, int i) {
        this.a = (byte) 2;
        this.e = cw6Var;
        this.c = j;
        this.d = j2;
        this.f = qlbVar;
        this.h = dc7Var;
        this.b = i;
    }

    public /* synthetic */ sc2(gg7 gg7Var, long j, long j2, h4c h4cVar, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = gg7Var;
        this.c = j;
        this.d = j2;
        this.f = h4cVar;
        this.b = i;
        this.h = iArr;
    }

    public /* synthetic */ sc2(wi7 wi7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = wi7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public /* synthetic */ sc2(wi7 wi7Var, long j, String str, long j2, int i, uq7 uq7Var) {
        this.a = (byte) 4;
        this.e = wi7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = uq7Var;
    }
}
