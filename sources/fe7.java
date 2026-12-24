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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fe7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (r6 == null) goto L30;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        SQLiteCursor sQLiteCursor = null;
        byte b3 = 3;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                n7 n7Var = (n7) obj;
                ((t22) obj2).r0(true);
                n7Var.requestFocus();
                cn.g3(new b66(n7Var, b3));
                return;
            case 1:
                qe7 qe7Var = (qe7) obj2;
                de7 de7Var = (de7) obj;
                int i = qe7Var.k;
                e eVar = qe7Var.g;
                TLRPC.TL_chatInviteImporter importer = de7Var.getImporter();
                qe7Var.r = importer;
                LongSparseArray longSparseArray = qe7Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().n4(user, false, false);
                    Point point = cn.q;
                    boolean z = point.x > point.y;
                    if (user.photo == null || z) {
                        qe7Var.b = true;
                        eVar.dismissCurrentDialog();
                        Bundle bundle = new Bundle();
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        bundle.putLong("user_id", user.id);
                        bundle.putBoolean("removeFragmentOnChatOpen", false);
                        eVar.presentFragment(profileActivity);
                        return;
                    }
                    if (qe7Var.s == null) {
                        pe7 pe7Var = new pe7(qe7Var, eVar.getParentActivity(), (uo9) de7Var.getParent(), eVar.getResourceProvider(), qe7Var.a);
                        qe7Var.s = pe7Var;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = qe7Var.r;
                        yg0 avatarImageView = de7Var.getAvatarImageView();
                        pe7Var.r = tL_chatInviteImporter;
                        pe7Var.w = avatarImageView;
                        TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(tL_chatInviteImporter.user_id));
                        xz5 m = xz5.m(i, 0, a2);
                        xz5 m2 = xz5.m(i, 1, a2);
                        if (pq7.v1(i).b2(tL_chatInviteImporter.user_id) == null) {
                            pq7.v1(i).s3(0, a2, false);
                        }
                        pa9 pa9Var = pe7Var.h;
                        pa9Var.setParentAvatarImage(avatarImageView);
                        pa9Var.M(tL_chatInviteImporter.user_id, true);
                        pa9Var.H(null, m, m2, true);
                        pe7Var.d.setText(uwc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                        String str = tL_chatInviteImporter.about;
                        TextView textView = pe7Var.e;
                        textView.setText(str);
                        textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? 8 : 0);
                        pe7Var.H.requestLayout();
                        qe7Var.s.setOnDismissListener(new n1(qe7Var, (byte) 27));
                        qe7Var.s.show();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                fi7 fi7Var = (fi7) obj2;
                fi7Var.n = (TLRPC.Document) obj;
                j38.f(fi7Var.K1).k(j38.D1, fi7Var);
                return;
            case 3:
                qk7 qk7Var = (qk7) obj2;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) obj;
                if (qk7Var.getParentActivity() != null) {
                    Toast.makeText(qk7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 4:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) obj;
                ((pq7) obj2).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 5:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                ((pq7) obj2).getNotificationCenter().k(j38.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 6:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) obj;
                ((pq7) obj2).getNotificationCenter().k(j38.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 7:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) obj;
                ((pq7) obj2).getNotificationCenter().k(j38.c5, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            case 8:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) obj;
                ((pq7) obj2).getNotificationCenter().k(j38.c5, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
            case 9:
                pq7 pq7Var = (pq7) obj2;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) obj;
                pq7Var.n1.clear();
                pq7Var.u1.clear();
                pq7Var.o4(updates_difference.users, false);
                pq7Var.h4(updates_difference.chats, false);
                return;
            case 10:
                pq7 pq7Var2 = (pq7) obj2;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                pq7Var2.o4(tL_channels_channelParticipant.users, false);
                pq7Var2.h4(tL_channels_channelParticipant.chats, false);
                return;
            case 11:
                pq7 pq7Var3 = (pq7) obj2;
                rb5 rb5Var = (rb5) obj;
                if (rb5Var != null) {
                    rb5Var.run();
                }
                pq7Var3.getNotificationCenter().k(2, 2);
                pq7Var3.getNotificationCenter().k(42, new Object[0]);
                return;
            case 12:
                ((pq7) obj2).getNotificationCenter().k(78, 4, ((TLRPC.TL_help_termsOfServiceUpdate) obj).terms_of_service);
                return;
            case 13:
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                ((pq7) obj2).q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 14:
                pq7 pq7Var4 = (pq7) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                pq7Var4.o4(updates_channeldifference.users, false);
                pq7Var4.h4(updates_channeldifference.chats, false);
                return;
            case 15:
                pq7 pq7Var5 = (pq7) obj2;
                pq7Var5.getClass();
                pq7Var5.K0(((TL_update.TL_updateChannel) obj).channel_id, 1, 0L, null);
                return;
            case 16:
                ((pq7) obj2).Z2((TLRPC.TL_help_appConfig) obj);
                return;
            case 17:
                pq7 pq7Var6 = (pq7) obj2;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                pq7Var6.o4(updates.users, false);
                pq7Var6.h4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList = updates.chats;
                if (arrayList == null || arrayList.isEmpty()) {
                    pq7Var6.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    pq7Var6.getNotificationCenter().k(31, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 18:
                kyc kycVar = (kyc) obj2;
                Runnable runnable = (Runnable) obj;
                if (kycVar != null) {
                    kycVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                pq7 pq7Var7 = (pq7) obj2;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) obj;
                pq7Var7.o4(tL_channels_sendAsPeers.users, false);
                pq7Var7.h4(tL_channels_sendAsPeers.chats, false);
                return;
            case 20:
                pq7 pq7Var8 = (pq7) obj2;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                pq7Var8.getClass();
                pq7Var8.o4(messages_sponsoredmessages.users, false);
                pq7Var8.h4(messages_sponsoredmessages.chats, false);
                return;
            case 21:
                ((it2) obj2).a(0, (TLRPC.TL_error) obj);
                return;
            case 22:
                pq7 pq7Var9 = (pq7) obj2;
                ((sj7) obj).a(pq7Var9.V4);
                pq7Var9.U4 = false;
                return;
            case 23:
                oc2 oc2Var = (oc2) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (oc2Var != null) {
                    oc2Var.a(tL_error);
                    return;
                }
                return;
            case 24:
                oy2 oy2Var = (oy2) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                if (oy2Var != null) {
                    oy2Var.accept(user2);
                    return;
                }
                return;
            case 25:
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                connectionsManager.sendRequest((TLMethod_auth_logOut) obj, new uk5(connectionsManager, (byte) 11));
                return;
            case 26:
                fi7 fi7Var2 = (fi7) obj;
                long E0 = fi7.E0(fi7Var2.k);
                int i1 = fi7Var2.i1();
                mv6 mv6Var = ((pq7) obj2).F0;
                ArrayList arrayList2 = (ArrayList) mv6Var.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = yz6.q(mv6Var, E0);
                }
                if (arrayList2.contains(Integer.valueOf(i1))) {
                    return;
                }
                arrayList2.add(Integer.valueOf(i1));
                return;
            case 27:
                pq7 pq7Var10 = (pq7) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                long[] f2 = pq7Var10.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (f2 != null) {
                    cn.g3(new yt6((Object) pq7Var10, (Object) f2, (Object) tL_updateMessageID, (byte) 24));
                    return;
                }
                return;
            case 28:
                jq7 jq7Var = (jq7) obj2;
                TLObject tLObject = (TLObject) obj;
                jq7Var.c = false;
                jq7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    jq7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                j38.f(jq7Var.a).k(j38.b4, new Object[0]);
                return;
            default:
                et7 et7Var = (et7) obj2;
                hj2 hj2Var = (hj2) obj;
                try {
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        SQLiteCursor queryFinalized = et7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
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
                                et7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = queryFinalized;
                                tk4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                cn.g3(new j57(hj2Var, (byte) 12));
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
                        cn.g3(new ar7(hj2Var, arrayList3, b2));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                } catch (Exception e4) {
                    e = e4;
                }
        }
    }
}
