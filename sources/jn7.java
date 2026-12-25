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
import org.json.JSONObject;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jn7(wx1 wx1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = wx1Var;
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
        p71 p71Var = (p71) this.c;
        qs7 qs7Var = (qs7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = qs7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    qs7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    qs7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            sQLiteCursor.dispose();
            cn.g3(new bo7((Object) p71Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        if (hu3.b() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        boolean z = this.b;
        z63 z63Var = (z63) this.c;
        Context context = (Context) this.d;
        boolean z2 = false;
        byte b = 1;
        if (z) {
            dt3[] dt3VarArr = DictationAsr.a;
            dt3 dt3Var = (dt3) z63Var.b;
            long currentTimeMillis = System.currentTimeMillis();
            SharedPreferences g1 = cq7.g1();
            StringBuilder sb = new StringBuilder("tinyasr_checked_");
            sb.append(dt3Var.a);
            boolean z3 = currentTimeMillis - g1.getLong(sb.toString(), 0L) > 86400000;
            if (DictationAsr.N(dt3Var)) {
                if (!dt3Var.l) {
                    dt3Var.l = true;
                    DictationAsr.e.execute(new ys3(dt3Var, b));
                }
                if (!z3) {
                    if (DictationAsr.X() && !new File(DictationAsr.D(), "tinypar.tpar").exists() && hu3.b()) {
                        DictationAsr.H(false);
                    }
                }
                DictationAsr.F(dt3Var, false);
            }
        }
        ExecutorService executorService = DictationLid.a;
        if (DictationAsr.R()) {
            dt3[] k0 = DictationAsr.k0();
            int length = k0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                dt3 dt3Var2 = k0[i];
                if (DictationAsr.N(dt3Var2) && DictationAsr.V(dt3Var2)) {
                    z2 = true;
                    break;
                }
                i++;
            }
            DictationLid.a(context, z2, true);
        }
    }

    private final void c() {
        ud2 ud2Var = (ud2) this.c;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
        wd2 wd2Var = ud2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wd2Var.r2, wd2Var.getContext());
        String M0 = uo6.M0(2131743121, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131743122, null);
        alertDialog$Builder.j(uo6.M0(2131747396, null), new wi((Object) ud2Var, (Object) tL_username, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void d() {
        oe2 oe2Var = (oe2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        se2 se2Var = oe2Var.y.d;
        se2Var.S = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        se2Var.T = true;
        se2Var.getMessagesController().w5(chat.id, 0L, false, false, false, new ne2(oe2Var, (byte) 1), new je2(oe2Var, chat, (byte) 4));
    }

    private final void e() {
        boolean z;
        vp3 vp3Var = (vp3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        eq3 eq3Var = vp3Var.b;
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
                eq3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        b51 b51Var = new b51(eq3Var.getParentActivity(), null);
        b51Var.b.setText(z ? uo6.G(i2, "NotificationsMutedHintChats", new Object[0]) : uo6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            b51Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            b51Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        u51.g(eq3Var, b51Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        qs7 qs7Var = (qs7) this.c;
        cxc cxcVar = (cxc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = qs7Var.b;
            } catch (Exception e) {
                rk4.g(e, true);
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
                        ux3 ux3Var = new ux3(byteBufferValue);
                        ux3Var.a = longValue;
                        arrayList.add(ux3Var);
                    } catch (Exception e2) {
                        rk4.g(e2, true);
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
            cn.g3(new sx3(cxcVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        mk4 mk4Var = (mk4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        fm4 fm4Var = !z ? (fm4) mk4Var.h.get(str) : (fm4) mk4Var.n.get(str);
        mk4Var.y.remove(str);
        if (fm4Var != null) {
            mk4Var.n.remove(str);
            mk4Var.e.remove(fm4Var);
            mk4Var.f.remove(fm4Var);
            if (fm4Var.m != 3) {
                fm4Var.m = (byte) 2;
                Utilities.d.b(new bm4(fm4Var, (byte) 1));
                String str2 = fm4Var.l;
                if (str2 == null) {
                    Set set = n90.a;
                } else {
                    n90.a.remove(str2);
                }
                fm4Var.o.a();
                fm4Var.b();
            }
        }
    }

    private final void h() {
        ((lw4) this.c).V0((iw4) this.d, !this.b);
    }

    private final void i() {
        f35 f35Var = (f35) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = f35Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            f35Var.h = messages_botresults.next_offset;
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
            f35Var.d = false;
            f35Var.F(false);
            f35Var.f();
        }
    }

    private final void j() {
        qf5 qf5Var = (qf5) this.c;
        j32 j32Var = (j32) this.d;
        boolean z = this.b;
        if (qf5Var.b) {
            return;
        }
        try {
            if (j32Var.b != ((lf5) j32Var.c).l()) {
                qf5Var.c("STORAGE_CANCELED");
                return;
            }
            kbf.b = qf5Var;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.s().P()) {
                qf5Var.c("AUTH_UNAVAILABLE");
                return;
            }
            qf5Var.e = launchActivity;
            try {
                if (z) {
                    qf5Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    qf5Var.d();
                } else {
                    qf5Var.b();
                }
            } catch (Exception e) {
                rk4.g(e, true);
                qf5Var.a();
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
            qf5Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void k() {
        um5 um5Var = (um5) this.c;
        um5 um5Var2 = (um5) this.d;
        if (this.b) {
            um5Var.y.removeView(um5Var2);
        }
        um5Var2.setVisibility(8);
        um5Var.D0 = null;
    }

    private final void l() {
        sz5 sz5Var = (sz5) this.c;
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
                    HashMap hashMap = sz5Var.l;
                    SparseArray sparseArray = sz5Var.m;
                    String str = (String) sparseArray.get(z);
                    if (str != null) {
                        qz5 qz5Var = (qz5) hashMap.get(str);
                        if (qz5Var != null) {
                            ArrayList arrayList = qz5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                qz5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(z);
                    }
                }
                gz5 gz5Var = (gz5) sz5Var.k.get(z);
                if (gz5Var != null) {
                    gz5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void m() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        ef efVar = (ef) this.d;
        languageSelectActivity.getClass();
        efVar.dismiss();
        if (this.b) {
            return;
        }
        cn.h3(new jc6(languageSelectActivity, (byte) 2), 10L);
    }

    private final void n() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        e eVar = (e) this.d;
        String str = LaunchActivity.I1;
        launchActivity.v0(eVar, this.b, false);
    }

    private final void o() {
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        hk0 hk0Var = (hk0) this.d;
        String str = LaunchActivity.I1;
        ((ApplicationLoaderImpl) a.a).getClass();
        kk0 e = kk0.e();
        String str2 = e.a;
        hk0 hk0Var2 = (str2 == null || (i = e.b) == 0) ? null : new hk0(str2, i, e.c);
        if (hk0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (kk0.e().j) {
                return;
            }
            if (this.b || hk0Var == null || (xwa.S(hk0Var2.b, hk0Var.b) && hk0Var2.a > hk0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new kuc(launchActivity, hk0Var2).show();
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:128|129|(3:131|(2:134|132)|135)(1:137)|136)|125|126) */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02f4, code lost:
    
        if (r11 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02f6, code lost:
    
        r11.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02f9, code lost:
    
        r0 = new jv6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0303, code lost:
    
        if (r2 >= r1.m()) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0305, code lost:
    
        r4 = r1.j(r2);
        r7 = (java.util.ArrayList) r1.n(r2);
        r8 = r7.size();
        r11 = r3;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0315, code lost:
    
        if (r9 >= r8) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0317, code lost:
    
        r12 = r7.get(r9);
        r9 = r9 + 1;
        r12 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0321, code lost:
    
        if (r13 == 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0323, code lost:
    
        r14 = r10.r0;
        r15 = r12.id;
        r14 = (jv6) r14.a;
        r3 = (android.util.SparseIntArray) r14.f(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0333, code lost:
    
        if (r3 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x033a, code lost:
    
        if (r3.get(r13, -1) != r15) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x033c, code lost:
    
        r3.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0343, code lost:
    
        if (r3.size() != 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0345, code lost:
    
        r14.l(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0348, code lost:
    
        r3 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x034a, code lost:
    
        if (r3 == 0) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x034c, code lost:
    
        r3 = r10.c0(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0351, code lost:
    
        if (r3 == null) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0353, code lost:
    
        if (r11 != 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0355, code lost:
    
        r11 = jz6.r(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x035a, code lost:
    
        r11.add(new qh7(r10.currentAccount, r3, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0366, code lost:
    
        r2 = r2 + 1;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x036e, code lost:
    
        if (r0.i() != false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0370, code lost:
    
        cn.g3(new kq7(r10, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0379, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02e2, code lost:
    
        if (r11 != null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x02e8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x02e9, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0595, code lost:
    
        if (fh2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x05ae, code lost:
    
        if (fh2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x04df  */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v53, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v54 */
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
        jv6 jv6Var;
        Integer num;
        jv6 jv6Var2;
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
                cq7 cq7Var = (cq7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = cq7Var.V;
                ConcurrentHashMap concurrentHashMap2 = cq7Var.U;
                Integer num2 = 0;
                boolean z2 = this.b;
                if (!z2) {
                    cq7Var.o(tL_messages_dialogs.dialogs);
                }
                jv6 jv6Var3 = new jv6();
                jv6 jv6Var4 = new jv6();
                jv6 jv6Var5 = new jv6(tL_messages_dialogs.users.size());
                jv6 jv6Var6 = new jv6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    jv6Var5.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    jv6Var6.k(chat.id, chat);
                }
                ArrayList arrayList2 = new ArrayList();
                int i7 = 0;
                jv6 jv6Var7 = jv6Var5;
                jv6 jv6Var8 = jv6Var6;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message3 = tL_messages_dialogs.messages.get(i7);
                    long j2 = cq7Var.x2;
                    if ((j2 == 0 || j2 != message3.dialog_id) && (peer = message3.peer_id) != null) {
                        i3 = i7;
                        message2 = message3;
                        long j3 = peer.channel_id;
                        if (j3 != 0) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) jv6Var8.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) jv6Var8.f(j4);
                                if (chat3 != null) {
                                    if (chat3.migrated_to == null) {
                                        break;
                                    }
                                    jv6Var = jv6Var7;
                                    num = num2;
                                    jv6Var2 = jv6Var8;
                                }
                            }
                        }
                        i7 = i3 + 1;
                        jv6Var8 = jv6Var2;
                        num2 = num;
                        jv6Var7 = jv6Var;
                    } else {
                        i3 = i7;
                        message2 = message3;
                    }
                    jv6Var = jv6Var7;
                    jv6 jv6Var9 = jv6Var8;
                    qh7 qh7Var = new qh7(cq7Var.currentAccount, message2, jv6Var, jv6Var9, false, false);
                    jv6Var2 = jv6Var9;
                    arrayList2.add(qh7Var);
                    long E0 = qh7.E0(qh7Var.k);
                    ArrayList arrayList3 = (ArrayList) jv6Var4.f(E0);
                    if (arrayList3 == null) {
                        num = num2;
                        arrayList3 = new ArrayList(1);
                    } else {
                        num = num2;
                    }
                    arrayList3.add(qh7Var);
                    jv6Var4.k(E0, arrayList3);
                    i7 = i3 + 1;
                    jv6Var8 = jv6Var2;
                    num2 = num;
                    jv6Var7 = jv6Var;
                }
                Integer num3 = num2;
                jv6 jv6Var10 = jv6Var8;
                cq7Var.getFileLoader().m(arrayList2);
                for (0; i < tL_messages_dialogs.dialogs.size(); i + 1) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    im3.w(dialog);
                    long j5 = cq7Var.x2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (im3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) jv6Var10.f(-dialog.id);
                            i = (chat4 != null && fh2.r0(chat4)) ? i + 1 : 0;
                        } else if (im3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) jv6Var10.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (fh2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) jv6Var4.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            qh7 qh7Var2 = (qh7) arrayList.get(i9);
                            if (qh7Var2 != null && (message = qh7Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    jv6Var3.k(dialog.id, dialog);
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
                cn.g3(new zna((byte) 11, (Object) cq7Var, (Object) tL_messages_dialogs, (Object) jv6Var3, (Object) jv6Var4, (Object) longSparseIntArray, z2));
                return;
            case 1:
                qs7 qs7Var = (qs7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (e41.a) {
                        rk4.b(qs7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    qs7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    qs7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    qs7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = qs7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement = qs7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                        try {
                            Iterator it = hashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                e03 e03Var = (e03) ((Map.Entry) it.next()).getValue();
                                ArrayList arrayList4 = e03Var.e;
                                ArrayList arrayList5 = e03Var.g;
                                if (!arrayList4.isEmpty() && !arrayList5.isEmpty()) {
                                    executeFast.requery();
                                    executeFast.bindString(1, e03Var.b);
                                    executeFast.bindInteger(2, e03Var.a);
                                    executeFast.bindString(3, e03Var.i);
                                    executeFast.bindString(4, e03Var.j);
                                    executeFast.bindInteger(5, e03Var.l);
                                    executeFast.step();
                                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindString(1, e03Var.b);
                                        sQLitePreparedStatement.bindString(2, (String) arrayList4.get(i13));
                                        sQLitePreparedStatement.bindString(3, (String) arrayList5.get(i13));
                                        sQLitePreparedStatement.bindInteger(4, ((Integer) e03Var.h.get(i13)).intValue());
                                        sQLitePreparedStatement.step();
                                    }
                                }
                            }
                            executeFast.dispose();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement2 = executeFast;
                            try {
                                qs7Var.p(e, true);
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                sQLiteDatabase2 = qs7Var.b;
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
                                sQLiteDatabase = qs7Var.b;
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
                            sQLiteDatabase = qs7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                        try {
                            sQLitePreparedStatement.dispose();
                            qs7Var.b.commitTransaction();
                            if (z) {
                                qs7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                qs7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                qs7Var.a.b(new rr7(qs7Var, false, false ? 1 : 0));
                            }
                            sQLiteDatabase2 = qs7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = null;
                            qs7Var.p(e, true);
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase2 = qs7Var.b;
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
                            sQLiteDatabase = qs7Var.b;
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
                qs7 qs7Var2 = (qs7) obj2;
                jv6 jv6Var11 = (jv6) obj;
                jv6 jv6Var12 = new jv6();
                if (z) {
                    try {
                        qs7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        qs7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = qs7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < jv6Var11.m()) {
                    try {
                        try {
                            long j6 = jv6Var11.j(i14);
                            ArrayList arrayList6 = (ArrayList) jv6Var11.n(i14);
                            if (arrayList6 != null) {
                                jv6Var12.k(j6, qs7Var2.Y(arrayList6, j6));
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
                            qs7Var2.p(e, true);
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        sQLitePreparedStatement5 = sQLitePreparedStatement4;
                        if (sQLitePreparedStatement5 != null) {
                            sQLitePreparedStatement5.dispose();
                        }
                        throw th;
                    }
                }
                int i16 = 0;
                while (i16 < jv6Var11.m()) {
                    long j7 = jv6Var11.j(i16);
                    ArrayList arrayList7 = (ArrayList) jv6Var11.n(i16);
                    i57 mediaDataController = qs7Var2.getMediaDataController();
                    ps7 a = ps7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        cn.g3(new vt6((Object) mediaDataController, (Object) sQLitePreparedStatement3, (Object) a, (byte) 11));
                        String join = TextUtils.join(",", arrayList7);
                        SQLiteDatabase sQLiteDatabase3 = qs7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        qs7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e7) {
                        e = e7;
                        qs7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z) {
                    qs7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                ib ibVar = (ib) obj2;
                String str = (String) obj;
                za zaVar = ibVar.x;
                ArrayList arrayList8 = ibVar.y;
                arrayList8.clear();
                hda.a().getClass();
                ArrayList arrayList9 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList9.add(jSONArray.getString(i17));
                    }
                } catch (Exception e8) {
                    rk4.g(e8, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList9.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e9) {
                        rk4.g(e9, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i19 = 0; i19 < jSONArray3.length(); i19++) {
                                String string = jSONArray3.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList9.add(string);
                                }
                            }
                        } catch (Exception e10) {
                            rk4.g(e10, false);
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
                ef efVar = (ef) obj2;
                View view = (View) obj;
                if (view instanceof b6c) {
                    b6c b6cVar = (b6c) view;
                    if (b6cVar.a) {
                        b6cVar.a = false;
                        b6cVar.invalidate();
                    }
                }
                if (z) {
                    efVar.dismiss();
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
                ((wx1) obj2).nb(z ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((wx1) obj2).od((qh7) obj, z);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                wx1 wx1Var = ((gx1) obj2).a;
                wx1Var.Jc.b();
                if (!(tLObject instanceof TLRPC.TL_messages_stickerSet)) {
                    b61.b0(wx1Var).Q(R.raw.error, 36, uo6.M0(z ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) wx1Var).currentAccount;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                i57.e0(i4).N1(tL_messages_stickerSet, false);
                if (wx1Var.getParentActivity() == null || wx1Var.getParentActivity() == null) {
                    return;
                }
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (!z) {
                    jnb jnbVar = new jnb(wx1Var.getParentActivity(), wx1Var, tL_inputStickerSetID, null, wx1Var.e0, wx1Var.Ma);
                    boolean d8 = wx1Var.d8();
                    jnbVar.j0 = d8;
                    jnbVar.h = d8;
                    wx1Var.showDialog(jnbVar);
                    return;
                }
                ArrayList arrayList10 = new ArrayList(1);
                arrayList10.add(tL_inputStickerSetID);
                m54 m54Var = new m54(wx1Var, wx1Var.getParentActivity(), wx1Var.Ma, arrayList10);
                boolean d82 = wx1Var.d8();
                m54Var.j0 = d82;
                m54Var.h = d82;
                wx1Var.showDialog(m54Var);
                return;
            case 11:
                b();
                return;
            case 12:
                ((y42) obj2).d0((EditTextBoldCursor) obj, z, 10);
                return;
            case 13:
                ((vwc) obj2).a((Bitmap) obj, Boolean.valueOf(z));
                return;
            case 14:
                c();
                return;
            case 15:
                d();
                return;
            case 16:
                ((as2) obj2).U0((cxc) obj, z, false);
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
                ((bn4) obj2).j0((iw4) obj, !z);
                return;
            case 21:
                h();
                return;
            case 22:
                i();
                return;
            case 23:
                j();
                return;
            case 24:
                k();
                return;
            case 25:
                l();
                return;
            case 26:
                m();
                return;
            case 27:
                n();
                return;
            case 28:
                o();
                return;
            default:
                qz6 qz6Var = (qz6) obj2;
                qz6Var.getMessagesController().S1().r0(qz6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ jn7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ jn7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ jn7(boolean z, z63 z63Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = z63Var;
        this.d = context;
    }
}
