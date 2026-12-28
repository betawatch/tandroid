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
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ be2(g16 g16Var, int i, long j, long j2, yv1 yv1Var, wie wieVar) {
        this.a = (byte) 0;
        this.e = g16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = yv1Var;
        this.h = wieVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ba  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        r1a r1aVar;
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
        int i2 = 2;
        long j = this.d;
        long j2 = this.c;
        int i3 = this.b;
        int i4 = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                int i5 = 4;
                yv1 yv1Var = (yv1) obj2;
                wie wieVar = (wie) obj;
                ((g16) obj3).v();
                gj7 w1 = gj7.w1(i3);
                long j3 = this.c;
                long j4 = this.d;
                boolean t2 = w1.t2(j3, j4, null);
                xx7.n(i3).G(j3, j4, !t2);
                if (u41.a(yv1Var)) {
                    if (t2) {
                        i = 0;
                    } else {
                        i5 = 3;
                        i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                    u41.z(yv1Var, i5, i, wieVar).j();
                    return;
                }
                return;
            case 1:
                kg6 kg6Var = (kg6) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                kg6Var.b(i3);
                if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                    Context context = kg6Var.getContext();
                    x73 x73Var = new x73();
                    long j5 = this.d;
                    long j6 = this.c;
                    new h7b(context, x73Var, j6, 17, "", new p50((Object) kg6Var, j5, (TLObject) tL_textWithEntities, j6, (byte) 6), kg6Var.Q).show();
                    return;
                }
                if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    new u41(kg6Var.b, new x73()).g0(tL_error, true);
                    return;
                }
                sg6 sg6Var = kg6Var.T;
                if (sg6Var != null) {
                    sg6Var.G();
                    return;
                }
                return;
            case 2:
                sy6 sy6Var = (sy6) obj3;
                oqb oqbVar = (oqb) obj2;
                we7 we7Var = (we7) obj;
                oqb oqbVar2 = (oqb) sy6Var.B1.get(j2 + "_" + j);
                if (oqbVar2 != null) {
                    oqbVar = oqbVar2;
                }
                if (we7Var != null) {
                    we7Var.a(oqbVar);
                }
                sy6Var.getNotificationCenter().k(69, oqbVar, Integer.valueOf(i3));
                return;
            case 3:
                gj7 gj7Var = (gj7) obj3;
                p5c p5cVar = (p5c) obj2;
                int[] iArr = (int[]) obj;
                long j7 = this.d;
                if (j2 == 0) {
                    xl7 messagesStorage = gj7Var.getMessagesStorage();
                    messagesStorage.a.b(new wk7(messagesStorage, j7, (byte) 1));
                }
                pwd pwdVar = new pwd();
                pwdVar.peer = gj7Var.n1(j7);
                pwdVar.parent_peer = p5cVar;
                if (i3 == 0 && j2 == 0) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= gj7Var.J1().j.size()) {
                            r1aVar = null;
                        } else if (((r1a) gj7Var.J1().j.get(i6)).a == j7) {
                            r1aVar = (r1a) gj7Var.J1().j.get(i6);
                        } else {
                            i6++;
                        }
                    }
                    if (r1aVar != null) {
                        iArr[0] = Math.max(iArr[0], r1aVar.c);
                        s1a J1 = gj7Var.J1();
                        J1.g -= J1.i(j7);
                        J1.k();
                    }
                    int i7 = iArr[0];
                    if (i7 <= 0) {
                        i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                    pwdVar.max_id = i7;
                }
                gj7Var.getConnectionsManager().sendRequest(pwdVar, new wu0(gj7Var, j7, (Object) iArr, (TLObject) p5cVar, (byte) 4), 64);
                return;
            case 4:
                xl7 xl7Var = (xl7) obj3;
                String str2 = (String) obj2;
                wt7 wt7Var = (wt7) obj;
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        sQLiteDatabase = xl7Var.b;
                        sb = new StringBuilder("DELETE FROM onchain_offer_intents WHERE used_at < ");
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        sb.append(currentTimeMillis - 1800000);
                        sb.append(" OR used_at > ");
                        sb.append(currentTimeMillis);
                        sQLiteDatabase.executeFast(sb.toString()).stepThis().dispose();
                        xl7Var = xl7Var;
                        SQLiteCursor queryFinalized = xl7Var.b.queryFinalized("SELECT random_id FROM onchain_offer_intents WHERE slug = ? AND amount = ? AND duration = ?", str2, Long.valueOf(j), Integer.valueOf(i3));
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
                                            xl7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            nm.h3(new tu(wt7Var, j2, (byte) 21));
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
                                executeFast = xl7Var.b.executeFast("REPLACE INTO onchain_offer_intents VALUES(?, ?, ?, ?, ?)");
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
                        xl7Var = xl7Var;
                        z = true;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = null;
                        xl7Var.p(e, z);
                        if (sQLiteCursor != null) {
                        }
                        if (sQLitePreparedStatement != null) {
                        }
                        nm.h3(new tu(wt7Var, j2, (byte) 21));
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
                    xl7Var.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    nm.h3(new tu(wt7Var, j2, (byte) 21));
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
                nm.h3(new tu(wt7Var, j2, (byte) 21));
                return;
            case 5:
                xl7 xl7Var2 = (xl7) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                try {
                    xl7Var2.b.beginTransaction();
                    int i8 = 0;
                    while (true) {
                        SQLiteDatabase sQLiteDatabase3 = xl7Var2.b;
                        if (i8 >= i2) {
                            sQLiteDatabase3.commitTransaction();
                            SQLiteDatabase sQLiteDatabase4 = xl7Var2.b;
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
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(i4), i4);
                                if (TLdeserialize != null) {
                                    z2 = i4;
                                    str = str4;
                                    TLdeserialize.readAttachPath(byteBufferValue, xl7Var2.getUserConfig().n);
                                } else {
                                    z2 = i4;
                                    str = str4;
                                }
                                byteBufferValue.reuse();
                                if (TLdeserialize != null) {
                                    TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                    if (messageMedia instanceof TLRPC.TL_messageMediaWidget) {
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) messageMedia;
                                        if (str3 != null) {
                                            tL_messageMediaWidget.public_data = str3.isEmpty() ? null : str3;
                                            tL_messageMediaWidget.public_data_hash = j;
                                        }
                                        if (str != null) {
                                            tL_messageMediaWidget.chat_data = str.isEmpty() ? null : str;
                                        }
                                        SQLitePreparedStatement executeFast2 = xl7Var2.b.executeFast("UPDATE " + (i8 == 0 ? "messages_v2" : "messages_topics") + " SET data = ? WHERE mid = ? AND uid = ?");
                                        xa7.F5(TLdeserialize);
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
                                xl7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase5 = xl7Var2.b;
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
                                sQLiteDatabase2 = xl7Var2.b;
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
                            sQLiteDatabase2 = xl7Var2.b;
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
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                zza zzaVar = (zza) obj2;
                String str5 = (String) obj;
                String str6 = tL_starGiftUnique.slug;
                int i9 = this.b;
                d28.q(i9, str6, true);
                String str7 = tL_starGiftUnique.slug;
                long j8 = j2 != 0 ? j2 : j;
                yv7 f = yv7.f(i9);
                z18 z18Var = new z18(new uv7[]{r19}, f);
                b28 b28Var = new b28(str7, i9, j8, z18Var);
                f.a(b28Var, 1);
                nm.i3(z18Var, 600000L);
                zzaVar.run();
                d28.x(tL_starGiftUnique, ki6.a0(null, null, 2131749281, str5), null);
                return;
            default:
                Context context2 = (Context) obj3;
                int i10 = this.b;
                bv0 g = bv0.g(i10);
                long j9 = this.c;
                g.f(context2, j9, this.d, new lh1((dz0[]) obj2, context2, i10, j9, (wie) obj, (byte) 2));
                return;
        }
    }

    public /* synthetic */ be2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public /* synthetic */ be2(kg6 kg6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = kg6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public /* synthetic */ be2(sy6 sy6Var, long j, long j2, oqb oqbVar, we7 we7Var, int i) {
        this.a = (byte) 2;
        this.e = sy6Var;
        this.c = j;
        this.d = j2;
        this.f = oqbVar;
        this.h = we7Var;
        this.b = i;
    }

    public /* synthetic */ be2(gj7 gj7Var, long j, long j2, p5c p5cVar, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = gj7Var;
        this.c = j;
        this.d = j2;
        this.f = p5cVar;
        this.b = i;
        this.h = iArr;
    }

    public /* synthetic */ be2(xl7 xl7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = xl7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public /* synthetic */ be2(xl7 xl7Var, long j, String str, long j2, int i, wt7 wt7Var) {
        this.a = (byte) 4;
        this.e = xl7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = wt7Var;
    }
}
