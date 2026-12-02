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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b49(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:98|99|100|(3:147|148|(10:150|151|(2:142|143)|104|(1:106)|107|108|109|(1:(1:112))(7:114|115|116|117|118|119|120)|113))|102|(0)|104|(0)|107|108|109|(0)(0)|113) */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0288, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0289, code lost:
    
        zd4.g(r0, true);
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
        j39 j39Var;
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
                f87 f87Var = (f87) this.b;
                jl4 jl4Var = (jl4) this.c;
                d49 d49Var = (d49) f87Var.b;
                if (d49Var.m0 || d49Var.W || d49Var.V) {
                    return;
                }
                d49Var.m0 = true;
                d49Var.i0 = false;
                d49Var.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) jl4Var.c;
                r12 = pointFArr.length < 3 ? (byte) 0 : (byte) 1;
                if (r12 != 0) {
                    d49Var.n0 = pointFArr;
                    d49Var.invalidate();
                }
                gl.e3(new yr8(d49Var, jl4Var, b), r12 != 0 ? 450L : 0L);
                return;
            case 1:
                ((l49) this.b).b0((AnimatorSet) this.c);
                return;
            case 2:
                l49 l49Var = (l49) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                File file = new File(gl.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        z = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                bitmap.recycle();
                if (z) {
                    gl.d3(new b49(l49Var, file, b3));
                    return;
                }
                return;
            case 3:
                final l49 l49Var2 = (l49) this.b;
                d49 d49Var2 = (d49) this.c;
                if (d49.d(l49Var2.getParentActivity())) {
                    d49Var2.e();
                    rb rbVar = new rb((byte) 9);
                    final byte b4 = z ? (byte) 1 : (byte) 0;
                    vhc vhcVar = new vhc() { // from class: g49
                        @Override // vhc
                        public final void a(Object obj) {
                            byte b5 = b4;
                            l49 l49Var3 = l49Var2;
                            switch (b5) {
                                case 0:
                                    String str4 = (String) obj;
                                    if (l49Var3.getParentActivity() != null) {
                                        y01.u(l49Var3.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    z49 z49Var = l49Var3.d;
                                    if (z49Var != null && !l49Var3.isFinished) {
                                        z49Var.d1(R.drawable.msg_download, ue6.M0(2131746185, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    gc8 gc8Var = new gc8(10, false, false, null);
                    gc8Var.J = (byte) 1;
                    gc8Var.K = false;
                    gc8Var.F = false;
                    gc8Var.Y = new un3(rbVar, l49Var2, vhcVar, b2);
                    l49Var2.presentFragment(gc8Var);
                    return;
                }
                return;
            case 4:
                final l49 l49Var3 = (l49) this.b;
                File file2 = (File) this.c;
                Activity parentActivity = l49Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.g0(file2.getAbsolutePath(), parentActivity, 0, file2.getName(), "image/png", new vhc() { // from class: g49
                        @Override // vhc
                        public final void a(Object obj) {
                            byte b5 = r2;
                            l49 l49Var32 = l49Var3;
                            switch (b5) {
                                case 0:
                                    String str4 = (String) obj;
                                    if (l49Var32.getParentActivity() != null) {
                                        y01.u(l49Var32.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    z49 z49Var = l49Var32.d;
                                    if (z49Var != null && !l49Var32.isFinished) {
                                        z49Var.d1(R.drawable.msg_download, ue6.M0(2131746185, null), null);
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
                z49 z49Var = (z49) this.b;
                j39 j39Var2 = (j39) this.c;
                k39 k39Var = z49Var.t0;
                if (k39Var.q == 2 && k39Var.o < 1.0f) {
                    k39Var.m = j39Var2;
                    z49Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                z49Var.r2 = z49.j(z49Var.p2, 0.03f, 0.005f);
                z49Var.p2 = currentAnimationTimeMillis;
                j39 j39Var3 = k39Var.m;
                if (j39Var3 == null) {
                    k39Var.m = j39Var2;
                    k39Var.n = null;
                    k39Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (k39Var.o < 1.0f && (j39Var = k39Var.n) != null) {
                    j39Var3 = j39Var;
                }
                k39Var.n = j39Var3;
                k39Var.m = j39Var2;
                k39Var.o = 0.0f;
                k39Var.q = i;
                k39Var.p = System.currentTimeMillis();
                boolean[] zArr = k39Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = k39Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        k39Var.G = i == 1;
                        return;
                    }
                }
                int i3 = k39Var.n.e;
                k39Var.s = new boolean[i3 * i3];
                k39Var.G = i == 1;
                return;
            case 6:
                ((vhc) this.b).a((j39) this.c);
                return;
            case 7:
                vi7 vi7Var = (vi7) this.b;
                s59 s59Var = (s59) this.c;
                try {
                    try {
                        sQLitePreparedStatement = vi7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, s59Var.a);
                        sQLitePreparedStatement.bindString(2, s59Var.b);
                        sQLitePreparedStatement.bindInteger(3, s59Var.c);
                        sQLitePreparedStatement.bindInteger(4, s59Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 8:
                t59 t59Var = (t59) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList2 = t59Var.b;
                int i4 = t59Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    fg7.s1(i4).j4(tL_messages_quickReplies.users, false);
                    fg7.s1(i4).c4(tL_messages_quickReplies.chats, false);
                    vi7.a0(i4).n1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i5 = 0; i5 < tL_messages_quickReplies.quick_replies.size(); i5++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i5);
                        s59 s59Var2 = new s59();
                        s59Var2.a = tL_quickReply.shortcut_id;
                        s59Var2.b = tL_quickReply.shortcut;
                        s59Var2.f = tL_quickReply.count;
                        s59Var2.d = tL_quickReply.top_message;
                        s59Var2.c = i5;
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
                            z77 z77Var = new z77(i4, message, false, true);
                            s59Var2.e = z77Var;
                            z77Var.r0(false);
                            s59Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList3.add(s59Var2);
                    }
                    arrayList = arrayList3;
                }
                t59Var.e = false;
                if (arrayList != null) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                t59Var.f = true;
                t59Var.l();
                or7.f(i4).k(or7.F1, new Object[0]);
                return;
            case 9:
                t59 t59Var2 = (t59) this.b;
                vi7 vi7Var2 = (vi7) this.c;
                ArrayList arrayList4 = t59Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = vi7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                            s59 s59Var3 = (s59) arrayList4.get(i7);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, s59Var3.a);
                            sQLitePreparedStatement2.bindString(2, s59Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, s59Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, s59Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        zd4.g(e3, true);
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
                b69 b69Var = (b69) this.b;
                b69Var.b.add((String) this.c);
                b69Var.invalidate();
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
                t79 t79Var = (t79) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = t79Var.r;
                t79Var.n.addAll(arrayList5);
                int size = arrayList5.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList5.get(i8);
                    i8++;
                    s79 s79Var = (s79) obj;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList6.size()) {
                            TLObject tLObject2 = ((s79) arrayList6.get(i9)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = s79Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i9++;
                            } else if (s79Var.c > 0) {
                                ((s79) arrayList6.get(i9)).c = s79Var.c;
                            }
                        } else {
                            arrayList6.add(s79Var);
                        }
                    }
                }
                su2 su2Var = t79Var.x;
                if (su2Var != null) {
                    su2Var.accept(arrayList5);
                }
                t79Var.a();
                return;
            case 13:
                p99 p99Var = (p99) this.b;
                m99 m99Var = (m99) this.c;
                p99Var.getClass();
                ((pn5) p99Var.w).c(m99Var.a, true, 0.0f, 0.0f);
                m99Var.X.c(false);
                p99Var.P = null;
                p99Var.Q = false;
                p99Var.R = null;
                return;
            case 14:
                jf9 jf9Var = (jf9) this.b;
                Runnable runnable = (Runnable) this.c;
                hf9 hf9Var = jf9Var.d;
                if (hf9Var == null || !hf9Var.f) {
                    return;
                }
                hf9Var.a();
                runnable.run();
                return;
            case 15:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                hg9 hg9Var = (hg9) viewArr[0];
                hg9Var.b = null;
                hg9Var.c = tL_reportResultChooseOption;
                hg9Var.d = null;
                hg9Var.f.g3.O(false);
                return;
            case 16:
                View[] viewArr2 = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                hg9 hg9Var2 = (hg9) viewArr2[0];
                hg9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                hg9Var2.c = null;
                hg9Var2.d = null;
                hg9Var2.f.g3.O(false);
                return;
            case 17:
                ((hg9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 18:
                Runnable runnable2 = (Runnable) this.b;
                p31 p31Var = (p31) this.c;
                runnable2.run();
                p31Var.c(ue6.M0(2131754481, null)).j();
                return;
            case 19:
                e eVar = (e) this.b;
                ko9 ko9Var = (ko9) this.c;
                p31.b0(eVar).c(ue6.M0(2131754481, null)).j();
                gl.d3(ko9Var);
                return;
            case 20:
                mg9 mg9Var = (mg9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    nac.a().d.a(mg9Var.h.a.b(hr8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 21:
                ((vhc) this.c).a(o45.c(((lh9) this.b).a) ? new dwc() : new wmb());
                return;
            case 22:
                ((hq) this.b).k((Typeface) this.c);
                return;
            case 23:
                ((l33) this.b).onResult((px4) this.c);
                return;
            case 24:
                qj9 qj9Var = (qj9) this.b;
                TLObject tLObject4 = (TLObject) this.c;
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
                o51Var.i(ue6.M0(2131754046, null), true, true);
                qj9Var.T0();
                qec qecVar = qj9Var.Q1;
                if (qecVar != null) {
                    qecVar.O(true);
                    return;
                }
                return;
            case 25:
                in9 in9Var = (in9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = gl.T0(uri);
                } catch (Exception e4) {
                    zd4.g(e4, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !pp1.t(str)) {
                    try {
                        query = in9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e5) {
                        e = e5;
                        str2 = null;
                        zd4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = in9Var.getContext().getContentResolver().openInputStream(uri);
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
                                        zd4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = in9Var.getContext().getContentResolver().openInputStream(uri);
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
                                    str2 = "document_" + wja.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = in9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file3 = new File(ud4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                        try {
                                            gl.D(openInputStream, fileOutputStream2);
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
                    openInputStream = in9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = str3;
                }
                if (TextUtils.isEmpty(str) || !pp1.t(str)) {
                    return;
                }
                gl.d3(new b49(in9Var, str, b2));
                return;
            case 26:
                ((in9) this.b).d2((String) this.c);
                return;
            case 27:
                in9 in9Var2 = (in9) this.b;
                sl9 sl9Var = (sl9) this.c;
                long j2 = sl9Var.a;
                int i10 = sl9Var.d;
                int i11 = sl9Var.c;
                ArrayList arrayList7 = in9Var2.t3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList7.size()) {
                        i12 = -1;
                    } else if (((xk0) arrayList7.get(i12)).a != j2) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    View m = in9Var2.f3.m(i12);
                    if (m instanceof er9) {
                        er9 er9Var = (er9) m;
                        er9Var.A();
                        xk9 editText = er9Var.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof rq9)) {
                        if (m instanceof ek9) {
                            xk9 captionEditText = ((ek9) m).getCaptionEditText();
                            captionEditText.O();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    rq9 rq9Var = (rq9) m;
                    xk9 n = rq9Var.n(sl9Var.b);
                    if (n == null) {
                        n = rq9Var.n(0);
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
            case 28:
                zm9 zm9Var = (zm9) this.b;
                xk0 xk0Var = (xk0) this.c;
                View I1 = xk0Var != null ? zm9Var.e.I1(xk0Var) : null;
                if (I1 instanceof er9) {
                    er9 er9Var2 = (er9) I1;
                    er9Var2.A();
                    er9Var2.getEditText().setSelection(er9Var2.getEditText().length());
                    return;
                }
                return;
            default:
                mo9 mo9Var = (mo9) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                boolean z2 = mo9Var.e;
                boolean z3 = mo9Var.d;
                lo9 lo9Var = mo9Var.s;
                if (mo9Var.x) {
                    return;
                }
                mo9Var.E = 0;
                if (mo9Var.c || z3 || z2) {
                    if ((tLObject5 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject5).document) != null) {
                        if (!z2) {
                            if (z3) {
                                mo9Var.y = true;
                                mo9Var.e();
                                lo9Var.f(document);
                                return;
                            } else {
                                mo9Var.y = true;
                                mo9Var.e();
                                lo9Var.d(document);
                                return;
                            }
                        }
                        int i13 = mo9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            mo9Var.y = true;
                            mo9Var.e();
                            lo9Var.a();
                            return;
                        }
                        mo9Var.y = true;
                        mo9Var.e();
                        if (!TextUtils.isEmpty(mo9Var.G) && z77.W2(document) && (x = ud4.x(document.thumbs, or7.q5, false, null, false)) != null) {
                            ud4.H(i13).g0(mo9Var.G, x);
                            File file4 = new File(mo9Var.G);
                            ud4.H(i13);
                            gl.F(file4, ud4.L(x, null, true, true));
                        }
                        lo9Var.e(document);
                        return;
                    }
                } else if ((tLObject5 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject5).photo) != null) {
                    mo9Var.y = true;
                    mo9Var.e();
                    lo9Var.c(photo);
                    return;
                }
                mo9Var.y = true;
                mo9Var.e();
                lo9Var.a();
                return;
        }
    }
}
