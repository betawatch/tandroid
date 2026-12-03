// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r49(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:98|99|100|(3:147|148|(10:150|151|(2:142|143)|104|(1:106)|107|108|109|(1:(1:112))(7:114|115|116|117|118|119|120)|113))|102|(0)|104|(0)|107|108|109|(0)(0)|113) */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0288, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0289, code lost:
    
        ue4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0239 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        z39 z39Var;
        TLRPC.Message message;
        String str;
        String str2;
        InputStream openInputStream;
        Cursor query;
        TLRPC.Document document;
        TLRPC.PhotoSize x;
        TLRPC.Photo photo;
        byte b = 29;
        byte b2 = 26;
        byte b3 = 4;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r11 = null;
        r11 = null;
        String str3 = null;
        r11 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        ArrayList arrayList = null;
        sQLitePreparedStatement = null;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        switch (this.a) {
            case 0:
                y87 y87Var = (y87) this.b;
                dm4 dm4Var = (dm4) this.c;
                t49 t49Var = (t49) y87Var.b;
                if (t49Var.m0 || t49Var.W || t49Var.V) {
                    return;
                }
                t49Var.m0 = true;
                t49Var.i0 = false;
                t49Var.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) dm4Var.c;
                r12 = pointFArr.length < 3 ? (byte) 0 : (byte) 1;
                if (r12 != 0) {
                    t49Var.n0 = pointFArr;
                    t49Var.invalidate();
                }
                ol.e3(new ms8(t49Var, dm4Var, b), r12 != 0 ? 450L : 0L);
                return;
            case 1:
                ((b59) this.b).b0((AnimatorSet) this.c);
                return;
            case 2:
                b59 b59Var = (b59) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                File file = new File(ol.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        z = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                bitmap.recycle();
                if (z) {
                    ol.d3(new r49(b59Var, file, b3));
                    return;
                }
                return;
            case 3:
                final b59 b59Var2 = (b59) this.b;
                t49 t49Var2 = (t49) this.c;
                if (t49.d(b59Var2.getParentActivity())) {
                    t49Var2.e();
                    sb sbVar = new sb((byte) 9);
                    final byte b4 = z ? (byte) 1 : (byte) 0;
                    pic picVar = new pic() { // from class: w49
                        @Override // pic
                        public final void a(Object obj) {
                            byte b5 = b4;
                            b59 b59Var3 = b59Var2;
                            switch (b5) {
                                case 0:
                                    String str4 = (String) obj;
                                    if (b59Var3.getParentActivity() != null) {
                                        k11.u(b59Var3.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    p59 p59Var = b59Var3.d;
                                    if (p59Var != null && !b59Var3.isFinished) {
                                        p59Var.d1(R.drawable.msg_download, of6.M0(2131746185, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    vc8 vc8Var = new vc8(10, false, false, null);
                    vc8Var.J = (byte) 1;
                    vc8Var.K = false;
                    vc8Var.F = false;
                    vc8Var.Y = new no3(sbVar, b59Var2, picVar, b2);
                    b59Var2.presentFragment(vc8Var);
                    return;
                }
                return;
            case 4:
                final b59 b59Var3 = (b59) this.b;
                File file2 = (File) this.c;
                Activity parentActivity = b59Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.f0(file2.getAbsolutePath(), parentActivity, 0, file2.getName(), "image/png", new pic() { // from class: w49
                        @Override // pic
                        public final void a(Object obj) {
                            byte b5 = r2;
                            b59 b59Var32 = b59Var3;
                            switch (b5) {
                                case 0:
                                    String str4 = (String) obj;
                                    if (b59Var32.getParentActivity() != null) {
                                        k11.u(b59Var32.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    p59 p59Var = b59Var32.d;
                                    if (p59Var != null && !b59Var32.isFinished) {
                                        p59Var.d1(R.drawable.msg_download, of6.M0(2131746185, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 5:
                p59 p59Var = (p59) this.b;
                z39 z39Var2 = (z39) this.c;
                a49 a49Var = p59Var.t0;
                if (a49Var.q == 2 && a49Var.o < 1.0f) {
                    a49Var.m = z39Var2;
                    p59Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                p59Var.r2 = p59.j(p59Var.p2, 0.03f, 0.005f);
                p59Var.p2 = currentAnimationTimeMillis;
                z39 z39Var3 = a49Var.m;
                if (z39Var3 == null) {
                    a49Var.m = z39Var2;
                    a49Var.n = null;
                    a49Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (a49Var.o < 1.0f && (z39Var = a49Var.n) != null) {
                    z39Var3 = z39Var;
                }
                a49Var.n = z39Var3;
                a49Var.m = z39Var2;
                a49Var.o = 0.0f;
                a49Var.q = i;
                a49Var.p = System.currentTimeMillis();
                boolean[] zArr = a49Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = a49Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        a49Var.G = i == 1;
                        return;
                    }
                }
                int i3 = a49Var.n.e;
                a49Var.s = new boolean[i3 * i3];
                a49Var.G = i == 1;
                return;
            case 6:
                ((pic) this.b).a((z39) this.c);
                return;
            case 7:
                oj7 oj7Var = (oj7) this.b;
                j69 j69Var = (j69) this.c;
                try {
                    try {
                        sQLitePreparedStatement = oj7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, j69Var.a);
                        sQLitePreparedStatement.bindString(2, j69Var.b);
                        sQLitePreparedStatement.bindInteger(3, j69Var.c);
                        sQLitePreparedStatement.bindInteger(4, j69Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 8:
                k69 k69Var = (k69) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList2 = k69Var.b;
                int i4 = k69Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    yg7.s1(i4).i4(tL_messages_quickReplies.users, false);
                    yg7.s1(i4).b4(tL_messages_quickReplies.chats, false);
                    oj7.a0(i4).n1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i5 = 0; i5 < tL_messages_quickReplies.quick_replies.size(); i5++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i5);
                        j69 j69Var2 = new j69();
                        j69Var2.a = tL_quickReply.shortcut_id;
                        j69Var2.b = tL_quickReply.shortcut;
                        j69Var2.f = tL_quickReply.count;
                        j69Var2.d = tL_quickReply.top_message;
                        j69Var2.c = i5;
                        int i6 = 0;
                        while (true) {
                            if (i6 < tL_messages_quickReplies.messages.size()) {
                                message = tL_messages_quickReplies.messages.get(i6);
                                if (message.id != tL_quickReply.top_message) {
                                    i6++;
                                }
                            } else {
                                message = null;
                            }
                        }
                        if (message != null) {
                            s87 s87Var = new s87(i4, message, false, true);
                            j69Var2.e = s87Var;
                            s87Var.r0(false);
                            j69Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList3.add(j69Var2);
                    }
                    arrayList = arrayList3;
                }
                k69Var.e = false;
                if (arrayList != null) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                k69Var.f = true;
                k69Var.l();
                ds7.f(i4).k(ds7.F1, new Object[0]);
                return;
            case 9:
                k69 k69Var2 = (k69) this.b;
                oj7 oj7Var2 = (oj7) this.c;
                ArrayList arrayList4 = k69Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = oj7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                            j69 j69Var3 = (j69) arrayList4.get(i7);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, j69Var3.a);
                            sQLitePreparedStatement2.bindString(2, j69Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, j69Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, j69Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        ue4.g(e3, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Throwable th2) {
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th2;
                }
            case 10:
                s69 s69Var = (s69) this.b;
                s69Var.b.add((String) this.c);
                s69Var.invalidate();
                return;
            case 11:
                RLottieNative rLottieNative = (RLottieNative) this.b;
                RLottieNative rLottieNative2 = (RLottieNative) this.c;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                if (rLottieNative2 != null) {
                    rLottieNative2.d();
                    return;
                }
                return;
            case 12:
                k89 k89Var = (k89) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = k89Var.r;
                k89Var.n.addAll(arrayList5);
                int size = arrayList5.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList5.get(i8);
                    i8++;
                    j89 j89Var = (j89) obj;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList6.size()) {
                            TLObject tLObject2 = ((j89) arrayList6.get(i9)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = j89Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i9++;
                            } else if (j89Var.c > 0) {
                                ((j89) arrayList6.get(i9)).c = j89Var.c;
                            }
                        } else {
                            arrayList6.add(j89Var);
                        }
                    }
                }
                lv2 lv2Var = k89Var.x;
                if (lv2Var != null) {
                    lv2Var.accept(arrayList5);
                }
                k89Var.a();
                return;
            case 13:
                fa9 fa9Var = (fa9) this.b;
                ca9 ca9Var = (ca9) this.c;
                fa9Var.getClass();
                ((jo5) fa9Var.w).c(ca9Var.a, true, 0.0f, 0.0f);
                ca9Var.X.c(false);
                fa9Var.P = null;
                fa9Var.Q = false;
                fa9Var.R = null;
                return;
            case 14:
                yf9 yf9Var = (yf9) this.b;
                Runnable runnable = (Runnable) this.c;
                wf9 wf9Var = yf9Var.d;
                if (wf9Var == null || !wf9Var.f) {
                    return;
                }
                wf9Var.a();
                runnable.run();
                return;
            case 15:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                wg9 wg9Var = (wg9) viewArr[0];
                wg9Var.b = null;
                wg9Var.c = tL_reportResultChooseOption;
                wg9Var.d = null;
                wg9Var.f.g3.O(false);
                return;
            case 16:
                View[] viewArr2 = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                wg9 wg9Var2 = (wg9) viewArr2[0];
                wg9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                wg9Var2.c = null;
                wg9Var2.d = null;
                wg9Var2.f.g3.O(false);
                return;
            case 17:
                ((wg9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 18:
                Runnable runnable2 = (Runnable) this.b;
                b41 b41Var = (b41) this.c;
                runnable2.run();
                b41Var.c(of6.M0(2131754481, null)).j();
                return;
            case 19:
                e eVar = (e) this.b;
                zo9 zo9Var = (zo9) this.c;
                b41.b0(eVar).c(of6.M0(2131754481, null)).j();
                ol.d3(zo9Var);
                return;
            case 20:
                bh9 bh9Var = (bh9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    fbc.a().d.a(bh9Var.h.a.b(vr8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 21:
                ((pic) this.c).a(i55.c(((ai9) this.b).a) ? new xwc() : new onb());
                return;
            case 22:
                ((uq) this.b).k((Typeface) this.c);
                return;
            case 23:
                ((e43) this.b).onResult((jy4) this.c);
                return;
            case 24:
                fk9 fk9Var = (fk9) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                fk9Var.X1 = false;
                fk9Var.Y1 = 0;
                a61 a61Var = fk9Var.W1;
                a61Var.setLoading(false);
                if (!(tLObject4 instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    ol.B3(4.0f, a61Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject4).result;
                if (richMessage == null) {
                    ol.B3(4.0f, a61Var, null);
                    return;
                }
                fk9Var.Z1 = richMessage;
                fk9Var.T1.set(richMessage);
                a61Var.i(of6.M0(2131754046, null), true, true);
                fk9Var.T0();
                kfc kfcVar = fk9Var.Q1;
                if (kfcVar != null) {
                    kfcVar.O(true);
                    return;
                }
                return;
            case 25:
                xn9 xn9Var = (xn9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = ol.T0(uri);
                } catch (Exception e4) {
                    ue4.g(e4, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !cq1.t(str)) {
                    try {
                        query = xn9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e5) {
                        e = e5;
                        str2 = null;
                        ue4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = xn9Var.getContext().getContentResolver().openInputStream(uri);
                        if (openInputStream == null) {
                        }
                        str = str3;
                        if (TextUtils.isEmpty(str)) {
                        }
                    }
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                str2 = query.getString(0);
                                if (query != null) {
                                    try {
                                        query.close();
                                    } catch (Exception e6) {
                                        e = e6;
                                        ue4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = xn9Var.getContext().getContentResolver().openInputStream(uri);
                                        if (openInputStream == null) {
                                        }
                                        str = str3;
                                        if (TextUtils.isEmpty(str)) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = "document_" + lka.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = xn9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file3 = new File(pe4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                        try {
                                            ol.D(openInputStream, fileOutputStream2);
                                            fileOutputStream2.close();
                                            String absolutePath = file3.getAbsolutePath();
                                            openInputStream.close();
                                            str3 = absolutePath;
                                        } finally {
                                        }
                                    } finally {
                                    }
                                } else if (openInputStream != null) {
                                    openInputStream.close();
                                }
                                str = str3;
                            }
                        } catch (Throwable th3) {
                            try {
                                query.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    }
                    str2 = null;
                    if (query != null) {
                    }
                    if (TextUtils.isEmpty(str2)) {
                    }
                    String replace222 = str2.replace('/', '_').replace('\\', '_');
                    openInputStream = xn9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = str3;
                }
                if (TextUtils.isEmpty(str) || !cq1.t(str)) {
                    return;
                }
                ol.d3(new r49(xn9Var, str, b2));
                return;
            case 26:
                ((xn9) this.b).e2((String) this.c);
                return;
            case 27:
                xn9 xn9Var2 = (xn9) this.b;
                hm9 hm9Var = (hm9) this.c;
                long j2 = hm9Var.a;
                int i10 = hm9Var.d;
                int i11 = hm9Var.c;
                ArrayList arrayList7 = xn9Var2.t3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList7.size()) {
                        i12 = -1;
                    } else if (((jl0) arrayList7.get(i12)).a != j2) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    View m = xn9Var2.f3.m(i12);
                    if (m instanceof tr9) {
                        tr9 tr9Var = (tr9) m;
                        tr9Var.A();
                        ml9 editText = tr9Var.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof gr9)) {
                        if (m instanceof tk9) {
                            ml9 captionEditText = ((tk9) m).getCaptionEditText();
                            captionEditText.P();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    gr9 gr9Var = (gr9) m;
                    ml9 n = gr9Var.n(hm9Var.b);
                    if (n == null) {
                        n = gr9Var.n(0);
                    }
                    if (n != null) {
                        n.P();
                        int length4 = n.length();
                        n.setSelection(Math.max(0, Math.min(i11, length4)), Math.max(0, Math.min(i10, length4)));
                        return;
                    }
                    return;
                }
                return;
            case 28:
                on9 on9Var = (on9) this.b;
                jl0 jl0Var = (jl0) this.c;
                View J1 = jl0Var != null ? on9Var.e.J1(jl0Var) : null;
                if (J1 instanceof tr9) {
                    tr9 tr9Var2 = (tr9) J1;
                    tr9Var2.A();
                    tr9Var2.getEditText().setSelection(tr9Var2.getEditText().length());
                    return;
                }
                return;
            default:
                bp9 bp9Var = (bp9) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                boolean z2 = bp9Var.e;
                boolean z3 = bp9Var.d;
                ap9 ap9Var = bp9Var.s;
                if (bp9Var.x) {
                    return;
                }
                bp9Var.E = 0;
                if (bp9Var.c || z3 || z2) {
                    if ((tLObject5 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject5).document) != null) {
                        if (!z2) {
                            if (z3) {
                                bp9Var.y = true;
                                bp9Var.e();
                                ap9Var.f(document);
                                return;
                            } else {
                                bp9Var.y = true;
                                bp9Var.e();
                                ap9Var.d(document);
                                return;
                            }
                        }
                        int i13 = bp9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            bp9Var.y = true;
                            bp9Var.e();
                            ap9Var.a();
                            return;
                        }
                        bp9Var.y = true;
                        bp9Var.e();
                        if (!TextUtils.isEmpty(bp9Var.G) && s87.W2(document) && (x = pe4.x(document.thumbs, ds7.q5, false, null, false)) != null) {
                            pe4.H(i13).g0(bp9Var.G, x);
                            File file4 = new File(bp9Var.G);
                            pe4.H(i13);
                            ol.F(file4, pe4.L(x, null, true, true));
                        }
                        ap9Var.e(document);
                        return;
                    }
                } else if ((tLObject5 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject5).photo) != null) {
                    bp9Var.y = true;
                    bp9Var.e();
                    ap9Var.c(photo);
                    return;
                }
                bp9Var.y = true;
                bp9Var.e();
                ap9Var.a();
                return;
        }
    }
}
