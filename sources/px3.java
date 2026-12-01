// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.CancellationSignal;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class px3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ px3(u74 u74Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 10;
        this.b = u74Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        xb4 xb4Var;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((qx3) this.b).F();
                return;
            case 1:
                xx3 xx3Var = (xx3) this.b;
                ArrayList arrayList = xx3Var.w;
                ArrayList arrayList2 = xx3Var.s;
                yx3 yx3Var = xx3Var.O;
                jy3 jy3Var = yx3Var.s;
                int i4 = jy3.y1;
                ov6 d0 = ov6.d0(jy3Var.a);
                String str = xx3Var.I;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (yx3Var.a == 1 && zw3.d(xx3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = xx3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(jy3Var.a).sendRequest(tL_messages_getStickers, new wx3(xx3Var, str, (byte) 0));
                        return;
                    }
                    String[] G0 = gl.G0();
                    String[] strArr = xx3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        ov6.d0(jy3Var.a).O(G0, false);
                    }
                    xx3Var.K = G0;
                    d0.X(G0, xx3Var.I, false, new iv2((Object) xx3Var, (Object) str, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                xx3Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                xx3Var.E.clear();
                xx3Var.n.clear();
                xx3Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                xx3Var.y = j0.size() + xx3Var.y;
                xx3Var.J = xx3Var.I;
                xx3Var.f();
                nx3 nx3Var = yx3Var.b;
                int i5 = nx3.q3;
                nx3Var.F1(0, 0);
                yx3Var.f.c(false);
                yx3Var.e.n(false);
                return;
            case 2:
                cy3 cy3Var = (cy3) ((b7) this.b).b;
                if (cy3Var.n) {
                    return;
                }
                cy3Var.r.setVisibility(8);
                return;
            case 3:
                gy3 gy3Var = (gy3) ((fy3) this.b).b;
                ArrayList arrayList3 = gy3Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                gy3Var.l.e(true, 0.0f);
                int i6 = gy3Var.k + 1;
                gy3Var.k = i6;
                if (i6 > arrayList3.size() - 1) {
                    gy3Var.k = 0;
                }
                g89 g89Var = gy3Var.j;
                g89Var.e((m99) arrayList3.get(gy3Var.k));
                gy3Var.j = gy3Var.i;
                gy3Var.i = g89Var;
                gy3Var.p.invalidate();
                return;
            case 4:
                ((qz3) this.b).a(true, true);
                return;
            case 5:
                w14 w14Var = (w14) this.b;
                if (w14Var.a0.getEmojiView() != null) {
                    x34 emojiView = w14Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = ty3.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.Q.G0();
                            emojiView.V(i7);
                            emojiView.F(i7, gl.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 6:
                w24 w24Var = (w24) this.b;
                x24 x24Var = w24Var.a;
                if (x24Var.G.W.G) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                x24Var.G.W.d(true);
                x24Var.F(new i14(w24Var, arrayList4, (byte) 3), arrayList4, true);
                return;
            case 7:
                p24 p24Var = (p24) this.b;
                p24Var.x.f = true;
                p24Var.a(true);
                return;
            case 8:
                gl.Q3(((l34) this.b).h, true, true);
                return;
            case 9:
                z74 z74Var = (z74) this.b;
                pw4 pw4Var = z74Var.C;
                Context context = z74Var.e;
                String str2 = jhc.a;
                int generateAudioSessionId = t00.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                pw4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((zlb) pw4Var.c).a.getLooper()) {
                    obj = pw4Var.e;
                } else {
                    x1f.p(myLooper == ((zlb) pw4Var.b).a.getLooper());
                    obj = pw4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    pw4Var.f = valueOf;
                    je0 je0Var = new je0(pw4Var, valueOf, (byte) 0);
                    zlb zlbVar = (zlb) pw4Var.c;
                    if (zlbVar.a.getLooper().getThread().isAlive()) {
                        zlbVar.e(je0Var);
                    }
                    zlb zlbVar2 = z74Var.l.h;
                    ylb b = zlbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = zlbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 10:
                z74 z74Var2 = ((u74) this.b).a;
                z74Var2.q1(null);
                z74Var2.f1(0, 0);
                return;
            case 11:
                al8 al8Var = (al8) this.b;
                try {
                    synchronized (al8Var) {
                    }
                    try {
                        al8Var.a.d(al8Var.c, al8Var.d);
                        al8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        al8Var.a(true);
                        throw th;
                    }
                } catch (l74 e) {
                    ald.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    qmb.h(e);
                    return;
                }
            case 12:
                new uva(((xg5) this.b).getContext()).show();
                return;
            case 13:
                int i8 = 0;
                x94 x94Var = (x94) this.b;
                LongSparseArray longSparseArray = x94Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    x94Var.d.addAll(arrayList5);
                    u9c u9cVar = new u9c((Object) x94Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        u9cVar.a(new ArrayList());
                    } else {
                        vi7 a0 = vi7.a0(x94Var.a);
                        a0.a.c(new kw2(a0, arrayList5, u9cVar, (byte) 23));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 14:
                ((ub4) this.b).b();
                return;
            case 15:
                ((bc4) this.b).a();
                return;
            case 16:
                String str3 = "feed.likePost";
                hc4 hc4Var = (hc4) this.b;
                HashMap hashMap2 = hc4Var.c;
                ac4 ac4Var = hc4Var.a;
                String str4 = ac4Var.a;
                ArrayList arrayList6 = hc4Var.b;
                hc4Var.h = false;
                hc4Var.g = false;
                if (hc4Var.f) {
                    return;
                }
                hc4Var.b();
                int i10 = bgc.t0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str4.equals(cc4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = cc4.g(i10);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    fc4 fc4Var = (fc4) it.next();
                    int i12 = g - fc4Var.j;
                    Integer num = fc4Var.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        fc4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(fc4Var.c));
                    }
                }
                if (arrayList6.size() < size) {
                    hc4Var.c();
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
                    fc4 fc4Var2 = (fc4) obj2;
                    (hashMap2.containsKey(Long.valueOf(fc4Var2.c)) ? arrayList8 : arrayList7).add(fc4Var2);
                    i13 = i14;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(hc4Var.j, arrayList7.size());
                for (int i15 = 0; i15 < min; i15++) {
                    fc4 fc4Var3 = (fc4) arrayList6.get(i15);
                    if (fc4Var3.g.equals("feed.likePost") || fc4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                hc4Var.f = true;
                int i16 = hc4Var.k + 1;
                hc4Var.k = i16;
                af afVar = new af((Object) hc4Var, i16, (Object) arrayList9, (byte) 5);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str4.equals(cc4.i(i18))) {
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
                        fc4 fc4Var4 = (fc4) obj3;
                        int i20 = size3;
                        long j = fc4Var4.a;
                        dc4 dc4Var = fc4Var4.f;
                        i2 = i3;
                        int i21 = fc4Var4.d;
                        String str5 = str3;
                        i = i16;
                        TLRPC.InputPeer j2 = cc4.j(i17, j, fc4Var4.b, fc4Var4.k, fc4Var4.l);
                        if (j2 == null) {
                            cc4.e.postRunnable(new zb4(afVar, (byte) 1), 0L);
                        } else {
                            if (fc4Var4.g.equals(str5) || fc4Var4.g.equals("feed.dislikePost")) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j2;
                                tL_feed_likePost.peer = j2;
                                tL_feed_dislikePost.msg_id = i21;
                                tL_feed_likePost.msg_id = i21;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (fc4Var4.g.equals(str5)) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i2};
                                int i22 = i17;
                                gl.d3(new va7((Object) ac4Var, (Object) iArr, i22, (Object) tL_messages_reportFeedEvents, (Object) afVar, (byte) 14));
                                xb4Var = new xb4((byte) 1, i22, iArr);
                                cc4.e.postRunnable(new ls6((Object) hc4Var, i, (Object) xb4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j2;
                            tL_inputFeedEvent.msg_id = i21;
                            tL_inputFeedEvent.action = fc4Var4.g;
                            tL_inputFeedEvent.surface = fc4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (dc4Var != null) {
                                String str6 = dc4Var.c;
                                int i23 = str6 != null ? 4 : i2;
                                Long l = dc4Var.a;
                                tL_inputFeedEvent.flags = 96 | i23 | (l != null ? 3 : i2);
                                tL_inputFeedEvent.recommendation_id = l != null ? l.longValue() : 0L;
                                tL_inputFeedEvent.recommendation_rank = dc4Var.b;
                                tL_inputFeedEvent.recommendation_role = str6;
                            }
                            String str7 = fc4Var4.h;
                            if (str7 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str7;
                            }
                            Integer num2 = fc4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = fc4Var4.j;
                            tL_inputFeedEvent.random_id = fc4Var4.c;
                            tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                            str3 = str5;
                            size3 = i20;
                            i3 = i2;
                            i16 = i;
                        }
                    }
                    i = i16;
                    i2 = i3;
                    tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                    int[] iArr2 = {i2};
                    int i222 = i17;
                    gl.d3(new va7((Object) ac4Var, (Object) iArr2, i222, (Object) tL_messages_reportFeedEvents, (Object) afVar, (byte) 14));
                    xb4Var = new xb4((byte) 1, i222, iArr2);
                    cc4.e.postRunnable(new ls6((Object) hc4Var, i, (Object) xb4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                cc4.e.postRunnable(new zb4(afVar, false ? 1 : 0), 0L);
                i = i16;
                xb4Var = null;
                cc4.e.postRunnable(new ls6((Object) hc4Var, i, (Object) xb4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 17:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 18:
                ge4 ge4Var = (ge4) this.b;
                ge4Var.c();
                try {
                    ge4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ge4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 19:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList10 = ctb.F;
                int size4 = arrayList10.size();
                for (int i24 = 0; i24 < size4; i24++) {
                    TLRPC.TL_theme tL_theme2 = ((btb) arrayList10.get(i24)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        ctb.w1(true, false);
                        return;
                    }
                }
                return;
            case 20:
                pf4 pf4Var = (pf4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) pf4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 21:
                ((ig4) this.b).i0(true);
                return;
            case 22:
                ((gg4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 23:
                gi4 gi4Var = (gi4) ((fi4) this.b).g;
                ArrayList arrayList11 = gi4Var.h;
                if (bgc.h(bgc.t0).p()) {
                    return;
                }
                int i25 = 0;
                while (i25 < arrayList11.size()) {
                    if (((ci4) arrayList11.get(i25)).e && i25 != 0) {
                        c30 c30Var = gi4Var.J;
                        gi4 gi4Var2 = (gi4) c30Var.e;
                        ArrayList arrayList12 = gi4Var2.h;
                        SparseIntArray sparseIntArray2 = gi4Var2.m0;
                        int size5 = arrayList12.size();
                        if (i25 >= 0 && i25 < size5) {
                            ArrayList T0 = fg7.s1(bgc.t0).T0();
                            int i26 = sparseIntArray2.get(i25);
                            int i27 = ((ci4) arrayList12.get(i25)).a;
                            for (int i28 = i25 - 1; i28 >= 0; i28--) {
                                sparseIntArray2.put(i28 + 1, sparseIntArray2.get(i28));
                            }
                            lf7 lf7Var = (lf7) T0.remove(i25);
                            lf7Var.f = 0;
                            T0.add(0, lf7Var);
                            sparseIntArray2.put(0, i26);
                            arrayList12.add(0, (ci4) arrayList12.remove(i25));
                            ((ci4) arrayList12.get(0)).a = i27;
                            for (int i29 = 0; i29 <= i25; i29++) {
                                ((ci4) arrayList12.get(i29)).a = i29;
                                ((lf7) T0.get(i29)).f = i29;
                            }
                            int i30 = 0;
                            while (i30 <= i25) {
                                if (gi4Var2.L == i30) {
                                    int i31 = i30 == i25 ? 0 : i30 + 1;
                                    gi4Var2.M = i31;
                                    gi4Var2.L = i31;
                                }
                                if (gi4Var2.s0 == i30) {
                                    int i32 = i30 == i25 ? 0 : i30 + 1;
                                    gi4Var2.t0 = i32;
                                    gi4Var2.s0 = i32;
                                }
                                i30++;
                            }
                            c30Var.j(i25, 0);
                            gi4Var2.K.s(((ci4) arrayList12.get(i25)).a, i27);
                            gi4Var2.o();
                            gi4Var2.E = true;
                            gi4Var2.G.setItemAnimator(gi4Var2.u0);
                        }
                        gi4Var.G.z0(0);
                        gi4Var.g();
                        return;
                    }
                    i25++;
                }
                return;
            case 24:
                aj4 aj4Var = (aj4) this.b;
                gl.r(aj4Var.o0);
                aj4Var.a.a(false, true);
                return;
            case 25:
                aj4 aj4Var2 = ((oi4) this.b).a;
                aj4Var2.h(aj4Var2.F, aj4Var2.G, aj4Var2.I, aj4Var2.H, aj4Var2.E, aj4Var2.K, aj4Var2.x, false);
                return;
            case 26:
                ((FiltersSetupActivity) ((eu) this.b).g3).getMessagesController().q3();
                return;
            case 27:
                fj4 fj4Var = (fj4) this.b;
                fj4Var.s.a();
                fj4Var.n.invalidate();
                fj4Var.I.f0(true);
                return;
            case 28:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((fi4) this.b).g;
                if (!bgc.h(bgc.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i33 = 0;
                    while (true) {
                        if (i33 < T02.size()) {
                            if (!((lf7) T02.get(i33)).d() || i33 == 0) {
                                i33++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList13 = filtersSetupActivity2.getMessagesController().G0;
                                if (i33 >= 0 && i33 < arrayList13.size()) {
                                    arrayList13.add(0, (lf7) arrayList13.remove(i33));
                                    for (int i34 = 0; i34 <= i33; i34++) {
                                        ((lf7) arrayList13.get(i34)).f = i34;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.f0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                p31.b0(filtersSetupActivity).J(R.raw.filter_reorder, gl.T2(ve6.a0("LimitReachedReorderFolder", null, 2131748690, ve6.M0(2131750764, null))), ve6.M0(2131746754, null), 5000, false, new dj4(filtersSetupActivity, (byte) 2)).j();
                            }
                        }
                    }
                }
                filtersSetupActivity.e0(null);
                return;
            default:
                ((CancellationSignal) this.b).cancel();
                return;
        }
    }

    public /* synthetic */ px3(j84 j84Var, al8 al8Var) {
        this.a = (byte) 11;
        this.b = al8Var;
    }

    public /* synthetic */ px3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
