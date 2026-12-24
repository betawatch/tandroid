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
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_updateTheme;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Wallet.c;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class djb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ djb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean contains;
        TLRPC.Message message;
        int i;
        int i2;
        byte b = 2;
        ov1 ov1Var = null;
        ov1Var = null;
        ov1Var = null;
        byte b2 = 1;
        r7 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                wjb wjbVar = (wjb) this.b;
                np3 np3Var = (np3) this.c;
                long[] jArr = (long[]) this.d;
                if (wjbVar.E != null && wjbVar.J != null) {
                    if (DictationAsr.O(np3Var)) {
                        DictationAsr.h0(jArr);
                        wjbVar.E.r(jArr[0], jArr[1], true);
                        break;
                    } else if (DictationAsr.N(np3Var)) {
                        wjbVar.v();
                        break;
                    }
                }
                break;
            case 1:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                x3b x3bVar = (x3b) this.d;
                for (int i3 = 0; i3 < strArr.length; i3++) {
                    String str = strArr[i3];
                    if (str != null) {
                        AnimatedFileNative.d(str, iArr[i3], 0L);
                    }
                }
                bm.g3(x3bVar);
                break;
            case 2:
                String str2 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                x3b x3bVar2 = (x3b) this.d;
                AnimatedFileNative.d(str2, iArr2[0], 0L);
                bm.g3(x3bVar2);
                break;
            case 3:
                vlb vlbVar = (vlb) this.b;
                TLObject tLObject = (TLObject) this.c;
                pk7 pk7Var = (pk7) this.d;
                bmb bmbVar = vlbVar.a0;
                vlbVar.w.setLoading(false);
                if (tLObject != null) {
                    int i4 = bmb.T1;
                    ArrayList E0 = bmbVar.E0();
                    for (int i5 = 0; i5 < E0.size(); i5++) {
                        TLRPC.User user = (TLRPC.User) E0.get(i5);
                        if (user != null && (contains = vlbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i6 = user.flags2;
                            user.flags2 = contains ? i6 | 4 : i6 & (-5);
                            pk7Var.l4(user, false, false);
                        }
                    }
                }
                bmbVar.B0();
                if (bmbVar.P1) {
                    bmbVar.C0(new zlb(1, bmbVar.a, (ArrayList) null), new jg8(bmbVar, b2), false);
                    break;
                } else {
                    bmbVar.B0();
                    bmbVar.h1.E(0);
                    break;
                }
            case 4:
                xnb xnbVar = (xnb) this.b;
                ((hkb) this.c).O0 = (File) this.d;
                tmb tmbVar = xnbVar.e1;
                if (tmbVar != null) {
                    tmbVar.b.g3.O(false);
                    break;
                }
                break;
            case 5:
                xnb xnbVar2 = (xnb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), xnbVar2.C0.getMatrix(), true);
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
                bm.g3(runnable);
                break;
            case 6:
                hob hobVar = (hob) this.b;
                rhb rhbVar = (rhb) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                qob qobVar = hobVar.d;
                qobVar.o0.D(qobVar.h, rhbVar.d, arrayList);
                break;
            case 7:
                ((MediaBrowserService.Result) ((rq6) this.c).b).sendResult(((rwb) this.b).d((String) this.d));
                break;
            case 8:
                ((qwb) this.b).q((String) this.c, (Bundle) this.d);
                break;
            case 9:
                o0c o0cVar = (o0c) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                o0c o0cVar2 = (o0c) this.d;
                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                    o0cVar.h0 = uf4.t(null, tL_wallPaper.document);
                    xw7.f(o0cVar.F).a(o0cVar, xw7.a2);
                    xw7.f(o0cVar.F).a(o0cVar, xw7.b2);
                    uf4.I(o0cVar2.F).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                } else {
                    o0cVar.r();
                    break;
                }
            case 10:
                ((t3c) this.b).c0((TLRPC.TL_error) this.c, (TLMethod_account_updateTheme) this.d);
                break;
            case 11:
                t3c t3cVar = (t3c) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                t3cVar.y = 0;
                String str4 = t3cVar.E;
                if (str4 != null && str4.equals(str3)) {
                    if (tL_error == null || (!"THEME_SLUG_INVALID".equals(tL_error.text) && !"THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                        t3cVar.f0(p0c.q6, wi6.a0("SetUrlAvailable", null, 2131745092, str3));
                        break;
                    } else {
                        t3cVar.f0(p0c.j7, wi6.M0(2131745090, null));
                        break;
                    }
                }
                break;
            case 12:
                f fVar = (f) this.b;
                o0c o0cVar3 = (o0c) this.c;
                o0cVar3.f = !o0cVar3.b((File) this.d, o0cVar3.c);
                bm.g3(new ijb((Object) fVar, (Object) o0cVar3, (byte) 19));
                break;
            case 13:
                y5c y5cVar = (y5c) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList2 = y5cVar.d;
                if (tLObject3 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList2.clear();
                    arrayList2.addAll(((TLRPC.TL_help_timezonesList) tLObject3).timezones);
                    SerializedData serializedData = new SerializedData(tLObject3.getObjectSize());
                    tLObject3.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    xw7.f(y5cVar.a).k(xw7.x3, new Object[0]);
                }
                y5cVar.c = true;
                y5cVar.b = false;
                break;
            case 14:
                m6c m6cVar = (m6c) this.b;
                zv1 zv1Var = (zv1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                fc7 fc7Var = m6cVar.H;
                int i7 = todoItem.id;
                if (fc7Var != null && (message = fc7Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    fc7.E0(message);
                    ov1Var = new ov1();
                    ov1Var.a = fc7Var;
                    ov1Var.b = -1;
                    ov1Var.c = -1;
                    ov1Var.g = true;
                    ov1Var.d = i7;
                    ov1Var.f();
                }
                zv1Var.gc(fc7Var, ov1Var);
                m6cVar.b(false);
                break;
            case 15:
                cac cacVar = (cac) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList4 = cacVar.h;
                arrayList4.clear();
                ArrayList arrayList5 = cacVar.f;
                arrayList5.clear();
                arrayList4.addAll(arrayList3);
                arrayList5.addAll(tL_messages_inactiveChats.chats);
                cacVar.d.f();
                if (cacVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    cacVar.E = ofFloat;
                    ofFloat.addUpdateListener(new wlb(cacVar, (byte) 8));
                    cacVar.E.setDuration(100L);
                    cacVar.E.start();
                } else {
                    cacVar.F = 1.0f;
                }
                bm.r(cacVar.J);
                if (cacVar.G.getVisibility() == 0) {
                    cacVar.G.animate().alpha(0.0f).setListener(new y9c(cacVar, b)).start();
                    break;
                }
                break;
            case 16:
                scc sccVar = (scc) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                sccVar.s.e(arrayList6, sccVar.a);
                runnable2.run();
                break;
            case 17:
                occ occVar = (occ) this.b;
                String str5 = (String) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ArrayList arrayList7 = occVar.g0;
                if (str5.equals(occVar.e0)) {
                    int i8 = occVar.n0;
                    occVar.s0 = false;
                    occVar.o0 = false;
                    if (tLObject4 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                        for (int i9 = 0; i9 < messages_messages.messages.size(); i9++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i9);
                            i = ((e) occVar.w0).currentAccount;
                            fc7 fc7Var2 = new fc7(i, message2, false, false);
                            fc7Var2.W5(str5, true);
                            arrayList7.add(fc7Var2);
                        }
                        occVar.N();
                        if (arrayList7.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        occVar.p0 = z;
                    } else {
                        occVar.p0 = false;
                    }
                    if (occVar.n0 == 0) {
                        occVar.q0.e(occVar.o0, true);
                    }
                    occVar.r0.b(i8);
                    break;
                }
                break;
            case 18:
                bic bicVar = (bic) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                zhc zhcVar = (zhc) this.d;
                storyItem.detectedLng = "und";
                bicVar.getMessagesController().Q1().k.h(storyItem.dialogId, storyItem);
                bicVar.K.remove(zhcVar);
                break;
            case 19:
                cjc cjcVar = (cjc) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                SparseArray sparseArray = cjcVar.f;
                ArrayList arrayList8 = cjcVar.e;
                ArrayList arrayList9 = cjcVar.n;
                SparseArray sparseArray2 = cjcVar.d;
                cjcVar.r = false;
                if (tL_error2 != null || !(tLObject5 instanceof TLRPC.TL_messages_featuredStickers)) {
                    cjcVar.s = true;
                    break;
                } else {
                    ArrayList<TLRPC.StickerSetCovered> arrayList10 = ((TLRPC.TL_messages_featuredStickers) tLObject5).sets;
                    if (arrayList10.size() < 40) {
                        cjcVar.s = true;
                    }
                    if (!arrayList10.isEmpty()) {
                        if (arrayList9.isEmpty()) {
                            int i10 = cjcVar.x;
                            cjcVar.x = i10 + 1;
                            sparseArray2.put(i10, -1);
                        }
                        arrayList9.addAll(arrayList10);
                        int size = arrayList8.size();
                        for (int i11 = 0; i11 < arrayList10.size(); i11++) {
                            TLRPC.StickerSetCovered stickerSetCovered = arrayList10.get(i11);
                            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                                arrayList8.add(stickerSetCovered);
                                sparseArray.put(cjcVar.x, stickerSetCovered);
                                int i12 = cjcVar.x;
                                cjcVar.x = i12 + 1;
                                int i13 = size + 1;
                                sparseArray2.put(i12, Integer.valueOf(size));
                                if (stickerSetCovered.covers.isEmpty()) {
                                    sparseArray2.put(cjcVar.x, stickerSetCovered.cover);
                                    i2 = 1;
                                } else {
                                    i2 = (int) Math.ceil(stickerSetCovered.covers.size() / cjcVar.w);
                                    for (int i14 = 0; i14 < stickerSetCovered.covers.size(); i14++) {
                                        sparseArray2.put(cjcVar.x + i14, stickerSetCovered.covers.get(i14));
                                    }
                                }
                                int i15 = 0;
                                while (true) {
                                    int i16 = cjcVar.w * i2;
                                    int i17 = cjcVar.x;
                                    if (i15 < i16) {
                                        sparseArray.put(i17 + i15, stickerSetCovered);
                                        i15++;
                                    } else {
                                        cjcVar.x = i16 + i17;
                                        size = i13;
                                    }
                                }
                            }
                        }
                        cjcVar.f();
                        break;
                    }
                }
                break;
            case 20:
                cpc cpcVar = (cpc) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                cpcVar.p = false;
                if (tLObject6 instanceof TL_fragment.TL_assignUsernameResultWallet) {
                    TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject6;
                    epc.b(cpcVar, null, wi6.M0(2131750438, null), wi6.a0(null, null, 2131750439, "@" + cpcVar.d, wi6.a0(null, null, 2131749513, c.u(tL_assignUsernameResultWallet.amount, false))), new pfc(cpcVar, tL_assignUsernameResultWallet, (byte) 18));
                    break;
                } else {
                    epc.j(cpcVar.o, tL_error3 != null ? tL_error3.text : null);
                    break;
                }
            case 21:
                pfc pfcVar = (pfc) this.b;
                String str6 = (String) this.c;
                String str7 = (String) this.d;
                if (pfcVar != null) {
                    pfcVar.run();
                }
                o40.w(wi6.a0(null, null, 2131750455, str6, str7), epc.k(), R.raw.contact_check, 36);
                break;
            case 22:
                npc npcVar = (npc) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                m6a m6aVar = npcVar.f;
                if (npcVar.n) {
                    npcVar.h = null;
                    npcVar.d = arrayList11;
                    npcVar.e = arrayList12;
                    m6aVar.f(arrayList11, null);
                    if (npcVar.n && !m6aVar.e()) {
                        npcVar.w.f.e(false, true);
                    }
                    npcVar.f();
                    break;
                }
                break;
            case 23:
                cf6 cf6Var = (cf6) this.b;
                mma mmaVar = (mma) this.c;
                try {
                    try {
                        mmaVar.n(((ky) this.d).apply(v1f.a(cf6Var)));
                        break;
                    } catch (Throwable th) {
                        mmaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    mmaVar.m(e);
                    return;
                } catch (CancellationException unused2) {
                    mmaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    mmaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    Throwable th2 = e3;
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    mmaVar.m(th2);
                    return;
                }
            case 24:
                mma mmaVar2 = (mma) this.b;
                xo6 xo6Var = (xo6) this.c;
                mla mlaVar = (mla) this.d;
                try {
                    if (!(mmaVar2.a instanceof i2)) {
                        xo6Var.run();
                        mmaVar2.l(mlaVar);
                        break;
                    }
                } catch (Throwable th3) {
                    mmaVar2.m(th3);
                    return;
                }
                break;
            case 25:
                int[] iArr3 = (int[]) this.b;
                cqc[] cqcVarArr = (cqc[]) this.c;
                Runnable runnable3 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i18 = iArr3[0] + 1;
                iArr3[0] = i18;
                if (i18 == cqcVarArr.length) {
                    runnable3.run();
                    break;
                }
                break;
            case 26:
                ((VideoAds) this.b).lambda$show$3((b41) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                break;
            case 27:
                ((VideoAds) this.b).lambda$show$5((b41) this.c, (boolean[]) this.d);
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
