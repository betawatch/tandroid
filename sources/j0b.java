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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j0b(d3b d3bVar, Runnable runnable, u11 u11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 3;
        this.b = runnable;
        this.c = u11Var;
        this.d = twoStepVerificationActivity;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:234|(3:235|236|237)|238|239|(3:376|377|(8:379|242|243|(7:302|303|304|(3:328|329|(4:343|344|345|(4:250|(1:252)(2:294|(1:296))|253|(5:255|(1:257)(1:291)|258|259|(1:290)(4:(2:262|(1:267))(1:289)|(1:281)(1:273)|274|(3:276|277|278)(1:279)))(2:292|293))(1:297)))|306|(2:318|(3:322|323|324))(3:312|313|314)|(0)(0))(1:245)|246|247|248|(0)(0)))|241|242|243|(0)(0)|246|247|248|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x05e8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x05e9, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x05ea, code lost:
    
        lf4.g(r0, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x05f8, code lost:
    
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x05fc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x05ee, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x05ef, code lost:
    
        r25 = r15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0693 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0563 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x05f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0687 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:372:? A[SYNTHETIC] */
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
        int i;
        Throwable th;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        File file;
        boolean z4;
        String str;
        int i2;
        byte[] bArr;
        byte b;
        ca7 ca7Var;
        int f1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        char c = 2;
        long j2 = 0;
        byte b2 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                d3b d3bVar = (d3b) this.b;
                u11 u11Var = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                u11Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                d3bVar.W1.setResellPrice(hk.j(0L, ik.a));
                p19 p19Var = d3bVar.i3;
                if (p19Var != null) {
                    p19Var.run();
                }
                d3bVar.j().Q(R.raw.contact_check, 36, jh6.a0(null, null, 2131749975, d3bVar.o1())).j();
                return;
            case 1:
                d3b d3bVar2 = (d3b) this.b;
                u11 u11Var2 = (u11) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                u11Var2.c(false);
                d3bVar2.j().g0(tL_error, false);
                return;
            case 2:
                d3b d3bVar3 = (d3b) this.b;
                TLObject tLObject = (TLObject) this.c;
                ca7 ca7Var2 = (ca7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                li7.s1(d3bVar3.a).k4(messages_messages.users, false);
                li7.s1(d3bVar3.a).d4(messages_messages.chats, false);
                d3bVar3.G2 = true;
                d3bVar3.F2 = false;
                if (d3bVar3.k3 != null && (message = ca7Var2.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                d3bVar3.i2(ca7Var2, null);
                return;
            case 3:
                Runnable runnable = (Runnable) this.b;
                u11 u11Var3 = (u11) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                u11Var3.c(false);
                d3b.d2(twoStepVerificationActivity);
                return;
            case 4:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e S = LaunchActivity.S();
                m41 b0 = S != null ? m41.b0(S) : m41.Y();
                e41 q = runnable2 == null ? document != null ? b0.q(document, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document != null ? b0.r(document, charSequence, jh6.M0(2131749829, null), runnable2) : b0.K(R.raw.contact_check, charSequence, jh6.M0(2131749829, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 5:
                ((d3b) this.b).H1((ce) this.c, (ca7) this.d);
                return;
            case 6:
                d3b d3bVar4 = (d3b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                String str2 = (String) this.c;
                long j3 = tL_starGiftUnique2.gift_id;
                String str3 = tL_starGiftUnique2.title;
                String o1 = d3bVar4.o1();
                TLRPC.Document document2 = tL_starGiftUnique2.getDocument();
                String str4 = tL_starGiftUnique2.slug;
                ce ceVar = new ce(3, null, a.b);
                ceVar.r(500L);
                TL_stars.getUniqueStarGiftValueInfo getuniquestargiftvalueinfo = new TL_stars.getUniqueStarGiftValueInfo();
                getuniquestargiftvalueinfo.slug = str4;
                ConnectionsManager.getInstance(d3bVar4.a).sendRequest(getuniquestargiftvalueinfo, new lf7(d3bVar4, ceVar, document2, str2, str3, o1, j3));
                return;
            case 7:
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
            case 8:
                o5b o5bVar = (o5b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList = o5bVar.v;
                boolean[] zArr = o5bVar.r;
                boolean[] zArr2 = o5bVar.t;
                ArrayList[] arrayListArr = o5bVar.q;
                int i4 = o5bVar.a;
                boolean z5 = !o5bVar.e;
                o5bVar.c = System.currentTimeMillis();
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    boolean z6 = false;
                    li7.s1(i4).k4(starsStatus.users, false);
                    li7.s1(i4).d4(starsStatus.chats, false);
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
                            boolean[] zArr3 = o5bVar.u;
                            boolean z7 = (starsStatus.flags & 1) == 0;
                            zArr3[i6] = z7;
                            if (z7) {
                                zArr2[i6] = false;
                            }
                            o5bVar.s[i6] = zArr3[i6] ? null : starsStatus.next_offset;
                            i6++;
                        }
                        z3 = true;
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(starsStatus.subscriptions);
                        o5bVar.x = false;
                        o5bVar.w = starsStatus.subscriptions_next_offset;
                        o5bVar.y = (starsStatus.flags & 4) == 0;
                        z = true;
                    } else {
                        z = false;
                    }
                    long j5 = o5bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j5 != starsAmount.amount) {
                        z5 = true;
                    }
                    o5bVar.f = starsAmount;
                    o5bVar.g = j;
                    z2 = z3;
                } else {
                    z = false;
                    z2 = false;
                }
                o5bVar.d = false;
                o5bVar.e = true;
                if (z5) {
                    ru7.f(i4).k(ru7.B3, new Object[0]);
                }
                if (z2) {
                    ru7.f(i4).k(ru7.C3, new Object[0]);
                }
                if (z) {
                    ru7.f(i4).k(ru7.D3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 9:
                o5b o5bVar2 = (o5b) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    o5bVar2.Q.remove(num);
                    o5bVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 10:
                boolean[] zArr4 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                vy0[] vy0VarArr = (vy0[]) this.d;
                zArr4[0] = false;
                am.w1(editTextBoldCursor);
                vy0VarArr[0].dismiss();
                return;
            case 11:
                adb adbVar = (adb) this.b;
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
                    char c2 = c;
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.J1;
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
                        boolean z8 = b2;
                        try {
                            if (inputStream2 == null) {
                                try {
                                    file = new File(uri.getPath());
                                } catch (Exception e) {
                                    e = e;
                                    i = i3;
                                    inputStream3 = inputStream2;
                                    z4 = z8 ? 1 : 0;
                                    lf4.g(e, z4);
                                    if (inputStream3 != null) {
                                    }
                                    str = null;
                                    if (str != null) {
                                    }
                                    i8++;
                                    c = c2;
                                    i3 = i;
                                    b2 = 1;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = inputStream2;
                                    if (inputStream == null) {
                                    }
                                }
                                if (file.exists()) {
                                    inputStream3 = new FileInputStream(file);
                                    bArr = new byte[12];
                                    if (inputStream3.read(bArr, i3, 12) != 12) {
                                        try {
                                            b = bArr[i3];
                                            i = i3;
                                        } catch (Exception e2) {
                                            e = e2;
                                            i = i3;
                                        }
                                        if (b == -119) {
                                            try {
                                            } catch (Exception e3) {
                                                e = e3;
                                                z4 = true;
                                                lf4.g(e, z4);
                                                if (inputStream3 != null) {
                                                }
                                                str = null;
                                                if (str != null) {
                                                }
                                                i8++;
                                                c = c2;
                                                i3 = i;
                                                b2 = 1;
                                            }
                                            if (bArr[z8 ? 1 : 0] == 80 && bArr[c2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                str = "png";
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e4) {
                                                    lf4.g(e4, z8);
                                                }
                                                if (str != null) {
                                                    boolean equals = "tgs".equals(str);
                                                    if (bool == null) {
                                                        bool = Boolean.valueOf(equals);
                                                    } else if (bool.booleanValue() != equals) {
                                                        continue;
                                                    }
                                                    if (adbVar.I) {
                                                        return;
                                                    }
                                                    bfa bfaVar = new bfa();
                                                    bfaVar.e = equals;
                                                    String p = MediaController.p((equals ? 64 : 512) << 10, uri, str);
                                                    bfaVar.a = p;
                                                    if (p == null) {
                                                        continue;
                                                    } else {
                                                        if (equals) {
                                                            bfaVar.d = "application/x-tgsticker";
                                                        } else {
                                                            BitmapFactory.decodeFile(p, options);
                                                            int i9 = options.outWidth;
                                                            if ((i9 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i9 > 0 && i9 <= 512)) {
                                                                bfaVar.d = "image/".concat(str);
                                                                bfaVar.c = true;
                                                            }
                                                        }
                                                        if (arrayList4 != null && arrayList4.size() == size2 && (arrayList4.get(i8) instanceof String)) {
                                                            bfaVar.b = (String) arrayList4.get(i8);
                                                        } else {
                                                            bfaVar.b = "#️⃣";
                                                        }
                                                        arrayList5.add(bfaVar);
                                                        if (arrayList5.size() >= 200) {
                                                            am.f3(new j0b((Object) adbVar, (Object) arrayList5, (Object) bool, (byte) 12));
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                        if (b == 31 && bArr[1] == -117) {
                                            try {
                                                inputStream3.close();
                                            } catch (Exception e5) {
                                                lf4.g(e5, true);
                                            }
                                            str = "tgs";
                                        } else {
                                            String lowerCase = new String(bArr).toLowerCase();
                                            if (lowerCase.startsWith("riff") && lowerCase.endsWith("webp")) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e6) {
                                                    lf4.g(e6, true);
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
                                throw th;
                            }
                            try {
                                inputStream.close();
                                throw th;
                            } catch (Exception e7) {
                                lf4.g(e7, true);
                                throw th;
                            }
                        }
                        inputStream3 = inputStream2;
                    } else {
                        i = i3;
                    }
                    i8++;
                    c = c2;
                    i3 = i;
                    b2 = 1;
                }
                am.f3(new j0b((Object) adbVar, (Object) arrayList5, (Object) bool, (byte) 12));
                return;
            case 12:
                adb adbVar2 = (adb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                adbVar2.O1 = arrayList6;
                if (arrayList6.isEmpty()) {
                    adbVar2.dismiss();
                    return;
                }
                adbVar2.j1.f();
                if (bool2.booleanValue()) {
                    adbVar2.P1 = new HashMap();
                    int size3 = adbVar2.O1.size();
                    for (int i10 = 0; i10 < size3; i10++) {
                        bfa bfaVar2 = (bfa) adbVar2.O1.get(i10);
                        adbVar2.P1.put(bfaVar2.a, bfaVar2);
                        gf4.H(adbVar2.a).j0(false, 67108864, bfaVar2.a, true);
                    }
                }
                adbVar2.O0();
                return;
            case 13:
                adb adbVar3 = (adb) this.b;
                String str7 = (String) this.c;
                bfa bfaVar3 = (bfa) this.d;
                if (adbVar3.I) {
                    return;
                }
                adbVar3.P1.remove(str7);
                if ("application/x-tgsticker".equals(bfaVar3.d)) {
                    bfaVar3.c = true;
                    int indexOf = adbVar3.O1.indexOf(bfaVar3);
                    if (indexOf >= 0) {
                        zf9 L = adbVar3.i1.L(indexOf);
                        if (L != null) {
                            ((ebb) L.a).setSticker(bfaVar3);
                        }
                    } else {
                        adbVar3.j1.f();
                    }
                } else {
                    adbVar3.H0(bfaVar3);
                }
                if (adbVar3.P1.isEmpty()) {
                    adbVar3.O0();
                    return;
                }
                return;
            case 14:
                adb adbVar4 = (adb) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                e eVar = adbVar4.B1;
                TLRPC.StickerSet stickerSet = adbVar4.I1.set;
                int i11 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error2 == null) {
                        if (adbVar4.Z1) {
                            e41.g(eVar, new tbb(adbVar4.r1.getContext(), adbVar4.I1, 1, 2, null, adbVar4.H0), 1500).j();
                        }
                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            rx6.d0(adbVar4.a).D1(eVar, true, i11, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                        }
                    } else {
                        Toast.makeText(adbVar4.getContext(), jh6.M0(2131751064, null), 0).show();
                    }
                } catch (Exception e8) {
                    lf4.g(e8, true);
                }
                rx6.d0(adbVar4.a).c1(i11, false, true);
                return;
            case 15:
                adb adbVar5 = (adb) this.b;
                String str8 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLRPC.TL_stickers_checkShortName tL_stickers_checkShortName = new TLRPC.TL_stickers_checkShortName();
                tL_stickers_checkShortName.short_name = str8;
                adbVar5.f2 = ConnectionsManager.getInstance(adbVar5.a).sendRequest(tL_stickers_checkShortName, new fv8(adbVar5, str8, textView, (byte) 24), 2);
                return;
            case 16:
                gdb gdbVar = (gdb) this.b;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) this.c;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str9 = tL_messages_searchStickerSets.q;
                hdb hdbVar = gdbVar.a;
                String str10 = hdbVar.S;
                ydc ydcVar = hdbVar.e;
                if (str9.equals(str10)) {
                    gdbVar.a();
                    ydcVar.b.h.getProgressDrawable().e = false;
                    hdbVar.O = 0;
                    ydcVar.b(true);
                    hdbVar.F.addAll(tL_messages_foundStickerSets.sets);
                    hdbVar.f();
                    return;
                }
                return;
            case 17:
                meb mebVar = (meb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i12 = mebVar.a;
                mebVar.R = true;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    mebVar.S = null;
                    ru7.f(i12).k(ru7.e3, new Object[0]);
                    return;
                } else if (!(tLObject5 instanceof TL_stories.canSendStoryCount)) {
                    mebVar.m(tL_error3);
                    return;
                } else {
                    mebVar.S = new ty(1, ((TL_stories.canSendStoryCount) tLObject5).count_remains, -1L);
                    ru7.f(i12).k(ru7.e3, new Object[0]);
                    return;
                }
            case 18:
                zdb zdbVar = (zdb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                Runnable runnable5 = (Runnable) this.d;
                ceb cebVar = zdbVar.q;
                ArrayList arrayList7 = zdbVar.G;
                ArrayList arrayList8 = zdbVar.i;
                ArrayList arrayList9 = zdbVar.H;
                zdbVar.F = 0;
                zdbVar.C = false;
                zdbVar.D = true;
                zdbVar.r = true;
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
                    ca7 ca7Var3 = new ca7(zdbVar.c, new ydb(zdbVar, zdbVar.d, botpreviewmedia));
                    int i15 = 0;
                    while (true) {
                        if (i15 >= arrayList12.size()) {
                            ca7Var = null;
                        } else if (li7.s0(((ca7) arrayList12.get(i15)).l.media, botpreviewmedia.media)) {
                            ca7Var = (ca7) arrayList12.get(i15);
                        } else {
                            i15++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = ca7Var3.l;
                    TLRPC.Message message2 = ca7Var3.k;
                    if (ca7Var == null) {
                        f1 = zdbVar.I;
                        zdbVar.I = f1 + 1;
                    } else {
                        f1 = ca7Var.f1();
                    }
                    message2.id = f1;
                    storyItem2.id = f1;
                    ca7Var3.j = zdbVar;
                    ca7Var3.r0(false);
                    if (arrayList9.isEmpty()) {
                        arrayList9.add(new ArrayList());
                    }
                    ((ArrayList) arrayList9.get(0)).add(Integer.valueOf(ca7Var3.f1()));
                    arrayList8.add(ca7Var3);
                }
                am.r(cebVar);
                am.f3(cebVar);
                if (runnable5 != null) {
                    am.f3(runnable5);
                    return;
                }
                return;
            case 19:
                zdb zdbVar2 = (zdb) this.b;
                ydb ydbVar = (ydb) this.c;
                qd qdVar = (qd) this.d;
                ArrayList arrayList13 = zdbVar2.i;
                while (i3 < arrayList13.size()) {
                    ca7 ca7Var4 = (ca7) arrayList13.get(i3);
                    if (ca7Var4 != null && (storyItem = ca7Var4.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = ydbVar.media;
                        TLRPC.Document document3 = messageMedia2.document;
                        if (document3 != null) {
                            TLRPC.Document document4 = messageMedia.document;
                            if (document4 == null) {
                                continue;
                            } else if (document4.id == document3.id) {
                                qdVar.a((ydb) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            qdVar.a((ydb) storyItem);
                            return;
                        }
                    }
                    i3++;
                }
                qdVar.a(null);
                return;
            case 20:
                zfb zfbVar = (zfb) this.b;
                uo3 uo3Var = (uo3) this.c;
                long[] jArr = (long[]) this.d;
                if (zfbVar.t == null || zfbVar.x == null) {
                    return;
                }
                if (DictationAsr.C(uo3Var)) {
                    DictationAsr.T(jArr);
                    zfbVar.t.b(jArr[0], jArr[1], true);
                    return;
                } else {
                    if (DictationAsr.B(uo3Var)) {
                        zfbVar.j();
                        return;
                    }
                    return;
                }
            case 21:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                p0b p0bVar = (p0b) this.d;
                while (i3 < strArr.length) {
                    String str11 = strArr[i3];
                    if (str11 != null) {
                        AnimatedFileNative.d(str11, iArr[i3], 0L);
                    }
                    i3++;
                }
                am.f3(p0bVar);
                return;
            case 22:
                String str12 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                p0b p0bVar2 = (p0b) this.d;
                AnimatedFileNative.d(str12, iArr2[0], 0L);
                am.f3(p0bVar2);
                return;
            case 23:
                zhb zhbVar = (zhb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                li7 li7Var = (li7) this.d;
                eib eibVar = zhbVar.a0;
                zhbVar.w.setLoading(false);
                if (tLObject7 != null) {
                    int i16 = eib.T1;
                    ArrayList D0 = eibVar.D0();
                    for (int i17 = 0; i17 < D0.size(); i17++) {
                        TLRPC.User user = (TLRPC.User) D0.get(i17);
                        if (user != null && (contains = zhbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i18 = user.flags2;
                            user.flags2 = contains ? i18 | 4 : i18 & (-5);
                            li7Var.j4(user, false, false);
                        }
                    }
                }
                eibVar.A0();
                if (eibVar.P1) {
                    eibVar.B0(new cib(1, eibVar.a, (ArrayList) null), new nd8(eibVar, b2), false);
                    return;
                } else {
                    eibVar.A0();
                    eibVar.h1.C(0);
                    return;
                }
            case 24:
                bkb bkbVar = (bkb) this.b;
                ((kgb) this.c).O0 = (File) this.d;
                xib xibVar = bkbVar.e1;
                if (xibVar != null) {
                    xibVar.b.h3.O(false);
                    return;
                }
                return;
            case 25:
                bkb bkbVar2 = (bkb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable6 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), bkbVar2.C0.getMatrix(), true);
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
                am.f3(runnable6);
                return;
            case 26:
                lkb lkbVar = (lkb) this.b;
                feb febVar = (feb) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ukb ukbVar = lkbVar.d;
                ukbVar.o0.D(ukbVar.h, febVar.d, arrayList14);
                return;
            case 27:
                ((MediaBrowserService.Result) ((cp6) this.c).b).sendResult(((msb) this.b).d((String) this.d));
                return;
            case 28:
                ((lsb) this.b).q((String) this.c, (Bundle) this.d);
                return;
            default:
                iwb iwbVar = (iwb) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                iwb iwbVar2 = (iwb) this.d;
                if (!(tLObject8 instanceof TLRPC.TL_wallPaper)) {
                    iwbVar.r();
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject8;
                iwbVar.h0 = gf4.s(null, tL_wallPaper.document);
                ru7.f(iwbVar.F).a(iwbVar, ru7.a2);
                ru7.f(iwbVar.F).a(iwbVar, ru7.b2);
                gf4.H(iwbVar2.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                return;
        }
    }

    public /* synthetic */ j0b(d3b d3bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str) {
        this.a = (byte) 6;
        this.b = d3bVar;
        this.d = tL_starGiftUnique;
        this.c = str;
    }

    public /* synthetic */ j0b(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
