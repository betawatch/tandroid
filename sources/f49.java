// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.database.Cursor;
import android.graphics.Bitmap;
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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f49(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:106|107|108|(3:155|156|(10:158|159|(2:150|151)|112|(1:114)|115|116|117|(1:(1:120))(7:122|123|124|125|126|127|128)|121))|110|(0)|112|(0)|115|116|117|(0)(0)|121) */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x027f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0280, code lost:
    
        ae4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0230 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x05fe  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        FileOutputStream fileOutputStream;
        i39 i39Var;
        TLRPC.Message message;
        String str;
        String str2;
        InputStream openInputStream;
        Cursor query;
        TLRPC.Document document;
        TLRPC.PhotoSize x;
        TLRPC.Photo photo;
        byte b = this.a;
        byte b2 = 3;
        char c = 1;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r9 = null;
        r9 = null;
        String str3 = null;
        r9 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        ArrayList arrayList = null;
        sQLitePreparedStatement = null;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((j49) obj2).a0((AnimatorSet) obj);
                return;
            case 1:
                j49 j49Var = (j49) obj2;
                Bitmap bitmap = (Bitmap) obj;
                File file = new File(gl.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                try {
                    z = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    bitmap.recycle();
                    if (z) {
                        gl.d3(new f49(j49Var, file, b2));
                        return;
                    }
                    return;
                } finally {
                }
            case 2:
                final j49 j49Var2 = (j49) obj2;
                a49 a49Var = (a49) obj;
                if (a49.d(j49Var2.getParentActivity())) {
                    a49Var.e();
                    rb rbVar = new rb((byte) 9);
                    final byte b3 = z ? (byte) 1 : (byte) 0;
                    shc shcVar = new shc() { // from class: d49
                        @Override // shc
                        public final void a(Object obj3) {
                            byte b4 = b3;
                            j49 j49Var3 = j49Var2;
                            switch (b4) {
                                case 0:
                                    String str4 = (String) obj3;
                                    if (j49Var3.getParentActivity() != null) {
                                        y01.u(j49Var3.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    x49 x49Var = j49Var3.d;
                                    if (x49Var != null && !j49Var3.isFinished) {
                                        x49Var.d1(R.drawable.msg_download, ve6.M0(2131746190, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    fc8 fc8Var = new fc8(10, false, false, null);
                    fc8Var.J = (byte) 1;
                    fc8Var.K = false;
                    fc8Var.F = false;
                    fc8Var.Y = new vn3((Object) rbVar, (Object) j49Var2, (Object) shcVar, (byte) 26);
                    j49Var2.presentFragment(fc8Var);
                    return;
                }
                return;
            case 3:
                final j49 j49Var3 = (j49) obj2;
                File file2 = (File) obj;
                Activity parentActivity = j49Var3.getParentActivity();
                if (parentActivity != null) {
                    String absolutePath = file2.getAbsolutePath();
                    String name = file2.getName();
                    final char c2 = c == true ? 1 : 0;
                    MediaController.g0(absolutePath, parentActivity, 0, name, "image/png", new shc() { // from class: d49
                        @Override // shc
                        public final void a(Object obj3) {
                            byte b4 = c2;
                            j49 j49Var32 = j49Var3;
                            switch (b4) {
                                case 0:
                                    String str4 = (String) obj3;
                                    if (j49Var32.getParentActivity() != null) {
                                        y01.u(j49Var32.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    x49 x49Var = j49Var32.d;
                                    if (x49Var != null && !j49Var32.isFinished) {
                                        x49Var.d1(R.drawable.msg_download, ve6.M0(2131746190, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 4:
                x49 x49Var = (x49) obj2;
                i39 i39Var2 = (i39) obj;
                j39 j39Var = x49Var.t0;
                if (j39Var.q == 2 && j39Var.o < 1.0f) {
                    j39Var.m = i39Var2;
                    x49Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                x49Var.r2 = x49.j(x49Var.p2, 0.03f, 0.005f);
                x49Var.p2 = currentAnimationTimeMillis;
                i39 i39Var3 = j39Var.m;
                if (i39Var3 == null) {
                    j39Var.m = i39Var2;
                    j39Var.n = null;
                    j39Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (j39Var.o < 1.0f && (i39Var = j39Var.n) != null) {
                    i39Var3 = i39Var;
                }
                j39Var.n = i39Var3;
                j39Var.m = i39Var2;
                j39Var.o = 0.0f;
                j39Var.q = i;
                j39Var.p = System.currentTimeMillis();
                boolean[] zArr = j39Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = j39Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        j39Var.G = i == 1;
                        return;
                    }
                }
                int i3 = j39Var.n.e;
                j39Var.s = new boolean[i3 * i3];
                j39Var.G = i == 1;
                return;
            case 5:
                ((shc) obj2).a((i39) obj);
                return;
            case 6:
                q59 q59Var = (q59) obj;
                try {
                    try {
                        sQLitePreparedStatement = ((vi7) obj2).b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, q59Var.a);
                        sQLitePreparedStatement.bindString(2, q59Var.b);
                        sQLitePreparedStatement.bindInteger(3, q59Var.c);
                        sQLitePreparedStatement.bindInteger(4, q59Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } finally {
                }
            case 7:
                r59 r59Var = (r59) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = r59Var.b;
                int i4 = r59Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    fg7.s1(i4).j4(tL_messages_quickReplies.users, false);
                    fg7.s1(i4).c4(tL_messages_quickReplies.chats, false);
                    vi7.a0(i4).n1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i5 = 0; i5 < tL_messages_quickReplies.quick_replies.size(); i5++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i5);
                        q59 q59Var2 = new q59();
                        q59Var2.a = tL_quickReply.shortcut_id;
                        q59Var2.b = tL_quickReply.shortcut;
                        q59Var2.f = tL_quickReply.count;
                        q59Var2.d = tL_quickReply.top_message;
                        q59Var2.c = i5;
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
                            a87 a87Var = new a87(i4, message, false, true);
                            q59Var2.e = a87Var;
                            a87Var.r0(false);
                            q59Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList3.add(q59Var2);
                    }
                    arrayList = arrayList3;
                }
                r59Var.e = false;
                if (arrayList != null) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                r59Var.f = true;
                r59Var.l();
                nr7.f(i4).k(nr7.F1, new Object[0]);
                return;
            case 8:
                vi7 vi7Var = (vi7) obj;
                ArrayList arrayList4 = ((r59) obj2).b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = vi7Var.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                            q59 q59Var3 = (q59) arrayList4.get(i7);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, q59Var3.a);
                            sQLitePreparedStatement2.bindString(2, q59Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, q59Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, q59Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        ae4.g(e3, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } finally {
                }
            case 9:
                z59 z59Var = (z59) obj2;
                z59Var.b.add((String) obj);
                z59Var.invalidate();
                return;
            case 10:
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
            case 11:
                s79 s79Var = (s79) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = s79Var.r;
                s79Var.n.addAll(arrayList5);
                int size = arrayList5.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = arrayList5.get(i8);
                    i8++;
                    r79 r79Var = (r79) obj3;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList6.size()) {
                            TLObject tLObject2 = ((r79) arrayList6.get(i9)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = r79Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i9++;
                            } else if (r79Var.c > 0) {
                                ((r79) arrayList6.get(i9)).c = r79Var.c;
                            }
                        } else {
                            arrayList6.add(r79Var);
                        }
                    }
                }
                su2 su2Var = s79Var.x;
                if (su2Var != null) {
                    su2Var.accept(arrayList5);
                }
                s79Var.a();
                return;
            case 12:
                n99 n99Var = (n99) obj2;
                k99 k99Var = (k99) obj;
                n99Var.getClass();
                ((qn5) n99Var.w).c(k99Var.a, true, 0.0f, 0.0f);
                k99Var.X.c(false);
                n99Var.P = null;
                n99Var.Q = false;
                n99Var.R = null;
                return;
            case 13:
                Runnable runnable = (Runnable) obj;
                gf9 gf9Var = ((if9) obj2).d;
                if (gf9Var == null || !gf9Var.f) {
                    return;
                }
                gf9Var.a();
                runnable.run();
                return;
            case 14:
                hg9 hg9Var = (hg9) ((View[]) obj2)[0];
                hg9Var.b = null;
                hg9Var.c = (TLRPC.TL_reportResultChooseOption) obj;
                hg9Var.d = null;
                hg9Var.f.g3.O(false);
                return;
            case 15:
                hg9 hg9Var2 = (hg9) ((View[]) obj2)[0];
                hg9Var2.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj;
                hg9Var2.c = null;
                hg9Var2.d = null;
                hg9Var2.f.g3.O(false);
                return;
            case 16:
                ((hg9) ((View[]) obj2)[0]).b((TLRPC.TL_reportResultAddComment) obj);
                return;
            case 17:
                ((Runnable) obj2).run();
                ((p31) obj).c(ve6.M0(2131754481, null)).j();
                return;
            case 18:
                p31.b0((e) obj2).c(ve6.M0(2131754481, null)).j();
                gl.d3((iq9) obj);
                return;
            case 19:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    kac.a().d.a(((mg9) obj2).h.a.b(gr8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 20:
                ((shc) obj).a(p45.c(((lh9) obj2).a) ? new cwc() : new vmb());
                return;
            case 21:
                ((hq) obj2).k((Typeface) obj);
                return;
            case 22:
                ((l33) obj2).onResult((qx4) obj);
                return;
            case 23:
                qj9 qj9Var = (qj9) obj2;
                TLObject tLObject4 = (TLObject) obj;
                qj9Var.X1 = false;
                qj9Var.Y1 = 0;
                o51 o51Var = qj9Var.W1;
                o51Var.setLoading(false);
                if (!(tLObject4 instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    gl.B3(4.0f, o51Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject4).result;
                if (richMessage == null) {
                    gl.B3(4.0f, o51Var, null);
                    return;
                }
                qj9Var.Z1 = richMessage;
                qj9Var.T1.set(richMessage);
                o51Var.i(ve6.M0(2131754046, null), true, true);
                qj9Var.T0();
                oec oecVar = qj9Var.Q1;
                if (oecVar != null) {
                    oecVar.O(true);
                    return;
                }
                return;
            case 24:
                hn9 hn9Var = (hn9) obj2;
                Uri uri = (Uri) obj;
                try {
                    str = gl.T0(uri);
                } catch (Exception e4) {
                    ae4.g(e4, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !pp1.t(str)) {
                    try {
                        query = hn9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e5) {
                        e = e5;
                        str2 = null;
                        ae4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = hn9Var.getContext().getContentResolver().openInputStream(uri);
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
                                        ae4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = hn9Var.getContext().getContentResolver().openInputStream(uri);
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
                                    str2 = "document_" + vja.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = hn9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file3 = new File(vd4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                        try {
                                            gl.D(openInputStream, fileOutputStream2);
                                            fileOutputStream2.close();
                                            String absolutePath2 = file3.getAbsolutePath();
                                            openInputStream.close();
                                            str3 = absolutePath2;
                                        } finally {
                                        }
                                    } finally {
                                    }
                                } else if (openInputStream != null) {
                                    openInputStream.close();
                                }
                                str = str3;
                            }
                        } finally {
                        }
                    }
                    str2 = null;
                    if (query != null) {
                    }
                    if (TextUtils.isEmpty(str2)) {
                    }
                    String replace222 = str2.replace('/', '_').replace('\\', '_');
                    openInputStream = hn9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = str3;
                }
                if (TextUtils.isEmpty(str) || !pp1.t(str)) {
                    return;
                }
                gl.d3(new f49(hn9Var, str, (byte) 25));
                return;
            case 25:
                ((hn9) obj2).d2((String) obj);
                return;
            case 26:
                hn9 hn9Var2 = (hn9) obj2;
                rl9 rl9Var = (rl9) obj;
                long j2 = rl9Var.a;
                int i10 = rl9Var.d;
                int i11 = rl9Var.c;
                ArrayList arrayList7 = hn9Var2.t3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList7.size()) {
                        i12 = -1;
                    } else if (((xk0) arrayList7.get(i12)).a != j2) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    View m = hn9Var2.f3.m(i12);
                    if (m instanceof dr9) {
                        dr9 dr9Var = (dr9) m;
                        dr9Var.A();
                        wk9 editText = dr9Var.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof qq9)) {
                        if (m instanceof dk9) {
                            wk9 captionEditText = ((dk9) m).getCaptionEditText();
                            captionEditText.O();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    qq9 qq9Var = (qq9) m;
                    wk9 n = qq9Var.n(rl9Var.b);
                    if (n == null) {
                        n = qq9Var.n(0);
                    }
                    if (n != null) {
                        n.O();
                        int length4 = n.length();
                        n.setSelection(Math.max(0, Math.min(i11, length4)), Math.max(0, Math.min(i10, length4)));
                        return;
                    }
                    return;
                }
                return;
            case 27:
                xk0 xk0Var = (xk0) obj;
                View I1 = xk0Var != null ? ((ym9) obj2).e.I1(xk0Var) : null;
                if (I1 instanceof dr9) {
                    dr9 dr9Var2 = (dr9) I1;
                    dr9Var2.A();
                    dr9Var2.getEditText().setSelection(dr9Var2.getEditText().length());
                    return;
                }
                return;
            case 28:
                ko9 ko9Var = (ko9) obj2;
                TLObject tLObject5 = (TLObject) obj;
                boolean z2 = ko9Var.e;
                boolean z3 = ko9Var.d;
                jo9 jo9Var = ko9Var.s;
                if (ko9Var.x) {
                    return;
                }
                ko9Var.E = 0;
                if (ko9Var.c || z3 || z2) {
                    if ((tLObject5 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject5).document) != null) {
                        if (!z2) {
                            if (z3) {
                                ko9Var.y = true;
                                ko9Var.e();
                                jo9Var.f(document);
                                return;
                            } else {
                                ko9Var.y = true;
                                ko9Var.e();
                                jo9Var.d(document);
                                return;
                            }
                        }
                        int i13 = ko9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            ko9Var.y = true;
                            ko9Var.e();
                            jo9Var.a();
                            return;
                        }
                        ko9Var.y = true;
                        ko9Var.e();
                        if (!TextUtils.isEmpty(ko9Var.G) && a87.W2(document) && (x = vd4.x(document.thumbs, nr7.q5, false, null, false)) != null) {
                            vd4.H(i13).g0(ko9Var.G, x);
                            File file4 = new File(ko9Var.G);
                            vd4.H(i13);
                            gl.F(file4, vd4.L(x, null, true, true));
                        }
                        jo9Var.e(document);
                        return;
                    }
                } else if ((tLObject5 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject5).photo) != null) {
                    ko9Var.y = true;
                    ko9Var.e();
                    jo9Var.c(photo);
                    return;
                }
                ko9Var.y = true;
                ko9Var.e();
                jo9Var.a();
                return;
            default:
                ko9 ko9Var2 = (ko9) obj2;
                String str4 = (String) obj;
                if (ko9Var2.x || ko9Var2.y) {
                    return;
                }
                ko9Var2.a(str4);
                return;
        }
    }
}
