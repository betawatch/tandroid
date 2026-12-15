// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ek9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:219|220|221|222|(1:224)|234|235|236|(3:283|284|(12:286|287|(2:278|279)|240|(1:242)|243|244|245|(1:(1:248))(7:250|251|252|253|254|255|256)|249|226|(1:232)(2:230|231)))|238|(0)|240|(0)|243|244|245|(0)(0)|249|226|(2:228|232)(1:233)) */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x060f, code lost:
    
        if (r2 == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x06da, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x06db, code lost:
    
        cg4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x068b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0646 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.view.View] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        String str3;
        InputStream openInputStream;
        Cursor query;
        TLRPC.Document document;
        TLRPC.PhotoSize x;
        TLRPC.Photo photo;
        TLRPC.Document document2;
        TLRPC.Document document3;
        byte b = 4;
        byte b2 = 2;
        switch (this.a) {
            case 0:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                ok9 ok9Var = (ok9) viewArr[0];
                ok9Var.b = tL_channels_sponsoredMessageReportResultChooseOption;
                ok9Var.c = null;
                ok9Var.d = null;
                ok9Var.f.h3.O(false);
                return;
            case 1:
                ((ok9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 2:
                Runnable runnable = (Runnable) this.b;
                m41 m41Var = (m41) this.c;
                runnable.run();
                m41Var.c(ii6.M0(2131754481, null)).j();
                return;
            case 3:
                e eVar = (e) this.b;
                uy9 uy9Var = (uy9) this.c;
                m41.b0(eVar).c(ii6.M0(2131754481, null)).j();
                bm.f3(uy9Var);
                return;
            case 4:
                tk9 tk9Var = (tk9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    rfc.a().d.a(tk9Var.h.a.b(nv8.c), 1);
                } catch (Exception unused) {
                }
                return;
            case 5:
                ((z05) this.c).D0(((im9) this.b).e0());
                return;
            case 6:
                z05 z05Var = (z05) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (z05Var.isShowing()) {
                    runnable2.run();
                    return;
                }
                return;
            case 7:
                im9 im9Var = (im9) this.b;
                if (im9Var.J == ((ek9) this.c)) {
                    im9Var.J = null;
                }
                im9Var.c0();
                return;
            case 8:
                im9 im9Var2 = (im9) this.b;
                im9Var2.d.w((xl9) this.c);
                im9Var2.B0();
                return;
            case 9:
                ((sv7) this.b).n((il9) this.c, sv7.I3);
                return;
            case 10:
                ((y25) this.c).a(v75.c(((nl9) this.b).a) ? new k1d() : new yrb());
                return;
            case 11:
                ((ir) this.b).k((Typeface) this.c);
                return;
            case 12:
                ((a53) this.b).onResult((sz4) this.c);
                return;
            case 13:
                rn9 rn9Var = (rn9) this.b;
                TLObject tLObject = (TLObject) this.c;
                rn9Var.X1 = false;
                rn9Var.Y1 = 0;
                o61 o61Var = rn9Var.W1;
                o61Var.setLoading(false);
                if (!(tLObject instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    bm.D3(4.0f, o61Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject).result;
                if (richMessage == null) {
                    bm.D3(4.0f, o61Var, null);
                    return;
                }
                rn9Var.Z1 = richMessage;
                rn9Var.T1.set(richMessage);
                o61Var.i(ii6.M0(2131754046, null), true, true);
                rn9Var.T0();
                tjc tjcVar = rn9Var.Q1;
                if (tjcVar != null) {
                    tjcVar.O(true);
                    return;
                }
                return;
            case 14:
                kr9 kr9Var = (kr9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = bm.U0(uri);
                } catch (Exception e) {
                    cg4.g(e, true);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    boolean u = ds1.u(str);
                    str3 = str;
                    break;
                }
                try {
                    query = kr9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                } catch (Exception e2) {
                    e = e2;
                    str2 = null;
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
                                    cg4.g(e, true);
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    String replace = str2.replace('/', '_').replace('\\', '_');
                                    openInputStream = kr9Var.getContext().getContentResolver().openInputStream(uri);
                                    if (openInputStream != null) {
                                    }
                                    str3 = r9;
                                    if (TextUtils.isEmpty(str3)) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "document_" + hoa.p();
                            }
                            String replace2 = str2.replace('/', '_').replace('\\', '_');
                            openInputStream = kr9Var.getContext().getContentResolver().openInputStream(uri);
                            if (openInputStream != null) {
                                try {
                                    File file = new File(xf4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace2);
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    try {
                                        bm.D(openInputStream, fileOutputStream);
                                        fileOutputStream.close();
                                        String absolutePath = file.getAbsolutePath();
                                        openInputStream.close();
                                        r9 = absolutePath;
                                    } finally {
                                    }
                                } finally {
                                }
                            } else if (openInputStream != null) {
                                openInputStream.close();
                            }
                            str3 = r9;
                            if (TextUtils.isEmpty(str3) || !ds1.u(str3)) {
                                return;
                            }
                            bm.f3(new ek9(kr9Var, str3, (byte) 15));
                            return;
                        }
                    } finally {
                    }
                }
                str2 = null;
                if (query != null) {
                }
                if (TextUtils.isEmpty(str2)) {
                }
                String replace22 = str2.replace('/', '_').replace('\\', '_');
                openInputStream = kr9Var.getContext().getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                }
                str3 = r9;
                if (TextUtils.isEmpty(str3)) {
                    return;
                } else {
                    return;
                }
            case 15:
                ((kr9) this.b).e2((String) this.c);
                return;
            case 16:
                kr9 kr9Var2 = (kr9) this.b;
                vp9 vp9Var = (vp9) this.c;
                long j = vp9Var.a;
                int i = vp9Var.d;
                int i2 = vp9Var.c;
                ArrayList arrayList = kr9Var2.u3;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = -1;
                    } else if (((wl0) arrayList.get(i3)).a != j) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    KeyEvent.Callback m = kr9Var2.g3.m(i3);
                    if (m instanceof gv9) {
                        gv9 gv9Var = (gv9) m;
                        gv9Var.A();
                        zo9 editText = gv9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i2, length)), Math.max(0, Math.min(i, length)));
                        return;
                    }
                    if (!(m instanceof tu9)) {
                        if (m instanceof fo9) {
                            zo9 captionEditText = ((fo9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i2, length2)), Math.max(0, Math.min(i, length2)));
                            return;
                        }
                        return;
                    }
                    tu9 tu9Var = (tu9) m;
                    zo9 n = tu9Var.n(vp9Var.b);
                    if (n == null) {
                        n = tu9Var.n(0);
                    }
                    if (n != null) {
                        n.P();
                        int length3 = n.length();
                        n.setSelection(Math.max(0, Math.min(i2, length3)), Math.max(0, Math.min(i, length3)));
                        return;
                    }
                    return;
                }
                return;
            case 17:
                br9 br9Var = (br9) this.b;
                wl0 wl0Var = (wl0) this.c;
                r9 = wl0Var != null ? br9Var.e.J1(wl0Var) : null;
                if (r9 instanceof gv9) {
                    gv9 gv9Var2 = (gv9) r9;
                    gv9Var2.A();
                    gv9Var2.getEditText().setSelection(gv9Var2.getEditText().length());
                    return;
                }
                return;
            case 18:
                ns9 ns9Var = (ns9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = ns9Var.e;
                boolean z2 = ns9Var.d;
                ms9 ms9Var = ns9Var.s;
                if (ns9Var.x) {
                    return;
                }
                ns9Var.E = 0;
                if (ns9Var.c || z2 || z) {
                    if ((tLObject2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                ns9Var.y = true;
                                ns9Var.e();
                                ms9Var.f(document);
                                return;
                            } else {
                                ns9Var.y = true;
                                ns9Var.e();
                                ms9Var.d(document);
                                return;
                            }
                        }
                        int i4 = ns9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            ns9Var.y = true;
                            ns9Var.e();
                            ms9Var.a();
                            return;
                        }
                        ns9Var.y = true;
                        ns9Var.e();
                        if (!TextUtils.isEmpty(ns9Var.G) && bb7.Y2(document) && (x = xf4.x(document.thumbs, sv7.q5, false, null, false)) != null) {
                            xf4.H(i4).g0(ns9Var.G, x);
                            File file2 = new File(ns9Var.G);
                            xf4.H(i4);
                            bm.F(file2, xf4.L(x, null, true, true));
                        }
                        ms9Var.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo) != null) {
                    ns9Var.y = true;
                    ns9Var.e();
                    ms9Var.c(photo);
                    return;
                }
                ns9Var.y = true;
                ns9Var.e();
                ms9Var.a();
                return;
            case 19:
                ns9 ns9Var2 = (ns9) this.b;
                String str4 = (String) this.c;
                if (ns9Var2.x || ns9Var2.y) {
                    return;
                }
                ns9Var2.a(str4);
                return;
            case 20:
                wu9 m2 = ((tu9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m2 != null) {
                    zo9 zo9Var = m2.a;
                    zo9Var.P();
                    zo9Var.setSelection(zo9Var.length());
                    return;
                }
                return;
            case 21:
                uv9 uv9Var = (uv9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof TL_account.TL_savedRingtonesNotModified) {
                        uv9Var.f(true);
                    } else if (tLObject3 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = tL_savedRingtones.ringtones;
                        ArrayList arrayList3 = uv9Var.e;
                        if (!uv9Var.f) {
                            uv9Var.f(false);
                            uv9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList3.get(i5);
                            i5++;
                            tv9 tv9Var = (tv9) obj;
                            if (tv9Var.b != null && (document2 = tv9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), tv9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = uv9Var.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList2.size());
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.Document document4 = arrayList2.get(i6);
                            String str5 = (String) hashMap.get(Long.valueOf(document4.id));
                            SerializedData serializedData = new SerializedData(document4.getObjectSize());
                            document4.serializeToStream(serializedData);
                            edit.putString("tone_document" + i6, Utilities.f(serializedData.toByteArray()));
                            if (str5 != null) {
                                edit.putString("tone_local_path" + i6, str5);
                            }
                            tv9 tv9Var2 = new tv9();
                            tv9Var2.a = document4;
                            tv9Var2.b = str5;
                            int i7 = uv9Var.d;
                            uv9Var.d = i7 + 1;
                            tv9Var2.c = i7;
                            arrayList3.add(tv9Var2);
                        }
                        edit.apply();
                        sv7.f(uv9Var.c).k(sv7.j5, new Object[0]);
                        SharedPreferences.Editor edit2 = uv9Var.d().edit();
                        long j2 = tL_savedRingtones.hash;
                        uv9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        uv9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    uv9Var.b();
                    return;
                }
                return;
            case 22:
                uv9 uv9Var2 = (uv9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    tv9 tv9Var3 = (tv9) arrayList4.get(i8);
                    if (tv9Var3 != null && ((TextUtils.isEmpty(tv9Var3.b) || !new File(tv9Var3.b).exists()) && (document3 = tv9Var3.a) != null)) {
                        xf4.H(uv9Var2.c);
                        File K = xf4.K(document3);
                        if (K == null || !K.exists()) {
                            bm.f3(new ek9(uv9Var2, document3, (byte) 23));
                        }
                    }
                }
                return;
            case 23:
                uv9 uv9Var3 = (uv9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                xf4.H(uv9Var3.c).Z(document5, document5, 0, 0);
                return;
            case 24:
                wv9 wv9Var = (wv9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = wv9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    sv7.e().k(sv7.U4, 4, ii6.a0("TooLongError", null, 2131743598, new Object[0]), ii6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(mj7.s1(i9).n4.b1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    sv7.e().k(sv7.U4, 4, ii6.a0("TooLargeError", null, 2131743599, new Object[0]), ii6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(mj7.s1(i9).n4.a1.f() / 1024)));
                    return;
                } else {
                    sv7.e().k(sv7.U4, 4, ii6.a0("InvalidFormatError", null, 2131748902, new Object[0]), ii6.M0(2131751062, null));
                    return;
                }
            case 25:
                nw9 nw9Var = (nw9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                nw9Var.f();
                qw9 qw9Var = nw9Var.w;
                if (qw9Var != null) {
                    long p = qw9Var.p();
                    ww9 ww9Var = nw9Var.v;
                    if (ww9Var != null && p != Long.MAX_VALUE) {
                        ww9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = ww9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(ww9Var.y0);
                        }
                    }
                }
                nw9Var.k();
                qw9 qw9Var2 = nw9Var.w;
                if (qw9Var2 != null) {
                    qw9Var2.u();
                    nw9Var.w = null;
                }
                if (nw9Var.y0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                nw9Var.j.b("release waits for camera open results: pending=" + nw9Var.y0);
                nw9Var.z0 = handlerThread;
                return;
            case 26:
                ((nw9) this.b).a0((zx9) this.c);
                return;
            case 27:
                ww9 ww9Var2 = (ww9) this.b;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.c;
                ww9Var2.getClass();
                try {
                    try {
                        ww9Var2.f();
                        ww9Var2.r0 = true;
                    } finally {
                        countDownLatch2.countDown();
                    }
                } catch (RuntimeException e4) {
                    ww9Var2.x0 = e4;
                    ww9Var2.i();
                }
                return;
            case 28:
                kd1 kd1Var = (kd1) this.b;
                oy9 oy9Var = (oy9) this.c;
                mx9 mx9Var = kd1Var.a;
                if (oy9Var.getWidth() <= 0) {
                    mx9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new jv9(kd1Var, b2)).start();
                    return;
                }
                float width = oy9Var.getWidth() / mx9Var.getWidth();
                ValueAnimator valueAnimator = kd1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                kd1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                kd1Var.x.addUpdateListener(new um(kd1Var, mx9Var.getScaleX(), width, ((oy9Var.getWidth() / 2.0f) + oy9Var.getX()) - ((mx9Var.getWidth() / 2.0f) + mx9Var.getX()), ((oy9Var.getHeight() / 2.0f) + oy9Var.getY()) - ((mx9Var.getHeight() / 2.0f) + mx9Var.getY()), (byte) 4));
                kd1Var.x.addListener(new a98((Object) kd1Var, (Object) oy9Var, (byte) 14));
                kd1Var.x.setDuration(320L);
                kd1Var.x.setInterpolator(f73.h);
                kd1Var.w = oy9Var;
                kd1Var.x.start();
                return;
            default:
                s89 s89Var = (s89) this.b;
                zx9 zx9Var = (zx9) this.c;
                gy9 gy9Var = (gy9) s89Var.b;
                gy9Var.S++;
                gy9Var.z = true;
                gy9Var.m.b("camera switch started: target=" + zx9Var);
                r rVar = (r) gy9Var.d.b;
                FrameLayout frameLayout = rVar.y;
                rVar.v0++;
                ValueAnimator valueAnimator2 = rVar.e0;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    rVar.e0.cancel();
                    rVar.e0 = null;
                }
                rVar.q0 = true;
                rVar.r0 = false;
                rVar.s0 = false;
                rVar.t0 = false;
                rVar.u0 = SystemClock.elapsedRealtime();
                dx5 dx5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    dx5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    dx5Var.animate().cancel();
                    dx5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i10 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(f73.h);
                rVar.e0.addUpdateListener(new ly0(rVar, i10, b2));
                rVar.e0.addListener(new eo(rVar, i10, b));
                rVar.e0.start();
                cg4.b("RoundVideo camera flip started: facing=" + zx9Var + ", minimumDurationMs=580");
                rVar.z();
                gy9Var.o();
                return;
        }
    }
}
