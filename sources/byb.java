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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class byb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ byb(byte b, Object obj, Object obj2, TLObject tLObject) {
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
                cyb cybVar = (cyb) this.b;
                TLObject tLObject = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = cybVar.d;
                if (tLObject instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject).timezones);
                    SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
                    tLObject.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    or7.f(cybVar.a).k(or7.s3, new Object[0]);
                }
                cybVar.c = true;
                cybVar.b = false;
                return;
            case 1:
                qyb qybVar = (qyb) this.b;
                ov1 ov1Var = (ov1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                z77 z77Var = qybVar.H;
                int i4 = todoItem.id;
                if (z77Var != null && (message = z77Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    z77.B0(message);
                    dv1Var = new dv1();
                    dv1Var.a = z77Var;
                    dv1Var.b = -1;
                    dv1Var.c = -1;
                    dv1Var.g = true;
                    dv1Var.d = i4;
                    dv1Var.f();
                }
                ov1Var.dc(z77Var, dv1Var);
                qybVar.b(false);
                return;
            case 2:
                h2c h2cVar = (h2c) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = h2cVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = h2cVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                h2cVar.d.f();
                if (h2cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    h2cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new a2c(h2cVar, false ? (byte) 1 : (byte) 0));
                    h2cVar.E.setDuration(100L);
                    h2cVar.E.start();
                } else {
                    h2cVar.F = 1.0f;
                }
                gl.r(h2cVar.J);
                if (h2cVar.G.getVisibility() == 0) {
                    h2cVar.G.animate().alpha(0.0f).setListener(new d2c(h2cVar, c)).start();
                    return;
                }
                return;
            case 3:
                y4c y4cVar = (y4c) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                y4cVar.s.d(arrayList5, y4cVar.a);
                runnable.run();
                return;
            case 4:
                u4c u4cVar = (u4c) this.b;
                String str = (String) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = u4cVar.g0;
                if (str.equals(u4cVar.e0)) {
                    int i5 = u4cVar.n0;
                    u4cVar.s0 = false;
                    u4cVar.o0 = false;
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) u4cVar.w0).currentAccount;
                            z77 z77Var2 = new z77(i, message2, false, false);
                            z77Var2.J5(str, true);
                            arrayList6.add(z77Var2);
                        }
                        u4cVar.N();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        u4cVar.p0 = z;
                    } else {
                        u4cVar.p0 = false;
                    }
                    if (u4cVar.n0 == 0) {
                        u4cVar.q0.e(u4cVar.o0, true);
                    }
                    u4cVar.r0.b(i5);
                    return;
                }
                return;
            case 5:
                gac gacVar = (gac) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                eac eacVar = (eac) this.d;
                storyItem.detectedLng = "und";
                gacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                gacVar.J.remove(eacVar);
                return;
            case 6:
                hbc hbcVar = (hbc) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                SparseArray sparseArray = hbcVar.f;
                ArrayList arrayList7 = hbcVar.e;
                ArrayList arrayList8 = hbcVar.n;
                SparseArray sparseArray2 = hbcVar.d;
                hbcVar.r = false;
                if (tL_error != null || !(tLObject3 instanceof TLRPC.TL_messages_featuredStickers)) {
                    hbcVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject3).sets;
                if (arrayList9.size() < 40) {
                    hbcVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = hbcVar.x;
                    hbcVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(hbcVar.x, stickerSetCovered);
                        int i9 = hbcVar.x;
                        hbcVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(hbcVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / hbcVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(hbcVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = hbcVar.w * i2;
                            int i14 = hbcVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                hbcVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                hbcVar.f();
                return;
            case 7:
                hhc hhcVar = (hhc) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                m0a m0aVar = hhcVar.f;
                if (hhcVar.n) {
                    hhcVar.h = null;
                    hhcVar.d = arrayList10;
                    hhcVar.e = arrayList11;
                    m0aVar.f(arrayList10, null);
                    if (hhcVar.n && !m0aVar.e()) {
                        hhcVar.w.f.e(false, true);
                    }
                    hhcVar.f();
                    return;
                }
                return;
            case 8:
                bb6 bb6Var = (bb6) this.b;
                ega egaVar = (ega) this.c;
                try {
                    try {
                        egaVar.n(((lx) this.d).apply(fte.a(bb6Var)));
                        return;
                    } catch (Throwable th) {
                        egaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    egaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    egaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    egaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    egaVar.m(e);
                    return;
                }
            case 9:
                ega egaVar2 = (ega) this.b;
                sq6 sq6Var = (sq6) this.c;
                efa efaVar = (efa) this.d;
                try {
                    if (egaVar2.a instanceof i2) {
                        return;
                    }
                    sq6Var.run();
                    egaVar2.l(efaVar);
                    return;
                } catch (Throwable th2) {
                    egaVar2.m(th2);
                    return;
                }
            case 10:
                int[] iArr = (int[]) this.b;
                vhc[] vhcVarArr = (vhc[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == vhcVarArr.length) {
                    runnable2.run();
                    return;
                }
                return;
            case 11:
                ((VideoAds) this.b).lambda$show$3((h31) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 12:
                ((VideoAds) this.b).lambda$show$5((h31) this.c, (boolean[]) this.d);
                return;
            case 13:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 14:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 15:
                xhb xhbVar = (xhb) this.b;
                jq4 jq4Var = (jq4) this.c;
                cb3 cb3Var = (cb3) this.d;
                clc clcVar = (clc) xhbVar.c;
                String str2 = mhc.a;
                y74 y74Var = ((t74) clcVar).a;
                y74Var.S = jq4Var;
                kb3 kb3Var = y74Var.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1017, new gb3(U, (Object) jq4Var, (Object) cb3Var, (byte) 19));
                return;
            case 16:
                final mg8 mg8Var = (mg8) this.b;
                Uri uri = (Uri) this.c;
                z77 z77Var3 = (z77) this.d;
                mg8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = ud4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (ud4.H(intValue).U(ud4.s(null, tL_document))) {
                        File A = ud4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, rw6.q(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        ud4.H(intValue);
                        absolutePath = ud4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    kmVar = new km(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    mg8Var.b = kmVar;
                } else {
                    kmVar = new km(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    mg8Var.b = kmVar;
                }
                mg8Var.c = kmVar.d[4];
                float f = mg8Var.h;
                if (f != 0.0f) {
                    mg8Var.e(z77Var3, f, mg8Var.r);
                    mg8Var.h = 0.0f;
                }
                final byte b2 = false ? (byte) 1 : (byte) 0;
                gl.d3(new Runnable() { // from class: glc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        mg8 mg8Var2 = mg8Var;
                        switch (b3) {
                            case 0:
                                mg8Var2.a = true;
                                mg8Var2.e = null;
                                if (mg8Var2.b != null) {
                                    mg8Var2.s = true;
                                    PhotoViewer photoViewer = mg8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                mg8Var2.a = true;
                                mg8Var2.e = null;
                                if (mg8Var2.b != null) {
                                    mg8Var2.s = true;
                                    PhotoViewer photoViewer2 = mg8Var2.N.a;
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
                final mg8 mg8Var2 = (mg8) this.b;
                qkc qkcVar = (qkc) this.c;
                z77 z77Var4 = (z77) this.d;
                mg8Var2.getClass();
                if (qkcVar.b()) {
                    kmVar2 = new km(new File(qkcVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    mg8Var2.b = kmVar2;
                } else {
                    int i16 = dgc.t0;
                    try {
                        i16 = Utilities.z(qkcVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        zd4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = ud4.H(i17).H.get(Utilities.z(qkcVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        zd4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = qkcVar.g;
                    if (ud4.H(i17).U(ud4.s(null, document))) {
                        File A2 = ud4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, rw6.q(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        ud4.H(i17);
                        absolutePath2 = ud4.L(document, null, false, true).getAbsolutePath();
                    }
                    km kmVar3 = new km(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    mg8Var2.b = kmVar3;
                    kmVar2 = kmVar3;
                }
                mg8Var2.c = kmVar2.d[4];
                float f2 = mg8Var2.h;
                if (f2 != 0.0f) {
                    mg8Var2.e(z77Var4, f2, mg8Var2.r);
                    mg8Var2.h = 0.0f;
                }
                gl.d3(new Runnable() { // from class: glc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        mg8 mg8Var22 = mg8Var2;
                        switch (b3) {
                            case 0:
                                mg8Var22.a = true;
                                mg8Var22.e = null;
                                if (mg8Var22.b != null) {
                                    mg8Var22.s = true;
                                    PhotoViewer photoViewer = mg8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                mg8Var22.a = true;
                                mg8Var22.e = null;
                                if (mg8Var22.b != null) {
                                    mg8Var22.s = true;
                                    PhotoViewer photoViewer2 = mg8Var22.N.a;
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
                ooc oocVar = (ooc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                hxb hxbVar = oocVar.f;
                int i18 = oocVar.b;
                ooc.g = System.currentTimeMillis();
                if (tLObject4 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject4;
                    fg7.s1(i18).j4(tL_stories_storyViews.users, false);
                    if (!oocVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        oocVar.d = 0;
                        oocVar.e = false;
                        return;
                    }
                    or7.f(i18).k(or7.y5, new Object[0]);
                }
                oocVar.d = 0;
                if (oocVar.e) {
                    gl.r(hxbVar);
                    gl.e3(hxbVar, 10000L);
                    return;
                }
                return;
            case 19:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 20:
                fsb fsbVar = (fsb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                fsbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    te6.i("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                uoc uocVar = new uoc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                uocVar.d = eGLSurface;
                uocVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                uocVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    kk4.i("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    kk4.i("eglChooseConfig returned null");
                    return;
                }
                uocVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = uocVar.c;
                EGLConfig eGLConfig2 = uocVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    kk4.i("Invalid sharedContext");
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
                uocVar.a = eglCreateContext;
                fsbVar.r = uocVar;
                return;
            case 21:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 22:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((yd2) this.c, (NativeInstance) this.d);
                return;
            case 23:
                ruc rucVar = (ruc) this.b;
                hx5 hx5Var = (hx5) this.c;
                hx5 hx5Var2 = (hx5) this.d;
                rucVar.run();
                hx5Var.N(hx5Var2);
                return;
            case 24:
                qhc qhcVar = (qhc) this.b;
                wo7[] wo7VarArr = (wo7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (qhcVar == null) {
                    wo7 wo7Var = wo7VarArr[0];
                    if (wo7Var != null) {
                        wo7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(ov1.ga(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                wo7[] wo7VarArr2 = (wo7[]) this.b;
                wo7VarArr2[0].setOnDismissListener(new ff((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                wo7VarArr2[0].dismiss();
                return;
            case 26:
                qhc qhcVar2 = (qhc) this.b;
                wo7[] wo7VarArr3 = (wo7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (qhcVar2 == null) {
                    wo7 wo7Var2 = wo7VarArr3[0];
                    if (wo7Var2 != null) {
                        wo7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(ov1.ga(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ((ohc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 28:
                jwc jwcVar = (jwc) this.b;
                fwc fwcVar = (fwc) this.c;
                gwc gwcVar = (gwc) this.d;
                jwcVar.b = fwcVar;
                fwcVar.m(jwcVar.c);
                jwcVar.h0 = Float.NaN;
                jwcVar.b(jwcVar.d0, jwcVar.g0);
                jwcVar.e.setVisibility(0);
                gwcVar.run();
                h09 h09Var = jwcVar.d;
                if (h09Var != null) {
                    jwcVar.d = null;
                    h09Var.run();
                    return;
                }
                return;
            default:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((w75) this.c, (vhc) this.d);
                return;
        }
    }

    public /* synthetic */ byb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
