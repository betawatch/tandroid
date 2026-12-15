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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class fub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fub(VoIPService voIPService, TLRPC.TL_error tL_error, String str) {
        this.a = (byte) 26;
        this.b = voIPService;
        this.d = tL_error;
        this.c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ed, code lost:
    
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
        vv1 vv1Var = null;
        vv1Var = null;
        vv1Var = null;
        final byte b = 1;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                ((gub) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 1:
                byb bybVar = (byb) this.b;
                TLObject tLObject = (TLObject) this.c;
                byb bybVar2 = (byb) this.d;
                if (!(tLObject instanceof TLRPC.TL_wallPaper)) {
                    bybVar.r();
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                bybVar.h0 = wf4.s(null, tL_wallPaper.document);
                rv7.f(bybVar.F).a(bybVar, rv7.a2);
                rv7.f(bybVar.F).a(bybVar, rv7.b2);
                wf4.H(bybVar2.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                return;
            case 2:
                ((f1c) this.b).d0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 3:
                f1c f1cVar = (f1c) this.b;
                String str = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                f1cVar.y = 0;
                String str2 = f1cVar.E;
                if (str2 == null || !str2.equals(str)) {
                    return;
                }
                if (tL_error == null || !("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                    f1cVar.g0(cyb.q6, hi6.a0("SetUrlAvailable", null, 2131745142, str));
                    return;
                } else {
                    f1cVar.g0(cyb.j7, hi6.M0(2131745140, null));
                    return;
                }
            case 4:
                f fVar = (f) this.b;
                byb bybVar3 = (byb) this.c;
                bybVar3.f = !bybVar3.b((File) this.d, bybVar3.c);
                bm.f3(new gsb((Object) fVar, (Object) bybVar3, (byte) 7));
                return;
            case 5:
                f3c f3cVar = (f3c) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = f3cVar.d;
                if (tLObject2 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject2).timezones);
                    SerializedData serializedData = new SerializedData(tLObject2.getObjectSize());
                    tLObject2.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    rv7.f(f3cVar.a).k(rv7.u3, new Object[0]);
                }
                f3cVar.c = true;
                f3cVar.b = false;
                return;
            case 6:
                s3c s3cVar = (s3c) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                ab7 ab7Var = s3cVar.H;
                int i4 = todoItem.id;
                if (ab7Var != null && (message = ab7Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    ab7.B0(message);
                    vv1Var = new vv1();
                    vv1Var.a = ab7Var;
                    vv1Var.b = -1;
                    vv1Var.c = -1;
                    vv1Var.g = true;
                    vv1Var.d = i4;
                    vv1Var.f();
                }
                gw1Var.dc(ab7Var, vv1Var);
                s3cVar.b(false);
                return;
            case 7:
                j7c j7cVar = (j7c) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = j7cVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = j7cVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                j7cVar.d.f();
                if (j7cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    j7cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new tjb(j7cVar, (byte) 8));
                    j7cVar.E.setDuration(100L);
                    j7cVar.E.start();
                } else {
                    j7cVar.F = 1.0f;
                }
                bm.r(j7cVar.J);
                if (j7cVar.G.getVisibility() == 0) {
                    j7cVar.G.animate().alpha(0.0f).setListener(new f7c(j7cVar, c)).start();
                    return;
                }
                return;
            case 8:
                z9c z9cVar = (z9c) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                z9cVar.s.d(arrayList5, z9cVar.a);
                runnable.run();
                return;
            case 9:
                v9c v9cVar = (v9c) this.b;
                String str3 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                ArrayList arrayList6 = v9cVar.g0;
                if (str3.equals(v9cVar.e0)) {
                    int i5 = v9cVar.n0;
                    v9cVar.s0 = false;
                    v9cVar.o0 = false;
                    if (tLObject3 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) v9cVar.w0).currentAccount;
                            ab7 ab7Var2 = new ab7(i, message2, false, false);
                            ab7Var2.O5(str3, true);
                            arrayList6.add(ab7Var2);
                        }
                        v9cVar.N();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        v9cVar.p0 = z;
                    } else {
                        v9cVar.p0 = false;
                    }
                    if (v9cVar.n0 == 0) {
                        v9cVar.q0.e(v9cVar.o0, true);
                    }
                    v9cVar.r0.b(i5);
                    return;
                }
                return;
            case 10:
                hfc hfcVar = (hfc) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                ffc ffcVar = (ffc) this.d;
                storyItem.detectedLng = "und";
                hfcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                hfcVar.K.remove(ffcVar);
                return;
            case 11:
                jgc jgcVar = (jgc) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                SparseArray sparseArray = jgcVar.f;
                ArrayList arrayList7 = jgcVar.e;
                ArrayList arrayList8 = jgcVar.n;
                SparseArray sparseArray2 = jgcVar.d;
                jgcVar.r = false;
                if (tL_error2 != null || !(tLObject4 instanceof TLRPC.TL_messages_featuredStickers)) {
                    jgcVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject4).sets;
                if (arrayList9.size() < 40) {
                    jgcVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = jgcVar.x;
                    jgcVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(jgcVar.x, stickerSetCovered);
                        int i9 = jgcVar.x;
                        jgcVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(jgcVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / jgcVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(jgcVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = jgcVar.w * i2;
                            int i14 = jgcVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                jgcVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                jgcVar.f();
                return;
            case 12:
                imc imcVar = (imc) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                p4a p4aVar = imcVar.f;
                if (imcVar.n) {
                    imcVar.h = null;
                    imcVar.d = arrayList10;
                    imcVar.e = arrayList11;
                    p4aVar.f(arrayList10, null);
                    if (imcVar.n && !p4aVar.e()) {
                        imcVar.w.f.e(false, true);
                    }
                    imcVar.f();
                    return;
                }
                return;
            case 13:
                ne6 ne6Var = (ne6) this.b;
                mka mkaVar = (mka) this.c;
                try {
                    try {
                        mkaVar.n(((ky) this.d).apply(nye.a(ne6Var)));
                        return;
                    } catch (Throwable th) {
                        mkaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    mkaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    mkaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    mkaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    mkaVar.m(e);
                    return;
                }
            case 14:
                mka mkaVar2 = (mka) this.b;
                no6 no6Var = (no6) this.c;
                mja mjaVar = (mja) this.d;
                try {
                    if (mkaVar2.a instanceof i2) {
                        return;
                    }
                    no6Var.run();
                    mkaVar2.l(mjaVar);
                    return;
                } catch (Throwable th2) {
                    mkaVar2.m(th2);
                    return;
                }
            case 15:
                int[] iArr = (int[]) this.b;
                xmc[] xmcVarArr = (xmc[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == xmcVarArr.length) {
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
                qgc qgcVar = (qgc) this.b;
                hs4 hs4Var = (hs4) this.c;
                rc3 rc3Var = (rc3) this.d;
                fqc fqcVar = (fqc) qgcVar.c;
                String str4 = nmc.a;
                q94 q94Var = ((l94) fqcVar).a;
                q94Var.S = hs4Var;
                zc3 zc3Var = q94Var.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1017, new vc3(U, (Object) hs4Var, (Object) rc3Var, (byte) 19));
                return;
            case 21:
                final qk8 qk8Var = (qk8) this.b;
                Uri uri = (Uri) this.c;
                ab7 ab7Var3 = (ab7) this.d;
                qk8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = wf4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (wf4.H(intValue).U(wf4.s(null, tL_document))) {
                        File A = wf4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, d37.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        wf4.H(intValue);
                        absolutePath = wf4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    fnVar = new fn(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    qk8Var.b = fnVar;
                } else {
                    fnVar = new fn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    qk8Var.b = fnVar;
                }
                qk8Var.c = fnVar.d[4];
                float f = qk8Var.h;
                if (f != 0.0f) {
                    qk8Var.e(ab7Var3, f, qk8Var.r);
                    qk8Var.h = 0.0f;
                }
                final byte b2 = false ? (byte) 1 : (byte) 0;
                bm.f3(new Runnable() { // from class: jqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        qk8 qk8Var2 = qk8Var;
                        switch (b3) {
                            case 0:
                                qk8Var2.a = true;
                                qk8Var2.e = null;
                                if (qk8Var2.b != null) {
                                    qk8Var2.s = true;
                                    PhotoViewer photoViewer = qk8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                qk8Var2.a = true;
                                qk8Var2.e = null;
                                if (qk8Var2.b != null) {
                                    qk8Var2.s = true;
                                    PhotoViewer photoViewer2 = qk8Var2.N.a;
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
                final qk8 qk8Var2 = (qk8) this.b;
                spc spcVar = (spc) this.c;
                ab7 ab7Var4 = (ab7) this.d;
                qk8Var2.getClass();
                if (spcVar.b()) {
                    fnVar2 = new fn(new File(spcVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    qk8Var2.b = fnVar2;
                } else {
                    int i16 = dlc.t0;
                    try {
                        i16 = Utilities.z(spcVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        bg4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = wf4.H(i17).H.get(Utilities.z(spcVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        bg4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = spcVar.g;
                    if (wf4.H(i17).U(wf4.s(null, document))) {
                        File A2 = wf4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, d37.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        wf4.H(i17);
                        absolutePath2 = wf4.L(document, null, false, true).getAbsolutePath();
                    }
                    fn fnVar3 = new fn(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    qk8Var2.b = fnVar3;
                    fnVar2 = fnVar3;
                }
                qk8Var2.c = fnVar2.d[4];
                float f2 = qk8Var2.h;
                if (f2 != 0.0f) {
                    qk8Var2.e(ab7Var4, f2, qk8Var2.r);
                    qk8Var2.h = 0.0f;
                }
                bm.f3(new Runnable() { // from class: jqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        qk8 qk8Var22 = qk8Var2;
                        switch (b3) {
                            case 0:
                                qk8Var22.a = true;
                                qk8Var22.e = null;
                                if (qk8Var22.b != null) {
                                    qk8Var22.s = true;
                                    PhotoViewer photoViewer = qk8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                qk8Var22.a = true;
                                qk8Var22.e = null;
                                if (qk8Var22.b != null) {
                                    qk8Var22.s = true;
                                    PhotoViewer photoViewer2 = qk8Var22.N.a;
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
                ptc ptcVar = (ptc) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                roc rocVar = ptcVar.f;
                int i18 = ptcVar.b;
                ptc.g = System.currentTimeMillis();
                if (tLObject5 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject5;
                    lj7.s1(i18).k4(tL_stories_storyViews.users, false);
                    if (!ptcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        ptcVar.d = 0;
                        ptcVar.e = false;
                        return;
                    }
                    rv7.f(i18).k(rv7.A5, new Object[0]);
                }
                ptcVar.d = 0;
                if (ptcVar.e) {
                    bm.r(rocVar);
                    bm.g3(rocVar, 10000L);
                    return;
                }
                return;
            case 24:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 25:
                exb exbVar = (exb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                exbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    gi6.j("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                vtc vtcVar = new vtc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                vtcVar.d = eGLSurface;
                vtcVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                vtcVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    km4.j("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    km4.j("eglChooseConfig returned null");
                    return;
                }
                vtcVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = vtcVar.c;
                EGLConfig eGLConfig2 = vtcVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    km4.j("Invalid sharedContext");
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
                vtcVar.a = eglCreateContext;
                exbVar.r = vtcVar;
                return;
            case 26:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.d, (String) this.c);
                return;
            case 27:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((ze2) this.c, (NativeInstance) this.d);
                return;
            case 28:
                vzc vzcVar = (vzc) this.b;
                s06 s06Var = (s06) this.c;
                s06 s06Var2 = (s06) this.d;
                vzcVar.run();
                s06Var.N(s06Var2);
                return;
            default:
                smc smcVar = (smc) this.b;
                xr7[] xr7VarArr = (xr7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (smcVar == null) {
                    xr7 xr7Var = xr7VarArr[0];
                    if (xr7Var != null) {
                        xr7Var.dismiss();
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

    public /* synthetic */ fub(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
