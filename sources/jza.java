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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jza(s4b s4bVar, Runnable runnable, u11 u11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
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
        ab7 ab7Var;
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
                kza kzaVar = (kza) this.b;
                gd6 gd6Var = (gd6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                ed6 ed6Var = kzaVar.H;
                if (ed6Var == null || kzaVar.I != gd6Var) {
                    return;
                }
                ed6Var.a(clickableSpan);
                kzaVar.I = null;
                kzaVar.y.e(true);
                return;
            case 1:
                s4b s4bVar = (s4b) this.b;
                Long l = (Long) this.c;
                s4bVar.Z1(l.longValue(), new xt7((Object) s4bVar, (Object) l, this.d, (byte) 9));
                return;
            case 2:
                s4b s4bVar2 = (s4b) this.b;
                u11 u11Var = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                u11Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                s4bVar2.W1.setResellPrice(ik.j(0L, jk.a));
                v29 v29Var = s4bVar2.i3;
                if (v29Var != null) {
                    v29Var.run();
                }
                s4bVar2.j().Q(R.raw.contact_check, 36, hi6.a0(null, null, 2131749971, s4bVar2.o1())).j();
                return;
            case 3:
                s4b s4bVar3 = (s4b) this.b;
                u11 u11Var2 = (u11) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                u11Var2.c(false);
                s4bVar3.j().g0(tL_error, false);
                return;
            case 4:
                s4b s4bVar4 = (s4b) this.b;
                TLObject tLObject = (TLObject) this.c;
                ab7 ab7Var2 = (ab7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                lj7.s1(s4bVar4.a).k4(messages_messages.users, false);
                lj7.s1(s4bVar4.a).d4(messages_messages.chats, false);
                s4bVar4.G2 = true;
                s4bVar4.F2 = false;
                if (s4bVar4.k3 != null && (message = ab7Var2.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                s4bVar4.h2(ab7Var2, null);
                return;
            case 5:
                Runnable runnable = (Runnable) this.b;
                u11 u11Var3 = (u11) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                u11Var3.c(false);
                s4b.d2(twoStepVerificationActivity);
                return;
            case 6:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e S = LaunchActivity.S();
                m41 b0 = S != null ? m41.b0(S) : m41.Y();
                e41 q = runnable2 == null ? document != null ? b0.q(document, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document != null ? b0.r(document, charSequence, hi6.M0(2131749825, null), runnable2) : b0.K(R.raw.contact_check, charSequence, hi6.M0(2131749825, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 7:
                ((s4b) this.b).H1((de) this.c, (ab7) this.d);
                return;
            case 8:
                s4b s4bVar5 = (s4b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.c;
                String str2 = (String) this.d;
                long j3 = tL_starGiftUnique2.gift_id;
                String str3 = tL_starGiftUnique2.title;
                String o1 = s4bVar5.o1();
                TLRPC.Document document2 = tL_starGiftUnique2.getDocument();
                String str4 = tL_starGiftUnique2.slug;
                de deVar = new de(3, null, a.b);
                deVar.r(500L);
                TL_stars.getUniqueStarGiftValueInfo getuniquestargiftvalueinfo = new TL_stars.getUniqueStarGiftValueInfo();
                getuniquestargiftvalueinfo.slug = str4;
                ConnectionsManager.getInstance(s4bVar5.a).sendRequest(getuniquestargiftvalueinfo, new lg7(s4bVar5, deVar, document2, str2, str3, o1, j3));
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
                d7b d7bVar = (d7b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList = d7bVar.v;
                boolean[] zArr = d7bVar.r;
                boolean[] zArr2 = d7bVar.t;
                ArrayList[] arrayListArr = d7bVar.q;
                int i4 = d7bVar.a;
                boolean z5 = !d7bVar.e;
                d7bVar.c = System.currentTimeMillis();
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    boolean z6 = false;
                    lj7.s1(i4).k4(starsStatus.users, false);
                    lj7.s1(i4).d4(starsStatus.chats, false);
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
                            boolean[] zArr3 = d7bVar.u;
                            boolean z7 = (starsStatus.flags & 1) == 0;
                            zArr3[i6] = z7;
                            if (z7) {
                                zArr2[i6] = false;
                            }
                            d7bVar.s[i6] = zArr3[i6] ? null : starsStatus.next_offset;
                            i6++;
                        }
                        z3 = true;
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(starsStatus.subscriptions);
                        d7bVar.x = false;
                        d7bVar.w = starsStatus.subscriptions_next_offset;
                        d7bVar.y = (starsStatus.flags & 4) == 0;
                        z = true;
                    } else {
                        z = false;
                    }
                    long j5 = d7bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j5 != starsAmount.amount) {
                        z5 = true;
                    }
                    d7bVar.f = starsAmount;
                    d7bVar.g = j;
                    z2 = z3;
                } else {
                    z = false;
                    z2 = false;
                }
                d7bVar.d = false;
                d7bVar.e = true;
                if (z5) {
                    rv7.f(i4).k(rv7.B3, new Object[0]);
                }
                if (z2) {
                    rv7.f(i4).k(rv7.C3, new Object[0]);
                }
                if (z) {
                    rv7.f(i4).k(rv7.D3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 11:
                d7b d7bVar2 = (d7b) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    d7bVar2.Q.remove(num);
                    d7bVar2.R.remove(num);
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
                peb pebVar = (peb) this.b;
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
                        ConcurrentHashMap concurrentHashMap = MediaController.K1;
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
                                            bg4.g(e, z4);
                                            if (inputStream3 != null) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    bg4.g(e, z4);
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
                                            bg4.g(e3, true);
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
                                                    bg4.g(e, z4);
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
                                                        bg4.g(e7, b);
                                                    }
                                                    if (str != null) {
                                                        boolean equals = "tgs".equals(str);
                                                        if (bool == null) {
                                                            bool = Boolean.valueOf(equals);
                                                        } else if (bool.booleanValue() != equals) {
                                                            continue;
                                                        }
                                                        if (pebVar.I) {
                                                            return;
                                                        }
                                                        jga jgaVar = new jga();
                                                        jgaVar.e = equals;
                                                        String p = MediaController.p((equals ? 64 : 512) << 10, uri, str);
                                                        jgaVar.a = p;
                                                        if (p == null) {
                                                            continue;
                                                        } else {
                                                            if (equals) {
                                                                jgaVar.d = "application/x-tgsticker";
                                                            } else {
                                                                BitmapFactory.decodeFile(p, options);
                                                                int i9 = options.outWidth;
                                                                if ((i9 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i9 > 0 && i9 <= 512)) {
                                                                    jgaVar.d = "image/".concat(str);
                                                                    jgaVar.c = true;
                                                                }
                                                            }
                                                            if (arrayList4 != null && arrayList4.size() == size2 && (arrayList4.get(i8) instanceof String)) {
                                                                jgaVar.b = (String) arrayList4.get(i8);
                                                            } else {
                                                                jgaVar.b = "#️⃣";
                                                            }
                                                            arrayList5.add(jgaVar);
                                                            if (arrayList5.size() >= 200) {
                                                                bm.f3(new jza((Object) pebVar, (Object) arrayList5, (Object) bool, (byte) 14));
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
                                                bg4.g(e8, true);
                                            }
                                            str = "tgs";
                                        } else {
                                            String lowerCase = new String(bArr).toLowerCase();
                                            if (lowerCase.startsWith("riff") && lowerCase.endsWith("webp")) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e9) {
                                                    bg4.g(e9, true);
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
                bm.f3(new jza((Object) pebVar, (Object) arrayList5, (Object) bool, (byte) 14));
                return;
            case 14:
                peb pebVar2 = (peb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                pebVar2.O1 = arrayList6;
                if (arrayList6.isEmpty()) {
                    pebVar2.dismiss();
                    return;
                }
                pebVar2.j1.f();
                if (bool2.booleanValue()) {
                    pebVar2.P1 = new HashMap();
                    int size3 = pebVar2.O1.size();
                    for (int i10 = 0; i10 < size3; i10++) {
                        jga jgaVar2 = (jga) pebVar2.O1.get(i10);
                        pebVar2.P1.put(jgaVar2.a, jgaVar2);
                        wf4.H(pebVar2.a).j0(false, 67108864, jgaVar2.a, true);
                    }
                }
                pebVar2.O0();
                return;
            case 15:
                peb pebVar3 = (peb) this.b;
                String str7 = (String) this.c;
                jga jgaVar3 = (jga) this.d;
                if (pebVar3.I) {
                    return;
                }
                pebVar3.P1.remove(str7);
                if ("application/x-tgsticker".equals(jgaVar3.d)) {
                    jgaVar3.c = true;
                    int indexOf = pebVar3.O1.indexOf(jgaVar3);
                    if (indexOf >= 0) {
                        eh9 M = pebVar3.i1.M(indexOf);
                        if (M != null) {
                            ((ucb) M.a).setSticker(jgaVar3);
                        }
                    } else {
                        pebVar3.j1.f();
                    }
                } else {
                    pebVar3.H0(jgaVar3);
                }
                if (pebVar3.P1.isEmpty()) {
                    pebVar3.O0();
                    return;
                }
                return;
            case 16:
                peb pebVar4 = (peb) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                e eVar = pebVar4.B1;
                TLRPC.StickerSet stickerSet = pebVar4.I1.set;
                int i11 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error2 == null) {
                        if (pebVar4.Z1) {
                            e41.g(eVar, new jdb(pebVar4.r1.getContext(), pebVar4.I1, 1, 2, null, pebVar4.H0), 1500).j();
                        }
                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            py6.d0(pebVar4.a).D1(eVar, true, i11, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                        }
                    } else {
                        Toast.makeText(pebVar4.getContext(), hi6.M0(2131751064, null), 0).show();
                    }
                } catch (Exception e10) {
                    bg4.g(e10, true);
                }
                py6.d0(pebVar4.a).c1(i11, false, true);
                return;
            case 17:
                peb pebVar5 = (peb) this.b;
                String str8 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLRPC.TL_stickers_checkShortName tL_stickers_checkShortName = new TLRPC.TL_stickers_checkShortName();
                tL_stickers_checkShortName.short_name = str8;
                pebVar5.f2 = ConnectionsManager.getInstance(pebVar5.a).sendRequest(tL_stickers_checkShortName, new hw8(pebVar5, str8, textView, (byte) 24), 2);
                return;
            case 18:
                web webVar = (web) this.b;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) this.c;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str9 = tL_messages_searchStickerSets.q;
                xeb xebVar = webVar.a;
                String str10 = xebVar.S;
                yfc yfcVar = xebVar.e;
                if (str9.equals(str10)) {
                    webVar.a();
                    yfcVar.b.h.getProgressDrawable().e = false;
                    xebVar.O = 0;
                    yfcVar.b(true);
                    xebVar.F.addAll(tL_messages_foundStickerSets.sets);
                    xebVar.f();
                    return;
                }
                return;
            case 19:
                bgb bgbVar = (bgb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i12 = bgbVar.a;
                bgbVar.R = true;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    bgbVar.S = null;
                    rv7.f(i12).k(rv7.e3, new Object[0]);
                    return;
                } else if (!(tLObject5 instanceof TL_stories.canSendStoryCount)) {
                    bgbVar.m(tL_error3);
                    return;
                } else {
                    bgbVar.S = new uy(1, ((TL_stories.canSendStoryCount) tLObject5).count_remains, -1L);
                    rv7.f(i12).k(rv7.e3, new Object[0]);
                    return;
                }
            case 20:
                ofb ofbVar = (ofb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                Runnable runnable5 = (Runnable) this.d;
                rfb rfbVar = ofbVar.q;
                ArrayList arrayList7 = ofbVar.G;
                ArrayList arrayList8 = ofbVar.i;
                ArrayList arrayList9 = ofbVar.H;
                ofbVar.F = 0;
                ofbVar.C = false;
                ofbVar.D = true;
                ofbVar.r = true;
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
                    ab7 ab7Var3 = new ab7(ofbVar.c, new nfb(ofbVar, ofbVar.d, botpreviewmedia));
                    int i15 = 0;
                    while (true) {
                        if (i15 >= arrayList12.size()) {
                            ab7Var = null;
                        } else if (lj7.s0(((ab7) arrayList12.get(i15)).l.media, botpreviewmedia.media)) {
                            ab7Var = (ab7) arrayList12.get(i15);
                        } else {
                            i15++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = ab7Var3.l;
                    TLRPC.Message message2 = ab7Var3.k;
                    if (ab7Var == null) {
                        f1 = ofbVar.I;
                        ofbVar.I = f1 + 1;
                    } else {
                        f1 = ab7Var.f1();
                    }
                    message2.id = f1;
                    storyItem2.id = f1;
                    ab7Var3.j = ofbVar;
                    ab7Var3.r0(false);
                    if (arrayList9.isEmpty()) {
                        arrayList9.add(new ArrayList());
                    }
                    ((ArrayList) arrayList9.get(0)).add(Integer.valueOf(ab7Var3.f1()));
                    arrayList8.add(ab7Var3);
                }
                bm.r(rfbVar);
                bm.f3(rfbVar);
                if (runnable5 != null) {
                    bm.f3(runnable5);
                    return;
                }
                return;
            case 21:
                ofb ofbVar2 = (ofb) this.b;
                nfb nfbVar = (nfb) this.c;
                rd rdVar = (rd) this.d;
                ArrayList arrayList13 = ofbVar2.i;
                while (i3 < arrayList13.size()) {
                    ab7 ab7Var4 = (ab7) arrayList13.get(i3);
                    if (ab7Var4 != null && (storyItem = ab7Var4.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = nfbVar.media;
                        TLRPC.Document document3 = messageMedia2.document;
                        if (document3 != null) {
                            TLRPC.Document document4 = messageMedia.document;
                            if (document4 == null) {
                                continue;
                            } else if (document4.id == document3.id) {
                                rdVar.a((nfb) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            rdVar.a((nfb) storyItem);
                            return;
                        }
                    }
                    i3++;
                }
                rdVar.a(null);
                return;
            case 22:
                shb shbVar = (shb) this.b;
                jp3 jp3Var = (jp3) this.c;
                long[] jArr = (long[]) this.d;
                if (shbVar.C == null || shbVar.H == null) {
                    return;
                }
                if (DictationAsr.D(jp3Var)) {
                    DictationAsr.W(jArr);
                    shbVar.C.c(jArr[0], jArr[1], true);
                    return;
                } else {
                    if (DictationAsr.C(jp3Var)) {
                        shbVar.p();
                        return;
                    }
                    return;
                }
            case 23:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                a2b a2bVar = (a2b) this.d;
                while (i3 < strArr.length) {
                    String str11 = strArr[i3];
                    if (str11 != null) {
                        AnimatedFileNative.d(str11, iArr[i3], 0L);
                    }
                    i3++;
                }
                bm.f3(a2bVar);
                return;
            case 24:
                String str12 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                a2b a2bVar2 = (a2b) this.d;
                AnimatedFileNative.d(str12, iArr2[0], 0L);
                bm.f3(a2bVar2);
                return;
            case 25:
                sjb sjbVar = (sjb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                lj7 lj7Var = (lj7) this.d;
                yjb yjbVar = sjbVar.a0;
                sjbVar.w.setLoading(false);
                if (tLObject7 != null) {
                    int i16 = yjb.T1;
                    ArrayList D0 = yjbVar.D0();
                    for (int i17 = 0; i17 < D0.size(); i17++) {
                        TLRPC.User user = (TLRPC.User) D0.get(i17);
                        if (user != null && (contains = sjbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i18 = user.flags2;
                            user.flags2 = contains ? i18 | 4 : i18 & (-5);
                            lj7Var.j4(user, false, false);
                        }
                    }
                }
                yjbVar.A0();
                if (yjbVar.P1) {
                    yjbVar.B0(new wjb(1, yjbVar.a, (ArrayList) null), new se8(yjbVar, b3), false);
                    return;
                } else {
                    yjbVar.A0();
                    yjbVar.h1.E(0);
                    return;
                }
            case 26:
                ulb ulbVar = (ulb) this.b;
                ((dib) this.c).O0 = (File) this.d;
                qkb qkbVar = ulbVar.e1;
                if (qkbVar != null) {
                    qkbVar.b.h3.O(false);
                    return;
                }
                return;
            case 27:
                ulb ulbVar2 = (ulb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable6 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), ulbVar2.C0.getMatrix(), true);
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
                emb embVar = (emb) this.b;
                ufb ufbVar = (ufb) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                nmb nmbVar = embVar.d;
                nmbVar.o0.D(nmbVar.h, ufbVar.d, arrayList14);
                return;
            default:
                ((MediaBrowserService.Result) ((ts6) this.c).b).sendResult(((hub) this.b).d((String) this.d));
                return;
        }
    }

    public /* synthetic */ jza(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
