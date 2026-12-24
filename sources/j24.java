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
import org.telegram.tlgen.TLMethod_feed_dislikePost;
import org.telegram.tlgen.TLMethod_feed_likePost;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_messages_reportFeedEvents;
import org.telegram.tlgen.TLMethod_messages_setTyping;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j24(ud4 ud4Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 14;
        this.b = ud4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        j24 j24Var;
        Object obj;
        int i;
        int i2;
        zi4 zi4Var;
        TLMethod_messages_reportFeedEvents tLMethod_messages_reportFeedEvents;
        ArrayList arrayList;
        pi4 pi4Var;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                m31.u(((n24) ((rw) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 1:
                n24 n24Var = ((m24) this.b).a;
                n24Var.q1.setVisibility(4);
                n24Var.p1.setVisibility(4);
                ImageView imageView = n24Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 2:
                y24 y24Var = (y24) this.b;
                ArrayList arrayList2 = y24Var.y;
                ArrayList arrayList3 = y24Var.x;
                if (y24Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = y24Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = y24Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList2.get(i4)).intValue() + 1);
                            jSONObject2.put("t", ((Long) arrayList3.get(i4)).longValue() / 1000.0f);
                            jSONArray.put(i4, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLMethod_messages_setTyping tLMethod_messages_setTyping = new TLMethod_messages_setTyping();
                        long j = y24Var.N;
                        if (j != 0) {
                            tLMethod_messages_setTyping.top_msg_id = (int) j;
                            tLMethod_messages_setTyping.flags |= 1;
                        }
                        tLMethod_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tLMethod_messages_setTyping.peer = pq7.v1(y24Var.b).m1(y24Var.M);
                        ConnectionsManager.getInstance(y24Var.b).sendRequest(tLMethod_messages_setTyping, null);
                        y24Var.r = 0;
                        y24Var.w = null;
                        y24Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                    } catch (JSONException e) {
                        y24Var.r = 0;
                        j24Var = null;
                        y24Var.w = null;
                        y24Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                        tk4.g(e, true);
                    }
                }
                j24Var = null;
                y24Var.H = j24Var;
                return;
            case 3:
                nd8 nd8Var = (nd8) this.b;
                w51.e();
                z19 z19Var = new z19((e) new mx0(nd8Var), 14, false);
                z19Var.setOnDismissListener(new h5((byte) 6));
                z19Var.show();
                return;
            case 4:
                ((k34) this.b).F();
                return;
            case 5:
                r34 r34Var = (r34) this.b;
                ArrayList arrayList4 = r34Var.w;
                ArrayList arrayList5 = r34Var.s;
                s34 s34Var = r34Var.R;
                d44 d44Var = s34Var.s;
                int i5 = d44.B1;
                x57 e0 = x57.e0(d44Var.a);
                String str = r34Var.L;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (s34Var.a == 1 && u24.d(r34Var.L)) {
                        TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
                        tLMethod_messages_getStickers.emoticon = r34Var.L;
                        tLMethod_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(d44Var.a).sendRequest(tLMethod_messages_getStickers, new q34(r34Var, str, (byte) 0));
                        return;
                    }
                    String[] H0 = cn.H0();
                    String[] strArr = r34Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        x57.e0(d44Var.a).P(H0, false);
                    }
                    r34Var.N = H0;
                    e0.Y(H0, r34Var.L, false, new ez2((Object) r34Var, (Object) str, (Object) e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList k0 = e0.k0(7, false);
                r34Var.y = 0;
                arrayList5.clear();
                arrayList4.clear();
                r34Var.H.clear();
                r34Var.n.clear();
                r34Var.y++;
                arrayList5.add(null);
                arrayList4.add(0L);
                arrayList5.addAll(k0);
                r34Var.y = k0.size() + r34Var.y;
                r34Var.M = r34Var.L;
                r34Var.f();
                h34 h34Var = s34Var.b;
                int i6 = h34.r3;
                h34Var.H1(0, 0);
                s34Var.f.c(false);
                s34Var.e.n(false);
                return;
            case 6:
                w34 w34Var = (w34) ((d7) this.b).b;
                if (w34Var.n) {
                    return;
                }
                w34Var.r.setVisibility(8);
                return;
            case 7:
                a44 a44Var = (a44) ((z34) this.b).b;
                ArrayList arrayList6 = a44Var.o;
                if (arrayList6.isEmpty()) {
                    return;
                }
                a44Var.l.f(true, 0.0f);
                int i7 = a44Var.k + 1;
                a44Var.k = i7;
                if (i7 > arrayList6.size() - 1) {
                    a44Var.k = 0;
                }
                kl9 kl9Var = a44Var.j;
                kl9Var.e((pm9) arrayList6.get(a44Var.k));
                a44Var.j = a44Var.i;
                a44Var.i = kl9Var;
                a44Var.p.invalidate();
                return;
            case 8:
                ((k54) this.b).a(true, true);
                return;
            case 9:
                p74 p74Var = (p74) this.b;
                if (p74Var.e0.getEmojiView() != null) {
                    p94 emojiView = p74Var.e0.getEmojiView();
                    if (emojiView.j0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.V.s;
                        char[] cArr = n44.a;
                        int i8 = sparseIntArray.get(8);
                        if (i8 > 0) {
                            emojiView.T.I0();
                            emojiView.U(i8);
                            emojiView.E(i8, cn.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 10:
                o84 o84Var = (o84) this.b;
                p84 p84Var = o84Var.a;
                if (p84Var.J.c0.J) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                p84Var.J.c0.d(true);
                p84Var.F(new j34(o84Var, arrayList7, (byte) 5), arrayList7, true);
                return;
            case 11:
                h84 h84Var = (h84) this.b;
                h84Var.x.f = true;
                h84Var.a(true);
                return;
            case 12:
                cn.T3(((d94) this.b).h, true, true);
                return;
            case 13:
                ae4 ae4Var = (ae4) this.b;
                y35 y35Var = ae4Var.C;
                Context context = ae4Var.e;
                String str2 = ayc.a;
                int generateAudioSessionId = b30.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                y35Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((h1c) y35Var.c).a.getLooper()) {
                    obj = y35Var.e;
                } else {
                    alf.q(myLooper == ((h1c) y35Var.b).a.getLooper());
                    obj = y35Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    y35Var.f = valueOf;
                    tg0 tg0Var = new tg0(y35Var, valueOf, (byte) 0);
                    h1c h1cVar = (h1c) y35Var.c;
                    if (h1cVar.a.getLooper().getThread().isAlive()) {
                        h1cVar.f(tg0Var);
                    }
                    h1c h1cVar2 = ae4Var.l.h;
                    g1c b = h1cVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = h1cVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 14:
                ae4 ae4Var2 = ((ud4) this.b).a;
                ae4Var2.t1(null);
                ae4Var2.g1(0, 0);
                return;
            case 15:
                nx8 nx8Var = (nx8) this.b;
                try {
                    synchronized (nx8Var) {
                    }
                    try {
                        nx8Var.a.d(nx8Var.c, nx8Var.d);
                        nx8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        nx8Var.a(true);
                        throw th;
                    }
                } catch (jd4 e2) {
                    j3e.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    w5c.m(e2);
                    return;
                }
            case 16:
                new fab(((iq5) this.b).getContext()).show();
                return;
            case 17:
                sf4 sf4Var = (sf4) this.b;
                ((a1d) sf4Var.a).f(new qf4(sf4Var, (byte) 5), true);
                return;
            case 18:
                int i9 = 0;
                fg4 fg4Var = (fg4) this.b;
                LongSparseArray longSparseArray = fg4Var.c;
                while (longSparseArray.size() > 0) {
                    int i10 = i9;
                    long keyAt = longSparseArray.keyAt(i10);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i10);
                    longSparseArray.removeAt(i10);
                    ArrayList arrayList8 = new ArrayList(hashMap.keySet());
                    fg4Var.d.addAll(arrayList8);
                    xpc xpcVar = new xpc((Object) fg4Var, keyAt, (Object) arrayList8, (Object) hashMap, (byte) 4);
                    if (arrayList8.isEmpty()) {
                        xpcVar.a(new ArrayList());
                    } else {
                        et7 a0 = et7.a0(fg4Var.a);
                        a0.a.b(new x33(a0, arrayList8, xpcVar, (byte) 22));
                    }
                    i9 = 0;
                }
                longSparseArray.clear();
                return;
            case 19:
                mi4 mi4Var = (mi4) this.b;
                mi4Var.a(mi4Var.O);
                return;
            case 20:
                ((ni4) this.b).b();
                return;
            case 21:
                ((ti4) this.b).a();
                return;
            case 22:
                zi4 zi4Var2 = (zi4) this.b;
                HashMap hashMap2 = zi4Var2.c;
                si4 si4Var = zi4Var2.a;
                String str3 = si4Var.a;
                ArrayList arrayList9 = zi4Var2.b;
                zi4Var2.h = false;
                zi4Var2.g = false;
                if (zi4Var2.f) {
                    return;
                }
                zi4Var2.c();
                int i11 = hwc.w0;
                for (int i12 = 0; i12 < 4; i12++) {
                    if (str3.equals(ui4.i(i12))) {
                        i11 = i12;
                    }
                }
                int g = ui4.g(i11);
                int size = arrayList9.size();
                Iterator it = arrayList9.iterator();
                while (it.hasNext()) {
                    xi4 xi4Var = (xi4) it.next();
                    int i13 = g - xi4Var.j;
                    Integer num = xi4Var.i;
                    if (i13 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        xi4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(xi4Var.c));
                    }
                }
                if (arrayList9.size() < size) {
                    zi4Var2.d();
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                int size2 = arrayList9.size();
                int i14 = 0;
                while (i14 < size2) {
                    Object obj2 = arrayList9.get(i14);
                    int i15 = i14 + 1;
                    xi4 xi4Var2 = (xi4) obj2;
                    (hashMap2.containsKey(Long.valueOf(xi4Var2.c)) ? arrayList11 : arrayList10).add(xi4Var2);
                    i14 = i15;
                }
                arrayList9.clear();
                arrayList9.addAll(arrayList10);
                arrayList9.addAll(arrayList11);
                int min = arrayList10.isEmpty() ? 1 : Math.min(zi4Var2.j, arrayList10.size());
                for (int i16 = 0; i16 < min; i16++) {
                    xi4 xi4Var3 = (xi4) arrayList9.get(i16);
                    if (xi4Var3.g.equals("feed.likePost") || xi4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i16);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList9.subList(0, min));
                zi4Var2.f = true;
                int i17 = zi4Var2.k + 1;
                zi4Var2.k = i17;
                xg xgVar = new xg((Object) zi4Var2, i17, (Object) arrayList12, (byte) 5);
                int i18 = -1;
                for (int i19 = 0; i19 < 4; i19++) {
                    if (str3.equals(ui4.i(i19))) {
                        i18 = i19;
                    }
                }
                if (i18 >= 0) {
                    TLMethod_messages_reportFeedEvents tLMethod_messages_reportFeedEvents2 = new TLMethod_messages_reportFeedEvents();
                    int size3 = arrayList12.size();
                    int i20 = 0;
                    while (i20 < size3) {
                        Object obj3 = arrayList12.get(i20);
                        int i21 = i20 + 1;
                        xi4 xi4Var4 = (xi4) obj3;
                        int i22 = i3;
                        long j2 = xi4Var4.a;
                        vi4 vi4Var = xi4Var4.f;
                        i2 = i22;
                        int i23 = xi4Var4.d;
                        zi4Var = zi4Var2;
                        int i24 = size3;
                        i = i17;
                        TLRPC.InputPeer j3 = ui4.j(i18, j2, xi4Var4.b, xi4Var4.k, xi4Var4.l);
                        if (j3 == null) {
                            ui4.e.postRunnable(new ri4(xgVar, (byte) 1), 0L);
                            arrayList = arrayList12;
                        } else {
                            if (xi4Var4.g.equals("feed.likePost") || xi4Var4.g.equals("feed.dislikePost")) {
                                TLMethod_feed_likePost tLMethod_feed_likePost = new TLMethod_feed_likePost();
                                TLMethod_feed_dislikePost tLMethod_feed_dislikePost = new TLMethod_feed_dislikePost();
                                tLMethod_feed_dislikePost.peer = j3;
                                tLMethod_feed_likePost.peer = j3;
                                tLMethod_feed_dislikePost.msg_id = i23;
                                tLMethod_feed_likePost.msg_id = i23;
                                tLMethod_messages_reportFeedEvents = tLMethod_feed_dislikePost;
                                if (xi4Var4.g.equals("feed.likePost")) {
                                    tLMethod_messages_reportFeedEvents = tLMethod_feed_likePost;
                                }
                                int[] iArr = {i2};
                                pg pgVar = new pg((Object) si4Var, (Object) iArr, i18, (Object) tLMethod_messages_reportFeedEvents, (Object) xgVar, (Object) arrayList12, (byte) 6);
                                arrayList = arrayList12;
                                cn.g3(pgVar);
                                pi4Var = new pi4((byte) 1, i18, iArr);
                                ui4.e.postRunnable(new u27((Object) zi4Var, i, (Object) pi4Var, (Object) arrayList, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j3;
                            tL_inputFeedEvent.msg_id = i23;
                            tL_inputFeedEvent.action = xi4Var4.g;
                            tL_inputFeedEvent.surface = xi4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (vi4Var != null) {
                                String str4 = vi4Var.c;
                                int i25 = str4 != null ? 4 : i2;
                                Long l = vi4Var.a;
                                tL_inputFeedEvent.flags = 96 | i25 | (l != null ? 3 : i2);
                                tL_inputFeedEvent.recommendation_id = l != null ? l.longValue() : 0L;
                                tL_inputFeedEvent.recommendation_rank = vi4Var.b;
                                tL_inputFeedEvent.recommendation_role = str4;
                            }
                            String str5 = xi4Var4.h;
                            if (str5 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str5;
                            }
                            Integer num2 = xi4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = xi4Var4.j;
                            tL_inputFeedEvent.random_id = xi4Var4.c;
                            tLMethod_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                            zi4Var2 = zi4Var;
                            i3 = i2;
                            size3 = i24;
                            i20 = i21;
                            i17 = i;
                        }
                    }
                    i = i17;
                    i2 = i3;
                    zi4Var = zi4Var2;
                    tLMethod_messages_reportFeedEvents = tLMethod_messages_reportFeedEvents2;
                    int[] iArr2 = {i2};
                    pg pgVar2 = new pg((Object) si4Var, (Object) iArr2, i18, (Object) tLMethod_messages_reportFeedEvents, (Object) xgVar, (Object) arrayList12, (byte) 6);
                    arrayList = arrayList12;
                    cn.g3(pgVar2);
                    pi4Var = new pi4((byte) 1, i18, iArr2);
                    ui4.e.postRunnable(new u27((Object) zi4Var, i, (Object) pi4Var, (Object) arrayList, (byte) 23), 60000L);
                    return;
                }
                ui4.e.postRunnable(new ri4(xgVar, false ? 1 : 0), 0L);
                i = i17;
                arrayList = arrayList12;
                zi4Var = zi4Var2;
                pi4Var = null;
                ui4.e.postRunnable(new u27((Object) zi4Var, i, (Object) pi4Var, (Object) arrayList, (byte) 23), 60000L);
                return;
            case 23:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 24:
                bl4 bl4Var = (bl4) this.b;
                bl4Var.c();
                try {
                    bl4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    bl4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return;
                }
            case 25:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList13 = l8c.F;
                int size4 = arrayList13.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    TLRPC.TL_theme tL_theme2 = ((k8c) arrayList13.get(i26)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        l8c.x1(true, false);
                        return;
                    }
                }
                return;
            case 26:
                km4 km4Var = (km4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) km4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 27:
                ((dn4) this.b).q0(true);
                return;
            case 28:
                ((bn4) this.b).a.getBackground().setState(new int[0]);
                return;
            default:
                bp4 bp4Var = (bp4) ((ap4) this.b).g;
                ArrayList arrayList14 = bp4Var.h;
                if (hwc.h(hwc.w0).p()) {
                    return;
                }
                int i27 = 0;
                while (i27 < arrayList14.size()) {
                    if (((xo4) arrayList14.get(i27)).e && i27 != 0) {
                        ta2 ta2Var = bp4Var.M;
                        bp4 bp4Var2 = (bp4) ta2Var.e;
                        ArrayList arrayList15 = bp4Var2.h;
                        SparseIntArray sparseIntArray2 = bp4Var2.p0;
                        int size5 = arrayList15.size();
                        if (i27 >= 0 && i27 < size5) {
                            ArrayList U0 = pq7.v1(hwc.w0).U0();
                            int i28 = sparseIntArray2.get(i27);
                            int i29 = ((xo4) arrayList15.get(i27)).a;
                            for (int i30 = i27 - 1; i30 >= 0; i30--) {
                                sparseIntArray2.put(i30 + 1, sparseIntArray2.get(i30));
                            }
                            vp7 vp7Var = (vp7) U0.remove(i27);
                            vp7Var.f = 0;
                            U0.add(0, vp7Var);
                            sparseIntArray2.put(0, i28);
                            arrayList15.add(0, (xo4) arrayList15.remove(i27));
                            ((xo4) arrayList15.get(0)).a = i29;
                            for (int i31 = 0; i31 <= i27; i31++) {
                                ((xo4) arrayList15.get(i31)).a = i31;
                                ((vp7) U0.get(i31)).f = i31;
                            }
                            int i32 = 0;
                            while (i32 <= i27) {
                                if (bp4Var2.O == i32) {
                                    int i33 = i32 == i27 ? 0 : i32 + 1;
                                    bp4Var2.P = i33;
                                    bp4Var2.O = i33;
                                }
                                if (bp4Var2.v0 == i32) {
                                    int i34 = i32 == i27 ? 0 : i32 + 1;
                                    bp4Var2.w0 = i34;
                                    bp4Var2.v0 = i34;
                                }
                                i32++;
                            }
                            ta2Var.j(i27, 0);
                            bp4Var2.N.m(((xo4) arrayList15.get(i27)).a, i29);
                            bp4Var2.o();
                            bp4Var2.H = true;
                            bp4Var2.J.setItemAnimator(bp4Var2.x0);
                        }
                        bp4Var.J.B0(0);
                        bp4Var.g();
                        return;
                    }
                    i27++;
                }
                return;
        }
    }

    public /* synthetic */ j24(ke4 ke4Var, nx8 nx8Var) {
        this.a = (byte) 15;
        this.b = nx8Var;
    }

    public /* synthetic */ j24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
