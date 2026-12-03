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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class nr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nr6(w17 w17Var, u07 u07Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = w17Var;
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
                u87 u87Var = (u87) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController.U(u87Var, true);
                break;
            case 2:
                ((MediaController) ((gw3) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 3:
                g03 g03Var = (g03) this.b;
                u87 u87Var2 = (u87) this.c;
                MediaController mediaController2 = (MediaController) g03Var.c;
                mlc mlcVar = mediaController2.j0;
                if ((mlcVar != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        mlc mlcVar2 = mediaController2.F0;
                        if (mlcVar2 != null) {
                            U = mlcVar2.U();
                            S = ((MediaController) g03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f3 = U;
                                f2 = ((MediaController) g03Var.c).F0.N() / f3;
                                f = S / f3;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = mlcVar.U();
                            S = ((MediaController) g03Var.c).j0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float N = ((MediaController) g03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) g03Var.c).u0 == 0.0f) {
                                f2 = N;
                            }
                        }
                        MediaController mediaController3 = (MediaController) g03Var.c;
                        u87Var2.j0 = (int) (U / 1000);
                        u87Var2.b0 = f;
                        u87Var2.i0 = (int) (S / 1000);
                        u87Var2.e0 = S;
                        u87Var2.f0 = U;
                        u87Var2.g0 = f2;
                        if (f >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) g03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new as6(str, f, (byte) 0));
                            }
                        }
                        es7.f(u87Var2.K1).k(es7.e2, Integer.valueOf(u87Var2.f1()), Float.valueOf(f));
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                break;
            case 4:
                is6 is6Var = (is6) this.b;
                u87 u87Var3 = (u87) this.c;
                TLRPC.Document F0 = u87Var3.F0();
                TLRPC.Document document = u87Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    is6Var.d.put(qe4.s(null, F0), u87Var3);
                    qe4.H(is6Var.a.a).Z(F0, u87Var3, 3, u87.S5(u87Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 5:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    pl.e3(runnable);
                    break;
                }
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.b;
                cv6 cv6Var = (cv6) this.c;
                if (!zArr[0]) {
                    cv6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 7:
                iw6 iw6Var = (iw6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = iw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        iw6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        pl.e3(new lt6(iw6Var, tL_messages_stickerSet, r11));
                        break;
                    }
                } catch (Throwable th) {
                    ve4.g(th, true);
                    return;
                }
                break;
            case 8:
                iw6 iw6Var2 = (iw6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    iw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    iw6Var2.getMessagesStorage().b.beginTransaction();
                    iw6Var2.getMessagesStorage().o1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = iw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i = 0; i < tL_contacts_topPeers.categories.size(); i++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i2 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i3 = 0; i3 < tL_topPeerCategoryPeers.peers.size(); i3++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i3);
                            executeFast.requery();
                            executeFast.bindLong(1, u87.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i2);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    iw6Var2.getMessagesStorage().b.commitTransaction();
                    pl.e3(new ht6(iw6Var2, (byte) 6));
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 9:
                qv4 qv4Var = (qv4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((iw6) qv4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 10:
                wq wqVar = (wq) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((iw6) wqVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                es7.e().k(es7.X4, new Object[0]);
                break;
            case 11:
                w17 w17Var = (w17) this.b;
                Runnable runnable2 = (Runnable) this.c;
                w17Var.getClass();
                runnable2.run();
                break;
            case 12:
                w17 w17Var2 = (w17) this.b;
                ul8 ul8Var = (ul8) this.c;
                o27 o27Var = w17Var2.h;
                w17Var2.t = ul8Var;
                js6 js6Var = new js6(w17Var2, ul8Var);
                ul8Var.y(js6Var);
                w17Var2.u = js6Var;
                try {
                    o27Var.l.p(0, ul8Var);
                } catch (RemoteException e3) {
                    amd.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((e17) o27Var.p.b).a.setActive(true);
                w17Var2.s = new ql8(ul8Var.U(), 0, ul8Var.R0(), ul8Var.Q0(), ul8Var.Q0(), 0, ul8Var.i(), ul8Var.x0(), ul8Var.F0(), ul8Var.B(), ul8Var.T0(), 0, ul8Var.m0(18) ? ul8Var.g0() : lx6.M, ul8Var.m0(22) ? ul8Var.D() : 1.0f, 1.0f, ul8Var.m0(21) ? ul8Var.F() : o00.i, 0, ul8Var.m0(28) ? ul8Var.h0() : n63.d, ul8Var.H(), ul8Var.m0(23) ? ul8Var.l() : 0, ul8Var.m0(23) && ul8Var.z0(), ul8Var.s(), 1, ul8Var.v0(), ul8Var.h(), ul8Var.g(), ul8Var.f(), ul8Var.U0(), ul8Var.O0(), ul8Var.X(), ul8Var.x(), ul8Var.m0(30) ? ul8Var.f0() : d8c.b, ul8Var.G0());
                w17Var2.f(ul8Var.q());
                break;
            case 13:
                yr5 yr5Var = (yr5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    tfaVar = (tfa) yr5Var.a;
                    v2f.l(tfaVar, "SessionResult must not be null");
                } catch (InterruptedException e4) {
                    e = e4;
                    amd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    tfaVar = new tfa(-1);
                } catch (CancellationException e5) {
                    amd.g("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    tfaVar = new tfa(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    amd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    tfaVar = new tfa(-1);
                }
                resultReceiver.send(tfaVar.a, tfaVar.b);
                break;
            case 14:
                ((lv2) this.b).accept((x37) this.c);
                break;
            case 15:
                p02 p02Var = (p02) this.b;
                l7 l7Var = (l7) this.c;
                p02Var.r0(true);
                l7Var.requestFocus();
                pl.e3(new zw5(l7Var, b));
                break;
            case 16:
                d57 d57Var = (d57) this.b;
                r47 r47Var = (r47) this.c;
                int i4 = d57Var.k;
                e eVar = d57Var.g;
                TLRPC.TL_chatInviteImporter importer = r47Var.getImporter();
                d57Var.r = importer;
                LongSparseArray longSparseArray = d57Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = pl.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (d57Var.s == null) {
                            c57 c57Var = new c57(d57Var, eVar.getParentActivity(), (mc9) r47Var.getParent(), eVar.getResourceProvider(), d57Var.a);
                            d57Var.s = c57Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = d57Var.r;
                            bf0 avatarImageView = r47Var.getAvatarImageView();
                            TextView textView = c57Var.e;
                            py8 py8Var = c57Var.h;
                            c57Var.r = tL_chatInviteImporter;
                            c57Var.w = avatarImageView;
                            TLRPC.User X1 = ah7.s1(i4).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            er5 m = er5.m(i4, 0, X1);
                            er5 m2 = er5.m(i4, 1, X1);
                            if (ah7.s1(i4).Y1(tL_chatInviteImporter.user_id) == null) {
                                ah7.s1(i4).o3(0, X1, false);
                            }
                            py8Var.setParentAvatarImage(avatarImageView);
                            py8Var.M(tL_chatInviteImporter.user_id, true);
                            py8Var.H(null, m, m2, true);
                            c57Var.d.setText(mhc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            c57Var.E.requestLayout();
                            d57Var.s.setOnDismissListener(new o1(d57Var, (byte) 27));
                            d57Var.s.show();
                            break;
                        }
                    } else {
                        d57Var.b = true;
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
                u87 u87Var4 = (u87) this.b;
                u87Var4.n = (TLRPC.Document) this.c;
                es7.f(u87Var4.K1).k(es7.B1, u87Var4);
                break;
            case 18:
                db7 db7Var = (db7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (db7Var.getParentActivity() != null) {
                    Toast.makeText(db7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 19:
                ah7 ah7Var = (ah7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ah7Var.getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 20:
                ah7 ah7Var2 = (ah7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ah7Var2.getNotificationCenter().k(es7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 21:
                ah7 ah7Var3 = (ah7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ah7Var3.getNotificationCenter().k(es7.G2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 22:
                ah7 ah7Var4 = (ah7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ah7Var4.getNotificationCenter().k(es7.W4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 23:
                ah7 ah7Var5 = (ah7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ah7Var5.getNotificationCenter().k(es7.W4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            case 24:
                ah7 ah7Var6 = (ah7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ah7Var6.k1.clear();
                ah7Var6.r1.clear();
                ah7Var6.k4(updates_difference.users, false);
                ah7Var6.d4(updates_difference.chats, false);
                break;
            case 25:
                ah7 ah7Var7 = (ah7) this.b;
                TL_update.TL_updateChannel tL_updateChannel = (TL_update.TL_updateChannel) this.c;
                ah7Var7.getClass();
                ah7Var7.J0(tL_updateChannel.channel_id, 1, 0L, null);
                break;
            case 26:
                ((ah7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                break;
            case 27:
                ((ah7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                break;
            case 28:
                ah7 ah7Var8 = (ah7) this.b;
                vl4 vl4Var = (vl4) this.c;
                if (vl4Var != null) {
                    vl4Var.run();
                }
                ah7Var8.getNotificationCenter().k(2, 2);
                ah7Var8.getNotificationCenter().k(40, new Object[0]);
                break;
            default:
                ah7 ah7Var9 = (ah7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                ah7Var9.k4(tL_channels_channelParticipant.users, false);
                ah7Var9.d4(tL_channels_channelParticipant.chats, false);
                break;
        }
    }

    public /* synthetic */ nr6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
