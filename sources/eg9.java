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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eg9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:58|(2:59|60)|(3:107|108|(10:110|111|(2:102|103)|64|(1:66)|67|68|69|(1:(1:72))(7:74|75|76|77|78|79|80)|73))|62|(0)|64|(0)|67|68|69|(0)(0)|73) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ca, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01cb, code lost:
    
        lk4.g(r0, true);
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
        FileOutputStream fileOutputStream;
        ff9 ff9Var;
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
                ig9 ig9Var = (ig9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                File file = new File(an.F0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                try {
                    z = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    bitmap.recycle();
                    if (z) {
                        an.h3(new eg9(ig9Var, file, b2));
                        return;
                    }
                    return;
                } finally {
                }
            case 1:
                final ig9 ig9Var2 = (ig9) obj2;
                yf9 yf9Var = (yf9) obj;
                if (yf9.d(ig9Var2.getParentActivity())) {
                    yf9Var.e();
                    vb vbVar = new vb((byte) 9);
                    final byte b3 = z ? (byte) 1 : (byte) 0;
                    ege egeVar = new ege() { // from class: bg9
                        @Override // ege
                        public final void a(Object obj3) {
                            byte b4 = b3;
                            ig9 ig9Var3 = ig9Var2;
                            switch (b4) {
                                case 0:
                                    String str4 = (String) obj3;
                                    if (ig9Var3.getParentActivity() != null) {
                                        f31.u(ig9Var3.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    wg9 wg9Var = ig9Var3.d;
                                    if (wg9Var != null && !ig9Var3.isFinished) {
                                        wg9Var.d1(R.drawable.msg_download, oo6.M0(2131746035, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    nn8 nn8Var = new nn8(10, false, false, null);
                    nn8Var.M = (byte) 1;
                    nn8Var.N = false;
                    nn8Var.I = false;
                    nn8Var.b0 = new sg8(vbVar, ig9Var2, egeVar, false, (byte) 2);
                    ig9Var2.presentFragment(nn8Var);
                    return;
                }
                return;
            case 2:
                final ig9 ig9Var3 = (ig9) obj2;
                File file2 = (File) obj;
                Activity parentActivity = ig9Var3.getParentActivity();
                if (parentActivity != null) {
                    String absolutePath = file2.getAbsolutePath();
                    String name = file2.getName();
                    final char c2 = c == true ? 1 : 0;
                    MediaController.b0(absolutePath, parentActivity, 0, name, "image/png", new ege() { // from class: bg9
                        @Override // ege
                        public final void a(Object obj3) {
                            byte b4 = c2;
                            ig9 ig9Var32 = ig9Var3;
                            switch (b4) {
                                case 0:
                                    String str4 = (String) obj3;
                                    if (ig9Var32.getParentActivity() != null) {
                                        f31.u(ig9Var32.getParentActivity(), str4);
                                        break;
                                    }
                                    break;
                                default:
                                    wg9 wg9Var = ig9Var32.d;
                                    if (wg9Var != null && !ig9Var32.isFinished) {
                                        wg9Var.d1(R.drawable.msg_download, oo6.M0(2131746035, null), null);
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
                wg9 wg9Var = (wg9) obj2;
                ff9 ff9Var2 = (ff9) obj;
                gf9 gf9Var = wg9Var.w0;
                if (gf9Var.q == 2 && gf9Var.o < 1.0f) {
                    gf9Var.m = ff9Var2;
                    wg9Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                wg9Var.u2 = wg9.j(wg9Var.s2, 0.03f, 0.005f);
                wg9Var.s2 = currentAnimationTimeMillis;
                ff9 ff9Var3 = gf9Var.m;
                if (ff9Var3 == null) {
                    gf9Var.m = ff9Var2;
                    gf9Var.n = null;
                    gf9Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (gf9Var.o < 1.0f && (ff9Var = gf9Var.n) != null) {
                    ff9Var3 = ff9Var;
                }
                gf9Var.n = ff9Var3;
                gf9Var.m = ff9Var2;
                gf9Var.o = 0.0f;
                gf9Var.q = i;
                gf9Var.p = System.currentTimeMillis();
                boolean[] zArr = gf9Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = gf9Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        gf9Var.G = i == 1;
                        return;
                    }
                }
                int i3 = gf9Var.n.e;
                gf9Var.s = new boolean[i3 * i3];
                gf9Var.G = i == 1;
                return;
            case 4:
                ((ege) obj2).a((ff9) obj);
                return;
            case 5:
                ph9 ph9Var = (ph9) obj;
                try {
                    try {
                        sQLitePreparedStatement = ((ms7) obj2).b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, ph9Var.a);
                        sQLitePreparedStatement.bindString(2, ph9Var.b);
                        sQLitePreparedStatement.bindInteger(3, ph9Var.c);
                        sQLitePreparedStatement.bindInteger(4, ph9Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 6:
                qh9 qh9Var = (qh9) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = qh9Var.b;
                int i4 = qh9Var.a;
                if (tLObject instanceof jlc) {
                    jlc jlcVar = (jlc) tLObject;
                    wp7.w1(i4).q4(jlcVar.users, false);
                    wp7.w1(i4).j4(jlcVar.chats, false);
                    ms7.b0(i4).r1(jlcVar.users, jlcVar.chats, true, true);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i5 = 0; i5 < jlcVar.quick_replies.size(); i5++) {
                        a6c a6cVar = jlcVar.quick_replies.get(i5);
                        ph9 ph9Var2 = new ph9();
                        ph9Var2.a = a6cVar.shortcut_id;
                        ph9Var2.b = a6cVar.shortcut;
                        ph9Var2.f = a6cVar.count;
                        ph9Var2.d = a6cVar.top_message;
                        ph9Var2.c = i5;
                        int i6 = 0;
                        while (true) {
                            if (i6 < jlcVar.messages.size()) {
                                message = jlcVar.messages.get(i6);
                                if (message.id != a6cVar.top_message) {
                                    i6++;
                                }
                            } else {
                                message = null;
                            }
                        }
                        if (message != null) {
                            hh7 hh7Var = new hh7(i4, message, false, true);
                            ph9Var2.e = hh7Var;
                            hh7Var.s0(false);
                            ph9Var2.e.l(a6cVar.shortcut_id, a6cVar.shortcut);
                        }
                        arrayList3.add(ph9Var2);
                    }
                    arrayList = arrayList3;
                }
                qh9Var.e = false;
                if (arrayList != null) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                qh9Var.f = true;
                qh9Var.l();
                q28.f(i4).k(q28.H1, new Object[0]);
                return;
            case 7:
                ms7 ms7Var = (ms7) obj;
                ArrayList arrayList4 = ((qh9) obj2).b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = ms7Var.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                            ph9 ph9Var3 = (ph9) arrayList4.get(i7);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, ph9Var3.a);
                            sQLitePreparedStatement2.bindString(2, ph9Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, ph9Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, ph9Var3.f);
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
                    lk4.g(e3, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 8:
                yh9 yh9Var = (yh9) obj2;
                yh9Var.b.add((String) obj);
                yh9Var.invalidate();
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
                rj9 rj9Var = (rj9) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = rj9Var.r;
                rj9Var.n.addAll(arrayList5);
                int size = arrayList5.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = arrayList5.get(i8);
                    i8++;
                    qj9 qj9Var = (qj9) obj3;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList6.size()) {
                            TLObject tLObject2 = ((qj9) arrayList6.get(i9)).a;
                            long j = 0;
                            long j2 = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = qj9Var.a;
                            if (tLObject3 instanceof TLRPC.Chat) {
                                j = -((TLRPC.Chat) tLObject3).id;
                            } else if (tLObject3 instanceof TLRPC.User) {
                                j = ((TLRPC.User) tLObject3).id;
                            }
                            if (j2 != j) {
                                i9++;
                            } else if (qj9Var.c > 0) {
                                ((qj9) arrayList6.get(i9)).c = qj9Var.c;
                            }
                        } else {
                            arrayList6.add(qj9Var);
                        }
                    }
                }
                fy2 fy2Var = rj9Var.x;
                if (fy2Var != null) {
                    fy2Var.accept(arrayList5);
                }
                rj9Var.a();
                return;
            case 11:
                ll9 ll9Var = (ll9) obj2;
                il9 il9Var = (il9) obj;
                ll9Var.getClass();
                ((pw5) ll9Var.w).c(il9Var.a, true, 0.0f, 0.0f);
                il9Var.X.c(false);
                ll9Var.Q = null;
                ll9Var.R = false;
                ll9Var.S = null;
                return;
            case 12:
                Runnable runnable = (Runnable) obj;
                yq9 yq9Var = ((ar9) obj2).d;
                if (yq9Var == null || !yq9Var.f) {
                    return;
                }
                yq9Var.a();
                runnable.run();
                return;
            case 13:
                zr9 zr9Var = (zr9) ((View[]) obj2)[0];
                zr9Var.b = (lhc) obj;
                zr9Var.c = null;
                zr9Var.d = null;
                zr9Var.f.j3.O(false);
                return;
            case 14:
                zr9 zr9Var2 = (zr9) ((View[]) obj2)[0];
                zr9Var2.b = null;
                zr9Var2.c = (h6c) obj;
                zr9Var2.d = null;
                zr9Var2.f.j3.O(false);
                return;
            case 15:
                ((zr9) ((View[]) obj2)[0]).b((g6c) obj);
                return;
            case 16:
                ((Runnable) obj2).run();
                ((w51) obj).c(oo6.M0(2131754481, null)).j();
                return;
            case 17:
                w51.b0((e) obj2).c(oo6.M0(2131754481, null)).j();
                an.h3((wz9) obj);
                return;
            case 18:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    g8e.a().d.a(((es9) obj2).h.a.b(q29.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 19:
                Runnable runnable2 = (Runnable) obj;
                if (((c65) obj2).isShowing()) {
                    runnable2.run();
                    return;
                }
                return;
            case 20:
                vt9 vt9Var = (vt9) obj2;
                if (vt9Var.M == ((eg9) obj)) {
                    vt9Var.M = null;
                    return;
                }
                return;
            case 21:
                vt9 vt9Var2 = (vt9) obj2;
                vt9Var2.d.w((jt9) obj);
                vt9Var2.H0();
                return;
            case 22:
                ((e85) obj).a(md5.c(((xs9) obj2).a) ? new bwe() : new zjd());
                return;
            case 23:
                ((hs) obj2).l((Typeface) obj);
                return;
            case 24:
                ((z63) obj2).onResult((t45) obj);
                return;
            case 25:
                dv9 dv9Var = (dv9) obj2;
                TLObject tLObject4 = (TLObject) obj;
                dv9Var.a2 = false;
                dv9Var.b2 = 0;
                y71 y71Var = dv9Var.Z1;
                y71Var.setLoading(false);
                if (!(tLObject4 instanceof dkc)) {
                    an.F3(4.0f, y71Var, null);
                    return;
                }
                j6c j6cVar = ((dkc) tLObject4).result;
                if (j6cVar == null) {
                    an.F3(4.0f, y71Var, null);
                    return;
                }
                dv9Var.c2 = j6cVar;
                dv9Var.W1.set(j6cVar);
                y71Var.i(oo6.M0(2131754014, null), true, true);
                dv9Var.U0();
                kce kceVar = dv9Var.T1;
                if (kceVar != null) {
                    kceVar.O(true);
                    return;
                }
                return;
            case 26:
                uy9 uy9Var = (uy9) obj2;
                Uri uri = (Uri) obj;
                try {
                    str = an.V0(uri);
                } catch (Exception e4) {
                    lk4.g(e4, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !wr1.t(str)) {
                    try {
                        query = uy9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e5) {
                        e = e5;
                        str2 = null;
                        lk4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = uy9Var.getContext().getContentResolver().openInputStream(uri);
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
                                        lk4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = uy9Var.getContext().getContentResolver().openInputStream(uri);
                                        if (openInputStream == null) {
                                        }
                                        str = str3;
                                        if (TextUtils.isEmpty(str)) {
                                        }
                                    }
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = "document_" + pwa.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = uy9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file3 = new File(gk4.B(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                        try {
                                            an.D(openInputStream, fileOutputStream2);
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
                    openInputStream = uy9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = str3;
                }
                if (TextUtils.isEmpty(str) || !wr1.t(str)) {
                    return;
                }
                an.h3(new eg9(uy9Var, str, (byte) 27));
                return;
            case 27:
                ((uy9) obj2).g2((String) obj);
                return;
            case 28:
                uy9 uy9Var2 = (uy9) obj2;
                gx9 gx9Var = (gx9) obj;
                long j3 = gx9Var.a;
                int i10 = gx9Var.d;
                int i11 = gx9Var.c;
                ArrayList arrayList7 = uy9Var2.w3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList7.size()) {
                        i12 = -1;
                    } else if (((jn0) arrayList7.get(i12)).a != j3) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    View m = uy9Var2.i3.m(i12);
                    if (m instanceof q2a) {
                        q2a q2aVar = (q2a) m;
                        q2aVar.A();
                        jw9 editText = q2aVar.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof d2a)) {
                        if (m instanceof qv9) {
                            jw9 captionEditText = ((qv9) m).getCaptionEditText();
                            captionEditText.P();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    d2a d2aVar = (d2a) m;
                    jw9 m2 = d2aVar.m(gx9Var.b);
                    if (m2 == null) {
                        m2 = d2aVar.m(0);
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
                jn0 jn0Var = (jn0) obj;
                View L1 = jn0Var != null ? ((ly9) obj2).e.L1(jn0Var) : null;
                if (L1 instanceof q2a) {
                    q2a q2aVar2 = (q2a) L1;
                    q2aVar2.A();
                    q2aVar2.getEditText().setSelection(q2aVar2.getEditText().length());
                    return;
                }
                return;
        }
    }
}
