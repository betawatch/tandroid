// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.s;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cj9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:342|343|344|(3:391|392|(10:394|395|(2:386|387)|348|(1:350)|351|352|353|(1:(1:356))(7:358|359|360|361|362|363|364)|357))|346|(0)|348|(0)|351|352|353|(0)(0)|357) */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0983, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0984, code lost:
    
        qe4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:336:0x098e  */
    /* JADX WARN: Removed duplicated region for block: B:341:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0934 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x08ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        InputStream openInputStream;
        Cursor query;
        TLRPC.Document document;
        TLRPC.PhotoSize y;
        TLRPC.Photo photo;
        TLRPC.Document document2;
        TLRPC.Document document3;
        int i;
        int indexOf;
        int K;
        byte b = 4;
        byte b2 = 2;
        byte b3 = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                dj9 dj9Var = (dj9) this.b;
                TLObject tLObject = (TLObject) this.c;
                dj9Var.a2 = false;
                dj9Var.b2 = 0;
                k61 k61Var = dj9Var.Z1;
                k61Var.setLoading(false);
                if (!(tLObject instanceof amd)) {
                    pm.F3(4.0f, k61Var, null);
                    return;
                }
                trc trcVar = ((amd) tLObject).result;
                if (trcVar == null) {
                    pm.F3(4.0f, k61Var, null);
                    return;
                }
                dj9Var.c2 = trcVar;
                dj9Var.W1.set(trcVar);
                k61Var.i(rf6.M0(2131754014, null), true, true);
                dj9Var.U0();
                kgf kgfVar = dj9Var.T1;
                if (kgfVar != null) {
                    kgfVar.O(true);
                    return;
                }
                return;
            case 1:
                om9 om9Var = (om9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = pm.V0(uri);
                } catch (Exception e) {
                    qe4.g(e, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !vp1.u(str)) {
                    try {
                        query = om9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e2) {
                        e = e2;
                        str2 = null;
                        qe4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = om9Var.getContext().getContentResolver().openInputStream(uri);
                        if (openInputStream == null) {
                        }
                        str = r8;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                str2 = query.getString(0);
                                if (query != null) {
                                    try {
                                        query.close();
                                    } catch (Exception e3) {
                                        e = e3;
                                        qe4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = om9Var.getContext().getContentResolver().openInputStream(uri);
                                        if (openInputStream == null) {
                                        }
                                        str = r8;
                                        if (TextUtils.isEmpty(str)) {
                                        }
                                    }
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = "document_" + oia.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = om9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file = new File(le4.B(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        try {
                                            pm.D(openInputStream, fileOutputStream);
                                            fileOutputStream.close();
                                            String absolutePath = file.getAbsolutePath();
                                            openInputStream.close();
                                            r8 = absolutePath;
                                        } finally {
                                        }
                                    } finally {
                                    }
                                } else if (openInputStream != null) {
                                    openInputStream.close();
                                }
                                str = r8;
                            }
                        } catch (Throwable th) {
                            try {
                                query.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    }
                    str2 = null;
                    if (query != null) {
                    }
                    if (TextUtils.isEmpty(str2)) {
                    }
                    String replace222 = str2.replace('/', '_').replace('\\', '_');
                    openInputStream = om9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = r8;
                }
                if (TextUtils.isEmpty(str) || !vp1.u(str)) {
                    return;
                }
                pm.h3(new cj9(om9Var, str, b2));
                return;
            case 2:
                ((om9) this.b).g2((String) this.c);
                return;
            case 3:
                om9 om9Var2 = (om9) this.b;
                al9 al9Var = (al9) this.c;
                long j = al9Var.a;
                int i5 = al9Var.d;
                int i6 = al9Var.c;
                ArrayList arrayList = om9Var2.w3;
                int i7 = 0;
                while (true) {
                    if (i7 >= arrayList.size()) {
                        i7 = -1;
                    } else if (((hm0) arrayList.get(i7)).a != j) {
                        i7++;
                    }
                }
                if (i7 >= 0) {
                    KeyEvent.Callback m = om9Var2.i3.m(i7);
                    if (m instanceof cq9) {
                        cq9 cq9Var = (cq9) m;
                        cq9Var.A();
                        gk9 editText = cq9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i6, length)), Math.max(0, Math.min(i5, length)));
                        return;
                    }
                    if (!(m instanceof tp9)) {
                        if (m instanceof qj9) {
                            gk9 captionEditText = ((qj9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i6, length2)), Math.max(0, Math.min(i5, length2)));
                            return;
                        }
                        return;
                    }
                    tp9 tp9Var = (tp9) m;
                    gk9 n = tp9Var.n(al9Var.b);
                    if (n == null) {
                        n = tp9Var.n(0);
                    }
                    if (n != null) {
                        n.P();
                        int length3 = n.length();
                        n.setSelection(Math.max(0, Math.min(i6, length3)), Math.max(0, Math.min(i5, length3)));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                fm9 fm9Var = (fm9) this.b;
                hm0 hm0Var = (hm0) this.c;
                r8 = hm0Var != null ? fm9Var.e.L1(hm0Var) : null;
                if (r8 instanceof cq9) {
                    cq9 cq9Var2 = (cq9) r8;
                    cq9Var2.A();
                    cq9Var2.getEditText().setSelection(cq9Var2.getEditText().length());
                    return;
                }
                return;
            case 5:
                rn9 rn9Var = (rn9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = rn9Var.e;
                boolean z2 = rn9Var.d;
                qn9 qn9Var = rn9Var.s;
                if (rn9Var.x) {
                    return;
                }
                rn9Var.H = 0;
                if (rn9Var.c || z2 || z) {
                    if ((tLObject2 instanceof rfc) && (document = ((rfc) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                rn9Var.y = true;
                                rn9Var.e();
                                qn9Var.f(document);
                                return;
                            } else {
                                rn9Var.y = true;
                                rn9Var.e();
                                qn9Var.d(document);
                                return;
                            }
                        }
                        int i8 = rn9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            rn9Var.y = true;
                            rn9Var.e();
                            qn9Var.a();
                            return;
                        }
                        rn9Var.y = true;
                        rn9Var.e();
                        if (!TextUtils.isEmpty(rn9Var.J) && z77.k3(document) && (y = le4.y(document.thumbs, ws7.q5, false, null, false)) != null) {
                            le4.I(i8).h0(rn9Var.J, y);
                            File file2 = new File(rn9Var.J);
                            le4.I(i8);
                            pm.F(file2, le4.M(y, null, true, true));
                        }
                        qn9Var.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof fgc) && (photo = ((fgc) tLObject2).photo) != null) {
                    rn9Var.y = true;
                    rn9Var.e();
                    qn9Var.c(photo);
                    return;
                }
                rn9Var.y = true;
                rn9Var.e();
                qn9Var.a();
                return;
            case 6:
                rn9 rn9Var2 = (rn9) this.b;
                String str3 = (String) this.c;
                if (rn9Var2.x || rn9Var2.y) {
                    return;
                }
                rn9Var2.a(str3);
                return;
            case 7:
                wp9 m2 = ((tp9) this.b).w.m((kmc) this.c);
                if (m2 != null) {
                    gk9 gk9Var = m2.a;
                    gk9Var.P();
                    gk9Var.setSelection(gk9Var.length());
                    return;
                }
                return;
            case 8:
                pq9 pq9Var = (pq9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof efd) {
                        pq9Var.f(true);
                    } else if (tLObject3 instanceof dfd) {
                        dfd dfdVar = (dfd) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = dfdVar.ringtones;
                        ArrayList arrayList3 = pq9Var.e;
                        if (!pq9Var.f) {
                            pq9Var.f(false);
                            pq9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = arrayList3.get(i9);
                            i9++;
                            oq9 oq9Var = (oq9) obj;
                            if (oq9Var.b != null && (document2 = oq9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), oq9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = pq9Var.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList2.size());
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            TLRPC.Document document4 = arrayList2.get(i10);
                            String str4 = (String) hashMap.get(Long.valueOf(document4.id));
                            SerializedData serializedData = new SerializedData(document4.getObjectSize());
                            document4.serializeToStream(serializedData);
                            edit.putString("tone_document" + i10, Utilities.f(serializedData.toByteArray()));
                            if (str4 != null) {
                                edit.putString("tone_local_path" + i10, str4);
                            }
                            oq9 oq9Var2 = new oq9();
                            oq9Var2.a = document4;
                            oq9Var2.b = str4;
                            int i11 = pq9Var.d;
                            pq9Var.d = i11 + 1;
                            oq9Var2.c = i11;
                            arrayList3.add(oq9Var2);
                        }
                        edit.apply();
                        ws7.f(pq9Var.c).k(ws7.n5, new Object[0]);
                        SharedPreferences.Editor edit2 = pq9Var.d().edit();
                        long j2 = dfdVar.hash;
                        pq9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        pq9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    pq9Var.b();
                    return;
                }
                return;
            case 9:
                pq9 pq9Var2 = (pq9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                while (b3 < arrayList4.size()) {
                    oq9 oq9Var3 = (oq9) arrayList4.get(b3);
                    if (oq9Var3 != null && ((TextUtils.isEmpty(oq9Var3.b) || !new File(oq9Var3.b).exists()) && (document3 = oq9Var3.a) != null)) {
                        le4.I(pq9Var2.c);
                        File L = le4.L(document3);
                        if (L == null || !L.exists()) {
                            pm.h3(new cj9(pq9Var2, document3, (byte) 10));
                        }
                    }
                    b3++;
                }
                return;
            case 10:
                pq9 pq9Var3 = (pq9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                le4.I(pq9Var3.c).a0(document5, document5, 0, 0);
                return;
            case 11:
                qq9 qq9Var = (qq9) this.b;
                jxb jxbVar = (jxb) this.c;
                int i12 = qq9Var.a;
                if (jxbVar.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    ws7.e().k(ws7.Y4, 4, rf6.a0("TooLongError", null, 2131743453, new Object[0]), rf6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(gg7.w1(i12).r4.k1.f())));
                    return;
                } else if (jxbVar.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    ws7.e().k(ws7.Y4, 4, rf6.a0("TooLargeError", null, 2131743454, new Object[0]), rf6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(gg7.w1(i12).r4.j1.f() / 1024)));
                    return;
                } else {
                    ws7.e().k(ws7.Y4, 4, rf6.a0("InvalidFormatError", null, 2131748823, new Object[0]), rf6.M0(2131751026, null));
                    return;
                }
            case 12:
                jr9 jr9Var = (jr9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                jr9Var.f();
                lr9 lr9Var = jr9Var.w;
                if (lr9Var != null) {
                    long r = lr9Var.r();
                    zr9 zr9Var = jr9Var.v;
                    if (zr9Var != null && r != Long.MAX_VALUE) {
                        zr9Var.A = Math.max(0L, r) * 1000;
                        Handler handler = zr9Var.E;
                        if (handler != null) {
                            handler.removeCallbacks(zr9Var.d1);
                        }
                    }
                }
                jr9Var.m(jr9Var.P());
                lr9 lr9Var2 = jr9Var.w;
                if (lr9Var2 != null) {
                    lr9Var2.w();
                    jr9Var.w = null;
                }
                if (jr9Var.A0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                jr9Var.j.b("release waits for camera open results: pending=" + jr9Var.A0);
                jr9Var.B0 = handlerThread;
                return;
            case 13:
                ((jr9) this.b).d0((et9) this.c);
                return;
            case 14:
                zr9 zr9Var2 = (zr9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                zr9Var2.getClass();
                try {
                    try {
                        zr9Var2.p();
                        zr9Var2.W0 = true;
                    } finally {
                        countDownLatch.countDown();
                    }
                } catch (RuntimeException e4) {
                    zr9Var2.c1 = e4;
                    zr9Var2.v();
                }
                return;
            case 15:
                yc1 yc1Var = (yc1) this.b;
                wt9 wt9Var = (wt9) this.c;
                ps9 ps9Var = yc1Var.a;
                if (wt9Var.getWidth() <= 0) {
                    ps9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new jj9(yc1Var, (byte) 12)).start();
                    return;
                }
                float width = wt9Var.getWidth() / ps9Var.getWidth();
                ValueAnimator valueAnimator = yc1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                yc1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                yc1Var.x.addUpdateListener(new in(yc1Var, ps9Var.getScaleX(), width, ((wt9Var.getWidth() / 2.0f) + wt9Var.getX()) - ((ps9Var.getWidth() / 2.0f) + ps9Var.getX()), ((wt9Var.getHeight() / 2.0f) + wt9Var.getY()) - ((ps9Var.getHeight() / 2.0f) + ps9Var.getY()), (byte) 4));
                yc1Var.x.addListener(new j68((Object) yc1Var, (Object) wt9Var, (byte) 15));
                yc1Var.x.setDuration(320L);
                yc1Var.x.setInterpolator(t43.h);
                yc1Var.w = wt9Var;
                yc1Var.x.start();
                return;
            case 16:
                g88 g88Var = (g88) this.b;
                et9 et9Var = (et9) this.c;
                kt9 kt9Var = (kt9) g88Var.b;
                kt9Var.Z++;
                kt9Var.D = true;
                kt9Var.o.b("camera switch started: target=" + et9Var);
                s sVar = (s) kt9Var.d.b;
                sVar.y0 = sVar.y0 + 1;
                ValueAnimator valueAnimator2 = sVar.k0;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    sVar.k0.cancel();
                    sVar.k0 = null;
                }
                sVar.t0 = true;
                sVar.u0 = false;
                sVar.v0 = false;
                sVar.w0 = false;
                sVar.x0 = SystemClock.elapsedRealtime();
                int i13 = sVar.y0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                sVar.k0 = ofFloat;
                ofFloat.setDuration(580L);
                sVar.k0.addListener(new so(sVar, i13, b));
                sVar.k0.start();
                qe4.b("RoundVideo camera flip started: facing=" + et9Var + ", minimumDurationMs=580");
                sVar.a0();
                kt9Var.v();
                return;
            case 17:
                iu9 iu9Var = (iu9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (iu9Var.w || iu9Var.S != nativeInstance) {
                    return;
                }
                qe4.b("[LivePlayer] broadcast asks to rejoin");
                iu9Var.c0 = true;
                iu9Var.S.resetGroupInstance(true, false);
                return;
            case 18:
                iu9 iu9Var2 = (iu9) this.b;
                iu9Var2.d0 = (String) this.c;
                iu9Var2.N();
                return;
            case 19:
                fx6 fx6Var = (fx6) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                iu9 iu9Var3 = (iu9) fx6Var.b;
                if (iu9Var3.w) {
                    return;
                }
                if (arrayList5.isEmpty()) {
                    iu9Var3.C(true);
                    return;
                }
                if (iu9Var3.y == null) {
                    azb azbVar = new azb();
                    iu9Var3.y = azbVar;
                    azbVar.peer = gg7.w1(iu9Var3.e).C1(iu9Var3.b);
                    iu9Var3.y.video = new yyb();
                    zyb zybVar = new zyb();
                    zybVar.semantics = "SIM";
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        zybVar.sources.add(Integer.valueOf(((czb) obj2).channel));
                    }
                    iu9Var3.y.video.source_groups.add(zybVar);
                    xyb xybVar = iu9Var3.y;
                    xybVar.video.endpoint = "unified";
                    xybVar.videoEndpoint = "unified";
                    return;
                }
                return;
            case 20:
                ou9 ou9Var = (ou9) this.b;
                jxb jxbVar2 = (jxb) this.c;
                if (ou9Var.w || !ou9Var.S) {
                    return;
                }
                qe4.b("[LivePlayer] rejoin failed: " + jxbVar2.text);
                ou9Var.K();
                return;
            case 21:
                m59 m59Var = (m59) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ou9 ou9Var2 = (ou9) m59Var.b;
                if (ou9Var2.w) {
                    return;
                }
                if (arrayList6.isEmpty()) {
                    ou9Var2.C(true);
                    return;
                }
                ou9Var2.C(false);
                if (ou9Var2.y == null) {
                    azb azbVar2 = new azb();
                    ou9Var2.y = azbVar2;
                    azbVar2.peer = gg7.w1(ou9Var2.e).C1(ou9Var2.b);
                    ou9Var2.y.video = new yyb();
                    zyb zybVar2 = new zyb();
                    zybVar2.semantics = "SIM";
                    int size3 = arrayList6.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList6.get(i3);
                        i3++;
                        zybVar2.sources.add(Integer.valueOf(((czb) obj3).channel));
                    }
                    ou9Var2.y.video.source_groups.add(zybVar2);
                    xyb xybVar2 = ou9Var2.y;
                    xybVar2.video.endpoint = "unified";
                    xybVar2.videoEndpoint = "unified";
                    return;
                }
                return;
            case 22:
                px9 px9Var = (px9) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((wi7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e5) {
                    qe4.g(e5, true);
                }
                pm.h3(new lx9(px9Var, b3));
                return;
            case 23:
                lz9 lz9Var = (lz9) this.b;
                String str5 = (String) this.c;
                lz9Var.M = str5;
                if (lz9Var.r) {
                    lz9Var.f.g(str5, true, false, lz9Var.s, lz9Var.w, lz9Var.y, lz9Var.x, -1, 1);
                }
                int i14 = zhf.w0;
                ArrayList arrayList7 = new ArrayList(uv2.r(i14).i0);
                lz9Var.H = true;
                int i15 = lz9Var.J;
                lz9Var.J = i15 + 1;
                lz9Var.I = i15;
                lz9Var.f();
                Utilities.g.b(new o01((Object) lz9Var, (Object) str5, i15, (Object) arrayList7, i14, (byte) 8));
                return;
            case 24:
                sz9 sz9Var = (sz9) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                int i16 = sz9Var.m;
                try {
                    wi7.c0(i16).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = wi7.c0(i16).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList8.size() && i2 != 100) {
                            qz9 qz9Var = (qz9) arrayList8.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, qz9Var.a);
                            executeFast2.bindInteger(2, qz9Var.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList8.size() > 100) {
                        SQLitePreparedStatement executeFast3 = wi7.c0(i16).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList8.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((qz9) arrayList8.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    wi7.c0(i16).b.commitTransaction();
                    return;
                } catch (Exception e6) {
                    qe4.g(e6, true);
                    return;
                }
            case 25:
                e1a e1aVar = (e1a) this.b;
                ewc ewcVar = (ewc) this.c;
                ArrayList arrayList9 = e1aVar.O;
                if (arrayList9.isEmpty() || (indexOf = arrayList9.indexOf(ewcVar)) < 0 || (K = e1aVar.K()) >= e1aVar.b()) {
                    return;
                }
                arrayList9.remove(indexOf);
                e1aVar.s(K + 1 + indexOf);
                int size4 = e1aVar.n0.e.size();
                int size5 = arrayList9.size();
                if (e1aVar.K0) {
                    size4 = Math.min(3, size4);
                }
                if (size5 + size4 <= 0) {
                    e1aVar.s(K);
                    return;
                }
                return;
            case 26:
                e1a e1aVar2 = (e1a) this.b;
                jl3 jl3Var = (jl3) this.c;
                e1aVar2.S();
                j41.b0(jl3Var).c(rf6.M0(2131754481, null)).j();
                return;
            case 27:
                t1a t1aVar = (t1a) this.b;
                fac facVar = (fac) this.c;
                facVar.send_state = 2;
                t1aVar.getNotificationCenter().k(23, Integer.valueOf(facVar.id));
                t1aVar.getSendMessagesHelper().c0(facVar.id);
                t1aVar.getSendMessagesHelper().h0(facVar.id, false);
                return;
            case 28:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                li8 li8Var = (li8) this.c;
                secretMediaViewer.O = false;
                li8Var.a.t0(false, true);
                return;
            default:
                ((SecretMediaViewer) ((xc9) this.b).c).i((File) this.c);
                return;
        }
    }
}
