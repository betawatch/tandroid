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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uw3(w64 w64Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 9;
        this.b = w64Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        va4 va4Var;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ww3 ww3Var = (ww3) this.b;
                ArrayList arrayList = ww3Var.w;
                ArrayList arrayList2 = ww3Var.s;
                xw3 xw3Var = ww3Var.O;
                ix3 ix3Var = xw3Var.s;
                int i4 = ix3.C1;
                ot6 d0 = ot6.d0(ix3Var.a);
                String str = ww3Var.I;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (xw3Var.a == 1 && yv3.d(ww3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = ww3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(ix3Var.a).sendRequest(tL_messages_getStickers, new vw3(ww3Var, str, (byte) 0));
                        return;
                    }
                    String[] G0 = gl.G0();
                    String[] strArr = ww3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        ot6.d0(ix3Var.a).O(G0, false);
                    }
                    ww3Var.K = G0;
                    d0.X(G0, ww3Var.I, false, new ou2((Object) ww3Var, (Object) str, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                ww3Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                ww3Var.E.clear();
                ww3Var.n.clear();
                ww3Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                ww3Var.y = j0.size() + ww3Var.y;
                ww3Var.J = ww3Var.I;
                ww3Var.f();
                mw3 mw3Var = xw3Var.b;
                int i5 = mw3.q3;
                mw3Var.C1(0, 0);
                xw3Var.f.c(false);
                xw3Var.e.n(false);
                return;
            case 1:
                bx3 bx3Var = (bx3) ((b7) this.b).b;
                if (bx3Var.n) {
                    return;
                }
                bx3Var.r.setVisibility(8);
                return;
            case 2:
                fx3 fx3Var = (fx3) ((ex3) this.b).b;
                ArrayList arrayList3 = fx3Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                fx3Var.l.e(true, 0.0f);
                int i6 = fx3Var.k + 1;
                fx3Var.k = i6;
                if (i6 > arrayList3.size() - 1) {
                    fx3Var.k = 0;
                }
                x59 x59Var = fx3Var.j;
                x59Var.e((e79) arrayList3.get(fx3Var.k));
                fx3Var.j = fx3Var.i;
                fx3Var.i = x59Var;
                fx3Var.p.invalidate();
                return;
            case 3:
                ((qy3) this.b).a(true, true);
                return;
            case 4:
                w04 w04Var = (w04) this.b;
                if (w04Var.a0.getEmojiView() != null) {
                    x24 emojiView = w04Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = sx3.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.Q.F0();
                            emojiView.U(i7);
                            emojiView.E(i7, gl.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                w14 w14Var = (w14) this.b;
                x14 x14Var = w14Var.a;
                if (x14Var.G.W.G) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                x14Var.G.W.d(true);
                x14Var.F(new ey3(w14Var, arrayList4, (byte) 4), arrayList4, true);
                return;
            case 6:
                p14 p14Var = (p14) this.b;
                p14Var.x.f = true;
                p14Var.a(true);
                return;
            case 7:
                gl.Q3(((l24) this.b).h, true, true);
                return;
            case 8:
                b74 b74Var = (b74) this.b;
                ko koVar = b74Var.C;
                Context context = b74Var.e;
                String str2 = xec.a;
                int generateAudioSessionId = i00.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                koVar.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((njb) koVar.c).a.getLooper()) {
                    obj = koVar.e;
                } else {
                    yye.p(myLooper == ((njb) koVar.b).a.getLooper());
                    obj = koVar.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    koVar.f = valueOf;
                    zd0 zd0Var = new zd0(koVar, valueOf, (byte) 0);
                    njb njbVar = (njb) koVar.c;
                    if (njbVar.a.getLooper().getThread().isAlive()) {
                        njbVar.e(zd0Var);
                    }
                    njb njbVar2 = b74Var.l.h;
                    mjb b = njbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = njbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 9:
                b74 b74Var2 = ((w64) this.b).a;
                b74Var2.q1(null);
                b74Var2.f1(0, 0);
                return;
            case 10:
                oi8 oi8Var = (oi8) this.b;
                try {
                    synchronized (oi8Var) {
                    }
                    try {
                        oi8Var.a.d(oi8Var.c, oi8Var.d);
                        oi8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        oi8Var.a(true);
                        throw th;
                    }
                } catch (n64 e) {
                    bid.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    wtb.m(e);
                    return;
                }
            case 11:
                new ita(((ve5) this.b).getContext()).show();
                return;
            case 12:
                int i8 = 0;
                z84 z84Var = (z84) this.b;
                LongSparseArray longSparseArray = z84Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    z84Var.d.addAll(arrayList5);
                    i7c i7cVar = new i7c((Object) z84Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        i7cVar.a(new ArrayList());
                    } else {
                        rg7 a0 = rg7.a0(z84Var.a);
                        a0.a.c(new lv2(a0, arrayList5, i7cVar, (byte) 24));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 13:
                ((sa4) this.b).b();
                return;
            case 14:
                ((za4) this.b).a();
                return;
            case 15:
                String str3 = "feed.likePost";
                fb4 fb4Var = (fb4) this.b;
                HashMap hashMap2 = fb4Var.c;
                ya4 ya4Var = fb4Var.a;
                String str4 = ya4Var.a;
                ArrayList arrayList6 = fb4Var.b;
                fb4Var.h = false;
                fb4Var.g = false;
                if (fb4Var.f) {
                    return;
                }
                fb4Var.b();
                int i10 = pdc.t0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str4.equals(ab4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = ab4.g(i10);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    db4 db4Var = (db4) it.next();
                    int i12 = g - db4Var.j;
                    Integer num = db4Var.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        db4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(db4Var.c));
                    }
                }
                if (arrayList6.size() < size) {
                    fb4Var.c();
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
                    i13++;
                    db4 db4Var2 = (db4) obj2;
                    int i14 = size2;
                    (hashMap2.containsKey(Long.valueOf(db4Var2.c)) ? arrayList8 : arrayList7).add(db4Var2);
                    size2 = i14;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(fb4Var.j, arrayList7.size());
                for (int i15 = 0; i15 < min; i15++) {
                    db4 db4Var3 = (db4) arrayList6.get(i15);
                    if (db4Var3.g.equals("feed.likePost") || db4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                fb4Var.f = true;
                int i16 = fb4Var.k + 1;
                fb4Var.k = i16;
                af afVar = new af((Object) fb4Var, i16, (Object) arrayList9, (byte) 5);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str4.equals(ab4.i(i18))) {
                        i17 = i18;
                    }
                }
                if (i17 >= 0) {
                    TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                    int size3 = arrayList9.size();
                    int i19 = 0;
                    while (i19 < size3) {
                        Object obj3 = arrayList9.get(i19);
                        int i20 = i19 + 1;
                        db4 db4Var4 = (db4) obj3;
                        long j = db4Var4.a;
                        bb4 bb4Var = db4Var4.f;
                        i2 = i3;
                        int i21 = db4Var4.d;
                        String str5 = str3;
                        int i22 = size3;
                        i = i16;
                        TLRPC.InputPeer j2 = ab4.j(i17, j, db4Var4.b, db4Var4.k, db4Var4.l);
                        if (j2 == null) {
                            ab4.e.postRunnable(new xa4(afVar, (byte) 1), 0L);
                        } else {
                            if (db4Var4.g.equals(str5) || db4Var4.g.equals("feed.dislikePost")) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j2;
                                tL_feed_likePost.peer = j2;
                                tL_feed_dislikePost.msg_id = i21;
                                tL_feed_likePost.msg_id = i21;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (db4Var4.g.equals(str5)) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i2};
                                int i23 = i17;
                                gl.d3(new s87((Object) ya4Var, (Object) iArr, i23, (Object) tL_messages_reportFeedEvents, (Object) afVar, (byte) 14));
                                va4Var = new va4((byte) 1, i23, iArr);
                                ab4.e.postRunnable(new kq6((Object) fb4Var, i, (Object) va4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j2;
                            tL_inputFeedEvent.msg_id = i21;
                            tL_inputFeedEvent.action = db4Var4.g;
                            tL_inputFeedEvent.surface = db4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (bb4Var != null) {
                                String str6 = bb4Var.c;
                                int i24 = str6 != null ? 4 : i2;
                                Long l = bb4Var.a;
                                tL_inputFeedEvent.flags = 96 | i24 | (l != null ? 3 : i2);
                                tL_inputFeedEvent.recommendation_id = l != null ? l.longValue() : 0L;
                                tL_inputFeedEvent.recommendation_rank = bb4Var.b;
                                tL_inputFeedEvent.recommendation_role = str6;
                            }
                            String str7 = db4Var4.h;
                            if (str7 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str7;
                            }
                            Integer num2 = db4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = db4Var4.j;
                            tL_inputFeedEvent.random_id = db4Var4.c;
                            tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                            size3 = i22;
                            str3 = str5;
                            i3 = i2;
                            i19 = i20;
                            i16 = i;
                        }
                    }
                    i = i16;
                    i2 = i3;
                    tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                    int[] iArr2 = {i2};
                    int i232 = i17;
                    gl.d3(new s87((Object) ya4Var, (Object) iArr2, i232, (Object) tL_messages_reportFeedEvents, (Object) afVar, (byte) 14));
                    va4Var = new va4((byte) 1, i232, iArr2);
                    ab4.e.postRunnable(new kq6((Object) fb4Var, i, (Object) va4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                ab4.e.postRunnable(new xa4(afVar, false ? 1 : 0), 0L);
                i = i16;
                va4Var = null;
                ab4.e.postRunnable(new kq6((Object) fb4Var, i, (Object) va4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 16:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 17:
                ed4 ed4Var = (ed4) this.b;
                ed4Var.c();
                try {
                    ed4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ed4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 18:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList10 = pqb.F;
                int size4 = arrayList10.size();
                for (int i25 = 0; i25 < size4; i25++) {
                    TLRPC.TL_theme tL_theme2 = ((oqb) arrayList10.get(i25)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        pqb.w1(true, false);
                        return;
                    }
                }
                return;
            case 19:
                ne4 ne4Var = (ne4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ne4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 20:
                ((gf4) this.b).h0(true);
                return;
            case 21:
                ((ef4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 22:
                ch4 ch4Var = (ch4) ((bh4) this.b).g;
                ArrayList arrayList11 = ch4Var.h;
                if (pdc.h(pdc.t0).p()) {
                    return;
                }
                int i26 = 0;
                while (i26 < arrayList11.size()) {
                    if (((yg4) arrayList11.get(i26)).e && i26 != 0) {
                        s20 s20Var = ch4Var.J;
                        ch4 ch4Var2 = (ch4) s20Var.e;
                        ArrayList arrayList12 = ch4Var2.h;
                        SparseIntArray sparseIntArray2 = ch4Var2.m0;
                        int size5 = arrayList12.size();
                        if (i26 >= 0 && i26 < size5) {
                            ArrayList T0 = ce7.s1(pdc.t0).T0();
                            int i27 = sparseIntArray2.get(i26);
                            int i28 = ((yg4) arrayList12.get(i26)).a;
                            for (int i29 = i26 - 1; i29 >= 0; i29--) {
                                sparseIntArray2.put(i29 + 1, sparseIntArray2.get(i29));
                            }
                            id7 id7Var = (id7) T0.remove(i26);
                            id7Var.f = 0;
                            T0.add(0, id7Var);
                            sparseIntArray2.put(0, i27);
                            arrayList12.add(0, (yg4) arrayList12.remove(i26));
                            ((yg4) arrayList12.get(0)).a = i28;
                            for (int i30 = 0; i30 <= i26; i30++) {
                                ((yg4) arrayList12.get(i30)).a = i30;
                                ((id7) T0.get(i30)).f = i30;
                            }
                            int i31 = 0;
                            while (i31 <= i26) {
                                if (ch4Var2.L == i31) {
                                    int i32 = i31 == i26 ? 0 : i31 + 1;
                                    ch4Var2.M = i32;
                                    ch4Var2.L = i32;
                                }
                                if (ch4Var2.s0 == i31) {
                                    int i33 = i31 == i26 ? 0 : i31 + 1;
                                    ch4Var2.t0 = i33;
                                    ch4Var2.s0 = i33;
                                }
                                i31++;
                            }
                            s20Var.j(i26, 0);
                            ch4Var2.K.p(((yg4) arrayList12.get(i26)).a, i28);
                            ch4Var2.o();
                            ch4Var2.E = true;
                            ch4Var2.G.setItemAnimator(ch4Var2.u0);
                        }
                        ch4Var.G.y0(0);
                        ch4Var.g();
                        return;
                    }
                    i26++;
                }
                return;
            case 23:
                vh4 vh4Var = (vh4) this.b;
                gl.r(vh4Var.o0);
                vh4Var.a.a(false, true);
                return;
            case 24:
                vh4 vh4Var2 = ((jh4) this.b).a;
                vh4Var2.h(vh4Var2.F, vh4Var2.G, vh4Var2.I, vh4Var2.H, vh4Var2.E, vh4Var2.K, vh4Var2.x, false);
                return;
            case 25:
                ((FiltersSetupActivity) ((fu) this.b).g3).getMessagesController().q3();
                return;
            case 26:
                bi4 bi4Var = (bi4) this.b;
                bi4Var.s.a();
                bi4Var.n.invalidate();
                bi4Var.I.e0(true);
                return;
            case 27:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((bh4) this.b).g;
                if (!pdc.h(pdc.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i34 = 0;
                    while (true) {
                        if (i34 < T02.size()) {
                            if (!((id7) T02.get(i34)).d() || i34 == 0) {
                                i34++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList13 = filtersSetupActivity2.getMessagesController().G0;
                                if (i34 >= 0 && i34 < arrayList13.size()) {
                                    arrayList13.add(0, (id7) arrayList13.remove(i34));
                                    for (int i35 = 0; i35 <= i34; i35++) {
                                        ((id7) arrayList13.get(i35)).f = i35;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.e0(true);
                                }
                                filtersSetupActivity.a.y0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                e31.b0(filtersSetupActivity).J(R.raw.filter_reorder, gl.T2(sc6.a0("LimitReachedReorderFolder", null, 2131748690, sc6.M0(2131750764, null))), sc6.M0(2131746754, null), 5000, false, new yh4(filtersSetupActivity, (byte) 2)).j();
                            }
                        }
                    }
                }
                filtersSetupActivity.d0(null);
                return;
            case 28:
                ((CancellationSignal) this.b).cancel();
                return;
            default:
                pk4 pk4Var = (pk4) this.b;
                if (pk4Var.c) {
                    return;
                }
                pk4Var.setLayerType(0, null);
                return;
        }
    }

    public /* synthetic */ uw3(l74 l74Var, oi8 oi8Var) {
        this.a = (byte) 10;
        this.b = oi8Var;
    }

    public /* synthetic */ uw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
