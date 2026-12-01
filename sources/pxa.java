// default package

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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pxa(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:259|(3:260|261|262)|263|264|(3:396|397|(9:399|268|269|270|(4:328|329|(2:351|(2:363|(3:367|368|369))(3:357|358|359))(3:345|346|347)|(4:276|(1:278)(2:320|(1:322))|279|(5:281|(1:283)(1:317)|284|285|(1:316)(4:(2:288|(1:293))(1:315)|(1:307)(1:299)|300|(3:302|303|304)(1:305)))(2:318|319))(1:323))|272|273|274|(0)(0)))(1:266)|267|268|269|270|(0)|272|273|274|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(3:396|397|(9:399|268|269|270|(4:328|329|(2:351|(2:363|(3:367|368|369))(3:357|358|359))(3:345|346|347)|(4:276|(1:278)(2:320|(1:322))|279|(5:281|(1:283)(1:317)|284|285|(1:316)(4:(2:288|(1:293))(1:315)|(1:307)(1:299)|300|(3:302|303|304)(1:305)))(2:318|319))(1:323))|272|273|274|(0)(0)))(1:266)|269|270|(0)|272|273|274|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06ae, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x06af, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x06b4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x06b5, code lost:
    
        r5 = r21 ? 1 : 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:276:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0757 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0632 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x06bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x074b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:393:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        char c;
        Throwable th;
        InputStream inputStream;
        InputStream inputStream2;
        boolean z4;
        InputStream inputStream3;
        File file;
        char c2;
        String str;
        int i;
        byte[] bArr;
        a87 a87Var;
        int e1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        char c3 = 7;
        char c4 = 2;
        long j2 = 0;
        int i2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                Runnable runnable = (Runnable) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e S = LaunchActivity.S();
                p31 b0 = S != null ? p31.b0(S) : p31.Y();
                h31 q = runnable == null ? document != null ? b0.q(document, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document != null ? b0.r(document, charSequence, ve6.M0(2131749826, null), runnable) : b0.K(R.raw.contact_check, charSequence, ve6.M0(2131749826, null), runnable);
                q.u = true;
                q.j();
                return;
            case 1:
                ((wza) this.b).F1((hd) this.c, (a87) this.d);
                return;
            case 2:
                wza wzaVar = (wza) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                String str2 = (String) this.d;
                long j3 = tL_starGiftUnique.gift_id;
                String str3 = tL_starGiftUnique.title;
                String n1 = wzaVar.n1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str4 = tL_starGiftUnique.slug;
                hd hdVar = new hd(3, null, a.b);
                hdVar.q(500L);
                TL_stars.getUniqueStarGiftValueInfo getuniquestargiftvalueinfo = new TL_stars.getUniqueStarGiftValueInfo();
                getuniquestargiftvalueinfo.slug = str4;
                ConnectionsManager.getInstance(wzaVar.a).sendRequest(getuniquestargiftvalueinfo, new fd7(wzaVar, hdVar, document2, str2, str3, n1, j3));
                return;
            case 3:
                TLObject tLObject = (TLObject) this.b;
                f fVar = (f) this.c;
                String str5 = (String) this.d;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.StarGift starGift = ((TL_stars.TL_payments_uniqueStarGift) tLObject).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift;
                        Long valueOf = Long.valueOf(tL_starGiftUnique2.gift_id);
                        String str6 = tL_starGiftUnique2.title;
                        if (str6 != null) {
                            str5 = str6;
                        }
                        fVar.a(valueOf, str5);
                        return;
                    }
                }
                fVar.a(0L, str5);
                return;
            case 4:
                i2b i2bVar = (i2b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList = i2bVar.v;
                boolean[] zArr = i2bVar.r;
                boolean[] zArr2 = i2bVar.t;
                ArrayList[] arrayListArr = i2bVar.q;
                int i3 = i2bVar.a;
                boolean z5 = !i2bVar.e;
                i2bVar.c = System.currentTimeMillis();
                if (tLObject2 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                    boolean z6 = false;
                    fg7.s1(i3).j4(starsStatus.users, false);
                    fg7.s1(i3).c4(starsStatus.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr2[0]) {
                        j = 0;
                        z = false;
                    } else {
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = starsStatus.history;
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TL_stars.StarsTransaction starsTransaction = arrayList2.get(i4);
                            i4++;
                            TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                            arrayListArr[z6 ? 1 : 0].add(starsTransaction2);
                            long j4 = j2;
                            arrayListArr[starsTransaction2.amount.amount > j4 ? (char) 1 : (char) 2].add(starsTransaction2);
                            j2 = j4;
                            z6 = false;
                        }
                        j = j2;
                        int i5 = 0;
                        for (int i6 = 3; i5 < i6; i6 = 3) {
                            zArr[i5] = !arrayListArr[i5].isEmpty() || zArr[i5];
                            boolean[] zArr3 = i2bVar.u;
                            boolean z7 = (starsStatus.flags & 1) == 0;
                            zArr3[i5] = z7;
                            if (z7) {
                                zArr2[i5] = false;
                            }
                            i2bVar.s[i5] = zArr3[i5] ? null : starsStatus.next_offset;
                            i5++;
                        }
                        z = true;
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(starsStatus.subscriptions);
                        i2bVar.x = false;
                        i2bVar.w = starsStatus.subscriptions_next_offset;
                        i2bVar.y = (starsStatus.flags & 4) == 0;
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j5 = i2bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j5 != starsAmount.amount) {
                        z5 = true;
                    }
                    i2bVar.f = starsAmount;
                    i2bVar.g = j;
                    z2 = z3;
                } else {
                    z = false;
                    z2 = false;
                }
                i2bVar.d = false;
                i2bVar.e = true;
                if (z5) {
                    nr7.f(i3).k(nr7.z3, new Object[0]);
                }
                if (z) {
                    nr7.f(i3).k(nr7.A3, new Object[0]);
                }
                if (z2) {
                    nr7.f(i3).k(nr7.B3, new Object[0]);
                }
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 5:
                i2b i2bVar2 = (i2b) this.c;
                HashSet hashSet = (HashSet) this.d;
                Runnable runnable3 = (Runnable) this.b;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    i2bVar2.Q.remove(num);
                    i2bVar2.R.remove(num);
                }
                runnable3.run();
                return;
            case 6:
                boolean[] zArr4 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                yx0[] yx0VarArr = (yx0[]) this.d;
                zArr4[0] = false;
                gl.u1(editTextBoldCursor);
                yx0VarArr[0].dismiss();
                return;
            case 7:
                t9b t9bVar = (t9b) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size2 = arrayList3.size();
                int i7 = 0;
                Boolean bool = null;
                while (i7 < size2) {
                    Object obj = arrayList3.get(i7);
                    char c5 = c3;
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.W1;
                        c = c4;
                        try {
                            inputStream2 = a.b.getContentResolver().openInputStream(uri);
                        } catch (Exception unused) {
                            inputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = null;
                            if (inputStream == null) {
                            }
                        }
                        try {
                            if (inputStream2 == null) {
                                try {
                                    c2 = 3;
                                    file = new File(uri.getPath());
                                } catch (Exception e) {
                                    e = e;
                                    z4 = b;
                                    inputStream3 = inputStream2;
                                    ae4.g(e, z4);
                                    if (inputStream3 != null) {
                                    }
                                    str = null;
                                    if (str != null) {
                                    }
                                    i7++;
                                    c3 = c5;
                                    c4 = c;
                                    b = 1;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = inputStream2;
                                    if (inputStream == null) {
                                    }
                                }
                                if (file.exists()) {
                                    inputStream3 = new FileInputStream(file);
                                    boolean z8 = b;
                                    bArr = new byte[12];
                                    if (inputStream3.read(bArr, 0, 12) == 12) {
                                        try {
                                            byte b2 = bArr[0];
                                            if (b2 == -119 && bArr[z8 ? 1 : 0] == 80 && bArr[c] == 78 && bArr[c2] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[c5] == 10) {
                                                str = "png";
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e2) {
                                                    ae4.g(e2, z8);
                                                }
                                            } else if (b2 == 31 && bArr[1] == -117) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e3) {
                                                    ae4.g(e3, true);
                                                }
                                                str = "tgs";
                                            } else {
                                                String lowerCase = new String(bArr).toLowerCase();
                                                if (lowerCase.startsWith("riff") && lowerCase.endsWith("webp")) {
                                                    try {
                                                        inputStream3.close();
                                                    } catch (Exception e4) {
                                                        ae4.g(e4, true);
                                                    }
                                                    str = "webp";
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            z4 = 1;
                                            ae4.g(e, z4);
                                            if (inputStream3 != null) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    ae4.g(e, z4);
                                                    str = null;
                                                    if (str != null) {
                                                    }
                                                    i7++;
                                                    c3 = c5;
                                                    c4 = c;
                                                    b = 1;
                                                }
                                            }
                                            str = null;
                                            if (str != null) {
                                            }
                                            i7++;
                                            c3 = c5;
                                            c4 = c;
                                            b = 1;
                                        }
                                        if (str != null) {
                                            boolean equals = "tgs".equals(str);
                                            if (bool == null) {
                                                bool = Boolean.valueOf(equals);
                                            } else if (bool.booleanValue() != equals) {
                                                continue;
                                            }
                                            if (t9bVar.I) {
                                                return;
                                            }
                                            gca gcaVar = new gca();
                                            gcaVar.e = equals;
                                            String q2 = MediaController.q((equals ? 64 : 512) << 10, uri, str);
                                            gcaVar.a = q2;
                                            if (q2 == null) {
                                                continue;
                                            } else {
                                                if (equals) {
                                                    gcaVar.d = "application/x-tgsticker";
                                                } else {
                                                    BitmapFactory.decodeFile(q2, options);
                                                    int i8 = options.outWidth;
                                                    if ((i8 == 512 && (i = options.outHeight) > 0 && i <= 512) || (options.outHeight == 512 && i8 > 0 && i8 <= 512)) {
                                                        gcaVar.d = "image/".concat(str);
                                                        gcaVar.c = true;
                                                    }
                                                }
                                                if (arrayList4 != null && arrayList4.size() == size2 && (arrayList4.get(i7) instanceof String)) {
                                                    gcaVar.b = (String) arrayList4.get(i7);
                                                } else {
                                                    gcaVar.b = "#️⃣";
                                                }
                                                arrayList5.add(gcaVar);
                                                if (arrayList5.size() >= 200) {
                                                    gl.d3(new pxa((Object) t9bVar, (Object) arrayList5, (Object) bool, (byte) 8));
                                                    return;
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    inputStream3.close();
                                    str = null;
                                    if (str != null) {
                                    }
                                }
                            } else {
                                c2 = 3;
                            }
                            bArr = new byte[12];
                            if (inputStream3.read(bArr, 0, 12) == 12) {
                            }
                            inputStream3.close();
                            str = null;
                            if (str != null) {
                            }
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
                                ae4.g(e7, true);
                                throw th;
                            }
                        }
                        inputStream3 = inputStream2;
                        boolean z82 = b;
                    } else {
                        c = c4;
                    }
                    i7++;
                    c3 = c5;
                    c4 = c;
                    b = 1;
                }
                gl.d3(new pxa((Object) t9bVar, (Object) arrayList5, (Object) bool, (byte) 8));
                return;
            case 8:
                t9b t9bVar2 = (t9b) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                t9bVar2.O1 = arrayList6;
                if (arrayList6.isEmpty()) {
                    t9bVar2.dismiss();
                    return;
                }
                t9bVar2.j1.f();
                if (bool2.booleanValue()) {
                    t9bVar2.P1 = new HashMap();
                    int size3 = t9bVar2.O1.size();
                    for (int i9 = 0; i9 < size3; i9++) {
                        gca gcaVar2 = (gca) t9bVar2.O1.get(i9);
                        t9bVar2.P1.put(gcaVar2.a, gcaVar2);
                        vd4.H(t9bVar2.a).j0(false, 67108864, gcaVar2.a, true);
                    }
                }
                t9bVar2.O0();
                return;
            case 9:
                t9b t9bVar3 = (t9b) this.b;
                String str7 = (String) this.c;
                gca gcaVar3 = (gca) this.d;
                if (t9bVar3.I) {
                    return;
                }
                t9bVar3.P1.remove(str7);
                if ("application/x-tgsticker".equals(gcaVar3.d)) {
                    gcaVar3.c = true;
                    int indexOf = t9bVar3.O1.indexOf(gcaVar3);
                    if (indexOf >= 0) {
                        yc9 L = t9bVar3.i1.L(indexOf);
                        if (L != null) {
                            ((x7b) L.a).setSticker(gcaVar3);
                        }
                    } else {
                        t9bVar3.j1.f();
                    }
                } else {
                    t9bVar3.H0(gcaVar3);
                }
                if (t9bVar3.P1.isEmpty()) {
                    t9bVar3.O0();
                    return;
                }
                return;
            case 10:
                t9b t9bVar4 = (t9b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                e eVar = t9bVar4.B1;
                TLRPC.StickerSet stickerSet = t9bVar4.I1.set;
                int i10 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error == null) {
                        if (t9bVar4.Z1) {
                            h31.g(eVar, new m8b(t9bVar4.r1.getContext(), t9bVar4.I1, 1, 2, null, t9bVar4.H0), 1500).j();
                        }
                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            ov6.d0(t9bVar4.a).D1(eVar, true, i10, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                        }
                    } else {
                        Toast.makeText(t9bVar4.getContext(), ve6.M0(2131751062, null), 0).show();
                    }
                } catch (Exception e8) {
                    ae4.g(e8, true);
                }
                ov6.d0(t9bVar4.a).c1(i10, false, true);
                return;
            case 11:
                t9b t9bVar5 = (t9b) this.b;
                String str8 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLRPC.TL_stickers_checkShortName tL_stickers_checkShortName = new TLRPC.TL_stickers_checkShortName();
                tL_stickers_checkShortName.short_name = str8;
                t9bVar5.f2 = ConnectionsManager.getInstance(t9bVar5.a).sendRequest(tL_stickers_checkShortName, new cs8(t9bVar5, str8, textView, (byte) 22), 2);
                return;
            case 12:
                z9b z9bVar = (z9b) this.b;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) this.c;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str9 = tL_messages_searchStickerSets.q;
                aab aabVar = z9bVar.a;
                String str10 = aabVar.S;
                tac tacVar = aabVar.e;
                if (str9.equals(str10)) {
                    z9bVar.a();
                    tacVar.b.h.getProgressDrawable().e = false;
                    aabVar.O = 0;
                    tacVar.b(true);
                    aabVar.F.addAll(tL_messages_foundStickerSets.sets);
                    aabVar.f();
                    return;
                }
                return;
            case 13:
                dbb dbbVar = (dbb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                int i11 = dbbVar.a;
                dbbVar.R = true;
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    dbbVar.S = null;
                    nr7.f(i11).k(nr7.c3, new Object[0]);
                    return;
                } else if (!(tLObject4 instanceof TL_stories.canSendStoryCount)) {
                    dbbVar.m(tL_error2);
                    return;
                } else {
                    dbbVar.S = new vx(1, ((TL_stories.canSendStoryCount) tLObject4).count_remains, -1L);
                    nr7.f(i11).k(nr7.c3, new Object[0]);
                    return;
                }
            case 14:
                qab qabVar = (qab) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                Runnable runnable4 = (Runnable) this.b;
                tab tabVar = qabVar.q;
                ArrayList arrayList7 = qabVar.G;
                ArrayList arrayList8 = qabVar.i;
                ArrayList arrayList9 = qabVar.H;
                qabVar.F = 0;
                qabVar.C = false;
                qabVar.D = true;
                qabVar.r = true;
                ArrayList arrayList10 = new ArrayList();
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList11 = ((Vector) tLObject5).objects;
                    int size4 = arrayList11.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj2 = arrayList11.get(i12);
                        i12++;
                        arrayList10.add((TL_bots.botPreviewMedia) obj2);
                    }
                } else {
                    if (!(tLObject5 instanceof TL_bots.previewInfo)) {
                        return;
                    }
                    TL_bots.previewInfo previewinfo = (TL_bots.previewInfo) tLObject5;
                    arrayList7.clear();
                    arrayList7.addAll(previewinfo.lang_codes);
                    arrayList10.addAll(previewinfo.media);
                }
                ArrayList arrayList12 = new ArrayList(arrayList8);
                arrayList8.clear();
                arrayList9.clear();
                int size5 = arrayList10.size();
                int i13 = 0;
                while (i13 < size5) {
                    Object obj3 = arrayList10.get(i13);
                    i13++;
                    TL_bots.botPreviewMedia botpreviewmedia = (TL_bots.botPreviewMedia) obj3;
                    a87 a87Var2 = new a87(qabVar.c, new pab(qabVar, qabVar.d, botpreviewmedia));
                    int i14 = 0;
                    while (true) {
                        if (i14 >= arrayList12.size()) {
                            a87Var = null;
                        } else if (fg7.s0(((a87) arrayList12.get(i14)).l.media, botpreviewmedia.media)) {
                            a87Var = (a87) arrayList12.get(i14);
                        } else {
                            i14++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = a87Var2.l;
                    TLRPC.Message message = a87Var2.k;
                    if (a87Var == null) {
                        e1 = qabVar.I;
                        qabVar.I = e1 + 1;
                    } else {
                        e1 = a87Var.e1();
                    }
                    message.id = e1;
                    storyItem2.id = e1;
                    a87Var2.j = qabVar;
                    a87Var2.r0(false);
                    if (arrayList9.isEmpty()) {
                        arrayList9.add(new ArrayList());
                    }
                    ((ArrayList) arrayList9.get(0)).add(Integer.valueOf(a87Var2.e1()));
                    arrayList8.add(a87Var2);
                }
                gl.r(tabVar);
                gl.d3(tabVar);
                if (runnable4 != null) {
                    gl.d3(runnable4);
                    return;
                }
                return;
            case 15:
                qab qabVar2 = (qab) this.b;
                pab pabVar = (pab) this.c;
                et etVar = (et) this.d;
                ArrayList arrayList13 = qabVar2.i;
                while (i2 < arrayList13.size()) {
                    a87 a87Var3 = (a87) arrayList13.get(i2);
                    if (a87Var3 != null && (storyItem = a87Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = pabVar.media;
                        TLRPC.Document document3 = messageMedia2.document;
                        if (document3 != null) {
                            TLRPC.Document document4 = messageMedia.document;
                            if (document4 == null) {
                                continue;
                            } else if (document4.id == document3.id) {
                                etVar.a((pab) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            etVar.a((pab) storyItem);
                            return;
                        }
                    }
                    i2++;
                }
                etVar.a(null);
                return;
            case 16:
                rcb rcbVar = (rcb) this.b;
                tn3 tn3Var = (tn3) this.c;
                long[] jArr = (long[]) this.d;
                if (rcbVar.t == null || rcbVar.x == null) {
                    return;
                }
                tn3[] tn3VarArr = DictationAsr.a;
                if (tn3Var != null && tn3Var.j) {
                    DictationAsr.L(jArr);
                    rcbVar.t.c(jArr[0], jArr[1], true);
                    return;
                } else {
                    if (DictationAsr.z(tn3Var)) {
                        rcbVar.j();
                        return;
                    }
                    return;
                }
            case 17:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                gxa gxaVar = (gxa) this.d;
                while (i2 < strArr.length) {
                    String str11 = strArr[i2];
                    if (str11 != null) {
                        AnimatedFileNative.d(str11, iArr[i2], 0L);
                    }
                    i2++;
                }
                gl.d3(gxaVar);
                return;
            case 18:
                String str12 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                gxa gxaVar2 = (gxa) this.d;
                AnimatedFileNative.d(str12, iArr2[0], 0L);
                gl.d3(gxaVar2);
                return;
            case 19:
                teb tebVar = (teb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                fg7 fg7Var = (fg7) this.d;
                yeb yebVar = tebVar.a0;
                tebVar.w.setLoading(false);
                if (tLObject6 != null) {
                    int i15 = yeb.T1;
                    ArrayList D0 = yebVar.D0();
                    for (int i16 = 0; i16 < D0.size(); i16++) {
                        TLRPC.User user = (TLRPC.User) D0.get(i16);
                        if (user != null && (contains = tebVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i17 = user.flags2;
                            user.flags2 = contains ? i17 | 4 : i17 & (-5);
                            fg7Var.i4(user, false, false);
                        }
                    }
                }
                yebVar.A0();
                if (yebVar.P1) {
                    yebVar.B0(new web(1, yebVar.a, (ArrayList) null), new ja8(yebVar, b), false);
                    return;
                } else {
                    yebVar.A0();
                    yebVar.h1.E(0);
                    return;
                }
            case 20:
                ugb ugbVar = (ugb) this.b;
                ((cdb) this.c).O0 = (File) this.d;
                qfb qfbVar = ugbVar.e1;
                if (qfbVar != null) {
                    qfbVar.b.g3.O(false);
                    return;
                }
                return;
            case 21:
                ugb ugbVar2 = (ugb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                Runnable runnable5 = (Runnable) this.b;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), ugbVar2.C0.getMatrix(), true);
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
                gl.d3(runnable5);
                return;
            case 22:
                ehb ehbVar = (ehb) this.b;
                wab wabVar = (wab) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                nhb nhbVar = ehbVar.d;
                nhbVar.o0.D(nhbVar.h, wabVar.d, arrayList14);
                return;
            case 23:
                ((MediaBrowserService.Result) ((hp6) this.c).b).sendResult(((gpb) this.b).d((String) this.d));
                return;
            case 24:
                ((fpb) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 25:
                btb btbVar = (btb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                btb btbVar2 = (btb) this.d;
                if (!(tLObject7 instanceof TLRPC.TL_wallPaper)) {
                    btbVar.r();
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject7;
                btbVar.h0 = vd4.s(null, tL_wallPaper.document);
                nr7.f(btbVar.F).a(btbVar, nr7.Y1);
                nr7.f(btbVar.F).a(btbVar, nr7.Z1);
                vd4.H(btbVar2.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                return;
            case 26:
                ((awb) this.b).b0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 27:
                awb awbVar = (awb) this.b;
                String str13 = (String) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                awbVar.y = 0;
                String str14 = awbVar.E;
                if (str14 == null || !str14.equals(str13)) {
                    return;
                }
                if (tL_error3 == null || !("THEME_SLUG_INVALID".equals(tL_error3.text) || "THEME_SLUG_OCCUPIED".equals(tL_error3.text))) {
                    awbVar.e0(ctb.w6, ve6.a0("SetUrlAvailable", null, 2131745228, str13));
                    return;
                } else {
                    awbVar.e0(ctb.p7, ve6.M0(2131745226, null));
                    return;
                }
            case 28:
                f fVar2 = (f) this.b;
                btb btbVar3 = (btb) this.c;
                btbVar3.f = !btbVar3.b((File) this.d, btbVar3.c);
                gl.d3(new sdb((Object) fVar2, (Object) btbVar3, (byte) 15));
                return;
            default:
                ayb aybVar = (ayb) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList15 = aybVar.d;
                if (tLObject8 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList15.clear();
                    arrayList15.addAll(((TLRPC.TL_help_timezonesList) tLObject8).timezones);
                    SerializedData serializedData = new SerializedData(tLObject8.getObjectSize());
                    tLObject8.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    nr7.f(aybVar.a).k(nr7.s3, new Object[0]);
                }
                aybVar.c = true;
                aybVar.b = false;
                return;
        }
    }

    public /* synthetic */ pxa(Object obj, Object obj2, Runnable runnable, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = runnable;
    }
}
