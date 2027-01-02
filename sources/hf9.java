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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hf9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:342|343|344|(3:391|392|(10:394|395|(2:386|387)|348|(1:350)|351|352|353|(1:(1:356))(7:358|359|360|361|362|363|364)|357))|346|(0)|348|(0)|351|352|353|(0)(0)|357) */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0981, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0982, code lost:
    
        xc4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:336:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:341:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x092c  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0932 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x08ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        InputStream openInputStream;
        Cursor query;
        dsb dsbVar;
        qnc y;
        TLRPC.Photo photo;
        dsb dsbVar2;
        dsb dsbVar3;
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
                if9 if9Var = (if9) this.b;
                TLObject tLObject = (TLObject) this.c;
                if9Var.a2 = false;
                if9Var.b2 = 0;
                e61 e61Var = if9Var.Z1;
                e61Var.setLoading(false);
                if (!(tLObject instanceof emd)) {
                    pm.F3(4.0f, e61Var, null);
                    return;
                }
                prc prcVar = ((emd) tLObject).result;
                if (prcVar == null) {
                    pm.F3(4.0f, e61Var, null);
                    return;
                }
                if9Var.c2 = prcVar;
                if9Var.W1.set(prcVar);
                e61Var.i(md6.M0(2131754014, null), true, true);
                if9Var.U0();
                jgf jgfVar = if9Var.T1;
                if (jgfVar != null) {
                    jgfVar.O(true);
                    return;
                }
                return;
            case 1:
                ni9 ni9Var = (ni9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = pm.V0(uri);
                } catch (Exception e) {
                    xc4.g(e, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !op1.u(str)) {
                    try {
                        query = ni9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e2) {
                        e = e2;
                        str2 = null;
                        xc4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = ni9Var.getContext().getContentResolver().openInputStream(uri);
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
                                        xc4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = ni9Var.getContext().getContentResolver().openInputStream(uri);
                                        if (openInputStream == null) {
                                        }
                                        str = r8;
                                        if (TextUtils.isEmpty(str)) {
                                        }
                                    }
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = "document_" + yda.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = ni9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file = new File(sc4.B(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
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
                        } finally {
                        }
                    }
                    str2 = null;
                    if (query != null) {
                    }
                    if (TextUtils.isEmpty(str2)) {
                    }
                    String replace222 = str2.replace('/', '_').replace('\\', '_');
                    openInputStream = ni9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = r8;
                }
                if (TextUtils.isEmpty(str) || !op1.u(str)) {
                    return;
                }
                pm.h3(new hf9(ni9Var, str, b2));
                return;
            case 2:
                ((ni9) this.b).h2((String) this.c);
                return;
            case 3:
                ni9 ni9Var2 = (ni9) this.b;
                dh9 dh9Var = (dh9) this.c;
                long j = dh9Var.a;
                int i5 = dh9Var.d;
                int i6 = dh9Var.c;
                ArrayList arrayList = ni9Var2.w3;
                int i7 = 0;
                while (true) {
                    if (i7 >= arrayList.size()) {
                        i7 = -1;
                    } else if (((em0) arrayList.get(i7)).a != j) {
                        i7++;
                    }
                }
                if (i7 >= 0) {
                    KeyEvent.Callback m = ni9Var2.i3.m(i7);
                    if (m instanceof wl9) {
                        wl9 wl9Var = (wl9) m;
                        wl9Var.A();
                        kg9 editText = wl9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i6, length)), Math.max(0, Math.min(i5, length)));
                        return;
                    }
                    if (!(m instanceof nl9)) {
                        if (m instanceof tf9) {
                            kg9 captionEditText = ((tf9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i6, length2)), Math.max(0, Math.min(i5, length2)));
                            return;
                        }
                        return;
                    }
                    nl9 nl9Var = (nl9) m;
                    kg9 m2 = nl9Var.m(dh9Var.b);
                    if (m2 == null) {
                        m2 = nl9Var.m(0);
                    }
                    if (m2 != null) {
                        m2.P();
                        int length3 = m2.length();
                        m2.setSelection(Math.max(0, Math.min(i6, length3)), Math.max(0, Math.min(i5, length3)));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                gi9 gi9Var = (gi9) this.b;
                em0 em0Var = (em0) this.c;
                r8 = em0Var != null ? gi9Var.e.L1(em0Var) : null;
                if (r8 instanceof wl9) {
                    wl9 wl9Var2 = (wl9) r8;
                    wl9Var2.A();
                    wl9Var2.getEditText().setSelection(wl9Var2.getEditText().length());
                    return;
                }
                return;
            case 5:
                oj9 oj9Var = (oj9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = oj9Var.e;
                boolean z2 = oj9Var.d;
                nj9 nj9Var = oj9Var.s;
                if (oj9Var.x) {
                    return;
                }
                oj9Var.H = 0;
                if (oj9Var.c || z2 || z) {
                    if ((tLObject2 instanceof kec) && (dsbVar = ((kec) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                oj9Var.y = true;
                                oj9Var.e();
                                nj9Var.k(dsbVar);
                                return;
                            } else {
                                oj9Var.y = true;
                                oj9Var.e();
                                nj9Var.j(dsbVar);
                                return;
                            }
                        }
                        int i8 = oj9Var.a;
                        if (dsbVar.id == 0 || dsbVar.access_hash == 0) {
                            oj9Var.y = true;
                            oj9Var.e();
                            nj9Var.d();
                            return;
                        }
                        oj9Var.y = true;
                        oj9Var.e();
                        if (!TextUtils.isEmpty(oj9Var.J) && n57.k3(dsbVar) && (y = sc4.y(dsbVar.thumbs, jq7.q5, false, null, false)) != null) {
                            sc4.I(i8).h0(oj9Var.J, y);
                            File file2 = new File(oj9Var.J);
                            sc4.I(i8);
                            pm.F(file2, sc4.M(y, null, true, true));
                        }
                        nj9Var.g(dsbVar);
                        return;
                    }
                } else if ((tLObject2 instanceof zec) && (photo = ((zec) tLObject2).photo) != null) {
                    oj9Var.y = true;
                    oj9Var.e();
                    nj9Var.e(photo);
                    return;
                }
                oj9Var.y = true;
                oj9Var.e();
                nj9Var.d();
                return;
            case 6:
                oj9 oj9Var2 = (oj9) this.b;
                String str3 = (String) this.c;
                if (oj9Var2.x || oj9Var2.y) {
                    return;
                }
                oj9Var2.a(str3);
                return;
            case 7:
                ql9 m3 = ((nl9) this.b).w.m((dlc) this.c);
                if (m3 != null) {
                    kg9 kg9Var = m3.a;
                    kg9Var.P();
                    kg9Var.setSelection(kg9Var.length());
                    return;
                }
                return;
            case 8:
                im9 im9Var = (im9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof hfd) {
                        im9Var.f(true);
                    } else if (tLObject3 instanceof gfd) {
                        gfd gfdVar = (gfd) tLObject3;
                        ArrayList<dsb> arrayList2 = gfdVar.ringtones;
                        ArrayList arrayList3 = im9Var.e;
                        if (!im9Var.f) {
                            im9Var.f(false);
                            im9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = arrayList3.get(i9);
                            i9++;
                            hm9 hm9Var = (hm9) obj;
                            if (hm9Var.b != null && (dsbVar2 = hm9Var.a) != null) {
                                hashMap.put(Long.valueOf(dsbVar2.id), hm9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = im9Var.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList2.size());
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            dsb dsbVar4 = arrayList2.get(i10);
                            String str4 = (String) hashMap.get(Long.valueOf(dsbVar4.id));
                            SerializedData serializedData = new SerializedData(dsbVar4.getObjectSize());
                            dsbVar4.serializeToStream(serializedData);
                            edit.putString("tone_document" + i10, Utilities.f(serializedData.toByteArray()));
                            if (str4 != null) {
                                edit.putString("tone_local_path" + i10, str4);
                            }
                            hm9 hm9Var2 = new hm9();
                            hm9Var2.a = dsbVar4;
                            hm9Var2.b = str4;
                            int i11 = im9Var.d;
                            im9Var.d = i11 + 1;
                            hm9Var2.c = i11;
                            arrayList3.add(hm9Var2);
                        }
                        edit.apply();
                        jq7.f(im9Var.c).k(jq7.n5, new Object[0]);
                        SharedPreferences.Editor edit2 = im9Var.d().edit();
                        long j2 = gfdVar.hash;
                        im9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        im9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    im9Var.b();
                    return;
                }
                return;
            case 9:
                im9 im9Var2 = (im9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                while (b3 < arrayList4.size()) {
                    hm9 hm9Var3 = (hm9) arrayList4.get(b3);
                    if (hm9Var3 != null && ((TextUtils.isEmpty(hm9Var3.b) || !new File(hm9Var3.b).exists()) && (dsbVar3 = hm9Var3.a) != null)) {
                        sc4.I(im9Var2.c);
                        File L = sc4.L(dsbVar3);
                        if (L == null || !L.exists()) {
                            pm.h3(new hf9(im9Var2, dsbVar3, (byte) 10));
                        }
                    }
                    b3++;
                }
                return;
            case 10:
                im9 im9Var3 = (im9) this.b;
                dsb dsbVar5 = (dsb) this.c;
                sc4.I(im9Var3.c).a0(dsbVar5, dsbVar5, 0, 0);
                return;
            case 11:
                jm9 jm9Var = (jm9) this.b;
                bvb bvbVar = (bvb) this.c;
                int i12 = jm9Var.a;
                if (bvbVar.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    jq7.e().k(jq7.Y4, 4, md6.a0("TooLongError", null, 2131743391, new Object[0]), md6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(rd7.w1(i12).r4.k1.f())));
                    return;
                } else if (bvbVar.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    jq7.e().k(jq7.Y4, 4, md6.a0("TooLargeError", null, 2131743392, new Object[0]), md6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(rd7.w1(i12).r4.j1.f() / 1024)));
                    return;
                } else {
                    jq7.e().k(jq7.Y4, 4, md6.a0("InvalidFormatError", null, 2131748823, new Object[0]), md6.M0(2131751026, null));
                    return;
                }
            case 12:
                cn9 cn9Var = (cn9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                cn9Var.f();
                en9 en9Var = cn9Var.w;
                if (en9Var != null) {
                    long r = en9Var.r();
                    rn9 rn9Var = cn9Var.v;
                    if (rn9Var != null && r != Long.MAX_VALUE) {
                        rn9Var.A = Math.max(0L, r) * 1000;
                        Handler handler = rn9Var.E;
                        if (handler != null) {
                            handler.removeCallbacks(rn9Var.d1);
                        }
                    }
                }
                cn9Var.m(cn9Var.P());
                en9 en9Var2 = cn9Var.w;
                if (en9Var2 != null) {
                    en9Var2.w();
                    cn9Var.w = null;
                }
                if (cn9Var.A0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                cn9Var.j.b("release waits for camera open results: pending=" + cn9Var.A0);
                cn9Var.B0 = handlerThread;
                return;
            case 13:
                ((cn9) this.b).d0((vo9) this.c);
                return;
            case 14:
                rn9 rn9Var2 = (rn9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                rn9Var2.getClass();
                try {
                    try {
                        rn9Var2.p();
                        rn9Var2.W0 = true;
                    } finally {
                        countDownLatch.countDown();
                    }
                } catch (RuntimeException e4) {
                    rn9Var2.c1 = e4;
                    rn9Var2.v();
                }
                return;
            case 15:
                sc1 sc1Var = (sc1) this.b;
                np9 np9Var = (np9) this.c;
                go9 go9Var = sc1Var.a;
                if (np9Var.getWidth() <= 0) {
                    go9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new vf9(sc1Var, (byte) 11)).start();
                    return;
                }
                float width = np9Var.getWidth() / go9Var.getWidth();
                ValueAnimator valueAnimator = sc1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                sc1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                sc1Var.x.addUpdateListener(new in(sc1Var, go9Var.getScaleX(), width, ((np9Var.getWidth() / 2.0f) + np9Var.getX()) - ((go9Var.getWidth() / 2.0f) + go9Var.getX()), ((np9Var.getHeight() / 2.0f) + np9Var.getY()) - ((go9Var.getHeight() / 2.0f) + go9Var.getY()), (byte) 4));
                sc1Var.x.addListener(new t38((Object) sc1Var, (Object) np9Var, (byte) 15));
                sc1Var.x.setDuration(320L);
                sc1Var.x.setInterpolator(q33.h);
                sc1Var.w = np9Var;
                sc1Var.x.start();
                return;
            case 16:
                dk8 dk8Var = (dk8) this.b;
                vo9 vo9Var = (vo9) this.c;
                bp9 bp9Var = (bp9) dk8Var.b;
                bp9Var.Z++;
                bp9Var.D = true;
                bp9Var.o.b("camera switch started: target=" + vo9Var);
                s sVar = (s) bp9Var.d.b;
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
                xc4.b("RoundVideo camera flip started: facing=" + vo9Var + ", minimumDurationMs=580");
                sVar.a0();
                bp9Var.v();
                return;
            case 17:
                zp9 zp9Var = (zp9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (zp9Var.w || zp9Var.S != nativeInstance) {
                    return;
                }
                xc4.b("[LivePlayer] broadcast asks to rejoin");
                zp9Var.c0 = true;
                zp9Var.S.resetGroupInstance(true, false);
                return;
            case 18:
                zp9 zp9Var2 = (zp9) this.b;
                zp9Var2.d0 = (String) this.c;
                zp9Var2.N();
                return;
            case 19:
                vm7 vm7Var = (vm7) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                zp9 zp9Var3 = (zp9) vm7Var.b;
                if (zp9Var3.w) {
                    return;
                }
                if (arrayList5.isEmpty()) {
                    zp9Var3.C(true);
                    return;
                }
                if (zp9Var3.y == null) {
                    swb swbVar = new swb();
                    zp9Var3.y = swbVar;
                    swbVar.peer = rd7.w1(zp9Var3.e).C1(zp9Var3.b);
                    zp9Var3.y.video = new qwb();
                    rwb rwbVar = new rwb();
                    rwbVar.semantics = "SIM";
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        rwbVar.sources.add(Integer.valueOf(((uwb) obj2).channel));
                    }
                    zp9Var3.y.video.source_groups.add(rwbVar);
                    pwb pwbVar = zp9Var3.y;
                    pwbVar.video.endpoint = "unified";
                    pwbVar.videoEndpoint = "unified";
                    return;
                }
                return;
            case 20:
                fq9 fq9Var = (fq9) this.b;
                bvb bvbVar2 = (bvb) this.c;
                if (fq9Var.w || !fq9Var.S) {
                    return;
                }
                xc4.b("[LivePlayer] rejoin failed: " + bvbVar2.text);
                fq9Var.K();
                return;
            case 21:
                mq6 mq6Var = (mq6) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                fq9 fq9Var2 = (fq9) mq6Var.b;
                if (fq9Var2.w) {
                    return;
                }
                if (arrayList6.isEmpty()) {
                    fq9Var2.C(true);
                    return;
                }
                fq9Var2.C(false);
                if (fq9Var2.y == null) {
                    swb swbVar2 = new swb();
                    fq9Var2.y = swbVar2;
                    swbVar2.peer = rd7.w1(fq9Var2.e).C1(fq9Var2.b);
                    fq9Var2.y.video = new qwb();
                    rwb rwbVar2 = new rwb();
                    rwbVar2.semantics = "SIM";
                    int size3 = arrayList6.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList6.get(i3);
                        i3++;
                        rwbVar2.sources.add(Integer.valueOf(((uwb) obj3).channel));
                    }
                    fq9Var2.y.video.source_groups.add(rwbVar2);
                    pwb pwbVar2 = fq9Var2.y;
                    pwbVar2.video.endpoint = "unified";
                    pwbVar2.videoEndpoint = "unified";
                    return;
                }
                return;
            case 22:
                ht9 ht9Var = (ht9) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((hg7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e5) {
                    xc4.g(e5, true);
                }
                pm.h3(new dt9(ht9Var, b3));
                return;
            case 23:
                ut2 ut2Var = (ut2) this.b;
                String str5 = (String) this.c;
                ut2Var.L = str5;
                if (ut2Var.r) {
                    ut2Var.f.g(str5, true, false, ut2Var.s, ut2Var.w, ut2Var.x, true, -1, 1);
                }
                int i14 = yhf.w0;
                ArrayList arrayList7 = new ArrayList(wu2.r(i14).i0);
                ut2Var.y = true;
                int i15 = ut2Var.I;
                ut2Var.I = i15 + 1;
                ut2Var.H = i15;
                ut2Var.f();
                Utilities.g.b(new j01((Object) ut2Var, (Object) str5, i15, (Object) arrayList7, i14, (byte) 8));
                return;
            case 24:
                jv9 jv9Var = (jv9) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                int i16 = jv9Var.m;
                try {
                    hg7.c0(i16).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = hg7.c0(i16).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList8.size() && i2 != 100) {
                            hv9 hv9Var = (hv9) arrayList8.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, hv9Var.a);
                            executeFast2.bindInteger(2, hv9Var.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList8.size() > 100) {
                        SQLitePreparedStatement executeFast3 = hg7.c0(i16).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList8.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((hv9) arrayList8.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    hg7.c0(i16).b.commitTransaction();
                    return;
                } catch (Exception e6) {
                    xc4.g(e6, true);
                    return;
                }
            case 25:
                uw9 uw9Var = (uw9) this.b;
                bwc bwcVar = (bwc) this.c;
                ArrayList arrayList9 = uw9Var.O;
                if (arrayList9.isEmpty() || (indexOf = arrayList9.indexOf(bwcVar)) < 0 || (K = uw9Var.K()) >= uw9Var.b()) {
                    return;
                }
                arrayList9.remove(indexOf);
                uw9Var.s(K + 1 + indexOf);
                int size4 = uw9Var.n0.e.size();
                int size5 = arrayList9.size();
                if (uw9Var.K0) {
                    size4 = Math.min(3, size4);
                }
                if (size5 + size4 <= 0) {
                    uw9Var.s(K);
                    return;
                }
                return;
            case 26:
                uw9 uw9Var2 = (uw9) this.b;
                dk3 dk3Var = (dk3) this.c;
                uw9Var2.S();
                d41.b0(dk3Var).c(md6.M0(2131754481, null)).j();
                return;
            case 27:
                jx9 jx9Var = (jx9) this.b;
                a9c a9cVar = (a9c) this.c;
                a9cVar.send_state = 2;
                jx9Var.getNotificationCenter().k(23, Integer.valueOf(a9cVar.id));
                jx9Var.getSendMessagesHelper().c0(a9cVar.id);
                jx9Var.getSendMessagesHelper().h0(a9cVar.id, false);
                return;
            case 28:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                rf8 rf8Var = (rf8) this.c;
                secretMediaViewer.O = false;
                rf8Var.a.t0(false, true);
                return;
            default:
                ((SecretMediaViewer) ((lq8) this.b).c).i((File) this.c);
                return;
        }
    }
}
