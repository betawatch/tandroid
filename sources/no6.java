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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class no6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ no6(d47 d47Var, a37 a37Var, Runnable runnable) {
        this.a = (byte) 15;
        this.b = d47Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pg7 pg7Var;
        long U;
        long S;
        float N;
        float f;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        mja mjaVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                ((oo6) this.b).b0((de) this.c);
                break;
            case 1:
                vq6 vq6Var = (vq6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                vq6Var.d0 = false;
                if (tL_error == null) {
                    nq6 m0 = vq6Var.m0();
                    vq6Var.k0.clear();
                    vq6Var.o0(m0);
                    break;
                }
                break;
            case 2:
                mq6 mq6Var = (mq6) this.b;
                TLObject tLObject = (TLObject) this.c;
                vq6 vq6Var2 = mq6Var.a;
                nq6 m02 = vq6Var2.m0();
                vq6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = vq6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    vq6Var2.getMessagesStorage().A1(vq6Var2.d.invitesCount, vq6Var2.n);
                }
                vq6Var2.o0(m02);
                break;
            case 3:
                ws6 ws6Var = (ws6) this.b;
                if (!((boolean[]) this.c)[0] && (pg7Var = ws6Var.R) != null) {
                    pg7Var.run();
                }
                ws6Var.R = null;
                break;
            case 4:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    tpc tpcVar = mediaController.k0;
                    if (tpcVar != null) {
                        tpcVar.l0();
                    }
                    tpc tpcVar2 = new tpc(false, false);
                    mediaController.k0 = tpcVar2;
                    tpcVar2.K = new qd(mediaController, i, (byte) 10);
                    tpcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    tpc tpcVar3 = mediaController.k0;
                    if (tpcVar3 != null) {
                        tpcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 5:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                wf4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 6:
                MediaController mediaController2 = (MediaController) this.b;
                ab7 ab7Var = (ab7) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.K1;
                mediaController2.P(ab7Var, true);
                break;
            case 7:
                z03 z03Var = (z03) this.b;
                ab7 ab7Var2 = (ab7) this.c;
                MediaController mediaController3 = (MediaController) z03Var.c;
                tpc tpcVar4 = mediaController3.j0;
                if ((tpcVar4 != null || mediaController3.F0 != null) && !mediaController3.h0) {
                    try {
                        tpc tpcVar5 = mediaController3.F0;
                        if (tpcVar5 != null) {
                            U = tpcVar5.U();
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
                            U = tpcVar4.U();
                            S = ((MediaController) z03Var.c).j0.S();
                            float f3 = U >= 0 ? S / U : 0.0f;
                            N = ((MediaController) z03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) z03Var.c).u0 == 0.0f) {
                                f = f3;
                            }
                        }
                        MediaController mediaController4 = (MediaController) z03Var.c;
                        ab7Var2.j0 = (int) (U / 1000);
                        ab7Var2.b0 = f;
                        ab7Var2.i0 = (int) (S / 1000);
                        ab7Var2.e0 = S;
                        ab7Var2.f0 = U;
                        ab7Var2.g0 = N;
                        if (f >= 0.0f && mediaController4.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) z03Var.c;
                            if (elapsedRealtime - mediaController5.p0 >= 1000) {
                                String str = mediaController5.o0;
                                mediaController5.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new fu6(str, f, (byte) 0));
                            }
                        }
                        rv7.f(ab7Var2.K1).k(rv7.g2, Integer.valueOf(ab7Var2.f1()), Float.valueOf(f));
                        break;
                    } catch (Exception e2) {
                        bg4.g(e2, true);
                        return;
                    }
                }
                break;
            case 8:
                ou6 ou6Var = (ou6) this.b;
                ab7 ab7Var3 = (ab7) this.c;
                TLRPC.Document F0 = ab7Var3.F0();
                TLRPC.Document document = ab7Var3.g3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    ou6Var.d.put(wf4.s(null, F0), ab7Var3);
                    wf4.H(ou6Var.a.a).Z(F0, ab7Var3, 3, ab7.V5(ab7Var3.k) ? 2 : 0);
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
                jx6 jx6Var = (jx6) this.c;
                if (!zArr[0]) {
                    jx6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 11:
                py6 py6Var = (py6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = py6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        py6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.f3(new sv6(py6Var, tL_messages_stickerSet, r9));
                        break;
                    }
                } catch (Throwable th) {
                    bg4.g(th, true);
                    return;
                }
                break;
            case 12:
                py6 py6Var2 = (py6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    py6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    py6Var2.getMessagesStorage().b.beginTransaction();
                    py6Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = py6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, ab7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    py6Var2.getMessagesStorage().b.commitTransaction();
                    bm.f3(new ov6(py6Var2, (byte) 6));
                    break;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
            case 13:
                vw4 vw4Var = (vw4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((py6) vw4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 14:
                jr jrVar = (jr) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((py6) jrVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                rv7.e().k(rv7.Z4, new Object[0]);
                break;
            case 15:
                d47 d47Var = (d47) this.b;
                Runnable runnable2 = (Runnable) this.c;
                d47Var.getClass();
                runnable2.run();
                break;
            case 16:
                d47 d47Var2 = (d47) this.b;
                ip8 ip8Var = (ip8) this.c;
                u47 u47Var = d47Var2.h;
                d47Var2.t = ip8Var;
                pu6 pu6Var = new pu6(d47Var2, ip8Var);
                ip8Var.y(pu6Var);
                d47Var2.u = pu6Var;
                try {
                    u47Var.l.p(0, ip8Var);
                } catch (RemoteException e4) {
                    jqd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((k37) u47Var.p.b).a.setActive(true);
                d47Var2.s = new ep8(ip8Var.U(), 0, ip8Var.R0(), ip8Var.Q0(), ip8Var.Q0(), 0, ip8Var.e(), ip8Var.x0(), ip8Var.F0(), ip8Var.B(), ip8Var.T0(), 0, ip8Var.m0(18) ? ip8Var.g0() : sz6.M, ip8Var.m0(22) ? ip8Var.D() : 1.0f, 1.0f, ip8Var.m0(21) ? ip8Var.F() : y00.i, 0, ip8Var.m0(28) ? ip8Var.h0() : i73.d, ip8Var.H(), ip8Var.m0(23) ? ip8Var.i() : 0, ip8Var.m0(23) && ip8Var.z0(), ip8Var.s(), 1, ip8Var.v0(), ip8Var.h(), ip8Var.k(), ip8Var.d(), ip8Var.U0(), ip8Var.O0(), ip8Var.X(), ip8Var.x(), ip8Var.m0(30) ? ip8Var.f0() : lcc.b, ip8Var.G0());
                d47Var2.f(ip8Var.q());
                break;
            case 17:
                mu5 mu5Var = (mu5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    mjaVar = (mja) mu5Var.a;
                    k7f.l(mjaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    jqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    mjaVar = new mja(-1);
                } catch (CancellationException e6) {
                    jqd.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    mjaVar = new mja(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    jqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    mjaVar = new mja(-1);
                }
                resultReceiver.send(mjaVar.a, mjaVar.b);
                break;
            case 18:
                ((ew2) this.b).accept((d67) this.c);
                break;
            case 19:
                u02 u02Var = (u02) this.b;
                n7 n7Var = (n7) this.c;
                u02Var.r0(true);
                n7Var.requestFocus();
                bm.f3(new mz5(n7Var, b));
                break;
            case 20:
                j77 j77Var = (j77) this.b;
                x67 x67Var = (x67) this.c;
                int i5 = j77Var.k;
                e eVar = j77Var.g;
                TLRPC.TL_chatInviteImporter importer = x67Var.getImporter();
                j77Var.r = importer;
                LongSparseArray longSparseArray = j77Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = bm.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (j77Var.s == null) {
                            i77 i77Var = new i77(j77Var, eVar.getParentActivity(), (dg9) x67Var.getParent(), eVar.getResourceProvider(), j77Var.a);
                            j77Var.s = i77Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = j77Var.r;
                            mf0 avatarImageView = x67Var.getAvatarImageView();
                            TextView textView = i77Var.e;
                            k29 k29Var = i77Var.h;
                            i77Var.r = tL_chatInviteImporter;
                            i77Var.w = avatarImageView;
                            TLRPC.User X1 = lj7.s1(i5).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            st5 m = st5.m(i5, 0, X1);
                            st5 m2 = st5.m(i5, 1, X1);
                            if (lj7.s1(i5).Y1(tL_chatInviteImporter.user_id) == null) {
                                lj7.s1(i5).o3(0, X1, false);
                            }
                            k29Var.setParentAvatarImage(avatarImageView);
                            k29Var.M(tL_chatInviteImporter.user_id, true);
                            k29Var.H(null, m, m2, true);
                            i77Var.d.setText(rlc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            i77Var.E.requestLayout();
                            j77Var.s.setOnDismissListener(new o1(j77Var, (byte) 27));
                            j77Var.s.show();
                            break;
                        }
                    } else {
                        j77Var.b = true;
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
                ab7 ab7Var4 = (ab7) this.b;
                ab7Var4.n = (TLRPC.Document) this.c;
                rv7.f(ab7Var4.K1).k(rv7.D1, ab7Var4);
                break;
            case 22:
                ld7 ld7Var = (ld7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (ld7Var.getParentActivity() != null) {
                    Toast.makeText(ld7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 23:
                lj7 lj7Var = (lj7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] f22 = lj7Var.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (f22 != null) {
                    bm.f3(new tn6((Object) lj7Var, (Object) f22, (Object) tL_updateMessageID, (byte) 20));
                    break;
                }
                break;
            case 24:
                lj7 lj7Var2 = (lj7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                lj7Var2.getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 25:
                lj7 lj7Var3 = (lj7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                lj7Var3.getNotificationCenter().k(rv7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 26:
                lj7 lj7Var4 = (lj7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                lj7Var4.getNotificationCenter().k(rv7.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 27:
                lj7 lj7Var5 = (lj7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                lj7Var5.getNotificationCenter().k(rv7.Y4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 28:
                lj7 lj7Var6 = (lj7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                lj7Var6.getNotificationCenter().k(rv7.Y4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            default:
                lj7 lj7Var7 = (lj7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                lj7Var7.k4(tL_channels_channelParticipant.users, false);
                lj7Var7.d4(tL_channels_channelParticipant.chats, false);
                break;
        }
    }

    public /* synthetic */ no6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
