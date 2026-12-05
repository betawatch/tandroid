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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hyb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hyb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0149, code lost:
    
        r4 = 1;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        int i;
        int i2;
        tm tmVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        tm tmVar2;
        EGLContext eglCreateContext;
        int i3 = 2;
        char c = 2;
        byte b = 4;
        qv1 qv1Var = null;
        qv1Var = null;
        qv1Var = null;
        final byte b2 = 1;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                lyb lybVar = (lyb) this.b;
                String str = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                lybVar.y = 0;
                String str2 = lybVar.E;
                if (str2 == null || !str2.equals(str)) {
                    return;
                }
                if (tL_error == null || !("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                    lybVar.f0(lvb.w6, ag6.a0("SetUrlAvailable", null, 2131745180, str));
                    return;
                } else {
                    lybVar.f0(lvb.p7, ag6.M0(2131745178, null));
                    return;
                }
            case 1:
                f fVar = (f) this.b;
                kvb kvbVar = (kvb) this.c;
                kvbVar.f = !kvbVar.b((File) this.d, kvbVar.c);
                pl.e3(new xdb(fVar, kvbVar, (byte) 27));
                return;
            case 2:
                j0c j0cVar = (j0c) this.b;
                TLObject tLObject = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = j0cVar.d;
                if (tLObject instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject).timezones);
                    SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
                    tLObject.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    rt7.f(j0cVar.a).k(rt7.u3, new Object[0]);
                }
                j0cVar.c = true;
                j0cVar.b = false;
                return;
            case 3:
                y0c y0cVar = (y0c) this.b;
                bw1 bw1Var = (bw1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                e97 e97Var = y0cVar.H;
                int i4 = todoItem.id;
                if (e97Var != null && (message = e97Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    e97.B0(message);
                    qv1Var = new qv1();
                    qv1Var.a = e97Var;
                    qv1Var.b = -1;
                    qv1Var.c = -1;
                    qv1Var.g = true;
                    qv1Var.d = i4;
                    qv1Var.f();
                }
                bw1Var.ec(e97Var, qv1Var);
                y0cVar.b(false);
                return;
            case 4:
                o4c o4cVar = (o4c) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = o4cVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = o4cVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                o4cVar.d.f();
                if (o4cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    o4cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new wwb(o4cVar, b));
                    o4cVar.E.setDuration(100L);
                    o4cVar.E.start();
                } else {
                    o4cVar.F = 1.0f;
                }
                pl.r(o4cVar.J);
                if (o4cVar.G.getVisibility() == 0) {
                    o4cVar.G.animate().alpha(0.0f).setListener(new k4c(o4cVar, c)).start();
                    return;
                }
                return;
            case 5:
                f7c f7cVar = (f7c) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                f7cVar.s.d(arrayList5, f7cVar.a);
                runnable.run();
                return;
            case 6:
                b7c b7cVar = (b7c) this.b;
                String str3 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                ArrayList arrayList6 = b7cVar.g0;
                if (str3.equals(b7cVar.e0)) {
                    int i5 = b7cVar.n0;
                    b7cVar.s0 = false;
                    b7cVar.o0 = false;
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) b7cVar.w0).currentAccount;
                            e97 e97Var2 = new e97(i, message2, false, false);
                            e97Var2.L5(str3, true);
                            arrayList6.add(e97Var2);
                        }
                        b7cVar.M();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        b7cVar.p0 = z;
                    } else {
                        b7cVar.p0 = false;
                    }
                    if (b7cVar.n0 == 0) {
                        b7cVar.q0.e(b7cVar.o0, true);
                    }
                    b7cVar.r0.b(i5);
                    return;
                }
                return;
            case 7:
                ncc nccVar = (ncc) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                lcc lccVar = (lcc) this.d;
                storyItem.detectedLng = "und";
                nccVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                nccVar.K.remove(lccVar);
                return;
            case 8:
                pdc pdcVar = (pdc) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                SparseArray sparseArray = pdcVar.f;
                ArrayList arrayList7 = pdcVar.e;
                ArrayList arrayList8 = pdcVar.n;
                SparseArray sparseArray2 = pdcVar.d;
                pdcVar.r = false;
                if (tL_error2 != null || !(tLObject3 instanceof TLRPC.TL_messages_featuredStickers)) {
                    pdcVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject3).sets;
                if (arrayList9.size() < 40) {
                    pdcVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = pdcVar.x;
                    pdcVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(pdcVar.x, stickerSetCovered);
                        int i9 = pdcVar.x;
                        pdcVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(pdcVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / pdcVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(pdcVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = pdcVar.w * i2;
                            int i14 = pdcVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                pdcVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                pdcVar.f();
                return;
            case 9:
                rjc rjcVar = (rjc) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                j2a j2aVar = rjcVar.f;
                if (rjcVar.n) {
                    rjcVar.h = null;
                    rjcVar.d = arrayList10;
                    rjcVar.e = arrayList11;
                    j2aVar.f(arrayList10, null);
                    if (rjcVar.n && !j2aVar.e()) {
                        rjcVar.w.f.e(false, true);
                    }
                    rjcVar.f();
                    return;
                }
                return;
            case 10:
                gc6 gc6Var = (gc6) this.b;
                aia aiaVar = (aia) this.c;
                try {
                    try {
                        aiaVar.n(((zx) this.d).apply(tve.a(gc6Var)));
                        return;
                    } catch (Throwable th) {
                        aiaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    aiaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    aiaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    aiaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    aiaVar.m(e);
                    return;
                }
            case 11:
                aia aiaVar2 = (aia) this.b;
                kq6 kq6Var = (kq6) this.c;
                aha ahaVar = (aha) this.d;
                try {
                    if (aiaVar2.a instanceof i2) {
                        return;
                    }
                    kq6Var.run();
                    aiaVar2.l(ahaVar);
                    return;
                } catch (Throwable th2) {
                    aiaVar2.m(th2);
                    return;
                }
            case 12:
                int[] iArr = (int[]) this.b;
                fkc[] fkcVarArr = (fkc[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == fkcVarArr.length) {
                    runnable2.run();
                    return;
                }
                return;
            case 13:
                ((VideoAds) this.b).lambda$show$3((u31) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 14:
                ((VideoAds) this.b).lambda$show$5((u31) this.c, (boolean[]) this.d);
                return;
            case 15:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 16:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 17:
                dkb dkbVar = (dkb) this.b;
                mr4 mr4Var = (mr4) this.c;
                vb3 vb3Var = (vb3) this.d;
                mnc mncVar = (mnc) dkbVar.c;
                String str4 = wjc.a;
                t84 t84Var = ((o84) mncVar).a;
                t84Var.S = mr4Var;
                dc3 dc3Var = t84Var.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1017, new zb3(U, (Object) mr4Var, (Object) vb3Var, (byte) 19));
                return;
            case 18:
                final ji8 ji8Var = (ji8) this.b;
                Uri uri = (Uri) this.c;
                e97 e97Var3 = (e97) this.d;
                ji8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = ze4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (ze4.H(intValue).U(ze4.s(null, tL_document))) {
                        File A = ze4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, wx6.q(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        ze4.H(intValue);
                        absolutePath = ze4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    tmVar = new tm(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    ji8Var.b = tmVar;
                } else {
                    tmVar = new tm(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    ji8Var.b = tmVar;
                }
                ji8Var.c = tmVar.d[4];
                float f = ji8Var.h;
                if (f != 0.0f) {
                    ji8Var.e(e97Var3, f, ji8Var.r);
                    ji8Var.h = 0.0f;
                }
                final byte b3 = false ? (byte) 1 : (byte) 0;
                pl.e3(new Runnable() { // from class: rnc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        ji8 ji8Var2 = ji8Var;
                        switch (b4) {
                            case 0:
                                ji8Var2.a = true;
                                ji8Var2.e = null;
                                if (ji8Var2.b != null) {
                                    ji8Var2.s = true;
                                    PhotoViewer photoViewer = ji8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ji8Var2.a = true;
                                ji8Var2.e = null;
                                if (ji8Var2.b != null) {
                                    ji8Var2.s = true;
                                    PhotoViewer photoViewer2 = ji8Var2.N.a;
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
            case 19:
                final ji8 ji8Var2 = (ji8) this.b;
                anc ancVar = (anc) this.c;
                e97 e97Var4 = (e97) this.d;
                ji8Var2.getClass();
                if (ancVar.b()) {
                    tmVar2 = new tm(new File(ancVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    ji8Var2.b = tmVar2;
                } else {
                    int i16 = nic.t0;
                    try {
                        i16 = Utilities.z(ancVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        ef4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = ze4.H(i17).H.get(Utilities.z(ancVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        ef4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = ancVar.g;
                    if (ze4.H(i17).U(ze4.s(null, document))) {
                        File A2 = ze4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, wx6.q(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        ze4.H(i17);
                        absolutePath2 = ze4.L(document, null, false, true).getAbsolutePath();
                    }
                    tm tmVar3 = new tm(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    ji8Var2.b = tmVar3;
                    tmVar2 = tmVar3;
                }
                ji8Var2.c = tmVar2.d[4];
                float f2 = ji8Var2.h;
                if (f2 != 0.0f) {
                    ji8Var2.e(e97Var4, f2, ji8Var2.r);
                    ji8Var2.h = 0.0f;
                }
                pl.e3(new Runnable() { // from class: rnc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        ji8 ji8Var22 = ji8Var2;
                        switch (b4) {
                            case 0:
                                ji8Var22.a = true;
                                ji8Var22.e = null;
                                if (ji8Var22.b != null) {
                                    ji8Var22.s = true;
                                    PhotoViewer photoViewer = ji8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ji8Var22.a = true;
                                ji8Var22.e = null;
                                if (ji8Var22.b != null) {
                                    ji8Var22.s = true;
                                    PhotoViewer photoViewer2 = ji8Var22.N.a;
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
            case 20:
                yqc yqcVar = (yqc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                nnc nncVar = yqcVar.f;
                int i18 = yqcVar.b;
                yqc.g = System.currentTimeMillis();
                if (tLObject4 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject4;
                    kh7.s1(i18).k4(tL_stories_storyViews.users, false);
                    if (!yqcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        yqcVar.d = 0;
                        yqcVar.e = false;
                        return;
                    }
                    rt7.f(i18).k(rt7.A5, new Object[0]);
                }
                yqcVar.d = 0;
                if (yqcVar.e) {
                    pl.r(nncVar);
                    pl.f3(nncVar, 10000L);
                    return;
                }
                return;
            case 21:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 22:
                lub lubVar = (lub) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                lubVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    zf6.i("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                erc ercVar = new erc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                ercVar.d = eGLSurface;
                ercVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                ercVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    ol4.i("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    ol4.i("eglChooseConfig returned null");
                    return;
                }
                ercVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = ercVar.c;
                EGLConfig eGLConfig2 = ercVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    ol4.i("Invalid sharedContext");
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
                ercVar.a = eglCreateContext;
                lubVar.r = ercVar;
                return;
            case 23:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.d, (String) this.c);
                return;
            case 24:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((le2) this.c, (NativeInstance) this.d);
                return;
            case 25:
                cxc cxcVar = (cxc) this.b;
                ny5 ny5Var = (ny5) this.c;
                ny5 ny5Var2 = (ny5) this.d;
                cxcVar.run();
                ny5Var.N(ny5Var2);
                return;
            case 26:
                akc akcVar = (akc) this.b;
                xp7[] xp7VarArr = (xp7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (akcVar == null) {
                    xp7 xp7Var = xp7VarArr[0];
                    if (xp7Var != null) {
                        xp7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(bw1.ga(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 27:
                xp7[] xp7VarArr2 = (xp7[]) this.b;
                xp7VarArr2[0].setOnDismissListener(new pf((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                xp7VarArr2[0].dismiss();
                return;
            case 28:
                akc akcVar2 = (akc) this.b;
                xp7[] xp7VarArr3 = (xp7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (akcVar2 == null) {
                    xp7 xp7Var2 = xp7VarArr3[0];
                    if (xp7Var2 != null) {
                        xp7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(bw1.ga(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            default:
                ((yjc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
        }
    }

    public /* synthetic */ hyb(Object obj, TLRPC.TL_error tL_error, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tL_error;
        this.c = obj2;
    }
}
