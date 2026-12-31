// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class as8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ as8(bia biaVar, bm6 bm6Var, int i, byte b) {
        this.a = b;
        this.b = biaVar;
        this.c = bm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        oj3 oj3Var;
        boolean z;
        boolean z2;
        byte b;
        q71 q71Var;
        ArrayList arrayList;
        String str;
        String str2;
        boolean z3;
        String[] strArr;
        int i;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                fs8 fs8Var = (fs8) this.b;
                ds8 ds8Var = (ds8) this.c;
                synchronized (fs8Var.a) {
                    if (fs8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) fs8Var.d.get(ds8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            if (((es8) obj).a != null) {
                                bs8 bs8Var = (bs8) fs8Var.c.get(ds8Var);
                                if (bs8Var == null) {
                                    byte b2 = 28;
                                    if (fs8Var.a()) {
                                        try {
                                            x56 d = fs8Var.h.a.d(ds8Var.a, ds8Var.b);
                                            d.b();
                                            oj3Var = new oj3(d, null, false, b2);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                qe4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            z = false;
                                            oj3Var = new oj3(null, e, z, b2);
                                        }
                                    } else {
                                        z = false;
                                        oj3Var = new oj3(null, fs8Var.n, z, b2);
                                    }
                                    synchronized (fs8Var.a) {
                                        if (fs8Var.f) {
                                            return;
                                        }
                                        if (bs8Var == null && ((Throwable) oj3Var.c) == null) {
                                            fs8Var.d(ds8Var, oj3Var);
                                        }
                                        ArrayList arrayList3 = (ArrayList) fs8Var.d.remove(ds8Var);
                                        if (arrayList3 != null) {
                                            int size2 = arrayList3.size();
                                            int i3 = z;
                                            while (i3 < size2) {
                                                Object obj2 = arrayList3.get(i3);
                                                i3++;
                                                es8 es8Var = (es8) obj2;
                                                try {
                                                    cs8 cs8Var = es8Var.a;
                                                    es8Var.a = null;
                                                    if (cs8Var != null) {
                                                        cs8Var.b(oj3Var);
                                                    }
                                                } catch (LinkageError | RuntimeException e2) {
                                                    try {
                                                        qe4.g(e2, true);
                                                    } catch (LinkageError | RuntimeException unused2) {
                                                    }
                                                }
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                }
                                oj3Var = bs8Var.a;
                                z = false;
                                synchronized (fs8Var.a) {
                                }
                            }
                        }
                    }
                    fs8Var.d.remove(ds8Var);
                    return;
                }
            case 1:
                ((PrivacyControlActivity) this.b).Q0((TLObject) this.c);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.J0();
                    return;
                }
                return;
            case 3:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                vre vreVar = (vre) this.c;
                boolean z5 = !privacySettingsActivity.Z;
                privacySettingsActivity.Z = z5;
                vreVar.setChecked(z5);
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                privacySettingsActivity2.d = (led) this.c;
                privacySettingsActivity2.J0();
                return;
            case 5:
                ((xs8) this.b).getMessagesController().y5(null, ((Long) this.c).longValue());
                return;
            case 6:
                du8 du8Var = (du8) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = du8Var.a;
                int i4 = du8Var.s;
                int size3 = arrayList4.size();
                du8Var.s = size3;
                if (i4 != size3 && du8Var.T != null) {
                    du8Var.g();
                }
                int size4 = arrayList5.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    au8 au8Var = (au8) arrayList5.get(i5);
                    if (au8Var.o && !au8Var.p) {
                        arrayList4.add(au8Var);
                    } else if (du8.i(au8Var.a, arrayList4) == null) {
                        du8 du8Var2 = au8Var.y;
                        float f = du8Var2.O;
                        RectF rectF = au8Var.c;
                        RectF rectF2 = au8Var.f;
                        ge6 ge6Var = au8Var.r;
                        if (ge6Var != null) {
                            ge6Var.a();
                            au8Var.t = false;
                            au8Var.s = false;
                        }
                        au8Var.o = true;
                        boolean z6 = rectF.left - 1.0f <= f;
                        boolean z7 = rectF.right + 1.0f >= ((float) du8Var2.getMeasuredWidth()) - f;
                        if (z6 && z7) {
                            z7 = false;
                            z6 = false;
                        }
                        au8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z6) {
                            rectF2.right = rectF2.left;
                        } else if (z7) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b3 = au8Var.a;
                            if (b3 == 3 || b3 == 2) {
                                z2 = true;
                                if (du8Var2.I == 1) {
                                    rectF2.left = rectF2.right;
                                    au8Var.e.f(z2, 0.0f);
                                    arrayList4.add(au8Var);
                                }
                            } else {
                                z2 = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            au8Var.e.f(z2, 0.0f);
                            arrayList4.add(au8Var);
                        }
                        z2 = true;
                        au8Var.e.f(z2, 0.0f);
                        arrayList4.add(au8Var);
                    }
                }
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                du8Var.invalidate();
                return;
            case 7:
                du8 du8Var3 = (du8) this.b;
                au8 au8Var2 = (au8) this.c;
                cu8 cu8Var = du8Var3.y;
                byte b4 = au8Var2.a;
                RectF rectF3 = au8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((eu8) cu8Var).b;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.Q2(f2, f3, b4);
                return;
            case 8:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                ksb ksbVar = (ksb) this.c;
                RectF rectF5 = ProfileActivity.o7;
                long j = profileActivity2.E2;
                if (j != 0) {
                    s8d b22 = profileActivity2.getMessagesController().b2(Long.valueOf(j));
                    profileActivity2.getMessagesController().e0(profileActivity2.i1, b22);
                    if (profileActivity2.I2 != null && b22 != null && j41.a(profileActivity2)) {
                        j41.D(profileActivity2, b22, profileActivity2.I2.title).j();
                    }
                    if (profileActivity2.y2.participants.participants.remove(ksbVar)) {
                        profileActivity2.w4(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (pm.S1()) {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, Long.valueOf(-profileActivity2.i1));
                } else {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, new Object[0]);
                }
                profileActivity2.getMessagesController().e0(profileActivity2.i1, profileActivity2.getMessagesController().b2(Long.valueOf(profileActivity2.getUserConfig().e())));
                profileActivity2.M1 = b;
                profileActivity2.finishFragment();
                return;
            case 9:
                oc ocVar = (oc) this.b;
                String str7 = (String) this.c;
                RectF rectF6 = ProfileActivity.o7;
                szd szdVar = new szd();
                szdVar.provider = str7;
                ConnectionsManager.getInstance(ocVar.a).sendRequestTyped(szdVar, new mc((byte) 0), new nc(ocVar, (byte) 4));
                return;
            case 10:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.o7;
                profileActivity3.getClass();
                ((rre) view).setChecked(profileActivity3.w2.f());
                return;
            case 11:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                iqb iqbVar = (iqb) this.c;
                RectF rectF8 = ProfileActivity.o7;
                pm.g("https://" + profileActivity4.getMessagesController().S2 + "/" + gd2.K(false, iqbVar));
                return;
            case 12:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                gjd gjdVar = (gjd) this.c;
                RectF rectF9 = ProfileActivity.o7;
                c41.e();
                j4h.u(profileActivity5.getParentActivity(), gjdVar.url);
                return;
            case 13:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                o82 o82Var = (o82) this.c;
                RectF rectF10 = ProfileActivity.o7;
                l82 l82Var = o82Var.e;
                View A2 = profileActivity6.A2();
                RectF rectF11 = profileActivity6.z6;
                profileActivity6.y6 = xrf.c(l82Var, A2, rectF11) ? rectF11.left : 0.0f;
                profileActivity6.j2();
                return;
            case 14:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF12 = ProfileActivity.o7;
                profileActivity7.I2 = profileActivity7.getMessagesStorage().R(profileActivity7.i1);
                countDownLatch.countDown();
                return;
            case 15:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                Object[] objArr = (Object[]) this.c;
                RectF rectF13 = ProfileActivity.o7;
                profileActivity8.getNotificationCenter().n(profileActivity8, 4);
                profileActivity8.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity8.presentFragment(new wu1(bundle), true);
                return;
            case 16:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                RectF rectF14 = ProfileActivity.o7;
                if (!zArr2[0] && (q71Var = profileActivity9.M5) != null) {
                    q71Var.run();
                }
                profileActivity9.M5 = null;
                return;
            case 17:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF15 = ProfileActivity.o7;
                profileActivity10.K2 = ((ghd) tLObject).participant;
                return;
            case 18:
                v vVar = (v) this.b;
                bm6 bm6Var = (bm6) this.c;
                ProfileActivity profileActivity11 = ((kv8) vVar.U2).c;
                j41.x(profileActivity11.getParentActivity(), profileActivity11.B5, bm6Var.m(), bm6Var.m() == 1 ? ((qub) bm6Var.n(0)).id : 0L, ave.u0(ave.oj, vVar.K0), ave.u0(ave.qj, vVar.K0)).j();
                return;
            case 19:
                v vVar2 = (v) this.b;
                bm6 bm6Var2 = (bm6) this.c;
                ProfileActivity profileActivity12 = (ProfileActivity) vVar2.U2;
                j41.x(profileActivity12.getParentActivity(), profileActivity12.B5, bm6Var2.m(), bm6Var2.m() == 1 ? ((qub) bm6Var2.n(0)).id : 0L, ave.u0(ave.oj, vVar2.K0), ave.u0(ave.qj, vVar2.K0)).j();
                return;
            case 20:
                ((ww8) this.b).e.presentFragment(ProfileActivity.m3(((Long) this.c).longValue()));
                return;
            case 21:
                e eVar = (e) this.b;
                wue wueVar = (wue) this.c;
                lf1 lf1Var = new lf1(null);
                lf1Var.f = -4;
                lf1Var.e = wueVar;
                eVar.presentFragment(lf1Var);
                return;
            case 22:
                gx8 gx8Var = (gx8) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                gx8Var.d.addAll(arrayList6);
                int i6 = gx8Var.f;
                gg7.w1(i6).n2 = arrayList6;
                gg7.w1(i6).o2 = gx8Var.I;
                if (gx8Var.x) {
                    return;
                }
                gx8Var.f();
                return;
            case 23:
                gx8 gx8Var2 = (gx8) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList7 = gx8Var2.d;
                e eVar2 = gx8Var2.e;
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                String str9 = " ";
                String[] split = str8.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i7 = 0; i7 < split.length; i7++) {
                    String S0 = rf6.D0().S0(split[i7], true, false);
                    strArr2[i7] = S0;
                    if (S0.equals(split[i7])) {
                        strArr2[i7] = null;
                    }
                }
                int i8 = 0;
                while (true) {
                    fx8[] fx8VarArr = gx8Var2.c;
                    if (i8 >= fx8VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str10 = str8;
                        if (gx8Var2.I != null) {
                            int size5 = arrayList7.size();
                            int i9 = 0;
                            while (i9 < size5) {
                                tf7 tf7Var = (tf7) arrayList7.get(i9);
                                String str11 = str9 + tf7Var.a.toLowerCase();
                                SpannableStringBuilder spannableStringBuilder = null;
                                int i10 = 0;
                                while (true) {
                                    if (i10 < split.length) {
                                        if (split[i10].length() != 0) {
                                            String str12 = split[i10];
                                            int indexOf = str11.indexOf(str9 + str12);
                                            arrayList = arrayList7;
                                            if (indexOf < 0 && (str2 = strArr3[i10]) != null) {
                                                indexOf = str11.indexOf(str9.concat(str2));
                                                str12 = str2;
                                            }
                                            if (indexOf >= 0) {
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = new SpannableStringBuilder(tf7Var.a);
                                                }
                                                str = str9;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(ave.k6)), indexOf, str12.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList7;
                                            str = str9;
                                        }
                                        if (spannableStringBuilder != null && i10 == split.length - 1) {
                                            arrayList9.add(tf7Var);
                                            arrayList10.add(spannableStringBuilder);
                                        }
                                        i10++;
                                        arrayList7 = arrayList;
                                        str9 = str;
                                    } else {
                                        arrayList = arrayList7;
                                    }
                                }
                                i9++;
                                arrayList7 = arrayList;
                                str9 = str9;
                            }
                        }
                        pm.h3(new li7(gx8Var2, str10, arrayList8, arrayList9, arrayList10, (byte) 16));
                        return;
                    }
                    fx8 fx8Var = fx8VarArr[i8];
                    if (fx8Var == null) {
                        strArr = strArr2;
                        i = i8;
                        z3 = z4;
                    } else {
                        short s = fx8Var.f;
                        z3 = z4;
                        String str13 = fx8Var.a;
                        String str14 = " " + str13.toLowerCase();
                        strArr = strArr2;
                        i = i8;
                        SpannableStringBuilder spannableStringBuilder2 = null;
                        int i11 = 0;
                        while (i11 < split.length) {
                            if (split[i11].length() != 0) {
                                String str15 = split[i11];
                                SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                int indexOf2 = str14.indexOf(" " + str15);
                                if (indexOf2 >= 0 || (str6 = strArr[i11]) == null) {
                                    str6 = str15;
                                } else {
                                    indexOf2 = str14.indexOf(" ".concat(str6));
                                }
                                if (indexOf2 >= 0) {
                                    str3 = str14;
                                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder3 == null ? new SpannableStringBuilder(str13) : spannableStringBuilder3;
                                    String str16 = str6;
                                    str4 = str13;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(ave.k6));
                                    int length = str16.length() + indexOf2;
                                    str5 = str8;
                                    spannableStringBuilder4.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    spannableStringBuilder2 = spannableStringBuilder4;
                                }
                            } else {
                                str3 = str14;
                                str4 = str13;
                                str5 = str8;
                            }
                            if (spannableStringBuilder2 != null && i11 == split.length - 1 && gx8.G(gx8Var2.f, s)) {
                                if (s == 502) {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 >= 4) {
                                            i12 = -1;
                                        } else if (zhf.h(i12).o()) {
                                            i12++;
                                        }
                                    }
                                    if (i12 < 0) {
                                    }
                                }
                                arrayList8.add(fx8Var);
                                arrayList10.add(spannableStringBuilder2);
                            }
                            i11++;
                            str14 = str3;
                            str8 = str5;
                            str13 = str4;
                        }
                    }
                    i8 = i + 1;
                    z4 = z3;
                    strArr2 = strArr;
                    str8 = str8;
                }
                break;
            case 24:
                lx8 lx8Var = (lx8) this.b;
                lx8Var.f.add((nx8) this.c);
                lx8Var.a();
                return;
            case 25:
                sja sjaVar = (sja) this.b;
                kxc kxcVar = (kxc) this.c;
                sjaVar.i(new i75((Object) sjaVar, (Object) kxcVar, (byte) 27), kxcVar.title);
                return;
            case 26:
                cz8 cz8Var = (cz8) this.b;
                pm.g((String) this.c);
                j41.b0(cz8Var.a.a).k(false).j();
                return;
            case 27:
                ((e19) this.b).B((a3a) this.c);
                return;
            case 28:
                n39 n39Var = (n39) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = n39Var.a;
                i5i i5iVar = new i5i();
                i5iVar.a = 256;
                atomicReference.set(new tg0(new bpg(context, i5iVar)));
                n39Var.a((tdb) n39Var.f);
                return;
            default:
                ((ycb) ((n39) this.b).c).a((l39) this.c);
                return;
        }
    }

    public /* synthetic */ as8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
