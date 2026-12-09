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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qn6(q37 q37Var, p27 p27Var, Runnable runnable) {
        this.a = (byte) 16;
        this.b = q37Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bg7 bg7Var;
        long U;
        long S;
        float f;
        float f2;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        gia giaVar;
        byte b = 18;
        byte b2 = 3;
        switch (this.a) {
            case 0:
                ((rn6) this.b).a0((de) this.c);
                break;
            case 1:
                aq6 aq6Var = (aq6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                aq6Var.d0 = false;
                if (tL_error == null) {
                    sp6 l0 = aq6Var.l0();
                    aq6Var.k0.clear();
                    aq6Var.n0(l0);
                    break;
                }
                break;
            case 2:
                rp6 rp6Var = (rp6) this.b;
                TLObject tLObject = (TLObject) this.c;
                aq6 aq6Var2 = rp6Var.a;
                sp6 l02 = aq6Var2.l0();
                aq6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = aq6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    aq6Var2.getMessagesStorage().y1(aq6Var2.d.invitesCount, aq6Var2.n);
                }
                aq6Var2.n0(l02);
                break;
            case 3:
                as6 as6Var = (as6) this.b;
                if (!((boolean[]) this.c)[0] && (bg7Var = as6Var.R) != null) {
                    bg7Var.run();
                }
                as6Var.R = null;
                break;
            case 4:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    doc docVar = mediaController.k0;
                    if (docVar != null) {
                        docVar.l0();
                    }
                    doc docVar2 = new doc(false, false);
                    mediaController.k0 = docVar2;
                    docVar2.K = new qd(mediaController, i, (byte) 10);
                    docVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    doc docVar3 = mediaController.k0;
                    if (docVar3 != null) {
                        docVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 5:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                hf4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 6:
                MediaController mediaController2 = (MediaController) this.b;
                pa7 pa7Var = (pa7) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                mediaController2.U(pa7Var, true);
                break;
            case 7:
                ((MediaController) ((qw3) this.b).b).y1.add((ByteBuffer) this.c);
                break;
            case 8:
                p03 p03Var = (p03) this.b;
                pa7 pa7Var2 = (pa7) this.c;
                MediaController mediaController3 = (MediaController) p03Var.c;
                doc docVar4 = mediaController3.j0;
                if ((docVar4 != null || mediaController3.F0 != null) && !mediaController3.h0) {
                    try {
                        doc docVar5 = mediaController3.F0;
                        if (docVar5 != null) {
                            U = docVar5.U();
                            S = ((MediaController) p03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f3 = U;
                                f2 = ((MediaController) p03Var.c).F0.N() / f3;
                                f = S / f3;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = docVar4.U();
                            S = ((MediaController) p03Var.c).j0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float N = ((MediaController) p03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) p03Var.c).u0 == 0.0f) {
                                f2 = N;
                            }
                        }
                        MediaController mediaController4 = (MediaController) p03Var.c;
                        pa7Var2.j0 = (int) (U / 1000);
                        pa7Var2.b0 = f;
                        pa7Var2.i0 = (int) (S / 1000);
                        pa7Var2.e0 = S;
                        pa7Var2.f0 = U;
                        pa7Var2.g0 = f2;
                        if (f >= 0.0f && mediaController4.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) p03Var.c;
                            if (elapsedRealtime - mediaController5.p0 >= 1000) {
                                String str = mediaController5.o0;
                                mediaController5.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new vt6(str, f, (byte) 0));
                            }
                        }
                        dv7.f(pa7Var2.K1).k(dv7.g2, Integer.valueOf(pa7Var2.f1()), Float.valueOf(f));
                        break;
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                        return;
                    }
                }
                break;
            case 9:
                du6 du6Var = (du6) this.b;
                pa7 pa7Var3 = (pa7) this.c;
                TLRPC.Document F0 = pa7Var3.F0();
                TLRPC.Document document = pa7Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    du6Var.d.put(hf4.s(null, F0), pa7Var3);
                    hf4.H(du6Var.a.a).Z(F0, pa7Var3, 3, pa7.S5(pa7Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 10:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 11:
                boolean[] zArr = (boolean[]) this.b;
                xw6 xw6Var = (xw6) this.c;
                if (!zArr[0]) {
                    xw6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 12:
                dy6 dy6Var = (dy6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = dy6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        dy6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.f3(new gv6(dy6Var, tL_messages_stickerSet, r10));
                        break;
                    }
                } catch (Throwable th) {
                    mf4.g(th, true);
                    return;
                }
                break;
            case 13:
                dy6 dy6Var2 = (dy6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    dy6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    dy6Var2.getMessagesStorage().b.beginTransaction();
                    dy6Var2.getMessagesStorage().o1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = dy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, pa7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    dy6Var2.getMessagesStorage().b.commitTransaction();
                    bm.f3(new cv6(dy6Var2, (byte) 6));
                    break;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            case 14:
                iw4 iw4Var = (iw4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((dy6) iw4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 15:
                ir irVar = (ir) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((dy6) irVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                dv7.e().k(dv7.Z4, new Object[0]);
                break;
            case 16:
                q37 q37Var = (q37) this.b;
                Runnable runnable2 = (Runnable) this.c;
                q37Var.getClass();
                runnable2.run();
                break;
            case 17:
                q37 q37Var2 = (q37) this.b;
                po8 po8Var = (po8) this.c;
                i47 i47Var = q37Var2.h;
                q37Var2.t = po8Var;
                eu6 eu6Var = new eu6(q37Var2, po8Var);
                po8Var.y(eu6Var);
                q37Var2.u = eu6Var;
                try {
                    i47Var.l.p(0, po8Var);
                } catch (RemoteException e4) {
                    ood.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((y27) i47Var.p.b).a.setActive(true);
                q37Var2.s = new lo8(po8Var.U(), 0, po8Var.R0(), po8Var.Q0(), po8Var.Q0(), 0, po8Var.j(), po8Var.x0(), po8Var.F0(), po8Var.B(), po8Var.T0(), 0, po8Var.m0(18) ? po8Var.g0() : gz6.M, po8Var.m0(22) ? po8Var.D() : 1.0f, 1.0f, po8Var.m0(21) ? po8Var.F() : y00.i, 0, po8Var.m0(28) ? po8Var.h0() : w63.d, po8Var.H(), po8Var.m0(23) ? po8Var.l() : 0, po8Var.m0(23) && po8Var.z0(), po8Var.s(), 1, po8Var.v0(), po8Var.h(), po8Var.g(), po8Var.e(), po8Var.U0(), po8Var.O0(), po8Var.X(), po8Var.x(), po8Var.m0(30) ? po8Var.f0() : rac.b, po8Var.G0());
                q37Var2.f(po8Var.q());
                break;
            case 18:
                qt5 qt5Var = (qt5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    giaVar = (gia) qt5Var.a;
                    p5f.l(giaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    ood.g("MediaSessionLegacyStub", "Custom command failed", e);
                    giaVar = new gia(-1);
                } catch (CancellationException e6) {
                    ood.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    giaVar = new gia(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    ood.g("MediaSessionLegacyStub", "Custom command failed", e);
                    giaVar = new gia(-1);
                }
                resultReceiver.send(giaVar.a, giaVar.b);
                break;
            case 19:
                ((uv2) this.b).accept((r57) this.c);
                break;
            case 20:
                x02 x02Var = (x02) this.b;
                n7 n7Var = (n7) this.c;
                x02Var.r0(true);
                n7Var.requestFocus();
                bm.f3(new qy5(n7Var, b2));
                break;
            case 21:
                x67 x67Var = (x67) this.b;
                l67 l67Var = (l67) this.c;
                int i5 = x67Var.k;
                e eVar = x67Var.g;
                TLRPC.TL_chatInviteImporter importer = l67Var.getImporter();
                x67Var.r = importer;
                LongSparseArray longSparseArray = x67Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = bm.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (x67Var.s == null) {
                            w67 w67Var = new w67(x67Var, eVar.getParentActivity(), (hf9) l67Var.getParent(), eVar.getResourceProvider(), x67Var.a);
                            x67Var.s = w67Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = x67Var.r;
                            lf0 avatarImageView = l67Var.getAvatarImageView();
                            TextView textView = w67Var.e;
                            p19 p19Var = w67Var.h;
                            w67Var.r = tL_chatInviteImporter;
                            w67Var.w = avatarImageView;
                            TLRPC.User X1 = xi7.s1(i5).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            ws5 m = ws5.m(i5, 0, X1);
                            ws5 m2 = ws5.m(i5, 1, X1);
                            if (xi7.s1(i5).Y1(tL_chatInviteImporter.user_id) == null) {
                                xi7.s1(i5).o3(0, X1, false);
                            }
                            p19Var.setParentAvatarImage(avatarImageView);
                            p19Var.M(tL_chatInviteImporter.user_id, true);
                            p19Var.H(null, m, m2, true);
                            w67Var.d.setText(bkc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            w67Var.E.requestLayout();
                            x67Var.s.setOnDismissListener(new o1(x67Var, (byte) 27));
                            x67Var.s.show();
                            break;
                        }
                    } else {
                        x67Var.b = true;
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
            case 22:
                pa7 pa7Var4 = (pa7) this.b;
                pa7Var4.n = (TLRPC.Document) this.c;
                dv7.f(pa7Var4.K1).k(dv7.D1, pa7Var4);
                break;
            case 23:
                zc7 zc7Var = (zc7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (zc7Var.getParentActivity() != null) {
                    Toast.makeText(zc7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 24:
                xi7 xi7Var = (xi7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] d2 = xi7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    bm.f3(new fn6(xi7Var, d2, tL_updateMessageID, b));
                    break;
                }
                break;
            case 25:
                xi7 xi7Var2 = (xi7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                xi7Var2.getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 26:
                xi7 xi7Var3 = (xi7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                xi7Var3.getNotificationCenter().k(dv7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 27:
                xi7 xi7Var4 = (xi7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                xi7Var4.getNotificationCenter().k(dv7.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 28:
                xi7 xi7Var5 = (xi7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                xi7Var5.getNotificationCenter().k(dv7.Y4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            default:
                xi7 xi7Var6 = (xi7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                xi7Var6.getNotificationCenter().k(dv7.Y4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
        }
    }

    public /* synthetic */ qn6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
