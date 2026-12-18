// default package

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eza(pcb pcbVar, Runnable runnable, k21 k21Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 8;
        this.c = runnable;
        this.b = k21Var;
        this.d = twoStepVerificationActivity;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:209|(3:210|211|212)|213|214|(3:340|341|(12:343|217|218|219|220|221|222|(4:224|225|(2:297|(2:309|(2:313|314))(3:303|304|305))(3:241|242|243)|(4:245|(1:247)(2:289|(1:291))|248|(5:250|(1:252)(1:286)|253|254|(1:285)(4:(2:257|(1:262))(1:284)|(1:276)(1:268)|269|(3:271|272|273)(1:274)))(2:287|288))(1:292))|329|330|323|(0)(0)))|216|217|218|219|220|221|222|(0)|329|330|323|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(19:209|210|211|212|213|214|(3:340|341|(12:343|217|218|219|220|221|222|(4:224|225|(2:297|(2:309|(2:313|314))(3:303|304|305))(3:241|242|243)|(4:245|(1:247)(2:289|(1:291))|248|(5:250|(1:252)(1:286)|253|254|(1:285)(4:(2:257|(1:262))(1:284)|(1:276)(1:268)|269|(3:271|272|273)(1:274)))(2:287|288))(1:292))|329|330|323|(0)(0)))|216|217|218|219|220|221|222|(0)|329|330|323|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x04f7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x04f8, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x04fd, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x04fe, code lost:
    
        r7 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0501, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0502, code lost:
    
        r7 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:224:0x047f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0508 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0596 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:357:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        boolean z;
        String str;
        TLRPC.Message message;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        char c;
        InputStream inputStream;
        Throwable th;
        boolean z5;
        InputStream inputStream2;
        File file;
        int i;
        byte[] bArr;
        boolean z6;
        ug7 ug7Var;
        int f1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        char c2 = 2;
        long j2 = 0;
        InputStream inputStream3 = null;
        byte b2 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                int i3 = 7;
                fza fzaVar = (fza) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                m0b m0bVar = fzaVar.s;
                if (m0bVar.M0) {
                    fzaVar.d = arrayList;
                    fzaVar.r--;
                    if (!dg2.T(fzaVar.n)) {
                        ArrayList arrayList3 = fzaVar.e.g;
                        arrayList3.clear();
                        arrayList3.addAll(arrayList2);
                    }
                    if (fzaVar.r == 0) {
                        int i4 = 0;
                        while (true) {
                            hza[] hzaVarArr = m0bVar.b0;
                            if (i4 < hzaVarArr.length) {
                                hza hzaVar = hzaVarArr[i4];
                                int i5 = i3;
                                if (hzaVar.y == i5) {
                                    if (fzaVar.h == 0) {
                                        hzaVar.r.e(false, true);
                                    } else {
                                        m0bVar.j(hzaVar.h, 0, null);
                                    }
                                }
                                i4++;
                                i3 = i5;
                            }
                        }
                    }
                    fzaVar.f();
                    return;
                }
                return;
            case 1:
                byte b3 = 4;
                iza izaVar = (iza) this.c;
                String str2 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                izaVar.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b4 = 16;
                if (lowerCase.length() == 0) {
                    cm.f3(new gka(izaVar, new ArrayList(), b4));
                    return;
                }
                String S0 = on6.D0().S0(lowerCase, true, false);
                String str3 = (lowerCase.equals(S0) || S0.length() == 0) ? null : S0;
                int i6 = (str3 != null ? 1 : 0) + 1;
                String[] strArr = new String[i6];
                strArr[0] = lowerCase;
                if (str3 != null) {
                    strArr[1] = str3;
                }
                ArrayList arrayList5 = new ArrayList();
                int i7 = 0;
                while (i7 < arrayList4.size()) {
                    ug7 ug7Var2 = (ug7) arrayList4.get(i7);
                    int i8 = 0;
                    while (true) {
                        if (i8 < i6) {
                            String str4 = strArr[i8];
                            String J0 = ug7Var2.J0();
                            if (J0 == null || J0.length() == 0) {
                                b = b3;
                            } else if (J0.toLowerCase().contains(str4)) {
                                arrayList5.add(ug7Var2);
                            } else {
                                b = b3;
                                if (izaVar.r == b) {
                                    int i9 = ug7Var2.D;
                                    TLRPC.Message message2 = ug7Var2.k;
                                    TLRPC.Document document = i9 == 0 ? ug7.o1(message2).webpage.document : ug7.o1(message2).document;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < document.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i10);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str5 = documentAttribute.performer;
                                                boolean contains2 = str5 != null ? str5.toLowerCase().contains(str4) : false;
                                                z = (contains2 || (str = documentAttribute.title) == null) ? contains2 : str.toLowerCase().contains(str4);
                                            } else {
                                                i10++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList5.add(ug7Var2);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i8++;
                            b3 = b;
                        }
                    }
                    b = b3;
                    i7++;
                    b3 = b;
                }
                cm.f3(new gka(izaVar, arrayList5, b4));
                return;
            case 2:
                s2b s2bVar = (s2b) this.c;
                boolean[] zArr = (boolean[]) this.b;
                kg7 kg7Var = (kg7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                s2bVar.g = false;
                s2bVar.a();
                kg7Var.run();
                return;
            case 3:
                h7b h7bVar = (h7b) this.c;
                ni6 ni6Var = (ni6) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                li6 li6Var = h7bVar.K;
                if (li6Var == null || h7bVar.L != ni6Var) {
                    return;
                }
                li6Var.a(clickableSpan);
                h7bVar.L = null;
                h7bVar.y.e(true);
                return;
            case 4:
                pcb pcbVar = (pcb) this.c;
                Long l = (Long) this.b;
                pcbVar.a2(l.longValue(), new a08((Object) pcbVar, (Object) l, this.d, (byte) 9));
                return;
            case 5:
                pcb pcbVar2 = (pcb) this.c;
                k21 k21Var = (k21) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                k21Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                pcbVar2.Z1.setResellPrice(jk.j(0L, kk.a));
                q99 q99Var = pcbVar2.m3;
                if (q99Var != null) {
                    q99Var.run();
                }
                pcbVar2.j().Q(R.raw.contact_check, 36, on6.a0(null, null, 2131749947, pcbVar2.p1())).j();
                return;
            case 6:
                pcb pcbVar3 = (pcb) this.c;
                k21 k21Var2 = (k21) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                k21Var2.c(false);
                pcbVar3.j().g0(tL_error, false);
                return;
            case 7:
                pcb pcbVar4 = (pcb) this.c;
                TLObject tLObject = (TLObject) this.b;
                ug7 ug7Var3 = (ug7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                ep7.s1(pcbVar4.a).k4(messages_messages.users, false);
                ep7.s1(pcbVar4.a).d4(messages_messages.chats, false);
                pcbVar4.J2 = true;
                pcbVar4.I2 = false;
                if (pcbVar4.o3 != null && (message = ug7Var3.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                pcbVar4.i2(ug7Var3, null);
                return;
            case 8:
                Runnable runnable = (Runnable) this.c;
                k21 k21Var3 = (k21) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                k21Var3.c(false);
                pcb.e2(twoStepVerificationActivity);
                return;
            case 9:
                Runnable runnable2 = (Runnable) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.b;
                CharSequence charSequence = (CharSequence) this.d;
                e S = LaunchActivity.S();
                d51 b0 = S != null ? d51.b0(S) : d51.Y();
                w41 q = runnable2 == null ? document2 != null ? b0.q(document2, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document2 != null ? b0.r(document2, charSequence, on6.M0(2131749801, null), runnable2) : b0.K(R.raw.contact_check, charSequence, on6.M0(2131749801, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 10:
                ((pcb) this.c).I1((ee) this.b, (ug7) this.d);
                return;
            case 11:
                pcb pcbVar5 = (pcb) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.b;
                String str6 = (String) this.d;
                long j3 = tL_starGiftUnique2.gift_id;
                String str7 = tL_starGiftUnique2.title;
                String p1 = pcbVar5.p1();
                TLRPC.Document document3 = tL_starGiftUnique2.getDocument();
                String str8 = tL_starGiftUnique2.slug;
                ee eeVar = new ee(3, null, a.b);
                eeVar.r(500L);
                TL_stars.getUniqueStarGiftValueInfo getuniquestargiftvalueinfo = new TL_stars.getUniqueStarGiftValueInfo();
                getuniquestargiftvalueinfo.slug = str8;
                ConnectionsManager.getInstance(pcbVar5.a).sendRequest(getuniquestargiftvalueinfo, new dm7(pcbVar5, eeVar, document3, str6, str7, p1, j3));
                return;
            case 12:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.b;
                String str9 = (String) this.d;
                if (tLObject2 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.StarGift starGift = ((TL_stars.TL_payments_uniqueStarGift) tLObject2).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                        Long valueOf = Long.valueOf(tL_starGiftUnique3.gift_id);
                        String str10 = tL_starGiftUnique3.title;
                        if (str10 != null) {
                            str9 = str10;
                        }
                        eVar.a(valueOf, str9);
                        return;
                    }
                }
                eVar.a(0L, str9);
                return;
            case 13:
                afb afbVar = (afb) this.c;
                TLObject tLObject3 = (TLObject) this.b;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList6 = afbVar.v;
                boolean[] zArr2 = afbVar.r;
                boolean[] zArr3 = afbVar.t;
                ArrayList[] arrayListArr = afbVar.q;
                int i11 = afbVar.a;
                boolean z7 = !afbVar.e;
                afbVar.c = System.currentTimeMillis();
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    boolean z8 = false;
                    ep7.s1(i11).k4(starsStatus.users, false);
                    ep7.s1(i11).d4(starsStatus.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr3[0]) {
                        j = 0;
                        z4 = false;
                    } else {
                        ArrayList<TL_stars.StarsTransaction> arrayList7 = starsStatus.history;
                        int size = arrayList7.size();
                        int i12 = 0;
                        while (i12 < size) {
                            TL_stars.StarsTransaction starsTransaction = arrayList7.get(i12);
                            i12++;
                            TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                            arrayListArr[z8 ? 1 : 0].add(starsTransaction2);
                            long j4 = j2;
                            arrayListArr[starsTransaction2.amount.amount > j4 ? (char) 1 : (char) 2].add(starsTransaction2);
                            j2 = j4;
                            z8 = false;
                        }
                        j = j2;
                        int i13 = 0;
                        for (int i14 = 3; i13 < i14; i14 = 3) {
                            zArr2[i13] = !arrayListArr[i13].isEmpty() || zArr2[i13];
                            boolean[] zArr4 = afbVar.u;
                            boolean z9 = (starsStatus.flags & 1) == 0;
                            zArr4[i13] = z9;
                            if (z9) {
                                zArr3[i13] = false;
                            }
                            afbVar.s[i13] = zArr4[i13] ? null : starsStatus.next_offset;
                            i13++;
                        }
                        z4 = true;
                    }
                    if (arrayList6.isEmpty()) {
                        arrayList6.addAll(starsStatus.subscriptions);
                        afbVar.x = false;
                        afbVar.w = starsStatus.subscriptions_next_offset;
                        afbVar.y = (starsStatus.flags & 4) == 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j5 = afbVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j5 != starsAmount.amount) {
                        z7 = true;
                    }
                    afbVar.f = starsAmount;
                    afbVar.g = j;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                afbVar.d = false;
                afbVar.e = true;
                if (z7) {
                    v18.f(i11).k(v18.B3, new Object[0]);
                }
                if (z3) {
                    v18.f(i11).k(v18.C3, new Object[0]);
                }
                if (z2) {
                    v18.f(i11).k(v18.D3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 14:
                afb afbVar2 = (afb) this.c;
                HashSet hashSet = (HashSet) this.b;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    afbVar2.Q.remove(num);
                    afbVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 15:
                boolean[] zArr5 = (boolean[]) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                jz0[] jz0VarArr = (jz0[]) this.d;
                zArr5[0] = false;
                cm.w1(editTextBoldCursor);
                jz0VarArr[0].dismiss();
                return;
            case 16:
                lmb lmbVar = (lmb) this.c;
                ArrayList arrayList8 = (ArrayList) this.b;
                ArrayList arrayList9 = (ArrayList) this.d;
                ArrayList arrayList10 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size2 = arrayList8.size();
                Boolean bool = null;
                int i15 = 0;
                while (i15 < size2) {
                    Object obj = arrayList8.get(i15);
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        c = c2;
                        String str11 = "webp";
                        try {
                            try {
                                inputStream = a.b.getContentResolver().openInputStream(uri);
                            } catch (Throwable th2) {
                                th = th2;
                                if (inputStream3 != null) {
                                    throw th;
                                }
                                try {
                                    inputStream3.close();
                                    throw th;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    throw th;
                                }
                            }
                        } catch (Exception unused) {
                            inputStream = inputStream3;
                        }
                        if (inputStream == null) {
                            try {
                                file = new File(uri.getPath());
                            } catch (Exception e2) {
                                e = e2;
                                z5 = b2;
                                inputStream2 = inputStream;
                                pj4.g(e, z5);
                                if (inputStream2 != null) {
                                }
                                str11 = null;
                                if (str11 != null) {
                                }
                                i15++;
                                c2 = c;
                                inputStream3 = null;
                                b2 = 1;
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream3 = inputStream;
                                if (inputStream3 != null) {
                                }
                            }
                            if (file.exists()) {
                                inputStream2 = new FileInputStream(file);
                                bArr = new byte[12];
                                byte b5 = b2;
                                if (inputStream2.read(bArr, 0, 12) == 12) {
                                    try {
                                        byte b6 = bArr[0];
                                        if (b6 == -119 && bArr[b5] == 80 && bArr[c] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                            str11 = "png";
                                            try {
                                                inputStream2.close();
                                            } catch (Exception e3) {
                                                e = e3;
                                                z6 = b5;
                                                pj4.g(e, z6);
                                                if (str11 != null) {
                                                }
                                                i15++;
                                                c2 = c;
                                                inputStream3 = null;
                                                b2 = 1;
                                            }
                                        } else if (b6 == 31 && bArr[1] == -117) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception e4) {
                                                pj4.g(e4, true);
                                            }
                                            str11 = "tgs";
                                        } else {
                                            String lowerCase2 = new String(bArr).toLowerCase();
                                            if (lowerCase2.startsWith("riff") && lowerCase2.endsWith("webp")) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    z6 = 1;
                                                    pj4.g(e, z6);
                                                    if (str11 != null) {
                                                    }
                                                    i15++;
                                                    c2 = c;
                                                    inputStream3 = null;
                                                    b2 = 1;
                                                }
                                            }
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        z5 = 1;
                                        pj4.g(e, z5);
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception e7) {
                                                Exception e8 = e7;
                                                pj4.g(e8, z5);
                                                str11 = null;
                                                if (str11 != null) {
                                                }
                                                i15++;
                                                c2 = c;
                                                inputStream3 = null;
                                                b2 = 1;
                                            }
                                        }
                                        str11 = null;
                                        if (str11 != null) {
                                        }
                                        i15++;
                                        c2 = c;
                                        inputStream3 = null;
                                        b2 = 1;
                                    }
                                    if (str11 != null) {
                                        boolean equals = "tgs".equals(str11);
                                        if (bool == null) {
                                            bool = Boolean.valueOf(equals);
                                        } else if (bool.booleanValue() != equals) {
                                            continue;
                                        }
                                        if (lmbVar.L) {
                                            return;
                                        }
                                        goa goaVar = new goa();
                                        goaVar.e = equals;
                                        String o = MediaController.o((equals ? 64 : 512) << 10, uri, str11);
                                        goaVar.a = o;
                                        if (o == null) {
                                            continue;
                                        } else {
                                            if (equals) {
                                                goaVar.d = "application/x-tgsticker";
                                            } else {
                                                BitmapFactory.decodeFile(o, options);
                                                int i16 = options.outWidth;
                                                if ((i16 == 512 && (i = options.outHeight) > 0 && i <= 512) || (options.outHeight == 512 && i16 > 0 && i16 <= 512)) {
                                                    goaVar.d = "image/".concat(str11);
                                                    goaVar.c = true;
                                                }
                                            }
                                            if (arrayList9 != null && arrayList9.size() == size2 && (arrayList9.get(i15) instanceof String)) {
                                                goaVar.b = (String) arrayList9.get(i15);
                                            } else {
                                                goaVar.b = "#️⃣";
                                            }
                                            arrayList10.add(goaVar);
                                            if (arrayList10.size() >= 200) {
                                                cm.f3(new eza((Object) lmbVar, (Object) arrayList10, (Object) bool, (byte) 17));
                                                return;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                inputStream2.close();
                                str11 = null;
                                if (str11 != null) {
                                }
                            }
                        }
                        inputStream2 = inputStream;
                        bArr = new byte[12];
                        byte b52 = b2;
                        if (inputStream2.read(bArr, 0, 12) == 12) {
                        }
                        inputStream2.close();
                        str11 = null;
                        if (str11 != null) {
                        }
                    } else {
                        c = c2;
                    }
                    i15++;
                    c2 = c;
                    inputStream3 = null;
                    b2 = 1;
                }
                cm.f3(new eza((Object) lmbVar, (Object) arrayList10, (Object) bool, (byte) 17));
                return;
            case 17:
                lmb lmbVar2 = (lmb) this.c;
                ArrayList arrayList11 = (ArrayList) this.b;
                Boolean bool2 = (Boolean) this.d;
                lmbVar2.R1 = arrayList11;
                if (arrayList11.isEmpty()) {
                    lmbVar2.dismiss();
                    return;
                }
                lmbVar2.m1.f();
                if (bool2.booleanValue()) {
                    lmbVar2.S1 = new HashMap();
                    int size3 = lmbVar2.R1.size();
                    for (int i17 = 0; i17 < size3; i17++) {
                        goa goaVar2 = (goa) lmbVar2.R1.get(i17);
                        lmbVar2.S1.put(goaVar2.a, goaVar2);
                        kj4.H(lmbVar2.a).j0(false, 67108864, goaVar2.a, true);
                    }
                }
                lmbVar2.O0();
                return;
            case 18:
                lmb lmbVar3 = (lmb) this.c;
                String str12 = (String) this.b;
                goa goaVar3 = (goa) this.d;
                if (lmbVar3.L) {
                    return;
                }
                lmbVar3.S1.remove(str12);
                if ("application/x-tgsticker".equals(goaVar3.d)) {
                    goaVar3.c = true;
                    int indexOf = lmbVar3.R1.indexOf(goaVar3);
                    if (indexOf >= 0) {
                        co9 N = lmbVar3.l1.N(indexOf);
                        if (N != null) {
                            ((pkb) N.a).setSticker(goaVar3);
                        }
                    } else {
                        lmbVar3.m1.f();
                    }
                } else {
                    lmbVar3.H0(goaVar3);
                }
                if (lmbVar3.S1.isEmpty()) {
                    lmbVar3.O0();
                    return;
                }
                return;
            case 19:
                lmb lmbVar4 = (lmb) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                e eVar2 = lmbVar4.E1;
                TLRPC.StickerSet stickerSet = lmbVar4.L1.set;
                int i18 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error2 == null) {
                        if (lmbVar4.c2) {
                            w41.g(eVar2, new elb(lmbVar4.u1.getContext(), lmbVar4.L1, 1, 2, null, lmbVar4.K0), 1500).j();
                        }
                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            l47.d0(lmbVar4.a).D1(eVar2, true, i18, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                        }
                    } else {
                        Toast.makeText(lmbVar4.getContext(), on6.M0(2131751064, null), 0).show();
                    }
                } catch (Exception e9) {
                    pj4.g(e9, true);
                }
                l47.d0(lmbVar4.a).c1(i18, false, true);
                return;
            case 20:
                lmb lmbVar5 = (lmb) this.c;
                String str13 = (String) this.b;
                TextView textView = (TextView) this.d;
                TLRPC.TL_stickers_checkShortName tL_stickers_checkShortName = new TLRPC.TL_stickers_checkShortName();
                tL_stickers_checkShortName.short_name = str13;
                lmbVar5.i2 = ConnectionsManager.getInstance(lmbVar5.a).sendRequest(tL_stickers_checkShortName, new nh8((Object) lmbVar5, (Object) str13, (Object) textView, (byte) 27), 2);
                return;
            case 21:
                rmb rmbVar = (rmb) this.c;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) this.b;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str14 = tL_messages_searchStickerSets.q;
                smb smbVar = rmbVar.a;
                String str15 = smbVar.V;
                soc socVar = smbVar.e;
                if (str14.equals(str15)) {
                    rmbVar.a();
                    socVar.b.h.getProgressDrawable().e = false;
                    smbVar.R = 0;
                    socVar.b(true);
                    smbVar.I.addAll(tL_messages_foundStickerSets.sets);
                    smbVar.f();
                    return;
                }
                return;
            case 22:
                vnb vnbVar = (vnb) this.c;
                TLObject tLObject5 = (TLObject) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int i19 = vnbVar.a;
                vnbVar.R = true;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    vnbVar.S = null;
                    v18.f(i19).k(v18.e3, new Object[0]);
                    return;
                } else if (!(tLObject5 instanceof TL_stories.canSendStoryCount)) {
                    vnbVar.m(tL_error3);
                    return;
                } else {
                    vnbVar.S = new zy(1, ((TL_stories.canSendStoryCount) tLObject5).count_remains, -1L);
                    v18.f(i19).k(v18.e3, new Object[0]);
                    return;
                }
            case 23:
                inb inbVar = (inb) this.c;
                TLObject tLObject6 = (TLObject) this.b;
                Runnable runnable5 = (Runnable) this.d;
                lnb lnbVar = inbVar.q;
                ArrayList arrayList12 = inbVar.G;
                ArrayList arrayList13 = inbVar.i;
                ArrayList arrayList14 = inbVar.H;
                inbVar.F = 0;
                inbVar.C = false;
                inbVar.D = true;
                inbVar.r = true;
                ArrayList arrayList15 = new ArrayList();
                if (tLObject6 instanceof Vector) {
                    ArrayList<T> arrayList16 = ((Vector) tLObject6).objects;
                    int size4 = arrayList16.size();
                    int i20 = 0;
                    while (i20 < size4) {
                        Object obj2 = arrayList16.get(i20);
                        i20++;
                        arrayList15.add((TL_bots.botPreviewMedia) obj2);
                    }
                } else {
                    if (!(tLObject6 instanceof TL_bots.previewInfo)) {
                        return;
                    }
                    TL_bots.previewInfo previewinfo = (TL_bots.previewInfo) tLObject6;
                    arrayList12.clear();
                    arrayList12.addAll(previewinfo.lang_codes);
                    arrayList15.addAll(previewinfo.media);
                }
                ArrayList arrayList17 = new ArrayList(arrayList13);
                arrayList13.clear();
                arrayList14.clear();
                int size5 = arrayList15.size();
                int i21 = 0;
                while (i21 < size5) {
                    Object obj3 = arrayList15.get(i21);
                    i21++;
                    TL_bots.botPreviewMedia botpreviewmedia = (TL_bots.botPreviewMedia) obj3;
                    ug7 ug7Var4 = new ug7(inbVar.c, new hnb(inbVar, inbVar.d, botpreviewmedia));
                    int i22 = 0;
                    while (true) {
                        if (i22 >= arrayList17.size()) {
                            ug7Var = null;
                        } else if (ep7.s0(((ug7) arrayList17.get(i22)).l.media, botpreviewmedia.media)) {
                            ug7Var = (ug7) arrayList17.get(i22);
                        } else {
                            i22++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = ug7Var4.l;
                    TLRPC.Message message3 = ug7Var4.k;
                    if (ug7Var == null) {
                        f1 = inbVar.I;
                        inbVar.I = f1 + 1;
                    } else {
                        f1 = ug7Var.f1();
                    }
                    message3.id = f1;
                    storyItem2.id = f1;
                    ug7Var4.j = inbVar;
                    ug7Var4.r0(false);
                    if (arrayList14.isEmpty()) {
                        arrayList14.add(new ArrayList());
                    }
                    ((ArrayList) arrayList14.get(0)).add(Integer.valueOf(ug7Var4.f1()));
                    arrayList13.add(ug7Var4);
                }
                cm.r(lnbVar);
                cm.f3(lnbVar);
                if (runnable5 != null) {
                    cm.f3(runnable5);
                    return;
                }
                return;
            case 24:
                inb inbVar2 = (inb) this.c;
                hnb hnbVar = (hnb) this.b;
                sd sdVar = (sd) this.d;
                ArrayList arrayList18 = inbVar2.i;
                while (i2 < arrayList18.size()) {
                    ug7 ug7Var5 = (ug7) arrayList18.get(i2);
                    if (ug7Var5 != null && (storyItem = ug7Var5.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = hnbVar.media;
                        TLRPC.Document document4 = messageMedia2.document;
                        if (document4 != null) {
                            TLRPC.Document document5 = messageMedia.document;
                            if (document5 == null) {
                                continue;
                            } else if (document5.id == document4.id) {
                                sdVar.a((hnb) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            sdVar.a((hnb) storyItem);
                            return;
                        }
                    }
                    i2++;
                }
                sdVar.a(null);
                return;
            case 25:
                ppb ppbVar = (ppb) this.c;
                yr3 yr3Var = (yr3) this.b;
                long[] jArr = (long[]) this.d;
                if (ppbVar.D == null || ppbVar.I == null) {
                    return;
                }
                if (DictationAsr.E(yr3Var)) {
                    DictationAsr.X(jArr);
                    ppbVar.D.p(jArr[0], jArr[1], true);
                    return;
                } else {
                    if (DictationAsr.D(yr3Var)) {
                        ppbVar.s();
                        return;
                    }
                    return;
                }
            case 26:
                String[] strArr2 = (String[]) this.c;
                int[][] iArr = (int[][]) this.b;
                r9b r9bVar = (r9b) this.d;
                while (i2 < strArr2.length) {
                    String str16 = strArr2[i2];
                    if (str16 != null) {
                        AnimatedFileNative.d(str16, iArr[i2], 0L);
                    }
                    i2++;
                }
                cm.f3(r9bVar);
                return;
            case 27:
                String str17 = (String) this.c;
                int[][] iArr2 = (int[][]) this.b;
                r9b r9bVar2 = (r9b) this.d;
                AnimatedFileNative.d(str17, iArr2[0], 0L);
                cm.f3(r9bVar2);
                return;
            case 28:
                prb prbVar = (prb) this.c;
                TLObject tLObject7 = (TLObject) this.b;
                ep7 ep7Var = (ep7) this.d;
                urb urbVar = prbVar.d0;
                prbVar.w.setLoading(false);
                if (tLObject7 != null) {
                    int i23 = urb.W1;
                    ArrayList D0 = urbVar.D0();
                    for (int i24 = 0; i24 < D0.size(); i24++) {
                        TLRPC.User user = (TLRPC.User) D0.get(i24);
                        if (user != null && (contains = prbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i25 = user.flags2;
                            user.flags2 = contains ? i25 | 4 : i25 & (-5);
                            ep7Var.j4(user, false, false);
                        }
                    }
                }
                urbVar.A0();
                if (urbVar.S1) {
                    urbVar.B0(new srb(1, urbVar.a, (ArrayList) null), new ll8(urbVar, b2), false);
                    return;
                } else {
                    urbVar.A0();
                    urbVar.k1.E(0);
                    return;
                }
            default:
                qtb qtbVar = (qtb) this.c;
                ((aqb) this.b).O0 = (File) this.d;
                nsb nsbVar = qtbVar.h1;
                if (nsbVar != null) {
                    nsbVar.b.k3.O(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ eza(iza izaVar, String str, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = izaVar;
        this.d = str;
        this.b = arrayList;
    }

    public /* synthetic */ eza(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
