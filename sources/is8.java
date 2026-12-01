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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ is8(ija ijaVar, gl6 gl6Var, int i, byte b) {
        this.a = b;
        this.b = ijaVar;
        this.c = gl6Var;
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
        v61 v61Var;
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
                zpb zpbVar = (zpb) this.c;
                boolean z4 = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z4;
                zpbVar.setChecked(z4);
                return;
            case 2:
                ((ns8) this.b).getMessagesController().t5(null, ((Long) this.c).longValue());
                return;
            case 3:
                st8 st8Var = (st8) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = st8Var.a;
                int i5 = st8Var.s;
                int size = arrayList2.size();
                st8Var.s = size;
                if (i5 != size && st8Var.Q != null) {
                    st8Var.g();
                }
                int size2 = arrayList3.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    pt8 pt8Var = (pt8) arrayList3.get(i6);
                    if (pt8Var.o && !pt8Var.p) {
                        arrayList2.add(pt8Var);
                    } else if (st8.i(pt8Var.a, arrayList2) == null) {
                        st8 st8Var2 = pt8Var.y;
                        float f = st8Var2.L;
                        RectF rectF = pt8Var.c;
                        RectF rectF2 = pt8Var.f;
                        be6 be6Var = pt8Var.r;
                        if (be6Var != null) {
                            be6Var.a();
                            z = false;
                            pt8Var.t = false;
                            pt8Var.s = false;
                        } else {
                            z = false;
                        }
                        pt8Var.o = true;
                        boolean z5 = rectF.left - 1.0f <= f ? true : z;
                        boolean z6 = rectF.right + 1.0f >= ((float) st8Var2.getMeasuredWidth()) - f;
                        if (z5 && z6) {
                            z6 = false;
                            z5 = false;
                        }
                        pt8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z5) {
                            rectF2.right = rectF2.left;
                        } else if (z6) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = pt8Var.a;
                            if (b2 == 3 || b2 == 2) {
                                z2 = true;
                                if (st8Var2.F == 1) {
                                    rectF2.left = rectF2.right;
                                    pt8Var.e.e(z2, 0.0f);
                                    arrayList2.add(pt8Var);
                                }
                            } else {
                                z2 = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            pt8Var.e.e(z2, 0.0f);
                            arrayList2.add(pt8Var);
                        }
                        z2 = true;
                        pt8Var.e.e(z2, 0.0f);
                        arrayList2.add(pt8Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                st8Var.invalidate();
                return;
            case 4:
                st8 st8Var3 = (st8) this.b;
                pt8 pt8Var2 = (pt8) this.c;
                rt8 rt8Var = st8Var3.y;
                byte b3 = pt8Var2.a;
                RectF rectF3 = pt8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((tt8) rt8Var).b;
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
                    if (profileActivity2.F2 != null && X1 != null && p31.a(profileActivity2)) {
                        p31.D(profileActivity2, X1, profileActivity2.F2.title).j();
                    }
                    if (profileActivity2.v2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.Y3(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (gl.P1()) {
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
                ((vpb) view).setChecked(profileActivity3.t2.f());
                return;
            case 7:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF7 = ProfileActivity.Z6;
                gl.g("https://" + profileActivity4.getMessagesController().N2 + "/" + ae2.K(chat, false));
                return;
            case 8:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF8 = ProfileActivity.Z6;
                h31.e();
                y01.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 9:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                g92 g92Var = (g92) this.c;
                RectF rectF9 = ProfileActivity.Z6;
                c92 c92Var = g92Var.e;
                yk3 yk3Var = profileActivity6.l5;
                View C = (yk3Var == null || yk3Var.getFragmentView() == null) ? profileActivity6.m5.C() : profileActivity6.l5.getFragmentView();
                RectF rectF10 = profileActivity6.l6;
                profileActivity6.k6 = aoc.c(c92Var, C, rectF10) ? rectF10.left : 0.0f;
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
                profileActivity8.presentFragment(new ov1(bundle), true);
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
                if (!zArr[0] && (v61Var = profileActivity10.D5) != null) {
                    v61Var.run();
                }
                profileActivity10.D5 = null;
                return;
            case 14:
                vu8 vu8Var = (vu8) this.b;
                gl6 gl6Var = (gl6) this.c;
                ProfileActivity profileActivity11 = vu8Var.Q2.c;
                p31.x(profileActivity11.getParentActivity(), profileActivity11.s5, gl6Var.m(), gl6Var.m() == 1 ? ((TLRPC.Dialog) gl6Var.n(0)).id : 0L, ctb.v0(ctb.wj, vu8Var.H0), ctb.v0(ctb.yj, vu8Var.H0)).j();
                return;
            case 15:
                mv8 mv8Var = (mv8) this.b;
                gl6 gl6Var2 = (gl6) this.c;
                ProfileActivity profileActivity12 = mv8Var.Q2;
                p31.x(profileActivity12.getParentActivity(), profileActivity12.s5, gl6Var2.m(), gl6Var2.m() == 1 ? ((TLRPC.Dialog) gl6Var2.n(0)).id : 0L, ctb.v0(ctb.wj, mv8Var.H0), ctb.v0(ctb.yj, mv8Var.H0)).j();
                return;
            case 16:
                ((ow8) this.b).e.presentFragment(ProfileActivity.P2(((Long) this.c).longValue()));
                return;
            case 17:
                e eVar = (e) this.b;
                ysb ysbVar = (ysb) this.c;
                we1 we1Var = new we1(null);
                we1Var.d = ysbVar;
                eVar.presentFragment(we1Var);
                return;
            case 18:
                xw8 xw8Var = (xw8) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                xw8Var.d.addAll(arrayList4);
                int i7 = xw8Var.f;
                fg7.s1(i7).i2 = arrayList4;
                fg7.s1(i7).j2 = xw8Var.F;
                if (xw8Var.x) {
                    return;
                }
                xw8Var.f();
                return;
            case 19:
                xw8 xw8Var2 = (xw8) this.b;
                String str5 = (String) this.c;
                ArrayList arrayList5 = xw8Var2.d;
                e eVar2 = xw8Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str5.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i8 = 0; i8 < split.length; i8++) {
                    String S0 = ve6.D0().S0(split[i8], true, false);
                    strArr2[i8] = S0;
                    if (S0.equals(split[i8])) {
                        strArr2[i8] = null;
                    }
                }
                int i9 = 0;
                while (true) {
                    ww8[] ww8VarArr = xw8Var2.c;
                    if (i9 >= ww8VarArr.length) {
                        String[] strArr3 = strArr2;
                        if (xw8Var2.F != null) {
                            int size3 = arrayList5.size();
                            int i10 = 0;
                            while (i10 < size3) {
                                sf7 sf7Var = (sf7) arrayList5.get(i10);
                                String str6 = " " + sf7Var.a.toLowerCase();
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
                                                    spannableStringBuilder = new SpannableStringBuilder(sf7Var.a);
                                                } else {
                                                    i = size3;
                                                }
                                                i2 = i10;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(ctb.q6)), i3, str7.length() + i3, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                            i2 = i10;
                                        }
                                        if (spannableStringBuilder != null && i11 == split.length - 1) {
                                            arrayList7.add(sf7Var);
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
                        gl.d3(new it7(xw8Var2, str5, arrayList6, arrayList7, arrayList8));
                        return;
                    }
                    ww8 ww8Var = ww8VarArr[i9];
                    if (ww8Var == null) {
                        i4 = i9;
                        strArr = strArr2;
                        z3 = r10;
                    } else {
                        String str8 = ww8Var.a;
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
                                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(ctb.q6));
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
                                    if (ww8Var.f == 502) {
                                        int i13 = 0;
                                        while (true) {
                                            if (i13 >= 4) {
                                                i13 = -1;
                                            } else if (bgc.h(i13).o()) {
                                                i13++;
                                            }
                                        }
                                        if (i13 < 0) {
                                        }
                                    }
                                    arrayList6.add(ww8Var);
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
                cx8 cx8Var = (cx8) this.b;
                cx8Var.f.add((ex8) this.c);
                cx8Var.a();
                return;
            case 21:
                bla blaVar = (bla) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                blaVar.h(new a65(blaVar, tL_starGiftCollection, (byte) 24), tL_starGiftCollection.title);
                return;
            case 22:
                sy8 sy8Var = (sy8) this.b;
                gl.g((String) this.c);
                p31.b0(sy8Var.a.a).k(false).j();
                return;
            case 23:
                ((u09) this.b).z((t3a) this.c);
                return;
            case 24:
                uc1 uc1Var = (uc1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) uc1Var.b;
                i2f i2fVar = new i2f();
                i2fVar.a = 256;
                atomicReference.set(new kf0(new uld(context, i2fVar)));
                uc1Var.a((zfb) uc1Var.f);
                return;
            case 25:
                ((efb) ((uc1) this.b).d).a((e39) this.c);
                return;
            case 26:
                v39 v39Var = (v39) this.b;
                File file = (File) this.c;
                int i14 = v39Var.c;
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
                            ae4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    gl.d3(new is8(v39Var, bitmap, (byte) 27));
                    return;
                }
                break;
            case 27:
                v39 v39Var2 = (v39) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                v39Var2.h = true;
                if (v39Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        v39Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
            case 28:
                a49 a49Var = (a49) this.b;
                jl4 jl4Var = (jl4) this.c;
                if (a49Var.W) {
                    return;
                }
                a49Var.e();
                a49Var.a.c((String) jl4Var.b);
                return;
            default:
                g87 g87Var = (g87) this.b;
                jl4 jl4Var2 = (jl4) this.c;
                a49 a49Var2 = (a49) g87Var.b;
                if (a49Var2.m0 || a49Var2.W || a49Var2.V) {
                    return;
                }
                a49Var2.m0 = true;
                a49Var2.i0 = false;
                a49Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) jl4Var2.c;
                r10 = pointFArr.length >= 3;
                if (r10) {
                    a49Var2.n0 = pointFArr;
                    a49Var2.invalidate();
                }
                gl.e3(new is8(a49Var2, jl4Var2, (byte) 28), r10 ? 450L : 0L);
                return;
        }
    }

    public /* synthetic */ is8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
