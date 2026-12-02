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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uyb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uyb(byte b, Object obj, Object obj2, TLObject tLObject) {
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
                vyb vybVar = (vyb) this.b;
                TLObject tLObject = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = vybVar.d;
                if (tLObject instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject).timezones);
                    SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
                    tLObject.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    es7.f(vybVar.a).k(es7.s3, new Object[0]);
                }
                vybVar.c = true;
                vybVar.b = false;
                return;
            case 1:
                jzb jzbVar = (jzb) this.b;
                bw1 bw1Var = (bw1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                t87 t87Var = jzbVar.H;
                int i4 = todoItem.id;
                if (t87Var != null && (message = t87Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    t87.B0(message);
                    qv1Var = new qv1();
                    qv1Var.a = t87Var;
                    qv1Var.b = -1;
                    qv1Var.c = -1;
                    qv1Var.g = true;
                    qv1Var.d = i4;
                    qv1Var.f();
                }
                bw1Var.ec(t87Var, qv1Var);
                jzbVar.b(false);
                return;
            case 2:
                a3c a3cVar = (a3c) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = a3cVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = a3cVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                a3cVar.d.f();
                if (a3cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    a3cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new t2c(a3cVar, false ? (byte) 1 : (byte) 0));
                    a3cVar.E.setDuration(100L);
                    a3cVar.E.start();
                } else {
                    a3cVar.F = 1.0f;
                }
                ol.r(a3cVar.J);
                if (a3cVar.G.getVisibility() == 0) {
                    a3cVar.G.animate().alpha(0.0f).setListener(new w2c(a3cVar, c)).start();
                    return;
                }
                return;
            case 3:
                r5c r5cVar = (r5c) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                r5cVar.s.d(arrayList5, r5cVar.a);
                runnable.run();
                return;
            case 4:
                n5c n5cVar = (n5c) this.b;
                String str = (String) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = n5cVar.g0;
                if (str.equals(n5cVar.e0)) {
                    int i5 = n5cVar.n0;
                    n5cVar.s0 = false;
                    n5cVar.o0 = false;
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) n5cVar.w0).currentAccount;
                            t87 t87Var2 = new t87(i, message2, false, false);
                            t87Var2.K5(str, true);
                            arrayList6.add(t87Var2);
                        }
                        n5cVar.M();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        n5cVar.p0 = z;
                    } else {
                        n5cVar.p0 = false;
                    }
                    if (n5cVar.n0 == 0) {
                        n5cVar.q0.e(n5cVar.o0, true);
                    }
                    n5cVar.r0.b(i5);
                    return;
                }
                return;
            case 5:
                zac zacVar = (zac) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                xac xacVar = (xac) this.d;
                storyItem.detectedLng = "und";
                zacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                zacVar.J.remove(xacVar);
                return;
            case 6:
                acc accVar = (acc) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                SparseArray sparseArray = accVar.f;
                ArrayList arrayList7 = accVar.e;
                ArrayList arrayList8 = accVar.n;
                SparseArray sparseArray2 = accVar.d;
                accVar.r = false;
                if (tL_error != null || !(tLObject3 instanceof TLRPC.TL_messages_featuredStickers)) {
                    accVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject3).sets;
                if (arrayList9.size() < 40) {
                    accVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = accVar.x;
                    accVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(accVar.x, stickerSetCovered);
                        int i9 = accVar.x;
                        accVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(accVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / accVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(accVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = accVar.w * i2;
                            int i14 = accVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                accVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                accVar.f();
                return;
            case 7:
                cic cicVar = (cic) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                c1a c1aVar = cicVar.f;
                if (cicVar.n) {
                    cicVar.h = null;
                    cicVar.d = arrayList10;
                    cicVar.e = arrayList11;
                    c1aVar.f(arrayList10, null);
                    if (cicVar.n && !c1aVar.e()) {
                        cicVar.w.f.e(false, true);
                    }
                    cicVar.f();
                    return;
                }
                return;
            case 8:
                vb6 vb6Var = (vb6) this.b;
                tga tgaVar = (tga) this.c;
                try {
                    try {
                        tgaVar.n(((yx) this.d).apply(eue.a(vb6Var)));
                        return;
                    } catch (Throwable th) {
                        tgaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    tgaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    tgaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    tgaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    tgaVar.m(e);
                    return;
                }
            case 9:
                tga tgaVar2 = (tga) this.b;
                mr6 mr6Var = (mr6) this.c;
                tfa tfaVar = (tfa) this.d;
                try {
                    if (tgaVar2.a instanceof i2) {
                        return;
                    }
                    mr6Var.run();
                    tgaVar2.l(tfaVar);
                    return;
                } catch (Throwable th2) {
                    tgaVar2.m(th2);
                    return;
                }
            case 10:
                int[] iArr = (int[]) this.b;
                qic[] qicVarArr = (qic[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == qicVarArr.length) {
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
                qib qibVar = (qib) this.b;
                dr4 dr4Var = (dr4) this.c;
                vb3 vb3Var = (vb3) this.d;
                xlc xlcVar = (xlc) qibVar.c;
                String str2 = hic.a;
                t84 t84Var = ((o84) xlcVar).a;
                t84Var.S = dr4Var;
                dc3 dc3Var = t84Var.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1017, new zb3(U, (Object) dr4Var, (Object) vb3Var, (byte) 19));
                return;
            case 16:
                final ch8 ch8Var = (ch8) this.b;
                Uri uri = (Uri) this.c;
                t87 t87Var3 = (t87) this.d;
                ch8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = qe4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (qe4.H(intValue).U(qe4.s(null, tL_document))) {
                        File A = qe4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, ny6.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        qe4.H(intValue);
                        absolutePath = qe4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    smVar = new sm(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    ch8Var.b = smVar;
                } else {
                    smVar = new sm(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    ch8Var.b = smVar;
                }
                ch8Var.c = smVar.d[4];
                float f = ch8Var.h;
                if (f != 0.0f) {
                    ch8Var.e(t87Var3, f, ch8Var.r);
                    ch8Var.h = 0.0f;
                }
                final byte b2 = false ? (byte) 1 : (byte) 0;
                ol.d3(new Runnable() { // from class: bmc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ch8 ch8Var2 = ch8Var;
                        switch (b3) {
                            case 0:
                                ch8Var2.a = true;
                                ch8Var2.e = null;
                                if (ch8Var2.b != null) {
                                    ch8Var2.s = true;
                                    PhotoViewer photoViewer = ch8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ch8Var2.a = true;
                                ch8Var2.e = null;
                                if (ch8Var2.b != null) {
                                    ch8Var2.s = true;
                                    PhotoViewer photoViewer2 = ch8Var2.N.a;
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
                final ch8 ch8Var2 = (ch8) this.b;
                llc llcVar = (llc) this.c;
                t87 t87Var4 = (t87) this.d;
                ch8Var2.getClass();
                if (llcVar.b()) {
                    smVar2 = new sm(new File(llcVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    ch8Var2.b = smVar2;
                } else {
                    int i16 = ygc.t0;
                    try {
                        i16 = Utilities.z(llcVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        ve4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = qe4.H(i17).H.get(Utilities.z(llcVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        ve4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = llcVar.g;
                    if (qe4.H(i17).U(qe4.s(null, document))) {
                        File A2 = qe4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, ny6.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        qe4.H(i17);
                        absolutePath2 = qe4.L(document, null, false, true).getAbsolutePath();
                    }
                    sm smVar3 = new sm(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    ch8Var2.b = smVar3;
                    smVar2 = smVar3;
                }
                ch8Var2.c = smVar2.d[4];
                float f2 = ch8Var2.h;
                if (f2 != 0.0f) {
                    ch8Var2.e(t87Var4, f2, ch8Var2.r);
                    ch8Var2.h = 0.0f;
                }
                ol.d3(new Runnable() { // from class: bmc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        ch8 ch8Var22 = ch8Var2;
                        switch (b3) {
                            case 0:
                                ch8Var22.a = true;
                                ch8Var22.e = null;
                                if (ch8Var22.b != null) {
                                    ch8Var22.s = true;
                                    PhotoViewer photoViewer = ch8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ch8Var22.a = true;
                                ch8Var22.e = null;
                                if (ch8Var22.b != null) {
                                    ch8Var22.s = true;
                                    PhotoViewer photoViewer2 = ch8Var22.N.a;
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
                jpc jpcVar = (jpc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                dyb dybVar = jpcVar.f;
                int i18 = jpcVar.b;
                jpc.g = System.currentTimeMillis();
                if (tLObject4 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject4;
                    zg7.s1(i18).i4(tL_stories_storyViews.users, false);
                    if (!jpcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        jpcVar.d = 0;
                        jpcVar.e = false;
                        return;
                    }
                    es7.f(i18).k(es7.y5, new Object[0]);
                }
                jpcVar.d = 0;
                if (jpcVar.e) {
                    ol.r(dybVar);
                    ol.e3(dybVar, 10000L);
                    return;
                }
                return;
            case 19:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 20:
                ysb ysbVar = (ysb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                ysbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    of6.i("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                ppc ppcVar = new ppc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                ppcVar.d = eGLSurface;
                ppcVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                ppcVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    el4.i("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    el4.i("eglChooseConfig returned null");
                    return;
                }
                ppcVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = ppcVar.c;
                EGLConfig eGLConfig2 = ppcVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    el4.i("Invalid sharedContext");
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
                ppcVar.a = eglCreateContext;
                ysbVar.r = ppcVar;
                return;
            case 21:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 22:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((le2) this.c, (NativeInstance) this.d);
                return;
            case 23:
                mvc mvcVar = (mvc) this.b;
                cy5 cy5Var = (cy5) this.c;
                cy5 cy5Var2 = (cy5) this.d;
                mvcVar.run();
                cy5Var.N(cy5Var2);
                return;
            case 24:
                lic licVar = (lic) this.b;
                mp7[] mp7VarArr = (mp7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (licVar == null) {
                    mp7 mp7Var = mp7VarArr[0];
                    if (mp7Var != null) {
                        mp7Var.dismiss();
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
                mp7[] mp7VarArr2 = (mp7[]) this.b;
                mp7VarArr2[0].setOnDismissListener(new of((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                mp7VarArr2[0].dismiss();
                return;
            case 26:
                lic licVar2 = (lic) this.b;
                mp7[] mp7VarArr3 = (mp7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (licVar2 == null) {
                    mp7 mp7Var2 = mp7VarArr3[0];
                    if (mp7Var2 != null) {
                        mp7Var2.dismiss();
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
                ((jic) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 28:
                fxc fxcVar = (fxc) this.b;
                bxc bxcVar = (bxc) this.c;
                cxc cxcVar = (cxc) this.d;
                fxcVar.b = bxcVar;
                bxcVar.m(fxcVar.c);
                fxcVar.h0 = Float.NaN;
                fxcVar.b(fxcVar.d0, fxcVar.g0);
                fxcVar.e.setVisibility(0);
                cxcVar.run();
                y09 y09Var = fxcVar.d;
                if (y09Var != null) {
                    fxcVar.d = null;
                    y09Var.run();
                    return;
                }
                return;
            default:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((r85) this.c, (qic) this.d);
                return;
        }
    }

    public /* synthetic */ uyb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
