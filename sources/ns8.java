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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ns8(zja zjaVar, am6 am6Var, int i, byte b) {
        this.a = b;
        this.b = zjaVar;
        this.c = am6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0094, code lost:
    
        if (r4 == null) goto L20;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        byte b;
        h71 h71Var;
        ArrayList arrayList;
        int i;
        String str;
        boolean z2;
        int i2;
        String str2;
        String str3;
        String[] strArr;
        String str4;
        RLottieNative rLottieNative;
        Bitmap bitmap;
        byte b2 = this.a;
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
                    privacyControlActivity.B0();
                    return;
                }
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.d = (TL_account.Password) obj;
                privacySettingsActivity.B0();
                return;
            case 2:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) obj2;
                boolean z4 = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z4;
                ((uqb) obj).setChecked(z4);
                return;
            case 3:
                ((dt8) obj2).getMessagesController().s5(null, ((Long) obj).longValue());
                return;
            case 4:
                ku8 ku8Var = (ku8) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ArrayList arrayList3 = ku8Var.a;
                int i3 = ku8Var.s;
                int size = arrayList2.size();
                ku8Var.s = size;
                if (i3 != size && ku8Var.Q != null) {
                    ku8Var.g();
                }
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    hu8 hu8Var = (hu8) arrayList3.get(i4);
                    if (hu8Var.o && !hu8Var.p) {
                        arrayList2.add(hu8Var);
                    } else if (ku8.i(hu8Var.a, arrayList2) == null) {
                        ku8 ku8Var2 = hu8Var.y;
                        float f = ku8Var2.L;
                        RectF rectF = hu8Var.c;
                        RectF rectF2 = hu8Var.f;
                        ve6 ve6Var = hu8Var.r;
                        if (ve6Var != null) {
                            ve6Var.a();
                            hu8Var.t = false;
                            hu8Var.s = false;
                        }
                        hu8Var.o = true;
                        boolean z5 = rectF.left - 1.0f <= f;
                        boolean z6 = rectF.right + 1.0f >= ((float) ku8Var2.getMeasuredWidth()) - f;
                        if (z5 && z6) {
                            z6 = false;
                            z5 = false;
                        }
                        hu8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z5) {
                            rectF2.right = rectF2.left;
                        } else if (z6) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b3 = hu8Var.a;
                            if (b3 == 3 || b3 == 2) {
                                z = true;
                                if (ku8Var2.F == 1) {
                                    rectF2.left = rectF2.right;
                                    hu8Var.e.e(z, 0.0f);
                                    arrayList2.add(hu8Var);
                                }
                            } else {
                                z = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            hu8Var.e.e(z, 0.0f);
                            arrayList2.add(hu8Var);
                        }
                        z = true;
                        hu8Var.e.e(z, 0.0f);
                        arrayList2.add(hu8Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                ku8Var.invalidate();
                return;
            case 5:
                hu8 hu8Var2 = (hu8) obj;
                ju8 ju8Var = ((ku8) obj2).y;
                byte b4 = hu8Var2.a;
                RectF rectF3 = hu8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((lu8) ju8Var).b;
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.u2(f2, f3, b4);
                return;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) obj;
                RectF rectF5 = ProfileActivity.Z6;
                long j = profileActivity2.B2;
                if (j != 0) {
                    TLRPC.User X1 = profileActivity2.getMessagesController().X1(Long.valueOf(j));
                    profileActivity2.getMessagesController().d0(profileActivity2.f1, X1);
                    if (profileActivity2.F2 != null && X1 != null && b41.a(profileActivity2)) {
                        b41.D(profileActivity2, X1, profileActivity2.F2.title).j();
                    }
                    if (profileActivity2.v2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.Z3(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (ol.P1()) {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, Long.valueOf(-profileActivity2.f1));
                } else {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, new Object[0]);
                }
                profileActivity2.getMessagesController().d0(profileActivity2.f1, profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.getUserConfig().e())));
                profileActivity2.J1 = b;
                profileActivity2.finishFragment();
                return;
            case 7:
                ProfileActivity profileActivity3 = (ProfileActivity) obj2;
                RectF rectF6 = ProfileActivity.Z6;
                profileActivity3.getClass();
                ((qqb) ((View) obj)).setChecked(profileActivity3.t2.f());
                return;
            case 8:
                RectF rectF7 = ProfileActivity.Z6;
                ol.g("https://" + ((ProfileActivity) obj2).getMessagesController().N2 + "/" + ne2.K((TLRPC.Chat) obj, false));
                return;
            case 9:
                RectF rectF8 = ProfileActivity.Z6;
                t31.e();
                k11.u(((ProfileActivity) obj2).getParentActivity(), ((TL_fragment.TL_collectibleInfo) obj).url);
                return;
            case 10:
                ProfileActivity profileActivity4 = (ProfileActivity) obj2;
                RectF rectF9 = ProfileActivity.Z6;
                p92 p92Var = ((t92) obj).e;
                rl3 rl3Var = profileActivity4.l5;
                View C = (rl3Var == null || rl3Var.getFragmentView() == null) ? profileActivity4.m5.C() : profileActivity4.l5.getFragmentView();
                RectF rectF10 = profileActivity4.l6;
                profileActivity4.k6 = zoc.c(p92Var, C, rectF10) ? rectF10.left : 0.0f;
                profileActivity4.W1();
                return;
            case 11:
                ProfileActivity profileActivity5 = (ProfileActivity) obj2;
                RectF rectF11 = ProfileActivity.Z6;
                profileActivity5.F2 = profileActivity5.getMessagesStorage().P(profileActivity5.f1);
                ((CountDownLatch) obj).countDown();
                return;
            case 12:
                ProfileActivity profileActivity6 = (ProfileActivity) obj2;
                RectF rectF12 = ProfileActivity.Z6;
                profileActivity6.getNotificationCenter().n(profileActivity6, 4);
                profileActivity6.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) ((Object[]) obj)[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity6.presentFragment(new bw1(bundle), true);
                return;
            case 13:
                RectF rectF13 = ProfileActivity.Z6;
                ((ProfileActivity) obj2).H2 = ((TLRPC.TL_channels_channelParticipant) ((TLObject) obj)).participant;
                return;
            case 14:
                ProfileActivity profileActivity7 = (ProfileActivity) obj2;
                RectF rectF14 = ProfileActivity.Z6;
                if (!((boolean[]) obj)[0] && (h71Var = profileActivity7.D5) != null) {
                    h71Var.run();
                }
                profileActivity7.D5 = null;
                return;
            case 15:
                mv8 mv8Var = (mv8) obj2;
                am6 am6Var = (am6) obj;
                ProfileActivity profileActivity8 = mv8Var.Q2.c;
                b41.x(profileActivity8.getParentActivity(), profileActivity8.s5, am6Var.m(), am6Var.m() == 1 ? ((TLRPC.Dialog) am6Var.n(0)).id : 0L, xtb.v0(xtb.wj, mv8Var.H0), xtb.v0(xtb.yj, mv8Var.H0)).j();
                return;
            case 16:
                dw8 dw8Var = (dw8) obj2;
                am6 am6Var2 = (am6) obj;
                ProfileActivity profileActivity9 = dw8Var.Q2;
                b41.x(profileActivity9.getParentActivity(), profileActivity9.s5, am6Var2.m(), am6Var2.m() == 1 ? ((TLRPC.Dialog) am6Var2.n(0)).id : 0L, xtb.v0(xtb.wj, dw8Var.H0), xtb.v0(xtb.yj, dw8Var.H0)).j();
                return;
            case 17:
                ((gx8) obj2).e.presentFragment(ProfileActivity.Q2(((Long) obj).longValue()));
                return;
            case 18:
                jf1 jf1Var = new jf1(null);
                jf1Var.d = (stb) obj;
                ((e) obj2).presentFragment(jf1Var);
                return;
            case 19:
                px8 px8Var = (px8) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                px8Var.d.addAll(arrayList4);
                int i5 = px8Var.f;
                zg7.s1(i5).i2 = arrayList4;
                zg7.s1(i5).j2 = px8Var.F;
                if (px8Var.x) {
                    return;
                }
                px8Var.f();
                return;
            case 20:
                px8 px8Var2 = (px8) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = px8Var2.d;
                e eVar = px8Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str5.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i6 = 0; i6 < split.length; i6++) {
                    String S0 = pf6.D0().S0(split[i6], true, false);
                    strArr2[i6] = S0;
                    if (S0.equals(split[i6])) {
                        strArr2[i6] = null;
                    }
                }
                int i7 = 0;
                while (true) {
                    ox8[] ox8VarArr = px8Var2.c;
                    if (i7 >= ox8VarArr.length) {
                        String str6 = str5;
                        String[] strArr3 = strArr2;
                        if (px8Var2.F != null) {
                            int size3 = arrayList5.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                mg7 mg7Var = (mg7) arrayList5.get(i8);
                                String str7 = " " + mg7Var.a.toLowerCase();
                                SpannableStringBuilder spannableStringBuilder = null;
                                int i9 = 0;
                                while (true) {
                                    if (i9 < split.length) {
                                        if (split[i9].length() != 0) {
                                            String str8 = split[i9];
                                            int indexOf = str7.indexOf(" " + str8);
                                            arrayList = arrayList5;
                                            if (indexOf < 0 && (str = strArr3[i9]) != null) {
                                                indexOf = str7.indexOf(" ".concat(str));
                                                str8 = str;
                                            }
                                            if (indexOf >= 0) {
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = new SpannableStringBuilder(mg7Var.a);
                                                }
                                                i = size3;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar.getThemedColor(xtb.q6)), indexOf, str8.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                        }
                                        if (spannableStringBuilder != null && i9 == split.length - 1) {
                                            arrayList7.add(mg7Var);
                                            arrayList8.add(spannableStringBuilder);
                                        }
                                        i9++;
                                        arrayList5 = arrayList;
                                        size3 = i;
                                    } else {
                                        arrayList = arrayList5;
                                    }
                                }
                                i8++;
                                arrayList5 = arrayList;
                                size3 = size3;
                            }
                        }
                        ol.d3(new zt7(px8Var2, str6, arrayList6, arrayList7, arrayList8));
                        return;
                    }
                    ox8 ox8Var = ox8VarArr[i7];
                    if (ox8Var == null) {
                        i2 = i7;
                        str2 = str5;
                        z2 = z3;
                    } else {
                        String str9 = ox8Var.a;
                        z2 = z3;
                        String str10 = " " + str9.toLowerCase();
                        i2 = i7;
                        SpannableStringBuilder spannableStringBuilder2 = null;
                        int i10 = 0;
                        while (true) {
                            if (i10 < split.length) {
                                if (split[i10].length() != 0) {
                                    String str11 = split[i10];
                                    str2 = str5;
                                    int indexOf2 = str10.indexOf(" " + str11);
                                    if (indexOf2 >= 0 || (str4 = strArr2[i10]) == null) {
                                        str4 = str11;
                                    } else {
                                        indexOf2 = str10.indexOf(" ".concat(str4));
                                    }
                                    if (indexOf2 >= 0) {
                                        if (spannableStringBuilder2 == null) {
                                            spannableStringBuilder2 = new SpannableStringBuilder(str9);
                                        }
                                        String str12 = str4;
                                        str3 = str10;
                                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar.getThemedColor(xtb.q6));
                                        int length = str12.length() + indexOf2;
                                        strArr = strArr2;
                                        spannableStringBuilder2.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    }
                                } else {
                                    str2 = str5;
                                    str3 = str10;
                                    strArr = strArr2;
                                }
                                if (spannableStringBuilder2 != null && i10 == split.length - 1) {
                                    if (ox8Var.f == 502) {
                                        int i11 = 0;
                                        while (true) {
                                            if (i11 >= 4) {
                                                i11 = -1;
                                            } else if (ygc.h(i11).o()) {
                                                i11++;
                                            }
                                        }
                                        if (i11 < 0) {
                                        }
                                    }
                                    arrayList6.add(ox8Var);
                                    arrayList8.add(spannableStringBuilder2);
                                }
                                i10++;
                                str5 = str2;
                                strArr2 = strArr;
                                str10 = str3;
                            } else {
                                str2 = str5;
                            }
                        }
                    }
                    i7 = i2 + 1;
                    z3 = z2;
                    str5 = str2;
                    strArr2 = strArr2;
                }
                break;
            case 21:
                ux8 ux8Var = (ux8) obj2;
                ux8Var.f.add((wx8) obj);
                ux8Var.a();
                return;
            case 22:
                rla rlaVar = (rla) obj2;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                rlaVar.h(new u65(rlaVar, tL_starGiftCollection, (byte) 24), tL_starGiftCollection.title);
                return;
            case 23:
                ol.g((String) obj);
                b41.b0(((kz8) obj2).a.a).k(false).j();
                return;
            case 24:
                ((m19) obj2).z((k4a) obj);
                return;
            case 25:
                gd1 gd1Var = (gd1) obj2;
                AtomicReference atomicReference = (AtomicReference) gd1Var.b;
                h3f h3fVar = new h3f();
                h3fVar.a = 256;
                atomicReference.set(new xf0(new vmd((Context) obj, h3fVar)));
                gd1Var.a((tgb) gd1Var.f);
                return;
            case 26:
                ((zfb) ((gd1) obj2).d).a((w39) obj);
                return;
            case 27:
                n49 n49Var = (n49) obj2;
                File file = (File) obj;
                int i12 = n49Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                } catch (Throwable th) {
                    th = th;
                    rLottieNative = null;
                }
                if (rLottieNative != null) {
                    try {
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap createBitmap = Bitmap.createBitmap(i12, i12, config);
                        rLottieNative.c(0, createBitmap, true);
                        Bitmap createBitmap2 = Bitmap.createBitmap(i12, i12, config);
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
                            ve4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    ol.d3(new ns8(n49Var, bitmap, (byte) 28));
                    return;
                }
                break;
            case 28:
                n49 n49Var2 = (n49) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                n49Var2.h = true;
                if (n49Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        n49Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
            default:
                u49 u49Var = (u49) obj2;
                em4 em4Var = (em4) obj;
                if (u49Var.W) {
                    return;
                }
                u49Var.e();
                u49Var.a.w((String) em4Var.b);
                return;
        }
    }

    public /* synthetic */ ns8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
