// default package

import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class qq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qq6(m27 m27Var, l17 l17Var, Runnable runnable) {
        this.a = (byte) 13;
        this.b = m27Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        we7 we7Var;
        long U;
        long S;
        float N;
        float f;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        lha lhaVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                vq6 vq6Var = (vq6) this.b;
                if (!((boolean[]) this.c)[0] && (we7Var = vq6Var.R) != null) {
                    we7Var.run();
                }
                vq6Var.R = null;
                break;
            case 1:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    inc incVar = mediaController.k0;
                    if (incVar != null) {
                        incVar.l0();
                    }
                    inc incVar2 = new inc(false, false);
                    mediaController.k0 = incVar2;
                    incVar2.K = new rd(mediaController, i, (byte) 10);
                    incVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    inc incVar3 = mediaController.k0;
                    if (incVar3 != null) {
                        incVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 2:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                df4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 3:
                MediaController mediaController2 = (MediaController) this.b;
                k97 k97Var = (k97) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                mediaController2.U(k97Var, true);
                break;
            case 4:
                ((MediaController) ((lw3) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 5:
                k03 k03Var = (k03) this.b;
                k97 k97Var2 = (k97) this.c;
                MediaController mediaController3 = (MediaController) k03Var.c;
                inc incVar4 = mediaController3.j0;
                if ((incVar4 != null || mediaController3.F0 != null) && !mediaController3.h0) {
                    try {
                        inc incVar5 = mediaController3.F0;
                        if (incVar5 != null) {
                            U = incVar5.U();
                            S = ((MediaController) k03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f2 = U;
                                N = ((MediaController) k03Var.c).F0.N() / f2;
                                f = S / f2;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = incVar4.U();
                            S = ((MediaController) k03Var.c).j0.S();
                            float f3 = U >= 0 ? S / U : 0.0f;
                            N = ((MediaController) k03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) k03Var.c).u0 == 0.0f) {
                                f = f3;
                            }
                        }
                        MediaController mediaController4 = (MediaController) k03Var.c;
                        k97Var2.j0 = (int) (U / 1000);
                        k97Var2.b0 = f;
                        k97Var2.i0 = (int) (S / 1000);
                        k97Var2.e0 = S;
                        k97Var2.f0 = U;
                        k97Var2.g0 = N;
                        if (f >= 0.0f && mediaController4.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) k03Var.c;
                            if (elapsedRealtime - mediaController5.p0 >= 1000) {
                                String str = mediaController5.o0;
                                mediaController5.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new qs6(str, f, (byte) 0));
                            }
                        }
                        yt7.f(k97Var2.K1).k(yt7.g2, Integer.valueOf(k97Var2.f1()), Float.valueOf(f));
                        break;
                    } catch (Exception e2) {
                        if4.g(e2, true);
                        return;
                    }
                }
                break;
            case 6:
                ys6 ys6Var = (ys6) this.b;
                k97 k97Var3 = (k97) this.c;
                TLRPC.Document F0 = k97Var3.F0();
                TLRPC.Document document = k97Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    ys6Var.d.put(df4.s(null, F0), k97Var3);
                    df4.H(ys6Var.a.a).Z(F0, k97Var3, 3, k97.S5(k97Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 7:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    ul.e3(runnable);
                    break;
                }
                break;
            case 8:
                boolean[] zArr = (boolean[]) this.c;
                sv6 sv6Var = (sv6) this.b;
                if (!zArr[0]) {
                    sv6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 9:
                yw6 yw6Var = (yw6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = yw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        yw6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        ul.e3(new bu6(yw6Var, tL_messages_stickerSet, r9));
                        break;
                    }
                } catch (Throwable th) {
                    if4.g(th, true);
                    return;
                }
                break;
            case 10:
                yw6 yw6Var2 = (yw6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    yw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    yw6Var2.getMessagesStorage().b.beginTransaction();
                    yw6Var2.getMessagesStorage().o1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = yw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, k97.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    yw6Var2.getMessagesStorage().b.commitTransaction();
                    ul.e3(new xt6(yw6Var2, (byte) 6));
                    break;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            case 11:
                dw4 dw4Var = (dw4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((yw6) dw4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 12:
                br brVar = (br) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((yw6) brVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                yt7.e().k(yt7.Z4, new Object[0]);
                break;
            case 13:
                m27 m27Var = (m27) this.b;
                Runnable runnable2 = (Runnable) this.c;
                m27Var.getClass();
                runnable2.run();
                break;
            case 14:
                m27 m27Var2 = (m27) this.b;
                in8 in8Var = (in8) this.c;
                e37 e37Var = m27Var2.h;
                m27Var2.t = in8Var;
                zs6 zs6Var = new zs6(m27Var2, in8Var);
                in8Var.y(zs6Var);
                m27Var2.u = zs6Var;
                try {
                    e37Var.l.p(0, in8Var);
                } catch (RemoteException e4) {
                    vnd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((u17) e37Var.p.b).a.setActive(true);
                m27Var2.s = new en8(in8Var.U(), 0, in8Var.R0(), in8Var.Q0(), in8Var.Q0(), 0, in8Var.j(), in8Var.x0(), in8Var.F0(), in8Var.B(), in8Var.T0(), 0, in8Var.m0(18) ? in8Var.g0() : by6.M, in8Var.m0(22) ? in8Var.D() : 1.0f, 1.0f, in8Var.m0(21) ? in8Var.F() : t00.i, 0, in8Var.m0(28) ? in8Var.h0() : q63.d, in8Var.H(), in8Var.m0(23) ? in8Var.l() : 0, in8Var.m0(23) && in8Var.z0(), in8Var.s(), 1, in8Var.v0(), in8Var.h(), in8Var.g(), in8Var.e(), in8Var.U0(), in8Var.O0(), in8Var.X(), in8Var.x(), in8Var.m0(30) ? in8Var.f0() : x9c.b, in8Var.G0());
                m27Var2.f(in8Var.q());
                break;
            case 15:
                ms5 ms5Var = (ms5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    lhaVar = (lha) ms5Var.a;
                    u4f.l(lhaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    vnd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    lhaVar = new lha(-1);
                } catch (CancellationException e6) {
                    vnd.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    lhaVar = new lha(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    vnd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    lhaVar = new lha(-1);
                }
                resultReceiver.send(lhaVar.a, lhaVar.b);
                break;
            case 16:
                ((ov2) this.b).accept((n47) this.c);
                break;
            case 17:
                t02 t02Var = (t02) this.b;
                n7 n7Var = (n7) this.c;
                t02Var.r0(true);
                n7Var.requestFocus();
                ul.e3(new mx5(n7Var, b));
                break;
            case 18:
                t57 t57Var = (t57) this.b;
                h57 h57Var = (h57) this.c;
                int i5 = t57Var.k;
                e eVar = t57Var.g;
                TLRPC.TL_chatInviteImporter importer = h57Var.getImporter();
                t57Var.r = importer;
                LongSparseArray longSparseArray = t57Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = ul.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (t57Var.s == null) {
                            s57 s57Var = new s57(t57Var, eVar.getParentActivity(), (ce9) h57Var.getParent(), eVar.getResourceProvider(), t57Var.a);
                            t57Var.s = s57Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = t57Var.r;
                            gf0 avatarImageView = h57Var.getAvatarImageView();
                            TextView textView = s57Var.e;
                            g09 g09Var = s57Var.h;
                            s57Var.r = tL_chatInviteImporter;
                            s57Var.w = avatarImageView;
                            TLRPC.User X1 = qh7.s1(i5).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            sr5 m = sr5.m(i5, 0, X1);
                            sr5 m2 = sr5.m(i5, 1, X1);
                            if (qh7.s1(i5).Y1(tL_chatInviteImporter.user_id) == null) {
                                qh7.s1(i5).o3(0, X1, false);
                            }
                            g09Var.setParentAvatarImage(avatarImageView);
                            g09Var.M(tL_chatInviteImporter.user_id, true);
                            g09Var.H(null, m, m2, true);
                            s57Var.d.setText(ijc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            s57Var.E.requestLayout();
                            t57Var.s.setOnDismissListener(new o1(t57Var, (byte) 27));
                            t57Var.s.show();
                            break;
                        }
                    } else {
                        t57Var.b = true;
                        eVar.dismissCurrentDialog();
                        Bundle bundle = new Bundle();
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        bundle.putLong("user_id", user.id);
                        bundle.putBoolean("removeFragmentOnChatOpen", false);
                        eVar.presentFragment(profileActivity);
                        break;
                    }
                }
                break;
            case 19:
                k97 k97Var4 = (k97) this.b;
                k97Var4.n = (TLRPC.Document) this.c;
                yt7.f(k97Var4.K1).k(yt7.D1, k97Var4);
                break;
            case 20:
                tb7 tb7Var = (tb7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (tb7Var.getParentActivity() != null) {
                    Toast.makeText(tb7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 21:
                qh7 qh7Var = (qh7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] d2 = qh7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    ul.e3(new ql6(qh7Var, d2, tL_updateMessageID, (byte) 19));
                    break;
                }
                break;
            case 22:
                qh7 qh7Var2 = (qh7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                qh7Var2.getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 23:
                qh7 qh7Var3 = (qh7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                qh7Var3.getNotificationCenter().k(yt7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 24:
                qh7 qh7Var4 = (qh7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                qh7Var4.getNotificationCenter().k(yt7.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 25:
                qh7 qh7Var5 = (qh7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                qh7Var5.getNotificationCenter().k(yt7.Y4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 26:
                qh7 qh7Var6 = (qh7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                qh7Var6.getNotificationCenter().k(yt7.Y4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            case 27:
                qh7 qh7Var7 = (qh7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                qh7Var7.k4(tL_channels_channelParticipant.users, false);
                qh7Var7.d4(tL_channels_channelParticipant.chats, false);
                break;
            case 28:
                qh7 qh7Var8 = (qh7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                qh7Var8.q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                break;
            default:
                qh7 qh7Var9 = (qh7) this.b;
                TL_update.TL_updateChannel tL_updateChannel = (TL_update.TL_updateChannel) this.c;
                qh7Var9.getClass();
                qh7Var9.J0(tL_updateChannel.channel_id, 1, 0L, null);
                break;
        }
    }

    public /* synthetic */ qq6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ qq6(boolean[] zArr, sv6 sv6Var) {
        this.a = (byte) 8;
        this.c = zArr;
        this.b = sv6Var;
    }
}
