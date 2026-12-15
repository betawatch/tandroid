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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class lo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lo6(a47 a47Var, x27 x27Var, Runnable runnable) {
        this.a = (byte) 15;
        this.b = a47Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mg7 mg7Var;
        long U;
        long S;
        float N;
        float f;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        jja jjaVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                ((mo6) this.b).b0((de) this.c);
                break;
            case 1:
                tq6 tq6Var = (tq6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                tq6Var.d0 = false;
                if (tL_error == null) {
                    lq6 m0 = tq6Var.m0();
                    tq6Var.k0.clear();
                    tq6Var.o0(m0);
                    break;
                }
                break;
            case 2:
                kq6 kq6Var = (kq6) this.b;
                TLObject tLObject = (TLObject) this.c;
                tq6 tq6Var2 = kq6Var.a;
                lq6 m02 = tq6Var2.m0();
                tq6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = tq6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    tq6Var2.getMessagesStorage().z1(tq6Var2.d.invitesCount, tq6Var2.n);
                }
                tq6Var2.o0(m02);
                break;
            case 3:
                us6 us6Var = (us6) this.b;
                if (!((boolean[]) this.c)[0] && (mg7Var = us6Var.R) != null) {
                    mg7Var.run();
                }
                us6Var.R = null;
                break;
            case 4:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    mpc mpcVar = mediaController.k0;
                    if (mpcVar != null) {
                        mpcVar.l0();
                    }
                    mpc mpcVar2 = new mpc(false, false);
                    mediaController.k0 = mpcVar2;
                    mpcVar2.K = new qd(mediaController, i, (byte) 10);
                    mpcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    mpc mpcVar3 = mediaController.k0;
                    if (mpcVar3 != null) {
                        mpcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 5:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                uf4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 6:
                MediaController mediaController2 = (MediaController) this.b;
                xa7 xa7Var = (xa7) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.J1;
                mediaController2.P(xa7Var, true);
                break;
            case 7:
                z03 z03Var = (z03) this.b;
                xa7 xa7Var2 = (xa7) this.c;
                MediaController mediaController3 = (MediaController) z03Var.c;
                mpc mpcVar4 = mediaController3.j0;
                if ((mpcVar4 != null || mediaController3.F0 != null) && !mediaController3.h0) {
                    try {
                        mpc mpcVar5 = mediaController3.F0;
                        if (mpcVar5 != null) {
                            U = mpcVar5.U();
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
                            U = mpcVar4.U();
                            S = ((MediaController) z03Var.c).j0.S();
                            float f3 = U >= 0 ? S / U : 0.0f;
                            N = ((MediaController) z03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) z03Var.c).u0 == 0.0f) {
                                f = f3;
                            }
                        }
                        MediaController mediaController4 = (MediaController) z03Var.c;
                        xa7Var2.j0 = (int) (U / 1000);
                        xa7Var2.b0 = f;
                        xa7Var2.i0 = (int) (S / 1000);
                        xa7Var2.e0 = S;
                        xa7Var2.f0 = U;
                        xa7Var2.g0 = N;
                        if (f >= 0.0f && mediaController4.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) z03Var.c;
                            if (elapsedRealtime - mediaController5.p0 >= 1000) {
                                String str = mediaController5.o0;
                                mediaController5.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new du6(str, f, (byte) 0));
                            }
                        }
                        ov7.f(xa7Var2.K1).k(ov7.g2, Integer.valueOf(xa7Var2.f1()), Float.valueOf(f));
                        break;
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        return;
                    }
                }
                break;
            case 8:
                mu6 mu6Var = (mu6) this.b;
                xa7 xa7Var3 = (xa7) this.c;
                TLRPC.Document F0 = xa7Var3.F0();
                TLRPC.Document document = xa7Var3.g3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    mu6Var.d.put(uf4.s(null, F0), xa7Var3);
                    uf4.H(mu6Var.a.a).Z(F0, xa7Var3, 3, xa7.V5(xa7Var3.k) ? 2 : 0);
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
                gx6 gx6Var = (gx6) this.c;
                if (!zArr[0]) {
                    gx6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 11:
                my6 my6Var = (my6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = my6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        my6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.f3(new pv6(my6Var, tL_messages_stickerSet, r9));
                        break;
                    }
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
                break;
            case 12:
                my6 my6Var2 = (my6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    my6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    my6Var2.getMessagesStorage().b.beginTransaction();
                    my6Var2.getMessagesStorage().p1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = my6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, xa7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    my6Var2.getMessagesStorage().b.commitTransaction();
                    bm.f3(new lv6(my6Var2, (byte) 6));
                    break;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 13:
                tw4 tw4Var = (tw4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((my6) tw4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 14:
                jr jrVar = (jr) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((my6) jrVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                ov7.e().k(ov7.Z4, new Object[0]);
                break;
            case 15:
                a47 a47Var = (a47) this.b;
                Runnable runnable2 = (Runnable) this.c;
                a47Var.getClass();
                runnable2.run();
                break;
            case 16:
                a47 a47Var2 = (a47) this.b;
                fp8 fp8Var = (fp8) this.c;
                r47 r47Var = a47Var2.h;
                a47Var2.t = fp8Var;
                nu6 nu6Var = new nu6(a47Var2, fp8Var);
                fp8Var.y(nu6Var);
                a47Var2.u = nu6Var;
                try {
                    r47Var.l.p(0, fp8Var);
                } catch (RemoteException e4) {
                    zpd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((h37) r47Var.p.b).a.setActive(true);
                a47Var2.s = new bp8(fp8Var.U(), 0, fp8Var.R0(), fp8Var.Q0(), fp8Var.Q0(), 0, fp8Var.e(), fp8Var.x0(), fp8Var.F0(), fp8Var.B(), fp8Var.T0(), 0, fp8Var.m0(18) ? fp8Var.g0() : pz6.M, fp8Var.m0(22) ? fp8Var.D() : 1.0f, 1.0f, fp8Var.m0(21) ? fp8Var.F() : y00.i, 0, fp8Var.m0(28) ? fp8Var.h0() : i73.d, fp8Var.H(), fp8Var.m0(23) ? fp8Var.i() : 0, fp8Var.m0(23) && fp8Var.z0(), fp8Var.s(), 1, fp8Var.v0(), fp8Var.h(), fp8Var.k(), fp8Var.d(), fp8Var.U0(), fp8Var.O0(), fp8Var.X(), fp8Var.x(), fp8Var.m0(30) ? fp8Var.f0() : ecc.b, fp8Var.G0());
                a47Var2.f(fp8Var.q());
                break;
            case 17:
                ku5 ku5Var = (ku5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    jjaVar = (jja) ku5Var.a;
                    a7f.l(jjaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    zpd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    jjaVar = new jja(-1);
                } catch (CancellationException e6) {
                    zpd.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    jjaVar = new jja(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    zpd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    jjaVar = new jja(-1);
                }
                resultReceiver.send(jjaVar.a, jjaVar.b);
                break;
            case 18:
                ((ew2) this.b).accept((a67) this.c);
                break;
            case 19:
                u02 u02Var = (u02) this.b;
                n7 n7Var = (n7) this.c;
                u02Var.r0(true);
                n7Var.requestFocus();
                bm.f3(new kz5(n7Var, b));
                break;
            case 20:
                g77 g77Var = (g77) this.b;
                u67 u67Var = (u67) this.c;
                int i5 = g77Var.k;
                e eVar = g77Var.g;
                TLRPC.TL_chatInviteImporter importer = u67Var.getImporter();
                g77Var.r = importer;
                LongSparseArray longSparseArray = g77Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = bm.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (g77Var.s == null) {
                            f77 f77Var = new f77(g77Var, eVar.getParentActivity(), (ag9) u67Var.getParent(), eVar.getResourceProvider(), g77Var.a);
                            g77Var.s = f77Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = g77Var.r;
                            mf0 avatarImageView = u67Var.getAvatarImageView();
                            TextView textView = f77Var.e;
                            h29 h29Var = f77Var.h;
                            f77Var.r = tL_chatInviteImporter;
                            f77Var.w = avatarImageView;
                            TLRPC.User X1 = ij7.s1(i5).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            qt5 m = qt5.m(i5, 0, X1);
                            qt5 m2 = qt5.m(i5, 1, X1);
                            if (ij7.s1(i5).Y1(tL_chatInviteImporter.user_id) == null) {
                                ij7.s1(i5).o3(0, X1, false);
                            }
                            h29Var.setParentAvatarImage(avatarImageView);
                            h29Var.M(tL_chatInviteImporter.user_id, true);
                            h29Var.H(null, m, m2, true);
                            f77Var.d.setText(klc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            f77Var.E.requestLayout();
                            g77Var.s.setOnDismissListener(new o1(g77Var, (byte) 27));
                            g77Var.s.show();
                            break;
                        }
                    } else {
                        g77Var.b = true;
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
                xa7 xa7Var4 = (xa7) this.b;
                xa7Var4.n = (TLRPC.Document) this.c;
                ov7.f(xa7Var4.K1).k(ov7.D1, xa7Var4);
                break;
            case 22:
                id7 id7Var = (id7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (id7Var.getParentActivity() != null) {
                    Toast.makeText(id7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 23:
                ij7 ij7Var = (ij7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] e22 = ij7Var.getMessagesStorage().e2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (e22 != null) {
                    bm.f3(new rn6((Object) ij7Var, (Object) e22, (Object) tL_updateMessageID, (byte) 20));
                    break;
                }
                break;
            case 24:
                ij7 ij7Var2 = (ij7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ij7Var2.getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 25:
                ij7 ij7Var3 = (ij7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ij7Var3.getNotificationCenter().k(ov7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 26:
                ij7 ij7Var4 = (ij7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ij7Var4.getNotificationCenter().k(ov7.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 27:
                ij7 ij7Var5 = (ij7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ij7Var5.getNotificationCenter().k(ov7.Y4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 28:
                ij7 ij7Var6 = (ij7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ij7Var6.getNotificationCenter().k(ov7.Y4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            default:
                ij7 ij7Var7 = (ij7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                ij7Var7.k4(tL_channels_channelParticipant.users, false);
                ij7Var7.d4(tL_channels_channelParticipant.chats, false);
                break;
        }
    }

    public /* synthetic */ lo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
