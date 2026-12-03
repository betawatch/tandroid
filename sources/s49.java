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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s49(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:98|99|100|(3:147|148|(10:150|151|(2:142|143)|104|(1:106)|107|108|109|(1:(1:112))(7:114|115|116|117|118|119|120)|113))|102|(0)|104|(0)|107|108|109|(0)(0)|113) */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0288, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0289, code lost:
    
        ve4.g(r0, true);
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
        a49 a49Var;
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
                a97 a97Var = (a97) this.b;
                em4 em4Var = (em4) this.c;
                u49 u49Var = (u49) a97Var.b;
                if (u49Var.m0 || u49Var.W || u49Var.V) {
                    return;
                }
                u49Var.m0 = true;
                u49Var.i0 = false;
                u49Var.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) em4Var.c;
                r12 = pointFArr.length < 3 ? (byte) 0 : (byte) 1;
                if (r12 != 0) {
                    u49Var.n0 = pointFArr;
                    u49Var.invalidate();
                }
                pl.f3(new ns8(u49Var, em4Var, b), r12 != 0 ? 450L : 0L);
                return;
            case 1:
                ((c59) this.b).b0((AnimatorSet) this.c);
                return;
            case 2:
                c59 c59Var = (c59) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                File file = new File(pl.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        z = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                bitmap.recycle();
                if (z) {
                    pl.e3(new s49(c59Var, file, b3));
                    return;
                }
                return;
            case 3:
                final c59 c59Var2 = (c59) this.b;
                u49 u49Var2 = (u49) this.c;
                if (u49.d(c59Var2.getParentActivity())) {
                    u49Var2.e();
                    sb sbVar = new sb((byte) 9);
                    final byte b4 = z ? (byte) 1 : (byte) 0;
                    qic qicVar = new qic() { // from class: x49
                        @Override // qic
                        public final void a(Object obj) {
                            byte b5 = b4;
                            c59 c59Var3 = c59Var2;
                            switch (b5) {
                                case 0:
                                    String str4 = (String) obj;
                                    if (c59Var3.getParentActivity() != null) {
                                        l11.u(c59Var3.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    q59 q59Var = c59Var3.d;
                                    if (q59Var != null && !c59Var3.isFinished) {
                                        q59Var.d1(R.drawable.msg_download, qf6.M0(2131746185, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    wc8 wc8Var = new wc8(10, false, false, null);
                    wc8Var.J = (byte) 1;
                    wc8Var.K = false;
                    wc8Var.F = false;
                    wc8Var.Y = new oo3(sbVar, c59Var2, qicVar, b2);
                    c59Var2.presentFragment(wc8Var);
                    return;
                }
                return;
            case 4:
                final c59 c59Var3 = (c59) this.b;
                File file2 = (File) this.c;
                Activity parentActivity = c59Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.g0(file2.getAbsolutePath(), parentActivity, 0, file2.getName(), "image/png", new qic() { // from class: x49
                        @Override // qic
                        public final void a(Object obj) {
                            byte b5 = r2;
                            c59 c59Var32 = c59Var3;
                            switch (b5) {
                                case 0:
                                    String str4 = (String) obj;
                                    if (c59Var32.getParentActivity() != null) {
                                        l11.u(c59Var32.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    q59 q59Var = c59Var32.d;
                                    if (q59Var != null && !c59Var32.isFinished) {
                                        q59Var.d1(R.drawable.msg_download, qf6.M0(2131746185, null), null);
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
                q59 q59Var = (q59) this.b;
                a49 a49Var2 = (a49) this.c;
                b49 b49Var = q59Var.t0;
                if (b49Var.q == 2 && b49Var.o < 1.0f) {
                    b49Var.m = a49Var2;
                    q59Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                q59Var.r2 = q59.j(q59Var.p2, 0.03f, 0.005f);
                q59Var.p2 = currentAnimationTimeMillis;
                a49 a49Var3 = b49Var.m;
                if (a49Var3 == null) {
                    b49Var.m = a49Var2;
                    b49Var.n = null;
                    b49Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (b49Var.o < 1.0f && (a49Var = b49Var.n) != null) {
                    a49Var3 = a49Var;
                }
                b49Var.n = a49Var3;
                b49Var.m = a49Var2;
                b49Var.o = 0.0f;
                b49Var.q = i;
                b49Var.p = System.currentTimeMillis();
                boolean[] zArr = b49Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = b49Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        b49Var.G = i == 1;
                        return;
                    }
                }
                int i3 = b49Var.n.e;
                b49Var.s = new boolean[i3 * i3];
                b49Var.G = i == 1;
                return;
            case 6:
                ((qic) this.b).a((a49) this.c);
                return;
            case 7:
                pj7 pj7Var = (pj7) this.b;
                k69 k69Var = (k69) this.c;
                try {
                    try {
                        sQLitePreparedStatement = pj7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, k69Var.a);
                        sQLitePreparedStatement.bindString(2, k69Var.b);
                        sQLitePreparedStatement.bindInteger(3, k69Var.c);
                        sQLitePreparedStatement.bindInteger(4, k69Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 8:
                l69 l69Var = (l69) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList2 = l69Var.b;
                int i4 = l69Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    ah7.s1(i4).k4(tL_messages_quickReplies.users, false);
                    ah7.s1(i4).d4(tL_messages_quickReplies.chats, false);
                    pj7.a0(i4).o1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i5 = 0; i5 < tL_messages_quickReplies.quick_replies.size(); i5++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i5);
                        k69 k69Var2 = new k69();
                        k69Var2.a = tL_quickReply.shortcut_id;
                        k69Var2.b = tL_quickReply.shortcut;
                        k69Var2.f = tL_quickReply.count;
                        k69Var2.d = tL_quickReply.top_message;
                        k69Var2.c = i5;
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
                            u87 u87Var = new u87(i4, message, false, true);
                            k69Var2.e = u87Var;
                            u87Var.r0(false);
                            k69Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList3.add(k69Var2);
                    }
                    arrayList = arrayList3;
                }
                l69Var.e = false;
                if (arrayList != null) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                l69Var.f = true;
                l69Var.l();
                es7.f(i4).k(es7.F1, new Object[0]);
                return;
            case 9:
                l69 l69Var2 = (l69) this.b;
                pj7 pj7Var2 = (pj7) this.c;
                ArrayList arrayList4 = l69Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = pj7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                            k69 k69Var3 = (k69) arrayList4.get(i7);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, k69Var3.a);
                            sQLitePreparedStatement2.bindString(2, k69Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, k69Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, k69Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        ve4.g(e3, true);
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
                t69 t69Var = (t69) this.b;
                t69Var.b.add((String) this.c);
                t69Var.invalidate();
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
                l89 l89Var = (l89) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = l89Var.r;
                l89Var.n.addAll(arrayList5);
                int size = arrayList5.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList5.get(i8);
                    i8++;
                    k89 k89Var = (k89) obj;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList6.size()) {
                            TLObject tLObject2 = ((k89) arrayList6.get(i9)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = k89Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i9++;
                            } else if (k89Var.c > 0) {
                                ((k89) arrayList6.get(i9)).c = k89Var.c;
                            }
                        } else {
                            arrayList6.add(k89Var);
                        }
                    }
                }
                mv2 mv2Var = l89Var.x;
                if (mv2Var != null) {
                    mv2Var.accept(arrayList5);
                }
                l89Var.a();
                return;
            case 13:
                ha9 ha9Var = (ha9) this.b;
                ea9 ea9Var = (ea9) this.c;
                ha9Var.getClass();
                ((lo5) ha9Var.w).c(ea9Var.a, true, 0.0f, 0.0f);
                ea9Var.X.c(false);
                ha9Var.P = null;
                ha9Var.Q = false;
                ha9Var.R = null;
                return;
            case 14:
                zf9 zf9Var = (zf9) this.b;
                Runnable runnable = (Runnable) this.c;
                xf9 xf9Var = zf9Var.d;
                if (xf9Var == null || !xf9Var.f) {
                    return;
                }
                xf9Var.a();
                runnable.run();
                return;
            case 15:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                xg9 xg9Var = (xg9) viewArr[0];
                xg9Var.b = null;
                xg9Var.c = tL_reportResultChooseOption;
                xg9Var.d = null;
                xg9Var.f.g3.O(false);
                return;
            case 16:
                View[] viewArr2 = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                xg9 xg9Var2 = (xg9) viewArr2[0];
                xg9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                xg9Var2.c = null;
                xg9Var2.d = null;
                xg9Var2.f.g3.O(false);
                return;
            case 17:
                ((xg9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 18:
                Runnable runnable2 = (Runnable) this.b;
                c41 c41Var = (c41) this.c;
                runnable2.run();
                c41Var.c(qf6.M0(2131754481, null)).j();
                return;
            case 19:
                e eVar = (e) this.b;
                zo9 zo9Var = (zo9) this.c;
                c41.b0(eVar).c(qf6.M0(2131754481, null)).j();
                pl.e3(zo9Var);
                return;
            case 20:
                ch9 ch9Var = (ch9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    gbc.a().d.a(ch9Var.h.a.b(wr8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 21:
                ((qic) this.c).a(k55.c(((bi9) this.b).a) ? new ywc() : new pnb());
                return;
            case 22:
                ((vq) this.b).k((Typeface) this.c);
                return;
            case 23:
                ((f43) this.b).onResult((ly4) this.c);
                return;
            case 24:
                gk9 gk9Var = (gk9) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                gk9Var.X1 = false;
                gk9Var.Y1 = 0;
                b61 b61Var = gk9Var.W1;
                b61Var.setLoading(false);
                if (!(tLObject4 instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    pl.C3(4.0f, b61Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject4).result;
                if (richMessage == null) {
                    pl.C3(4.0f, b61Var, null);
                    return;
                }
                gk9Var.Z1 = richMessage;
                gk9Var.T1.set(richMessage);
                b61Var.i(qf6.M0(2131754046, null), true, true);
                gk9Var.T0();
                lfc lfcVar = gk9Var.Q1;
                if (lfcVar != null) {
                    lfcVar.O(true);
                    return;
                }
                return;
            case 25:
                xn9 xn9Var = (xn9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = pl.T0(uri);
                } catch (Exception e4) {
                    ve4.g(e4, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !dq1.t(str)) {
                    try {
                        query = xn9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e5) {
                        e = e5;
                        str2 = null;
                        ve4.g(e, true);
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
                                        ve4.g(e, true);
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
                                    str2 = "document_" + mka.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = xn9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file3 = new File(qe4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                        try {
                                            pl.D(openInputStream, fileOutputStream2);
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
                if (TextUtils.isEmpty(str) || !dq1.t(str)) {
                    return;
                }
                pl.e3(new s49(xn9Var, str, b2));
                return;
            case 26:
                ((xn9) this.b).e2((String) this.c);
                return;
            case 27:
                xn9 xn9Var2 = (xn9) this.b;
                im9 im9Var = (im9) this.c;
                long j2 = im9Var.a;
                int i10 = im9Var.d;
                int i11 = im9Var.c;
                ArrayList arrayList7 = xn9Var2.t3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList7.size()) {
                        i12 = -1;
                    } else if (((kl0) arrayList7.get(i12)).a != j2) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    View m = xn9Var2.f3.m(i12);
                    if (m instanceof ur9) {
                        ur9 ur9Var = (ur9) m;
                        ur9Var.A();
                        nl9 editText = ur9Var.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof hr9)) {
                        if (m instanceof uk9) {
                            nl9 captionEditText = ((uk9) m).getCaptionEditText();
                            captionEditText.P();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    hr9 hr9Var = (hr9) m;
                    nl9 n = hr9Var.n(im9Var.b);
                    if (n == null) {
                        n = hr9Var.n(0);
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
                kl0 kl0Var = (kl0) this.c;
                View J1 = kl0Var != null ? on9Var.e.J1(kl0Var) : null;
                if (J1 instanceof ur9) {
                    ur9 ur9Var2 = (ur9) J1;
                    ur9Var2.A();
                    ur9Var2.getEditText().setSelection(ur9Var2.getEditText().length());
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
                        if (!TextUtils.isEmpty(bp9Var.G) && u87.X2(document) && (x = qe4.x(document.thumbs, es7.q5, false, null, false)) != null) {
                            qe4.H(i13).g0(bp9Var.G, x);
                            File file4 = new File(bp9Var.G);
                            qe4.H(i13);
                            pl.F(file4, qe4.L(x, null, true, true));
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
