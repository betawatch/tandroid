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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class tq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tq6(c17 c17Var, b07 b07Var, Runnable runnable) {
        this.a = (byte) 11;
        this.b = c17Var;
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
        dfa dfaVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                vd4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 1:
                MediaController mediaController = (MediaController) this.b;
                a87 a87Var = (a87) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController.U(a87Var, true);
                break;
            case 2:
                ((MediaController) ((mv3) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 3:
                mz2 mz2Var = (mz2) this.b;
                a87 a87Var2 = (a87) this.c;
                MediaController mediaController2 = (MediaController) mz2Var.c;
                okc okcVar = mediaController2.j0;
                if ((okcVar != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        okc okcVar2 = mediaController2.F0;
                        if (okcVar2 != null) {
                            U = okcVar2.U();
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
                            U = okcVar.U();
                            S = ((MediaController) mz2Var.c).j0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float N = ((MediaController) mz2Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) mz2Var.c).u0 == 0.0f) {
                                f2 = N;
                            }
                        }
                        MediaController mediaController3 = (MediaController) mz2Var.c;
                        a87Var2.j0 = (int) (U / 1000);
                        a87Var2.b0 = f;
                        a87Var2.i0 = (int) (S / 1000);
                        a87Var2.e0 = S;
                        a87Var2.f0 = U;
                        a87Var2.g0 = f2;
                        if (f >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) mz2Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.c(new gr6(str, f, (byte) 0));
                            }
                        }
                        nr7.f(a87Var2.K1).k(nr7.e2, Integer.valueOf(a87Var2.e1()), Float.valueOf(f));
                        break;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                break;
            case 4:
                or6 or6Var = (or6) this.b;
                a87 a87Var3 = (a87) this.c;
                TLRPC.Document F0 = a87Var3.F0();
                TLRPC.Document document = a87Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    or6Var.d.put(vd4.s(null, F0), a87Var3);
                    vd4.H(or6Var.a.a).Z(F0, a87Var3, 3, a87.Q5(a87Var3.k) ? 2 : 0);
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
                iu6 iu6Var = (iu6) this.c;
                if (!zArr[0]) {
                    iu6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 7:
                ov6 ov6Var = (ov6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = ov6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        ov6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        gl.d3(new rs6(ov6Var, tL_messages_stickerSet, r11));
                        break;
                    }
                } catch (Throwable th) {
                    ae4.g(th, true);
                    return;
                }
                break;
            case 8:
                ov6 ov6Var2 = (ov6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    ov6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    ov6Var2.getMessagesStorage().b.beginTransaction();
                    ov6Var2.getMessagesStorage().n1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = ov6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i = 0; i < tL_contacts_topPeers.categories.size(); i++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i2 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i3 = 0; i3 < tL_topPeerCategoryPeers.peers.size(); i3++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i3);
                            executeFast.requery();
                            executeFast.bindLong(1, a87.B1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i2);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    ov6Var2.getMessagesStorage().b.commitTransaction();
                    gl.d3(new ns6(ov6Var2, (byte) 6));
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 9:
                wu4 wu4Var = (wu4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((ov6) wu4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 10:
                iq iqVar = (iq) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((ov6) iqVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                nr7.e().k(nr7.X4, new Object[0]);
                break;
            case 11:
                c17 c17Var = (c17) this.b;
                Runnable runnable2 = (Runnable) this.c;
                c17Var.getClass();
                runnable2.run();
                break;
            case 12:
                c17 c17Var2 = (c17) this.b;
                cl8 cl8Var = (cl8) this.c;
                u17 u17Var = c17Var2.h;
                c17Var2.t = cl8Var;
                pr6 pr6Var = new pr6(c17Var2, cl8Var);
                cl8Var.y(pr6Var);
                c17Var2.u = pr6Var;
                try {
                    u17Var.l.p(0, cl8Var);
                } catch (RemoteException e3) {
                    ald.d("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((k07) u17Var.p.b).a.setActive(true);
                c17Var2.s = new yk8(cl8Var.U(), 0, cl8Var.R0(), cl8Var.Q0(), cl8Var.Q0(), 0, cl8Var.i(), cl8Var.x0(), cl8Var.F0(), cl8Var.B(), cl8Var.T0(), 0, cl8Var.m0(18) ? cl8Var.g0() : rw6.M, cl8Var.m0(22) ? cl8Var.D() : 1.0f, 1.0f, cl8Var.m0(21) ? cl8Var.F() : a00.i, 0, cl8Var.m0(28) ? cl8Var.h0() : t53.d, cl8Var.H(), cl8Var.m0(23) ? cl8Var.l() : 0, cl8Var.m0(23) && cl8Var.z0(), cl8Var.s(), 1, cl8Var.v0(), cl8Var.h(), cl8Var.g(), cl8Var.f(), cl8Var.U0(), cl8Var.O0(), cl8Var.X(), cl8Var.x(), cl8Var.m0(30) ? cl8Var.f0() : i7c.b, cl8Var.G0());
                c17Var2.f(cl8Var.q());
                break;
            case 13:
                dr5 dr5Var = (dr5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    dfaVar = (dfa) dr5Var.a;
                    x1f.l(dfaVar, "SessionResult must not be null");
                } catch (InterruptedException e4) {
                    e = e4;
                    ald.g("MediaSessionLegacyStub", "Custom command failed", e);
                    dfaVar = new dfa(-1);
                } catch (CancellationException e5) {
                    ald.g("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    dfaVar = new dfa(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    ald.g("MediaSessionLegacyStub", "Custom command failed", e);
                    dfaVar = new dfa(-1);
                }
                resultReceiver.send(dfaVar.a, dfaVar.b);
                break;
            case 14:
                ((ru2) this.b).accept((d37) this.c);
                break;
            case 15:
                b02 b02Var = (b02) this.b;
                l7 l7Var = (l7) this.c;
                b02Var.r0(true);
                l7Var.requestFocus();
                gl.d3(new ew5(l7Var, b));
                break;
            case 16:
                j47 j47Var = (j47) this.b;
                x37 x37Var = (x37) this.c;
                int i4 = j47Var.k;
                e eVar = j47Var.g;
                TLRPC.TL_chatInviteImporter importer = x37Var.getImporter();
                j47Var.r = importer;
                LongSparseArray longSparseArray = j47Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().i4(user, false, false);
                    Point point = gl.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (j47Var.s == null) {
                            i47 i47Var = new i47(j47Var, eVar.getParentActivity(), (tb9) x37Var.getParent(), eVar.getResourceProvider(), j47Var.a);
                            j47Var.s = i47Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = j47Var.r;
                            ne0 avatarImageView = x37Var.getAvatarImageView();
                            TextView textView = i47Var.e;
                            wx8 wx8Var = i47Var.h;
                            i47Var.r = tL_chatInviteImporter;
                            i47Var.w = avatarImageView;
                            TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            jq5 m = jq5.m(i4, 0, X1);
                            jq5 m2 = jq5.m(i4, 1, X1);
                            if (fg7.s1(i4).Y1(tL_chatInviteImporter.user_id) == null) {
                                fg7.s1(i4).o3(0, X1, false);
                            }
                            wx8Var.setParentAvatarImage(avatarImageView);
                            wx8Var.M(tL_chatInviteImporter.user_id, true);
                            wx8Var.H(null, m, m2, true);
                            i47Var.d.setText(ogc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            i47Var.E.requestLayout();
                            j47Var.s.setOnDismissListener(new o1(j47Var, (byte) 27));
                            j47Var.s.show();
                            break;
                        }
                    } else {
                        j47Var.b = true;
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
                a87 a87Var4 = (a87) this.b;
                a87Var4.n = (TLRPC.Document) this.c;
                nr7.f(a87Var4.K1).k(nr7.B1, a87Var4);
                break;
            case 18:
                ja7 ja7Var = (ja7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (ja7Var.getParentActivity() != null) {
                    Toast.makeText(ja7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 19:
                fg7 fg7Var = (fg7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] c2 = fg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (c2 != null) {
                    gl.d3(new pk6((Object) fg7Var, (Object) c2, (Object) tL_updateMessageID, (byte) 17));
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
                fg7Var4.getNotificationCenter().k(nr7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 23:
                fg7 fg7Var5 = (fg7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                fg7Var5.getNotificationCenter().k(nr7.G2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 24:
                fg7 fg7Var6 = (fg7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                fg7Var6.getNotificationCenter().k(nr7.W4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            case 25:
                fg7 fg7Var7 = (fg7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                fg7Var7.getNotificationCenter().k(nr7.W4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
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
                ql4 ql4Var = (ql4) this.c;
                if (ql4Var != null) {
                    ql4Var.run();
                }
                fg7Var9.getNotificationCenter().k(2, 2);
                fg7Var9.getNotificationCenter().k(40, new Object[0]);
                break;
            default:
                ((fg7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                break;
        }
    }

    public /* synthetic */ tq6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
