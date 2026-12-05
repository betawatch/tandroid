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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class kq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kq6(g27 g27Var, f17 f17Var, Runnable runnable) {
        this.a = (byte) 13;
        this.b = g27Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        re7 re7Var;
        long U;
        long S;
        float f;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        aha ahaVar;
        byte b = 18;
        byte b2 = 3;
        switch (this.a) {
            case 0:
                pq6 pq6Var = (pq6) this.b;
                if (!((boolean[]) this.c)[0] && (re7Var = pq6Var.R) != null) {
                    re7Var.run();
                }
                pq6Var.R = null;
                break;
            case 1:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    bnc bncVar = mediaController.k0;
                    if (bncVar != null) {
                        bncVar.l0();
                    }
                    bnc bncVar2 = new bnc(false, false);
                    mediaController.k0 = bncVar2;
                    bncVar2.K = new md(mediaController, i, (byte) 10);
                    bncVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    bnc bncVar3 = mediaController.k0;
                    if (bncVar3 != null) {
                        bncVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 2:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                ze4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 3:
                MediaController mediaController2 = (MediaController) this.b;
                e97 e97Var = (e97) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                mediaController2.U(e97Var, true);
                break;
            case 4:
                ((MediaController) ((hw3) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 5:
                f03 f03Var = (f03) this.b;
                e97 e97Var2 = (e97) this.c;
                MediaController mediaController3 = (MediaController) f03Var.c;
                bnc bncVar4 = mediaController3.j0;
                if ((bncVar4 != null || mediaController3.F0 != null) && !mediaController3.h0) {
                    try {
                        bnc bncVar5 = mediaController3.F0;
                        if (bncVar5 != null) {
                            U = bncVar5.U();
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
                            U = bncVar4.U();
                            S = ((MediaController) f03Var.c).j0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float N = ((MediaController) f03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) f03Var.c).u0 == 0.0f) {
                                f2 = N;
                            }
                        }
                        MediaController mediaController4 = (MediaController) f03Var.c;
                        e97Var2.j0 = (int) (U / 1000);
                        e97Var2.b0 = f;
                        e97Var2.i0 = (int) (S / 1000);
                        e97Var2.e0 = S;
                        e97Var2.f0 = U;
                        e97Var2.g0 = f2;
                        if (f >= 0.0f && mediaController4.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) f03Var.c;
                            if (elapsedRealtime - mediaController5.p0 >= 1000) {
                                String str = mediaController5.o0;
                                mediaController5.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new ks6(str, f, (byte) 0));
                            }
                        }
                        rt7.f(e97Var2.K1).k(rt7.g2, Integer.valueOf(e97Var2.f1()), Float.valueOf(f));
                        break;
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                        return;
                    }
                }
                break;
            case 6:
                ss6 ss6Var = (ss6) this.b;
                e97 e97Var3 = (e97) this.c;
                TLRPC.Document F0 = e97Var3.F0();
                TLRPC.Document document = e97Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    ss6Var.d.put(ze4.s(null, F0), e97Var3);
                    ze4.H(ss6Var.a.a).Z(F0, e97Var3, 3, e97.S5(e97Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 7:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    pl.e3(runnable);
                    break;
                }
                break;
            case 8:
                boolean[] zArr = (boolean[]) this.c;
                mv6 mv6Var = (mv6) this.b;
                if (!zArr[0]) {
                    mv6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 9:
                sw6 sw6Var = (sw6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = sw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        sw6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        pl.e3(new vt6(sw6Var, tL_messages_stickerSet, r12));
                        break;
                    }
                } catch (Throwable th) {
                    ef4.g(th, true);
                    return;
                }
                break;
            case 10:
                sw6 sw6Var2 = (sw6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    sw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    sw6Var2.getMessagesStorage().b.beginTransaction();
                    sw6Var2.getMessagesStorage().o1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = sw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, e97.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    sw6Var2.getMessagesStorage().b.commitTransaction();
                    pl.e3(new rt6(sw6Var2, (byte) 6));
                    break;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            case 11:
                yv4 yv4Var = (yv4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((sw6) yv4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 12:
                wq wqVar = (wq) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((sw6) wqVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                rt7.e().k(rt7.Z4, new Object[0]);
                break;
            case 13:
                g27 g27Var = (g27) this.b;
                Runnable runnable2 = (Runnable) this.c;
                g27Var.getClass();
                runnable2.run();
                break;
            case 14:
                g27 g27Var2 = (g27) this.b;
                bn8 bn8Var = (bn8) this.c;
                y27 y27Var = g27Var2.h;
                g27Var2.t = bn8Var;
                ts6 ts6Var = new ts6(g27Var2, bn8Var);
                bn8Var.y(ts6Var);
                g27Var2.u = ts6Var;
                try {
                    y27Var.l.p(0, bn8Var);
                } catch (RemoteException e4) {
                    qnd.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((o17) y27Var.p.b).a.setActive(true);
                g27Var2.s = new xm8(bn8Var.U(), 0, bn8Var.R0(), bn8Var.Q0(), bn8Var.Q0(), 0, bn8Var.i(), bn8Var.x0(), bn8Var.F0(), bn8Var.B(), bn8Var.T0(), 0, bn8Var.m0(18) ? bn8Var.g0() : vx6.M, bn8Var.m0(22) ? bn8Var.D() : 1.0f, 1.0f, bn8Var.m0(21) ? bn8Var.F() : o00.i, 0, bn8Var.m0(28) ? bn8Var.h0() : m63.d, bn8Var.H(), bn8Var.m0(23) ? bn8Var.l() : 0, bn8Var.m0(23) && bn8Var.z0(), bn8Var.s(), 1, bn8Var.v0(), bn8Var.h(), bn8Var.g(), bn8Var.f(), bn8Var.U0(), bn8Var.O0(), bn8Var.X(), bn8Var.x(), bn8Var.m0(30) ? bn8Var.f0() : r9c.b, bn8Var.G0());
                g27Var2.f(bn8Var.q());
                break;
            case 15:
                fs5 fs5Var = (fs5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    ahaVar = (aha) fs5Var.a;
                    q4f.l(ahaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    qnd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    ahaVar = new aha(-1);
                } catch (CancellationException e6) {
                    qnd.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    ahaVar = new aha(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    qnd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    ahaVar = new aha(-1);
                }
                resultReceiver.send(ahaVar.a, ahaVar.b);
                break;
            case 16:
                ((kv2) this.b).accept((h47) this.c);
                break;
            case 17:
                o02 o02Var = (o02) this.b;
                m7 m7Var = (m7) this.c;
                o02Var.r0(true);
                m7Var.requestFocus();
                pl.e3(new hx5(m7Var, b2));
                break;
            case 18:
                n57 n57Var = (n57) this.b;
                b57 b57Var = (b57) this.c;
                int i5 = n57Var.k;
                e eVar = n57Var.g;
                TLRPC.TL_chatInviteImporter importer = b57Var.getImporter();
                n57Var.r = importer;
                LongSparseArray longSparseArray = n57Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = pl.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (n57Var.s == null) {
                            m57 m57Var = new m57(n57Var, eVar.getParentActivity(), (td9) b57Var.getParent(), eVar.getResourceProvider(), n57Var.a);
                            n57Var.s = m57Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = n57Var.r;
                            bf0 avatarImageView = b57Var.getAvatarImageView();
                            TextView textView = m57Var.e;
                            wz8 wz8Var = m57Var.h;
                            m57Var.r = tL_chatInviteImporter;
                            m57Var.w = avatarImageView;
                            TLRPC.User X1 = kh7.s1(i5).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            lr5 m = lr5.m(i5, 0, X1);
                            lr5 m2 = lr5.m(i5, 1, X1);
                            if (kh7.s1(i5).Y1(tL_chatInviteImporter.user_id) == null) {
                                kh7.s1(i5).o3(0, X1, false);
                            }
                            wz8Var.setParentAvatarImage(avatarImageView);
                            wz8Var.M(tL_chatInviteImporter.user_id, true);
                            wz8Var.H(null, m, m2, true);
                            m57Var.d.setText(bjc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            m57Var.E.requestLayout();
                            n57Var.s.setOnDismissListener(new o1(n57Var, (byte) 27));
                            n57Var.s.show();
                            break;
                        }
                    } else {
                        n57Var.b = true;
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
                e97 e97Var4 = (e97) this.b;
                e97Var4.n = (TLRPC.Document) this.c;
                rt7.f(e97Var4.K1).k(rt7.D1, e97Var4);
                break;
            case 20:
                nb7 nb7Var = (nb7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (nb7Var.getParentActivity() != null) {
                    Toast.makeText(nb7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 21:
                kh7 kh7Var = (kh7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] d2 = kh7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    pl.e3(new ll6(kh7Var, d2, tL_updateMessageID, b));
                    break;
                }
                break;
            case 22:
                kh7 kh7Var2 = (kh7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                kh7Var2.getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 23:
                kh7 kh7Var3 = (kh7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                kh7Var3.getNotificationCenter().k(rt7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 24:
                kh7 kh7Var4 = (kh7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                kh7Var4.getNotificationCenter().k(rt7.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 25:
                kh7 kh7Var5 = (kh7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                kh7Var5.getNotificationCenter().k(rt7.Y4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 26:
                kh7 kh7Var6 = (kh7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                kh7Var6.getNotificationCenter().k(rt7.Y4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            case 27:
                kh7 kh7Var7 = (kh7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                kh7Var7.k1.clear();
                kh7Var7.r1.clear();
                kh7Var7.k4(updates_difference.users, false);
                kh7Var7.d4(updates_difference.chats, false);
                break;
            case 28:
                kh7 kh7Var8 = (kh7) this.b;
                TL_update.TL_updateChannel tL_updateChannel = (TL_update.TL_updateChannel) this.c;
                kh7Var8.getClass();
                kh7Var8.J0(tL_updateChannel.channel_id, 1, 0L, null);
                break;
            default:
                ((kh7) this.b).getNotificationCenter().k(78, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                break;
        }
    }

    public /* synthetic */ kq6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ kq6(boolean[] zArr, mv6 mv6Var) {
        this.a = (byte) 8;
        this.c = zArr;
        this.b = mv6Var;
    }
}
