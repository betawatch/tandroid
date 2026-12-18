// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ps6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ps6(w97 w97Var, v87 v87Var, Runnable runnable) {
        this.a = (byte) 24;
        this.b = w97Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hm7 hm7Var;
        long U;
        long S;
        float J;
        float f;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        lra lraVar;
        byte b = 3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                ys6 ys6Var = (ys6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = on6.M0(2131752554, null);
                alertDialog$Builder.a.X = on6.a0("CancelLinkSuccess", null, 2131752555, cyb.i(new StringBuilder("+"), ys6Var.b, om8.g()));
                alertDialog$Builder.j(on6.M0(2131752000, null), null);
                alertDialog$Builder.a.setOnDismissListener(new ts6(ys6Var, b2));
                alertDialog$Builder.o();
                return;
            case 1:
                ((ys6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 2:
                ((ys6) this.b).y0.K1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 3:
                ys6 ys6Var2 = (ys6) this.b;
                Runnable runnable = (Runnable) this.c;
                on2 on2Var = ys6Var2.f;
                int i = 0;
                while (true) {
                    co2[] co2VarArr = on2Var.f;
                    if (i >= co2VarArr.length) {
                        runnable.run();
                        on2Var.e = false;
                        return;
                    } else {
                        co2VarArr[i].E(0.0f);
                        i++;
                    }
                }
            case 4:
                ((gp3) this.b).a((String) this.c);
                return;
            case 5:
                tt6 tt6Var = (tt6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ut6 ut6Var = tt6Var.k0;
                SharedPreferences e1 = ep7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !ut6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    ut6Var.i0++;
                    try {
                        ut6Var.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        ut6Var.N1();
                        return;
                    }
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ut6Var.getParentActivity());
                int i2 = j6c.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, j6c.v0(null, i2, false), null);
                alertDialog$Builder2.m(i2, null);
                alertDialog$Builder2.j(on6.M0(2131751730, "Continue"), null);
                String M0 = on6.M0(2131754263, "AllowFillNumber");
                ee eeVar = alertDialog$Builder2.a;
                eeVar.X = M0;
                ut6Var.n = ut6Var.showDialog(eeVar, true, null);
                ut6Var.g0 = true;
                return;
            case 6:
                tt6 tt6Var2 = (tt6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (tt6Var2.o()) {
                    ee eeVar2 = new ee(3, null, tt6Var2.getContext());
                    eeVar2.setOnCancelListener(new zt0(cancellationTokenSource, (byte) 12));
                    eeVar2.show();
                    tt6Var2.f0 = eeVar2;
                    return;
                }
                return;
            case 7:
                ((xt6) this.b).h0((ee) this.c);
                return;
            case 8:
                fw6 fw6Var = (fw6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                fw6Var.g0 = false;
                if (tL_error == null) {
                    xv6 s0 = fw6Var.s0();
                    fw6Var.n0.clear();
                    fw6Var.u0(s0);
                    return;
                }
                return;
            case 9:
                wv6 wv6Var = (wv6) this.b;
                TLObject tLObject = (TLObject) this.c;
                fw6 fw6Var2 = wv6Var.a;
                xv6 s02 = fw6Var2.s0();
                fw6Var2.m0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = fw6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    fw6Var2.getMessagesStorage().A1(fw6Var2.d.invitesCount, fw6Var2.n);
                }
                fw6Var2.u0(s02);
                return;
            case 10:
                File file = (File) this.b;
                byte[] bArr = (byte[]) this.c;
                File file2 = new File(file.getPath() + ".tmp");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(bArr);
                        fileOutputStream.close();
                        file2.renameTo(file);
                        return;
                    } finally {
                    }
                } catch (IOException e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 11:
                uy6 uy6Var = (uy6) this.b;
                if (!((boolean[]) this.c)[0] && (hm7Var = uy6Var.U) != null) {
                    hm7Var.run();
                }
                uy6Var.U = null;
                return;
            case 12:
                MediaController mediaController = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i3 = mediaController.o0 + 1;
                    mediaController.o0 = i3;
                    b0d b0dVar = mediaController.n0;
                    if (b0dVar != null) {
                        b0dVar.l0();
                    }
                    b0d b0dVar2 = new b0d(false, false);
                    mediaController.n0 = b0dVar2;
                    b0dVar2.N = new rd((Object) mediaController, i3, (byte) 8);
                    b0dVar2.i0(Uri.fromFile(file3), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    return;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    b0d b0dVar3 = mediaController.n0;
                    if (b0dVar3 != null) {
                        b0dVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 13:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                kj4.H(k5Var.a).Z(tL_document, null, 1, 1);
                return;
            case 14:
                ee eeVar3 = (ee) this.b;
                Float f2 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    eeVar3.o((int) (f2.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    pj4.g(e4, true);
                    return;
                }
            case 15:
                MediaController mediaController2 = (MediaController) this.b;
                ug7 ug7Var = (ug7) this.c;
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                mediaController2.P(ug7Var, true);
                return;
            case 16:
                e23 e23Var = (e23) this.b;
                ug7 ug7Var2 = (ug7) this.c;
                MediaController mediaController3 = (MediaController) e23Var.c;
                b0d b0dVar4 = mediaController3.m0;
                if ((b0dVar4 == null && mediaController3.I0 == null) || mediaController3.k0) {
                    return;
                }
                try {
                    b0d b0dVar5 = mediaController3.I0;
                    if (b0dVar5 != null) {
                        U = b0dVar5.U();
                        S = ((MediaController) e23Var.c).I0.S();
                        if (S < 0 || U <= 0) {
                            return;
                        }
                        float f3 = U;
                        J = ((MediaController) e23Var.c).I0.J() / f3;
                        f = S / f3;
                        if (f >= 1.0f) {
                            return;
                        }
                    } else {
                        U = b0dVar4.U();
                        S = ((MediaController) e23Var.c).m0.S();
                        float f4 = U >= 0 ? S / U : 0.0f;
                        J = ((MediaController) e23Var.c).m0.J() / U;
                        if (U == -9223372036854775807L || S < 0 || ((MediaController) e23Var.c).x0 != 0.0f) {
                            return;
                        } else {
                            f = f4;
                        }
                    }
                    MediaController mediaController4 = (MediaController) e23Var.c;
                    ug7Var2.j0 = (int) (U / 1000);
                    ug7Var2.b0 = f;
                    ug7Var2.i0 = (int) (S / 1000);
                    ug7Var2.e0 = S;
                    ug7Var2.f0 = U;
                    ug7Var2.g0 = J;
                    if (f >= 0.0f && mediaController4.r0 != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        MediaController mediaController5 = (MediaController) e23Var.c;
                        if (elapsedRealtime - mediaController5.s0 >= 1000) {
                            String str = mediaController5.r0;
                            mediaController5.s0 = SystemClock.elapsedRealtime();
                            Utilities.e.b(new d07(str, f, (byte) 0));
                        }
                    }
                    v18.f(ug7Var2.K1).k(v18.g2, Integer.valueOf(ug7Var2.f1()), Float.valueOf(f));
                    return;
                } catch (Exception e5) {
                    pj4.g(e5, true);
                    return;
                }
            case 17:
                l07 l07Var = (l07) this.b;
                ug7 ug7Var3 = (ug7) this.c;
                TLRPC.Document F0 = ug7Var3.F0();
                TLRPC.Document document = ug7Var3.j3;
                if (document != null) {
                    F0 = document;
                }
                if (F0 != null) {
                    l07Var.d.put(kj4.s(null, F0), ug7Var3);
                    kj4.H(l07Var.a.a).Z(F0, ug7Var3, 3, ug7.Y5(ug7Var3.k) ? 2 : 0);
                    return;
                }
                return;
            case 18:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() != 0 || runnable2 == null) {
                    return;
                }
                cm.f3(runnable2);
                return;
            case 19:
                boolean[] zArr = (boolean[]) this.b;
                e37 e37Var = (e37) this.c;
                if (zArr[0]) {
                    return;
                }
                e37Var.run();
                zArr[0] = true;
                return;
            case 20:
                l47 l47Var = (l47) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = l47Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        l47Var.O0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.set == null) {
                        return;
                    }
                    cm.f3(new o17(l47Var, tL_messages_stickerSet, b2));
                    return;
                } catch (Throwable th) {
                    pj4.g(th, true);
                    return;
                }
            case 21:
                l47 l47Var2 = (l47) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    l47Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    l47Var2.getMessagesStorage().b.beginTransaction();
                    l47Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = l47Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i4 = 0; i4 < tL_contacts_topPeers.categories.size(); i4++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i4);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        int i5 = topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline ? 1 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp ? 2 : topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat ? 3 : 0;
                        for (int i6 = 0; i6 < tL_topPeerCategoryPeers.peers.size(); i6++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i6);
                            executeFast.requery();
                            executeFast.bindLong(1, ug7.C1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i5);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    l47Var2.getMessagesStorage().b.commitTransaction();
                    cm.f3(new k17(l47Var2, (byte) 6));
                    return;
                } catch (Exception e6) {
                    pj4.g(e6, true);
                    return;
                }
            case 22:
                a15 a15Var = (a15) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = ((l47) a15Var.c).E0;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                return;
            case 23:
                kr krVar = (kr) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = ((l47) krVar.d).E0;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                v18.e().k(v18.Z4, new Object[0]);
                return;
            case 24:
                w97 w97Var = (w97) this.b;
                Runnable runnable3 = (Runnable) this.c;
                w97Var.getClass();
                runnable3.run();
                return;
            case 25:
                w97 w97Var2 = (w97) this.b;
                cw8 cw8Var = (cw8) this.c;
                na7 na7Var = w97Var2.h;
                w97Var2.t = cw8Var;
                hc4 hc4Var = new hc4(w97Var2, cw8Var);
                cw8Var.y(hc4Var);
                w97Var2.u = hc4Var;
                try {
                    na7Var.l.p(0, cw8Var);
                } catch (RemoteException e7) {
                    v0e.e("MediaSessionImpl", "Exception in using media1 API", e7);
                }
                ((e97) na7Var.p.a).a.setActive(true);
                w97Var2.s = new yv8(cw8Var.U(), 0, cw8Var.R0(), cw8Var.Q0(), cw8Var.Q0(), 0, cw8Var.j(), cw8Var.x0(), cw8Var.F0(), cw8Var.B(), cw8Var.T0(), 0, cw8Var.m0(18) ? cw8Var.g0() : o57.M, cw8Var.m0(22) ? cw8Var.D() : 1.0f, 1.0f, cw8Var.m0(21) ? cw8Var.F() : e10.i, 0, cw8Var.m0(28) ? cw8Var.h0() : l83.d, cw8Var.H(), cw8Var.m0(23) ? cw8Var.l() : 0, cw8Var.m0(23) && cw8Var.z0(), cw8Var.s(), 1, cw8Var.v0(), cw8Var.h(), cw8Var.g(), cw8Var.f(), cw8Var.U0(), cw8Var.O0(), cw8Var.X(), cw8Var.x(), cw8Var.m0(30) ? cw8Var.f0() : ykc.b, cw8Var.G0());
                w97Var2.f(cw8Var.q());
                return;
            case 26:
                jz5 jz5Var = (jz5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    lraVar = (lra) jz5Var.a;
                    nif.l(lraVar, "SessionResult must not be null");
                } catch (InterruptedException e8) {
                    e = e8;
                    v0e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    lraVar = new lra(-1);
                } catch (CancellationException e9) {
                    v0e.h("MediaSessionLegacyStub", "Custom command cancelled", e9);
                    lraVar = new lra(1);
                } catch (ExecutionException e10) {
                    e = e10;
                    v0e.h("MediaSessionLegacyStub", "Custom command failed", e);
                    lraVar = new lra(-1);
                }
                resultReceiver.send(lraVar.a, lraVar.b);
                return;
            case 27:
                ((kx2) this.b).accept((wb7) this.c);
                return;
            case 28:
                w12 w12Var = (w12) this.b;
                n7 n7Var = (n7) this.c;
                w12Var.q0(true);
                n7Var.requestFocus();
                cm.f3(new s46(n7Var, b));
                return;
            default:
                cd7 cd7Var = (cd7) this.b;
                qc7 qc7Var = (qc7) this.c;
                int i7 = cd7Var.k;
                e eVar = cd7Var.g;
                TLRPC.TL_chatInviteImporter importer = qc7Var.getImporter();
                cd7Var.r = importer;
                LongSparseArray longSparseArray = cd7Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().j4(user, false, false);
                    Point point = cm.q;
                    boolean z = point.x > point.y;
                    if (user.photo == null || z) {
                        cd7Var.b = true;
                        eVar.dismissCurrentDialog();
                        Bundle bundle = new Bundle();
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        bundle.putLong("user_id", user.id);
                        bundle.putBoolean("removeFragmentOnChatOpen", false);
                        eVar.presentFragment(profileActivity);
                        return;
                    }
                    if (cd7Var.s == null) {
                        bd7 bd7Var = new bd7(cd7Var, eVar.getParentActivity(), (bn9) qc7Var.getParent(), eVar.getResourceProvider(), cd7Var.a);
                        cd7Var.s = bd7Var;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = cd7Var.r;
                        xf0 avatarImageView = qc7Var.getAvatarImageView();
                        TextView textView = bd7Var.e;
                        f99 f99Var = bd7Var.h;
                        bd7Var.r = tL_chatInviteImporter;
                        bd7Var.w = avatarImageView;
                        TLRPC.User X1 = ep7.s1(i7).X1(Long.valueOf(tL_chatInviteImporter.user_id));
                        qy5 m = qy5.m(i7, 0, X1);
                        qy5 m2 = qy5.m(i7, 1, X1);
                        if (ep7.s1(i7).Y1(tL_chatInviteImporter.user_id) == null) {
                            ep7.s1(i7).o3(0, X1, false);
                        }
                        f99Var.setParentAvatarImage(avatarImageView);
                        f99Var.M(tL_chatInviteImporter.user_id, true);
                        f99Var.H(null, m, m2, true);
                        bd7Var.d.setText(muc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                        textView.setText(tL_chatInviteImporter.about);
                        textView.setVisibility(TextUtils.isEmpty(tL_chatInviteImporter.about) ? 8 : 0);
                        bd7Var.H.requestLayout();
                        cd7Var.s.setOnDismissListener(new n1(cd7Var, (byte) 27));
                        cd7Var.s.show();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ps6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
