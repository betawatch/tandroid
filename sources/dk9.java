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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dk9(Object obj, Object obj2, byte b) {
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
    
        bg4.g(r0, true);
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
                nk9 nk9Var = (nk9) viewArr[0];
                nk9Var.b = tL_channels_sponsoredMessageReportResultChooseOption;
                nk9Var.c = null;
                nk9Var.d = null;
                nk9Var.f.h3.O(false);
                return;
            case 1:
                ((nk9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 2:
                Runnable runnable = (Runnable) this.b;
                m41 m41Var = (m41) this.c;
                runnable.run();
                m41Var.c(hi6.M0(2131754481, null)).j();
                return;
            case 3:
                e eVar = (e) this.b;
                ty9 ty9Var = (ty9) this.c;
                m41.b0(eVar).c(hi6.M0(2131754481, null)).j();
                bm.f3(ty9Var);
                return;
            case 4:
                sk9 sk9Var = (sk9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    pfc.a().d.a(sk9Var.h.a.b(mv8.c), 1);
                } catch (Exception unused) {
                }
                return;
            case 5:
                ((y05) this.c).D0(((hm9) this.b).e0());
                return;
            case 6:
                y05 y05Var = (y05) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (y05Var.isShowing()) {
                    runnable2.run();
                    return;
                }
                return;
            case 7:
                hm9 hm9Var = (hm9) this.b;
                if (hm9Var.J == ((dk9) this.c)) {
                    hm9Var.J = null;
                }
                hm9Var.c0();
                return;
            case 8:
                hm9 hm9Var2 = (hm9) this.b;
                hm9Var2.d.w((wl9) this.c);
                hm9Var2.B0();
                return;
            case 9:
                ((rv7) this.b).n((hl9) this.c, rv7.I3);
                return;
            case 10:
                ((x25) this.c).a(u75.c(((ml9) this.b).a) ? new i1d() : new urb());
                return;
            case 11:
                ((ir) this.b).k((Typeface) this.c);
                return;
            case 12:
                ((a53) this.b).onResult((rz4) this.c);
                return;
            case 13:
                qn9 qn9Var = (qn9) this.b;
                TLObject tLObject = (TLObject) this.c;
                qn9Var.X1 = false;
                qn9Var.Y1 = 0;
                o61 o61Var = qn9Var.W1;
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
                qn9Var.Z1 = richMessage;
                qn9Var.T1.set(richMessage);
                o61Var.i(hi6.M0(2131754046, null), true, true);
                qn9Var.T0();
                rjc rjcVar = qn9Var.Q1;
                if (rjcVar != null) {
                    rjcVar.O(true);
                    return;
                }
                return;
            case 14:
                jr9 jr9Var = (jr9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = bm.U0(uri);
                } catch (Exception e) {
                    bg4.g(e, true);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    boolean u = ds1.u(str);
                    str3 = str;
                    break;
                }
                try {
                    query = jr9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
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
                                    bg4.g(e, true);
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    String replace = str2.replace('/', '_').replace('\\', '_');
                                    openInputStream = jr9Var.getContext().getContentResolver().openInputStream(uri);
                                    if (openInputStream != null) {
                                    }
                                    str3 = r9;
                                    if (TextUtils.isEmpty(str3)) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "document_" + goa.p();
                            }
                            String replace2 = str2.replace('/', '_').replace('\\', '_');
                            openInputStream = jr9Var.getContext().getContentResolver().openInputStream(uri);
                            if (openInputStream != null) {
                                try {
                                    File file = new File(wf4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace2);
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
                            bm.f3(new dk9(jr9Var, str3, (byte) 15));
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
                openInputStream = jr9Var.getContext().getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                }
                str3 = r9;
                if (TextUtils.isEmpty(str3)) {
                    return;
                } else {
                    return;
                }
            case 15:
                ((jr9) this.b).e2((String) this.c);
                return;
            case 16:
                jr9 jr9Var2 = (jr9) this.b;
                up9 up9Var = (up9) this.c;
                long j = up9Var.a;
                int i = up9Var.d;
                int i2 = up9Var.c;
                ArrayList arrayList = jr9Var2.u3;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = -1;
                    } else if (((wl0) arrayList.get(i3)).a != j) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    KeyEvent.Callback m = jr9Var2.g3.m(i3);
                    if (m instanceof fv9) {
                        fv9 fv9Var = (fv9) m;
                        fv9Var.A();
                        yo9 editText = fv9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i2, length)), Math.max(0, Math.min(i, length)));
                        return;
                    }
                    if (!(m instanceof su9)) {
                        if (m instanceof eo9) {
                            yo9 captionEditText = ((eo9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i2, length2)), Math.max(0, Math.min(i, length2)));
                            return;
                        }
                        return;
                    }
                    su9 su9Var = (su9) m;
                    yo9 n = su9Var.n(up9Var.b);
                    if (n == null) {
                        n = su9Var.n(0);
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
                ar9 ar9Var = (ar9) this.b;
                wl0 wl0Var = (wl0) this.c;
                r9 = wl0Var != null ? ar9Var.e.J1(wl0Var) : null;
                if (r9 instanceof fv9) {
                    fv9 fv9Var2 = (fv9) r9;
                    fv9Var2.A();
                    fv9Var2.getEditText().setSelection(fv9Var2.getEditText().length());
                    return;
                }
                return;
            case 18:
                ms9 ms9Var = (ms9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = ms9Var.e;
                boolean z2 = ms9Var.d;
                ls9 ls9Var = ms9Var.s;
                if (ms9Var.x) {
                    return;
                }
                ms9Var.E = 0;
                if (ms9Var.c || z2 || z) {
                    if ((tLObject2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                ms9Var.y = true;
                                ms9Var.e();
                                ls9Var.f(document);
                                return;
                            } else {
                                ms9Var.y = true;
                                ms9Var.e();
                                ls9Var.d(document);
                                return;
                            }
                        }
                        int i4 = ms9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            ms9Var.y = true;
                            ms9Var.e();
                            ls9Var.a();
                            return;
                        }
                        ms9Var.y = true;
                        ms9Var.e();
                        if (!TextUtils.isEmpty(ms9Var.G) && ab7.Y2(document) && (x = wf4.x(document.thumbs, rv7.q5, false, null, false)) != null) {
                            wf4.H(i4).g0(ms9Var.G, x);
                            File file2 = new File(ms9Var.G);
                            wf4.H(i4);
                            bm.F(file2, wf4.L(x, null, true, true));
                        }
                        ls9Var.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo) != null) {
                    ms9Var.y = true;
                    ms9Var.e();
                    ls9Var.c(photo);
                    return;
                }
                ms9Var.y = true;
                ms9Var.e();
                ls9Var.a();
                return;
            case 19:
                ms9 ms9Var2 = (ms9) this.b;
                String str4 = (String) this.c;
                if (ms9Var2.x || ms9Var2.y) {
                    return;
                }
                ms9Var2.a(str4);
                return;
            case 20:
                vu9 m2 = ((su9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m2 != null) {
                    yo9 yo9Var = m2.a;
                    yo9Var.P();
                    yo9Var.setSelection(yo9Var.length());
                    return;
                }
                return;
            case 21:
                tv9 tv9Var = (tv9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof TL_account.TL_savedRingtonesNotModified) {
                        tv9Var.f(true);
                    } else if (tLObject3 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = tL_savedRingtones.ringtones;
                        ArrayList arrayList3 = tv9Var.e;
                        if (!tv9Var.f) {
                            tv9Var.f(false);
                            tv9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList3.get(i5);
                            i5++;
                            sv9 sv9Var = (sv9) obj;
                            if (sv9Var.b != null && (document2 = sv9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), sv9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = tv9Var.d();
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
                            sv9 sv9Var2 = new sv9();
                            sv9Var2.a = document4;
                            sv9Var2.b = str5;
                            int i7 = tv9Var.d;
                            tv9Var.d = i7 + 1;
                            sv9Var2.c = i7;
                            arrayList3.add(sv9Var2);
                        }
                        edit.apply();
                        rv7.f(tv9Var.c).k(rv7.j5, new Object[0]);
                        SharedPreferences.Editor edit2 = tv9Var.d().edit();
                        long j2 = tL_savedRingtones.hash;
                        tv9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        tv9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    tv9Var.b();
                    return;
                }
                return;
            case 22:
                tv9 tv9Var2 = (tv9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    sv9 sv9Var3 = (sv9) arrayList4.get(i8);
                    if (sv9Var3 != null && ((TextUtils.isEmpty(sv9Var3.b) || !new File(sv9Var3.b).exists()) && (document3 = sv9Var3.a) != null)) {
                        wf4.H(tv9Var2.c);
                        File K = wf4.K(document3);
                        if (K == null || !K.exists()) {
                            bm.f3(new dk9(tv9Var2, document3, (byte) 23));
                        }
                    }
                }
                return;
            case 23:
                tv9 tv9Var3 = (tv9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                wf4.H(tv9Var3.c).Z(document5, document5, 0, 0);
                return;
            case 24:
                vv9 vv9Var = (vv9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = vv9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    rv7.e().k(rv7.U4, 4, hi6.a0("TooLongError", null, 2131743598, new Object[0]), hi6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(lj7.s1(i9).n4.b1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    rv7.e().k(rv7.U4, 4, hi6.a0("TooLargeError", null, 2131743599, new Object[0]), hi6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(lj7.s1(i9).n4.a1.f() / 1024)));
                    return;
                } else {
                    rv7.e().k(rv7.U4, 4, hi6.a0("InvalidFormatError", null, 2131748902, new Object[0]), hi6.M0(2131751062, null));
                    return;
                }
            case 25:
                mw9 mw9Var = (mw9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                mw9Var.f();
                pw9 pw9Var = mw9Var.w;
                if (pw9Var != null) {
                    long p = pw9Var.p();
                    vw9 vw9Var = mw9Var.v;
                    if (vw9Var != null && p != Long.MAX_VALUE) {
                        vw9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = vw9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(vw9Var.y0);
                        }
                    }
                }
                mw9Var.k();
                pw9 pw9Var2 = mw9Var.w;
                if (pw9Var2 != null) {
                    pw9Var2.u();
                    mw9Var.w = null;
                }
                if (mw9Var.y0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                mw9Var.j.b("release waits for camera open results: pending=" + mw9Var.y0);
                mw9Var.z0 = handlerThread;
                return;
            case 26:
                ((mw9) this.b).a0((yx9) this.c);
                return;
            case 27:
                vw9 vw9Var2 = (vw9) this.b;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.c;
                vw9Var2.getClass();
                try {
                    try {
                        vw9Var2.f();
                        vw9Var2.r0 = true;
                    } finally {
                        countDownLatch2.countDown();
                    }
                } catch (RuntimeException e4) {
                    vw9Var2.x0 = e4;
                    vw9Var2.i();
                }
                return;
            case 28:
                kd1 kd1Var = (kd1) this.b;
                ny9 ny9Var = (ny9) this.c;
                lx9 lx9Var = kd1Var.a;
                if (ny9Var.getWidth() <= 0) {
                    lx9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new iv9(kd1Var, b2)).start();
                    return;
                }
                float width = ny9Var.getWidth() / lx9Var.getWidth();
                ValueAnimator valueAnimator = kd1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                kd1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                kd1Var.x.addUpdateListener(new um(kd1Var, lx9Var.getScaleX(), width, ((ny9Var.getWidth() / 2.0f) + ny9Var.getX()) - ((lx9Var.getWidth() / 2.0f) + lx9Var.getX()), ((ny9Var.getHeight() / 2.0f) + ny9Var.getY()) - ((lx9Var.getHeight() / 2.0f) + lx9Var.getY()), (byte) 4));
                kd1Var.x.addListener(new z88((Object) kd1Var, (Object) ny9Var, (byte) 14));
                kd1Var.x.setDuration(320L);
                kd1Var.x.setInterpolator(f73.h);
                kd1Var.w = ny9Var;
                kd1Var.x.start();
                return;
            default:
                r89 r89Var = (r89) this.b;
                yx9 yx9Var = (yx9) this.c;
                fy9 fy9Var = (fy9) r89Var.b;
                fy9Var.S++;
                fy9Var.z = true;
                fy9Var.m.b("camera switch started: target=" + yx9Var);
                r rVar = (r) fy9Var.d.b;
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
                cx5 cx5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    cx5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    cx5Var.animate().cancel();
                    cx5Var.setAlpha(1.0f);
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
                bg4.b("RoundVideo camera flip started: facing=" + yx9Var + ", minimumDurationMs=580");
                rVar.z();
                fy9Var.o();
                return;
        }
    }
}
