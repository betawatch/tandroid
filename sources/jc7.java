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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jc7(cv1 cv1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = cv1Var;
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
        s41 s41Var = (s41) this.c;
        uh7 uh7Var = (uh7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = uh7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    uh7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    uh7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
            sQLiteCursor.dispose();
            hl.d3(new fd7((Object) s41Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    private final void b() {
        z92 z92Var = (z92) this.c;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
        ba2 ba2Var = z92Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ba2Var.o2, ba2Var.getContext());
        String M0 = xd6.M0(2131743319, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131743320, null);
        alertDialog$Builder.j(xd6.M0(2131747550, null), new bh((Object) z92Var, (Object) tL_username, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        ra2 ra2Var = (ra2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        va2 va2Var = ra2Var.y.d;
        va2Var.P = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        va2Var.Q = true;
        va2Var.getMessagesController().q5(chat.id, 0L, false, false, false, new qa2(ra2Var, (byte) 1), new ma2(ra2Var, chat, (byte) 4));
    }

    private final void d() {
        ((un2) this.c).Z0((ngc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        wj3 wj3Var = (wj3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        gk3 gk3Var = wj3Var.b;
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
                gk3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        d21 d21Var = new d21(gk3Var.getParentActivity(), null);
        d21Var.b.setText(z ? xd6.G(i2, "NotificationsMutedHintChats", new Object[0]) : xd6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            d21Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            d21Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        w21.g(gk3Var, d21Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        uh7 uh7Var = (uh7) this.c;
        ngc ngcVar = (ngc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = uh7Var.b;
            } catch (Exception e) {
                ed4.g(e, true);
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
                        mr3 mr3Var = new mr3(byteBufferValue);
                        mr3Var.a = longValue;
                        arrayList.add(mr3Var);
                    } catch (Exception e2) {
                        ed4.g(e2, true);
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
            hl.d3(new kr3(ngcVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        zc4 zc4Var = (zc4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        pe4 pe4Var = !z ? (pe4) zc4Var.h.get(str) : (pe4) zc4Var.n.get(str);
        zc4Var.y.remove(str);
        if (pe4Var != null) {
            zc4Var.n.remove(str);
            zc4Var.e.remove(pe4Var);
            zc4Var.f.remove(pe4Var);
            if (pe4Var.m != 3) {
                pe4Var.m = (byte) 2;
                Utilities.d.c(new le4(pe4Var, (byte) 1));
                String str2 = pe4Var.l;
                if (str2 == null) {
                    Set set = t60.a;
                } else {
                    t60.a.remove(str2);
                }
                pe4Var.o.a();
                pe4Var.b();
            }
        }
    }

    private final void h() {
        ((mf4) this.c).b0((po4) this.d, !this.b);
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
        q55 q55Var = (q55) this.c;
        l02 l02Var = (l02) this.d;
        boolean z = this.b;
        if (q55Var.b) {
            return;
        }
        try {
            if (l02Var.b != ((l55) l02Var.c).l()) {
                q55Var.c("STORAGE_CANCELED");
                return;
            }
            qse.b = q55Var;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.u().P()) {
                q55Var.c("AUTH_UNAVAILABLE");
                return;
            }
            q55Var.e = launchActivity;
            try {
                if (z) {
                    q55Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    q55Var.d();
                } else {
                    q55Var.b();
                }
            } catch (Exception e) {
                ed4.g(e, true);
                q55Var.a();
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
            q55Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        mc5 mc5Var = (mc5) this.c;
        mc5 mc5Var2 = (mc5) this.d;
        if (this.b) {
            mc5Var.y.removeView(mc5Var2);
        }
        mc5Var2.setVisibility(8);
        mc5Var.A0 = null;
    }

    private final void m() {
        lp5 lp5Var = (lp5) this.c;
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
                    HashMap hashMap = lp5Var.l;
                    SparseArray sparseArray = lp5Var.m;
                    String str = (String) sparseArray.get(A);
                    if (str != null) {
                        jp5 jp5Var = (jp5) hashMap.get(str);
                        if (jp5Var != null) {
                            ArrayList arrayList = jp5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                jp5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(A);
                    }
                }
                zo5 zo5Var = (zo5) lp5Var.k.get(A);
                if (zo5Var != null) {
                    zo5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        id idVar = (id) this.d;
        languageSelectActivity.getClass();
        idVar.dismiss();
        if (this.b) {
            return;
        }
        hl.e3(new o16(languageSelectActivity, (byte) 2), 10L);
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
        mh0 mh0Var = (mh0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        ph0 e = ph0.e();
        String str2 = e.a;
        mh0 mh0Var2 = (str2 == null || (i = e.b) == 0) ? null : new mh0(str2, i, e.c);
        if (mh0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (ph0.e().j) {
                return;
            }
            if (this.b || mh0Var == null || (qia.R(mh0Var2.b, mh0Var.b) && mh0Var2.a > mh0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new hec(launchActivity, mh0Var2).show();
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x0305, code lost:
    
        if (r12 == null) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0307, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x030a, code lost:
    
        r0 = new ik6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0314, code lost:
    
        if (r2 >= r1.m()) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0316, code lost:
    
        r4 = r1.j(r2);
        r6 = (java.util.ArrayList) r1.n(r2);
        r8 = r6.size();
        r10 = r3;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0326, code lost:
    
        if (r9 >= r8) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0328, code lost:
    
        r12 = r6.get(r9);
        r9 = r9 + 1;
        r12 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0332, code lost:
    
        if (r13 == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0334, code lost:
    
        r14 = r11.o0;
        r15 = r12.id;
        r14 = (ik6) r14.a;
        r3 = (android.util.SparseIntArray) r14.f(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0344, code lost:
    
        if (r3 == null) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x034b, code lost:
    
        if (r3.get(r13, -1) != r15) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x034d, code lost:
    
        r3.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0354, code lost:
    
        if (r3.size() != 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0356, code lost:
    
        r14.l(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0359, code lost:
    
        r3 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x035b, code lost:
    
        if (r3 == 0) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x035d, code lost:
    
        r3 = r11.c0(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0362, code lost:
    
        if (r3 == null) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0364, code lost:
    
        if (r10 != 0) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0366, code lost:
    
        r10 = se4.t(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x036b, code lost:
    
        r10.add(new a77(r11.currentAccount, r3, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0377, code lost:
    
        r2 = r2 + 1;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x037f, code lost:
    
        if (r0.i() != false) goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0381, code lost:
    
        hl.d3(new mf7(r11, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x038a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x02f3, code lost:
    
        if (r12 != null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x059a, code lost:
    
        if (r13 != r10.dialog_id) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x05b7, code lost:
    
        if (gd2.r0(r7) != false) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x05d0, code lost:
    
        if (gd2.r0(r7) != false) goto L285;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:269:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04fc  */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r11v1, types: [ik6] */
    /* JADX WARN: Type inference failed for: r12v0, types: [ik6] */
    /* JADX WARN: Type inference failed for: r14v17, types: [cv1, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [ik6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [ik6, java.lang.Object] */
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
        byte b2 = 6;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        boolean z3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ef7 ef7Var = (ef7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = ef7Var.Q;
                ConcurrentHashMap concurrentHashMap2 = ef7Var.P;
                boolean z4 = this.b;
                if (!z4) {
                    ef7Var.o(tL_messages_dialogs.dialogs);
                }
                ?? ik6Var = new ik6();
                ?? ik6Var2 = new ik6();
                ?? ik6Var3 = new ik6(tL_messages_dialogs.users.size());
                ?? ik6Var4 = new ik6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    ik6Var3.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    ik6Var4.k(chat.id, chat);
                }
                ArrayList arrayList4 = new ArrayList();
                int i7 = 0;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message2 = tL_messages_dialogs.messages.get(i7);
                    long j2 = ef7Var.s2;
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
                            TLRPC.Chat chat2 = (TLRPC.Chat) ik6Var4.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) ik6Var4.f(j4);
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
                    a77 a77Var = new a77(ef7Var.currentAccount, message2, (ik6) ik6Var3, (ik6) ik6Var4, false, false);
                    arrayList3.add(a77Var);
                    long B0 = a77.B0(a77Var.k);
                    ArrayList arrayList5 = (ArrayList) ik6Var2.f(B0);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList(1);
                    }
                    arrayList5.add(a77Var);
                    ik6Var2.k(B0, arrayList5);
                    i7 = i3 + 1;
                    arrayList4 = arrayList3;
                    z4 = z;
                }
                boolean z5 = z4;
                ef7Var.getFileLoader().m(arrayList4);
                for (0; i < tL_messages_dialogs.dialogs.size(); i + 1) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    ig3.w(dialog);
                    long j5 = ef7Var.s2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (ig3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) ik6Var4.f(-dialog.id);
                            i = (chat4 != null && gd2.r0(chat4)) ? i + 1 : 0;
                        } else if (ig3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) ik6Var4.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (gd2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) ik6Var2.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            a77 a77Var2 = (a77) arrayList.get(i9);
                            if (a77Var2 != null && (message = a77Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    ik6Var.k(dialog.id, dialog);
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
                hl.d3(new qaa((Object) ef7Var, (Object) tL_messages_dialogs, (Object) ik6Var, (Object) ik6Var2, z5, (Object) longSparseIntArray, (byte) 11));
                return;
            case 1:
                uh7 uh7Var = (uh7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (g11.a) {
                        ed4.b(uh7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    uh7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    uh7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    uh7Var.b.beginTransaction();
                    executeFast = uh7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                } catch (Exception e) {
                    e = e;
                    sQLitePreparedStatement = null;
                } catch (Throwable th) {
                    th = th;
                    sQLitePreparedStatement = null;
                }
                try {
                    SQLitePreparedStatement executeFast2 = uh7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                    try {
                        Iterator it = hashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            tv2 tv2Var = (tv2) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList6 = tv2Var.e;
                            ArrayList arrayList7 = tv2Var.g;
                            if (!arrayList6.isEmpty() && !arrayList7.isEmpty()) {
                                executeFast.requery();
                                executeFast.bindString(1, tv2Var.b);
                                executeFast.bindInteger(2, tv2Var.a);
                                executeFast.bindString(3, tv2Var.i);
                                executeFast.bindString(4, tv2Var.j);
                                executeFast.bindInteger(5, tv2Var.l);
                                executeFast.step();
                                for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tv2Var.b);
                                    executeFast2.bindString(2, (String) arrayList6.get(i13));
                                    executeFast2.bindString(3, (String) arrayList7.get(i13));
                                    executeFast2.bindInteger(4, ((Integer) tv2Var.h.get(i13)).intValue());
                                    executeFast2.step();
                                }
                            }
                        }
                        executeFast.dispose();
                        try {
                            executeFast2.dispose();
                            uh7Var.b.commitTransaction();
                            if (z3) {
                                uh7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                uh7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                uh7Var.a.c(new ug7(uh7Var, false, 0 == true ? 1 : 0));
                            }
                            sQLiteDatabase2 = uh7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = executeFast2;
                            sQLitePreparedStatement = null;
                            z2 = true;
                            try {
                                uh7Var.p(e, z2);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                sQLiteDatabase2 = uh7Var.b;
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
                                sQLiteDatabase = uh7Var.b;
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
                            sQLiteDatabase = uh7Var.b;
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
                    uh7Var.p(e, z2);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase2 = uh7Var.b;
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
                    sQLiteDatabase = uh7Var.b;
                    if (sQLiteDatabase != null) {
                    }
                    throw th;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                uh7 uh7Var2 = (uh7) obj2;
                ik6 ik6Var5 = (ik6) obj;
                ik6 ik6Var6 = new ik6();
                if (z3) {
                    try {
                        uh7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        uh7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = uh7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < ik6Var5.m()) {
                    try {
                        try {
                            try {
                                long j6 = ik6Var5.j(i14);
                                ArrayList arrayList8 = (ArrayList) ik6Var5.n(i14);
                                if (arrayList8 != null) {
                                    ik6Var6.k(j6, uh7Var2.Y(arrayList8, j6));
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
                                uh7Var2.p(e, true);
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
                while (i16 < ik6Var5.m()) {
                    long j7 = ik6Var5.j(i16);
                    ArrayList arrayList9 = (ArrayList) ik6Var5.n(i16);
                    qu6 mediaDataController = uh7Var2.getMediaDataController();
                    th7 a = th7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        hl.d3(new ij6(mediaDataController, sQLitePreparedStatement3, a, (byte) 6));
                        String join = TextUtils.join(",", arrayList9);
                        SQLiteDatabase sQLiteDatabase3 = uh7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        uh7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e8) {
                        e = e8;
                        uh7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z3) {
                    uh7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                fb fbVar = (fb) obj2;
                String str = (String) obj;
                wa waVar = fbVar.x;
                ArrayList arrayList10 = fbVar.y;
                arrayList10.clear();
                sz9.a().getClass();
                ArrayList arrayList11 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList11.add(jSONArray.getString(i17));
                    }
                } catch (Exception e9) {
                    ed4.g(e9, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList11.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e10) {
                        ed4.g(e10, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i19 = 0; i19 < jSONArray3.length(); i19++) {
                                String string = jSONArray3.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList11.add(string);
                                }
                            }
                        } catch (Exception e11) {
                            ed4.g(e11, false);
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
                id idVar = (id) obj2;
                View view = (View) obj;
                if (view instanceof vqb) {
                    vqb vqbVar = (vqb) view;
                    if (vqbVar.a) {
                        vqbVar.a = false;
                        vqbVar.invalidate();
                    }
                }
                if (z3) {
                    idVar.dismiss();
                    return;
                }
                return;
            case 5:
                int i20 = AnimatedPhoneNumberEditText.c2;
                ((AnimatedPhoneNumberEditText) obj2).B((String) obj, z3);
                return;
            case 6:
                a();
                return;
            case 7:
                ((CameraController) obj2).lambda$initCamera$4(z3, (Runnable) obj);
                return;
            case 8:
                ((cv1) obj2).eb(z3 ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((cv1) obj2).Yc((a77) obj, z3);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                ?? r14 = ((mu1) obj2).a;
                r14.tc.b();
                if (!(tLObject instanceof TLRPC.TL_messages_stickerSet)) {
                    e31.b0(r14).Q(R.raw.error, 36, xd6.M0(z3 ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) r14).currentAccount;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                qu6.d0(i4).M1(tL_messages_stickerSet, false);
                if (r14.getParentActivity() == null || r14.getParentActivity() == null) {
                    return;
                }
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (!z3) {
                    p8b p8bVar = new p8b(r14.getParentActivity(), r14, tL_inputStickerSetID, null, r14.a0, r14.Da);
                    boolean W7 = r14.W7();
                    p8bVar.i0 = W7;
                    p8bVar.n = W7;
                    r14.showDialog(p8bVar);
                    return;
                }
                ArrayList arrayList12 = new ArrayList(1);
                arrayList12.add(tL_inputStickerSetID);
                xy3 xy3Var = new xy3(r14, r14.getParentActivity(), r14.Da, arrayList12);
                boolean W72 = r14.W7();
                xy3Var.i0 = W72;
                xy3Var.n = W72;
                r14.showDialog(xy3Var);
                return;
            case 11:
                s12 s12Var = (s12) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (!s12Var.J && editTextBoldCursor.isFocusable() && editTextBoldCursor.isShown()) {
                    s12Var.w0(true);
                    editTextBoldCursor.requestFocus();
                    if (z3) {
                        hl.d3(new gy1(s12Var, editTextBoldCursor, b2));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((ggc) obj2).a((Bitmap) obj, Boolean.valueOf(z3));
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
                lo6 lo6Var = (lo6) obj2;
                lo6Var.getMessagesController().O1().r0(lo6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ jc7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ jc7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
