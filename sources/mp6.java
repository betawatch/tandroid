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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class mp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mp6(vz6 vz6Var, uy6 uy6Var, Runnable runnable) {
        this.a = (byte) 12;
        this.b = vz6Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long U;
        long S;
        float f;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        zca zcaVar;
        byte b = 18;
        byte b2 = 3;
        switch (this.a) {
            case 0:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    mic micVar = mediaController.k0;
                    if (micVar != null) {
                        micVar.l0();
                    }
                    mic micVar2 = new mic(false, false);
                    mediaController.k0 = micVar2;
                    micVar2.K = new ee(mediaController, i, (byte) 10);
                    micVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    mic micVar3 = mediaController.k0;
                    if (micVar3 != null) {
                        micVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 1:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                ad4.G(k5Var.a).X(tL_document, null, 1, 1);
                break;
            case 2:
                MediaController mediaController2 = (MediaController) this.b;
                s67 s67Var = (s67) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                mediaController2.U(s67Var, true);
                break;
            case 3:
                ((MediaController) ((e14) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 4:
                oz2 oz2Var = (oz2) this.b;
                s67 s67Var2 = (s67) this.c;
                MediaController mediaController3 = (MediaController) oz2Var.c;
                mic micVar4 = mediaController3.j0;
                if ((micVar4 != null || mediaController3.F0 != null) && !mediaController3.h0) {
                    try {
                        mic micVar5 = mediaController3.F0;
                        if (micVar5 != null) {
                            U = micVar5.U();
                            S = ((MediaController) oz2Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f3 = U;
                                f2 = ((MediaController) oz2Var.c).F0.N() / f3;
                                f = S / f3;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = micVar4.U();
                            S = ((MediaController) oz2Var.c).j0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float N = ((MediaController) oz2Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) oz2Var.c).u0 == 0.0f) {
                                f2 = N;
                            }
                        }
                        MediaController mediaController4 = (MediaController) oz2Var.c;
                        s67Var2.j0 = (int) (U / 1000);
                        s67Var2.b0 = f;
                        s67Var2.i0 = (int) (S / 1000);
                        s67Var2.e0 = S;
                        s67Var2.f0 = U;
                        s67Var2.g0 = f2;
                        if (f >= 0.0f && mediaController4.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) oz2Var.c;
                            if (elapsedRealtime - mediaController5.p0 >= 1000) {
                                String str = mediaController5.o0;
                                mediaController5.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new zp6(str, f, (byte) 0));
                            }
                        }
                        op7.f(s67Var2.K1).k(op7.e2, Integer.valueOf(s67Var2.e1()), Float.valueOf(f));
                        break;
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                        return;
                    }
                }
                break;
            case 5:
                hq6 hq6Var = (hq6) this.b;
                s67 s67Var3 = (s67) this.c;
                TLRPC.Document F0 = s67Var3.F0();
                TLRPC.Document document = s67Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    hq6Var.d.put(ad4.r(null, F0), s67Var3);
                    ad4.G(hq6Var.a.a).X(F0, s67Var3, 3, s67.Q5(s67Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 6:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    hm.c3(runnable);
                    break;
                }
                break;
            case 7:
                boolean[] zArr = (boolean[]) this.b;
                ct6 ct6Var = (ct6) this.c;
                if (!zArr[0]) {
                    ct6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 8:
                iu6 iu6Var = (iu6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = iu6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        iu6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        hm.c3(new kr6(iu6Var, tL_messages_stickerSet, r12));
                        break;
                    }
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
                break;
            case 9:
                iu6 iu6Var2 = (iu6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    iu6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    iu6Var2.getMessagesStorage().b.beginTransaction();
                    iu6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = iu6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, s67.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    iu6Var2.getMessagesStorage().b.commitTransaction();
                    hm.c3(new gr6(iu6Var2, (byte) 6));
                    break;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            case 10:
                zt4 zt4Var = (zt4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((iu6) zt4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 11:
                jr jrVar = (jr) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((iu6) jrVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                op7.e().k(op7.X4, new Object[0]);
                break;
            case 12:
                vz6 vz6Var = (vz6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                vz6Var.getClass();
                runnable2.run();
                break;
            case 13:
                vz6 vz6Var2 = (vz6) this.b;
                zi8 zi8Var = (zi8) this.c;
                n07 n07Var = vz6Var2.h;
                vz6Var2.t = zi8Var;
                iq6 iq6Var = new iq6(vz6Var2, zi8Var);
                zi8Var.y(iq6Var);
                vz6Var2.u = iq6Var;
                try {
                    n07Var.l.p(0, zi8Var);
                } catch (RemoteException e4) {
                    rid.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((dz6) n07Var.p.b).a.setActive(true);
                vz6Var2.s = new vi8(zi8Var.U(), 0, zi8Var.R0(), zi8Var.Q0(), zi8Var.Q0(), 0, zi8Var.f(), zi8Var.x0(), zi8Var.F0(), zi8Var.B(), zi8Var.T0(), 0, zi8Var.m0(18) ? zi8Var.g0() : lv6.M, zi8Var.m0(22) ? zi8Var.D() : 1.0f, 1.0f, zi8Var.m0(21) ? zi8Var.F() : o00.i, 0, zi8Var.m0(28) ? zi8Var.h0() : u53.d, zi8Var.H(), zi8Var.m0(23) ? zi8Var.l() : 0, zi8Var.m0(23) && zi8Var.z0(), zi8Var.s(), 1, zi8Var.v0(), zi8Var.h(), zi8Var.i(), zi8Var.e(), zi8Var.U0(), zi8Var.O0(), zi8Var.X(), zi8Var.x(), zi8Var.m0(30) ? zi8Var.f0() : g5c.b, zi8Var.G0());
                vz6Var2.f(zi8Var.q());
                break;
            case 14:
                yp5 yp5Var = (yp5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    zcaVar = (zca) yp5Var.a;
                    kze.l(zcaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    rid.g("MediaSessionLegacyStub", "Custom command failed", e);
                    zcaVar = new zca(-1);
                } catch (CancellationException e6) {
                    rid.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    zcaVar = new zca(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    rid.g("MediaSessionLegacyStub", "Custom command failed", e);
                    zcaVar = new zca(-1);
                }
                resultReceiver.send(zcaVar.a, zcaVar.b);
                break;
            case 15:
                ((tu2) this.b).accept((w17) this.c);
                break;
            case 16:
                m02 m02Var = (m02) this.b;
                l7 l7Var = (l7) this.c;
                m02Var.w0(true);
                l7Var.requestFocus();
                hm.c3(new xu5(l7Var, b2));
                break;
            case 17:
                c37 c37Var = (c37) this.b;
                q27 q27Var = (q27) this.c;
                int i5 = c37Var.k;
                e eVar = c37Var.g;
                TLRPC.TL_chatInviteImporter importer = q27Var.getImporter();
                c37Var.r = importer;
                LongSparseArray longSparseArray = c37Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = hm.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (c37Var.s == null) {
                            b37 b37Var = new b37(c37Var, eVar.getParentActivity(), (u99) q27Var.getParent(), eVar.getResourceProvider(), c37Var.a);
                            c37Var.s = b37Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = c37Var.r;
                            df0 avatarImageView = q27Var.getAvatarImageView();
                            TextView textView = b37Var.e;
                            tv8 tv8Var = b37Var.h;
                            b37Var.r = tL_chatInviteImporter;
                            b37Var.w = avatarImageView;
                            TLRPC.User Y1 = ye7.t1(i5).Y1(Long.valueOf(tL_chatInviteImporter.user_id));
                            ep5 m = ep5.m(i5, 0, Y1);
                            ep5 m2 = ep5.m(i5, 1, Y1);
                            if (ye7.t1(i5).Z1(tL_chatInviteImporter.user_id) == null) {
                                ye7.t1(i5).p3(0, Y1, false);
                            }
                            tv8Var.setParentAvatarImage(avatarImageView);
                            tv8Var.M(tL_chatInviteImporter.user_id, true);
                            tv8Var.H(null, m, m2, true);
                            b37Var.d.setText(nec.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            b37Var.E.requestLayout();
                            c37Var.s.setOnDismissListener(new o1(c37Var, (byte) 26));
                            c37Var.s.show();
                            break;
                        }
                    } else {
                        c37Var.b = true;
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
            case 18:
                s67 s67Var4 = (s67) this.b;
                s67Var4.n = (TLRPC.Document) this.c;
                op7.f(s67Var4.K1).k(op7.B1, s67Var4);
                break;
            case 19:
                a97 a97Var = (a97) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (a97Var.getParentActivity() != null) {
                    Toast.makeText(a97Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 20:
                ye7 ye7Var = (ye7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = ye7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    hm.c3(new aj6(ye7Var, c2, tL_updateMessageID, b));
                    break;
                }
                break;
            case 21:
                ye7 ye7Var2 = (ye7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ye7Var2.i1.clear();
                ye7Var2.p1.clear();
                ye7Var2.k4(updates_difference.users, false);
                ye7Var2.d4(updates_difference.chats, false);
                break;
            case 22:
                ye7 ye7Var3 = (ye7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ye7Var3.getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 23:
                ye7 ye7Var4 = (ye7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ye7Var4.getNotificationCenter().k(op7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 24:
                ye7 ye7Var5 = (ye7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ye7Var5.getNotificationCenter().k(op7.G2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 25:
                ye7 ye7Var6 = (ye7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ye7Var6.getNotificationCenter().k(op7.W4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 26:
                ye7 ye7Var7 = (ye7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ye7Var7.getNotificationCenter().k(op7.W4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            case 27:
                ye7 ye7Var8 = (ye7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                ye7Var8.k4(tL_channels_channelParticipant.users, false);
                ye7Var8.d4(tL_channels_channelParticipant.chats, false);
                break;
            case 28:
                ((ye7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                break;
            default:
                ye7 ye7Var9 = (ye7) this.b;
                na5 na5Var = (na5) this.c;
                if (na5Var != null) {
                    na5Var.run();
                }
                ye7Var9.getNotificationCenter().k(2, 2);
                ye7Var9.getNotificationCenter().k(40, new Object[0]);
                break;
        }
    }

    public /* synthetic */ mp6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
