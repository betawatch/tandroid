// default package

import android.animation.ValueAnimator;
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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jyb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jyb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0199, code lost:
    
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
        km kmVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        km kmVar2;
        EGLContext eglCreateContext;
        int i3 = 2;
        char c = 2;
        dv1 dv1Var = null;
        dv1Var = null;
        dv1Var = null;
        final byte b = 1;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                oyb oybVar = (oyb) this.b;
                ov1 ov1Var = (ov1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                a87 a87Var = oybVar.H;
                int i4 = todoItem.id;
                if (a87Var != null && (message = a87Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    a87.B0(message);
                    dv1Var = new dv1();
                    dv1Var.a = a87Var;
                    dv1Var.b = -1;
                    dv1Var.c = -1;
                    dv1Var.g = true;
                    dv1Var.d = i4;
                    dv1Var.f();
                }
                ov1Var.cc(a87Var, dv1Var);
                oybVar.b(false);
                return;
            case 1:
                f2c f2cVar = (f2c) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList2 = f2cVar.h;
                arrayList2.clear();
                ArrayList arrayList3 = f2cVar.f;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                arrayList3.addAll(tL_messages_inactiveChats.chats);
                f2cVar.d.f();
                if (f2cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    f2cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new y1c(f2cVar, false ? (byte) 1 : (byte) 0));
                    f2cVar.E.setDuration(100L);
                    f2cVar.E.start();
                } else {
                    f2cVar.F = 1.0f;
                }
                gl.r(f2cVar.J);
                if (f2cVar.G.getVisibility() == 0) {
                    f2cVar.G.animate().alpha(0.0f).setListener(new b2c(f2cVar, c)).start();
                    return;
                }
                return;
            case 2:
                w4c w4cVar = (w4c) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                w4cVar.s.d(arrayList4, w4cVar.a);
                runnable.run();
                return;
            case 3:
                s4c s4cVar = (s4c) this.b;
                String str = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList5 = s4cVar.g0;
                if (str.equals(s4cVar.e0)) {
                    int i5 = s4cVar.n0;
                    s4cVar.s0 = false;
                    s4cVar.o0 = false;
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) s4cVar.w0).currentAccount;
                            a87 a87Var2 = new a87(i, message2, false, false);
                            a87Var2.J5(str, true);
                            arrayList5.add(a87Var2);
                        }
                        s4cVar.N();
                        if (arrayList5.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        s4cVar.p0 = z;
                    } else {
                        s4cVar.p0 = false;
                    }
                    if (s4cVar.n0 == 0) {
                        s4cVar.q0.e(s4cVar.o0, true);
                    }
                    s4cVar.r0.b(i5);
                    return;
                }
                return;
            case 4:
                dac dacVar = (dac) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                bac bacVar = (bac) this.d;
                storyItem.detectedLng = "und";
                dacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                dacVar.J.remove(bacVar);
                return;
            case 5:
                ebc ebcVar = (ebc) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                SparseArray sparseArray = ebcVar.f;
                ArrayList arrayList6 = ebcVar.e;
                ArrayList arrayList7 = ebcVar.n;
                SparseArray sparseArray2 = ebcVar.d;
                ebcVar.r = false;
                if (tL_error != null || !(tLObject2 instanceof TLRPC.TL_messages_featuredStickers)) {
                    ebcVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList8 = ((TLRPC.TL_messages_featuredStickers) tLObject2).sets;
                if (arrayList8.size() < 40) {
                    ebcVar.s = true;
                }
                if (arrayList8.isEmpty()) {
                    return;
                }
                if (arrayList7.isEmpty()) {
                    int i7 = ebcVar.x;
                    ebcVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList7.addAll(arrayList8);
                int size = arrayList6.size();
                for (int i8 = 0; i8 < arrayList8.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList8.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList6.add(stickerSetCovered);
                        sparseArray.put(ebcVar.x, stickerSetCovered);
                        int i9 = ebcVar.x;
                        ebcVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(ebcVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / ebcVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(ebcVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = ebcVar.w * i2;
                            int i14 = ebcVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                ebcVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                ebcVar.f();
                return;
            case 6:
                ehc ehcVar = (ehc) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                l0a l0aVar = ehcVar.f;
                if (ehcVar.n) {
                    ehcVar.h = null;
                    ehcVar.d = arrayList9;
                    ehcVar.e = arrayList10;
                    l0aVar.f(arrayList9, null);
                    if (ehcVar.n && !l0aVar.e()) {
                        ehcVar.w.f.e(false, true);
                    }
                    ehcVar.f();
                    return;
                }
                return;
            case 7:
                bb6 bb6Var = (bb6) this.b;
                dga dgaVar = (dga) this.c;
                try {
                    try {
                        dgaVar.n(((lx) this.d).apply(ete.a(bb6Var)));
                        return;
                    } catch (Throwable th) {
                        dgaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    dgaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    dgaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    dgaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    dgaVar.m(e);
                    return;
                }
            case 8:
                dga dgaVar2 = (dga) this.b;
                tq6 tq6Var = (tq6) this.c;
                dfa dfaVar = (dfa) this.d;
                try {
                    if (dgaVar2.a instanceof i2) {
                        return;
                    }
                    tq6Var.run();
                    dgaVar2.l(dfaVar);
                    return;
                } catch (Throwable th2) {
                    dgaVar2.m(th2);
                    return;
                }
            case 9:
                int[] iArr = (int[]) this.b;
                shc[] shcVarArr = (shc[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == shcVarArr.length) {
                    runnable2.run();
                    return;
                }
                return;
            case 10:
                ((VideoAds) this.b).lambda$show$3((h31) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 11:
                ((VideoAds) this.b).lambda$show$5((h31) this.c, (boolean[]) this.d);
                return;
            case 12:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 13:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 14:
                whb whbVar = (whb) this.b;
                kq4 kq4Var = (kq4) this.c;
                cb3 cb3Var = (cb3) this.d;
                zkc zkcVar = (zkc) whbVar.c;
                String str2 = jhc.a;
                z74 z74Var = ((u74) zkcVar).a;
                z74Var.S = kq4Var;
                kb3 kb3Var = z74Var.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1017, new gb3(U, (Object) kq4Var, (Object) cb3Var, (byte) 19));
                return;
            case 15:
                final lg8 lg8Var = (lg8) this.b;
                Uri uri = (Uri) this.c;
                a87 a87Var3 = (a87) this.d;
                lg8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = vd4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (vd4.H(intValue).U(vd4.s(null, tL_document))) {
                        File A = vd4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, sw6.q(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        vd4.H(intValue);
                        absolutePath = vd4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    kmVar = new km(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    lg8Var.b = kmVar;
                } else {
                    kmVar = new km(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    lg8Var.b = kmVar;
                }
                lg8Var.c = kmVar.d[4];
                float f = lg8Var.h;
                if (f != 0.0f) {
                    lg8Var.e(a87Var3, f, lg8Var.r);
                    lg8Var.h = 0.0f;
                }
                final byte b2 = false ? (byte) 1 : (byte) 0;
                gl.d3(new Runnable() { // from class: dlc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        lg8 lg8Var2 = lg8Var;
                        switch (b3) {
                            case 0:
                                lg8Var2.a = true;
                                lg8Var2.e = null;
                                if (lg8Var2.b != null) {
                                    lg8Var2.s = true;
                                    PhotoViewer photoViewer = lg8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                lg8Var2.a = true;
                                lg8Var2.e = null;
                                if (lg8Var2.b != null) {
                                    lg8Var2.s = true;
                                    PhotoViewer photoViewer2 = lg8Var2.N.a;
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
            case 16:
                final lg8 lg8Var2 = (lg8) this.b;
                nkc nkcVar = (nkc) this.c;
                a87 a87Var4 = (a87) this.d;
                lg8Var2.getClass();
                if (nkcVar.b()) {
                    kmVar2 = new km(new File(nkcVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    lg8Var2.b = kmVar2;
                } else {
                    int i16 = bgc.t0;
                    try {
                        i16 = Utilities.z(nkcVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        ae4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = vd4.H(i17).H.get(Utilities.z(nkcVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        ae4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = nkcVar.g;
                    if (vd4.H(i17).U(vd4.s(null, document))) {
                        File A2 = vd4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, sw6.q(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        vd4.H(i17);
                        absolutePath2 = vd4.L(document, null, false, true).getAbsolutePath();
                    }
                    km kmVar3 = new km(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    lg8Var2.b = kmVar3;
                    kmVar2 = kmVar3;
                }
                lg8Var2.c = kmVar2.d[4];
                float f2 = lg8Var2.h;
                if (f2 != 0.0f) {
                    lg8Var2.e(a87Var4, f2, lg8Var2.r);
                    lg8Var2.h = 0.0f;
                }
                gl.d3(new Runnable() { // from class: dlc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        lg8 lg8Var22 = lg8Var2;
                        switch (b3) {
                            case 0:
                                lg8Var22.a = true;
                                lg8Var22.e = null;
                                if (lg8Var22.b != null) {
                                    lg8Var22.s = true;
                                    PhotoViewer photoViewer = lg8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                lg8Var22.a = true;
                                lg8Var22.e = null;
                                if (lg8Var22.b != null) {
                                    lg8Var22.s = true;
                                    PhotoViewer photoViewer2 = lg8Var22.N.a;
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
                koc kocVar = (koc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                ixb ixbVar = kocVar.f;
                int i18 = kocVar.b;
                koc.g = System.currentTimeMillis();
                if (tLObject3 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject3;
                    fg7.s1(i18).j4(tL_stories_storyViews.users, false);
                    if (!kocVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        kocVar.d = 0;
                        kocVar.e = false;
                        return;
                    }
                    nr7.f(i18).k(nr7.y5, new Object[0]);
                }
                kocVar.d = 0;
                if (kocVar.e) {
                    gl.r(ixbVar);
                    gl.e3(ixbVar, 10000L);
                    return;
                }
                return;
            case 18:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 19:
                dsb dsbVar = (dsb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                dsbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    ue6.j("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                qoc qocVar = new qoc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                qocVar.d = eGLSurface;
                qocVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                qocVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    kk4.j("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    kk4.j("eglChooseConfig returned null");
                    return;
                }
                qocVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = qocVar.c;
                EGLConfig eGLConfig2 = qocVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    kk4.j("Invalid sharedContext");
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
                qocVar.a = eglCreateContext;
                dsbVar.r = qocVar;
                return;
            case 20:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 21:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((yd2) this.c, (NativeInstance) this.d);
                return;
            case 22:
                puc pucVar = (puc) this.b;
                ix5 ix5Var = (ix5) this.c;
                ix5 ix5Var2 = (ix5) this.d;
                pucVar.run();
                ix5Var.N(ix5Var2);
                return;
            case 23:
                nhc nhcVar = (nhc) this.b;
                wo7[] wo7VarArr = (wo7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (nhcVar == null) {
                    wo7 wo7Var = wo7VarArr[0];
                    if (wo7Var != null) {
                        wo7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(ov1.fa(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 24:
                wo7[] wo7VarArr2 = (wo7[]) this.b;
                wo7VarArr2[0].setOnDismissListener(new ff((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                wo7VarArr2[0].dismiss();
                return;
            case 25:
                nhc nhcVar2 = (nhc) this.b;
                wo7[] wo7VarArr3 = (wo7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (nhcVar2 == null) {
                    wo7 wo7Var2 = wo7VarArr3[0];
                    if (wo7Var2 != null) {
                        wo7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(ov1.fa(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ((lhc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 27:
                iwc iwcVar = (iwc) this.b;
                ewc ewcVar = (ewc) this.c;
                fwc fwcVar = (fwc) this.d;
                iwcVar.b = ewcVar;
                ewcVar.m(iwcVar.c);
                iwcVar.h0 = Float.NaN;
                iwcVar.b(iwcVar.d0, iwcVar.g0);
                iwcVar.e.setVisibility(0);
                fwcVar.run();
                g09 g09Var = iwcVar.d;
                if (g09Var != null) {
                    iwcVar.d = null;
                    g09Var.run();
                    return;
                }
                return;
            case 28:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((x75) this.c, (shc) this.d);
                return;
            default:
                ((lhc) this.b).a((Long) this.c, (String) this.d);
                return;
        }
    }
}
