// default package

import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.concurrent.ConcurrentHashMap;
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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class mr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mr6(v17 v17Var, u07 u07Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = v17Var;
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
        tfa tfaVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                qe4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 1:
                MediaController mediaController = (MediaController) this.b;
                t87 t87Var = (t87) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController.T(t87Var, true);
                break;
            case 2:
                ((MediaController) ((fw3) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 3:
                f03 f03Var = (f03) this.b;
                t87 t87Var2 = (t87) this.c;
                MediaController mediaController2 = (MediaController) f03Var.c;
                mlc mlcVar = mediaController2.j0;
                if ((mlcVar != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        mlc mlcVar2 = mediaController2.F0;
                        if (mlcVar2 != null) {
                            U = mlcVar2.U();
                            S = ((MediaController) f03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f3 = U;
                                f2 = ((MediaController) f03Var.c).F0.N() / f3;
                                f = S / f3;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = mlcVar.U();
                            S = ((MediaController) f03Var.c).j0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float N = ((MediaController) f03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) f03Var.c).u0 == 0.0f) {
                                f2 = N;
                            }
                        }
                        MediaController mediaController3 = (MediaController) f03Var.c;
                        t87Var2.j0 = (int) (U / 1000);
                        t87Var2.b0 = f;
                        t87Var2.i0 = (int) (S / 1000);
                        t87Var2.e0 = S;
                        t87Var2.f0 = U;
                        t87Var2.g0 = f2;
                        if (f >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) f03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new zr6(str, f, (byte) 0));
                            }
                        }
                        es7.f(t87Var2.K1).k(es7.e2, Integer.valueOf(t87Var2.e1()), Float.valueOf(f));
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                break;
            case 4:
                hs6 hs6Var = (hs6) this.b;
                t87 t87Var3 = (t87) this.c;
                TLRPC.Document F0 = t87Var3.F0();
                TLRPC.Document document = t87Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    hs6Var.d.put(qe4.s(null, F0), t87Var3);
                    qe4.H(hs6Var.a.a).Z(F0, t87Var3, 3, t87.R5(t87Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 5:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    ol.d3(runnable);
                    break;
                }
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.b;
                bv6 bv6Var = (bv6) this.c;
                if (!zArr[0]) {
                    bv6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 7:
                hw6 hw6Var = (hw6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = hw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        hw6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        ol.d3(new kt6(hw6Var, tL_messages_stickerSet, r11));
                        break;
                    }
                } catch (Throwable th) {
                    ve4.g(th, true);
                    return;
                }
                break;
            case 8:
                hw6 hw6Var2 = (hw6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    hw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    hw6Var2.getMessagesStorage().b.beginTransaction();
                    hw6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = hw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i = 0; i < tL_contacts_topPeers.categories.size(); i++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i2 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i3 = 0; i3 < tL_topPeerCategoryPeers.peers.size(); i3++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i3);
                            executeFast.requery();
                            executeFast.bindLong(1, t87.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i2);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    hw6Var2.getMessagesStorage().b.commitTransaction();
                    ol.d3(new gt6(hw6Var2, (byte) 6));
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 9:
                pv4 pv4Var = (pv4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((hw6) pv4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 10:
                vq vqVar = (vq) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((hw6) vqVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                es7.e().k(es7.X4, new Object[0]);
                break;
            case 11:
                v17 v17Var = (v17) this.b;
                Runnable runnable2 = (Runnable) this.c;
                v17Var.getClass();
                runnable2.run();
                break;
            case 12:
                v17 v17Var2 = (v17) this.b;
                ul8 ul8Var = (ul8) this.c;
                n27 n27Var = v17Var2.h;
                v17Var2.t = ul8Var;
                is6 is6Var = new is6(v17Var2, ul8Var);
                ul8Var.y(is6Var);
                v17Var2.u = is6Var;
                try {
                    n27Var.l.p(0, ul8Var);
                } catch (RemoteException e3) {
                    bmd.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((d17) n27Var.p.b).a.setActive(true);
                v17Var2.s = new ql8(ul8Var.U(), 0, ul8Var.R0(), ul8Var.Q0(), ul8Var.Q0(), 0, ul8Var.i(), ul8Var.x0(), ul8Var.F0(), ul8Var.B(), ul8Var.T0(), 0, ul8Var.m0(18) ? ul8Var.g0() : kx6.M, ul8Var.m0(22) ? ul8Var.D() : 1.0f, 1.0f, ul8Var.m0(21) ? ul8Var.F() : n00.i, 0, ul8Var.m0(28) ? ul8Var.h0() : m63.d, ul8Var.H(), ul8Var.m0(23) ? ul8Var.l() : 0, ul8Var.m0(23) && ul8Var.z0(), ul8Var.s(), 1, ul8Var.v0(), ul8Var.h(), ul8Var.g(), ul8Var.f(), ul8Var.U0(), ul8Var.O0(), ul8Var.X(), ul8Var.x(), ul8Var.m0(30) ? ul8Var.f0() : d8c.b, ul8Var.G0());
                v17Var2.f(ul8Var.q());
                break;
            case 13:
                xr5 xr5Var = (xr5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    tfaVar = (tfa) xr5Var.a;
                    w2f.l(tfaVar, "SessionResult must not be null");
                } catch (InterruptedException e4) {
                    e = e4;
                    bmd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    tfaVar = new tfa(-1);
                } catch (CancellationException e5) {
                    bmd.g("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    tfaVar = new tfa(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    bmd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    tfaVar = new tfa(-1);
                }
                resultReceiver.send(tfaVar.a, tfaVar.b);
                break;
            case 14:
                ((kv2) this.b).accept((w37) this.c);
                break;
            case 15:
                o02 o02Var = (o02) this.b;
                l7 l7Var = (l7) this.c;
                o02Var.r0(true);
                l7Var.requestFocus();
                ol.d3(new yw5(l7Var, b));
                break;
            case 16:
                c57 c57Var = (c57) this.b;
                q47 q47Var = (q47) this.c;
                int i4 = c57Var.k;
                e eVar = c57Var.g;
                TLRPC.TL_chatInviteImporter importer = q47Var.getImporter();
                c57Var.r = importer;
                LongSparseArray longSparseArray = c57Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().h4(user, false, false);
                    Point point = ol.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (c57Var.s == null) {
                            b57 b57Var = new b57(c57Var, eVar.getParentActivity(), (mc9) q47Var.getParent(), eVar.getResourceProvider(), c57Var.a);
                            c57Var.s = b57Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = c57Var.r;
                            af0 avatarImageView = q47Var.getAvatarImageView();
                            TextView textView = b57Var.e;
                            oy8 oy8Var = b57Var.h;
                            b57Var.r = tL_chatInviteImporter;
                            b57Var.w = avatarImageView;
                            TLRPC.User X1 = zg7.s1(i4).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            dr5 m = dr5.m(i4, 0, X1);
                            dr5 m2 = dr5.m(i4, 1, X1);
                            if (zg7.s1(i4).Y1(tL_chatInviteImporter.user_id) == null) {
                                zg7.s1(i4).n3(0, X1, false);
                            }
                            oy8Var.setParentAvatarImage(avatarImageView);
                            oy8Var.M(tL_chatInviteImporter.user_id, true);
                            oy8Var.H(null, m, m2, true);
                            b57Var.d.setText(mhc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            b57Var.E.requestLayout();
                            c57Var.s.setOnDismissListener(new o1(c57Var, (byte) 27));
                            c57Var.s.show();
                            break;
                        }
                    } else {
                        c57Var.b = true;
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
            case 17:
                t87 t87Var4 = (t87) this.b;
                t87Var4.n = (TLRPC.Document) this.c;
                es7.f(t87Var4.K1).k(es7.B1, t87Var4);
                break;
            case 18:
                cb7 cb7Var = (cb7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (cb7Var.getParentActivity() != null) {
                    Toast.makeText(cb7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 19:
                zg7 zg7Var = (zg7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = zg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    ol.d3(new jl6((Object) zg7Var, (Object) c2, (Object) tL_updateMessageID, (byte) 17));
                    break;
                }
                break;
            case 20:
                zg7 zg7Var2 = (zg7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                zg7Var2.i1.clear();
                zg7Var2.p1.clear();
                zg7Var2.i4(updates_difference.users, false);
                zg7Var2.b4(updates_difference.chats, false);
                break;
            case 21:
                zg7 zg7Var3 = (zg7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                zg7Var3.getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 22:
                zg7 zg7Var4 = (zg7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                zg7Var4.getNotificationCenter().k(es7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 23:
                zg7 zg7Var5 = (zg7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                zg7Var5.getNotificationCenter().k(es7.G2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 24:
                zg7 zg7Var6 = (zg7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                zg7Var6.getNotificationCenter().k(es7.W4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 25:
                zg7 zg7Var7 = (zg7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                zg7Var7.getNotificationCenter().k(es7.W4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            case 26:
                zg7 zg7Var8 = (zg7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                zg7Var8.i4(tL_channels_channelParticipant.users, false);
                zg7Var8.b4(tL_channels_channelParticipant.chats, false);
                break;
            case 27:
                ((zg7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                break;
            case 28:
                zg7 zg7Var9 = (zg7) this.b;
                vl4 vl4Var = (vl4) this.c;
                if (vl4Var != null) {
                    vl4Var.run();
                }
                zg7Var9.getNotificationCenter().k(2, 2);
                zg7Var9.getNotificationCenter().k(40, new Object[0]);
                break;
            default:
                ((zg7) this.b).V2((TLRPC.TL_help_appConfig) this.c);
                break;
        }
    }

    public /* synthetic */ mr6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
