// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.Logging;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class twb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ twb(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0189, code lost:
    
        r5 = 1;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        int i;
        int i2;
        lm lmVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        lm lmVar2;
        EGLContext eglCreateContext;
        int i3 = 2;
        char c = 2;
        ru1 ru1Var = null;
        ru1Var = null;
        ru1Var = null;
        final byte b = 1;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                uwb uwbVar = (uwb) this.b;
                TLObject tLObject = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = uwbVar.d;
                if (tLObject instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject).timezones);
                    SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
                    tLObject.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    lq7.f(uwbVar.a).k(lq7.s3, new Object[0]);
                }
                uwbVar.c = true;
                uwbVar.b = false;
                return;
            case 1:
                ixb ixbVar = (ixb) this.b;
                cv1 cv1Var = (cv1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                a77 a77Var = ixbVar.H;
                int i4 = todoItem.id;
                if (a77Var != null && (message = a77Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    a77.B0(message);
                    ru1Var = new ru1();
                    ru1Var.a = a77Var;
                    ru1Var.b = -1;
                    ru1Var.c = -1;
                    ru1Var.g = true;
                    ru1Var.d = i4;
                    ru1Var.f();
                }
                cv1Var.dc(a77Var, ru1Var);
                ixbVar.b(false);
                return;
            case 2:
                y0c y0cVar = (y0c) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = y0cVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = y0cVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                y0cVar.d.f();
                if (y0cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    y0cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new opa(y0cVar, (byte) 26));
                    y0cVar.E.setDuration(100L);
                    y0cVar.E.start();
                } else {
                    y0cVar.F = 1.0f;
                }
                hl.r(y0cVar.J);
                if (y0cVar.G.getVisibility() == 0) {
                    y0cVar.G.animate().alpha(0.0f).setListener(new u0c(y0cVar, c)).start();
                    return;
                }
                return;
            case 3:
                r3c r3cVar = (r3c) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                r3cVar.s.d(arrayList5, r3cVar.a);
                runnable.run();
                return;
            case 4:
                m3c m3cVar = (m3c) this.b;
                String str = (String) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = m3cVar.g0;
                if (str.equals(m3cVar.e0)) {
                    int i5 = m3cVar.n0;
                    m3cVar.s0 = false;
                    m3cVar.o0 = false;
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) m3cVar.w0).currentAccount;
                            a77 a77Var2 = new a77(i, message2, false, false);
                            a77Var2.J5(str, true);
                            arrayList6.add(a77Var2);
                        }
                        m3cVar.O();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        m3cVar.p0 = z;
                    } else {
                        m3cVar.p0 = false;
                    }
                    if (m3cVar.n0 == 0) {
                        m3cVar.q0.e(m3cVar.o0, true);
                    }
                    m3cVar.r0.b(i5);
                    return;
                }
                return;
            case 5:
                y8c y8cVar = (y8c) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                w8c w8cVar = (w8c) this.d;
                storyItem.detectedLng = "und";
                y8cVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                y8cVar.J.remove(w8cVar);
                return;
            case 6:
                z9c z9cVar = (z9c) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                SparseArray sparseArray = z9cVar.f;
                ArrayList arrayList7 = z9cVar.e;
                ArrayList arrayList8 = z9cVar.n;
                SparseArray sparseArray2 = z9cVar.d;
                z9cVar.r = false;
                if (tL_error != null || !(tLObject3 instanceof TLRPC.TL_messages_featuredStickers)) {
                    z9cVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject3).sets;
                if (arrayList9.size() < 40) {
                    z9cVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = z9cVar.x;
                    z9cVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(z9cVar.x, stickerSetCovered);
                        int i9 = z9cVar.x;
                        z9cVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(z9cVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / z9cVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(z9cVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = z9cVar.w * i2;
                            int i14 = z9cVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                z9cVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                z9cVar.f();
                return;
            case 7:
                zfc zfcVar = (zfc) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                jz9 jz9Var = zfcVar.f;
                if (zfcVar.n) {
                    zfcVar.h = null;
                    zfcVar.d = arrayList10;
                    zfcVar.e = arrayList11;
                    jz9Var.f(arrayList10, null);
                    if (zfcVar.n && !jz9Var.e()) {
                        zfcVar.w.f.e(false, true);
                    }
                    zfcVar.f();
                    return;
                }
                return;
            case 8:
                da6 da6Var = (da6) this.b;
                zea zeaVar = (zea) this.c;
                try {
                    try {
                        zeaVar.n(((mx) this.d).apply(zre.a(da6Var)));
                        return;
                    } catch (Throwable th) {
                        zeaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    zeaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    zeaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    zeaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    zeaVar.m(e);
                    return;
                }
            case 9:
                zea zeaVar2 = (zea) this.b;
                vp6 vp6Var = (vp6) this.c;
                zda zdaVar = (zda) this.d;
                try {
                    if (zeaVar2.a instanceof i2) {
                        return;
                    }
                    vp6Var.run();
                    zeaVar2.l(zdaVar);
                    return;
                } catch (Throwable th2) {
                    zeaVar2.m(th2);
                    return;
                }
            case 10:
                int[] iArr = (int[]) this.b;
                ngc[] ngcVarArr = (ngc[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == ngcVarArr.length) {
                    runnable2.run();
                    return;
                }
                return;
            case 11:
                ((VideoAds) this.b).lambda$show$3((w21) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 12:
                ((VideoAds) this.b).lambda$show$5((w21) this.c, (boolean[]) this.d);
                return;
            case 13:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 14:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 15:
                gbb gbbVar = (gbb) this.b;
                np4 np4Var = (np4) this.c;
                ia3 ia3Var = (ia3) this.d;
                ujc ujcVar = (ujc) gbbVar.c;
                String str2 = egc.a;
                d74 d74Var = ((y64) ujcVar).a;
                d74Var.S = np4Var;
                qa3 qa3Var = d74Var.s;
                uj U = qa3Var.U();
                qa3Var.V(U, 1017, new ma3(U, (Object) np4Var, (Object) ia3Var, (byte) 19));
                return;
            case 16:
                final hf8 hf8Var = (hf8) this.b;
                Uri uri = (Uri) this.c;
                a77 a77Var3 = (a77) this.d;
                hf8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = zc4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    tL_document.access_hash = Utilities.A(uri.getQueryParameter("hash")).longValue();
                    tL_document.id = Utilities.A(uri.getQueryParameter("id")).longValue();
                    tL_document.size = Utilities.A(uri.getQueryParameter("size")).longValue();
                    tL_document.dc_id = Utilities.z(uri.getQueryParameter("dc")).intValue();
                    tL_document.mime_type = uri.getQueryParameter("mime");
                    tL_document.file_reference = Utilities.v(uri.getQueryParameter(GroupCallEngine.NAME_REFERENCE));
                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                    tL_documentAttributeFilename.file_name = uri.getQueryParameter("name");
                    tL_document.attributes.add(tL_documentAttributeFilename);
                    tL_document.attributes.add(new TLRPC.TL_documentAttributeVideo());
                    if (zc4.H(intValue).T(zc4.s(null, tL_document))) {
                        File A = zc4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, uv6.q(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        zc4.H(intValue);
                        absolutePath = zc4.K(tL_document, null, false, true).getAbsolutePath();
                    }
                    lmVar = new lm(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    hf8Var.b = lmVar;
                } else {
                    lmVar = new lm(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    hf8Var.b = lmVar;
                }
                hf8Var.c = lmVar.d[4];
                float f = hf8Var.h;
                if (f != 0.0f) {
                    hf8Var.e(a77Var3, f, hf8Var.r);
                    hf8Var.h = 0.0f;
                }
                final byte b2 = false ? (byte) 1 : (byte) 0;
                hl.d3(new Runnable() { // from class: yjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        hf8 hf8Var2 = hf8Var;
                        switch (b3) {
                            case 0:
                                hf8Var2.a = true;
                                hf8Var2.e = null;
                                if (hf8Var2.b != null) {
                                    hf8Var2.s = true;
                                    PhotoViewer photoViewer = hf8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                hf8Var2.a = true;
                                hf8Var2.e = null;
                                if (hf8Var2.b != null) {
                                    hf8Var2.s = true;
                                    PhotoViewer photoViewer2 = hf8Var2.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.e9;
                                    if (photoViewer2.u3) {
                                        photoViewer2.l2(true);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                return;
            case 17:
                final hf8 hf8Var2 = (hf8) this.b;
                ijc ijcVar = (ijc) this.c;
                a77 a77Var4 = (a77) this.d;
                hf8Var2.getClass();
                if (ijcVar.b()) {
                    lmVar2 = new lm(new File(ijcVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    hf8Var2.b = lmVar2;
                } else {
                    int i16 = wec.t0;
                    try {
                        i16 = Utilities.z(ijcVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        ed4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = zc4.H(i17).H.get(Utilities.z(ijcVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        ed4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = ijcVar.g;
                    if (zc4.H(i17).T(zc4.s(null, document))) {
                        File A2 = zc4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, uv6.q(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        zc4.H(i17);
                        absolutePath2 = zc4.K(document, null, false, true).getAbsolutePath();
                    }
                    lm lmVar3 = new lm(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    hf8Var2.b = lmVar3;
                    lmVar2 = lmVar3;
                }
                hf8Var2.c = lmVar2.d[4];
                float f2 = hf8Var2.h;
                if (f2 != 0.0f) {
                    hf8Var2.e(a77Var4, f2, hf8Var2.r);
                    hf8Var2.h = 0.0f;
                }
                hl.d3(new Runnable() { // from class: yjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        hf8 hf8Var22 = hf8Var2;
                        switch (b3) {
                            case 0:
                                hf8Var22.a = true;
                                hf8Var22.e = null;
                                if (hf8Var22.b != null) {
                                    hf8Var22.s = true;
                                    PhotoViewer photoViewer = hf8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                hf8Var22.a = true;
                                hf8Var22.e = null;
                                if (hf8Var22.b != null) {
                                    hf8Var22.s = true;
                                    PhotoViewer photoViewer2 = hf8Var22.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.e9;
                                    if (photoViewer2.u3) {
                                        photoViewer2.l2(true);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                return;
            case 18:
                gnc gncVar = (gnc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                y1c y1cVar = gncVar.f;
                int i18 = gncVar.b;
                gnc.g = System.currentTimeMillis();
                if (tLObject4 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject4;
                    ef7.s1(i18).j4(tL_stories_storyViews.users, false);
                    if (!gncVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        gncVar.d = 0;
                        gncVar.e = false;
                        return;
                    }
                    lq7.f(i18).k(lq7.y5, new Object[0]);
                }
                gncVar.d = 0;
                if (gncVar.e) {
                    hl.r(y1cVar);
                    hl.e3(y1cVar, 10000L);
                    return;
                }
                return;
            case 19:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 20:
                yqb yqbVar = (yqb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                yqbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    wd6.i("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                mnc mncVar = new mnc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                mncVar.d = eGLSurface;
                mncVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                mncVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    oj4.i("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    oj4.i("eglChooseConfig returned null");
                    return;
                }
                mncVar.b = eGLConfig;
                int i19 = 0;
                while (true) {
                    if (i19 >= iArr2.length - 1) {
                        break;
                    } else if (iArr2[i19] == 12352) {
                        int i20 = iArr2[i19 + 1];
                        if (i20 != 4) {
                            if (i20 == 64) {
                                i3 = 3;
                            }
                        }
                    } else {
                        i19++;
                    }
                }
                Logging.d("VoIPEglBase", "Using OpenGL ES version " + i3);
                EGLDisplay eGLDisplay = mncVar.c;
                EGLConfig eGLConfig2 = mncVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    oj4.i("Invalid sharedContext");
                    return;
                }
                int[] iArr5 = {12440, i3, 12344};
                if (rawContext == null) {
                    rawContext = EGL14.EGL_NO_CONTEXT;
                }
                synchronized (EglBase.lock) {
                    eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig2, rawContext, iArr5, 0);
                }
                if (eglCreateContext == EGL14.EGL_NO_CONTEXT) {
                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                mncVar.a = eglCreateContext;
                yqbVar.r = mncVar;
                return;
            case 21:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 22:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((ed2) this.c, (NativeInstance) this.d);
                return;
            case 23:
                mtc mtcVar = (mtc) this.b;
                jw5 jw5Var = (jw5) this.c;
                jw5 jw5Var2 = (jw5) this.d;
                mtcVar.run();
                jw5Var.N(jw5Var2);
                return;
            case 24:
                igc igcVar = (igc) this.b;
                wn7[] wn7VarArr = (wn7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (igcVar == null) {
                    wn7 wn7Var = wn7VarArr[0];
                    if (wn7Var != null) {
                        wn7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(cv1.fa(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                wn7[] wn7VarArr2 = (wn7[]) this.b;
                wn7VarArr2[0].setOnDismissListener(new gf((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                wn7VarArr2[0].dismiss();
                return;
            case 26:
                igc igcVar2 = (igc) this.b;
                wn7[] wn7VarArr3 = (wn7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (igcVar2 == null) {
                    wn7 wn7Var2 = wn7VarArr3[0];
                    if (wn7Var2 != null) {
                        wn7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(cv1.fa(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ((ggc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 28:
                fvc fvcVar = (fvc) this.b;
                bvc bvcVar = (bvc) this.c;
                cvc cvcVar = (cvc) this.d;
                fvcVar.b = bvcVar;
                bvcVar.m(fvcVar.c);
                fvcVar.h0 = Float.NaN;
                fvcVar.b(fvcVar.d0, fvcVar.g0);
                fvcVar.e.setVisibility(0);
                cvcVar.run();
                dz8 dz8Var = fvcVar.d;
                if (dz8Var != null) {
                    fvcVar.d = null;
                    dz8Var.run();
                    return;
                }
                return;
            default:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((z65) this.c, (ngc) this.d);
                return;
        }
    }

    public /* synthetic */ twb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
