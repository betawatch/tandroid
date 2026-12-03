// default package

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
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jya(q0b q0bVar, Runnable runnable, k11 k11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 0;
        this.b = runnable;
        this.c = k11Var;
        this.d = twoStepVerificationActivity;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:252|(3:253|254|255)|256|257|(3:389|390|(9:392|261|262|263|(4:265|266|(2:337|(2:349|(3:353|354|355))(3:343|344|345))(3:282|283|284)|(4:286|(1:288)(2:330|(1:332))|289|(5:291|(1:293)(1:327)|294|295|(1:326)(4:(2:298|(1:303))(1:325)|(1:317)(1:309)|310|(3:312|313|314)(1:315)))(2:328|329))(1:333))|370|371|364|(0)(0)))(1:259)|260|261|262|263|(0)|370|371|364|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(3:389|390|(9:392|261|262|263|(4:265|266|(2:337|(2:349|(3:353|354|355))(3:343|344|345))(3:282|283|284)|(4:286|(1:288)(2:330|(1:332))|289|(5:291|(1:293)(1:327)|294|295|(1:326)(4:(2:298|(1:303))(1:325)|(1:317)(1:309)|310|(3:312|313|314)(1:315)))(2:328|329))(1:333))|370|371|364|(0)(0)))(1:259)|262|263|(0)|370|371|364|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x065c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x065d, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0662, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0663, code lost:
    
        r5 = r21 ? 1 : 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:265:0x05e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0705 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x066a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x06f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:386:? A[SYNTHETIC] */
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
        u87 u87Var;
        int f1;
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
                k11 k11Var = (k11) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                k11Var.c(false);
                q0b.b2(twoStepVerificationActivity);
                return;
            case 1:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e S = LaunchActivity.S();
                c41 b0 = S != null ? c41.b0(S) : c41.Y();
                u31 q = runnable2 == null ? document != null ? b0.q(document, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document != null ? b0.r(document, charSequence, qf6.M0(2131749826, null), runnable2) : b0.K(R.raw.contact_check, charSequence, qf6.M0(2131749826, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 2:
                ((q0b) this.b).F1((qd) this.c, (u87) this.d);
                return;
            case 3:
                q0b q0bVar = (q0b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                String str2 = (String) this.d;
                long j3 = tL_starGiftUnique.gift_id;
                String str3 = tL_starGiftUnique.title;
                String n1 = q0bVar.n1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str4 = tL_starGiftUnique.slug;
                qd qdVar = new qd(3, null, a.b);
                qdVar.q(500L);
                TL_stars.getUniqueStarGiftValueInfo getuniquestargiftvalueinfo = new TL_stars.getUniqueStarGiftValueInfo();
                getuniquestargiftvalueinfo.slug = str4;
                ConnectionsManager.getInstance(q0bVar.a).sendRequest(getuniquestargiftvalueinfo, new yd7(q0bVar, qdVar, document2, str2, str3, n1, j3));
                return;
            case 4:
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
            case 5:
                c3b c3bVar = (c3b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                Runnable runnable3 = (Runnable) this.b;
                ArrayList arrayList = c3bVar.v;
                boolean[] zArr = c3bVar.r;
                boolean[] zArr2 = c3bVar.t;
                ArrayList[] arrayListArr = c3bVar.q;
                int i3 = c3bVar.a;
                boolean z5 = !c3bVar.e;
                c3bVar.c = System.currentTimeMillis();
                if (tLObject2 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                    boolean z6 = false;
                    ah7.s1(i3).k4(starsStatus.users, false);
                    ah7.s1(i3).d4(starsStatus.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr2[0]) {
                        j = 0;
                        z3 = false;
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
                            boolean[] zArr3 = c3bVar.u;
                            boolean z7 = (starsStatus.flags & 1) == 0;
                            zArr3[i5] = z7;
                            if (z7) {
                                zArr2[i5] = false;
                            }
                            c3bVar.s[i5] = zArr3[i5] ? null : starsStatus.next_offset;
                            i5++;
                        }
                        z3 = true;
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(starsStatus.subscriptions);
                        c3bVar.x = false;
                        c3bVar.w = starsStatus.subscriptions_next_offset;
                        c3bVar.y = (starsStatus.flags & 4) == 0;
                        z = true;
                    } else {
                        z = false;
                    }
                    long j5 = c3bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j5 != starsAmount.amount) {
                        z5 = true;
                    }
                    c3bVar.f = starsAmount;
                    c3bVar.g = j;
                    z2 = z3;
                } else {
                    z = false;
                    z2 = false;
                }
                c3bVar.d = false;
                c3bVar.e = true;
                if (z5) {
                    es7.f(i3).k(es7.z3, new Object[0]);
                }
                if (z2) {
                    es7.f(i3).k(es7.A3, new Object[0]);
                }
                if (z) {
                    es7.f(i3).k(es7.B3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 6:
                c3b c3bVar2 = (c3b) this.c;
                HashSet hashSet = (HashSet) this.d;
                Runnable runnable4 = (Runnable) this.b;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    c3bVar2.Q.remove(num);
                    c3bVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 7:
                boolean[] zArr4 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                ly0[] ly0VarArr = (ly0[]) this.d;
                zArr4[0] = false;
                pl.v1(editTextBoldCursor);
                ly0VarArr[0].dismiss();
                return;
            case 8:
                nab nabVar = (nab) this.b;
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
                                    ve4.g(e, z4);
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
                                                    ve4.g(e2, z8);
                                                }
                                            } else if (b2 == 31 && bArr[1] == -117) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e3) {
                                                    ve4.g(e3, true);
                                                }
                                                str = "tgs";
                                            } else {
                                                String lowerCase = new String(bArr).toLowerCase();
                                                if (lowerCase.startsWith("riff") && lowerCase.endsWith("webp")) {
                                                    try {
                                                        inputStream3.close();
                                                    } catch (Exception e4) {
                                                        ve4.g(e4, true);
                                                    }
                                                    str = "webp";
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            z4 = 1;
                                            ve4.g(e, z4);
                                            if (inputStream3 != null) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e6) {
                                                    Exception e7 = e6;
                                                    ve4.g(e7, z4);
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
                                            if (nabVar.I) {
                                                return;
                                            }
                                            wca wcaVar = new wca();
                                            wcaVar.e = equals;
                                            String q2 = MediaController.q((equals ? 64 : 512) << 10, uri, str);
                                            wcaVar.a = q2;
                                            if (q2 == null) {
                                                continue;
                                            } else {
                                                if (equals) {
                                                    wcaVar.d = "application/x-tgsticker";
                                                } else {
                                                    BitmapFactory.decodeFile(q2, options);
                                                    int i8 = options.outWidth;
                                                    if ((i8 == 512 && (i = options.outHeight) > 0 && i <= 512) || (options.outHeight == 512 && i8 > 0 && i8 <= 512)) {
                                                        wcaVar.d = "image/".concat(str);
                                                        wcaVar.c = true;
                                                    }
                                                }
                                                if (arrayList4 != null && arrayList4.size() == size2 && (arrayList4.get(i7) instanceof String)) {
                                                    wcaVar.b = (String) arrayList4.get(i7);
                                                } else {
                                                    wcaVar.b = "#️⃣";
                                                }
                                                arrayList5.add(wcaVar);
                                                if (arrayList5.size() >= 200) {
                                                    pl.e3(new jya((Object) nabVar, (Object) arrayList5, (Object) bool, (byte) 9));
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
                            } catch (Exception e8) {
                                ve4.g(e8, true);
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
                pl.e3(new jya((Object) nabVar, (Object) arrayList5, (Object) bool, (byte) 9));
                return;
            case 9:
                nab nabVar2 = (nab) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                nabVar2.O1 = arrayList6;
                if (arrayList6.isEmpty()) {
                    nabVar2.dismiss();
                    return;
                }
                nabVar2.j1.f();
                if (bool2.booleanValue()) {
                    nabVar2.P1 = new HashMap();
                    int size3 = nabVar2.O1.size();
                    for (int i9 = 0; i9 < size3; i9++) {
                        wca wcaVar2 = (wca) nabVar2.O1.get(i9);
                        nabVar2.P1.put(wcaVar2.a, wcaVar2);
                        qe4.H(nabVar2.a).j0(false, 67108864, wcaVar2.a, true);
                    }
                }
                nabVar2.O0();
                return;
            case 10:
                nab nabVar3 = (nab) this.b;
                String str7 = (String) this.c;
                wca wcaVar3 = (wca) this.d;
                if (nabVar3.I) {
                    return;
                }
                nabVar3.P1.remove(str7);
                if ("application/x-tgsticker".equals(wcaVar3.d)) {
                    wcaVar3.c = true;
                    int indexOf = nabVar3.O1.indexOf(wcaVar3);
                    if (indexOf >= 0) {
                        pd9 L = nabVar3.i1.L(indexOf);
                        if (L != null) {
                            ((r8b) L.a).setSticker(wcaVar3);
                        }
                    } else {
                        nabVar3.j1.f();
                    }
                } else {
                    nabVar3.H0(wcaVar3);
                }
                if (nabVar3.P1.isEmpty()) {
                    nabVar3.O0();
                    return;
                }
                return;
            case 11:
                nab nabVar4 = (nab) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                e eVar = nabVar4.B1;
                TLRPC.StickerSet stickerSet = nabVar4.I1.set;
                int i10 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error == null) {
                        if (nabVar4.Z1) {
                            u31.g(eVar, new g9b(nabVar4.r1.getContext(), nabVar4.I1, 1, 2, null, nabVar4.H0), 1500).j();
                        }
                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            iw6.d0(nabVar4.a).D1(eVar, true, i10, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                        }
                    } else {
                        Toast.makeText(nabVar4.getContext(), qf6.M0(2131751062, null), 0).show();
                    }
                } catch (Exception e9) {
                    ve4.g(e9, true);
                }
                iw6.d0(nabVar4.a).c1(i10, false, true);
                return;
            case 12:
                nab nabVar5 = (nab) this.b;
                String str8 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLRPC.TL_stickers_checkShortName tL_stickers_checkShortName = new TLRPC.TL_stickers_checkShortName();
                tL_stickers_checkShortName.short_name = str8;
                nabVar5.f2 = ConnectionsManager.getInstance(nabVar5.a).sendRequest(tL_stickers_checkShortName, new ts8(nabVar5, str8, textView, (byte) 22), 2);
                return;
            case 13:
                tab tabVar = (tab) this.b;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) this.c;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str9 = tL_messages_searchStickerSets.q;
                uab uabVar = tabVar.a;
                String str10 = uabVar.S;
                pbc pbcVar = uabVar.e;
                if (str9.equals(str10)) {
                    tabVar.a();
                    pbcVar.b.h.getProgressDrawable().e = false;
                    uabVar.O = 0;
                    pbcVar.b(true);
                    uabVar.F.addAll(tL_messages_foundStickerSets.sets);
                    uabVar.f();
                    return;
                }
                return;
            case 14:
                xbb xbbVar = (xbb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                int i11 = xbbVar.a;
                xbbVar.R = true;
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    xbbVar.S = null;
                    es7.f(i11).k(es7.c3, new Object[0]);
                    return;
                } else if (!(tLObject4 instanceof TL_stories.canSendStoryCount)) {
                    xbbVar.m(tL_error2);
                    return;
                } else {
                    xbbVar.S = new ky(1, ((TL_stories.canSendStoryCount) tLObject4).count_remains, -1L);
                    es7.f(i11).k(es7.c3, new Object[0]);
                    return;
                }
            case 15:
                kbb kbbVar = (kbb) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                Runnable runnable5 = (Runnable) this.b;
                nbb nbbVar = kbbVar.q;
                ArrayList arrayList7 = kbbVar.G;
                ArrayList arrayList8 = kbbVar.i;
                ArrayList arrayList9 = kbbVar.H;
                kbbVar.F = 0;
                kbbVar.C = false;
                kbbVar.D = true;
                kbbVar.r = true;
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
                    u87 u87Var2 = new u87(kbbVar.c, new jbb(kbbVar, kbbVar.d, botpreviewmedia));
                    int i14 = 0;
                    while (true) {
                        if (i14 >= arrayList12.size()) {
                            u87Var = null;
                        } else if (ah7.s0(((u87) arrayList12.get(i14)).l.media, botpreviewmedia.media)) {
                            u87Var = (u87) arrayList12.get(i14);
                        } else {
                            i14++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = u87Var2.l;
                    TLRPC.Message message = u87Var2.k;
                    if (u87Var == null) {
                        f1 = kbbVar.I;
                        kbbVar.I = f1 + 1;
                    } else {
                        f1 = u87Var.f1();
                    }
                    message.id = f1;
                    storyItem2.id = f1;
                    u87Var2.j = kbbVar;
                    u87Var2.r0(false);
                    if (arrayList9.isEmpty()) {
                        arrayList9.add(new ArrayList());
                    }
                    ((ArrayList) arrayList9.get(0)).add(Integer.valueOf(u87Var2.f1()));
                    arrayList8.add(u87Var2);
                }
                pl.r(nbbVar);
                pl.e3(nbbVar);
                if (runnable5 != null) {
                    pl.e3(runnable5);
                    return;
                }
                return;
            case 16:
                kbb kbbVar2 = (kbb) this.b;
                jbb jbbVar = (jbb) this.c;
                tt ttVar = (tt) this.d;
                ArrayList arrayList13 = kbbVar2.i;
                while (i2 < arrayList13.size()) {
                    u87 u87Var3 = (u87) arrayList13.get(i2);
                    if (u87Var3 != null && (storyItem = u87Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = jbbVar.media;
                        TLRPC.Document document3 = messageMedia2.document;
                        if (document3 != null) {
                            TLRPC.Document document4 = messageMedia.document;
                            if (document4 == null) {
                                continue;
                            } else if (document4.id == document3.id) {
                                ttVar.a((jbb) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            ttVar.a((jbb) storyItem);
                            return;
                        }
                    }
                    i2++;
                }
                ttVar.a(null);
                return;
            case 17:
                ldb ldbVar = (ldb) this.b;
                mo3 mo3Var = (mo3) this.c;
                long[] jArr = (long[]) this.d;
                if (ldbVar.t == null || ldbVar.x == null) {
                    return;
                }
                if (DictationAsr.A(mo3Var)) {
                    DictationAsr.Q(jArr);
                    ldbVar.t.e(jArr[0], jArr[1], true);
                    return;
                } else {
                    if (DictationAsr.z(mo3Var)) {
                        ldbVar.j();
                        return;
                    }
                    return;
                }
            case 18:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                aya ayaVar = (aya) this.d;
                while (i2 < strArr.length) {
                    String str11 = strArr[i2];
                    if (str11 != null) {
                        AnimatedFileNative.d(str11, iArr[i2], 0L);
                    }
                    i2++;
                }
                pl.e3(ayaVar);
                return;
            case 19:
                String str12 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                aya ayaVar2 = (aya) this.d;
                AnimatedFileNative.d(str12, iArr2[0], 0L);
                pl.e3(ayaVar2);
                return;
            case 20:
                nfb nfbVar = (nfb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ah7 ah7Var = (ah7) this.d;
                sfb sfbVar = nfbVar.a0;
                nfbVar.w.setLoading(false);
                if (tLObject6 != null) {
                    int i15 = sfb.T1;
                    ArrayList D0 = sfbVar.D0();
                    for (int i16 = 0; i16 < D0.size(); i16++) {
                        TLRPC.User user = (TLRPC.User) D0.get(i16);
                        if (user != null && (contains = nfbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i17 = user.flags2;
                            user.flags2 = contains ? i17 | 4 : i17 & (-5);
                            ah7Var.j4(user, false, false);
                        }
                    }
                }
                sfbVar.A0();
                if (sfbVar.P1) {
                    sfbVar.B0(new qfb(1, sfbVar.a, (ArrayList) null), new ab8(sfbVar, b), false);
                    return;
                } else {
                    sfbVar.A0();
                    sfbVar.h1.D(0);
                    return;
                }
            case 21:
                ohb ohbVar = (ohb) this.b;
                ((wdb) this.c).O0 = (File) this.d;
                kgb kgbVar = ohbVar.e1;
                if (kgbVar != null) {
                    kgbVar.b.g3.O(false);
                    return;
                }
                return;
            case 22:
                ohb ohbVar2 = (ohb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                Runnable runnable6 = (Runnable) this.b;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), ohbVar2.C0.getMatrix(), true);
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
                pl.e3(runnable6);
                return;
            case 23:
                yhb yhbVar = (yhb) this.b;
                qbb qbbVar = (qbb) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                hib hibVar = yhbVar.d;
                hibVar.o0.D(hibVar.h, qbbVar.d, arrayList14);
                return;
            case 24:
                ((MediaBrowserService.Result) ((bq6) this.c).b).sendResult(((bqb) this.b).d((String) this.d));
                return;
            case 25:
                ((aqb) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 26:
                vtb vtbVar = (vtb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                vtb vtbVar2 = (vtb) this.d;
                if (!(tLObject7 instanceof TLRPC.TL_wallPaper)) {
                    vtbVar.r();
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject7;
                vtbVar.h0 = qe4.s(null, tL_wallPaper.document);
                es7.f(vtbVar.F).a(vtbVar, es7.Y1);
                es7.f(vtbVar.F).a(vtbVar, es7.Z1);
                qe4.H(vtbVar2.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                return;
            case 27:
                ((uwb) this.b).c0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 28:
                uwb uwbVar = (uwb) this.b;
                String str13 = (String) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                uwbVar.y = 0;
                String str14 = uwbVar.E;
                if (str14 == null || !str14.equals(str13)) {
                    return;
                }
                if (tL_error3 == null || !("THEME_SLUG_INVALID".equals(tL_error3.text) || "THEME_SLUG_OCCUPIED".equals(tL_error3.text))) {
                    uwbVar.f0(wtb.w6, qf6.a0("SetUrlAvailable", null, 2131745221, str13));
                    return;
                } else {
                    uwbVar.f0(wtb.p7, qf6.M0(2131745219, null));
                    return;
                }
            default:
                f fVar2 = (f) this.b;
                vtb vtbVar3 = (vtb) this.c;
                vtbVar3.f = !vtbVar3.b((File) this.d, vtbVar3.c);
                pl.e3(new ieb((Object) fVar2, (Object) vtbVar3, (byte) 16));
                return;
        }
    }

    public /* synthetic */ jya(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ jya(Object obj, Object obj2, Runnable runnable, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = runnable;
    }
}
