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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ro6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ro6(cz6 cz6Var, by6 by6Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = cz6Var;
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
        tca tcaVar;
        byte b = 18;
        byte b2 = 3;
        switch (this.a) {
            case 0:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                String[] strArr = MediaController.W1;
                tc4.H(k5Var.a).Y(tL_document, null, 1, 1);
                break;
            case 1:
                MediaController mediaController = (MediaController) this.b;
                y57 y57Var = (y57) this.c;
                String[] strArr2 = MediaController.W1;
                mediaController.V(y57Var, true);
                break;
            case 2:
                ((MediaController) ((i04) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 3:
                ry2 ry2Var = (ry2) this.b;
                y57 y57Var2 = (y57) this.c;
                MediaController mediaController2 = (MediaController) ry2Var.c;
                bic bicVar = mediaController2.j0;
                if ((bicVar != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        bic bicVar2 = mediaController2.F0;
                        if (bicVar2 != null) {
                            U = bicVar2.U();
                            S = ((MediaController) ry2Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f3 = U;
                                f2 = ((MediaController) ry2Var.c).F0.N() / f3;
                                f = S / f3;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = bicVar.U();
                            S = ((MediaController) ry2Var.c).j0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float N = ((MediaController) ry2Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) ry2Var.c).u0 == 0.0f) {
                                f2 = N;
                            }
                        }
                        MediaController mediaController3 = (MediaController) ry2Var.c;
                        y57Var2.j0 = (int) (U / 1000);
                        y57Var2.b0 = f;
                        y57Var2.i0 = (int) (S / 1000);
                        y57Var2.e0 = S;
                        y57Var2.f0 = U;
                        y57Var2.g0 = f2;
                        if (f >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) ry2Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new fp6(str, f, (byte) 0));
                            }
                        }
                        ep7.f(y57Var2.K1).k(ep7.e2, Integer.valueOf(y57Var2.e1()), Float.valueOf(f));
                        break;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                break;
            case 4:
                np6 np6Var = (np6) this.b;
                y57 y57Var3 = (y57) this.c;
                TLRPC.Document F0 = y57Var3.F0();
                TLRPC.Document document = y57Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    np6Var.d.put(tc4.s(null, F0), y57Var3);
                    tc4.H(np6Var.a.a).Y(F0, y57Var3, 3, y57.Q5(y57Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 5:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    gl.d3(runnable);
                    break;
                }
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.b;
                is6 is6Var = (is6) this.c;
                if (!zArr[0]) {
                    is6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 7:
                ot6 ot6Var = (ot6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = ot6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        ot6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        gl.d3(new qq6(ot6Var, tL_messages_stickerSet, r12));
                        break;
                    }
                } catch (Throwable th) {
                    yc4.g(th, true);
                    return;
                }
                break;
            case 8:
                ot6 ot6Var2 = (ot6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    ot6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    ot6Var2.getMessagesStorage().b.beginTransaction();
                    ot6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = ot6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i = 0; i < tL_contacts_topPeers.categories.size(); i++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i2 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i3 = 0; i3 < tL_topPeerCategoryPeers.peers.size(); i3++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i3);
                            executeFast.requery();
                            executeFast.bindLong(1, y57.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i2);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    ot6Var2.getMessagesStorage().b.commitTransaction();
                    gl.d3(new mq6(ot6Var2, (byte) 6));
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 9:
                ut4 ut4Var = (ut4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((ot6) ut4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 10:
                jq jqVar = (jq) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((ot6) jqVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                ep7.e().k(ep7.X4, new Object[0]);
                break;
            case 11:
                cz6 cz6Var = (cz6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                cz6Var.getClass();
                runnable2.run();
                break;
            case 12:
                cz6 cz6Var2 = (cz6) this.b;
                qi8 qi8Var = (qi8) this.c;
                uz6 uz6Var = cz6Var2.h;
                cz6Var2.t = qi8Var;
                op6 op6Var = new op6(cz6Var2, qi8Var);
                qi8Var.y(op6Var);
                cz6Var2.u = op6Var;
                try {
                    uz6Var.l.p(0, qi8Var);
                } catch (RemoteException e3) {
                    bid.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((ky6) uz6Var.p.b).a.setActive(true);
                cz6Var2.s = new mi8(qi8Var.U(), 0, qi8Var.R0(), qi8Var.Q0(), qi8Var.Q0(), 0, qi8Var.f(), qi8Var.x0(), qi8Var.F0(), qi8Var.B(), qi8Var.T0(), 0, qi8Var.m0(18) ? qi8Var.g0() : ru6.M, qi8Var.m0(22) ? qi8Var.D() : 1.0f, 1.0f, qi8Var.m0(21) ? qi8Var.F() : nz.i, 0, qi8Var.m0(28) ? qi8Var.h0() : w43.d, qi8Var.H(), qi8Var.m0(23) ? qi8Var.l() : 0, qi8Var.m0(23) && qi8Var.z0(), qi8Var.s(), 1, qi8Var.v0(), qi8Var.h(), qi8Var.i(), qi8Var.e(), qi8Var.U0(), qi8Var.O0(), qi8Var.X(), qi8Var.x(), qi8Var.m0(30) ? qi8Var.f0() : w4c.b, qi8Var.G0());
                cz6Var2.f(qi8Var.q());
                break;
            case 13:
                cp5 cp5Var = (cp5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    tcaVar = (tca) cp5Var.a;
                    yye.l(tcaVar, "SessionResult must not be null");
                } catch (InterruptedException e4) {
                    e = e4;
                    bid.g("MediaSessionLegacyStub", "Custom command failed", e);
                    tcaVar = new tca(-1);
                } catch (CancellationException e5) {
                    bid.g("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    tcaVar = new tca(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    bid.g("MediaSessionLegacyStub", "Custom command failed", e);
                    tcaVar = new tca(-1);
                }
                resultReceiver.send(tcaVar.a, tcaVar.b);
                break;
            case 14:
                ((xt2) this.b).accept((d17) this.c);
                break;
            case 15:
                qz1 qz1Var = (qz1) this.b;
                l7 l7Var = (l7) this.c;
                qz1Var.w0(true);
                l7Var.requestFocus();
                gl.d3(new cu5(l7Var, b2));
                break;
            case 16:
                i27 i27Var = (i27) this.b;
                w17 w17Var = (w17) this.c;
                int i4 = i27Var.k;
                e eVar = i27Var.g;
                TLRPC.TL_chatInviteImporter importer = w17Var.getImporter();
                i27Var.r = importer;
                LongSparseArray longSparseArray = i27Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().i4(user, false, false);
                    Point point = gl.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (i27Var.s == null) {
                            h27 h27Var = new h27(i27Var, eVar.getParentActivity(), (l99) w17Var.getParent(), eVar.getResourceProvider(), i27Var.a);
                            i27Var.s = h27Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = i27Var.r;
                            de0 avatarImageView = w17Var.getAvatarImageView();
                            TextView textView = h27Var.e;
                            kv8 kv8Var = h27Var.h;
                            h27Var.r = tL_chatInviteImporter;
                            h27Var.w = avatarImageView;
                            TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            io5 m = io5.m(i4, 0, X1);
                            io5 m2 = io5.m(i4, 1, X1);
                            if (ce7.s1(i4).Y1(tL_chatInviteImporter.user_id) == null) {
                                ce7.s1(i4).o3(0, X1, false);
                            }
                            kv8Var.setParentAvatarImage(avatarImageView);
                            kv8Var.M(tL_chatInviteImporter.user_id, true);
                            kv8Var.H(null, m, m2, true);
                            h27Var.d.setText(cec.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            h27Var.E.requestLayout();
                            i27Var.s.setOnDismissListener(new o1(i27Var, (byte) 26));
                            i27Var.s.show();
                            break;
                        }
                    } else {
                        i27Var.b = true;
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
                y57 y57Var4 = (y57) this.b;
                y57Var4.n = (TLRPC.Document) this.c;
                ep7.f(y57Var4.K1).k(ep7.B1, y57Var4);
                break;
            case 18:
                g87 g87Var = (g87) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (g87Var.getParentActivity() != null) {
                    Toast.makeText(g87Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 19:
                ce7 ce7Var = (ce7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = ce7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    gl.d3(new di6(ce7Var, c2, tL_updateMessageID, b));
                    break;
                }
                break;
            case 20:
                ce7 ce7Var2 = (ce7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ce7Var2.i1.clear();
                ce7Var2.p1.clear();
                ce7Var2.j4(updates_difference.users, false);
                ce7Var2.c4(updates_difference.chats, false);
                break;
            case 21:
                ce7 ce7Var3 = (ce7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ce7Var3.getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 22:
                ce7 ce7Var4 = (ce7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ce7Var4.getNotificationCenter().k(ep7.H2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 23:
                ce7 ce7Var5 = (ce7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ce7Var5.getNotificationCenter().k(ep7.H2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 24:
                ce7 ce7Var6 = (ce7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ce7Var6.getNotificationCenter().k(ep7.W4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 25:
                ce7 ce7Var7 = (ce7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ce7Var7.getNotificationCenter().k(ep7.W4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            case 26:
                ce7 ce7Var8 = (ce7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                ce7Var8.j4(tL_channels_channelParticipant.users, false);
                ce7Var8.c4(tL_channels_channelParticipant.chats, false);
                break;
            case 27:
                ((ce7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                break;
            case 28:
                ce7 ce7Var9 = (ce7) this.b;
                lm4 lm4Var = (lm4) this.c;
                if (lm4Var != null) {
                    lm4Var.run();
                }
                ce7Var9.getNotificationCenter().k(2, 2);
                ce7Var9.getNotificationCenter().k(40, new Object[0]);
                break;
            default:
                ((ce7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                break;
        }
    }

    public /* synthetic */ ro6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
