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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class sq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sq6(b17 b17Var, a07 a07Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = b17Var;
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
        efa efaVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                ud4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 1:
                MediaController mediaController = (MediaController) this.b;
                z77 z77Var = (z77) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController.U(z77Var, true);
                break;
            case 2:
                ((MediaController) ((lv3) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 3:
                mz2 mz2Var = (mz2) this.b;
                z77 z77Var2 = (z77) this.c;
                MediaController mediaController2 = (MediaController) mz2Var.c;
                rkc rkcVar = mediaController2.j0;
                if ((rkcVar != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        rkc rkcVar2 = mediaController2.F0;
                        if (rkcVar2 != null) {
                            U = rkcVar2.U();
                            S = ((MediaController) mz2Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f3 = U;
                                f2 = ((MediaController) mz2Var.c).F0.N() / f3;
                                f = S / f3;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = rkcVar.U();
                            S = ((MediaController) mz2Var.c).j0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float N = ((MediaController) mz2Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) mz2Var.c).u0 == 0.0f) {
                                f2 = N;
                            }
                        }
                        MediaController mediaController3 = (MediaController) mz2Var.c;
                        z77Var2.j0 = (int) (U / 1000);
                        z77Var2.b0 = f;
                        z77Var2.i0 = (int) (S / 1000);
                        z77Var2.e0 = S;
                        z77Var2.f0 = U;
                        z77Var2.g0 = f2;
                        if (f >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) mz2Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new fr6(str, f, (byte) 0));
                            }
                        }
                        or7.f(z77Var2.K1).k(or7.e2, Integer.valueOf(z77Var2.e1()), Float.valueOf(f));
                        break;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                break;
            case 4:
                nr6 nr6Var = (nr6) this.b;
                z77 z77Var3 = (z77) this.c;
                TLRPC.Document F0 = z77Var3.F0();
                TLRPC.Document document = z77Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    nr6Var.d.put(ud4.s(null, F0), z77Var3);
                    ud4.H(nr6Var.a.a).Z(F0, z77Var3, 3, z77.Q5(z77Var3.k) ? 2 : 0);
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
                hu6 hu6Var = (hu6) this.c;
                if (!zArr[0]) {
                    hu6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 7:
                nv6 nv6Var = (nv6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = nv6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        nv6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        gl.d3(new qs6(nv6Var, tL_messages_stickerSet, r11));
                        break;
                    }
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
                break;
            case 8:
                nv6 nv6Var2 = (nv6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    nv6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    nv6Var2.getMessagesStorage().b.beginTransaction();
                    nv6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = nv6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i = 0; i < tL_contacts_topPeers.categories.size(); i++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i2 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i3 = 0; i3 < tL_topPeerCategoryPeers.peers.size(); i3++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i3);
                            executeFast.requery();
                            executeFast.bindLong(1, z77.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i2);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    nv6Var2.getMessagesStorage().b.commitTransaction();
                    gl.d3(new ms6(nv6Var2, (byte) 6));
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 9:
                vu4 vu4Var = (vu4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((nv6) vu4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 10:
                iq iqVar = (iq) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((nv6) iqVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                or7.e().k(or7.X4, new Object[0]);
                break;
            case 11:
                b17 b17Var = (b17) this.b;
                Runnable runnable2 = (Runnable) this.c;
                b17Var.getClass();
                runnable2.run();
                break;
            case 12:
                b17 b17Var2 = (b17) this.b;
                el8 el8Var = (el8) this.c;
                t17 t17Var = b17Var2.h;
                b17Var2.t = el8Var;
                or6 or6Var = new or6(b17Var2, el8Var);
                el8Var.y(or6Var);
                b17Var2.u = or6Var;
                try {
                    t17Var.l.p(0, el8Var);
                } catch (RemoteException e3) {
                    bld.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((j07) t17Var.p.b).a.setActive(true);
                b17Var2.s = new al8(el8Var.U(), 0, el8Var.R0(), el8Var.Q0(), el8Var.Q0(), 0, el8Var.i(), el8Var.x0(), el8Var.F0(), el8Var.B(), el8Var.T0(), 0, el8Var.m0(18) ? el8Var.g0() : qw6.M, el8Var.m0(22) ? el8Var.D() : 1.0f, 1.0f, el8Var.m0(21) ? el8Var.F() : a00.i, 0, el8Var.m0(28) ? el8Var.h0() : t53.d, el8Var.H(), el8Var.m0(23) ? el8Var.l() : 0, el8Var.m0(23) && el8Var.z0(), el8Var.s(), 1, el8Var.v0(), el8Var.h(), el8Var.g(), el8Var.f(), el8Var.U0(), el8Var.O0(), el8Var.X(), el8Var.x(), el8Var.m0(30) ? el8Var.f0() : k7c.b, el8Var.G0());
                b17Var2.f(el8Var.q());
                break;
            case 13:
                cr5 cr5Var = (cr5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    efaVar = (efa) cr5Var.a;
                    y1f.l(efaVar, "SessionResult must not be null");
                } catch (InterruptedException e4) {
                    e = e4;
                    bld.g("MediaSessionLegacyStub", "Custom command failed", e);
                    efaVar = new efa(-1);
                } catch (CancellationException e5) {
                    bld.g("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    efaVar = new efa(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    bld.g("MediaSessionLegacyStub", "Custom command failed", e);
                    efaVar = new efa(-1);
                }
                resultReceiver.send(efaVar.a, efaVar.b);
                break;
            case 14:
                ((ru2) this.b).accept((c37) this.c);
                break;
            case 15:
                b02 b02Var = (b02) this.b;
                l7 l7Var = (l7) this.c;
                b02Var.r0(true);
                l7Var.requestFocus();
                gl.d3(new dw5(l7Var, b));
                break;
            case 16:
                i47 i47Var = (i47) this.b;
                w37 w37Var = (w37) this.c;
                int i4 = i47Var.k;
                e eVar = i47Var.g;
                TLRPC.TL_chatInviteImporter importer = w37Var.getImporter();
                i47Var.r = importer;
                LongSparseArray longSparseArray = i47Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().i4(user, false, false);
                    Point point = gl.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (i47Var.s == null) {
                            h47 h47Var = new h47(i47Var, eVar.getParentActivity(), (ub9) w37Var.getParent(), eVar.getResourceProvider(), i47Var.a);
                            i47Var.s = h47Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = i47Var.r;
                            ne0 avatarImageView = w37Var.getAvatarImageView();
                            TextView textView = h47Var.e;
                            xx8 xx8Var = h47Var.h;
                            h47Var.r = tL_chatInviteImporter;
                            h47Var.w = avatarImageView;
                            TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            iq5 m = iq5.m(i4, 0, X1);
                            iq5 m2 = iq5.m(i4, 1, X1);
                            if (fg7.s1(i4).Y1(tL_chatInviteImporter.user_id) == null) {
                                fg7.s1(i4).o3(0, X1, false);
                            }
                            xx8Var.setParentAvatarImage(avatarImageView);
                            xx8Var.M(tL_chatInviteImporter.user_id, true);
                            xx8Var.H(null, m, m2, true);
                            h47Var.d.setText(rgc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            h47Var.E.requestLayout();
                            i47Var.s.setOnDismissListener(new o1(i47Var, (byte) 27));
                            i47Var.s.show();
                            break;
                        }
                    } else {
                        i47Var.b = true;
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
                z77 z77Var4 = (z77) this.b;
                z77Var4.n = (TLRPC.Document) this.c;
                or7.f(z77Var4.K1).k(or7.B1, z77Var4);
                break;
            case 18:
                ia7 ia7Var = (ia7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (ia7Var.getParentActivity() != null) {
                    Toast.makeText(ia7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 19:
                fg7 fg7Var = (fg7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = fg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    gl.d3(new ok6((Object) fg7Var, (Object) c2, (Object) tL_updateMessageID, (byte) 17));
                    break;
                }
                break;
            case 20:
                fg7 fg7Var2 = (fg7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                fg7Var2.i1.clear();
                fg7Var2.p1.clear();
                fg7Var2.j4(updates_difference.users, false);
                fg7Var2.c4(updates_difference.chats, false);
                break;
            case 21:
                fg7 fg7Var3 = (fg7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                fg7Var3.getNotificationCenter().k(76, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 22:
                fg7 fg7Var4 = (fg7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                fg7Var4.getNotificationCenter().k(or7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 23:
                fg7 fg7Var5 = (fg7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                fg7Var5.getNotificationCenter().k(or7.G2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 24:
                fg7 fg7Var6 = (fg7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                fg7Var6.getNotificationCenter().k(or7.W4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 25:
                fg7 fg7Var7 = (fg7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                fg7Var7.getNotificationCenter().k(or7.W4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
            case 26:
                fg7 fg7Var8 = (fg7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                fg7Var8.j4(tL_channels_channelParticipant.users, false);
                fg7Var8.c4(tL_channels_channelParticipant.chats, false);
                break;
            case 27:
                ((fg7) this.b).getNotificationCenter().k(76, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                break;
            case 28:
                fg7 fg7Var9 = (fg7) this.b;
                tb5 tb5Var = (tb5) this.c;
                if (tb5Var != null) {
                    tb5Var.run();
                }
                fg7Var9.getNotificationCenter().k(2, 2);
                fg7Var9.getNotificationCenter().k(40, new Object[0]);
                break;
            default:
                ((fg7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                break;
        }
    }

    public /* synthetic */ sq6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
