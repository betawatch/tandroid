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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c39(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:106|107|108|(3:155|156|(10:158|159|(2:150|151)|112|(1:114)|115|116|117|(1:(1:120))(7:122|123|124|125|126|127|128)|121))|110|(0)|112|(0)|115|116|117|(0)(0)|121) */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x027f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0280, code lost:
    
        ed4.g(r0, true);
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
        f29 f29Var;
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
                ((h39) obj2).a0((AnimatorSet) obj);
                return;
            case 1:
                h39 h39Var = (h39) obj2;
                Bitmap bitmap = (Bitmap) obj;
                File file = new File(hl.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                try {
                    z = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    bitmap.recycle();
                    if (z) {
                        hl.d3(new c39(h39Var, file, b2));
                        return;
                    }
                    return;
                } finally {
                }
            case 2:
                final h39 h39Var2 = (h39) obj2;
                x29 x29Var = (x29) obj;
                if (x29.d(h39Var2.getParentActivity())) {
                    x29Var.e();
                    sb sbVar = new sb((byte) 9);
                    final byte b3 = z ? (byte) 1 : (byte) 0;
                    ngc ngcVar = new ngc() { // from class: a39
                        @Override // ngc
                        public final void a(Object obj3) {
                            byte b4 = b3;
                            h39 h39Var3 = h39Var2;
                            switch (b4) {
                                case 0:
                                    String str4 = (String) obj3;
                                    if (h39Var3.getParentActivity() != null) {
                                        n01.u(h39Var3.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    v39 v39Var = h39Var3.d;
                                    if (v39Var != null && !h39Var3.isFinished) {
                                        v39Var.d1(R.drawable.msg_download, xd6.M0(2131746190, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    bb8 bb8Var = new bb8(10, false, false, null);
                    bb8Var.J = (byte) 1;
                    bb8Var.K = false;
                    bb8Var.F = false;
                    bb8Var.Y = new cn3((Object) sbVar, (Object) h39Var2, (Object) ngcVar, (byte) 26);
                    h39Var2.presentFragment(bb8Var);
                    return;
                }
                return;
            case 3:
                final h39 h39Var3 = (h39) obj2;
                File file2 = (File) obj;
                Activity parentActivity = h39Var3.getParentActivity();
                if (parentActivity != null) {
                    String absolutePath = file2.getAbsolutePath();
                    String name = file2.getName();
                    final char c2 = c == true ? 1 : 0;
                    MediaController.g0(absolutePath, parentActivity, 0, name, "image/png", new ngc() { // from class: a39
                        @Override // ngc
                        public final void a(Object obj3) {
                            byte b4 = c2;
                            h39 h39Var32 = h39Var3;
                            switch (b4) {
                                case 0:
                                    String str4 = (String) obj3;
                                    if (h39Var32.getParentActivity() != null) {
                                        n01.u(h39Var32.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    v39 v39Var = h39Var32.d;
                                    if (v39Var != null && !h39Var32.isFinished) {
                                        v39Var.d1(R.drawable.msg_download, xd6.M0(2131746190, null), null);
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
                v39 v39Var = (v39) obj2;
                f29 f29Var2 = (f29) obj;
                g29 g29Var = v39Var.t0;
                if (g29Var.q == 2 && g29Var.o < 1.0f) {
                    g29Var.m = f29Var2;
                    v39Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                v39Var.r2 = v39.j(v39Var.p2, 0.03f, 0.005f);
                v39Var.p2 = currentAnimationTimeMillis;
                f29 f29Var3 = g29Var.m;
                if (f29Var3 == null) {
                    g29Var.m = f29Var2;
                    g29Var.n = null;
                    g29Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (g29Var.o < 1.0f && (f29Var = g29Var.n) != null) {
                    f29Var3 = f29Var;
                }
                g29Var.n = f29Var3;
                g29Var.m = f29Var2;
                g29Var.o = 0.0f;
                g29Var.q = i;
                g29Var.p = System.currentTimeMillis();
                boolean[] zArr = g29Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = g29Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        g29Var.G = i == 1;
                        return;
                    }
                }
                int i3 = g29Var.n.e;
                g29Var.s = new boolean[i3 * i3];
                g29Var.G = i == 1;
                return;
            case 5:
                ((ngc) obj2).a((f29) obj);
                return;
            case 6:
                o49 o49Var = (o49) obj;
                try {
                    try {
                        sQLitePreparedStatement = ((uh7) obj2).b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, o49Var.a);
                        sQLitePreparedStatement.bindString(2, o49Var.b);
                        sQLitePreparedStatement.bindInteger(3, o49Var.c);
                        sQLitePreparedStatement.bindInteger(4, o49Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } finally {
                }
            case 7:
                p49 p49Var = (p49) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = p49Var.b;
                int i4 = p49Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    ef7.s1(i4).j4(tL_messages_quickReplies.users, false);
                    ef7.s1(i4).c4(tL_messages_quickReplies.chats, false);
                    uh7.a0(i4).n1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i5 = 0; i5 < tL_messages_quickReplies.quick_replies.size(); i5++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i5);
                        o49 o49Var2 = new o49();
                        o49Var2.a = tL_quickReply.shortcut_id;
                        o49Var2.b = tL_quickReply.shortcut;
                        o49Var2.f = tL_quickReply.count;
                        o49Var2.d = tL_quickReply.top_message;
                        o49Var2.c = i5;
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
                            a77 a77Var = new a77(i4, message, false, true);
                            o49Var2.e = a77Var;
                            a77Var.r0(false);
                            o49Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList3.add(o49Var2);
                    }
                    arrayList = arrayList3;
                }
                p49Var.e = false;
                if (arrayList != null) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                p49Var.f = true;
                p49Var.l();
                lq7.f(i4).k(lq7.F1, new Object[0]);
                return;
            case 8:
                uh7 uh7Var = (uh7) obj;
                ArrayList arrayList4 = ((p49) obj2).b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = uh7Var.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                            o49 o49Var3 = (o49) arrayList4.get(i7);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, o49Var3.a);
                            sQLitePreparedStatement2.bindString(2, o49Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, o49Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, o49Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        ed4.g(e3, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } finally {
                }
            case 9:
                x49 x49Var = (x49) obj2;
                x49Var.b.add((String) obj);
                x49Var.invalidate();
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
                q69 q69Var = (q69) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = q69Var.r;
                q69Var.n.addAll(arrayList5);
                int size = arrayList5.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = arrayList5.get(i8);
                    i8++;
                    p69 p69Var = (p69) obj3;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList6.size()) {
                            TLObject tLObject2 = ((p69) arrayList6.get(i9)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = p69Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i9++;
                            } else if (p69Var.c > 0) {
                                ((p69) arrayList6.get(i9)).c = p69Var.c;
                            }
                        } else {
                            arrayList6.add(p69Var);
                        }
                    }
                }
                yt2 yt2Var = q69Var.x;
                if (yt2Var != null) {
                    yt2Var.accept(arrayList5);
                }
                q69Var.a();
                return;
            case 12:
                l89 l89Var = (l89) obj2;
                i89 i89Var = (i89) obj;
                l89Var.getClass();
                ((sm5) l89Var.w).c(i89Var.a, true, 0.0f, 0.0f);
                i89Var.X.c(false);
                l89Var.P = null;
                l89Var.Q = false;
                l89Var.R = null;
                return;
            case 13:
                Runnable runnable = (Runnable) obj;
                ce9 ce9Var = ((ee9) obj2).d;
                if (ce9Var == null || !ce9Var.f) {
                    return;
                }
                ce9Var.a();
                runnable.run();
                return;
            case 14:
                df9 df9Var = (df9) ((View[]) obj2)[0];
                df9Var.b = null;
                df9Var.c = (TLRPC.TL_reportResultChooseOption) obj;
                df9Var.d = null;
                df9Var.f.g3.O(false);
                return;
            case 15:
                df9 df9Var2 = (df9) ((View[]) obj2)[0];
                df9Var2.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj;
                df9Var2.c = null;
                df9Var2.d = null;
                df9Var2.f.g3.O(false);
                return;
            case 16:
                ((df9) ((View[]) obj2)[0]).b((TLRPC.TL_reportResultAddComment) obj);
                return;
            case 17:
                ((Runnable) obj2).run();
                ((e31) obj).c(xd6.M0(2131754481, null)).j();
                return;
            case 18:
                e31.b0((e) obj2).c(xd6.M0(2131754481, null)).j();
                hl.d3((fp9) obj);
                return;
            case 19:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    f9c.a().d.a(((if9) obj2).h.a.b(cq8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 20:
                ((ngc) obj).a(r35.c(((hg9) obj2).a) ? new zuc() : new qlb());
                return;
            case 21:
                ((iq) obj2).h((Typeface) obj);
                return;
            case 22:
                ((s23) obj2).onResult((tw4) obj);
                return;
            case 23:
                mi9 mi9Var = (mi9) obj2;
                TLObject tLObject4 = (TLObject) obj;
                mi9Var.b2 = false;
                mi9Var.c2 = 0;
                d51 d51Var = mi9Var.a2;
                d51Var.setLoading(false);
                if (!(tLObject4 instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    hl.B3(4.0f, d51Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject4).result;
                if (richMessage == null) {
                    hl.B3(4.0f, d51Var, null);
                    return;
                }
                mi9Var.d2 = richMessage;
                mi9Var.X1.set(richMessage);
                d51Var.i(xd6.M0(2131754046, null), true, true);
                mi9Var.Z0();
                jdc jdcVar = mi9Var.U1;
                if (jdcVar != null) {
                    jdcVar.O(true);
                    return;
                }
                return;
            case 24:
                em9 em9Var = (em9) obj2;
                Uri uri = (Uri) obj;
                try {
                    str = hl.T0(uri);
                } catch (Exception e4) {
                    ed4.g(e4, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !dp1.t(str)) {
                    try {
                        query = em9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e5) {
                        e = e5;
                        str2 = null;
                        ed4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = em9Var.getContext().getContentResolver().openInputStream(uri);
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
                                        ed4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = em9Var.getContext().getContentResolver().openInputStream(uri);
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
                                    str2 = "document_" + qia.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = em9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file3 = new File(zc4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                        try {
                                            hl.D(openInputStream, fileOutputStream2);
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
                    openInputStream = em9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = str3;
                }
                if (TextUtils.isEmpty(str) || !dp1.t(str)) {
                    return;
                }
                hl.d3(new c39(em9Var, str, (byte) 25));
                return;
            case 25:
                ((em9) obj2).a2((String) obj);
                return;
            case 26:
                em9 em9Var2 = (em9) obj2;
                ok9 ok9Var = (ok9) obj;
                long j2 = ok9Var.a;
                int i10 = ok9Var.d;
                int i11 = ok9Var.c;
                ArrayList arrayList7 = em9Var2.t3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList7.size()) {
                        i12 = -1;
                    } else if (((mk0) arrayList7.get(i12)).a != j2) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    View m = em9Var2.f3.m(i12);
                    if (m instanceof aq9) {
                        aq9 aq9Var = (aq9) m;
                        aq9Var.A();
                        tj9 editText = aq9Var.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof np9)) {
                        if (m instanceof aj9) {
                            tj9 captionEditText = ((aj9) m).getCaptionEditText();
                            captionEditText.O();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    np9 np9Var = (np9) m;
                    tj9 n = np9Var.n(ok9Var.b);
                    if (n == null) {
                        n = np9Var.n(0);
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
                mk0 mk0Var = (mk0) obj;
                View F1 = mk0Var != null ? ((vl9) obj2).e.F1(mk0Var) : null;
                if (F1 instanceof aq9) {
                    aq9 aq9Var2 = (aq9) F1;
                    aq9Var2.A();
                    aq9Var2.getEditText().setSelection(aq9Var2.getEditText().length());
                    return;
                }
                return;
            case 28:
                hn9 hn9Var = (hn9) obj2;
                TLObject tLObject5 = (TLObject) obj;
                boolean z2 = hn9Var.e;
                boolean z3 = hn9Var.d;
                gn9 gn9Var = hn9Var.s;
                if (hn9Var.x) {
                    return;
                }
                hn9Var.E = 0;
                if (hn9Var.c || z3 || z2) {
                    if ((tLObject5 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject5).document) != null) {
                        if (!z2) {
                            if (z3) {
                                hn9Var.y = true;
                                hn9Var.e();
                                gn9Var.f(document);
                                return;
                            } else {
                                hn9Var.y = true;
                                hn9Var.e();
                                gn9Var.d(document);
                                return;
                            }
                        }
                        int i13 = hn9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            hn9Var.y = true;
                            hn9Var.e();
                            gn9Var.a();
                            return;
                        }
                        hn9Var.y = true;
                        hn9Var.e();
                        if (!TextUtils.isEmpty(hn9Var.G) && a77.W2(document) && (x = zc4.x(document.thumbs, lq7.q5, false, null, false)) != null) {
                            zc4.H(i13).f0(hn9Var.G, x);
                            File file4 = new File(hn9Var.G);
                            zc4.H(i13);
                            hl.F(file4, zc4.K(x, null, true, true));
                        }
                        gn9Var.e(document);
                        return;
                    }
                } else if ((tLObject5 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject5).photo) != null) {
                    hn9Var.y = true;
                    hn9Var.e();
                    gn9Var.c(photo);
                    return;
                }
                hn9Var.y = true;
                hn9Var.e();
                gn9Var.a();
                return;
            default:
                hn9 hn9Var2 = (hn9) obj2;
                String str4 = (String) obj;
                if (hn9Var2.x || hn9Var2.y) {
                    return;
                }
                hn9Var2.a(str4);
                return;
        }
    }
}
