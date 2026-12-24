// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.animation.AnimationUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d09(tpa tpaVar, kp6 kp6Var, int i, byte b) {
        this.a = b;
        this.b = tpaVar;
        this.c = kp6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x0341, code lost:
    
        if (r5 != null) goto L153;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ef  */
    /* JADX WARN: Type inference failed for: r0v78, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String[]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        s71 s71Var;
        ArrayList arrayList;
        int i;
        boolean z;
        String str;
        byte b;
        int i2;
        String[] strArr;
        String str2;
        String str3;
        String str4;
        String str5;
        RLottieNative rLottieNative;
        s99 s99Var;
        TLRPC.Message message;
        byte b2 = 28;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r11 = false;
        r11 = false;
        r11 = false;
        boolean z2 = false;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF = ProfileActivity.g7;
                profileActivity.F2 = profileActivity.getMessagesStorage().P(profileActivity.f1);
                countDownLatch.countDown();
                return;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                Object[] objArr = (Object[]) this.c;
                RectF rectF2 = ProfileActivity.g7;
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                profileActivity2.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity2.presentFragment(new zv1(bundle), true);
                return;
            case 2:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF3 = ProfileActivity.g7;
                profileActivity3.H2 = ((TLRPC.TL_channels_channelParticipant) tLObject).participant;
                return;
            case 3:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                RectF rectF4 = ProfileActivity.g7;
                if (!zArr[0] && (s71Var = profileActivity4.E5) != null) {
                    s71Var.run();
                }
                profileActivity4.E5 = null;
                return;
            case 4:
                u09 u09Var = (u09) this.b;
                kp6 kp6Var = (kp6) this.c;
                ProfileActivity profileActivity5 = u09Var.Q2.c;
                j41.x(profileActivity5.getParentActivity(), profileActivity5.t5, kp6Var.m(), kp6Var.m() == 1 ? ((TLRPC.Dialog) kp6Var.n(0)).id : 0L, p0c.u0(p0c.oj, u09Var.H0), p0c.u0(p0c.qj, u09Var.H0)).j();
                return;
            case 5:
                l19 l19Var = (l19) this.b;
                kp6 kp6Var2 = (kp6) this.c;
                ProfileActivity profileActivity6 = l19Var.Q2;
                j41.x(profileActivity6.getParentActivity(), profileActivity6.t5, kp6Var2.m(), kp6Var2.m() == 1 ? ((TLRPC.Dialog) kp6Var2.n(0)).id : 0L, p0c.u0(p0c.oj, l19Var.H0), p0c.u0(p0c.qj, l19Var.H0)).j();
                return;
            case 6:
                ((n29) this.b).e.presentFragment(ProfileActivity.d3(((Long) this.c).longValue()));
                return;
            case 7:
                e eVar = (e) this.b;
                k0c k0cVar = (k0c) this.c;
                sf1 sf1Var = new sf1(null);
                sf1Var.f = -4;
                sf1Var.e = k0cVar;
                eVar.presentFragment(sf1Var);
                return;
            case 8:
                y29 y29Var = (y29) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                y29Var.d.addAll(arrayList2);
                int i3 = y29Var.f;
                pk7.u1(i3).k2 = arrayList2;
                pk7.u1(i3).l2 = y29Var.F;
                if (y29Var.x) {
                    return;
                }
                y29Var.f();
                return;
            case 9:
                y29 y29Var2 = (y29) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList3 = y29Var2.d;
                e eVar2 = y29Var2.e;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                String[] split = str6.split(" ");
                ?? r9 = new String[split.length];
                int i4 = 0;
                while (i4 < split.length) {
                    SQLitePreparedStatement sQLitePreparedStatement2 = sQLitePreparedStatement;
                    String S0 = wi6.D0().S0(split[i4], true, false);
                    r9[i4] = S0;
                    if (S0.equals(split[i4])) {
                        r9[i4] = sQLitePreparedStatement2;
                    }
                    i4++;
                    sQLitePreparedStatement = sQLitePreparedStatement2;
                }
                SQLitePreparedStatement sQLitePreparedStatement3 = sQLitePreparedStatement;
                int i5 = 0;
                String[] strArr2 = r9;
                while (true) {
                    x29[] x29VarArr = y29Var2.c;
                    if (i5 >= x29VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str7 = str6;
                        if (y29Var2.F != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                ck7 ck7Var = (ck7) arrayList3.get(i6);
                                String str8 = " " + ck7Var.a.toLowerCase();
                                ?? r11 = sQLitePreparedStatement3;
                                int i7 = 0;
                                while (true) {
                                    if (i7 < split.length) {
                                        if (split[i7].length() != 0) {
                                            String str9 = split[i7];
                                            int indexOf = str8.indexOf(" " + str9);
                                            arrayList = arrayList3;
                                            if (indexOf < 0 && (str = strArr3[i7]) != null) {
                                                indexOf = str8.indexOf(" ".concat(str));
                                                str9 = str;
                                            }
                                            if (indexOf >= 0) {
                                                if (r11 == 0) {
                                                    r11 = new SpannableStringBuilder(ck7Var.a);
                                                }
                                                i = size;
                                                r11.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(p0c.k6)), indexOf, str9.length() + indexOf, 33);
                                                z = r11;
                                            }
                                        } else {
                                            arrayList = arrayList3;
                                            i = size;
                                            z = r11;
                                        }
                                        if (z && i7 == split.length - 1) {
                                            arrayList5.add(ck7Var);
                                            arrayList6.add(z);
                                        }
                                        i7++;
                                        arrayList3 = arrayList;
                                        size = i;
                                        r11 = z;
                                    } else {
                                        arrayList = arrayList3;
                                    }
                                }
                                i6++;
                                arrayList3 = arrayList;
                                size = size;
                            }
                        }
                        bm.g3(new ht7((Object) y29Var2, (Object) str7, (Object) arrayList4, (Object) arrayList5, (Object) arrayList6, (byte) 15));
                        return;
                    }
                    x29 x29Var = x29VarArr[i5];
                    if (x29Var == null) {
                        i2 = i5;
                        strArr = strArr2;
                        b = b3;
                    } else {
                        short s = x29Var.f;
                        b = b3;
                        String str10 = x29Var.a;
                        String str11 = " " + str10.toLowerCase();
                        i2 = i5;
                        strArr = strArr2;
                        SQLitePreparedStatement sQLitePreparedStatement4 = sQLitePreparedStatement3;
                        int i8 = 0;
                        while (i8 < split.length) {
                            if (split[i8].length() != 0) {
                                String str12 = split[i8];
                                SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement4;
                                int indexOf2 = str11.indexOf(" " + str12);
                                if (indexOf2 >= 0 || (str5 = strArr[i8]) == null) {
                                    str5 = str12;
                                } else {
                                    indexOf2 = str11.indexOf(" ".concat(str5));
                                }
                                if (indexOf2 >= 0) {
                                    str2 = str11;
                                    ?? spannableStringBuilder = sQLitePreparedStatement5 == null ? new SpannableStringBuilder(str10) : sQLitePreparedStatement5;
                                    String str13 = str5;
                                    str3 = str10;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(p0c.k6));
                                    int length = str13.length() + indexOf2;
                                    str4 = str6;
                                    spannableStringBuilder.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    sQLitePreparedStatement4 = spannableStringBuilder;
                                }
                            } else {
                                str2 = str11;
                                str3 = str10;
                                str4 = str6;
                            }
                            if (sQLitePreparedStatement4 != null && i8 == split.length - 1 && y29.G(y29Var2.f, s)) {
                                if (s == 502) {
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= 4) {
                                            i9 = -1;
                                        } else if (znc.h(i9).o()) {
                                            i9++;
                                        }
                                    }
                                    if (i9 < 0) {
                                    }
                                }
                                arrayList4.add(x29Var);
                                arrayList6.add(sQLitePreparedStatement4);
                            }
                            i8++;
                            str11 = str2;
                            str6 = str4;
                            str10 = str3;
                        }
                    }
                    i5 = i2 + 1;
                    b3 = b;
                    strArr2 = strArr;
                    str6 = str6;
                }
                break;
            case 10:
                d39 d39Var = (d39) this.b;
                d39Var.f.add((f39) this.c);
                d39Var.a();
                return;
            case 11:
                mra mraVar = (mra) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                mraVar.i(new w85(mraVar, tL_starGiftCollection, b2), tL_starGiftCollection.title);
                return;
            case 12:
                x49 x49Var = (x49) this.b;
                bm.g((String) this.c);
                j41.b0(x49Var.a.a).k(false).j();
                return;
            case 13:
                ((e79) this.b).B((v9a) this.c);
                return;
            case 14:
                rd1 rd1Var = (rd1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) rd1Var.b;
                bbf bbfVar = new bbf();
                bbfVar.a = 256;
                atomicReference.set(new jg0(new pud(context, bbfVar)));
                rd1Var.a((cnb) rd1Var.f);
                return;
            case 15:
                ((hmb) ((rd1) this.b).d).a((o99) this.c);
                return;
            case 16:
                fa9 fa9Var = (fa9) this.b;
                File file = (File) this.c;
                int i10 = fa9Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                    if (rLottieNative != null) {
                        try {
                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                            Bitmap createBitmap = Bitmap.createBitmap(i10, i10, config);
                            rLottieNative.c(0, createBitmap, true);
                            ?? createBitmap2 = Bitmap.createBitmap(i10, i10, config);
                            Paint paint = new Paint(2);
                            paint.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            new Canvas(createBitmap2).drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                            createBitmap.recycle();
                            createBitmap2.setHasMipMap(true);
                            rLottieNative.d();
                            sQLitePreparedStatement = createBitmap2;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                zf4.g(th, true);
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
                bm.g3(new d09(fa9Var, sQLitePreparedStatement, (byte) 17));
                return;
            case 17:
                fa9 fa9Var2 = (fa9) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                fa9Var2.h = true;
                if (fa9Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        fa9Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 18:
                ka9 ka9Var = (ka9) this.b;
                fn4 fn4Var = (fn4) this.c;
                if (ka9Var.W) {
                    return;
                }
                ka9Var.e();
                ka9Var.a.r((String) fn4Var.b);
                return;
            case 19:
                ke7 ke7Var = (ke7) this.b;
                fn4 fn4Var2 = (fn4) this.c;
                ka9 ka9Var2 = (ka9) ke7Var.b;
                if (ka9Var2.m0 || ka9Var2.W || ka9Var2.V) {
                    return;
                }
                ka9Var2.m0 = true;
                ka9Var2.i0 = false;
                ka9Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) fn4Var2.c;
                r11 = pointFArr.length >= 3 ? (byte) 1 : (byte) 0;
                if (r11 != 0) {
                    ka9Var2.n0 = pointFArr;
                    ka9Var2.invalidate();
                }
                bm.h3(new d09(ka9Var2, fn4Var2, (byte) 18), r11 != 0 ? 450L : 0L);
                return;
            case 20:
                ((sa9) this.b).b0((AnimatorSet) this.c);
                return;
            case 21:
                sa9 sa9Var = (sa9) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                File file2 = new File(bm.F0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        z2 = bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                bitmap2.recycle();
                if (z2) {
                    bm.g3(new d09(sa9Var, file2, (byte) 23));
                    return;
                }
                return;
            case 22:
                final sa9 sa9Var2 = (sa9) this.b;
                ka9 ka9Var3 = (ka9) this.c;
                if (ka9.d(sa9Var2.getParentActivity())) {
                    ka9Var3.e();
                    vb vbVar = new vb((byte) 9);
                    cqc cqcVar = new cqc() { // from class: na9
                        @Override // cqc
                        public final void a(Object obj) {
                            byte b4 = r2;
                            sa9 sa9Var3 = sa9Var2;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (sa9Var3.getParentActivity() != null) {
                                        s11.u(sa9Var3.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    hb9 hb9Var = sa9Var3.d;
                                    if (hb9Var != null && !sa9Var3.isFinished) {
                                        hb9Var.d1(R.drawable.msg_download, wi6.M0(2131746063, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ei8 ei8Var = new ei8(10, false, false, null);
                    ei8Var.J = (byte) 1;
                    ei8Var.K = false;
                    ei8Var.F = false;
                    ei8Var.Y = new ue3(vbVar, sa9Var2, cqcVar, b2);
                    sa9Var2.presentFragment(ei8Var);
                    return;
                }
                return;
            case 23:
                final sa9 sa9Var3 = (sa9) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = sa9Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.b0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new cqc() { // from class: na9
                        @Override // cqc
                        public final void a(Object obj) {
                            byte b4 = b3;
                            sa9 sa9Var32 = sa9Var3;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (sa9Var32.getParentActivity() != null) {
                                        s11.u(sa9Var32.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    hb9 hb9Var = sa9Var32.d;
                                    if (hb9Var != null && !sa9Var32.isFinished) {
                                        hb9Var.d1(R.drawable.msg_download, wi6.M0(2131746063, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 24:
                hb9 hb9Var = (hb9) this.b;
                s99 s99Var2 = (s99) this.c;
                t99 t99Var = hb9Var.t0;
                if (t99Var.q == 2 && t99Var.o < 1.0f) {
                    t99Var.m = s99Var2;
                    hb9Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                hb9Var.r2 = hb9.j(hb9Var.p2, 0.03f, 0.005f);
                hb9Var.p2 = currentAnimationTimeMillis;
                s99 s99Var3 = t99Var.m;
                if (s99Var3 == null) {
                    t99Var.m = s99Var2;
                    t99Var.n = null;
                    t99Var.o = 1.0f;
                    return;
                }
                int i11 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (t99Var.o < 1.0f && (s99Var = t99Var.n) != null) {
                    s99Var3 = s99Var;
                }
                t99Var.n = s99Var3;
                t99Var.m = s99Var2;
                t99Var.o = 0.0f;
                t99Var.q = i11;
                t99Var.p = System.currentTimeMillis();
                boolean[] zArr2 = t99Var.s;
                if (zArr2 != null) {
                    int length2 = zArr2.length;
                    int i12 = t99Var.n.e;
                    if (length2 >= i12 * i12) {
                        Arrays.fill(zArr2, false);
                        t99Var.G = i11 == 1;
                        return;
                    }
                }
                int i13 = t99Var.n.e;
                t99Var.s = new boolean[i13 * i13];
                t99Var.G = i11 == 1;
                return;
            case 25:
                ((cqc) this.b).a((s99) this.c);
                return;
            case 26:
                en7 en7Var = (en7) this.b;
                ac9 ac9Var = (ac9) this.c;
                try {
                    try {
                        sQLitePreparedStatement = en7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, ac9Var.a);
                        sQLitePreparedStatement.bindString(2, ac9Var.b);
                        sQLitePreparedStatement.bindInteger(3, ac9Var.c);
                        sQLitePreparedStatement.bindInteger(4, ac9Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th3) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th3;
                    }
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 27:
                bc9 bc9Var = (bc9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList7 = bc9Var.b;
                int i14 = bc9Var.a;
                if (tLObject2 instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject2;
                    pk7.u1(i14).m4(tL_messages_quickReplies.users, false);
                    pk7.u1(i14).f4(tL_messages_quickReplies.chats, false);
                    en7.a0(i14).q1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList8 = new ArrayList();
                    for (int i15 = 0; i15 < tL_messages_quickReplies.quick_replies.size(); i15++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i15);
                        ac9 ac9Var2 = new ac9();
                        ac9Var2.a = tL_quickReply.shortcut_id;
                        ac9Var2.b = tL_quickReply.shortcut;
                        ac9Var2.f = tL_quickReply.count;
                        ac9Var2.d = tL_quickReply.top_message;
                        ac9Var2.c = i15;
                        int i16 = 0;
                        while (true) {
                            if (i16 < tL_messages_quickReplies.messages.size()) {
                                message = tL_messages_quickReplies.messages.get(i16);
                                if (message.id != tL_quickReply.top_message) {
                                    i16++;
                                }
                            } else {
                                message = null;
                            }
                        }
                        if (message != null) {
                            fc7 fc7Var = new fc7(i14, message, false, true);
                            ac9Var2.e = fc7Var;
                            fc7Var.s0(false);
                            ac9Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList8.add(ac9Var2);
                    }
                    sQLitePreparedStatement = arrayList8;
                }
                bc9Var.e = false;
                if (sQLitePreparedStatement != null) {
                    arrayList7.clear();
                    arrayList7.addAll(sQLitePreparedStatement);
                }
                bc9Var.f = true;
                bc9Var.l();
                xw7.f(i14).k(xw7.H1, new Object[0]);
                return;
            case 28:
                bc9 bc9Var2 = (bc9) this.b;
                en7 en7Var2 = (en7) this.c;
                ArrayList arrayList9 = bc9Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = en7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                            ac9 ac9Var3 = (ac9) arrayList9.get(i17);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindInteger(1, ac9Var3.a);
                            sQLitePreparedStatement.bindString(2, ac9Var3.b);
                            sQLitePreparedStatement.bindInteger(3, ac9Var3.c);
                            sQLitePreparedStatement.bindInteger(4, ac9Var3.f);
                            sQLitePreparedStatement.step();
                        }
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        zf4.g(e3, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } catch (Throwable th4) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th4;
                }
            default:
                jc9 jc9Var = (jc9) this.b;
                jc9Var.b.add((String) this.c);
                jc9Var.invalidate();
                return;
        }
    }

    public /* synthetic */ d09(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
