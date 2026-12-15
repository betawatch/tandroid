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
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qo6(g47 g47Var, d37 d37Var, Runnable runnable) {
        this.a = (byte) 15;
        this.b = g47Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sg7 sg7Var;
        long U;
        long S;
        float N;
        float f;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        pja pjaVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                ((ro6) this.b).b0((de) this.c);
                break;
            case 1:
                yq6 yq6Var = (yq6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                yq6Var.d0 = false;
                if (tL_error == null) {
                    qq6 m0 = yq6Var.m0();
                    yq6Var.k0.clear();
                    yq6Var.o0(m0);
                    break;
                }
                break;
            case 2:
                pq6 pq6Var = (pq6) this.b;
                TLObject tLObject = (TLObject) this.c;
                yq6 yq6Var2 = pq6Var.a;
                qq6 m02 = yq6Var2.m0();
                yq6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = yq6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    yq6Var2.getMessagesStorage().A1(yq6Var2.d.invitesCount, yq6Var2.n);
                }
                yq6Var2.o0(m02);
                break;
            case 3:
                zs6 zs6Var = (zs6) this.b;
                if (!((boolean[]) this.c)[0] && (sg7Var = zs6Var.R) != null) {
                    sg7Var.run();
                }
                zs6Var.R = null;
                break;
            case 4:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    xpc xpcVar = mediaController.k0;
                    if (xpcVar != null) {
                        xpcVar.l0();
                    }
                    xpc xpcVar2 = new xpc(false, false);
                    mediaController.k0 = xpcVar2;
                    xpcVar2.K = new qd(mediaController, i, (byte) 10);
                    xpcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    xpc xpcVar3 = mediaController.k0;
                    if (xpcVar3 != null) {
                        xpcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 5:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                xf4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 6:
                MediaController mediaController2 = (MediaController) this.b;
                db7 db7Var = (db7) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.K1;
                mediaController2.P(db7Var, true);
                break;
            case 7:
                z03 z03Var = (z03) this.b;
                db7 db7Var2 = (db7) this.c;
                MediaController mediaController3 = (MediaController) z03Var.c;
                xpc xpcVar4 = mediaController3.j0;
                if ((xpcVar4 != null || mediaController3.F0 != null) && !mediaController3.h0) {
                    try {
                        xpc xpcVar5 = mediaController3.F0;
                        if (xpcVar5 != null) {
                            U = xpcVar5.U();
                            S = ((MediaController) z03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f2 = U;
                                N = ((MediaController) z03Var.c).F0.N() / f2;
                                f = S / f2;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = xpcVar4.U();
                            S = ((MediaController) z03Var.c).j0.S();
                            float f3 = U >= 0 ? S / U : 0.0f;
                            N = ((MediaController) z03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) z03Var.c).u0 == 0.0f) {
                                f = f3;
                            }
                        }
                        MediaController mediaController4 = (MediaController) z03Var.c;
                        db7Var2.j0 = (int) (U / 1000);
                        db7Var2.b0 = f;
                        db7Var2.i0 = (int) (S / 1000);
                        db7Var2.e0 = S;
                        db7Var2.f0 = U;
                        db7Var2.g0 = N;
                        if (f >= 0.0f && mediaController4.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) z03Var.c;
                            if (elapsedRealtime - mediaController5.p0 >= 1000) {
                                String str = mediaController5.o0;
                                mediaController5.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new iu6(str, f, (byte) 0));
                            }
                        }
                        uv7.f(db7Var2.K1).k(uv7.g2, Integer.valueOf(db7Var2.f1()), Float.valueOf(f));
                        break;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        return;
                    }
                }
                break;
            case 8:
                ru6 ru6Var = (ru6) this.b;
                db7 db7Var3 = (db7) this.c;
                TLRPC.Document F0 = db7Var3.F0();
                TLRPC.Document document = db7Var3.g3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    ru6Var.d.put(xf4.s(null, F0), db7Var3);
                    xf4.H(ru6Var.a.a).Z(F0, db7Var3, 3, db7.V5(db7Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 9:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 10:
                boolean[] zArr = (boolean[]) this.b;
                mx6 mx6Var = (mx6) this.c;
                if (!zArr[0]) {
                    mx6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 11:
                sy6 sy6Var = (sy6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = sy6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        sy6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.f3(new vv6(sy6Var, tL_messages_stickerSet, r9));
                        break;
                    }
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
                break;
            case 12:
                sy6 sy6Var2 = (sy6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    sy6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    sy6Var2.getMessagesStorage().b.beginTransaction();
                    sy6Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = sy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, db7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    sy6Var2.getMessagesStorage().b.commitTransaction();
                    bm.f3(new rv6(sy6Var2, (byte) 6));
                    break;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            case 13:
                yw4 yw4Var = (yw4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((sy6) yw4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 14:
                jr jrVar = (jr) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((sy6) jrVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                uv7.e().k(uv7.Z4, new Object[0]);
                break;
            case 15:
                g47 g47Var = (g47) this.b;
                Runnable runnable2 = (Runnable) this.c;
                g47Var.getClass();
                runnable2.run();
                break;
            case 16:
                g47 g47Var2 = (g47) this.b;
                lp8 lp8Var = (lp8) this.c;
                x47 x47Var = g47Var2.h;
                g47Var2.t = lp8Var;
                su6 su6Var = new su6(g47Var2, lp8Var);
                lp8Var.y(su6Var);
                g47Var2.u = su6Var;
                try {
                    x47Var.l.p(0, lp8Var);
                } catch (RemoteException e4) {
                    nqd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((n37) x47Var.p.b).a.setActive(true);
                g47Var2.s = new hp8(lp8Var.U(), 0, lp8Var.R0(), lp8Var.Q0(), lp8Var.Q0(), 0, lp8Var.e(), lp8Var.x0(), lp8Var.F0(), lp8Var.B(), lp8Var.T0(), 0, lp8Var.m0(18) ? lp8Var.g0() : vz6.M, lp8Var.m0(22) ? lp8Var.D() : 1.0f, 1.0f, lp8Var.m0(21) ? lp8Var.F() : y00.i, 0, lp8Var.m0(28) ? lp8Var.h0() : i73.d, lp8Var.H(), lp8Var.m0(23) ? lp8Var.i() : 0, lp8Var.m0(23) && lp8Var.z0(), lp8Var.s(), 1, lp8Var.v0(), lp8Var.h(), lp8Var.k(), lp8Var.d(), lp8Var.U0(), lp8Var.O0(), lp8Var.X(), lp8Var.x(), lp8Var.m0(30) ? lp8Var.f0() : pcc.b, lp8Var.G0());
                g47Var2.f(lp8Var.q());
                break;
            case 17:
                pu5 pu5Var = (pu5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    pjaVar = (pja) pu5Var.a;
                    o7f.l(pjaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    nqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    pjaVar = new pja(-1);
                } catch (CancellationException e6) {
                    nqd.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    pjaVar = new pja(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    nqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    pjaVar = new pja(-1);
                }
                resultReceiver.send(pjaVar.a, pjaVar.b);
                break;
            case 18:
                ((ew2) this.b).accept((g67) this.c);
                break;
            case 19:
                u02 u02Var = (u02) this.b;
                n7 n7Var = (n7) this.c;
                u02Var.r0(true);
                n7Var.requestFocus();
                bm.f3(new pz5(n7Var, b));
                break;
            case 20:
                m77 m77Var = (m77) this.b;
                a77 a77Var = (a77) this.c;
                int i5 = m77Var.k;
                e eVar = m77Var.g;
                TLRPC.TL_chatInviteImporter importer = a77Var.getImporter();
                m77Var.r = importer;
                LongSparseArray longSparseArray = m77Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = bm.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (m77Var.s == null) {
                            l77 l77Var = new l77(m77Var, eVar.getParentActivity(), (gg9) a77Var.getParent(), eVar.getResourceProvider(), m77Var.a);
                            m77Var.s = l77Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = m77Var.r;
                            mf0 avatarImageView = a77Var.getAvatarImageView();
                            TextView textView = l77Var.e;
                            n29 n29Var = l77Var.h;
                            l77Var.r = tL_chatInviteImporter;
                            l77Var.w = avatarImageView;
                            TLRPC.User X1 = oj7.s1(i5).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            vt5 m = vt5.m(i5, 0, X1);
                            vt5 m2 = vt5.m(i5, 1, X1);
                            if (oj7.s1(i5).Y1(tL_chatInviteImporter.user_id) == null) {
                                oj7.s1(i5).o3(0, X1, false);
                            }
                            n29Var.setParentAvatarImage(avatarImageView);
                            n29Var.M(tL_chatInviteImporter.user_id, true);
                            n29Var.H(null, m, m2, true);
                            l77Var.d.setText(wlc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            l77Var.E.requestLayout();
                            m77Var.s.setOnDismissListener(new o1(m77Var, (byte) 27));
                            m77Var.s.show();
                            break;
                        }
                    } else {
                        m77Var.b = true;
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
            case 21:
                db7 db7Var4 = (db7) this.b;
                db7Var4.n = (TLRPC.Document) this.c;
                uv7.f(db7Var4.K1).k(uv7.D1, db7Var4);
                break;
            case 22:
                od7 od7Var = (od7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (od7Var.getParentActivity() != null) {
                    Toast.makeText(od7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 23:
                oj7 oj7Var = (oj7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] f22 = oj7Var.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (f22 != null) {
                    bm.f3(new wn6((Object) oj7Var, (Object) f22, (Object) tL_updateMessageID, (byte) 20));
                    break;
                }
                break;
            case 24:
                oj7 oj7Var2 = (oj7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                oj7Var2.getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 25:
                oj7 oj7Var3 = (oj7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                oj7Var3.getNotificationCenter().k(uv7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 26:
                oj7 oj7Var4 = (oj7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                oj7Var4.getNotificationCenter().k(uv7.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 27:
                oj7 oj7Var5 = (oj7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                oj7Var5.getNotificationCenter().k(uv7.Y4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 28:
                oj7 oj7Var6 = (oj7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                oj7Var6.getNotificationCenter().k(uv7.Y4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            default:
                oj7 oj7Var7 = (oj7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                oj7Var7.k4(tL_channels_channelParticipant.users, false);
                oj7Var7.d4(tL_channels_channelParticipant.chats, false);
                break;
        }
    }

    public /* synthetic */ qo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
