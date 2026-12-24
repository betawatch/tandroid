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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Components.s;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hw9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:342|343|344|(3:391|392|(10:394|395|(2:386|387)|348|(1:350)|351|352|353|(1:(1:356))(7:358|359|360|361|362|363|364)|357))|346|(0)|348|(0)|351|352|353|(0)(0)|357) */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0980, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0981, code lost:
    
        tk4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:336:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:341:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08fd  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0931 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x08ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        byte b = 10;
        byte b2 = 4;
        byte b3 = 2;
        byte b4 = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                jw9 jw9Var = (jw9) this.b;
                TLObject tLObject = (TLObject) this.c;
                jw9Var.a2 = false;
                jw9Var.b2 = 0;
                f81 f81Var = jw9Var.Z1;
                f81Var.setLoading(false);
                if (!(tLObject instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    cn.E3(4.0f, f81Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject).result;
                if (richMessage == null) {
                    cn.E3(4.0f, f81Var, null);
                    return;
                }
                jw9Var.c2 = richMessage;
                jw9Var.W1.set(richMessage);
                f81Var.i(xo6.M0(2131754014, null), true, true);
                jw9Var.U0();
                suc sucVar = jw9Var.T1;
                if (sucVar != null) {
                    sucVar.O(true);
                    return;
                }
                return;
            case 1:
                b0a b0aVar = (b0a) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = cn.V0(uri);
                } catch (Exception e) {
                    tk4.g(e, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !ds1.t(str)) {
                    try {
                        query = b0aVar.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e2) {
                        e = e2;
                        str2 = null;
                        tk4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = b0aVar.getContext().getContentResolver().openInputStream(uri);
                        if (openInputStream == null) {
                        }
                        str = r9;
                        if (TextUtils.isEmpty(str)) {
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
                                        tk4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = b0aVar.getContext().getContentResolver().openInputStream(uri);
                                        if (openInputStream == null) {
                                        }
                                        str = r9;
                                        if (TextUtils.isEmpty(str)) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = "document_" + yxa.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = b0aVar.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file = new File(ok4.B(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        try {
                                            cn.D(openInputStream, fileOutputStream);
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
                                str = r9;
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
                    openInputStream = b0aVar.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = r9;
                }
                if (TextUtils.isEmpty(str) || !ds1.t(str)) {
                    return;
                }
                cn.g3(new hw9(b0aVar, str, b3));
                return;
            case 2:
                ((b0a) this.b).f2((String) this.c);
                return;
            case 3:
                b0a b0aVar2 = (b0a) this.b;
                my9 my9Var = (my9) this.c;
                long j = my9Var.a;
                int i5 = my9Var.d;
                int i6 = my9Var.c;
                ArrayList arrayList = b0aVar2.w3;
                int i7 = 0;
                while (true) {
                    if (i7 >= arrayList.size()) {
                        i7 = -1;
                    } else if (((nn0) arrayList.get(i7)).a != j) {
                        i7++;
                    }
                }
                if (i7 >= 0) {
                    KeyEvent.Callback m = b0aVar2.i3.m(i7);
                    if (m instanceof w3a) {
                        w3a w3aVar = (w3a) m;
                        w3aVar.A();
                        px9 editText = w3aVar.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i6, length)), Math.max(0, Math.min(i5, length)));
                        return;
                    }
                    if (!(m instanceof j3a)) {
                        if (m instanceof ww9) {
                            px9 captionEditText = ((ww9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i6, length2)), Math.max(0, Math.min(i5, length2)));
                            return;
                        }
                        return;
                    }
                    j3a j3aVar = (j3a) m;
                    px9 m2 = j3aVar.m(my9Var.b);
                    if (m2 == null) {
                        m2 = j3aVar.m(0);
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
                sz9 sz9Var = (sz9) this.b;
                nn0 nn0Var = (nn0) this.c;
                r9 = nn0Var != null ? sz9Var.e.K1(nn0Var) : null;
                if (r9 instanceof w3a) {
                    w3a w3aVar2 = (w3a) r9;
                    w3aVar2.A();
                    w3aVar2.getEditText().setSelection(w3aVar2.getEditText().length());
                    return;
                }
                return;
            case 5:
                e1a e1aVar = (e1a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = e1aVar.e;
                boolean z2 = e1aVar.d;
                d1a d1aVar = e1aVar.s;
                if (e1aVar.x) {
                    return;
                }
                e1aVar.H = 0;
                if (e1aVar.c || z2 || z) {
                    if ((tLObject2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                e1aVar.y = true;
                                e1aVar.e();
                                d1aVar.f(document);
                                return;
                            } else {
                                e1aVar.y = true;
                                e1aVar.e();
                                d1aVar.d(document);
                                return;
                            }
                        }
                        int i8 = e1aVar.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            e1aVar.y = true;
                            e1aVar.e();
                            d1aVar.a();
                            return;
                        }
                        e1aVar.y = true;
                        e1aVar.e();
                        if (!TextUtils.isEmpty(e1aVar.J) && fi7.i3(document) && (y = ok4.y(document.thumbs, j38.q5, false, null, false)) != null) {
                            ok4.I(i8).h0(e1aVar.J, y);
                            File file2 = new File(e1aVar.J);
                            ok4.I(i8);
                            cn.F(file2, ok4.M(y, null, true, true));
                        }
                        d1aVar.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo) != null) {
                    e1aVar.y = true;
                    e1aVar.e();
                    d1aVar.c(photo);
                    return;
                }
                e1aVar.y = true;
                e1aVar.e();
                d1aVar.a();
                return;
            case 6:
                e1a e1aVar2 = (e1a) this.b;
                String str3 = (String) this.c;
                if (e1aVar2.x || e1aVar2.y) {
                    return;
                }
                e1aVar2.a(str3);
                return;
            case 7:
                m3a m3 = ((j3a) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m3 != null) {
                    px9 px9Var = m3.a;
                    px9Var.P();
                    px9Var.setSelection(px9Var.length());
                    return;
                }
                return;
            case 8:
                j4a j4aVar = (j4a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof TL_account.TL_savedRingtonesNotModified) {
                        j4aVar.f(true);
                    } else if (tLObject3 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = tL_savedRingtones.ringtones;
                        ArrayList arrayList3 = j4aVar.e;
                        if (!j4aVar.f) {
                            j4aVar.f(false);
                            j4aVar.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = arrayList3.get(i9);
                            i9++;
                            i4a i4aVar = (i4a) obj;
                            if (i4aVar.b != null && (document2 = i4aVar.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), i4aVar.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = j4aVar.d();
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
                            i4a i4aVar2 = new i4a();
                            i4aVar2.a = document4;
                            i4aVar2.b = str4;
                            int i11 = j4aVar.d;
                            j4aVar.d = i11 + 1;
                            i4aVar2.c = i11;
                            arrayList3.add(i4aVar2);
                        }
                        edit.apply();
                        j38.f(j4aVar.c).k(j38.n5, new Object[0]);
                        SharedPreferences.Editor edit2 = j4aVar.d().edit();
                        long j2 = tL_savedRingtones.hash;
                        j4a.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        j4a.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    j4aVar.b();
                    return;
                }
                return;
            case 9:
                j4a j4aVar2 = (j4a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                while (b4 < arrayList4.size()) {
                    i4a i4aVar3 = (i4a) arrayList4.get(b4);
                    if (i4aVar3 != null && ((TextUtils.isEmpty(i4aVar3.b) || !new File(i4aVar3.b).exists()) && (document3 = i4aVar3.a) != null)) {
                        ok4.I(j4aVar2.c);
                        File L = ok4.L(document3);
                        if (L == null || !L.exists()) {
                            cn.g3(new hw9(j4aVar2, document3, b));
                        }
                    }
                    b4++;
                }
                return;
            case 10:
                j4a j4aVar3 = (j4a) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                ok4.I(j4aVar3.c).a0(document5, document5, 0, 0);
                return;
            case 11:
                k4a k4aVar = (k4a) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i12 = k4aVar.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    j38.e().k(j38.Y4, 4, xo6.a0("TooLongError", null, 2131743486, new Object[0]), xo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(pq7.v1(i12).r4.h1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    j38.e().k(j38.Y4, 4, xo6.a0("TooLargeError", null, 2131743487, new Object[0]), xo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(pq7.v1(i12).r4.g1.f() / 1024)));
                    return;
                } else {
                    j38.e().k(j38.Y4, 4, xo6.a0("InvalidFormatError", null, 2131748820, new Object[0]), xo6.M0(2131751026, null));
                    return;
                }
            case 12:
                d5a d5aVar = (d5a) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                d5aVar.f();
                f5a f5aVar = d5aVar.w;
                if (f5aVar != null) {
                    long r = f5aVar.r();
                    v5a v5aVar = d5aVar.v;
                    if (v5aVar != null && r != Long.MAX_VALUE) {
                        v5aVar.A = Math.max(0L, r) * 1000;
                        Handler handler = v5aVar.E;
                        if (handler != null) {
                            handler.removeCallbacks(v5aVar.d1);
                        }
                    }
                }
                d5aVar.m(d5aVar.N());
                f5a f5aVar2 = d5aVar.w;
                if (f5aVar2 != null) {
                    f5aVar2.w();
                    d5aVar.w = null;
                }
                if (d5aVar.z0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                d5aVar.j.b("release waits for camera open results: pending=" + d5aVar.z0);
                d5aVar.A0 = handlerThread;
                return;
            case 13:
                ((d5a) this.b).b0((y6a) this.c);
                return;
            case 14:
                v5a v5aVar2 = (v5a) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                v5aVar2.getClass();
                try {
                    try {
                        v5aVar2.n();
                        v5aVar2.W0 = true;
                    } catch (RuntimeException e4) {
                        v5aVar2.c1 = e4;
                        v5aVar2.t();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 15:
                bf1 bf1Var = (bf1) this.b;
                r7a r7aVar = (r7a) this.c;
                l6a l6aVar = bf1Var.a;
                if (r7aVar.getWidth() <= 0) {
                    l6aVar.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new hy9(bf1Var, b)).start();
                    return;
                }
                float width = r7aVar.getWidth() / l6aVar.getWidth();
                ValueAnimator valueAnimator = bf1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                bf1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                bf1Var.x.addUpdateListener(new vn(bf1Var, l6aVar.getScaleX(), width, ((r7aVar.getWidth() / 2.0f) + r7aVar.getX()) - ((l6aVar.getWidth() / 2.0f) + l6aVar.getX()), ((r7aVar.getHeight() / 2.0f) + r7aVar.getY()) - ((l6aVar.getHeight() / 2.0f) + l6aVar.getY()), (byte) 4));
                bf1Var.x.addListener(new fh8((Object) bf1Var, (Object) r7aVar, (byte) 14));
                bf1Var.x.setDuration(320L);
                bf1Var.x.setInterpolator(m93.h);
                bf1Var.w = r7aVar;
                bf1Var.x.start();
                return;
            case 16:
                zp8 zp8Var = (zp8) this.b;
                y6a y6aVar = (y6a) this.c;
                f7a f7aVar = (f7a) zp8Var.b;
                f7aVar.Z++;
                f7aVar.D = true;
                f7aVar.o.b("camera switch started: target=" + y6aVar);
                s sVar = (s) f7aVar.d.b;
                sVar.x0 = sVar.x0 + 1;
                ValueAnimator valueAnimator2 = sVar.j0;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    sVar.j0.cancel();
                    sVar.j0 = null;
                }
                sVar.s0 = true;
                sVar.t0 = false;
                sVar.u0 = false;
                sVar.v0 = false;
                sVar.w0 = SystemClock.elapsedRealtime();
                int i13 = sVar.x0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                sVar.j0 = ofFloat;
                ofFloat.setDuration(580L);
                sVar.j0.addListener(new fp(sVar, i13, b2));
                sVar.j0.start();
                tk4.b("RoundVideo camera flip started: facing=" + y6aVar + ", minimumDurationMs=580");
                sVar.X();
                f7aVar.u();
                return;
            case 17:
                e8a e8aVar = (e8a) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (e8aVar.w || e8aVar.S != nativeInstance) {
                    return;
                }
                tk4.b("[LivePlayer] broadcast asks to rejoin");
                e8aVar.c0 = true;
                e8aVar.S.resetGroupInstance(true, false);
                return;
            case 18:
                e8a e8aVar2 = (e8a) this.b;
                e8aVar2.d0 = (String) this.c;
                e8aVar2.N();
                return;
            case 19:
                d8a d8aVar = (d8a) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                e8a e8aVar3 = d8aVar.a;
                if (e8aVar3.w) {
                    return;
                }
                if (arrayList5.isEmpty()) {
                    e8aVar3.C(true);
                    return;
                }
                if (e8aVar3.y == null) {
                    TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                    e8aVar3.y = tL_groupCallParticipant;
                    tL_groupCallParticipant.peer = pq7.v1(e8aVar3.e).B1(e8aVar3.b);
                    e8aVar3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                    TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                    tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj2).channel));
                    }
                    e8aVar3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                    TLRPC.GroupCallParticipant groupCallParticipant = e8aVar3.y;
                    groupCallParticipant.video.endpoint = "unified";
                    groupCallParticipant.videoEndpoint = "unified";
                    return;
                }
                return;
            case 20:
                l8a l8aVar = (l8a) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (l8aVar.w || !l8aVar.S) {
                    return;
                }
                tk4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                l8aVar.K();
                return;
            case 21:
                j8a j8aVar = (j8a) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                l8a l8aVar2 = j8aVar.a;
                if (l8aVar2.w) {
                    return;
                }
                if (arrayList6.isEmpty()) {
                    l8aVar2.C(true);
                    return;
                }
                l8aVar2.C(false);
                if (l8aVar2.y == null) {
                    TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                    l8aVar2.y = tL_groupCallParticipant2;
                    tL_groupCallParticipant2.peer = pq7.v1(l8aVar2.e).B1(l8aVar2.b);
                    l8aVar2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                    TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                    tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                    int size3 = arrayList6.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList6.get(i3);
                        i3++;
                        tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj3).channel));
                    }
                    l8aVar2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                    TLRPC.GroupCallParticipant groupCallParticipant2 = l8aVar2.y;
                    groupCallParticipant2.video.endpoint = "unified";
                    groupCallParticipant2.videoEndpoint = "unified";
                    return;
                }
                return;
            case 22:
                qba qbaVar = (qba) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((et7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e5) {
                    tk4.g(e5, true);
                }
                cn.g3(new oba(qbaVar, b4));
                return;
            case 23:
                gz2 gz2Var = (gz2) this.b;
                String str5 = (String) this.c;
                gz2Var.M = str5;
                if (gz2Var.r) {
                    gz2Var.f.g(str5, true, false, gz2Var.s, gz2Var.w, gz2Var.y, gz2Var.x, -1, 1);
                }
                int i14 = hwc.w0;
                ArrayList arrayList7 = new ArrayList(j03.r(i14).i0);
                gz2Var.H = true;
                int i15 = gz2Var.J;
                gz2Var.J = i15 + 1;
                gz2Var.I = i15;
                gz2Var.f();
                Utilities.g.b(new g21((Object) gz2Var, (Object) str5, i15, (Object) arrayList7, i14, (byte) 8));
                return;
            case 24:
                wda wdaVar = (wda) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                int i16 = wdaVar.m;
                try {
                    et7.a0(i16).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = et7.a0(i16).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList8.size() && i2 != 100) {
                            uda udaVar = (uda) arrayList8.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, udaVar.a);
                            executeFast2.bindInteger(2, udaVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList8.size() > 100) {
                        SQLitePreparedStatement executeFast3 = et7.a0(i16).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList8.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((uda) arrayList8.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    et7.a0(i16).b.commitTransaction();
                    return;
                } catch (Exception e6) {
                    tk4.g(e6, true);
                    return;
                }
            case 25:
                lfa lfaVar = (lfa) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList9 = lfaVar.O;
                if (arrayList9.isEmpty() || (indexOf = arrayList9.indexOf(tL_sponsoredPeer)) < 0 || (K = lfaVar.K()) >= lfaVar.b()) {
                    return;
                }
                arrayList9.remove(indexOf);
                lfaVar.s(K + 1 + indexOf);
                int size4 = lfaVar.n0.e.size();
                int size5 = arrayList9.size();
                if (lfaVar.K0) {
                    size4 = Math.min(3, size4);
                }
                if (size5 + size4 <= 0) {
                    lfaVar.s(K);
                    return;
                }
                return;
            case 26:
                lfa lfaVar2 = (lfa) this.b;
                gq3 gq3Var = (gq3) this.c;
                lfaVar2.S();
                d61.b0(gq3Var).c(xo6.M0(2131754481, null)).j();
                return;
            case 27:
                bga bgaVar = (bga) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                message.send_state = 2;
                bgaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                bgaVar.getSendMessagesHelper().c0(message.id);
                bgaVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 28:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                du8 du8Var = (du8) this.c;
                secretMediaViewer.O = false;
                du8Var.a.u0(false, true);
                return;
            default:
                ((SecretMediaViewer) ((ct4) this.b).c).i((File) this.c);
                return;
        }
    }
}
