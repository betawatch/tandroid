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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oo6(e47 e47Var, b37 b37Var, Runnable runnable) {
        this.a = (byte) 15;
        this.b = e47Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qg7 qg7Var;
        long U;
        long S;
        float N;
        float f;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        nja njaVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                ((po6) this.b).b0((de) this.c);
                break;
            case 1:
                wq6 wq6Var = (wq6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                wq6Var.d0 = false;
                if (tL_error == null) {
                    oq6 m0 = wq6Var.m0();
                    wq6Var.k0.clear();
                    wq6Var.o0(m0);
                    break;
                }
                break;
            case 2:
                nq6 nq6Var = (nq6) this.b;
                TLObject tLObject = (TLObject) this.c;
                wq6 wq6Var2 = nq6Var.a;
                oq6 m02 = wq6Var2.m0();
                wq6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = wq6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    wq6Var2.getMessagesStorage().A1(wq6Var2.d.invitesCount, wq6Var2.n);
                }
                wq6Var2.o0(m02);
                break;
            case 3:
                xs6 xs6Var = (xs6) this.b;
                if (!((boolean[]) this.c)[0] && (qg7Var = xs6Var.R) != null) {
                    qg7Var.run();
                }
                xs6Var.R = null;
                break;
            case 4:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    vpc vpcVar = mediaController.k0;
                    if (vpcVar != null) {
                        vpcVar.l0();
                    }
                    vpc vpcVar2 = new vpc(false, false);
                    mediaController.k0 = vpcVar2;
                    vpcVar2.K = new qd(mediaController, i, (byte) 10);
                    vpcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    vpc vpcVar3 = mediaController.k0;
                    if (vpcVar3 != null) {
                        vpcVar3.l0();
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
                bb7 bb7Var = (bb7) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.K1;
                mediaController2.P(bb7Var, true);
                break;
            case 7:
                z03 z03Var = (z03) this.b;
                bb7 bb7Var2 = (bb7) this.c;
                MediaController mediaController3 = (MediaController) z03Var.c;
                vpc vpcVar4 = mediaController3.j0;
                if ((vpcVar4 != null || mediaController3.F0 != null) && !mediaController3.h0) {
                    try {
                        vpc vpcVar5 = mediaController3.F0;
                        if (vpcVar5 != null) {
                            U = vpcVar5.U();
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
                            U = vpcVar4.U();
                            S = ((MediaController) z03Var.c).j0.S();
                            float f3 = U >= 0 ? S / U : 0.0f;
                            N = ((MediaController) z03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) z03Var.c).u0 == 0.0f) {
                                f = f3;
                            }
                        }
                        MediaController mediaController4 = (MediaController) z03Var.c;
                        bb7Var2.j0 = (int) (U / 1000);
                        bb7Var2.b0 = f;
                        bb7Var2.i0 = (int) (S / 1000);
                        bb7Var2.e0 = S;
                        bb7Var2.f0 = U;
                        bb7Var2.g0 = N;
                        if (f >= 0.0f && mediaController4.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) z03Var.c;
                            if (elapsedRealtime - mediaController5.p0 >= 1000) {
                                String str = mediaController5.o0;
                                mediaController5.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new gu6(str, f, (byte) 0));
                            }
                        }
                        sv7.f(bb7Var2.K1).k(sv7.g2, Integer.valueOf(bb7Var2.f1()), Float.valueOf(f));
                        break;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        return;
                    }
                }
                break;
            case 8:
                pu6 pu6Var = (pu6) this.b;
                bb7 bb7Var3 = (bb7) this.c;
                TLRPC.Document F0 = bb7Var3.F0();
                TLRPC.Document document = bb7Var3.g3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    pu6Var.d.put(xf4.s(null, F0), bb7Var3);
                    xf4.H(pu6Var.a.a).Z(F0, bb7Var3, 3, bb7.V5(bb7Var3.k) ? 2 : 0);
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
                kx6 kx6Var = (kx6) this.c;
                if (!zArr[0]) {
                    kx6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 11:
                qy6 qy6Var = (qy6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = qy6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        qy6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.f3(new tv6(qy6Var, tL_messages_stickerSet, r9));
                        break;
                    }
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
                break;
            case 12:
                qy6 qy6Var2 = (qy6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    qy6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    qy6Var2.getMessagesStorage().b.beginTransaction();
                    qy6Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = qy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, bb7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    qy6Var2.getMessagesStorage().b.commitTransaction();
                    bm.f3(new pv6(qy6Var2, (byte) 6));
                    break;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            case 13:
                ww4 ww4Var = (ww4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((qy6) ww4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 14:
                jr jrVar = (jr) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((qy6) jrVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                sv7.e().k(sv7.Z4, new Object[0]);
                break;
            case 15:
                e47 e47Var = (e47) this.b;
                Runnable runnable2 = (Runnable) this.c;
                e47Var.getClass();
                runnable2.run();
                break;
            case 16:
                e47 e47Var2 = (e47) this.b;
                jp8 jp8Var = (jp8) this.c;
                v47 v47Var = e47Var2.h;
                e47Var2.t = jp8Var;
                qu6 qu6Var = new qu6(e47Var2, jp8Var);
                jp8Var.y(qu6Var);
                e47Var2.u = qu6Var;
                try {
                    v47Var.l.p(0, jp8Var);
                } catch (RemoteException e4) {
                    lqd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((l37) v47Var.p.b).a.setActive(true);
                e47Var2.s = new fp8(jp8Var.U(), 0, jp8Var.R0(), jp8Var.Q0(), jp8Var.Q0(), 0, jp8Var.e(), jp8Var.x0(), jp8Var.F0(), jp8Var.B(), jp8Var.T0(), 0, jp8Var.m0(18) ? jp8Var.g0() : tz6.M, jp8Var.m0(22) ? jp8Var.D() : 1.0f, 1.0f, jp8Var.m0(21) ? jp8Var.F() : y00.i, 0, jp8Var.m0(28) ? jp8Var.h0() : i73.d, jp8Var.H(), jp8Var.m0(23) ? jp8Var.i() : 0, jp8Var.m0(23) && jp8Var.z0(), jp8Var.s(), 1, jp8Var.v0(), jp8Var.h(), jp8Var.k(), jp8Var.d(), jp8Var.U0(), jp8Var.O0(), jp8Var.X(), jp8Var.x(), jp8Var.m0(30) ? jp8Var.f0() : ncc.b, jp8Var.G0());
                e47Var2.f(jp8Var.q());
                break;
            case 17:
                nu5 nu5Var = (nu5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    njaVar = (nja) nu5Var.a;
                    m7f.l(njaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    lqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    njaVar = new nja(-1);
                } catch (CancellationException e6) {
                    lqd.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    njaVar = new nja(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    lqd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    njaVar = new nja(-1);
                }
                resultReceiver.send(njaVar.a, njaVar.b);
                break;
            case 18:
                ((ew2) this.b).accept((e67) this.c);
                break;
            case 19:
                u02 u02Var = (u02) this.b;
                n7 n7Var = (n7) this.c;
                u02Var.r0(true);
                n7Var.requestFocus();
                bm.f3(new nz5(n7Var, b));
                break;
            case 20:
                k77 k77Var = (k77) this.b;
                y67 y67Var = (y67) this.c;
                int i5 = k77Var.k;
                e eVar = k77Var.g;
                TLRPC.TL_chatInviteImporter importer = y67Var.getImporter();
                k77Var.r = importer;
                LongSparseArray longSparseArray = k77Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = bm.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (k77Var.s == null) {
                            j77 j77Var = new j77(k77Var, eVar.getParentActivity(), (eg9) y67Var.getParent(), eVar.getResourceProvider(), k77Var.a);
                            k77Var.s = j77Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = k77Var.r;
                            mf0 avatarImageView = y67Var.getAvatarImageView();
                            TextView textView = j77Var.e;
                            l29 l29Var = j77Var.h;
                            j77Var.r = tL_chatInviteImporter;
                            j77Var.w = avatarImageView;
                            TLRPC.User X1 = mj7.s1(i5).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            tt5 m = tt5.m(i5, 0, X1);
                            tt5 m2 = tt5.m(i5, 1, X1);
                            if (mj7.s1(i5).Y1(tL_chatInviteImporter.user_id) == null) {
                                mj7.s1(i5).o3(0, X1, false);
                            }
                            l29Var.setParentAvatarImage(avatarImageView);
                            l29Var.M(tL_chatInviteImporter.user_id, true);
                            l29Var.H(null, m, m2, true);
                            j77Var.d.setText(tlc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            j77Var.E.requestLayout();
                            k77Var.s.setOnDismissListener(new o1(k77Var, (byte) 27));
                            k77Var.s.show();
                            break;
                        }
                    } else {
                        k77Var.b = true;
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
                bb7 bb7Var4 = (bb7) this.b;
                bb7Var4.n = (TLRPC.Document) this.c;
                sv7.f(bb7Var4.K1).k(sv7.D1, bb7Var4);
                break;
            case 22:
                md7 md7Var = (md7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (md7Var.getParentActivity() != null) {
                    Toast.makeText(md7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 23:
                mj7 mj7Var = (mj7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] f22 = mj7Var.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (f22 != null) {
                    bm.f3(new un6((Object) mj7Var, (Object) f22, (Object) tL_updateMessageID, (byte) 20));
                    break;
                }
                break;
            case 24:
                mj7 mj7Var2 = (mj7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                mj7Var2.getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 25:
                mj7 mj7Var3 = (mj7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                mj7Var3.getNotificationCenter().k(sv7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 26:
                mj7 mj7Var4 = (mj7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                mj7Var4.getNotificationCenter().k(sv7.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 27:
                mj7 mj7Var5 = (mj7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                mj7Var5.getNotificationCenter().k(sv7.Y4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 28:
                mj7 mj7Var6 = (mj7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                mj7Var6.getNotificationCenter().k(sv7.Y4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            default:
                mj7 mj7Var7 = (mj7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                mj7Var7.k4(tL_channels_channelParticipant.users, false);
                mj7Var7.d4(tL_channels_channelParticipant.chats, false);
                break;
        }
    }

    public /* synthetic */ oo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
