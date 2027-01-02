// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class h50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ h50(int i, long j, long j2, String str) {
        this.a = (byte) 2;
        this.b = i;
        this.e = str;
        this.c = j;
        this.d = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0228 A[Catch: Exception -> 0x027e, TryCatch #0 {Exception -> 0x027e, blocks: (B:13:0x003a, B:16:0x0091, B:18:0x00ce, B:20:0x00d4, B:25:0x00dc, B:31:0x00eb, B:35:0x00f8, B:37:0x00fc, B:39:0x012e, B:40:0x0137, B:42:0x0144, B:43:0x0135, B:47:0x0148, B:49:0x0159, B:51:0x016c, B:53:0x0178, B:54:0x0183, B:57:0x0190, B:59:0x0194, B:62:0x022e, B:63:0x0197, B:65:0x019b, B:68:0x01a7, B:70:0x0221, B:74:0x0228, B:76:0x022c, B:81:0x01b8, B:83:0x01c5, B:85:0x01d2, B:88:0x01e0, B:89:0x01ed, B:91:0x01f2, B:94:0x0203, B:97:0x0210, B:98:0x0219, B:100:0x023a, B:102:0x0242, B:104:0x0266, B:107:0x0270, B:110:0x00b4), top: B:12:0x003a }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor queryFinalized;
        long j;
        long j2;
        int i;
        int i2;
        long j3;
        byte b = this.a;
        int i3 = 0;
        int i4 = 2;
        long j4 = this.d;
        long j5 = this.c;
        int i5 = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                k50 k50Var = (k50) ((xy6) obj).c;
                String str = ojf.a;
                p93 p93Var = ((g64) k50Var).a.s;
                cl U = p93Var.U();
                p93Var.V(U, 1011, new o93(U, this.b, this.c, this.d));
                break;
            case 1:
                p93 p93Var2 = ((bg0) obj).b;
                sq sqVar = p93Var2.d;
                cl R = p93Var2.R(((xp5) sqVar.b).isEmpty() ? null : (c17) p1i.c((xp5) sqVar.b));
                p93Var2.V(R, 1006, new gh(R, this.b, this.c, this.d));
                break;
            case 2:
                jq7.f(i5).k(jq7.Z1, (String) obj, Long.valueOf(j5), Long.valueOf(j4));
                break;
            case 3:
                ut6 ut6Var = (ut6) obj;
                ut6Var.getClass();
                try {
                    int[] iArr = new int[9];
                    iArr[0] = -1;
                    iArr[1] = -1;
                    iArr[2] = -1;
                    iArr[3] = -1;
                    iArr[4] = -1;
                    iArr[5] = -1;
                    iArr[6] = -1;
                    iArr[7] = -1;
                    iArr[8] = -1;
                    int i6 = 8;
                    int[] iArr2 = new int[9];
                    iArr2[0] = -1;
                    iArr2[1] = -1;
                    iArr2[2] = -1;
                    iArr2[3] = -1;
                    iArr2[4] = -1;
                    iArr2[5] = -1;
                    iArr2[6] = -1;
                    iArr2[7] = -1;
                    iArr2[8] = -1;
                    int i7 = 7;
                    int[] iArr3 = new int[9];
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    iArr3[2] = 0;
                    iArr3[3] = 0;
                    iArr3[4] = 0;
                    iArr3[5] = 0;
                    iArr3[6] = 0;
                    iArr3[7] = 0;
                    iArr3[8] = 0;
                    long j6 = this.c;
                    long j7 = this.d;
                    if (j6 != 0) {
                        SQLiteDatabase sQLiteDatabase = ut6Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT type, count, old FROM media_counts_topics WHERE uid = " + j7 + " AND topic_id = " + j6, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = ut6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT type, count, old FROM media_counts_v2 WHERE uid = " + j7, new Object[0]);
                    }
                    while (queryFinalized.next()) {
                        int intValue = queryFinalized.intValue(0);
                        if (intValue >= 0 && intValue < 9) {
                            int intValue2 = queryFinalized.intValue(1);
                            iArr[intValue] = intValue2;
                            iArr2[intValue] = intValue2;
                            iArr3[intValue] = queryFinalized.intValue(2);
                        }
                    }
                    queryFinalized.dispose();
                    if (!pth.B(j7)) {
                        gce gceVar = new gce();
                        gceVar.peer = ut6Var.getMessagesController().n1(j7);
                        if (j6 != 0) {
                            if (j7 == ut6Var.getUserConfig().e()) {
                                gceVar.saved_peer_id = ut6Var.getMessagesController().n1(j6);
                            } else {
                                gceVar.top_msg_id = (int) j6;
                                gceVar.flags |= 1;
                            }
                        }
                        int i8 = 0;
                        boolean z = false;
                        while (i8 < 9) {
                            if (gceVar.peer == null) {
                                iArr[i8] = i3;
                            } else if (iArr[i8] == -1 || iArr3[i8] == 1) {
                                if (i8 == 0) {
                                    i = i3;
                                    gceVar.filters.add(new ohc());
                                } else {
                                    i = i3;
                                    if (i8 == 1) {
                                        gceVar.filters.add(new khc());
                                    } else if (i8 == i4) {
                                        gceVar.filters.add(new rhc());
                                    } else if (i8 == 3) {
                                        gceVar.filters.add(new shc());
                                    } else if (i8 == 4) {
                                        gceVar.filters.add(new mhc());
                                    } else {
                                        ArrayList<ihc> arrayList = gceVar.filters;
                                        if (i8 == 6) {
                                            i2 = i4;
                                            arrayList.add(new phc());
                                        } else {
                                            i2 = i4;
                                            if (i8 == i7) {
                                                arrayList.add(new thc());
                                            } else if (i8 == i6) {
                                                arrayList.add(new qhc());
                                            } else {
                                                arrayList.add(new lhc());
                                            }
                                        }
                                        if (iArr[i8] != -1) {
                                            z = true;
                                        } else if (iArr3[i8] == 1) {
                                            iArr[i8] = -1;
                                        }
                                        i8++;
                                        i4 = i2;
                                        i3 = i;
                                        i6 = 8;
                                        i7 = 7;
                                    }
                                }
                                i2 = i4;
                                if (iArr[i8] != -1) {
                                }
                                i8++;
                                i4 = i2;
                                i3 = i;
                                i6 = 8;
                                i7 = 7;
                            }
                            i = i3;
                            i2 = i4;
                            i8++;
                            i4 = i2;
                            i3 = i;
                            i6 = 8;
                            i7 = 7;
                        }
                        if (gceVar.filters.isEmpty()) {
                            j = j7;
                            j2 = j6;
                        } else {
                            ConnectionsManager connectionsManager = ut6Var.getConnectionsManager();
                            sq6 sq6Var = new sq6(ut6Var, iArr, j7, j6, (byte) 1);
                            ut6Var = ut6Var;
                            j = j7;
                            j2 = j6;
                            ut6Var.getConnectionsManager().bindRequestToGuid(connectionsManager.sendRequest(gceVar, sq6Var), i5);
                        }
                        if (!z || ut6Var.getConnectionsManager().getConnectionState() != 3) {
                            pm.h3(new yq6(ut6Var, j, j2, iArr2, (byte) 1));
                            break;
                        }
                    } else {
                        int i9 = 0;
                        while (i9 < 9) {
                            if (iArr[i9] == -1) {
                                SQLiteDatabase sQLiteDatabase3 = ut6Var.getMessagesStorage().b;
                                Locale locale3 = Locale.US;
                                SQLiteCursor queryFinalized2 = sQLiteDatabase3.queryFinalized("SELECT COUNT(mid) FROM media_v4 WHERE uid = " + j7 + " AND type = " + i9 + " LIMIT 1", new Object[0]);
                                if (queryFinalized2.next()) {
                                    iArr[i9] = queryFinalized2.intValue(0);
                                } else {
                                    iArr[i9] = 0;
                                }
                                queryFinalized2.dispose();
                                j3 = j6;
                                long j8 = j7;
                                ut6Var.M1(i9, iArr[i9], j8, j3);
                                j7 = j8;
                            } else {
                                j3 = j6;
                            }
                            i9++;
                            j6 = j3;
                        }
                        pm.h3(new yq6(ut6Var, j7, j6, iArr, (byte) 0));
                        break;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
                break;
            case 4:
                ((rd7) obj).p0(this.c, this.b, this.d);
                break;
            default:
                t5f t5fVar = (t5f) obj;
                long j9 = -j5;
                xvb g = t5fVar.g(j9, j4);
                if (g != null) {
                    g.unread_mentions_count = i5;
                    t5fVar.z(j9, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ h50(ih0 ih0Var, long j, long j2, int i, byte b) {
        this.a = b;
        this.e = ih0Var;
        this.c = j;
        this.d = j2;
        this.b = i;
    }

    public /* synthetic */ h50(Object obj, int i, long j, long j2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
