// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;

    public /* synthetic */ ak7(wp7 wp7Var, byte b) {
        this.a = b;
        this.b = wp7Var;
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
        final wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                wp7Var.C2 = false;
                if (tLObject instanceof kjc) {
                    wp7Var.D2 = ((kjc) tLObject).expires;
                } else if (tLObject instanceof jjc) {
                    jjc jjcVar = (jjc) tLObject;
                    wp7Var.D2 = jjcVar.expires;
                    an.h3(new md7(wp7Var, jjcVar, (byte) 10));
                } else {
                    wp7Var.D2 = wp7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                wp7Var.c4.edit().putInt("nextTosCheckTime", wp7Var.D2).commit();
                break;
            case 1:
                if (tL_error == null) {
                    mjc mjcVar = (mjc) tLObject;
                    wp7Var.d4(mjcVar.pts, -1, mjcVar.pts_count);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    TLRPC.User b22 = wp7Var.b2(Long.valueOf(wp7Var.getUserConfig().e()));
                    if (b22 == null) {
                        b22 = wp7Var.getUserConfig().f();
                        wp7Var.p4(b22, true, false);
                    } else {
                        wp7Var.getUserConfig().v(b22);
                    }
                    if (b22 != null) {
                        doc docVar = (doc) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = docVar.photo.sizes;
                        TLRPC.PhotoSize y = gk4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = gk4.y(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b22.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = docVar.photo.id;
                        if (y != null) {
                            tL_userProfilePhoto.photo_small = y.location;
                        }
                        if (y2 != null) {
                            tL_userProfilePhoto.photo_big = y2.location;
                        }
                        wp7Var.W0(b22.id).f();
                        wp7Var.W0(b22.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b22);
                        wp7Var.getMessagesStorage().r1(arrayList2, null, false, true);
                        an.h3(new dl7(wp7Var, (byte) 21));
                        break;
                    }
                }
                break;
            case 3:
                wp7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        if (arrayList3.get(i) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i));
                        }
                    }
                    wp7Var.getMessagesController().q4(arrayList4, false);
                    break;
                }
                break;
            case 4:
                wp7Var.getClass();
                if (tLObject != null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    an.h3(new ok7(wp7Var, tLObject, b6));
                    break;
                }
                break;
            case 6:
                an.h3(new ok7(wp7Var, tLObject, b2));
                break;
            case 7:
                wp7Var.getClass();
                if (tLObject != null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 8:
                if (tL_error == null) {
                    wp7Var.H2 = System.currentTimeMillis();
                    wp7Var.K2 = false;
                    wp7Var.J2 = (byte) 0;
                } else {
                    long j = wp7Var.H2;
                    if (j != 0) {
                        wp7Var.H2 = j + 5000;
                    }
                }
                wp7Var.I2 = 0;
                break;
            case 9:
                if (tL_error == null) {
                    wp7Var.K2 = true;
                } else {
                    long j2 = wp7Var.H2;
                    if (j2 != 0) {
                        wp7Var.H2 = j2 + 5000;
                    }
                }
                wp7Var.I2 = 0;
                break;
            case 10:
                wp7Var.getClass();
                if (tLObject != null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new in7(wp7Var, (byte) 8));
                    break;
                }
                break;
            case 11:
                if (tLObject != null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new in7(wp7Var, b4));
                    break;
                }
                break;
            case 12:
                an.h3(new ok7(wp7Var, tLObject, b4));
                break;
            case 13:
                wp7Var.getClass();
                if (tL_error == null) {
                    mjc mjcVar2 = (mjc) tLObject;
                    wp7Var.d4(mjcVar2.pts, -1, mjcVar2.pts_count);
                    break;
                }
                break;
            case 14:
                an.h3(new ok7(wp7Var, tLObject, b5));
                break;
            case 15:
                wp7Var.getClass();
                if (tLObject != null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new in7(wp7Var, b5));
                    break;
                }
                break;
            case 16:
                an.h3(new ok7(wp7Var, tLObject, b8));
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
                    ms7 messagesStorage = wp7Var.getMessagesStorage();
                    messagesStorage.a.b(new cn7(messagesStorage, arrayList5, new dl7(wp7Var, b6), b9));
                    break;
                } else if (tLObject instanceof hkc) {
                    hkc hkcVar = (hkc) tLObject;
                    boolean z = wp7Var.s4;
                    boolean z2 = hkcVar.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = wp7Var.d4.edit();
                        wp7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        an.h3(new dl7(wp7Var, b2));
                    }
                    ms7 messagesStorage2 = wp7Var.getMessagesStorage();
                    messagesStorage2.a.b(new cn7(messagesStorage2, hkcVar.filters, new dl7(wp7Var, b5), b9));
                    break;
                } else {
                    an.h3(new dl7(wp7Var, b4));
                    break;
                }
            case 18:
                wp7Var.getClass();
                if (tL_error == null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 19:
                if (tLObject instanceof ejc) {
                    final ejc ejcVar = (ejc) tLObject;
                    an.h3(new Runnable() { // from class: gl7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b10 = b8;
                            ejc ejcVar2 = ejcVar;
                            wp7 wp7Var2 = wp7Var;
                            switch (b10) {
                                case 0:
                                    wp7Var2.Z4 = false;
                                    wp7Var2.K3 = np7.c(0, ejcVar2);
                                    wp7Var2.d4.edit().putString("peerColors", wp7Var2.K3.toString()).apply();
                                    break;
                                default:
                                    wp7Var2.a5 = false;
                                    wp7Var2.L3 = np7.c(1, ejcVar2);
                                    wp7Var2.d4.edit().putString("profilePeerColors", wp7Var2.L3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 20:
                if (tLObject instanceof ejc) {
                    final ejc ejcVar2 = (ejc) tLObject;
                    an.h3(new Runnable() { // from class: gl7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b10 = b7;
                            ejc ejcVar22 = ejcVar2;
                            wp7 wp7Var2 = wp7Var;
                            switch (b10) {
                                case 0:
                                    wp7Var2.Z4 = false;
                                    wp7Var2.K3 = np7.c(0, ejcVar22);
                                    wp7Var2.d4.edit().putString("peerColors", wp7Var2.K3.toString()).apply();
                                    break;
                                default:
                                    wp7Var2.a5 = false;
                                    wp7Var2.L3 = np7.c(1, ejcVar22);
                                    wp7Var2.d4.edit().putString("profilePeerColors", wp7Var2.L3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 21:
                wp7Var.f2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    wp7Var.getMessagesStorage().N1(tL_updates_state.date);
                    wp7Var.getMessagesStorage().O1(tL_updates_state.pts);
                    wp7Var.getMessagesStorage().Q1(tL_updates_state.seq);
                    wp7Var.getMessagesStorage().P1(tL_updates_state.qts);
                    for (int i2 = 0; i2 < 3; i2++) {
                        wp7Var.g4(i2, 2);
                    }
                    ms7 messagesStorage3 = wp7Var.getMessagesStorage();
                    ms7 messagesStorage4 = wp7Var.getMessagesStorage();
                    messagesStorage4.J();
                    int i3 = messagesStorage4.w;
                    ms7 messagesStorage5 = wp7Var.getMessagesStorage();
                    messagesStorage5.J();
                    int i4 = messagesStorage5.r;
                    ms7 messagesStorage6 = wp7Var.getMessagesStorage();
                    messagesStorage6.J();
                    int i5 = messagesStorage6.n;
                    ms7 messagesStorage7 = wp7Var.getMessagesStorage();
                    messagesStorage7.J();
                    messagesStorage3.F1(i3, i4, i5, messagesStorage7.s);
                    break;
                } else if (tL_error.code != 401) {
                    wp7Var.h3();
                    break;
                }
                break;
            case 22:
                an.h3(new ok7(wp7Var, tLObject, b7));
                break;
            case 23:
                wp7 wp7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = wp7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = wp7Var2.U;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    for (int i6 = 0; i6 < tL_messages_peerDialogs.dialogs.size(); i6++) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i6);
                        cm3.w(dialog);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (dialog.peer.channel_id != 0) {
                                wcc wccVar = new wcc();
                                wccVar.channel_id = dialog.peer.channel_id;
                                wccVar.max_id = dialog.read_inbox_max_id;
                                wccVar.still_unread_count = dialog.unread_count;
                                arrayList6.add(wccVar);
                            } else {
                                bdc bdcVar = new bdc();
                                bdcVar.peer = dialog.peer;
                                bdcVar.max_id = dialog.read_inbox_max_id;
                                arrayList6.add(bdcVar);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_outbox_max_id, num2.intValue())));
                        if (dialog.read_outbox_max_id > num2.intValue()) {
                            if (dialog.peer.channel_id != 0) {
                                xcc xccVar = new xcc();
                                xccVar.channel_id = dialog.peer.channel_id;
                                xccVar.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(xccVar);
                            } else {
                                cdc cdcVar = new cdc();
                                cdcVar.peer = dialog.peer;
                                cdcVar.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(cdcVar);
                            }
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        wp7Var2.e4(arrayList6, null, null, false, 0);
                        break;
                    }
                }
                break;
            case 24:
                wp7Var.getClass();
                an.h3(new ok7(wp7Var, tLObject, b3));
                break;
            case 25:
                if (tL_error == null && (tLObject instanceof mjc)) {
                    mjc mjcVar3 = (mjc) tLObject;
                    wp7Var.d4(mjcVar3.pts, -1, mjcVar3.pts_count);
                    break;
                }
                break;
            case 26:
                wp7Var.getClass();
                an.h3(new ok7(wp7Var, tLObject, (byte) 7));
                break;
            default:
                an.h3(new in7(wp7Var, (byte) 20));
                break;
        }
    }
}
