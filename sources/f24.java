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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f24(md4 md4Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 13;
        this.b = md4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        f24 f24Var;
        Object obj;
        int i;
        int i2;
        ri4 ri4Var;
        m8d m8dVar;
        ArrayList arrayList;
        hi4 hi4Var;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                h24 h24Var = ((g24) this.b).a;
                h24Var.q1.setVisibility(4);
                h24Var.p1.setVisibility(4);
                ImageView imageView = h24Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 1:
                s24 s24Var = (s24) this.b;
                ArrayList arrayList2 = s24Var.y;
                ArrayList arrayList3 = s24Var.x;
                if (s24Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = s24Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = s24Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new e1c();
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
                        fad fadVar = new fad();
                        long j = s24Var.N;
                        if (j != 0) {
                            fadVar.top_msg_id = (int) j;
                            fadVar.flags |= 1;
                        }
                        fadVar.action = tL_sendMessageEmojiInteraction;
                        fadVar.peer = wp7.w1(s24Var.b).n1(s24Var.M);
                        ConnectionsManager.getInstance(s24Var.b).sendRequest(fadVar, null);
                        s24Var.r = 0;
                        s24Var.w = null;
                        s24Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                    } catch (JSONException e) {
                        s24Var.r = 0;
                        f24Var = null;
                        s24Var.w = null;
                        s24Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                        lk4.g(e, true);
                    }
                }
                f24Var = null;
                s24Var.H = f24Var;
                return;
            case 2:
                ic8 ic8Var = (ic8) this.b;
                p51.e();
                w09 w09Var = new w09((e) new hx0(ic8Var), 14, false);
                w09Var.setOnDismissListener(new h5((byte) 6));
                w09Var.show();
                return;
            case 3:
                ((e34) this.b).F();
                return;
            case 4:
                l34 l34Var = (l34) this.b;
                ArrayList arrayList4 = l34Var.w;
                ArrayList arrayList5 = l34Var.s;
                m34 m34Var = l34Var.R;
                x34 x34Var = m34Var.s;
                int i5 = x34.B1;
                c57 e0 = c57.e0(x34Var.a);
                String str = l34Var.L;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (m34Var.a == 1 && o24.d(l34Var.L)) {
                        a7d a7dVar = new a7d();
                        a7dVar.emoticon = l34Var.L;
                        a7dVar.hash = 0L;
                        ConnectionsManager.getInstance(x34Var.a).sendRequest(a7dVar, new k34(l34Var, str, (byte) 0));
                        return;
                    }
                    String[] H0 = an.H0();
                    String[] strArr = l34Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        c57.e0(x34Var.a).P(H0, false);
                    }
                    l34Var.N = H0;
                    e0.Y(H0, l34Var.L, false, new vy2((Object) l34Var, (Object) str, (Object) e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList k0 = e0.k0(7, false);
                l34Var.y = 0;
                arrayList5.clear();
                arrayList4.clear();
                l34Var.H.clear();
                l34Var.n.clear();
                l34Var.y++;
                arrayList5.add(null);
                arrayList4.add(0L);
                arrayList5.addAll(k0);
                l34Var.y = k0.size() + l34Var.y;
                l34Var.M = l34Var.L;
                l34Var.f();
                b34 b34Var = m34Var.b;
                int i6 = b34.r3;
                b34Var.I1(0, 0);
                m34Var.f.c(false);
                m34Var.e.n(false);
                return;
            case 5:
                q34 q34Var = (q34) ((d7) this.b).b;
                if (q34Var.n) {
                    return;
                }
                q34Var.r.setVisibility(8);
                return;
            case 6:
                u34 u34Var = (u34) ((t34) this.b).b;
                ArrayList arrayList6 = u34Var.o;
                if (arrayList6.isEmpty()) {
                    return;
                }
                u34Var.l.f(true, 0.0f);
                int i7 = u34Var.k + 1;
                u34Var.k = i7;
                if (i7 > arrayList6.size() - 1) {
                    u34Var.k = 0;
                }
                fk9 fk9Var = u34Var.j;
                fk9Var.e((kl9) arrayList6.get(u34Var.k));
                u34Var.j = u34Var.i;
                u34Var.i = fk9Var;
                u34Var.p.invalidate();
                return;
            case 7:
                ((d54) this.b).a(true, true);
                return;
            case 8:
                i74 i74Var = (i74) this.b;
                if (i74Var.e0.getEmojiView() != null) {
                    i94 emojiView = i74Var.e0.getEmojiView();
                    if (emojiView.j0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.V.s;
                        char[] cArr = h44.a;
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
                h84 h84Var = (h84) this.b;
                i84 i84Var = h84Var.a;
                if (i84Var.J.c0.J) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                i84Var.J.c0.d(true);
                i84Var.F(new d34(h84Var, arrayList7, (byte) 5), arrayList7, true);
                return;
            case 10:
                a84 a84Var = (a84) this.b;
                a84Var.x.f = true;
                a84Var.a(true);
                return;
            case 11:
                an.U3(((w84) this.b).h, true, true);
                return;
            case 12:
                sd4 sd4Var = (sd4) this.b;
                s35 s35Var = sd4Var.C;
                Context context = sd4Var.e;
                String str2 = ufe.a;
                int generateAudioSessionId = z20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                s35Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((tzb) s35Var.c).a.getLooper()) {
                    obj = s35Var.e;
                } else {
                    v2h.q(myLooper == ((tzb) s35Var.b).a.getLooper());
                    obj = s35Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    s35Var.f = valueOf;
                    qg0 qg0Var = new qg0(s35Var, valueOf, (byte) 0);
                    tzb tzbVar = (tzb) s35Var.c;
                    if (tzbVar.a.getLooper().getThread().isAlive()) {
                        tzbVar.f(qg0Var);
                    }
                    tzb tzbVar2 = sd4Var.l.h;
                    szb b = tzbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = tzbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 13:
                sd4 sd4Var2 = ((md4) this.b).a;
                sd4Var2.t1(null);
                sd4Var2.g1(0, 0);
                return;
            case 14:
                iw8 iw8Var = (iw8) this.b;
                try {
                    synchronized (iw8Var) {
                    }
                    try {
                        iw8Var.a.d(iw8Var.c, iw8Var.d);
                        iw8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        iw8Var.a(true);
                        throw th;
                    }
                } catch (bd4 e2) {
                    flf.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    mvd.j(e2);
                    return;
                }
            case 15:
                new z8b(((xp5) this.b).getContext()).show();
                return;
            case 16:
                kf4 kf4Var = (kf4) this.b;
                ((qie) kf4Var.a).f(new if4(kf4Var, (byte) 5), true);
                return;
            case 17:
                int i9 = 0;
                xf4 xf4Var = (xf4) this.b;
                LongSparseArray longSparseArray = xf4Var.c;
                while (longSparseArray.size() > 0) {
                    int i10 = i9;
                    long keyAt = longSparseArray.keyAt(i10);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i10);
                    longSparseArray.removeAt(i10);
                    ArrayList arrayList8 = new ArrayList(hashMap.keySet());
                    xf4Var.d.addAll(arrayList8);
                    p7e p7eVar = new p7e((Object) xf4Var, keyAt, (Object) arrayList8, (Object) hashMap, (byte) 4);
                    if (arrayList8.isEmpty()) {
                        p7eVar.a(new ArrayList());
                    } else {
                        ms7 b0 = ms7.b0(xf4Var.a);
                        b0.a.b(new o33(b0, arrayList8, p7eVar, (byte) 22));
                    }
                    i9 = 0;
                }
                longSparseArray.clear();
                return;
            case 18:
                ei4 ei4Var = (ei4) this.b;
                ei4Var.a(ei4Var.O);
                return;
            case 19:
                ((fi4) this.b).b();
                return;
            case 20:
                ((li4) this.b).a();
                return;
            case 21:
                ri4 ri4Var2 = (ri4) this.b;
                HashMap hashMap2 = ri4Var2.c;
                ki4 ki4Var = ri4Var2.a;
                String str3 = ki4Var.a;
                ArrayList arrayList9 = ri4Var2.b;
                ri4Var2.h = false;
                ri4Var2.g = false;
                if (ri4Var2.f) {
                    return;
                }
                ri4Var2.c();
                int i11 = aee.w0;
                for (int i12 = 0; i12 < 4; i12++) {
                    if (str3.equals(mi4.i(i12))) {
                        i11 = i12;
                    }
                }
                int g = mi4.g(i11);
                int size = arrayList9.size();
                Iterator it = arrayList9.iterator();
                while (it.hasNext()) {
                    pi4 pi4Var = (pi4) it.next();
                    int i13 = g - pi4Var.j;
                    Integer num = pi4Var.i;
                    if (i13 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        pi4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(pi4Var.c));
                    }
                }
                if (arrayList9.size() < size) {
                    ri4Var2.d();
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
                    pi4 pi4Var2 = (pi4) obj2;
                    (hashMap2.containsKey(Long.valueOf(pi4Var2.c)) ? arrayList11 : arrayList10).add(pi4Var2);
                    i14 = i15;
                }
                arrayList9.clear();
                arrayList9.addAll(arrayList10);
                arrayList9.addAll(arrayList11);
                int min = arrayList10.isEmpty() ? 1 : Math.min(ri4Var2.j, arrayList10.size());
                for (int i16 = 0; i16 < min; i16++) {
                    pi4 pi4Var3 = (pi4) arrayList9.get(i16);
                    if (pi4Var3.g.equals("feed.likePost") || pi4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i16);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList9.subList(0, min));
                ri4Var2.f = true;
                int i17 = ri4Var2.k + 1;
                ri4Var2.k = i17;
                wg wgVar = new wg((Object) ri4Var2, i17, (Object) arrayList12, (byte) 5);
                int i18 = -1;
                for (int i19 = 0; i19 < 4; i19++) {
                    if (str3.equals(mi4.i(i19))) {
                        i18 = i19;
                    }
                }
                if (i18 >= 0) {
                    m8d m8dVar2 = new m8d();
                    m8dVar2.events = new ArrayList<>();
                    int size3 = arrayList12.size();
                    int i20 = 0;
                    while (i20 < size3) {
                        Object obj3 = arrayList12.get(i20);
                        int i21 = i20 + 1;
                        pi4 pi4Var4 = (pi4) obj3;
                        int i22 = i3;
                        long j2 = pi4Var4.a;
                        ni4 ni4Var = pi4Var4.f;
                        i2 = i22;
                        int i23 = pi4Var4.d;
                        ri4Var = ri4Var2;
                        int i24 = size3;
                        i = i17;
                        TLRPC.InputPeer j3 = mi4.j(i18, j2, pi4Var4.b, pi4Var4.k, pi4Var4.l);
                        if (j3 == null) {
                            mi4.e.postRunnable(new ji4(wgVar, (byte) 1), 0L);
                            arrayList = arrayList12;
                        } else {
                            if (pi4Var4.g.equals("feed.likePost") || pi4Var4.g.equals("feed.dislikePost")) {
                                x0d x0dVar = new x0d();
                                r0d r0dVar = new r0d();
                                r0dVar.peer = j3;
                                x0dVar.peer = j3;
                                r0dVar.msg_id = i23;
                                x0dVar.msg_id = i23;
                                m8dVar = r0dVar;
                                if (pi4Var4.g.equals("feed.likePost")) {
                                    m8dVar = x0dVar;
                                }
                                int[] iArr = {i2};
                                og ogVar = new og((Object) ki4Var, (Object) iArr, i18, (Object) m8dVar, (Object) wgVar, (Object) arrayList12, (byte) 6);
                                arrayList = arrayList12;
                                an.h3(ogVar);
                                hi4Var = new hi4((byte) 1, i18, iArr);
                                mi4.e.postRunnable(new z17((Object) ri4Var, i, (Object) hi4Var, (Object) arrayList, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j3;
                            tL_inputFeedEvent.msg_id = i23;
                            tL_inputFeedEvent.action = pi4Var4.g;
                            tL_inputFeedEvent.surface = pi4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (ni4Var != null) {
                                String str4 = ni4Var.c;
                                int i25 = str4 != null ? 4 : i2;
                                Long l = ni4Var.a;
                                tL_inputFeedEvent.flags = 96 | i25 | (l != null ? 3 : i2);
                                tL_inputFeedEvent.recommendation_id = l != null ? l.longValue() : 0L;
                                tL_inputFeedEvent.recommendation_rank = ni4Var.b;
                                tL_inputFeedEvent.recommendation_role = str4;
                            }
                            String str5 = pi4Var4.h;
                            if (str5 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str5;
                            }
                            Integer num2 = pi4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = pi4Var4.j;
                            tL_inputFeedEvent.random_id = pi4Var4.c;
                            m8dVar2.events.add(tL_inputFeedEvent);
                            ri4Var2 = ri4Var;
                            i3 = i2;
                            size3 = i24;
                            i20 = i21;
                            i17 = i;
                        }
                    }
                    i = i17;
                    i2 = i3;
                    ri4Var = ri4Var2;
                    m8dVar = m8dVar2;
                    int[] iArr2 = {i2};
                    og ogVar2 = new og((Object) ki4Var, (Object) iArr2, i18, (Object) m8dVar, (Object) wgVar, (Object) arrayList12, (byte) 6);
                    arrayList = arrayList12;
                    an.h3(ogVar2);
                    hi4Var = new hi4((byte) 1, i18, iArr2);
                    mi4.e.postRunnable(new z17((Object) ri4Var, i, (Object) hi4Var, (Object) arrayList, (byte) 23), 60000L);
                    return;
                }
                mi4.e.postRunnable(new ji4(wgVar, false ? 1 : 0), 0L);
                i = i17;
                arrayList = arrayList12;
                ri4Var = ri4Var2;
                hi4Var = null;
                mi4.e.postRunnable(new z17((Object) ri4Var, i, (Object) hi4Var, (Object) arrayList, (byte) 23), 60000L);
                return;
            case 22:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 23:
                tk4 tk4Var = (tk4) this.b;
                tk4Var.c();
                try {
                    tk4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    tk4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    lk4.g(e3, true);
                    return;
                }
            case 24:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList13 = fqd.F;
                int size4 = arrayList13.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    TLRPC.TL_theme tL_theme2 = ((eqd) arrayList13.get(i26)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        fqd.x1(true, false);
                        return;
                    }
                }
                return;
            case 25:
                cm4 cm4Var = (cm4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) cm4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 26:
                ((vm4) this.b).r0(true);
                return;
            case 27:
                ((tm4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 28:
                ro4 ro4Var = (ro4) ((qo4) this.b).g;
                ArrayList arrayList14 = ro4Var.h;
                if (aee.h(aee.w0).p()) {
                    return;
                }
                int i27 = 0;
                while (i27 < arrayList14.size()) {
                    if (((no4) arrayList14.get(i27)).e && i27 != 0) {
                        la2 la2Var = ro4Var.M;
                        ro4 ro4Var2 = (ro4) la2Var.e;
                        ArrayList arrayList15 = ro4Var2.h;
                        SparseIntArray sparseIntArray2 = ro4Var2.p0;
                        int size5 = arrayList15.size();
                        if (i27 >= 0 && i27 < size5) {
                            ArrayList V0 = wp7.w1(aee.w0).V0();
                            int i28 = sparseIntArray2.get(i27);
                            int i29 = ((no4) arrayList15.get(i27)).a;
                            for (int i30 = i27 - 1; i30 >= 0; i30--) {
                                sparseIntArray2.put(i30 + 1, sparseIntArray2.get(i30));
                            }
                            cp7 cp7Var = (cp7) V0.remove(i27);
                            cp7Var.f = 0;
                            V0.add(0, cp7Var);
                            sparseIntArray2.put(0, i28);
                            arrayList15.add(0, (no4) arrayList15.remove(i27));
                            ((no4) arrayList15.get(0)).a = i29;
                            for (int i31 = 0; i31 <= i27; i31++) {
                                ((no4) arrayList15.get(i31)).a = i31;
                                ((cp7) V0.get(i31)).f = i31;
                            }
                            int i32 = 0;
                            while (i32 <= i27) {
                                if (ro4Var2.O == i32) {
                                    int i33 = i32 == i27 ? 0 : i32 + 1;
                                    ro4Var2.P = i33;
                                    ro4Var2.O = i33;
                                }
                                if (ro4Var2.v0 == i32) {
                                    int i34 = i32 == i27 ? 0 : i32 + 1;
                                    ro4Var2.w0 = i34;
                                    ro4Var2.v0 = i34;
                                }
                                i32++;
                            }
                            la2Var.j(i27, 0);
                            ro4Var2.N.q(((no4) arrayList15.get(i27)).a, i29);
                            ro4Var2.o();
                            ro4Var2.H = true;
                            ro4Var2.J.setItemAnimator(ro4Var2.x0);
                        }
                        ro4Var.J.B0(0);
                        ro4Var.g();
                        return;
                    }
                    i27++;
                }
                return;
            default:
                np4 np4Var = (np4) this.b;
                an.r(np4Var.r0);
                np4Var.a.a(false, true);
                return;
        }
    }

    public /* synthetic */ f24(ce4 ce4Var, iw8 iw8Var) {
        this.a = (byte) 14;
        this.b = iw8Var;
    }

    public /* synthetic */ f24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
