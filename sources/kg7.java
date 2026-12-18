// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kg7(ep7 ep7Var, ug7 ug7Var) {
        this.a = (byte) 25;
        this.c = ep7Var;
        this.b = ug7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x009f, code lost:
    
        if (r4 == null) goto L50;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        SQLiteCursor sQLiteCursor = null;
        byte b = 2;
        switch (this.a) {
            case 0:
                ug7 ug7Var = (ug7) this.b;
                ug7Var.n = (TLRPC.Document) this.c;
                v18.f(ug7Var.K1).k(v18.D1, ug7Var);
                return;
            case 1:
                ej7 ej7Var = (ej7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (ej7Var.getParentActivity() != null) {
                    Toast.makeText(ej7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 2:
                ep7 ep7Var = (ep7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] f2 = ep7Var.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (f2 != null) {
                    cm.f3(new qs6((Object) ep7Var, (Object) f2, (Object) tL_updateMessageID, (byte) 21));
                    return;
                }
                return;
            case 3:
                ep7 ep7Var2 = (ep7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ep7Var2.getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 4:
                ep7 ep7Var3 = (ep7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ep7Var3.getNotificationCenter().k(v18.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 5:
                ep7 ep7Var4 = (ep7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ep7Var4.getNotificationCenter().k(v18.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 6:
                ep7 ep7Var5 = (ep7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ep7Var5.getNotificationCenter().k(v18.Y4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 7:
                ep7 ep7Var6 = (ep7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ep7Var6.getNotificationCenter().k(v18.Y4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 8:
                ep7 ep7Var7 = (ep7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                ep7Var7.k4(tL_channels_channelParticipant.users, false);
                ep7Var7.d4(tL_channels_channelParticipant.chats, false);
                return;
            case 9:
                ep7 ep7Var8 = (ep7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                ep7Var8.q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 10:
                ep7 ep7Var9 = (ep7) this.b;
                TL_update.TL_updateChannel tL_updateChannel = (TL_update.TL_updateChannel) this.c;
                ep7Var9.getClass();
                ep7Var9.J0(tL_updateChannel.channel_id, 1, 0L, null);
                return;
            case 11:
                ep7 ep7Var10 = (ep7) this.b;
                ff5 ff5Var = (ff5) this.c;
                if (ff5Var != null) {
                    ff5Var.run();
                }
                ep7Var10.getNotificationCenter().k(2, 2);
                ep7Var10.getNotificationCenter().k(42, new Object[0]);
                return;
            case 12:
                ep7 ep7Var11 = (ep7) this.b;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.c;
                ep7Var11.k4(updates_channeldifference.users, false);
                ep7Var11.d4(updates_channeldifference.chats, false);
                return;
            case 13:
                ((ep7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                return;
            case 14:
                ((ep7) this.b).getNotificationCenter().k(78, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            case 15:
                ep7 ep7Var12 = (ep7) this.b;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.c;
                ep7Var12.k4(tL_channels_sendAsPeers.users, false);
                ep7Var12.d4(tL_channels_sendAsPeers.chats, false);
                return;
            case 16:
                ep7 ep7Var13 = (ep7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                ep7Var13.k4(updates.users, false);
                ep7Var13.d4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList = updates.chats;
                if (arrayList == null || arrayList.isEmpty()) {
                    ep7Var13.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    ep7Var13.getNotificationCenter().k(31, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 17:
                ep7 ep7Var14 = (ep7) this.b;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) this.c;
                ep7Var14.getClass();
                ep7Var14.k4(messages_sponsoredmessages.users, false);
                ep7Var14.d4(messages_sponsoredmessages.chats, false);
                return;
            case 18:
                yvc yvcVar = (yvc) this.b;
                Runnable runnable = (Runnable) this.c;
                if (yvcVar != null) {
                    yvcVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                nb2 nb2Var = (nb2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (nb2Var != null) {
                    nb2Var.a(tL_error);
                    return;
                }
                return;
            case 20:
                ((es2) this.b).a(0, (TLRPC.TL_error) this.c);
                return;
            case 21:
                ep7 ep7Var15 = (ep7) this.b;
                ((hi7) this.c).a(ep7Var15.U4);
                ep7Var15.T4 = false;
                return;
            case 22:
                lx2 lx2Var = (lx2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                if (lx2Var != null) {
                    lx2Var.accept(user);
                    return;
                }
                return;
            case 23:
                ConnectionsManager connectionsManager = (ConnectionsManager) this.b;
                connectionsManager.sendRequest((TLRPC.TL_auth_logOut) this.c, new ic5(connectionsManager, (byte) 11));
                return;
            case 24:
                ep7 ep7Var16 = (ep7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ep7Var16.n1.clear();
                ep7Var16.u1.clear();
                ep7Var16.k4(updates_difference.users, false);
                ep7Var16.d4(updates_difference.chats, false);
                return;
            case 25:
                ep7 ep7Var17 = (ep7) this.c;
                ug7 ug7Var2 = (ug7) this.b;
                long B0 = ug7.B0(ug7Var2.k);
                int f1 = ug7Var2.f1();
                cu6 cu6Var = ep7Var17.F0;
                ArrayList arrayList2 = (ArrayList) cu6Var.f(B0);
                if (arrayList2 == null) {
                    arrayList2 = ny6.q(cu6Var, B0);
                }
                if (arrayList2.contains(Integer.valueOf(f1))) {
                    return;
                }
                arrayList2.add(Integer.valueOf(f1));
                return;
            case 26:
                yo7 yo7Var = (yo7) this.b;
                TLObject tLObject = (TLObject) this.c;
                yo7Var.c = false;
                yo7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    yo7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                v18.f(yo7Var.a).k(v18.Y3, new Object[0]);
                return;
            case 27:
                sr7 sr7Var = (sr7) this.b;
                di2 di2Var = (di2) this.c;
                try {
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        SQLiteCursor queryFinalized = sr7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    TLRPC.ChatTheme TLdeserialize = TLRPC.ChatTheme.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    byteBufferValue.reuse();
                                    if (TLdeserialize instanceof TLRPC.TL_chatThemeUniqueGift) {
                                        arrayList3.add((TLRPC.TL_chatThemeUniqueGift) TLdeserialize);
                                    }
                                }
                            } catch (SQLiteException e) {
                                e = e;
                                sQLiteCursor = queryFinalized;
                                sr7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = queryFinalized;
                                pj4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                cm.f3(new vf7(di2Var, (byte) 6));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteCursor = queryFinalized;
                                if (sQLiteCursor == null) {
                                    throw th;
                                }
                                sQLiteCursor.dispose();
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        cm.f3(new dq7(di2Var, arrayList3, b));
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                } catch (Exception e4) {
                    e = e4;
                }
            case 28:
                ((en7) this.b).a(((int[]) this.c)[0]);
                return;
            default:
                sr7 sr7Var2 = (sr7) this.b;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = sr7Var2.j();
                        synchronized (sr7Var2.Y) {
                            if (sr7Var2.Z != sQLiteDatabase) {
                                return;
                            }
                            if (!j) {
                                try {
                                    sQLiteDatabase.interrupt();
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    } catch (InterruptedException unused2) {
                        return;
                    }
                }
        }
    }

    public /* synthetic */ kg7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
