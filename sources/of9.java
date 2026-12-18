// default package

import android.app.Activity;
import android.database.Cursor;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class of9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ of9(Object obj, Object obj2, byte b) {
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
    
        pj4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:322:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v114 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v90, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v99, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        re9 re9Var;
        TLRPC.Message message;
        String str;
        String str2;
        ?? r0;
        InputStream openInputStream;
        Cursor query;
        byte b = this.a;
        boolean z = true;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final tf9 tf9Var = (tf9) obj2;
                jf9 jf9Var = (jf9) obj;
                if (jf9.d(tf9Var.getParentActivity())) {
                    jf9Var.e();
                    vb vbVar = new vb((byte) 9);
                    final boolean z3 = z2 ? 1 : 0;
                    yvc yvcVar = new yvc() { // from class: mf9
                        @Override // yvc
                        public final void a(Object obj3) {
                            byte b2 = z3;
                            tf9 tf9Var2 = tf9Var;
                            switch (b2) {
                                case 0:
                                    String str3 = (String) obj3;
                                    if (tf9Var2.getParentActivity() != null) {
                                        l21.u(tf9Var2.getParentActivity(), str3);
                                        break;
                                    }
                                    break;
                                default:
                                    hg9 hg9Var = tf9Var2.d;
                                    if (hg9Var != null && !tf9Var2.isFinished) {
                                        hg9Var.d1(R.drawable.msg_download, on6.M0(2131746077, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    fn8 fn8Var = new fn8(10, false, false, null);
                    fn8Var.M = (byte) 1;
                    fn8Var.N = false;
                    fn8Var.I = false;
                    fn8Var.b0 = new e29(vbVar, tf9Var, yvcVar, false, (byte) 1);
                    tf9Var.presentFragment(fn8Var);
                    return;
                }
                return;
            case 1:
                final tf9 tf9Var2 = (tf9) obj2;
                File file = (File) obj;
                Activity parentActivity = tf9Var2.getParentActivity();
                if (parentActivity != null) {
                    String absolutePath = file.getAbsolutePath();
                    String name = file.getName();
                    final boolean z4 = z ? 1 : 0;
                    MediaController.b0(absolutePath, parentActivity, 0, name, "image/png", new yvc() { // from class: mf9
                        @Override // yvc
                        public final void a(Object obj3) {
                            byte b2 = z4;
                            tf9 tf9Var22 = tf9Var2;
                            switch (b2) {
                                case 0:
                                    String str3 = (String) obj3;
                                    if (tf9Var22.getParentActivity() != null) {
                                        l21.u(tf9Var22.getParentActivity(), str3);
                                        break;
                                    }
                                    break;
                                default:
                                    hg9 hg9Var = tf9Var22.d;
                                    if (hg9Var != null && !tf9Var22.isFinished) {
                                        hg9Var.d1(R.drawable.msg_download, on6.M0(2131746077, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 2:
                hg9 hg9Var = (hg9) obj2;
                re9 re9Var2 = (re9) obj;
                se9 se9Var = hg9Var.w0;
                if (se9Var.q == 2 && se9Var.o < 1.0f) {
                    se9Var.m = re9Var2;
                    hg9Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                hg9Var.u2 = hg9.j(hg9Var.s2, 0.03f, 0.005f);
                hg9Var.s2 = currentAnimationTimeMillis;
                re9 re9Var3 = se9Var.m;
                if (re9Var3 == null) {
                    se9Var.m = re9Var2;
                    se9Var.n = null;
                    se9Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (se9Var.o < 1.0f && (re9Var = se9Var.n) != null) {
                    re9Var3 = re9Var;
                }
                se9Var.n = re9Var3;
                se9Var.m = re9Var2;
                se9Var.o = 0.0f;
                se9Var.q = i;
                se9Var.p = System.currentTimeMillis();
                boolean[] zArr = se9Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = se9Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        se9Var.G = i == 1;
                        return;
                    }
                }
                int i3 = se9Var.n.e;
                se9Var.s = new boolean[i3 * i3];
                se9Var.G = i == 1;
                return;
            case 3:
                ((yvc) obj2).a((re9) obj);
                return;
            case 4:
                ah9 ah9Var = (ah9) obj;
                try {
                    try {
                        sQLitePreparedStatement = ((sr7) obj2).b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, ah9Var.a);
                        sQLitePreparedStatement.bindString(2, ah9Var.b);
                        sQLitePreparedStatement.bindInteger(3, ah9Var.c);
                        sQLitePreparedStatement.bindInteger(4, ah9Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        pj4.g(e, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 5:
                bh9 bh9Var = (bh9) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = bh9Var.b;
                int i4 = bh9Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    ep7.s1(i4).k4(tL_messages_quickReplies.users, false);
                    ep7.s1(i4).d4(tL_messages_quickReplies.chats, false);
                    sr7.a0(i4).q1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList2 = new ArrayList();
                    for (int i5 = 0; i5 < tL_messages_quickReplies.quick_replies.size(); i5++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i5);
                        ah9 ah9Var2 = new ah9();
                        ah9Var2.a = tL_quickReply.shortcut_id;
                        ah9Var2.b = tL_quickReply.shortcut;
                        ah9Var2.f = tL_quickReply.count;
                        ah9Var2.d = tL_quickReply.top_message;
                        ah9Var2.c = i5;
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
                            ug7 ug7Var = new ug7(i4, message, false, true);
                            ah9Var2.e = ug7Var;
                            ug7Var.r0(false);
                            ah9Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList2.add(ah9Var2);
                    }
                    sQLitePreparedStatement = arrayList2;
                }
                bh9Var.e = false;
                if (sQLitePreparedStatement != null) {
                    arrayList.clear();
                    arrayList.addAll(sQLitePreparedStatement);
                }
                bh9Var.f = true;
                bh9Var.l();
                v18.f(i4).k(v18.H1, new Object[0]);
                return;
            case 6:
                sr7 sr7Var = (sr7) obj;
                ArrayList arrayList3 = ((bh9) obj2).b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = sr7Var.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            ah9 ah9Var3 = (ah9) arrayList3.get(i7);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindInteger(1, ah9Var3.a);
                            sQLitePreparedStatement.bindString(2, ah9Var3.b);
                            sQLitePreparedStatement.bindInteger(3, ah9Var3.c);
                            sQLitePreparedStatement.bindInteger(4, ah9Var3.f);
                            sQLitePreparedStatement.step();
                        }
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } catch (Throwable th2) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th2;
                }
            case 7:
                jh9 jh9Var = (jh9) obj2;
                jh9Var.b.add((String) obj);
                jh9Var.invalidate();
                return;
            case 8:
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
            case 9:
                cj9 cj9Var = (cj9) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                ArrayList arrayList5 = cj9Var.r;
                cj9Var.n.addAll(arrayList4);
                int size = arrayList4.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = arrayList4.get(i8);
                    i8++;
                    bj9 bj9Var = (bj9) obj3;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList5.size()) {
                            TLObject tLObject2 = ((bj9) arrayList5.get(i9)).a;
                            long j = 0;
                            long j2 = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = bj9Var.a;
                            if (tLObject3 instanceof TLRPC.Chat) {
                                j = -((TLRPC.Chat) tLObject3).id;
                            } else if (tLObject3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) tLObject3).id;
                            }
                            if (j2 != j) {
                                i9++;
                            } else if (bj9Var.c > 0) {
                                ((bj9) arrayList5.get(i9)).c = bj9Var.c;
                            }
                        } else {
                            arrayList5.add(bj9Var);
                        }
                    }
                }
                lx2 lx2Var = cj9Var.x;
                if (lx2Var != null) {
                    lx2Var.accept(arrayList4);
                }
                cj9Var.a();
                return;
            case 10:
                wk9 wk9Var = (wk9) obj2;
                tk9 tk9Var = (tk9) obj;
                wk9Var.getClass();
                ((tv5) wk9Var.w).c(tk9Var.a, true, 0.0f, 0.0f);
                tk9Var.X.c(false);
                wk9Var.Q = null;
                wk9Var.R = false;
                wk9Var.S = null;
                return;
            case 11:
                Runnable runnable = (Runnable) obj;
                lq9 lq9Var = ((nq9) obj2).d;
                if (lq9Var == null || !lq9Var.f) {
                    return;
                }
                lq9Var.a();
                runnable.run();
                return;
            case 12:
                nr9 nr9Var = (nr9) ((View[]) obj2)[0];
                nr9Var.b = null;
                nr9Var.c = (TLRPC.TL_reportResultChooseOption) obj;
                nr9Var.d = null;
                nr9Var.f.k3.O(false);
                return;
            case 13:
                nr9 nr9Var2 = (nr9) ((View[]) obj2)[0];
                nr9Var2.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj;
                nr9Var2.c = null;
                nr9Var2.d = null;
                nr9Var2.f.k3.O(false);
                return;
            case 14:
                ((nr9) ((View[]) obj2)[0]).b((TLRPC.TL_reportResultAddComment) obj);
                return;
            case 15:
                ((Runnable) obj2).run();
                ((d51) obj).c(on6.M0(2131754481, null)).j();
                return;
            case 16:
                d51.b0((e) obj2).c(on6.M0(2131754481, null)).j();
                cm.f3((ay9) obj);
                return;
            case 17:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    ioc.a().d.a(((sr9) obj2).h.a.b(i29.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 18:
                ((c55) obj).D0(((it9) obj2).k0());
                return;
            case 19:
                Runnable runnable2 = (Runnable) obj;
                if (((c55) obj2).isShowing()) {
                    runnable2.run();
                    return;
                }
                return;
            case 20:
                it9 it9Var = (it9) obj2;
                if (it9Var.M == ((of9) obj)) {
                    it9Var.M = null;
                }
                it9Var.i0();
                return;
            case 21:
                it9 it9Var2 = (it9) obj2;
                it9Var2.d.w((xs9) obj);
                it9Var2.L0();
                return;
            case 22:
                ((v18) obj2).n((hs9) obj, v18.I3);
                return;
            case 23:
                ((c75) obj).a(lc5.c(((ms9) obj2).a) ? new vbd() : new c0c());
                return;
            case 24:
                ((jr) obj2).l((Typeface) obj);
                return;
            case 25:
                ((e63) obj2).onResult((v35) obj);
                return;
            case 26:
                ru9 ru9Var = (ru9) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ru9Var.a2 = false;
                ru9Var.b2 = 0;
                f71 f71Var = ru9Var.Z1;
                f71Var.setLoading(false);
                if (!(tLObject4 instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    cm.D3(4.0f, f71Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject4).result;
                if (richMessage == null) {
                    cm.D3(4.0f, f71Var, null);
                    return;
                }
                ru9Var.c2 = richMessage;
                ru9Var.W1.set(richMessage);
                f71Var.i(on6.M0(2131754046, null), true, true);
                ru9Var.T0();
                ksc kscVar = ru9Var.T1;
                if (kscVar != null) {
                    kscVar.O(true);
                    return;
                }
                return;
            case 27:
                ky9 ky9Var = (ky9) obj2;
                Uri uri = (Uri) obj;
                try {
                    str = cm.U0(uri);
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    boolean t = fr1.t(str);
                    r0 = str;
                    break;
                }
                try {
                    query = ky9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                } catch (Exception e4) {
                    e = e4;
                    str2 = null;
                    pj4.g(e, true);
                    if (TextUtils.isEmpty(str2)) {
                    }
                    String replace = str2.replace('/', '_').replace('\\', '_');
                    openInputStream = ky9Var.getContext().getContentResolver().openInputStream(uri);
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
                                } catch (Exception e5) {
                                    e = e5;
                                    pj4.g(e, true);
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    String replace2 = str2.replace('/', '_').replace('\\', '_');
                                    openInputStream = ky9Var.getContext().getContentResolver().openInputStream(uri);
                                    if (openInputStream == null) {
                                    }
                                    r0 = sQLitePreparedStatement;
                                    if (TextUtils.isEmpty(r0)) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "document_" + hwa.p();
                            }
                            String replace22 = str2.replace('/', '_').replace('\\', '_');
                            openInputStream = ky9Var.getContext().getContentResolver().openInputStream(uri);
                            if (openInputStream == null) {
                                try {
                                    File file2 = new File(kj4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        cm.D(openInputStream, fileOutputStream);
                                        fileOutputStream.close();
                                        ?? absolutePath2 = file2.getAbsolutePath();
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
                            if (TextUtils.isEmpty(r0) && fr1.t(r0)) {
                                cm.f3(new of9(ky9Var, r0, (byte) 28));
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
                openInputStream = ky9Var.getContext().getContentResolver().openInputStream(uri);
                if (openInputStream == null) {
                }
                r0 = sQLitePreparedStatement;
                if (TextUtils.isEmpty(r0)) {
                    return;
                } else {
                    return;
                }
            case 28:
                ((ky9) obj2).e2((String) obj);
                return;
            default:
                ky9 ky9Var2 = (ky9) obj2;
                uw9 uw9Var = (uw9) obj;
                long j3 = uw9Var.a;
                int i10 = uw9Var.d;
                int i11 = uw9Var.c;
                ArrayList arrayList6 = ky9Var2.x3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList6.size()) {
                        i12 = -1;
                    } else if (((mm0) arrayList6.get(i12)).a != j3) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    KeyEvent.Callback m = ky9Var2.j3.m(i12);
                    if (m instanceof g2a) {
                        g2a g2aVar = (g2a) m;
                        g2aVar.A();
                        yv9 editText = g2aVar.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof t1a)) {
                        if (m instanceof ev9) {
                            yv9 captionEditText = ((ev9) m).getCaptionEditText();
                            captionEditText.P();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    t1a t1aVar = (t1a) m;
                    yv9 m2 = t1aVar.m(uw9Var.b);
                    if (m2 == null) {
                        m2 = t1aVar.m(0);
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
