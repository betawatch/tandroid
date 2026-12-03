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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tyb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tyb(byte b, Object obj, Object obj2, TLObject tLObject) {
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
        sm smVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        sm smVar2;
        EGLContext eglCreateContext;
        int i3 = 2;
        char c = 2;
        qv1 qv1Var = null;
        qv1Var = null;
        qv1Var = null;
        final byte b = 1;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                uyb uybVar = (uyb) this.b;
                TLObject tLObject = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = uybVar.d;
                if (tLObject instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject).timezones);
                    SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
                    tLObject.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    ds7.f(uybVar.a).k(ds7.s3, new Object[0]);
                }
                uybVar.c = true;
                uybVar.b = false;
                return;
            case 1:
                izb izbVar = (izb) this.b;
                bw1 bw1Var = (bw1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                s87 s87Var = izbVar.H;
                int i4 = todoItem.id;
                if (s87Var != null && (message = s87Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    s87.B0(message);
                    qv1Var = new qv1();
                    qv1Var.a = s87Var;
                    qv1Var.b = -1;
                    qv1Var.c = -1;
                    qv1Var.g = true;
                    qv1Var.d = i4;
                    qv1Var.f();
                }
                bw1Var.ec(s87Var, qv1Var);
                izbVar.b(false);
                return;
            case 2:
                z2c z2cVar = (z2c) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = z2cVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = z2cVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                z2cVar.d.f();
                if (z2cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    z2cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new s2c(z2cVar, false ? (byte) 1 : (byte) 0));
                    z2cVar.E.setDuration(100L);
                    z2cVar.E.start();
                } else {
                    z2cVar.F = 1.0f;
                }
                ol.r(z2cVar.J);
                if (z2cVar.G.getVisibility() == 0) {
                    z2cVar.G.animate().alpha(0.0f).setListener(new v2c(z2cVar, c)).start();
                    return;
                }
                return;
            case 3:
                q5c q5cVar = (q5c) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                q5cVar.s.d(arrayList5, q5cVar.a);
                runnable.run();
                return;
            case 4:
                m5c m5cVar = (m5c) this.b;
                String str = (String) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = m5cVar.g0;
                if (str.equals(m5cVar.e0)) {
                    int i5 = m5cVar.n0;
                    m5cVar.s0 = false;
                    m5cVar.o0 = false;
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) m5cVar.w0).currentAccount;
                            s87 s87Var2 = new s87(i, message2, false, false);
                            s87Var2.K5(str, true);
                            arrayList6.add(s87Var2);
                        }
                        m5cVar.M();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        m5cVar.p0 = z;
                    } else {
                        m5cVar.p0 = false;
                    }
                    if (m5cVar.n0 == 0) {
                        m5cVar.q0.e(m5cVar.o0, true);
                    }
                    m5cVar.r0.b(i5);
                    return;
                }
                return;
            case 5:
                yac yacVar = (yac) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                wac wacVar = (wac) this.d;
                storyItem.detectedLng = "und";
                yacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                yacVar.J.remove(wacVar);
                return;
            case 6:
                zbc zbcVar = (zbc) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                SparseArray sparseArray = zbcVar.f;
                ArrayList arrayList7 = zbcVar.e;
                ArrayList arrayList8 = zbcVar.n;
                SparseArray sparseArray2 = zbcVar.d;
                zbcVar.r = false;
                if (tL_error != null || !(tLObject3 instanceof TLRPC.TL_messages_featuredStickers)) {
                    zbcVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject3).sets;
                if (arrayList9.size() < 40) {
                    zbcVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = zbcVar.x;
                    zbcVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(zbcVar.x, stickerSetCovered);
                        int i9 = zbcVar.x;
                        zbcVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(zbcVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / zbcVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(zbcVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = zbcVar.w * i2;
                            int i14 = zbcVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                zbcVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                zbcVar.f();
                return;
            case 7:
                bic bicVar = (bic) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                b1a b1aVar = bicVar.f;
                if (bicVar.n) {
                    bicVar.h = null;
                    bicVar.d = arrayList10;
                    bicVar.e = arrayList11;
                    b1aVar.f(arrayList10, null);
                    if (bicVar.n && !b1aVar.e()) {
                        bicVar.w.f.e(false, true);
                    }
                    bicVar.f();
                    return;
                }
                return;
            case 8:
                ub6 ub6Var = (ub6) this.b;
                sga sgaVar = (sga) this.c;
                try {
                    try {
                        sgaVar.n(((yx) this.d).apply(due.a(ub6Var)));
                        return;
                    } catch (Throwable th) {
                        sgaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    sgaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    sgaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    sgaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    sgaVar.m(e);
                    return;
                }
            case 9:
                sga sgaVar2 = (sga) this.b;
                lr6 lr6Var = (lr6) this.c;
                sfa sfaVar = (sfa) this.d;
                try {
                    if (sgaVar2.a instanceof i2) {
                        return;
                    }
                    lr6Var.run();
                    sgaVar2.l(sfaVar);
                    return;
                } catch (Throwable th2) {
                    sgaVar2.m(th2);
                    return;
                }
            case 10:
                int[] iArr = (int[]) this.b;
                pic[] picVarArr = (pic[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == picVarArr.length) {
                    runnable2.run();
                    return;
                }
                return;
            case 11:
                ((VideoAds) this.b).lambda$show$3((t31) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 12:
                ((VideoAds) this.b).lambda$show$5((t31) this.c, (boolean[]) this.d);
                return;
            case 13:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 14:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 15:
                pib pibVar = (pib) this.b;
                cr4 cr4Var = (cr4) this.c;
                vb3 vb3Var = (vb3) this.d;
                wlc wlcVar = (wlc) pibVar.c;
                String str2 = gic.a;
                t84 t84Var = ((o84) wlcVar).a;
                t84Var.S = cr4Var;
                dc3 dc3Var = t84Var.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1017, new zb3(U, (Object) cr4Var, (Object) vb3Var, (byte) 19));
                return;
            case 16:
                final bh8 bh8Var = (bh8) this.b;
                Uri uri = (Uri) this.c;
                s87 s87Var3 = (s87) this.d;
                bh8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = pe4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (pe4.H(intValue).U(pe4.s(null, tL_document))) {
                        File A = pe4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, my6.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        pe4.H(intValue);
                        absolutePath = pe4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    smVar = new sm(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    bh8Var.b = smVar;
                } else {
                    smVar = new sm(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    bh8Var.b = smVar;
                }
                bh8Var.c = smVar.d[4];
                float f = bh8Var.h;
                if (f != 0.0f) {
                    bh8Var.e(s87Var3, f, bh8Var.r);
                    bh8Var.h = 0.0f;
                }
                final byte b2 = false ? (byte) 1 : (byte) 0;
                ol.d3(new Runnable() { // from class: amc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        bh8 bh8Var2 = bh8Var;
                        switch (b3) {
                            case 0:
                                bh8Var2.a = true;
                                bh8Var2.e = null;
                                if (bh8Var2.b != null) {
                                    bh8Var2.s = true;
                                    PhotoViewer photoViewer = bh8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bh8Var2.a = true;
                                bh8Var2.e = null;
                                if (bh8Var2.b != null) {
                                    bh8Var2.s = true;
                                    PhotoViewer photoViewer2 = bh8Var2.N.a;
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
                final bh8 bh8Var2 = (bh8) this.b;
                klc klcVar = (klc) this.c;
                s87 s87Var4 = (s87) this.d;
                bh8Var2.getClass();
                if (klcVar.b()) {
                    smVar2 = new sm(new File(klcVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    bh8Var2.b = smVar2;
                } else {
                    int i16 = xgc.t0;
                    try {
                        i16 = Utilities.z(klcVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        ue4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = pe4.H(i17).H.get(Utilities.z(klcVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        ue4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = klcVar.g;
                    if (pe4.H(i17).U(pe4.s(null, document))) {
                        File A2 = pe4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, my6.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        pe4.H(i17);
                        absolutePath2 = pe4.L(document, null, false, true).getAbsolutePath();
                    }
                    sm smVar3 = new sm(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    bh8Var2.b = smVar3;
                    smVar2 = smVar3;
                }
                bh8Var2.c = smVar2.d[4];
                float f2 = bh8Var2.h;
                if (f2 != 0.0f) {
                    bh8Var2.e(s87Var4, f2, bh8Var2.r);
                    bh8Var2.h = 0.0f;
                }
                ol.d3(new Runnable() { // from class: amc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        bh8 bh8Var22 = bh8Var2;
                        switch (b3) {
                            case 0:
                                bh8Var22.a = true;
                                bh8Var22.e = null;
                                if (bh8Var22.b != null) {
                                    bh8Var22.s = true;
                                    PhotoViewer photoViewer = bh8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bh8Var22.a = true;
                                bh8Var22.e = null;
                                if (bh8Var22.b != null) {
                                    bh8Var22.s = true;
                                    PhotoViewer photoViewer2 = bh8Var22.N.a;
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
                ipc ipcVar = (ipc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                cyb cybVar = ipcVar.f;
                int i18 = ipcVar.b;
                ipc.g = System.currentTimeMillis();
                if (tLObject4 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject4;
                    yg7.s1(i18).i4(tL_stories_storyViews.users, false);
                    if (!ipcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        ipcVar.d = 0;
                        ipcVar.e = false;
                        return;
                    }
                    ds7.f(i18).k(ds7.y5, new Object[0]);
                }
                ipcVar.d = 0;
                if (ipcVar.e) {
                    ol.r(cybVar);
                    ol.e3(cybVar, 10000L);
                    return;
                }
                return;
            case 19:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 20:
                xsb xsbVar = (xsb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                xsbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    nf6.i("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                opc opcVar = new opc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                opcVar.d = eGLSurface;
                opcVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                opcVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    dl4.i("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    dl4.i("eglChooseConfig returned null");
                    return;
                }
                opcVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = opcVar.c;
                EGLConfig eGLConfig2 = opcVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    dl4.i("Invalid sharedContext");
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
                opcVar.a = eglCreateContext;
                xsbVar.r = opcVar;
                return;
            case 21:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 22:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((le2) this.c, (NativeInstance) this.d);
                return;
            case 23:
                lvc lvcVar = (lvc) this.b;
                by5 by5Var = (by5) this.c;
                by5 by5Var2 = (by5) this.d;
                lvcVar.run();
                by5Var.N(by5Var2);
                return;
            case 24:
                kic kicVar = (kic) this.b;
                lp7[] lp7VarArr = (lp7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (kicVar == null) {
                    lp7 lp7Var = lp7VarArr[0];
                    if (lp7Var != null) {
                        lp7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(bw1.ga(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                lp7[] lp7VarArr2 = (lp7[]) this.b;
                lp7VarArr2[0].setOnDismissListener(new of((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                lp7VarArr2[0].dismiss();
                return;
            case 26:
                kic kicVar2 = (kic) this.b;
                lp7[] lp7VarArr3 = (lp7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (kicVar2 == null) {
                    lp7 lp7Var2 = lp7VarArr3[0];
                    if (lp7Var2 != null) {
                        lp7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(bw1.ga(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ((iic) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 28:
                exc excVar = (exc) this.b;
                axc axcVar = (axc) this.c;
                bxc bxcVar = (bxc) this.d;
                excVar.b = axcVar;
                axcVar.m(excVar.c);
                excVar.h0 = Float.NaN;
                excVar.b(excVar.d0, excVar.g0);
                excVar.e.setVisibility(0);
                bxcVar.run();
                x09 x09Var = excVar.d;
                if (x09Var != null) {
                    excVar.d = null;
                    x09Var.run();
                    return;
                }
                return;
            default:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((q85) this.c, (pic) this.d);
                return;
        }
    }

    public /* synthetic */ tyb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
