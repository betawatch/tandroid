// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ld7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;

    public /* synthetic */ ld7(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 5;
        byte b3 = 2;
        byte b4 = 6;
        byte b5 = 4;
        byte b6 = 3;
        final byte b7 = 1;
        final byte b8 = 0;
        final gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.C2 = false;
                if (tLObject instanceof r9d) {
                    gj7Var.D2 = ((r9d) tLObject).expires;
                } else if (tLObject instanceof q9d) {
                    q9d q9dVar = (q9d) tLObject;
                    gj7Var.D2 = q9dVar.expires;
                    nm.h3(new d77(gj7Var, q9dVar, (byte) 11));
                } else {
                    gj7Var.D2 = gj7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                gj7Var.c4.edit().putInt("nextTosCheckTime", gj7Var.D2).commit();
                break;
            case 1:
                if (tL_error == null) {
                    x9d x9dVar = (x9d) tLObject;
                    gj7Var.d4(x9dVar.pts, -1, x9dVar.pts_count);
                    break;
                }
                break;
            case 2:
                gj7Var.getClass();
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    qzc b22 = gj7Var.b2(Long.valueOf(gj7Var.getUserConfig().e()));
                    if (b22 == null) {
                        b22 = gj7Var.getUserConfig().f();
                        gj7Var.p4(b22, true, false);
                    } else {
                        gj7Var.getUserConfig().v(b22);
                    }
                    if (b22 != null) {
                        vgd vgdVar = (vgd) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = vgdVar.photo.sizes;
                        TLRPC.PhotoSize y = og4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = og4.y(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b22.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = vgdVar.photo.id;
                        if (y != null) {
                            tL_userProfilePhoto.photo_small = y.location;
                        }
                        if (y2 != null) {
                            tL_userProfilePhoto.photo_big = y2.location;
                        }
                        gj7Var.W0(b22.id).f();
                        gj7Var.W0(b22.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b22);
                        gj7Var.getMessagesStorage().r1(arrayList2, null, false, true);
                        nm.h3(new sd7(gj7Var, (byte) 22));
                        break;
                    }
                }
                break;
            case 4:
                gj7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        if (arrayList3.get(i) instanceof qzc) {
                            arrayList4.add((qzc) arrayList3.get(i));
                        }
                    }
                    gj7Var.getMessagesController().q4(arrayList4, false);
                    break;
                }
                break;
            case 5:
                gj7Var.getClass();
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    nm.h3(new ae7(gj7Var, tLObject, b6));
                    break;
                }
                break;
            case 7:
                nm.h3(new ae7(gj7Var, tLObject, b5));
                break;
            case 8:
                gj7Var.getClass();
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    break;
                }
                break;
            case 9:
                if (tL_error == null) {
                    gj7Var.H2 = System.currentTimeMillis();
                    gj7Var.K2 = false;
                    gj7Var.J2 = (byte) 0;
                } else {
                    long j = gj7Var.H2;
                    if (j != 0) {
                        gj7Var.H2 = j + 5000;
                    }
                }
                gj7Var.I2 = 0;
                break;
            case 10:
                if (tL_error == null) {
                    gj7Var.K2 = true;
                } else {
                    long j2 = gj7Var.H2;
                    if (j2 != 0) {
                        gj7Var.H2 = j2 + 5000;
                    }
                }
                gj7Var.I2 = 0;
                break;
            case 11:
                gj7Var.getClass();
                nm.h3(new ae7(gj7Var, tLObject, (byte) 7));
                break;
            case 12:
                gj7Var.getClass();
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    nm.h3(new yg7(gj7Var, b4));
                    break;
                }
                break;
            case 13:
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    nm.h3(new yg7(gj7Var, b5));
                    break;
                }
                break;
            case 14:
                nm.h3(new ae7(gj7Var, tLObject, b4));
                break;
            case 15:
                nm.h3(new ae7(gj7Var, tLObject, b2));
                break;
            case 16:
                gj7Var.getClass();
                if (tL_error == null) {
                    x9d x9dVar2 = (x9d) tLObject;
                    gj7Var.d4(x9dVar2.pts, -1, x9dVar2.pts_count);
                    break;
                }
                break;
            case 17:
                gj7Var.getClass();
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    nm.h3(new yg7(gj7Var, b6));
                    break;
                }
                break;
            case 18:
                nm.h3(new ae7(gj7Var, tLObject, b8));
                break;
            case 19:
                byte b9 = 12;
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (b8 < vector.objects.size()) {
                        arrayList5.add((zxb) vector.objects.get(b8));
                        b8++;
                    }
                    xl7 messagesStorage = gj7Var.getMessagesStorage();
                    messagesStorage.a.b(new jg7(messagesStorage, arrayList5, new sd7(gj7Var, b6), b9));
                    break;
                } else if (tLObject instanceof dbd) {
                    dbd dbdVar = (dbd) tLObject;
                    boolean z = gj7Var.s4;
                    boolean z2 = dbdVar.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = gj7Var.d4.edit();
                        gj7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        nm.h3(new sd7(gj7Var, b5));
                    }
                    xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                    messagesStorage2.a.b(new jg7(messagesStorage2, dbdVar.filters, new sd7(gj7Var, b2), b9));
                    break;
                } else {
                    nm.h3(new sd7(gj7Var, b4));
                    break;
                }
            case 20:
                if (tLObject instanceof h9d) {
                    final h9d h9dVar = (h9d) tLObject;
                    nm.h3(new Runnable() { // from class: se7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b10 = b8;
                            h9d h9dVar2 = h9dVar;
                            gj7 gj7Var2 = gj7Var;
                            switch (b10) {
                                case 0:
                                    gj7Var2.Z4 = false;
                                    gj7Var2.K3 = l01.f(0, h9dVar2);
                                    gj7Var2.d4.edit().putString("peerColors", gj7Var2.K3.toString()).apply();
                                    break;
                                default:
                                    gj7Var2.a5 = false;
                                    gj7Var2.L3 = l01.f(1, h9dVar2);
                                    gj7Var2.d4.edit().putString("profilePeerColors", gj7Var2.L3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 21:
                if (tLObject instanceof h9d) {
                    final h9d h9dVar2 = (h9d) tLObject;
                    nm.h3(new Runnable() { // from class: se7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b10 = b7;
                            h9d h9dVar22 = h9dVar2;
                            gj7 gj7Var2 = gj7Var;
                            switch (b10) {
                                case 0:
                                    gj7Var2.Z4 = false;
                                    gj7Var2.K3 = l01.f(0, h9dVar22);
                                    gj7Var2.d4.edit().putString("peerColors", gj7Var2.K3.toString()).apply();
                                    break;
                                default:
                                    gj7Var2.a5 = false;
                                    gj7Var2.L3 = l01.f(1, h9dVar22);
                                    gj7Var2.d4.edit().putString("profilePeerColors", gj7Var2.L3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 22:
                gj7Var.f2 = false;
                if (tL_error == null) {
                    kid kidVar = (kid) tLObject;
                    gj7Var.getMessagesStorage().N1(kidVar.date);
                    gj7Var.getMessagesStorage().O1(kidVar.pts);
                    gj7Var.getMessagesStorage().Q1(kidVar.seq);
                    gj7Var.getMessagesStorage().P1(kidVar.qts);
                    for (int i2 = 0; i2 < 3; i2++) {
                        gj7Var.g4(i2, 2);
                    }
                    xl7 messagesStorage3 = gj7Var.getMessagesStorage();
                    xl7 messagesStorage4 = gj7Var.getMessagesStorage();
                    messagesStorage4.J();
                    int i3 = messagesStorage4.w;
                    xl7 messagesStorage5 = gj7Var.getMessagesStorage();
                    messagesStorage5.J();
                    int i4 = messagesStorage5.r;
                    xl7 messagesStorage6 = gj7Var.getMessagesStorage();
                    messagesStorage6.J();
                    int i5 = messagesStorage6.n;
                    xl7 messagesStorage7 = gj7Var.getMessagesStorage();
                    messagesStorage7.J();
                    messagesStorage3.F1(i3, i4, i5, messagesStorage7.s);
                    break;
                } else if (tL_error.code != 401) {
                    gj7Var.h3();
                    break;
                }
                break;
            case 23:
                nm.h3(new ae7(gj7Var, tLObject, b7));
                break;
            case 24:
                gj7 gj7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = gj7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = gj7Var2.U;
                if (tLObject != null) {
                    vcd vcdVar = (vcd) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    for (int i6 = 0; i6 < vcdVar.dialogs.size(); i6++) {
                        yxb yxbVar = vcdVar.dialogs.get(i6);
                        fj3.w(yxbVar);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(yxbVar.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(yxbVar.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (yxbVar.peer.channel_id != 0) {
                                gxc gxcVar = new gxc();
                                gxcVar.channel_id = yxbVar.peer.channel_id;
                                gxcVar.max_id = yxbVar.read_inbox_max_id;
                                gxcVar.still_unread_count = yxbVar.unread_count;
                                arrayList6.add(gxcVar);
                            } else {
                                lxc lxcVar = new lxc();
                                lxcVar.peer = yxbVar.peer;
                                lxcVar.max_id = yxbVar.read_inbox_max_id;
                                arrayList6.add(lxcVar);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(yxbVar.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(yxbVar.read_outbox_max_id, num2.intValue())));
                        if (yxbVar.read_outbox_max_id > num2.intValue()) {
                            if (yxbVar.peer.channel_id != 0) {
                                hxc hxcVar = new hxc();
                                hxcVar.channel_id = yxbVar.peer.channel_id;
                                hxcVar.max_id = yxbVar.read_outbox_max_id;
                                arrayList6.add(hxcVar);
                            } else {
                                mxc mxcVar = new mxc();
                                mxcVar.peer = yxbVar.peer;
                                mxcVar.max_id = yxbVar.read_outbox_max_id;
                                arrayList6.add(mxcVar);
                            }
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        gj7Var2.e4(arrayList6, null, null, false, 0);
                        break;
                    }
                }
                break;
            case 25:
                gj7Var.getClass();
                nm.h3(new ae7(gj7Var, tLObject, b3));
                break;
            case 26:
                if (tL_error == null && (tLObject instanceof x9d)) {
                    x9d x9dVar3 = (x9d) tLObject;
                    gj7Var.d4(x9dVar3.pts, -1, x9dVar3.pts_count);
                    break;
                }
                break;
            default:
                nm.h3(new yg7(gj7Var, (byte) 20));
                break;
        }
    }
}
