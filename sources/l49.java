// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_agent_disconnect;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l49(jxa jxaVar, mv6 mv6Var, int i, byte b) {
        this.a = b;
        this.b = jxaVar;
        this.c = mv6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0084, code lost:
    
        if (r2 == null) goto L16;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        byte b;
        m91 m91Var;
        ArrayList arrayList;
        String str;
        String str2;
        boolean z2;
        int i;
        String str3;
        String str4;
        String str5;
        String[] strArr;
        SpannableStringBuilder spannableStringBuilder;
        String str6;
        RLottieNative rLottieNative;
        Bitmap bitmap;
        byte b2 = this.a;
        byte b3 = 3;
        byte b4 = 29;
        boolean z3 = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.J0();
                    return;
                }
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.d = (TL_account.Password) obj;
                privacySettingsActivity.J0();
                return;
            case 2:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) obj2;
                boolean z4 = !privacySettingsActivity2.Z;
                privacySettingsActivity2.Z = z4;
                ((g5c) obj).setChecked(z4);
                return;
            case 3:
                ((z49) obj2).getMessagesController().y5(null, ((Long) obj).longValue());
                return;
            case 4:
                f69 f69Var = (f69) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ArrayList arrayList3 = f69Var.a;
                int i2 = f69Var.s;
                int size = arrayList2.size();
                f69Var.s = size;
                if (i2 != size && f69Var.T != null) {
                    f69Var.g();
                }
                int size2 = arrayList3.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    c69 c69Var = (c69) arrayList3.get(i3);
                    if (c69Var.o && !c69Var.p) {
                        arrayList2.add(c69Var);
                    } else if (f69.i(c69Var.a, arrayList2) == null) {
                        f69 f69Var2 = c69Var.y;
                        float f = f69Var2.O;
                        RectF rectF = c69Var.c;
                        RectF rectF2 = c69Var.f;
                        do6 do6Var = c69Var.r;
                        if (do6Var != null) {
                            do6Var.a();
                            c69Var.t = false;
                            c69Var.s = false;
                        }
                        c69Var.o = true;
                        boolean z5 = rectF.left - 1.0f <= f;
                        boolean z6 = rectF.right + 1.0f >= ((float) f69Var2.getMeasuredWidth()) - f;
                        if (z5 && z6) {
                            z6 = false;
                            z5 = false;
                        }
                        c69Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z5) {
                            rectF2.right = rectF2.left;
                        } else if (z6) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b5 = c69Var.a;
                            if (b5 == 3 || b5 == 2) {
                                z = true;
                                if (f69Var2.I == 1) {
                                    rectF2.left = rectF2.right;
                                    c69Var.e.f(z, 0.0f);
                                    arrayList2.add(c69Var);
                                }
                            } else {
                                z = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            c69Var.e.f(z, 0.0f);
                            arrayList2.add(c69Var);
                        }
                        z = true;
                        c69Var.e.f(z, 0.0f);
                        arrayList2.add(c69Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                f69Var.invalidate();
                return;
            case 5:
                c69 c69Var2 = (c69) obj;
                e69 e69Var = ((f69) obj2).y;
                byte b6 = c69Var2.a;
                RectF rectF3 = c69Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((g69) e69Var).b;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.Q2(f2, f3, b6);
                return;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) obj;
                RectF rectF5 = ProfileActivity.o7;
                long j = profileActivity2.E2;
                if (j != 0) {
                    TLRPC.User a2 = profileActivity2.getMessagesController().a2(Long.valueOf(j));
                    profileActivity2.getMessagesController().d0(profileActivity2.i1, a2);
                    if (profileActivity2.I2 != null && a2 != null && d61.a(profileActivity2)) {
                        d61.D(profileActivity2, a2, profileActivity2.I2.title).j();
                    }
                    if (profileActivity2.y2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.w4(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (cn.S1()) {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, Long.valueOf(-profileActivity2.i1));
                } else {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, new Object[0]);
                }
                profileActivity2.getMessagesController().d0(profileActivity2.i1, profileActivity2.getMessagesController().a2(Long.valueOf(profileActivity2.getUserConfig().e())));
                profileActivity2.M1 = b;
                profileActivity2.finishFragment();
                return;
            case 7:
                qc qcVar = (qc) obj2;
                RectF rectF6 = ProfileActivity.o7;
                TLMethod_agent_disconnect tLMethod_agent_disconnect = new TLMethod_agent_disconnect();
                tLMethod_agent_disconnect.provider = (String) obj;
                ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod_agent_disconnect, new oc((byte) 0), new pc(qcVar, b3));
                return;
            case 8:
                ProfileActivity profileActivity3 = (ProfileActivity) obj2;
                RectF rectF7 = ProfileActivity.o7;
                profileActivity3.getClass();
                ((c5c) ((View) obj)).setChecked(profileActivity3.w2.f());
                return;
            case 9:
                RectF rectF8 = ProfileActivity.o7;
                cn.g("https://" + ((ProfileActivity) obj2).getMessagesController().S2 + "/" + hh2.K((TLRPC.Chat) obj, false));
                return;
            case 10:
                RectF rectF9 = ProfileActivity.o7;
                w51.e();
                m31.u(((ProfileActivity) obj2).getParentActivity(), ((TL_fragment.TL_collectibleInfo) obj).url);
                return;
            case 11:
                ProfileActivity profileActivity4 = (ProfileActivity) obj2;
                RectF rectF10 = ProfileActivity.o7;
                ac2 ac2Var = ((ec2) obj).e;
                View A2 = profileActivity4.A2();
                RectF rectF11 = profileActivity4.z6;
                profileActivity4.y6 = c6d.c(ac2Var, A2, rectF11) ? rectF11.left : 0.0f;
                profileActivity4.j2();
                return;
            case 12:
                ProfileActivity profileActivity5 = (ProfileActivity) obj2;
                RectF rectF12 = ProfileActivity.o7;
                profileActivity5.I2 = profileActivity5.getMessagesStorage().P(profileActivity5.i1);
                ((CountDownLatch) obj).countDown();
                return;
            case 13:
                ProfileActivity profileActivity6 = (ProfileActivity) obj2;
                RectF rectF13 = ProfileActivity.o7;
                profileActivity6.getNotificationCenter().n(profileActivity6, 4);
                profileActivity6.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) ((Object[]) obj)[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity6.presentFragment(new yx1(bundle), true);
                return;
            case 14:
                RectF rectF14 = ProfileActivity.o7;
                ((ProfileActivity) obj2).K2 = ((TLRPC.TL_channels_channelParticipant) ((TLObject) obj)).participant;
                return;
            case 15:
                ProfileActivity profileActivity7 = (ProfileActivity) obj2;
                RectF rectF15 = ProfileActivity.o7;
                if (!((boolean[]) obj)[0] && (m91Var = profileActivity7.M5) != null) {
                    m91Var.run();
                }
                profileActivity7.M5 = null;
                return;
            case 16:
                l79 l79Var = (l79) obj2;
                mv6 mv6Var = (mv6) obj;
                ProfileActivity profileActivity8 = l79Var.T2.c;
                d61.x(profileActivity8.getParentActivity(), profileActivity8.B5, mv6Var.m(), mv6Var.m() == 1 ? ((TLRPC.Dialog) mv6Var.n(0)).id : 0L, l8c.u0(l8c.oj, l79Var.K0), l8c.u0(l8c.qj, l79Var.K0)).j();
                return;
            case 17:
                c89 c89Var = (c89) obj2;
                mv6 mv6Var2 = (mv6) obj;
                ProfileActivity profileActivity9 = c89Var.T2;
                d61.x(profileActivity9.getParentActivity(), profileActivity9.B5, mv6Var2.m(), mv6Var2.m() == 1 ? ((TLRPC.Dialog) mv6Var2.n(0)).id : 0L, l8c.u0(l8c.oj, c89Var.K0), l8c.u0(l8c.qj, c89Var.K0)).j();
                return;
            case 18:
                ((e99) obj2).e.presentFragment(ProfileActivity.m3(((Long) obj).longValue()));
                return;
            case 19:
                nh1 nh1Var = new nh1(null);
                nh1Var.f = -4;
                nh1Var.e = (h8c) obj;
                ((e) obj2).presentFragment(nh1Var);
                return;
            case 20:
                q99 q99Var = (q99) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                q99Var.d.addAll(arrayList4);
                int i4 = q99Var.f;
                pq7.v1(i4).n2 = arrayList4;
                pq7.v1(i4).o2 = q99Var.I;
                if (q99Var.x) {
                    return;
                }
                q99Var.f();
                return;
            case 21:
                q99 q99Var2 = (q99) obj2;
                String str7 = (String) obj;
                ArrayList arrayList5 = q99Var2.d;
                e eVar = q99Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String str8 = " ";
                String[] split = str7.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i5 = 0; i5 < split.length; i5++) {
                    String S0 = xo6.D0().S0(split[i5], true, false);
                    strArr2[i5] = S0;
                    if (S0.equals(split[i5])) {
                        strArr2[i5] = null;
                    }
                }
                int i6 = 0;
                while (true) {
                    p99[] p99VarArr = q99Var2.c;
                    if (i6 >= p99VarArr.length) {
                        String str9 = str7;
                        String[] strArr3 = strArr2;
                        if (q99Var2.I != null) {
                            int size3 = arrayList5.size();
                            int i7 = 0;
                            while (i7 < size3) {
                                cq7 cq7Var = (cq7) arrayList5.get(i7);
                                String str10 = str8 + cq7Var.a.toLowerCase();
                                SpannableStringBuilder spannableStringBuilder2 = null;
                                int i8 = 0;
                                while (true) {
                                    if (i8 < split.length) {
                                        if (split[i8].length() != 0) {
                                            String str11 = split[i8];
                                            int indexOf = str10.indexOf(str8 + str11);
                                            arrayList = arrayList5;
                                            if (indexOf < 0 && (str2 = strArr3[i8]) != null) {
                                                indexOf = str10.indexOf(str8.concat(str2));
                                                str11 = str2;
                                            }
                                            if (indexOf >= 0) {
                                                if (spannableStringBuilder2 == null) {
                                                    spannableStringBuilder2 = new SpannableStringBuilder(cq7Var.a);
                                                }
                                                str = str8;
                                                spannableStringBuilder2.setSpan(new ForegroundColorSpan(eVar.getThemedColor(l8c.k6)), indexOf, str11.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            str = str8;
                                        }
                                        if (spannableStringBuilder2 != null && i8 == split.length - 1) {
                                            arrayList7.add(cq7Var);
                                            arrayList8.add(spannableStringBuilder2);
                                        }
                                        i8++;
                                        arrayList5 = arrayList;
                                        str8 = str;
                                    } else {
                                        arrayList = arrayList5;
                                    }
                                }
                                i7++;
                                arrayList5 = arrayList;
                                str8 = str8;
                            }
                        }
                        cn.g3(new tz7((Object) q99Var2, (Object) str9, (Object) arrayList6, (Object) arrayList7, (Object) arrayList8, (byte) 15));
                        return;
                    }
                    p99 p99Var = p99VarArr[i6];
                    if (p99Var == null) {
                        i = i6;
                        z2 = z3;
                    } else {
                        short s = p99Var.f;
                        z2 = z3;
                        String str12 = p99Var.a;
                        String str13 = " " + str12.toLowerCase();
                        i = i6;
                        SpannableStringBuilder spannableStringBuilder3 = null;
                        int i9 = 0;
                        while (i9 < split.length) {
                            if (split[i9].length() != 0) {
                                String str14 = split[i9];
                                str5 = str7;
                                int indexOf2 = str13.indexOf(" " + str14);
                                if (indexOf2 >= 0 || (str6 = strArr2[i9]) == null) {
                                    str6 = str14;
                                } else {
                                    indexOf2 = str13.indexOf(" ".concat(str6));
                                }
                                if (indexOf2 >= 0) {
                                    str3 = str13;
                                    spannableStringBuilder = spannableStringBuilder3 == null ? new SpannableStringBuilder(str12) : spannableStringBuilder3;
                                    str4 = str12;
                                    strArr = strArr2;
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar.getThemedColor(l8c.k6)), indexOf2, str6.length() + indexOf2, 33);
                                } else {
                                    i6 = i + 1;
                                    z3 = z2;
                                    str7 = str5;
                                    strArr2 = strArr2;
                                }
                            } else {
                                str3 = str13;
                                str4 = str12;
                                str5 = str7;
                                strArr = strArr2;
                                spannableStringBuilder = spannableStringBuilder3;
                            }
                            if (spannableStringBuilder != null && i9 == split.length - 1 && q99.G(q99Var2.f, s)) {
                                if (s == 502) {
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= 4) {
                                            i10 = -1;
                                        } else if (hwc.h(i10).o()) {
                                            i10++;
                                        }
                                    }
                                    if (i10 < 0) {
                                    }
                                }
                                arrayList6.add(p99Var);
                                arrayList8.add(spannableStringBuilder);
                            }
                            i9++;
                            spannableStringBuilder3 = spannableStringBuilder;
                            str7 = str5;
                            str13 = str3;
                            str12 = str4;
                            strArr2 = strArr;
                        }
                    }
                    str5 = str7;
                    i6 = i + 1;
                    z3 = z2;
                    str7 = str5;
                    strArr2 = strArr2;
                }
                break;
            case 22:
                v99 v99Var = (v99) obj2;
                v99Var.f.add((x99) obj);
                v99Var.a();
                return;
            case 23:
                dza dzaVar = (dza) obj2;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                dzaVar.i(new je5(dzaVar, tL_starGiftCollection, b4), tL_starGiftCollection.title);
                return;
            case 24:
                cn.g((String) obj);
                d61.b0(((ob9) obj2).a.a).k(false).j();
                return;
            case 25:
                ((ud9) obj2).B((iha) obj);
                return;
            case 26:
                lf1 lf1Var = (lf1) obj2;
                AtomicReference atomicReference = (AtomicReference) lf1Var.b;
                nkf nkfVar = new nkf();
                nkfVar.a = 256;
                atomicReference.set(new vh0(new d4e((Context) obj, nkfVar)));
                lf1Var.a((yub) lf1Var.f);
                return;
            case 27:
                ((dub) ((lf1) obj2).d).a((gg9) obj);
                return;
            case 28:
                yg9 yg9Var = (yg9) obj2;
                File file = (File) obj;
                int i11 = yg9Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                } catch (Throwable th) {
                    th = th;
                    rLottieNative = null;
                }
                if (rLottieNative != null) {
                    try {
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap createBitmap = Bitmap.createBitmap(i11, i11, config);
                        rLottieNative.c(0, createBitmap, true);
                        Bitmap createBitmap2 = Bitmap.createBitmap(i11, i11, config);
                        Paint paint = new Paint(2);
                        paint.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        new Canvas(createBitmap2).drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                        createBitmap.recycle();
                        createBitmap2.setHasMipMap(true);
                        rLottieNative.d();
                        bitmap = createBitmap2;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            tk4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    cn.g3(new l49(yg9Var, bitmap, b4));
                    return;
                }
                break;
            default:
                yg9 yg9Var2 = (yg9) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                yg9Var2.h = true;
                if (yg9Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        yg9Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ l49(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
