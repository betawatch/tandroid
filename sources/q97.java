// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q97 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;

    public /* synthetic */ q97(ef7 ef7Var, byte b) {
        this.a = b;
        this.b = ef7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 5;
        byte b4 = 2;
        byte b5 = 3;
        byte b6 = 6;
        final byte b7 = 1;
        final byte b8 = 0;
        final ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.x2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    ef7Var.y2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    ef7Var.y2 = tL_help_termsOfServiceUpdate.expires;
                    hl.d3(new vp6((Object) ef7Var, (Object) tL_help_termsOfServiceUpdate, (byte) 28));
                } else {
                    ef7Var.y2 = ef7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                ef7Var.X3.edit().putInt("nextTosCheckTime", ef7Var.y2).commit();
                break;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ef7Var.W3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    TLRPC.User X1 = ef7Var.X1(Long.valueOf(ef7Var.getUserConfig().e()));
                    if (X1 == null) {
                        X1 = ef7Var.getUserConfig().f();
                        ef7Var.i4(X1, true, false);
                    } else {
                        ef7Var.getUserConfig().v(X1);
                    }
                    if (X1 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize x = zc4.x(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize x2 = zc4.x(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (x != null) {
                            tL_userProfilePhoto.photo_small = x.location;
                        }
                        if (x2 != null) {
                            tL_userProfilePhoto.photo_big = x2.location;
                        }
                        ef7Var.U0(X1.id).f();
                        ef7Var.U0(X1.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(X1);
                        ef7Var.getMessagesStorage().n1(arrayList2, null, false, true);
                        hl.d3(new ua7(ef7Var, (byte) 10));
                        break;
                    }
                }
                break;
            case 3:
                ef7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        if (arrayList3.get(i) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i));
                        }
                    }
                    ef7Var.getMessagesController().j4(arrayList4, false);
                    break;
                }
                break;
            case 4:
                ef7Var.getClass();
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    hl.d3(new la7(ef7Var, tLObject, b4));
                    break;
                }
                break;
            case 6:
                ef7Var.getClass();
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 7:
                hl.d3(new la7(ef7Var, tLObject, b5));
                break;
            case 8:
                if (tL_error == null) {
                    ef7Var.C2 = System.currentTimeMillis();
                    ef7Var.F2 = false;
                    ef7Var.E2 = (byte) 0;
                } else {
                    long j = ef7Var.C2;
                    if (j != 0) {
                        ef7Var.C2 = j + 5000;
                    }
                }
                ef7Var.D2 = 0;
                break;
            case 9:
                if (tL_error == null) {
                    ef7Var.F2 = true;
                } else {
                    long j2 = ef7Var.C2;
                    if (j2 != 0) {
                        ef7Var.C2 = j2 + 5000;
                    }
                }
                ef7Var.D2 = 0;
                break;
            case 10:
                ef7Var.getClass();
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new zc7(ef7Var, b6));
                    break;
                }
                break;
            case 11:
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new zc7(ef7Var, b3));
                    break;
                }
                break;
            case 12:
                hl.d3(new la7(ef7Var, tLObject, b2));
                break;
            case 13:
                hl.d3(new la7(ef7Var, tLObject, b8));
                break;
            case 14:
                ef7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ef7Var.W3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    break;
                }
                break;
            case 15:
                ef7Var.getClass();
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new zc7(ef7Var, b5));
                    break;
                }
                break;
            case 16:
                hl.d3(new la7(ef7Var, tLObject, b3));
                break;
            case 17:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (b8 < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(b8));
                        b8++;
                    }
                    uh7 messagesStorage = ef7Var.getMessagesStorage();
                    messagesStorage.a.c(new qf7(messagesStorage, arrayList5, new ua7(ef7Var, b4), b6));
                    break;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = ef7Var.m4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = ef7Var.Y3.edit();
                        ef7Var.m4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        hl.d3(new ua7(ef7Var, b5));
                    }
                    uh7 messagesStorage2 = ef7Var.getMessagesStorage();
                    messagesStorage2.a.c(new qf7(messagesStorage2, tL_messages_dialogFilters.filters, new ua7(ef7Var, b2), b6));
                    break;
                } else {
                    hl.d3(new ua7(ef7Var, b3));
                    break;
                }
            case 18:
                ef7Var.getConnectionsManager().cleanup(false);
                hl.d3(new ma7(tLObject, b8));
                break;
            case 19:
                ef7Var.getClass();
                if (tL_error == null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 20:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    hl.d3(new Runnable() { // from class: ta7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b9 = b8;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            ef7 ef7Var2 = ef7Var;
                            switch (b9) {
                                case 0:
                                    ef7Var2.R4 = false;
                                    ef7Var2.F3 = ve7.c(0, tL_help_peerColors2);
                                    ef7Var2.Y3.edit().putString("peerColors", ef7Var2.F3.toString()).apply();
                                    break;
                                default:
                                    ef7Var2.S4 = false;
                                    ef7Var2.G3 = ve7.c(1, tL_help_peerColors2);
                                    ef7Var2.Y3.edit().putString("profilePeerColors", ef7Var2.G3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 21:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors2 = (TLRPC.TL_help_peerColors) tLObject;
                    hl.d3(new Runnable() { // from class: ta7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b9 = b7;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            ef7 ef7Var2 = ef7Var;
                            switch (b9) {
                                case 0:
                                    ef7Var2.R4 = false;
                                    ef7Var2.F3 = ve7.c(0, tL_help_peerColors22);
                                    ef7Var2.Y3.edit().putString("peerColors", ef7Var2.F3.toString()).apply();
                                    break;
                                default:
                                    ef7Var2.S4 = false;
                                    ef7Var2.G3 = ve7.c(1, tL_help_peerColors22);
                                    ef7Var2.Y3.edit().putString("profilePeerColors", ef7Var2.G3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 22:
                ef7Var.a2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    ef7Var.getMessagesStorage().J1(tL_updates_state.date);
                    ef7Var.getMessagesStorage().K1(tL_updates_state.pts);
                    ef7Var.getMessagesStorage().M1(tL_updates_state.seq);
                    ef7Var.getMessagesStorage().L1(tL_updates_state.qts);
                    for (int i2 = 0; i2 < 3; i2++) {
                        ef7Var.Z3(i2, 2);
                    }
                    uh7 messagesStorage3 = ef7Var.getMessagesStorage();
                    uh7 messagesStorage4 = ef7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    uh7 messagesStorage5 = ef7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    uh7 messagesStorage6 = ef7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    uh7 messagesStorage7 = ef7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.B1(i3, i4, i5, messagesStorage7.s);
                    break;
                } else if (tL_error.code != 401) {
                    ef7Var.a2 = true;
                    ef7Var.getConnectionsManager().sendRequest(new TLRPC.TL_updates_getState(), new q97(ef7Var, (byte) 22));
                    break;
                }
                break;
            case 23:
                hl.d3(new la7(ef7Var, tLObject, b7));
                break;
            case 24:
                ef7 ef7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = ef7Var2.Q;
                ConcurrentHashMap concurrentHashMap2 = ef7Var2.P;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    for (int i6 = 0; i6 < tL_messages_peerDialogs.dialogs.size(); i6++) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i6);
                        ig3.w(dialog);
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
                        ef7Var2.X3(arrayList6, null, null, false, 0);
                        break;
                    }
                }
                break;
            case 25:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ef7Var.W3(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    break;
                }
                break;
            default:
                ef7Var.getClass();
                hl.d3(new la7(ef7Var, tLObject, b6));
                break;
        }
    }
}
