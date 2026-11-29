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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ec7(zv1 zv1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = zv1Var;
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
        r51 r51Var = (r51) this.c;
        nh7 nh7Var = (nh7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = nh7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    nh7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    nh7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
            sQLiteCursor.dispose();
            hm.c3(new zc7((Object) r51Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    private final void b() {
        va2 va2Var = (va2) this.c;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
        xa2 xa2Var = va2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xa2Var.o2, xa2Var.getContext());
        String M0 = nd6.M0(2131743295, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131743296, null);
        alertDialog$Builder.j(nd6.M0(2131747526, null), new bi((Object) va2Var, (Object) tL_username, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        nb2 nb2Var = (nb2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        rb2 rb2Var = nb2Var.y.d;
        rb2Var.P = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        rb2Var.Q = true;
        rb2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new mb2(nb2Var, (byte) 1), new hb2(nb2Var, chat, (byte) 5));
    }

    private final void d() {
        ((qo2) this.c).Z0((rfc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        rk3 rk3Var = (rk3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        bl3 bl3Var = rk3Var.b;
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
                bl3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        c31 c31Var = new c31(bl3Var.getParentActivity(), null);
        c31Var.b.setText(z ? nd6.G(i2, "NotificationsMutedHintChats", new Object[0]) : nd6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            c31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            c31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        v31.g(bl3Var, c31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        nh7 nh7Var = (nh7) this.c;
        rfc rfcVar = (rfc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = nh7Var.b;
            } catch (Exception e) {
                fd4.g(e, true);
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
                        gs3 gs3Var = new gs3(byteBufferValue);
                        gs3Var.a = longValue;
                        arrayList.add(gs3Var);
                    } catch (Exception e2) {
                        fd4.g(e2, true);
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
            hm.c3(new es3(rfcVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        ad4 ad4Var = (ad4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        qe4 qe4Var = !z ? (qe4) ad4Var.h.get(str) : (qe4) ad4Var.n.get(str);
        ad4Var.y.remove(str);
        if (qe4Var != null) {
            ad4Var.n.remove(str);
            ad4Var.e.remove(qe4Var);
            ad4Var.f.remove(qe4Var);
            if (qe4Var.m != 3) {
                qe4Var.m = (byte) 2;
                Utilities.d.c(new me4(qe4Var, (byte) 1));
                String str2 = qe4Var.l;
                if (str2 == null) {
                    Set set = t70.a;
                } else {
                    t70.a.remove(str2);
                }
                qe4Var.o.a();
                qe4Var.b();
            }
        }
    }

    private final void h() {
        ((nf4) this.c).c0((po4) this.d, !this.b);
    }

    private final void i() {
        ((so4) this.c).a1((po4) this.d, !this.b);
    }

    private final void j() {
        bv4 bv4Var = (bv4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = bv4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            bv4Var.h = messages_botresults.next_offset;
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
            bv4Var.d = false;
            bv4Var.F(false);
            bv4Var.f();
        }
    }

    private final void k() {
        i55 i55Var = (i55) this.c;
        h12 h12Var = (h12) this.d;
        boolean z = this.b;
        if (i55Var.b) {
            return;
        }
        try {
            if (h12Var.b != ((d55) h12Var.c).l()) {
                i55Var.c("STORAGE_CANCELED");
                return;
            }
            hre.b = i55Var;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.u().P()) {
                i55Var.c("AUTH_UNAVAILABLE");
                return;
            }
            i55Var.e = launchActivity;
            try {
                if (z) {
                    i55Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    i55Var.d();
                } else {
                    i55Var.b();
                }
            } catch (Exception e) {
                fd4.g(e, true);
                i55Var.a();
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
            i55Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        ec5 ec5Var = (ec5) this.c;
        ec5 ec5Var2 = (ec5) this.d;
        if (this.b) {
            ec5Var.y.removeView(ec5Var2);
        }
        ec5Var2.setVisibility(8);
        ec5Var.A0 = null;
    }

    private final void m() {
        dp5 dp5Var = (dp5) this.c;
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
                    HashMap hashMap = dp5Var.l;
                    SparseArray sparseArray = dp5Var.m;
                    String str = (String) sparseArray.get(A);
                    if (str != null) {
                        bp5 bp5Var = (bp5) hashMap.get(str);
                        if (bp5Var != null) {
                            ArrayList arrayList = bp5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                bp5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(A);
                    }
                }
                ro5 ro5Var = (ro5) dp5Var.k.get(A);
                if (ro5Var != null) {
                    ro5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        ie ieVar = (ie) this.d;
        languageSelectActivity.getClass();
        ieVar.dismiss();
        if (this.b) {
            return;
        }
        hm.d3(new g16(languageSelectActivity, (byte) 2), 10L);
    }

    private final void o() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        e eVar = (e) this.d;
        String str = LaunchActivity.C1;
        launchActivity.u0(eVar, this.b, false);
    }

    private final void p() {
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        mi0 mi0Var = (mi0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        pi0 e = pi0.e();
        String str2 = e.a;
        mi0 mi0Var2 = (str2 == null || (i = e.b) == 0) ? null : new mi0(str2, i, e.c);
        if (mi0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (pi0.e().j) {
                return;
            }
            if (this.b || mi0Var == null || (rha.R(mi0Var2.b, mi0Var.b) && mi0Var2.a > mi0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new ldc(launchActivity, mi0Var2).show();
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:138|139|(3:141|(2:144|142)|145)(1:147)|146)|135|136) */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0302, code lost:
    
        if (r11 == null) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0304, code lost:
    
        r11.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0307, code lost:
    
        r0 = new zj6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0311, code lost:
    
        if (r2 >= r1.m()) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0313, code lost:
    
        r4 = r1.j(r2);
        r7 = (java.util.ArrayList) r1.n(r2);
        r8 = r7.size();
        r11 = r3;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0323, code lost:
    
        if (r9 >= r8) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0325, code lost:
    
        r12 = r7.get(r9);
        r9 = r9 + 1;
        r12 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x032f, code lost:
    
        if (r13 == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0331, code lost:
    
        r14 = r10.o0;
        r15 = r12.id;
        r14 = (zj6) r14.a;
        r3 = (android.util.SparseIntArray) r14.f(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0341, code lost:
    
        if (r3 == null) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0348, code lost:
    
        if (r3.get(r13, -1) != r15) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x034a, code lost:
    
        r3.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0351, code lost:
    
        if (r3.size() != 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0353, code lost:
    
        r14.l(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0356, code lost:
    
        r3 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0358, code lost:
    
        if (r3 == 0) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x035a, code lost:
    
        r3 = r10.c0(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x035f, code lost:
    
        if (r3 == null) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0361, code lost:
    
        if (r11 != 0) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0363, code lost:
    
        r11 = te4.s(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0368, code lost:
    
        r11.add(new s67(r10.currentAccount, r3, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0374, code lost:
    
        r2 = r2 + 1;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x037c, code lost:
    
        if (r0.i() != false) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x037e, code lost:
    
        hm.c3(new gf7(r10, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0387, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x02f0, code lost:
    
        if (r11 != null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x02f6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x02f7, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x058b, code lost:
    
        if (r13 != r10.dialog_id) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x05a8, code lost:
    
        if (de2.r0(r7) != false) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x05c1, code lost:
    
        if (de2.r0(r7) != false) goto L285;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:209:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04ed  */
    /* JADX WARN: Type inference failed for: r11v0, types: [zj6] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r12v0, types: [zj6] */
    /* JADX WARN: Type inference failed for: r13v23, types: [org.telegram.ui.ActionBar.e, zv1] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, zj6] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, zj6] */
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
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        int i4;
        byte b = this.a;
        long j = 0;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        boolean z2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ye7 ye7Var = (ye7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = ye7Var.Q;
                ConcurrentHashMap concurrentHashMap2 = ye7Var.P;
                boolean z3 = this.b;
                if (!z3) {
                    ye7Var.o(tL_messages_dialogs.dialogs);
                }
                ?? zj6Var = new zj6();
                ?? zj6Var2 = new zj6();
                ?? zj6Var3 = new zj6(tL_messages_dialogs.users.size());
                ?? zj6Var4 = new zj6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    zj6Var3.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    zj6Var4.k(chat.id, chat);
                }
                ArrayList arrayList4 = new ArrayList();
                int i7 = 0;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message2 = tL_messages_dialogs.messages.get(i7);
                    long j2 = ye7Var.s2;
                    if (j2 != 0) {
                        z = z3;
                        arrayList2 = arrayList4;
                        break;
                    } else {
                        z = z3;
                        arrayList2 = arrayList4;
                    }
                    TLRPC.Peer peer = message2.peer_id;
                    if (peer != null) {
                        long j3 = peer.channel_id;
                        if (j3 != 0) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) zj6Var4.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) zj6Var4.f(j4);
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
                        z3 = z;
                    }
                    i3 = i7;
                    arrayList3 = arrayList2;
                    s67 s67Var = new s67(ye7Var.currentAccount, message2, (zj6) zj6Var3, (zj6) zj6Var4, false, false);
                    arrayList3.add(s67Var);
                    long B0 = s67.B0(s67Var.k);
                    ArrayList arrayList5 = (ArrayList) zj6Var2.f(B0);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList(1);
                    }
                    arrayList5.add(s67Var);
                    zj6Var2.k(B0, arrayList5);
                    i7 = i3 + 1;
                    arrayList4 = arrayList3;
                    z3 = z;
                }
                boolean z4 = z3;
                ye7Var.getFileLoader().l(arrayList4);
                for (0; i < tL_messages_dialogs.dialogs.size(); i + 1) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    fh3.w(dialog);
                    long j5 = ye7Var.s2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (fh3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) zj6Var4.f(-dialog.id);
                            i = (chat4 != null && de2.r0(chat4)) ? i + 1 : 0;
                        } else if (fh3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) zj6Var4.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (de2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) zj6Var2.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            s67 s67Var2 = (s67) arrayList.get(i9);
                            if (s67Var2 != null && (message = s67Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    zj6Var.k(dialog.id, dialog);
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
                hm.c3(new q9a((Object) ye7Var, (Object) tL_messages_dialogs, (Object) zj6Var, (Object) zj6Var2, z4, (Object) longSparseIntArray, (byte) 11));
                return;
            case 1:
                nh7 nh7Var = (nh7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (f21.a) {
                        fd4.b(nh7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    nh7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    nh7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    nh7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = nh7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement = nh7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                        try {
                            Iterator it = hashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                ow2 ow2Var = (ow2) ((Map.Entry) it.next()).getValue();
                                ArrayList arrayList6 = ow2Var.e;
                                ArrayList arrayList7 = ow2Var.g;
                                if (!arrayList6.isEmpty() && !arrayList7.isEmpty()) {
                                    executeFast.requery();
                                    executeFast.bindString(1, ow2Var.b);
                                    executeFast.bindInteger(2, ow2Var.a);
                                    executeFast.bindString(3, ow2Var.i);
                                    executeFast.bindString(4, ow2Var.j);
                                    executeFast.bindInteger(5, ow2Var.l);
                                    executeFast.step();
                                    for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindString(1, ow2Var.b);
                                        sQLitePreparedStatement.bindString(2, (String) arrayList6.get(i13));
                                        sQLitePreparedStatement.bindString(3, (String) arrayList7.get(i13));
                                        sQLitePreparedStatement.bindInteger(4, ((Integer) ow2Var.h.get(i13)).intValue());
                                        sQLitePreparedStatement.step();
                                    }
                                }
                            }
                            executeFast.dispose();
                            try {
                                sQLitePreparedStatement.dispose();
                                nh7Var.b.commitTransaction();
                                if (z2) {
                                    nh7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                    nh7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                    nh7Var.a.c(new ng7(nh7Var, false, 0 == true ? 1 : 0));
                                }
                                sQLiteDatabase2 = nh7Var.b;
                                if (sQLiteDatabase2 == null) {
                                    return;
                                }
                            } catch (Exception e) {
                                e = e;
                                sQLitePreparedStatement2 = null;
                                try {
                                    nh7Var.p(e, true);
                                    if (sQLitePreparedStatement2 != null) {
                                        sQLitePreparedStatement2.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    sQLiteDatabase2 = nh7Var.b;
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
                                    sQLiteDatabase = nh7Var.b;
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.commitTransaction();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLitePreparedStatement2 = null;
                                if (sQLitePreparedStatement2 != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                sQLiteDatabase = nh7Var.b;
                                if (sQLiteDatabase != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = executeFast;
                            nh7Var.p(e, true);
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase2 = nh7Var.b;
                            if (sQLiteDatabase2 == null) {
                            }
                            sQLiteDatabase2.commitTransaction();
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLitePreparedStatement2 = executeFast;
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = nh7Var.b;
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
                nh7 nh7Var2 = (nh7) obj2;
                zj6 zj6Var5 = (zj6) obj;
                zj6 zj6Var6 = new zj6();
                if (z2) {
                    try {
                        nh7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        nh7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = nh7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < zj6Var5.m()) {
                    try {
                        try {
                            long j6 = zj6Var5.j(i14);
                            ArrayList arrayList8 = (ArrayList) zj6Var5.n(i14);
                            if (arrayList8 != null) {
                                zj6Var6.k(j6, nh7Var2.Y(arrayList8, j6));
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
                            nh7Var2.p(e, true);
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
                while (i16 < zj6Var5.m()) {
                    long j7 = zj6Var5.j(i16);
                    ArrayList arrayList9 = (ArrayList) zj6Var5.n(i16);
                    iu6 mediaDataController = nh7Var2.getMediaDataController();
                    mh7 a = mh7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        hm.c3(new aj6(mediaDataController, sQLitePreparedStatement3, a, (byte) 6));
                        String join = TextUtils.join(",", arrayList9);
                        SQLiteDatabase sQLiteDatabase3 = nh7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        nh7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e7) {
                        e = e7;
                        nh7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z2) {
                    nh7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                fb fbVar = (fb) obj2;
                String str = (String) obj;
                wa waVar = fbVar.x;
                ArrayList arrayList10 = fbVar.y;
                arrayList10.clear();
                ty9.a().getClass();
                ArrayList arrayList11 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList11.add(jSONArray.getString(i17));
                    }
                } catch (Exception e8) {
                    fd4.g(e8, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList11.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e9) {
                        fd4.g(e9, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i19 = 0; i19 < jSONArray3.length(); i19++) {
                                String string = jSONArray3.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList11.add(string);
                                }
                            }
                        } catch (Exception e10) {
                            fd4.g(e10, false);
                        }
                    }
                }
                arrayList10.addAll(arrayList11);
                waVar.g3.O(true);
                if (z2 != (!arrayList10.isEmpty())) {
                    waVar.f3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                ie ieVar = (ie) obj2;
                View view = (View) obj;
                if (view instanceof ypb) {
                    ypb ypbVar = (ypb) view;
                    if (ypbVar.a) {
                        ypbVar.a = false;
                        ypbVar.invalidate();
                    }
                }
                if (z2) {
                    ieVar.dismiss();
                    return;
                }
                return;
            case 5:
                int i20 = AnimatedPhoneNumberEditText.c2;
                ((AnimatedPhoneNumberEditText) obj2).B((String) obj, z2);
                return;
            case 6:
                a();
                return;
            case 7:
                ((CameraController) obj2).lambda$initCamera$4(z2, (Runnable) obj);
                return;
            case 8:
                ((zv1) obj2).fb(z2 ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((zv1) obj2).ad((s67) obj, z2);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                ?? r13 = ((jv1) obj2).a;
                r13.sc.b();
                if (!(tLObject instanceof TLRPC.TL_messages_stickerSet)) {
                    d41.b0(r13).Q(R.raw.error, 36, nd6.M0(z2 ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) r13).currentAccount;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                iu6.d0(i4).M1(tL_messages_stickerSet, false);
                if (r13.getParentActivity() == null || r13.getParentActivity() == null) {
                    return;
                }
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (!z2) {
                    p7b p7bVar = new p7b(r13.getParentActivity(), r13, tL_inputStickerSetID, null, r13.a0, r13.Ca);
                    boolean Y7 = r13.Y7();
                    p7bVar.i0 = Y7;
                    p7bVar.n = Y7;
                    r13.showDialog(p7bVar);
                    return;
                }
                ArrayList arrayList12 = new ArrayList(1);
                arrayList12.add(tL_inputStickerSetID);
                qz3 qz3Var = new qz3(r13, r13.getParentActivity(), r13.Ca, arrayList12);
                boolean Y72 = r13.Y7();
                qz3Var.i0 = Y72;
                qz3Var.n = Y72;
                r13.showDialog(qz3Var);
                return;
            case 11:
                o22 o22Var = (o22) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (!o22Var.J && editTextBoldCursor.isFocusable() && editTextBoldCursor.isShown()) {
                    o22Var.w0(true);
                    editTextBoldCursor.requestFocus();
                    if (z2) {
                        hm.c3(new zy1(o22Var, editTextBoldCursor, (byte) 7));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((kfc) obj2).a((Bitmap) obj, Boolean.valueOf(z2));
                return;
            case 13:
                b();
                return;
            case 14:
                c();
                return;
            case 15:
                d();
                return;
            case 16:
                e();
                return;
            case 17:
                f();
                return;
            case 18:
                g();
                return;
            case 19:
                h();
                return;
            case 20:
                i();
                return;
            case 21:
                j();
                return;
            case 22:
                k();
                return;
            case 23:
                l();
                return;
            case 24:
                m();
                return;
            case 25:
                n();
                return;
            case 26:
                o();
                return;
            case 27:
                p();
                return;
            default:
                co6 co6Var = (co6) obj2;
                co6Var.getMessagesController().P1().r0(co6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ ec7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ ec7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
