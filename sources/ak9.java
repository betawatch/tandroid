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
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ak9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:227|228|229|230|(1:232)|242|243|244|(3:291|292|(12:294|295|(2:286|287)|248|(1:250)|251|252|253|(1:(1:256))(7:258|259|260|261|262|263|264)|257|234|(1:240)(2:238|239)))|246|(0)|248|(0)|251|252|253|(0)(0)|257|234|(2:236|240)(1:241)) */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x062d, code lost:
    
        if (r2 == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x06f9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06fa, code lost:
    
        zf4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0665 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        byte b = 14;
        byte b2 = 4;
        byte b3 = 2;
        switch (this.a) {
            case 0:
                ((kk9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 1:
                Runnable runnable = (Runnable) this.b;
                m41 m41Var = (m41) this.c;
                runnable.run();
                m41Var.c(fi6.M0(2131754481, null)).j();
                return;
            case 2:
                e eVar = (e) this.b;
                ty9 ty9Var = (ty9) this.c;
                m41.b0(eVar).c(fi6.M0(2131754481, null)).j();
                bm.f3(ty9Var);
                return;
            case 3:
                pk9 pk9Var = (pk9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    ifc.a().d.a(pk9Var.h.a.b(jv8.c), 1);
                } catch (Exception unused) {
                }
                return;
            case 4:
                ((w05) this.c).D0(((em9) this.b).e0());
                return;
            case 5:
                w05 w05Var = (w05) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (w05Var.isShowing()) {
                    runnable2.run();
                    return;
                }
                return;
            case 6:
                em9 em9Var = (em9) this.b;
                if (em9Var.J == ((ak9) this.c)) {
                    em9Var.J = null;
                }
                em9Var.c0();
                return;
            case 7:
                em9 em9Var2 = (em9) this.b;
                em9Var2.d.w((tl9) this.c);
                em9Var2.B0();
                return;
            case 8:
                ((ov7) this.b).n((el9) this.c, ov7.I3);
                return;
            case 9:
                ((v25) this.c).a(s75.c(((jl9) this.b).a) ? new z0d() : new nrb());
                return;
            case 10:
                ((ir) this.b).k((Typeface) this.c);
                return;
            case 11:
                ((a53) this.b).onResult((pz4) this.c);
                return;
            case 12:
                nn9 nn9Var = (nn9) this.b;
                TLObject tLObject = (TLObject) this.c;
                nn9Var.X1 = false;
                nn9Var.Y1 = 0;
                o61 o61Var = nn9Var.W1;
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
                nn9Var.Z1 = richMessage;
                nn9Var.T1.set(richMessage);
                o61Var.i(fi6.M0(2131754046, null), true, true);
                nn9Var.T0();
                kjc kjcVar = nn9Var.Q1;
                if (kjcVar != null) {
                    kjcVar.O(true);
                    return;
                }
                return;
            case 13:
                gr9 gr9Var = (gr9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = bm.U0(uri);
                } catch (Exception e) {
                    zf4.g(e, true);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    boolean u = ds1.u(str);
                    str3 = str;
                    break;
                }
                try {
                    query = gr9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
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
                                    zf4.g(e, true);
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    String replace = str2.replace('/', '_').replace('\\', '_');
                                    openInputStream = gr9Var.getContext().getContentResolver().openInputStream(uri);
                                    if (openInputStream != null) {
                                    }
                                    str3 = r10;
                                    if (TextUtils.isEmpty(str3)) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "document_" + doa.p();
                            }
                            String replace2 = str2.replace('/', '_').replace('\\', '_');
                            openInputStream = gr9Var.getContext().getContentResolver().openInputStream(uri);
                            if (openInputStream != null) {
                                try {
                                    File file = new File(uf4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace2);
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
                            if (TextUtils.isEmpty(str3) || !ds1.u(str3)) {
                                return;
                            }
                            bm.f3(new ak9(gr9Var, str3, b));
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
                openInputStream = gr9Var.getContext().getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                }
                str3 = r10;
                if (TextUtils.isEmpty(str3)) {
                    return;
                } else {
                    return;
                }
            case 14:
                ((gr9) this.b).e2((String) this.c);
                return;
            case 15:
                gr9 gr9Var2 = (gr9) this.b;
                qp9 qp9Var = (qp9) this.c;
                long j = qp9Var.a;
                int i = qp9Var.d;
                int i2 = qp9Var.c;
                ArrayList arrayList = gr9Var2.u3;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = -1;
                    } else if (((wl0) arrayList.get(i3)).a != j) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    KeyEvent.Callback m = gr9Var2.g3.m(i3);
                    if (m instanceof cv9) {
                        cv9 cv9Var = (cv9) m;
                        cv9Var.A();
                        vo9 editText = cv9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i2, length)), Math.max(0, Math.min(i, length)));
                        return;
                    }
                    if (!(m instanceof pu9)) {
                        if (m instanceof bo9) {
                            vo9 captionEditText = ((bo9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i2, length2)), Math.max(0, Math.min(i, length2)));
                            return;
                        }
                        return;
                    }
                    pu9 pu9Var = (pu9) m;
                    vo9 n = pu9Var.n(qp9Var.b);
                    if (n == null) {
                        n = pu9Var.n(0);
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
            case 16:
                xq9 xq9Var = (xq9) this.b;
                wl0 wl0Var = (wl0) this.c;
                r10 = wl0Var != null ? xq9Var.e.J1(wl0Var) : null;
                if (r10 instanceof cv9) {
                    cv9 cv9Var2 = (cv9) r10;
                    cv9Var2.A();
                    cv9Var2.getEditText().setSelection(cv9Var2.getEditText().length());
                    return;
                }
                return;
            case 17:
                js9 js9Var = (js9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = js9Var.e;
                boolean z2 = js9Var.d;
                is9 is9Var = js9Var.s;
                if (js9Var.x) {
                    return;
                }
                js9Var.E = 0;
                if (js9Var.c || z2 || z) {
                    if ((tLObject2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                js9Var.y = true;
                                js9Var.e();
                                is9Var.f(document);
                                return;
                            } else {
                                js9Var.y = true;
                                js9Var.e();
                                is9Var.d(document);
                                return;
                            }
                        }
                        int i4 = js9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            js9Var.y = true;
                            js9Var.e();
                            is9Var.a();
                            return;
                        }
                        js9Var.y = true;
                        js9Var.e();
                        if (!TextUtils.isEmpty(js9Var.G) && xa7.Y2(document) && (x = uf4.x(document.thumbs, ov7.q5, false, null, false)) != null) {
                            uf4.H(i4).g0(js9Var.G, x);
                            File file2 = new File(js9Var.G);
                            uf4.H(i4);
                            bm.F(file2, uf4.L(x, null, true, true));
                        }
                        is9Var.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo) != null) {
                    js9Var.y = true;
                    js9Var.e();
                    is9Var.c(photo);
                    return;
                }
                js9Var.y = true;
                js9Var.e();
                is9Var.a();
                return;
            case 18:
                js9 js9Var2 = (js9) this.b;
                String str4 = (String) this.c;
                if (js9Var2.x || js9Var2.y) {
                    return;
                }
                js9Var2.a(str4);
                return;
            case 19:
                su9 m2 = ((pu9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m2 != null) {
                    vo9 vo9Var = m2.a;
                    vo9Var.P();
                    vo9Var.setSelection(vo9Var.length());
                    return;
                }
                return;
            case 20:
                qv9 qv9Var = (qv9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof TL_account.TL_savedRingtonesNotModified) {
                        qv9Var.f(true);
                    } else if (tLObject3 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = tL_savedRingtones.ringtones;
                        ArrayList arrayList3 = qv9Var.e;
                        if (!qv9Var.f) {
                            qv9Var.f(false);
                            qv9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList3.get(i5);
                            i5++;
                            pv9 pv9Var = (pv9) obj;
                            if (pv9Var.b != null && (document2 = pv9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), pv9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = qv9Var.d();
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
                            pv9 pv9Var2 = new pv9();
                            pv9Var2.a = document4;
                            pv9Var2.b = str5;
                            int i7 = qv9Var.d;
                            qv9Var.d = i7 + 1;
                            pv9Var2.c = i7;
                            arrayList3.add(pv9Var2);
                        }
                        edit.apply();
                        ov7.f(qv9Var.c).k(ov7.j5, new Object[0]);
                        SharedPreferences.Editor edit2 = qv9Var.d().edit();
                        long j2 = tL_savedRingtones.hash;
                        qv9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        qv9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    qv9Var.b();
                    return;
                }
                return;
            case 21:
                qv9 qv9Var2 = (qv9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    pv9 pv9Var3 = (pv9) arrayList4.get(i8);
                    if (pv9Var3 != null && ((TextUtils.isEmpty(pv9Var3.b) || !new File(pv9Var3.b).exists()) && (document3 = pv9Var3.a) != null)) {
                        uf4.H(qv9Var2.c);
                        File K = uf4.K(document3);
                        if (K == null || !K.exists()) {
                            bm.f3(new ak9(qv9Var2, document3, (byte) 22));
                        }
                    }
                }
                return;
            case 22:
                qv9 qv9Var3 = (qv9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                uf4.H(qv9Var3.c).Z(document5, document5, 0, 0);
                return;
            case 23:
                sv9 sv9Var = (sv9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = sv9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    ov7.e().k(ov7.U4, 4, fi6.a0("TooLongError", null, 2131743598, new Object[0]), fi6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(ij7.s1(i9).n4.b1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    ov7.e().k(ov7.U4, 4, fi6.a0("TooLargeError", null, 2131743599, new Object[0]), fi6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(ij7.s1(i9).n4.a1.f() / 1024)));
                    return;
                } else {
                    ov7.e().k(ov7.U4, 4, fi6.a0("InvalidFormatError", null, 2131748902, new Object[0]), fi6.M0(2131751062, null));
                    return;
                }
            case 24:
                jw9 jw9Var = (jw9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                jw9Var.f();
                mw9 mw9Var = jw9Var.w;
                if (mw9Var != null) {
                    long p = mw9Var.p();
                    sw9 sw9Var = jw9Var.v;
                    if (sw9Var != null && p != Long.MAX_VALUE) {
                        sw9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = sw9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(sw9Var.y0);
                        }
                    }
                }
                jw9Var.k();
                mw9 mw9Var2 = jw9Var.w;
                if (mw9Var2 != null) {
                    mw9Var2.u();
                    jw9Var.w = null;
                }
                if (jw9Var.y0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                jw9Var.j.b("release waits for camera open results: pending=" + jw9Var.y0);
                jw9Var.z0 = handlerThread;
                return;
            case 25:
                ((jw9) this.b).a0((vx9) this.c);
                return;
            case 26:
                sw9 sw9Var2 = (sw9) this.b;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.c;
                sw9Var2.getClass();
                try {
                    try {
                        sw9Var2.f();
                        sw9Var2.r0 = true;
                    } finally {
                        countDownLatch2.countDown();
                    }
                } catch (RuntimeException e4) {
                    sw9Var2.x0 = e4;
                    sw9Var2.i();
                }
                return;
            case 27:
                kd1 kd1Var = (kd1) this.b;
                ky9 ky9Var = (ky9) this.c;
                ix9 ix9Var = kd1Var.a;
                if (ky9Var.getWidth() <= 0) {
                    ix9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new fv9(kd1Var, b3)).start();
                    return;
                }
                float width = ky9Var.getWidth() / ix9Var.getWidth();
                ValueAnimator valueAnimator = kd1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                kd1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                kd1Var.x.addUpdateListener(new um(kd1Var, ix9Var.getScaleX(), width, ((ky9Var.getWidth() / 2.0f) + ky9Var.getX()) - ((ix9Var.getWidth() / 2.0f) + ix9Var.getX()), ((ky9Var.getHeight() / 2.0f) + ky9Var.getY()) - ((ix9Var.getHeight() / 2.0f) + ix9Var.getY()), (byte) 4));
                kd1Var.x.addListener(new w88((Object) kd1Var, (Object) ky9Var, b));
                kd1Var.x.setDuration(320L);
                kd1Var.x.setInterpolator(f73.h);
                kd1Var.w = ky9Var;
                kd1Var.x.start();
                return;
            case 28:
                o89 o89Var = (o89) this.b;
                vx9 vx9Var = (vx9) this.c;
                cy9 cy9Var = (cy9) o89Var.b;
                cy9Var.S++;
                cy9Var.z = true;
                cy9Var.m.b("camera switch started: target=" + vx9Var);
                r rVar = (r) cy9Var.d.b;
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
                ax5 ax5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    ax5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    ax5Var.animate().cancel();
                    ax5Var.setAlpha(1.0f);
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
                rVar.e0.addListener(new eo(rVar, i10, b2));
                rVar.e0.start();
                zf4.b("RoundVideo camera flip started: facing=" + vx9Var + ", minimumDurationMs=580");
                rVar.z();
                cy9Var.o();
                return;
            default:
                yy9 yy9Var = (yy9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (yy9Var.w || yy9Var.P != nativeInstance) {
                    return;
                }
                zf4.b("[LivePlayer] broadcast asks to rejoin");
                yy9Var.Z = true;
                yy9Var.P.resetGroupInstance(true, false);
                return;
        }
    }
}
