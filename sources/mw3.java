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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mw3(g64 g64Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 12;
        this.b = g64Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        mw3 mw3Var;
        Object obj;
        int i;
        int i2;
        yde ydeVar;
        ArrayList arrayList;
        wa4 wa4Var;
        dsb dsbVar;
        byte b = 5;
        int i3 = 0;
        switch (this.a) {
            case 0:
                pw3 pw3Var = (pw3) this.b;
                ArrayList arrayList2 = pw3Var.y;
                ArrayList arrayList3 = pw3Var.x;
                if (pw3Var.r != 0) {
                    quc qucVar = new quc();
                    qucVar.msg_id = pw3Var.r;
                    qucVar.emoticon = pw3Var.w;
                    qucVar.interaction = new vpb();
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
                        qucVar.interaction.data = jSONObject.toString();
                        tfe tfeVar = new tfe();
                        long j = pw3Var.N;
                        if (j != 0) {
                            tfeVar.top_msg_id = (int) j;
                            tfeVar.flags |= 1;
                        }
                        tfeVar.action = qucVar;
                        tfeVar.peer = rd7.w1(pw3Var.b).n1(pw3Var.M);
                        ConnectionsManager.getInstance(pw3Var.b).sendRequest(tfeVar, null);
                        pw3Var.r = 0;
                        pw3Var.w = null;
                        pw3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                    } catch (JSONException e) {
                        pw3Var.r = 0;
                        mw3Var = null;
                        pw3Var.w = null;
                        pw3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                        xc4.g(e, true);
                    }
                }
                mw3Var = null;
                pw3Var.H = mw3Var;
                return;
            case 1:
                h08 h08Var = (h08) this.b;
                w31.e();
                gn8 gn8Var = new gn8((e) new sv0(h08Var), 14, false);
                gn8Var.setOnDismissListener(new j5((byte) 6));
                gn8Var.show();
                return;
            case 2:
                ((zw3) this.b).F();
                return;
            case 3:
                gx3 gx3Var = (gx3) this.b;
                ArrayList arrayList4 = gx3Var.w;
                ArrayList arrayList5 = gx3Var.s;
                hx3 hx3Var = gx3Var.R;
                sx3 sx3Var = hx3Var.s;
                int i5 = sx3.B1;
                ut6 e0 = ut6.e0(sx3Var.a);
                String str = gx3Var.L;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (hx3Var.a == 1 && lw3.d(gx3Var.L)) {
                        mce mceVar = new mce();
                        mceVar.emoticon = gx3Var.L;
                        mceVar.hash = 0L;
                        ConnectionsManager.getInstance(sx3Var.a).sendRequest(mceVar, new fx3(gx3Var, str, (byte) 0));
                        return;
                    }
                    String[] H0 = pm.H0();
                    String[] strArr = gx3Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        ut6.e0(sx3Var.a).P(H0, false);
                    }
                    gx3Var.N = H0;
                    e0.Y(H0, gx3Var.L, false, new st2((Object) gx3Var, (Object) str, (Object) e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList k0 = e0.k0(7, false);
                gx3Var.y = 0;
                arrayList5.clear();
                arrayList4.clear();
                gx3Var.H.clear();
                gx3Var.n.clear();
                gx3Var.y++;
                arrayList5.add(null);
                arrayList4.add(0L);
                arrayList5.addAll(k0);
                gx3Var.y = k0.size() + gx3Var.y;
                gx3Var.M = gx3Var.L;
                gx3Var.f();
                xw3 xw3Var = hx3Var.b;
                int i6 = xw3.r3;
                xw3Var.I1(0, 0);
                hx3Var.f.c(false);
                hx3Var.e.n(false);
                return;
            case 4:
                lx3 lx3Var = (lx3) ((u) this.b).b;
                if (lx3Var.n) {
                    return;
                }
                lx3Var.r.setVisibility(8);
                return;
            case 5:
                px3 px3Var = (px3) ((ox3) this.b).b;
                ArrayList arrayList6 = px3Var.o;
                if (arrayList6.isEmpty()) {
                    return;
                }
                px3Var.l.f(true, 0.0f);
                int i7 = px3Var.k + 1;
                px3Var.k = i7;
                if (i7 > arrayList6.size() - 1) {
                    px3Var.k = 0;
                }
                x49 x49Var = px3Var.j;
                x49Var.e((a69) arrayList6.get(px3Var.k));
                px3Var.j = px3Var.i;
                px3Var.i = x49Var;
                px3Var.p.invalidate();
                return;
            case 6:
                ((sy3) this.b).a(true, true);
                return;
            case 7:
                o04 o04Var = (o04) this.b;
                if (o04Var.e0.getEmojiView() != null) {
                    d24 emojiView = o04Var.e0.getEmojiView();
                    if (emojiView.j0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.V.s;
                        char[] cArr = cy3.a;
                        int i8 = sparseIntArray.get(8);
                        if (i8 > 0) {
                            emojiView.T.I0();
                            emojiView.U(i8);
                            emojiView.D(i8, pm.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 8:
                zq3 zq3Var = (zq3) this.b;
                h14 h14Var = (h14) zq3Var.b;
                if (h14Var.J.c0.J) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                h14Var.J.c0.d(true);
                h14Var.F(new yw3(zq3Var, arrayList7, b), arrayList7, true);
                return;
            case 9:
                b14 b14Var = (b14) this.b;
                b14Var.x.f = true;
                b14Var.a(true);
                return;
            case 10:
                pm.U3(((yz3) this.b).h, true, true);
                return;
            case 11:
                m64 m64Var = (m64) this.b;
                jv4 jv4Var = m64Var.C;
                Context context = m64Var.e;
                String str2 = ojf.a;
                int generateAudioSessionId = e20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                jv4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((reb) jv4Var.c).a.getLooper()) {
                    obj = jv4Var.e;
                } else {
                    d7i.q(myLooper == ((reb) jv4Var.b).a.getLooper());
                    obj = jv4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    jv4Var.f = valueOf;
                    qf0 qf0Var = new qf0(jv4Var, valueOf, (byte) 0);
                    reb rebVar = (reb) jv4Var.c;
                    if (rebVar.a.getLooper().getThread().isAlive()) {
                        rebVar.f(qf0Var);
                    }
                    reb rebVar2 = m64Var.l.h;
                    qeb b2 = rebVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = rebVar2.a;
                    Message message = b2.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b2.a();
                    return;
                }
                return;
            case 12:
                m64 m64Var2 = ((g64) this.b).a;
                m64Var2.t1(null);
                m64Var2.g1(0, 0);
                return;
            case 13:
                cj8 cj8Var = (cj8) this.b;
                try {
                    synchronized (cj8Var) {
                    }
                    try {
                        cj8Var.a.c(cj8Var.c, cj8Var.d);
                        cj8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        cj8Var.a(true);
                        throw th;
                    }
                } catch (v54 e2) {
                    dog.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    o7f.i(e2);
                    return;
                }
            case 14:
                new dpa(((ln2) this.b).getContext()).show();
                return;
            case 15:
                d84 d84Var = (d84) this.b;
                ((pmf) d84Var.a).f(new b84(d84Var, b), true);
                return;
            case 16:
                int i9 = 0;
                q84 q84Var = (q84) this.b;
                LongSparseArray longSparseArray = q84Var.c;
                while (longSparseArray.size() > 0) {
                    int i10 = i9;
                    long keyAt = longSparseArray.keyAt(i10);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i10);
                    longSparseArray.removeAt(i10);
                    ArrayList arrayList8 = new ArrayList(hashMap.keySet());
                    q84Var.d.addAll(arrayList8);
                    tbf tbfVar = new tbf((Object) q84Var, keyAt, (Object) arrayList8, (Object) hashMap, (byte) 4);
                    if (arrayList8.isEmpty()) {
                        tbfVar.a(new ArrayList());
                    } else {
                        hg7 c0 = hg7.c0(q84Var.a);
                        c0.a.b(new qu2(c0, arrayList8, tbfVar, (byte) 23));
                    }
                    i9 = 0;
                }
                longSparseArray.clear();
                return;
            case 17:
                ta4 ta4Var = (ta4) this.b;
                ta4Var.a(ta4Var.O);
                return;
            case 18:
                ((ua4) this.b).b();
                return;
            case 19:
                ((hm6) this.b).u();
                return;
            case 20:
                String str3 = "feed.likePost";
                fb4 fb4Var = (fb4) this.b;
                HashMap hashMap2 = fb4Var.c;
                za4 za4Var = fb4Var.a;
                String str4 = za4Var.b;
                ArrayList arrayList9 = fb4Var.b;
                fb4Var.h = false;
                fb4Var.g = false;
                if (fb4Var.f) {
                    return;
                }
                fb4Var.c();
                int i11 = yhf.w0;
                for (int i12 = 0; i12 < 4; i12++) {
                    if (str4.equals(ab4.i(i12))) {
                        i11 = i12;
                    }
                }
                int g = ab4.g(i11);
                int size = arrayList9.size();
                Iterator it = arrayList9.iterator();
                while (it.hasNext()) {
                    db4 db4Var = (db4) it.next();
                    int i13 = g - db4Var.j;
                    Integer num = db4Var.i;
                    if (i13 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        db4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(db4Var.c));
                    }
                }
                if (arrayList9.size() < size) {
                    fb4Var.d();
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
                    i14++;
                    db4 db4Var2 = (db4) obj2;
                    int i15 = size2;
                    (hashMap2.containsKey(Long.valueOf(db4Var2.c)) ? arrayList11 : arrayList10).add(db4Var2);
                    size2 = i15;
                }
                arrayList9.clear();
                arrayList9.addAll(arrayList10);
                arrayList9.addAll(arrayList11);
                int min = arrayList10.isEmpty() ? 1 : Math.min(fb4Var.j, arrayList10.size());
                for (int i16 = 0; i16 < min; i16++) {
                    db4 db4Var3 = (db4) arrayList9.get(i16);
                    if (db4Var3.g.equals("feed.likePost") || db4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i16);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList9.subList(0, min));
                fb4Var.f = true;
                int i17 = fb4Var.k + 1;
                fb4Var.k = i17;
                xg xgVar = new xg(fb4Var, i17, arrayList12, b);
                int i18 = -1;
                for (int i19 = 0; i19 < 4; i19++) {
                    if (str4.equals(ab4.i(i19))) {
                        i18 = i19;
                    }
                }
                if (i18 >= 0) {
                    yde ydeVar2 = new yde();
                    ydeVar2.events = new ArrayList<>();
                    int size3 = arrayList12.size();
                    int i20 = 0;
                    while (i20 < size3) {
                        Object obj3 = arrayList12.get(i20);
                        i20++;
                        db4 db4Var4 = (db4) obj3;
                        int i21 = size3;
                        long j2 = db4Var4.a;
                        bb4 bb4Var = db4Var4.f;
                        i2 = i3;
                        int i22 = db4Var4.d;
                        String str5 = str3;
                        i = i17;
                        r2c j3 = ab4.j(i18, j2, db4Var4.b, db4Var4.k, db4Var4.l);
                        if (j3 == null) {
                            ab4.e.postRunnable(new ya4(xgVar, (byte) 1), 0L);
                        } else {
                            if (db4Var4.g.equals(str5) || db4Var4.g.equals("feed.dislikePost")) {
                                k6e k6eVar = new k6e();
                                e6e e6eVar = new e6e();
                                e6eVar.peer = j3;
                                k6eVar.peer = j3;
                                e6eVar.msg_id = i22;
                                k6eVar.msg_id = i22;
                                ydeVar = e6eVar;
                                if (db4Var4.g.equals(str5)) {
                                    ydeVar = k6eVar;
                                }
                                arrayList = arrayList12;
                                int[] iArr = {i2};
                                int i23 = i18;
                                pm.h3(new ug((Object) za4Var, (Object) iArr, i23, (Object) ydeVar, (Object) xgVar, (Object) arrayList, (byte) 6));
                                wa4Var = new wa4((byte) 1, i23, iArr);
                                ab4.e.postRunnable(new er6((Object) fb4Var, i, (Object) wa4Var, (Object) arrayList, (byte) 23), 60000L);
                                return;
                            }
                            ozb ozbVar = new ozb();
                            ozbVar.peer = j3;
                            ozbVar.msg_id = i22;
                            ozbVar.action = db4Var4.g;
                            ozbVar.surface = db4Var4.e;
                            ozbVar.flags = 96;
                            if (bb4Var != null) {
                                String str6 = bb4Var.c;
                                int i24 = str6 != null ? 4 : i2;
                                Long l = bb4Var.a;
                                ozbVar.flags = 96 | i24 | (l != null ? 3 : i2);
                                ozbVar.recommendation_id = l != null ? l.longValue() : 0L;
                                ozbVar.recommendation_rank = bb4Var.b;
                                ozbVar.recommendation_role = str6;
                            }
                            String str7 = db4Var4.h;
                            if (str7 != null) {
                                ozbVar.flags |= 8;
                                ozbVar.kind = str7;
                            }
                            Integer num2 = db4Var4.i;
                            if (num2 != null) {
                                ozbVar.flags |= 16;
                                ozbVar.duration_ms = num2.intValue();
                            }
                            ozbVar.event_time = db4Var4.j;
                            ozbVar.random_id = db4Var4.c;
                            ydeVar2.events.add(ozbVar);
                            str3 = str5;
                            size3 = i21;
                            i3 = i2;
                            i17 = i;
                        }
                    }
                    i = i17;
                    i2 = i3;
                    ydeVar = ydeVar2;
                    arrayList = arrayList12;
                    int[] iArr2 = {i2};
                    int i232 = i18;
                    pm.h3(new ug((Object) za4Var, (Object) iArr2, i232, (Object) ydeVar, (Object) xgVar, (Object) arrayList, (byte) 6));
                    wa4Var = new wa4((byte) 1, i232, iArr2);
                    ab4.e.postRunnable(new er6((Object) fb4Var, i, (Object) wa4Var, (Object) arrayList, (byte) 23), 60000L);
                    return;
                }
                ab4.e.postRunnable(new ya4(xgVar, false ? 1 : 0), 0L);
                i = i17;
                arrayList = arrayList12;
                wa4Var = null;
                ab4.e.postRunnable(new er6((Object) fb4Var, i, (Object) wa4Var, (Object) arrayList, (byte) 23), 60000L);
                return;
            case 21:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 22:
                fd4 fd4Var = (fd4) this.b;
                fd4Var.c();
                try {
                    fd4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    fd4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                    return;
                }
            case 23:
                i1d i1dVar = (i1d) this.b;
                ArrayList arrayList13 = eve.F;
                int size4 = arrayList13.size();
                for (int i25 = 0; i25 < size4; i25++) {
                    i1d i1dVar2 = ((dve) arrayList13.get(i25)).J;
                    if (i1dVar2 != null && i1dVar2.id == i1dVar.id) {
                        dsb dsbVar2 = i1dVar2.document;
                        if (dsbVar2 == null || (dsbVar = i1dVar.document) == null) {
                            return;
                        }
                        dsbVar2.file_reference = dsbVar.file_reference;
                        eve.x1(true, false);
                        return;
                    }
                }
                return;
            case 24:
                oe4 oe4Var = (oe4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) oe4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 25:
                ((gf4) this.b).r0(true);
                return;
            case 26:
                ((ff4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 27:
                yg4 yg4Var = (yg4) ((xg4) this.b).g;
                ArrayList arrayList14 = yg4Var.h;
                if (yhf.h(yhf.w0).p()) {
                    return;
                }
                int i26 = 0;
                while (i26 < arrayList14.size()) {
                    if (((ug4) arrayList14.get(i26)).e && i26 != 0) {
                        st stVar = yg4Var.M;
                        yg4 yg4Var2 = (yg4) stVar.e;
                        ArrayList arrayList15 = yg4Var2.h;
                        SparseIntArray sparseIntArray2 = yg4Var2.p0;
                        int size5 = arrayList15.size();
                        if (i26 >= 0 && i26 < size5) {
                            ArrayList V0 = rd7.w1(yhf.w0).V0();
                            int i27 = sparseIntArray2.get(i26);
                            int i28 = ((ug4) arrayList15.get(i26)).a;
                            for (int i29 = i26 - 1; i29 >= 0; i29--) {
                                sparseIntArray2.put(i29 + 1, sparseIntArray2.get(i29));
                            }
                            xc7 xc7Var = (xc7) V0.remove(i26);
                            xc7Var.f = 0;
                            V0.add(0, xc7Var);
                            sparseIntArray2.put(0, i27);
                            arrayList15.add(0, (ug4) arrayList15.remove(i26));
                            ((ug4) arrayList15.get(0)).a = i28;
                            for (int i30 = 0; i30 <= i26; i30++) {
                                ((ug4) arrayList15.get(i30)).a = i30;
                                ((xc7) V0.get(i30)).f = i30;
                            }
                            int i31 = 0;
                            while (i31 <= i26) {
                                if (yg4Var2.O == i31) {
                                    int i32 = i31 == i26 ? 0 : i31 + 1;
                                    yg4Var2.P = i32;
                                    yg4Var2.O = i32;
                                }
                                if (yg4Var2.v0 == i31) {
                                    int i33 = i31 == i26 ? 0 : i31 + 1;
                                    yg4Var2.w0 = i33;
                                    yg4Var2.v0 = i33;
                                }
                                i31++;
                            }
                            stVar.j(i26, 0);
                            yg4Var2.N.u(((ug4) arrayList15.get(i26)).a, i28);
                            yg4Var2.o();
                            yg4Var2.H = true;
                            yg4Var2.J.setItemAnimator(yg4Var2.x0);
                        }
                        yg4Var.J.B0(0);
                        yg4Var.g();
                        return;
                    }
                    i26++;
                }
                return;
            case 28:
                oh4 oh4Var = (oh4) this.b;
                pm.r(oh4Var.r0);
                oh4Var.a.a(false, true);
                return;
            default:
                oh4 oh4Var2 = (oh4) ((un2) this.b).b;
                oh4Var2.h(oh4Var2.I, oh4Var2.J, oh4Var2.L, oh4Var2.K, oh4Var2.H, oh4Var2.N, oh4Var2.x, false);
                return;
        }
    }

    public /* synthetic */ mw3(w64 w64Var, cj8 cj8Var) {
        this.a = (byte) 13;
        this.b = cj8Var;
    }

    public /* synthetic */ mw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
