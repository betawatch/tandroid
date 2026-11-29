// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.database.Cursor;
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
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d29(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:173|174|175|(3:222|223|(10:225|226|(2:217|218)|179|(1:181)|182|183|184|(1:(1:187))(7:189|190|191|192|193|194|195)|188))|177|(0)|179|(0)|182|183|184|(0)(0)|188) */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0407, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0408, code lost:
    
        fd4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0373 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x07d2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        g19 g19Var;
        TLRPC.Message message;
        String str;
        String str2;
        InputStream openInputStream;
        Cursor query;
        TLRPC.Document document;
        TLRPC.PhotoSize w;
        TLRPC.Photo photo;
        TLRPC.Document document2;
        TLRPC.Document document3;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r9 = null;
        r9 = null;
        String str3 = null;
        r9 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        ArrayList arrayList = null;
        sQLitePreparedStatement = null;
        char c = 1;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                i29 i29Var = (i29) this.b;
                File file = (File) this.c;
                Activity parentActivity = i29Var.getParentActivity();
                if (parentActivity != null) {
                    MediaController.g0(file.getAbsolutePath(), parentActivity, 0, file.getName(), "image/png", new b29(i29Var, c == true ? 1 : 0));
                    return;
                }
                return;
            case 1:
                w29 w29Var = (w29) this.b;
                g19 g19Var2 = (g19) this.c;
                h19 h19Var = w29Var.t0;
                if (h19Var.q == 2 && h19Var.o < 1.0f) {
                    h19Var.m = g19Var2;
                    w29Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                w29Var.r2 = w29.j(w29Var.p2, 0.03f, 0.005f);
                w29Var.p2 = currentAnimationTimeMillis;
                g19 g19Var3 = h19Var.m;
                if (g19Var3 == null) {
                    h19Var.m = g19Var2;
                    h19Var.n = null;
                    h19Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (h19Var.o < 1.0f && (g19Var = h19Var.n) != null) {
                    g19Var3 = g19Var;
                }
                h19Var.n = g19Var3;
                h19Var.m = g19Var2;
                h19Var.o = 0.0f;
                h19Var.q = i;
                h19Var.p = System.currentTimeMillis();
                boolean[] zArr = h19Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = h19Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        h19Var.G = i == 1;
                        return;
                    }
                }
                int i3 = h19Var.n.e;
                h19Var.s = new boolean[i3 * i3];
                h19Var.G = i == 1;
                return;
            case 2:
                ((rfc) this.b).a((g19) this.c);
                return;
            case 3:
                nh7 nh7Var = (nh7) this.b;
                p39 p39Var = (p39) this.c;
                try {
                    try {
                        sQLitePreparedStatement = nh7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, p39Var.a);
                        sQLitePreparedStatement.bindString(2, p39Var.b);
                        sQLitePreparedStatement.bindInteger(3, p39Var.c);
                        sQLitePreparedStatement.bindInteger(4, p39Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 4:
                q39 q39Var = (q39) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList2 = q39Var.b;
                int i4 = q39Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    ye7.t1(i4).k4(tL_messages_quickReplies.users, false);
                    ye7.t1(i4).d4(tL_messages_quickReplies.chats, false);
                    nh7.a0(i4).n1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ArrayList arrayList3 = new ArrayList();
                    for (int i5 = 0; i5 < tL_messages_quickReplies.quick_replies.size(); i5++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i5);
                        p39 p39Var2 = new p39();
                        p39Var2.a = tL_quickReply.shortcut_id;
                        p39Var2.b = tL_quickReply.shortcut;
                        p39Var2.f = tL_quickReply.count;
                        p39Var2.d = tL_quickReply.top_message;
                        p39Var2.c = i5;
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
                            s67 s67Var = new s67(i4, message, false, true);
                            p39Var2.e = s67Var;
                            s67Var.r0(false);
                            p39Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList3.add(p39Var2);
                    }
                    arrayList = arrayList3;
                }
                q39Var.e = false;
                if (arrayList != null) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
                q39Var.f = true;
                q39Var.l();
                op7.f(i4).k(op7.F1, new Object[0]);
                return;
            case 5:
                q39 q39Var2 = (q39) this.b;
                nh7 nh7Var2 = (nh7) this.c;
                ArrayList arrayList4 = q39Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = nh7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                            p39 p39Var3 = (p39) arrayList4.get(i7);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, p39Var3.a);
                            sQLitePreparedStatement2.bindString(2, p39Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, p39Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, p39Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Exception e2) {
                        fd4.g(e2, true);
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
            case 6:
                y39 y39Var = (y39) this.b;
                y39Var.b.add((String) this.c);
                y39Var.invalidate();
                return;
            case 7:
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
            case 8:
                r59 r59Var = (r59) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = r59Var.r;
                r59Var.n.addAll(arrayList5);
                int size = arrayList5.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList5.get(i8);
                    i8++;
                    q59 q59Var = (q59) obj;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList6.size()) {
                            TLObject tLObject2 = ((q59) arrayList6.get(i9)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = q59Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i9++;
                            } else if (q59Var.c > 0) {
                                ((q59) arrayList6.get(i9)).c = q59Var.c;
                            }
                        } else {
                            arrayList6.add(q59Var);
                        }
                    }
                }
                uu2 uu2Var = r59Var.x;
                if (uu2Var != null) {
                    uu2Var.accept(arrayList5);
                }
                r59Var.a();
                return;
            case 9:
                m79 m79Var = (m79) this.b;
                j79 j79Var = (j79) this.c;
                m79Var.getClass();
                ((jm5) m79Var.w).c(j79Var.a, true, 0.0f, 0.0f);
                j79Var.X.c(false);
                m79Var.P = null;
                m79Var.Q = false;
                m79Var.R = null;
                return;
            case 10:
                hd9 hd9Var = (hd9) this.b;
                Runnable runnable = (Runnable) this.c;
                fd9 fd9Var = hd9Var.d;
                if (fd9Var == null || !fd9Var.f) {
                    return;
                }
                fd9Var.a();
                runnable.run();
                return;
            case 11:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                ge9 ge9Var = (ge9) viewArr[0];
                ge9Var.b = null;
                ge9Var.c = tL_reportResultChooseOption;
                ge9Var.d = null;
                ge9Var.f.g3.O(false);
                return;
            case 12:
                View[] viewArr2 = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                ge9 ge9Var2 = (ge9) viewArr2[0];
                ge9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                ge9Var2.c = null;
                ge9Var2.d = null;
                ge9Var2.f.g3.O(false);
                return;
            case 13:
                ((ge9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 14:
                vo1 vo1Var = (vo1) this.b;
                d41 d41Var = (d41) this.c;
                vo1Var.run();
                d41Var.c(nd6.M0(2131754481, null)).j();
                return;
            case 15:
                e eVar = (e) this.b;
                op9 op9Var = (op9) this.c;
                d41.b0(eVar).c(nd6.M0(2131754481, null)).j();
                hm.c3(op9Var);
                return;
            case 16:
                le9 le9Var = (le9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    i8c.a().d.a(le9Var.h.a.b(dp8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 17:
                ((rfc) this.c).a(r35.c(((kf9) this.b).a) ? new ytc() : new tkb());
                return;
            case 18:
                ((ir) this.b).h((Typeface) this.c);
                return;
            case 19:
                ((o33) this.b).onResult((tw4) this.c);
                return;
            case 20:
                oh9 oh9Var = (oh9) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                oh9Var.b2 = false;
                oh9Var.c2 = 0;
                c61 c61Var = oh9Var.a2;
                c61Var.setLoading(false);
                if (!(tLObject4 instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    hm.A3(4.0f, c61Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject4).result;
                if (richMessage == null) {
                    hm.A3(4.0f, c61Var, null);
                    return;
                }
                oh9Var.d2 = richMessage;
                oh9Var.X1.set(richMessage);
                c61Var.i(nd6.M0(2131754022, null), true, true);
                oh9Var.Z0();
                ncc nccVar = oh9Var.U1;
                if (nccVar != null) {
                    nccVar.O(true);
                    return;
                }
                return;
            case 21:
                hl9 hl9Var = (hl9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = hm.S0(uri);
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    str = null;
                }
                if (TextUtils.isEmpty(str) || !bq1.t(str)) {
                    try {
                        query = hl9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    } catch (Exception e4) {
                        e = e4;
                        str2 = null;
                        fd4.g(e, true);
                        if (TextUtils.isEmpty(str2)) {
                        }
                        String replace = str2.replace('/', '_').replace('\\', '_');
                        openInputStream = hl9Var.getContext().getContentResolver().openInputStream(uri);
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
                                    } catch (Exception e5) {
                                        e = e5;
                                        fd4.g(e, true);
                                        if (TextUtils.isEmpty(str2)) {
                                        }
                                        String replace2 = str2.replace('/', '_').replace('\\', '_');
                                        openInputStream = hl9Var.getContext().getContentResolver().openInputStream(uri);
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
                                    str2 = "document_" + rha.p();
                                }
                                String replace22 = str2.replace('/', '_').replace('\\', '_');
                                openInputStream = hl9Var.getContext().getContentResolver().openInputStream(uri);
                                if (openInputStream == null) {
                                    try {
                                        File file2 = new File(ad4.z(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        try {
                                            hm.D(openInputStream, fileOutputStream);
                                            fileOutputStream.close();
                                            String absolutePath = file2.getAbsolutePath();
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
                    openInputStream = hl9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str = str3;
                }
                if (TextUtils.isEmpty(str) || !bq1.t(str)) {
                    return;
                }
                hm.c3(new d29(hl9Var, str, (byte) 22));
                return;
            case 22:
                ((hl9) this.b).Z1((String) this.c);
                return;
            case 23:
                hl9 hl9Var2 = (hl9) this.b;
                rj9 rj9Var = (rj9) this.c;
                long j2 = rj9Var.a;
                int i10 = rj9Var.d;
                int i11 = rj9Var.c;
                ArrayList arrayList7 = hl9Var2.t3;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList7.size()) {
                        i12 = -1;
                    } else if (((ml0) arrayList7.get(i12)).a != j2) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    View m = hl9Var2.f3.m(i12);
                    if (m instanceof cp9) {
                        cp9 cp9Var = (cp9) m;
                        cp9Var.A();
                        vi9 editText = cp9Var.getEditText();
                        int length2 = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i11, length2)), Math.max(0, Math.min(i10, length2)));
                        return;
                    }
                    if (!(m instanceof po9)) {
                        if (m instanceof bi9) {
                            vi9 captionEditText = ((bi9) m).getCaptionEditText();
                            captionEditText.O();
                            int length3 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i11, length3)), Math.max(0, Math.min(i10, length3)));
                            return;
                        }
                        return;
                    }
                    po9 po9Var = (po9) m;
                    vi9 n = po9Var.n(rj9Var.b);
                    if (n == null) {
                        n = po9Var.n(0);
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
            case 24:
                yk9 yk9Var = (yk9) this.b;
                ml0 ml0Var = (ml0) this.c;
                View E1 = ml0Var != null ? yk9Var.e.E1(ml0Var) : null;
                if (E1 instanceof cp9) {
                    cp9 cp9Var2 = (cp9) E1;
                    cp9Var2.A();
                    cp9Var2.getEditText().setSelection(cp9Var2.getEditText().length());
                    return;
                }
                return;
            case 25:
                km9 km9Var = (km9) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                boolean z = km9Var.e;
                boolean z2 = km9Var.d;
                jm9 jm9Var = km9Var.s;
                if (km9Var.x) {
                    return;
                }
                km9Var.E = 0;
                if (km9Var.c || z2 || z) {
                    if ((tLObject5 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject5).document) != null) {
                        if (!z) {
                            if (z2) {
                                km9Var.y = true;
                                km9Var.e();
                                jm9Var.f(document);
                                return;
                            } else {
                                km9Var.y = true;
                                km9Var.e();
                                jm9Var.d(document);
                                return;
                            }
                        }
                        int i13 = km9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            km9Var.y = true;
                            km9Var.e();
                            jm9Var.a();
                            return;
                        }
                        km9Var.y = true;
                        km9Var.e();
                        if (!TextUtils.isEmpty(km9Var.G) && s67.W2(document) && (w = ad4.w(document.thumbs, op7.q5, false, null, false)) != null) {
                            ad4.G(i13).e0(km9Var.G, w);
                            File file3 = new File(km9Var.G);
                            ad4.G(i13);
                            hm.F(file3, ad4.J(w, null, true, true));
                        }
                        jm9Var.e(document);
                        return;
                    }
                } else if ((tLObject5 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject5).photo) != null) {
                    km9Var.y = true;
                    km9Var.e();
                    jm9Var.c(photo);
                    return;
                }
                km9Var.y = true;
                km9Var.e();
                jm9Var.a();
                return;
            case 26:
                km9 km9Var2 = (km9) this.b;
                String str4 = (String) this.c;
                if (km9Var2.x || km9Var2.y) {
                    return;
                }
                km9Var2.a(str4);
                return;
            case 27:
                so9 m2 = ((po9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m2 != null) {
                    vi9 vi9Var = m2.a;
                    vi9Var.O();
                    vi9Var.setSelection(vi9Var.length());
                    return;
                }
                return;
            case 28:
                qp9 qp9Var = (qp9) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                if (tLObject6 != null) {
                    if (tLObject6 instanceof TL_account.TL_savedRingtonesNotModified) {
                        qp9Var.f(true);
                    } else if (tLObject6 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject6;
                        ArrayList<TLRPC.Document> arrayList8 = tL_savedRingtones.ringtones;
                        ArrayList arrayList9 = qp9Var.e;
                        if (!qp9Var.f) {
                            qp9Var.f(false);
                            qp9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size2 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size2) {
                            Object obj2 = arrayList9.get(i14);
                            i14++;
                            pp9 pp9Var = (pp9) obj2;
                            if (pp9Var.b != null && (document2 = pp9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), pp9Var.b);
                            }
                        }
                        arrayList9.clear();
                        SharedPreferences d = qp9Var.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList8.size());
                        for (int i15 = 0; i15 < arrayList8.size(); i15++) {
                            TLRPC.Document document4 = arrayList8.get(i15);
                            String str5 = (String) hashMap.get(Long.valueOf(document4.id));
                            SerializedData serializedData = new SerializedData(document4.getObjectSize());
                            document4.serializeToStream(serializedData);
                            edit.putString("tone_document" + i15, Utilities.f(serializedData.toByteArray()));
                            if (str5 != null) {
                                edit.putString("tone_local_path" + i15, str5);
                            }
                            pp9 pp9Var2 = new pp9();
                            pp9Var2.a = document4;
                            pp9Var2.b = str5;
                            int i16 = qp9Var.d;
                            qp9Var.d = i16 + 1;
                            pp9Var2.c = i16;
                            arrayList9.add(pp9Var2);
                        }
                        edit.apply();
                        op7.f(qp9Var.c).k(op7.h5, new Object[0]);
                        SharedPreferences.Editor edit2 = qp9Var.d().edit();
                        long j3 = tL_savedRingtones.hash;
                        qp9.g = j3;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j3);
                        long currentTimeMillis = System.currentTimeMillis();
                        qp9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    qp9Var.b();
                    return;
                }
                return;
            default:
                qp9 qp9Var2 = (qp9) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                for (int i17 = 0; i17 < arrayList10.size(); i17++) {
                    pp9 pp9Var3 = (pp9) arrayList10.get(i17);
                    if (pp9Var3 != null && ((TextUtils.isEmpty(pp9Var3.b) || !new File(pp9Var3.b).exists()) && (document3 = pp9Var3.a) != null)) {
                        ad4.G(qp9Var2.c);
                        File I = ad4.I(document3);
                        if (I == null || !I.exists()) {
                            hm.c3(new op9(qp9Var2, document3, objArr == true ? 1 : 0));
                        }
                    }
                }
                return;
        }
    }
}
