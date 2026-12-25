// default package

import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_auth_logOut;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class td7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ td7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r5 == null) goto L32;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        SQLiteCursor sQLiteCursor = null;
        byte b2 = 3;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                be7 be7Var = (be7) obj2;
                od7 od7Var = (od7) obj;
                int i = be7Var.k;
                e eVar = be7Var.g;
                TLRPC.TL_chatInviteImporter importer = od7Var.getImporter();
                be7Var.r = importer;
                LongSparseArray longSparseArray = be7Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().o4(user, false, false);
                    Point point = cn.q;
                    boolean z = point.x > point.y;
                    if (user.photo == null || z) {
                        be7Var.b = true;
                        eVar.dismissCurrentDialog();
                        Bundle bundle = new Bundle();
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        bundle.putLong("user_id", user.id);
                        bundle.putBoolean("removeFragmentOnChatOpen", false);
                        eVar.presentFragment(profileActivity);
                        return;
                    }
                    if (be7Var.s == null) {
                        ae7 ae7Var = new ae7(be7Var, eVar.getParentActivity(), (un9) od7Var.getParent(), eVar.getResourceProvider(), be7Var.a);
                        be7Var.s = ae7Var;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = be7Var.r;
                        yg0 avatarImageView = od7Var.getAvatarImageView();
                        ae7Var.r = tL_chatInviteImporter;
                        ae7Var.w = avatarImageView;
                        TLRPC.User b22 = cq7.w1(i).b2(Long.valueOf(tL_chatInviteImporter.user_id));
                        tz5 m = tz5.m(i, 0, b22);
                        tz5 m2 = tz5.m(i, 1, b22);
                        if (cq7.w1(i).c2(tL_chatInviteImporter.user_id) == null) {
                            cq7.w1(i).t3(0, b22, false);
                        }
                        q99 q99Var = ae7Var.h;
                        q99Var.setParentAvatarImage(avatarImageView);
                        q99Var.M(tL_chatInviteImporter.user_id, true);
                        q99Var.H(null, m, m2, true);
                        ae7Var.d.setText(lvc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                        String str = tL_chatInviteImporter.about;
                        TextView textView = ae7Var.e;
                        textView.setText(str);
                        textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? 8 : 0);
                        ae7Var.H.requestLayout();
                        be7Var.s.setOnDismissListener(new n1(be7Var, (byte) 27));
                        be7Var.s.show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                qh7 qh7Var = (qh7) obj2;
                qh7Var.n = (TLRPC.Document) obj;
                v28.f(qh7Var.K1).k(v28.D1, qh7Var);
                return;
            case 2:
                bk7 bk7Var = (bk7) obj2;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) obj;
                if (bk7Var.getParentActivity() != null) {
                    Toast.makeText(bk7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 3:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) obj;
                ((cq7) obj2).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 4:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                ((cq7) obj2).getNotificationCenter().k(v28.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 5:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) obj;
                ((cq7) obj2).getNotificationCenter().k(v28.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 6:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) obj;
                ((cq7) obj2).getNotificationCenter().k(v28.c5, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 7:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) obj;
                ((cq7) obj2).getNotificationCenter().k(v28.c5, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 8:
                cq7 cq7Var = (cq7) obj2;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) obj;
                cq7Var.n1.clear();
                cq7Var.u1.clear();
                cq7Var.p4(updates_difference.users, false);
                cq7Var.i4(updates_difference.chats, false);
                return;
            case 9:
                cq7 cq7Var2 = (cq7) obj2;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                cq7Var2.p4(tL_channels_channelParticipant.users, false);
                cq7Var2.i4(tL_channels_channelParticipant.chats, false);
                return;
            case 10:
                cq7 cq7Var3 = (cq7) obj2;
                w85 w85Var = (w85) obj;
                if (w85Var != null) {
                    w85Var.run();
                }
                cq7Var3.getNotificationCenter().k(2, 2);
                cq7Var3.getNotificationCenter().k(42, new Object[0]);
                return;
            case 11:
                ((cq7) obj2).getNotificationCenter().k(78, 4, ((TLRPC.TL_help_termsOfServiceUpdate) obj).terms_of_service);
                return;
            case 12:
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                ((cq7) obj2).q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 13:
                cq7 cq7Var4 = (cq7) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                cq7Var4.p4(updates_channeldifference.users, false);
                cq7Var4.i4(updates_channeldifference.chats, false);
                return;
            case 14:
                cq7 cq7Var5 = (cq7) obj2;
                cq7Var5.getClass();
                cq7Var5.L0(((TL_update.TL_updateChannel) obj).channel_id, 1, 0L, null);
                return;
            case 15:
                ((cq7) obj2).a3((TLRPC.TL_help_appConfig) obj);
                return;
            case 16:
                cq7 cq7Var6 = (cq7) obj2;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                cq7Var6.p4(updates.users, false);
                cq7Var6.i4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList = updates.chats;
                if (arrayList == null || arrayList.isEmpty()) {
                    cq7Var6.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    cq7Var6.getNotificationCenter().k(31, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 17:
                cxc cxcVar = (cxc) obj2;
                Runnable runnable = (Runnable) obj;
                if (cxcVar != null) {
                    cxcVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                cq7 cq7Var7 = (cq7) obj2;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                cq7Var7.getClass();
                cq7Var7.p4(messages_sponsoredmessages.users, false);
                cq7Var7.i4(messages_sponsoredmessages.chats, false);
                return;
            case 19:
                cq7 cq7Var8 = (cq7) obj2;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) obj;
                cq7Var8.p4(tL_channels_sendAsPeers.users, false);
                cq7Var8.i4(tL_channels_sendAsPeers.chats, false);
                return;
            case 20:
                ((gt2) obj2).a(0, (TLRPC.TL_error) obj);
                return;
            case 21:
                mc2 mc2Var = (mc2) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (mc2Var != null) {
                    mc2Var.a(tL_error);
                    return;
                }
                return;
            case 22:
                cq7 cq7Var9 = (cq7) obj2;
                ((bi7) obj).a(cq7Var9.V4);
                cq7Var9.U4 = false;
                return;
            case 23:
                my2 my2Var = (my2) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                if (my2Var != null) {
                    my2Var.accept(user2);
                    return;
                }
                return;
            case 24:
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                connectionsManager.sendRequest((TLMethod_auth_logOut) obj, new qk5(connectionsManager, (byte) 11));
                return;
            case 25:
                qh7 qh7Var2 = (qh7) obj;
                long E0 = qh7.E0(qh7Var2.k);
                int i1 = qh7Var2.i1();
                jv6 jv6Var = ((cq7) obj2).F0;
                ArrayList arrayList2 = (ArrayList) jv6Var.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = jz6.r(jv6Var, E0);
                }
                if (arrayList2.contains(Integer.valueOf(i1))) {
                    return;
                }
                arrayList2.add(Integer.valueOf(i1));
                return;
            case 26:
                cq7 cq7Var10 = (cq7) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                long[] f2 = cq7Var10.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (f2 != null) {
                    cn.g3(new vt6((Object) cq7Var10, (Object) f2, (Object) tL_updateMessageID, (byte) 24));
                    return;
                }
                return;
            case 27:
                wp7 wp7Var = (wp7) obj2;
                TLObject tLObject = (TLObject) obj;
                wp7Var.c = false;
                wp7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    wp7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                v28.f(wp7Var.a).k(v28.b4, new Object[0]);
                return;
            case 28:
                qs7 qs7Var = (qs7) obj2;
                fj2 fj2Var = (fj2) obj;
                try {
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        SQLiteCursor queryFinalized = qs7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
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
                                qs7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = queryFinalized;
                                rk4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                cn.g3(new r17(fj2Var, (byte) 14));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor = queryFinalized;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        cn.g3(new wq7(fj2Var, arrayList3, b2));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                } catch (Exception e4) {
                    e = e4;
                }
            default:
                ((do7) obj2).a(((int[]) obj)[0]);
                return;
        }
    }
}
