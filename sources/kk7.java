// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class kk7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;

    public /* synthetic */ kk7(cq7 cq7Var, byte b) {
        this.a = b;
        this.b = cq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        byte b4 = 2;
        byte b5 = 7;
        byte b6 = 5;
        byte b7 = 3;
        final byte b8 = 1;
        final byte b9 = 0;
        final cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.C2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    cq7Var.D2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    cq7Var.D2 = tL_help_termsOfServiceUpdate.expires;
                    cn.g3(new td7(cq7Var, tL_help_termsOfServiceUpdate, (byte) 11));
                } else {
                    cq7Var.D2 = cq7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                cq7Var.c4.edit().putInt("nextTosCheckTime", cq7Var.D2).commit();
                break;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    cq7Var.c4(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    TLRPC.User b22 = cq7Var.b2(Long.valueOf(cq7Var.getUserConfig().e()));
                    if (b22 == null) {
                        b22 = cq7Var.getUserConfig().f();
                        cq7Var.o4(b22, true, false);
                    } else {
                        cq7Var.getUserConfig().v(b22);
                    }
                    if (b22 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize y = mk4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = mk4.y(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b22.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (y != null) {
                            tL_userProfilePhoto.photo_small = y.location;
                        }
                        if (y2 != null) {
                            tL_userProfilePhoto.photo_big = y2.location;
                        }
                        cq7Var.W0(b22.id).f();
                        cq7Var.W0(b22.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b22);
                        cq7Var.getMessagesStorage().q1(arrayList2, null, false, true);
                        cn.g3(new ml7(cq7Var, (byte) 18));
                        break;
                    }
                }
                break;
            case 3:
                cq7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        if (arrayList3.get(i) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i));
                        }
                    }
                    cq7Var.getMessagesController().p4(arrayList4, false);
                    break;
                }
                break;
            case 4:
                cq7Var.getClass();
                if (tLObject != null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    cn.g3(new lk7(cq7Var, tLObject, b6));
                    break;
                }
                break;
            case 6:
                cn.g3(new lk7(cq7Var, tLObject, b3));
                break;
            case 7:
                cq7Var.getClass();
                if (tLObject != null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 8:
                if (tL_error == null) {
                    cq7Var.H2 = System.currentTimeMillis();
                    cq7Var.K2 = false;
                    cq7Var.J2 = (byte) 0;
                } else {
                    long j = cq7Var.H2;
                    if (j != 0) {
                        cq7Var.H2 = j + 5000;
                    }
                }
                cq7Var.I2 = 0;
                break;
            case 9:
                if (tL_error == null) {
                    cq7Var.K2 = true;
                } else {
                    long j2 = cq7Var.H2;
                    if (j2 != 0) {
                        cq7Var.H2 = j2 + 5000;
                    }
                }
                cq7Var.I2 = 0;
                break;
            case 10:
                cq7Var.getClass();
                if (tLObject != null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new on7(cq7Var, (byte) 8));
                    break;
                }
                break;
            case 11:
                if (tLObject != null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new on7(cq7Var, b6));
                    break;
                }
                break;
            case 12:
                cn.g3(new lk7(cq7Var, tLObject, b8));
                break;
            case 13:
                cn.g3(new lk7(cq7Var, tLObject, b2));
                break;
            case 14:
                cq7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    cq7Var.c4(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    break;
                }
                break;
            case 15:
                cq7Var.getClass();
                if (tLObject != null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new on7(cq7Var, b5));
                    break;
                }
                break;
            case 16:
                cn.g3(new lk7(cq7Var, tLObject, b9));
                break;
            case 17:
                byte b10 = 12;
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (b9 < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(b9));
                        b9++;
                    }
                    qs7 messagesStorage = cq7Var.getMessagesStorage();
                    messagesStorage.a.b(new gn7(messagesStorage, arrayList5, new ml7(cq7Var, b7), b10));
                    break;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = cq7Var.s4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = cq7Var.d4.edit();
                        cq7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        cn.g3(new ml7(cq7Var, b3));
                    }
                    qs7 messagesStorage2 = cq7Var.getMessagesStorage();
                    messagesStorage2.a.b(new gn7(messagesStorage2, tL_messages_dialogFilters.filters, new ml7(cq7Var, b6), b10));
                    break;
                } else {
                    cn.g3(new ml7(cq7Var, b2));
                    break;
                }
            case 18:
                cq7Var.getClass();
                if (tL_error == null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 19:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    cn.g3(new Runnable() { // from class: dm7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b11 = b9;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            cq7 cq7Var2 = cq7Var;
                            switch (b11) {
                                case 0:
                                    cq7Var2.Z4 = false;
                                    cq7Var2.K3 = tp7.c(0, tL_help_peerColors2);
                                    cq7Var2.d4.edit().putString("peerColors", cq7Var2.K3.toString()).apply();
                                    break;
                                default:
                                    cq7Var2.a5 = false;
                                    cq7Var2.L3 = tp7.c(1, tL_help_peerColors2);
                                    cq7Var2.d4.edit().putString("profilePeerColors", cq7Var2.L3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 20:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors2 = (TLRPC.TL_help_peerColors) tLObject;
                    cn.g3(new Runnable() { // from class: dm7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b11 = b8;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            cq7 cq7Var2 = cq7Var;
                            switch (b11) {
                                case 0:
                                    cq7Var2.Z4 = false;
                                    cq7Var2.K3 = tp7.c(0, tL_help_peerColors22);
                                    cq7Var2.d4.edit().putString("peerColors", cq7Var2.K3.toString()).apply();
                                    break;
                                default:
                                    cq7Var2.a5 = false;
                                    cq7Var2.L3 = tp7.c(1, tL_help_peerColors22);
                                    cq7Var2.d4.edit().putString("profilePeerColors", cq7Var2.L3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 21:
                cq7Var.f2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    cq7Var.getMessagesStorage().M1(tL_updates_state.date);
                    cq7Var.getMessagesStorage().N1(tL_updates_state.pts);
                    cq7Var.getMessagesStorage().P1(tL_updates_state.seq);
                    cq7Var.getMessagesStorage().O1(tL_updates_state.qts);
                    for (int i2 = 0; i2 < 3; i2++) {
                        cq7Var.f4(i2, 2);
                    }
                    qs7 messagesStorage3 = cq7Var.getMessagesStorage();
                    qs7 messagesStorage4 = cq7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    qs7 messagesStorage5 = cq7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    qs7 messagesStorage6 = cq7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    qs7 messagesStorage7 = cq7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.E1(i3, i4, i5, messagesStorage7.s);
                    break;
                } else if (tL_error.code != 401) {
                    cq7Var.h3();
                    break;
                }
                break;
            case 22:
                cn.g3(new lk7(cq7Var, tLObject, b4));
                break;
            case 23:
                cq7 cq7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = cq7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = cq7Var2.U;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    for (int i6 = 0; i6 < tL_messages_peerDialogs.dialogs.size(); i6++) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i6);
                        im3.w(dialog);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (dialog.peer.channel_id != 0) {
                                TL_update.TL_updateReadChannelInbox tL_updateReadChannelInbox = new TL_update.TL_updateReadChannelInbox();
                                tL_updateReadChannelInbox.channel_id = dialog.peer.channel_id;
                                tL_updateReadChannelInbox.max_id = dialog.read_inbox_max_id;
                                tL_updateReadChannelInbox.still_unread_count = dialog.unread_count;
                                arrayList6.add(tL_updateReadChannelInbox);
                            } else {
                                TL_update.TL_updateReadHistoryInbox tL_updateReadHistoryInbox = new TL_update.TL_updateReadHistoryInbox();
                                tL_updateReadHistoryInbox.peer = dialog.peer;
                                tL_updateReadHistoryInbox.max_id = dialog.read_inbox_max_id;
                                arrayList6.add(tL_updateReadHistoryInbox);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_outbox_max_id, num2.intValue())));
                        if (dialog.read_outbox_max_id > num2.intValue()) {
                            if (dialog.peer.channel_id != 0) {
                                TL_update.TL_updateReadChannelOutbox tL_updateReadChannelOutbox = new TL_update.TL_updateReadChannelOutbox();
                                tL_updateReadChannelOutbox.channel_id = dialog.peer.channel_id;
                                tL_updateReadChannelOutbox.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(tL_updateReadChannelOutbox);
                            } else {
                                TL_update.TL_updateReadHistoryOutbox tL_updateReadHistoryOutbox = new TL_update.TL_updateReadHistoryOutbox();
                                tL_updateReadHistoryOutbox.peer = dialog.peer;
                                tL_updateReadHistoryOutbox.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(tL_updateReadHistoryOutbox);
                            }
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        cq7Var2.d4(arrayList6, null, null, false, 0);
                        break;
                    }
                }
                break;
            case 24:
                cq7Var.getClass();
                cn.g3(new lk7(cq7Var, tLObject, b7));
                break;
            case 25:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    cq7Var.c4(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    break;
                }
                break;
            case 26:
                cq7Var.getClass();
                cn.g3(new lk7(cq7Var, tLObject, b5));
                break;
            default:
                cn.g3(new on7(cq7Var, (byte) 20));
                break;
        }
    }
}
