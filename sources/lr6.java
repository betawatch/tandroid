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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class lr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lr6(u17 u17Var, t07 t07Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = u17Var;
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
        sfa sfaVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                pe4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 1:
                MediaController mediaController = (MediaController) this.b;
                s87 s87Var = (s87) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController.T(s87Var, true);
                break;
            case 2:
                ((MediaController) ((fw3) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 3:
                f03 f03Var = (f03) this.b;
                s87 s87Var2 = (s87) this.c;
                MediaController mediaController2 = (MediaController) f03Var.c;
                llc llcVar = mediaController2.j0;
                if ((llcVar != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        llc llcVar2 = mediaController2.F0;
                        if (llcVar2 != null) {
                            U = llcVar2.U();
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
                            U = llcVar.U();
                            S = ((MediaController) f03Var.c).j0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float N = ((MediaController) f03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) f03Var.c).u0 == 0.0f) {
                                f2 = N;
                            }
                        }
                        MediaController mediaController3 = (MediaController) f03Var.c;
                        s87Var2.j0 = (int) (U / 1000);
                        s87Var2.b0 = f;
                        s87Var2.i0 = (int) (S / 1000);
                        s87Var2.e0 = S;
                        s87Var2.f0 = U;
                        s87Var2.g0 = f2;
                        if (f >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) f03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new yr6(str, f, (byte) 0));
                            }
                        }
                        ds7.f(s87Var2.K1).k(ds7.e2, Integer.valueOf(s87Var2.e1()), Float.valueOf(f));
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                break;
            case 4:
                gs6 gs6Var = (gs6) this.b;
                s87 s87Var3 = (s87) this.c;
                TLRPC.Document F0 = s87Var3.F0();
                TLRPC.Document document = s87Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    gs6Var.d.put(pe4.s(null, F0), s87Var3);
                    pe4.H(gs6Var.a.a).Z(F0, s87Var3, 3, s87.R5(s87Var3.k) ? 2 : 0);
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
                av6 av6Var = (av6) this.c;
                if (!zArr[0]) {
                    av6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 7:
                gw6 gw6Var = (gw6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = gw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        gw6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        ol.d3(new jt6(gw6Var, tL_messages_stickerSet, r11));
                        break;
                    }
                } catch (Throwable th) {
                    ue4.g(th, true);
                    return;
                }
                break;
            case 8:
                gw6 gw6Var2 = (gw6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    gw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    gw6Var2.getMessagesStorage().b.beginTransaction();
                    gw6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = gw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i = 0; i < tL_contacts_topPeers.categories.size(); i++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i2 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i3 = 0; i3 < tL_topPeerCategoryPeers.peers.size(); i3++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i3);
                            executeFast.requery();
                            executeFast.bindLong(1, s87.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i2);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    gw6Var2.getMessagesStorage().b.commitTransaction();
                    ol.d3(new ft6(gw6Var2, (byte) 6));
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 9:
                ov4 ov4Var = (ov4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((gw6) ov4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 10:
                vq vqVar = (vq) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((gw6) vqVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                ds7.e().k(ds7.X4, new Object[0]);
                break;
            case 11:
                u17 u17Var = (u17) this.b;
                Runnable runnable2 = (Runnable) this.c;
                u17Var.getClass();
                runnable2.run();
                break;
            case 12:
                u17 u17Var2 = (u17) this.b;
                tl8 tl8Var = (tl8) this.c;
                m27 m27Var = u17Var2.h;
                u17Var2.t = tl8Var;
                hs6 hs6Var = new hs6(u17Var2, tl8Var);
                tl8Var.y(hs6Var);
                u17Var2.u = hs6Var;
                try {
                    m27Var.l.p(0, tl8Var);
                } catch (RemoteException e3) {
                    amd.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((c17) m27Var.p.b).a.setActive(true);
                u17Var2.s = new pl8(tl8Var.U(), 0, tl8Var.R0(), tl8Var.Q0(), tl8Var.Q0(), 0, tl8Var.i(), tl8Var.x0(), tl8Var.F0(), tl8Var.B(), tl8Var.T0(), 0, tl8Var.m0(18) ? tl8Var.g0() : jx6.M, tl8Var.m0(22) ? tl8Var.D() : 1.0f, 1.0f, tl8Var.m0(21) ? tl8Var.F() : n00.i, 0, tl8Var.m0(28) ? tl8Var.h0() : m63.d, tl8Var.H(), tl8Var.m0(23) ? tl8Var.l() : 0, tl8Var.m0(23) && tl8Var.z0(), tl8Var.s(), 1, tl8Var.v0(), tl8Var.h(), tl8Var.g(), tl8Var.f(), tl8Var.U0(), tl8Var.O0(), tl8Var.X(), tl8Var.x(), tl8Var.m0(30) ? tl8Var.f0() : c8c.b, tl8Var.G0());
                u17Var2.f(tl8Var.q());
                break;
            case 13:
                wr5 wr5Var = (wr5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    sfaVar = (sfa) wr5Var.a;
                    v2f.l(sfaVar, "SessionResult must not be null");
                } catch (InterruptedException e4) {
                    e = e4;
                    amd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    sfaVar = new sfa(-1);
                } catch (CancellationException e5) {
                    amd.g("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    sfaVar = new sfa(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    amd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    sfaVar = new sfa(-1);
                }
                resultReceiver.send(sfaVar.a, sfaVar.b);
                break;
            case 14:
                ((kv2) this.b).accept((v37) this.c);
                break;
            case 15:
                o02 o02Var = (o02) this.b;
                l7 l7Var = (l7) this.c;
                o02Var.r0(true);
                l7Var.requestFocus();
                ol.d3(new xw5(l7Var, b));
                break;
            case 16:
                b57 b57Var = (b57) this.b;
                p47 p47Var = (p47) this.c;
                int i4 = b57Var.k;
                e eVar = b57Var.g;
                TLRPC.TL_chatInviteImporter importer = p47Var.getImporter();
                b57Var.r = importer;
                LongSparseArray longSparseArray = b57Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().h4(user, false, false);
                    Point point = ol.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (b57Var.s == null) {
                            a57 a57Var = new a57(b57Var, eVar.getParentActivity(), (lc9) p47Var.getParent(), eVar.getResourceProvider(), b57Var.a);
                            b57Var.s = a57Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b57Var.r;
                            af0 avatarImageView = p47Var.getAvatarImageView();
                            TextView textView = a57Var.e;
                            ny8 ny8Var = a57Var.h;
                            a57Var.r = tL_chatInviteImporter;
                            a57Var.w = avatarImageView;
                            TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            cr5 m = cr5.m(i4, 0, X1);
                            cr5 m2 = cr5.m(i4, 1, X1);
                            if (yg7.s1(i4).Y1(tL_chatInviteImporter.user_id) == null) {
                                yg7.s1(i4).n3(0, X1, false);
                            }
                            ny8Var.setParentAvatarImage(avatarImageView);
                            ny8Var.M(tL_chatInviteImporter.user_id, true);
                            ny8Var.H(null, m, m2, true);
                            a57Var.d.setText(lhc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            a57Var.E.requestLayout();
                            b57Var.s.setOnDismissListener(new o1(b57Var, (byte) 27));
                            b57Var.s.show();
                            break;
                        }
                    } else {
                        b57Var.b = true;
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
                s87 s87Var4 = (s87) this.b;
                s87Var4.n = (TLRPC.Document) this.c;
                ds7.f(s87Var4.K1).k(ds7.B1, s87Var4);
                break;
            case 18:
                bb7 bb7Var = (bb7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (bb7Var.getParentActivity() != null) {
                    Toast.makeText(bb7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 19:
                yg7 yg7Var = (yg7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = yg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    ol.d3(new il6((Object) yg7Var, (Object) c2, (Object) tL_updateMessageID, (byte) 17));
                    break;
                }
                break;
            case 20:
                yg7 yg7Var2 = (yg7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                yg7Var2.i1.clear();
                yg7Var2.p1.clear();
                yg7Var2.i4(updates_difference.users, false);
                yg7Var2.b4(updates_difference.chats, false);
                break;
            case 21:
                yg7 yg7Var3 = (yg7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                yg7Var3.getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 22:
                yg7 yg7Var4 = (yg7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                yg7Var4.getNotificationCenter().k(ds7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 23:
                yg7 yg7Var5 = (yg7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                yg7Var5.getNotificationCenter().k(ds7.G2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 24:
                yg7 yg7Var6 = (yg7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                yg7Var6.getNotificationCenter().k(ds7.W4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 25:
                yg7 yg7Var7 = (yg7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                yg7Var7.getNotificationCenter().k(ds7.W4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            case 26:
                yg7 yg7Var8 = (yg7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                yg7Var8.i4(tL_channels_channelParticipant.users, false);
                yg7Var8.b4(tL_channels_channelParticipant.chats, false);
                break;
            case 27:
                ((yg7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                break;
            case 28:
                yg7 yg7Var9 = (yg7) this.b;
                ul4 ul4Var = (ul4) this.c;
                if (ul4Var != null) {
                    ul4Var.run();
                }
                yg7Var9.getNotificationCenter().k(2, 2);
                yg7Var9.getNotificationCenter().k(40, new Object[0]);
                break;
            default:
                ((yg7) this.b).V2((TLRPC.TL_help_appConfig) this.c);
                break;
        }
    }

    public /* synthetic */ lr6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
