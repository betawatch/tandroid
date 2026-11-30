// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import android.widget.TextView;
import android.widget.Toast;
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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dva(kxa kxaVar, Runnable runnable, m01 m01Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 0;
        this.b = runnable;
        this.c = m01Var;
        this.d = twoStepVerificationActivity;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:254|(3:255|256|257)|258|(3:389|390|(9:392|261|262|263|(4:265|266|(2:337|(2:349|(3:353|354|355))(3:343|344|345))(3:282|283|284)|(4:286|(1:288)(2:330|(1:332))|289|(5:291|(1:293)(1:327)|294|295|(1:326)(4:(2:298|(1:303))(1:325)|(1:317)(1:309)|310|(3:312|313|314)(1:315)))(2:328|329))(1:333))|370|371|364|(0)(0)))|260|261|262|263|(0)|370|371|364|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x065b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x065c, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0661, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0662, code lost:
    
        r6 = r22 ? 1 : 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:265:0x05df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0702 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0669 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x06f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        Throwable th;
        InputStream inputStream;
        InputStream inputStream2;
        boolean z4;
        InputStream inputStream3;
        File file;
        String str;
        int i;
        byte[] bArr;
        y57 y57Var;
        int e1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        char c = 2;
        long j2 = 0;
        int i2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                Runnable runnable = (Runnable) this.b;
                m01 m01Var = (m01) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                m01Var.c(false);
                kxa.h2(twoStepVerificationActivity);
                return;
            case 1:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e S = LaunchActivity.S();
                e31 b0 = S != null ? e31.b0(S) : e31.Y();
                w21 q = runnable2 == null ? document != null ? b0.q(document, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document != null ? b0.r(document, charSequence, sc6.M0(2131749826, null), runnable2) : b0.K(R.raw.contact_check, charSequence, sc6.M0(2131749826, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 2:
                ((kxa) this.b).L1((hd) this.c, (y57) this.d);
                return;
            case 3:
                kxa kxaVar = (kxa) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                String str2 = (String) this.d;
                long j3 = tL_starGiftUnique.gift_id;
                String str3 = tL_starGiftUnique.title;
                String t1 = kxaVar.t1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str4 = tL_starGiftUnique.slug;
                hd hdVar = new hd(3, null, a.b);
                hdVar.q(500L);
                TL_stars.getUniqueStarGiftValueInfo getuniquestargiftvalueinfo = new TL_stars.getUniqueStarGiftValueInfo();
                getuniquestargiftvalueinfo.slug = str4;
                ConnectionsManager.getInstance(kxaVar.a).sendRequest(getuniquestargiftvalueinfo, new cb7(kxaVar, hdVar, document2, str2, str3, t1, j3));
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
                wza wzaVar = (wza) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                Runnable runnable3 = (Runnable) this.b;
                ArrayList arrayList = wzaVar.v;
                boolean[] zArr = wzaVar.r;
                boolean[] zArr2 = wzaVar.t;
                ArrayList[] arrayListArr = wzaVar.q;
                int i3 = wzaVar.a;
                boolean z5 = !wzaVar.e;
                wzaVar.c = System.currentTimeMillis();
                if (tLObject2 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                    boolean z6 = false;
                    ce7.s1(i3).j4(starsStatus.users, false);
                    ce7.s1(i3).c4(starsStatus.chats, false);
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
                            boolean[] zArr3 = wzaVar.u;
                            boolean z7 = (starsStatus.flags & 1) == 0;
                            zArr3[i5] = z7;
                            if (z7) {
                                zArr2[i5] = false;
                            }
                            wzaVar.s[i5] = zArr3[i5] ? null : starsStatus.next_offset;
                            i5++;
                        }
                        z3 = true;
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(starsStatus.subscriptions);
                        wzaVar.x = false;
                        wzaVar.w = starsStatus.subscriptions_next_offset;
                        wzaVar.y = (starsStatus.flags & 4) == 0;
                        z = true;
                    } else {
                        z = false;
                    }
                    long j5 = wzaVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j5 != starsAmount.amount) {
                        z5 = true;
                    }
                    wzaVar.f = starsAmount;
                    wzaVar.g = j;
                    z2 = z3;
                } else {
                    z = false;
                    z2 = false;
                }
                wzaVar.d = false;
                wzaVar.e = true;
                if (z5) {
                    ep7.f(i3).k(ep7.A3, new Object[0]);
                }
                if (z2) {
                    ep7.f(i3).k(ep7.B3, new Object[0]);
                }
                if (z) {
                    ep7.f(i3).k(ep7.C3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 6:
                wza wzaVar2 = (wza) this.c;
                HashSet hashSet = (HashSet) this.d;
                Runnable runnable4 = (Runnable) this.b;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    wzaVar2.Q.remove(num);
                    wzaVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 7:
                boolean[] zArr4 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                nx0[] nx0VarArr = (nx0[]) this.d;
                zArr4[0] = false;
                gl.u1(editTextBoldCursor);
                nx0VarArr[0].dismiss();
                return;
            case 8:
                i7b i7bVar = (i7b) this.b;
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
                    char c2 = c;
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        String[] strArr = MediaController.W1;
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
                                    file = new File(uri.getPath());
                                } catch (Exception e) {
                                    e = e;
                                    z4 = b;
                                    inputStream3 = inputStream2;
                                    yc4.g(e, z4);
                                    if (inputStream3 != null) {
                                    }
                                    str = null;
                                    if (str != null) {
                                    }
                                    i7++;
                                    c = c2;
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
                                            if (b2 == -119 && bArr[z8 ? 1 : 0] == 80 && bArr[c2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                str = "png";
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e2) {
                                                    yc4.g(e2, z8);
                                                }
                                            } else if (b2 == 31 && bArr[1] == -117) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e3) {
                                                    yc4.g(e3, true);
                                                }
                                                str = "tgs";
                                            } else {
                                                String lowerCase = new String(bArr).toLowerCase();
                                                if (lowerCase.startsWith("riff") && lowerCase.endsWith("webp")) {
                                                    try {
                                                        inputStream3.close();
                                                    } catch (Exception e4) {
                                                        yc4.g(e4, true);
                                                    }
                                                    str = "webp";
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            z4 = 1;
                                            yc4.g(e, z4);
                                            if (inputStream3 != null) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e6) {
                                                    Exception e7 = e6;
                                                    yc4.g(e7, z4);
                                                    str = null;
                                                    if (str != null) {
                                                    }
                                                    i7++;
                                                    c = c2;
                                                    b = 1;
                                                }
                                            }
                                            str = null;
                                            if (str != null) {
                                            }
                                            i7++;
                                            c = c2;
                                            b = 1;
                                        }
                                        if (str != null) {
                                            boolean equals = "tgs".equals(str);
                                            if (bool == null) {
                                                bool = Boolean.valueOf(equals);
                                            } else if (bool.booleanValue() != equals) {
                                                continue;
                                            }
                                            if (i7bVar.J) {
                                                return;
                                            }
                                            w9a w9aVar = new w9a();
                                            w9aVar.e = equals;
                                            String q2 = MediaController.q((equals ? 64 : 512) << 10, uri, str);
                                            w9aVar.a = q2;
                                            if (q2 == null) {
                                                continue;
                                            } else {
                                                if (equals) {
                                                    w9aVar.d = "application/x-tgsticker";
                                                } else {
                                                    BitmapFactory.decodeFile(q2, options);
                                                    int i8 = options.outWidth;
                                                    if ((i8 == 512 && (i = options.outHeight) > 0 && i <= 512) || (options.outHeight == 512 && i8 > 0 && i8 <= 512)) {
                                                        w9aVar.d = "image/".concat(str);
                                                        w9aVar.c = true;
                                                    }
                                                }
                                                if (arrayList4 != null && arrayList4.size() == size2 && (arrayList4.get(i7) instanceof String)) {
                                                    w9aVar.b = (String) arrayList4.get(i7);
                                                } else {
                                                    w9aVar.b = "#️⃣";
                                                }
                                                arrayList5.add(w9aVar);
                                                if (arrayList5.size() >= 200) {
                                                    gl.d3(new dva((Object) i7bVar, (Object) arrayList5, (Object) bool, (byte) 9));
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
                                yc4.g(e8, true);
                                throw th;
                            }
                        }
                        inputStream3 = inputStream2;
                        boolean z82 = b;
                    }
                    i7++;
                    c = c2;
                    b = 1;
                }
                gl.d3(new dva((Object) i7bVar, (Object) arrayList5, (Object) bool, (byte) 9));
                return;
            case 9:
                i7b i7bVar2 = (i7b) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                i7bVar2.S1 = arrayList6;
                if (arrayList6.isEmpty()) {
                    i7bVar2.dismiss();
                    return;
                }
                i7bVar2.n1.f();
                if (bool2.booleanValue()) {
                    i7bVar2.T1 = new HashMap();
                    int size3 = i7bVar2.S1.size();
                    for (int i9 = 0; i9 < size3; i9++) {
                        w9a w9aVar2 = (w9a) i7bVar2.S1.get(i9);
                        i7bVar2.T1.put(w9aVar2.a, w9aVar2);
                        tc4.H(i7bVar2.a).i0(false, 67108864, w9aVar2.a, true);
                    }
                }
                i7bVar2.U0();
                return;
            case 10:
                i7b i7bVar3 = (i7b) this.b;
                String str7 = (String) this.c;
                w9a w9aVar3 = (w9a) this.d;
                if (i7bVar3.J) {
                    return;
                }
                i7bVar3.T1.remove(str7);
                if ("application/x-tgsticker".equals(w9aVar3.d)) {
                    w9aVar3.c = true;
                    int indexOf = i7bVar3.S1.indexOf(w9aVar3);
                    if (indexOf >= 0) {
                        na9 L = i7bVar3.m1.L(indexOf);
                        if (L != null) {
                            ((m5b) L.a).setSticker(w9aVar3);
                        }
                    } else {
                        i7bVar3.n1.f();
                    }
                } else {
                    i7bVar3.N0(w9aVar3);
                }
                if (i7bVar3.T1.isEmpty()) {
                    i7bVar3.U0();
                    return;
                }
                return;
            case 11:
                i7b i7bVar4 = (i7b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                e eVar = i7bVar4.F1;
                TLRPC.StickerSet stickerSet = i7bVar4.M1.set;
                int i10 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error == null) {
                        if (i7bVar4.d2) {
                            w21.g(eVar, new b6b(i7bVar4.v1.getContext(), i7bVar4.M1, 1, 2, null, i7bVar4.J0), 1500).j();
                        }
                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            ot6.d0(i7bVar4.a).D1(eVar, true, i10, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                        }
                    } else {
                        Toast.makeText(i7bVar4.getContext(), sc6.M0(2131751062, null), 0).show();
                    }
                } catch (Exception e9) {
                    yc4.g(e9, true);
                }
                ot6.d0(i7bVar4.a).c1(i10, false, true);
                return;
            case 12:
                i7b i7bVar5 = (i7b) this.b;
                String str8 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLRPC.TL_stickers_checkShortName tL_stickers_checkShortName = new TLRPC.TL_stickers_checkShortName();
                tL_stickers_checkShortName.short_name = str8;
                i7bVar5.j2 = ConnectionsManager.getInstance(i7bVar5.a).sendRequest(tL_stickers_checkShortName, new qp8(i7bVar5, str8, textView, (byte) 22), 2);
                return;
            case 13:
                o7b o7bVar = (o7b) this.b;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) this.c;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str9 = tL_messages_searchStickerSets.q;
                p7b p7bVar = o7bVar.a;
                String str10 = p7bVar.S;
                h8c h8cVar = p7bVar.e;
                if (str9.equals(str10)) {
                    o7bVar.a();
                    h8cVar.b.h.getProgressDrawable().e = false;
                    p7bVar.O = 0;
                    h8cVar.b(true);
                    p7bVar.F.addAll(tL_messages_foundStickerSets.sets);
                    p7bVar.f();
                    return;
                }
                return;
            case 14:
                s8b s8bVar = (s8b) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                int i11 = s8bVar.a;
                s8bVar.R = true;
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    s8bVar.S = null;
                    ep7.f(i11).k(ep7.d3, new Object[0]);
                    return;
                } else if (!(tLObject4 instanceof TL_stories.canSendStoryCount)) {
                    s8bVar.m(tL_error2);
                    return;
                } else {
                    s8bVar.S = new wx(1, ((TL_stories.canSendStoryCount) tLObject4).count_remains, -1L);
                    ep7.f(i11).k(ep7.d3, new Object[0]);
                    return;
                }
            case 15:
                f8b f8bVar = (f8b) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                Runnable runnable5 = (Runnable) this.b;
                i8b i8bVar = f8bVar.q;
                ArrayList arrayList7 = f8bVar.G;
                ArrayList arrayList8 = f8bVar.i;
                ArrayList arrayList9 = f8bVar.H;
                f8bVar.F = 0;
                f8bVar.C = false;
                f8bVar.D = true;
                f8bVar.r = true;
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
                    y57 y57Var2 = new y57(f8bVar.c, new e8b(f8bVar, f8bVar.d, botpreviewmedia));
                    int i14 = 0;
                    while (true) {
                        if (i14 >= arrayList12.size()) {
                            y57Var = null;
                        } else if (ce7.s0(((y57) arrayList12.get(i14)).l.media, botpreviewmedia.media)) {
                            y57Var = (y57) arrayList12.get(i14);
                        } else {
                            i14++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = y57Var2.l;
                    TLRPC.Message message = y57Var2.k;
                    if (y57Var == null) {
                        e1 = f8bVar.I;
                        f8bVar.I = e1 + 1;
                    } else {
                        e1 = y57Var.e1();
                    }
                    message.id = e1;
                    storyItem2.id = e1;
                    y57Var2.j = f8bVar;
                    y57Var2.r0(false);
                    if (arrayList9.isEmpty()) {
                        arrayList9.add(new ArrayList());
                    }
                    ((ArrayList) arrayList9.get(0)).add(Integer.valueOf(y57Var2.e1()));
                    arrayList8.add(y57Var2);
                }
                gl.r(i8bVar);
                gl.d3(i8bVar);
                if (runnable5 != null) {
                    gl.d3(runnable5);
                    return;
                }
                return;
            case 16:
                f8b f8bVar2 = (f8b) this.b;
                e8b e8bVar = (e8b) this.c;
                ft ftVar = (ft) this.d;
                ArrayList arrayList13 = f8bVar2.i;
                while (i2 < arrayList13.size()) {
                    y57 y57Var3 = (y57) arrayList13.get(i2);
                    if (y57Var3 != null && (storyItem = y57Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = e8bVar.media;
                        TLRPC.Document document3 = messageMedia2.document;
                        if (document3 != null) {
                            TLRPC.Document document4 = messageMedia.document;
                            if (document4 == null) {
                                continue;
                            } else if (document4.id == document3.id) {
                                ftVar.a((e8b) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            ftVar.a((e8b) storyItem);
                            return;
                        }
                    }
                    i2++;
                }
                ftVar.a(null);
                return;
            case 17:
                gab gabVar = (gab) this.b;
                xm3 xm3Var = (xm3) this.c;
                long[] jArr = (long[]) this.d;
                if (gabVar.t == null || gabVar.x == null) {
                    return;
                }
                xm3[] xm3VarArr = DictationAsr.a;
                if (xm3Var != null && xm3Var.j) {
                    DictationAsr.L(jArr);
                    gabVar.t.e(jArr[0], jArr[1], true);
                    return;
                } else {
                    if (DictationAsr.z(xm3Var)) {
                        gabVar.j();
                        return;
                    }
                    return;
                }
            case 18:
                String[] strArr2 = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                uua uuaVar = (uua) this.d;
                while (i2 < strArr2.length) {
                    String str11 = strArr2[i2];
                    if (str11 != null) {
                        AnimatedFileNative.d(str11, iArr[i2], 0L);
                    }
                    i2++;
                }
                gl.d3(uuaVar);
                return;
            case 19:
                String str12 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                uua uuaVar2 = (uua) this.d;
                AnimatedFileNative.d(str12, iArr2[0], 0L);
                gl.d3(uuaVar2);
                return;
            case 20:
                jcb jcbVar = (jcb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ce7 ce7Var = (ce7) this.d;
                ocb ocbVar = jcbVar.a0;
                jcbVar.w.setLoading(false);
                if (tLObject6 != null) {
                    int i15 = ocb.X1;
                    ArrayList J0 = ocbVar.J0();
                    for (int i16 = 0; i16 < J0.size(); i16++) {
                        TLRPC.User user = (TLRPC.User) J0.get(i16);
                        if (user != null && (contains = jcbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i17 = user.flags2;
                            user.flags2 = contains ? i17 | 4 : i17 & (-5);
                            ce7Var.i4(user, false, false);
                        }
                    }
                }
                ocbVar.G0();
                if (ocbVar.T1) {
                    ocbVar.H0(new mcb(1, ocbVar.a, (ArrayList) null), new z78(ocbVar, b), false);
                    return;
                } else {
                    ocbVar.G0();
                    ocbVar.l1.F(0);
                    return;
                }
            case 21:
                jeb jebVar = (jeb) this.b;
                ((rab) this.c).O0 = (File) this.d;
                fdb fdbVar = jebVar.e1;
                if (fdbVar != null) {
                    fdbVar.b.g3.O(false);
                    return;
                }
                return;
            case 22:
                jeb jebVar2 = (jeb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                Runnable runnable6 = (Runnable) this.b;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), jebVar2.C0.getMatrix(), true);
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
                gl.d3(runnable6);
                return;
            case 23:
                teb tebVar = (teb) this.b;
                l8b l8bVar = (l8b) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                cfb cfbVar = tebVar.d;
                cfbVar.o0.D(cfbVar.h, l8bVar.d, arrayList14);
                return;
            case 24:
                ((MediaBrowserService.Result) ((gn6) this.c).b).sendResult(((smb) this.b).d((String) this.d));
                return;
            case 25:
                ((rmb) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 26:
                oqb oqbVar = (oqb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                oqb oqbVar2 = (oqb) this.d;
                if (!(tLObject7 instanceof TLRPC.TL_wallPaper)) {
                    oqbVar.r();
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject7;
                oqbVar.h0 = tc4.s(null, tL_wallPaper.document);
                ep7.f(oqbVar.F).a(oqbVar, ep7.Y1);
                ep7.f(oqbVar.F).a(oqbVar, ep7.Z1);
                tc4.H(oqbVar2.F).Y(tL_wallPaper.document, tL_wallPaper, 1, 1);
                return;
            case 27:
                ((ntb) this.b).a0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 28:
                ntb ntbVar = (ntb) this.b;
                String str13 = (String) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                ntbVar.y = 0;
                String str14 = ntbVar.E;
                if (str14 == null || !str14.equals(str13)) {
                    return;
                }
                if (tL_error3 == null || !("THEME_SLUG_INVALID".equals(tL_error3.text) || "THEME_SLUG_OCCUPIED".equals(tL_error3.text))) {
                    ntbVar.d0(pqb.w6, sc6.a0("SetUrlAvailable", null, 2131745228, str13));
                    return;
                } else {
                    ntbVar.d0(pqb.p7, sc6.M0(2131745226, null));
                    return;
                }
            default:
                f fVar2 = (f) this.b;
                oqb oqbVar3 = (oqb) this.c;
                oqbVar3.f = !oqbVar3.b((File) this.d, oqbVar3.c);
                gl.d3(new pbb((Object) fVar2, (Object) oqbVar3, (byte) 14));
                return;
        }
    }

    public /* synthetic */ dva(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ dva(Object obj, Object obj2, Runnable runnable, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = runnable;
    }
}
