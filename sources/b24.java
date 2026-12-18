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
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b24(pc4 pc4Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 10;
        this.b = pc4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        int i2;
        vh4 vh4Var;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        lh4 lh4Var;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((c24) this.b).F();
                return;
            case 1:
                j24 j24Var = (j24) this.b;
                ArrayList arrayList = j24Var.w;
                ArrayList arrayList2 = j24Var.s;
                k24 k24Var = j24Var.R;
                v24 v24Var = k24Var.s;
                int i4 = v24.B1;
                l47 d0 = l47.d0(v24Var.a);
                String str = j24Var.L;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (k24Var.a == 1 && m14.d(j24Var.L)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = j24Var.L;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(v24Var.a).sendRequest(tL_messages_getStickers, new i24(j24Var, str, (byte) 0));
                        return;
                    }
                    String[] G0 = cm.G0();
                    String[] strArr = j24Var.N;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        l47.d0(v24Var.a).O(G0, false);
                    }
                    j24Var.N = G0;
                    d0.X(G0, j24Var.L, false, new by2((Object) j24Var, (Object) str, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                j24Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                j24Var.H.clear();
                j24Var.n.clear();
                j24Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                j24Var.y = j0.size() + j24Var.y;
                j24Var.M = j24Var.L;
                j24Var.f();
                z14 z14Var = k24Var.b;
                int i5 = z14.s3;
                z14Var.G1(0, 0);
                k24Var.f.c(false);
                k24Var.e.n(false);
                return;
            case 2:
                o24 o24Var = (o24) ((d7) this.b).b;
                if (o24Var.n) {
                    return;
                }
                o24Var.r.setVisibility(8);
                return;
            case 3:
                s24 s24Var = (s24) ((r24) this.b).b;
                ArrayList arrayList3 = s24Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                s24Var.l.e(true, 0.0f);
                int i6 = s24Var.k + 1;
                s24Var.k = i6;
                if (i6 > arrayList3.size() - 1) {
                    s24Var.k = 0;
                }
                qj9 qj9Var = s24Var.j;
                qj9Var.e((vk9) arrayList3.get(s24Var.k));
                s24Var.j = s24Var.i;
                s24Var.i = qj9Var;
                s24Var.p.invalidate();
                return;
            case 4:
                ((d44) this.b).a(true, true);
                return;
            case 5:
                i64 i64Var = (i64) this.b;
                if (i64Var.d0.getEmojiView() != null) {
                    i84 emojiView = i64Var.d0.getEmojiView();
                    if (emojiView.j0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.V.s;
                        char[] cArr = f34.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.T.I0();
                            emojiView.U(i7);
                            emojiView.D(i7, cm.M(-9.0f));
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
                h74 h74Var = (h74) this.b;
                i74 i74Var = h74Var.a;
                if (h74Var.a()) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                i74Var.J.c0.d(true);
                i74Var.F(new s34(h74Var, arrayList4, (byte) 4), arrayList4, true);
                return;
            case 7:
                a74 a74Var = (a74) this.b;
                a74Var.x.f = true;
                a74Var.a(true);
                return;
            case 8:
                cm.S3(((w74) this.b).h, true, true);
                return;
            case 9:
                vc4 vc4Var = (vc4) this.b;
                u25 u25Var = vc4Var.C;
                Context context = vc4Var.e;
                String str2 = ovc.a;
                int generateAudioSessionId = a20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                u25Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((fzb) u25Var.c).a.getLooper()) {
                    obj = u25Var.e;
                } else {
                    nif.q(myLooper == ((fzb) u25Var.b).a.getLooper());
                    obj = u25Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    u25Var.f = valueOf;
                    tf0 tf0Var = new tf0(u25Var, valueOf, (byte) 0);
                    fzb fzbVar = (fzb) u25Var.c;
                    if (fzbVar.a.getLooper().getThread().isAlive()) {
                        fzbVar.f(tf0Var);
                    }
                    fzb fzbVar2 = vc4Var.l.h;
                    ezb b = fzbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = fzbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 10:
                vc4 vc4Var2 = ((pc4) this.b).a;
                vc4Var2.t1(null);
                vc4Var2.g1(0, 0);
                return;
            case 11:
                aw8 aw8Var = (aw8) this.b;
                try {
                    synchronized (aw8Var) {
                    }
                    try {
                        aw8Var.a.d(aw8Var.c, aw8Var.d);
                        aw8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        aw8Var.a(true);
                        throw th;
                    }
                } catch (dc4 e) {
                    v0e.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    nhc.n(e);
                    return;
                }
            case 12:
                new j8b(((pd4) this.b).getContext()).show();
                return;
            case 13:
                oe4 oe4Var = (oe4) this.b;
                ((pyc) oe4Var.a).f(new me4(oe4Var, (byte) 5), true);
                return;
            case 14:
                int i8 = 0;
                bf4 bf4Var = (bf4) this.b;
                LongSparseArray longSparseArray = bf4Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    bf4Var.d.addAll(arrayList5);
                    rnc rncVar = new rnc((Object) bf4Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        rncVar.a(new ArrayList());
                    } else {
                        sr7 a0 = sr7.a0(bf4Var.a);
                        a0.a.b(new l43(a0, arrayList5, rncVar, (byte) 21));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ih4 ih4Var = (ih4) this.b;
                ih4Var.a(ih4Var.O);
                return;
            case 16:
                ((jh4) this.b).b();
                return;
            case 17:
                ((ph4) this.b).a();
                return;
            case 18:
                vh4 vh4Var2 = (vh4) this.b;
                HashMap hashMap2 = vh4Var2.c;
                oh4 oh4Var = vh4Var2.a;
                String str3 = oh4Var.a;
                ArrayList arrayList6 = vh4Var2.b;
                vh4Var2.h = false;
                vh4Var2.g = false;
                if (vh4Var2.f) {
                    return;
                }
                vh4Var2.b();
                int i10 = ztc.w0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str3.equals(qh4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = qh4.g(i10);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    th4 th4Var = (th4) it.next();
                    int i12 = g - th4Var.j;
                    Integer num = th4Var.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        th4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(th4Var.c));
                    }
                }
                if (arrayList6.size() < size) {
                    vh4Var2.c();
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
                    th4 th4Var2 = (th4) obj2;
                    int i14 = size2;
                    (hashMap2.containsKey(Long.valueOf(th4Var2.c)) ? arrayList8 : arrayList7).add(th4Var2);
                    size2 = i14;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(vh4Var2.j, arrayList7.size());
                for (int i15 = 0; i15 < min; i15++) {
                    th4 th4Var3 = (th4) arrayList6.get(i15);
                    if (th4Var3.g.equals("feed.likePost") || th4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                vh4Var2.f = true;
                int i16 = vh4Var2.k + 1;
                vh4Var2.k = i16;
                xf xfVar = new xf((Object) vh4Var2, i16, (Object) arrayList9, (byte) 5);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str3.equals(qh4.i(i18))) {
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
                        th4 th4Var4 = (th4) obj3;
                        int i21 = i3;
                        long j = th4Var4.a;
                        rh4 rh4Var = th4Var4.f;
                        i2 = i21;
                        int i22 = th4Var4.d;
                        vh4Var = vh4Var2;
                        int i23 = size3;
                        i = i16;
                        TLRPC.InputPeer j2 = qh4.j(i17, j, th4Var4.b, th4Var4.k, th4Var4.l);
                        if (j2 == null) {
                            qh4.e.postRunnable(new nh4(xfVar, (byte) 1), 0L);
                        } else {
                            if (th4Var4.g.equals("feed.likePost") || th4Var4.g.equals("feed.dislikePost")) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j2;
                                tL_feed_likePost.peer = j2;
                                tL_feed_dislikePost.msg_id = i22;
                                tL_feed_likePost.msg_id = i22;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (th4Var4.g.equals("feed.likePost")) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i2};
                                cm.f3(new tj7((Object) oh4Var, (Object) iArr, i17, (Object) tL_messages_reportFeedEvents, (Object) xfVar, (byte) 14));
                                lh4Var = new lh4((byte) 1, i17, iArr);
                                qh4.e.postRunnable(new i17((Object) vh4Var, i, (Object) lh4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j2;
                            tL_inputFeedEvent.msg_id = i22;
                            tL_inputFeedEvent.action = th4Var4.g;
                            tL_inputFeedEvent.surface = th4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (rh4Var != null) {
                                String str4 = rh4Var.c;
                                int i24 = str4 != null ? 4 : i2;
                                Long l = rh4Var.a;
                                tL_inputFeedEvent.flags = 96 | i24 | (l != null ? 3 : i2);
                                tL_inputFeedEvent.recommendation_id = l != null ? l.longValue() : 0L;
                                tL_inputFeedEvent.recommendation_rank = rh4Var.b;
                                tL_inputFeedEvent.recommendation_role = str4;
                            }
                            String str5 = th4Var4.h;
                            if (str5 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str5;
                            }
                            Integer num2 = th4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = th4Var4.j;
                            tL_inputFeedEvent.random_id = th4Var4.c;
                            tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                            vh4Var2 = vh4Var;
                            i3 = i2;
                            size3 = i23;
                            i19 = i20;
                            i16 = i;
                        }
                    }
                    i = i16;
                    i2 = i3;
                    vh4Var = vh4Var2;
                    tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                    int[] iArr2 = {i2};
                    cm.f3(new tj7((Object) oh4Var, (Object) iArr2, i17, (Object) tL_messages_reportFeedEvents, (Object) xfVar, (byte) 14));
                    lh4Var = new lh4((byte) 1, i17, iArr2);
                    qh4.e.postRunnable(new i17((Object) vh4Var, i, (Object) lh4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                qh4.e.postRunnable(new nh4(xfVar, false ? 1 : 0), 0L);
                i = i16;
                vh4Var = vh4Var2;
                lh4Var = null;
                qh4.e.postRunnable(new i17((Object) vh4Var, i, (Object) lh4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 19:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 20:
                xj4 xj4Var = (xj4) this.b;
                xj4Var.c();
                try {
                    xj4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    xj4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList10 = j6c.F;
                int size4 = arrayList10.size();
                for (int i25 = 0; i25 < size4; i25++) {
                    TLRPC.TL_theme tL_theme2 = ((i6c) arrayList10.get(i25)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        j6c.w1(true, false);
                        return;
                    }
                }
                return;
            case 22:
                gl4 gl4Var = (gl4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) gl4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((zl4) this.b).q0(true);
                return;
            case 24:
                ((xl4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                wn4 wn4Var = (wn4) ((vn4) this.b).g;
                ArrayList arrayList11 = wn4Var.h;
                if (ztc.h(ztc.w0).p()) {
                    return;
                }
                int i26 = 0;
                while (i26 < arrayList11.size()) {
                    if (((sn4) arrayList11.get(i26)).e && i26 != 0) {
                        w92 w92Var = wn4Var.M;
                        wn4 wn4Var2 = (wn4) w92Var.e;
                        ArrayList arrayList12 = wn4Var2.h;
                        SparseIntArray sparseIntArray2 = wn4Var2.p0;
                        int size5 = arrayList12.size();
                        if (i26 >= 0 && i26 < size5) {
                            ArrayList T0 = ep7.s1(ztc.w0).T0();
                            int i27 = sparseIntArray2.get(i26);
                            int i28 = ((sn4) arrayList12.get(i26)).a;
                            for (int i29 = i26 - 1; i29 >= 0; i29--) {
                                sparseIntArray2.put(i29 + 1, sparseIntArray2.get(i29));
                            }
                            ko7 ko7Var = (ko7) T0.remove(i26);
                            ko7Var.f = 0;
                            T0.add(0, ko7Var);
                            sparseIntArray2.put(0, i27);
                            arrayList12.add(0, (sn4) arrayList12.remove(i26));
                            ((sn4) arrayList12.get(0)).a = i28;
                            for (int i30 = 0; i30 <= i26; i30++) {
                                ((sn4) arrayList12.get(i30)).a = i30;
                                ((ko7) T0.get(i30)).f = i30;
                            }
                            int i31 = 0;
                            while (i31 <= i26) {
                                if (wn4Var2.O == i31) {
                                    int i32 = i31 == i26 ? 0 : i31 + 1;
                                    wn4Var2.P = i32;
                                    wn4Var2.O = i32;
                                }
                                if (wn4Var2.v0 == i31) {
                                    int i33 = i31 == i26 ? 0 : i31 + 1;
                                    wn4Var2.w0 = i33;
                                    wn4Var2.v0 = i33;
                                }
                                i31++;
                            }
                            w92Var.j(i26, 0);
                            wn4Var2.N.l(((sn4) arrayList12.get(i26)).a, i28);
                            wn4Var2.o();
                            wn4Var2.H = true;
                            wn4Var2.J.setItemAnimator(wn4Var2.x0);
                        }
                        wn4Var.J.B0(0);
                        wn4Var.g();
                        return;
                    }
                    i26++;
                }
                return;
            case 26:
                po4 po4Var = (po4) this.b;
                cm.r(po4Var.r0);
                po4Var.a.a(false, true);
                return;
            case 27:
                po4 po4Var2 = ((do4) this.b).a;
                po4Var2.h(po4Var2.I, po4Var2.J, po4Var2.L, po4Var2.K, po4Var2.H, po4Var2.N, po4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((ev) this.b).k3).getMessagesController().q3();
                return;
            default:
                vo4 vo4Var = (vo4) this.b;
                vo4Var.s.a();
                vo4Var.n.invalidate();
                vo4Var.L.n0(true);
                return;
        }
    }

    public /* synthetic */ b24(fd4 fd4Var, aw8 aw8Var) {
        this.a = (byte) 11;
        this.b = aw8Var;
    }

    public /* synthetic */ b24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
