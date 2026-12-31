// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ja7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;

    public /* synthetic */ ja7(gg7 gg7Var, byte b) {
        this.a = b;
        this.b = gg7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 2;
        byte b4 = 13;
        byte b5 = 3;
        final byte b6 = 1;
        final byte b7 = 0;
        final gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.getClass();
                pm.h3(new ka7(gg7Var, tLObject, b5));
                break;
            case 1:
                if (jxbVar == null && (tLObject instanceof xkd)) {
                    xkd xkdVar = (xkd) tLObject;
                    gg7Var.b4(xkdVar.pts, -1, xkdVar.pts_count);
                    break;
                }
                break;
            case 2:
                gg7Var.C2 = false;
                if (tLObject instanceof rkd) {
                    gg7Var.D2 = ((rkd) tLObject).expires;
                } else if (tLObject instanceof qkd) {
                    qkd qkdVar = (qkd) tLObject;
                    gg7Var.D2 = qkdVar.expires;
                    pm.h3(new a27(gg7Var, qkdVar, b2));
                } else {
                    gg7Var.D2 = gg7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                gg7Var.c4.edit().putInt("nextTosCheckTime", gg7Var.D2).commit();
                break;
            case 3:
                if (jxbVar == null) {
                    xkd xkdVar2 = (xkd) tLObject;
                    gg7Var.b4(xkdVar2.pts, -1, xkdVar2.pts_count);
                    break;
                }
                break;
            case 4:
                gg7Var.getClass();
                if (jxbVar == null) {
                    gg7Var.d4((g8d) tLObject, false);
                    break;
                }
                break;
            case 5:
                if (jxbVar == null) {
                    s8d b22 = gg7Var.b2(Long.valueOf(gg7Var.getUserConfig().e()));
                    if (b22 == null) {
                        b22 = gg7Var.getUserConfig().f();
                        gg7Var.n4(b22, true, false);
                    } else {
                        gg7Var.getUserConfig().v(b22);
                    }
                    if (b22 != null) {
                        jsd jsdVar = (jsd) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = jsdVar.photo.sizes;
                        TLRPC.PhotoSize y = le4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = le4.y(arrayList, 1000, false, null, false);
                        r9d r9dVar = new r9d();
                        b22.photo = r9dVar;
                        r9dVar.photo_id = jsdVar.photo.id;
                        if (y != null) {
                            r9dVar.photo_small = y.location;
                        }
                        if (y2 != null) {
                            r9dVar.photo_big = y2.location;
                        }
                        gg7Var.W0(b22.id).f();
                        gg7Var.W0(b22.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b22);
                        gg7Var.getMessagesStorage().s1(arrayList2, null, false, true);
                        pm.h3(new xa7(gg7Var, b4));
                        break;
                    }
                }
                break;
            case 6:
                gg7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        if (arrayList3.get(i) instanceof s8d) {
                            arrayList4.add((s8d) arrayList3.get(i));
                        }
                    }
                    gg7Var.getMessagesController().o4(arrayList4, false);
                    break;
                }
                break;
            case 7:
                gg7Var.getClass();
                if (tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    break;
                }
                break;
            case 8:
                if (jxbVar == null) {
                    pm.h3(new ka7(gg7Var, tLObject, (byte) 4));
                    break;
                }
                break;
            case 9:
                pm.h3(new ka7(gg7Var, tLObject, (byte) 5));
                break;
            case 10:
                gg7Var.getClass();
                if (tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    break;
                }
                break;
            case 11:
                if (jxbVar == null) {
                    gg7Var.H2 = System.currentTimeMillis();
                    gg7Var.K2 = false;
                    gg7Var.J2 = (byte) 0;
                } else {
                    long j = gg7Var.H2;
                    if (j != 0) {
                        gg7Var.H2 = j + 5000;
                    }
                }
                gg7Var.I2 = 0;
                break;
            case 12:
                if (jxbVar == null) {
                    gg7Var.K2 = true;
                } else {
                    long j2 = gg7Var.H2;
                    if (j2 != 0) {
                        gg7Var.H2 = j2 + 5000;
                    }
                }
                gg7Var.I2 = 0;
                break;
            case 13:
                gg7Var.getClass();
                pm.h3(new ka7(gg7Var, tLObject, b7));
                break;
            case 14:
                gg7Var.getClass();
                if (tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    pm.h3(new xa7(gg7Var, (byte) 29));
                    break;
                }
                break;
            case 15:
                if (tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    pm.h3(new je7(gg7Var, (byte) 3));
                    break;
                }
                break;
            case 16:
                pm.h3(new ka7(gg7Var, tLObject, b6));
                break;
            case 17:
                pm.h3(new ka7(gg7Var, tLObject, (byte) 6));
                break;
            case 18:
                gg7Var.getClass();
                if (jxbVar == null) {
                    xkd xkdVar3 = (xkd) tLObject;
                    gg7Var.b4(xkdVar3.pts, -1, xkdVar3.pts_count);
                    break;
                }
                break;
            case 19:
                gg7Var.getClass();
                if (tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    pm.h3(new je7(gg7Var, (byte) 1));
                    break;
                }
                break;
            case 20:
                pm.h3(new ka7(gg7Var, tLObject, (byte) 7));
                break;
            case 21:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (b7 < vector.objects.size()) {
                        arrayList5.add((rub) vector.objects.get(b7));
                        b7++;
                    }
                    wi7 messagesStorage = gg7Var.getMessagesStorage();
                    messagesStorage.a.b(new xc7(messagesStorage, arrayList5, new je7(gg7Var, (byte) 16), b4));
                    break;
                } else if (tLObject instanceof emd) {
                    emd emdVar = (emd) tLObject;
                    boolean z = gg7Var.s4;
                    boolean z2 = emdVar.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = gg7Var.d4.edit();
                        gg7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        pm.h3(new je7(gg7Var, (byte) 17));
                    }
                    wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                    messagesStorage2.a.b(new xc7(messagesStorage2, emdVar.filters, new je7(gg7Var, (byte) 18), b4));
                    break;
                } else {
                    pm.h3(new je7(gg7Var, (byte) 19));
                    break;
                }
            case 22:
                if (tLObject instanceof ekd) {
                    final ekd ekdVar = (ekd) tLObject;
                    pm.h3(new Runnable() { // from class: ub7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b8 = b6;
                            ekd ekdVar2 = ekdVar;
                            gg7 gg7Var2 = gg7Var;
                            switch (b8) {
                                case 0:
                                    gg7Var2.a5 = false;
                                    gg7Var2.L3 = a01.f(1, ekdVar2);
                                    gg7Var2.d4.edit().putString("profilePeerColors", gg7Var2.L3.toString()).apply();
                                    break;
                                default:
                                    gg7Var2.Z4 = false;
                                    gg7Var2.K3 = a01.f(0, ekdVar2);
                                    gg7Var2.d4.edit().putString("peerColors", gg7Var2.K3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 23:
                if (tLObject instanceof ekd) {
                    final ekd ekdVar2 = (ekd) tLObject;
                    pm.h3(new Runnable() { // from class: ub7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b8 = b7;
                            ekd ekdVar22 = ekdVar2;
                            gg7 gg7Var2 = gg7Var;
                            switch (b8) {
                                case 0:
                                    gg7Var2.a5 = false;
                                    gg7Var2.L3 = a01.f(1, ekdVar22);
                                    gg7Var2.d4.edit().putString("profilePeerColors", gg7Var2.L3.toString()).apply();
                                    break;
                                default:
                                    gg7Var2.Z4 = false;
                                    gg7Var2.K3 = a01.f(0, ekdVar22);
                                    gg7Var2.d4.edit().putString("peerColors", gg7Var2.K3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 24:
                gg7Var.f2 = false;
                if (jxbVar == null) {
                    ztd ztdVar = (ztd) tLObject;
                    gg7Var.getMessagesStorage().O1(ztdVar.date);
                    gg7Var.getMessagesStorage().P1(ztdVar.pts);
                    gg7Var.getMessagesStorage().R1(ztdVar.seq);
                    gg7Var.getMessagesStorage().Q1(ztdVar.qts);
                    for (int i2 = 0; i2 < 3; i2++) {
                        gg7Var.e4(i2, 2);
                    }
                    wi7 messagesStorage3 = gg7Var.getMessagesStorage();
                    wi7 messagesStorage4 = gg7Var.getMessagesStorage();
                    messagesStorage4.K();
                    int i3 = messagesStorage4.w;
                    wi7 messagesStorage5 = gg7Var.getMessagesStorage();
                    messagesStorage5.K();
                    int i4 = messagesStorage5.r;
                    wi7 messagesStorage6 = gg7Var.getMessagesStorage();
                    messagesStorage6.K();
                    int i5 = messagesStorage6.n;
                    wi7 messagesStorage7 = gg7Var.getMessagesStorage();
                    messagesStorage7.K();
                    messagesStorage3.G1(i3, i4, i5, messagesStorage7.s);
                    break;
                } else if (jxbVar.code != 401) {
                    gg7Var.f3();
                    break;
                }
                break;
            case 25:
                pm.h3(new ka7(gg7Var, tLObject, b3));
                break;
            case 26:
                gg7 gg7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = gg7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = gg7Var2.U;
                if (tLObject != null) {
                    ynd yndVar = (ynd) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    for (int i6 = 0; i6 < yndVar.dialogs.size(); i6++) {
                        qub qubVar = yndVar.dialogs.get(i6);
                        nth.w(qubVar);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(qubVar.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(qubVar.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (qubVar.peer.channel_id != 0) {
                                h6d h6dVar = new h6d();
                                h6dVar.channel_id = qubVar.peer.channel_id;
                                h6dVar.max_id = qubVar.read_inbox_max_id;
                                h6dVar.still_unread_count = qubVar.unread_count;
                                arrayList6.add(h6dVar);
                            } else {
                                m6d m6dVar = new m6d();
                                m6dVar.peer = qubVar.peer;
                                m6dVar.max_id = qubVar.read_inbox_max_id;
                                arrayList6.add(m6dVar);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(qubVar.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(qubVar.read_outbox_max_id, num2.intValue())));
                        if (qubVar.read_outbox_max_id > num2.intValue()) {
                            if (qubVar.peer.channel_id != 0) {
                                i6d i6dVar = new i6d();
                                i6dVar.channel_id = qubVar.peer.channel_id;
                                i6dVar.max_id = qubVar.read_outbox_max_id;
                                arrayList6.add(i6dVar);
                            } else {
                                n6d n6dVar = new n6d();
                                n6dVar.peer = qubVar.peer;
                                n6dVar.max_id = qubVar.read_outbox_max_id;
                                arrayList6.add(n6dVar);
                            }
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        gg7Var2.c4(arrayList6, null, null, false, 0);
                        break;
                    }
                }
                break;
            default:
                pm.h3(new je7(gg7Var, (byte) 20));
                break;
        }
    }
}
