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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g24(nd4 nd4Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 13;
        this.b = nd4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        g24 g24Var;
        Object obj;
        int i;
        int i2;
        si4 si4Var;
        w9d w9dVar;
        ArrayList arrayList;
        ii4 ii4Var;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                i24 i24Var = ((h24) this.b).a;
                i24Var.q1.setVisibility(4);
                i24Var.p1.setVisibility(4);
                ImageView imageView = i24Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 1:
                t24 t24Var = (t24) this.b;
                ArrayList arrayList2 = t24Var.y;
                ArrayList arrayList3 = t24Var.x;
                if (t24Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = t24Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = t24Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new l2c();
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
                        pbd pbdVar = new pbd();
                        long j = t24Var.N;
                        if (j != 0) {
                            pbdVar.top_msg_id = (int) j;
                            pbdVar.flags |= 1;
                        }
                        pbdVar.action = tL_sendMessageEmojiInteraction;
                        pbdVar.peer = kq7.w1(t24Var.b).n1(t24Var.M);
                        ConnectionsManager.getInstance(t24Var.b).sendRequest(pbdVar, null);
                        t24Var.r = 0;
                        t24Var.w = null;
                        t24Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                    } catch (JSONException e) {
                        t24Var.r = 0;
                        g24Var = null;
                        t24Var.w = null;
                        t24Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                        mk4.g(e, true);
                    }
                }
                g24Var = null;
                t24Var.H = g24Var;
                return;
            case 2:
                id8 id8Var = (id8) this.b;
                q51.e();
                w19 w19Var = new w19((e) new hx0(id8Var), 14, false);
                w19Var.setOnDismissListener(new h5((byte) 6));
                w19Var.show();
                return;
            case 3:
                ((f34) this.b).F();
                return;
            case 4:
                m34 m34Var = (m34) this.b;
                ArrayList arrayList4 = m34Var.w;
                ArrayList arrayList5 = m34Var.s;
                n34 n34Var = m34Var.R;
                y34 y34Var = n34Var.s;
                int i5 = y34.B1;
                q57 e0 = q57.e0(y34Var.a);
                String str = m34Var.L;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (n34Var.a == 1 && p24.d(m34Var.L)) {
                        k8d k8dVar = new k8d();
                        k8dVar.emoticon = m34Var.L;
                        k8dVar.hash = 0L;
                        ConnectionsManager.getInstance(y34Var.a).sendRequest(k8dVar, new l34(m34Var, str, (byte) 0));
                        return;
                    }
                    String[] H0 = an.H0();
                    String[] strArr = m34Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        q57.e0(y34Var.a).P(H0, false);
                    }
                    m34Var.N = H0;
                    e0.Y(H0, m34Var.L, false, new wy2((Object) m34Var, (Object) str, (Object) e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList k0 = e0.k0(7, false);
                m34Var.y = 0;
                arrayList5.clear();
                arrayList4.clear();
                m34Var.H.clear();
                m34Var.n.clear();
                m34Var.y++;
                arrayList5.add(null);
                arrayList4.add(0L);
                arrayList5.addAll(k0);
                m34Var.y = k0.size() + m34Var.y;
                m34Var.M = m34Var.L;
                m34Var.f();
                c34 c34Var = n34Var.b;
                int i6 = c34.r3;
                c34Var.I1(0, 0);
                n34Var.f.c(false);
                n34Var.e.n(false);
                return;
            case 5:
                r34 r34Var = (r34) ((d7) this.b).b;
                if (r34Var.n) {
                    return;
                }
                r34Var.r.setVisibility(8);
                return;
            case 6:
                v34 v34Var = (v34) ((u34) this.b).b;
                ArrayList arrayList6 = v34Var.o;
                if (arrayList6.isEmpty()) {
                    return;
                }
                v34Var.l.f(true, 0.0f);
                int i7 = v34Var.k + 1;
                v34Var.k = i7;
                if (i7 > arrayList6.size() - 1) {
                    v34Var.k = 0;
                }
                el9 el9Var = v34Var.j;
                el9Var.e((jm9) arrayList6.get(v34Var.k));
                v34Var.j = v34Var.i;
                v34Var.i = el9Var;
                v34Var.p.invalidate();
                return;
            case 7:
                ((e54) this.b).a(true, true);
                return;
            case 8:
                j74 j74Var = (j74) this.b;
                if (j74Var.e0.getEmojiView() != null) {
                    j94 emojiView = j74Var.e0.getEmojiView();
                    if (emojiView.j0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.V.s;
                        char[] cArr = i44.a;
                        int i8 = sparseIntArray.get(8);
                        if (i8 > 0) {
                            emojiView.T.I0();
                            emojiView.U(i8);
                            emojiView.D(i8, an.M(-9.0f));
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
                i84 i84Var = (i84) this.b;
                j84 j84Var = i84Var.a;
                if (j84Var.J.c0.J) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                j84Var.J.c0.d(true);
                j84Var.F(new e34(i84Var, arrayList7, (byte) 5), arrayList7, true);
                return;
            case 10:
                b84 b84Var = (b84) this.b;
                b84Var.x.f = true;
                b84Var.a(true);
                return;
            case 11:
                an.U3(((x84) this.b).h, true, true);
                return;
            case 12:
                td4 td4Var = (td4) this.b;
                t35 t35Var = td4Var.C;
                Context context = td4Var.e;
                String str2 = ghe.a;
                int generateAudioSessionId = z20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                t35Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((a1c) t35Var.c).a.getLooper()) {
                    obj = t35Var.e;
                } else {
                    i4h.q(myLooper == ((a1c) t35Var.b).a.getLooper());
                    obj = t35Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    t35Var.f = valueOf;
                    qg0 qg0Var = new qg0(t35Var, valueOf, (byte) 0);
                    a1c a1cVar = (a1c) t35Var.c;
                    if (a1cVar.a.getLooper().getThread().isAlive()) {
                        a1cVar.f(qg0Var);
                    }
                    a1c a1cVar2 = td4Var.l.h;
                    z0c b = a1cVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = a1cVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 13:
                td4 td4Var2 = ((nd4) this.b).a;
                td4Var2.t1(null);
                td4Var2.g1(0, 0);
                return;
            case 14:
                ix8 ix8Var = (ix8) this.b;
                try {
                    synchronized (ix8Var) {
                    }
                    try {
                        ix8Var.a.d(ix8Var.c, ix8Var.d);
                        ix8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        ix8Var.a(true);
                        throw th;
                    }
                } catch (cd4 e2) {
                    rmf.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    zwd.j(e2);
                    return;
                }
            case 15:
                new y9b(((zp5) this.b).getContext()).show();
                return;
            case 16:
                lf4 lf4Var = (lf4) this.b;
                ((fke) lf4Var.a).f(new jf4(lf4Var, (byte) 5), true);
                return;
            case 17:
                int i9 = 0;
                yf4 yf4Var = (yf4) this.b;
                LongSparseArray longSparseArray = yf4Var.c;
                while (longSparseArray.size() > 0) {
                    int i10 = i9;
                    long keyAt = longSparseArray.keyAt(i10);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i10);
                    longSparseArray.removeAt(i10);
                    ArrayList arrayList8 = new ArrayList(hashMap.keySet());
                    yf4Var.d.addAll(arrayList8);
                    b9e b9eVar = new b9e((Object) yf4Var, keyAt, (Object) arrayList8, (Object) hashMap, (byte) 4);
                    if (arrayList8.isEmpty()) {
                        b9eVar.a(new ArrayList());
                    } else {
                        at7 b0 = at7.b0(yf4Var.a);
                        b0.a.b(new p33(b0, arrayList8, b9eVar, (byte) 22));
                    }
                    i9 = 0;
                }
                longSparseArray.clear();
                return;
            case 18:
                fi4 fi4Var = (fi4) this.b;
                fi4Var.a(fi4Var.O);
                return;
            case 19:
                ((gi4) this.b).b();
                return;
            case 20:
                ((mi4) this.b).a();
                return;
            case 21:
                si4 si4Var2 = (si4) this.b;
                HashMap hashMap2 = si4Var2.c;
                li4 li4Var = si4Var2.a;
                String str3 = li4Var.a;
                ArrayList arrayList9 = si4Var2.b;
                si4Var2.h = false;
                si4Var2.g = false;
                if (si4Var2.f) {
                    return;
                }
                si4Var2.c();
                int i11 = mfe.w0;
                for (int i12 = 0; i12 < 4; i12++) {
                    if (str3.equals(ni4.i(i12))) {
                        i11 = i12;
                    }
                }
                int g = ni4.g(i11);
                int size = arrayList9.size();
                Iterator it = arrayList9.iterator();
                while (it.hasNext()) {
                    qi4 qi4Var = (qi4) it.next();
                    int i13 = g - qi4Var.j;
                    Integer num = qi4Var.i;
                    if (i13 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        qi4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(qi4Var.c));
                    }
                }
                if (arrayList9.size() < size) {
                    si4Var2.d();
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
                    qi4 qi4Var2 = (qi4) obj2;
                    (hashMap2.containsKey(Long.valueOf(qi4Var2.c)) ? arrayList11 : arrayList10).add(qi4Var2);
                    i14 = i15;
                }
                arrayList9.clear();
                arrayList9.addAll(arrayList10);
                arrayList9.addAll(arrayList11);
                int min = arrayList10.isEmpty() ? 1 : Math.min(si4Var2.j, arrayList10.size());
                for (int i16 = 0; i16 < min; i16++) {
                    qi4 qi4Var3 = (qi4) arrayList9.get(i16);
                    if (qi4Var3.g.equals("feed.likePost") || qi4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i16);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList9.subList(0, min));
                si4Var2.f = true;
                int i17 = si4Var2.k + 1;
                si4Var2.k = i17;
                wg wgVar = new wg((Object) si4Var2, i17, (Object) arrayList12, (byte) 5);
                int i18 = -1;
                for (int i19 = 0; i19 < 4; i19++) {
                    if (str3.equals(ni4.i(i19))) {
                        i18 = i19;
                    }
                }
                if (i18 >= 0) {
                    w9d w9dVar2 = new w9d();
                    w9dVar2.events = new ArrayList<>();
                    int size3 = arrayList12.size();
                    int i20 = 0;
                    while (i20 < size3) {
                        Object obj3 = arrayList12.get(i20);
                        int i21 = i20 + 1;
                        qi4 qi4Var4 = (qi4) obj3;
                        int i22 = i3;
                        long j2 = qi4Var4.a;
                        oi4 oi4Var = qi4Var4.f;
                        i2 = i22;
                        int i23 = qi4Var4.d;
                        si4Var = si4Var2;
                        int i24 = size3;
                        i = i17;
                        TLRPC.InputPeer j3 = ni4.j(i18, j2, qi4Var4.b, qi4Var4.k, qi4Var4.l);
                        if (j3 == null) {
                            ni4.e.postRunnable(new ki4(wgVar, (byte) 1), 0L);
                            arrayList = arrayList12;
                        } else {
                            if (qi4Var4.g.equals("feed.likePost") || qi4Var4.g.equals("feed.dislikePost")) {
                                f2d f2dVar = new f2d();
                                z1d z1dVar = new z1d();
                                z1dVar.peer = j3;
                                f2dVar.peer = j3;
                                z1dVar.msg_id = i23;
                                f2dVar.msg_id = i23;
                                w9dVar = z1dVar;
                                if (qi4Var4.g.equals("feed.likePost")) {
                                    w9dVar = f2dVar;
                                }
                                int[] iArr = {i2};
                                og ogVar = new og((Object) li4Var, (Object) iArr, i18, (Object) w9dVar, (Object) wgVar, (Object) arrayList12, (byte) 6);
                                arrayList = arrayList12;
                                an.h3(ogVar);
                                ii4Var = new ii4((byte) 1, i18, iArr);
                                ni4.e.postRunnable(new n27((Object) si4Var, i, (Object) ii4Var, (Object) arrayList, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j3;
                            tL_inputFeedEvent.msg_id = i23;
                            tL_inputFeedEvent.action = qi4Var4.g;
                            tL_inputFeedEvent.surface = qi4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (oi4Var != null) {
                                String str4 = oi4Var.c;
                                int i25 = str4 != null ? 4 : i2;
                                Long l = oi4Var.a;
                                tL_inputFeedEvent.flags = 96 | i25 | (l != null ? 3 : i2);
                                tL_inputFeedEvent.recommendation_id = l != null ? l.longValue() : 0L;
                                tL_inputFeedEvent.recommendation_rank = oi4Var.b;
                                tL_inputFeedEvent.recommendation_role = str4;
                            }
                            String str5 = qi4Var4.h;
                            if (str5 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str5;
                            }
                            Integer num2 = qi4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = qi4Var4.j;
                            tL_inputFeedEvent.random_id = qi4Var4.c;
                            w9dVar2.events.add(tL_inputFeedEvent);
                            si4Var2 = si4Var;
                            i3 = i2;
                            size3 = i24;
                            i20 = i21;
                            i17 = i;
                        }
                    }
                    i = i17;
                    i2 = i3;
                    si4Var = si4Var2;
                    w9dVar = w9dVar2;
                    int[] iArr2 = {i2};
                    og ogVar2 = new og((Object) li4Var, (Object) iArr2, i18, (Object) w9dVar, (Object) wgVar, (Object) arrayList12, (byte) 6);
                    arrayList = arrayList12;
                    an.h3(ogVar2);
                    ii4Var = new ii4((byte) 1, i18, iArr2);
                    ni4.e.postRunnable(new n27((Object) si4Var, i, (Object) ii4Var, (Object) arrayList, (byte) 23), 60000L);
                    return;
                }
                ni4.e.postRunnable(new ki4(wgVar, false ? 1 : 0), 0L);
                i = i17;
                arrayList = arrayList12;
                si4Var = si4Var2;
                ii4Var = null;
                ni4.e.postRunnable(new n27((Object) si4Var, i, (Object) ii4Var, (Object) arrayList, (byte) 23), 60000L);
                return;
            case 22:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 23:
                uk4 uk4Var = (uk4) this.b;
                uk4Var.c();
                try {
                    uk4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    uk4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
            case 24:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList13 = ord.F;
                int size4 = arrayList13.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    TLRPC.TL_theme tL_theme2 = ((nrd) arrayList13.get(i26)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        ord.x1(true, false);
                        return;
                    }
                }
                return;
            case 25:
                dm4 dm4Var = (dm4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) dm4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 26:
                ((wm4) this.b).r0(true);
                return;
            case 27:
                ((um4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 28:
                so4 so4Var = (so4) ((ro4) this.b).g;
                ArrayList arrayList14 = so4Var.h;
                if (mfe.h(mfe.w0).p()) {
                    return;
                }
                int i27 = 0;
                while (i27 < arrayList14.size()) {
                    if (((oo4) arrayList14.get(i27)).e && i27 != 0) {
                        ma2 ma2Var = so4Var.M;
                        so4 so4Var2 = (so4) ma2Var.e;
                        ArrayList arrayList15 = so4Var2.h;
                        SparseIntArray sparseIntArray2 = so4Var2.p0;
                        int size5 = arrayList15.size();
                        if (i27 >= 0 && i27 < size5) {
                            ArrayList V0 = kq7.w1(mfe.w0).V0();
                            int i28 = sparseIntArray2.get(i27);
                            int i29 = ((oo4) arrayList15.get(i27)).a;
                            for (int i30 = i27 - 1; i30 >= 0; i30--) {
                                sparseIntArray2.put(i30 + 1, sparseIntArray2.get(i30));
                            }
                            qp7 qp7Var = (qp7) V0.remove(i27);
                            qp7Var.f = 0;
                            V0.add(0, qp7Var);
                            sparseIntArray2.put(0, i28);
                            arrayList15.add(0, (oo4) arrayList15.remove(i27));
                            ((oo4) arrayList15.get(0)).a = i29;
                            for (int i31 = 0; i31 <= i27; i31++) {
                                ((oo4) arrayList15.get(i31)).a = i31;
                                ((qp7) V0.get(i31)).f = i31;
                            }
                            int i32 = 0;
                            while (i32 <= i27) {
                                if (so4Var2.O == i32) {
                                    int i33 = i32 == i27 ? 0 : i32 + 1;
                                    so4Var2.P = i33;
                                    so4Var2.O = i33;
                                }
                                if (so4Var2.v0 == i32) {
                                    int i34 = i32 == i27 ? 0 : i32 + 1;
                                    so4Var2.w0 = i34;
                                    so4Var2.v0 = i34;
                                }
                                i32++;
                            }
                            ma2Var.j(i27, 0);
                            so4Var2.N.q(((oo4) arrayList15.get(i27)).a, i29);
                            so4Var2.o();
                            so4Var2.H = true;
                            so4Var2.J.setItemAnimator(so4Var2.x0);
                        }
                        so4Var.J.B0(0);
                        so4Var.g();
                        return;
                    }
                    i27++;
                }
                return;
            default:
                op4 op4Var = (op4) this.b;
                an.r(op4Var.r0);
                op4Var.a.a(false, true);
                return;
        }
    }

    public /* synthetic */ g24(de4 de4Var, ix8 ix8Var) {
        this.a = (byte) 14;
        this.b = ix8Var;
    }

    public /* synthetic */ g24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
