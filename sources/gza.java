// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.service.media.MediaBrowserService;
import android.text.style.ClickableSpan;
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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gza(p4b p4bVar, Runnable runnable, u11 u11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 5;
        this.b = runnable;
        this.c = u11Var;
        this.d = twoStepVerificationActivity;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:225|(3:226|227|228)|229|230|(6:370|371|372|373|374|(9:376|234|235|236|(6:295|296|(3:298|299|(3:323|324|(4:336|337|338|(4:243|(1:245)(2:287|(1:289))|246|(5:248|(1:250)(1:284)|251|252|(1:283)(4:(2:255|(1:260))(1:282)|(1:274)(1:266)|267|(3:269|270|271)(1:272)))(2:285|286))(1:290))))(1:351)|301|(2:313|(3:317|318|319))(3:307|308|309)|(0)(0))(1:238)|239|240|241|(0)(0)))(1:232)|233|234|235|236|(0)(0)|239|240|241|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(6:370|371|372|373|374|(9:376|234|235|236|(6:295|296|(3:298|299|(3:323|324|(4:336|337|338|(4:243|(1:245)(2:287|(1:289))|246|(5:248|(1:250)(1:284)|251|252|(1:283)(4:(2:255|(1:260))(1:282)|(1:274)(1:266)|267|(3:269|270|271)(1:272)))(2:285|286))(1:290))))(1:351)|301|(2:313|(3:317|318|319))(3:307|308|309)|(0)(0))(1:238)|239|240|241|(0)(0)))(1:232)|235|236|(0)(0)|239|240|241|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x05a1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x05a2, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x05a7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x05a8, code lost:
    
        r25 = r15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x064e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0519 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x05b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0640 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:369:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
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
        xa7 xa7Var;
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
                hza hzaVar = (hza) this.b;
                ed6 ed6Var = (ed6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                cd6 cd6Var = hzaVar.H;
                if (cd6Var == null || hzaVar.I != ed6Var) {
                    return;
                }
                cd6Var.a(clickableSpan);
                hzaVar.I = null;
                hzaVar.y.e(true);
                return;
            case 1:
                p4b p4bVar = (p4b) this.b;
                Long l = (Long) this.c;
                p4bVar.Z1(l.longValue(), new ut7((Object) p4bVar, (Object) l, this.d, (byte) 9));
                return;
            case 2:
                p4b p4bVar2 = (p4b) this.b;
                u11 u11Var = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                u11Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                p4bVar2.W1.setResellPrice(ik.j(0L, jk.a));
                s29 s29Var = p4bVar2.i3;
                if (s29Var != null) {
                    s29Var.run();
                }
                p4bVar2.j().Q(R.raw.contact_check, 36, fi6.a0(null, null, 2131749971, p4bVar2.o1())).j();
                return;
            case 3:
                p4b p4bVar3 = (p4b) this.b;
                u11 u11Var2 = (u11) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                u11Var2.c(false);
                p4bVar3.j().g0(tL_error, false);
                return;
            case 4:
                p4b p4bVar4 = (p4b) this.b;
                TLObject tLObject = (TLObject) this.c;
                xa7 xa7Var2 = (xa7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                ij7.s1(p4bVar4.a).k4(messages_messages.users, false);
                ij7.s1(p4bVar4.a).d4(messages_messages.chats, false);
                p4bVar4.G2 = true;
                p4bVar4.F2 = false;
                if (p4bVar4.k3 != null && (message = xa7Var2.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                p4bVar4.h2(xa7Var2, null);
                return;
            case 5:
                Runnable runnable = (Runnable) this.b;
                u11 u11Var3 = (u11) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                u11Var3.c(false);
                p4b.d2(twoStepVerificationActivity);
                return;
            case 6:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e S = LaunchActivity.S();
                m41 b0 = S != null ? m41.b0(S) : m41.Y();
                e41 q = runnable2 == null ? document != null ? b0.q(document, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document != null ? b0.r(document, charSequence, fi6.M0(2131749825, null), runnable2) : b0.K(R.raw.contact_check, charSequence, fi6.M0(2131749825, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 7:
                ((p4b) this.b).H1((de) this.c, (xa7) this.d);
                return;
            case 8:
                p4b p4bVar5 = (p4b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.c;
                String str2 = (String) this.d;
                long j3 = tL_starGiftUnique2.gift_id;
                String str3 = tL_starGiftUnique2.title;
                String o1 = p4bVar5.o1();
                TLRPC.Document document2 = tL_starGiftUnique2.getDocument();
                String str4 = tL_starGiftUnique2.slug;
                de deVar = new de(3, null, a.b);
                deVar.r(500L);
                TL_stars.getUniqueStarGiftValueInfo getuniquestargiftvalueinfo = new TL_stars.getUniqueStarGiftValueInfo();
                getuniquestargiftvalueinfo.slug = str4;
                ConnectionsManager.getInstance(p4bVar5.a).sendRequest(getuniquestargiftvalueinfo, new ig7(p4bVar5, deVar, document2, str2, str3, o1, j3));
                return;
            case 9:
                TLObject tLObject2 = (TLObject) this.b;
                f fVar = (f) this.c;
                String str5 = (String) this.d;
                if (tLObject2 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.StarGift starGift = ((TL_stars.TL_payments_uniqueStarGift) tLObject2).gift;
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
            case 10:
                a7b a7bVar = (a7b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList = a7bVar.v;
                boolean[] zArr = a7bVar.r;
                boolean[] zArr2 = a7bVar.t;
                ArrayList[] arrayListArr = a7bVar.q;
                int i4 = a7bVar.a;
                boolean z5 = !a7bVar.e;
                a7bVar.c = System.currentTimeMillis();
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    boolean z6 = false;
                    ij7.s1(i4).k4(starsStatus.users, false);
                    ij7.s1(i4).d4(starsStatus.chats, false);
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
                            boolean[] zArr3 = a7bVar.u;
                            boolean z7 = (starsStatus.flags & 1) == 0;
                            zArr3[i6] = z7;
                            if (z7) {
                                zArr2[i6] = false;
                            }
                            a7bVar.s[i6] = zArr3[i6] ? null : starsStatus.next_offset;
                            i6++;
                        }
                        z3 = true;
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(starsStatus.subscriptions);
                        a7bVar.x = false;
                        a7bVar.w = starsStatus.subscriptions_next_offset;
                        a7bVar.y = (starsStatus.flags & 4) == 0;
                        z = true;
                    } else {
                        z = false;
                    }
                    long j5 = a7bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j5 != starsAmount.amount) {
                        z5 = true;
                    }
                    a7bVar.f = starsAmount;
                    a7bVar.g = j;
                    z2 = z3;
                } else {
                    z = false;
                    z2 = false;
                }
                a7bVar.d = false;
                a7bVar.e = true;
                if (z5) {
                    ov7.f(i4).k(ov7.B3, new Object[0]);
                }
                if (z2) {
                    ov7.f(i4).k(ov7.C3, new Object[0]);
                }
                if (z) {
                    ov7.f(i4).k(ov7.D3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 11:
                a7b a7bVar2 = (a7b) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    a7bVar2.Q.remove(num);
                    a7bVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 12:
                boolean[] zArr4 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                vy0[] vy0VarArr = (vy0[]) this.d;
                zArr4[0] = false;
                bm.w1(editTextBoldCursor);
                vy0VarArr[0].dismiss();
                return;
            case 13:
                meb mebVar = (meb) this.b;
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
                        ConcurrentHashMap concurrentHashMap = MediaController.J1;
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
                                            zf4.g(e, z4);
                                            if (inputStream3 != null) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    zf4.g(e, z4);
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
                                            zf4.g(e3, true);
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
                                                    zf4.g(e, z4);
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
                                                        zf4.g(e7, b);
                                                    }
                                                    if (str != null) {
                                                        boolean equals = "tgs".equals(str);
                                                        if (bool == null) {
                                                            bool = Boolean.valueOf(equals);
                                                        } else if (bool.booleanValue() != equals) {
                                                            continue;
                                                        }
                                                        if (mebVar.I) {
                                                            return;
                                                        }
                                                        gga ggaVar = new gga();
                                                        ggaVar.e = equals;
                                                        String p = MediaController.p((equals ? 64 : 512) << 10, uri, str);
                                                        ggaVar.a = p;
                                                        if (p == null) {
                                                            continue;
                                                        } else {
                                                            if (equals) {
                                                                ggaVar.d = "application/x-tgsticker";
                                                            } else {
                                                                BitmapFactory.decodeFile(p, options);
                                                                int i9 = options.outWidth;
                                                                if ((i9 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i9 > 0 && i9 <= 512)) {
                                                                    ggaVar.d = "image/".concat(str);
                                                                    ggaVar.c = true;
                                                                }
                                                            }
                                                            if (arrayList4 != null && arrayList4.size() == size2 && (arrayList4.get(i8) instanceof String)) {
                                                                ggaVar.b = (String) arrayList4.get(i8);
                                                            } else {
                                                                ggaVar.b = "#️⃣";
                                                            }
                                                            arrayList5.add(ggaVar);
                                                            if (arrayList5.size() >= 200) {
                                                                bm.f3(new gza((Object) mebVar, (Object) arrayList5, (Object) bool, (byte) 14));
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
                                                zf4.g(e8, true);
                                            }
                                            str = "tgs";
                                        } else {
                                            String lowerCase = new String(bArr).toLowerCase();
                                            if (lowerCase.startsWith("riff") && lowerCase.endsWith("webp")) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e9) {
                                                    zf4.g(e9, true);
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
                bm.f3(new gza((Object) mebVar, (Object) arrayList5, (Object) bool, (byte) 14));
                return;
            case 14:
                meb mebVar2 = (meb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                mebVar2.O1 = arrayList6;
                if (arrayList6.isEmpty()) {
                    mebVar2.dismiss();
                    return;
                }
                mebVar2.j1.f();
                if (bool2.booleanValue()) {
                    mebVar2.P1 = new HashMap();
                    int size3 = mebVar2.O1.size();
                    for (int i10 = 0; i10 < size3; i10++) {
                        gga ggaVar2 = (gga) mebVar2.O1.get(i10);
                        mebVar2.P1.put(ggaVar2.a, ggaVar2);
                        uf4.H(mebVar2.a).j0(false, 67108864, ggaVar2.a, true);
                    }
                }
                mebVar2.O0();
                return;
            case 15:
                meb mebVar3 = (meb) this.b;
                String str7 = (String) this.c;
                gga ggaVar3 = (gga) this.d;
                if (mebVar3.I) {
                    return;
                }
                mebVar3.P1.remove(str7);
                if ("application/x-tgsticker".equals(ggaVar3.d)) {
                    ggaVar3.c = true;
                    int indexOf = mebVar3.O1.indexOf(ggaVar3);
                    if (indexOf >= 0) {
                        bh9 M = mebVar3.i1.M(indexOf);
                        if (M != null) {
                            ((rcb) M.a).setSticker(ggaVar3);
                        }
                    } else {
                        mebVar3.j1.f();
                    }
                } else {
                    mebVar3.H0(ggaVar3);
                }
                if (mebVar3.P1.isEmpty()) {
                    mebVar3.O0();
                    return;
                }
                return;
            case 16:
                meb mebVar4 = (meb) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                e eVar = mebVar4.B1;
                TLRPC.StickerSet stickerSet = mebVar4.I1.set;
                int i11 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error2 == null) {
                        if (mebVar4.Z1) {
                            e41.g(eVar, new gdb(mebVar4.r1.getContext(), mebVar4.I1, 1, 2, null, mebVar4.H0), 1500).j();
                        }
                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            my6.d0(mebVar4.a).D1(eVar, true, i11, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                        }
                    } else {
                        Toast.makeText(mebVar4.getContext(), fi6.M0(2131751064, null), 0).show();
                    }
                } catch (Exception e10) {
                    zf4.g(e10, true);
                }
                my6.d0(mebVar4.a).c1(i11, false, true);
                return;
            case 17:
                meb mebVar5 = (meb) this.b;
                String str8 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLRPC.TL_stickers_checkShortName tL_stickers_checkShortName = new TLRPC.TL_stickers_checkShortName();
                tL_stickers_checkShortName.short_name = str8;
                mebVar5.f2 = ConnectionsManager.getInstance(mebVar5.a).sendRequest(tL_stickers_checkShortName, new ew8(mebVar5, str8, textView, (byte) 24), 2);
                return;
            case 18:
                seb sebVar = (seb) this.b;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) this.c;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str9 = tL_messages_searchStickerSets.q;
                teb tebVar = sebVar.a;
                String str10 = tebVar.S;
                rfc rfcVar = tebVar.e;
                if (str9.equals(str10)) {
                    sebVar.a();
                    rfcVar.b.h.getProgressDrawable().e = false;
                    tebVar.O = 0;
                    rfcVar.b(true);
                    tebVar.F.addAll(tL_messages_foundStickerSets.sets);
                    tebVar.f();
                    return;
                }
                return;
            case 19:
                yfb yfbVar = (yfb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i12 = yfbVar.a;
                yfbVar.R = true;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    yfbVar.S = null;
                    ov7.f(i12).k(ov7.e3, new Object[0]);
                    return;
                } else if (!(tLObject5 instanceof TL_stories.canSendStoryCount)) {
                    yfbVar.m(tL_error3);
                    return;
                } else {
                    yfbVar.S = new uy(1, ((TL_stories.canSendStoryCount) tLObject5).count_remains, -1L);
                    ov7.f(i12).k(ov7.e3, new Object[0]);
                    return;
                }
            case 20:
                lfb lfbVar = (lfb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                Runnable runnable5 = (Runnable) this.d;
                ofb ofbVar = lfbVar.q;
                ArrayList arrayList7 = lfbVar.G;
                ArrayList arrayList8 = lfbVar.i;
                ArrayList arrayList9 = lfbVar.H;
                lfbVar.F = 0;
                lfbVar.C = false;
                lfbVar.D = true;
                lfbVar.r = true;
                ArrayList arrayList10 = new ArrayList();
                if (tLObject6 instanceof Vector) {
                    ArrayList<T> arrayList11 = ((Vector) tLObject6).objects;
                    int size4 = arrayList11.size();
                    int i13 = 0;
                    while (i13 < size4) {
                        Object obj2 = arrayList11.get(i13);
                        i13++;
                        arrayList10.add((TL_bots.botPreviewMedia) obj2);
                    }
                } else {
                    if (!(tLObject6 instanceof TL_bots.previewInfo)) {
                        return;
                    }
                    TL_bots.previewInfo previewinfo = (TL_bots.previewInfo) tLObject6;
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
                    xa7 xa7Var3 = new xa7(lfbVar.c, new kfb(lfbVar, lfbVar.d, botpreviewmedia));
                    int i15 = 0;
                    while (true) {
                        if (i15 >= arrayList12.size()) {
                            xa7Var = null;
                        } else if (ij7.s0(((xa7) arrayList12.get(i15)).l.media, botpreviewmedia.media)) {
                            xa7Var = (xa7) arrayList12.get(i15);
                        } else {
                            i15++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = xa7Var3.l;
                    TLRPC.Message message2 = xa7Var3.k;
                    if (xa7Var == null) {
                        f1 = lfbVar.I;
                        lfbVar.I = f1 + 1;
                    } else {
                        f1 = xa7Var.f1();
                    }
                    message2.id = f1;
                    storyItem2.id = f1;
                    xa7Var3.j = lfbVar;
                    xa7Var3.r0(false);
                    if (arrayList9.isEmpty()) {
                        arrayList9.add(new ArrayList());
                    }
                    ((ArrayList) arrayList9.get(0)).add(Integer.valueOf(xa7Var3.f1()));
                    arrayList8.add(xa7Var3);
                }
                bm.r(ofbVar);
                bm.f3(ofbVar);
                if (runnable5 != null) {
                    bm.f3(runnable5);
                    return;
                }
                return;
            case 21:
                lfb lfbVar2 = (lfb) this.b;
                kfb kfbVar = (kfb) this.c;
                rd rdVar = (rd) this.d;
                ArrayList arrayList13 = lfbVar2.i;
                while (i3 < arrayList13.size()) {
                    xa7 xa7Var4 = (xa7) arrayList13.get(i3);
                    if (xa7Var4 != null && (storyItem = xa7Var4.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = kfbVar.media;
                        TLRPC.Document document3 = messageMedia2.document;
                        if (document3 != null) {
                            TLRPC.Document document4 = messageMedia.document;
                            if (document4 == null) {
                                continue;
                            } else if (document4.id == document3.id) {
                                rdVar.a((kfb) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            rdVar.a((kfb) storyItem);
                            return;
                        }
                    }
                    i3++;
                }
                rdVar.a(null);
                return;
            case 22:
                lhb lhbVar = (lhb) this.b;
                hp3 hp3Var = (hp3) this.c;
                long[] jArr = (long[]) this.d;
                if (lhbVar.t == null || lhbVar.x == null) {
                    return;
                }
                if (DictationAsr.C(hp3Var)) {
                    DictationAsr.U(jArr);
                    lhbVar.t.c(jArr[0], jArr[1], true);
                    return;
                } else {
                    if (DictationAsr.B(hp3Var)) {
                        lhbVar.j();
                        return;
                    }
                    return;
                }
            case 23:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                x1b x1bVar = (x1b) this.d;
                while (i3 < strArr.length) {
                    String str11 = strArr[i3];
                    if (str11 != null) {
                        AnimatedFileNative.d(str11, iArr[i3], 0L);
                    }
                    i3++;
                }
                bm.f3(x1bVar);
                return;
            case 24:
                String str12 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                x1b x1bVar2 = (x1b) this.d;
                AnimatedFileNative.d(str12, iArr2[0], 0L);
                bm.f3(x1bVar2);
                return;
            case 25:
                ljb ljbVar = (ljb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                ij7 ij7Var = (ij7) this.d;
                rjb rjbVar = ljbVar.a0;
                ljbVar.w.setLoading(false);
                if (tLObject7 != null) {
                    int i16 = rjb.T1;
                    ArrayList D0 = rjbVar.D0();
                    for (int i17 = 0; i17 < D0.size(); i17++) {
                        TLRPC.User user = (TLRPC.User) D0.get(i17);
                        if (user != null && (contains = ljbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i18 = user.flags2;
                            user.flags2 = contains ? i18 | 4 : i18 & (-5);
                            ij7Var.j4(user, false, false);
                        }
                    }
                }
                rjbVar.A0();
                if (rjbVar.P1) {
                    rjbVar.B0(new pjb(1, rjbVar.a, (ArrayList) null), new pe8(rjbVar, b3), false);
                    return;
                } else {
                    rjbVar.A0();
                    rjbVar.h1.E(0);
                    return;
                }
            case 26:
                nlb nlbVar = (nlb) this.b;
                ((whb) this.c).O0 = (File) this.d;
                jkb jkbVar = nlbVar.e1;
                if (jkbVar != null) {
                    jkbVar.b.h3.O(false);
                    return;
                }
                return;
            case 27:
                nlb nlbVar2 = (nlb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable6 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), nlbVar2.C0.getMatrix(), true);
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
                bm.f3(runnable6);
                return;
            case 28:
                xlb xlbVar = (xlb) this.b;
                rfb rfbVar = (rfb) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                gmb gmbVar = xlbVar.d;
                gmbVar.o0.D(gmbVar.h, rfbVar.d, arrayList14);
                return;
            default:
                ((MediaBrowserService.Result) ((rs6) this.c).b).sendResult(((aub) this.b).d((String) this.d));
                return;
        }
    }

    public /* synthetic */ gza(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
