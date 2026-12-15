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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gk9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:219|(2:220|221)|222|(1:224)|234|235|236|(3:283|284|(12:286|287|(2:278|279)|240|(1:242)|243|244|245|(1:(1:248))(7:250|251|252|253|254|255|256)|249|226|(1:232)(2:230|231)))|238|(0)|240|(0)|243|244|245|(0)(0)|249|226|(2:228|232)(1:233)) */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0610, code lost:
    
        if (r2 == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x06dc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x06dd, code lost:
    
        cg4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x068d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0648 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.view.View] */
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
        byte b2 = 3;
        byte b3 = 2;
        switch (this.a) {
            case 0:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                qk9 qk9Var = (qk9) viewArr[0];
                qk9Var.b = tL_channels_sponsoredMessageReportResultChooseOption;
                qk9Var.c = null;
                qk9Var.d = null;
                qk9Var.f.h3.O(false);
                return;
            case 1:
                ((qk9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 2:
                Runnable runnable = (Runnable) this.b;
                m41 m41Var = (m41) this.c;
                runnable.run();
                m41Var.c(ki6.M0(2131754481, null)).j();
                return;
            case 3:
                e eVar = (e) this.b;
                wy9 wy9Var = (wy9) this.c;
                m41.b0(eVar).c(ki6.M0(2131754481, null)).j();
                bm.f3(wy9Var);
                return;
            case 4:
                vk9 vk9Var = (vk9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    tfc.a().d.a(vk9Var.h.a.b(pv8.c), 1);
                } catch (Exception unused) {
                }
                return;
            case 5:
                ((b15) this.c).D0(((km9) this.b).e0());
                return;
            case 6:
                b15 b15Var = (b15) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (b15Var.isShowing()) {
                    runnable2.run();
                    return;
                }
                return;
            case 7:
                km9 km9Var = (km9) this.b;
                if (km9Var.J == ((gk9) this.c)) {
                    km9Var.J = null;
                }
                km9Var.c0();
                return;
            case 8:
                km9 km9Var2 = (km9) this.b;
                km9Var2.d.w((zl9) this.c);
                km9Var2.B0();
                return;
            case 9:
                ((uv7) this.b).n((kl9) this.c, uv7.I3);
                return;
            case 10:
                ((a35) this.c).a(x75.c(((pl9) this.b).a) ? new m1d() : new bsb());
                return;
            case 11:
                ((ir) this.b).k((Typeface) this.c);
                return;
            case 12:
                ((a53) this.b).onResult((uz4) this.c);
                return;
            case 13:
                tn9 tn9Var = (tn9) this.b;
                TLObject tLObject = (TLObject) this.c;
                tn9Var.X1 = false;
                tn9Var.Y1 = 0;
                o61 o61Var = tn9Var.W1;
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
                tn9Var.Z1 = richMessage;
                tn9Var.T1.set(richMessage);
                o61Var.i(ki6.M0(2131754046, null), true, true);
                tn9Var.T0();
                vjc vjcVar = tn9Var.Q1;
                if (vjcVar != null) {
                    vjcVar.O(true);
                    return;
                }
                return;
            case 14:
                mr9 mr9Var = (mr9) this.b;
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
                    query = mr9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                } catch (Exception e2) {
                    e = e2;
                    str2 = null;
                    cg4.g(e, true);
                    if (TextUtils.isEmpty(str2)) {
                    }
                    String replace = str2.replace('/', '_').replace('\\', '_');
                    openInputStream = mr9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str3 = r10;
                    if (TextUtils.isEmpty(str3)) {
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
                                    cg4.g(e, true);
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    String replace2 = str2.replace('/', '_').replace('\\', '_');
                                    openInputStream = mr9Var.getContext().getContentResolver().openInputStream(uri);
                                    if (openInputStream == null) {
                                    }
                                    str3 = r10;
                                    if (TextUtils.isEmpty(str3)) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "document_" + joa.p();
                            }
                            String replace22 = str2.replace('/', '_').replace('\\', '_');
                            openInputStream = mr9Var.getContext().getContentResolver().openInputStream(uri);
                            if (openInputStream == null) {
                                try {
                                    File file = new File(xf4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    try {
                                        bm.D(openInputStream, fileOutputStream);
                                        fileOutputStream.close();
                                        String absolutePath = file.getAbsolutePath();
                                        openInputStream.close();
                                        r10 = absolutePath;
                                    } finally {
                                    }
                                } finally {
                                }
                            } else if (openInputStream != null) {
                                openInputStream.close();
                            }
                            str3 = r10;
                            if (TextUtils.isEmpty(str3) && ds1.u(str3)) {
                                bm.f3(new gk9(mr9Var, str3, (byte) 15));
                                return;
                            }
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
                String replace222 = str2.replace('/', '_').replace('\\', '_');
                openInputStream = mr9Var.getContext().getContentResolver().openInputStream(uri);
                if (openInputStream == null) {
                }
                str3 = r10;
                if (TextUtils.isEmpty(str3)) {
                    return;
                } else {
                    return;
                }
            case 15:
                ((mr9) this.b).e2((String) this.c);
                return;
            case 16:
                mr9 mr9Var2 = (mr9) this.b;
                xp9 xp9Var = (xp9) this.c;
                long j = xp9Var.a;
                int i = xp9Var.d;
                int i2 = xp9Var.c;
                ArrayList arrayList = mr9Var2.u3;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = -1;
                    } else if (((wl0) arrayList.get(i3)).a != j) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    KeyEvent.Callback m = mr9Var2.g3.m(i3);
                    if (m instanceof jv9) {
                        jv9 jv9Var = (jv9) m;
                        jv9Var.A();
                        bp9 editText = jv9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i2, length)), Math.max(0, Math.min(i, length)));
                        return;
                    }
                    if (!(m instanceof wu9)) {
                        if (m instanceof ho9) {
                            bp9 captionEditText = ((ho9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i2, length2)), Math.max(0, Math.min(i, length2)));
                            return;
                        }
                        return;
                    }
                    wu9 wu9Var = (wu9) m;
                    bp9 n = wu9Var.n(xp9Var.b);
                    if (n == null) {
                        n = wu9Var.n(0);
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
                dr9 dr9Var = (dr9) this.b;
                wl0 wl0Var = (wl0) this.c;
                r10 = wl0Var != null ? dr9Var.e.J1(wl0Var) : null;
                if (r10 instanceof jv9) {
                    jv9 jv9Var2 = (jv9) r10;
                    jv9Var2.A();
                    jv9Var2.getEditText().setSelection(jv9Var2.getEditText().length());
                    return;
                }
                return;
            case 18:
                ps9 ps9Var = (ps9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = ps9Var.e;
                boolean z2 = ps9Var.d;
                os9 os9Var = ps9Var.s;
                if (ps9Var.x) {
                    return;
                }
                ps9Var.E = 0;
                if (ps9Var.c || z2 || z) {
                    if ((tLObject2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                ps9Var.y = true;
                                ps9Var.e();
                                os9Var.f(document);
                                return;
                            } else {
                                ps9Var.y = true;
                                ps9Var.e();
                                os9Var.d(document);
                                return;
                            }
                        }
                        int i4 = ps9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            ps9Var.y = true;
                            ps9Var.e();
                            os9Var.a();
                            return;
                        }
                        ps9Var.y = true;
                        ps9Var.e();
                        if (!TextUtils.isEmpty(ps9Var.G) && db7.Y2(document) && (x = xf4.x(document.thumbs, uv7.q5, false, null, false)) != null) {
                            xf4.H(i4).g0(ps9Var.G, x);
                            File file2 = new File(ps9Var.G);
                            xf4.H(i4);
                            bm.F(file2, xf4.L(x, null, true, true));
                        }
                        os9Var.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo) != null) {
                    ps9Var.y = true;
                    ps9Var.e();
                    os9Var.c(photo);
                    return;
                }
                ps9Var.y = true;
                ps9Var.e();
                os9Var.a();
                return;
            case 19:
                ps9 ps9Var2 = (ps9) this.b;
                String str4 = (String) this.c;
                if (ps9Var2.x || ps9Var2.y) {
                    return;
                }
                ps9Var2.a(str4);
                return;
            case 20:
                zu9 m2 = ((wu9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m2 != null) {
                    bp9 bp9Var = m2.a;
                    bp9Var.P();
                    bp9Var.setSelection(bp9Var.length());
                    return;
                }
                return;
            case 21:
                wv9 wv9Var = (wv9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof TL_account.TL_savedRingtonesNotModified) {
                        wv9Var.f(true);
                    } else if (tLObject3 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = tL_savedRingtones.ringtones;
                        ArrayList arrayList3 = wv9Var.e;
                        if (!wv9Var.f) {
                            wv9Var.f(false);
                            wv9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList3.get(i5);
                            i5++;
                            vv9 vv9Var = (vv9) obj;
                            if (vv9Var.b != null && (document2 = vv9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), vv9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = wv9Var.d();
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
                            vv9 vv9Var2 = new vv9();
                            vv9Var2.a = document4;
                            vv9Var2.b = str5;
                            int i7 = wv9Var.d;
                            wv9Var.d = i7 + 1;
                            vv9Var2.c = i7;
                            arrayList3.add(vv9Var2);
                        }
                        edit.apply();
                        uv7.f(wv9Var.c).k(uv7.j5, new Object[0]);
                        SharedPreferences.Editor edit2 = wv9Var.d().edit();
                        long j2 = tL_savedRingtones.hash;
                        wv9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        wv9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    wv9Var.b();
                    return;
                }
                return;
            case 22:
                wv9 wv9Var2 = (wv9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    vv9 vv9Var3 = (vv9) arrayList4.get(i8);
                    if (vv9Var3 != null && ((TextUtils.isEmpty(vv9Var3.b) || !new File(vv9Var3.b).exists()) && (document3 = vv9Var3.a) != null)) {
                        xf4.H(wv9Var2.c);
                        File K = xf4.K(document3);
                        if (K == null || !K.exists()) {
                            bm.f3(new gk9(wv9Var2, document3, (byte) 23));
                        }
                    }
                }
                return;
            case 23:
                wv9 wv9Var3 = (wv9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                xf4.H(wv9Var3.c).Z(document5, document5, 0, 0);
                return;
            case 24:
                yv9 yv9Var = (yv9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = yv9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    uv7.e().k(uv7.U4, 4, ki6.a0("TooLongError", null, 2131743598, new Object[0]), ki6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(oj7.s1(i9).n4.b1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    uv7.e().k(uv7.U4, 4, ki6.a0("TooLargeError", null, 2131743599, new Object[0]), ki6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(oj7.s1(i9).n4.a1.f() / 1024)));
                    return;
                } else {
                    uv7.e().k(uv7.U4, 4, ki6.a0("InvalidFormatError", null, 2131748902, new Object[0]), ki6.M0(2131751062, null));
                    return;
                }
            case 25:
                pw9 pw9Var = (pw9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                pw9Var.f();
                sw9 sw9Var = pw9Var.w;
                if (sw9Var != null) {
                    long p = sw9Var.p();
                    yw9 yw9Var = pw9Var.v;
                    if (yw9Var != null && p != Long.MAX_VALUE) {
                        yw9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = yw9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(yw9Var.y0);
                        }
                    }
                }
                pw9Var.k();
                sw9 sw9Var2 = pw9Var.w;
                if (sw9Var2 != null) {
                    sw9Var2.u();
                    pw9Var.w = null;
                }
                if (pw9Var.y0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                pw9Var.j.b("release waits for camera open results: pending=" + pw9Var.y0);
                pw9Var.z0 = handlerThread;
                return;
            case 26:
                ((pw9) this.b).a0((by9) this.c);
                return;
            case 27:
                yw9 yw9Var2 = (yw9) this.b;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.c;
                yw9Var2.getClass();
                try {
                    try {
                        yw9Var2.f();
                        yw9Var2.r0 = true;
                    } finally {
                        countDownLatch2.countDown();
                    }
                } catch (RuntimeException e4) {
                    yw9Var2.x0 = e4;
                    yw9Var2.i();
                }
                return;
            case 28:
                kd1 kd1Var = (kd1) this.b;
                qy9 qy9Var = (qy9) this.c;
                ox9 ox9Var = kd1Var.a;
                if (qy9Var.getWidth() <= 0) {
                    ox9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new du9(kd1Var, b2)).start();
                    return;
                }
                float width = qy9Var.getWidth() / ox9Var.getWidth();
                ValueAnimator valueAnimator = kd1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                kd1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                kd1Var.x.addUpdateListener(new um(kd1Var, ox9Var.getScaleX(), width, ((qy9Var.getWidth() / 2.0f) + qy9Var.getX()) - ((ox9Var.getWidth() / 2.0f) + ox9Var.getX()), ((qy9Var.getHeight() / 2.0f) + qy9Var.getY()) - ((ox9Var.getHeight() / 2.0f) + ox9Var.getY()), (byte) 4));
                kd1Var.x.addListener(new c98((Object) kd1Var, (Object) qy9Var, (byte) 14));
                kd1Var.x.setDuration(320L);
                kd1Var.x.setInterpolator(f73.h);
                kd1Var.w = qy9Var;
                kd1Var.x.start();
                return;
            default:
                u89 u89Var = (u89) this.b;
                by9 by9Var = (by9) this.c;
                iy9 iy9Var = (iy9) u89Var.b;
                iy9Var.S++;
                iy9Var.z = true;
                iy9Var.m.b("camera switch started: target=" + by9Var);
                r rVar = (r) iy9Var.d.b;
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
                fx5 fx5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    fx5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    fx5Var.animate().cancel();
                    fx5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i10 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(f73.h);
                rVar.e0.addUpdateListener(new ly0(rVar, i10, b3));
                rVar.e0.addListener(new eo(rVar, i10, b));
                rVar.e0.start();
                cg4.b("RoundVideo camera flip started: facing=" + by9Var + ", minimumDurationMs=580");
                rVar.z();
                iy9Var.o();
                return;
        }
    }
}
