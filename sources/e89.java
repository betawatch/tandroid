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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e89(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:58|(2:59|60)|(3:107|108|(10:110|111|(2:102|103)|64|(1:66)|67|68|69|(1:(1:72))(7:74|75|76|77|78|79|80)|73))|62|(0)|64|(0)|67|68|69|(0)(0)|73) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ca, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01cb, code lost:
    
        tg4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        f79 f79Var;
        TLRPC.Message message;
        String str;
        String str2;
        InputStream openInputStream;
        Cursor query;
        byte b = this.a;
        byte b2 = 2;
        char c = 1;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r9 = null;
        r9 = null;
        String str3 = null;
        r9 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        ArrayList arrayList = null;
        sQLitePreparedStatement = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                i89 i89Var = (i89) obj2;
                Bitmap bitmap = (Bitmap) obj;
                File file = new File(nm.F0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        z = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                bitmap.recycle();
                if (z) {
                    nm.h3(new e89(i89Var, file, b2));
                    return;
                }
                return;
            case 1:
                final i89 i89Var2 = (i89) obj2;
                y79 y79Var = (y79) obj;
                if (y79.d(i89Var2.getParentActivity())) {
                    y79Var.e();
                    tb tbVar = new tb((byte) 9);
                    final byte b3 = z ? (byte) 1 : (byte) 0;
                    d8f d8fVar = new d8f() { // from class: b89
                        @Override // d8f
                        public final void a(Object obj3) {
                            byte b4 = b3;
                            i89 i89Var3 = i89Var2;
                            switch (b4) {
                                case 0:
                                    String str4 = (String) obj3;
                                    if (i89Var3.getParentActivity() != null) {
                                        e21.u(i89Var3.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    w89 w89Var = i89Var3.d;
                                    if (w89Var != null && !i89Var3.isFinished) {
                                        w89Var.d1(R.drawable.msg_download, ki6.M0(2131746035, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    eg8 eg8Var = new eg8(10, false, false, null);
                    eg8Var.M = (byte) 1;
                    eg8Var.N = false;
                    eg8Var.I = false;
                    eg8Var.b0 = new wa7((Object) tbVar, (Object) i89Var2, (Object) d8fVar, (byte) 6);
                    i89Var2.presentFragment(eg8Var);
                    return;
                }
                return;
            case 2:
                final i89 i89Var3 = (i89) obj2;
                File file2 = (File) obj;
                Activity parentActivity = i89Var3.getParentActivity();
                if (parentActivity != null) {
                    String absolutePath = file2.getAbsolutePath();
                    String name = file2.getName();
                    final char c2 = c == true ? 1 : 0;
                    MediaController.b0(absolutePath, parentActivity, 0, name, "image/png", new d8f() { // from class: b89
                        @Override // d8f
                        public final void a(Object obj3) {
                            byte b4 = c2;
                            i89 i89Var32 = i89Var3;
                            switch (b4) {
                                case 0:
                                    String str4 = (String) obj3;
                                    if (i89Var32.getParentActivity() != null) {
                                        e21.u(i89Var32.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    w89 w89Var = i89Var32.d;
                                    if (w89Var != null && !i89Var32.isFinished) {
                                        w89Var.d1(R.drawable.msg_download, ki6.M0(2131746035, null), null);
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
                w89 w89Var = (w89) obj2;
                f79 f79Var2 = (f79) obj;
                g79 g79Var = w89Var.w0;
                if (g79Var.q == 2 && g79Var.o < 1.0f) {
                    g79Var.m = f79Var2;
                    w89Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                w89Var.u2 = w89.j(w89Var.s2, 0.03f, 0.005f);
                w89Var.s2 = currentAnimationTimeMillis;
                f79 f79Var3 = g79Var.m;
                if (f79Var3 == null) {
                    g79Var.m = f79Var2;
                    g79Var.n = null;
                    g79Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (g79Var.o < 1.0f && (f79Var = g79Var.n) != null) {
                    f79Var3 = f79Var;
                }
                g79Var.n = f79Var3;
                g79Var.m = f79Var2;
                g79Var.o = 0.0f;
                g79Var.q = i;
                g79Var.p = System.currentTimeMillis();
                boolean[] zArr = g79Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = g79Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        g79Var.G = i == 1;
                        return;
                    }
                }
                int i3 = g79Var.n.e;
                g79Var.s = new boolean[i3 * i3];
                g79Var.G = i == 1;
                return;
            case 4:
                ((d8f) obj2).a((f79) obj);
                return;
            case 5:
                p99 p99Var = (p99) obj;
                try {
                    try {
                        sQLitePreparedStatement = ((xl7) obj2).b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, p99Var.a);
                        sQLitePreparedStatement.bindString(2, p99Var.b);
                        sQLitePreparedStatement.bindInteger(3, p99Var.c);
                        sQLitePreparedStatement.bindInteger(4, p99Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 6:
                q99 q99Var = (q99) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = q99Var.b;
                int i4 = q99Var.a;
                if (tLObject instanceof zcd) {
                    zcd zcdVar = (zcd) tLObject;
                    gj7.w1(i4).q4(zcdVar.users, false);
                    gj7.w1(i4).j4(zcdVar.chats, false);
                    xl7.b0(i4).r1(zcdVar.users, zcdVar.chats, true, true);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i5 = 0; i5 < zcdVar.quick_replies.size(); i5++) {
                        blc blcVar = zcdVar.quick_replies.get(i5);
                        p99 p99Var2 = new p99();
                        p99Var2.a = blcVar.shortcut_id;
                        p99Var2.b = blcVar.shortcut;
                        p99Var2.f = blcVar.count;
                        p99Var2.d = blcVar.top_message;
                        p99Var2.c = i5;
                        int i6 = 0;
                        while (true) {
                            if (i6 < zcdVar.messages.size()) {
                                message = zcdVar.messages.get(i6);
                                if (message.id != blcVar.top_message) {
                                    i6++;
                                }
                            } else {
                                message = null;
                            }
                        }
                        if (message != null) {
                            xa7 xa7Var = new xa7(i4, message, false, true);
                            p99Var2.e = xa7Var;
                            xa7Var.s0(false);
                            p99Var2.e.l(blcVar.shortcut_id, blcVar.shortcut);
                        }
                        arrayList3.add(p99Var2);
                    }
                    arrayList = arrayList3;
                }
                q99Var.e = false;
                if (arrayList != null) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                q99Var.f = true;
                q99Var.l();
                yv7.f(i4).k(yv7.H1, new Object[0]);
                return;
            case 7:
                xl7 xl7Var = (xl7) obj;
                ArrayList arrayList4 = ((q99) obj2).b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = xl7Var.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                            p99 p99Var3 = (p99) arrayList4.get(i7);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, p99Var3.a);
                            sQLitePreparedStatement2.bindString(2, p99Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, p99Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, p99Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Throwable th2) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th2;
                    }
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 8:
                x99 x99Var = (x99) obj2;
                x99Var.b.add((String) obj);
                x99Var.invalidate();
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
                qb9 qb9Var = (qb9) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = qb9Var.r;
                qb9Var.n.addAll(arrayList5);
                int size = arrayList5.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = arrayList5.get(i8);
                    i8++;
                    pb9 pb9Var = (pb9) obj3;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList6.size()) {
                            TLObject tLObject2 = ((pb9) arrayList6.get(i9)).a;
                            long j = 0;
                            long j2 = tLObject2 instanceof tub ? -((tub) tLObject2).id : tLObject2 instanceof qzc ? ((qzc) tLObject2).id : 0L;
                            TLObject tLObject3 = pb9Var.a;
                            if (tLObject3 instanceof tub) {
                                j = -((tub) tLObject3).id;
                            } else if (tLObject3 instanceof qzc) {
                                j = ((qzc) tLObject3).id;
                            }
                            if (j2 != j) {
                                i9++;
                            } else if (pb9Var.c > 0) {
                                ((pb9) arrayList6.get(i9)).c = pb9Var.c;
                            }
                        } else {
                            arrayList6.add(pb9Var);
                        }
                    }
                }
                ov2 ov2Var = qb9Var.x;
                if (ov2Var != null) {
                    ov2Var.accept(arrayList5);
                }
                qb9Var.a();
                return;
            case 11:
                jd9 jd9Var = (jd9) obj2;
                gd9 gd9Var = (gd9) obj;
                jd9Var.getClass();
                ((cr5) jd9Var.w).c(gd9Var.a, true, 0.0f, 0.0f);
                gd9Var.X.c(false);
                jd9Var.Q = null;
                jd9Var.R = false;
                jd9Var.S = null;
                return;
            case 12:
                Runnable runnable = (Runnable) obj;
                si9 si9Var = ((ui9) obj2).d;
                if (si9Var == null || !si9Var.f) {
                    return;
                }
                si9Var.a();
                runnable.run();
                return;
            case 13:
                tj9 tj9Var = (tj9) ((View[]) obj2)[0];
                tj9Var.b = (r6d) obj;
                tj9Var.c = null;
                tj9Var.d = null;
                tj9Var.f.j3.O(false);
                return;
            case 14:
                tj9 tj9Var2 = (tj9) ((View[]) obj2)[0];
                tj9Var2.b = null;
                tj9Var2.c = (qlc) obj;
                tj9Var2.d = null;
                tj9Var2.f.j3.O(false);
                return;
            case 15:
                ((tj9) ((View[]) obj2)[0]).b((plc) obj);
                return;
            case 16:
                ((Runnable) obj2).run();
                ((u41) obj).c(ki6.M0(2131754481, null)).j();
                return;
            case 17:
                u41.b0((e) obj2).c(ki6.M0(2131754481, null)).j();
                nm.h3((or9) obj);
                return;
            case 18:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    p0f.a().d.a(((yj9) obj2).h.a.b(dv8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 19:
                Runnable runnable2 = (Runnable) obj;
                if (((b25) obj2).isShowing()) {
                    runnable2.run();
                    return;
                }
                return;
            case 20:
                ol9 ol9Var = (ol9) obj2;
                if (ol9Var.M == ((e89) obj)) {
                    ol9Var.M = null;
                    return;
                }
                return;
            case 21:
                ol9 ol9Var2 = (ol9) obj2;
                ol9Var2.d.w((cl9) obj);
                ol9Var2.H0();
                return;
            case 22:
                ((d45) obj).a(k95.c(((rk9) obj2).a) ? new cof() : new ade());
                return;
            case 23:
                ((ur) obj2).l((Typeface) obj);
                return;
            case 24:
                ((c43) obj2).onResult((t05) obj);
                return;
            case 25:
                xm9 xm9Var = (xm9) obj2;
                TLObject tLObject4 = (TLObject) obj;
                xm9Var.a2 = false;
                xm9Var.b2 = 0;
                v61 v61Var = xm9Var.Z1;
                v61Var.setLoading(false);
                if (!(tLObject4 instanceof zad)) {
                    nm.F3(4.0f, v61Var, null);
                    return;
                }
                ylc ylcVar = ((zad) tLObject4).result;
                if (ylcVar == null) {
                    nm.F3(4.0f, v61Var, null);
                    return;
                }
                xm9Var.c2 = ylcVar;
                xm9Var.W1.set(ylcVar);
                v61Var.i(ki6.M0(2131754014, null), true, true);
                xm9Var.U0();
                o4f o4fVar = xm9Var.T1;
                if (o4fVar != null) {
                    o4fVar.O(true);
                    return;
                }
                return;
            case 26:
                mq9 mq9Var = (mq9) obj2;
                Uri uri = (Uri) obj;
                try {
                    str = nm.V0(uri);
                } catch (Exception e4) {
                    tg4.g(e4, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !mq1.u(str)) {
                    try {
                        query = mq9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e5) {
                        e = e5;
                        str2 = null;
                        tg4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = mq9Var.getContext().getContentResolver().openInputStream(uri);
                        if (openInputStream == null) {
                        }
                        str = str3;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        } else {
                            return;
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
                                        tg4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = mq9Var.getContext().getContentResolver().openInputStream(uri);
                                        if (openInputStream == null) {
                                        }
                                        str = str3;
                                        if (TextUtils.isEmpty(str)) {
                                        }
                                    }
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = "document_" + fna.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = mq9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file3 = new File(og4.B(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                        try {
                                            nm.D(openInputStream, fileOutputStream2);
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
                    openInputStream = mq9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = str3;
                }
                if (TextUtils.isEmpty(str) || !mq1.u(str)) {
                    return;
                }
                nm.h3(new e89(mq9Var, str, (byte) 27));
                return;
            case 27:
                ((mq9) obj2).g2((String) obj);
                return;
            case 28:
                mq9 mq9Var2 = (mq9) obj2;
                yo9 yo9Var = (yo9) obj;
                long j3 = yo9Var.a;
                int i10 = yo9Var.d;
                int i11 = yo9Var.c;
                ArrayList arrayList7 = mq9Var2.w3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList7.size()) {
                        i12 = -1;
                    } else if (((nm0) arrayList7.get(i12)).a != j3) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    View m = mq9Var2.i3.m(i12);
                    if (m instanceof hu9) {
                        hu9 hu9Var = (hu9) m;
                        hu9Var.A();
                        do9 editText = hu9Var.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof ut9)) {
                        if (m instanceof kn9) {
                            do9 captionEditText = ((kn9) m).getCaptionEditText();
                            captionEditText.P();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    ut9 ut9Var = (ut9) m;
                    do9 m2 = ut9Var.m(yo9Var.b);
                    if (m2 == null) {
                        m2 = ut9Var.m(0);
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
            default:
                nm0 nm0Var = (nm0) obj;
                View L1 = nm0Var != null ? ((dq9) obj2).e.L1(nm0Var) : null;
                if (L1 instanceof hu9) {
                    hu9 hu9Var2 = (hu9) L1;
                    hu9Var2.A();
                    hu9Var2.getEditText().setSelection(hu9Var2.getEditText().length());
                    return;
                }
                return;
        }
    }
}
