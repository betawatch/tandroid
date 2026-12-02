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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qxa(xza xzaVar, Runnable runnable, x01 x01Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 0;
        this.b = runnable;
        this.c = x01Var;
        this.d = twoStepVerificationActivity;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:254|(3:255|256|257)|258|259|(3:391|392|(9:394|263|264|265|(4:267|268|(2:339|(2:351|(3:355|356|357))(3:345|346|347))(3:284|285|286)|(4:288|(1:290)(2:332|(1:334))|291|(5:293|(1:295)(1:329)|296|297|(1:328)(4:(2:300|(1:305))(1:327)|(1:319)(1:311)|312|(3:314|315|316)(1:317)))(2:330|331))(1:335))|372|373|366|(0)(0)))(1:261)|262|263|264|265|(0)|372|373|366|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(3:391|392|(9:394|263|264|265|(4:267|268|(2:339|(2:351|(3:355|356|357))(3:345|346|347))(3:284|285|286)|(4:288|(1:290)(2:332|(1:334))|291|(5:293|(1:295)(1:329)|296|297|(1:328)(4:(2:300|(1:305))(1:327)|(1:319)(1:311)|312|(3:314|315|316)(1:317)))(2:330|331))(1:335))|372|373|366|(0)(0)))(1:261)|264|265|(0)|372|373|366|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x065e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x065f, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0664, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0665, code lost:
    
        r5 = r21 ? 1 : 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0707 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x066c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x06fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:388:? A[SYNTHETIC] */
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
        z77 z77Var;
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
                x01 x01Var = (x01) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                x01Var.c(false);
                xza.b2(twoStepVerificationActivity);
                return;
            case 1:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e S = LaunchActivity.S();
                p31 b0 = S != null ? p31.b0(S) : p31.Y();
                h31 q = runnable2 == null ? document != null ? b0.q(document, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document != null ? b0.r(document, charSequence, ue6.M0(2131749826, null), runnable2) : b0.K(R.raw.contact_check, charSequence, ue6.M0(2131749826, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 2:
                ((xza) this.b).F1((hd) this.c, (z77) this.d);
                return;
            case 3:
                xza xzaVar = (xza) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                String str2 = (String) this.d;
                long j3 = tL_starGiftUnique.gift_id;
                String str3 = tL_starGiftUnique.title;
                String n1 = xzaVar.n1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str4 = tL_starGiftUnique.slug;
                hd hdVar = new hd(3, null, a.b);
                hdVar.q(500L);
                TL_stars.getUniqueStarGiftValueInfo getuniquestargiftvalueinfo = new TL_stars.getUniqueStarGiftValueInfo();
                getuniquestargiftvalueinfo.slug = str4;
                ConnectionsManager.getInstance(xzaVar.a).sendRequest(getuniquestargiftvalueinfo, new fd7(xzaVar, hdVar, document2, str2, str3, n1, j3));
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
                j2b j2bVar = (j2b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                Runnable runnable3 = (Runnable) this.b;
                ArrayList arrayList = j2bVar.v;
                boolean[] zArr = j2bVar.r;
                boolean[] zArr2 = j2bVar.t;
                ArrayList[] arrayListArr = j2bVar.q;
                int i3 = j2bVar.a;
                boolean z5 = !j2bVar.e;
                j2bVar.c = System.currentTimeMillis();
                if (tLObject2 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                    boolean z6 = false;
                    fg7.s1(i3).j4(starsStatus.users, false);
                    fg7.s1(i3).c4(starsStatus.chats, false);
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
                            boolean[] zArr3 = j2bVar.u;
                            boolean z7 = (starsStatus.flags & 1) == 0;
                            zArr3[i5] = z7;
                            if (z7) {
                                zArr2[i5] = false;
                            }
                            j2bVar.s[i5] = zArr3[i5] ? null : starsStatus.next_offset;
                            i5++;
                        }
                        z3 = true;
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(starsStatus.subscriptions);
                        j2bVar.x = false;
                        j2bVar.w = starsStatus.subscriptions_next_offset;
                        j2bVar.y = (starsStatus.flags & 4) == 0;
                        z = true;
                    } else {
                        z = false;
                    }
                    long j5 = j2bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j5 != starsAmount.amount) {
                        z5 = true;
                    }
                    j2bVar.f = starsAmount;
                    j2bVar.g = j;
                    z2 = z3;
                } else {
                    z = false;
                    z2 = false;
                }
                j2bVar.d = false;
                j2bVar.e = true;
                if (z5) {
                    or7.f(i3).k(or7.z3, new Object[0]);
                }
                if (z2) {
                    or7.f(i3).k(or7.A3, new Object[0]);
                }
                if (z) {
                    or7.f(i3).k(or7.B3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 6:
                j2b j2bVar2 = (j2b) this.c;
                HashSet hashSet = (HashSet) this.d;
                Runnable runnable4 = (Runnable) this.b;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    j2bVar2.Q.remove(num);
                    j2bVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 7:
                boolean[] zArr4 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                yx0[] yx0VarArr = (yx0[]) this.d;
                zArr4[0] = false;
                gl.u1(editTextBoldCursor);
                yx0VarArr[0].dismiss();
                return;
            case 8:
                u9b u9bVar = (u9b) this.b;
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
                                    zd4.g(e, z4);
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
                                                    zd4.g(e2, z8);
                                                }
                                            } else if (b2 == 31 && bArr[1] == -117) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e3) {
                                                    zd4.g(e3, true);
                                                }
                                                str = "tgs";
                                            } else {
                                                String lowerCase = new String(bArr).toLowerCase();
                                                if (lowerCase.startsWith("riff") && lowerCase.endsWith("webp")) {
                                                    try {
                                                        inputStream3.close();
                                                    } catch (Exception e4) {
                                                        zd4.g(e4, true);
                                                    }
                                                    str = "webp";
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            z4 = 1;
                                            zd4.g(e, z4);
                                            if (inputStream3 != null) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e6) {
                                                    Exception e7 = e6;
                                                    zd4.g(e7, z4);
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
                                            if (u9bVar.I) {
                                                return;
                                            }
                                            hca hcaVar = new hca();
                                            hcaVar.e = equals;
                                            String q2 = MediaController.q((equals ? 64 : 512) << 10, uri, str);
                                            hcaVar.a = q2;
                                            if (q2 == null) {
                                                continue;
                                            } else {
                                                if (equals) {
                                                    hcaVar.d = "application/x-tgsticker";
                                                } else {
                                                    BitmapFactory.decodeFile(q2, options);
                                                    int i8 = options.outWidth;
                                                    if ((i8 == 512 && (i = options.outHeight) > 0 && i <= 512) || (options.outHeight == 512 && i8 > 0 && i8 <= 512)) {
                                                        hcaVar.d = "image/".concat(str);
                                                        hcaVar.c = true;
                                                    }
                                                }
                                                if (arrayList4 != null && arrayList4.size() == size2 && (arrayList4.get(i7) instanceof String)) {
                                                    hcaVar.b = (String) arrayList4.get(i7);
                                                } else {
                                                    hcaVar.b = "#️⃣";
                                                }
                                                arrayList5.add(hcaVar);
                                                if (arrayList5.size() >= 200) {
                                                    gl.d3(new qxa((Object) u9bVar, (Object) arrayList5, (Object) bool, (byte) 9));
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
                                zd4.g(e8, true);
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
                gl.d3(new qxa((Object) u9bVar, (Object) arrayList5, (Object) bool, (byte) 9));
                return;
            case 9:
                u9b u9bVar2 = (u9b) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                u9bVar2.O1 = arrayList6;
                if (arrayList6.isEmpty()) {
                    u9bVar2.dismiss();
                    return;
                }
                u9bVar2.j1.f();
                if (bool2.booleanValue()) {
                    u9bVar2.P1 = new HashMap();
                    int size3 = u9bVar2.O1.size();
                    for (int i9 = 0; i9 < size3; i9++) {
                        hca hcaVar2 = (hca) u9bVar2.O1.get(i9);
                        u9bVar2.P1.put(hcaVar2.a, hcaVar2);
                        ud4.H(u9bVar2.a).j0(false, 67108864, hcaVar2.a, true);
                    }
                }
                u9bVar2.O0();
                return;
            case 10:
                u9b u9bVar3 = (u9b) this.b;
                String str7 = (String) this.c;
                hca hcaVar3 = (hca) this.d;
                if (u9bVar3.I) {
                    return;
                }
                u9bVar3.P1.remove(str7);
                if ("application/x-tgsticker".equals(hcaVar3.d)) {
                    hcaVar3.c = true;
                    int indexOf = u9bVar3.O1.indexOf(hcaVar3);
                    if (indexOf >= 0) {
                        zc9 L = u9bVar3.i1.L(indexOf);
                        if (L != null) {
                            ((y7b) L.a).setSticker(hcaVar3);
                        }
                    } else {
                        u9bVar3.j1.f();
                    }
                } else {
                    u9bVar3.H0(hcaVar3);
                }
                if (u9bVar3.P1.isEmpty()) {
                    u9bVar3.O0();
                    return;
                }
                return;
            case 11:
                u9b u9bVar4 = (u9b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                e eVar = u9bVar4.B1;
                TLRPC.StickerSet stickerSet = u9bVar4.I1.set;
                int i10 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error == null) {
                        if (u9bVar4.Z1) {
                            h31.g(eVar, new n8b(u9bVar4.r1.getContext(), u9bVar4.I1, 1, 2, null, u9bVar4.H0), 1500).j();
                        }
                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            nv6.d0(u9bVar4.a).D1(eVar, true, i10, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                        }
                    } else {
                        Toast.makeText(u9bVar4.getContext(), ue6.M0(2131751062, null), 0).show();
                    }
                } catch (Exception e9) {
                    zd4.g(e9, true);
                }
                nv6.d0(u9bVar4.a).c1(i10, false, true);
                return;
            case 12:
                u9b u9bVar5 = (u9b) this.b;
                String str8 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLRPC.TL_stickers_checkShortName tL_stickers_checkShortName = new TLRPC.TL_stickers_checkShortName();
                tL_stickers_checkShortName.short_name = str8;
                u9bVar5.f2 = ConnectionsManager.getInstance(u9bVar5.a).sendRequest(tL_stickers_checkShortName, new es8(u9bVar5, str8, textView, (byte) 22), 2);
                return;
            case 13:
                aab aabVar = (aab) this.b;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) this.c;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str9 = tL_messages_searchStickerSets.q;
                bab babVar = aabVar.a;
                String str10 = babVar.S;
                wac wacVar = babVar.e;
                if (str9.equals(str10)) {
                    aabVar.a();
                    wacVar.b.h.getProgressDrawable().e = false;
                    babVar.O = 0;
                    wacVar.b(true);
                    babVar.F.addAll(tL_messages_foundStickerSets.sets);
                    babVar.f();
                    return;
                }
                return;
            case 14:
                ebb ebbVar = (ebb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                int i11 = ebbVar.a;
                ebbVar.R = true;
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    ebbVar.S = null;
                    or7.f(i11).k(or7.c3, new Object[0]);
                    return;
                } else if (!(tLObject4 instanceof TL_stories.canSendStoryCount)) {
                    ebbVar.m(tL_error2);
                    return;
                } else {
                    ebbVar.S = new vx(1, ((TL_stories.canSendStoryCount) tLObject4).count_remains, -1L);
                    or7.f(i11).k(or7.c3, new Object[0]);
                    return;
                }
            case 15:
                rab rabVar = (rab) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                Runnable runnable5 = (Runnable) this.b;
                uab uabVar = rabVar.q;
                ArrayList arrayList7 = rabVar.G;
                ArrayList arrayList8 = rabVar.i;
                ArrayList arrayList9 = rabVar.H;
                rabVar.F = 0;
                rabVar.C = false;
                rabVar.D = true;
                rabVar.r = true;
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
                    z77 z77Var2 = new z77(rabVar.c, new qab(rabVar, rabVar.d, botpreviewmedia));
                    int i14 = 0;
                    while (true) {
                        if (i14 >= arrayList12.size()) {
                            z77Var = null;
                        } else if (fg7.s0(((z77) arrayList12.get(i14)).l.media, botpreviewmedia.media)) {
                            z77Var = (z77) arrayList12.get(i14);
                        } else {
                            i14++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = z77Var2.l;
                    TLRPC.Message message = z77Var2.k;
                    if (z77Var == null) {
                        e1 = rabVar.I;
                        rabVar.I = e1 + 1;
                    } else {
                        e1 = z77Var.e1();
                    }
                    message.id = e1;
                    storyItem2.id = e1;
                    z77Var2.j = rabVar;
                    z77Var2.r0(false);
                    if (arrayList9.isEmpty()) {
                        arrayList9.add(new ArrayList());
                    }
                    ((ArrayList) arrayList9.get(0)).add(Integer.valueOf(z77Var2.e1()));
                    arrayList8.add(z77Var2);
                }
                gl.r(uabVar);
                gl.d3(uabVar);
                if (runnable5 != null) {
                    gl.d3(runnable5);
                    return;
                }
                return;
            case 16:
                rab rabVar2 = (rab) this.b;
                qab qabVar = (qab) this.c;
                et etVar = (et) this.d;
                ArrayList arrayList13 = rabVar2.i;
                while (i2 < arrayList13.size()) {
                    z77 z77Var3 = (z77) arrayList13.get(i2);
                    if (z77Var3 != null && (storyItem = z77Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = qabVar.media;
                        TLRPC.Document document3 = messageMedia2.document;
                        if (document3 != null) {
                            TLRPC.Document document4 = messageMedia.document;
                            if (document4 == null) {
                                continue;
                            } else if (document4.id == document3.id) {
                                etVar.a((qab) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            etVar.a((qab) storyItem);
                            return;
                        }
                    }
                    i2++;
                }
                etVar.a(null);
                return;
            case 17:
                scb scbVar = (scb) this.b;
                sn3 sn3Var = (sn3) this.c;
                long[] jArr = (long[]) this.d;
                if (scbVar.t == null || scbVar.x == null) {
                    return;
                }
                sn3[] sn3VarArr = DictationAsr.a;
                if (sn3Var != null && sn3Var.j) {
                    DictationAsr.L(jArr);
                    scbVar.t.c(jArr[0], jArr[1], true);
                    return;
                } else {
                    if (DictationAsr.z(sn3Var)) {
                        scbVar.j();
                        return;
                    }
                    return;
                }
            case 18:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                hxa hxaVar = (hxa) this.d;
                while (i2 < strArr.length) {
                    String str11 = strArr[i2];
                    if (str11 != null) {
                        AnimatedFileNative.d(str11, iArr[i2], 0L);
                    }
                    i2++;
                }
                gl.d3(hxaVar);
                return;
            case 19:
                String str12 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                hxa hxaVar2 = (hxa) this.d;
                AnimatedFileNative.d(str12, iArr2[0], 0L);
                gl.d3(hxaVar2);
                return;
            case 20:
                ueb uebVar = (ueb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                fg7 fg7Var = (fg7) this.d;
                zeb zebVar = uebVar.a0;
                uebVar.w.setLoading(false);
                if (tLObject6 != null) {
                    int i15 = zeb.T1;
                    ArrayList D0 = zebVar.D0();
                    for (int i16 = 0; i16 < D0.size(); i16++) {
                        TLRPC.User user = (TLRPC.User) D0.get(i16);
                        if (user != null && (contains = uebVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i17 = user.flags2;
                            user.flags2 = contains ? i17 | 4 : i17 & (-5);
                            fg7Var.i4(user, false, false);
                        }
                    }
                }
                zebVar.A0();
                if (zebVar.P1) {
                    zebVar.B0(new xeb(1, zebVar.a, (ArrayList) null), new ka8(zebVar, b), false);
                    return;
                } else {
                    zebVar.A0();
                    zebVar.h1.E(0);
                    return;
                }
            case 21:
                vgb vgbVar = (vgb) this.b;
                ((ddb) this.c).O0 = (File) this.d;
                rfb rfbVar = vgbVar.e1;
                if (rfbVar != null) {
                    rfbVar.b.g3.O(false);
                    return;
                }
                return;
            case 22:
                vgb vgbVar2 = (vgb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                Runnable runnable6 = (Runnable) this.b;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), vgbVar2.C0.getMatrix(), true);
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
                fhb fhbVar = (fhb) this.b;
                xab xabVar = (xab) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ohb ohbVar = fhbVar.d;
                ohbVar.o0.D(ohbVar.h, xabVar.d, arrayList14);
                return;
            case 24:
                ((MediaBrowserService.Result) ((gp6) this.c).b).sendResult(((ipb) this.b).d((String) this.d));
                return;
            case 25:
                ((hpb) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 26:
                dtb dtbVar = (dtb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                dtb dtbVar2 = (dtb) this.d;
                if (!(tLObject7 instanceof TLRPC.TL_wallPaper)) {
                    dtbVar.r();
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject7;
                dtbVar.h0 = ud4.s(null, tL_wallPaper.document);
                or7.f(dtbVar.F).a(dtbVar, or7.Y1);
                or7.f(dtbVar.F).a(dtbVar, or7.Z1);
                ud4.H(dtbVar2.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                return;
            case 27:
                ((cwb) this.b).c0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 28:
                cwb cwbVar = (cwb) this.b;
                String str13 = (String) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                cwbVar.y = 0;
                String str14 = cwbVar.E;
                if (str14 == null || !str14.equals(str13)) {
                    return;
                }
                if (tL_error3 == null || !("THEME_SLUG_INVALID".equals(tL_error3.text) || "THEME_SLUG_OCCUPIED".equals(tL_error3.text))) {
                    cwbVar.f0(etb.w6, ue6.a0("SetUrlAvailable", null, 2131745223, str13));
                    return;
                } else {
                    cwbVar.f0(etb.p7, ue6.M0(2131745221, null));
                    return;
                }
            default:
                f fVar2 = (f) this.b;
                dtb dtbVar3 = (dtb) this.c;
                dtbVar3.f = !dtbVar3.b((File) this.d, dtbVar3.c);
                gl.d3(new pdb((Object) fVar2, (Object) dtbVar3, (byte) 16));
                return;
        }
    }

    public /* synthetic */ qxa(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ qxa(Object obj, Object obj2, Runnable runnable, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = runnable;
    }
}
