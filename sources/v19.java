// default package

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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v19(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:111|112|113|(3:160|161|(10:163|164|(2:155|156)|117|(1:119)|120|121|122|(1:(1:125))(7:127|128|129|130|131|132|133)|126))|115|(0)|117|(0)|120|121|122|(0)(0)|126) */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0298, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0299, code lost:
    
        yc4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0249 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0204 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0617  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        FileOutputStream fileOutputStream;
        y09 y09Var;
        TLRPC.Message message;
        String str;
        String str2;
        InputStream openInputStream;
        Cursor query;
        TLRPC.Document document;
        TLRPC.PhotoSize x;
        TLRPC.Photo photo;
        byte b = this.a;
        byte b2 = 2;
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
                z19 z19Var = (z19) obj2;
                Bitmap bitmap = (Bitmap) obj;
                File file = new File(gl.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                try {
                    z = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    bitmap.recycle();
                    if (z) {
                        gl.d3(new v19(z19Var, file, b2));
                        return;
                    }
                    return;
                } finally {
                }
            case 1:
                final z19 z19Var2 = (z19) obj2;
                q19 q19Var = (q19) obj;
                if (q19.d(z19Var2.getParentActivity())) {
                    q19Var.e();
                    rb rbVar = new rb((byte) 9);
                    final byte b3 = z ? (byte) 1 : (byte) 0;
                    gfc gfcVar = new gfc() { // from class: t19
                        @Override // gfc
                        public final void a(Object obj3) {
                            byte b4 = b3;
                            z19 z19Var3 = z19Var2;
                            switch (b4) {
                                case 0:
                                    String str4 = (String) obj3;
                                    if (z19Var3.getParentActivity() != null) {
                                        n01.u(z19Var3.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    n29 n29Var = z19Var3.d;
                                    if (n29Var != null && !z19Var3.isFinished) {
                                        n29Var.d1(R.drawable.msg_download, sc6.M0(2131746190, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    u98 u98Var = new u98(10, false, false, null);
                    u98Var.H = (byte) 1;
                    u98Var.I = false;
                    u98Var.y = false;
                    u98Var.W = new zm3((Object) rbVar, (Object) z19Var2, (Object) gfcVar, (byte) 25);
                    z19Var2.presentFragment(u98Var);
                    return;
                }
                return;
            case 2:
                final z19 z19Var3 = (z19) obj2;
                File file2 = (File) obj;
                Activity parentActivity = z19Var3.getParentActivity();
                if (parentActivity != null) {
                    String absolutePath = file2.getAbsolutePath();
                    String name = file2.getName();
                    final char c2 = c == true ? 1 : 0;
                    MediaController.h0(absolutePath, parentActivity, 0, name, "image/png", new gfc() { // from class: t19
                        @Override // gfc
                        public final void a(Object obj3) {
                            byte b4 = c2;
                            z19 z19Var32 = z19Var3;
                            switch (b4) {
                                case 0:
                                    String str4 = (String) obj3;
                                    if (z19Var32.getParentActivity() != null) {
                                        n01.u(z19Var32.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    n29 n29Var = z19Var32.d;
                                    if (n29Var != null && !z19Var32.isFinished) {
                                        n29Var.d1(R.drawable.msg_download, sc6.M0(2131746190, null), null);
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
                n29 n29Var = (n29) obj2;
                y09 y09Var2 = (y09) obj;
                z09 z09Var = n29Var.t0;
                if (z09Var.q == 2 && z09Var.o < 1.0f) {
                    z09Var.m = y09Var2;
                    n29Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                n29Var.r2 = n29.j(n29Var.p2, 0.03f, 0.005f);
                n29Var.p2 = currentAnimationTimeMillis;
                y09 y09Var3 = z09Var.m;
                if (y09Var3 == null) {
                    z09Var.m = y09Var2;
                    z09Var.n = null;
                    z09Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (z09Var.o < 1.0f && (y09Var = z09Var.n) != null) {
                    y09Var3 = y09Var;
                }
                z09Var.n = y09Var3;
                z09Var.m = y09Var2;
                z09Var.o = 0.0f;
                z09Var.q = i;
                z09Var.p = System.currentTimeMillis();
                boolean[] zArr = z09Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = z09Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        z09Var.G = i == 1;
                        return;
                    }
                }
                int i3 = z09Var.n.e;
                z09Var.s = new boolean[i3 * i3];
                z09Var.G = i == 1;
                return;
            case 4:
                ((gfc) obj2).a((y09) obj);
                return;
            case 5:
                i39 i39Var = (i39) obj;
                try {
                    try {
                        sQLitePreparedStatement = ((rg7) obj2).b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i39Var.a);
                        sQLitePreparedStatement.bindString(2, i39Var.b);
                        sQLitePreparedStatement.bindInteger(3, i39Var.c);
                        sQLitePreparedStatement.bindInteger(4, i39Var.f);
                        sQLitePreparedStatement.step();
                    } finally {
                        if (sQLitePreparedStatement == null) {
                            throw th;
                        }
                        sQLitePreparedStatement.dispose();
                    }
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 6:
                j39 j39Var = (j39) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = j39Var.b;
                int i4 = j39Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    ce7.s1(i4).j4(tL_messages_quickReplies.users, false);
                    ce7.s1(i4).c4(tL_messages_quickReplies.chats, false);
                    rg7.a0(i4).n1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i5 = 0; i5 < tL_messages_quickReplies.quick_replies.size(); i5++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i5);
                        i39 i39Var2 = new i39();
                        i39Var2.a = tL_quickReply.shortcut_id;
                        i39Var2.b = tL_quickReply.shortcut;
                        i39Var2.f = tL_quickReply.count;
                        i39Var2.d = tL_quickReply.top_message;
                        i39Var2.c = i5;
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
                            y57 y57Var = new y57(i4, message, false, true);
                            i39Var2.e = y57Var;
                            y57Var.r0(false);
                            i39Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList3.add(i39Var2);
                    }
                    arrayList = arrayList3;
                }
                j39Var.e = false;
                if (arrayList != null) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                j39Var.f = true;
                j39Var.l();
                ep7.f(i4).k(ep7.F1, new Object[0]);
                return;
            case 7:
                rg7 rg7Var = (rg7) obj;
                ArrayList arrayList4 = ((j39) obj2).b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = rg7Var.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                            i39 i39Var3 = (i39) arrayList4.get(i7);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, i39Var3.a);
                            sQLitePreparedStatement2.bindString(2, i39Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, i39Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, i39Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Throwable th) {
                    }
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 8:
                r39 r39Var = (r39) obj2;
                r39Var.b.add((String) obj);
                r39Var.invalidate();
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
                k59 k59Var = (k59) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = k59Var.r;
                k59Var.n.addAll(arrayList5);
                int size = arrayList5.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = arrayList5.get(i8);
                    i8++;
                    j59 j59Var = (j59) obj3;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList6.size()) {
                            TLObject tLObject2 = ((j59) arrayList6.get(i9)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = j59Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i9++;
                            } else if (j59Var.c > 0) {
                                ((j59) arrayList6.get(i9)).c = j59Var.c;
                            }
                        } else {
                            arrayList6.add(j59Var);
                        }
                    }
                }
                yt2 yt2Var = k59Var.x;
                if (yt2Var != null) {
                    yt2Var.accept(arrayList5);
                }
                k59Var.a();
                return;
            case 11:
                f79 f79Var = (f79) obj2;
                c79 c79Var = (c79) obj;
                f79Var.getClass();
                ((ol5) f79Var.w).c(c79Var.a, true, 0.0f, 0.0f);
                c79Var.X.c(false);
                f79Var.P = null;
                f79Var.Q = false;
                f79Var.R = null;
                return;
            case 12:
                Runnable runnable = (Runnable) obj;
                vc9 vc9Var = ((xc9) obj2).d;
                if (vc9Var == null || !vc9Var.f) {
                    return;
                }
                vc9Var.a();
                runnable.run();
                return;
            case 13:
                wd9 wd9Var = (wd9) ((View[]) obj2)[0];
                wd9Var.b = null;
                wd9Var.c = (TLRPC.TL_reportResultChooseOption) obj;
                wd9Var.d = null;
                wd9Var.f.g3.O(false);
                return;
            case 14:
                wd9 wd9Var2 = (wd9) ((View[]) obj2)[0];
                wd9Var2.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj;
                wd9Var2.c = null;
                wd9Var2.d = null;
                wd9Var2.f.g3.O(false);
                return;
            case 15:
                ((wd9) ((View[]) obj2)[0]).b((TLRPC.TL_reportResultAddComment) obj);
                return;
            case 16:
                ((xn1) obj2).run();
                ((e31) obj).c(sc6.M0(2131754481, null)).j();
                return;
            case 17:
                e31.b0((e) obj2).c(sc6.M0(2131754481, null)).j();
                gl.d3((ep9) obj);
                return;
            case 18:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    y7c.a().d.a(((be9) obj2).h.a.b(uo8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 19:
                ((gfc) obj).a(w25.c(((af9) obj2).a) ? new otc() : new ikb());
                return;
            case 20:
                ((iq) obj2).h((Typeface) obj);
                return;
            case 21:
                ((q23) obj2).onResult((yv4) obj);
                return;
            case 22:
                fh9 fh9Var = (fh9) obj2;
                TLObject tLObject4 = (TLObject) obj;
                fh9Var.b2 = false;
                fh9Var.c2 = 0;
                d51 d51Var = fh9Var.a2;
                d51Var.setLoading(false);
                if (!(tLObject4 instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    gl.B3(4.0f, d51Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject4).result;
                if (richMessage == null) {
                    gl.B3(4.0f, d51Var, null);
                    return;
                }
                fh9Var.d2 = richMessage;
                fh9Var.X1.set(richMessage);
                d51Var.i(sc6.M0(2131754046, null), true, true);
                fh9Var.Z0();
                ccc cccVar = fh9Var.U1;
                if (cccVar != null) {
                    cccVar.O(true);
                    return;
                }
                return;
            case 23:
                xk9 xk9Var = (xk9) obj2;
                Uri uri = (Uri) obj;
                try {
                    str = gl.T0(uri);
                } catch (Exception e4) {
                    yc4.g(e4, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !dp1.t(str)) {
                    try {
                        query = xk9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e5) {
                        e = e5;
                        str2 = null;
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
                                        yc4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = xk9Var.getContext().getContentResolver().openInputStream(uri);
                                        if (openInputStream != null) {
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
                                    str2 = "document_" + kha.p();
                                }
                                String replace2 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = xk9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream != null) {
                                    try {
                                        File file3 = new File(tc4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace2);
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
                    String replace22 = str2.replace('/', '_').replace('\\', '_');
                    openInputStream = xk9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream != null) {
                    }
                    str = str3;
                }
                if (TextUtils.isEmpty(str) || !dp1.t(str)) {
                    return;
                }
                gl.d3(new v19(xk9Var, str, (byte) 24));
                return;
            case 24:
                ((xk9) obj2).a2((String) obj);
                return;
            case 25:
                xk9 xk9Var2 = (xk9) obj2;
                hj9 hj9Var = (hj9) obj;
                long j2 = hj9Var.a;
                int i10 = hj9Var.d;
                int i11 = hj9Var.c;
                ArrayList arrayList7 = xk9Var2.t3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList7.size()) {
                        i12 = -1;
                    } else if (((mk0) arrayList7.get(i12)).a != j2) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    View m = xk9Var2.f3.m(i12);
                    if (m instanceof so9) {
                        so9 so9Var = (so9) m;
                        so9Var.A();
                        mi9 editText = so9Var.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof fo9)) {
                        if (m instanceof th9) {
                            mi9 captionEditText = ((th9) m).getCaptionEditText();
                            captionEditText.O();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    fo9 fo9Var = (fo9) m;
                    mi9 n = fo9Var.n(hj9Var.b);
                    if (n == null) {
                        n = fo9Var.n(0);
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
            case 26:
                mk0 mk0Var = (mk0) obj;
                View F1 = mk0Var != null ? ((ok9) obj2).e.F1(mk0Var) : null;
                if (F1 instanceof so9) {
                    so9 so9Var2 = (so9) F1;
                    so9Var2.A();
                    so9Var2.getEditText().setSelection(so9Var2.getEditText().length());
                    return;
                }
                return;
            case 27:
                am9 am9Var = (am9) obj2;
                TLObject tLObject5 = (TLObject) obj;
                boolean z2 = am9Var.e;
                boolean z3 = am9Var.d;
                zl9 zl9Var = am9Var.s;
                if (am9Var.x) {
                    return;
                }
                am9Var.E = 0;
                if (am9Var.c || z3 || z2) {
                    if ((tLObject5 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject5).document) != null) {
                        if (!z2) {
                            if (z3) {
                                am9Var.y = true;
                                am9Var.e();
                                zl9Var.f(document);
                                return;
                            } else {
                                am9Var.y = true;
                                am9Var.e();
                                zl9Var.d(document);
                                return;
                            }
                        }
                        int i13 = am9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            am9Var.y = true;
                            am9Var.e();
                            zl9Var.a();
                            return;
                        }
                        am9Var.y = true;
                        am9Var.e();
                        if (!TextUtils.isEmpty(am9Var.G) && y57.W2(document) && (x = tc4.x(document.thumbs, ep7.q5, false, null, false)) != null) {
                            tc4.H(i13).f0(am9Var.G, x);
                            File file4 = new File(am9Var.G);
                            tc4.H(i13);
                            gl.F(file4, tc4.K(x, null, true, true));
                        }
                        zl9Var.e(document);
                        return;
                    }
                } else if ((tLObject5 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject5).photo) != null) {
                    am9Var.y = true;
                    am9Var.e();
                    zl9Var.c(photo);
                    return;
                }
                am9Var.y = true;
                am9Var.e();
                zl9Var.a();
                return;
            case 28:
                am9 am9Var2 = (am9) obj2;
                String str4 = (String) obj;
                if (am9Var2.x || am9Var2.y) {
                    return;
                }
                am9Var2.a(str4);
                return;
            default:
                io9 m2 = ((fo9) obj2).w.m((TL_iv.pageTableCell) obj);
                if (m2 != null) {
                    mi9 mi9Var = m2.a;
                    mi9Var.O();
                    mi9Var.setSelection(mi9Var.length());
                    return;
                }
                return;
        }
    }
}
