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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dy3(s84 s84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = s84Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        ArrayList arrayList;
        fd4 fd4Var;
        int i2;
        String str;
        long j;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                f38 f38Var = (f38) this.b;
                z31.e();
                tr8 tr8Var = new tr8((e) new uv0(f38Var), 14, false);
                tr8Var.setOnDismissListener(new h5((byte) 6));
                tr8Var.show();
                return;
            case 1:
                ((py3) this.b).F();
                return;
            case 2:
                wy3 wy3Var = (wy3) this.b;
                ArrayList arrayList2 = wy3Var.w;
                ArrayList arrayList3 = wy3Var.s;
                xy3 xy3Var = wy3Var.O;
                iz3 iz3Var = xy3Var.s;
                int i3 = iz3.y1;
                yw6 d0 = yw6.d0(iz3Var.a);
                String str2 = wy3Var.I;
                if (!"premium".equalsIgnoreCase(str2)) {
                    if (xy3Var.a == 1 && yx3.d(wy3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = wy3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(iz3Var.a).sendRequest(tL_messages_getStickers, new vy3(wy3Var, str2, (byte) 0));
                        return;
                    }
                    String[] G0 = ul.G0();
                    String[] strArr = wy3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        yw6.d0(iz3Var.a).O(G0, false);
                    }
                    wy3Var.K = G0;
                    d0.X(G0, wy3Var.I, false, new gw2((Object) wy3Var, (Object) str2, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                wy3Var.y = 0;
                arrayList3.clear();
                arrayList2.clear();
                wy3Var.E.clear();
                wy3Var.n.clear();
                wy3Var.y++;
                arrayList3.add(null);
                arrayList2.add(0L);
                arrayList3.addAll(j0);
                wy3Var.y = j0.size() + wy3Var.y;
                wy3Var.J = wy3Var.I;
                wy3Var.f();
                ny3 ny3Var = xy3Var.b;
                int i4 = ny3.r3;
                ny3Var.G1(0, 0);
                xy3Var.f.c(false);
                xy3Var.e.n(false);
                return;
            case 3:
                bz3 bz3Var = (bz3) ((d7) this.b).b;
                if (bz3Var.n) {
                    return;
                }
                bz3Var.r.setVisibility(8);
                return;
            case 4:
                fz3 fz3Var = (fz3) ((ez3) this.b).b;
                ArrayList arrayList4 = fz3Var.o;
                if (arrayList4.isEmpty()) {
                    return;
                }
                fz3Var.l.e(true, 0.0f);
                int i5 = fz3Var.k + 1;
                fz3Var.k = i5;
                if (i5 > arrayList4.size() - 1) {
                    fz3Var.k = 0;
                }
                qa9 qa9Var = fz3Var.j;
                qa9Var.e((wb9) arrayList4.get(fz3Var.k));
                fz3Var.j = fz3Var.i;
                fz3Var.i = qa9Var;
                fz3Var.p.invalidate();
                return;
            case 5:
                ((p04) this.b).a(true, true);
                return;
            case 6:
                v24 v24Var = (v24) this.b;
                if (v24Var.a0.getEmojiView() != null) {
                    w44 emojiView = v24Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = sz3.a;
                        int i6 = sparseIntArray.get(8);
                        if (i6 > 0) {
                            emojiView.Q.G0();
                            emojiView.V(i6);
                            emojiView.E(i6, ul.M(-9.0f));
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
                v34 v34Var = (v34) this.b;
                w34 w34Var = v34Var.a;
                if (w34Var.G.W.G) {
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                w34Var.G.W.d(true);
                w34Var.F(new h24(v34Var, arrayList5, (byte) 3), arrayList5, true);
                return;
            case 8:
                o34 o34Var = (o34) this.b;
                o34Var.x.f = true;
                o34Var.a(true);
                return;
            case 9:
                ul.R3(((k44) this.b).h, true, true);
                return;
            case 10:
                x84 x84Var = (x84) this.b;
                yx4 yx4Var = x84Var.C;
                Context context = x84Var.e;
                String str3 = dkc.a;
                int generateAudioSessionId = m10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                yx4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((oob) yx4Var.c).a.getLooper()) {
                    obj = yx4Var.e;
                } else {
                    u4f.p(myLooper == ((oob) yx4Var.b).a.getLooper());
                    obj = yx4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    yx4Var.f = valueOf;
                    cf0 cf0Var = new cf0(yx4Var, valueOf, (byte) 0);
                    oob oobVar = (oob) yx4Var.c;
                    if (oobVar.a.getLooper().getThread().isAlive()) {
                        oobVar.e(cf0Var);
                    }
                    oob oobVar2 = x84Var.l.h;
                    nob b = oobVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = oobVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                x84 x84Var2 = ((s84) this.b).a;
                x84Var2.q1(null);
                x84Var2.f1(0, 0);
                return;
            case 12:
                gn8 gn8Var = (gn8) this.b;
                try {
                    synchronized (gn8Var) {
                    }
                    try {
                        gn8Var.a.d(gn8Var.c, gn8Var.d);
                        gn8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        gn8Var.a(true);
                        throw th;
                    }
                } catch (j84 e) {
                    vnd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    fpb.d(e);
                    return;
                }
            case 13:
                new kya(((gi5) this.b).getContext()).show();
                return;
            case 14:
                ua4 ua4Var = (ua4) this.b;
                LongSparseArray longSparseArray = ua4Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    ua4Var.d.addAll(arrayList6);
                    jcc jccVar = new jcc((Object) ua4Var, keyAt, (Object) arrayList6, (Object) hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        jccVar.a(new ArrayList());
                    } else {
                        gk7 a0 = gk7.a0(ua4Var.a);
                        a0.a.b(new ix2(a0, arrayList6, jccVar, (byte) 23));
                    }
                }
                longSparseArray.clear();
                return;
            case 15:
                bd4 bd4Var = (bd4) this.b;
                bd4Var.a(bd4Var.L);
                return;
            case 16:
                ((cd4) this.b).b();
                return;
            case 17:
                ((jd4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                String str5 = "feed.likePost";
                pd4 pd4Var = (pd4) this.b;
                HashMap hashMap2 = pd4Var.c;
                id4 id4Var = pd4Var.a;
                String str6 = id4Var.a;
                ArrayList arrayList7 = pd4Var.b;
                pd4Var.h = false;
                pd4Var.g = false;
                if (pd4Var.f) {
                    return;
                }
                pd4Var.b();
                int i7 = uic.t0;
                for (int i8 = 0; i8 < 4; i8++) {
                    if (str6.equals(kd4.i(i8))) {
                        i7 = i8;
                    }
                }
                int g = kd4.g(i7);
                int size = arrayList7.size();
                Iterator it = arrayList7.iterator();
                while (it.hasNext()) {
                    nd4 nd4Var = (nd4) it.next();
                    int i9 = g - nd4Var.j;
                    Integer num = nd4Var.i;
                    if (i9 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        nd4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(nd4Var.c));
                    }
                }
                if (arrayList7.size() < size) {
                    pd4Var.c();
                }
                if (arrayList7.isEmpty()) {
                    return;
                }
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                int size2 = arrayList7.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayList7.get(i10);
                    i10++;
                    nd4 nd4Var2 = (nd4) obj2;
                    (hashMap2.containsKey(Long.valueOf(nd4Var2.c)) ? arrayList9 : arrayList8).add(nd4Var2);
                }
                arrayList7.clear();
                arrayList7.addAll(arrayList8);
                arrayList7.addAll(arrayList9);
                int min = arrayList8.isEmpty() ? 1 : Math.min(pd4Var.j, arrayList8.size());
                for (int i11 = 0; i11 < min; i11++) {
                    nd4 nd4Var3 = (nd4) arrayList7.get(i11);
                    if (nd4Var3.g.equals("feed.likePost") || nd4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i11);
                    }
                }
                ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                pd4Var.f = true;
                int i12 = pd4Var.k + 1;
                pd4Var.k = i12;
                qf qfVar = new qf((Object) pd4Var, i12, (Object) arrayList10, (byte) 5);
                int i13 = -1;
                for (int i14 = 0; i14 < 4; i14++) {
                    if (str6.equals(kd4.i(i14))) {
                        i13 = i14;
                    }
                }
                if (i13 >= 0) {
                    TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents = new TLRPC.TL_messages_reportFeedEvents();
                    int size3 = arrayList10.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        Object obj3 = arrayList10.get(i15);
                        i15++;
                        nd4 nd4Var4 = (nd4) obj3;
                        arrayList = arrayList10;
                        long j2 = nd4Var4.a;
                        ld4 ld4Var = nd4Var4.f;
                        int i16 = nd4Var4.d;
                        String str7 = str5;
                        TLRPC.InputPeer j3 = kd4.j(i13, j2, nd4Var4.b, nd4Var4.k, nd4Var4.l);
                        if (j3 == null) {
                            kd4.e.postRunnable(new hd4(qfVar, (byte) 1), 0L);
                            i = i12;
                        } else {
                            if (nd4Var4.g.equals(str7) || nd4Var4.g.equals(str4)) {
                                i = i12;
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j3;
                                tL_feed_likePost.peer = j3;
                                tL_feed_dislikePost.msg_id = i16;
                                tL_feed_likePost.msg_id = i16;
                                tL_messages_reportFeedEvents = nd4Var4.g.equals(str7) ? tL_feed_likePost : tL_feed_dislikePost;
                                int[] iArr = {0};
                                int i17 = i13;
                                ul.e3(new hc7((Object) id4Var, (Object) iArr, i17, (Object) tL_messages_reportFeedEvents, (Object) qfVar, (byte) 14));
                                fd4Var = new fd4((byte) 1, i17, iArr);
                                kd4.e.postRunnable(new vt6((Object) pd4Var, i, (Object) fd4Var, (Object) arrayList, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j3;
                            tL_inputFeedEvent.msg_id = i16;
                            tL_inputFeedEvent.action = nd4Var4.g;
                            tL_inputFeedEvent.surface = nd4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (ld4Var != null) {
                                String str8 = ld4Var.c;
                                int i18 = str8 != null ? 4 : 0;
                                Long l = ld4Var.a;
                                tL_inputFeedEvent.flags = 96 | i18 | (l != null ? 3 : 0);
                                if (l != null) {
                                    str = str4;
                                    i2 = i12;
                                    j = l.longValue();
                                } else {
                                    i2 = i12;
                                    str = str4;
                                    j = 0;
                                }
                                tL_inputFeedEvent.recommendation_id = j;
                                tL_inputFeedEvent.recommendation_rank = ld4Var.b;
                                tL_inputFeedEvent.recommendation_role = str8;
                            } else {
                                i2 = i12;
                                str = str4;
                            }
                            String str9 = nd4Var4.h;
                            if (str9 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str9;
                            }
                            Integer num2 = nd4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = nd4Var4.j;
                            tL_inputFeedEvent.random_id = nd4Var4.c;
                            tL_messages_reportFeedEvents.events.add(tL_inputFeedEvent);
                            arrayList10 = arrayList;
                            str5 = str7;
                            str4 = str;
                            i12 = i2;
                        }
                    }
                    i = i12;
                    arrayList = arrayList10;
                    int[] iArr2 = {0};
                    int i172 = i13;
                    ul.e3(new hc7((Object) id4Var, (Object) iArr2, i172, (Object) tL_messages_reportFeedEvents, (Object) qfVar, (byte) 14));
                    fd4Var = new fd4((byte) 1, i172, iArr2);
                    kd4.e.postRunnable(new vt6((Object) pd4Var, i, (Object) fd4Var, (Object) arrayList, (byte) 23), 60000L);
                    return;
                }
                kd4.e.postRunnable(new hd4(qfVar, (byte) 0), 0L);
                i = i12;
                arrayList = arrayList10;
                fd4Var = null;
                kd4.e.postRunnable(new vt6((Object) pd4Var, i, (Object) fd4Var, (Object) arrayList, (byte) 23), 60000L);
                return;
            case 19:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 20:
                pf4 pf4Var = (pf4) this.b;
                pf4Var.c();
                try {
                    pf4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    pf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = svb.F;
                int size4 = arrayList11.size();
                for (int i19 = 0; i19 < size4; i19++) {
                    TLRPC.TL_theme tL_theme2 = ((rvb) arrayList11.get(i19)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        svb.y1(true, false);
                        return;
                    }
                }
                return;
            case 22:
                yg4 yg4Var = (yg4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) yg4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((rh4) this.b).j0(true);
                return;
            case 24:
                ((ph4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                nj4 nj4Var = (nj4) ((mj4) this.b).g;
                ArrayList arrayList12 = nj4Var.h;
                if (uic.h(uic.t0).p()) {
                    return;
                }
                int i20 = 0;
                while (i20 < arrayList12.size()) {
                    if (((jj4) arrayList12.get(i20)).e && i20 != 0) {
                        v30 v30Var = nj4Var.J;
                        nj4 nj4Var2 = (nj4) v30Var.e;
                        ArrayList arrayList13 = nj4Var2.h;
                        SparseIntArray sparseIntArray2 = nj4Var2.m0;
                        int size5 = arrayList13.size();
                        if (i20 >= 0 && i20 < size5) {
                            ArrayList T0 = qh7.s1(uic.t0).T0();
                            int i21 = sparseIntArray2.get(i20);
                            int i22 = ((jj4) arrayList13.get(i20)).a;
                            for (int i23 = i20 - 1; i23 >= 0; i23--) {
                                sparseIntArray2.put(i23 + 1, sparseIntArray2.get(i23));
                            }
                            wg7 wg7Var = (wg7) T0.remove(i20);
                            wg7Var.f = 0;
                            T0.add(0, wg7Var);
                            sparseIntArray2.put(0, i21);
                            arrayList13.add(0, (jj4) arrayList13.remove(i20));
                            ((jj4) arrayList13.get(0)).a = i22;
                            for (int i24 = 0; i24 <= i20; i24++) {
                                ((jj4) arrayList13.get(i24)).a = i24;
                                ((wg7) T0.get(i24)).f = i24;
                            }
                            int i25 = 0;
                            while (i25 <= i20) {
                                if (nj4Var2.L == i25) {
                                    int i26 = i25 == i20 ? 0 : i25 + 1;
                                    nj4Var2.M = i26;
                                    nj4Var2.L = i26;
                                }
                                if (nj4Var2.s0 == i25) {
                                    int i27 = i25 == i20 ? 0 : i25 + 1;
                                    nj4Var2.t0 = i27;
                                    nj4Var2.s0 = i27;
                                }
                                i25++;
                            }
                            v30Var.j(i20, 0);
                            nj4Var2.K.w(((jj4) arrayList13.get(i20)).a, i22);
                            nj4Var2.o();
                            nj4Var2.E = true;
                            nj4Var2.G.setItemAnimator(nj4Var2.u0);
                        }
                        nj4Var.G.z0(0);
                        nj4Var.g();
                        return;
                    }
                    i20++;
                }
                return;
            case 26:
                gk4 gk4Var = (gk4) this.b;
                ul.r(gk4Var.o0);
                gk4Var.a.a(false, true);
                return;
            case 27:
                gk4 gk4Var2 = ((uj4) this.b).a;
                gk4Var2.h(gk4Var2.F, gk4Var2.G, gk4Var2.I, gk4Var2.H, gk4Var2.E, gk4Var2.K, gk4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((xu) this.b).h3).getMessagesController().q3();
                return;
            default:
                lk4 lk4Var = (lk4) this.b;
                lk4Var.s.a();
                lk4Var.n.invalidate();
                lk4Var.I.g0(true);
                return;
        }
    }

    public /* synthetic */ dy3(h94 h94Var, gn8 gn8Var) {
        this.a = (byte) 12;
        this.b = gn8Var;
    }

    public /* synthetic */ dy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
