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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fy3(v84 v84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = v84Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        id4 id4Var;
        qd4 qd4Var;
        long j;
        TLRPC.Document document;
        int i2 = 0;
        switch (this.a) {
            case 0:
                a48 a48Var = (a48) this.b;
                e41.e();
                os8 os8Var = new os8((e) new zv0(a48Var), 14, false);
                os8Var.setOnDismissListener(new h5((byte) 6));
                os8Var.show();
                return;
            case 1:
                ((ry3) this.b).F();
                return;
            case 2:
                yy3 yy3Var = (yy3) this.b;
                ArrayList arrayList = yy3Var.w;
                ArrayList arrayList2 = yy3Var.s;
                zy3 zy3Var = yy3Var.O;
                kz3 kz3Var = zy3Var.s;
                int i3 = kz3.y1;
                rx6 d0 = rx6.d0(kz3Var.a);
                String str = yy3Var.I;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (zy3Var.a == 1 && ay3.d(yy3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = yy3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(kz3Var.a).sendRequest(tL_messages_getStickers, new xy3(yy3Var, str, (byte) 0));
                        return;
                    }
                    String[] G0 = am.G0();
                    String[] strArr = yy3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        rx6.d0(kz3Var.a).O(G0, false);
                    }
                    yy3Var.K = G0;
                    d0.X(G0, yy3Var.I, false, new jw2((Object) yy3Var, (Object) str, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                yy3Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                yy3Var.E.clear();
                yy3Var.n.clear();
                yy3Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                yy3Var.y = j0.size() + yy3Var.y;
                yy3Var.J = yy3Var.I;
                yy3Var.f();
                py3 py3Var = zy3Var.b;
                int i4 = py3.r3;
                py3Var.G1(0, 0);
                zy3Var.f.c(false);
                zy3Var.e.n(false);
                return;
            case 3:
                dz3 dz3Var = (dz3) ((d7) this.b).b;
                if (dz3Var.n) {
                    return;
                }
                dz3Var.r.setVisibility(8);
                return;
            case 4:
                hz3 hz3Var = (hz3) ((gz3) this.b).b;
                ArrayList arrayList3 = hz3Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                hz3Var.l.e(true, 0.0f);
                int i5 = hz3Var.k + 1;
                hz3Var.k = i5;
                if (i5 > arrayList3.size() - 1) {
                    hz3Var.k = 0;
                }
                nb9 nb9Var = hz3Var.j;
                nb9Var.e((sc9) arrayList3.get(hz3Var.k));
                hz3Var.j = hz3Var.i;
                hz3Var.i = nb9Var;
                hz3Var.p.invalidate();
                return;
            case 5:
                ((s04) this.b).a(true, true);
                return;
            case 6:
                x24 x24Var = (x24) this.b;
                if (x24Var.a0.getEmojiView() != null) {
                    y44 emojiView = x24Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = uz3.a;
                        int i6 = sparseIntArray.get(8);
                        if (i6 > 0) {
                            emojiView.Q.G0();
                            emojiView.V(i6);
                            emojiView.E(i6, am.M(-9.0f));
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
                x34 x34Var = (x34) this.b;
                y34 y34Var = x34Var.a;
                if (y34Var.G.W.G) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                y34Var.G.W.d(true);
                y34Var.F(new g04(x34Var, arrayList4, (byte) 4), arrayList4, true);
                return;
            case 8:
                q34 q34Var = (q34) this.b;
                q34Var.x.f = true;
                q34Var.a(true);
                return;
            case 9:
                am.S3(((m44) this.b).h, true, true);
                return;
            case 10:
                a94 a94Var = (a94) this.b;
                ay4 ay4Var = a94Var.C;
                Context context = a94Var.e;
                String str2 = nkc.a;
                int generateAudioSessionId = q10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                ay4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((gpb) ay4Var.c).a.getLooper()) {
                    obj = ay4Var.e;
                } else {
                    g5f.p(myLooper == ((gpb) ay4Var.b).a.getLooper());
                    obj = ay4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    ay4Var.f = valueOf;
                    hf0 hf0Var = new hf0(ay4Var, valueOf, (byte) 0);
                    gpb gpbVar = (gpb) ay4Var.c;
                    if (gpbVar.a.getLooper().getThread().isAlive()) {
                        gpbVar.e(hf0Var);
                    }
                    gpb gpbVar2 = a94Var.l.h;
                    fpb b = gpbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = gpbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                a94 a94Var2 = ((v84) this.b).a;
                a94Var2.q1(null);
                a94Var2.f1(0, 0);
                return;
            case 12:
                do8 do8Var = (do8) this.b;
                try {
                    synchronized (do8Var) {
                    }
                    try {
                        do8Var.a.d(do8Var.c, do8Var.d);
                        do8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        do8Var.a(true);
                        throw th;
                    }
                } catch (m84 e) {
                    hod.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    xpb.f(e);
                    return;
                }
            case 13:
                new aza(((jj5) this.b).getContext()).show();
                return;
            case 14:
                int i7 = 0;
                xa4 xa4Var = (xa4) this.b;
                LongSparseArray longSparseArray = xa4Var.c;
                while (longSparseArray.size() > 0) {
                    int i8 = i7;
                    long keyAt = longSparseArray.keyAt(i8);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i8);
                    longSparseArray.removeAt(i8);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    xa4Var.d.addAll(arrayList5);
                    xcc xccVar = new xcc((Object) xa4Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        xccVar.a(new ArrayList());
                    } else {
                        zk7 a0 = zk7.a0(xa4Var.a);
                        a0.a.b(new d13(a0, arrayList5, xccVar, (byte) 22));
                    }
                    i7 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ed4 ed4Var = (ed4) this.b;
                ed4Var.a(ed4Var.L);
                return;
            case 16:
                ((fd4) this.b).b();
                return;
            case 17:
                ((md4) this.b).a();
                return;
            case 18:
                sd4 sd4Var = (sd4) this.b;
                HashMap hashMap2 = sd4Var.c;
                ld4 ld4Var = sd4Var.a;
                String str3 = ld4Var.a;
                ArrayList arrayList6 = sd4Var.b;
                sd4Var.h = false;
                sd4Var.g = false;
                if (sd4Var.f) {
                    return;
                }
                sd4Var.b();
                int i9 = djc.t0;
                for (int i10 = 0; i10 < 4; i10++) {
                    if (str3.equals(nd4.i(i10))) {
                        i9 = i10;
                    }
                }
                int g = nd4.g(i9);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    qd4 qd4Var2 = (qd4) it.next();
                    int i11 = g - qd4Var2.j;
                    Integer num = qd4Var2.i;
                    if (i11 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        qd4Var2.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(qd4Var2.c));
                    }
                }
                if (arrayList6.size() < size) {
                    sd4Var.c();
                }
                if (arrayList6.isEmpty()) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                int size2 = arrayList6.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj2 = arrayList6.get(i12);
                    i12++;
                    qd4 qd4Var3 = (qd4) obj2;
                    int i13 = size2;
                    (hashMap2.containsKey(Long.valueOf(qd4Var3.c)) ? arrayList8 : arrayList7).add(qd4Var3);
                    size2 = i13;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(sd4Var.j, arrayList7.size());
                for (int i14 = 0; i14 < min; i14++) {
                    qd4 qd4Var4 = (qd4) arrayList6.get(i14);
                    if (qd4Var4.g.equals("feed.likePost") || qd4Var4.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i14);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                sd4Var.f = true;
                int i15 = sd4Var.k + 1;
                sd4Var.k = i15;
                vf vfVar = new vf((Object) sd4Var, i15, (Object) arrayList9, (byte) 5);
                int i16 = -1;
                for (int i17 = 0; i17 < 4; i17++) {
                    if (str3.equals(nd4.i(i17))) {
                        i16 = i17;
                    }
                }
                if (i16 >= 0) {
                    TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                    int size3 = arrayList9.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj3 = arrayList9.get(i18);
                        int i19 = i18 + 1;
                        qd4 qd4Var5 = (qd4) obj3;
                        int i20 = i2;
                        long j2 = qd4Var5.a;
                        od4 od4Var = qd4Var5.f;
                        i = i20;
                        int i21 = qd4Var5.d;
                        int i22 = size3;
                        TLRPC.InputPeer j3 = nd4.j(i16, j2, qd4Var5.b, qd4Var5.k, qd4Var5.l);
                        if (j3 == null) {
                            nd4.e.postRunnable(new kd4(vfVar, (byte) 1), 0L);
                        } else {
                            if (qd4Var5.g.equals("feed.likePost") || qd4Var5.g.equals("feed.dislikePost")) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j3;
                                tL_feed_likePost.peer = j3;
                                tL_feed_dislikePost.msg_id = i21;
                                tL_feed_likePost.msg_id = i21;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (qd4Var5.g.equals("feed.likePost")) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i};
                                int i23 = i16;
                                am.f3(new ad7((Object) ld4Var, (Object) iArr, i23, (Object) tL_messages_reportFeedEvents, (Object) vfVar, (byte) 14));
                                id4Var = new id4((byte) 1, i23, iArr);
                                nd4.e.postRunnable(new ou6((Object) sd4Var, i15, (Object) id4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j3;
                            tL_inputFeedEvent.msg_id = i21;
                            tL_inputFeedEvent.action = qd4Var5.g;
                            tL_inputFeedEvent.surface = qd4Var5.e;
                            tL_inputFeedEvent.flags = 96;
                            if (od4Var != null) {
                                String str4 = od4Var.c;
                                int i24 = str4 != null ? 4 : i;
                                Long l = od4Var.a;
                                tL_inputFeedEvent.flags = 96 | i24 | (l != null ? 3 : i);
                                if (l != null) {
                                    qd4Var = qd4Var5;
                                    j = l.longValue();
                                } else {
                                    qd4Var = qd4Var5;
                                    j = 0;
                                }
                                tL_inputFeedEvent.recommendation_id = j;
                                tL_inputFeedEvent.recommendation_rank = od4Var.b;
                                tL_inputFeedEvent.recommendation_role = str4;
                                qd4Var5 = qd4Var;
                            }
                            String str5 = qd4Var5.h;
                            if (str5 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str5;
                            }
                            Integer num2 = qd4Var5.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = qd4Var5.j;
                            tL_inputFeedEvent.random_id = qd4Var5.c;
                            tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                            i2 = i;
                            size3 = i22;
                            i18 = i19;
                        }
                    }
                    i = i2;
                    tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                    int[] iArr2 = {i};
                    int i232 = i16;
                    am.f3(new ad7((Object) ld4Var, (Object) iArr2, i232, (Object) tL_messages_reportFeedEvents, (Object) vfVar, (byte) 14));
                    id4Var = new id4((byte) 1, i232, iArr2);
                    nd4.e.postRunnable(new ou6((Object) sd4Var, i15, (Object) id4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                nd4.e.postRunnable(new kd4(vfVar, false ? 1 : 0), 0L);
                id4Var = null;
                nd4.e.postRunnable(new ou6((Object) sd4Var, i15, (Object) id4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 19:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 20:
                sf4 sf4Var = (sf4) this.b;
                sf4Var.c();
                try {
                    sf4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    sf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList10 = jwb.F;
                int size4 = arrayList10.size();
                for (int i25 = 0; i25 < size4; i25++) {
                    TLRPC.TL_theme tL_theme2 = ((iwb) arrayList10.get(i25)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        jwb.y1(true, false);
                        return;
                    }
                }
                return;
            case 22:
                bh4 bh4Var = (bh4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) bh4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((uh4) this.b).k0(true);
                return;
            case 24:
                ((sh4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                rj4 rj4Var = (rj4) ((qj4) this.b).g;
                ArrayList arrayList11 = rj4Var.h;
                if (djc.h(djc.t0).p()) {
                    return;
                }
                int i26 = 0;
                while (i26 < arrayList11.size()) {
                    if (((nj4) arrayList11.get(i26)).e && i26 != 0) {
                        t82 t82Var = rj4Var.J;
                        rj4 rj4Var2 = (rj4) t82Var.e;
                        ArrayList arrayList12 = rj4Var2.h;
                        SparseIntArray sparseIntArray2 = rj4Var2.m0;
                        int size5 = arrayList12.size();
                        if (i26 >= 0 && i26 < size5) {
                            ArrayList T0 = li7.s1(djc.t0).T0();
                            int i27 = sparseIntArray2.get(i26);
                            int i28 = ((nj4) arrayList12.get(i26)).a;
                            for (int i29 = i26 - 1; i29 >= 0; i29--) {
                                sparseIntArray2.put(i29 + 1, sparseIntArray2.get(i29));
                            }
                            qh7 qh7Var = (qh7) T0.remove(i26);
                            qh7Var.f = 0;
                            T0.add(0, qh7Var);
                            sparseIntArray2.put(0, i27);
                            arrayList12.add(0, (nj4) arrayList12.remove(i26));
                            ((nj4) arrayList12.get(0)).a = i28;
                            for (int i30 = 0; i30 <= i26; i30++) {
                                ((nj4) arrayList12.get(i30)).a = i30;
                                ((qh7) T0.get(i30)).f = i30;
                            }
                            int i31 = 0;
                            while (i31 <= i26) {
                                if (rj4Var2.L == i31) {
                                    int i32 = i31 == i26 ? 0 : i31 + 1;
                                    rj4Var2.M = i32;
                                    rj4Var2.L = i32;
                                }
                                if (rj4Var2.s0 == i31) {
                                    int i33 = i31 == i26 ? 0 : i31 + 1;
                                    rj4Var2.t0 = i33;
                                    rj4Var2.s0 = i33;
                                }
                                i31++;
                            }
                            t82Var.j(i26, 0);
                            rj4Var2.K.j(((nj4) arrayList12.get(i26)).a, i28);
                            rj4Var2.o();
                            rj4Var2.E = true;
                            rj4Var2.G.setItemAnimator(rj4Var2.u0);
                        }
                        rj4Var.G.z0(0);
                        rj4Var.g();
                        return;
                    }
                    i26++;
                }
                return;
            case 26:
                kk4 kk4Var = (kk4) this.b;
                am.r(kk4Var.o0);
                kk4Var.a.a(false, true);
                return;
            case 27:
                kk4 kk4Var2 = ((yj4) this.b).a;
                kk4Var2.h(kk4Var2.F, kk4Var2.G, kk4Var2.I, kk4Var2.H, kk4Var2.E, kk4Var2.K, kk4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((bv) this.b).h3).getMessagesController().q3();
                return;
            default:
                pk4 pk4Var = (pk4) this.b;
                pk4Var.s.a();
                pk4Var.n.invalidate();
                pk4Var.I.h0(true);
                return;
        }
    }

    public /* synthetic */ fy3(k94 k94Var, do8 do8Var) {
        this.a = (byte) 12;
        this.b = do8Var;
    }

    public /* synthetic */ fy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
