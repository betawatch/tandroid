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
import org.telegram.ui.Cells.f;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.Logging;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class izb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ izb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0149, code lost:
    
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
        fn fnVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        fn fnVar2;
        EGLContext eglCreateContext;
        int i3 = 2;
        char c = 2;
        zv1 zv1Var = null;
        zv1Var = null;
        zv1Var = null;
        final byte b = 1;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                mzb mzbVar = (mzb) this.b;
                String str = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                mzbVar.y = 0;
                String str2 = mzbVar.E;
                if (str2 == null || !str2.equals(str)) {
                    return;
                }
                if (tL_error == null || !("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                    mzbVar.f0(nwb.w6, kh6.a0("SetUrlAvailable", null, 2131745172, str));
                    return;
                } else {
                    mzbVar.f0(nwb.p7, kh6.M0(2131745170, null));
                    return;
                }
            case 1:
                f fVar = (f) this.b;
                mwb mwbVar = (mwb) this.c;
                mwbVar.f = !mwbVar.b((File) this.d, mwbVar.c);
                bm.f3(new rqb((Object) fVar, (Object) mwbVar, (byte) 7));
                return;
            case 2:
                l1c l1cVar = (l1c) this.b;
                TLObject tLObject = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = l1cVar.d;
                if (tLObject instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject).timezones);
                    SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
                    tLObject.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    dv7.f(l1cVar.a).k(dv7.u3, new Object[0]);
                }
                l1cVar.c = true;
                l1cVar.b = false;
                return;
            case 3:
                z1c z1cVar = (z1c) this.b;
                kw1 kw1Var = (kw1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                pa7 pa7Var = z1cVar.H;
                int i4 = todoItem.id;
                if (pa7Var != null && (message = pa7Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    pa7.B0(message);
                    zv1Var = new zv1();
                    zv1Var.a = pa7Var;
                    zv1Var.b = -1;
                    zv1Var.c = -1;
                    zv1Var.g = true;
                    zv1Var.d = i4;
                    zv1Var.f();
                }
                kw1Var.fc(pa7Var, zv1Var);
                z1cVar.b(false);
                return;
            case 4:
                p5c p5cVar = (p5c) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = p5cVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = p5cVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                p5cVar.d.f();
                if (p5cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    p5cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new whb(p5cVar, (byte) 8));
                    p5cVar.E.setDuration(100L);
                    p5cVar.E.start();
                } else {
                    p5cVar.F = 1.0f;
                }
                bm.r(p5cVar.J);
                if (p5cVar.G.getVisibility() == 0) {
                    p5cVar.G.animate().alpha(0.0f).setListener(new l5c(p5cVar, c)).start();
                    return;
                }
                return;
            case 5:
                f8c f8cVar = (f8c) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                f8cVar.s.d(arrayList5, f8cVar.a);
                runnable.run();
                return;
            case 6:
                b8c b8cVar = (b8c) this.b;
                String str3 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                ArrayList arrayList6 = b8cVar.g0;
                if (str3.equals(b8cVar.e0)) {
                    int i5 = b8cVar.n0;
                    b8cVar.s0 = false;
                    b8cVar.o0 = false;
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) b8cVar.w0).currentAccount;
                            pa7 pa7Var2 = new pa7(i, message2, false, false);
                            pa7Var2.L5(str3, true);
                            arrayList6.add(pa7Var2);
                        }
                        b8cVar.N();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        b8cVar.p0 = z;
                    } else {
                        b8cVar.p0 = false;
                    }
                    if (b8cVar.n0 == 0) {
                        b8cVar.q0.e(b8cVar.o0, true);
                    }
                    b8cVar.r0.b(i5);
                    return;
                }
                return;
            case 7:
                ndc ndcVar = (ndc) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                ldc ldcVar = (ldc) this.d;
                storyItem.detectedLng = "und";
                ndcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                ndcVar.K.remove(ldcVar);
                return;
            case 8:
                oec oecVar = (oec) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                SparseArray sparseArray = oecVar.f;
                ArrayList arrayList7 = oecVar.e;
                ArrayList arrayList8 = oecVar.n;
                SparseArray sparseArray2 = oecVar.d;
                oecVar.r = false;
                if (tL_error2 != null || !(tLObject3 instanceof TLRPC.TL_messages_featuredStickers)) {
                    oecVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject3).sets;
                if (arrayList9.size() < 40) {
                    oecVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = oecVar.x;
                    oecVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(oecVar.x, stickerSetCovered);
                        int i9 = oecVar.x;
                        oecVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(oecVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / oecVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(oecVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = oecVar.w * i2;
                            int i14 = oecVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                oecVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                oecVar.f();
                return;
            case 9:
                rkc rkcVar = (rkc) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                p3a p3aVar = rkcVar.f;
                if (rkcVar.n) {
                    rkcVar.h = null;
                    rkcVar.d = arrayList10;
                    rkcVar.e = arrayList11;
                    p3aVar.f(arrayList10, null);
                    if (rkcVar.n && !p3aVar.e()) {
                        rkcVar.w.f.e(false, true);
                    }
                    rkcVar.f();
                    return;
                }
                return;
            case 10:
                qd6 qd6Var = (qd6) this.b;
                gja gjaVar = (gja) this.c;
                try {
                    try {
                        gjaVar.n(((ky) this.d).apply(rwe.a(qd6Var)));
                        return;
                    } catch (Throwable th) {
                        gjaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    gjaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    gjaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    gjaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    gjaVar.m(e);
                    return;
                }
            case 11:
                gja gjaVar2 = (gja) this.b;
                qn6 qn6Var = (qn6) this.c;
                gia giaVar = (gia) this.d;
                try {
                    if (gjaVar2.a instanceof i2) {
                        return;
                    }
                    qn6Var.run();
                    gjaVar2.l(giaVar);
                    return;
                } catch (Throwable th2) {
                    gjaVar2.m(th2);
                    return;
                }
            case 12:
                int[] iArr = (int[]) this.b;
                glc[] glcVarArr = (glc[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == glcVarArr.length) {
                    runnable2.run();
                    return;
                }
                return;
            case 13:
                ((VideoAds) this.b).lambda$show$3((e41) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 14:
                ((VideoAds) this.b).lambda$show$5((e41) this.c, (boolean[]) this.d);
                return;
            case 15:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 16:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 17:
                vec vecVar = (vec) this.b;
                ur4 ur4Var = (ur4) this.c;
                fc3 fc3Var = (fc3) this.d;
                ooc oocVar = (ooc) vecVar.c;
                String str4 = wkc.a;
                b94 b94Var = ((w84) oocVar).a;
                b94Var.S = ur4Var;
                nc3 nc3Var = b94Var.s;
                ok U = nc3Var.U();
                nc3Var.V(U, 1017, new jc3(U, (Object) ur4Var, (Object) fc3Var, (byte) 19));
                return;
            case 18:
                final wj8 wj8Var = (wj8) this.b;
                Uri uri = (Uri) this.c;
                pa7 pa7Var3 = (pa7) this.d;
                wj8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = hf4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (hf4.H(intValue).U(hf4.s(null, tL_document))) {
                        File A = hf4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, j07.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        hf4.H(intValue);
                        absolutePath = hf4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    fnVar = new fn(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    wj8Var.b = fnVar;
                } else {
                    fnVar = new fn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    wj8Var.b = fnVar;
                }
                wj8Var.c = fnVar.d[4];
                float f = wj8Var.h;
                if (f != 0.0f) {
                    wj8Var.e(pa7Var3, f, wj8Var.r);
                    wj8Var.h = 0.0f;
                }
                final byte b2 = false ? (byte) 1 : (byte) 0;
                bm.f3(new Runnable() { // from class: soc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        wj8 wj8Var2 = wj8Var;
                        switch (b3) {
                            case 0:
                                wj8Var2.a = true;
                                wj8Var2.e = null;
                                if (wj8Var2.b != null) {
                                    wj8Var2.s = true;
                                    PhotoViewer photoViewer = wj8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                wj8Var2.a = true;
                                wj8Var2.e = null;
                                if (wj8Var2.b != null) {
                                    wj8Var2.s = true;
                                    PhotoViewer photoViewer2 = wj8Var2.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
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
            case 19:
                final wj8 wj8Var2 = (wj8) this.b;
                coc cocVar = (coc) this.c;
                pa7 pa7Var4 = (pa7) this.d;
                wj8Var2.getClass();
                if (cocVar.b()) {
                    fnVar2 = new fn(new File(cocVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    wj8Var2.b = fnVar2;
                } else {
                    int i16 = njc.t0;
                    try {
                        i16 = Utilities.z(cocVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        mf4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = hf4.H(i17).H.get(Utilities.z(cocVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        mf4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = cocVar.g;
                    if (hf4.H(i17).U(hf4.s(null, document))) {
                        File A2 = hf4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, j07.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        hf4.H(i17);
                        absolutePath2 = hf4.L(document, null, false, true).getAbsolutePath();
                    }
                    fn fnVar3 = new fn(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    wj8Var2.b = fnVar3;
                    fnVar2 = fnVar3;
                }
                wj8Var2.c = fnVar2.d[4];
                float f2 = wj8Var2.h;
                if (f2 != 0.0f) {
                    wj8Var2.e(pa7Var4, f2, wj8Var2.r);
                    wj8Var2.h = 0.0f;
                }
                bm.f3(new Runnable() { // from class: soc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        wj8 wj8Var22 = wj8Var2;
                        switch (b3) {
                            case 0:
                                wj8Var22.a = true;
                                wj8Var22.e = null;
                                if (wj8Var22.b != null) {
                                    wj8Var22.s = true;
                                    PhotoViewer photoViewer = wj8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                wj8Var22.a = true;
                                wj8Var22.e = null;
                                if (wj8Var22.b != null) {
                                    wj8Var22.s = true;
                                    PhotoViewer photoViewer2 = wj8Var22.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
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
            case 20:
                yrc yrcVar = (yrc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                inc incVar = yrcVar.f;
                int i18 = yrcVar.b;
                yrc.g = System.currentTimeMillis();
                if (tLObject4 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject4;
                    xi7.s1(i18).k4(tL_stories_storyViews.users, false);
                    if (!yrcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        yrcVar.d = 0;
                        yrcVar.e = false;
                        return;
                    }
                    dv7.f(i18).k(dv7.A5, new Object[0]);
                }
                yrcVar.d = 0;
                if (yrcVar.e) {
                    bm.r(incVar);
                    bm.g3(incVar, 10000L);
                    return;
                }
                return;
            case 21:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 22:
                ovb ovbVar = (ovb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                ovbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    jh6.j("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                esc escVar = new esc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                escVar.d = eGLSurface;
                escVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                escVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    ul4.j("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    ul4.j("eglChooseConfig returned null");
                    return;
                }
                escVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = escVar.c;
                EGLConfig eGLConfig2 = escVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    ul4.j("Invalid sharedContext");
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
                escVar.a = eglCreateContext;
                ovbVar.r = escVar;
                return;
            case 23:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.d, (String) this.c);
                return;
            case 24:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((ue2) this.c, (NativeInstance) this.d);
                return;
            case 25:
                cyc cycVar = (cyc) this.b;
                wz5 wz5Var = (wz5) this.c;
                wz5 wz5Var2 = (wz5) this.d;
                cycVar.run();
                wz5Var.N(wz5Var2);
                return;
            case 26:
                blc blcVar = (blc) this.b;
                lr7[] lr7VarArr = (lr7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (blcVar == null) {
                    lr7 lr7Var = lr7VarArr[0];
                    if (lr7Var != null) {
                        lr7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(kw1.ga(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 27:
                lr7[] lr7VarArr2 = (lr7[]) this.b;
                lr7VarArr2[0].setOnDismissListener(new bg((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                lr7VarArr2[0].dismiss();
                return;
            case 28:
                blc blcVar2 = (blc) this.b;
                lr7[] lr7VarArr3 = (lr7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (blcVar2 == null) {
                    lr7 lr7Var2 = lr7VarArr3[0];
                    if (lr7Var2 != null) {
                        lr7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(kw1.ga(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            default:
                ((zkc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
        }
    }

    public /* synthetic */ izb(Object obj, TLRPC.TL_error tL_error, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tL_error;
        this.c = obj2;
    }
}
