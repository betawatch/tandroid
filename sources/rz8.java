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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rz8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x043a, code lost:
    
        if (r4 != null) goto L202;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02e7  */
    /* JADX WARN: Type inference failed for: r0v48, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String[]] */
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
        a79 a79Var;
        TLRPC.Message message;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        final byte b = 1;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                ((d09) this.b).f.presentFragment(ProfileActivity.a3(((Long) this.c).longValue()));
                return;
            case 1:
                e eVar = (e) this.b;
                iwb iwbVar = (iwb) this.c;
                tf1 tf1Var = new tf1(null);
                tf1Var.d = iwbVar;
                eVar.presentFragment(tf1Var);
                return;
            case 2:
                o09 o09Var = (o09) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                o09Var.d.addAll(arrayList2);
                int i3 = o09Var.f;
                xi7.s1(i3).k2 = arrayList2;
                xi7.s1(i3).l2 = o09Var.F;
                if (o09Var.x) {
                    return;
                }
                o09Var.f();
                return;
            case 3:
                o09 o09Var2 = (o09) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList3 = o09Var2.d;
                e eVar2 = o09Var2.e;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                String[] split = str6.split(" ");
                ?? r8 = new String[split.length];
                int i4 = 0;
                while (i4 < split.length) {
                    SQLitePreparedStatement sQLitePreparedStatement3 = sQLitePreparedStatement2;
                    String S0 = kh6.D0().S0(split[i4], true, false);
                    r8[i4] = S0;
                    if (S0.equals(split[i4])) {
                        r8[i4] = sQLitePreparedStatement3;
                    }
                    i4++;
                    sQLitePreparedStatement2 = sQLitePreparedStatement3;
                }
                SQLitePreparedStatement sQLitePreparedStatement4 = sQLitePreparedStatement2;
                int i5 = 0;
                String[] strArr2 = r8;
                while (true) {
                    n09[] n09VarArr = o09Var2.c;
                    byte b2 = b;
                    if (i5 >= n09VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str7 = str6;
                        if (o09Var2.F != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                ki7 ki7Var = (ki7) arrayList3.get(i6);
                                String str8 = " " + ki7Var.a.toLowerCase();
                                ?? r11 = sQLitePreparedStatement4;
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
                                                    r11 = new SpannableStringBuilder(ki7Var.a);
                                                }
                                                i = size;
                                                r11.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(nwb.q6)), indexOf, str9.length() + indexOf, 33);
                                                z = r11;
                                            }
                                        } else {
                                            arrayList = arrayList3;
                                            i = size;
                                            z = r11;
                                        }
                                        if (z && i7 == split.length - 1) {
                                            arrayList5.add(ki7Var);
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
                        bm.f3(new ww7(o09Var2, str7, arrayList4, arrayList5, arrayList6));
                        return;
                    }
                    n09 n09Var = n09VarArr[i5];
                    if (n09Var == null) {
                        i2 = i5;
                    } else {
                        short s = n09Var.f;
                        String str10 = n09Var.a;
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
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(nwb.q6));
                                    int length = str13.length() + indexOf2;
                                    str4 = str6;
                                    spannableStringBuilder.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    sQLitePreparedStatement = spannableStringBuilder;
                                } else {
                                    i5 = i2 + 1;
                                    b = b2;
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
                            if (sQLitePreparedStatement != null && i8 == split.length - 1 && o09.G(o09Var2.f, s)) {
                                if (s == 502) {
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= 4) {
                                            i9 = -1;
                                        } else if (njc.h(i9).o()) {
                                            i9++;
                                        }
                                    }
                                    if (i9 < 0) {
                                    }
                                }
                                arrayList4.add(n09Var);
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
                    b = b2;
                    strArr2 = strArr;
                    str6 = str6;
                }
                break;
            case 4:
                u09 u09Var = (u09) this.b;
                u09Var.f.add((w09) this.c);
                u09Var.a();
                return;
            case 5:
                goa goaVar = (goa) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                goaVar.i(new u75(goaVar, tL_starGiftCollection, (byte) 25), tL_starGiftCollection.title);
                return;
            case 6:
                k29 k29Var = (k29) this.b;
                bm.g((String) this.c);
                m41.b0(k29Var.a.a).k(false).j();
                return;
            case 7:
                ((n49) this.b).z((w6a) this.c);
                return;
            case 8:
                rd1 rd1Var = (rd1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) rd1Var.b;
                v5f v5fVar = new v5f();
                v5fVar.a = 256;
                atomicReference.set(new ig0(new ipd(context, v5fVar)));
                rd1Var.a((ljb) rd1Var.f);
                return;
            case 9:
                ((rib) ((rd1) this.b).d).a((w69) this.c);
                return;
            case 10:
                n79 n79Var = (n79) this.b;
                File file = (File) this.c;
                int i10 = n79Var.c;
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
                                mf4.g(th, true);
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
                bm.f3(new rz8(n79Var, sQLitePreparedStatement2, (byte) 11));
                return;
            case 11:
                n79 n79Var2 = (n79) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                n79Var2.h = true;
                if (n79Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        n79Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 12:
                s79 s79Var = (s79) this.b;
                kt4 kt4Var = (kt4) this.c;
                if (s79Var.W) {
                    return;
                }
                s79Var.e();
                s79Var.a.n((String) kt4Var.b);
                return;
            case 13:
                va7 va7Var = (va7) this.b;
                kt4 kt4Var2 = (kt4) this.c;
                s79 s79Var2 = (s79) va7Var.b;
                if (s79Var2.m0 || s79Var2.W || s79Var2.V) {
                    return;
                }
                s79Var2.m0 = true;
                s79Var2.i0 = false;
                s79Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) kt4Var2.c;
                boolean z3 = pointFArr.length >= 3;
                if (z3) {
                    s79Var2.n0 = pointFArr;
                    s79Var2.invalidate();
                }
                bm.g3(new rz8(s79Var2, kt4Var2, (byte) 12), z3 ? 450L : 0L);
                return;
            case 14:
                ((a89) this.b).b0((AnimatorSet) this.c);
                return;
            case 15:
                a89 a89Var = (a89) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                File file2 = new File(bm.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        z2 = bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                bitmap2.recycle();
                if (z2) {
                    bm.f3(new rz8(a89Var, file2, (byte) 17));
                    return;
                }
                return;
            case 16:
                final a89 a89Var2 = (a89) this.b;
                s79 s79Var3 = (s79) this.c;
                if (s79.d(a89Var2.getParentActivity())) {
                    s79Var3.e();
                    vb vbVar = new vb((byte) 9);
                    final byte b3 = z2 ? (byte) 1 : (byte) 0;
                    glc glcVar = new glc() { // from class: v79
                        @Override // glc
                        public final void a(Object obj) {
                            byte b4 = b3;
                            a89 a89Var3 = a89Var2;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (a89Var3.getParentActivity() != null) {
                                        v11.u(a89Var3.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    o89 o89Var = a89Var3.d;
                                    if (o89Var != null && !a89Var3.isFinished) {
                                        o89Var.d1(R.drawable.msg_download, kh6.M0(2131746137, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    qf8 qf8Var = new qf8(10, false, false, null);
                    qf8Var.J = (byte) 1;
                    qf8Var.K = false;
                    qf8Var.F = false;
                    qf8Var.Y = new xo3((Object) vbVar, (Object) a89Var2, (Object) glcVar, (byte) 26);
                    a89Var2.presentFragment(qf8Var);
                    return;
                }
                return;
            case 17:
                final a89 a89Var3 = (a89) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = a89Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.g0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new glc() { // from class: v79
                        @Override // glc
                        public final void a(Object obj) {
                            byte b4 = b;
                            a89 a89Var32 = a89Var3;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (a89Var32.getParentActivity() != null) {
                                        v11.u(a89Var32.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    o89 o89Var = a89Var32.d;
                                    if (o89Var != null && !a89Var32.isFinished) {
                                        o89Var.d1(R.drawable.msg_download, kh6.M0(2131746137, null), null);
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
                o89 o89Var = (o89) this.b;
                a79 a79Var2 = (a79) this.c;
                b79 b79Var = o89Var.t0;
                if (b79Var.q == 2 && b79Var.o < 1.0f) {
                    b79Var.m = a79Var2;
                    o89Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                o89Var.r2 = o89.j(o89Var.p2, 0.03f, 0.005f);
                o89Var.p2 = currentAnimationTimeMillis;
                a79 a79Var3 = b79Var.m;
                if (a79Var3 == null) {
                    b79Var.m = a79Var2;
                    b79Var.n = null;
                    b79Var.o = 1.0f;
                    return;
                }
                int i11 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (b79Var.o < 1.0f && (a79Var = b79Var.n) != null) {
                    a79Var3 = a79Var;
                }
                b79Var.n = a79Var3;
                b79Var.m = a79Var2;
                b79Var.o = 0.0f;
                b79Var.q = i11;
                b79Var.p = System.currentTimeMillis();
                boolean[] zArr = b79Var.s;
                if (zArr != null) {
                    int length2 = zArr.length;
                    int i12 = b79Var.n.e;
                    if (length2 >= i12 * i12) {
                        Arrays.fill(zArr, false);
                        b79Var.G = i11 == 1;
                        return;
                    }
                }
                int i13 = b79Var.n.e;
                b79Var.s = new boolean[i13 * i13];
                b79Var.G = i11 == 1;
                return;
            case 19:
                ((glc) this.b).a((a79) this.c);
                return;
            case 20:
                ml7 ml7Var = (ml7) this.b;
                h99 h99Var = (h99) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = ml7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, h99Var.a);
                        sQLitePreparedStatement2.bindString(2, h99Var.b);
                        sQLitePreparedStatement2.bindInteger(3, h99Var.c);
                        sQLitePreparedStatement2.bindInteger(4, h99Var.f);
                        sQLitePreparedStatement2.step();
                    } catch (Exception e2) {
                        mf4.g(e2, true);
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
                i99 i99Var = (i99) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList7 = i99Var.b;
                int i14 = i99Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    xi7.s1(i14).k4(tL_messages_quickReplies.users, false);
                    xi7.s1(i14).d4(tL_messages_quickReplies.chats, false);
                    ml7.a0(i14).o1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList8 = new ArrayList();
                    for (int i15 = 0; i15 < tL_messages_quickReplies.quick_replies.size(); i15++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i15);
                        h99 h99Var2 = new h99();
                        h99Var2.a = tL_quickReply.shortcut_id;
                        h99Var2.b = tL_quickReply.shortcut;
                        h99Var2.f = tL_quickReply.count;
                        h99Var2.d = tL_quickReply.top_message;
                        h99Var2.c = i15;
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
                            pa7 pa7Var = new pa7(i14, message, false, true);
                            h99Var2.e = pa7Var;
                            pa7Var.r0(false);
                            h99Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList8.add(h99Var2);
                    }
                    sQLitePreparedStatement2 = arrayList8;
                }
                i99Var.e = false;
                if (sQLitePreparedStatement2 != null) {
                    arrayList7.clear();
                    arrayList7.addAll(sQLitePreparedStatement2);
                }
                i99Var.f = true;
                i99Var.l();
                dv7.f(i14).k(dv7.H1, new Object[0]);
                return;
            case 22:
                i99 i99Var2 = (i99) this.b;
                ml7 ml7Var2 = (ml7) this.c;
                ArrayList arrayList9 = i99Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = ml7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                            h99 h99Var3 = (h99) arrayList9.get(i17);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, h99Var3.a);
                            sQLitePreparedStatement2.bindString(2, h99Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, h99Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, h99Var3.f);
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
                    mf4.g(e3, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 23:
                q99 q99Var = (q99) this.b;
                q99Var.b.add((String) this.c);
                q99Var.invalidate();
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
                ib9 ib9Var = (ib9) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = ib9Var.r;
                ib9Var.n.addAll(arrayList10);
                int size2 = arrayList10.size();
                int i18 = 0;
                while (i18 < size2) {
                    Object obj = arrayList10.get(i18);
                    i18++;
                    hb9 hb9Var = (hb9) obj;
                    int i19 = 0;
                    while (true) {
                        if (i19 < arrayList11.size()) {
                            TLObject tLObject2 = ((hb9) arrayList11.get(i19)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = hb9Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i19++;
                            } else if (hb9Var.c > 0) {
                                ((hb9) arrayList11.get(i19)).c = hb9Var.c;
                            }
                        } else {
                            arrayList11.add(hb9Var);
                        }
                    }
                }
                vv2 vv2Var = ib9Var.x;
                if (vv2Var != null) {
                    vv2Var.accept(arrayList10);
                }
                ib9Var.a();
                return;
            case 26:
                cd9 cd9Var = (cd9) this.b;
                zc9 zc9Var = (zc9) this.c;
                cd9Var.getClass();
                ((cq5) cd9Var.w).c(zc9Var.a, true, 0.0f, 0.0f);
                zc9Var.X.c(false);
                cd9Var.P = null;
                cd9Var.Q = false;
                cd9Var.R = null;
                return;
            case 27:
                si9 si9Var = (si9) this.b;
                Runnable runnable = (Runnable) this.c;
                qi9 qi9Var = si9Var.d;
                if (qi9Var == null || !qi9Var.f) {
                    return;
                }
                qi9Var.a();
                runnable.run();
                return;
            case 28:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                sj9 sj9Var = (sj9) viewArr[0];
                sj9Var.b = null;
                sj9Var.c = tL_reportResultChooseOption;
                sj9Var.d = null;
                sj9Var.f.h3.O(false);
                return;
            default:
                View[] viewArr2 = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                sj9 sj9Var2 = (sj9) viewArr2[0];
                sj9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                sj9Var2.c = null;
                sj9Var2.d = null;
                sj9Var2.f.h3.O(false);
                return;
        }
    }
}
