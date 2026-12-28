// default package

import android.animation.AnimatorSet;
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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fw8(rma rmaVar, xo6 xo6Var, int i, byte b) {
        this.a = b;
        this.b = rmaVar;
        this.c = xo6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ad, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e5, code lost:
    
        if (r6 == null) goto L38;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        byte b;
        b81 b81Var;
        ArrayList arrayList;
        int i;
        String str;
        boolean z3;
        int i2;
        String[] strArr;
        String str2;
        String str3;
        String str4;
        String str5;
        RLottieNative rLottieNative;
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                ((gw8) this.b).getMessagesController().A5(null, ((Long) this.c).longValue());
                return;
            case 1:
                mx8 mx8Var = (mx8) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = mx8Var.a;
                int i3 = mx8Var.s;
                int size = arrayList2.size();
                mx8Var.s = size;
                if (i3 != size && mx8Var.T != null) {
                    mx8Var.g();
                }
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    jx8 jx8Var = (jx8) arrayList3.get(i4);
                    if (jx8Var.o && !jx8Var.p) {
                        arrayList2.add(jx8Var);
                    } else if (mx8.i(jx8Var.a, arrayList2) == null) {
                        mx8 mx8Var2 = jx8Var.y;
                        float f = mx8Var2.O;
                        RectF rectF = jx8Var.c;
                        RectF rectF2 = jx8Var.f;
                        qh6 qh6Var = jx8Var.r;
                        if (qh6Var != null) {
                            qh6Var.a();
                            z = false;
                            jx8Var.t = false;
                            jx8Var.s = false;
                        } else {
                            z = false;
                        }
                        jx8Var.o = true;
                        boolean z4 = rectF.left - 1.0f <= f ? true : z;
                        boolean z5 = rectF.right + 1.0f >= ((float) mx8Var2.getMeasuredWidth()) - f;
                        if (z4 && z5) {
                            z5 = false;
                            z4 = false;
                        }
                        jx8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z4) {
                            rectF2.right = rectF2.left;
                        } else if (z5) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = jx8Var.a;
                            if (b2 == 3 || b2 == 2) {
                                z2 = true;
                                if (mx8Var2.I == 1) {
                                    rectF2.left = rectF2.right;
                                    jx8Var.e.f(z2, 0.0f);
                                    arrayList2.add(jx8Var);
                                }
                            } else {
                                z2 = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            jx8Var.e.f(z2, 0.0f);
                            arrayList2.add(jx8Var);
                        }
                        z2 = true;
                        jx8Var.e.f(z2, 0.0f);
                        arrayList2.add(jx8Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                mx8Var.invalidate();
                return;
            case 2:
                mx8 mx8Var3 = (mx8) this.b;
                jx8 jx8Var2 = (jx8) this.c;
                lx8 lx8Var = mx8Var3.y;
                byte b3 = jx8Var2.a;
                RectF rectF3 = jx8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((nx8) lx8Var).b;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.Q2(f2, f3, b3);
                return;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.o7;
                long j = profileActivity2.E2;
                if (j != 0) {
                    qzc b22 = profileActivity2.getMessagesController().b2(Long.valueOf(j));
                    profileActivity2.getMessagesController().e0(profileActivity2.i1, b22);
                    if (profileActivity2.I2 != null && b22 != null && u41.a(profileActivity2)) {
                        u41.D(profileActivity2, b22, profileActivity2.I2.title).j();
                    }
                    if (profileActivity2.y2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.w4(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (nm.S1()) {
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
            case 4:
                nc ncVar = (nc) this.b;
                String str6 = (String) this.c;
                RectF rectF6 = ProfileActivity.o7;
                vnd vndVar = new vnd();
                vndVar.provider = str6;
                ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(vndVar, new lc((byte) 0), new mc(ncVar, (byte) 4));
                return;
            case 5:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.o7;
                profileActivity3.getClass();
                ((tfe) view).setChecked(profileActivity3.w2.f());
                return;
            case 6:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                tub tubVar = (tub) this.c;
                RectF rectF8 = ProfileActivity.o7;
                nm.g("https://" + profileActivity4.getMessagesController().S2 + "/" + pe2.K(tubVar, false));
                return;
            case 7:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                j8d j8dVar = (j8d) this.c;
                RectF rectF9 = ProfileActivity.o7;
                n41.e();
                e21.u(profileActivity5.getParentActivity(), j8dVar.url);
                return;
            case 8:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                u92 u92Var = (u92) this.c;
                RectF rectF10 = ProfileActivity.o7;
                r92 r92Var = u92Var.e;
                View A2 = profileActivity6.A2();
                RectF rectF11 = profileActivity6.z6;
                profileActivity6.y6 = wff.c(r92Var, A2, rectF11) ? rectF11.left : 0.0f;
                profileActivity6.j2();
                return;
            case 9:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF12 = ProfileActivity.o7;
                profileActivity7.I2 = profileActivity7.getMessagesStorage().Q(profileActivity7.i1);
                countDownLatch.countDown();
                return;
            case 10:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                Object[] objArr = (Object[]) this.c;
                RectF rectF13 = ProfileActivity.o7;
                profileActivity8.getNotificationCenter().n(profileActivity8, 4);
                profileActivity8.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity8.presentFragment(new yv1(bundle), true);
                return;
            case 11:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF14 = ProfileActivity.o7;
                profileActivity9.K2 = ((k6d) tLObject).participant;
                return;
            case 12:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                RectF rectF15 = ProfileActivity.o7;
                if (!zArr[0] && (b81Var = profileActivity10.M5) != null) {
                    b81Var.run();
                }
                profileActivity10.M5 = null;
                return;
            case 13:
                uy8 uy8Var = (uy8) this.b;
                xo6 xo6Var = (xo6) this.c;
                ProfileActivity profileActivity11 = uy8Var.T2.c;
                u41.x(profileActivity11.getParentActivity(), profileActivity11.B5, xo6Var.m(), xo6Var.m() == 1 ? ((yxb) xo6Var.n(0)).id : 0L, aje.u0(aje.oj, uy8Var.K0), aje.u0(aje.qj, uy8Var.K0)).j();
                return;
            case 14:
                iz8 iz8Var = (iz8) this.b;
                xo6 xo6Var2 = (xo6) this.c;
                ProfileActivity profileActivity12 = iz8Var.T2;
                u41.x(profileActivity12.getParentActivity(), profileActivity12.B5, xo6Var2.m(), xo6Var2.m() == 1 ? ((yxb) xo6Var2.n(0)).id : 0L, aje.u0(aje.oj, iz8Var.K0), aje.u0(aje.qj, iz8Var.K0)).j();
                return;
            case 15:
                ((i09) this.b).e.presentFragment(ProfileActivity.m3(((Long) this.c).longValue()));
                return;
            case 16:
                e eVar = (e) this.b;
                wie wieVar = (wie) this.c;
                zf1 zf1Var = new zf1(null);
                zf1Var.f = -4;
                zf1Var.e = wieVar;
                eVar.presentFragment(zf1Var);
                return;
            case 17:
                s09 s09Var = (s09) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                s09Var.d.addAll(arrayList4);
                int i5 = s09Var.f;
                gj7.w1(i5).n2 = arrayList4;
                gj7.w1(i5).o2 = s09Var.I;
                if (s09Var.x) {
                    return;
                }
                s09Var.f();
                return;
            case 18:
                s09 s09Var2 = (s09) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList5 = s09Var2.d;
                e eVar2 = s09Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str7.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i6 = 0; i6 < split.length; i6++) {
                    String S0 = ki6.D0().S0(split[i6], true, false);
                    strArr2[i6] = S0;
                    if (S0.equals(split[i6])) {
                        strArr2[i6] = null;
                    }
                }
                int i7 = 0;
                while (true) {
                    r09[] r09VarArr = s09Var2.c;
                    if (i7 >= r09VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str8 = str7;
                        if (s09Var2.I != null) {
                            int size3 = arrayList5.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                ui7 ui7Var = (ui7) arrayList5.get(i8);
                                String str9 = " " + ui7Var.a.toLowerCase();
                                SpannableStringBuilder spannableStringBuilder = null;
                                int i9 = 0;
                                while (true) {
                                    if (i9 < split.length) {
                                        if (split[i9].length() != 0) {
                                            String str10 = split[i9];
                                            int indexOf = str9.indexOf(" " + str10);
                                            arrayList = arrayList5;
                                            if (indexOf < 0 && (str = strArr3[i9]) != null) {
                                                indexOf = str9.indexOf(" ".concat(str));
                                                str10 = str;
                                            }
                                            if (indexOf >= 0) {
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = new SpannableStringBuilder(ui7Var.a);
                                                }
                                                i = size3;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(aje.k6)), indexOf, str10.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                        }
                                        if (spannableStringBuilder != null && i9 == split.length - 1) {
                                            arrayList7.add(ui7Var);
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
                        nm.h3(new ml7(s09Var2, str8, arrayList6, arrayList7, arrayList8, (byte) 16));
                        return;
                    }
                    r09 r09Var = r09VarArr[i7];
                    if (r09Var == null) {
                        i2 = i7;
                        strArr = strArr2;
                        z3 = r10;
                    } else {
                        short s = r09Var.f;
                        z3 = r10;
                        String str11 = r09Var.a;
                        String str12 = " " + str11.toLowerCase();
                        i2 = i7;
                        strArr = strArr2;
                        SpannableStringBuilder spannableStringBuilder2 = null;
                        int i10 = 0;
                        while (i10 < split.length) {
                            if (split[i10].length() != 0) {
                                String str13 = split[i10];
                                SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                int indexOf2 = str12.indexOf(" " + str13);
                                if (indexOf2 >= 0 || (str5 = strArr[i10]) == null) {
                                    str5 = str13;
                                } else {
                                    indexOf2 = str12.indexOf(" ".concat(str5));
                                }
                                if (indexOf2 >= 0) {
                                    str2 = str12;
                                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder3 == null ? new SpannableStringBuilder(str11) : spannableStringBuilder3;
                                    String str14 = str5;
                                    str3 = str11;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(aje.k6));
                                    int length = str14.length() + indexOf2;
                                    str4 = str7;
                                    spannableStringBuilder4.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    spannableStringBuilder2 = spannableStringBuilder4;
                                }
                            } else {
                                str2 = str12;
                                str3 = str11;
                                str4 = str7;
                            }
                            if (spannableStringBuilder2 != null && i10 == split.length - 1 && s09.G(s09Var2.f, s)) {
                                if (s == 502) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= 4) {
                                            i11 = -1;
                                        } else if (b6f.h(i11).o()) {
                                            i11++;
                                        }
                                    }
                                    if (i11 < 0) {
                                    }
                                }
                                arrayList6.add(r09Var);
                                arrayList8.add(spannableStringBuilder2);
                            }
                            i10++;
                            str12 = str2;
                            str7 = str4;
                            str11 = str3;
                        }
                    }
                    i7 = i2 + 1;
                    r10 = z3;
                    strArr2 = strArr;
                    str7 = str7;
                }
                break;
            case 19:
                x09 x09Var = (x09) this.b;
                x09Var.f.add((z09) this.c);
                x09Var.a();
                return;
            case 20:
                loa loaVar = (loa) this.b;
                iqc iqcVar = (iqc) this.c;
                loaVar.i(new aa5((Object) loaVar, (Object) iqcVar, (byte) 28), iqcVar.title);
                return;
            case 21:
                q29 q29Var = (q29) this.b;
                nm.g((String) this.c);
                u41.b0(q29Var.a.a).k(false).j();
                return;
            case 22:
                ((t49) this.b).A((f7a) this.c);
                return;
            case 23:
                wd1 wd1Var = (wd1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) wd1Var.b;
                auh auhVar = new auh();
                auhVar.a = 256;
                atomicReference.set(new zg0(new sdg(context, auhVar)));
                wd1Var.a((cjb) wd1Var.f);
                return;
            case 24:
                ((iib) ((wd1) this.b).d).a((b79) this.c);
                return;
            case 25:
                t79 t79Var = (t79) this.b;
                File file = (File) this.c;
                int i12 = t79Var.c;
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
                            tg4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    nm.h3(new fw8(t79Var, bitmap, (byte) 26));
                    return;
                }
                break;
            case 26:
                t79 t79Var2 = (t79) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                t79Var2.h = true;
                if (t79Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        t79Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
            case 27:
                y79 y79Var = (y79) this.b;
                jf4 jf4Var = (jf4) this.c;
                if (y79Var.c0) {
                    return;
                }
                y79Var.e();
                y79Var.a.M((String) jf4Var.b);
                return;
            case 28:
                bv6 bv6Var = (bv6) this.b;
                jf4 jf4Var2 = (jf4) this.c;
                y79 y79Var2 = (y79) bv6Var.b;
                if (y79Var2.p0 || y79Var2.c0 || y79Var2.b0) {
                    return;
                }
                y79Var2.p0 = true;
                y79Var2.l0 = false;
                y79Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) jf4Var2.c;
                r10 = pointFArr.length >= 3;
                if (r10) {
                    y79Var2.q0 = pointFArr;
                    y79Var2.invalidate();
                }
                nm.i3(new fw8(y79Var2, jf4Var2, (byte) 27), r10 ? 450L : 0L);
                return;
            default:
                ((i89) this.b).j0((AnimatorSet) this.c);
                return;
        }
    }

    public /* synthetic */ fw8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
