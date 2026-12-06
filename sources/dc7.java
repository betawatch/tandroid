// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class dc7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;

    public /* synthetic */ dc7(qh7 qh7Var, byte b) {
        this.a = b;
        this.b = qh7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 5;
        byte b4 = 4;
        byte b5 = 7;
        byte b6 = 2;
        byte b7 = 3;
        final byte b8 = 1;
        final byte b9 = 0;
        final qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.z2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    qh7Var.A2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    qh7Var.A2 = tL_help_termsOfServiceUpdate.expires;
                    ul.e3(new od7(qh7Var, tL_help_termsOfServiceUpdate, b7));
                } else {
                    qh7Var.A2 = qh7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                qh7Var.Z3.edit().putInt("nextTosCheckTime", qh7Var.A2).commit();
                break;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    qh7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    TLRPC.User X1 = qh7Var.X1(Long.valueOf(qh7Var.getUserConfig().e()));
                    if (X1 == null) {
                        X1 = qh7Var.getUserConfig().f();
                        qh7Var.j4(X1, true, false);
                    } else {
                        qh7Var.getUserConfig().v(X1);
                    }
                    if (X1 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize x = df4.x(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize x2 = df4.x(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (x != null) {
                            tL_userProfilePhoto.photo_small = x.location;
                        }
                        if (x2 != null) {
                            tL_userProfilePhoto.photo_big = x2.location;
                        }
                        qh7Var.U0(X1.id).f();
                        qh7Var.U0(X1.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(X1);
                        qh7Var.getMessagesStorage().o1(arrayList2, null, false, true);
                        ul.e3(new ed7(qh7Var, (byte) 13));
                        break;
                    }
                }
                break;
            case 3:
                qh7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        if (arrayList3.get(i) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i));
                        }
                    }
                    qh7Var.getMessagesController().k4(arrayList4, false);
                    break;
                }
                break;
            case 4:
                qh7Var.getClass();
                if (tLObject != null) {
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 5:
                qh7Var.getClass();
                if (tLObject != null) {
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    ul.e3(new yb7(qh7Var, tLObject, b4));
                    break;
                }
                break;
            case 7:
                ul.e3(new yb7(qh7Var, tLObject, b3));
                break;
            case 8:
                if (tL_error == null) {
                    qh7Var.E2 = System.currentTimeMillis();
                    qh7Var.H2 = false;
                    qh7Var.G2 = (byte) 0;
                } else {
                    long j = qh7Var.E2;
                    if (j != 0) {
                        qh7Var.E2 = j + 5000;
                    }
                }
                qh7Var.F2 = 0;
                break;
            case 9:
                if (tL_error == null) {
                    qh7Var.H2 = true;
                } else {
                    long j2 = qh7Var.E2;
                    if (j2 != 0) {
                        qh7Var.E2 = j2 + 5000;
                    }
                }
                qh7Var.F2 = 0;
                break;
            case 10:
                qh7Var.getClass();
                if (tLObject != null) {
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new ef7(qh7Var, b4));
                    break;
                }
                break;
            case 11:
                if (tLObject != null) {
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new ef7(qh7Var, b2));
                    break;
                }
                break;
            case 12:
                ul.e3(new yb7(qh7Var, tLObject, b2));
                break;
            case 13:
                ul.e3(new yb7(qh7Var, tLObject, b9));
                break;
            case 14:
                qh7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    qh7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    break;
                }
                break;
            case 15:
                qh7Var.getClass();
                if (tLObject != null) {
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new ef7(qh7Var, b5));
                    break;
                }
                break;
            case 16:
                ul.e3(new yb7(qh7Var, tLObject, b6));
                break;
            case 17:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (b9 < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(b9));
                        b9++;
                    }
                    gk7 messagesStorage = qh7Var.getMessagesStorage();
                    messagesStorage.a.b(new ci7(messagesStorage, arrayList5, new ed7(qh7Var, b6), b5));
                    break;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = qh7Var.o4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = qh7Var.a4.edit();
                        qh7Var.o4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        ul.e3(new ed7(qh7Var, b7));
                    }
                    gk7 messagesStorage2 = qh7Var.getMessagesStorage();
                    messagesStorage2.a.b(new ci7(messagesStorage2, tL_messages_dialogFilters.filters, new ed7(qh7Var, b4), b5));
                    break;
                } else {
                    ul.e3(new ed7(qh7Var, b3));
                    break;
                }
            case 18:
                qh7Var.getClass();
                if (tL_error == null) {
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 19:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    ul.e3(new Runnable() { // from class: gd7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b10 = b8;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            qh7 qh7Var2 = qh7Var;
                            switch (b10) {
                                case 0:
                                    qh7Var2.W4 = false;
                                    qh7Var2.I3 = hh7.c(1, tL_help_peerColors2);
                                    qh7Var2.a4.edit().putString("profilePeerColors", qh7Var2.I3.toString()).apply();
                                    break;
                                default:
                                    qh7Var2.V4 = false;
                                    qh7Var2.H3 = hh7.c(0, tL_help_peerColors2);
                                    qh7Var2.a4.edit().putString("peerColors", qh7Var2.H3.toString()).apply();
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
                    ul.e3(new Runnable() { // from class: gd7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b10 = b9;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            qh7 qh7Var2 = qh7Var;
                            switch (b10) {
                                case 0:
                                    qh7Var2.W4 = false;
                                    qh7Var2.I3 = hh7.c(1, tL_help_peerColors22);
                                    qh7Var2.a4.edit().putString("profilePeerColors", qh7Var2.I3.toString()).apply();
                                    break;
                                default:
                                    qh7Var2.V4 = false;
                                    qh7Var2.H3 = hh7.c(0, tL_help_peerColors22);
                                    qh7Var2.a4.edit().putString("peerColors", qh7Var2.H3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 21:
                qh7Var.c2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    qh7Var.getMessagesStorage().K1(tL_updates_state.date);
                    qh7Var.getMessagesStorage().L1(tL_updates_state.pts);
                    qh7Var.getMessagesStorage().N1(tL_updates_state.seq);
                    qh7Var.getMessagesStorage().M1(tL_updates_state.qts);
                    for (int i2 = 0; i2 < 3; i2++) {
                        qh7Var.a4(i2, 2);
                    }
                    gk7 messagesStorage3 = qh7Var.getMessagesStorage();
                    gk7 messagesStorage4 = qh7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    gk7 messagesStorage5 = qh7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    gk7 messagesStorage6 = qh7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    gk7 messagesStorage7 = qh7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.C1(i3, i4, i5, messagesStorage7.s);
                    break;
                } else if (tL_error.code != 401) {
                    qh7Var.c2 = true;
                    qh7Var.getConnectionsManager().sendRequest(new TLRPC.TL_updates_getState(), new dc7(qh7Var, (byte) 21));
                    break;
                }
                break;
            case 22:
                ul.e3(new yb7(qh7Var, tLObject, b7));
                break;
            case 23:
                qh7 qh7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = qh7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = qh7Var2.R;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    for (int i6 = 0; i6 < tL_messages_peerDialogs.dialogs.size(); i6++) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i6);
                        ai3.w(dialog);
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
                        qh7Var2.Y3(arrayList6, null, null, false, 0);
                        break;
                    }
                }
                break;
            case 24:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    qh7Var.X3(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    break;
                }
                break;
            case 25:
                qh7Var.getClass();
                ul.e3(new yb7(qh7Var, tLObject, b8));
                break;
            default:
                ul.e3(new ef7(qh7Var, (byte) 20));
                break;
        }
    }
}
