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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g49(bxa bxaVar, fv6 fv6Var, int i, byte b) {
        this.a = b;
        this.b = bxaVar;
        this.c = fv6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (r4 == null) goto L16;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        byte b;
        g91 g91Var;
        ArrayList arrayList;
        int i;
        String str;
        boolean z2;
        int i2;
        String str2;
        String str3;
        String str4;
        String[] strArr;
        String str5;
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
                ((lod) obj).setChecked(z4);
                return;
            case 3:
                ((u49) obj2).getMessagesController().A5(null, ((Long) obj).longValue());
                return;
            case 4:
                a69 a69Var = (a69) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ArrayList arrayList3 = a69Var.a;
                int i3 = a69Var.s;
                int size = arrayList2.size();
                a69Var.s = size;
                if (i3 != size && a69Var.T != null) {
                    a69Var.g();
                }
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    x59 x59Var = (x59) arrayList3.get(i4);
                    if (x59Var.o && !x59Var.p) {
                        arrayList2.add(x59Var);
                    } else if (a69.i(x59Var.a, arrayList2) == null) {
                        a69 a69Var2 = x59Var.y;
                        float f = a69Var2.O;
                        RectF rectF = x59Var.c;
                        RectF rectF2 = x59Var.f;
                        wn6 wn6Var = x59Var.r;
                        if (wn6Var != null) {
                            wn6Var.a();
                            x59Var.t = false;
                            x59Var.s = false;
                        }
                        x59Var.o = true;
                        boolean z5 = rectF.left - 1.0f <= f;
                        boolean z6 = rectF.right + 1.0f >= ((float) a69Var2.getMeasuredWidth()) - f;
                        if (z5 && z6) {
                            z6 = false;
                            z5 = false;
                        }
                        x59Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z5) {
                            rectF2.right = rectF2.left;
                        } else if (z6) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b3 = x59Var.a;
                            if (b3 == 3 || b3 == 2) {
                                z = true;
                                if (a69Var2.I == 1) {
                                    rectF2.left = rectF2.right;
                                    x59Var.e.f(z, 0.0f);
                                    arrayList2.add(x59Var);
                                }
                            } else {
                                z = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            x59Var.e.f(z, 0.0f);
                            arrayList2.add(x59Var);
                        }
                        z = true;
                        x59Var.e.f(z, 0.0f);
                        arrayList2.add(x59Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                a69Var.invalidate();
                return;
            case 5:
                x59 x59Var2 = (x59) obj;
                z59 z59Var = ((a69) obj2).y;
                byte b4 = x59Var2.a;
                RectF rectF3 = x59Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((b69) z59Var).b;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.Q2(f2, f3, b4);
                return;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) obj;
                RectF rectF5 = ProfileActivity.o7;
                long j = profileActivity2.E2;
                if (j != 0) {
                    TLRPC.User b22 = profileActivity2.getMessagesController().b2(Long.valueOf(j));
                    profileActivity2.getMessagesController().e0(profileActivity2.i1, b22);
                    if (profileActivity2.I2 != null && b22 != null && x51.a(profileActivity2)) {
                        x51.D(profileActivity2, b22, profileActivity2.I2.title).j();
                    }
                    if (profileActivity2.y2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.w4(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (an.S1()) {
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
            case 7:
                qc qcVar = (qc) obj2;
                RectF rectF6 = ProfileActivity.o7;
                qvc qvcVar = new qvc();
                qvcVar.provider = (String) obj;
                ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(qvcVar, new oc((byte) 0), new pc(qcVar, (byte) 4));
                return;
            case 8:
                ProfileActivity profileActivity3 = (ProfileActivity) obj2;
                RectF rectF7 = ProfileActivity.o7;
                profileActivity3.getClass();
                ((hod) ((View) obj)).setChecked(profileActivity3.w2.f());
                return;
            case 9:
                RectF rectF8 = ProfileActivity.o7;
                an.g("https://" + ((ProfileActivity) obj2).getMessagesController().S2 + "/" + yg2.K((TLRPC.Chat) obj, false));
                return;
            case 10:
                RectF rectF9 = ProfileActivity.o7;
                q51.e();
                g31.u(((ProfileActivity) obj2).getParentActivity(), ((TL_fragment.TL_collectibleInfo) obj).url);
                return;
            case 11:
                ProfileActivity profileActivity4 = (ProfileActivity) obj2;
                RectF rectF10 = ProfileActivity.o7;
                sb2 sb2Var = ((wb2) obj).e;
                View A2 = profileActivity4.A2();
                RectF rectF11 = profileActivity4.z6;
                profileActivity4.y6 = ipe.c(sb2Var, A2, rectF11) ? rectF11.left : 0.0f;
                profileActivity4.j2();
                return;
            case 12:
                ProfileActivity profileActivity5 = (ProfileActivity) obj2;
                RectF rectF12 = ProfileActivity.o7;
                profileActivity5.I2 = profileActivity5.getMessagesStorage().Q(profileActivity5.i1);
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
                profileActivity6.presentFragment(new rx1(bundle), true);
                return;
            case 14:
                RectF rectF14 = ProfileActivity.o7;
                ((ProfileActivity) obj2).K2 = ((TLRPC.TL_channels_channelParticipant) ((TLObject) obj)).participant;
                return;
            case 15:
                ProfileActivity profileActivity7 = (ProfileActivity) obj2;
                RectF rectF15 = ProfileActivity.o7;
                if (!((boolean[]) obj)[0] && (g91Var = profileActivity7.M5) != null) {
                    g91Var.run();
                }
                profileActivity7.M5 = null;
                return;
            case 16:
                h79 h79Var = (h79) obj2;
                fv6 fv6Var = (fv6) obj;
                ProfileActivity profileActivity8 = h79Var.T2.c;
                x51.x(profileActivity8.getParentActivity(), profileActivity8.B5, fv6Var.m(), fv6Var.m() == 1 ? ((TLRPC.Dialog) fv6Var.n(0)).id : 0L, ord.u0(ord.oj, h79Var.K0), ord.u0(ord.qj, h79Var.K0)).j();
                return;
            case 17:
                z79 z79Var = (z79) obj2;
                fv6 fv6Var2 = (fv6) obj;
                ProfileActivity profileActivity9 = z79Var.T2;
                x51.x(profileActivity9.getParentActivity(), profileActivity9.B5, fv6Var2.m(), fv6Var2.m() == 1 ? ((TLRPC.Dialog) fv6Var2.n(0)).id : 0L, ord.u0(ord.oj, z79Var.K0), ord.u0(ord.qj, z79Var.K0)).j();
                return;
            case 18:
                ((b99) obj2).e.presentFragment(ProfileActivity.m3(((Long) obj).longValue()));
                return;
            case 19:
                ih1 ih1Var = new ih1(null);
                ih1Var.f = -4;
                ih1Var.e = (krd) obj;
                ((e) obj2).presentFragment(ih1Var);
                return;
            case 20:
                m99 m99Var = (m99) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                m99Var.d.addAll(arrayList4);
                int i5 = m99Var.f;
                kq7.w1(i5).n2 = arrayList4;
                kq7.w1(i5).o2 = m99Var.I;
                if (m99Var.x) {
                    return;
                }
                m99Var.f();
                return;
            case 21:
                m99 m99Var2 = (m99) obj2;
                String str6 = (String) obj;
                ArrayList arrayList5 = m99Var2.d;
                e eVar = m99Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str6.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i6 = 0; i6 < split.length; i6++) {
                    String S0 = qo6.D0().S0(split[i6], true, false);
                    strArr2[i6] = S0;
                    if (S0.equals(split[i6])) {
                        strArr2[i6] = null;
                    }
                }
                int i7 = 0;
                while (true) {
                    l99[] l99VarArr = m99Var2.c;
                    if (i7 >= l99VarArr.length) {
                        String str7 = str6;
                        String[] strArr3 = strArr2;
                        if (m99Var2.I != null) {
                            int size3 = arrayList5.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                xp7 xp7Var = (xp7) arrayList5.get(i8);
                                String str8 = " " + xp7Var.a.toLowerCase();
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
                                                    spannableStringBuilder = new SpannableStringBuilder(xp7Var.a);
                                                }
                                                i = size3;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar.getThemedColor(ord.k6)), indexOf, str9.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                        }
                                        if (spannableStringBuilder != null && i9 == split.length - 1) {
                                            arrayList7.add(xp7Var);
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
                        an.h3(new qs7(m99Var2, str7, arrayList6, arrayList7, arrayList8, (byte) 16));
                        return;
                    }
                    l99 l99Var = l99VarArr[i7];
                    if (l99Var == null) {
                        i2 = i7;
                        str2 = str6;
                        z2 = z3;
                    } else {
                        short s = l99Var.f;
                        z2 = z3;
                        String str10 = l99Var.a;
                        String str11 = " " + str10.toLowerCase();
                        i2 = i7;
                        str2 = str6;
                        SpannableStringBuilder spannableStringBuilder2 = null;
                        int i10 = 0;
                        while (i10 < split.length) {
                            if (split[i10].length() != 0) {
                                String str12 = split[i10];
                                SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                int indexOf2 = str11.indexOf(" " + str12);
                                if (indexOf2 >= 0 || (str5 = strArr2[i10]) == null) {
                                    str5 = str12;
                                } else {
                                    indexOf2 = str11.indexOf(" ".concat(str5));
                                }
                                if (indexOf2 >= 0) {
                                    String str13 = str5;
                                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder3 == null ? new SpannableStringBuilder(str10) : spannableStringBuilder3;
                                    str3 = str11;
                                    str4 = str10;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar.getThemedColor(ord.k6));
                                    int length = str13.length() + indexOf2;
                                    strArr = strArr2;
                                    spannableStringBuilder4.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    spannableStringBuilder2 = spannableStringBuilder4;
                                }
                            } else {
                                str3 = str11;
                                str4 = str10;
                                strArr = strArr2;
                            }
                            if (spannableStringBuilder2 != null && i10 == split.length - 1 && m99.G(m99Var2.f, s)) {
                                if (s == 502) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= 4) {
                                            i11 = -1;
                                        } else if (mfe.h(i11).o()) {
                                            i11++;
                                        }
                                    }
                                    if (i11 < 0) {
                                    }
                                }
                                arrayList6.add(l99Var);
                                arrayList8.add(spannableStringBuilder2);
                            }
                            i10++;
                            strArr2 = strArr;
                            str11 = str3;
                            str10 = str4;
                        }
                    }
                    i7 = i2 + 1;
                    z3 = z2;
                    str6 = str2;
                    strArr2 = strArr2;
                }
                break;
            case 22:
                r99 r99Var = (r99) obj2;
                r99Var.f.add((t99) obj);
                r99Var.a();
                return;
            case 23:
                uya uyaVar = (uya) obj2;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                uyaVar.i(new ee5((Object) uyaVar, (Object) tL_starGiftCollection, (byte) 28), tL_starGiftCollection.title);
                return;
            case 24:
                an.g((String) obj);
                x51.b0(((kb9) obj2).a.a).k(false).j();
                return;
            case 25:
                ((qd9) obj2).A((aha) obj);
                return;
            case 26:
                ff1 ff1Var = (ff1) obj2;
                AtomicReference atomicReference = (AtomicReference) ff1Var.b;
                t3h t3hVar = new t3h();
                t3hVar.a = 256;
                atomicReference.set(new sh0(new knf((Context) obj, t3hVar)));
                ff1Var.a((rub) ff1Var.f);
                return;
            case 27:
                ((vtb) ((ff1) obj2).d).a((bg9) obj);
                return;
            case 28:
                tg9 tg9Var = (tg9) obj2;
                File file = (File) obj;
                int i12 = tg9Var.c;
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
                            mk4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    an.h3(new g49(tg9Var, bitmap, (byte) 29));
                    return;
                }
                break;
            default:
                tg9 tg9Var2 = (tg9) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                tg9Var2.h = true;
                if (tg9Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        tg9Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ g49(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
