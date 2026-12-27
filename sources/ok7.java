// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ok7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;

    public /* synthetic */ ok7(kq7 kq7Var, byte b) {
        this.a = b;
        this.b = kq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 2;
        byte b4 = 6;
        byte b5 = 5;
        byte b6 = 3;
        final byte b7 = 1;
        final byte b8 = 0;
        final kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.C2 = false;
                if (tLObject instanceof skc) {
                    kq7Var.D2 = ((skc) tLObject).expires;
                } else if (tLObject instanceof rkc) {
                    rkc rkcVar = (rkc) tLObject;
                    kq7Var.D2 = rkcVar.expires;
                    an.h3(new xd7(kq7Var, rkcVar, (byte) 11));
                } else {
                    kq7Var.D2 = kq7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                kq7Var.c4.edit().putInt("nextTosCheckTime", kq7Var.D2).commit();
                break;
            case 1:
                if (tL_error == null) {
                    ukc ukcVar = (ukc) tLObject;
                    kq7Var.d4(ukcVar.pts, -1, ukcVar.pts_count);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    TLRPC.User b22 = kq7Var.b2(Long.valueOf(kq7Var.getUserConfig().e()));
                    if (b22 == null) {
                        b22 = kq7Var.getUserConfig().f();
                        kq7Var.p4(b22, true, false);
                    } else {
                        kq7Var.getUserConfig().v(b22);
                    }
                    if (b22 != null) {
                        lpc lpcVar = (lpc) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = lpcVar.photo.sizes;
                        TLRPC.PhotoSize y = hk4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = hk4.y(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b22.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = lpcVar.photo.id;
                        if (y != null) {
                            tL_userProfilePhoto.photo_small = y.location;
                        }
                        if (y2 != null) {
                            tL_userProfilePhoto.photo_big = y2.location;
                        }
                        kq7Var.W0(b22.id).f();
                        kq7Var.W0(b22.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b22);
                        kq7Var.getMessagesStorage().r1(arrayList2, null, false, true);
                        an.h3(new sl7(kq7Var, (byte) 21));
                        break;
                    }
                }
                break;
            case 3:
                kq7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        if (arrayList3.get(i) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i));
                        }
                    }
                    kq7Var.getMessagesController().q4(arrayList4, false);
                    break;
                }
                break;
            case 4:
                kq7Var.getClass();
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    an.h3(new dl7(kq7Var, tLObject, b6));
                    break;
                }
                break;
            case 6:
                an.h3(new dl7(kq7Var, tLObject, b2));
                break;
            case 7:
                kq7Var.getClass();
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 8:
                if (tL_error == null) {
                    kq7Var.H2 = System.currentTimeMillis();
                    kq7Var.K2 = false;
                    kq7Var.J2 = (byte) 0;
                } else {
                    long j = kq7Var.H2;
                    if (j != 0) {
                        kq7Var.H2 = j + 5000;
                    }
                }
                kq7Var.I2 = 0;
                break;
            case 9:
                if (tL_error == null) {
                    kq7Var.K2 = true;
                } else {
                    long j2 = kq7Var.H2;
                    if (j2 != 0) {
                        kq7Var.H2 = j2 + 5000;
                    }
                }
                kq7Var.I2 = 0;
                break;
            case 10:
                kq7Var.getClass();
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new xn7(kq7Var, (byte) 8));
                    break;
                }
                break;
            case 11:
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new xn7(kq7Var, b4));
                    break;
                }
                break;
            case 12:
                an.h3(new dl7(kq7Var, tLObject, b4));
                break;
            case 13:
                kq7Var.getClass();
                if (tL_error == null) {
                    ukc ukcVar2 = (ukc) tLObject;
                    kq7Var.d4(ukcVar2.pts, -1, ukcVar2.pts_count);
                    break;
                }
                break;
            case 14:
                an.h3(new dl7(kq7Var, tLObject, b5));
                break;
            case 15:
                kq7Var.getClass();
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new xn7(kq7Var, b5));
                    break;
                }
                break;
            case 16:
                an.h3(new dl7(kq7Var, tLObject, b8));
                break;
            case 17:
                byte b9 = 12;
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (b8 < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(b8));
                        b8++;
                    }
                    at7 messagesStorage = kq7Var.getMessagesStorage();
                    messagesStorage.a.b(new rn7(messagesStorage, arrayList5, new sl7(kq7Var, b6), b9));
                    break;
                } else if (tLObject instanceof plc) {
                    plc plcVar = (plc) tLObject;
                    boolean z = kq7Var.s4;
                    boolean z2 = plcVar.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = kq7Var.d4.edit();
                        kq7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        an.h3(new sl7(kq7Var, b2));
                    }
                    at7 messagesStorage2 = kq7Var.getMessagesStorage();
                    messagesStorage2.a.b(new rn7(messagesStorage2, plcVar.filters, new sl7(kq7Var, b5), b9));
                    break;
                } else {
                    an.h3(new sl7(kq7Var, b4));
                    break;
                }
            case 18:
                kq7Var.getClass();
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 19:
                if (tLObject instanceof mkc) {
                    final mkc mkcVar = (mkc) tLObject;
                    an.h3(new Runnable() { // from class: vl7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b10 = b8;
                            mkc mkcVar2 = mkcVar;
                            kq7 kq7Var2 = kq7Var;
                            switch (b10) {
                                case 0:
                                    kq7Var2.Z4 = false;
                                    kq7Var2.K3 = bq7.c(0, mkcVar2);
                                    kq7Var2.d4.edit().putString("peerColors", kq7Var2.K3.toString()).apply();
                                    break;
                                default:
                                    kq7Var2.a5 = false;
                                    kq7Var2.L3 = bq7.c(1, mkcVar2);
                                    kq7Var2.d4.edit().putString("profilePeerColors", kq7Var2.L3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 20:
                if (tLObject instanceof mkc) {
                    final mkc mkcVar2 = (mkc) tLObject;
                    an.h3(new Runnable() { // from class: vl7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b10 = b7;
                            mkc mkcVar22 = mkcVar2;
                            kq7 kq7Var2 = kq7Var;
                            switch (b10) {
                                case 0:
                                    kq7Var2.Z4 = false;
                                    kq7Var2.K3 = bq7.c(0, mkcVar22);
                                    kq7Var2.d4.edit().putString("peerColors", kq7Var2.K3.toString()).apply();
                                    break;
                                default:
                                    kq7Var2.a5 = false;
                                    kq7Var2.L3 = bq7.c(1, mkcVar22);
                                    kq7Var2.d4.edit().putString("profilePeerColors", kq7Var2.L3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 21:
                kq7Var.f2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    kq7Var.getMessagesStorage().N1(tL_updates_state.date);
                    kq7Var.getMessagesStorage().O1(tL_updates_state.pts);
                    kq7Var.getMessagesStorage().Q1(tL_updates_state.seq);
                    kq7Var.getMessagesStorage().P1(tL_updates_state.qts);
                    for (int i2 = 0; i2 < 3; i2++) {
                        kq7Var.g4(i2, 2);
                    }
                    at7 messagesStorage3 = kq7Var.getMessagesStorage();
                    at7 messagesStorage4 = kq7Var.getMessagesStorage();
                    messagesStorage4.J();
                    int i3 = messagesStorage4.w;
                    at7 messagesStorage5 = kq7Var.getMessagesStorage();
                    messagesStorage5.J();
                    int i4 = messagesStorage5.r;
                    at7 messagesStorage6 = kq7Var.getMessagesStorage();
                    messagesStorage6.J();
                    int i5 = messagesStorage6.n;
                    at7 messagesStorage7 = kq7Var.getMessagesStorage();
                    messagesStorage7.J();
                    messagesStorage3.F1(i3, i4, i5, messagesStorage7.s);
                    break;
                } else if (tL_error.code != 401) {
                    kq7Var.h3();
                    break;
                }
                break;
            case 22:
                an.h3(new dl7(kq7Var, tLObject, b7));
                break;
            case 23:
                kq7 kq7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = kq7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = kq7Var2.U;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    for (int i6 = 0; i6 < tL_messages_peerDialogs.dialogs.size(); i6++) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i6);
                        dm3.w(dialog);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (dialog.peer.channel_id != 0) {
                                eec eecVar = new eec();
                                eecVar.channel_id = dialog.peer.channel_id;
                                eecVar.max_id = dialog.read_inbox_max_id;
                                eecVar.still_unread_count = dialog.unread_count;
                                arrayList6.add(eecVar);
                            } else {
                                jec jecVar = new jec();
                                jecVar.peer = dialog.peer;
                                jecVar.max_id = dialog.read_inbox_max_id;
                                arrayList6.add(jecVar);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_outbox_max_id, num2.intValue())));
                        if (dialog.read_outbox_max_id > num2.intValue()) {
                            if (dialog.peer.channel_id != 0) {
                                fec fecVar = new fec();
                                fecVar.channel_id = dialog.peer.channel_id;
                                fecVar.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(fecVar);
                            } else {
                                kec kecVar = new kec();
                                kecVar.peer = dialog.peer;
                                kecVar.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(kecVar);
                            }
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        kq7Var2.e4(arrayList6, null, null, false, 0);
                        break;
                    }
                }
                break;
            case 24:
                kq7Var.getClass();
                an.h3(new dl7(kq7Var, tLObject, b3));
                break;
            case 25:
                if (tL_error == null && (tLObject instanceof ukc)) {
                    ukc ukcVar3 = (ukc) tLObject;
                    kq7Var.d4(ukcVar3.pts, -1, ukcVar3.pts_count);
                    break;
                }
                break;
            case 26:
                kq7Var.getClass();
                an.h3(new dl7(kq7Var, tLObject, (byte) 7));
                break;
            default:
                an.h3(new xn7(kq7Var, (byte) 20));
                break;
        }
    }
}
