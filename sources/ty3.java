// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ty3(j94 j94Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = j94Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        wd4 wd4Var;
        String str;
        long j;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                d58 d58Var = (d58) this.b;
                e41.e();
                ot8 ot8Var = new ot8((e) new zv0(d58Var), 14, false);
                ot8Var.setOnDismissListener(new h5((byte) 6));
                ot8Var.show();
                return;
            case 1:
                ((fz3) this.b).F();
                return;
            case 2:
                mz3 mz3Var = (mz3) this.b;
                ArrayList arrayList = mz3Var.w;
                ArrayList arrayList2 = mz3Var.s;
                nz3 nz3Var = mz3Var.O;
                yz3 yz3Var = nz3Var.s;
                int i4 = yz3.y1;
                my6 d0 = my6.d0(yz3Var.a);
                String str2 = mz3Var.I;
                if (!"premium".equalsIgnoreCase(str2)) {
                    if (nz3Var.a == 1 && oy3.d(mz3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = mz3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(yz3Var.a).sendRequest(tL_messages_getStickers, new lz3(mz3Var, str2, (byte) 0));
                        return;
                    }
                    String[] G0 = bm.G0();
                    String[] strArr = mz3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        my6.d0(yz3Var.a).O(G0, false);
                    }
                    mz3Var.K = G0;
                    d0.X(G0, mz3Var.I, false, new ww2((Object) mz3Var, (Object) str2, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                mz3Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                mz3Var.E.clear();
                mz3Var.n.clear();
                mz3Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                mz3Var.y = j0.size() + mz3Var.y;
                mz3Var.J = mz3Var.I;
                mz3Var.f();
                dz3 dz3Var = nz3Var.b;
                int i5 = dz3.r3;
                dz3Var.G1(0, 0);
                nz3Var.f.c(false);
                nz3Var.e.n(false);
                return;
            case 3:
                rz3 rz3Var = (rz3) ((d7) this.b).b;
                if (rz3Var.n) {
                    return;
                }
                rz3Var.r.setVisibility(8);
                return;
            case 4:
                vz3 vz3Var = (vz3) ((uz3) this.b).b;
                ArrayList arrayList3 = vz3Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                vz3Var.l.e(true, 0.0f);
                int i6 = vz3Var.k + 1;
                vz3Var.k = i6;
                if (i6 > arrayList3.size() - 1) {
                    vz3Var.k = 0;
                }
                oc9 oc9Var = vz3Var.j;
                oc9Var.e((ud9) arrayList3.get(vz3Var.k));
                vz3Var.j = vz3Var.i;
                vz3Var.i = oc9Var;
                vz3Var.p.invalidate();
                return;
            case 5:
                ((f14) this.b).a(true, true);
                return;
            case 6:
                l34 l34Var = (l34) this.b;
                if (l34Var.a0.getEmojiView() != null) {
                    m54 emojiView = l34Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = i04.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.Q.H0();
                            emojiView.V(i7);
                            emojiView.E(i7, bm.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 7:
                l44 l44Var = (l44) this.b;
                m44 m44Var = l44Var.a;
                if (m44Var.G.W.G) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                m44Var.G.W.d(true);
                m44Var.F(new x24(l44Var, arrayList4, (byte) 2), arrayList4, true);
                return;
            case 8:
                e44 e44Var = (e44) this.b;
                e44Var.x.f = true;
                e44Var.a(true);
                return;
            case 9:
                bm.S3(((a54) this.b).h, true, true);
                return;
            case 10:
                o94 o94Var = (o94) this.b;
                oy4 oy4Var = o94Var.C;
                Context context = o94Var.e;
                String str3 = gmc.a;
                int generateAudioSessionId = q10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                oy4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((rqb) oy4Var.c).a.getLooper()) {
                    obj = oy4Var.e;
                } else {
                    a7f.p(myLooper == ((rqb) oy4Var.b).a.getLooper());
                    obj = oy4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    oy4Var.f = valueOf;
                    if0 if0Var = new if0(oy4Var, valueOf, (byte) 0);
                    rqb rqbVar = (rqb) oy4Var.c;
                    if (rqbVar.a.getLooper().getThread().isAlive()) {
                        rqbVar.e(if0Var);
                    }
                    rqb rqbVar2 = o94Var.l.h;
                    qqb b = rqbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = rqbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                o94 o94Var2 = ((j94) this.b).a;
                o94Var2.q1(null);
                o94Var2.f1(0, 0);
                return;
            case 12:
                dp8 dp8Var = (dp8) this.b;
                try {
                    synchronized (dp8Var) {
                    }
                    try {
                        dp8Var.a.d(dp8Var.c, dp8Var.d);
                        dp8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        dp8Var.a(true);
                        throw th;
                    }
                } catch (a94 e) {
                    zpd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    irb.c(e);
                    return;
                }
            case 13:
                new k0b(((ek5) this.b).getContext()).show();
                return;
            case 14:
                int i8 = 0;
                lb4 lb4Var = (lb4) this.b;
                LongSparseArray longSparseArray = lb4Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    lb4Var.d.addAll(arrayList5);
                    qec qecVar = new qec((Object) lb4Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        qecVar.a(new ArrayList());
                    } else {
                        wl7 a0 = wl7.a0(lb4Var.a);
                        a0.a.b(new g33(a0, arrayList5, qecVar, (byte) 21));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                sd4 sd4Var = (sd4) this.b;
                sd4Var.a(sd4Var.L);
                return;
            case 16:
                ((td4) this.b).b();
                return;
            case 17:
                ((ae4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                ge4 ge4Var = (ge4) this.b;
                HashMap hashMap2 = ge4Var.c;
                zd4 zd4Var = ge4Var.a;
                String str5 = zd4Var.a;
                ArrayList arrayList6 = ge4Var.b;
                ge4Var.h = false;
                ge4Var.g = false;
                if (ge4Var.f) {
                    return;
                }
                ge4Var.b();
                int i10 = wkc.t0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str5.equals(be4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = be4.g(i10);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    ee4 ee4Var = (ee4) it.next();
                    int i12 = g - ee4Var.j;
                    Integer num = ee4Var.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        ee4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(ee4Var.c));
                    }
                }
                if (arrayList6.size() < size) {
                    ge4Var.c();
                }
                if (arrayList6.isEmpty()) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                int size2 = arrayList6.size();
                int i13 = 0;
                while (i13 < size2) {
                    Object obj2 = arrayList6.get(i13);
                    int i14 = i13 + 1;
                    ee4 ee4Var2 = (ee4) obj2;
                    (hashMap2.containsKey(Long.valueOf(ee4Var2.c)) ? arrayList8 : arrayList7).add(ee4Var2);
                    i13 = i14;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(ge4Var.j, arrayList7.size());
                for (int i15 = 0; i15 < min; i15++) {
                    ee4 ee4Var3 = (ee4) arrayList6.get(i15);
                    if (ee4Var3.g.equals("feed.likePost") || ee4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                ge4Var.f = true;
                int i16 = ge4Var.k + 1;
                ge4Var.k = i16;
                wf wfVar = new wf((Object) ge4Var, i16, (Object) arrayList9, (byte) 5);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str5.equals(be4.i(i18))) {
                        i17 = i18;
                    }
                }
                if (i17 >= 0) {
                    TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                    int size3 = arrayList9.size();
                    int i19 = 0;
                    while (i19 < size3) {
                        Object obj3 = arrayList9.get(i19);
                        i19++;
                        ee4 ee4Var4 = (ee4) obj3;
                        int i20 = size3;
                        long j2 = ee4Var4.a;
                        i2 = i3;
                        ce4 ce4Var = ee4Var4.f;
                        int i21 = ee4Var4.d;
                        i = i16;
                        TLRPC.InputPeer j3 = be4.j(i17, j2, ee4Var4.b, ee4Var4.k, ee4Var4.l);
                        if (j3 == null) {
                            be4.e.postRunnable(new yd4(wfVar, (byte) 1), 0L);
                        } else {
                            if (ee4Var4.g.equals("feed.likePost") || ee4Var4.g.equals(str4)) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j3;
                                tL_feed_likePost.peer = j3;
                                tL_feed_dislikePost.msg_id = i21;
                                tL_feed_likePost.msg_id = i21;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (ee4Var4.g.equals("feed.likePost")) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i2};
                                bm.f3(new xd7((Object) zd4Var, (Object) iArr, i17, (Object) tL_messages_reportFeedEvents, (Object) wfVar, (byte) 14));
                                wd4Var = new wd4((byte) 1, i17, iArr);
                                be4.e.postRunnable(new jv6((Object) ge4Var, i, (Object) wd4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j3;
                            tL_inputFeedEvent.msg_id = i21;
                            tL_inputFeedEvent.action = ee4Var4.g;
                            tL_inputFeedEvent.surface = ee4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (ce4Var != null) {
                                String str6 = ce4Var.c;
                                int i22 = str6 != null ? 4 : i2;
                                Long l = ce4Var.a;
                                tL_inputFeedEvent.flags = 96 | i22 | (l != null ? 3 : i2);
                                if (l != null) {
                                    str = str4;
                                    j = l.longValue();
                                } else {
                                    str = str4;
                                    j = 0;
                                }
                                tL_inputFeedEvent.recommendation_id = j;
                                tL_inputFeedEvent.recommendation_rank = ce4Var.b;
                                tL_inputFeedEvent.recommendation_role = str6;
                            } else {
                                str = str4;
                            }
                            String str7 = ee4Var4.h;
                            if (str7 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str7;
                            }
                            Integer num2 = ee4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = ee4Var4.j;
                            tL_inputFeedEvent.random_id = ee4Var4.c;
                            tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                            size3 = i20;
                            i3 = i2;
                            str4 = str;
                            i16 = i;
                        }
                    }
                    i = i16;
                    i2 = i3;
                    tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                    int[] iArr2 = {i2};
                    bm.f3(new xd7((Object) zd4Var, (Object) iArr2, i17, (Object) tL_messages_reportFeedEvents, (Object) wfVar, (byte) 14));
                    wd4Var = new wd4((byte) 1, i17, iArr2);
                    be4.e.postRunnable(new jv6((Object) ge4Var, i, (Object) wd4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                be4.e.postRunnable(new yd4(wfVar, false ? 1 : 0), 0L);
                i = i16;
                wd4Var = null;
                be4.e.postRunnable(new jv6((Object) ge4Var, i, (Object) wd4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 19:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 20:
                gg4 gg4Var = (gg4) this.b;
                gg4Var.c();
                try {
                    gg4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    gg4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList10 = vxb.F;
                int size4 = arrayList10.size();
                for (int i23 = 0; i23 < size4; i23++) {
                    TLRPC.TL_theme tL_theme2 = ((uxb) arrayList10.get(i23)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        vxb.w1(true, false);
                        return;
                    }
                }
                return;
            case 22:
                oh4 oh4Var = (oh4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) oh4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((hi4) this.b).k0(true);
                return;
            case 24:
                ((fi4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                dk4 dk4Var = (dk4) ((ck4) this.b).g;
                ArrayList arrayList11 = dk4Var.h;
                if (wkc.h(wkc.t0).p()) {
                    return;
                }
                int i24 = 0;
                while (i24 < arrayList11.size()) {
                    if (((zj4) arrayList11.get(i24)).e && i24 != 0) {
                        t82 t82Var = dk4Var.J;
                        dk4 dk4Var2 = (dk4) t82Var.e;
                        ArrayList arrayList12 = dk4Var2.h;
                        SparseIntArray sparseIntArray2 = dk4Var2.m0;
                        int size5 = arrayList12.size();
                        if (i24 >= 0 && i24 < size5) {
                            ArrayList T0 = ij7.s1(wkc.t0).T0();
                            int i25 = sparseIntArray2.get(i24);
                            int i26 = ((zj4) arrayList12.get(i24)).a;
                            for (int i27 = i24 - 1; i27 >= 0; i27--) {
                                sparseIntArray2.put(i27 + 1, sparseIntArray2.get(i27));
                            }
                            ni7 ni7Var = (ni7) T0.remove(i24);
                            ni7Var.f = 0;
                            T0.add(0, ni7Var);
                            sparseIntArray2.put(0, i25);
                            arrayList12.add(0, (zj4) arrayList12.remove(i24));
                            ((zj4) arrayList12.get(0)).a = i26;
                            for (int i28 = 0; i28 <= i24; i28++) {
                                ((zj4) arrayList12.get(i28)).a = i28;
                                ((ni7) T0.get(i28)).f = i28;
                            }
                            int i29 = 0;
                            while (i29 <= i24) {
                                if (dk4Var2.L == i29) {
                                    int i30 = i29 == i24 ? 0 : i29 + 1;
                                    dk4Var2.M = i30;
                                    dk4Var2.L = i30;
                                }
                                if (dk4Var2.s0 == i29) {
                                    int i31 = i29 == i24 ? 0 : i29 + 1;
                                    dk4Var2.t0 = i31;
                                    dk4Var2.s0 = i31;
                                }
                                i29++;
                            }
                            t82Var.j(i24, 0);
                            dk4Var2.K.M(((zj4) arrayList12.get(i24)).a, i26);
                            dk4Var2.o();
                            dk4Var2.E = true;
                            dk4Var2.G.setItemAnimator(dk4Var2.u0);
                        }
                        dk4Var.G.A0(0);
                        dk4Var.g();
                        return;
                    }
                    i24++;
                }
                return;
            case 26:
                wk4 wk4Var = (wk4) this.b;
                bm.r(wk4Var.o0);
                wk4Var.a.a(false, true);
                return;
            case 27:
                wk4 wk4Var2 = ((kk4) this.b).a;
                wk4Var2.h(wk4Var2.F, wk4Var2.G, wk4Var2.I, wk4Var2.H, wk4Var2.E, wk4Var2.K, wk4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((cv) this.b).h3).getMessagesController().q3();
                return;
            default:
                bl4 bl4Var = (bl4) this.b;
                bl4Var.s.a();
                bl4Var.n.invalidate();
                bl4Var.I.h0(true);
                return;
        }
    }

    public /* synthetic */ ty3(y94 y94Var, dp8 dp8Var) {
        this.a = (byte) 12;
        this.b = dp8Var;
    }

    public /* synthetic */ ty3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
