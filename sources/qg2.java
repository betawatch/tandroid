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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_deleteSavedHistory;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ qg2(d76 d76Var, int i, long j, long j2, wx1 wx1Var, z6c z6cVar) {
        this.a = (byte) 0;
        this.e = d76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = wx1Var;
        this.h = z6cVar;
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
        paa paaVar;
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
                wx1 wx1Var = (wx1) obj2;
                z6c z6cVar = (z6c) obj;
                ((d76) obj3).v();
                cq7 w1 = cq7.w1(i3);
                long j3 = this.c;
                long j4 = this.d;
                boolean t2 = w1.t2(j3, j4, null);
                t48.n(i3).G(j3, j4, !t2);
                if (b61.a(wx1Var)) {
                    if (t2) {
                        i = 0;
                    } else {
                        i5 = 3;
                        i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                    b61.z(wx1Var, i5, i, z6cVar).j();
                    return;
                }
                return;
            case 1:
                um6 um6Var = (um6) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                um6Var.b(i3);
                if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                    Context context = um6Var.getContext();
                    ab3 ab3Var = new ab3();
                    long j5 = this.d;
                    long j6 = this.c;
                    new thb(context, ab3Var, j6, 17, "", new g60((Object) um6Var, j5, (TLObject) tL_textWithEntities, j6, (byte) 6), um6Var.Q).show();
                    return;
                }
                if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    new b61(um6Var.b, new ab3()).g0(tL_error, true);
                    return;
                }
                cn6 cn6Var = um6Var.T;
                if (cn6Var != null) {
                    cn6Var.G();
                    return;
                }
                return;
            case 2:
                i57 i57Var = (i57) obj3;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) obj2;
                fm7 fm7Var = (fm7) obj;
                TL_bots.BotInfo botInfo2 = (TL_bots.BotInfo) i57Var.B1.get(j2 + "_" + j);
                if (botInfo2 != null) {
                    botInfo = botInfo2;
                }
                if (fm7Var != null) {
                    fm7Var.a(botInfo);
                }
                i57Var.getNotificationCenter().k(69, botInfo, Integer.valueOf(i3));
                return;
            case 3:
                cq7 cq7Var = (cq7) obj3;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
                int[] iArr = (int[]) obj;
                long j7 = this.d;
                if (j2 == 0) {
                    qs7 messagesStorage = cq7Var.getMessagesStorage();
                    messagesStorage.a.b(new tr7(messagesStorage, j7, (byte) 2));
                }
                TLMethod_messages_deleteSavedHistory tLMethod_messages_deleteSavedHistory = new TLMethod_messages_deleteSavedHistory();
                tLMethod_messages_deleteSavedHistory.peer = cq7Var.n1(j7);
                tLMethod_messages_deleteSavedHistory.parent_peer = inputPeer;
                if (i3 == 0 && j2 == 0) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= cq7Var.J1().j.size()) {
                            paaVar = null;
                        } else if (((paa) cq7Var.J1().j.get(i6)).a == j7) {
                            paaVar = (paa) cq7Var.J1().j.get(i6);
                        } else {
                            i6++;
                        }
                    }
                    if (paaVar != null) {
                        iArr[0] = Math.max(iArr[0], paaVar.c);
                        qaa J1 = cq7Var.J1();
                        J1.g -= J1.i(j7);
                        J1.k();
                    }
                    int i7 = iArr[0];
                    if (i7 <= 0) {
                        i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                    tLMethod_messages_deleteSavedHistory.max_id = i7;
                }
                cq7Var.getConnectionsManager().sendRequest(tLMethod_messages_deleteSavedHistory, new aw0(cq7Var, j7, (Object) iArr, (TLObject) inputPeer, (byte) 4), 64);
                return;
            case 4:
                qs7 qs7Var = (qs7) obj3;
                String str2 = (String) obj2;
                s08 s08Var = (s08) obj;
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        sQLiteDatabase = qs7Var.b;
                        sb = new StringBuilder("DELETE FROM onchain_offer_intents WHERE used_at < ");
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        sb.append(currentTimeMillis - 1800000);
                        sb.append(" OR used_at > ");
                        sb.append(currentTimeMillis);
                        sQLiteDatabase.executeFast(sb.toString()).stepThis().dispose();
                        qs7Var = qs7Var;
                        SQLiteCursor queryFinalized = qs7Var.b.queryFinalized("SELECT random_id FROM onchain_offer_intents WHERE slug = ? AND amount = ? AND duration = ?", str2, Long.valueOf(j), Integer.valueOf(i3));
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
                                            qs7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            cn.g3(new jv(s08Var, j2, (byte) 22));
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
                                executeFast = qs7Var.b.executeFast("REPLACE INTO onchain_offer_intents VALUES(?, ?, ?, ?, ?)");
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
                        qs7Var = qs7Var;
                        z = true;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = null;
                        qs7Var.p(e, z);
                        if (sQLiteCursor != null) {
                        }
                        if (sQLitePreparedStatement != null) {
                        }
                        cn.g3(new jv(s08Var, j2, (byte) 22));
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
                    qs7Var.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    cn.g3(new jv(s08Var, j2, (byte) 22));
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
                cn.g3(new jv(s08Var, j2, (byte) 22));
                return;
            case 5:
                qs7 qs7Var2 = (qs7) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                try {
                    qs7Var2.b.beginTransaction();
                    int i8 = 0;
                    while (true) {
                        SQLiteDatabase sQLiteDatabase3 = qs7Var2.b;
                        if (i8 >= i2) {
                            sQLiteDatabase3.commitTransaction();
                            SQLiteDatabase sQLiteDatabase4 = qs7Var2.b;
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
                                    TLdeserialize.readAttachPath(byteBufferValue, qs7Var2.getUserConfig().n);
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
                                        SQLitePreparedStatement executeFast2 = qs7Var2.b.executeFast("UPDATE " + (i8 == 0 ? "messages_v2" : "messages_topics") + " SET data = ? WHERE mid = ? AND uid = ?");
                                        qh7.E5(TLdeserialize);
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
                                qs7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase5 = qs7Var2.b;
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
                                sQLiteDatabase2 = qs7Var2.b;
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
                            sQLiteDatabase2 = qs7Var2.b;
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
                kab kabVar = (kab) obj2;
                String str5 = (String) obj;
                String str6 = tL_starGiftUnique.slug;
                int i9 = this.b;
                b98.q(i9, str6, true);
                String str7 = tL_starGiftUnique.slug;
                long j8 = j2 != 0 ? j2 : j;
                v28 f = v28.f(i9);
                w88 w88Var = new w88(new r28[]{r19}, f);
                z88 z88Var = new z88(str7, i9, j8, w88Var);
                f.a(z88Var, 1);
                cn.h3(w88Var, 600000L);
                kabVar.run();
                b98.x(tL_starGiftUnique, uo6.a0(null, null, 2131749281, str5), null);
                return;
            default:
                Context context2 = (Context) obj3;
                int i10 = this.b;
                fw0 g = fw0.g(i10);
                long j9 = this.c;
                g.f(context2, j9, this.d, new dj1((h01[]) obj2, context2, i10, j9, (z6c) obj, (byte) 2));
                return;
        }
    }

    public /* synthetic */ qg2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public /* synthetic */ qg2(um6 um6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = um6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public /* synthetic */ qg2(i57 i57Var, long j, long j2, TL_bots.BotInfo botInfo, fm7 fm7Var, int i) {
        this.a = (byte) 2;
        this.e = i57Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = fm7Var;
        this.b = i;
    }

    public /* synthetic */ qg2(cq7 cq7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = cq7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public /* synthetic */ qg2(qs7 qs7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = qs7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public /* synthetic */ qg2(qs7 qs7Var, long j, String str, long j2, int i, s08 s08Var) {
        this.a = (byte) 4;
        this.e = qs7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = s08Var;
    }
}
