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
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k39(tva tvaVar, cu6 cu6Var, int i, byte b) {
        this.a = b;
        this.b = tvaVar;
        this.c = cu6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0105, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x013d, code lost:
    
        if (r4 == null) goto L56;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        byte b;
        m81 m81Var;
        ArrayList arrayList;
        int i;
        String str;
        byte b2;
        int i2;
        String[] strArr;
        String str2;
        String str3;
        String str4;
        String str5;
        RLottieNative rLottieNative;
        Bitmap bitmap;
        FileOutputStream fileOutputStream;
        byte b3 = 26;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((m39) this.b).getMessagesController().u5(null, ((Long) this.c).longValue());
                return;
            case 1:
                r49 r49Var = (r49) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = r49Var.a;
                int i3 = r49Var.s;
                int size = arrayList2.size();
                r49Var.s = size;
                if (i3 != size && r49Var.T != null) {
                    r49Var.g();
                }
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    o49 o49Var = (o49) arrayList3.get(i4);
                    if (o49Var.o && !o49Var.p) {
                        arrayList2.add(o49Var);
                    } else if (r49.i(o49Var.a, arrayList2) == null) {
                        r49 r49Var2 = o49Var.y;
                        float f = r49Var2.O;
                        RectF rectF = o49Var.c;
                        RectF rectF2 = o49Var.f;
                        um6 um6Var = o49Var.r;
                        if (um6Var != null) {
                            um6Var.a();
                            z = false;
                            o49Var.t = false;
                            o49Var.s = false;
                        } else {
                            z = false;
                        }
                        o49Var.o = true;
                        boolean z4 = rectF.left - 1.0f <= f ? true : z;
                        boolean z5 = rectF.right + 1.0f >= ((float) r49Var2.getMeasuredWidth()) - f;
                        if (z4 && z5) {
                            z5 = false;
                            z4 = false;
                        }
                        o49Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z4) {
                            rectF2.right = rectF2.left;
                        } else if (z5) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b4 = o49Var.a;
                            if (b4 == 3 || b4 == 2) {
                                z2 = true;
                                if (r49Var2.I == 1) {
                                    rectF2.left = rectF2.right;
                                    o49Var.e.e(z2, 0.0f);
                                    arrayList2.add(o49Var);
                                }
                            } else {
                                z2 = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            o49Var.e.e(z2, 0.0f);
                            arrayList2.add(o49Var);
                        }
                        z2 = true;
                        o49Var.e.e(z2, 0.0f);
                        arrayList2.add(o49Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                r49Var.invalidate();
                return;
            case 2:
                r49 r49Var3 = (r49) this.b;
                o49 o49Var2 = (o49) this.c;
                q49 q49Var = r49Var3.y;
                byte b5 = o49Var2.a;
                RectF rectF3 = o49Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((s49) q49Var).b;
                RectF rectF4 = ProfileActivity.v7;
                profileActivity.M2(f2, f3, b5);
                return;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.v7;
                long j = profileActivity2.E2;
                if (j != 0) {
                    TLRPC.User X1 = profileActivity2.getMessagesController().X1(Long.valueOf(j));
                    profileActivity2.getMessagesController().d0(profileActivity2.i1, X1);
                    if (profileActivity2.I2 != null && X1 != null && d51.a(profileActivity2)) {
                        d51.D(profileActivity2, X1, profileActivity2.I2.title).j();
                    }
                    if (profileActivity2.y2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.r4(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (cm.R1()) {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, Long.valueOf(-profileActivity2.i1));
                } else {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, new Object[0]);
                }
                profileActivity2.getMessagesController().d0(profileActivity2.i1, profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.getUserConfig().e())));
                profileActivity2.M1 = b;
                profileActivity2.finishFragment();
                return;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF6 = ProfileActivity.v7;
                cm.g("https://" + profileActivity3.getMessagesController().S2 + "/" + dg2.K(chat, false));
                return;
            case 5:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.v7;
                profileActivity4.getClass();
                ((b3c) view).setChecked(profileActivity4.w2.f());
                return;
            case 6:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF8 = ProfileActivity.v7;
                w41.e();
                l21.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 7:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                db2 db2Var = (db2) this.c;
                RectF rectF9 = ProfileActivity.v7;
                za2 za2Var = db2Var.e;
                bp3 bp3Var = profileActivity6.o5;
                View G = (bp3Var == null || bp3Var.getFragmentView() == null) ? profileActivity6.p5.G() : profileActivity6.o5.getFragmentView();
                RectF rectF10 = profileActivity6.G6;
                profileActivity6.F6 = s3d.c(za2Var, G, rectF10) ? rectF10.left : 0.0f;
                profileActivity6.k2();
                return;
            case 8:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF11 = ProfileActivity.v7;
                profileActivity7.I2 = profileActivity7.getMessagesStorage().P(profileActivity7.i1);
                countDownLatch.countDown();
                return;
            case 9:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                RectF rectF12 = ProfileActivity.v7;
                if (!zArr[0] && (m81Var = profileActivity8.G5) != null) {
                    m81Var.run();
                }
                profileActivity8.G5 = null;
                return;
            case 10:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                Object[] objArr = (Object[]) this.c;
                RectF rectF13 = ProfileActivity.v7;
                profileActivity9.getNotificationCenter().n(profileActivity9, 4);
                profileActivity9.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity9.presentFragment(new zw1(bundle), true);
                return;
            case 11:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF14 = ProfileActivity.v7;
                profileActivity10.K2 = ((TLRPC.TL_channels_channelParticipant) tLObject).participant;
                return;
            case 12:
                y59 y59Var = (y59) this.b;
                cu6 cu6Var = (cu6) this.c;
                ProfileActivity profileActivity11 = y59Var.T2.c;
                d51.x(profileActivity11.getParentActivity(), profileActivity11.v5, cu6Var.m(), cu6Var.m() == 1 ? ((TLRPC.Dialog) cu6Var.n(0)).id : 0L, j6c.u0(j6c.oj, y59Var.K0), j6c.u0(j6c.qj, y59Var.K0)).j();
                return;
            case 13:
                s69 s69Var = (s69) this.b;
                cu6 cu6Var2 = (cu6) this.c;
                ProfileActivity profileActivity12 = s69Var.T2;
                d51.x(profileActivity12.getParentActivity(), profileActivity12.v5, cu6Var2.m(), cu6Var2.m() == 1 ? ((TLRPC.Dialog) cu6Var2.n(0)).id : 0L, j6c.u0(j6c.oj, s69Var.K0), j6c.u0(j6c.qj, s69Var.K0)).j();
                return;
            case 14:
                ((s79) this.b).f.presentFragment(ProfileActivity.i3(((Long) this.c).longValue()));
                return;
            case 15:
                e eVar = (e) this.b;
                f6c f6cVar = (f6c) this.c;
                pg1 pg1Var = new pg1(null);
                pg1Var.f = -4;
                pg1Var.e = f6cVar;
                eVar.presentFragment(pg1Var);
                return;
            case 16:
                e89 e89Var = (e89) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                e89Var.d.addAll(arrayList4);
                int i5 = e89Var.f;
                ep7.s1(i5).n2 = arrayList4;
                ep7.s1(i5).o2 = e89Var.I;
                if (e89Var.x) {
                    return;
                }
                e89Var.f();
                return;
            case 17:
                e89 e89Var2 = (e89) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList5 = e89Var2.d;
                e eVar2 = e89Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str6.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i6 = 0; i6 < split.length; i6++) {
                    String S0 = on6.D0().S0(split[i6], true, false);
                    strArr2[i6] = S0;
                    if (S0.equals(split[i6])) {
                        strArr2[i6] = null;
                    }
                }
                int i7 = 0;
                while (true) {
                    d89[] d89VarArr = e89Var2.c;
                    if (i7 >= d89VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str7 = str6;
                        if (e89Var2.I != null) {
                            int size3 = arrayList5.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                ro7 ro7Var = (ro7) arrayList5.get(i8);
                                String str8 = " " + ro7Var.a.toLowerCase();
                                SpannableStringBuilder spannableStringBuilder = null;
                                int i9 = 0;
                                while (true) {
                                    if (i9 < split.length) {
                                        if (split[i9].length() != 0) {
                                            String str9 = split[i9];
                                            int indexOf = str8.indexOf(" " + str9);
                                            arrayList = arrayList5;
                                            if (indexOf < 0 && (str = strArr3[i9]) != null) {
                                                indexOf = str8.indexOf(" ".concat(str));
                                                str9 = str;
                                            }
                                            if (indexOf >= 0) {
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = new SpannableStringBuilder(ro7Var.a);
                                                }
                                                i = size3;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(j6c.k6)), indexOf, str9.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                        }
                                        if (spannableStringBuilder != null && i9 == split.length - 1) {
                                            arrayList7.add(ro7Var);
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
                        cm.f3(new uf8((Object) e89Var2, (Object) str7, (Object) arrayList6, (Object) arrayList7, (Object) arrayList8, (byte) 13));
                        return;
                    }
                    d89 d89Var = d89VarArr[i7];
                    if (d89Var == null) {
                        i2 = i7;
                        strArr = strArr2;
                        b2 = r11;
                    } else {
                        short s = d89Var.f;
                        b2 = r11;
                        String str10 = d89Var.a;
                        String str11 = " " + str10.toLowerCase();
                        i2 = i7;
                        strArr = strArr2;
                        SpannableStringBuilder spannableStringBuilder2 = null;
                        int i10 = 0;
                        while (i10 < split.length) {
                            if (split[i10].length() != 0) {
                                String str12 = split[i10];
                                SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                int indexOf2 = str11.indexOf(" " + str12);
                                if (indexOf2 >= 0 || (str5 = strArr[i10]) == null) {
                                    str5 = str12;
                                } else {
                                    indexOf2 = str11.indexOf(" ".concat(str5));
                                }
                                if (indexOf2 >= 0) {
                                    str2 = str11;
                                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder3 == null ? new SpannableStringBuilder(str10) : spannableStringBuilder3;
                                    String str13 = str5;
                                    str3 = str10;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(j6c.k6));
                                    int length = str13.length() + indexOf2;
                                    str4 = str6;
                                    spannableStringBuilder4.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    spannableStringBuilder2 = spannableStringBuilder4;
                                }
                            } else {
                                str2 = str11;
                                str3 = str10;
                                str4 = str6;
                            }
                            if (spannableStringBuilder2 != null && i10 == split.length - 1 && e89.G(e89Var2.f, s)) {
                                if (s == 502) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= 4) {
                                            i11 = -1;
                                        } else if (ztc.h(i11).o()) {
                                            i11++;
                                        }
                                    }
                                    if (i11 < 0) {
                                    }
                                }
                                arrayList6.add(d89Var);
                                arrayList8.add(spannableStringBuilder2);
                            }
                            i10++;
                            str11 = str2;
                            str6 = str4;
                            str10 = str3;
                        }
                    }
                    i7 = i2 + 1;
                    r11 = b2;
                    strArr2 = strArr;
                    str6 = str6;
                }
                break;
            case 18:
                k89 k89Var = (k89) this.b;
                k89Var.f.add((m89) this.c);
                k89Var.a();
                return;
            case 19:
                mxa mxaVar = (mxa) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                mxaVar.i(new cd5(mxaVar, tL_starGiftCollection, b3), tL_starGiftCollection.title);
                return;
            case 20:
                aa9 aa9Var = (aa9) this.b;
                cm.g((String) this.c);
                d51.b0(aa9Var.a.a).k(false).j();
                return;
            case 21:
                ((cc9) this.b).B((sfa) this.c);
                return;
            case 22:
                le1 le1Var = (le1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) le1Var.a;
                aif aifVar = new aif();
                aifVar.a = 256;
                atomicReference.set(new ug0(new p1e(context, aifVar)));
                le1Var.a((wsb) le1Var.f);
                return;
            case 23:
                ((asb) ((le1) this.b).c).a((ne9) this.c);
                return;
            case 24:
                ef9 ef9Var = (ef9) this.b;
                File file = (File) this.c;
                int i12 = ef9Var.c;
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
                            pj4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    cm.f3(new k39(ef9Var, bitmap, (byte) 25));
                    return;
                }
                break;
            case 25:
                ef9 ef9Var2 = (ef9) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                ef9Var2.h = true;
                if (ef9Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        ef9Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
            case 26:
                jf9 jf9Var = (jf9) this.b;
                lu4 lu4Var = (lu4) this.c;
                if (jf9Var.c0) {
                    return;
                }
                jf9Var.e();
                jf9Var.a.r((String) lu4Var.b);
                return;
            case 27:
                zi7 zi7Var = (zi7) this.b;
                lu4 lu4Var2 = (lu4) this.c;
                jf9 jf9Var2 = (jf9) zi7Var.b;
                if (jf9Var2.p0 || jf9Var2.c0 || jf9Var2.b0) {
                    return;
                }
                jf9Var2.p0 = true;
                jf9Var2.l0 = false;
                jf9Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) lu4Var2.c;
                r11 = pointFArr.length < 3 ? (byte) 0 : (byte) 1;
                if (r11 != 0) {
                    jf9Var2.q0 = pointFArr;
                    jf9Var2.invalidate();
                }
                cm.g3(new k39(jf9Var2, lu4Var2, b3), r11 != 0 ? 450L : 0L);
                return;
            case 28:
                ((tf9) this.b).i0((AnimatorSet) this.c);
                return;
            default:
                tf9 tf9Var = (tf9) this.b;
                Bitmap bitmap3 = (Bitmap) this.c;
                File file2 = new File(cm.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                try {
                    z3 = bitmap3.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    bitmap3.recycle();
                    if (z3) {
                        cm.f3(new of9(tf9Var, file2, r11));
                        return;
                    }
                    return;
                } finally {
                }
        }
    }

    public /* synthetic */ k39(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
