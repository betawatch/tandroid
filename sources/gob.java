// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import android.util.SparseArray;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_updateTheme;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gob(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        TLRPC.Message message;
        int i;
        int i2;
        lx1 lx1Var = null;
        byte b = 1;
        r6 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                hob hobVar = (hob) this.b;
                fob fobVar = (fob) this.c;
                se seVar = (se) this.d;
                ArrayList arrayList = hobVar.i;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qh7 qh7Var = (qh7) arrayList.get(i3);
                    if (qh7Var != null && (storyItem = qh7Var.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = fobVar.media;
                        TLRPC.Document document = messageMedia2.document;
                        if (document != null) {
                            TLRPC.Document document2 = messageMedia.document;
                            if (document2 == null) {
                                continue;
                            } else if (document2.id == document.id) {
                                seVar.a((fob) storyItem);
                                break;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            seVar.a((fob) storyItem);
                            break;
                        }
                    }
                }
                seVar.a(null);
                break;
            case 1:
                rqb rqbVar = (rqb) this.b;
                dt3 dt3Var = (dt3) this.c;
                long[] jArr = (long[]) this.d;
                if (rqbVar.E != null && rqbVar.J != null) {
                    if (DictationAsr.O(dt3Var)) {
                        DictationAsr.h0(jArr);
                        rqbVar.E.w(jArr[0], jArr[1], true);
                        break;
                    } else if (DictationAsr.N(dt3Var)) {
                        rqbVar.v();
                        break;
                    }
                }
                break;
            case 2:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                bab babVar = (bab) this.d;
                for (int i4 = 0; i4 < strArr.length; i4++) {
                    String str = strArr[i4];
                    if (str != null) {
                        AnimatedFileNative.d(str, iArr[i4], 0L);
                    }
                }
                cn.g3(babVar);
                break;
            case 3:
                String str2 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                bab babVar2 = (bab) this.d;
                AnimatedFileNative.d(str2, iArr2[0], 0L);
                cn.g3(babVar2);
                break;
            case 4:
                ssb ssbVar = (ssb) this.b;
                TLObject tLObject = (TLObject) this.c;
                cq7 cq7Var = (cq7) this.d;
                ysb ysbVar = ssbVar.d0;
                ssbVar.w.setLoading(false);
                if (tLObject != null) {
                    int i5 = ysb.W1;
                    ArrayList E0 = ysbVar.E0();
                    for (int i6 = 0; i6 < E0.size(); i6++) {
                        TLRPC.User user = (TLRPC.User) E0.get(i6);
                        if (user != null && (contains = ssbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i7 = user.flags2;
                            user.flags2 = contains ? i7 | 4 : i7 & (-5);
                            cq7Var.o4(user, false, false);
                        }
                    }
                }
                ysbVar.B0();
                if (ysbVar.S1) {
                    ysbVar.C0(new wsb(1, ysbVar.a, (ArrayList) null), new xl8(ysbVar, b), false);
                    break;
                } else {
                    ysbVar.B0();
                    ysbVar.k1.E(0);
                    break;
                }
                break;
            case 5:
                uub uubVar = (uub) this.b;
                ((crb) this.c).O0 = (File) this.d;
                qtb qtbVar = uubVar.h1;
                if (qtbVar != null) {
                    qtbVar.b.j3.O(false);
                    break;
                }
                break;
            case 6:
                uub uubVar2 = (uub) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), uubVar2.F0.getMatrix(), true);
                        bitmap.recycle();
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                        if (createScaledBitmap != null) {
                            if (createScaledBitmap != createBitmap) {
                                createBitmap.recycle();
                            }
                            Utilities.blurBitmap(createScaledBitmap, 7);
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(a.h(), "cthumb.jpg"));
                            createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            createScaledBitmap.recycle();
                            fileOutputStream.close();
                        }
                    } catch (Throwable unused) {
                    }
                }
                cn.g3(runnable);
                break;
            case 7:
                evb evbVar = (evb) this.b;
                nob nobVar = (nob) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                nvb nvbVar = evbVar.d;
                nvbVar.r0.D(nvbVar.h, nobVar.d, arrayList2);
                break;
            case 8:
                ((MediaBrowserService.Result) ((gs6) this.c).b).sendResult(((f3c) this.b).d((String) this.d));
                break;
            case 9:
                ((e3c) this.b).q((String) this.c, (Bundle) this.d);
                break;
            case 10:
                c7c c7cVar = (c7c) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                c7c c7cVar2 = (c7c) this.d;
                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                    c7cVar.k0 = mk4.t(null, tL_wallPaper.document);
                    v28.f(c7cVar.I).a(c7cVar, v28.a2);
                    v28.f(c7cVar.I).a(c7cVar, v28.b2);
                    mk4.I(c7cVar2.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                } else {
                    c7cVar.r();
                    break;
                }
            case 11:
                ((hac) this.b).j0((TLRPC.TL_error) this.c, (TLMethod_account_updateTheme) this.d);
                break;
            case 12:
                hac hacVar = (hac) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                hacVar.y = 0;
                String str4 = hacVar.H;
                if (str4 != null && str4.equals(str3)) {
                    if (tL_error == null || (!"THEME_SLUG_INVALID".equals(tL_error.text) && !"THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                        hacVar.m0(d7c.q6, uo6.a0("SetUrlAvailable", null, 2131745064, str3));
                        break;
                    } else {
                        hacVar.m0(d7c.j7, uo6.M0(2131745062, null));
                        break;
                    }
                }
                break;
            case 13:
                f fVar = (f) this.b;
                c7c c7cVar3 = (c7c) this.c;
                c7cVar3.f = !c7cVar3.b((File) this.d, c7cVar3.c);
                cn.g3(new epb(fVar, c7cVar3, (byte) 29));
                break;
            case 14:
                mcc mccVar = (mcc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList3 = mccVar.d;
                if (tLObject3 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.TL_help_timezonesList) tLObject3).timezones);
                    SerializedData serializedData = new SerializedData(tLObject3.getObjectSize());
                    tLObject3.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    v28.f(mccVar.a).k(v28.x3, new Object[0]);
                }
                mccVar.c = true;
                mccVar.b = false;
                break;
            case 15:
                adc adcVar = (adc) this.b;
                wx1 wx1Var = (wx1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                qh7 qh7Var2 = adcVar.K;
                int i8 = todoItem.id;
                if (qh7Var2 != null && (message = qh7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    qh7.E0(message);
                    lx1Var = new lx1();
                    lx1Var.a = qh7Var2;
                    lx1Var.b = -1;
                    lx1Var.c = -1;
                    lx1Var.g = true;
                    lx1Var.d = i8;
                    lx1Var.f();
                }
                wx1Var.qc(qh7Var2, lx1Var);
                adcVar.b(false);
                break;
            case 16:
                qgc qgcVar = (qgc) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList5 = qgcVar.h;
                arrayList5.clear();
                ArrayList arrayList6 = qgcVar.f;
                arrayList6.clear();
                arrayList5.addAll(arrayList4);
                arrayList6.addAll(tL_messages_inactiveChats.chats);
                qgcVar.d.f();
                byte b2 = 2;
                if (qgcVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    qgcVar.H = ofFloat;
                    ofFloat.addUpdateListener(new grb(qgcVar, (byte) 11));
                    qgcVar.H.setDuration(100L);
                    qgcVar.H.start();
                } else {
                    qgcVar.I = 1.0f;
                }
                cn.r(qgcVar.M);
                if (qgcVar.J.getVisibility() == 0) {
                    qgcVar.J.animate().alpha(0.0f).setListener(new mgc(qgcVar, b2)).start();
                    break;
                }
                break;
            case 17:
                gjc gjcVar = (gjc) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                gjcVar.s.e(arrayList7, gjcVar.a);
                runnable2.run();
                break;
            case 18:
                cjc cjcVar = (cjc) this.b;
                String str5 = (String) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ArrayList arrayList8 = cjcVar.j0;
                if (str5.equals(cjcVar.h0)) {
                    int i9 = cjcVar.q0;
                    cjcVar.v0 = false;
                    cjcVar.r0 = false;
                    if (tLObject4 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                        for (int i10 = 0; i10 < messages_messages.messages.size(); i10++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i10);
                            i = ((e) cjcVar.z0).currentAccount;
                            qh7 qh7Var3 = new qh7(i, message2, false, false);
                            qh7Var3.Y5(str5, true);
                            arrayList8.add(qh7Var3);
                        }
                        cjcVar.N();
                        if (arrayList8.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        cjcVar.s0 = z;
                    } else {
                        cjcVar.s0 = false;
                    }
                    if (cjcVar.q0 == 0) {
                        cjcVar.t0.e(cjcVar.r0, true);
                    }
                    cjcVar.u0.b(i9);
                    break;
                }
                break;
            case 19:
                umc umcVar = (umc) this.b;
                v06 v06Var = (v06) this.c;
                ve4 ve4Var = (ve4) this.d;
                m3a m3aVar = umcVar.e;
                zp9 g = v06Var.g();
                ma7 ma7Var = umcVar.d;
                String str6 = (String) ma7Var.c;
                String str7 = (String) ma7Var.d;
                ug3 ug3Var = (ug3) m3aVar.b;
                we4 we4Var = ug3Var.o;
                l8f.a(we4Var, g, str6, str7);
                r29 r29Var = ug3Var.h;
                we4Var.q = ve4Var;
                r29Var.E(we4Var.a(), ve4Var);
                break;
            case 20:
                yoc yocVar = (yoc) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                woc wocVar = (woc) this.d;
                storyItem2.detectedLng = "und";
                yocVar.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                yocVar.N.remove(wocVar);
                break;
            case 21:
                zpc zpcVar = (zpc) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                SparseArray sparseArray = zpcVar.f;
                ArrayList arrayList9 = zpcVar.e;
                ArrayList arrayList10 = zpcVar.n;
                SparseArray sparseArray2 = zpcVar.d;
                zpcVar.r = false;
                if (tL_error2 != null || !(tLObject5 instanceof TLRPC.TL_messages_featuredStickers)) {
                    zpcVar.s = true;
                    break;
                } else {
                    ArrayList<TLRPC.StickerSetCovered> arrayList11 = ((TLRPC.TL_messages_featuredStickers) tLObject5).sets;
                    if (arrayList11.size() < 40) {
                        zpcVar.s = true;
                    }
                    if (!arrayList11.isEmpty()) {
                        if (arrayList10.isEmpty()) {
                            int i11 = zpcVar.x;
                            zpcVar.x = i11 + 1;
                            sparseArray2.put(i11, -1);
                        }
                        arrayList10.addAll(arrayList11);
                        int size = arrayList9.size();
                        for (int i12 = 0; i12 < arrayList11.size(); i12++) {
                            TLRPC.StickerSetCovered stickerSetCovered = arrayList11.get(i12);
                            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                                arrayList9.add(stickerSetCovered);
                                sparseArray.put(zpcVar.x, stickerSetCovered);
                                int i13 = zpcVar.x;
                                zpcVar.x = i13 + 1;
                                int i14 = size + 1;
                                sparseArray2.put(i13, Integer.valueOf(size));
                                if (stickerSetCovered.covers.isEmpty()) {
                                    sparseArray2.put(zpcVar.x, stickerSetCovered.cover);
                                    i2 = 1;
                                } else {
                                    i2 = (int) Math.ceil(stickerSetCovered.covers.size() / zpcVar.w);
                                    for (int i15 = 0; i15 < stickerSetCovered.covers.size(); i15++) {
                                        sparseArray2.put(zpcVar.x + i15, stickerSetCovered.covers.get(i15));
                                    }
                                }
                                int i16 = 0;
                                while (true) {
                                    int i17 = zpcVar.w * i2;
                                    int i18 = zpcVar.x;
                                    if (i16 < i17) {
                                        sparseArray.put(i18 + i16, stickerSetCovered);
                                        i16++;
                                    } else {
                                        zpcVar.x = i17 + i18;
                                        size = i14;
                                    }
                                }
                            }
                        }
                        zpcVar.f();
                        break;
                    }
                }
                break;
            case 22:
                nwc nwcVar = (nwc) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                wca wcaVar = nwcVar.f;
                if (nwcVar.n) {
                    nwcVar.h = null;
                    nwcVar.d = arrayList12;
                    nwcVar.e = arrayList13;
                    wcaVar.f(arrayList12, null);
                    if (nwcVar.n && !wcaVar.e()) {
                        nwcVar.w.f.e(false, true);
                    }
                    nwcVar.f();
                    break;
                }
                break;
            case 23:
                bl6 bl6Var = (bl6) this.b;
                dta dtaVar = (dta) this.c;
                try {
                    try {
                        dtaVar.n(((pz) this.d).apply(vaf.a(bl6Var)));
                        break;
                    } catch (Throwable th) {
                        dtaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    dtaVar.m(e);
                    return;
                } catch (CancellationException unused2) {
                    dtaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    dtaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    Throwable th2 = e3;
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    dtaVar.m(th2);
                    return;
                }
            case 24:
                dta dtaVar2 = (dta) this.b;
                ht6 ht6Var = (ht6) this.c;
                csa csaVar = (csa) this.d;
                try {
                    if (!(dtaVar2.a instanceof h2)) {
                        ht6Var.run();
                        dtaVar2.l(csaVar);
                        break;
                    }
                } catch (Throwable th3) {
                    dtaVar2.m(th3);
                    return;
                }
                break;
            case 25:
                int[] iArr3 = (int[]) this.b;
                cxc[] cxcVarArr = (cxc[]) this.c;
                Runnable runnable3 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i19 = iArr3[0] + 1;
                iArr3[0] = i19;
                if (i19 == cxcVarArr.length) {
                    runnable3.run();
                    break;
                }
                break;
            case 26:
                ((VideoAds) this.b).lambda$show$3((u51) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                break;
            case 27:
                ((VideoAds) this.b).lambda$show$5((u51) this.c, (boolean[]) this.d);
                break;
            case 28:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                break;
            default:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                break;
        }
    }
}
