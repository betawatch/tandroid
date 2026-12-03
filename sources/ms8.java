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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ms8(yja yjaVar, zl6 zl6Var, int i, byte b) {
        this.a = b;
        this.b = yjaVar;
        this.c = zl6Var;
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
                ((tqb) obj).setChecked(z4);
                return;
            case 3:
                ((ct8) obj2).getMessagesController().s5(null, ((Long) obj).longValue());
                return;
            case 4:
                ju8 ju8Var = (ju8) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ArrayList arrayList3 = ju8Var.a;
                int i3 = ju8Var.s;
                int size = arrayList2.size();
                ju8Var.s = size;
                if (i3 != size && ju8Var.Q != null) {
                    ju8Var.g();
                }
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    gu8 gu8Var = (gu8) arrayList3.get(i4);
                    if (gu8Var.o && !gu8Var.p) {
                        arrayList2.add(gu8Var);
                    } else if (ju8.i(gu8Var.a, arrayList2) == null) {
                        ju8 ju8Var2 = gu8Var.y;
                        float f = ju8Var2.L;
                        RectF rectF = gu8Var.c;
                        RectF rectF2 = gu8Var.f;
                        ue6 ue6Var = gu8Var.r;
                        if (ue6Var != null) {
                            ue6Var.a();
                            gu8Var.t = false;
                            gu8Var.s = false;
                        }
                        gu8Var.o = true;
                        boolean z5 = rectF.left - 1.0f <= f;
                        boolean z6 = rectF.right + 1.0f >= ((float) ju8Var2.getMeasuredWidth()) - f;
                        if (z5 && z6) {
                            z6 = false;
                            z5 = false;
                        }
                        gu8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z5) {
                            rectF2.right = rectF2.left;
                        } else if (z6) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b3 = gu8Var.a;
                            if (b3 == 3 || b3 == 2) {
                                z = true;
                                if (ju8Var2.F == 1) {
                                    rectF2.left = rectF2.right;
                                    gu8Var.e.e(z, 0.0f);
                                    arrayList2.add(gu8Var);
                                }
                            } else {
                                z = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            gu8Var.e.e(z, 0.0f);
                            arrayList2.add(gu8Var);
                        }
                        z = true;
                        gu8Var.e.e(z, 0.0f);
                        arrayList2.add(gu8Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                ju8Var.invalidate();
                return;
            case 5:
                gu8 gu8Var2 = (gu8) obj;
                iu8 iu8Var = ((ju8) obj2).y;
                byte b4 = gu8Var2.a;
                RectF rectF3 = gu8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((ku8) iu8Var).b;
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
                ((pqb) ((View) obj)).setChecked(profileActivity3.t2.f());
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
                profileActivity4.k6 = yoc.c(p92Var, C, rectF10) ? rectF10.left : 0.0f;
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
                lv8 lv8Var = (lv8) obj2;
                zl6 zl6Var = (zl6) obj;
                ProfileActivity profileActivity8 = lv8Var.Q2.c;
                b41.x(profileActivity8.getParentActivity(), profileActivity8.s5, zl6Var.m(), zl6Var.m() == 1 ? ((TLRPC.Dialog) zl6Var.n(0)).id : 0L, wtb.v0(wtb.wj, lv8Var.H0), wtb.v0(wtb.yj, lv8Var.H0)).j();
                return;
            case 16:
                cw8 cw8Var = (cw8) obj2;
                zl6 zl6Var2 = (zl6) obj;
                ProfileActivity profileActivity9 = cw8Var.Q2;
                b41.x(profileActivity9.getParentActivity(), profileActivity9.s5, zl6Var2.m(), zl6Var2.m() == 1 ? ((TLRPC.Dialog) zl6Var2.n(0)).id : 0L, wtb.v0(wtb.wj, cw8Var.H0), wtb.v0(wtb.yj, cw8Var.H0)).j();
                return;
            case 17:
                ((fx8) obj2).e.presentFragment(ProfileActivity.Q2(((Long) obj).longValue()));
                return;
            case 18:
                jf1 jf1Var = new jf1(null);
                jf1Var.d = (rtb) obj;
                ((e) obj2).presentFragment(jf1Var);
                return;
            case 19:
                ox8 ox8Var = (ox8) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                ox8Var.d.addAll(arrayList4);
                int i5 = ox8Var.f;
                yg7.s1(i5).i2 = arrayList4;
                yg7.s1(i5).j2 = ox8Var.F;
                if (ox8Var.x) {
                    return;
                }
                ox8Var.f();
                return;
            case 20:
                ox8 ox8Var2 = (ox8) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = ox8Var2.d;
                e eVar = ox8Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str5.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i6 = 0; i6 < split.length; i6++) {
                    String S0 = of6.D0().S0(split[i6], true, false);
                    strArr2[i6] = S0;
                    if (S0.equals(split[i6])) {
                        strArr2[i6] = null;
                    }
                }
                int i7 = 0;
                while (true) {
                    nx8[] nx8VarArr = ox8Var2.c;
                    if (i7 >= nx8VarArr.length) {
                        String str6 = str5;
                        String[] strArr3 = strArr2;
                        if (ox8Var2.F != null) {
                            int size3 = arrayList5.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                lg7 lg7Var = (lg7) arrayList5.get(i8);
                                String str7 = " " + lg7Var.a.toLowerCase();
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
                                                    spannableStringBuilder = new SpannableStringBuilder(lg7Var.a);
                                                }
                                                i = size3;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar.getThemedColor(wtb.q6)), indexOf, str8.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                        }
                                        if (spannableStringBuilder != null && i9 == split.length - 1) {
                                            arrayList7.add(lg7Var);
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
                        ol.d3(new yt7(ox8Var2, str6, arrayList6, arrayList7, arrayList8));
                        return;
                    }
                    nx8 nx8Var = nx8VarArr[i7];
                    if (nx8Var == null) {
                        i2 = i7;
                        str2 = str5;
                        z2 = z3;
                    } else {
                        String str9 = nx8Var.a;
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
                                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar.getThemedColor(wtb.q6));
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
                                    if (nx8Var.f == 502) {
                                        int i11 = 0;
                                        while (true) {
                                            if (i11 >= 4) {
                                                i11 = -1;
                                            } else if (xgc.h(i11).o()) {
                                                i11++;
                                            }
                                        }
                                        if (i11 < 0) {
                                        }
                                    }
                                    arrayList6.add(nx8Var);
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
                tx8 tx8Var = (tx8) obj2;
                tx8Var.f.add((vx8) obj);
                tx8Var.a();
                return;
            case 22:
                qla qlaVar = (qla) obj2;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                qlaVar.h(new t65(qlaVar, tL_starGiftCollection, (byte) 24), tL_starGiftCollection.title);
                return;
            case 23:
                ol.g((String) obj);
                b41.b0(((jz8) obj2).a.a).k(false).j();
                return;
            case 24:
                ((l19) obj2).z((j4a) obj);
                return;
            case 25:
                gd1 gd1Var = (gd1) obj2;
                AtomicReference atomicReference = (AtomicReference) gd1Var.b;
                g3f g3fVar = new g3f();
                g3fVar.a = 256;
                atomicReference.set(new xf0(new umd((Context) obj, g3fVar)));
                gd1Var.a((sgb) gd1Var.f);
                return;
            case 26:
                ((yfb) ((gd1) obj2).d).a((v39) obj);
                return;
            case 27:
                m49 m49Var = (m49) obj2;
                File file = (File) obj;
                int i12 = m49Var.c;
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
                            ue4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    ol.d3(new ms8(m49Var, bitmap, (byte) 28));
                    return;
                }
                break;
            case 28:
                m49 m49Var2 = (m49) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                m49Var2.h = true;
                if (m49Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        m49Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
            default:
                t49 t49Var = (t49) obj2;
                dm4 dm4Var = (dm4) obj;
                if (t49Var.W) {
                    return;
                }
                t49Var.e();
                t49Var.a.w((String) dm4Var.b);
                return;
        }
    }

    public /* synthetic */ ms8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
