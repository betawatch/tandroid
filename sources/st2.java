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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.m;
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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class st2 implements te, Continuation, OnFailureListener, meb, jd3, akf, do3, rt6, SuccessContinuation, p79, ty, ct2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ st2(g23 g23Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = l13Var;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // do3
    public final void a(long j, long j2) {
        String str = (String) this.b;
        ym3 ym3Var = (ym3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get(str);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (ym3Var != null) {
                ym3Var.n = Math.min(1.0f, j / j2);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - jArr[0] > 100) {
                jArr[0] = elapsedRealtime;
                DictationAsr.v();
            }
        }
    }

    @Override // ct2
    public final void accept(Object obj) {
        yq yqVar = (yq) this.b;
        ((g17) obj).c(yqVar.b, (c17) this.c, (tu6) this.d);
    }

    @Override // ty
    public final f96 apply(Object obj) {
        byte b = this.a;
        byte b2 = 26;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                gz6 gz6Var = (gz6) obj4;
                Handler handler = gz6Var.l;
                hh6 hh6Var = new hh6(gz6Var, (ey6) obj3, new yh6(gz6Var, (m07) obj2, (fy6) obj, (byte) 18));
                l9a l9aVar = new l9a(0);
                String str = ojf.a;
                kaa kaaVar = new kaa();
                ojf.c0(handler, new r2b(kaaVar, hh6Var, l9aVar, b2));
                return kaaVar;
            default:
                gz6 gz6Var2 = (gz6) obj4;
                ey6 ey6Var = (ey6) obj3;
                Handler handler2 = gz6Var2.l;
                hh6 hh6Var2 = new hh6(gz6Var2, ey6Var, new az6(gz6Var2, (v07) obj2, ey6Var, (List) obj, (byte) 2));
                l9a l9aVar2 = new l9a(0);
                String str2 = ojf.a;
                kaa kaaVar2 = new kaa();
                ojf.c0(handler2, new r2b(kaaVar2, hh6Var2, l9aVar2, b2));
                return kaaVar2;
        }
    }

    @Override // akf
    public final void b(int i, TLObject tLObject) {
        df3 df3Var = (df3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = pth.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            rd7.w1(df3Var.a).g0(-df3Var.S1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            rd7.w1(df3Var.a).g0(df3Var.W1, ((Integer) obj).intValue(), d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rt6
    public final void c(String str, ArrayList arrayList) {
        int i;
        int i2;
        ArrayList<dsb> arrayList2;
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
                gx3 gx3Var = (gx3) obj3;
                ut6 ut6Var = (ut6) obj;
                ArrayList arrayList6 = gx3Var.h;
                SparseIntArray sparseIntArray = gx3Var.H;
                ArrayList arrayList7 = gx3Var.n;
                hx3 hx3Var = gx3Var.R;
                ArrayList arrayList8 = gx3Var.w;
                HashSet hashSet = gx3Var.P;
                ArrayList arrayList9 = gx3Var.s;
                if (TextUtils.equals((String) obj2, gx3Var.L)) {
                    ArrayList j = lw3.j(gx3Var.L, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            qt6 qt6Var = new qt6();
                            qt6Var.a = ((jw3) j.get(i5)).c.toString();
                            arrayList5.add(qt6Var);
                        } catch (Exception unused) {
                        }
                    }
                    gx3Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    gx3Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (hx3Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            qt6 qt6Var2 = (qt6) arrayList5.get(i7);
                            String str2 = qt6Var2.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) gx3Var.d.get(qt6Var2.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        gx3Var.y = hashSet.size() + gx3Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = ut6Var.h0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            qt6 qt6Var3 = (qt6) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = qt6Var3.a;
                            if (str3 == null || str3.startsWith("animated_") || (arrayList3 = (ArrayList) hashMap.get(qt6Var3.a)) == null || arrayList3.isEmpty()) {
                                i3 = i6;
                            } else {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    dsb dsbVar = (dsb) arrayList3.get(i11);
                                    if (dsbVar != null && !arrayList9.contains(dsbVar)) {
                                        arrayList9.add(dsbVar);
                                        gx3Var.y++;
                                    }
                                }
                            }
                            i9++;
                            i6 = i3;
                            i4 = i10;
                        }
                        i = i4;
                        i2 = i6;
                        ArrayList arrayList10 = ut6Var.w0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            qt6 qt6Var4 = (qt6) arrayList5.get(i12);
                            String str4 = qt6Var4.a;
                            if (str4 != null && !str4.startsWith("animated_")) {
                                for (int i13 = i; i13 < arrayList10.size(); i13++) {
                                    vzc vzcVar = (vzc) arrayList10.get(i13);
                                    if (vzcVar instanceof xzc) {
                                        arrayList2 = ((xzc) vzcVar).documents;
                                    } else if (!vzcVar.covers.isEmpty()) {
                                        arrayList2 = vzcVar.covers;
                                    } else if (vzcVar.cover != null) {
                                        ArrayList<dsb> arrayList11 = new ArrayList<>();
                                        arrayList11.add(vzcVar.cover);
                                        arrayList2 = arrayList11;
                                    }
                                    for (int i14 = i; i14 < arrayList2.size(); i14++) {
                                        String W = n57.W(arrayList2.get(i14), null, null);
                                        if (W != null && W.contains(qt6Var4.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            gx3Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String N3 = pm.N3((gx3Var.L + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        jpd jpdVar = (jpd) arrayList6.get(i15);
                        if (jpdVar != null && jpdVar.set != null) {
                            String N32 = pm.N3((jpdVar.set.title + "").toLowerCase());
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                int size = arrayList7.size();
                                arrayList7.add(jpdVar);
                                sparseIntArray.put(gx3Var.y, size);
                                arrayList9.add(null);
                                gx3Var.y++;
                                arrayList9.addAll(jpdVar.documents);
                                gx3Var.y = jpdVar.documents.size() + gx3Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    boolean z = (arrayList8.size() > i16 || arrayList9.size() > i16) ? i : i16;
                    gx3Var.x = z;
                    if (z != 0) {
                        gx3Var.y += i16;
                    } else {
                        gx3Var.O += i16;
                    }
                    gx3Var.M = gx3Var.L;
                    gx3Var.f();
                    xw3 xw3Var = hx3Var.b;
                    int i17 = xw3.r3;
                    boolean z2 = i;
                    xw3Var.I1(z2 ? 1 : 0, z2 ? 1 : 0);
                    hx3Var.f.c(z2);
                    hx3Var.e.n(z2);
                    break;
                }
                break;
            case 9:
                Runnable runnable = (Runnable) obj;
                h14 h14Var = (h14) ((zq3) obj3).b;
                if (((String) obj2).equals(h14Var.w)) {
                    h14Var.x = str;
                    h14Var.n.addAll(arrayList5);
                    runnable.run();
                    break;
                }
                break;
            default:
                y14 y14Var = (y14) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = y14Var.f;
                if (y14Var.x.Q == y14Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((qt6) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            y14Var.h.add(arrayList12);
                        }
                        i4++;
                    }
                    runnable2.run();
                    break;
                }
                break;
        }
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

    public final boolean d(a9c a9cVar) {
        m mVar = (m) this.b;
        hm5 hm5Var = (hm5) this.c;
        Activity activity = (Activity) this.d;
        if (n57.G1(a9cVar.peer_id) != mVar.p0.id || !(a9cVar.action instanceof hbc)) {
            return false;
        }
        pm.h3(new az6(mVar, hm5Var, activity, a9cVar, (byte) 18));
        return true;
    }

    @Override // jd3
    public final da9 e(int i, l8f l8fVar, int[] iArr) {
        hd3 hd3Var = (hd3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        vp5 p = xp5.p();
        for (int i2 = 0; i2 < l8fVar.a; i2++) {
            p.c(new id3(i, l8fVar, i2, hd3Var, iArr[i2], str, str2));
        }
        return p.g();
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        ((vb5) this.b).f1((LaunchActivity) this.c, (jc2) this.d, view, i);
    }

    @Override // meb
    public final Object n() {
        pc3 pc3Var = (pc3) this.b;
        pc0 pc0Var = (pc0) this.c;
        nb0 nb0Var = (nb0) this.d;
        ur9 ur9Var = pc3Var.d;
        ur9Var.getClass();
        uo8 uo8Var = pc0Var.c;
        String str = nb0Var.a;
        String str2 = pc0Var.a;
        String c = e3i.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + uo8Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) ur9Var.d(new k78((Object) ur9Var, (Object) nb0Var, (Object) pc0Var, (byte) 8))).getClass();
        pc3Var.a.L(pc0Var, 1, false);
        return null;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        hw4 gw4Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        l13 l13Var = (l13) this.d;
        exc.getClass();
        if (exc instanceof pp) {
            int statusCode = ((pp) exc).getStatusCode();
            if (statusCode == 16) {
                gw4Var = new ew4(exc.getMessage());
            } else if (v13.b.contains(Integer.valueOf(statusCode))) {
                gw4Var = new iw4(exc.getMessage());
            } else {
                gw4Var = new gw4("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            gw4Var = new gw4("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (j23.a(cancellationSignal)) {
            return;
        }
        executor.execute(new f23(l13Var, gw4Var, (byte) 0));
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                ((ContactsActivity) obj3).m0((w8d) obj2, false, editTextBoldCursor != null ? editTextBoldCursor.getText().toString() : "0");
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                yda.c0 = (String) obj2;
                yda.z();
                yda.a = false;
                dataSettingsActivity.A0(dataSettingsActivity.n);
                uo5.z().e(new j63(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                break;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                pm.x1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                gf4 gf4Var = (gf4) ((ff4) obj3).I.d;
                gf4Var.d.title = editTextBoldCursor2.getText().toString();
                gf4Var.p0(true);
                hvb hvbVar = gf4Var.d;
                if (gf4Var.I != 0) {
                    gf4Var.getConnectionsManager().cancelRequest(gf4Var.I, true);
                    gf4Var.I = 0;
                }
                j4e j4eVar = new j4e();
                vyb vybVar = new vyb();
                j4eVar.chatlist = vybVar;
                vybVar.filter_id = gf4Var.c.a;
                j4eVar.slug = gf4Var.k0();
                j4eVar.revoked = hvbVar.revoked;
                j4eVar.title = hvbVar.title;
                gf4Var.I = gf4Var.getConnectionsManager().sendRequest(j4eVar, new se4(gf4Var, b2));
                xjf xjfVar = gf4Var.y;
                if (xjfVar != null) {
                    xjfVar.a(hvbVar);
                    break;
                }
                break;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                pm.x1(editTextBoldCursor3);
                ((vb5) ((wq1) obj3).c).S2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                break;
            case 15:
                u56 u56Var = (u56) obj3;
                ArrayList arrayList = (ArrayList) obj;
                w8d w8dVar = (w8d) obj2;
                u56Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    jlb jlbVar = (jlb) arrayList.get(i2);
                    rd7.w1(u56Var.a).f4(false, jlbVar);
                    rd7.w1(u56Var.a).e0(jlbVar.id, w8dVar);
                }
                break;
            case 19:
                u27 u27Var = (u27) obj3;
                w8d w8dVar2 = (w8d) obj2;
                ((boolean[]) obj)[0] = true;
                if (w8dVar2 != null) {
                    rd7.w1(u27Var.f).c4.edit().putBoolean("inlinegeo_" + w8dVar2.id, true).commit();
                    u27Var.G();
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
        h40 h40Var = (h40) this.d;
        String str2 = (String) obj;
        i88 c = FirebaseMessaging.c(firebaseMessaging.b);
        xi4 xi4Var = firebaseMessaging.a;
        xi4Var.a();
        String d = "[DEFAULT]".equals(xi4Var.b) ? "" : xi4Var.d();
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String c2 = h40.c(System.currentTimeMillis(), str2, a);
            if (c2 != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", c2);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.s() || h40Var == null || !str2.equals((String) h40Var.b)) {
            xi4 xi4Var2 = firebaseMessaging.a;
            xi4Var2.a();
            String str3 = xi4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    xi4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean s = firebaseMessaging.d.s();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (s) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new xy6(firebaseMessaging.b, (byte) 1).Q(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    public /* synthetic */ st2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ st2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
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
