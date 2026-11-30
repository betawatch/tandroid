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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nvb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nvb(byte b, Object obj, Object obj2, TLObject tLObject) {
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
        ru1 ru1Var = null;
        ru1Var = null;
        ru1Var = null;
        final byte b = 1;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                ovb ovbVar = (ovb) this.b;
                TLObject tLObject = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = ovbVar.d;
                if (tLObject instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject).timezones);
                    SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
                    tLObject.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    ep7.f(ovbVar.a).k(ep7.t3, new Object[0]);
                }
                ovbVar.c = true;
                ovbVar.b = false;
                return;
            case 1:
                bwb bwbVar = (bwb) this.b;
                cv1 cv1Var = (cv1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                y57 y57Var = bwbVar.H;
                int i4 = todoItem.id;
                if (y57Var != null && (message = y57Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    y57.B0(message);
                    ru1Var = new ru1();
                    ru1Var.a = y57Var;
                    ru1Var.b = -1;
                    ru1Var.c = -1;
                    ru1Var.g = true;
                    ru1Var.d = i4;
                    ru1Var.f();
                }
                cv1Var.dc(y57Var, ru1Var);
                bwbVar.b(false);
                return;
            case 2:
                rzb rzbVar = (rzb) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = rzbVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = rzbVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                rzbVar.d.f();
                if (rzbVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    rzbVar.E = ofFloat;
                    ofFloat.addUpdateListener(new hoa(rzbVar, (byte) 26));
                    rzbVar.E.setDuration(100L);
                    rzbVar.E.start();
                } else {
                    rzbVar.F = 1.0f;
                }
                gl.r(rzbVar.J);
                if (rzbVar.G.getVisibility() == 0) {
                    rzbVar.G.animate().alpha(0.0f).setListener(new nzb(rzbVar, c)).start();
                    return;
                }
                return;
            case 3:
                k2c k2cVar = (k2c) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                k2cVar.s.d(arrayList5, k2cVar.a);
                runnable.run();
                return;
            case 4:
                f2c f2cVar = (f2c) this.b;
                String str = (String) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = f2cVar.g0;
                if (str.equals(f2cVar.e0)) {
                    int i5 = f2cVar.n0;
                    f2cVar.s0 = false;
                    f2cVar.o0 = false;
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) f2cVar.w0).currentAccount;
                            y57 y57Var2 = new y57(i, message2, false, false);
                            y57Var2.J5(str, true);
                            arrayList6.add(y57Var2);
                        }
                        f2cVar.O();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        f2cVar.p0 = z;
                    } else {
                        f2cVar.p0 = false;
                    }
                    if (f2cVar.n0 == 0) {
                        f2cVar.q0.e(f2cVar.o0, true);
                    }
                    f2cVar.r0.b(i5);
                    return;
                }
                return;
            case 5:
                r7c r7cVar = (r7c) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                p7c p7cVar = (p7c) this.d;
                storyItem.detectedLng = "und";
                r7cVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                r7cVar.J.remove(p7cVar);
                return;
            case 6:
                s8c s8cVar = (s8c) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                SparseArray sparseArray = s8cVar.f;
                ArrayList arrayList7 = s8cVar.e;
                ArrayList arrayList8 = s8cVar.n;
                SparseArray sparseArray2 = s8cVar.d;
                s8cVar.r = false;
                if (tL_error != null || !(tLObject3 instanceof TLRPC.TL_messages_featuredStickers)) {
                    s8cVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject3).sets;
                if (arrayList9.size() < 40) {
                    s8cVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = s8cVar.x;
                    s8cVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(s8cVar.x, stickerSetCovered);
                        int i9 = s8cVar.x;
                        s8cVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(s8cVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / s8cVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(s8cVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = s8cVar.w * i2;
                            int i14 = s8cVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                s8cVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                s8cVar.f();
                return;
            case 7:
                sec secVar = (sec) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                cy9 cy9Var = secVar.f;
                if (secVar.n) {
                    secVar.h = null;
                    secVar.d = arrayList10;
                    secVar.e = arrayList11;
                    cy9Var.f(arrayList10, null);
                    if (secVar.n && !cy9Var.e()) {
                        secVar.w.f.e(false, true);
                    }
                    secVar.f();
                    return;
                }
                return;
            case 8:
                a96 a96Var = (a96) this.b;
                tda tdaVar = (tda) this.c;
                try {
                    try {
                        tdaVar.n(((mx) this.d).apply(cqe.a(a96Var)));
                        return;
                    } catch (Throwable th) {
                        tdaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    tdaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    tdaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    tdaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    tdaVar.m(e);
                    return;
                }
            case 9:
                tda tdaVar2 = (tda) this.b;
                ro6 ro6Var = (ro6) this.c;
                tca tcaVar = (tca) this.d;
                try {
                    if (tdaVar2.a instanceof i2) {
                        return;
                    }
                    ro6Var.run();
                    tdaVar2.l(tcaVar);
                    return;
                } catch (Throwable th2) {
                    tdaVar2.m(th2);
                    return;
                }
            case 10:
                int[] iArr = (int[]) this.b;
                gfc[] gfcVarArr = (gfc[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == gfcVarArr.length) {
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
                z9b z9bVar = (z9b) this.b;
                ip4 ip4Var = (ip4) this.c;
                fa3 fa3Var = (fa3) this.d;
                mic micVar = (mic) z9bVar.c;
                String str2 = xec.a;
                b74 b74Var = ((w64) micVar).a;
                b74Var.S = ip4Var;
                na3 na3Var = b74Var.s;
                tj U = na3Var.U();
                na3Var.V(U, 1017, new ja3(U, (Object) ip4Var, (Object) fa3Var, (byte) 17));
                return;
            case 16:
                final zd8 zd8Var = (zd8) this.b;
                Uri uri = (Uri) this.c;
                y57 y57Var3 = (y57) this.d;
                zd8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = tc4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (tc4.H(intValue).T(tc4.s(null, tL_document))) {
                        File A = tc4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, uv6.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        tc4.H(intValue);
                        absolutePath = tc4.K(tL_document, null, false, true).getAbsolutePath();
                    }
                    kmVar = new km(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    zd8Var.b = kmVar;
                } else {
                    kmVar = new km(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    zd8Var.b = kmVar;
                }
                zd8Var.c = kmVar.d[4];
                float f = zd8Var.h;
                if (f != 0.0f) {
                    zd8Var.e(y57Var3, f, zd8Var.r);
                    zd8Var.h = 0.0f;
                }
                final byte b2 = false ? (byte) 1 : (byte) 0;
                gl.d3(new Runnable() { // from class: qic
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        zd8 zd8Var2 = zd8Var;
                        switch (b3) {
                            case 0:
                                zd8Var2.a = true;
                                zd8Var2.e = null;
                                if (zd8Var2.b != null) {
                                    zd8Var2.s = true;
                                    PhotoViewer photoViewer = zd8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.d9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                zd8Var2.a = true;
                                zd8Var2.e = null;
                                if (zd8Var2.b != null) {
                                    zd8Var2.s = true;
                                    PhotoViewer photoViewer2 = zd8Var2.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.d9;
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
                final zd8 zd8Var2 = (zd8) this.b;
                aic aicVar = (aic) this.c;
                y57 y57Var4 = (y57) this.d;
                zd8Var2.getClass();
                if (aicVar.b()) {
                    kmVar2 = new km(new File(aicVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    zd8Var2.b = kmVar2;
                } else {
                    int i16 = pdc.t0;
                    try {
                        i16 = Utilities.z(aicVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        yc4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = tc4.H(i17).H.get(Utilities.z(aicVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        yc4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = aicVar.g;
                    if (tc4.H(i17).T(tc4.s(null, document))) {
                        File A2 = tc4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, uv6.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        tc4.H(i17);
                        absolutePath2 = tc4.K(document, null, false, true).getAbsolutePath();
                    }
                    km kmVar3 = new km(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    zd8Var2.b = kmVar3;
                    kmVar2 = kmVar3;
                }
                zd8Var2.c = kmVar2.d[4];
                float f2 = zd8Var2.h;
                if (f2 != 0.0f) {
                    zd8Var2.e(y57Var4, f2, zd8Var2.r);
                    zd8Var2.h = 0.0f;
                }
                gl.d3(new Runnable() { // from class: qic
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        zd8 zd8Var22 = zd8Var2;
                        switch (b3) {
                            case 0:
                                zd8Var22.a = true;
                                zd8Var22.e = null;
                                if (zd8Var22.b != null) {
                                    zd8Var22.s = true;
                                    PhotoViewer photoViewer = zd8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.d9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                zd8Var22.a = true;
                                zd8Var22.e = null;
                                if (zd8Var22.b != null) {
                                    zd8Var22.s = true;
                                    PhotoViewer photoViewer2 = zd8Var22.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.d9;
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
                ylc ylcVar = (ylc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                l1c l1cVar = ylcVar.f;
                int i18 = ylcVar.b;
                ylc.g = System.currentTimeMillis();
                if (tLObject4 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject4;
                    ce7.s1(i18).j4(tL_stories_storyViews.users, false);
                    if (!ylcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        ylcVar.d = 0;
                        ylcVar.e = false;
                        return;
                    }
                    ep7.f(i18).k(ep7.y5, new Object[0]);
                }
                ylcVar.d = 0;
                if (ylcVar.e) {
                    gl.r(l1cVar);
                    gl.e3(l1cVar, 10000L);
                    return;
                }
                return;
            case 19:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 20:
                qpb qpbVar = (qpb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                qpbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    kr5.i("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                emc emcVar = new emc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                emcVar.d = eGLSurface;
                emcVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                emcVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    uj4.l("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    uj4.l("eglChooseConfig returned null");
                    return;
                }
                emcVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = emcVar.c;
                EGLConfig eGLConfig2 = emcVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    uj4.l("Invalid sharedContext");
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
                emcVar.a = eglCreateContext;
                qpbVar.r = emcVar;
                return;
            case 21:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 22:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((dd2) this.c, (NativeInstance) this.d);
                return;
            case 23:
                csc cscVar = (csc) this.b;
                gv5 gv5Var = (gv5) this.c;
                gv5 gv5Var2 = (gv5) this.d;
                cscVar.run();
                gv5Var.N(gv5Var2);
                return;
            case 24:
                bfc bfcVar = (bfc) this.b;
                um7[] um7VarArr = (um7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (bfcVar == null) {
                    um7 um7Var = um7VarArr[0];
                    if (um7Var != null) {
                        um7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(cv1.ga(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                um7[] um7VarArr2 = (um7[]) this.b;
                um7VarArr2[0].setOnDismissListener(new ff((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                um7VarArr2[0].dismiss();
                return;
            case 26:
                bfc bfcVar2 = (bfc) this.b;
                um7[] um7VarArr3 = (um7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (bfcVar2 == null) {
                    um7 um7Var2 = um7VarArr3[0];
                    if (um7Var2 != null) {
                        um7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(cv1.ga(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ((zec) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 28:
                utc utcVar = (utc) this.b;
                qtc qtcVar = (qtc) this.c;
                rtc rtcVar = (rtc) this.d;
                utcVar.b = qtcVar;
                qtcVar.m(utcVar.c);
                utcVar.h0 = Float.NaN;
                utcVar.b(utcVar.d0, utcVar.g0);
                utcVar.e.setVisibility(0);
                rtcVar.run();
                ux8 ux8Var = utcVar.d;
                if (ux8Var != null) {
                    utcVar.d = null;
                    ux8Var.run();
                    return;
                }
                return;
            default:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((w55) this.c, (gfc) this.d);
                return;
        }
    }

    public /* synthetic */ nvb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
