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
import android.widget.FrameLayout;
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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class si9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ si9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:337|(2:338|339)|(3:386|387|(10:389|390|(2:381|382)|343|(1:345)|346|347|348|(1:(1:351))(7:353|354|355|356|357|358|359)|352))|341|(0)|343|(0)|346|347|348|(0)(0)|352) */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0953, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0954, code lost:
    
        if4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:331:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:336:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0904 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x08bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        TLRPC.PhotoSize x;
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
                ti9 ti9Var = (ti9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    adc.a().d.a(ti9Var.h.a.b(mt8.c), 1);
                } catch (Exception unused) {
                }
                return;
            case 1:
                ((mkc) this.c).a(y55.c(((sj9) this.b).a) ? new wyc() : new kpb());
                return;
            case 2:
                ((ar) this.b).k((Typeface) this.c);
                return;
            case 3:
                ((j43) this.b).onResult((zy4) this.c);
                return;
            case 4:
                xl9 xl9Var = (xl9) this.b;
                TLObject tLObject = (TLObject) this.c;
                xl9Var.X1 = false;
                xl9Var.Y1 = 0;
                g61 g61Var = xl9Var.W1;
                g61Var.setLoading(false);
                if (!(tLObject instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    ul.C3(4.0f, g61Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject).result;
                if (richMessage == null) {
                    ul.C3(4.0f, g61Var, null);
                    return;
                }
                xl9Var.Z1 = richMessage;
                xl9Var.T1.set(richMessage);
                g61Var.i(fg6.M0(2131754046, null), true, true);
                xl9Var.T0();
                hhc hhcVar = xl9Var.Q1;
                if (hhcVar != null) {
                    hhcVar.O(true);
                    return;
                }
                return;
            case 5:
                op9 op9Var = (op9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = ul.T0(uri);
                } catch (Exception e) {
                    if4.g(e, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !iq1.u(str)) {
                    try {
                        query = op9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e2) {
                        e = e2;
                        str2 = null;
                        if4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = op9Var.getContext().getContentResolver().openInputStream(uri);
                        if (openInputStream == null) {
                        }
                        str = r10;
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
                                        if4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = op9Var.getContext().getContentResolver().openInputStream(uri);
                                        if (openInputStream == null) {
                                        }
                                        str = r10;
                                        if (TextUtils.isEmpty(str)) {
                                        }
                                    }
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = "document_" + fma.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = op9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file = new File(df4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        try {
                                            ul.D(openInputStream, fileOutputStream);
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
                                str = r10;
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
                    openInputStream = op9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = r10;
                }
                if (TextUtils.isEmpty(str) || !iq1.u(str)) {
                    return;
                }
                ul.e3(new si9(op9Var, str, (byte) 6));
                return;
            case 6:
                ((op9) this.b).e2((String) this.c);
                return;
            case 7:
                op9 op9Var2 = (op9) this.b;
                zn9 zn9Var = (zn9) this.c;
                long j = zn9Var.a;
                int i5 = zn9Var.d;
                int i6 = zn9Var.c;
                ArrayList arrayList = op9Var2.u3;
                int i7 = 0;
                while (true) {
                    if (i7 >= arrayList.size()) {
                        i7 = -1;
                    } else if (((ql0) arrayList.get(i7)).a != j) {
                        i7++;
                    }
                }
                if (i7 >= 0) {
                    KeyEvent.Callback m = op9Var2.g3.m(i7);
                    if (m instanceof kt9) {
                        kt9 kt9Var = (kt9) m;
                        kt9Var.A();
                        en9 editText = kt9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i6, length)), Math.max(0, Math.min(i5, length)));
                        return;
                    }
                    if (!(m instanceof ws9)) {
                        if (m instanceof lm9) {
                            en9 captionEditText = ((lm9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i6, length2)), Math.max(0, Math.min(i5, length2)));
                            return;
                        }
                        return;
                    }
                    ws9 ws9Var = (ws9) m;
                    en9 n = ws9Var.n(zn9Var.b);
                    if (n == null) {
                        n = ws9Var.n(0);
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
            case 8:
                fp9 fp9Var = (fp9) this.b;
                ql0 ql0Var = (ql0) this.c;
                r10 = ql0Var != null ? fp9Var.e.J1(ql0Var) : null;
                if (r10 instanceof kt9) {
                    kt9 kt9Var2 = (kt9) r10;
                    kt9Var2.A();
                    kt9Var2.getEditText().setSelection(kt9Var2.getEditText().length());
                    return;
                }
                return;
            case 9:
                rq9 rq9Var = (rq9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = rq9Var.e;
                boolean z2 = rq9Var.d;
                qq9 qq9Var = rq9Var.s;
                if (rq9Var.x) {
                    return;
                }
                rq9Var.E = 0;
                if (rq9Var.c || z2 || z) {
                    if ((tLObject2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                rq9Var.y = true;
                                rq9Var.e();
                                qq9Var.f(document);
                                return;
                            } else {
                                rq9Var.y = true;
                                rq9Var.e();
                                qq9Var.d(document);
                                return;
                            }
                        }
                        int i8 = rq9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            rq9Var.y = true;
                            rq9Var.e();
                            qq9Var.a();
                            return;
                        }
                        rq9Var.y = true;
                        rq9Var.e();
                        if (!TextUtils.isEmpty(rq9Var.G) && k97.X2(document) && (x = df4.x(document.thumbs, yt7.q5, false, null, false)) != null) {
                            df4.H(i8).g0(rq9Var.G, x);
                            File file2 = new File(rq9Var.G);
                            df4.H(i8);
                            ul.F(file2, df4.L(x, null, true, true));
                        }
                        qq9Var.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo) != null) {
                    rq9Var.y = true;
                    rq9Var.e();
                    qq9Var.c(photo);
                    return;
                }
                rq9Var.y = true;
                rq9Var.e();
                qq9Var.a();
                return;
            case 10:
                rq9 rq9Var2 = (rq9) this.b;
                String str3 = (String) this.c;
                if (rq9Var2.x || rq9Var2.y) {
                    return;
                }
                rq9Var2.a(str3);
                return;
            case 11:
                zs9 m2 = ((ws9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m2 != null) {
                    en9 en9Var = m2.a;
                    en9Var.P();
                    en9Var.setSelection(en9Var.length());
                    return;
                }
                return;
            case 12:
                xt9 xt9Var = (xt9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof TL_account.TL_savedRingtonesNotModified) {
                        xt9Var.f(true);
                    } else if (tLObject3 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = tL_savedRingtones.ringtones;
                        ArrayList arrayList3 = xt9Var.e;
                        if (!xt9Var.f) {
                            xt9Var.f(false);
                            xt9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = arrayList3.get(i9);
                            i9++;
                            wt9 wt9Var = (wt9) obj;
                            if (wt9Var.b != null && (document2 = wt9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), wt9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = xt9Var.d();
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
                            wt9 wt9Var2 = new wt9();
                            wt9Var2.a = document4;
                            wt9Var2.b = str4;
                            int i11 = xt9Var.d;
                            xt9Var.d = i11 + 1;
                            wt9Var2.c = i11;
                            arrayList3.add(wt9Var2);
                        }
                        edit.apply();
                        yt7.f(xt9Var.c).k(yt7.j5, new Object[0]);
                        SharedPreferences.Editor edit2 = xt9Var.d().edit();
                        long j2 = tL_savedRingtones.hash;
                        xt9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        xt9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    xt9Var.b();
                    return;
                }
                return;
            case 13:
                xt9 xt9Var2 = (xt9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                while (b3 < arrayList4.size()) {
                    wt9 wt9Var3 = (wt9) arrayList4.get(b3);
                    if (wt9Var3 != null && ((TextUtils.isEmpty(wt9Var3.b) || !new File(wt9Var3.b).exists()) && (document3 = wt9Var3.a) != null)) {
                        df4.H(xt9Var2.c);
                        File K2 = df4.K(document3);
                        if (K2 == null || !K2.exists()) {
                            ul.e3(new si9(xt9Var2, document3, (byte) 14));
                        }
                    }
                    b3++;
                }
                return;
            case 14:
                xt9 xt9Var3 = (xt9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                df4.H(xt9Var3.c).Z(document5, document5, 0, 0);
                return;
            case 15:
                zt9 zt9Var = (zt9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i12 = zt9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    yt7.e().k(yt7.U4, 4, fg6.a0("TooLongError", null, 2131743637, new Object[0]), fg6.a0("ErrorRingtoneDurationTooLong", null, 2131751062, Integer.valueOf(qh7.s1(i12).n4.d1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    yt7.e().k(yt7.U4, 4, fg6.a0("TooLargeError", null, 2131743638, new Object[0]), fg6.a0("ErrorRingtoneSizeTooBig", null, 2131751060, Integer.valueOf(qh7.s1(i12).n4.c1.f() / 1024)));
                    return;
                } else {
                    yt7.e().k(yt7.U4, 4, fg6.a0("InvalidFormatError", null, 2131748928, new Object[0]), fg6.M0(2131751061, null));
                    return;
                }
            case 16:
                qu9 qu9Var = (qu9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                qu9Var.f();
                tu9 tu9Var = qu9Var.w;
                if (tu9Var != null) {
                    long p = tu9Var.p();
                    zu9 zu9Var = qu9Var.v;
                    if (zu9Var != null && p != Long.MAX_VALUE) {
                        zu9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = zu9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(zu9Var.y0);
                        }
                    }
                }
                qu9Var.k();
                tu9 tu9Var2 = qu9Var.w;
                if (tu9Var2 != null) {
                    tu9Var2.u();
                    qu9Var.w = null;
                }
                if (qu9Var.y0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                qu9Var.j.b("release waits for camera open results: pending=" + qu9Var.y0);
                qu9Var.z0 = handlerThread;
                return;
            case 17:
                ((qu9) this.b).a0((cw9) this.c);
                return;
            case 18:
                zu9 zu9Var2 = (zu9) this.b;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.c;
                zu9Var2.getClass();
                try {
                    try {
                        zu9Var2.f();
                        zu9Var2.r0 = true;
                    } catch (RuntimeException e4) {
                        zu9Var2.x0 = e4;
                        zu9Var2.i();
                    }
                    return;
                } finally {
                    countDownLatch2.countDown();
                }
            case 19:
                cd1 cd1Var = (cd1) this.b;
                rw9 rw9Var = (rw9) this.c;
                pv9 pv9Var = cd1Var.a;
                if (rw9Var.getWidth() <= 0) {
                    pv9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new u79(cd1Var, (byte) 25)).start();
                    return;
                }
                float width = rw9Var.getWidth() / pv9Var.getWidth();
                ValueAnimator valueAnimator = cd1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                cd1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                cd1Var.x.addUpdateListener(new nm(cd1Var, pv9Var.getScaleX(), width, ((rw9Var.getWidth() / 2.0f) + rw9Var.getX()) - ((pv9Var.getWidth() / 2.0f) + pv9Var.getX()), ((rw9Var.getHeight() / 2.0f) + rw9Var.getY()) - ((pv9Var.getHeight() / 2.0f) + pv9Var.getY()), (byte) 4));
                cd1Var.x.addListener(new li8((Object) cd1Var, (Object) rw9Var, (byte) 13));
                cd1Var.x.setDuration(320L);
                cd1Var.x.setInterpolator(n63.h);
                cd1Var.w = rw9Var;
                cd1Var.x.start();
                return;
            case 20:
                sg9 sg9Var = (sg9) this.b;
                cw9 cw9Var = (cw9) this.c;
                jw9 jw9Var = (jw9) sg9Var.b;
                jw9Var.S++;
                jw9Var.z = true;
                jw9Var.m.b("camera switch started: target=" + cw9Var);
                r rVar = (r) jw9Var.d.b;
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
                cv5 cv5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    cv5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    cv5Var.animate().cancel();
                    cv5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i13 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(n63.h);
                rVar.e0.addUpdateListener(new gy0(rVar, i13, b2));
                rVar.e0.addListener(new vn(rVar, i13, b));
                rVar.e0.start();
                if4.b("RoundVideo camera flip started: facing=" + cw9Var + ", minimumDurationMs=580");
                rVar.z();
                jw9Var.o();
                return;
            case 21:
                fx9 fx9Var = (fx9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (fx9Var.w || fx9Var.P != nativeInstance) {
                    return;
                }
                if4.b("[LivePlayer] broadcast asks to rejoin");
                fx9Var.Z = true;
                fx9Var.P.resetGroupInstance(true, false);
                return;
            case 22:
                fx9 fx9Var2 = (fx9) this.b;
                fx9Var2.a0 = (String) this.c;
                fx9Var2.N();
                return;
            case 23:
                ex9 ex9Var = (ex9) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                fx9 fx9Var3 = ex9Var.a;
                if (fx9Var3.w) {
                    return;
                }
                if (arrayList5.isEmpty()) {
                    fx9Var3.C(true);
                    return;
                }
                if (fx9Var3.y == null) {
                    TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                    fx9Var3.y = tL_groupCallParticipant;
                    tL_groupCallParticipant.peer = qh7.s1(fx9Var3.e).y1(fx9Var3.b);
                    fx9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                    TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                    tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj2).channel));
                    }
                    fx9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                    TLRPC.GroupCallParticipant groupCallParticipant = fx9Var3.y;
                    groupCallParticipant.video.endpoint = "unified";
                    groupCallParticipant.videoEndpoint = "unified";
                    return;
                }
                return;
            case 24:
                nx9 nx9Var = (nx9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (nx9Var.w || !nx9Var.P) {
                    return;
                }
                if4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                nx9Var.K();
                return;
            case 25:
                kx9 kx9Var = (kx9) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                nx9 nx9Var2 = kx9Var.a;
                if (nx9Var2.w) {
                    return;
                }
                if (arrayList6.isEmpty()) {
                    nx9Var2.C(true);
                    return;
                }
                nx9Var2.C(false);
                if (nx9Var2.y == null) {
                    TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                    nx9Var2.y = tL_groupCallParticipant2;
                    tL_groupCallParticipant2.peer = qh7.s1(nx9Var2.e).y1(nx9Var2.b);
                    nx9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                    TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                    tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                    int size3 = arrayList6.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList6.get(i3);
                        i3++;
                        tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                    }
                    nx9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                    TLRPC.GroupCallParticipant groupCallParticipant2 = nx9Var2.y;
                    groupCallParticipant2.video.endpoint = "unified";
                    groupCallParticipant2.videoEndpoint = "unified";
                    return;
                }
                return;
            case 26:
                p0a p0aVar = (p0a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((gk7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e5) {
                    if4.g(e5, true);
                }
                ul.e3(new n0a(p0aVar, b3));
                return;
            case 27:
                n2a n2aVar = (n2a) this.b;
                String str5 = (String) this.c;
                n2aVar.J = str5;
                if (n2aVar.r) {
                    n2aVar.f.g(str5, true, false, n2aVar.s, n2aVar.w, n2aVar.y, n2aVar.x, -1, 1);
                }
                int i14 = uic.t0;
                ArrayList arrayList7 = new ArrayList(nx2.r(i14).f0);
                n2aVar.E = true;
                int i15 = n2aVar.G;
                n2aVar.G = i15 + 1;
                n2aVar.F = i15;
                n2aVar.f();
                Utilities.g.b(new l01((Object) n2aVar, (Object) str5, i15, (Object) arrayList7, i14, (byte) 8));
                return;
            case 28:
                u2a u2aVar = (u2a) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                int i16 = u2aVar.m;
                try {
                    gk7.a0(i16).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = gk7.a0(i16).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList8.size() && i2 != 100) {
                            s2a s2aVar = (s2a) arrayList8.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, s2aVar.a);
                            executeFast2.bindInteger(2, s2aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList8.size() > 100) {
                        SQLitePreparedStatement executeFast3 = gk7.a0(i16).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList8.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((s2a) arrayList8.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    gk7.a0(i16).b.commitTransaction();
                    return;
                } catch (Exception e6) {
                    if4.g(e6, true);
                    return;
                }
            default:
                j4a j4aVar = (j4a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList9 = j4aVar.L;
                if (arrayList9.isEmpty() || (indexOf = arrayList9.indexOf(tL_sponsoredPeer)) < 0 || (K = j4aVar.K()) >= j4aVar.b()) {
                    return;
                }
                arrayList9.remove(indexOf);
                j4aVar.r(K + 1 + indexOf);
                int size4 = j4aVar.k0.e.size();
                int size5 = arrayList9.size();
                if (j4aVar.H0) {
                    size4 = Math.min(3, size4);
                }
                if (size5 + size4 <= 0) {
                    j4aVar.r(K);
                    return;
                }
                return;
        }
    }
}
