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
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.AnimationUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iz8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x043b, code lost:
    
        if (r4 != null) goto L202;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02e9  */
    /* JADX WARN: Type inference failed for: r0v48, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v4, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String[]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        int i;
        boolean z;
        String str;
        int i2;
        String str2;
        String[] strArr;
        String str3;
        String str4;
        SQLitePreparedStatement sQLitePreparedStatement;
        String str5;
        RLottieNative rLottieNative;
        q69 q69Var;
        TLRPC.Message message;
        byte b = 26;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        final byte b2 = 1;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                ((uz8) this.b).f.presentFragment(ProfileActivity.b3(((Long) this.c).longValue()));
                return;
            case 1:
                e eVar = (e) this.b;
                ewb ewbVar = (ewb) this.c;
                rf1 rf1Var = new rf1(null);
                rf1Var.f = -4;
                rf1Var.e = ewbVar;
                eVar.presentFragment(rf1Var);
                return;
            case 2:
                e09 e09Var = (e09) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                e09Var.d.addAll(arrayList2);
                int i3 = e09Var.f;
                li7.s1(i3).k2 = arrayList2;
                li7.s1(i3).l2 = e09Var.F;
                if (e09Var.x) {
                    return;
                }
                e09Var.f();
                return;
            case 3:
                e09 e09Var2 = (e09) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList3 = e09Var2.d;
                e eVar2 = e09Var2.e;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                String[] split = str6.split(" ");
                ?? r9 = new String[split.length];
                int i4 = 0;
                while (i4 < split.length) {
                    SQLitePreparedStatement sQLitePreparedStatement3 = sQLitePreparedStatement2;
                    String S0 = jh6.D0().S0(split[i4], true, false);
                    r9[i4] = S0;
                    if (S0.equals(split[i4])) {
                        r9[i4] = sQLitePreparedStatement3;
                    }
                    i4++;
                    sQLitePreparedStatement2 = sQLitePreparedStatement3;
                }
                SQLitePreparedStatement sQLitePreparedStatement4 = sQLitePreparedStatement2;
                int i5 = 0;
                String[] strArr2 = r9;
                while (true) {
                    d09[] d09VarArr = e09Var2.c;
                    byte b3 = b2;
                    if (i5 >= d09VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str7 = str6;
                        if (e09Var2.F != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                xh7 xh7Var = (xh7) arrayList3.get(i6);
                                String str8 = " " + xh7Var.a.toLowerCase();
                                ?? r12 = sQLitePreparedStatement4;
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
                                                if (r12 == 0) {
                                                    r12 = new SpannableStringBuilder(xh7Var.a);
                                                }
                                                i = size;
                                                r12.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(jwb.q6)), indexOf, str9.length() + indexOf, 33);
                                                z = r12;
                                            }
                                        } else {
                                            arrayList = arrayList3;
                                            i = size;
                                            z = r12;
                                        }
                                        if (z && i7 == split.length - 1) {
                                            arrayList5.add(xh7Var);
                                            arrayList6.add(z);
                                        }
                                        i7++;
                                        arrayList3 = arrayList;
                                        size = i;
                                        r12 = z;
                                    } else {
                                        arrayList = arrayList3;
                                    }
                                }
                                i6++;
                                arrayList3 = arrayList;
                                size = size;
                            }
                        }
                        am.f3(new w78((Object) e09Var2, (Object) str7, (Object) arrayList4, (Object) arrayList5, (Object) arrayList6, (byte) 13));
                        return;
                    }
                    d09 d09Var = d09VarArr[i5];
                    if (d09Var == null) {
                        i2 = i5;
                    } else {
                        short s = d09Var.f;
                        String str10 = d09Var.a;
                        String str11 = " " + str10.toLowerCase();
                        i2 = i5;
                        SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement4;
                        int i8 = 0;
                        strArr2 = strArr2;
                        while (i8 < split.length) {
                            if (split[i8].length() != 0) {
                                String str12 = split[i8];
                                strArr = strArr2;
                                int indexOf2 = str11.indexOf(" " + str12);
                                if (indexOf2 >= 0 || (str5 = strArr[i8]) == null) {
                                    str5 = str12;
                                } else {
                                    indexOf2 = str11.indexOf(" ".concat(str5));
                                }
                                if (indexOf2 >= 0) {
                                    String str13 = str5;
                                    ?? spannableStringBuilder = sQLitePreparedStatement5 == null ? new SpannableStringBuilder(str10) : sQLitePreparedStatement5;
                                    str2 = str11;
                                    str3 = str10;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(jwb.q6));
                                    int length = str13.length() + indexOf2;
                                    str4 = str6;
                                    spannableStringBuilder.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    sQLitePreparedStatement = spannableStringBuilder;
                                } else {
                                    i5 = i2 + 1;
                                    b2 = b3;
                                    strArr2 = strArr;
                                    str6 = str6;
                                }
                            } else {
                                str2 = str11;
                                strArr = strArr2;
                                str3 = str10;
                                str4 = str6;
                                sQLitePreparedStatement = sQLitePreparedStatement5;
                            }
                            if (sQLitePreparedStatement != null && i8 == split.length - 1 && e09.G(e09Var2.f, s)) {
                                if (s == 502) {
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= 4) {
                                            i9 = -1;
                                        } else if (djc.h(i9).o()) {
                                            i9++;
                                        }
                                    }
                                    if (i9 < 0) {
                                    }
                                }
                                arrayList4.add(d09Var);
                                arrayList6.add(sQLitePreparedStatement);
                            }
                            i8++;
                            sQLitePreparedStatement5 = sQLitePreparedStatement;
                            strArr2 = strArr;
                            str6 = str4;
                            str11 = str2;
                            str10 = str3;
                        }
                    }
                    strArr = strArr2;
                    i5 = i2 + 1;
                    b2 = b3;
                    strArr2 = strArr;
                    str6 = str6;
                }
                break;
            case 4:
                k09 k09Var = (k09) this.b;
                k09Var.f.add((m09) this.c);
                k09Var.a();
                return;
            case 5:
                aoa aoaVar = (aoa) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                aoaVar.i(new t75(aoaVar, tL_starGiftCollection, b), tL_starGiftCollection.title);
                return;
            case 6:
                z19 z19Var = (z19) this.b;
                am.g((String) this.c);
                m41.b0(z19Var.a.a).k(false).j();
                return;
            case 7:
                ((c49) this.b).z((q6a) this.c);
                return;
            case 8:
                rd1 rd1Var = (rd1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) rd1Var.b;
                m5f m5fVar = new m5f();
                m5fVar.a = 256;
                atomicReference.set(new ig0(new bpd(context, m5fVar)));
                rd1Var.a((gjb) rd1Var.f);
                return;
            case 9:
                ((kib) ((rd1) this.b).d).a((m69) this.c);
                return;
            case 10:
                d79 d79Var = (d79) this.b;
                File file = (File) this.c;
                int i10 = d79Var.c;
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
                            sQLitePreparedStatement2 = createBitmap2;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                lf4.g(th, true);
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
                am.f3(new iz8(d79Var, sQLitePreparedStatement2, (byte) 11));
                return;
            case 11:
                d79 d79Var2 = (d79) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                d79Var2.h = true;
                if (d79Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        d79Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 12:
                i79 i79Var = (i79) this.b;
                it4 it4Var = (it4) this.c;
                if (i79Var.W) {
                    return;
                }
                i79Var.e();
                i79Var.a.c((String) it4Var.b);
                return;
            case 13:
                ic7 ic7Var = (ic7) this.b;
                it4 it4Var2 = (it4) this.c;
                i79 i79Var2 = (i79) ic7Var.b;
                if (i79Var2.m0 || i79Var2.W || i79Var2.V) {
                    return;
                }
                i79Var2.m0 = true;
                i79Var2.i0 = false;
                i79Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) it4Var2.c;
                boolean z3 = pointFArr.length >= 3;
                if (z3) {
                    i79Var2.n0 = pointFArr;
                    i79Var2.invalidate();
                }
                am.g3(new iz8(i79Var2, it4Var2, (byte) 12), z3 ? 450L : 0L);
                return;
            case 14:
                ((r79) this.b).c0((AnimatorSet) this.c);
                return;
            case 15:
                r79 r79Var = (r79) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                File file2 = new File(am.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        z2 = bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                bitmap2.recycle();
                if (z2) {
                    am.f3(new iz8(r79Var, file2, (byte) 17));
                    return;
                }
                return;
            case 16:
                final r79 r79Var2 = (r79) this.b;
                i79 i79Var3 = (i79) this.c;
                if (i79.d(r79Var2.getParentActivity())) {
                    i79Var3.e();
                    ub ubVar = new ub((byte) 9);
                    final byte b4 = z2 ? (byte) 1 : (byte) 0;
                    xkc xkcVar = new xkc() { // from class: l79
                        @Override // xkc
                        public final void a(Object obj) {
                            byte b5 = b4;
                            r79 r79Var3 = r79Var2;
                            switch (b5) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (r79Var3.getParentActivity() != null) {
                                        v11.u(r79Var3.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    f89 f89Var = r79Var3.d;
                                    if (f89Var != null && !r79Var3.isFinished) {
                                        f89Var.d1(R.drawable.msg_download, jh6.M0(2131746129, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    hf8 hf8Var = new hf8(10, false, false, null);
                    hf8Var.J = (byte) 1;
                    hf8Var.K = false;
                    hf8Var.F = false;
                    hf8Var.Y = new wo3(ubVar, r79Var2, xkcVar, b);
                    r79Var2.presentFragment(hf8Var);
                    return;
                }
                return;
            case 17:
                final r79 r79Var3 = (r79) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = r79Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.c0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new xkc() { // from class: l79
                        @Override // xkc
                        public final void a(Object obj) {
                            byte b5 = b2;
                            r79 r79Var32 = r79Var3;
                            switch (b5) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (r79Var32.getParentActivity() != null) {
                                        v11.u(r79Var32.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    f89 f89Var = r79Var32.d;
                                    if (f89Var != null && !r79Var32.isFinished) {
                                        f89Var.d1(R.drawable.msg_download, jh6.M0(2131746129, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 18:
                f89 f89Var = (f89) this.b;
                q69 q69Var2 = (q69) this.c;
                r69 r69Var = f89Var.t0;
                if (r69Var.q == 2 && r69Var.o < 1.0f) {
                    r69Var.m = q69Var2;
                    f89Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                f89Var.r2 = f89.j(f89Var.p2, 0.03f, 0.005f);
                f89Var.p2 = currentAnimationTimeMillis;
                q69 q69Var3 = r69Var.m;
                if (q69Var3 == null) {
                    r69Var.m = q69Var2;
                    r69Var.n = null;
                    r69Var.o = 1.0f;
                    return;
                }
                int i11 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (r69Var.o < 1.0f && (q69Var = r69Var.n) != null) {
                    q69Var3 = q69Var;
                }
                r69Var.n = q69Var3;
                r69Var.m = q69Var2;
                r69Var.o = 0.0f;
                r69Var.q = i11;
                r69Var.p = System.currentTimeMillis();
                boolean[] zArr = r69Var.s;
                if (zArr != null) {
                    int length2 = zArr.length;
                    int i12 = r69Var.n.e;
                    if (length2 >= i12 * i12) {
                        Arrays.fill(zArr, false);
                        r69Var.G = i11 == 1;
                        return;
                    }
                }
                int i13 = r69Var.n.e;
                r69Var.s = new boolean[i13 * i13];
                r69Var.G = i11 == 1;
                return;
            case 19:
                ((xkc) this.b).a((q69) this.c);
                return;
            case 20:
                zk7 zk7Var = (zk7) this.b;
                y89 y89Var = (y89) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = zk7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, y89Var.a);
                        sQLitePreparedStatement2.bindString(2, y89Var.b);
                        sQLitePreparedStatement2.bindInteger(3, y89Var.c);
                        sQLitePreparedStatement2.bindInteger(4, y89Var.f);
                        sQLitePreparedStatement2.step();
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Throwable th3) {
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th3;
                }
            case 21:
                z89 z89Var = (z89) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList7 = z89Var.b;
                int i14 = z89Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    li7.s1(i14).k4(tL_messages_quickReplies.users, false);
                    li7.s1(i14).d4(tL_messages_quickReplies.chats, false);
                    zk7.a0(i14).o1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList8 = new ArrayList();
                    for (int i15 = 0; i15 < tL_messages_quickReplies.quick_replies.size(); i15++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i15);
                        y89 y89Var2 = new y89();
                        y89Var2.a = tL_quickReply.shortcut_id;
                        y89Var2.b = tL_quickReply.shortcut;
                        y89Var2.f = tL_quickReply.count;
                        y89Var2.d = tL_quickReply.top_message;
                        y89Var2.c = i15;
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
                            ca7 ca7Var = new ca7(i14, message, false, true);
                            y89Var2.e = ca7Var;
                            ca7Var.r0(false);
                            y89Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList8.add(y89Var2);
                    }
                    sQLitePreparedStatement2 = arrayList8;
                }
                z89Var.e = false;
                if (sQLitePreparedStatement2 != null) {
                    arrayList7.clear();
                    arrayList7.addAll(sQLitePreparedStatement2);
                }
                z89Var.f = true;
                z89Var.l();
                ru7.f(i14).k(ru7.H1, new Object[0]);
                return;
            case 22:
                z89 z89Var2 = (z89) this.b;
                zk7 zk7Var2 = (zk7) this.c;
                ArrayList arrayList9 = z89Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = zk7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                            y89 y89Var3 = (y89) arrayList9.get(i17);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, y89Var3.a);
                            sQLitePreparedStatement2.bindString(2, y89Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, y89Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, y89Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Throwable th4) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th4;
                    }
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 23:
                h99 h99Var = (h99) this.b;
                h99Var.b.add((String) this.c);
                h99Var.invalidate();
                return;
            case 24:
                RLottieNative rLottieNative2 = (RLottieNative) this.b;
                RLottieNative rLottieNative3 = (RLottieNative) this.c;
                if (rLottieNative2 != null) {
                    rLottieNative2.d();
                }
                if (rLottieNative3 != null) {
                    rLottieNative3.d();
                    return;
                }
                return;
            case 25:
                za9 za9Var = (za9) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = za9Var.r;
                za9Var.n.addAll(arrayList10);
                int size2 = arrayList10.size();
                int i18 = 0;
                while (i18 < size2) {
                    Object obj = arrayList10.get(i18);
                    i18++;
                    ya9 ya9Var = (ya9) obj;
                    int i19 = 0;
                    while (true) {
                        if (i19 < arrayList11.size()) {
                            TLObject tLObject2 = ((ya9) arrayList11.get(i19)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = ya9Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i19++;
                            } else if (ya9Var.c > 0) {
                                ((ya9) arrayList11.get(i19)).c = ya9Var.c;
                            }
                        } else {
                            arrayList11.add(ya9Var);
                        }
                    }
                }
                tv2 tv2Var = za9Var.x;
                if (tv2Var != null) {
                    tv2Var.accept(arrayList10);
                }
                za9Var.a();
                return;
            case 26:
                tc9 tc9Var = (tc9) this.b;
                qc9 qc9Var = (qc9) this.c;
                tc9Var.getClass();
                ((bq5) tc9Var.w).c(qc9Var.a, true, 0.0f, 0.0f);
                qc9Var.X.c(false);
                tc9Var.P = null;
                tc9Var.Q = false;
                tc9Var.R = null;
                return;
            case 27:
                ji9 ji9Var = (ji9) this.b;
                Runnable runnable = (Runnable) this.c;
                hi9 hi9Var = ji9Var.d;
                if (hi9Var == null || !hi9Var.f) {
                    return;
                }
                hi9Var.a();
                runnable.run();
                return;
            case 28:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                jj9 jj9Var = (jj9) viewArr[0];
                jj9Var.b = null;
                jj9Var.c = tL_reportResultChooseOption;
                jj9Var.d = null;
                jj9Var.f.h3.O(false);
                return;
            default:
                View[] viewArr2 = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                jj9 jj9Var2 = (jj9) viewArr2[0];
                jj9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                jj9Var2.c = null;
                jj9Var2.d = null;
                jj9Var2.f.h3.O(false);
                return;
        }
    }
}
