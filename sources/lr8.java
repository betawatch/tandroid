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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lr8(dha dhaVar, zj6 zj6Var, int i, byte b) {
        this.a = b;
        this.b = dhaVar;
        this.c = zj6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0141, code lost:
    
        if (r7 != null) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v112, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r11v16, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v9, types: [android.text.SpannableStringBuilder] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        j71 j71Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        String str;
        int i2;
        ?? r11;
        String str2;
        boolean z;
        int i3;
        String[] strArr;
        String str3;
        String str4;
        boolean z2;
        String str5;
        RLottieNative rLottieNative;
        boolean z3;
        byte b2 = 24;
        byte b3 = 3;
        String str6 = null;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                pr8 pr8Var = (pr8) this.b;
                mr8 mr8Var = (mr8) this.c;
                or8 or8Var = pr8Var.y;
                byte b5 = mr8Var.a;
                RectF rectF = mr8Var.d;
                float f = rectF.left;
                float f2 = rectF.top;
                ProfileActivity profileActivity = ((qr8) or8Var).b;
                RectF rectF2 = ProfileActivity.e7;
                profileActivity.w2(f, f2, b5);
                return;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF3 = ProfileActivity.e7;
                long j = profileActivity2.B2;
                if (j != 0) {
                    TLRPC.User Y1 = profileActivity2.getMessagesController().Y1(Long.valueOf(j));
                    profileActivity2.getMessagesController().d0(profileActivity2.f1, Y1);
                    if (profileActivity2.F2 != null && Y1 != null && d41.a(profileActivity2)) {
                        d41.D(profileActivity2, Y1, profileActivity2.F2.title).j();
                    }
                    if (profileActivity2.v2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.c4(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (hm.O1()) {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, Long.valueOf(-profileActivity2.f1));
                } else {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, new Object[0]);
                }
                profileActivity2.getMessagesController().d0(profileActivity2.f1, profileActivity2.getMessagesController().Y1(Long.valueOf(profileActivity2.getUserConfig().e())));
                profileActivity2.J1 = b;
                profileActivity2.finishFragment();
                return;
            case 2:
                nc ncVar = (nc) this.b;
                String str7 = (String) this.c;
                RectF rectF4 = ProfileActivity.e7;
                TL_agent.disconnect disconnectVar = new TL_agent.disconnect();
                disconnectVar.provider = str7;
                ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(disconnectVar, new lc((byte) 0), new mc(ncVar, b3));
                return;
            case 3:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF5 = ProfileActivity.e7;
                profileActivity3.getClass();
                ((tnb) view).setChecked(profileActivity3.t2.f());
                return;
            case 4:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF6 = ProfileActivity.e7;
                hm.g("https://" + profileActivity4.getMessagesController().N2 + "/" + de2.K(chat, false));
                return;
            case 5:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF7 = ProfileActivity.e7;
                v31.e();
                m11.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 6:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                i92 i92Var = (i92) this.c;
                RectF rectF8 = ProfileActivity.e7;
                e92 e92Var = i92Var.e;
                bl3 bl3Var = profileActivity6.q5;
                View C = (bl3Var == null || bl3Var.getFragmentView() == null) ? profileActivity6.r5.C() : profileActivity6.q5.getFragmentView();
                RectF rectF9 = profileActivity6.q6;
                profileActivity6.p6 = amc.c(e92Var, C, rectF9) ? rectF9.left : 0.0f;
                profileActivity6.X1();
                return;
            case 7:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF10 = ProfileActivity.e7;
                profileActivity7.F2 = profileActivity7.getMessagesStorage().P(profileActivity7.f1);
                countDownLatch.countDown();
                return;
            case 8:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                Object[] objArr = (Object[]) this.c;
                RectF rectF11 = ProfileActivity.e7;
                profileActivity8.getNotificationCenter().n(profileActivity8, 4);
                profileActivity8.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity8.presentFragment(new zv1(bundle), true);
                return;
            case 9:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF12 = ProfileActivity.e7;
                profileActivity9.H2 = ((TLRPC.TL_channels_channelParticipant) tLObject).participant;
                return;
            case 10:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                RectF rectF13 = ProfileActivity.e7;
                if (!zArr[0] && (j71Var = profileActivity10.I5) != null) {
                    j71Var.run();
                }
                profileActivity10.I5 = null;
                return;
            case 11:
                ss8 ss8Var = (ss8) this.b;
                zj6 zj6Var = (zj6) this.c;
                ProfileActivity profileActivity11 = ss8Var.U2.c;
                d41.x(profileActivity11.getParentActivity(), profileActivity11.x5, zj6Var.m(), zj6Var.m() == 1 ? ((TLRPC.Dialog) zj6Var.n(0)).id : 0L, brb.v0(brb.wj, ss8Var.J0), brb.v0(brb.yj, ss8Var.J0)).j();
                return;
            case 12:
                jt8 jt8Var = (jt8) this.b;
                zj6 zj6Var2 = (zj6) this.c;
                ProfileActivity profileActivity12 = jt8Var.U2;
                d41.x(profileActivity12.getParentActivity(), profileActivity12.x5, zj6Var2.m(), zj6Var2.m() == 1 ? ((TLRPC.Dialog) zj6Var2.n(0)).id : 0L, brb.v0(brb.wj, jt8Var.J0), brb.v0(brb.yj, jt8Var.J0)).j();
                return;
            case 13:
                ((lu8) this.b).e.presentFragment(ProfileActivity.S2(((Long) this.c).longValue()));
                return;
            case 14:
                e eVar = (e) this.b;
                wqb wqbVar = (wqb) this.c;
                if1 if1Var = new if1(null);
                if1Var.d = wqbVar;
                eVar.presentFragment(if1Var);
                return;
            case 15:
                uu8 uu8Var = (uu8) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                uu8Var.d.addAll(arrayList3);
                int i4 = uu8Var.f;
                ye7.t1(i4).i2 = arrayList3;
                ye7.t1(i4).j2 = uu8Var.F;
                if (uu8Var.x) {
                    return;
                }
                uu8Var.f();
                return;
            case 16:
                uu8 uu8Var2 = (uu8) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList4 = uu8Var2.d;
                e eVar2 = uu8Var2.e;
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                String[] split = str8.split(" ");
                String[] strArr2 = new String[split.length];
                int i5 = 0;
                while (i5 < split.length) {
                    String str9 = str6;
                    String S0 = nd6.D0().S0(split[i5], true, false);
                    strArr2[i5] = S0;
                    if (S0.equals(split[i5])) {
                        strArr2[i5] = str9;
                    }
                    i5++;
                    str6 = str9;
                }
                String str10 = str6;
                int i6 = 0;
                while (true) {
                    tu8[] tu8VarArr = uu8Var2.c;
                    if (i6 >= tu8VarArr.length) {
                        String[] strArr3 = strArr2;
                        if (uu8Var2.F != null) {
                            int size = arrayList4.size();
                            int i7 = 0;
                            while (i7 < size) {
                                le7 le7Var = (le7) arrayList4.get(i7);
                                String str11 = " " + le7Var.a.toLowerCase();
                                String str12 = str10;
                                int i8 = 0;
                                while (true) {
                                    if (i8 < split.length) {
                                        if (split[i8].length() != 0) {
                                            String str13 = split[i8];
                                            arrayList = arrayList4;
                                            int indexOf = str11.indexOf(" " + str13);
                                            if (indexOf >= 0 || (str2 = strArr3[i8]) == null) {
                                                i2 = indexOf;
                                            } else {
                                                str13 = str2;
                                                i2 = str11.indexOf(" ".concat(str2));
                                            }
                                            if (i2 >= 0) {
                                                if (str12 == null) {
                                                    arrayList2 = arrayList5;
                                                    r11 = new SpannableStringBuilder(le7Var.a);
                                                } else {
                                                    arrayList2 = arrayList5;
                                                    r11 = str12;
                                                }
                                                i = size;
                                                r11.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(brb.q6)), i2, str13.length() + i2, 33);
                                                str = r11;
                                            }
                                        } else {
                                            arrayList = arrayList4;
                                            arrayList2 = arrayList5;
                                            i = size;
                                            str = str12;
                                        }
                                        if (str != null && i8 == split.length - 1) {
                                            arrayList6.add(le7Var);
                                            arrayList7.add(str);
                                        }
                                        i8++;
                                        arrayList4 = arrayList;
                                        size = i;
                                        arrayList5 = arrayList2;
                                        str12 = str;
                                    } else {
                                        arrayList = arrayList4;
                                    }
                                }
                                i7++;
                                arrayList4 = arrayList;
                                size = size;
                                arrayList5 = arrayList5;
                            }
                        }
                        hm.c3(new hr7(uu8Var2, str8, arrayList5, arrayList6, arrayList7));
                        return;
                    }
                    tu8 tu8Var = tu8VarArr[i6];
                    if (tu8Var == null) {
                        i3 = i6;
                        strArr = strArr2;
                        z = r11;
                    } else {
                        String str14 = tu8Var.a;
                        z = r11;
                        String str15 = " " + str14.toLowerCase();
                        i3 = i6;
                        ?? r112 = str10;
                        int i9 = 0;
                        while (true) {
                            if (i9 < split.length) {
                                if (split[i9].length() != 0) {
                                    String str16 = split[i9];
                                    strArr = strArr2;
                                    int indexOf2 = str15.indexOf(" " + str16);
                                    if (indexOf2 >= 0 || (str5 = strArr[i9]) == null) {
                                        str5 = str16;
                                    } else {
                                        indexOf2 = str15.indexOf(" ".concat(str5));
                                    }
                                    if (indexOf2 >= 0) {
                                        if (r112 == 0) {
                                            r112 = new SpannableStringBuilder(str14);
                                        }
                                        String str17 = str5;
                                        str3 = str15;
                                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(brb.q6));
                                        int length = str17.length() + indexOf2;
                                        str4 = str14;
                                        r112.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                        z2 = r112;
                                    }
                                } else {
                                    str3 = str15;
                                    strArr = strArr2;
                                    str4 = str14;
                                    z2 = r112;
                                }
                                if (z2 && i9 == split.length - 1) {
                                    if (tu8Var.f == 502) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= 4) {
                                                i10 = -1;
                                            } else if (aec.h(i10).o()) {
                                                i10++;
                                            }
                                        }
                                        if (i10 < 0) {
                                        }
                                    }
                                    arrayList5.add(tu8Var);
                                    arrayList7.add(z2);
                                }
                                i9++;
                                strArr2 = strArr;
                                str14 = str4;
                                str15 = str3;
                                r112 = z2;
                            } else {
                                strArr = strArr2;
                            }
                        }
                    }
                    i6 = i3 + 1;
                    r11 = z;
                    strArr2 = strArr;
                }
                break;
            case 17:
                zu8 zu8Var = (zu8) this.b;
                zu8Var.f.add((bv8) this.c);
                zu8Var.a();
                return;
            case 18:
                xia xiaVar = (xia) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                xiaVar.h(new i45(xiaVar, tL_starGiftCollection, b2), tL_starGiftCollection.title);
                return;
            case 19:
                qw8 qw8Var = (qw8) this.b;
                hm.g((String) this.c);
                d41.b0(qw8Var.a.a).k(false).j();
                return;
            case 20:
                ((ry8) this.b).z((s1a) this.c);
                return;
            case 21:
                d19 d19Var = (d19) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = d19Var.a;
                zze zzeVar = new zze();
                zzeVar.a = 256;
                atomicReference.set(new ag0(new ljd(context, zzeVar)));
                d19Var.a((xdb) d19Var.f);
                return;
            case 22:
                ((ddb) ((d19) this.b).c).a((b19) this.c);
                return;
            case 23:
                t19 t19Var = (t19) this.b;
                File file = (File) this.c;
                int i11 = t19Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                    if (rLottieNative != null) {
                        try {
                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                            Bitmap createBitmap = Bitmap.createBitmap(i11, i11, config);
                            rLottieNative.c(0, createBitmap, true);
                            ?? createBitmap2 = Bitmap.createBitmap(i11, i11, config);
                            Paint paint = new Paint(2);
                            paint.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            new Canvas(createBitmap2).drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                            createBitmap.recycle();
                            createBitmap2.setHasMipMap(true);
                            rLottieNative.d();
                            str6 = createBitmap2;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                fd4.g(th, true);
                                break;
                            } finally {
                                if (rLottieNative != null) {
                                    rLottieNative.d();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    rLottieNative = null;
                }
                hm.c3(new lr8(t19Var, str6, b2));
                return;
            case 24:
                t19 t19Var2 = (t19) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                t19Var2.h = true;
                if (t19Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        t19Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 25:
                y19 y19Var = (y19) this.b;
                pk4 pk4Var = (pk4) this.c;
                if (y19Var.W) {
                    return;
                }
                y19Var.e();
                y19Var.a.d((String) pk4Var.b);
                return;
            case 26:
                pk7 pk7Var = (pk7) this.b;
                pk4 pk4Var2 = (pk4) this.c;
                y19 y19Var2 = (y19) pk7Var.b;
                if (y19Var2.m0 || y19Var2.W || y19Var2.V) {
                    return;
                }
                y19Var2.m0 = true;
                y19Var2.i0 = false;
                y19Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) pk4Var2.c;
                r11 = pointFArr.length >= 3;
                if (r11) {
                    y19Var2.n0 = pointFArr;
                    y19Var2.invalidate();
                }
                hm.d3(new lr8(y19Var2, pk4Var2, (byte) 25), r11 ? 450L : 0L);
                return;
            case 27:
                ((i29) this.b).b0((AnimatorSet) this.c);
                return;
            case 28:
                i29 i29Var = (i29) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                File file2 = new File(hm.D0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        z3 = bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        try {
                            fileOutputStream.close();
                        } catch (Exception e) {
                            e = e;
                            fd4.g(e, true);
                            bitmap2.recycle();
                            if (z3) {
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z3 = false;
                }
                bitmap2.recycle();
                if (z3) {
                    return;
                }
                hm.c3(new d29(i29Var, file2, b4));
                return;
            default:
                i29 i29Var2 = (i29) this.b;
                y19 y19Var3 = (y19) this.c;
                if (y19.d(i29Var2.getParentActivity())) {
                    y19Var3.e();
                    sb sbVar = new sb((byte) 9);
                    b29 b29Var = new b29(i29Var2, b4);
                    fa8 fa8Var = new fa8(10, false, false, null);
                    fa8Var.J = (byte) 1;
                    fa8Var.K = false;
                    fa8Var.F = false;
                    fa8Var.Y = new wn3((Object) sbVar, (Object) i29Var2, (Object) b29Var, (byte) 26);
                    i29Var2.presentFragment(fa8Var);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ lr8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
