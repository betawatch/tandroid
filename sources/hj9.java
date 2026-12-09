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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hj9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:227|228|229|230|(1:232)|242|243|244|(3:291|292|(12:294|295|(2:286|287)|248|(1:250)|251|252|253|(1:(1:256))(7:258|259|260|261|262|263|264)|257|234|(1:240)(2:238|239)))|246|(0)|248|(0)|251|252|253|(0)(0)|257|234|(2:236|240)(1:241)) */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x062d, code lost:
    
        if (r2 == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x06f8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06f9, code lost:
    
        mf4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0664 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        byte b3 = 1;
        switch (this.a) {
            case 0:
                ((sj9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 1:
                Runnable runnable = (Runnable) this.b;
                m41 m41Var = (m41) this.c;
                runnable.run();
                m41Var.c(kh6.M0(2131754481, null)).j();
                return;
            case 2:
                e eVar = (e) this.b;
                wx9 wx9Var = (wx9) this.c;
                m41.b0(eVar).c(kh6.M0(2131754481, null)).j();
                bm.f3(wx9Var);
                return;
            case 3:
                xj9 xj9Var = (xj9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    udc.a().d.a(xj9Var.h.a.b(su8.c), 1);
                } catch (Exception unused) {
                }
                return;
            case 4:
                ((g05) this.c).D0(((jl9) this.b).b0());
                return;
            case 5:
                g05 g05Var = (g05) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (g05Var.isShowing()) {
                    runnable2.run();
                    return;
                }
                return;
            case 6:
                jl9 jl9Var = (jl9) this.b;
                if (jl9Var.H == ((hj9) this.c)) {
                    jl9Var.H = null;
                    return;
                }
                return;
            case 7:
                jl9 jl9Var2 = (jl9) this.b;
                zk9 zk9Var = (zk9) this.c;
                al9 al9Var = jl9Var2.d;
                if (al9Var.q != zk9Var) {
                    al9Var.q = zk9Var;
                    al9Var.s();
                }
                jl9Var2.w0();
                return;
            case 8:
                ((dv7) this.b).n((te8) this.c, dv7.I3);
                return;
            case 9:
                ((i25) this.c).a(c75.c(((pk9) this.b).a) ? new ozc() : new gqb());
                return;
            case 10:
                ((hr) this.b).k((Typeface) this.c);
                return;
            case 11:
                ((p43) this.b).onResult((dz4) this.c);
                return;
            case 12:
                rm9 rm9Var = (rm9) this.b;
                TLObject tLObject = (TLObject) this.c;
                rm9Var.X1 = false;
                rm9Var.Y1 = 0;
                l61 l61Var = rm9Var.W1;
                l61Var.setLoading(false);
                if (!(tLObject instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    bm.D3(4.0f, l61Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject).result;
                if (richMessage == null) {
                    bm.D3(4.0f, l61Var, null);
                    return;
                }
                rm9Var.Z1 = richMessage;
                rm9Var.T1.set(richMessage);
                l61Var.i(kh6.M0(2131754046, null), true, true);
                rm9Var.T0();
                bic bicVar = rm9Var.Q1;
                if (bicVar != null) {
                    bicVar.O(true);
                    return;
                }
                return;
            case 13:
                jq9 jq9Var = (jq9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = bm.U0(uri);
                } catch (Exception e) {
                    mf4.g(e, true);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    boolean u = nq1.u(str);
                    str3 = str;
                    break;
                }
                try {
                    query = jq9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                } catch (Exception e2) {
                    e = e2;
                    str2 = null;
                    mf4.g(e, true);
                    if (TextUtils.isEmpty(str2)) {
                    }
                    String replace = str2.replace('/', '_').replace('\\', '_');
                    openInputStream = jq9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str3 = r9;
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
                                    mf4.g(e, true);
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    String replace2 = str2.replace('/', '_').replace('\\', '_');
                                    openInputStream = jq9Var.getContext().getContentResolver().openInputStream(uri);
                                    if (openInputStream == null) {
                                    }
                                    str3 = r9;
                                    if (TextUtils.isEmpty(str3)) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "document_" + bna.p();
                            }
                            String replace22 = str2.replace('/', '_').replace('\\', '_');
                            openInputStream = jq9Var.getContext().getContentResolver().openInputStream(uri);
                            if (openInputStream == null) {
                                try {
                                    File file = new File(hf4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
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
                            if (TextUtils.isEmpty(str3) && nq1.u(str3)) {
                                bm.f3(new hj9(jq9Var, str3, (byte) 14));
                                return;
                            }
                            return;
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
                openInputStream = jq9Var.getContext().getContentResolver().openInputStream(uri);
                if (openInputStream == null) {
                }
                str3 = r9;
                if (TextUtils.isEmpty(str3)) {
                    return;
                } else {
                    return;
                }
            case 14:
                ((jq9) this.b).e2((String) this.c);
                return;
            case 15:
                jq9 jq9Var2 = (jq9) this.b;
                to9 to9Var = (to9) this.c;
                long j = to9Var.a;
                int i = to9Var.d;
                int i2 = to9Var.c;
                ArrayList arrayList = jq9Var2.u3;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = -1;
                    } else if (((vl0) arrayList.get(i3)).a != j) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    KeyEvent.Callback m = jq9Var2.g3.m(i3);
                    if (m instanceof fu9) {
                        fu9 fu9Var = (fu9) m;
                        fu9Var.A();
                        yn9 editText = fu9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i2, length)), Math.max(0, Math.min(i, length)));
                        return;
                    }
                    if (!(m instanceof rt9)) {
                        if (m instanceof fn9) {
                            yn9 captionEditText = ((fn9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i2, length2)), Math.max(0, Math.min(i, length2)));
                            return;
                        }
                        return;
                    }
                    rt9 rt9Var = (rt9) m;
                    yn9 n = rt9Var.n(to9Var.b);
                    if (n == null) {
                        n = rt9Var.n(0);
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
                aq9 aq9Var = (aq9) this.b;
                vl0 vl0Var = (vl0) this.c;
                r9 = vl0Var != null ? aq9Var.e.J1(vl0Var) : null;
                if (r9 instanceof fu9) {
                    fu9 fu9Var2 = (fu9) r9;
                    fu9Var2.A();
                    fu9Var2.getEditText().setSelection(fu9Var2.getEditText().length());
                    return;
                }
                return;
            case 17:
                mr9 mr9Var = (mr9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = mr9Var.e;
                boolean z2 = mr9Var.d;
                lr9 lr9Var = mr9Var.s;
                if (mr9Var.x) {
                    return;
                }
                mr9Var.E = 0;
                if (mr9Var.c || z2 || z) {
                    if ((tLObject2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                mr9Var.y = true;
                                mr9Var.e();
                                lr9Var.f(document);
                                return;
                            } else {
                                mr9Var.y = true;
                                mr9Var.e();
                                lr9Var.d(document);
                                return;
                            }
                        }
                        int i4 = mr9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            mr9Var.y = true;
                            mr9Var.e();
                            lr9Var.a();
                            return;
                        }
                        mr9Var.y = true;
                        mr9Var.e();
                        if (!TextUtils.isEmpty(mr9Var.G) && pa7.X2(document) && (x = hf4.x(document.thumbs, dv7.q5, false, null, false)) != null) {
                            hf4.H(i4).g0(mr9Var.G, x);
                            File file2 = new File(mr9Var.G);
                            hf4.H(i4);
                            bm.F(file2, hf4.L(x, null, true, true));
                        }
                        lr9Var.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo) != null) {
                    mr9Var.y = true;
                    mr9Var.e();
                    lr9Var.c(photo);
                    return;
                }
                mr9Var.y = true;
                mr9Var.e();
                lr9Var.a();
                return;
            case 18:
                mr9 mr9Var2 = (mr9) this.b;
                String str4 = (String) this.c;
                if (mr9Var2.x || mr9Var2.y) {
                    return;
                }
                mr9Var2.a(str4);
                return;
            case 19:
                ut9 m2 = ((rt9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m2 != null) {
                    yn9 yn9Var = m2.a;
                    yn9Var.P();
                    yn9Var.setSelection(yn9Var.length());
                    return;
                }
                return;
            case 20:
                tu9 tu9Var = (tu9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof TL_account.TL_savedRingtonesNotModified) {
                        tu9Var.f(true);
                    } else if (tLObject3 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = tL_savedRingtones.ringtones;
                        ArrayList arrayList3 = tu9Var.e;
                        if (!tu9Var.f) {
                            tu9Var.f(false);
                            tu9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList3.get(i5);
                            i5++;
                            su9 su9Var = (su9) obj;
                            if (su9Var.b != null && (document2 = su9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), su9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = tu9Var.d();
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
                            su9 su9Var2 = new su9();
                            su9Var2.a = document4;
                            su9Var2.b = str5;
                            int i7 = tu9Var.d;
                            tu9Var.d = i7 + 1;
                            su9Var2.c = i7;
                            arrayList3.add(su9Var2);
                        }
                        edit.apply();
                        dv7.f(tu9Var.c).k(dv7.j5, new Object[0]);
                        SharedPreferences.Editor edit2 = tu9Var.d().edit();
                        long j2 = tL_savedRingtones.hash;
                        tu9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        tu9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    tu9Var.b();
                    return;
                }
                return;
            case 21:
                tu9 tu9Var2 = (tu9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    su9 su9Var3 = (su9) arrayList4.get(i8);
                    if (su9Var3 != null && ((TextUtils.isEmpty(su9Var3.b) || !new File(su9Var3.b).exists()) && (document3 = su9Var3.a) != null)) {
                        hf4.H(tu9Var2.c);
                        File K = hf4.K(document3);
                        if (K == null || !K.exists()) {
                            bm.f3(new hj9(tu9Var2, document3, (byte) 22));
                        }
                    }
                }
                return;
            case 22:
                tu9 tu9Var3 = (tu9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                hf4.H(tu9Var3.c).Z(document5, document5, 0, 0);
                return;
            case 23:
                vu9 vu9Var = (vu9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = vu9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    dv7.e().k(dv7.U4, 4, kh6.a0("TooLongError", null, 2131743628, new Object[0]), kh6.a0("ErrorRingtoneDurationTooLong", null, 2131751062, Integer.valueOf(xi7.s1(i9).n4.d1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    dv7.e().k(dv7.U4, 4, kh6.a0("TooLargeError", null, 2131743629, new Object[0]), kh6.a0("ErrorRingtoneSizeTooBig", null, 2131751060, Integer.valueOf(xi7.s1(i9).n4.c1.f() / 1024)));
                    return;
                } else {
                    dv7.e().k(dv7.U4, 4, kh6.a0("InvalidFormatError", null, 2131748919, new Object[0]), kh6.M0(2131751061, null));
                    return;
                }
            case 24:
                mv9 mv9Var = (mv9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                mv9Var.f();
                pv9 pv9Var = mv9Var.w;
                if (pv9Var != null) {
                    long p = pv9Var.p();
                    vv9 vv9Var = mv9Var.v;
                    if (vv9Var != null && p != Long.MAX_VALUE) {
                        vv9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = vv9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(vv9Var.y0);
                        }
                    }
                }
                mv9Var.k();
                pv9 pv9Var2 = mv9Var.w;
                if (pv9Var2 != null) {
                    pv9Var2.u();
                    mv9Var.w = null;
                }
                if (mv9Var.y0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                mv9Var.j.b("release waits for camera open results: pending=" + mv9Var.y0);
                mv9Var.z0 = handlerThread;
                return;
            case 25:
                ((mv9) this.b).a0((yw9) this.c);
                return;
            case 26:
                vv9 vv9Var2 = (vv9) this.b;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.c;
                vv9Var2.getClass();
                try {
                    try {
                        vv9Var2.f();
                        vv9Var2.r0 = true;
                    } finally {
                        countDownLatch2.countDown();
                    }
                } catch (RuntimeException e4) {
                    vv9Var2.x0 = e4;
                    vv9Var2.i();
                }
                return;
            case 27:
                hd1 hd1Var = (hd1) this.b;
                nx9 nx9Var = (nx9) this.c;
                lw9 lw9Var = hd1Var.a;
                if (nx9Var.getWidth() <= 0) {
                    lw9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new ku9(hd1Var, b3)).start();
                    return;
                }
                float width = nx9Var.getWidth() / lw9Var.getWidth();
                ValueAnimator valueAnimator = hd1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                hd1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                hd1Var.x.addUpdateListener(new um(hd1Var, lw9Var.getScaleX(), width, ((nx9Var.getWidth() / 2.0f) + nx9Var.getX()) - ((lw9Var.getWidth() / 2.0f) + lw9Var.getX()), ((nx9Var.getHeight() / 2.0f) + nx9Var.getY()) - ((lw9Var.getHeight() / 2.0f) + lw9Var.getY()), (byte) 4));
                hd1Var.x.addListener(new qj8((Object) hd1Var, (Object) nx9Var, (byte) 13));
                hd1Var.x.setDuration(320L);
                hd1Var.x.setInterpolator(t63.h);
                hd1Var.w = nx9Var;
                hd1Var.x.start();
                return;
            case 28:
                dk9 dk9Var = (dk9) this.b;
                yw9 yw9Var = (yw9) this.c;
                fx9 fx9Var = (fx9) dk9Var.b;
                fx9Var.S++;
                fx9Var.z = true;
                fx9Var.m.b("camera switch started: target=" + yw9Var);
                r rVar = (r) fx9Var.d.b;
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
                gw5 gw5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    gw5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    gw5Var.animate().cancel();
                    gw5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i10 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(t63.h);
                rVar.e0.addUpdateListener(new ly0(rVar, i10, b2));
                rVar.e0.addListener(new co(rVar, i10, b));
                rVar.e0.start();
                mf4.b("RoundVideo camera flip started: facing=" + yw9Var + ", minimumDurationMs=580");
                rVar.z();
                fx9Var.o();
                return;
            default:
                cy9 cy9Var = (cy9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (cy9Var.w || cy9Var.P != nativeInstance) {
                    return;
                }
                mf4.b("[LivePlayer] broadcast asks to rejoin");
                cy9Var.Z = true;
                cy9Var.P.resetGroupInstance(true, false);
                return;
        }
    }
}
