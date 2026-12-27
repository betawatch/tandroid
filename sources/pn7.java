// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pn7(rx1 rx1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = rx1Var;
        this.d = arrayList;
        this.b = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b2, code lost:
    
        if (r1 == null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        l71 l71Var = (l71) this.c;
        at7 at7Var = (at7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = at7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
                while (sQLiteCursor.next()) {
                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                    arrayList.add(TL_account.TL_businessChatLink.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                }
                sQLiteCursor.dispose();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) arrayList.get(i);
                    if (!tL_businessChatLink.entities.isEmpty()) {
                        for (int i2 = 0; i2 < tL_businessChatLink.entities.size(); i2++) {
                            TLRPC.MessageEntity messageEntity = tL_businessChatLink.entities.get(i2);
                            if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                                arrayList4.add(Long.valueOf(((TLRPC.TL_messageEntityMentionName) messageEntity).user_id));
                            } else if (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                arrayList4.add(Long.valueOf(((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id));
                            }
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    at7Var.n0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    at7Var.S(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            sQLiteCursor.dispose();
            an.h3(new io7((Object) l71Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        if (du3.b() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        boolean z = this.b;
        t63 t63Var = (t63) this.c;
        Context context = (Context) this.d;
        boolean z2 = false;
        byte b = 1;
        if (z) {
            ys3[] ys3VarArr = DictationAsr.a;
            ys3 ys3Var = (ys3) t63Var.b;
            long currentTimeMillis = System.currentTimeMillis();
            SharedPreferences g1 = kq7.g1();
            StringBuilder sb = new StringBuilder("tinyasr_checked_");
            sb.append(ys3Var.a);
            boolean z3 = currentTimeMillis - g1.getLong(sb.toString(), 0L) > 86400000;
            if (DictationAsr.N(ys3Var)) {
                if (!ys3Var.l) {
                    ys3Var.l = true;
                    DictationAsr.e.execute(new ts3(ys3Var, b));
                }
                if (!z3) {
                    if (DictationAsr.X() && !new File(DictationAsr.D(), "tinypar.tpar").exists() && du3.b()) {
                        DictationAsr.H(false);
                    }
                }
                DictationAsr.F(ys3Var, false);
            }
        }
        ExecutorService executorService = DictationLid.a;
        if (DictationAsr.R()) {
            ys3[] k0 = DictationAsr.k0();
            int length = k0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ys3 ys3Var2 = k0[i];
                if (DictationAsr.N(ys3Var2) && DictationAsr.V(ys3Var2)) {
                    z2 = true;
                    break;
                }
                i++;
            }
            DictationLid.a(context, z2, true);
        }
    }

    private final void c() {
        he2 he2Var = (he2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        le2 le2Var = he2Var.y.d;
        le2Var.S = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        le2Var.T = true;
        le2Var.getMessagesController().x5(chat.id, 0L, false, false, false, new ge2(he2Var, (byte) 1), new ce2(he2Var, chat, (byte) 4));
    }

    private final void d() {
        ((ur2) this.c).U0((qhe) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        qp3 qp3Var = (qp3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        zp3 zp3Var = qp3Var.b;
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i >= size) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog != null) {
                zp3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        x41 x41Var = new x41(zp3Var.getParentActivity(), null);
        x41Var.b.setText(z ? qo6.G(i2, "NotificationsMutedHintChats", new Object[0]) : qo6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            x41Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            x41Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        q51.g(zp3Var, x41Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        at7 at7Var = (at7) this.c;
        qhe qheVar = (qhe) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = at7Var.b;
            } catch (Exception e) {
                mk4.g(e, true);
            }
            if (sQLiteDatabase == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            StringBuilder sb = new StringBuilder("SELECT id, data, type FROM story_drafts WHERE type = ");
            sb.append(this.b ? "2" : "0 OR type = 1");
            sb.append(" ORDER BY date DESC");
            sQLiteCursor = sQLiteDatabase.queryFinalized(sb.toString(), new Object[0]);
            while (sQLiteCursor.next()) {
                long longValue = sQLiteCursor.longValue(0);
                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(1);
                if (byteBufferValue != null) {
                    try {
                        qx3 qx3Var = new qx3(byteBufferValue);
                        qx3Var.a = longValue;
                        arrayList.add(qx3Var);
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                        arrayList2.add(Long.valueOf(longValue));
                    }
                    byteBufferValue.reuse();
                }
            }
            sQLiteCursor.dispose();
            if (arrayList2.size() > 0) {
                for (int i = 0; i < arrayList2.size(); i++) {
                    sQLiteDatabase.executeFast("DELETE FROM story_drafts WHERE id = " + arrayList2.get(i)).stepThis().dispose();
                }
            }
            sQLiteCursor.dispose();
            an.h3(new ox3(qheVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        hk4 hk4Var = (hk4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        am4 am4Var = !z ? (am4) hk4Var.h.get(str) : (am4) hk4Var.n.get(str);
        hk4Var.y.remove(str);
        if (am4Var != null) {
            hk4Var.n.remove(str);
            hk4Var.e.remove(am4Var);
            hk4Var.f.remove(am4Var);
            if (am4Var.m != 3) {
                am4Var.m = (byte) 2;
                Utilities.d.b(new wl4(am4Var, (byte) 1));
                String str2 = am4Var.l;
                if (str2 == null) {
                    Set set = l90.a;
                } else {
                    l90.a.remove(str2);
                }
                am4Var.o.a();
                am4Var.b();
            }
        }
    }

    private final void h() {
        ((wm4) this.c).k0((ew4) this.d, !this.b);
    }

    private final void i() {
        ((hw4) this.c).V0((ew4) this.d, !this.b);
    }

    private final void j() {
        b35 b35Var = (b35) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = b35Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            b35Var.h = messages_botresults.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < messages_botresults.results.size(); i++) {
                TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i);
                TLRPC.Document document = botInlineResult.document;
                if (document != null) {
                    arrayList.add(document);
                } else {
                    TLRPC.Photo photo = botInlineResult.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (botInlineResult.content != null) {
                        arrayList.add(botInlineResult);
                    }
                }
            }
            b35Var.d = false;
            b35Var.F(false);
            b35Var.f();
        }
    }

    private final void k() {
        mf5 mf5Var = (mf5) this.c;
        e32 e32Var = (e32) this.d;
        boolean z = this.b;
        if (mf5Var.b) {
            return;
        }
        try {
            if (e32Var.b != ((hf5) e32Var.c).l()) {
                mf5Var.c("STORAGE_CANCELED");
                return;
            }
            zvg.b = mf5Var;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.t().P()) {
                mf5Var.c("AUTH_UNAVAILABLE");
                return;
            }
            mf5Var.e = launchActivity;
            try {
                if (z) {
                    mf5Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    mf5Var.d();
                } else {
                    mf5Var.b();
                }
            } catch (Exception e) {
                mk4.g(e, true);
                mf5Var.a();
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
            mf5Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        pm5 pm5Var = (pm5) this.c;
        pm5 pm5Var2 = (pm5) this.d;
        if (this.b) {
            pm5Var.y.removeView(pm5Var2);
        }
        pm5Var2.setVisibility(8);
        pm5Var.D0 = null;
    }

    private final void m() {
        nz5 nz5Var = (nz5) this.c;
        ImageReceiver imageReceiver = (ImageReceiver) this.d;
        int i = 0;
        while (true) {
            int i2 = 3;
            if (i >= 3) {
                return;
            }
            if (i > 0 && !this.b) {
                return;
            }
            if (i == 0) {
                i2 = 1;
            } else if (i == 1) {
                i2 = 0;
            }
            int z = imageReceiver.z(i2);
            if (z != 0) {
                if (i == 0) {
                    HashMap hashMap = nz5Var.l;
                    SparseArray sparseArray = nz5Var.m;
                    String str = (String) sparseArray.get(z);
                    if (str != null) {
                        lz5 lz5Var = (lz5) hashMap.get(str);
                        if (lz5Var != null) {
                            ArrayList arrayList = lz5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                lz5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(z);
                    }
                }
                bz5 bz5Var = (bz5) nz5Var.k.get(z);
                if (bz5Var != null) {
                    bz5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        df dfVar = (df) this.d;
        languageSelectActivity.getClass();
        dfVar.dismiss();
        if (this.b) {
            return;
        }
        an.i3(new ec6(languageSelectActivity, (byte) 2), 10L);
    }

    private final void o() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        e eVar = (e) this.d;
        String str = LaunchActivity.I1;
        launchActivity.v0(eVar, this.b, false);
    }

    private final void p() {
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        ek0 ek0Var = (ek0) this.d;
        String str = LaunchActivity.I1;
        ((ApplicationLoaderImpl) a.a).getClass();
        hk0 e = hk0.e();
        String str2 = e.a;
        ek0 ek0Var2 = (str2 == null || (i = e.b) == 0) ? null : new ek0(str2, i, e.c);
        if (ek0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (hk0.e().j) {
                return;
            }
            if (this.b || ek0Var == null || (pxa.S(ek0Var2.b, ek0Var.b) && ek0Var2.a > ek0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new yee(launchActivity, ek0Var2).show();
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x031d, code lost:
    
        if (r11 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x031f, code lost:
    
        r11.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0322, code lost:
    
        r0 = new fv6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x032c, code lost:
    
        if (r2 >= r1.m()) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x032e, code lost:
    
        r4 = r1.j(r2);
        r7 = (java.util.ArrayList) r1.n(r2);
        r8 = r7.size();
        r11 = r3;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x033e, code lost:
    
        if (r9 >= r8) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0340, code lost:
    
        r12 = r7.get(r9);
        r9 = r9 + 1;
        r12 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x034a, code lost:
    
        if (r13 == 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x034c, code lost:
    
        r14 = r10.r0;
        r15 = r12.id;
        r14 = (fv6) r14.a;
        r3 = (android.util.SparseIntArray) r14.f(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x035c, code lost:
    
        if (r3 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0363, code lost:
    
        if (r3.get(r13, -1) != r15) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0365, code lost:
    
        r3.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x036c, code lost:
    
        if (r3.size() != 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x036e, code lost:
    
        r14.l(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0371, code lost:
    
        r3 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0373, code lost:
    
        if (r3 == 0) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0375, code lost:
    
        r3 = r10.d0(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x037a, code lost:
    
        if (r3 == null) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x037c, code lost:
    
        if (r11 != 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x037e, code lost:
    
        r11 = qz6.r(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0383, code lost:
    
        r11.add(new vh7(r10.currentAccount, r3, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x038f, code lost:
    
        r2 = r2 + 1;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0397, code lost:
    
        if (r0.i() != false) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0399, code lost:
    
        an.h3(new sq7(r10, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03a2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x030b, code lost:
    
        if (r11 != null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x05be, code lost:
    
        if (yg2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x05d7, code lost:
    
        if (yg2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0508  */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v53 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        TLRPC.Message message;
        int i2;
        TLRPC.Peer peer;
        int i3;
        TLRPC.Message message2;
        fv6 fv6Var;
        Integer num;
        fv6 fv6Var2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        int i4;
        byte b = this.a;
        long j = 0;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = kq7Var.V;
                ConcurrentHashMap concurrentHashMap2 = kq7Var.U;
                Integer num2 = 0;
                boolean z2 = this.b;
                if (!z2) {
                    kq7Var.o(tL_messages_dialogs.dialogs);
                }
                fv6 fv6Var3 = new fv6();
                fv6 fv6Var4 = new fv6();
                fv6 fv6Var5 = new fv6(tL_messages_dialogs.users.size());
                fv6 fv6Var6 = new fv6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    fv6Var5.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    fv6Var6.k(chat.id, chat);
                }
                ArrayList arrayList2 = new ArrayList();
                int i7 = 0;
                fv6 fv6Var7 = fv6Var5;
                fv6 fv6Var8 = fv6Var6;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message3 = tL_messages_dialogs.messages.get(i7);
                    long j2 = kq7Var.x2;
                    if ((j2 == 0 || j2 != message3.dialog_id) && (peer = message3.peer_id) != null) {
                        i3 = i7;
                        message2 = message3;
                        long j3 = peer.channel_id;
                        if (j3 != 0) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) fv6Var8.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) fv6Var8.f(j4);
                                if (chat3 != null) {
                                    if (chat3.migrated_to == null) {
                                        break;
                                    }
                                    fv6Var = fv6Var7;
                                    num = num2;
                                    fv6Var2 = fv6Var8;
                                }
                            }
                        }
                        i7 = i3 + 1;
                        fv6Var8 = fv6Var2;
                        num2 = num;
                        fv6Var7 = fv6Var;
                    } else {
                        i3 = i7;
                        message2 = message3;
                    }
                    fv6Var = fv6Var7;
                    fv6 fv6Var9 = fv6Var8;
                    vh7 vh7Var = new vh7(kq7Var.currentAccount, message2, fv6Var, fv6Var9, false, false);
                    fv6Var2 = fv6Var9;
                    arrayList2.add(vh7Var);
                    long E0 = vh7.E0(vh7Var.k);
                    ArrayList arrayList3 = (ArrayList) fv6Var4.f(E0);
                    if (arrayList3 == null) {
                        num = num2;
                        arrayList3 = new ArrayList(1);
                    } else {
                        num = num2;
                    }
                    arrayList3.add(vh7Var);
                    fv6Var4.k(E0, arrayList3);
                    i7 = i3 + 1;
                    fv6Var8 = fv6Var2;
                    num2 = num;
                    fv6Var7 = fv6Var;
                }
                Integer num3 = num2;
                fv6 fv6Var10 = fv6Var8;
                kq7Var.getFileLoader().m(arrayList2);
                for (0; i < tL_messages_dialogs.dialogs.size(); i + 1) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    dm3.w(dialog);
                    long j5 = kq7Var.x2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (dm3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) fv6Var10.f(-dialog.id);
                            i = (chat4 != null && yg2.r0(chat4)) ? i + 1 : 0;
                        } else if (dm3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) fv6Var10.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (yg2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) fv6Var4.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            vh7 vh7Var2 = (vh7) arrayList.get(i9);
                            if (vh7Var2 != null && (message = vh7Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    fv6Var3.k(dialog.id, dialog);
                    longSparseIntArray.put(dialog.id, dialog.unread_count);
                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                    if (num4 == null) {
                        num4 = num3;
                    }
                    int i10 = dialog.read_inbox_max_id;
                    int i11 = dialog.top_message;
                    if (i10 > i11) {
                        dialog.read_inbox_max_id = i11;
                    }
                    int intValue = num4.intValue();
                    int i12 = dialog.top_message;
                    if (intValue > i12) {
                        num4 = Integer.valueOf(i12);
                    }
                    concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num4.intValue(), dialog.read_inbox_max_id)));
                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                    if (num5 == null) {
                        num5 = num3;
                    }
                    concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num5.intValue(), dialog.read_outbox_max_id)));
                }
                an.h3(new roa((byte) 11, (Object) kq7Var, (Object) tL_messages_dialogs, (Object) fv6Var3, (Object) fv6Var4, (Object) longSparseIntArray, z2));
                return;
            case 1:
                at7 at7Var = (at7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (a41.a) {
                        mk4.b(at7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    at7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    at7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = at7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement = at7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                        try {
                            Iterator it = hashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                yz2 yz2Var = (yz2) ((Map.Entry) it.next()).getValue();
                                ArrayList arrayList4 = yz2Var.e;
                                ArrayList arrayList5 = yz2Var.g;
                                if (!arrayList4.isEmpty() && !arrayList5.isEmpty()) {
                                    executeFast.requery();
                                    executeFast.bindString(1, yz2Var.b);
                                    executeFast.bindInteger(2, yz2Var.a);
                                    executeFast.bindString(3, yz2Var.i);
                                    executeFast.bindString(4, yz2Var.j);
                                    executeFast.bindInteger(5, yz2Var.l);
                                    executeFast.step();
                                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindString(1, yz2Var.b);
                                        sQLitePreparedStatement.bindString(2, (String) arrayList4.get(i13));
                                        sQLitePreparedStatement.bindString(3, (String) arrayList5.get(i13));
                                        sQLitePreparedStatement.bindInteger(4, ((Integer) yz2Var.h.get(i13)).intValue());
                                        sQLitePreparedStatement.step();
                                    }
                                }
                            }
                            executeFast.dispose();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement2 = executeFast;
                            try {
                                at7Var.p(e, true);
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                sQLiteDatabase2 = at7Var.b;
                                if (sQLiteDatabase2 == null) {
                                    return;
                                }
                                sQLiteDatabase2.commitTransaction();
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                sQLiteDatabase = at7Var.b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.commitTransaction();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLitePreparedStatement2 = executeFast;
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = at7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                        try {
                            sQLitePreparedStatement.dispose();
                            at7Var.b.commitTransaction();
                            if (z) {
                                at7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                at7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                at7Var.a.b(new zr7(at7Var, false, false ? 1 : 0));
                            }
                            sQLiteDatabase2 = at7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = null;
                            at7Var.p(e, true);
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase2 = at7Var.b;
                            if (sQLiteDatabase2 == null) {
                            }
                            sQLiteDatabase2.commitTransaction();
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLitePreparedStatement2 = null;
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = at7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLitePreparedStatement2 = executeFast;
                        sQLitePreparedStatement = null;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLitePreparedStatement2 = executeFast;
                        sQLitePreparedStatement = null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    sQLitePreparedStatement = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = null;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                at7 at7Var2 = (at7) obj2;
                fv6 fv6Var11 = (fv6) obj;
                fv6 fv6Var12 = new fv6();
                if (z) {
                    try {
                        at7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        at7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = at7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < fv6Var11.m()) {
                    try {
                        try {
                            try {
                                long j6 = fv6Var11.j(i14);
                                ArrayList arrayList6 = (ArrayList) fv6Var11.n(i14);
                                if (arrayList6 != null) {
                                    fv6Var12.k(j6, at7Var2.Z(arrayList6, j6));
                                    for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindLong(1, j6);
                                        sQLitePreparedStatement4.bindInteger(2, ((Integer) arrayList6.get(i15)).intValue());
                                        sQLitePreparedStatement4.step();
                                    }
                                }
                                i14++;
                                sQLitePreparedStatement5 = null;
                            } catch (Exception e6) {
                                e = e6;
                                sQLitePreparedStatement3 = null;
                                at7Var2.p(e, true);
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            sQLitePreparedStatement5 = sQLitePreparedStatement4;
                            if (sQLitePreparedStatement5 != null) {
                                sQLitePreparedStatement5.dispose();
                            }
                            throw th;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        sQLitePreparedStatement3 = sQLitePreparedStatement5;
                    }
                }
                int i16 = 0;
                while (i16 < fv6Var11.m()) {
                    long j7 = fv6Var11.j(i16);
                    ArrayList arrayList7 = (ArrayList) fv6Var11.n(i16);
                    q57 mediaDataController = at7Var2.getMediaDataController();
                    zs7 a = zs7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        an.h3(new rt6((Object) mediaDataController, (Object) sQLitePreparedStatement3, (Object) a, (byte) 11));
                        String join = TextUtils.join(",", arrayList7);
                        SQLiteDatabase sQLiteDatabase3 = at7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        at7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e8) {
                        e = e8;
                        at7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z) {
                    at7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                ib ibVar = (ib) obj2;
                String str = (String) obj;
                za zaVar = ibVar.x;
                ArrayList arrayList8 = ibVar.y;
                arrayList8.clear();
                zda.a().getClass();
                ArrayList arrayList9 = new ArrayList();
                try {
                    JSONArray jSONArray = d6h.b(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList9.add(jSONArray.getString(i17));
                    }
                } catch (Exception e9) {
                    mk4.g(e9, false);
                    try {
                        JSONArray jSONArray2 = d6h.c(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList9.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e10) {
                        mk4.g(e10, false);
                        try {
                            JSONArray b2 = d6h.b(str);
                            for (int i19 = 0; i19 < b2.length(); i19++) {
                                String string = b2.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList9.add(string);
                                }
                            }
                        } catch (Exception e11) {
                            mk4.g(e11, false);
                        }
                    }
                }
                arrayList8.addAll(arrayList9);
                zaVar.j3.O(true);
                if (z != (!arrayList8.isEmpty())) {
                    zaVar.i3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                df dfVar = (df) obj2;
                View view = (View) obj;
                if (view instanceof mqd) {
                    mqd mqdVar = (mqd) view;
                    if (mqdVar.a) {
                        mqdVar.a = false;
                        mqdVar.invalidate();
                    }
                }
                if (z) {
                    dfVar.dismiss();
                    return;
                }
                return;
            case 5:
                int i20 = AnimatedPhoneNumberEditText.f2;
                ((AnimatedPhoneNumberEditText) obj2).C((String) obj, z);
                return;
            case 6:
                a();
                return;
            case 7:
                ((CameraController) obj2).lambda$initCamera$4(z, (Runnable) obj);
                return;
            case 8:
                ((rx1) obj2).qb(z ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((rx1) obj2).sd((vh7) obj, z);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                rx1 rx1Var = ((bx1) obj2).a;
                rx1Var.Kc.b();
                if (!(tLObject instanceof TLRPC.TL_messages_stickerSet)) {
                    x51.b0(rx1Var).Q(R.raw.error, 36, qo6.M0(z ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) rx1Var).currentAccount;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                q57.e0(i4).N1(tL_messages_stickerSet, false);
                if (rx1Var.getParentActivity() == null || rx1Var.getParentActivity() == null) {
                    return;
                }
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (!z) {
                    bob bobVar = new bob(rx1Var.getParentActivity(), rx1Var, tL_inputStickerSetID, null, rx1Var.e0, rx1Var.Na);
                    boolean g8 = rx1Var.g8();
                    bobVar.j0 = g8;
                    bobVar.h = g8;
                    rx1Var.showDialog(bobVar);
                    return;
                }
                ArrayList arrayList10 = new ArrayList(1);
                arrayList10.add(tL_inputStickerSetID);
                i54 i54Var = new i54(rx1Var, rx1Var.getParentActivity(), rx1Var.Na, arrayList10);
                boolean g82 = rx1Var.g8();
                i54Var.j0 = g82;
                i54Var.h = g82;
                rx1Var.showDialog(i54Var);
                return;
            case 11:
                b();
                return;
            case 12:
                ((t42) obj2).d0((EditTextBoldCursor) obj, z, 10);
                return;
            case 13:
                ((jhe) obj2).a((Bitmap) obj, Boolean.valueOf(z));
                return;
            case 14:
                od2 od2Var = (od2) obj2;
                pd2 pd2Var = od2Var.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pd2Var.r2, pd2Var.getContext());
                String M0 = qo6.M0(2131743121, null);
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.V = M0;
                dfVar2.X = qo6.M0(2131743122, null);
                alertDialog$Builder.j(qo6.M0(2131747396, null), new vi((Object) od2Var, obj, z, (byte) 6));
                alertDialog$Builder.o();
                return;
            case 15:
                c();
                return;
            case 16:
                d();
                return;
            case 17:
                e();
                return;
            case 18:
                f();
                return;
            case 19:
                g();
                return;
            case 20:
                h();
                return;
            case 21:
                i();
                return;
            case 22:
                j();
                return;
            case 23:
                k();
                return;
            case 24:
                l();
                return;
            case 25:
                m();
                return;
            case 26:
                n();
                return;
            case 27:
                o();
                return;
            case 28:
                p();
                return;
            default:
                xz6 xz6Var = (xz6) obj2;
                xz6Var.getMessagesController().S1().r0(xz6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ pn7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ pn7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ pn7(boolean z, t63 t63Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = t63Var;
        this.d = context;
    }
}
