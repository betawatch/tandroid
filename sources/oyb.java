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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oyb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oyb(Object obj, Object obj2, Object obj3, byte b) {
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
        ym ymVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        ym ymVar2;
        EGLContext eglCreateContext;
        int i3 = 2;
        char c = 2;
        byte b = 4;
        vv1 vv1Var = null;
        vv1Var = null;
        vv1Var = null;
        final byte b2 = 1;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                syb sybVar = (syb) this.b;
                String str = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                sybVar.y = 0;
                String str2 = sybVar.E;
                if (str2 == null || !str2.equals(str)) {
                    return;
                }
                if (tL_error == null || !("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                    sybVar.f0(svb.w6, fg6.a0("SetUrlAvailable", null, 2131745181, str));
                    return;
                } else {
                    sybVar.f0(svb.p7, fg6.M0(2131745179, null));
                    return;
                }
            case 1:
                f fVar = (f) this.b;
                rvb rvbVar = (rvb) this.c;
                rvbVar.f = !rvbVar.b((File) this.d, rvbVar.c);
                ul.e3(new geb(fVar, rvbVar, (byte) 27));
                return;
            case 2:
                q0c q0cVar = (q0c) this.b;
                TLObject tLObject = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = q0cVar.d;
                if (tLObject instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject).timezones);
                    SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
                    tLObject.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    yt7.f(q0cVar.a).k(yt7.u3, new Object[0]);
                }
                q0cVar.c = true;
                q0cVar.b = false;
                return;
            case 3:
                f1c f1cVar = (f1c) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                k97 k97Var = f1cVar.H;
                int i4 = todoItem.id;
                if (k97Var != null && (message = k97Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    k97.B0(message);
                    vv1Var = new vv1();
                    vv1Var.a = k97Var;
                    vv1Var.b = -1;
                    vv1Var.c = -1;
                    vv1Var.g = true;
                    vv1Var.d = i4;
                    vv1Var.f();
                }
                gw1Var.fc(k97Var, vv1Var);
                f1cVar.b(false);
                return;
            case 4:
                v4c v4cVar = (v4c) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = v4cVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = v4cVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                v4cVar.d.f();
                if (v4cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    v4cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new dxb(v4cVar, b));
                    v4cVar.E.setDuration(100L);
                    v4cVar.E.start();
                } else {
                    v4cVar.F = 1.0f;
                }
                ul.r(v4cVar.J);
                if (v4cVar.G.getVisibility() == 0) {
                    v4cVar.G.animate().alpha(0.0f).setListener(new r4c(v4cVar, c)).start();
                    return;
                }
                return;
            case 5:
                l7c l7cVar = (l7c) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                l7cVar.s.d(arrayList5, l7cVar.a);
                runnable.run();
                return;
            case 6:
                h7c h7cVar = (h7c) this.b;
                String str3 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                ArrayList arrayList6 = h7cVar.g0;
                if (str3.equals(h7cVar.e0)) {
                    int i5 = h7cVar.n0;
                    h7cVar.s0 = false;
                    h7cVar.o0 = false;
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) h7cVar.w0).currentAccount;
                            k97 k97Var2 = new k97(i, message2, false, false);
                            k97Var2.L5(str3, true);
                            arrayList6.add(k97Var2);
                        }
                        h7cVar.N();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        h7cVar.p0 = z;
                    } else {
                        h7cVar.p0 = false;
                    }
                    if (h7cVar.n0 == 0) {
                        h7cVar.q0.e(h7cVar.o0, true);
                    }
                    h7cVar.r0.b(i5);
                    return;
                }
                return;
            case 7:
                tcc tccVar = (tcc) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                rcc rccVar = (rcc) this.d;
                storyItem.detectedLng = "und";
                tccVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                tccVar.K.remove(rccVar);
                return;
            case 8:
                udc udcVar = (udc) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                SparseArray sparseArray = udcVar.f;
                ArrayList arrayList7 = udcVar.e;
                ArrayList arrayList8 = udcVar.n;
                SparseArray sparseArray2 = udcVar.d;
                udcVar.r = false;
                if (tL_error2 != null || !(tLObject3 instanceof TLRPC.TL_messages_featuredStickers)) {
                    udcVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject3).sets;
                if (arrayList9.size() < 40) {
                    udcVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = udcVar.x;
                    udcVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(udcVar.x, stickerSetCovered);
                        int i9 = udcVar.x;
                        udcVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(udcVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / udcVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(udcVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = udcVar.w * i2;
                            int i14 = udcVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                udcVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                udcVar.f();
                return;
            case 9:
                yjc yjcVar = (yjc) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                u2a u2aVar = yjcVar.f;
                if (yjcVar.n) {
                    yjcVar.h = null;
                    yjcVar.d = arrayList10;
                    yjcVar.e = arrayList11;
                    u2aVar.f(arrayList10, null);
                    if (yjcVar.n && !u2aVar.e()) {
                        yjcVar.w.f.e(false, true);
                    }
                    yjcVar.f();
                    return;
                }
                return;
            case 10:
                lc6 lc6Var = (lc6) this.b;
                lia liaVar = (lia) this.c;
                try {
                    try {
                        liaVar.n(((fy) this.d).apply(yve.a(lc6Var)));
                        return;
                    } catch (Throwable th) {
                        liaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    liaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    liaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    liaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    liaVar.m(e);
                    return;
                }
            case 11:
                lia liaVar2 = (lia) this.b;
                qq6 qq6Var = (qq6) this.c;
                lha lhaVar = (lha) this.d;
                try {
                    if (liaVar2.a instanceof i2) {
                        return;
                    }
                    qq6Var.run();
                    liaVar2.l(lhaVar);
                    return;
                } catch (Throwable th2) {
                    liaVar2.m(th2);
                    return;
                }
            case 12:
                int[] iArr = (int[]) this.b;
                mkc[] mkcVarArr = (mkc[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == mkcVarArr.length) {
                    runnable2.run();
                    return;
                }
                return;
            case 13:
                ((VideoAds) this.b).lambda$show$3((z31) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 14:
                ((VideoAds) this.b).lambda$show$5((z31) this.c, (boolean[]) this.d);
                return;
            case 15:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 16:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 17:
                bec becVar = (bec) this.b;
                or4 or4Var = (or4) this.c;
                ac3 ac3Var = (ac3) this.d;
                tnc tncVar = (tnc) becVar.c;
                String str4 = dkc.a;
                x84 x84Var = ((s84) tncVar).a;
                x84Var.S = or4Var;
                ic3 ic3Var = x84Var.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1017, new ec3(U, (Object) or4Var, (Object) ac3Var, (byte) 19));
                return;
            case 18:
                final ri8 ri8Var = (ri8) this.b;
                Uri uri = (Uri) this.c;
                k97 k97Var3 = (k97) this.d;
                ri8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = df4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (df4.H(intValue).U(df4.s(null, tL_document))) {
                        File A = df4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, ez6.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        df4.H(intValue);
                        absolutePath = df4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    ymVar = new ym(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    ri8Var.b = ymVar;
                } else {
                    ymVar = new ym(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    ri8Var.b = ymVar;
                }
                ri8Var.c = ymVar.d[4];
                float f = ri8Var.h;
                if (f != 0.0f) {
                    ri8Var.e(k97Var3, f, ri8Var.r);
                    ri8Var.h = 0.0f;
                }
                final byte b3 = false ? (byte) 1 : (byte) 0;
                ul.e3(new Runnable() { // from class: ync
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        ri8 ri8Var2 = ri8Var;
                        switch (b4) {
                            case 0:
                                ri8Var2.a = true;
                                ri8Var2.e = null;
                                if (ri8Var2.b != null) {
                                    ri8Var2.s = true;
                                    PhotoViewer photoViewer = ri8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ri8Var2.a = true;
                                ri8Var2.e = null;
                                if (ri8Var2.b != null) {
                                    ri8Var2.s = true;
                                    PhotoViewer photoViewer2 = ri8Var2.N.a;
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
                final ri8 ri8Var2 = (ri8) this.b;
                hnc hncVar = (hnc) this.c;
                k97 k97Var4 = (k97) this.d;
                ri8Var2.getClass();
                if (hncVar.b()) {
                    ymVar2 = new ym(new File(hncVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    ri8Var2.b = ymVar2;
                } else {
                    int i16 = uic.t0;
                    try {
                        i16 = Utilities.z(hncVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        if4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = df4.H(i17).H.get(Utilities.z(hncVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        if4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = hncVar.g;
                    if (df4.H(i17).U(df4.s(null, document))) {
                        File A2 = df4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, ez6.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        df4.H(i17);
                        absolutePath2 = df4.L(document, null, false, true).getAbsolutePath();
                    }
                    ym ymVar3 = new ym(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    ri8Var2.b = ymVar3;
                    ymVar2 = ymVar3;
                }
                ri8Var2.c = ymVar2.d[4];
                float f2 = ri8Var2.h;
                if (f2 != 0.0f) {
                    ri8Var2.e(k97Var4, f2, ri8Var2.r);
                    ri8Var2.h = 0.0f;
                }
                ul.e3(new Runnable() { // from class: ync
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        ri8 ri8Var22 = ri8Var2;
                        switch (b4) {
                            case 0:
                                ri8Var22.a = true;
                                ri8Var22.e = null;
                                if (ri8Var22.b != null) {
                                    ri8Var22.s = true;
                                    PhotoViewer photoViewer = ri8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ri8Var22.a = true;
                                ri8Var22.e = null;
                                if (ri8Var22.b != null) {
                                    ri8Var22.s = true;
                                    PhotoViewer photoViewer2 = ri8Var22.N.a;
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
                frc frcVar = (frc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                unc uncVar = frcVar.f;
                int i18 = frcVar.b;
                frc.g = System.currentTimeMillis();
                if (tLObject4 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject4;
                    qh7.s1(i18).k4(tL_stories_storyViews.users, false);
                    if (!frcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        frcVar.d = 0;
                        frcVar.e = false;
                        return;
                    }
                    yt7.f(i18).k(yt7.A5, new Object[0]);
                }
                frcVar.d = 0;
                if (frcVar.e) {
                    ul.r(uncVar);
                    ul.f3(uncVar, 10000L);
                    return;
                }
                return;
            case 21:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 22:
                sub subVar = (sub) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                subVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    eg6.i("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                lrc lrcVar = new lrc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                lrcVar.d = eGLSurface;
                lrcVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                lrcVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    ql4.i("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    ql4.i("eglChooseConfig returned null");
                    return;
                }
                lrcVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = lrcVar.c;
                EGLConfig eGLConfig2 = lrcVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    ql4.i("Invalid sharedContext");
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
                lrcVar.a = eglCreateContext;
                subVar.r = lrcVar;
                return;
            case 23:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.d, (String) this.c);
                return;
            case 24:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((qe2) this.c, (NativeInstance) this.d);
                return;
            case 25:
                jxc jxcVar = (jxc) this.b;
                sy5 sy5Var = (sy5) this.c;
                sy5 sy5Var2 = (sy5) this.d;
                jxcVar.run();
                sy5Var.N(sy5Var2);
                return;
            case 26:
                hkc hkcVar = (hkc) this.b;
                dq7[] dq7VarArr = (dq7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (hkcVar == null) {
                    dq7 dq7Var = dq7VarArr[0];
                    if (dq7Var != null) {
                        dq7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(gw1.ga(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 27:
                dq7[] dq7VarArr2 = (dq7[]) this.b;
                dq7VarArr2[0].setOnDismissListener(new vf((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                dq7VarArr2[0].dismiss();
                return;
            case 28:
                hkc hkcVar2 = (hkc) this.b;
                dq7[] dq7VarArr3 = (dq7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (hkcVar2 == null) {
                    dq7 dq7Var2 = dq7VarArr3[0];
                    if (dq7Var2 != null) {
                        dq7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(gw1.ga(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            default:
                ((fkc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
        }
    }

    public /* synthetic */ oyb(Object obj, TLRPC.TL_error tL_error, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tL_error;
        this.c = obj2;
    }
}
