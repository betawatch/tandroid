// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ux3(w84 w84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 13;
        this.b = w84Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ux3 ux3Var;
        Object obj;
        int i;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        jd4 jd4Var;
        rd4 rd4Var;
        long j;
        TLRPC.Document document;
        int i2 = 0;
        switch (this.a) {
            case 0:
                wx3 wx3Var = ((vx3) this.b).a;
                wx3Var.n1.setVisibility(4);
                wx3Var.m1.setVisibility(4);
                ImageView imageView = wx3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 1:
                hy3 hy3Var = (hy3) this.b;
                ArrayList arrayList = hy3Var.y;
                ArrayList arrayList2 = hy3Var.x;
                if (hy3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = hy3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = hy3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList.get(i3)).intValue() + 1);
                            jSONObject2.put("t", ((Long) arrayList2.get(i3)).longValue() / 1000.0f);
                            jSONArray.put(i3, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j2 = hy3Var.K;
                        if (j2 != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j2;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = xi7.s1(hy3Var.b).j1(hy3Var.J);
                        ConnectionsManager.getInstance(hy3Var.b).sendRequest(tL_messages_setTyping, null);
                        hy3Var.r = 0;
                        hy3Var.w = null;
                        hy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        hy3Var.r = 0;
                        ux3Var = null;
                        hy3Var.w = null;
                        hy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        mf4.g(e, true);
                    }
                }
                ux3Var = null;
                hy3Var.E = ux3Var;
                return;
            case 2:
                m48 m48Var = (m48) this.b;
                e41.e();
                ys8 ys8Var = new ys8((e) new zv0(m48Var), 14, false);
                ys8Var.setOnDismissListener(new h5((byte) 6));
                ys8Var.show();
                return;
            case 3:
                ((ty3) this.b).F();
                return;
            case 4:
                az3 az3Var = (az3) this.b;
                ArrayList arrayList3 = az3Var.w;
                ArrayList arrayList4 = az3Var.s;
                bz3 bz3Var = az3Var.O;
                mz3 mz3Var = bz3Var.s;
                int i4 = mz3.y1;
                dy6 d0 = dy6.d0(mz3Var.a);
                String str = az3Var.I;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (bz3Var.a == 1 && dy3.d(az3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = az3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(mz3Var.a).sendRequest(tL_messages_getStickers, new zy3(az3Var, str, (byte) 0));
                        return;
                    }
                    String[] G0 = bm.G0();
                    String[] strArr = az3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        dy6.d0(mz3Var.a).O(G0, false);
                    }
                    az3Var.K = G0;
                    d0.X(G0, az3Var.I, false, new lw2((Object) az3Var, (Object) str, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                az3Var.y = 0;
                arrayList4.clear();
                arrayList3.clear();
                az3Var.E.clear();
                az3Var.n.clear();
                az3Var.y++;
                arrayList4.add(null);
                arrayList3.add(0L);
                arrayList4.addAll(j0);
                az3Var.y = j0.size() + az3Var.y;
                az3Var.J = az3Var.I;
                az3Var.f();
                ry3 ry3Var = bz3Var.b;
                int i5 = ry3.r3;
                ry3Var.G1(0, 0);
                bz3Var.f.c(false);
                bz3Var.e.n(false);
                return;
            case 5:
                fz3 fz3Var = (fz3) ((d7) this.b).b;
                if (fz3Var.n) {
                    return;
                }
                fz3Var.r.setVisibility(8);
                return;
            case 6:
                jz3 jz3Var = (jz3) ((iz3) this.b).b;
                ArrayList arrayList5 = jz3Var.o;
                if (arrayList5.isEmpty()) {
                    return;
                }
                jz3Var.l.e(true, 0.0f);
                int i6 = jz3Var.k + 1;
                jz3Var.k = i6;
                if (i6 > arrayList5.size() - 1) {
                    jz3Var.k = 0;
                }
                wb9 wb9Var = jz3Var.j;
                wb9Var.e((bd9) arrayList5.get(jz3Var.k));
                jz3Var.j = jz3Var.i;
                jz3Var.i = wb9Var;
                jz3Var.p.invalidate();
                return;
            case 7:
                ((u04) this.b).a(true, true);
                return;
            case 8:
                z24 z24Var = (z24) this.b;
                if (z24Var.a0.getEmojiView() != null) {
                    a54 emojiView = z24Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = wz3.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.Q.G0();
                            emojiView.V(i7);
                            emojiView.F(i7, bm.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 9:
                z34 z34Var = (z34) this.b;
                a44 a44Var = z34Var.a;
                if (a44Var.G.W.G) {
                    return;
                }
                ArrayList arrayList6 = new ArrayList();
                a44Var.G.W.d(true);
                a44Var.F(new i04(z34Var, arrayList6, (byte) 4), arrayList6, true);
                return;
            case 10:
                s34 s34Var = (s34) this.b;
                s34Var.x.f = true;
                s34Var.a(true);
                return;
            case 11:
                bm.S3(((o44) this.b).h, true, true);
                return;
            case 12:
                b94 b94Var = (b94) this.b;
                cy4 cy4Var = b94Var.C;
                Context context = b94Var.e;
                String str2 = wkc.a;
                int generateAudioSessionId = r10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                cy4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((kpb) cy4Var.c).a.getLooper()) {
                    obj = cy4Var.e;
                } else {
                    p5f.p(myLooper == ((kpb) cy4Var.b).a.getLooper());
                    obj = cy4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    cy4Var.f = valueOf;
                    hf0 hf0Var = new hf0(cy4Var, valueOf, (byte) 0);
                    kpb kpbVar = (kpb) cy4Var.c;
                    if (kpbVar.a.getLooper().getThread().isAlive()) {
                        kpbVar.e(hf0Var);
                    }
                    kpb kpbVar2 = b94Var.l.h;
                    jpb b = kpbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = kpbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 13:
                b94 b94Var2 = ((w84) this.b).a;
                b94Var2.q1(null);
                b94Var2.f1(0, 0);
                return;
            case 14:
                no8 no8Var = (no8) this.b;
                try {
                    synchronized (no8Var) {
                    }
                    try {
                        no8Var.a.d(no8Var.c, no8Var.d);
                        no8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        no8Var.a(true);
                        throw th;
                    }
                } catch (n84 e2) {
                    ood.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    bqb.f(e2);
                    return;
                }
            case 15:
                new gza(((kj5) this.b).getContext()).show();
                return;
            case 16:
                int i8 = 0;
                ya4 ya4Var = (ya4) this.b;
                LongSparseArray longSparseArray = ya4Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList7 = new ArrayList(hashMap.keySet());
                    ya4Var.d.addAll(arrayList7);
                    ddc ddcVar = new ddc((Object) ya4Var, keyAt, (Object) arrayList7, (Object) hashMap, (byte) 4);
                    if (arrayList7.isEmpty()) {
                        ddcVar.a(new ArrayList());
                    } else {
                        ml7 a0 = ml7.a0(ya4Var.a);
                        a0.a.b(new nx2(a0, arrayList7, ddcVar, (byte) 23));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 17:
                fd4 fd4Var = (fd4) this.b;
                fd4Var.a(fd4Var.L);
                return;
            case 18:
                ((gd4) this.b).b();
                return;
            case 19:
                ((nd4) this.b).a();
                return;
            case 20:
                td4 td4Var = (td4) this.b;
                HashMap hashMap2 = td4Var.c;
                md4 md4Var = td4Var.a;
                String str3 = md4Var.a;
                ArrayList arrayList8 = td4Var.b;
                td4Var.h = false;
                td4Var.g = false;
                if (td4Var.f) {
                    return;
                }
                td4Var.b();
                int i10 = njc.t0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str3.equals(od4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = od4.g(i10);
                int size = arrayList8.size();
                Iterator it = arrayList8.iterator();
                while (it.hasNext()) {
                    rd4 rd4Var2 = (rd4) it.next();
                    int i12 = g - rd4Var2.j;
                    Integer num = rd4Var2.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        rd4Var2.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(rd4Var2.c));
                    }
                }
                if (arrayList8.size() < size) {
                    td4Var.c();
                }
                if (arrayList8.isEmpty()) {
                    return;
                }
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                int size2 = arrayList8.size();
                int i13 = 0;
                while (i13 < size2) {
                    Object obj2 = arrayList8.get(i13);
                    i13++;
                    rd4 rd4Var3 = (rd4) obj2;
                    int i14 = size2;
                    (hashMap2.containsKey(Long.valueOf(rd4Var3.c)) ? arrayList10 : arrayList9).add(rd4Var3);
                    size2 = i14;
                }
                arrayList8.clear();
                arrayList8.addAll(arrayList9);
                arrayList8.addAll(arrayList10);
                int min = arrayList9.isEmpty() ? 1 : Math.min(td4Var.j, arrayList9.size());
                for (int i15 = 0; i15 < min; i15++) {
                    rd4 rd4Var4 = (rd4) arrayList8.get(i15);
                    if (rd4Var4.g.equals("feed.likePost") || rd4Var4.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList11 = new ArrayList(arrayList8.subList(0, min));
                td4Var.f = true;
                int i16 = td4Var.k + 1;
                td4Var.k = i16;
                wf wfVar = new wf((Object) td4Var, i16, (Object) arrayList11, (byte) 5);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str3.equals(od4.i(i18))) {
                        i17 = i18;
                    }
                }
                if (i17 >= 0) {
                    TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                    int size3 = arrayList11.size();
                    int i19 = 0;
                    while (i19 < size3) {
                        Object obj3 = arrayList11.get(i19);
                        int i20 = i19 + 1;
                        rd4 rd4Var5 = (rd4) obj3;
                        int i21 = i2;
                        long j3 = rd4Var5.a;
                        pd4 pd4Var = rd4Var5.f;
                        i = i21;
                        int i22 = rd4Var5.d;
                        int i23 = size3;
                        TLRPC.InputPeer j4 = od4.j(i17, j3, rd4Var5.b, rd4Var5.k, rd4Var5.l);
                        if (j4 == null) {
                            od4.e.postRunnable(new ld4(wfVar, (byte) 1), 0L);
                        } else {
                            if (rd4Var5.g.equals("feed.likePost") || rd4Var5.g.equals("feed.dislikePost")) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j4;
                                tL_feed_likePost.peer = j4;
                                tL_feed_dislikePost.msg_id = i22;
                                tL_feed_likePost.msg_id = i22;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (rd4Var5.g.equals("feed.likePost")) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i};
                                int i24 = i17;
                                bm.f3(new md7((Object) md4Var, (Object) iArr, i24, (Object) tL_messages_reportFeedEvents, (Object) wfVar, (byte) 14));
                                jd4Var = new jd4((byte) 1, i24, iArr);
                                od4.e.postRunnable(new av6((Object) td4Var, i16, (Object) jd4Var, (Object) arrayList11, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j4;
                            tL_inputFeedEvent.msg_id = i22;
                            tL_inputFeedEvent.action = rd4Var5.g;
                            tL_inputFeedEvent.surface = rd4Var5.e;
                            tL_inputFeedEvent.flags = 96;
                            if (pd4Var != null) {
                                String str4 = pd4Var.c;
                                int i25 = str4 != null ? 4 : i;
                                Long l = pd4Var.a;
                                tL_inputFeedEvent.flags = 96 | i25 | (l != null ? 3 : i);
                                if (l != null) {
                                    rd4Var = rd4Var5;
                                    j = l.longValue();
                                } else {
                                    rd4Var = rd4Var5;
                                    j = 0;
                                }
                                tL_inputFeedEvent.recommendation_id = j;
                                tL_inputFeedEvent.recommendation_rank = pd4Var.b;
                                tL_inputFeedEvent.recommendation_role = str4;
                                rd4Var5 = rd4Var;
                            }
                            String str5 = rd4Var5.h;
                            if (str5 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str5;
                            }
                            Integer num2 = rd4Var5.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = rd4Var5.j;
                            tL_inputFeedEvent.random_id = rd4Var5.c;
                            tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                            i2 = i;
                            size3 = i23;
                            i19 = i20;
                        }
                    }
                    i = i2;
                    tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                    int[] iArr2 = {i};
                    int i242 = i17;
                    bm.f3(new md7((Object) md4Var, (Object) iArr2, i242, (Object) tL_messages_reportFeedEvents, (Object) wfVar, (byte) 14));
                    jd4Var = new jd4((byte) 1, i242, iArr2);
                    od4.e.postRunnable(new av6((Object) td4Var, i16, (Object) jd4Var, (Object) arrayList11, (byte) 23), 60000L);
                    return;
                }
                od4.e.postRunnable(new ld4(wfVar, false ? 1 : 0), 0L);
                jd4Var = null;
                od4.e.postRunnable(new av6((Object) td4Var, i16, (Object) jd4Var, (Object) arrayList11, (byte) 23), 60000L);
                return;
            case 21:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 22:
                tf4 tf4Var = (tf4) this.b;
                tf4Var.c();
                try {
                    tf4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    tf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            case 23:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList12 = nwb.F;
                int size4 = arrayList12.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    TLRPC.TL_theme tL_theme2 = ((mwb) arrayList12.get(i26)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        nwb.y1(true, false);
                        return;
                    }
                }
                return;
            case 24:
                ch4 ch4Var = (ch4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ch4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 25:
                ((vh4) this.b).j0(true);
                return;
            case 26:
                ((th4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 27:
                rj4 rj4Var = (rj4) ((qj4) this.b).g;
                ArrayList arrayList13 = rj4Var.h;
                if (njc.h(njc.t0).p()) {
                    return;
                }
                int i27 = 0;
                while (i27 < arrayList13.size()) {
                    if (((nj4) arrayList13.get(i27)).e && i27 != 0) {
                        a40 a40Var = rj4Var.J;
                        rj4 rj4Var2 = (rj4) a40Var.e;
                        ArrayList arrayList14 = rj4Var2.h;
                        SparseIntArray sparseIntArray2 = rj4Var2.m0;
                        int size5 = arrayList14.size();
                        if (i27 >= 0 && i27 < size5) {
                            ArrayList T0 = xi7.s1(njc.t0).T0();
                            int i28 = sparseIntArray2.get(i27);
                            int i29 = ((nj4) arrayList14.get(i27)).a;
                            for (int i30 = i27 - 1; i30 >= 0; i30--) {
                                sparseIntArray2.put(i30 + 1, sparseIntArray2.get(i30));
                            }
                            di7 di7Var = (di7) T0.remove(i27);
                            di7Var.f = 0;
                            T0.add(0, di7Var);
                            sparseIntArray2.put(0, i28);
                            arrayList14.add(0, (nj4) arrayList14.remove(i27));
                            ((nj4) arrayList14.get(0)).a = i29;
                            for (int i31 = 0; i31 <= i27; i31++) {
                                ((nj4) arrayList14.get(i31)).a = i31;
                                ((di7) T0.get(i31)).f = i31;
                            }
                            int i32 = 0;
                            while (i32 <= i27) {
                                if (rj4Var2.L == i32) {
                                    int i33 = i32 == i27 ? 0 : i32 + 1;
                                    rj4Var2.M = i33;
                                    rj4Var2.L = i33;
                                }
                                if (rj4Var2.s0 == i32) {
                                    int i34 = i32 == i27 ? 0 : i32 + 1;
                                    rj4Var2.t0 = i34;
                                    rj4Var2.s0 = i34;
                                }
                                i32++;
                            }
                            a40Var.j(i27, 0);
                            rj4Var2.K.z(((nj4) arrayList14.get(i27)).a, i29);
                            rj4Var2.o();
                            rj4Var2.E = true;
                            rj4Var2.G.setItemAnimator(rj4Var2.u0);
                        }
                        rj4Var.G.z0(0);
                        rj4Var.g();
                        return;
                    }
                    i27++;
                }
                return;
            case 28:
                kk4 kk4Var = (kk4) this.b;
                bm.r(kk4Var.o0);
                kk4Var.a.a(false, true);
                return;
            default:
                kk4 kk4Var2 = ((yj4) this.b).a;
                kk4Var2.h(kk4Var2.F, kk4Var2.G, kk4Var2.I, kk4Var2.H, kk4Var2.E, kk4Var2.K, kk4Var2.x, false);
                return;
        }
    }

    public /* synthetic */ ux3(l94 l94Var, no8 no8Var) {
        this.a = (byte) 14;
        this.b = no8Var;
    }

    public /* synthetic */ ux3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
