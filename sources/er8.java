// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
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
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class er8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ er8(dia diaVar, ik6 ik6Var, int i, byte b) {
        this.a = b;
        this.b = diaVar;
        this.c = ik6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a1, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r4 == null) goto L36;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        byte b;
        k61 k61Var;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        String str;
        boolean z3;
        int i4;
        String[] strArr;
        String str2;
        String str3;
        String str4;
        RLottieNative rLottieNative;
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.A0();
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                tob tobVar = (tob) this.c;
                boolean z4 = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z4;
                tobVar.setChecked(z4);
                return;
            case 2:
                ((jr8) this.b).getMessagesController().t5(null, ((Long) this.c).longValue());
                return;
            case 3:
                ps8 ps8Var = (ps8) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = ps8Var.a;
                int i5 = ps8Var.s;
                int size = arrayList2.size();
                ps8Var.s = size;
                if (i5 != size && ps8Var.Q != null) {
                    ps8Var.g();
                }
                int size2 = arrayList3.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    ms8 ms8Var = (ms8) arrayList3.get(i6);
                    if (ms8Var.o && !ms8Var.p) {
                        arrayList2.add(ms8Var);
                    } else if (ps8.i(ms8Var.a, arrayList2) == null) {
                        ps8 ps8Var2 = ms8Var.y;
                        float f = ps8Var2.L;
                        RectF rectF = ms8Var.c;
                        RectF rectF2 = ms8Var.f;
                        dd6 dd6Var = ms8Var.r;
                        if (dd6Var != null) {
                            dd6Var.a();
                            z = false;
                            ms8Var.t = false;
                            ms8Var.s = false;
                        } else {
                            z = false;
                        }
                        ms8Var.o = true;
                        boolean z5 = rectF.left - 1.0f <= f ? true : z;
                        boolean z6 = rectF.right + 1.0f >= ((float) ps8Var2.getMeasuredWidth()) - f;
                        if (z5 && z6) {
                            z6 = false;
                            z5 = false;
                        }
                        ms8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z5) {
                            rectF2.right = rectF2.left;
                        } else if (z6) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = ms8Var.a;
                            if (b2 == 3 || b2 == 2) {
                                z2 = true;
                                if (ps8Var2.F == 1) {
                                    rectF2.left = rectF2.right;
                                    ms8Var.e.e(z2, 0.0f);
                                    arrayList2.add(ms8Var);
                                }
                            } else {
                                z2 = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            ms8Var.e.e(z2, 0.0f);
                            arrayList2.add(ms8Var);
                        }
                        z2 = true;
                        ms8Var.e.e(z2, 0.0f);
                        arrayList2.add(ms8Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                ps8Var.invalidate();
                return;
            case 4:
                ps8 ps8Var3 = (ps8) this.b;
                ms8 ms8Var2 = (ms8) this.c;
                os8 os8Var = ps8Var3.y;
                byte b3 = ms8Var2.a;
                RectF rectF3 = ms8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((qs8) os8Var).b;
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.t2(f2, f3, b3);
                return;
            case 5:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.Z6;
                long j = profileActivity2.B2;
                if (j != 0) {
                    TLRPC.User X1 = profileActivity2.getMessagesController().X1(Long.valueOf(j));
                    profileActivity2.getMessagesController().d0(profileActivity2.f1, X1);
                    if (profileActivity2.F2 != null && X1 != null && e31.a(profileActivity2)) {
                        e31.D(profileActivity2, X1, profileActivity2.F2.title).j();
                    }
                    if (profileActivity2.v2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.Y3(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (hl.P1()) {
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
            case 6:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF6 = ProfileActivity.Z6;
                profileActivity3.getClass();
                ((pob) view).setChecked(profileActivity3.t2.f());
                return;
            case 7:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF7 = ProfileActivity.Z6;
                hl.g("https://" + profileActivity4.getMessagesController().N2 + "/" + gd2.K(chat, false));
                return;
            case 8:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF8 = ProfileActivity.Z6;
                w21.e();
                n01.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 9:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                m82 m82Var = (m82) this.c;
                RectF rectF9 = ProfileActivity.Z6;
                i82 i82Var = m82Var.e;
                gk3 gk3Var = profileActivity6.l5;
                View C = (gk3Var == null || gk3Var.getFragmentView() == null) ? profileActivity6.m5.C() : profileActivity6.l5.getFragmentView();
                RectF rectF10 = profileActivity6.l6;
                profileActivity6.k6 = xmc.c(i82Var, C, rectF10) ? rectF10.left : 0.0f;
                profileActivity6.V1();
                return;
            case 10:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF11 = ProfileActivity.Z6;
                profileActivity7.F2 = profileActivity7.getMessagesStorage().P(profileActivity7.f1);
                countDownLatch.countDown();
                return;
            case 11:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                Object[] objArr = (Object[]) this.c;
                RectF rectF12 = ProfileActivity.Z6;
                profileActivity8.getNotificationCenter().n(profileActivity8, 4);
                profileActivity8.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity8.presentFragment(new cv1(bundle), true);
                return;
            case 12:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF13 = ProfileActivity.Z6;
                profileActivity9.H2 = ((TLRPC.TL_channels_channelParticipant) tLObject).participant;
                return;
            case 13:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                RectF rectF14 = ProfileActivity.Z6;
                if (!zArr[0] && (k61Var = profileActivity10.D5) != null) {
                    k61Var.run();
                }
                profileActivity10.D5 = null;
                return;
            case 14:
                rt8 rt8Var = (rt8) this.b;
                ik6 ik6Var = (ik6) this.c;
                ProfileActivity profileActivity11 = rt8Var.U2.c;
                e31.x(profileActivity11.getParentActivity(), profileActivity11.s5, ik6Var.m(), ik6Var.m() == 1 ? ((TLRPC.Dialog) ik6Var.n(0)).id : 0L, xrb.v0(xrb.wj, rt8Var.J0), xrb.v0(xrb.yj, rt8Var.J0)).j();
                return;
            case 15:
                ju8 ju8Var = (ju8) this.b;
                ik6 ik6Var2 = (ik6) this.c;
                ProfileActivity profileActivity12 = ju8Var.U2;
                e31.x(profileActivity12.getParentActivity(), profileActivity12.s5, ik6Var2.m(), ik6Var2.m() == 1 ? ((TLRPC.Dialog) ik6Var2.n(0)).id : 0L, xrb.v0(xrb.wj, ju8Var.J0), xrb.v0(xrb.yj, ju8Var.J0)).j();
                return;
            case 16:
                ((lv8) this.b).e.presentFragment(ProfileActivity.P2(((Long) this.c).longValue()));
                return;
            case 17:
                e eVar = (e) this.b;
                trb trbVar = (trb) this.c;
                ke1 ke1Var = new ke1(null);
                ke1Var.d = trbVar;
                eVar.presentFragment(ke1Var);
                return;
            case 18:
                uv8 uv8Var = (uv8) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                uv8Var.d.addAll(arrayList4);
                int i7 = uv8Var.f;
                ef7.s1(i7).i2 = arrayList4;
                ef7.s1(i7).j2 = uv8Var.F;
                if (uv8Var.x) {
                    return;
                }
                uv8Var.f();
                return;
            case 19:
                uv8 uv8Var2 = (uv8) this.b;
                String str5 = (String) this.c;
                ArrayList arrayList5 = uv8Var2.d;
                e eVar2 = uv8Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str5.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i8 = 0; i8 < split.length; i8++) {
                    String S0 = xd6.D0().S0(split[i8], true, false);
                    strArr2[i8] = S0;
                    if (S0.equals(split[i8])) {
                        strArr2[i8] = null;
                    }
                }
                int i9 = 0;
                while (true) {
                    tv8[] tv8VarArr = uv8Var2.c;
                    if (i9 >= tv8VarArr.length) {
                        String[] strArr3 = strArr2;
                        if (uv8Var2.F != null) {
                            int size3 = arrayList5.size();
                            int i10 = 0;
                            while (i10 < size3) {
                                re7 re7Var = (re7) arrayList5.get(i10);
                                String str6 = " " + re7Var.a.toLowerCase();
                                SpannableStringBuilder spannableStringBuilder = null;
                                int i11 = 0;
                                while (true) {
                                    if (i11 < split.length) {
                                        if (split[i11].length() != 0) {
                                            String str7 = split[i11];
                                            arrayList = arrayList5;
                                            int indexOf = str6.indexOf(" " + str7);
                                            if (indexOf >= 0 || (str = strArr3[i11]) == null) {
                                                i3 = indexOf;
                                            } else {
                                                str7 = str;
                                                i3 = str6.indexOf(" ".concat(str));
                                            }
                                            if (i3 >= 0) {
                                                if (spannableStringBuilder == null) {
                                                    i = size3;
                                                    spannableStringBuilder = new SpannableStringBuilder(re7Var.a);
                                                } else {
                                                    i = size3;
                                                }
                                                i2 = i10;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(xrb.q6)), i3, str7.length() + i3, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                            i2 = i10;
                                        }
                                        if (spannableStringBuilder != null && i11 == split.length - 1) {
                                            arrayList7.add(re7Var);
                                            arrayList8.add(spannableStringBuilder);
                                        }
                                        i11++;
                                        arrayList5 = arrayList;
                                        size3 = i;
                                        i10 = i2;
                                    } else {
                                        arrayList = arrayList5;
                                    }
                                }
                                i10++;
                                arrayList5 = arrayList;
                                size3 = size3;
                            }
                        }
                        hl.d3(new fs7(uv8Var2, str5, arrayList6, arrayList7, arrayList8));
                        return;
                    }
                    tv8 tv8Var = tv8VarArr[i9];
                    if (tv8Var == null) {
                        i4 = i9;
                        strArr = strArr2;
                        z3 = r10;
                    } else {
                        String str8 = tv8Var.a;
                        z3 = r10;
                        String str9 = " " + str8.toLowerCase();
                        i4 = i9;
                        SpannableStringBuilder spannableStringBuilder2 = null;
                        int i12 = 0;
                        while (true) {
                            if (i12 < split.length) {
                                if (split[i12].length() != 0) {
                                    String str10 = split[i12];
                                    strArr = strArr2;
                                    int indexOf2 = str9.indexOf(" " + str10);
                                    if (indexOf2 >= 0 || (str4 = strArr[i12]) == null) {
                                        str4 = str10;
                                    } else {
                                        indexOf2 = str9.indexOf(" ".concat(str4));
                                    }
                                    if (indexOf2 >= 0) {
                                        if (spannableStringBuilder2 == null) {
                                            spannableStringBuilder2 = new SpannableStringBuilder(str8);
                                        }
                                        String str11 = str4;
                                        str2 = str9;
                                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(xrb.q6));
                                        int length = str11.length() + indexOf2;
                                        str3 = str8;
                                        spannableStringBuilder2.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    }
                                } else {
                                    str2 = str9;
                                    strArr = strArr2;
                                    str3 = str8;
                                }
                                if (spannableStringBuilder2 != null && i12 == split.length - 1) {
                                    if (tv8Var.f == 502) {
                                        int i13 = 0;
                                        while (true) {
                                            if (i13 >= 4) {
                                                i13 = -1;
                                            } else if (wec.h(i13).o()) {
                                                i13++;
                                            }
                                        }
                                        if (i13 < 0) {
                                        }
                                    }
                                    arrayList6.add(tv8Var);
                                    arrayList8.add(spannableStringBuilder2);
                                }
                                i12++;
                                strArr2 = strArr;
                                str8 = str3;
                                str9 = str2;
                            } else {
                                strArr = strArr2;
                            }
                        }
                    }
                    i9 = i4 + 1;
                    r10 = z3;
                    strArr2 = strArr;
                }
                break;
            case 20:
                zv8 zv8Var = (zv8) this.b;
                zv8Var.f.add((bw8) this.c);
                zv8Var.a();
                return;
            case 21:
                wja wjaVar = (wja) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                wjaVar.h(new c55(wjaVar, tL_starGiftCollection, (byte) 24), tL_starGiftCollection.title);
                return;
            case 22:
                px8 px8Var = (px8) this.b;
                hl.g((String) this.c);
                e31.b0(px8Var.a.a).k(false).j();
                return;
            case 23:
                ((rz8) this.b).z((r2a) this.c);
                return;
            case 24:
                jc1 jc1Var = (jc1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) jc1Var.b;
                g1f g1fVar = new g1f();
                g1fVar.a = 256;
                atomicReference.set(new af0(new rkd(context, g1fVar)));
                jc1Var.a((veb) jc1Var.f);
                return;
            case 25:
                ((aeb) ((jc1) this.b).d).a((b29) this.c);
                return;
            case 26:
                s29 s29Var = (s29) this.b;
                File file = (File) this.c;
                int i14 = s29Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                } catch (Throwable th) {
                    th = th;
                    rLottieNative = null;
                }
                if (rLottieNative != null) {
                    try {
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap createBitmap = Bitmap.createBitmap(i14, i14, config);
                        rLottieNative.c(0, createBitmap, true);
                        Bitmap createBitmap2 = Bitmap.createBitmap(i14, i14, config);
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
                            ed4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    hl.d3(new er8(s29Var, bitmap, (byte) 27));
                    return;
                }
                break;
            case 27:
                s29 s29Var2 = (s29) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                s29Var2.h = true;
                if (s29Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        s29Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
            case 28:
                x29 x29Var = (x29) this.b;
                ao4 ao4Var = (ao4) this.c;
                if (x29Var.W) {
                    return;
                }
                x29Var.e();
                x29Var.a.d((String) ao4Var.b);
                return;
            default:
                wk7 wk7Var = (wk7) this.b;
                ao4 ao4Var2 = (ao4) this.c;
                x29 x29Var2 = (x29) wk7Var.b;
                if (x29Var2.m0 || x29Var2.W || x29Var2.V) {
                    return;
                }
                x29Var2.m0 = true;
                x29Var2.i0 = false;
                x29Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) ao4Var2.c;
                r10 = pointFArr.length >= 3;
                if (r10) {
                    x29Var2.n0 = pointFArr;
                    x29Var2.invalidate();
                }
                hl.e3(new er8(x29Var2, ao4Var2, (byte) 28), r10 ? 450L : 0L);
                return;
        }
    }

    public /* synthetic */ er8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
