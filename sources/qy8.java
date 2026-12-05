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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qy8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:239:0x047f, code lost:
    
        if (r4 != null) goto L208;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x032e  */
    /* JADX WARN: Type inference failed for: r0v133 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r0v55, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        boolean z;
        String str;
        String str2;
        int i2;
        String str3;
        String[] strArr;
        String str4;
        SQLitePreparedStatement sQLitePreparedStatement;
        String str5;
        String str6;
        RLottieNative rLottieNative;
        k59 k59Var;
        TLRPC.Message message;
        byte b = 9;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        final byte b2 = 1;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                xy8 xy8Var = (xy8) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList2 = xy8Var.d;
                e eVar = xy8Var.e;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                String[] split = str7.split(" ");
                ?? r10 = new String[split.length];
                int i3 = 0;
                while (i3 < split.length) {
                    SQLitePreparedStatement sQLitePreparedStatement3 = sQLitePreparedStatement2;
                    String S0 = ag6.D0().S0(split[i3], true, false);
                    r10[i3] = S0;
                    if (S0.equals(split[i3])) {
                        r10[i3] = sQLitePreparedStatement3;
                    }
                    i3++;
                    sQLitePreparedStatement2 = sQLitePreparedStatement3;
                }
                SQLitePreparedStatement sQLitePreparedStatement4 = sQLitePreparedStatement2;
                int i4 = 0;
                String[] strArr2 = r10;
                while (true) {
                    wy8[] wy8VarArr = xy8Var.c;
                    byte b3 = b2;
                    if (i4 >= wy8VarArr.length) {
                        String str8 = str7;
                        String[] strArr3 = strArr2;
                        if (xy8Var.F != null) {
                            int size = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size) {
                                xg7 xg7Var = (xg7) arrayList2.get(i5);
                                String str9 = " " + xg7Var.a.toLowerCase();
                                ?? r12 = sQLitePreparedStatement4;
                                int i6 = 0;
                                while (true) {
                                    if (i6 < split.length) {
                                        if (split[i6].length() != 0) {
                                            String str10 = split[i6];
                                            int indexOf = str9.indexOf(" " + str10);
                                            i = size;
                                            if (indexOf < 0 && (str = strArr3[i6]) != null) {
                                                indexOf = str9.indexOf(" ".concat(str));
                                                str10 = str;
                                            }
                                            if (indexOf >= 0) {
                                                if (r12 == 0) {
                                                    r12 = new SpannableStringBuilder(xg7Var.a);
                                                }
                                                arrayList = arrayList2;
                                                r12.setSpan(new ForegroundColorSpan(eVar.getThemedColor(lvb.q6)), indexOf, str10.length() + indexOf, 33);
                                                z = r12;
                                            }
                                        } else {
                                            i = size;
                                            arrayList = arrayList2;
                                            z = r12;
                                        }
                                        if (z && i6 == split.length - 1) {
                                            arrayList4.add(xg7Var);
                                            arrayList5.add(z);
                                        }
                                        i6++;
                                        size = i;
                                        arrayList2 = arrayList;
                                        r12 = z;
                                    } else {
                                        i = size;
                                    }
                                }
                                i5++;
                                size = i;
                                arrayList2 = arrayList2;
                            }
                        }
                        pl.e3(new kv7(xy8Var, str8, arrayList3, arrayList4, arrayList5));
                        return;
                    }
                    wy8 wy8Var = wy8VarArr[i4];
                    if (wy8Var == null) {
                        str2 = str7;
                    } else {
                        short s = wy8Var.f;
                        String str11 = wy8Var.a;
                        String str12 = " " + str11.toLowerCase();
                        str2 = str7;
                        SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement4;
                        int i7 = 0;
                        strArr2 = strArr2;
                        while (i7 < split.length) {
                            if (split[i7].length() != 0) {
                                String str13 = split[i7];
                                i2 = i4;
                                int indexOf2 = str12.indexOf(" " + str13);
                                if (indexOf2 >= 0 || (str6 = strArr2[i7]) == null) {
                                    str5 = str13;
                                } else {
                                    indexOf2 = str12.indexOf(" ".concat(str6));
                                    str5 = str6;
                                }
                                if (indexOf2 >= 0) {
                                    String str14 = str5;
                                    ?? spannableStringBuilder = sQLitePreparedStatement5 == null ? new SpannableStringBuilder(str11) : sQLitePreparedStatement5;
                                    str3 = str12;
                                    strArr = strArr2;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar.getThemedColor(lvb.q6));
                                    int length = str14.length() + indexOf2;
                                    str4 = str11;
                                    spannableStringBuilder.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    sQLitePreparedStatement = spannableStringBuilder;
                                } else {
                                    i4 = i2 + 1;
                                    b2 = b3;
                                    str7 = str2;
                                    strArr2 = strArr2;
                                }
                            } else {
                                i2 = i4;
                                str3 = str12;
                                strArr = strArr2;
                                str4 = str11;
                                sQLitePreparedStatement = sQLitePreparedStatement5;
                            }
                            if (sQLitePreparedStatement != null && i7 == split.length - 1 && xy8.G(xy8Var.f, s)) {
                                if (s == 502) {
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 >= 4) {
                                            i8 = -1;
                                        } else if (nic.h(i8).o()) {
                                            i8++;
                                        }
                                    }
                                    if (i8 < 0) {
                                    }
                                }
                                arrayList3.add(wy8Var);
                                arrayList5.add(sQLitePreparedStatement);
                            }
                            i7++;
                            sQLitePreparedStatement5 = sQLitePreparedStatement;
                            i4 = i2;
                            str11 = str4;
                            str12 = str3;
                            strArr2 = strArr;
                        }
                    }
                    i2 = i4;
                    i4 = i2 + 1;
                    b2 = b3;
                    str7 = str2;
                    strArr2 = strArr2;
                }
                break;
            case 1:
                cz8 cz8Var = (cz8) this.b;
                cz8Var.f.add((ez8) this.c);
                cz8Var.a();
                return;
            case 2:
                ana anaVar = (ana) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                anaVar.i(new d75(anaVar, tL_starGiftCollection, (byte) 24), tL_starGiftCollection.title);
                return;
            case 3:
                s09 s09Var = (s09) this.b;
                pl.g((String) this.c);
                c41.b0(s09Var.a.a).k(false).j();
                return;
            case 4:
                ((t29) this.b).z((s5a) this.c);
                return;
            case 5:
                hd1 hd1Var = (hd1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) hd1Var.b;
                x4f x4fVar = new x4f();
                x4fVar.a = 256;
                atomicReference.set(new yf0(new kod(context, x4fVar)));
                hd1Var.a((gib) hd1Var.f);
                return;
            case 6:
                ((lhb) ((hd1) this.b).d).a((g59) this.c);
                return;
            case 7:
                x59 x59Var = (x59) this.b;
                File file = (File) this.c;
                int i9 = x59Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                    if (rLottieNative != null) {
                        try {
                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                            Bitmap createBitmap = Bitmap.createBitmap(i9, i9, config);
                            rLottieNative.c(0, createBitmap, true);
                            ?? createBitmap2 = Bitmap.createBitmap(i9, i9, config);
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
                                ef4.g(th, true);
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
                pl.e3(new qy8(x59Var, sQLitePreparedStatement2, (byte) 8));
                return;
            case 8:
                x59 x59Var2 = (x59) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                x59Var2.h = true;
                if (x59Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        x59Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 9:
                d69 d69Var = (d69) this.b;
                nm4 nm4Var = (nm4) this.c;
                if (d69Var.W) {
                    return;
                }
                d69Var.e();
                d69Var.a.z((String) nm4Var.b);
                return;
            case 10:
                k97 k97Var = (k97) this.b;
                nm4 nm4Var2 = (nm4) this.c;
                d69 d69Var2 = (d69) k97Var.b;
                if (d69Var2.m0 || d69Var2.W || d69Var2.V) {
                    return;
                }
                d69Var2.m0 = true;
                d69Var2.i0 = false;
                d69Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) nm4Var2.c;
                boolean z3 = pointFArr.length >= 3;
                if (z3) {
                    d69Var2.n0 = pointFArr;
                    d69Var2.invalidate();
                }
                pl.f3(new qy8(d69Var2, nm4Var2, b), z3 ? 450L : 0L);
                return;
            case 11:
                ((l69) this.b).b0((AnimatorSet) this.c);
                return;
            case 12:
                l69 l69Var = (l69) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                File file2 = new File(pl.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        z2 = bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                bitmap2.recycle();
                if (z2) {
                    pl.e3(new qy8(l69Var, file2, (byte) 14));
                    return;
                }
                return;
            case 13:
                final l69 l69Var2 = (l69) this.b;
                d69 d69Var3 = (d69) this.c;
                if (d69.d(l69Var2.getParentActivity())) {
                    d69Var3.e();
                    sb sbVar = new sb(b);
                    final byte b4 = z2 ? (byte) 1 : (byte) 0;
                    fkc fkcVar = new fkc() { // from class: g69
                        @Override // fkc
                        public final void a(Object obj) {
                            byte b5 = b4;
                            l69 l69Var3 = l69Var2;
                            switch (b5) {
                                case 0:
                                    String str15 = (String) obj;
                                    if (l69Var3.getParentActivity() != null) {
                                        l11.u(l69Var3.getParentActivity(), str15);
                                        break;
                                    }
                                    break;
                                default:
                                    z69 z69Var = l69Var3.d;
                                    if (z69Var != null && !l69Var3.isFinished) {
                                        z69Var.d1(R.drawable.msg_download, ag6.M0(2131746145, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ee8 ee8Var = new ee8(10, false, false, null);
                    ee8Var.J = (byte) 1;
                    ee8Var.K = false;
                    ee8Var.F = false;
                    ee8Var.Y = new oo3((Object) sbVar, (Object) l69Var2, (Object) fkcVar, (byte) 26);
                    l69Var2.presentFragment(ee8Var);
                    return;
                }
                return;
            case 14:
                final l69 l69Var3 = (l69) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = l69Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.g0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new fkc() { // from class: g69
                        @Override // fkc
                        public final void a(Object obj) {
                            byte b5 = b2;
                            l69 l69Var32 = l69Var3;
                            switch (b5) {
                                case 0:
                                    String str15 = (String) obj;
                                    if (l69Var32.getParentActivity() != null) {
                                        l11.u(l69Var32.getParentActivity(), str15);
                                        break;
                                    }
                                    break;
                                default:
                                    z69 z69Var = l69Var32.d;
                                    if (z69Var != null && !l69Var32.isFinished) {
                                        z69Var.d1(R.drawable.msg_download, ag6.M0(2131746145, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 15:
                z69 z69Var = (z69) this.b;
                k59 k59Var2 = (k59) this.c;
                l59 l59Var = z69Var.t0;
                if (l59Var.q == 2 && l59Var.o < 1.0f) {
                    l59Var.m = k59Var2;
                    z69Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                z69Var.r2 = z69.j(z69Var.p2, 0.03f, 0.005f);
                z69Var.p2 = currentAnimationTimeMillis;
                k59 k59Var3 = l59Var.m;
                if (k59Var3 == null) {
                    l59Var.m = k59Var2;
                    l59Var.n = null;
                    l59Var.o = 1.0f;
                    return;
                }
                int i10 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (l59Var.o < 1.0f && (k59Var = l59Var.n) != null) {
                    k59Var3 = k59Var;
                }
                l59Var.n = k59Var3;
                l59Var.m = k59Var2;
                l59Var.o = 0.0f;
                l59Var.q = i10;
                l59Var.p = System.currentTimeMillis();
                boolean[] zArr = l59Var.s;
                if (zArr != null) {
                    int length2 = zArr.length;
                    int i11 = l59Var.n.e;
                    if (length2 >= i11 * i11) {
                        Arrays.fill(zArr, false);
                        l59Var.G = i10 == 1;
                        return;
                    }
                }
                int i12 = l59Var.n.e;
                l59Var.s = new boolean[i12 * i12];
                l59Var.G = i10 == 1;
                return;
            case 16:
                ((fkc) this.b).a((k59) this.c);
                return;
            case 17:
                ak7 ak7Var = (ak7) this.b;
                t79 t79Var = (t79) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = ak7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, t79Var.a);
                        sQLitePreparedStatement2.bindString(2, t79Var.b);
                        sQLitePreparedStatement2.bindInteger(3, t79Var.c);
                        sQLitePreparedStatement2.bindInteger(4, t79Var.f);
                        sQLitePreparedStatement2.step();
                    } catch (Throwable th3) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th3;
                    }
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 18:
                u79 u79Var = (u79) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = u79Var.b;
                int i13 = u79Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    kh7.s1(i13).k4(tL_messages_quickReplies.users, false);
                    kh7.s1(i13).d4(tL_messages_quickReplies.chats, false);
                    ak7.a0(i13).o1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList7 = new ArrayList();
                    for (int i14 = 0; i14 < tL_messages_quickReplies.quick_replies.size(); i14++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i14);
                        t79 t79Var2 = new t79();
                        t79Var2.a = tL_quickReply.shortcut_id;
                        t79Var2.b = tL_quickReply.shortcut;
                        t79Var2.f = tL_quickReply.count;
                        t79Var2.d = tL_quickReply.top_message;
                        t79Var2.c = i14;
                        int i15 = 0;
                        while (true) {
                            if (i15 < tL_messages_quickReplies.messages.size()) {
                                message = tL_messages_quickReplies.messages.get(i15);
                                if (message.id != tL_quickReply.top_message) {
                                    i15++;
                                }
                            } else {
                                message = null;
                            }
                        }
                        if (message != null) {
                            e97 e97Var = new e97(i13, message, false, true);
                            t79Var2.e = e97Var;
                            e97Var.r0(false);
                            t79Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList7.add(t79Var2);
                    }
                    sQLitePreparedStatement2 = arrayList7;
                }
                u79Var.e = false;
                if (sQLitePreparedStatement2 != null) {
                    arrayList6.clear();
                    arrayList6.addAll(sQLitePreparedStatement2);
                }
                u79Var.f = true;
                u79Var.l();
                rt7.f(i13).k(rt7.H1, new Object[0]);
                return;
            case 19:
                u79 u79Var2 = (u79) this.b;
                ak7 ak7Var2 = (ak7) this.c;
                ArrayList arrayList8 = u79Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = ak7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i16 = 0; i16 < arrayList8.size(); i16++) {
                            t79 t79Var3 = (t79) arrayList8.get(i16);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, t79Var3.a);
                            sQLitePreparedStatement2.bindString(2, t79Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, t79Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, t79Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        ef4.g(e3, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Throwable th4) {
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th4;
                }
            case 20:
                c89 c89Var = (c89) this.b;
                c89Var.b.add((String) this.c);
                c89Var.invalidate();
                return;
            case 21:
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
            case 22:
                u99 u99Var = (u99) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = u99Var.r;
                u99Var.n.addAll(arrayList9);
                int size2 = arrayList9.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj = arrayList9.get(i17);
                    i17++;
                    t99 t99Var = (t99) obj;
                    int i18 = 0;
                    while (true) {
                        if (i18 < arrayList10.size()) {
                            TLObject tLObject2 = ((t99) arrayList10.get(i18)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = t99Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i18++;
                            } else if (t99Var.c > 0) {
                                ((t99) arrayList10.get(i18)).c = t99Var.c;
                            }
                        } else {
                            arrayList10.add(t99Var);
                        }
                    }
                }
                lv2 lv2Var = u99Var.x;
                if (lv2Var != null) {
                    lv2Var.accept(arrayList9);
                }
                u99Var.a();
                return;
            case 23:
                ob9 ob9Var = (ob9) this.b;
                lb9 lb9Var = (lb9) this.c;
                ob9Var.getClass();
                ((so5) ob9Var.w).c(lb9Var.a, true, 0.0f, 0.0f);
                lb9Var.X.c(false);
                ob9Var.P = null;
                ob9Var.Q = false;
                ob9Var.R = null;
                return;
            case 24:
                eh9 eh9Var = (eh9) this.b;
                Runnable runnable = (Runnable) this.c;
                ch9 ch9Var = eh9Var.d;
                if (ch9Var == null || !ch9Var.f) {
                    return;
                }
                ch9Var.a();
                runnable.run();
                return;
            case 25:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                ci9 ci9Var = (ci9) viewArr[0];
                ci9Var.b = null;
                ci9Var.c = tL_reportResultChooseOption;
                ci9Var.d = null;
                ci9Var.f.g3.O(false);
                return;
            case 26:
                View[] viewArr2 = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                ci9 ci9Var2 = (ci9) viewArr2[0];
                ci9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                ci9Var2.c = null;
                ci9Var2.d = null;
                ci9Var2.f.g3.O(false);
                return;
            case 27:
                ((ci9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 28:
                Runnable runnable2 = (Runnable) this.b;
                c41 c41Var = (c41) this.c;
                runnable2.run();
                c41Var.c(ag6.M0(2131754481, null)).j();
                return;
            default:
                e eVar2 = (e) this.b;
                hi9 hi9Var = (hi9) this.c;
                c41.b0(eVar2).c(ag6.M0(2131754481, null)).j();
                pl.e3(hi9Var);
                return;
        }
    }
}
