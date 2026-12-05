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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hi9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:337|(2:338|339)|(3:386|387|(10:389|390|(2:381|382)|343|(1:345)|346|347|348|(1:(1:351))(7:353|354|355|356|357|358|359)|352))|341|(0)|343|(0)|346|347|348|(0)(0)|352) */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0953, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0954, code lost:
    
        ef4.g(r0, true);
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
                ii9 ii9Var = (ii9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    vcc.a().d.a(ii9Var.h.a.b(gt8.c), 1);
                } catch (Exception unused) {
                }
                return;
            case 1:
                ((fkc) this.c).a(s55.c(((hj9) this.b).a) ? new pyc() : new cpb());
                return;
            case 2:
                ((vq) this.b).k((Typeface) this.c);
                return;
            case 3:
                ((f43) this.b).onResult((ty4) this.c);
                return;
            case 4:
                ml9 ml9Var = (ml9) this.b;
                TLObject tLObject = (TLObject) this.c;
                ml9Var.X1 = false;
                ml9Var.Y1 = 0;
                b61 b61Var = ml9Var.W1;
                b61Var.setLoading(false);
                if (!(tLObject instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    pl.C3(4.0f, b61Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject).result;
                if (richMessage == null) {
                    pl.C3(4.0f, b61Var, null);
                    return;
                }
                ml9Var.Z1 = richMessage;
                ml9Var.T1.set(richMessage);
                b61Var.i(ag6.M0(2131754046, null), true, true);
                ml9Var.T0();
                ahc ahcVar = ml9Var.Q1;
                if (ahcVar != null) {
                    ahcVar.O(true);
                    return;
                }
                return;
            case 5:
                dp9 dp9Var = (dp9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = pl.T0(uri);
                } catch (Exception e) {
                    ef4.g(e, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !cq1.u(str)) {
                    try {
                        query = dp9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e2) {
                        e = e2;
                        str2 = null;
                        ef4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = dp9Var.getContext().getContentResolver().openInputStream(uri);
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
                                        ef4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = dp9Var.getContext().getContentResolver().openInputStream(uri);
                                        if (openInputStream == null) {
                                        }
                                        str = r10;
                                        if (TextUtils.isEmpty(str)) {
                                        }
                                    }
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = "document_" + tla.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = dp9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file = new File(ze4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        try {
                                            pl.D(openInputStream, fileOutputStream);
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
                    openInputStream = dp9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = r10;
                }
                if (TextUtils.isEmpty(str) || !cq1.u(str)) {
                    return;
                }
                pl.e3(new hi9(dp9Var, str, (byte) 6));
                return;
            case 6:
                ((dp9) this.b).d2((String) this.c);
                return;
            case 7:
                dp9 dp9Var2 = (dp9) this.b;
                on9 on9Var = (on9) this.c;
                long j = on9Var.a;
                int i5 = on9Var.d;
                int i6 = on9Var.c;
                ArrayList arrayList = dp9Var2.t3;
                int i7 = 0;
                while (true) {
                    if (i7 >= arrayList.size()) {
                        i7 = -1;
                    } else if (((kl0) arrayList.get(i7)).a != j) {
                        i7++;
                    }
                }
                if (i7 >= 0) {
                    KeyEvent.Callback m = dp9Var2.f3.m(i7);
                    if (m instanceof zs9) {
                        zs9 zs9Var = (zs9) m;
                        zs9Var.A();
                        tm9 editText = zs9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i6, length)), Math.max(0, Math.min(i5, length)));
                        return;
                    }
                    if (!(m instanceof ls9)) {
                        if (m instanceof am9) {
                            tm9 captionEditText = ((am9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i6, length2)), Math.max(0, Math.min(i5, length2)));
                            return;
                        }
                        return;
                    }
                    ls9 ls9Var = (ls9) m;
                    tm9 n = ls9Var.n(on9Var.b);
                    if (n == null) {
                        n = ls9Var.n(0);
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
                uo9 uo9Var = (uo9) this.b;
                kl0 kl0Var = (kl0) this.c;
                r10 = kl0Var != null ? uo9Var.e.I1(kl0Var) : null;
                if (r10 instanceof zs9) {
                    zs9 zs9Var2 = (zs9) r10;
                    zs9Var2.A();
                    zs9Var2.getEditText().setSelection(zs9Var2.getEditText().length());
                    return;
                }
                return;
            case 9:
                gq9 gq9Var = (gq9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = gq9Var.e;
                boolean z2 = gq9Var.d;
                fq9 fq9Var = gq9Var.s;
                if (gq9Var.x) {
                    return;
                }
                gq9Var.E = 0;
                if (gq9Var.c || z2 || z) {
                    if ((tLObject2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                gq9Var.y = true;
                                gq9Var.e();
                                fq9Var.f(document);
                                return;
                            } else {
                                gq9Var.y = true;
                                gq9Var.e();
                                fq9Var.d(document);
                                return;
                            }
                        }
                        int i8 = gq9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            gq9Var.y = true;
                            gq9Var.e();
                            fq9Var.a();
                            return;
                        }
                        gq9Var.y = true;
                        gq9Var.e();
                        if (!TextUtils.isEmpty(gq9Var.G) && e97.X2(document) && (x = ze4.x(document.thumbs, rt7.q5, false, null, false)) != null) {
                            ze4.H(i8).g0(gq9Var.G, x);
                            File file2 = new File(gq9Var.G);
                            ze4.H(i8);
                            pl.F(file2, ze4.L(x, null, true, true));
                        }
                        fq9Var.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo) != null) {
                    gq9Var.y = true;
                    gq9Var.e();
                    fq9Var.c(photo);
                    return;
                }
                gq9Var.y = true;
                gq9Var.e();
                fq9Var.a();
                return;
            case 10:
                gq9 gq9Var2 = (gq9) this.b;
                String str3 = (String) this.c;
                if (gq9Var2.x || gq9Var2.y) {
                    return;
                }
                gq9Var2.a(str3);
                return;
            case 11:
                os9 m2 = ((ls9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m2 != null) {
                    tm9 tm9Var = m2.a;
                    tm9Var.P();
                    tm9Var.setSelection(tm9Var.length());
                    return;
                }
                return;
            case 12:
                nt9 nt9Var = (nt9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof TL_account.TL_savedRingtonesNotModified) {
                        nt9Var.f(true);
                    } else if (tLObject3 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = tL_savedRingtones.ringtones;
                        ArrayList arrayList3 = nt9Var.e;
                        if (!nt9Var.f) {
                            nt9Var.f(false);
                            nt9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = arrayList3.get(i9);
                            i9++;
                            mt9 mt9Var = (mt9) obj;
                            if (mt9Var.b != null && (document2 = mt9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), mt9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = nt9Var.d();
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
                            mt9 mt9Var2 = new mt9();
                            mt9Var2.a = document4;
                            mt9Var2.b = str4;
                            int i11 = nt9Var.d;
                            nt9Var.d = i11 + 1;
                            mt9Var2.c = i11;
                            arrayList3.add(mt9Var2);
                        }
                        edit.apply();
                        rt7.f(nt9Var.c).k(rt7.j5, new Object[0]);
                        SharedPreferences.Editor edit2 = nt9Var.d().edit();
                        long j2 = tL_savedRingtones.hash;
                        nt9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        nt9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    nt9Var.b();
                    return;
                }
                return;
            case 13:
                nt9 nt9Var2 = (nt9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                while (b3 < arrayList4.size()) {
                    mt9 mt9Var3 = (mt9) arrayList4.get(b3);
                    if (mt9Var3 != null && ((TextUtils.isEmpty(mt9Var3.b) || !new File(mt9Var3.b).exists()) && (document3 = mt9Var3.a) != null)) {
                        ze4.H(nt9Var2.c);
                        File K2 = ze4.K(document3);
                        if (K2 == null || !K2.exists()) {
                            pl.e3(new hi9(nt9Var2, document3, (byte) 14));
                        }
                    }
                    b3++;
                }
                return;
            case 14:
                nt9 nt9Var3 = (nt9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                ze4.H(nt9Var3.c).Z(document5, document5, 0, 0);
                return;
            case 15:
                ot9 ot9Var = (ot9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i12 = ot9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    rt7.e().k(rt7.U4, 4, ag6.a0("TooLongError", null, 2131743636, new Object[0]), ag6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(kh7.s1(i12).n4.d1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    rt7.e().k(rt7.U4, 4, ag6.a0("TooLargeError", null, 2131743637, new Object[0]), ag6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(kh7.s1(i12).n4.c1.f() / 1024)));
                    return;
                } else {
                    rt7.e().k(rt7.U4, 4, ag6.a0("InvalidFormatError", null, 2131748927, new Object[0]), ag6.M0(2131751060, null));
                    return;
                }
            case 16:
                fu9 fu9Var = (fu9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                fu9Var.f();
                iu9 iu9Var = fu9Var.w;
                if (iu9Var != null) {
                    long p = iu9Var.p();
                    ou9 ou9Var = fu9Var.v;
                    if (ou9Var != null && p != Long.MAX_VALUE) {
                        ou9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = ou9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(ou9Var.y0);
                        }
                    }
                }
                fu9Var.k();
                iu9 iu9Var2 = fu9Var.w;
                if (iu9Var2 != null) {
                    iu9Var2.u();
                    fu9Var.w = null;
                }
                if (fu9Var.y0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                fu9Var.j.b("release waits for camera open results: pending=" + fu9Var.y0);
                fu9Var.z0 = handlerThread;
                return;
            case 17:
                ((fu9) this.b).a0((rv9) this.c);
                return;
            case 18:
                ou9 ou9Var2 = (ou9) this.b;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.c;
                ou9Var2.getClass();
                try {
                    try {
                        ou9Var2.f();
                        ou9Var2.r0 = true;
                    } catch (RuntimeException e4) {
                        ou9Var2.x0 = e4;
                        ou9Var2.i();
                    }
                    return;
                } finally {
                    countDownLatch2.countDown();
                }
            case 19:
                xc1 xc1Var = (xc1) this.b;
                gw9 gw9Var = (gw9) this.c;
                ev9 ev9Var = xc1Var.a;
                if (gw9Var.getWidth() <= 0) {
                    ev9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new l79(xc1Var, (byte) 25)).start();
                    return;
                }
                float width = gw9Var.getWidth() / ev9Var.getWidth();
                ValueAnimator valueAnimator = xc1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                xc1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                xc1Var.x.addUpdateListener(new im(xc1Var, ev9Var.getScaleX(), width, ((gw9Var.getWidth() / 2.0f) + gw9Var.getX()) - ((ev9Var.getWidth() / 2.0f) + ev9Var.getX()), ((gw9Var.getHeight() / 2.0f) + gw9Var.getY()) - ((ev9Var.getHeight() / 2.0f) + ev9Var.getY()), (byte) 4));
                xc1Var.x.addListener(new ik8((Object) xc1Var, (Object) gw9Var, (byte) 12));
                xc1Var.x.setDuration(320L);
                xc1Var.x.setInterpolator(j63.h);
                xc1Var.w = gw9Var;
                xc1Var.x.start();
                return;
            case 20:
                mc9 mc9Var = (mc9) this.b;
                rv9 rv9Var = (rv9) this.c;
                yv9 yv9Var = (yv9) mc9Var.b;
                yv9Var.S++;
                yv9Var.z = true;
                yv9Var.m.b("camera switch started: target=" + rv9Var);
                r rVar = (r) yv9Var.d.b;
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
                xu5 xu5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    xu5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    xu5Var.animate().cancel();
                    xu5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i13 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(j63.h);
                rVar.e0.addUpdateListener(new by0(rVar, i13, b2));
                rVar.e0.addListener(new qn(rVar, i13, b));
                rVar.e0.start();
                ef4.b("RoundVideo camera flip started: facing=" + rv9Var + ", minimumDurationMs=580");
                rVar.z();
                yv9Var.o();
                return;
            case 21:
                uw9 uw9Var = (uw9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (uw9Var.w || uw9Var.P != nativeInstance) {
                    return;
                }
                ef4.b("[LivePlayer] broadcast asks to rejoin");
                uw9Var.Z = true;
                uw9Var.P.resetGroupInstance(true, false);
                return;
            case 22:
                uw9 uw9Var2 = (uw9) this.b;
                uw9Var2.a0 = (String) this.c;
                uw9Var2.N();
                return;
            case 23:
                tw9 tw9Var = (tw9) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                uw9 uw9Var3 = tw9Var.a;
                if (uw9Var3.w) {
                    return;
                }
                if (arrayList5.isEmpty()) {
                    uw9Var3.C(true);
                    return;
                }
                if (uw9Var3.y == null) {
                    TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                    uw9Var3.y = tL_groupCallParticipant;
                    tL_groupCallParticipant.peer = kh7.s1(uw9Var3.e).y1(uw9Var3.b);
                    uw9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                    TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                    tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj2).channel));
                    }
                    uw9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                    TLRPC.GroupCallParticipant groupCallParticipant = uw9Var3.y;
                    groupCallParticipant.video.endpoint = "unified";
                    groupCallParticipant.videoEndpoint = "unified";
                    return;
                }
                return;
            case 24:
                cx9 cx9Var = (cx9) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (cx9Var.w || !cx9Var.P) {
                    return;
                }
                ef4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                cx9Var.K();
                return;
            case 25:
                zw9 zw9Var = (zw9) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                cx9 cx9Var2 = zw9Var.a;
                if (cx9Var2.w) {
                    return;
                }
                if (arrayList6.isEmpty()) {
                    cx9Var2.C(true);
                    return;
                }
                cx9Var2.C(false);
                if (cx9Var2.y == null) {
                    TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                    cx9Var2.y = tL_groupCallParticipant2;
                    tL_groupCallParticipant2.peer = kh7.s1(cx9Var2.e).y1(cx9Var2.b);
                    cx9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                    TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                    tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                    int size3 = arrayList6.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList6.get(i3);
                        i3++;
                        tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                    }
                    cx9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                    TLRPC.GroupCallParticipant groupCallParticipant2 = cx9Var2.y;
                    groupCallParticipant2.video.endpoint = "unified";
                    groupCallParticipant2.videoEndpoint = "unified";
                    return;
                }
                return;
            case 26:
                e0a e0aVar = (e0a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((ak7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e5) {
                    ef4.g(e5, true);
                }
                pl.e3(new c0a(e0aVar, b3));
                return;
            case 27:
                ew2 ew2Var = (ew2) this.b;
                String str5 = (String) this.c;
                ew2Var.J = str5;
                if (ew2Var.r) {
                    ew2Var.f.g(str5, true, false, ew2Var.s, ew2Var.w, ew2Var.y, ew2Var.x, -1, 1);
                }
                int i14 = nic.t0;
                ArrayList arrayList7 = new ArrayList(ix2.r(i14).f0);
                ew2Var.E = true;
                int i15 = ew2Var.G;
                ew2Var.G = i15 + 1;
                ew2Var.F = i15;
                ew2Var.f();
                Utilities.g.b(new g01((Object) ew2Var, (Object) str5, i15, (Object) arrayList7, i14, (byte) 8));
                return;
            case 28:
                j2a j2aVar = (j2a) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                int i16 = j2aVar.m;
                try {
                    ak7.a0(i16).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = ak7.a0(i16).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList8.size() && i2 != 100) {
                            h2a h2aVar = (h2a) arrayList8.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, h2aVar.a);
                            executeFast2.bindInteger(2, h2aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList8.size() > 100) {
                        SQLitePreparedStatement executeFast3 = ak7.a0(i16).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList8.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((h2a) arrayList8.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    ak7.a0(i16).b.commitTransaction();
                    return;
                } catch (Exception e6) {
                    ef4.g(e6, true);
                    return;
                }
            default:
                z3a z3aVar = (z3a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList9 = z3aVar.L;
                if (arrayList9.isEmpty() || (indexOf = arrayList9.indexOf(tL_sponsoredPeer)) < 0 || (K = z3aVar.K()) >= z3aVar.b()) {
                    return;
                }
                arrayList9.remove(indexOf);
                z3aVar.s(K + 1 + indexOf);
                int size4 = z3aVar.k0.e.size();
                int size5 = arrayList9.size();
                if (z3aVar.H0) {
                    size4 = Math.min(3, size4);
                }
                if (size5 + size4 <= 0) {
                    z3aVar.s(K);
                    return;
                }
                return;
        }
    }
}
