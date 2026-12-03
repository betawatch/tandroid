// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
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
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ce7(bw1 bw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = bw1Var;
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
        p51 p51Var = (p51) this.c;
        oj7 oj7Var = (oj7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = oj7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    oj7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    oj7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
            sQLiteCursor.dispose();
            ol.d3(new ye7((Object) p51Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    private final void b() {
        gb2 gb2Var = (gb2) this.c;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
        ib2 ib2Var = gb2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ib2Var.o2, ib2Var.getContext());
        String M0 = of6.M0(2131743313, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131743314, null);
        alertDialog$Builder.j(of6.M0(2131747545, null), new ih((Object) gb2Var, (Object) tL_username, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        yb2 yb2Var = (yb2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        cc2 cc2Var = yb2Var.y.d;
        cc2Var.P = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        cc2Var.Q = true;
        cc2Var.getMessagesController().p5(chat.id, 0L, false, false, false, new wb2(yb2Var, (byte) 1), new xb2(yb2Var, chat, (byte) 3));
    }

    private final void d() {
        boolean z;
        il3 il3Var = (il3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        rl3 rl3Var = il3Var.b;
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
                rl3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        a31 a31Var = new a31(rl3Var.getParentActivity(), null);
        a31Var.b.setText(z ? of6.G(i2, "NotificationsMutedHintChats", new Object[0]) : of6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            a31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            a31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        t31.g(rl3Var, a31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void e() {
        SQLiteDatabase sQLiteDatabase;
        oj7 oj7Var = (oj7) this.c;
        pic picVar = (pic) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = oj7Var.b;
            } catch (Exception e) {
                ue4.g(e, true);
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
                        at3 at3Var = new at3(byteBufferValue);
                        at3Var.a = longValue;
                        arrayList.add(at3Var);
                    } catch (Exception e2) {
                        ue4.g(e2, true);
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
            ol.d3(new ys3(picVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void f() {
        pe4 pe4Var = (pe4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        fg4 fg4Var = !z ? (fg4) pe4Var.h.get(str) : (fg4) pe4Var.n.get(str);
        pe4Var.y.remove(str);
        if (fg4Var != null) {
            pe4Var.n.remove(str);
            pe4Var.e.remove(fg4Var);
            pe4Var.f.remove(fg4Var);
            if (fg4Var.m != 3) {
                fg4Var.m = (byte) 2;
                Utilities.d.c(new bg4(fg4Var, (byte) 1));
                String str2 = fg4Var.l;
                if (str2 == null) {
                    Set set = q70.a;
                } else {
                    q70.a.remove(str2);
                }
                fg4Var.o.a();
                fg4Var.b();
            }
        }
    }

    private final void g() {
        ((hq4) this.c).U0((eq4) this.d, !this.b);
    }

    private final void h() {
        qw4 qw4Var = (qw4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = qw4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            qw4Var.h = messages_botresults.next_offset;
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
            qw4Var.d = false;
            qw4Var.F(false);
            qw4Var.f();
        }
    }

    private final void i() {
        h75 h75Var = (h75) this.c;
        h12 h12Var = (h12) this.d;
        boolean z = this.b;
        if (h75Var.b) {
            return;
        }
        try {
            if (h12Var.b != ((c75) h12Var.c).l()) {
                h75Var.c("STORAGE_CANCELED");
                return;
            }
            xue.b = h75Var;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.u().P()) {
                h75Var.c("AUTH_UNAVAILABLE");
                return;
            }
            h75Var.e = launchActivity;
            try {
                if (z) {
                    h75Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    h75Var.d();
                } else {
                    h75Var.b();
                }
            } catch (Exception e) {
                ue4.g(e, true);
                h75Var.a();
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
            h75Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void j() {
        ee5 ee5Var = (ee5) this.c;
        ee5 ee5Var2 = (ee5) this.d;
        if (this.b) {
            ee5Var.y.removeView(ee5Var2);
        }
        ee5Var2.setVisibility(8);
        ee5Var.A0 = null;
    }

    private final void k() {
        br5 br5Var = (br5) this.c;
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
            int A = imageReceiver.A(i2);
            if (A != 0) {
                if (i == 0) {
                    HashMap hashMap = br5Var.l;
                    SparseArray sparseArray = br5Var.m;
                    String str = (String) sparseArray.get(A);
                    if (str != null) {
                        zq5 zq5Var = (zq5) hashMap.get(str);
                        if (zq5Var != null) {
                            ArrayList arrayList = zq5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                zq5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(A);
                    }
                }
                pq5 pq5Var = (pq5) br5Var.k.get(A);
                if (pq5Var != null) {
                    pq5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void l() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        pd pdVar = (pd) this.d;
        languageSelectActivity.getClass();
        pdVar.dismiss();
        if (this.b) {
            return;
        }
        ol.e3(new f36(languageSelectActivity, (byte) 2), 10L);
    }

    private final void m() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        e eVar = (e) this.d;
        String str = LaunchActivity.C1;
        launchActivity.u0(eVar, this.b, false);
    }

    private final void n() {
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        ji0 ji0Var = (ji0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        mi0 e = mi0.e();
        String str2 = e.a;
        ji0 ji0Var2 = (str2 == null || (i = e.b) == 0) ? null : new ji0(str2, i, e.c);
        if (ji0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (mi0.e().j) {
                return;
            }
            if (this.b || ji0Var == null || (lka.R(ji0Var2.b, ji0Var.b) && ji0Var2.a > ji0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new igc(launchActivity, ji0Var2).show();
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:126|127|(3:129|(2:132|130)|133)(1:135)|134)|123|124) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02f2, code lost:
    
        if (r12 == null) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02f4, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02f7, code lost:
    
        r0 = new zl6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0301, code lost:
    
        if (r2 >= r1.m()) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0303, code lost:
    
        r5 = r1.j(r2);
        r3 = (java.util.ArrayList) r1.n(r2);
        r8 = r3.size();
        r10 = r4;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0313, code lost:
    
        if (r9 >= r8) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0315, code lost:
    
        r12 = r3.get(r9);
        r9 = r9 + 1;
        r12 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x031f, code lost:
    
        if (r13 == 0) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0321, code lost:
    
        r14 = r11.o0;
        r15 = r12.id;
        r14 = (zl6) r14.b;
        r4 = (android.util.SparseIntArray) r14.f(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0331, code lost:
    
        if (r4 == null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0338, code lost:
    
        if (r4.get(r13, -1) != r15) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x033a, code lost:
    
        r4.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0341, code lost:
    
        if (r4.size() != 0) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0343, code lost:
    
        r14.l(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0346, code lost:
    
        r4 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0348, code lost:
    
        if (r4 == 0) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x034a, code lost:
    
        r4 = r11.c0(r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x034f, code lost:
    
        if (r4 == null) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0351, code lost:
    
        if (r10 != 0) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0353, code lost:
    
        r10 = ig4.s(r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0358, code lost:
    
        r10.add(new s87(r11.currentAccount, r4, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0364, code lost:
    
        r2 = r2 + 1;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x036c, code lost:
    
        if (r0.i() != false) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x036e, code lost:
    
        ol.d3(new gh7(r11, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0377, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02e0, code lost:
    
        if (r12 != null) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x02e6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x02e7, code lost:
    
        r4 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0587, code lost:
    
        if (r13 != r10.dialog_id) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x05a4, code lost:
    
        if (ne2.r0(r7) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x05bd, code lost:
    
        if (ne2.r0(r7) != false) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04e9  */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r11v1, types: [zl6] */
    /* JADX WARN: Type inference failed for: r12v0, types: [zl6] */
    /* JADX WARN: Type inference failed for: r14v16, types: [bw1, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, zl6] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, zl6] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        TLRPC.Message message;
        int i2;
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i3;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z2;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        int i4;
        byte b = this.a;
        long j = 0;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        boolean z3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                yg7 yg7Var = (yg7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = yg7Var.Q;
                ConcurrentHashMap concurrentHashMap2 = yg7Var.P;
                boolean z4 = this.b;
                if (!z4) {
                    yg7Var.o(tL_messages_dialogs.dialogs);
                }
                ?? zl6Var = new zl6();
                ?? zl6Var2 = new zl6();
                ?? zl6Var3 = new zl6(tL_messages_dialogs.users.size());
                ?? zl6Var4 = new zl6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    zl6Var3.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    zl6Var4.k(chat.id, chat);
                }
                ArrayList arrayList4 = new ArrayList();
                int i7 = 0;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message2 = tL_messages_dialogs.messages.get(i7);
                    long j2 = yg7Var.s2;
                    if (j2 != 0) {
                        z = z4;
                        arrayList2 = arrayList4;
                        break;
                    } else {
                        z = z4;
                        arrayList2 = arrayList4;
                    }
                    TLRPC.Peer peer = message2.peer_id;
                    if (peer != null) {
                        long j3 = peer.channel_id;
                        if (j3 != 0) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) zl6Var4.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) zl6Var4.f(j4);
                                if (chat3 != null) {
                                    if (chat3.migrated_to == null) {
                                        break;
                                    }
                                    arrayList3 = arrayList2;
                                    i3 = i7;
                                }
                            }
                        }
                        i7 = i3 + 1;
                        arrayList4 = arrayList3;
                        z4 = z;
                    }
                    i3 = i7;
                    arrayList3 = arrayList2;
                    s87 s87Var = new s87(yg7Var.currentAccount, message2, (zl6) zl6Var3, (zl6) zl6Var4, false, false);
                    arrayList3.add(s87Var);
                    long B0 = s87.B0(s87Var.k);
                    ArrayList arrayList5 = (ArrayList) zl6Var2.f(B0);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList(1);
                    }
                    arrayList5.add(s87Var);
                    zl6Var2.k(B0, arrayList5);
                    i7 = i3 + 1;
                    arrayList4 = arrayList3;
                    z4 = z;
                }
                boolean z5 = z4;
                yg7Var.getFileLoader().m(arrayList4);
                for (0; i < tL_messages_dialogs.dialogs.size(); i + 1) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    uh3.w(dialog);
                    long j5 = yg7Var.s2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (uh3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) zl6Var4.f(-dialog.id);
                            i = (chat4 != null && ne2.r0(chat4)) ? i + 1 : 0;
                        } else if (uh3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) zl6Var4.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (ne2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) zl6Var2.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            s87 s87Var2 = (s87) arrayList.get(i9);
                            if (s87Var2 != null && (message = s87Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    zl6Var.k(dialog.id, dialog);
                    longSparseIntArray.put(dialog.id, dialog.unread_count);
                    Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                    if (num == null) {
                        num = 0;
                    }
                    int i10 = dialog.read_inbox_max_id;
                    int i11 = dialog.top_message;
                    if (i10 > i11) {
                        dialog.read_inbox_max_id = i11;
                    }
                    int intValue = num.intValue();
                    int i12 = dialog.top_message;
                    if (intValue > i12) {
                        num = Integer.valueOf(i12);
                    }
                    concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num.intValue(), dialog.read_inbox_max_id)));
                    Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                    if (num2 == null) {
                        num2 = 0;
                    }
                    concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num2.intValue(), dialog.read_outbox_max_id)));
                }
                ol.d3(new ica((Object) yg7Var, (Object) tL_messages_dialogs, (Object) zl6Var, (Object) zl6Var2, z5, (Object) longSparseIntArray, (byte) 11));
                return;
            case 1:
                oj7 oj7Var = (oj7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (d21.a) {
                        ue4.b(oj7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    oj7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    oj7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    oj7Var.b.beginTransaction();
                    executeFast = oj7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                } catch (Exception e) {
                    e = e;
                    sQLitePreparedStatement = null;
                } catch (Throwable th) {
                    th = th;
                    sQLitePreparedStatement = null;
                }
                try {
                    SQLitePreparedStatement executeFast2 = oj7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                    try {
                        Iterator it = hashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            fx2 fx2Var = (fx2) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList6 = fx2Var.e;
                            ArrayList arrayList7 = fx2Var.g;
                            if (!arrayList6.isEmpty() && !arrayList7.isEmpty()) {
                                executeFast.requery();
                                executeFast.bindString(1, fx2Var.b);
                                executeFast.bindInteger(2, fx2Var.a);
                                executeFast.bindString(3, fx2Var.i);
                                executeFast.bindString(4, fx2Var.j);
                                executeFast.bindInteger(5, fx2Var.l);
                                executeFast.step();
                                for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, fx2Var.b);
                                    executeFast2.bindString(2, (String) arrayList6.get(i13));
                                    executeFast2.bindString(3, (String) arrayList7.get(i13));
                                    executeFast2.bindInteger(4, ((Integer) fx2Var.h.get(i13)).intValue());
                                    executeFast2.step();
                                }
                            }
                        }
                        executeFast.dispose();
                        try {
                            executeFast2.dispose();
                            oj7Var.b.commitTransaction();
                            if (z3) {
                                oj7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                oj7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                oj7Var.a.c(new oi7(oj7Var, false, 0 == true ? 1 : 0));
                            }
                            sQLiteDatabase2 = oj7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = executeFast2;
                            sQLitePreparedStatement = null;
                            z2 = true;
                            try {
                                oj7Var.p(e, z2);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                sQLiteDatabase2 = oj7Var.b;
                                if (sQLiteDatabase2 == null) {
                                    return;
                                }
                                sQLiteDatabase2.commitTransaction();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                sQLiteDatabase = oj7Var.b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.commitTransaction();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            sQLitePreparedStatement2 = executeFast2;
                            sQLitePreparedStatement = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLitePreparedStatement2 != null) {
                            }
                            sQLiteDatabase = oj7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLitePreparedStatement = executeFast;
                        sQLitePreparedStatement2 = executeFast2;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLitePreparedStatement = executeFast;
                        sQLitePreparedStatement2 = executeFast2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    sQLitePreparedStatement = executeFast;
                    z2 = true;
                    sQLitePreparedStatement2 = null;
                    oj7Var.p(e, z2);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase2 = oj7Var.b;
                    if (sQLiteDatabase2 == null) {
                    }
                    sQLiteDatabase2.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    sQLitePreparedStatement2 = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase = oj7Var.b;
                    if (sQLiteDatabase != null) {
                    }
                    throw th;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                oj7 oj7Var2 = (oj7) obj2;
                zl6 zl6Var5 = (zl6) obj;
                zl6 zl6Var6 = new zl6();
                if (z3) {
                    try {
                        oj7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        oj7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = oj7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < zl6Var5.m()) {
                    try {
                        try {
                            long j6 = zl6Var5.j(i14);
                            ArrayList arrayList8 = (ArrayList) zl6Var5.n(i14);
                            if (arrayList8 != null) {
                                zl6Var6.k(j6, oj7Var2.Y(arrayList8, j6));
                                for (int i15 = 0; i15 < arrayList8.size(); i15++) {
                                    sQLitePreparedStatement4.requery();
                                    sQLitePreparedStatement4.bindLong(1, j6);
                                    sQLitePreparedStatement4.bindInteger(2, ((Integer) arrayList8.get(i15)).intValue());
                                    sQLitePreparedStatement4.step();
                                }
                            }
                            i14++;
                            sQLitePreparedStatement5 = null;
                        } catch (Exception e6) {
                            e = e6;
                            sQLitePreparedStatement3 = null;
                            oj7Var2.p(e, true);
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
                while (i16 < zl6Var5.m()) {
                    long j7 = zl6Var5.j(i16);
                    ArrayList arrayList9 = (ArrayList) zl6Var5.n(i16);
                    gw6 mediaDataController = oj7Var2.getMediaDataController();
                    nj7 a = nj7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        ol.d3(new il6((Object) mediaDataController, (Object) sQLitePreparedStatement3, (Object) a, (byte) 5));
                        String join = TextUtils.join(",", arrayList9);
                        SQLiteDatabase sQLiteDatabase3 = oj7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        oj7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e7) {
                        e = e7;
                        oj7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z3) {
                    oj7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                fb fbVar = (fb) obj2;
                String str = (String) obj;
                wa waVar = fbVar.x;
                ArrayList arrayList10 = fbVar.y;
                arrayList10.clear();
                l1a.a().getClass();
                ArrayList arrayList11 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList11.add(jSONArray.getString(i17));
                    }
                } catch (Exception e8) {
                    ue4.g(e8, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList11.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e9) {
                        ue4.g(e9, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i19 = 0; i19 < jSONArray3.length(); i19++) {
                                String string = jSONArray3.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList11.add(string);
                                }
                            }
                        } catch (Exception e10) {
                            ue4.g(e10, false);
                        }
                    }
                }
                arrayList10.addAll(arrayList11);
                waVar.g3.O(true);
                if (z3 != (!arrayList10.isEmpty())) {
                    waVar.f3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                pd pdVar = (pd) obj2;
                View view = (View) obj;
                if (view instanceof usb) {
                    usb usbVar = (usb) view;
                    if (usbVar.a) {
                        usbVar.a = false;
                        usbVar.invalidate();
                    }
                }
                if (z3) {
                    pdVar.dismiss();
                    return;
                }
                return;
            case 5:
                int i20 = AnimatedPhoneNumberEditText.c2;
                ((AnimatedPhoneNumberEditText) obj2).C((String) obj, z3);
                return;
            case 6:
                a();
                return;
            case 7:
                ((CameraController) obj2).lambda$initCamera$4(z3, (Runnable) obj);
                return;
            case 8:
                ((bw1) obj2).fb(z3 ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((bw1) obj2).Zc((s87) obj, z3);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                ?? r14 = ((lv1) obj2).a;
                r14.tc.b();
                if (!(tLObject instanceof TLRPC.TL_messages_stickerSet)) {
                    b41.b0(r14).Q(R.raw.error, 36, of6.M0(z3 ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) r14).currentAccount;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                gw6.d0(i4).M1(tL_messages_stickerSet, false);
                if (r14.getParentActivity() == null || r14.getParentActivity() == null) {
                    return;
                }
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (!z3) {
                    mab mabVar = new mab(r14.getParentActivity(), r14, tL_inputStickerSetID, null, r14.a0, r14.Da);
                    boolean X7 = r14.X7();
                    mabVar.g0 = X7;
                    mabVar.h = X7;
                    r14.showDialog(mabVar);
                    return;
                }
                ArrayList arrayList12 = new ArrayList(1);
                arrayList12.add(tL_inputStickerSetID);
                o04 o04Var = new o04(r14, r14.getParentActivity(), r14.Da, arrayList12);
                boolean X72 = r14.X7();
                o04Var.g0 = X72;
                o04Var.h = X72;
                r14.showDialog(o04Var);
                return;
            case 11:
                ((w22) obj2).e0((EditTextBoldCursor) obj, z3, 10);
                return;
            case 12:
                ((iic) obj2).a((Bitmap) obj, Boolean.valueOf(z3));
                return;
            case 13:
                b();
                return;
            case 14:
                c();
                return;
            case 15:
                ((zo2) obj2).T0((pic) obj, z3, false);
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
                ((ch4) obj2).c0((eq4) obj, !z3);
                return;
            case 20:
                g();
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
            default:
                cq6 cq6Var = (cq6) obj2;
                cq6Var.getMessagesController().O1().r0(cq6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ ce7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ ce7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
