// default package

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AddIceObserver;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.StatsObserver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw2 implements vd, Continuation, OnFailureListener, fpb, sf3, jlc, yp3, ay6, SuccessContinuation, we9, ky, uv2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lw2(j53 j53Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = p43Var;
    }

    @Override // yp3
    public final void a(long j, long j2) {
        String str = (String) this.b;
        vo3 vo3Var = (vo3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get(str);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (vo3Var != null) {
                vo3Var.n = Math.min(1.0f, j / j2);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - jArr[0] > 100) {
                jArr[0] = elapsedRealtime;
                DictationAsr.p();
            }
        }
    }

    @Override // uv2
    public final void accept(Object obj) {
        jq jqVar = (jq) this.b;
        ((r57) obj).k(jqVar.b, (n57) this.c, (cz6) this.d);
    }

    @Override // ky
    public final qd6 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        byte b2 = 11;
        switch (b) {
            case 16:
                q37 q37Var = (q37) obj4;
                Handler handler = q37Var.l;
                qn6 qn6Var = new qn6(q37Var, (p27) obj3, new fn6(q37Var, (w47) obj2, (q27) obj, b2));
                gia giaVar = new gia(0);
                String str = wkc.a;
                gja gjaVar = new gja();
                wkc.X(handler, new izb(gjaVar, qn6Var, giaVar, b2));
                return gjaVar;
            default:
                q37 q37Var2 = (q37) obj4;
                p27 p27Var = (p27) obj3;
                Handler handler2 = q37Var2.l;
                qn6 qn6Var2 = new qn6(q37Var2, p27Var, new g47(q37Var2, (f57) obj2, p27Var, (List) obj, (byte) 1));
                gia giaVar2 = new gia(0);
                String str2 = wkc.a;
                gja gjaVar2 = new gja();
                wkc.X(handler2, new izb(gjaVar2, qn6Var2, giaVar2, b2));
                return gjaVar2;
        }
    }

    @Override // jlc
    public final void b(int i, TLObject tLObject) {
        wg3 wg3Var = (wg3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = gi3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            xi7.s1(wg3Var.a).f0(-wg3Var.P1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            xi7.s1(wg3Var.a).f0(wg3Var.T1, ((Integer) obj).intValue(), d);
        }
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        ((xe5) this.b).e1((LaunchActivity) this.c, (ue2) this.d, view, i);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        DataChannel lambda$createDataChannel$3;
        RtpTransceiver lambda$addTransceiver$29;
        Boolean lambda$getStats$32;
        RtpSender lambda$addTrack$25;
        RtpTransceiver lambda$addTransceiver$30;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 22:
                lambda$createDataChannel$3 = peerConnection.lambda$createDataChannel$3((String) obj2, (DataChannel.Init) obj);
                return lambda$createDataChannel$3;
            case 23:
            case 24:
            case 27:
            default:
                lambda$addTransceiver$30 = peerConnection.lambda$addTransceiver$30((MediaStreamTrack.MediaType) obj2, (RtpTransceiver.RtpTransceiverInit) obj);
                return lambda$addTransceiver$30;
            case 25:
                lambda$addTransceiver$29 = peerConnection.lambda$addTransceiver$29((MediaStreamTrack) obj2, (RtpTransceiver.RtpTransceiverInit) obj);
                return lambda$addTransceiver$29;
            case 26:
                lambda$getStats$32 = peerConnection.lambda$getStats$32((MediaStreamTrack) obj2, (StatsObserver) obj);
                return lambda$getStats$32;
            case 28:
                lambda$addTrack$25 = peerConnection.lambda$addTrack$25((MediaStreamTrack) obj2, (List) obj);
                return lambda$addTrack$25;
        }
    }

    public final boolean d(TLRPC.Message message) {
        p pVar = (p) this.b;
        jq5 jq5Var = (jq5) this.c;
        Activity activity = (Activity) this.d;
        if (pa7.C1(message.peer_id) != pVar.m0.id || !(message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            return false;
        }
        bm.f3(new g47(pVar, jq5Var, activity, message, (byte) 16));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ay6
    public final void h(String str, ArrayList arrayList) {
        int i;
        int i2;
        ArrayList<TLRPC.Document> arrayList2;
        int i3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5 = arrayList;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                az3 az3Var = (az3) obj3;
                dy6 dy6Var = (dy6) obj;
                ArrayList arrayList6 = az3Var.h;
                SparseIntArray sparseIntArray = az3Var.E;
                ArrayList arrayList7 = az3Var.n;
                bz3 bz3Var = az3Var.O;
                ArrayList arrayList8 = az3Var.w;
                HashSet hashSet = az3Var.M;
                ArrayList arrayList9 = az3Var.s;
                if (TextUtils.equals((String) obj2, az3Var.I)) {
                    ArrayList j = dy3.j(az3Var.I, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            zx6 zx6Var = new zx6();
                            zx6Var.a = ((by3) j.get(i5)).c.toString();
                            arrayList5.add(zx6Var);
                        } catch (Exception unused) {
                        }
                    }
                    az3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    az3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (bz3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            zx6 zx6Var2 = (zx6) arrayList5.get(i7);
                            String str2 = zx6Var2.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) az3Var.d.get(zx6Var2.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        az3Var.y = hashSet.size() + az3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = dy6Var.e0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            zx6 zx6Var3 = (zx6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = zx6Var3.a;
                            if (str3 == null || str3.startsWith("animated_") || (arrayList3 = (ArrayList) hashMap.get(zx6Var3.a)) == null || arrayList3.isEmpty()) {
                                i3 = i6;
                            } else {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        az3Var.y++;
                                    }
                                }
                            }
                            i9++;
                            i6 = i3;
                            i4 = i10;
                        }
                        i = i4;
                        i2 = i6;
                        ArrayList arrayList10 = dy6Var.t0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            zx6 zx6Var4 = (zx6) arrayList5.get(i12);
                            String str4 = zx6Var4.a;
                            if (str4 != null && !str4.startsWith("animated_")) {
                                for (int i13 = i; i13 < arrayList10.size(); i13++) {
                                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i13);
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                    } else if (!stickerSetCovered.covers.isEmpty()) {
                                        arrayList2 = stickerSetCovered.covers;
                                    } else if (stickerSetCovered.cover != null) {
                                        ArrayList<TLRPC.Document> arrayList11 = new ArrayList<>();
                                        arrayList11.add(stickerSetCovered.cover);
                                        arrayList2 = arrayList11;
                                    }
                                    for (int i14 = i; i14 < arrayList2.size(); i14++) {
                                        String V = pa7.V(arrayList2.get(i14), null, null);
                                        if (V != null && V.contains(zx6Var4.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            az3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String L3 = bm.L3((az3Var.I + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String L32 = bm.L3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(az3Var.y, size);
                                arrayList9.add(null);
                                az3Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                az3Var.y = tL_messages_stickerSet.documents.size() + az3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    boolean z = (arrayList8.size() > i16 || arrayList9.size() > i16) ? i : i16;
                    az3Var.x = z;
                    if (z != 0) {
                        az3Var.y += i16;
                    } else {
                        az3Var.L += i16;
                    }
                    az3Var.J = az3Var.I;
                    az3Var.f();
                    ry3 ry3Var = bz3Var.b;
                    int i17 = ry3.r3;
                    boolean z2 = i;
                    ry3Var.G1(z2 ? 1 : 0, z2 ? 1 : 0);
                    bz3Var.f.c(z2);
                    bz3Var.e.n(z2);
                    break;
                }
                break;
            case 9:
                Runnable runnable = (Runnable) obj;
                a44 a44Var = ((z34) obj3).a;
                if (((String) obj2).equals(a44Var.w)) {
                    a44Var.x = str;
                    a44Var.n.addAll(arrayList5);
                    runnable.run();
                    break;
                }
                break;
            default:
                u44 u44Var = (u44) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = u44Var.f;
                if (u44Var.x.N == u44Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((zx6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            u44Var.h.add(arrayList12);
                        }
                        i4++;
                    }
                    runnable2.run();
                    break;
                }
                break;
        }
    }

    @Override // sf3
    public final mh9 j(int i, fac facVar, int[] iArr) {
        qf3 qf3Var = (qf3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        zt5 p = cu5.p();
        for (int i2 = 0; i2 < facVar.a; i2++) {
            p.c(new rf3(i, facVar, i2, qf3Var, iArr[i2], str, str2));
        }
        return p.f();
    }

    @Override // fpb
    public final Object l() {
        bf3 bf3Var = (bf3) this.b;
        bc0 bc0Var = (bc0) this.c;
        za0 za0Var = (za0) this.d;
        a0a a0aVar = bf3Var.d;
        a0aVar.getClass();
        su8 su8Var = bc0Var.c;
        String str = za0Var.a;
        String str2 = bc0Var.a;
        String c = e2f.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + su8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) a0aVar.c(new ic8((Object) a0aVar, (Object) za0Var, (Object) bc0Var, (byte) 8))).getClass();
        bf3Var.a.E(bc0Var, 1, false);
        return null;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                ((ContactsActivity) obj3).g0((TLRPC.User) obj2, false, editTextBoldCursor != null ? editTextBoldCursor.getText().toString() : "0");
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                bna.d0 = (String) obj2;
                bna.x();
                bna.a = false;
                dataSettingsActivity.s0(dataSettingsActivity.n);
                vs5.z().e(new k93(dataSettingsActivity, b2));
                ((AlertDialog$Builder) obj).a.J0.run();
                break;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                bm.w1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.J0.run();
                vh4 vh4Var = ((th4) obj3).F.c;
                vh4Var.d.title = editTextBoldCursor2.getText().toString();
                vh4Var.i0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = vh4Var.d;
                if (vh4Var.F != 0) {
                    vh4Var.getConnectionsManager().cancelRequest(vh4Var.F, true);
                    vh4Var.F = 0;
                }
                TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = vh4Var.c.a;
                tL_chatlists_editExportedInvite.slug = vh4Var.e0();
                tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
                tL_chatlists_editExportedInvite.flags |= 2;
                tL_chatlists_editExportedInvite.title = tL_exportedChatlistInvite.title;
                vh4Var.F = vh4Var.getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new gh4(vh4Var, b3));
                glc glcVar = vh4Var.y;
                if (glcVar != null) {
                    glcVar.a(tL_exportedChatlistInvite);
                    break;
                }
                break;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                bm.w1(editTextBoldCursor3);
                ((zd5) obj3).b.P2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.J0.run();
                break;
            case 15:
                fa6 fa6Var = (fa6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user = (TLRPC.User) obj2;
                fa6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    xi7.s1(fa6Var.a).b4(chat, false);
                    xi7.s1(fa6Var.a).d0(chat.id, user);
                }
                break;
            case 19:
                k77 k77Var = (k77) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user2 != null) {
                    xi7.s1(k77Var.f).Z3.edit().putBoolean("inlinegeo_" + user2.id, true).commit();
                    k77Var.G();
                    break;
                }
                break;
            default:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj3;
                notificationsSettingsActivity.getClass();
                notificationsSettingsActivity.presentFragment(new NotificationsCustomSettingsActivity(-1, (ArrayList) obj2, (ArrayList) obj, false));
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        az4 zy4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        p43 p43Var = (p43) this.d;
        exc.getClass();
        if (exc instanceof ap) {
            int statusCode = ((ap) exc).getStatusCode();
            if (statusCode == 16) {
                zy4Var = new xy4(exc.getMessage());
            } else if (y43.b.contains(Integer.valueOf(statusCode))) {
                zy4Var = new bz4(exc.getMessage());
            } else {
                zy4Var = new zy4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            zy4Var = new zy4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (m53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new i53(p43Var, zy4Var, (byte) 0));
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 23:
                peerConnection.lambda$getStats$37((RtpReceiver) obj2, (RTCStatsCollectorCallback) obj);
                break;
            case 24:
                peerConnection.lambda$getStats$35((RtpSender) obj2, (RTCStatsCollectorCallback) obj);
                break;
            default:
                peerConnection.lambda$addIceCandidate$14((IceCandidate) obj2, (AddIceObserver) obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.b;
        String str = (String) this.c;
        u30 u30Var = (u30) this.d;
        String str2 = (String) obj;
        a15 c = FirebaseMessaging.c(firebaseMessaging.b);
        sl4 sl4Var = firebaseMessaging.a;
        sl4Var.a();
        String d = "[DEFAULT]".equals(sl4Var.b) ? "" : sl4Var.d();
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = u30.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = c.a.edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.r() || u30Var == null || !str2.equals((String) u30Var.b)) {
            sl4 sl4Var2 = firebaseMessaging.a;
            sl4Var2.a();
            String str3 = sl4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    sl4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean r = firebaseMessaging.d.r();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (r) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new i37(firebaseMessaging.b, (byte) 1).N(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    public /* synthetic */ lw2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ lw2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.d;
        if (task.isSuccessful()) {
            taskCompletionSource.trySetResult(task.getResult());
        } else if (task.getException() != null) {
            taskCompletionSource.trySetException(task.getException());
        } else if (atomicBoolean.getAndSet(true)) {
            cancellationTokenSource.cancel();
        }
        return Tasks.forResult(null);
    }
}
