// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kza(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(6:434|435|436|437|438|(10:440|311|312|(6:366|367|(2:389|(2:401|(3:405|406|407))(3:395|396|397))(3:383|384|385)|(4:318|(1:320)(1:357)|321|(5:323|(1:325)(1:354)|326|327|(4:(2:330|(1:335))(1:353)|(1:348)(1:341)|342|(1:344)))(2:355|356))|359|360)|314|315|316|(0)|359|360))(1:309)|311|312|(0)|314|315|316|(0)|359|360) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:303|(3:304|305|306)|307|(6:434|435|436|437|438|(10:440|311|312|(6:366|367|(2:389|(2:401|(3:405|406|407))(3:395|396|397))(3:383|384|385)|(4:318|(1:320)(1:357)|321|(5:323|(1:325)(1:354)|326|327|(4:(2:330|(1:335))(1:353)|(1:348)(1:341)|342|(1:344)))(2:355|356))|359|360)|314|315|316|(0)|359|360))(1:309)|310|311|312|(0)|314|315|316|(0)|359|360) */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0835, code lost:
    
        if (r17.booleanValue() == r0) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x080d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x080e, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x080f, code lost:
    
        fd4.g(r0, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x081b, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x081f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0813, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0790 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x081b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x08b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:431:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        byte b2;
        byte b3;
        Throwable th;
        InputStream inputStream;
        InputStream inputStream2;
        byte b4;
        InputStream inputStream3;
        File file;
        boolean z;
        String str;
        int i;
        byte[] bArr;
        s67 s67Var;
        int e1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        TLRPC.Message message;
        int i2;
        char c = 7;
        int i3 = 12;
        char c2 = '\f';
        byte b5 = 2;
        ov1 ov1Var = null;
        r11 = false;
        boolean z2 = false;
        byte b6 = 1;
        switch (this.a) {
            case 0:
                e0b e0bVar = (e0b) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    e0bVar.Q.remove(num);
                    e0bVar.R.remove(num);
                }
                runnable.run();
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                my0[] my0VarArr = (my0[]) this.d;
                zArr[0] = false;
                hm.t1(editTextBoldCursor);
                my0VarArr[0].dismiss();
                return;
            case 2:
                InputStream inputStream4 = null;
                p7b p7bVar = (p7b) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size = arrayList.size();
                Boolean bool = null;
                int i4 = 0;
                while (true) {
                    if (i4 < size) {
                        Object obj = arrayList.get(i4);
                        char c3 = c;
                        if (obj instanceof Uri) {
                            Uri uri = (Uri) obj;
                            ConcurrentHashMap concurrentHashMap = MediaController.W1;
                            b2 = b5;
                            try {
                                inputStream2 = a.b.getContentResolver().openInputStream(uri);
                            } catch (Exception unused) {
                                inputStream2 = inputStream4;
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = inputStream4;
                                if (inputStream == null) {
                                }
                            }
                            b = 3;
                            try {
                                if (inputStream2 == null) {
                                    try {
                                        try {
                                            b4 = b6;
                                            try {
                                                file = new File(uri.getPath());
                                            } catch (Exception e) {
                                                e = e;
                                                inputStream3 = inputStream2;
                                                z = b4;
                                                fd4.g(e, z);
                                                if (inputStream3 != null) {
                                                }
                                                str = null;
                                                if (str != null) {
                                                }
                                                b3 = 1;
                                                i4++;
                                                b6 = b3;
                                                c = c3;
                                                b5 = b2;
                                                i3 = 12;
                                                inputStream4 = null;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            b4 = b6;
                                        }
                                        if (file.exists()) {
                                            inputStream3 = new FileInputStream(file);
                                            bArr = new byte[i3];
                                            if (inputStream3.read(bArr, 0, i3) == i3) {
                                                try {
                                                    byte b7 = bArr[0];
                                                    if (b7 == -119 && bArr[b4] == 80 && bArr[b2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[c3] == 10) {
                                                        str = "png";
                                                        try {
                                                            inputStream3.close();
                                                        } catch (Exception e3) {
                                                            fd4.g(e3, b4);
                                                        }
                                                    } else if (b7 == 31 && bArr[1] == -117) {
                                                        try {
                                                            inputStream3.close();
                                                        } catch (Exception e4) {
                                                            fd4.g(e4, true);
                                                        }
                                                        str = "tgs";
                                                    } else {
                                                        String lowerCase = new String(bArr).toLowerCase();
                                                        if (lowerCase.startsWith("riff") && lowerCase.endsWith("webp")) {
                                                            try {
                                                                inputStream3.close();
                                                            } catch (Exception e5) {
                                                                fd4.g(e5, true);
                                                            }
                                                            str = "webp";
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    z = 1;
                                                    fd4.g(e, z);
                                                    if (inputStream3 != null) {
                                                    }
                                                    str = null;
                                                    if (str != null) {
                                                    }
                                                    b3 = 1;
                                                    i4++;
                                                    b6 = b3;
                                                    c = c3;
                                                    b5 = b2;
                                                    i3 = 12;
                                                    inputStream4 = null;
                                                }
                                                if (str != null) {
                                                    boolean equals = "tgs".equals(str);
                                                    if (bool != null) {
                                                        break;
                                                    } else {
                                                        bool = Boolean.valueOf(equals);
                                                    }
                                                    if (p7bVar.J) {
                                                        return;
                                                    }
                                                    caa caaVar = new caa();
                                                    caaVar.e = equals;
                                                    String q = MediaController.q((equals ? 64 : 512) << 10, uri, str);
                                                    caaVar.a = q;
                                                    if (q != null) {
                                                        if (equals) {
                                                            caaVar.d = "application/x-tgsticker";
                                                        } else {
                                                            BitmapFactory.decodeFile(q, options);
                                                            int i5 = options.outWidth;
                                                            if ((i5 == 512 && (i = options.outHeight) > 0 && i <= 512) || (options.outHeight == 512 && i5 > 0 && i5 <= 512)) {
                                                                caaVar.d = "image/".concat(str);
                                                                caaVar.c = true;
                                                            }
                                                        }
                                                        if (arrayList2 != null && arrayList2.size() == size && (arrayList2.get(i4) instanceof String)) {
                                                            caaVar.b = (String) arrayList2.get(i4);
                                                        } else {
                                                            caaVar.b = "#️⃣";
                                                        }
                                                        arrayList3.add(caaVar);
                                                        if (arrayList3.size() >= 200) {
                                                        }
                                                    }
                                                }
                                                b3 = 1;
                                            }
                                            inputStream3.close();
                                            str = null;
                                            if (str != null) {
                                            }
                                            b3 = 1;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        inputStream = inputStream2;
                                        if (inputStream == null) {
                                        }
                                    }
                                } else {
                                    b4 = b6;
                                }
                                bArr = new byte[i3];
                                if (inputStream3.read(bArr, 0, i3) == i3) {
                                }
                                inputStream3.close();
                                str = null;
                                if (str != null) {
                                }
                                b3 = 1;
                            } catch (Throwable th4) {
                                th = th4;
                                inputStream = inputStream3;
                                if (inputStream == null) {
                                    throw th;
                                }
                                try {
                                    inputStream.close();
                                    throw th;
                                } catch (Exception e7) {
                                    fd4.g(e7, true);
                                    throw th;
                                }
                            }
                            inputStream3 = inputStream2;
                        } else {
                            b2 = b5;
                            b3 = b6;
                        }
                        i4++;
                        b6 = b3;
                        c = c3;
                        b5 = b2;
                        i3 = 12;
                        inputStream4 = null;
                    } else {
                        b = 3;
                    }
                }
                hm.c3(new kza(p7bVar, arrayList3, bool, b));
                return;
            case 3:
                p7b p7bVar2 = (p7b) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                p7bVar2.S1 = arrayList4;
                if (arrayList4.isEmpty()) {
                    p7bVar2.dismiss();
                    return;
                }
                p7bVar2.n1.f();
                if (bool2.booleanValue()) {
                    p7bVar2.T1 = new HashMap();
                    int size2 = p7bVar2.S1.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        caa caaVar2 = (caa) p7bVar2.S1.get(i6);
                        p7bVar2.T1.put(caaVar2.a, caaVar2);
                        ad4.G(p7bVar2.a).h0(false, 67108864, caaVar2.a, true);
                    }
                }
                p7bVar2.U0();
                return;
            case 4:
                p7b p7bVar3 = (p7b) this.b;
                String str2 = (String) this.c;
                caa caaVar3 = (caa) this.d;
                if (p7bVar3.J) {
                    return;
                }
                p7bVar3.T1.remove(str2);
                if ("application/x-tgsticker".equals(caaVar3.d)) {
                    caaVar3.c = true;
                    int indexOf = p7bVar3.S1.indexOf(caaVar3);
                    if (indexOf >= 0) {
                        xa9 L = p7bVar3.m1.L(indexOf);
                        if (L != null) {
                            ((t5b) L.a).setSticker(caaVar3);
                        }
                    } else {
                        p7bVar3.n1.f();
                    }
                } else {
                    p7bVar3.N0(caaVar3);
                }
                if (p7bVar3.T1.isEmpty()) {
                    p7bVar3.U0();
                    return;
                }
                return;
            case 5:
                p7b p7bVar4 = (p7b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                e eVar = p7bVar4.F1;
                TLRPC.StickerSet stickerSet = p7bVar4.M1.set;
                int i7 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error == null) {
                        if (p7bVar4.d2) {
                            v31.g(eVar, new i6b(p7bVar4.v1.getContext(), p7bVar4.M1, 1, 2, null, p7bVar4.J0), 1500).j();
                        }
                        if (tLObject instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            iu6.d0(p7bVar4.a).D1(eVar, true, i7, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject);
                        }
                    } else {
                        Toast.makeText(p7bVar4.getContext(), nd6.M0(2131751038, null), 0).show();
                    }
                } catch (Exception e8) {
                    fd4.g(e8, true);
                }
                iu6.d0(p7bVar4.a).c1(i7, false, true);
                return;
            case 6:
                p7b p7bVar5 = (p7b) this.b;
                String str3 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLRPC.TL_stickers_checkShortName tL_stickers_checkShortName = new TLRPC.TL_stickers_checkShortName();
                tL_stickers_checkShortName.short_name = str3;
                p7bVar5.j2 = ConnectionsManager.getInstance(p7bVar5.a).sendRequest(tL_stickers_checkShortName, new dq8((Object) p7bVar5, (Object) str3, (Object) textView, (byte) 21), 2);
                return;
            case 7:
                v7b v7bVar = (v7b) this.b;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) this.c;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str4 = tL_messages_searchStickerSets.q;
                w7b w7bVar = v7bVar.a;
                String str5 = w7bVar.S;
                r8c r8cVar = w7bVar.e;
                if (str4.equals(str5)) {
                    v7bVar.a();
                    r8cVar.b.h.getProgressDrawable().e = false;
                    w7bVar.O = 0;
                    r8cVar.b(true);
                    w7bVar.F.addAll(tL_messages_foundStickerSets.sets);
                    w7bVar.f();
                    return;
                }
                return;
            case 8:
                z8b z8bVar = (z8b) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                int i8 = z8bVar.a;
                z8bVar.R = true;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    z8bVar.S = null;
                    op7.f(i8).k(op7.c3, new Object[0]);
                    return;
                } else if (!(tLObject2 instanceof TL_stories.canSendStoryCount)) {
                    z8bVar.m(tL_error2);
                    return;
                } else {
                    z8bVar.S = new xy(1, ((TL_stories.canSendStoryCount) tLObject2).count_remains, -1L);
                    op7.f(i8).k(op7.c3, new Object[0]);
                    return;
                }
            case 9:
                m8b m8bVar = (m8b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                Runnable runnable2 = (Runnable) this.d;
                p8b p8bVar = m8bVar.q;
                ArrayList arrayList5 = m8bVar.G;
                ArrayList arrayList6 = m8bVar.i;
                ArrayList arrayList7 = m8bVar.H;
                m8bVar.F = 0;
                m8bVar.C = false;
                m8bVar.D = true;
                m8bVar.r = true;
                ArrayList arrayList8 = new ArrayList();
                if (tLObject3 instanceof Vector) {
                    ArrayList<T> arrayList9 = ((Vector) tLObject3).objects;
                    int size3 = arrayList9.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj2 = arrayList9.get(i9);
                        i9++;
                        arrayList8.add((TL_bots.botPreviewMedia) obj2);
                    }
                } else {
                    if (!(tLObject3 instanceof TL_bots.previewInfo)) {
                        return;
                    }
                    TL_bots.previewInfo previewinfo = (TL_bots.previewInfo) tLObject3;
                    arrayList5.clear();
                    arrayList5.addAll(previewinfo.lang_codes);
                    arrayList8.addAll(previewinfo.media);
                }
                ArrayList arrayList10 = new ArrayList(arrayList6);
                arrayList6.clear();
                arrayList7.clear();
                int size4 = arrayList8.size();
                int i10 = 0;
                while (i10 < size4) {
                    Object obj3 = arrayList8.get(i10);
                    i10++;
                    TL_bots.botPreviewMedia botpreviewmedia = (TL_bots.botPreviewMedia) obj3;
                    s67 s67Var2 = new s67(m8bVar.c, new l8b(m8bVar, m8bVar.d, botpreviewmedia));
                    int i11 = 0;
                    while (true) {
                        if (i11 >= arrayList10.size()) {
                            s67Var = null;
                        } else if (ye7.s0(((s67) arrayList10.get(i11)).l.media, botpreviewmedia.media)) {
                            s67Var = (s67) arrayList10.get(i11);
                        } else {
                            i11++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = s67Var2.l;
                    TLRPC.Message message2 = s67Var2.k;
                    if (s67Var == null) {
                        e1 = m8bVar.I;
                        m8bVar.I = e1 + 1;
                    } else {
                        e1 = s67Var.e1();
                    }
                    message2.id = e1;
                    storyItem2.id = e1;
                    s67Var2.j = m8bVar;
                    s67Var2.r0(false);
                    if (arrayList7.isEmpty()) {
                        arrayList7.add(new ArrayList());
                    }
                    ((ArrayList) arrayList7.get(0)).add(Integer.valueOf(s67Var2.e1()));
                    arrayList6.add(s67Var2);
                }
                hm.r(p8bVar);
                hm.c3(p8bVar);
                if (runnable2 != null) {
                    hm.c3(runnable2);
                    return;
                }
                return;
            case 10:
                m8b m8bVar2 = (m8b) this.b;
                l8b l8bVar = (l8b) this.c;
                gu guVar = (gu) this.d;
                ArrayList arrayList11 = m8bVar2.i;
                for (int i12 = 0; i12 < arrayList11.size(); i12++) {
                    s67 s67Var3 = (s67) arrayList11.get(i12);
                    if (s67Var3 != null && (storyItem = s67Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = l8bVar.media;
                        TLRPC.Document document = messageMedia2.document;
                        if (document != null) {
                            TLRPC.Document document2 = messageMedia.document;
                            if (document2 == null) {
                                continue;
                            } else if (document2.id == document.id) {
                                guVar.a((l8b) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            guVar.a((l8b) storyItem);
                            return;
                        }
                    }
                }
                guVar.a(null);
                return;
            case 11:
                oab oabVar = (oab) this.b;
                un3 un3Var = (un3) this.c;
                long[] jArr = (long[]) this.d;
                if (oabVar.t == null || oabVar.x == null) {
                    return;
                }
                un3[] un3VarArr = DictationAsr.a;
                if (un3Var != null && un3Var.j) {
                    DictationAsr.L(jArr);
                    oabVar.t.e(jArr[0], jArr[1], true);
                    return;
                } else {
                    if (DictationAsr.z(un3Var)) {
                        oabVar.j();
                        return;
                    }
                    return;
                }
            case 12:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                gwa gwaVar = (gwa) this.d;
                for (int i13 = 0; i13 < strArr.length; i13++) {
                    String str6 = strArr[i13];
                    if (str6 != null) {
                        AnimatedFileNative.d(str6, iArr[i13], 0L);
                    }
                }
                hm.c3(gwaVar);
                return;
            case 13:
                String str7 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                gwa gwaVar2 = (gwa) this.d;
                AnimatedFileNative.d(str7, iArr2[0], 0L);
                hm.c3(gwaVar2);
                return;
            case 14:
                rcb rcbVar = (rcb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ye7 ye7Var = (ye7) this.d;
                wcb wcbVar = rcbVar.a0;
                rcbVar.w.setLoading(false);
                if (tLObject4 != null) {
                    int i14 = wcb.X1;
                    ArrayList J0 = wcbVar.J0();
                    for (int i15 = 0; i15 < J0.size(); i15++) {
                        TLRPC.User user = (TLRPC.User) J0.get(i15);
                        if (user != null && (contains = rcbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i16 = user.flags2;
                            user.flags2 = contains ? i16 | 4 : i16 & (-5);
                            ye7Var.j4(user, false, false);
                        }
                    }
                }
                wcbVar.G0();
                if (wcbVar.T1) {
                    wcbVar.H0(new ucb(1, wcbVar.a, (ArrayList) null), new k88(wcbVar, b6), false);
                    return;
                } else {
                    wcbVar.G0();
                    wcbVar.l1.F(0);
                    return;
                }
            case 15:
                seb sebVar = (seb) this.b;
                ((zab) this.c).O0 = (File) this.d;
                odb odbVar = sebVar.e1;
                if (odbVar != null) {
                    odbVar.b.g3.O(false);
                    return;
                }
                return;
            case 16:
                seb sebVar2 = (seb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable3 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), sebVar2.C0.getMatrix(), true);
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
                    } catch (Throwable unused2) {
                    }
                }
                hm.c3(runnable3);
                return;
            case 17:
                cfb cfbVar = (cfb) this.b;
                s8b s8bVar = (s8b) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                lfb lfbVar = cfbVar.d;
                lfbVar.o0.D(lfbVar.h, s8bVar.d, arrayList12);
                return;
            case 18:
                ((MediaBrowserService.Result) ((lh6) this.c).b).sendResult(((enb) this.b).d((String) this.d));
                return;
            case 19:
                ((dnb) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 20:
                arb arbVar = (arb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                arb arbVar2 = (arb) this.d;
                if (!(tLObject5 instanceof TLRPC.TL_wallPaper)) {
                    arbVar.r();
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject5;
                arbVar.h0 = ad4.r(null, tL_wallPaper.document);
                op7.f(arbVar.F).a(arbVar, op7.Y1);
                op7.f(arbVar.F).a(arbVar, op7.Z1);
                ad4.G(arbVar2.F).X(tL_wallPaper.document, tL_wallPaper, 1, 1);
                return;
            case 21:
                ((aub) this.b).c0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 22:
                aub aubVar = (aub) this.b;
                String str8 = (String) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                aubVar.y = 0;
                String str9 = aubVar.E;
                if (str9 == null || !str9.equals(str8)) {
                    return;
                }
                if (tL_error3 == null || !("THEME_SLUG_INVALID".equals(tL_error3.text) || "THEME_SLUG_OCCUPIED".equals(tL_error3.text))) {
                    aubVar.f0(brb.w6, nd6.a0("SetUrlAvailable", null, 2131745204, str8));
                    return;
                } else {
                    aubVar.f0(brb.p7, nd6.M0(2131745202, null));
                    return;
                }
            case 23:
                f fVar = (f) this.b;
                arb arbVar3 = (arb) this.c;
                arbVar3.f = !arbVar3.b((File) this.d, arbVar3.c);
                hm.c3(new wbb((Object) fVar, (Object) arbVar3, (byte) c2));
                return;
            case 24:
                yvb yvbVar = (yvb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList13 = yvbVar.d;
                if (tLObject6 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList13.clear();
                    arrayList13.addAll(((TLRPC.TL_help_timezonesList) tLObject6).timezones);
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    op7.f(yvbVar.a).k(op7.s3, new Object[0]);
                }
                yvbVar.c = true;
                yvbVar.b = false;
                return;
            case 25:
                lwb lwbVar = (lwb) this.b;
                zv1 zv1Var = (zv1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                s67 s67Var4 = lwbVar.H;
                int i17 = todoItem.id;
                if (s67Var4 != null && (message = s67Var4.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    s67.B0(message);
                    ov1Var = new ov1();
                    ov1Var.a = s67Var4;
                    ov1Var.b = -1;
                    ov1Var.c = -1;
                    ov1Var.g = true;
                    ov1Var.d = i17;
                    ov1Var.f();
                }
                zv1Var.fc(s67Var4, ov1Var);
                lwbVar.b(false);
                return;
            case 26:
                b0c b0cVar = (b0c) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList15 = b0cVar.h;
                arrayList15.clear();
                ArrayList arrayList16 = b0cVar.f;
                arrayList16.clear();
                arrayList15.addAll(arrayList14);
                arrayList16.addAll(tL_messages_inactiveChats.chats);
                b0cVar.d.f();
                if (b0cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    b0cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new pia(b0cVar, (byte) 28));
                    b0cVar.E.setDuration(100L);
                    b0cVar.E.start();
                } else {
                    b0cVar.F = 1.0f;
                }
                hm.r(b0cVar.J);
                if (b0cVar.G.getVisibility() == 0) {
                    b0cVar.G.animate().alpha(0.0f).setListener(new xzb(b0cVar, b5)).start();
                    return;
                }
                return;
            case 27:
                u2c u2cVar = (u2c) this.b;
                ArrayList arrayList17 = (ArrayList) this.c;
                Runnable runnable4 = (Runnable) this.d;
                u2cVar.s.d(arrayList17, u2cVar.a);
                runnable4.run();
                return;
            case 28:
                q2c q2cVar = (q2c) this.b;
                String str10 = (String) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                ArrayList arrayList18 = q2cVar.g0;
                if (str10.equals(q2cVar.e0)) {
                    int i18 = q2cVar.n0;
                    q2cVar.s0 = false;
                    q2cVar.o0 = false;
                    if (tLObject7 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject7;
                        for (int i19 = 0; i19 < messages_messages.messages.size(); i19++) {
                            TLRPC.Message message3 = messages_messages.messages.get(i19);
                            i2 = ((e) q2cVar.w0).currentAccount;
                            s67 s67Var5 = new s67(i2, message3, false, false);
                            s67Var5.J5(str10, true);
                            arrayList18.add(s67Var5);
                        }
                        q2cVar.O();
                        if (arrayList18.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z2 = true;
                        }
                        q2cVar.p0 = z2;
                    } else {
                        q2cVar.p0 = false;
                    }
                    if (q2cVar.n0 == 0) {
                        q2cVar.q0.e(q2cVar.o0, true);
                    }
                    q2cVar.r0.b(i18);
                    return;
                }
                return;
            default:
                b8c b8cVar = (b8c) this.b;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.c;
                z7c z7cVar = (z7c) this.d;
                storyItem3.detectedLng = "und";
                b8cVar.getMessagesController().P1().k.h(storyItem3.dialogId, storyItem3);
                b8cVar.J.remove(z7cVar);
                return;
        }
    }
}
