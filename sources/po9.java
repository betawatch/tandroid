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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class po9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ po9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:342|343|344|(3:391|392|(10:394|395|(2:386|387)|348|(1:350)|351|352|353|(1:(1:356))(7:358|359|360|361|362|363|364)|357))|346|(0)|348|(0)|351|352|353|(0)(0)|357) */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0981, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0982, code lost:
    
        ug4.g(r0, true);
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
                qo9 qo9Var = (qo9) this.b;
                TLObject tLObject = (TLObject) this.c;
                qo9Var.a2 = false;
                qo9Var.b2 = 0;
                w61 w61Var = qo9Var.Z1;
                w61Var.setLoading(false);
                if (!(tLObject instanceof tdd)) {
                    nm.F3(4.0f, w61Var, null);
                    return;
                }
                qoc qocVar = ((tdd) tLObject).result;
                if (qocVar == null) {
                    nm.F3(4.0f, w61Var, null);
                    return;
                }
                qo9Var.c2 = qocVar;
                qo9Var.W1.set(qocVar);
                w61Var.i(fj6.M0(2131754014, null), true, true);
                qo9Var.U0();
                f8f f8fVar = qo9Var.T1;
                if (f8fVar != null) {
                    f8fVar.O(true);
                    return;
                }
                return;
            case 1:
                fs9 fs9Var = (fs9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = nm.V0(uri);
                } catch (Exception e) {
                    ug4.g(e, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !oq1.u(str)) {
                    try {
                        query = fs9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e2) {
                        e = e2;
                        str2 = null;
                        ug4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = fs9Var.getContext().getContentResolver().openInputStream(uri);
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
                                        ug4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = fs9Var.getContext().getContentResolver().openInputStream(uri);
                                        if (openInputStream == null) {
                                        }
                                        str = r8;
                                        if (TextUtils.isEmpty(str)) {
                                        }
                                    }
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = "document_" + apa.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = fs9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file = new File(pg4.B(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        try {
                                            nm.D(openInputStream, fileOutputStream);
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
                    openInputStream = fs9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = r8;
                }
                if (TextUtils.isEmpty(str) || !oq1.u(str)) {
                    return;
                }
                nm.h3(new po9(fs9Var, str, b2));
                return;
            case 2:
                ((fs9) this.b).g2((String) this.c);
                return;
            case 3:
                fs9 fs9Var2 = (fs9) this.b;
                rq9 rq9Var = (rq9) this.c;
                long j = rq9Var.a;
                int i5 = rq9Var.d;
                int i6 = rq9Var.c;
                ArrayList arrayList = fs9Var2.w3;
                int i7 = 0;
                while (true) {
                    if (i7 >= arrayList.size()) {
                        i7 = -1;
                    } else if (((nm0) arrayList.get(i7)).a != j) {
                        i7++;
                    }
                }
                if (i7 >= 0) {
                    KeyEvent.Callback m = fs9Var2.i3.m(i7);
                    if (m instanceof bw9) {
                        bw9 bw9Var = (bw9) m;
                        bw9Var.A();
                        wp9 editText = bw9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i6, length)), Math.max(0, Math.min(i5, length)));
                        return;
                    }
                    if (!(m instanceof ov9)) {
                        if (m instanceof dp9) {
                            wp9 captionEditText = ((dp9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i6, length2)), Math.max(0, Math.min(i5, length2)));
                            return;
                        }
                        return;
                    }
                    ov9 ov9Var = (ov9) m;
                    wp9 m2 = ov9Var.m(rq9Var.b);
                    if (m2 == null) {
                        m2 = ov9Var.m(0);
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
                wr9 wr9Var = (wr9) this.b;
                nm0 nm0Var = (nm0) this.c;
                r8 = nm0Var != null ? wr9Var.e.L1(nm0Var) : null;
                if (r8 instanceof bw9) {
                    bw9 bw9Var2 = (bw9) r8;
                    bw9Var2.A();
                    bw9Var2.getEditText().setSelection(bw9Var2.getEditText().length());
                    return;
                }
                return;
            case 5:
                it9 it9Var = (it9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = it9Var.e;
                boolean z2 = it9Var.d;
                ht9 ht9Var = it9Var.s;
                if (it9Var.x) {
                    return;
                }
                it9Var.H = 0;
                if (it9Var.c || z2 || z) {
                    if ((tLObject2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                it9Var.y = true;
                                it9Var.e();
                                ht9Var.f(document);
                                return;
                            } else {
                                it9Var.y = true;
                                it9Var.e();
                                ht9Var.d(document);
                                return;
                            }
                        }
                        int i8 = it9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            it9Var.y = true;
                            it9Var.e();
                            ht9Var.a();
                            return;
                        }
                        it9Var.y = true;
                        it9Var.e();
                        if (!TextUtils.isEmpty(it9Var.J) && dc7.k3(document) && (y = pg4.y(document.thumbs, ex7.q5, false, null, false)) != null) {
                            pg4.I(i8).h0(it9Var.J, y);
                            File file2 = new File(it9Var.J);
                            pg4.I(i8);
                            nm.F(file2, pg4.M(y, null, true, true));
                        }
                        ht9Var.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo) != null) {
                    it9Var.y = true;
                    it9Var.e();
                    ht9Var.c(photo);
                    return;
                }
                it9Var.y = true;
                it9Var.e();
                ht9Var.a();
                return;
            case 6:
                it9 it9Var2 = (it9) this.b;
                String str3 = (String) this.c;
                if (it9Var2.x || it9Var2.y) {
                    return;
                }
                it9Var2.a(str3);
                return;
            case 7:
                rv9 m3 = ((ov9) this.b).w.m((ikc) this.c);
                if (m3 != null) {
                    wp9 wp9Var = m3.a;
                    wp9Var.P();
                    wp9Var.setSelection(wp9Var.length());
                    return;
                }
                return;
            case 8:
                ow9 ow9Var = (ow9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof c7d) {
                        ow9Var.f(true);
                    } else if (tLObject3 instanceof b7d) {
                        b7d b7dVar = (b7d) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = b7dVar.ringtones;
                        ArrayList arrayList3 = ow9Var.e;
                        if (!ow9Var.f) {
                            ow9Var.f(false);
                            ow9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = arrayList3.get(i9);
                            i9++;
                            nw9 nw9Var = (nw9) obj;
                            if (nw9Var.b != null && (document2 = nw9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), nw9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = ow9Var.d();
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
                            nw9 nw9Var2 = new nw9();
                            nw9Var2.a = document4;
                            nw9Var2.b = str4;
                            int i11 = ow9Var.d;
                            ow9Var.d = i11 + 1;
                            nw9Var2.c = i11;
                            arrayList3.add(nw9Var2);
                        }
                        edit.apply();
                        ex7.f(ow9Var.c).k(ex7.n5, new Object[0]);
                        SharedPreferences.Editor edit2 = ow9Var.d().edit();
                        long j2 = b7dVar.hash;
                        ow9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        ow9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    ow9Var.b();
                    return;
                }
                return;
            case 9:
                ow9 ow9Var2 = (ow9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                while (b3 < arrayList4.size()) {
                    nw9 nw9Var3 = (nw9) arrayList4.get(b3);
                    if (nw9Var3 != null && ((TextUtils.isEmpty(nw9Var3.b) || !new File(nw9Var3.b).exists()) && (document3 = nw9Var3.a) != null)) {
                        pg4.I(ow9Var2.c);
                        File L = pg4.L(document3);
                        if (L == null || !L.exists()) {
                            nm.h3(new po9(ow9Var2, document3, (byte) 10));
                        }
                    }
                    b3++;
                }
                return;
            case 10:
                ow9 ow9Var3 = (ow9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                pg4.I(ow9Var3.c).a0(document5, document5, 0, 0);
                return;
            case 11:
                pw9 pw9Var = (pw9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i12 = pw9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    ex7.e().k(ex7.Y4, 4, fj6.a0("TooLongError", null, 2131743455, new Object[0]), fj6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(mk7.w1(i12).r4.k1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    ex7.e().k(ex7.Y4, 4, fj6.a0("TooLargeError", null, 2131743456, new Object[0]), fj6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(mk7.w1(i12).r4.j1.f() / 1024)));
                    return;
                } else {
                    ex7.e().k(ex7.Y4, 4, fj6.a0("InvalidFormatError", null, 2131748823, new Object[0]), fj6.M0(2131751026, null));
                    return;
                }
            case 12:
                ix9 ix9Var = (ix9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                ix9Var.f();
                kx9 kx9Var = ix9Var.w;
                if (kx9Var != null) {
                    long r = kx9Var.r();
                    yx9 yx9Var = ix9Var.v;
                    if (yx9Var != null && r != Long.MAX_VALUE) {
                        yx9Var.A = Math.max(0L, r) * 1000;
                        Handler handler = yx9Var.E;
                        if (handler != null) {
                            handler.removeCallbacks(yx9Var.d1);
                        }
                    }
                }
                ix9Var.m(ix9Var.P());
                kx9 kx9Var2 = ix9Var.w;
                if (kx9Var2 != null) {
                    kx9Var2.w();
                    ix9Var.w = null;
                }
                if (ix9Var.A0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                ix9Var.j.b("release waits for camera open results: pending=" + ix9Var.A0);
                ix9Var.B0 = handlerThread;
                return;
            case 13:
                ((ix9) this.b).d0((cz9) this.c);
                return;
            case 14:
                yx9 yx9Var2 = (yx9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                yx9Var2.getClass();
                try {
                    try {
                        yx9Var2.p();
                        yx9Var2.W0 = true;
                    } finally {
                        countDownLatch.countDown();
                    }
                } catch (RuntimeException e4) {
                    yx9Var2.c1 = e4;
                    yx9Var2.v();
                }
                return;
            case 15:
                nd1 nd1Var = (nd1) this.b;
                uz9 uz9Var = (uz9) this.c;
                oy9 oy9Var = nd1Var.a;
                byte b4 = 15;
                if (uz9Var.getWidth() <= 0) {
                    oy9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new um9(nd1Var, b4)).start();
                    return;
                }
                float width = uz9Var.getWidth() / oy9Var.getWidth();
                ValueAnimator valueAnimator = nd1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                nd1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                nd1Var.x.addUpdateListener(new gn(nd1Var, oy9Var.getScaleX(), width, ((uz9Var.getWidth() / 2.0f) + uz9Var.getX()) - ((oy9Var.getWidth() / 2.0f) + oy9Var.getX()), ((uz9Var.getHeight() / 2.0f) + uz9Var.getY()) - ((oy9Var.getHeight() / 2.0f) + oy9Var.getY()), (byte) 4));
                nd1Var.x.addListener(new wa8((Object) nd1Var, (Object) uz9Var, b4));
                nd1Var.x.setDuration(320L);
                nd1Var.x.setInterpolator(i63.h);
                nd1Var.w = uz9Var;
                nd1Var.x.start();
                return;
            case 16:
                v87 v87Var = (v87) this.b;
                cz9 cz9Var = (cz9) this.c;
                iz9 iz9Var = (iz9) v87Var.b;
                iz9Var.Z++;
                iz9Var.D = true;
                iz9Var.o.b("camera switch started: target=" + cz9Var);
                s sVar = (s) iz9Var.d.a;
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
                sVar.k0.addListener(new qo(sVar, i13, b));
                sVar.k0.start();
                ug4.b("RoundVideo camera flip started: facing=" + cz9Var + ", minimumDurationMs=580");
                sVar.a0();
                iz9Var.v();
                return;
            case 17:
                g0a g0aVar = (g0a) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (g0aVar.w || g0aVar.S != nativeInstance) {
                    return;
                }
                ug4.b("[LivePlayer] broadcast asks to rejoin");
                g0aVar.c0 = true;
                g0aVar.S.resetGroupInstance(true, false);
                return;
            case 18:
                g0a g0aVar2 = (g0a) this.b;
                g0aVar2.d0 = (String) this.c;
                g0aVar2.N();
                return;
            case 19:
                xa8 xa8Var = (xa8) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                g0a g0aVar3 = (g0a) xa8Var.b;
                if (g0aVar3.w) {
                    return;
                }
                if (arrayList5.isEmpty()) {
                    g0aVar3.C(true);
                    return;
                }
                if (g0aVar3.y == null) {
                    x3c x3cVar = new x3c();
                    g0aVar3.y = x3cVar;
                    x3cVar.peer = mk7.w1(g0aVar3.e).C1(g0aVar3.b);
                    g0aVar3.y.video = new v3c();
                    w3c w3cVar = new w3c();
                    w3cVar.semantics = "SIM";
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        w3cVar.sources.add(Integer.valueOf(((z3c) obj2).channel));
                    }
                    g0aVar3.y.video.source_groups.add(w3cVar);
                    u3c u3cVar = g0aVar3.y;
                    u3cVar.video.endpoint = "unified";
                    u3cVar.videoEndpoint = "unified";
                    return;
                }
                return;
            case 20:
                m0a m0aVar = (m0a) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (m0aVar.w || !m0aVar.S) {
                    return;
                }
                ug4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                m0aVar.K();
                return;
            case 21:
                h39 h39Var = (h39) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                m0a m0aVar2 = (m0a) h39Var.b;
                if (m0aVar2.w) {
                    return;
                }
                if (arrayList6.isEmpty()) {
                    m0aVar2.C(true);
                    return;
                }
                m0aVar2.C(false);
                if (m0aVar2.y == null) {
                    x3c x3cVar2 = new x3c();
                    m0aVar2.y = x3cVar2;
                    x3cVar2.peer = mk7.w1(m0aVar2.e).C1(m0aVar2.b);
                    m0aVar2.y.video = new v3c();
                    w3c w3cVar2 = new w3c();
                    w3cVar2.semantics = "SIM";
                    int size3 = arrayList6.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList6.get(i3);
                        i3++;
                        w3cVar2.sources.add(Integer.valueOf(((z3c) obj3).channel));
                    }
                    m0aVar2.y.video.source_groups.add(w3cVar2);
                    u3c u3cVar2 = m0aVar2.y;
                    u3cVar2.video.endpoint = "unified";
                    u3cVar2.videoEndpoint = "unified";
                    return;
                }
                return;
            case 22:
                n3a n3aVar = (n3a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((cn7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e5) {
                    ug4.g(e5, true);
                }
                nm.h3(new j3a(n3aVar, b3));
                return;
            case 23:
                j5a j5aVar = (j5a) this.b;
                String str5 = (String) this.c;
                j5aVar.M = str5;
                if (j5aVar.r) {
                    j5aVar.f.g(str5, true, false, j5aVar.s, j5aVar.w, j5aVar.y, j5aVar.x, -1, 1);
                }
                int i14 = t9f.w0;
                ArrayList arrayList7 = new ArrayList(jx2.r(i14).i0);
                j5aVar.H = true;
                int i15 = j5aVar.J;
                j5aVar.J = i15 + 1;
                j5aVar.I = i15;
                j5aVar.f();
                Utilities.g.b(new z01((Object) j5aVar, (Object) str5, i15, (Object) arrayList7, i14, (byte) 8));
                return;
            case 24:
                q5a q5aVar = (q5a) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                int i16 = q5aVar.m;
                try {
                    cn7.c0(i16).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = cn7.c0(i16).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList8.size() && i2 != 100) {
                            o5a o5aVar = (o5a) arrayList8.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, o5aVar.a);
                            executeFast2.bindInteger(2, o5aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList8.size() > 100) {
                        SQLitePreparedStatement executeFast3 = cn7.c0(i16).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList8.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((o5a) arrayList8.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    cn7.c0(i16).b.commitTransaction();
                    return;
                } catch (Exception e6) {
                    ug4.g(e6, true);
                    return;
                }
            case 25:
                e7a e7aVar = (e7a) this.b;
                vrc vrcVar = (vrc) this.c;
                ArrayList arrayList9 = e7aVar.O;
                if (arrayList9.isEmpty() || (indexOf = arrayList9.indexOf(vrcVar)) < 0 || (K = e7aVar.K()) >= e7aVar.b()) {
                    return;
                }
                arrayList9.remove(indexOf);
                e7aVar.s(K + 1 + indexOf);
                int size4 = e7aVar.n0.e.size();
                int size5 = arrayList9.size();
                if (e7aVar.K0) {
                    size4 = Math.min(3, size4);
                }
                if (size5 + size4 <= 0) {
                    e7aVar.s(K);
                    return;
                }
                return;
            case 26:
                e7a e7aVar2 = (e7a) this.b;
                an3 an3Var = (an3) this.c;
                e7aVar2.S();
                v41.b0(an3Var).c(fj6.M0(2131754481, null)).j();
                return;
            case 27:
                t7a t7aVar = (t7a) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                message.send_state = 2;
                t7aVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                t7aVar.getSendMessagesHelper().c0(message.id);
                t7aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 28:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                gn8 gn8Var = (gn8) this.c;
                secretMediaViewer.O = false;
                gn8Var.a.t0(false, true);
                return;
            default:
                ((SecretMediaViewer) ((uk9) this.b).c).i((File) this.c);
                return;
        }
    }
}
