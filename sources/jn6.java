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
import com.google.android.gms.tasks.CancellationTokenSource;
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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class jn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jn6(e37 e37Var, d27 d27Var, Runnable runnable) {
        this.a = (byte) 16;
        this.b = e37Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pf7 pf7Var;
        long U;
        long S;
        float N;
        float f;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        yha yhaVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                mn6 mn6Var = (mn6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (mn6Var.o()) {
                    ce ceVar = new ce(3, null, mn6Var.getContext());
                    ceVar.setOnCancelListener(new lt0(cancellationTokenSource, (byte) 12));
                    ceVar.show();
                    mn6Var.c0 = ceVar;
                    break;
                }
                break;
            case 1:
                ((qn6) this.b).b0((ce) this.c);
                break;
            case 2:
                zp6 zp6Var = (zp6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                zp6Var.d0 = false;
                if (tL_error == null) {
                    rp6 m0 = zp6Var.m0();
                    zp6Var.k0.clear();
                    zp6Var.o0(m0);
                    break;
                }
                break;
            case 3:
                qp6 qp6Var = (qp6) this.b;
                TLObject tLObject = (TLObject) this.c;
                zp6 zp6Var2 = qp6Var.a;
                rp6 m02 = zp6Var2.m0();
                zp6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = zp6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    zp6Var2.getMessagesStorage().y1(zp6Var2.d.invitesCount, zp6Var2.n);
                }
                zp6Var2.o0(m02);
                break;
            case 4:
                zr6 zr6Var = (zr6) this.b;
                if (!((boolean[]) this.c)[0] && (pf7Var = zr6Var.R) != null) {
                    pf7Var.run();
                }
                zr6Var.R = null;
                break;
            case 5:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                try {
                    int i = mediaController.l0 + 1;
                    mediaController.l0 = i;
                    tnc tncVar = mediaController.k0;
                    if (tncVar != null) {
                        tncVar.l0();
                    }
                    tnc tncVar2 = new tnc(false, false);
                    mediaController.k0 = tncVar2;
                    tncVar2.K = new pd(mediaController, i, (byte) 10);
                    tncVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    tnc tncVar3 = mediaController.k0;
                    if (tncVar3 != null) {
                        tncVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 6:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                gf4.H(k5Var.a).Z(tL_document, null, 1, 1);
                break;
            case 7:
                MediaController mediaController2 = (MediaController) this.b;
                ca7 ca7Var = (ca7) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.J1;
                mediaController2.Q(ca7Var, true);
                break;
            case 8:
                m03 m03Var = (m03) this.b;
                ca7 ca7Var2 = (ca7) this.c;
                MediaController mediaController3 = (MediaController) m03Var.c;
                tnc tncVar4 = mediaController3.j0;
                if ((tncVar4 != null || mediaController3.F0 != null) && !mediaController3.h0) {
                    try {
                        tnc tncVar5 = mediaController3.F0;
                        if (tncVar5 != null) {
                            U = tncVar5.U();
                            S = ((MediaController) m03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f2 = U;
                                N = ((MediaController) m03Var.c).F0.N() / f2;
                                f = S / f2;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = tncVar4.U();
                            S = ((MediaController) m03Var.c).j0.S();
                            float f3 = U >= 0 ? S / U : 0.0f;
                            N = ((MediaController) m03Var.c).j0.N() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) m03Var.c).u0 == 0.0f) {
                                f = f3;
                            }
                        }
                        MediaController mediaController4 = (MediaController) m03Var.c;
                        ca7Var2.j0 = (int) (U / 1000);
                        ca7Var2.b0 = f;
                        ca7Var2.i0 = (int) (S / 1000);
                        ca7Var2.e0 = S;
                        ca7Var2.f0 = U;
                        ca7Var2.g0 = N;
                        if (f >= 0.0f && mediaController4.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) m03Var.c;
                            if (elapsedRealtime - mediaController5.p0 >= 1000) {
                                String str = mediaController5.o0;
                                mediaController5.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new it6(str, f, (byte) 0));
                            }
                        }
                        ru7.f(ca7Var2.K1).k(ru7.g2, Integer.valueOf(ca7Var2.f1()), Float.valueOf(f));
                        break;
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                        return;
                    }
                }
                break;
            case 9:
                rt6 rt6Var = (rt6) this.b;
                ca7 ca7Var3 = (ca7) this.c;
                TLRPC.Document F0 = ca7Var3.F0();
                TLRPC.Document document = ca7Var3.f3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    rt6Var.d.put(gf4.s(null, F0), ca7Var3);
                    gf4.H(rt6Var.a.a).Z(F0, ca7Var3, 3, ca7.T5(ca7Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 10:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    am.f3(runnable);
                    break;
                }
                break;
            case 11:
                boolean[] zArr = (boolean[]) this.b;
                lw6 lw6Var = (lw6) this.c;
                if (!zArr[0]) {
                    lw6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 12:
                rx6 rx6Var = (rx6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = rx6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_messages_stickerSet = null;
                    } else {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        rx6Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        am.f3(new uu6(rx6Var, tL_messages_stickerSet, r9));
                        break;
                    }
                } catch (Throwable th) {
                    lf4.g(th, true);
                    return;
                }
                break;
            case 13:
                rx6 rx6Var2 = (rx6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    rx6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    rx6Var2.getMessagesStorage().b.beginTransaction();
                    rx6Var2.getMessagesStorage().o1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = rx6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i2 = 0; i2 < tL_contacts_topPeers.categories.size(); i2++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i2);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i3 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i4 = 0; i4 < tL_topPeerCategoryPeers.peers.size(); i4++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, ca7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i3);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    rx6Var2.getMessagesStorage().b.commitTransaction();
                    am.f3(new qu6(rx6Var2, (byte) 6));
                    break;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
            case 14:
                gw4 gw4Var = (gw4) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ((rx6) gw4Var.c).B0;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                break;
            case 15:
                ir irVar = (ir) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = ((rx6) irVar.d).B0;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                ru7.e().k(ru7.Z4, new Object[0]);
                break;
            case 16:
                e37 e37Var = (e37) this.b;
                Runnable runnable2 = (Runnable) this.c;
                e37Var.getClass();
                runnable2.run();
                break;
            case 17:
                e37 e37Var2 = (e37) this.b;
                fo8 fo8Var = (fo8) this.c;
                w37 w37Var = e37Var2.h;
                e37Var2.t = fo8Var;
                st6 st6Var = new st6(e37Var2, fo8Var);
                fo8Var.y(st6Var);
                e37Var2.u = st6Var;
                try {
                    w37Var.l.p(0, fo8Var);
                } catch (RemoteException e4) {
                    hod.d("MediaSessionImpl", "Exception in using media1 API", e4);
                }
                ((m27) w37Var.p.b).a.setActive(true);
                e37Var2.s = new bo8(fo8Var.U(), 0, fo8Var.R0(), fo8Var.Q0(), fo8Var.Q0(), 0, fo8Var.j(), fo8Var.x0(), fo8Var.F0(), fo8Var.B(), fo8Var.T0(), 0, fo8Var.m0(18) ? fo8Var.g0() : uy6.M, fo8Var.m0(22) ? fo8Var.D() : 1.0f, 1.0f, fo8Var.m0(21) ? fo8Var.F() : x00.i, 0, fo8Var.m0(28) ? fo8Var.h0() : u63.d, fo8Var.H(), fo8Var.m0(23) ? fo8Var.l() : 0, fo8Var.m0(23) && fo8Var.z0(), fo8Var.s(), 1, fo8Var.v0(), fo8Var.h(), fo8Var.f(), fo8Var.g(), fo8Var.U0(), fo8Var.O0(), fo8Var.X(), fo8Var.x(), fo8Var.m0(30) ? fo8Var.f0() : lac.b, fo8Var.G0());
                e37Var2.f(fo8Var.q());
                break;
            case 18:
                pt5 pt5Var = (pt5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    yhaVar = (yha) pt5Var.a;
                    g5f.l(yhaVar, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    hod.g("MediaSessionLegacyStub", "Custom command failed", e);
                    yhaVar = new yha(-1);
                } catch (CancellationException e6) {
                    hod.g("MediaSessionLegacyStub", "Custom command cancelled", e6);
                    yhaVar = new yha(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    hod.g("MediaSessionLegacyStub", "Custom command failed", e);
                    yhaVar = new yha(-1);
                }
                resultReceiver.send(yhaVar.a, yhaVar.b);
                break;
            case 19:
                ((sv2) this.b).accept((f57) this.c);
                break;
            case 20:
                u02 u02Var = (u02) this.b;
                n7 n7Var = (n7) this.c;
                u02Var.r0(true);
                n7Var.requestFocus();
                am.f3(new oy5(n7Var, b));
                break;
            case 21:
                l67 l67Var = (l67) this.b;
                z57 z57Var = (z57) this.c;
                int i5 = l67Var.k;
                e eVar = l67Var.g;
                TLRPC.TL_chatInviteImporter importer = z57Var.getImporter();
                l67Var.r = importer;
                LongSparseArray longSparseArray = l67Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = am.q;
                    boolean z = point.x > point.y;
                    if (user.photo != null && !z) {
                        if (l67Var.s == null) {
                            k67 k67Var = new k67(l67Var, eVar.getParentActivity(), (ye9) z57Var.getParent(), eVar.getResourceProvider(), l67Var.a);
                            l67Var.s = k67Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = l67Var.r;
                            lf0 avatarImageView = z57Var.getAvatarImageView();
                            TextView textView = k67Var.e;
                            e19 e19Var = k67Var.h;
                            k67Var.r = tL_chatInviteImporter;
                            k67Var.w = avatarImageView;
                            TLRPC.User X1 = li7.s1(i5).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                            vs5 m = vs5.m(i5, 0, X1);
                            vs5 m2 = vs5.m(i5, 1, X1);
                            if (li7.s1(i5).Y1(tL_chatInviteImporter.user_id) == null) {
                                li7.s1(i5).o3(0, X1, false);
                            }
                            e19Var.setParentAvatarImage(avatarImageView);
                            e19Var.M(tL_chatInviteImporter.user_id, true);
                            e19Var.H(null, m, m2, true);
                            k67Var.d.setText(rjc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? (byte) 8 : (byte) 0);
                            k67Var.E.requestLayout();
                            l67Var.s.setOnDismissListener(new o1(l67Var, (byte) 27));
                            l67Var.s.show();
                            break;
                        }
                    } else {
                        l67Var.b = true;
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
                ca7 ca7Var4 = (ca7) this.b;
                ca7Var4.n = (TLRPC.Document) this.c;
                ru7.f(ca7Var4.K1).k(ru7.D1, ca7Var4);
                break;
            case 23:
                nc7 nc7Var = (nc7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (nc7Var.getParentActivity() != null) {
                    Toast.makeText(nc7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    break;
                }
                break;
            case 24:
                li7 li7Var = (li7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] d2 = li7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    am.f3(new vm6((Object) li7Var, (Object) d2, (Object) tL_updateMessageID, (byte) 20));
                    break;
                }
                break;
            case 25:
                li7 li7Var2 = (li7) this.b;
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                li7Var2.getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                break;
            case 26:
                li7 li7Var3 = (li7) this.b;
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                li7Var3.getNotificationCenter().k(ru7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                break;
            case 27:
                li7 li7Var4 = (li7) this.b;
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                li7Var4.getNotificationCenter().k(ru7.I2, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                break;
            case 28:
                li7 li7Var5 = (li7) this.b;
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                li7Var5.getNotificationCenter().k(ru7.Y4, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                break;
            default:
                li7 li7Var6 = (li7) this.b;
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                li7Var6.getNotificationCenter().k(ru7.Y4, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                break;
        }
    }

    public /* synthetic */ jn6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
