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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j09(Object obj, Object obj2, byte b) {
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
        r79 r79Var;
        TLRPC.Message message;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        final byte b = 1;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                ((v09) this.b).f.presentFragment(ProfileActivity.b3(((Long) this.c).longValue()));
                return;
            case 1:
                e eVar = (e) this.b;
                rxb rxbVar = (rxb) this.c;
                vf1 vf1Var = new vf1(null);
                vf1Var.f = -4;
                vf1Var.e = rxbVar;
                eVar.presentFragment(vf1Var);
                return;
            case 2:
                g19 g19Var = (g19) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                g19Var.d.addAll(arrayList2);
                int i3 = g19Var.f;
                ij7.s1(i3).k2 = arrayList2;
                ij7.s1(i3).l2 = g19Var.F;
                if (g19Var.x) {
                    return;
                }
                g19Var.f();
                return;
            case 3:
                g19 g19Var2 = (g19) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList3 = g19Var2.d;
                e eVar2 = g19Var2.e;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                String[] split = str6.split(" ");
                ?? r8 = new String[split.length];
                int i4 = 0;
                while (i4 < split.length) {
                    SQLitePreparedStatement sQLitePreparedStatement3 = sQLitePreparedStatement2;
                    String S0 = fi6.D0().S0(split[i4], true, false);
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
                    f19[] f19VarArr = g19Var2.c;
                    byte b2 = b;
                    if (i5 >= f19VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str7 = str6;
                        if (g19Var2.F != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                ui7 ui7Var = (ui7) arrayList3.get(i6);
                                String str8 = " " + ui7Var.a.toLowerCase();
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
                                                    r11 = new SpannableStringBuilder(ui7Var.a);
                                                }
                                                i = size;
                                                r11.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(vxb.k6)), indexOf, str9.length() + indexOf, 33);
                                                z = r11;
                                            }
                                        } else {
                                            arrayList = arrayList3;
                                            i = size;
                                            z = r11;
                                        }
                                        if (z && i7 == split.length - 1) {
                                            arrayList5.add(ui7Var);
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
                        bm.f3(new y88((Object) g19Var2, (Object) str7, (Object) arrayList4, (Object) arrayList5, (Object) arrayList6, (byte) 13));
                        return;
                    }
                    f19 f19Var = f19VarArr[i5];
                    if (f19Var == null) {
                        i2 = i5;
                    } else {
                        short s = f19Var.f;
                        String str10 = f19Var.a;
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
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(vxb.k6));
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
                            if (sQLitePreparedStatement != null && i8 == split.length - 1 && g19.G(g19Var2.f, s)) {
                                if (s == 502) {
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= 4) {
                                            i9 = -1;
                                        } else if (wkc.h(i9).o()) {
                                            i9++;
                                        }
                                    }
                                    if (i9 < 0) {
                                    }
                                }
                                arrayList4.add(f19Var);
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
                m19 m19Var = (m19) this.b;
                m19Var.f.add((o19) this.c);
                m19Var.a();
                return;
            case 5:
                ipa ipaVar = (ipa) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                ipaVar.i(new j85(ipaVar, tL_starGiftCollection, (byte) 26), tL_starGiftCollection.title);
                return;
            case 6:
                c39 c39Var = (c39) this.b;
                bm.g((String) this.c);
                m41.b0(c39Var.a.a).k(false).j();
                return;
            case 7:
                ((e59) this.b).D((u7a) this.c);
                return;
            case 8:
                ud1 ud1Var = (ud1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) ud1Var.a;
                f7f f7fVar = new f7f();
                f7fVar.a = 256;
                atomicReference.set(new jg0(new tqd(context, f7fVar)));
                ud1Var.a((skb) ud1Var.f);
                return;
            case 9:
                ((xjb) ((ud1) this.b).c).a((n79) this.c);
                return;
            case 10:
                e89 e89Var = (e89) this.b;
                File file = (File) this.c;
                int i10 = e89Var.c;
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
                bm.f3(new j09(e89Var, sQLitePreparedStatement2, (byte) 11));
                return;
            case 11:
                e89 e89Var2 = (e89) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                e89Var2.h = true;
                if (e89Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        e89Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 12:
                j89 j89Var = (j89) this.b;
                vt4 vt4Var = (vt4) this.c;
                if (j89Var.W) {
                    return;
                }
                j89Var.e();
                j89Var.a.a((String) vt4Var.b);
                return;
            case 13:
                dd7 dd7Var = (dd7) this.b;
                vt4 vt4Var2 = (vt4) this.c;
                j89 j89Var2 = (j89) dd7Var.b;
                if (j89Var2.m0 || j89Var2.W || j89Var2.V) {
                    return;
                }
                j89Var2.m0 = true;
                j89Var2.i0 = false;
                j89Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) vt4Var2.c;
                boolean z3 = pointFArr.length >= 3;
                if (z3) {
                    j89Var2.n0 = pointFArr;
                    j89Var2.invalidate();
                }
                bm.g3(new j09(j89Var2, vt4Var2, (byte) 12), z3 ? 450L : 0L);
                return;
            case 14:
                ((s89) this.b).c0((AnimatorSet) this.c);
                return;
            case 15:
                s89 s89Var = (s89) this.b;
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
                    zf4.g(e, true);
                }
                bitmap2.recycle();
                if (z2) {
                    bm.f3(new j09(s89Var, file2, (byte) 17));
                    return;
                }
                return;
            case 16:
                final s89 s89Var2 = (s89) this.b;
                j89 j89Var3 = (j89) this.c;
                if (j89.d(s89Var2.getParentActivity())) {
                    j89Var3.e();
                    vb vbVar = new vb((byte) 9);
                    final byte b3 = z2 ? (byte) 1 : (byte) 0;
                    qmc qmcVar = new qmc() { // from class: m89
                        @Override // qmc
                        public final void a(Object obj) {
                            byte b4 = b3;
                            s89 s89Var3 = s89Var2;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (s89Var3.getParentActivity() != null) {
                                        v11.u(s89Var3.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    g99 g99Var = s89Var3.d;
                                    if (g99Var != null && !s89Var3.isFinished) {
                                        g99Var.d1(R.drawable.msg_download, fi6.M0(2131746113, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    jg8 jg8Var = new jg8(10, false, false, null);
                    jg8Var.J = (byte) 1;
                    jg8Var.K = false;
                    jg8Var.F = false;
                    jg8Var.Y = new jp3((Object) vbVar, (Object) s89Var2, (Object) qmcVar, (byte) 27);
                    s89Var2.presentFragment(jg8Var);
                    return;
                }
                return;
            case 17:
                final s89 s89Var3 = (s89) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = s89Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.b0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new qmc() { // from class: m89
                        @Override // qmc
                        public final void a(Object obj) {
                            byte b4 = b;
                            s89 s89Var32 = s89Var3;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (s89Var32.getParentActivity() != null) {
                                        v11.u(s89Var32.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    g99 g99Var = s89Var32.d;
                                    if (g99Var != null && !s89Var32.isFinished) {
                                        g99Var.d1(R.drawable.msg_download, fi6.M0(2131746113, null), null);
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
                g99 g99Var = (g99) this.b;
                r79 r79Var2 = (r79) this.c;
                s79 s79Var = g99Var.t0;
                if (s79Var.q == 2 && s79Var.o < 1.0f) {
                    s79Var.m = r79Var2;
                    g99Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                g99Var.r2 = g99.j(g99Var.p2, 0.03f, 0.005f);
                g99Var.p2 = currentAnimationTimeMillis;
                r79 r79Var3 = s79Var.m;
                if (r79Var3 == null) {
                    s79Var.m = r79Var2;
                    s79Var.n = null;
                    s79Var.o = 1.0f;
                    return;
                }
                int i11 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (s79Var.o < 1.0f && (r79Var = s79Var.n) != null) {
                    r79Var3 = r79Var;
                }
                s79Var.n = r79Var3;
                s79Var.m = r79Var2;
                s79Var.o = 0.0f;
                s79Var.q = i11;
                s79Var.p = System.currentTimeMillis();
                boolean[] zArr = s79Var.s;
                if (zArr != null) {
                    int length2 = zArr.length;
                    int i12 = s79Var.n.e;
                    if (length2 >= i12 * i12) {
                        Arrays.fill(zArr, false);
                        s79Var.G = i11 == 1;
                        return;
                    }
                }
                int i13 = s79Var.n.e;
                s79Var.s = new boolean[i13 * i13];
                s79Var.G = i11 == 1;
                return;
            case 19:
                ((qmc) this.b).a((r79) this.c);
                return;
            case 20:
                wl7 wl7Var = (wl7) this.b;
                z99 z99Var = (z99) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = wl7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, z99Var.a);
                        sQLitePreparedStatement2.bindString(2, z99Var.b);
                        sQLitePreparedStatement2.bindInteger(3, z99Var.c);
                        sQLitePreparedStatement2.bindInteger(4, z99Var.f);
                        sQLitePreparedStatement2.step();
                    } catch (Exception e2) {
                        zf4.g(e2, true);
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
                aa9 aa9Var = (aa9) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList7 = aa9Var.b;
                int i14 = aa9Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    ij7.s1(i14).k4(tL_messages_quickReplies.users, false);
                    ij7.s1(i14).d4(tL_messages_quickReplies.chats, false);
                    wl7.a0(i14).p1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList8 = new ArrayList();
                    for (int i15 = 0; i15 < tL_messages_quickReplies.quick_replies.size(); i15++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i15);
                        z99 z99Var2 = new z99();
                        z99Var2.a = tL_quickReply.shortcut_id;
                        z99Var2.b = tL_quickReply.shortcut;
                        z99Var2.f = tL_quickReply.count;
                        z99Var2.d = tL_quickReply.top_message;
                        z99Var2.c = i15;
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
                            xa7 xa7Var = new xa7(i14, message, false, true);
                            z99Var2.e = xa7Var;
                            xa7Var.r0(false);
                            z99Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList8.add(z99Var2);
                    }
                    sQLitePreparedStatement2 = arrayList8;
                }
                aa9Var.e = false;
                if (sQLitePreparedStatement2 != null) {
                    arrayList7.clear();
                    arrayList7.addAll(sQLitePreparedStatement2);
                }
                aa9Var.f = true;
                aa9Var.l();
                ov7.f(i14).k(ov7.H1, new Object[0]);
                return;
            case 22:
                aa9 aa9Var2 = (aa9) this.b;
                wl7 wl7Var2 = (wl7) this.c;
                ArrayList arrayList9 = aa9Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = wl7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                            z99 z99Var3 = (z99) arrayList9.get(i17);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, z99Var3.a);
                            sQLitePreparedStatement2.bindString(2, z99Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, z99Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, z99Var3.f);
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
                    zf4.g(e3, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 23:
                ia9 ia9Var = (ia9) this.b;
                ia9Var.b.add((String) this.c);
                ia9Var.invalidate();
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
                ac9 ac9Var = (ac9) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = ac9Var.r;
                ac9Var.n.addAll(arrayList10);
                int size2 = arrayList10.size();
                int i18 = 0;
                while (i18 < size2) {
                    Object obj = arrayList10.get(i18);
                    i18++;
                    zb9 zb9Var = (zb9) obj;
                    int i19 = 0;
                    while (true) {
                        if (i19 < arrayList11.size()) {
                            TLObject tLObject2 = ((zb9) arrayList11.get(i19)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = zb9Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i19++;
                            } else if (zb9Var.c > 0) {
                                ((zb9) arrayList11.get(i19)).c = zb9Var.c;
                            }
                        } else {
                            arrayList11.add(zb9Var);
                        }
                    }
                }
                fw2 fw2Var = ac9Var.x;
                if (fw2Var != null) {
                    fw2Var.accept(arrayList10);
                }
                ac9Var.a();
                return;
            case 26:
                vd9 vd9Var = (vd9) this.b;
                sd9 sd9Var = (sd9) this.c;
                vd9Var.getClass();
                ((wq5) vd9Var.w).c(sd9Var.a, true, 0.0f, 0.0f);
                sd9Var.X.c(false);
                vd9Var.Q = null;
                vd9Var.R = false;
                vd9Var.S = null;
                return;
            case 27:
                lj9 lj9Var = (lj9) this.b;
                Runnable runnable = (Runnable) this.c;
                jj9 jj9Var = lj9Var.d;
                if (jj9Var == null || !jj9Var.f) {
                    return;
                }
                jj9Var.a();
                runnable.run();
                return;
            case 28:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                kk9 kk9Var = (kk9) viewArr[0];
                kk9Var.b = null;
                kk9Var.c = tL_reportResultChooseOption;
                kk9Var.d = null;
                kk9Var.f.h3.O(false);
                return;
            default:
                View[] viewArr2 = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                kk9 kk9Var2 = (kk9) viewArr2[0];
                kk9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                kk9Var2.c = null;
                kk9Var2.d = null;
                kk9Var2.f.h3.O(false);
                return;
        }
    }
}
