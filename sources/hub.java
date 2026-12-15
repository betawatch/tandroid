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
import android.os.Bundle;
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
import org.telegram.tgnet.tl.TL_account;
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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hub(VoIPService voIPService, TLRPC.TL_error tL_error, String str) {
        this.a = (byte) 26;
        this.b = voIPService;
        this.d = tL_error;
        this.c = str;
    }

    @Override // java.lang.Runnable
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
        byte b = 8;
        int i3 = 2;
        char c = 2;
        vv1 vv1Var = null;
        vv1Var = null;
        vv1Var = null;
        final byte b2 = 1;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                ((iub) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 1:
                dyb dybVar = (dyb) this.b;
                TLObject tLObject = (TLObject) this.c;
                dyb dybVar2 = (dyb) this.d;
                if (!(tLObject instanceof TLRPC.TL_wallPaper)) {
                    dybVar.r();
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                dybVar.h0 = xf4.s(null, tL_wallPaper.document);
                sv7.f(dybVar.F).a(dybVar, sv7.a2);
                sv7.f(dybVar.F).a(dybVar, sv7.b2);
                xf4.H(dybVar2.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                return;
            case 2:
                ((h1c) this.b).d0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 3:
                h1c h1cVar = (h1c) this.b;
                String str = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                h1cVar.y = 0;
                String str2 = h1cVar.E;
                if (str2 == null || !str2.equals(str)) {
                    return;
                }
                if (tL_error == null || !("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                    h1cVar.g0(eyb.q6, ii6.a0("SetUrlAvailable", null, 2131745142, str));
                    return;
                } else {
                    h1cVar.g0(eyb.j7, ii6.M0(2131745140, null));
                    return;
                }
            case 4:
                f fVar = (f) this.b;
                dyb dybVar3 = (dyb) this.c;
                dybVar3.f = !dybVar3.b((File) this.d, dybVar3.c);
                bm.f3(new apb(fVar, dybVar3, b));
                return;
            case 5:
                h3c h3cVar = (h3c) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = h3cVar.d;
                if (tLObject2 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject2).timezones);
                    SerializedData serializedData = new SerializedData(tLObject2.getObjectSize());
                    tLObject2.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    sv7.f(h3cVar.a).k(sv7.u3, new Object[0]);
                }
                h3cVar.c = true;
                h3cVar.b = false;
                return;
            case 6:
                u3c u3cVar = (u3c) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                bb7 bb7Var = u3cVar.H;
                int i4 = todoItem.id;
                if (bb7Var != null && (message = bb7Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    bb7.B0(message);
                    vv1Var = new vv1();
                    vv1Var.a = bb7Var;
                    vv1Var.b = -1;
                    vv1Var.c = -1;
                    vv1Var.g = true;
                    vv1Var.d = i4;
                    vv1Var.f();
                }
                gw1Var.dc(bb7Var, vv1Var);
                u3cVar.b(false);
                return;
            case 7:
                l7c l7cVar = (l7c) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = l7cVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = l7cVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                l7cVar.d.f();
                if (l7cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    l7cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new wjb(l7cVar, b));
                    l7cVar.E.setDuration(100L);
                    l7cVar.E.start();
                } else {
                    l7cVar.F = 1.0f;
                }
                bm.r(l7cVar.J);
                if (l7cVar.G.getVisibility() == 0) {
                    l7cVar.G.animate().alpha(0.0f).setListener(new h7c(l7cVar, c)).start();
                    return;
                }
                return;
            case 8:
                bac bacVar = (bac) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                bacVar.s.d(arrayList5, bacVar.a);
                runnable.run();
                return;
            case 9:
                x9c x9cVar = (x9c) this.b;
                String str3 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                ArrayList arrayList6 = x9cVar.g0;
                if (str3.equals(x9cVar.e0)) {
                    int i5 = x9cVar.n0;
                    x9cVar.s0 = false;
                    x9cVar.o0 = false;
                    if (tLObject3 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) x9cVar.w0).currentAccount;
                            bb7 bb7Var2 = new bb7(i, message2, false, false);
                            bb7Var2.O5(str3, true);
                            arrayList6.add(bb7Var2);
                        }
                        x9cVar.N();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        x9cVar.p0 = z;
                    } else {
                        x9cVar.p0 = false;
                    }
                    if (x9cVar.n0 == 0) {
                        x9cVar.q0.e(x9cVar.o0, true);
                    }
                    x9cVar.r0.b(i5);
                    return;
                }
                return;
            case 10:
                jfc jfcVar = (jfc) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                hfc hfcVar = (hfc) this.d;
                storyItem.detectedLng = "und";
                jfcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                jfcVar.K.remove(hfcVar);
                return;
            case 11:
                lgc lgcVar = (lgc) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                SparseArray sparseArray = lgcVar.f;
                ArrayList arrayList7 = lgcVar.e;
                ArrayList arrayList8 = lgcVar.n;
                SparseArray sparseArray2 = lgcVar.d;
                lgcVar.r = false;
                if (tL_error2 != null || !(tLObject4 instanceof TLRPC.TL_messages_featuredStickers)) {
                    lgcVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject4).sets;
                if (arrayList9.size() < 40) {
                    lgcVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = lgcVar.x;
                    lgcVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(lgcVar.x, stickerSetCovered);
                        int i9 = lgcVar.x;
                        lgcVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(lgcVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / lgcVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(lgcVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = lgcVar.w * i2;
                            int i14 = lgcVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                lgcVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                lgcVar.f();
                return;
            case 12:
                kmc kmcVar = (kmc) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                q4a q4aVar = kmcVar.f;
                if (kmcVar.n) {
                    kmcVar.h = null;
                    kmcVar.d = arrayList10;
                    kmcVar.e = arrayList11;
                    q4aVar.f(arrayList10, null);
                    if (kmcVar.n && !q4aVar.e()) {
                        kmcVar.w.f.e(false, true);
                    }
                    kmcVar.f();
                    return;
                }
                return;
            case 13:
                oe6 oe6Var = (oe6) this.b;
                nka nkaVar = (nka) this.c;
                try {
                    try {
                        nkaVar.n(((ky) this.d).apply(pye.a(oe6Var)));
                        return;
                    } catch (Throwable th) {
                        nkaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    nkaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    nkaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    nkaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    nkaVar.m(e);
                    return;
                }
            case 14:
                nka nkaVar2 = (nka) this.b;
                oo6 oo6Var = (oo6) this.c;
                nja njaVar = (nja) this.d;
                try {
                    if (nkaVar2.a instanceof i2) {
                        return;
                    }
                    oo6Var.run();
                    nkaVar2.l(njaVar);
                    return;
                } catch (Throwable th2) {
                    nkaVar2.m(th2);
                    return;
                }
            case 15:
                int[] iArr = (int[]) this.b;
                zmc[] zmcVarArr = (zmc[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == zmcVarArr.length) {
                    runnable2.run();
                    return;
                }
                return;
            case 16:
                ((VideoAds) this.b).lambda$show$3((e41) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 17:
                ((VideoAds) this.b).lambda$show$5((e41) this.c, (boolean[]) this.d);
                return;
            case 18:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 19:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 20:
                sgc sgcVar = (sgc) this.b;
                is4 is4Var = (is4) this.c;
                rc3 rc3Var = (rc3) this.d;
                hqc hqcVar = (hqc) sgcVar.c;
                String str4 = pmc.a;
                r94 r94Var = ((m94) hqcVar).a;
                r94Var.S = is4Var;
                zc3 zc3Var = r94Var.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1017, new vc3(U, (Object) is4Var, (Object) rc3Var, (byte) 19));
                return;
            case 21:
                final rk8 rk8Var = (rk8) this.b;
                Uri uri = (Uri) this.c;
                bb7 bb7Var3 = (bb7) this.d;
                rk8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = xf4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (xf4.H(intValue).U(xf4.s(null, tL_document))) {
                        File A = xf4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, e37.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        xf4.H(intValue);
                        absolutePath = xf4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    fnVar = new fn(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    rk8Var.b = fnVar;
                } else {
                    fnVar = new fn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    rk8Var.b = fnVar;
                }
                rk8Var.c = fnVar.d[4];
                float f = rk8Var.h;
                if (f != 0.0f) {
                    rk8Var.e(bb7Var3, f, rk8Var.r);
                    rk8Var.h = 0.0f;
                }
                final byte b3 = false ? (byte) 1 : (byte) 0;
                bm.f3(new Runnable() { // from class: lqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        rk8 rk8Var2 = rk8Var;
                        switch (b4) {
                            case 0:
                                rk8Var2.a = true;
                                rk8Var2.e = null;
                                if (rk8Var2.b != null) {
                                    rk8Var2.s = true;
                                    PhotoViewer photoViewer = rk8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                rk8Var2.a = true;
                                rk8Var2.e = null;
                                if (rk8Var2.b != null) {
                                    rk8Var2.s = true;
                                    PhotoViewer photoViewer2 = rk8Var2.N.a;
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
            case 22:
                final rk8 rk8Var2 = (rk8) this.b;
                upc upcVar = (upc) this.c;
                bb7 bb7Var4 = (bb7) this.d;
                rk8Var2.getClass();
                if (upcVar.b()) {
                    fnVar2 = new fn(new File(upcVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    rk8Var2.b = fnVar2;
                } else {
                    int i16 = glc.t0;
                    try {
                        i16 = Utilities.z(upcVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        cg4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = xf4.H(i17).H.get(Utilities.z(upcVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        cg4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = upcVar.g;
                    if (xf4.H(i17).U(xf4.s(null, document))) {
                        File A2 = xf4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, e37.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        xf4.H(i17);
                        absolutePath2 = xf4.L(document, null, false, true).getAbsolutePath();
                    }
                    fnVar2 = new fn(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    rk8Var2.b = fnVar2;
                }
                rk8Var2.c = fnVar2.d[4];
                float f2 = rk8Var2.h;
                if (f2 != 0.0f) {
                    rk8Var2.e(bb7Var4, f2, rk8Var2.r);
                    rk8Var2.h = 0.0f;
                }
                bm.f3(new Runnable() { // from class: lqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        rk8 rk8Var22 = rk8Var2;
                        switch (b4) {
                            case 0:
                                rk8Var22.a = true;
                                rk8Var22.e = null;
                                if (rk8Var22.b != null) {
                                    rk8Var22.s = true;
                                    PhotoViewer photoViewer = rk8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                rk8Var22.a = true;
                                rk8Var22.e = null;
                                if (rk8Var22.b != null) {
                                    rk8Var22.s = true;
                                    PhotoViewer photoViewer2 = rk8Var22.N.a;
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
            case 23:
                rtc rtcVar = (rtc) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                toc tocVar = rtcVar.f;
                int i18 = rtcVar.b;
                rtc.g = System.currentTimeMillis();
                if (tLObject5 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject5;
                    mj7.s1(i18).k4(tL_stories_storyViews.users, false);
                    if (!rtcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        rtcVar.d = 0;
                        rtcVar.e = false;
                        return;
                    }
                    sv7.f(i18).k(sv7.A5, new Object[0]);
                }
                rtcVar.d = 0;
                if (rtcVar.e) {
                    bm.r(tocVar);
                    bm.g3(tocVar, 10000L);
                    return;
                }
                return;
            case 24:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 25:
                gxb gxbVar = (gxb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                gxbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    hi6.j("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                xtc xtcVar = new xtc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                xtcVar.d = eGLSurface;
                xtcVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                xtcVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    lm4.j("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    lm4.j("eglChooseConfig returned null");
                    return;
                }
                xtcVar.b = eGLConfig;
                int i19 = 0;
                while (true) {
                    if (i19 < iArr2.length - 1) {
                        if (iArr2[i19] == 12352) {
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
                }
                i3 = 1;
                Logging.d("VoIPEglBase", "Using OpenGL ES version " + i3);
                EGLDisplay eGLDisplay = xtcVar.c;
                EGLConfig eGLConfig2 = xtcVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    lm4.j("Invalid sharedContext");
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
                xtcVar.a = eglCreateContext;
                gxbVar.r = xtcVar;
                return;
            case 26:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.d, (String) this.c);
                return;
            case 27:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((ze2) this.c, (NativeInstance) this.d);
                return;
            case 28:
                xzc xzcVar = (xzc) this.b;
                t06 t06Var = (t06) this.c;
                t06 t06Var2 = (t06) this.d;
                xzcVar.run();
                t06Var.N(t06Var2);
                return;
            default:
                umc umcVar = (umc) this.b;
                yr7[] yr7VarArr = (yr7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (umcVar == null) {
                    yr7 yr7Var = yr7VarArr[0];
                    if (yr7Var != null) {
                        yr7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(gw1.da(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ hub(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
