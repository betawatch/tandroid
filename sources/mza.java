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
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mza(d2b d2bVar, Runnable runnable, k11 k11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 2;
        this.b = runnable;
        this.c = k11Var;
        this.d = twoStepVerificationActivity;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:235|(3:236|237|238)|239|240|(6:380|381|382|383|384|(9:386|244|245|246|(6:305|306|(3:308|309|(3:333|334|(4:346|347|348|(4:253|(1:255)(2:297|(1:299))|256|(5:258|(1:260)(1:294)|261|262|(1:293)(4:(2:265|(1:270))(1:292)|(1:284)(1:276)|277|(3:279|280|281)(1:282)))(2:295|296))(1:300))))(1:361)|311|(2:323|(3:327|328|329))(3:317|318|319)|(0)(0))(1:248)|249|250|251|(0)(0)))(1:242)|243|244|245|246|(0)(0)|249|250|251|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(6:380|381|382|383|384|(9:386|244|245|246|(6:305|306|(3:308|309|(3:333|334|(4:346|347|348|(4:253|(1:255)(2:297|(1:299))|256|(5:258|(1:260)(1:294)|261|262|(1:293)(4:(2:265|(1:270))(1:292)|(1:284)(1:276)|277|(3:279|280|281)(1:282)))(2:295|296))(1:300))))(1:361)|311|(2:323|(3:327|328|329))(3:317|318|319)|(0)(0))(1:248)|249|250|251|(0)(0)))(1:242)|245|246|(0)(0)|249|250|251|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0601, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0602, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0607, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0608, code lost:
    
        r25 = r15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0579 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0611 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x06a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:379:? A[SYNTHETIC] */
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
        int i;
        Throwable th;
        InputStream inputStream;
        InputStream inputStream2;
        byte b;
        InputStream inputStream3;
        File file;
        boolean z4;
        String str;
        int i2;
        byte[] bArr;
        byte b2;
        e97 e97Var;
        int f1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        char c2 = 7;
        char c3 = 2;
        long j2 = 0;
        byte b3 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                d2b d2bVar = (d2b) this.b;
                k11 k11Var = (k11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                k11Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                d2bVar.W1.setResellPrice(wj.j(0L, xj.a));
                i09 i09Var = d2bVar.e3;
                if (i09Var != null) {
                    i09Var.run();
                }
                d2bVar.j().Q(R.raw.contact_check, 36, ag6.a0(null, null, 2131749973, d2bVar.n1())).j();
                return;
            case 1:
                d2b d2bVar2 = (d2b) this.b;
                k11 k11Var2 = (k11) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                k11Var2.c(false);
                d2bVar2.j().g0(tL_error, false);
                return;
            case 2:
                Runnable runnable = (Runnable) this.b;
                k11 k11Var3 = (k11) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                k11Var3.c(false);
                d2b.b2(twoStepVerificationActivity);
                return;
            case 3:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e S = LaunchActivity.S();
                c41 b0 = S != null ? c41.b0(S) : c41.Y();
                u31 q = runnable2 == null ? document != null ? b0.q(document, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document != null ? b0.r(document, charSequence, ag6.M0(2131749826, null), runnable2) : b0.K(R.raw.contact_check, charSequence, ag6.M0(2131749826, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 4:
                ((d2b) this.b).F1((qd) this.c, (e97) this.d);
                return;
            case 5:
                d2b d2bVar3 = (d2b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                String str2 = (String) this.c;
                long j3 = tL_starGiftUnique2.gift_id;
                String str3 = tL_starGiftUnique2.title;
                String n1 = d2bVar3.n1();
                TLRPC.Document document2 = tL_starGiftUnique2.getDocument();
                String str4 = tL_starGiftUnique2.slug;
                qd qdVar = new qd(3, null, a.b);
                qdVar.q(500L);
                TL_stars.getUniqueStarGiftValueInfo getuniquestargiftvalueinfo = new TL_stars.getUniqueStarGiftValueInfo();
                getuniquestargiftvalueinfo.slug = str4;
                ConnectionsManager.getInstance(d2bVar3.a).sendRequest(getuniquestargiftvalueinfo, new ie7(d2bVar3, qdVar, document2, str2, str3, n1, j3));
                return;
            case 6:
                TLObject tLObject = (TLObject) this.b;
                f fVar = (f) this.c;
                String str5 = (String) this.d;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.StarGift starGift = ((TL_stars.TL_payments_uniqueStarGift) tLObject).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                        Long valueOf = Long.valueOf(tL_starGiftUnique3.gift_id);
                        String str6 = tL_starGiftUnique3.title;
                        if (str6 != null) {
                            str5 = str6;
                        }
                        fVar.a(valueOf, str5);
                        return;
                    }
                }
                fVar.a(0L, str5);
                return;
            case 7:
                o4b o4bVar = (o4b) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList = o4bVar.v;
                boolean[] zArr = o4bVar.r;
                boolean[] zArr2 = o4bVar.t;
                ArrayList[] arrayListArr = o4bVar.q;
                int i4 = o4bVar.a;
                boolean z5 = !o4bVar.e;
                o4bVar.c = System.currentTimeMillis();
                if (tLObject2 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                    boolean z6 = false;
                    kh7.s1(i4).k4(starsStatus.users, false);
                    kh7.s1(i4).d4(starsStatus.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr2[0]) {
                        j = 0;
                        z3 = false;
                    } else {
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = starsStatus.history;
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            TL_stars.StarsTransaction starsTransaction = arrayList2.get(i5);
                            i5++;
                            TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                            arrayListArr[z6 ? 1 : 0].add(starsTransaction2);
                            long j4 = j2;
                            arrayListArr[starsTransaction2.amount.amount > j4 ? (char) 1 : (char) 2].add(starsTransaction2);
                            j2 = j4;
                            z6 = false;
                        }
                        j = j2;
                        int i6 = 0;
                        for (int i7 = 3; i6 < i7; i7 = 3) {
                            zArr[i6] = !arrayListArr[i6].isEmpty() || zArr[i6];
                            boolean[] zArr3 = o4bVar.u;
                            boolean z7 = (starsStatus.flags & 1) == 0;
                            zArr3[i6] = z7;
                            if (z7) {
                                zArr2[i6] = false;
                            }
                            o4bVar.s[i6] = zArr3[i6] ? null : starsStatus.next_offset;
                            i6++;
                        }
                        z3 = true;
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(starsStatus.subscriptions);
                        o4bVar.x = false;
                        o4bVar.w = starsStatus.subscriptions_next_offset;
                        o4bVar.y = (starsStatus.flags & 4) == 0;
                        z = true;
                    } else {
                        z = false;
                    }
                    long j5 = o4bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j5 != starsAmount.amount) {
                        z5 = true;
                    }
                    o4bVar.f = starsAmount;
                    o4bVar.g = j;
                    z2 = z3;
                } else {
                    z = false;
                    z2 = false;
                }
                o4bVar.d = false;
                o4bVar.e = true;
                if (z5) {
                    rt7.f(i4).k(rt7.B3, new Object[0]);
                }
                if (z2) {
                    rt7.f(i4).k(rt7.C3, new Object[0]);
                }
                if (z) {
                    rt7.f(i4).k(rt7.D3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 8:
                o4b o4bVar2 = (o4b) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    o4bVar2.Q.remove(num);
                    o4bVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 9:
                boolean[] zArr4 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                ly0[] ly0VarArr = (ly0[]) this.d;
                zArr4[0] = false;
                pl.v1(editTextBoldCursor);
                ly0VarArr[0].dismiss();
                return;
            case 10:
                zbb zbbVar = (zbb) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size2 = arrayList3.size();
                int i8 = 0;
                Boolean bool = null;
                while (i8 < size2) {
                    Object obj = arrayList3.get(i8);
                    char c4 = c2;
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.W1;
                        c = c3;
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
                                    try {
                                        b = b3;
                                        try {
                                            file = new File(uri.getPath());
                                        } catch (Exception e) {
                                            e = e;
                                            i = i3;
                                            inputStream3 = inputStream2;
                                            z4 = b;
                                            ef4.g(e, z4);
                                            if (inputStream3 != null) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    ef4.g(e, z4);
                                                    str = null;
                                                    if (str != null) {
                                                    }
                                                    i8++;
                                                    c2 = c4;
                                                    c3 = c;
                                                    i3 = i;
                                                    b3 = 1;
                                                }
                                            }
                                            str = null;
                                            if (str != null) {
                                            }
                                            i8++;
                                            c2 = c4;
                                            c3 = c;
                                            i3 = i;
                                            b3 = 1;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        inputStream = inputStream2;
                                        if (inputStream == null) {
                                            throw th;
                                        }
                                        try {
                                            inputStream.close();
                                            throw th;
                                        } catch (Exception e3) {
                                            ef4.g(e3, true);
                                            throw th;
                                        }
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    b = b3;
                                }
                                if (file.exists()) {
                                    inputStream3 = new FileInputStream(file);
                                    bArr = new byte[12];
                                    if (inputStream3.read(bArr, i3, 12) != 12) {
                                        try {
                                            b2 = bArr[i3];
                                        } catch (Exception e5) {
                                            e = e5;
                                            i = i3;
                                        }
                                        if (b2 == -119) {
                                            i = i3;
                                            if (bArr[b] == 80) {
                                                try {
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    z4 = 1;
                                                    ef4.g(e, z4);
                                                    if (inputStream3 != null) {
                                                    }
                                                    str = null;
                                                    if (str != null) {
                                                    }
                                                    i8++;
                                                    c2 = c4;
                                                    c3 = c;
                                                    i3 = i;
                                                    b3 = 1;
                                                }
                                                if (bArr[c] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[c4] == 10) {
                                                    str = "png";
                                                    try {
                                                        inputStream3.close();
                                                    } catch (Exception e7) {
                                                        ef4.g(e7, b);
                                                    }
                                                    if (str != null) {
                                                        boolean equals = "tgs".equals(str);
                                                        if (bool == null) {
                                                            bool = Boolean.valueOf(equals);
                                                        } else if (bool.booleanValue() != equals) {
                                                            continue;
                                                        }
                                                        if (zbbVar.I) {
                                                            return;
                                                        }
                                                        dea deaVar = new dea();
                                                        deaVar.e = equals;
                                                        String q2 = MediaController.q((equals ? 64 : 512) << 10, uri, str);
                                                        deaVar.a = q2;
                                                        if (q2 == null) {
                                                            continue;
                                                        } else {
                                                            if (equals) {
                                                                deaVar.d = "application/x-tgsticker";
                                                            } else {
                                                                BitmapFactory.decodeFile(q2, options);
                                                                int i9 = options.outWidth;
                                                                if ((i9 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i9 > 0 && i9 <= 512)) {
                                                                    deaVar.d = "image/".concat(str);
                                                                    deaVar.c = true;
                                                                }
                                                            }
                                                            if (arrayList4 != null && arrayList4.size() == size2 && (arrayList4.get(i8) instanceof String)) {
                                                                deaVar.b = (String) arrayList4.get(i8);
                                                            } else {
                                                                deaVar.b = "#️⃣";
                                                            }
                                                            arrayList5.add(deaVar);
                                                            if (arrayList5.size() >= 200) {
                                                                pl.e3(new mza((Object) zbbVar, (Object) arrayList5, (Object) bool, (byte) 11));
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else {
                                            i = i3;
                                        }
                                        if (b2 == 31 && bArr[1] == -117) {
                                            try {
                                                inputStream3.close();
                                            } catch (Exception e8) {
                                                ef4.g(e8, true);
                                            }
                                            str = "tgs";
                                        } else {
                                            String lowerCase = new String(bArr).toLowerCase();
                                            if (lowerCase.startsWith("riff") && lowerCase.endsWith("webp")) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e9) {
                                                    ef4.g(e9, true);
                                                }
                                                str = "webp";
                                            }
                                        }
                                        if (str != null) {
                                        }
                                    } else {
                                        i = i3;
                                    }
                                    inputStream3.close();
                                    str = null;
                                    if (str != null) {
                                    }
                                }
                            } else {
                                b = b3;
                            }
                            bArr = new byte[12];
                            if (inputStream3.read(bArr, i3, 12) != 12) {
                            }
                            inputStream3.close();
                            str = null;
                            if (str != null) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = inputStream3;
                            if (inputStream == null) {
                            }
                        }
                        inputStream3 = inputStream2;
                    } else {
                        c = c3;
                        i = i3;
                    }
                    i8++;
                    c2 = c4;
                    c3 = c;
                    i3 = i;
                    b3 = 1;
                }
                pl.e3(new mza((Object) zbbVar, (Object) arrayList5, (Object) bool, (byte) 11));
                return;
            case 11:
                zbb zbbVar2 = (zbb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                zbbVar2.O1 = arrayList6;
                if (arrayList6.isEmpty()) {
                    zbbVar2.dismiss();
                    return;
                }
                zbbVar2.j1.f();
                if (bool2.booleanValue()) {
                    zbbVar2.P1 = new HashMap();
                    int size3 = zbbVar2.O1.size();
                    for (int i10 = 0; i10 < size3; i10++) {
                        dea deaVar2 = (dea) zbbVar2.O1.get(i10);
                        zbbVar2.P1.put(deaVar2.a, deaVar2);
                        ze4.H(zbbVar2.a).j0(false, 67108864, deaVar2.a, true);
                    }
                }
                zbbVar2.O0();
                return;
            case 12:
                zbb zbbVar3 = (zbb) this.b;
                String str7 = (String) this.c;
                dea deaVar3 = (dea) this.d;
                if (zbbVar3.I) {
                    return;
                }
                zbbVar3.P1.remove(str7);
                if ("application/x-tgsticker".equals(deaVar3.d)) {
                    deaVar3.c = true;
                    int indexOf = zbbVar3.O1.indexOf(deaVar3);
                    if (indexOf >= 0) {
                        ue9 L = zbbVar3.i1.L(indexOf);
                        if (L != null) {
                            ((eab) L.a).setSticker(deaVar3);
                        }
                    } else {
                        zbbVar3.j1.f();
                    }
                } else {
                    zbbVar3.H0(deaVar3);
                }
                if (zbbVar3.P1.isEmpty()) {
                    zbbVar3.O0();
                    return;
                }
                return;
            case 13:
                zbb zbbVar4 = (zbb) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                e eVar = zbbVar4.B1;
                TLRPC.StickerSet stickerSet = zbbVar4.I1.set;
                int i11 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error2 == null) {
                        if (zbbVar4.Z1) {
                            u31.g(eVar, new tab(zbbVar4.r1.getContext(), zbbVar4.I1, 1, 2, null, zbbVar4.H0), 1500).j();
                        }
                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            sw6.d0(zbbVar4.a).D1(eVar, true, i11, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                        }
                    } else {
                        Toast.makeText(zbbVar4.getContext(), ag6.M0(2131751062, null), 0).show();
                    }
                } catch (Exception e10) {
                    ef4.g(e10, true);
                }
                sw6.d0(zbbVar4.a).c1(i11, false, true);
                return;
            case 14:
                zbb zbbVar5 = (zbb) this.b;
                String str8 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLRPC.TL_stickers_checkShortName tL_stickers_checkShortName = new TLRPC.TL_stickers_checkShortName();
                tL_stickers_checkShortName.short_name = str8;
                zbbVar5.f2 = ConnectionsManager.getInstance(zbbVar5.a).sendRequest(tL_stickers_checkShortName, new du8(zbbVar5, str8, textView, (byte) 23), 2);
                return;
            case 15:
                fcb fcbVar = (fcb) this.b;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) this.c;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str9 = tL_messages_searchStickerSets.q;
                gcb gcbVar = fcbVar.a;
                String str10 = gcbVar.S;
                edc edcVar = gcbVar.e;
                if (str9.equals(str10)) {
                    fcbVar.a();
                    edcVar.b.h.getProgressDrawable().e = false;
                    gcbVar.O = 0;
                    edcVar.b(true);
                    gcbVar.F.addAll(tL_messages_foundStickerSets.sets);
                    gcbVar.f();
                    return;
                }
                return;
            case 16:
                mdb mdbVar = (mdb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i12 = mdbVar.a;
                mdbVar.R = true;
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    mdbVar.S = null;
                    rt7.f(i12).k(rt7.e3, new Object[0]);
                    return;
                } else if (!(tLObject4 instanceof TL_stories.canSendStoryCount)) {
                    mdbVar.m(tL_error3);
                    return;
                } else {
                    mdbVar.S = new ky(1, ((TL_stories.canSendStoryCount) tLObject4).count_remains, -1L);
                    rt7.f(i12).k(rt7.e3, new Object[0]);
                    return;
                }
            case 17:
                zcb zcbVar = (zcb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                Runnable runnable5 = (Runnable) this.d;
                cdb cdbVar = zcbVar.q;
                ArrayList arrayList7 = zcbVar.G;
                ArrayList arrayList8 = zcbVar.i;
                ArrayList arrayList9 = zcbVar.H;
                zcbVar.F = 0;
                zcbVar.C = false;
                zcbVar.D = true;
                zcbVar.r = true;
                ArrayList arrayList10 = new ArrayList();
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList11 = ((Vector) tLObject5).objects;
                    int size4 = arrayList11.size();
                    int i13 = 0;
                    while (i13 < size4) {
                        Object obj2 = arrayList11.get(i13);
                        i13++;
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
                int i14 = 0;
                while (i14 < size5) {
                    Object obj3 = arrayList10.get(i14);
                    i14++;
                    TL_bots.botPreviewMedia botpreviewmedia = (TL_bots.botPreviewMedia) obj3;
                    e97 e97Var2 = new e97(zcbVar.c, new ycb(zcbVar, zcbVar.d, botpreviewmedia));
                    int i15 = 0;
                    while (true) {
                        if (i15 >= arrayList12.size()) {
                            e97Var = null;
                        } else if (kh7.s0(((e97) arrayList12.get(i15)).l.media, botpreviewmedia.media)) {
                            e97Var = (e97) arrayList12.get(i15);
                        } else {
                            i15++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = e97Var2.l;
                    TLRPC.Message message = e97Var2.k;
                    if (e97Var == null) {
                        f1 = zcbVar.I;
                        zcbVar.I = f1 + 1;
                    } else {
                        f1 = e97Var.f1();
                    }
                    message.id = f1;
                    storyItem2.id = f1;
                    e97Var2.j = zcbVar;
                    e97Var2.r0(false);
                    if (arrayList9.isEmpty()) {
                        arrayList9.add(new ArrayList());
                    }
                    ((ArrayList) arrayList9.get(0)).add(Integer.valueOf(e97Var2.f1()));
                    arrayList8.add(e97Var2);
                }
                pl.r(cdbVar);
                pl.e3(cdbVar);
                if (runnable5 != null) {
                    pl.e3(runnable5);
                    return;
                }
                return;
            case 18:
                zcb zcbVar2 = (zcb) this.b;
                ycb ycbVar = (ycb) this.c;
                tt ttVar = (tt) this.d;
                ArrayList arrayList13 = zcbVar2.i;
                while (i3 < arrayList13.size()) {
                    e97 e97Var3 = (e97) arrayList13.get(i3);
                    if (e97Var3 != null && (storyItem = e97Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = ycbVar.media;
                        TLRPC.Document document3 = messageMedia2.document;
                        if (document3 != null) {
                            TLRPC.Document document4 = messageMedia.document;
                            if (document4 == null) {
                                continue;
                            } else if (document4.id == document3.id) {
                                ttVar.a((ycb) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            ttVar.a((ycb) storyItem);
                            return;
                        }
                    }
                    i3++;
                }
                ttVar.a(null);
                return;
            case 19:
                afb afbVar = (afb) this.b;
                mo3 mo3Var = (mo3) this.c;
                long[] jArr = (long[]) this.d;
                if (afbVar.t == null || afbVar.x == null) {
                    return;
                }
                if (DictationAsr.C(mo3Var)) {
                    DictationAsr.T(jArr);
                    afbVar.t.b(jArr[0], jArr[1], true);
                    return;
                } else {
                    if (DictationAsr.B(mo3Var)) {
                        afbVar.j();
                        return;
                    }
                    return;
                }
            case 20:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                qza qzaVar = (qza) this.d;
                while (i3 < strArr.length) {
                    String str11 = strArr[i3];
                    if (str11 != null) {
                        AnimatedFileNative.d(str11, iArr[i3], 0L);
                    }
                    i3++;
                }
                pl.e3(qzaVar);
                return;
            case 21:
                String str12 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                qza qzaVar2 = (qza) this.d;
                AnimatedFileNative.d(str12, iArr2[0], 0L);
                pl.e3(qzaVar2);
                return;
            case 22:
                ahb ahbVar = (ahb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                kh7 kh7Var = (kh7) this.d;
                fhb fhbVar = ahbVar.a0;
                ahbVar.w.setLoading(false);
                if (tLObject6 != null) {
                    int i16 = fhb.T1;
                    ArrayList D0 = fhbVar.D0();
                    for (int i17 = 0; i17 < D0.size(); i17++) {
                        TLRPC.User user = (TLRPC.User) D0.get(i17);
                        if (user != null && (contains = ahbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i18 = user.flags2;
                            user.flags2 = contains ? i18 | 4 : i18 & (-5);
                            kh7Var.j4(user, false, false);
                        }
                    }
                }
                fhbVar.A0();
                if (fhbVar.P1) {
                    fhbVar.B0(new dhb(1, fhbVar.a, (ArrayList) null), new kc8(fhbVar, b3), false);
                    return;
                } else {
                    fhbVar.A0();
                    fhbVar.h1.D(0);
                    return;
                }
            case 23:
                bjb bjbVar = (bjb) this.b;
                ((lfb) this.c).O0 = (File) this.d;
                xhb xhbVar = bjbVar.e1;
                if (xhbVar != null) {
                    xhbVar.b.g3.O(false);
                    return;
                }
                return;
            case 24:
                bjb bjbVar2 = (bjb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable6 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), bjbVar2.C0.getMatrix(), true);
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
            case 25:
                ljb ljbVar = (ljb) this.b;
                fdb fdbVar = (fdb) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ujb ujbVar = ljbVar.d;
                ujbVar.o0.D(ujbVar.h, fdbVar.d, arrayList14);
                return;
            case 26:
                ((MediaBrowserService.Result) ((mq6) this.c).b).sendResult(((orb) this.b).d((String) this.d));
                return;
            case 27:
                ((nrb) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 28:
                kvb kvbVar = (kvb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                kvb kvbVar2 = (kvb) this.d;
                if (!(tLObject7 instanceof TLRPC.TL_wallPaper)) {
                    kvbVar.r();
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject7;
                kvbVar.h0 = ze4.s(null, tL_wallPaper.document);
                rt7.f(kvbVar.F).a(kvbVar, rt7.a2);
                rt7.f(kvbVar.F).a(kvbVar, rt7.b2);
                ze4.H(kvbVar2.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                return;
            default:
                ((lyb) this.b).c0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
        }
    }

    public /* synthetic */ mza(d2b d2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str) {
        this.a = (byte) 5;
        this.b = d2bVar;
        this.d = tL_starGiftUnique;
        this.c = str;
    }

    public /* synthetic */ mza(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
