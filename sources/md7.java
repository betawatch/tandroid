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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class md7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ md7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r6 == null) goto L32;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        SQLiteCursor sQLiteCursor = null;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ud7 ud7Var = (ud7) obj2;
                hd7 hd7Var = (hd7) obj;
                int i = ud7Var.k;
                e eVar = ud7Var.g;
                TLRPC.TL_chatInviteImporter importer = hd7Var.getImporter();
                ud7Var.r = importer;
                LongSparseArray longSparseArray = ud7Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().p4(user, false, false);
                    Point point = an.q;
                    boolean z = point.x > point.y;
                    if (user.photo == null || z) {
                        ud7Var.b = true;
                        eVar.dismissCurrentDialog();
                        Bundle bundle = new Bundle();
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        bundle.putLong("user_id", user.id);
                        bundle.putBoolean("removeFragmentOnChatOpen", false);
                        eVar.presentFragment(profileActivity);
                        return;
                    }
                    if (ud7Var.s == null) {
                        td7 td7Var = new td7(ud7Var, eVar.getParentActivity(), (pn9) hd7Var.getParent(), eVar.getResourceProvider(), ud7Var.a);
                        ud7Var.s = td7Var;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = ud7Var.r;
                        vg0 avatarImageView = hd7Var.getAvatarImageView();
                        td7Var.r = tL_chatInviteImporter;
                        td7Var.w = avatarImageView;
                        TLRPC.User b22 = wp7.w1(i).b2(Long.valueOf(tL_chatInviteImporter.user_id));
                        mz5 m = mz5.m(i, 0, b22);
                        mz5 m2 = mz5.m(i, 1, b22);
                        if (wp7.w1(i).c2(tL_chatInviteImporter.user_id) == null) {
                            wp7.w1(i).t3(0, b22, false);
                        }
                        m99 m99Var = td7Var.h;
                        m99Var.setParentAvatarImage(avatarImageView);
                        m99Var.M(tL_chatInviteImporter.user_id, true);
                        m99Var.H(null, m, m2, true);
                        td7Var.d.setText(nee.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                        String str = tL_chatInviteImporter.about;
                        TextView textView = td7Var.e;
                        textView.setText(str);
                        textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? 8 : 0);
                        td7Var.H.requestLayout();
                        ud7Var.s.setOnDismissListener(new n1(ud7Var, (byte) 27));
                        ud7Var.s.show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                hh7 hh7Var = (hh7) obj2;
                hh7Var.n = (TLRPC.Document) obj;
                q28.f(hh7Var.K1).k(q28.D1, hh7Var);
                return;
            case 2:
                sj7 sj7Var = (sj7) obj2;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) obj;
                if (sj7Var.getParentActivity() != null) {
                    Toast.makeText(sj7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 3:
                wp7 wp7Var = (wp7) obj2;
                woc wocVar = (woc) obj;
                wp7Var.n1.clear();
                wp7Var.u1.clear();
                wp7Var.q4(wocVar.users, false);
                wp7Var.j4(wocVar.chats, false);
                return;
            case 4:
                wp7 wp7Var2 = (wp7) obj2;
                kbc kbcVar = (kbc) obj;
                long[] g2 = wp7Var2.getMessagesStorage().g2(kbcVar.random_id, 0L, null, kbcVar.id, 0, -1, 0);
                if (g2 != null) {
                    an.h3(new pt6((Object) wp7Var2, (Object) g2, (Object) kbcVar, (byte) 23));
                    return;
                }
                return;
            case 5:
                rdc rdcVar = (rdc) obj;
                ((wp7) obj2).getNotificationCenter().k(78, 2, rdcVar.message, rdcVar.type);
                return;
            case 6:
                bbc bbcVar = (bbc) obj;
                ((wp7) obj2).getNotificationCenter().k(q28.I2, Long.valueOf(bbcVar.call.id), bbcVar, Boolean.FALSE);
                return;
            case 7:
                y9c y9cVar = (y9c) obj;
                ((wp7) obj2).getNotificationCenter().k(q28.I2, Long.valueOf(y9cVar.call.id), y9cVar, Boolean.FALSE);
                return;
            case 8:
                lec lecVar = (lec) obj;
                ((wp7) obj2).getNotificationCenter().k(q28.c5, Long.valueOf(lecVar.user_id), lecVar.action);
                return;
            case 9:
                s9c s9cVar = (s9c) obj;
                ((wp7) obj2).getNotificationCenter().k(q28.c5, Long.valueOf(-s9cVar.chat_id), s9cVar.action);
                return;
            case 10:
                ((wp7) obj2).getNotificationCenter().k(78, 4, ((jjc) obj).terms_of_service);
                return;
            case 11:
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                ((wp7) obj2).q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 12:
                wp7 wp7Var3 = (wp7) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                wp7Var3.q4(updates_channeldifference.users, false);
                wp7Var3.j4(updates_channeldifference.chats, false);
                return;
            case 13:
                wp7 wp7Var4 = (wp7) obj2;
                kb5 kb5Var = (kb5) obj;
                if (kb5Var != null) {
                    kb5Var.run();
                }
                wp7Var4.getNotificationCenter().k(2, 2);
                wp7Var4.getNotificationCenter().k(42, new Object[0]);
                return;
            case 14:
                wp7 wp7Var5 = (wp7) obj2;
                wp7Var5.getClass();
                wp7Var5.L0(((b9c) obj).channel_id, 1, 0L, null);
                return;
            case 15:
                ((wp7) obj2).a3((TLRPC.TL_help_appConfig) obj);
                return;
            case 16:
                wp7 wp7Var6 = (wp7) obj2;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                wp7Var6.q4(tL_channels_channelParticipant.users, false);
                wp7Var6.j4(tL_channels_channelParticipant.chats, false);
                return;
            case 17:
                wp7 wp7Var7 = (wp7) obj2;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                wp7Var7.q4(updates.users, false);
                wp7Var7.j4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList = updates.chats;
                if (arrayList == null || arrayList.isEmpty()) {
                    wp7Var7.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    wp7Var7.getNotificationCenter().k(31, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 18:
                wp7 wp7Var8 = (wp7) obj2;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) obj;
                wp7Var8.q4(tL_channels_sendAsPeers.users, false);
                wp7Var8.j4(tL_channels_sendAsPeers.chats, false);
                return;
            case 19:
                wp7 wp7Var9 = (wp7) obj2;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                wp7Var9.getClass();
                wp7Var9.q4(messages_sponsoredmessages.users, false);
                wp7Var9.j4(messages_sponsoredmessages.chats, false);
                return;
            case 20:
                ege egeVar = (ege) obj2;
                Runnable runnable = (Runnable) obj;
                if (egeVar != null) {
                    egeVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 21:
                wp7 wp7Var10 = (wp7) obj2;
                ((sh7) obj).a(wp7Var10.V4);
                wp7Var10.U4 = false;
                return;
            case 22:
                fc2 fc2Var = (fc2) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (fc2Var != null) {
                    fc2Var.a(tL_error);
                    return;
                }
                return;
            case 23:
                ((zs2) obj2).a(0, (TLRPC.TL_error) obj);
                return;
            case 24:
                fy2 fy2Var = (fy2) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                if (fy2Var != null) {
                    fy2Var.accept(user2);
                    return;
                }
                return;
            case 25:
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                connectionsManager.sendRequest((hvc) obj, new jk5(connectionsManager, (byte) 9));
                return;
            case 26:
                hh7 hh7Var2 = (hh7) obj;
                long E0 = hh7.E0(hh7Var2.k);
                int i1 = hh7Var2.i1();
                dv6 dv6Var = ((wp7) obj2).F0;
                ArrayList arrayList2 = (ArrayList) dv6Var.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = cz6.r(dv6Var, E0);
                }
                if (arrayList2.contains(Integer.valueOf(i1))) {
                    return;
                }
                arrayList2.add(Integer.valueOf(i1));
                return;
            case 27:
                qp7 qp7Var = (qp7) obj2;
                TLObject tLObject = (TLObject) obj;
                qp7Var.c = false;
                qp7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    qp7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                q28.f(qp7Var.a).k(q28.b4, new Object[0]);
                return;
            case 28:
                ms7 ms7Var = (ms7) obj2;
                xi2 xi2Var = (xi2) obj;
                try {
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        SQLiteCursor queryFinalized = ms7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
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
                                ms7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = queryFinalized;
                                lk4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                an.h3(new o47(xi2Var, (byte) 12));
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
                        an.h3(new qq7(xi2Var, arrayList3, b2));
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
                ((wn7) obj2).a(((int[]) obj)[0]);
                return;
        }
    }
}
