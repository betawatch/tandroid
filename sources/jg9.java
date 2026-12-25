// default package

import android.app.Activity;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jg9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:35|36|37|38|(1:40)|50|51|52|(3:99|100|(12:102|103|(2:94|95)|56|(1:58)|59|60|61|(1:(1:64))(7:66|67|68|69|70|71|72)|65|42|(1:48)(2:46|47)))|54|(0)|56|(0)|59|60|61|(0)(0)|65|42|(2:44|48)(1:49)) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00db, code lost:
    
        if (r2 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01a5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a6, code lost:
    
        rk4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v104, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v119 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v95, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        kf9 kf9Var;
        TLRPC.Message message;
        String str;
        String str2;
        ?? r0;
        InputStream openInputStream;
        Cursor query;
        byte b = this.a;
        byte b2 = 2;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        boolean z = true;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ng9 ng9Var = (ng9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                File file = new File(cn.F0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        z2 = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                bitmap.recycle();
                if (z2) {
                    cn.g3(new jg9(ng9Var, file, b2));
                    return;
                }
                return;
            case 1:
                final ng9 ng9Var2 = (ng9) obj2;
                dg9 dg9Var = (dg9) obj;
                if (dg9.d(ng9Var2.getParentActivity())) {
                    dg9Var.e();
                    vb vbVar = new vb((byte) 9);
                    final byte b3 = z2 ? (byte) 1 : (byte) 0;
                    cxc cxcVar = new cxc() { // from class: gg9
                        @Override // cxc
                        public final void a(Object obj3) {
                            byte b4 = b3;
                            ng9 ng9Var3 = ng9Var2;
                            switch (b4) {
                                case 0:
                                    String str3 = (String) obj3;
                                    if (ng9Var3.getParentActivity() != null) {
                                        k31.u(ng9Var3.getParentActivity(), str3);
                                        break;
                                    }
                                    break;
                                default:
                                    bh9 bh9Var = ng9Var3.d;
                                    if (bh9Var != null && !ng9Var3.isFinished) {
                                        bh9Var.d1(R.drawable.msg_download, uo6.M0(2131746035, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    rn8 rn8Var = new rn8(10, false, false, null);
                    rn8Var.M = (byte) 1;
                    rn8Var.N = false;
                    rn8Var.I = false;
                    rn8Var.b0 = new xg8(vbVar, ng9Var2, cxcVar, false, (byte) 2);
                    ng9Var2.presentFragment(rn8Var);
                    return;
                }
                return;
            case 2:
                final ng9 ng9Var3 = (ng9) obj2;
                File file2 = (File) obj;
                Activity parentActivity = ng9Var3.getParentActivity();
                if (parentActivity != null) {
                    String absolutePath = file2.getAbsolutePath();
                    String name = file2.getName();
                    final boolean z3 = z ? 1 : 0;
                    MediaController.b0(absolutePath, parentActivity, 0, name, "image/png", new cxc() { // from class: gg9
                        @Override // cxc
                        public final void a(Object obj3) {
                            byte b4 = z3;
                            ng9 ng9Var32 = ng9Var3;
                            switch (b4) {
                                case 0:
                                    String str3 = (String) obj3;
                                    if (ng9Var32.getParentActivity() != null) {
                                        k31.u(ng9Var32.getParentActivity(), str3);
                                        break;
                                    }
                                    break;
                                default:
                                    bh9 bh9Var = ng9Var32.d;
                                    if (bh9Var != null && !ng9Var32.isFinished) {
                                        bh9Var.d1(R.drawable.msg_download, uo6.M0(2131746035, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 3:
                bh9 bh9Var = (bh9) obj2;
                kf9 kf9Var2 = (kf9) obj;
                lf9 lf9Var = bh9Var.w0;
                if (lf9Var.q == 2 && lf9Var.o < 1.0f) {
                    lf9Var.m = kf9Var2;
                    bh9Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                bh9Var.u2 = bh9.j(bh9Var.s2, 0.03f, 0.005f);
                bh9Var.s2 = currentAnimationTimeMillis;
                kf9 kf9Var3 = lf9Var.m;
                if (kf9Var3 == null) {
                    lf9Var.m = kf9Var2;
                    lf9Var.n = null;
                    lf9Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (lf9Var.o < 1.0f && (kf9Var = lf9Var.n) != null) {
                    kf9Var3 = kf9Var;
                }
                lf9Var.n = kf9Var3;
                lf9Var.m = kf9Var2;
                lf9Var.o = 0.0f;
                lf9Var.q = i;
                lf9Var.p = System.currentTimeMillis();
                boolean[] zArr = lf9Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = lf9Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        lf9Var.G = i == 1;
                        return;
                    }
                }
                int i3 = lf9Var.n.e;
                lf9Var.s = new boolean[i3 * i3];
                lf9Var.G = i == 1;
                return;
            case 4:
                ((cxc) obj2).a((kf9) obj);
                return;
            case 5:
                uh9 uh9Var = (uh9) obj;
                try {
                    try {
                        sQLitePreparedStatement = ((qs7) obj2).b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, uh9Var.a);
                        sQLitePreparedStatement.bindString(2, uh9Var.b);
                        sQLitePreparedStatement.bindInteger(3, uh9Var.c);
                        sQLitePreparedStatement.bindInteger(4, uh9Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 6:
                vh9 vh9Var = (vh9) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = vh9Var.b;
                int i4 = vh9Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    cq7.w1(i4).p4(tL_messages_quickReplies.users, false);
                    cq7.w1(i4).i4(tL_messages_quickReplies.chats, false);
                    qs7.a0(i4).q1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList2 = new ArrayList();
                    for (int i5 = 0; i5 < tL_messages_quickReplies.quick_replies.size(); i5++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i5);
                        uh9 uh9Var2 = new uh9();
                        uh9Var2.a = tL_quickReply.shortcut_id;
                        uh9Var2.b = tL_quickReply.shortcut;
                        uh9Var2.f = tL_quickReply.count;
                        uh9Var2.d = tL_quickReply.top_message;
                        uh9Var2.c = i5;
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
                            qh7 qh7Var = new qh7(i4, message, false, true);
                            uh9Var2.e = qh7Var;
                            qh7Var.s0(false);
                            uh9Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList2.add(uh9Var2);
                    }
                    sQLitePreparedStatement = arrayList2;
                }
                vh9Var.e = false;
                if (sQLitePreparedStatement != null) {
                    arrayList.clear();
                    arrayList.addAll(sQLitePreparedStatement);
                }
                vh9Var.f = true;
                vh9Var.l();
                v28.f(i4).k(v28.H1, new Object[0]);
                return;
            case 7:
                qs7 qs7Var = (qs7) obj;
                ArrayList arrayList3 = ((vh9) obj2).b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = qs7Var.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            uh9 uh9Var3 = (uh9) arrayList3.get(i7);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindInteger(1, uh9Var3.a);
                            sQLitePreparedStatement.bindString(2, uh9Var3.b);
                            sQLitePreparedStatement.bindInteger(3, uh9Var3.c);
                            sQLitePreparedStatement.bindInteger(4, uh9Var3.f);
                            sQLitePreparedStatement.step();
                        }
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    } catch (Throwable th2) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th2;
                    }
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 8:
                di9 di9Var = (di9) obj2;
                di9Var.b.add((String) obj);
                di9Var.invalidate();
                return;
            case 9:
                RLottieNative rLottieNative = (RLottieNative) obj2;
                RLottieNative rLottieNative2 = (RLottieNative) obj;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                if (rLottieNative2 != null) {
                    rLottieNative2.d();
                    return;
                }
                return;
            case 10:
                wj9 wj9Var = (wj9) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                ArrayList arrayList5 = wj9Var.r;
                wj9Var.n.addAll(arrayList4);
                int size = arrayList4.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = arrayList4.get(i8);
                    i8++;
                    vj9 vj9Var = (vj9) obj3;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList5.size()) {
                            TLObject tLObject2 = ((vj9) arrayList5.get(i9)).a;
                            long j = 0;
                            long j2 = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = vj9Var.a;
                            if (tLObject3 instanceof TLRPC.Chat) {
                                j = -((TLRPC.Chat) tLObject3).id;
                            } else if (tLObject3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) tLObject3).id;
                            }
                            if (j2 != j) {
                                i9++;
                            } else if (vj9Var.c > 0) {
                                ((vj9) arrayList5.get(i9)).c = vj9Var.c;
                            }
                        } else {
                            arrayList5.add(vj9Var);
                        }
                    }
                }
                my2 my2Var = wj9Var.x;
                if (my2Var != null) {
                    my2Var.accept(arrayList4);
                }
                wj9Var.a();
                return;
            case 11:
                ql9 ql9Var = (ql9) obj2;
                nl9 nl9Var = (nl9) obj;
                ql9Var.getClass();
                ((ww5) ql9Var.w).c(nl9Var.a, true, 0.0f, 0.0f);
                nl9Var.X.c(false);
                ql9Var.Q = null;
                ql9Var.R = false;
                ql9Var.S = null;
                return;
            case 12:
                Runnable runnable = (Runnable) obj;
                dr9 dr9Var = ((fr9) obj2).d;
                if (dr9Var == null || !dr9Var.f) {
                    return;
                }
                dr9Var.a();
                runnable.run();
                return;
            case 13:
                fs9 fs9Var = (fs9) ((View[]) obj2)[0];
                fs9Var.b = null;
                fs9Var.c = (TLRPC.TL_reportResultChooseOption) obj;
                fs9Var.d = null;
                fs9Var.f.j3.O(false);
                return;
            case 14:
                fs9 fs9Var2 = (fs9) ((View[]) obj2)[0];
                fs9Var2.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj;
                fs9Var2.c = null;
                fs9Var2.d = null;
                fs9Var2.f.j3.O(false);
                return;
            case 15:
                ((fs9) ((View[]) obj2)[0]).b((TLRPC.TL_reportResultAddComment) obj);
                return;
            case 16:
                ((Runnable) obj2).run();
                ((b61) obj).c(uo6.M0(2131754481, null)).j();
                return;
            case 17:
                b61.b0((e) obj2).c(uo6.M0(2131754481, null)).j();
                cn.g3((qy9) obj);
                return;
            case 18:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    fpc.a().d.a(((ks9) obj2).h.a.b(v29.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 19:
                ((g65) obj).F0(((zt9) obj2).k0());
                return;
            case 20:
                Runnable runnable2 = (Runnable) obj;
                if (((g65) obj2).isShowing()) {
                    runnable2.run();
                    return;
                }
                return;
            case 21:
                zt9 zt9Var = (zt9) obj2;
                if (zt9Var.M == ((jg9) obj)) {
                    zt9Var.M = null;
                }
                zt9Var.i0();
                return;
            case 22:
                zt9 zt9Var2 = (zt9) obj2;
                zt9Var2.d.w((nt9) obj);
                zt9Var2.J0();
                return;
            case 23:
                ((i85) obj).a(qd5.c(((ct9) obj2).a) ? new ycd() : new x0c());
                return;
            case 24:
                ((js) obj2).l((Typeface) obj);
                return;
            case 25:
                ((g73) obj2).onResult((x45) obj);
                return;
            case 26:
                iv9 iv9Var = (iv9) obj2;
                TLObject tLObject4 = (TLObject) obj;
                iv9Var.a2 = false;
                iv9Var.b2 = 0;
                d81 d81Var = iv9Var.Z1;
                d81Var.setLoading(false);
                if (!(tLObject4 instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    cn.E3(4.0f, d81Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject4).result;
                if (richMessage == null) {
                    cn.E3(4.0f, d81Var, null);
                    return;
                }
                iv9Var.c2 = richMessage;
                iv9Var.W1.set(richMessage);
                d81Var.i(uo6.M0(2131754014, null), true, true);
                iv9Var.U0();
                jtc jtcVar = iv9Var.T1;
                if (jtcVar != null) {
                    jtcVar.O(true);
                    return;
                }
                return;
            case 27:
                az9 az9Var = (az9) obj2;
                Uri uri = (Uri) obj;
                try {
                    str = cn.V0(uri);
                } catch (Exception e4) {
                    rk4.g(e4, true);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    boolean t = bs1.t(str);
                    r0 = str;
                    break;
                }
                try {
                    query = az9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                } catch (Exception e5) {
                    e = e5;
                    str2 = null;
                    rk4.g(e, true);
                    if (TextUtils.isEmpty(str2)) {
                    }
                    String replace = str2.replace('/', '_').replace('\\', '_');
                    openInputStream = az9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    r0 = sQLitePreparedStatement;
                    if (TextUtils.isEmpty(r0)) {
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
                                    rk4.g(e, true);
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    String replace2 = str2.replace('/', '_').replace('\\', '_');
                                    openInputStream = az9Var.getContext().getContentResolver().openInputStream(uri);
                                    if (openInputStream == null) {
                                    }
                                    r0 = sQLitePreparedStatement;
                                    if (TextUtils.isEmpty(r0)) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "document_" + xwa.p();
                            }
                            String replace22 = str2.replace('/', '_').replace('\\', '_');
                            openInputStream = az9Var.getContext().getContentResolver().openInputStream(uri);
                            if (openInputStream == null) {
                                try {
                                    File file3 = new File(mk4.B(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                    try {
                                        cn.D(openInputStream, fileOutputStream2);
                                        fileOutputStream2.close();
                                        ?? absolutePath2 = file3.getAbsolutePath();
                                        openInputStream.close();
                                        sQLitePreparedStatement = absolutePath2;
                                    } finally {
                                    }
                                } finally {
                                }
                            } else if (openInputStream != null) {
                                openInputStream.close();
                            }
                            r0 = sQLitePreparedStatement;
                            if (TextUtils.isEmpty(r0) && bs1.t(r0)) {
                                cn.g3(new jg9(az9Var, r0, (byte) 28));
                                return;
                            }
                            return;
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
                openInputStream = az9Var.getContext().getContentResolver().openInputStream(uri);
                if (openInputStream == null) {
                }
                r0 = sQLitePreparedStatement;
                if (TextUtils.isEmpty(r0)) {
                    return;
                } else {
                    return;
                }
            case 28:
                ((az9) obj2).g2((String) obj);
                return;
            default:
                az9 az9Var2 = (az9) obj2;
                lx9 lx9Var = (lx9) obj;
                long j3 = lx9Var.a;
                int i10 = lx9Var.d;
                int i11 = lx9Var.c;
                ArrayList arrayList6 = az9Var2.w3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList6.size()) {
                        i12 = -1;
                    } else if (((mn0) arrayList6.get(i12)).a != j3) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    KeyEvent.Callback m = az9Var2.i3.m(i12);
                    if (m instanceof v2a) {
                        v2a v2aVar = (v2a) m;
                        v2aVar.A();
                        pw9 editText = v2aVar.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof i2a)) {
                        if (m instanceof wv9) {
                            pw9 captionEditText = ((wv9) m).getCaptionEditText();
                            captionEditText.P();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    i2a i2aVar = (i2a) m;
                    pw9 m2 = i2aVar.m(lx9Var.b);
                    if (m2 == null) {
                        m2 = i2aVar.m(0);
                    }
                    if (m2 != null) {
                        m2.P();
                        int length4 = m2.length();
                        m2.setSelection(Math.max(0, Math.min(i11, length4)), Math.max(0, Math.min(i10, length4)));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
