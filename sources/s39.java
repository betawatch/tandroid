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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s39(bwa bwaVar, dv6 dv6Var, int i, byte b) {
        this.a = b;
        this.b = bwaVar;
        this.c = dv6Var;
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
        f91 f91Var;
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
                ((v39) this.b).getMessagesController().A5(null, ((Long) this.c).longValue());
                return;
            case 1:
                b59 b59Var = (b59) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = b59Var.a;
                int i3 = b59Var.s;
                int size = arrayList2.size();
                b59Var.s = size;
                if (i3 != size && b59Var.T != null) {
                    b59Var.g();
                }
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    y49 y49Var = (y49) arrayList3.get(i4);
                    if (y49Var.o && !y49Var.p) {
                        arrayList2.add(y49Var);
                    } else if (b59.i(y49Var.a, arrayList2) == null) {
                        b59 b59Var2 = y49Var.y;
                        float f = b59Var2.O;
                        RectF rectF = y49Var.c;
                        RectF rectF2 = y49Var.f;
                        un6 un6Var = y49Var.r;
                        if (un6Var != null) {
                            un6Var.a();
                            z = false;
                            y49Var.t = false;
                            y49Var.s = false;
                        } else {
                            z = false;
                        }
                        y49Var.o = true;
                        boolean z4 = rectF.left - 1.0f <= f ? true : z;
                        boolean z5 = rectF.right + 1.0f >= ((float) b59Var2.getMeasuredWidth()) - f;
                        if (z4 && z5) {
                            z5 = false;
                            z4 = false;
                        }
                        y49Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z4) {
                            rectF2.right = rectF2.left;
                        } else if (z5) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = y49Var.a;
                            if (b2 == 3 || b2 == 2) {
                                z2 = true;
                                if (b59Var2.I == 1) {
                                    rectF2.left = rectF2.right;
                                    y49Var.e.f(z2, 0.0f);
                                    arrayList2.add(y49Var);
                                }
                            } else {
                                z2 = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            y49Var.e.f(z2, 0.0f);
                            arrayList2.add(y49Var);
                        }
                        z2 = true;
                        y49Var.e.f(z2, 0.0f);
                        arrayList2.add(y49Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                b59Var.invalidate();
                return;
            case 2:
                b59 b59Var3 = (b59) this.b;
                y49 y49Var2 = (y49) this.c;
                a59 a59Var = b59Var3.y;
                byte b3 = y49Var2.a;
                RectF rectF3 = y49Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((c59) a59Var).b;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.Q2(f2, f3, b3);
                return;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.o7;
                long j = profileActivity2.E2;
                if (j != 0) {
                    TLRPC.User b22 = profileActivity2.getMessagesController().b2(Long.valueOf(j));
                    profileActivity2.getMessagesController().e0(profileActivity2.i1, b22);
                    if (profileActivity2.I2 != null && b22 != null && w51.a(profileActivity2)) {
                        w51.D(profileActivity2, b22, profileActivity2.I2.title).j();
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
            case 4:
                qc qcVar = (qc) this.b;
                String str6 = (String) this.c;
                RectF rectF6 = ProfileActivity.o7;
                iuc iucVar = new iuc();
                iucVar.provider = str6;
                ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(iucVar, new oc((byte) 0), new pc(qcVar, (byte) 4));
                return;
            case 5:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.o7;
                profileActivity3.getClass();
                ((ymd) view).setChecked(profileActivity3.w2.f());
                return;
            case 6:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF8 = ProfileActivity.o7;
                an.g("https://" + profileActivity4.getMessagesController().S2 + "/" + xg2.K(chat, false));
                return;
            case 7:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF9 = ProfileActivity.o7;
                p51.e();
                f31.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 8:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                vb2 vb2Var = (vb2) this.c;
                RectF rectF10 = ProfileActivity.o7;
                rb2 rb2Var = vb2Var.e;
                View A2 = profileActivity6.A2();
                RectF rectF11 = profileActivity6.z6;
                profileActivity6.y6 = tne.c(rb2Var, A2, rectF11) ? rectF11.left : 0.0f;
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
                profileActivity8.presentFragment(new qx1(bundle), true);
                return;
            case 11:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF14 = ProfileActivity.o7;
                profileActivity9.K2 = ((TLRPC.TL_channels_channelParticipant) tLObject).participant;
                return;
            case 12:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                RectF rectF15 = ProfileActivity.o7;
                if (!zArr[0] && (f91Var = profileActivity10.M5) != null) {
                    f91Var.run();
                }
                profileActivity10.M5 = null;
                return;
            case 13:
                i69 i69Var = (i69) this.b;
                dv6 dv6Var = (dv6) this.c;
                ProfileActivity profileActivity11 = i69Var.T2.c;
                w51.x(profileActivity11.getParentActivity(), profileActivity11.B5, dv6Var.m(), dv6Var.m() == 1 ? ((TLRPC.Dialog) dv6Var.n(0)).id : 0L, fqd.u0(fqd.oj, i69Var.K0), fqd.u0(fqd.qj, i69Var.K0)).j();
                return;
            case 14:
                a79 a79Var = (a79) this.b;
                dv6 dv6Var2 = (dv6) this.c;
                ProfileActivity profileActivity12 = a79Var.T2;
                w51.x(profileActivity12.getParentActivity(), profileActivity12.B5, dv6Var2.m(), dv6Var2.m() == 1 ? ((TLRPC.Dialog) dv6Var2.n(0)).id : 0L, fqd.u0(fqd.oj, a79Var.K0), fqd.u0(fqd.qj, a79Var.K0)).j();
                return;
            case 15:
                ((c89) this.b).e.presentFragment(ProfileActivity.m3(((Long) this.c).longValue()));
                return;
            case 16:
                e eVar = (e) this.b;
                bqd bqdVar = (bqd) this.c;
                hh1 hh1Var = new hh1(null);
                hh1Var.f = -4;
                hh1Var.e = bqdVar;
                eVar.presentFragment(hh1Var);
                return;
            case 17:
                n89 n89Var = (n89) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                n89Var.d.addAll(arrayList4);
                int i5 = n89Var.f;
                wp7.w1(i5).n2 = arrayList4;
                wp7.w1(i5).o2 = n89Var.I;
                if (n89Var.x) {
                    return;
                }
                n89Var.f();
                return;
            case 18:
                n89 n89Var2 = (n89) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList5 = n89Var2.d;
                e eVar2 = n89Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str7.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i6 = 0; i6 < split.length; i6++) {
                    String S0 = oo6.D0().S0(split[i6], true, false);
                    strArr2[i6] = S0;
                    if (S0.equals(split[i6])) {
                        strArr2[i6] = null;
                    }
                }
                int i7 = 0;
                while (true) {
                    m89[] m89VarArr = n89Var2.c;
                    if (i7 >= m89VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str8 = str7;
                        if (n89Var2.I != null) {
                            int size3 = arrayList5.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                jp7 jp7Var = (jp7) arrayList5.get(i8);
                                String str9 = " " + jp7Var.a.toLowerCase();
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
                                                    spannableStringBuilder = new SpannableStringBuilder(jp7Var.a);
                                                }
                                                i = size3;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(fqd.k6)), indexOf, str10.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                        }
                                        if (spannableStringBuilder != null && i9 == split.length - 1) {
                                            arrayList7.add(jp7Var);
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
                        an.h3(new cs7(n89Var2, str8, arrayList6, arrayList7, arrayList8, (byte) 16));
                        return;
                    }
                    m89 m89Var = m89VarArr[i7];
                    if (m89Var == null) {
                        i2 = i7;
                        strArr = strArr2;
                        z3 = r10;
                    } else {
                        short s = m89Var.f;
                        z3 = r10;
                        String str11 = m89Var.a;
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
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(fqd.k6));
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
                            if (spannableStringBuilder2 != null && i10 == split.length - 1 && n89.G(n89Var2.f, s)) {
                                if (s == 502) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= 4) {
                                            i11 = -1;
                                        } else if (aee.h(i11).o()) {
                                            i11++;
                                        }
                                    }
                                    if (i11 < 0) {
                                    }
                                }
                                arrayList6.add(m89Var);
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
                s89 s89Var = (s89) this.b;
                s89Var.f.add((u89) this.c);
                s89Var.a();
                return;
            case 20:
                vxa vxaVar = (vxa) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                vxaVar.i(new de5((Object) vxaVar, (Object) tL_starGiftCollection, (byte) 28), tL_starGiftCollection.title);
                return;
            case 21:
                la9 la9Var = (la9) this.b;
                an.g((String) this.c);
                w51.b0(la9Var.a.a).k(false).j();
                return;
            case 22:
                ((qc9) this.b).A((bga) this.c);
                return;
            case 23:
                ef1 ef1Var = (ef1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) ef1Var.b;
                e2h e2hVar = new e2h();
                e2hVar.a = 256;
                atomicReference.set(new sh0(new vlf(context, e2hVar)));
                ef1Var.a((stb) ef1Var.f);
                return;
            case 24:
                ((wsb) ((ef1) this.b).d).a((bf9) this.c);
                return;
            case 25:
                tf9 tf9Var = (tf9) this.b;
                File file = (File) this.c;
                int i12 = tf9Var.c;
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
                            lk4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    an.h3(new s39(tf9Var, bitmap, (byte) 26));
                    return;
                }
                break;
            case 26:
                tf9 tf9Var2 = (tf9) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                tf9Var2.h = true;
                if (tf9Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        tf9Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
            case 27:
                yf9 yf9Var = (yf9) this.b;
                si4 si4Var = (si4) this.c;
                if (yf9Var.c0) {
                    return;
                }
                yf9Var.e();
                yf9Var.a.c((String) si4Var.b);
                return;
            case 28:
                mj7 mj7Var = (mj7) this.b;
                si4 si4Var2 = (si4) this.c;
                yf9 yf9Var2 = (yf9) mj7Var.b;
                if (yf9Var2.p0 || yf9Var2.c0 || yf9Var2.b0) {
                    return;
                }
                yf9Var2.p0 = true;
                yf9Var2.l0 = false;
                yf9Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) si4Var2.c;
                r10 = pointFArr.length >= 3;
                if (r10) {
                    yf9Var2.q0 = pointFArr;
                    yf9Var2.invalidate();
                }
                an.i3(new s39(yf9Var2, si4Var2, (byte) 27), r10 ? 450L : 0L);
                return;
            default:
                ((ig9) this.b).j0((AnimatorSet) this.c);
                return;
        }
    }

    public /* synthetic */ s39(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
