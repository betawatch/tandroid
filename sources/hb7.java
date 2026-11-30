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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hb7(cv1 cv1Var, ArrayList arrayList, int i) {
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
        rg7 rg7Var = (rg7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = rg7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    rg7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    rg7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
            sQLiteCursor.dispose();
            gl.d3(new dc7((Object) s41Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    private final void b() {
        y92 y92Var = (y92) this.c;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
        aa2 aa2Var = y92Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aa2Var.o2, aa2Var.getContext());
        String M0 = sc6.M0(2131743319, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131743320, null);
        alertDialog$Builder.j(sc6.M0(2131747550, null), new ah((Object) y92Var, (Object) tL_username, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        qa2 qa2Var = (qa2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        ua2 ua2Var = qa2Var.y.d;
        ua2Var.P = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        ua2Var.Q = true;
        ua2Var.getMessagesController().q5(chat.id, 0L, false, false, false, new pa2(qa2Var, (byte) 1), new la2(qa2Var, chat, (byte) 4));
    }

    private final void d() {
        ((tn2) this.c).Z0((gfc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        uj3 uj3Var = (uj3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        dk3 dk3Var = uj3Var.b;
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
                dk3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        d21 d21Var = new d21(dk3Var.getParentActivity(), null);
        d21Var.b.setText(z ? sc6.G(i2, "NotificationsMutedHintChats", new Object[0]) : sc6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            d21Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            d21Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        w21.g(dk3Var, d21Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        rg7 rg7Var = (rg7) this.c;
        gfc gfcVar = (gfc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = rg7Var.b;
            } catch (Exception e) {
                yc4.g(e, true);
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
                        jr3 jr3Var = new jr3(byteBufferValue);
                        jr3Var.a = longValue;
                        arrayList.add(jr3Var);
                    } catch (Exception e2) {
                        yc4.g(e2, true);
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
            gl.d3(new hr3(gfcVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        tc4 tc4Var = (tc4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        je4 je4Var = !z ? (je4) tc4Var.h.get(str) : (je4) tc4Var.n.get(str);
        tc4Var.y.remove(str);
        if (je4Var != null) {
            tc4Var.n.remove(str);
            tc4Var.e.remove(je4Var);
            tc4Var.f.remove(je4Var);
            if (je4Var.m != 3) {
                je4Var.m = (byte) 2;
                Utilities.d.c(new fe4(je4Var, (byte) 1));
                String str2 = je4Var.l;
                if (str2 == null) {
                    Set set = t60.a;
                } else {
                    t60.a.remove(str2);
                }
                je4Var.o.a();
                je4Var.b();
            }
        }
    }

    private final void h() {
        ((gf4) this.c).a0((ko4) this.d, !this.b);
    }

    private final void i() {
        ((no4) this.c).a1((ko4) this.d, !this.b);
    }

    private final void j() {
        su4 su4Var = (su4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = su4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            su4Var.h = messages_botresults.next_offset;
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
            su4Var.d = false;
            su4Var.F(false);
            su4Var.f();
        }
    }

    private final void k() {
        m45 m45Var = (m45) this.c;
        l02 l02Var = (l02) this.d;
        boolean z = this.b;
        if (m45Var.b) {
            return;
        }
        try {
            if (l02Var.b != ((h45) l02Var.c).l()) {
                m45Var.c("STORAGE_CANCELED");
                return;
            }
            qqe.b = m45Var;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.u().P()) {
                m45Var.c("AUTH_UNAVAILABLE");
                return;
            }
            m45Var.e = launchActivity;
            try {
                if (z) {
                    m45Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    m45Var.d();
                } else {
                    m45Var.b();
                }
            } catch (Exception e) {
                yc4.g(e, true);
                m45Var.a();
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
            m45Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        hb5 hb5Var = (hb5) this.c;
        hb5 hb5Var2 = (hb5) this.d;
        if (this.b) {
            hb5Var.y.removeView(hb5Var2);
        }
        hb5Var2.setVisibility(8);
        hb5Var.A0 = null;
    }

    private final void m() {
        ho5 ho5Var = (ho5) this.c;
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
                    HashMap hashMap = ho5Var.l;
                    SparseArray sparseArray = ho5Var.m;
                    String str = (String) sparseArray.get(A);
                    if (str != null) {
                        fo5 fo5Var = (fo5) hashMap.get(str);
                        if (fo5Var != null) {
                            ArrayList arrayList = fo5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                fo5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(A);
                    }
                }
                vn5 vn5Var = (vn5) ho5Var.k.get(A);
                if (vn5Var != null) {
                    vn5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        hd hdVar = (hd) this.d;
        languageSelectActivity.getClass();
        hdVar.dismiss();
        if (this.b) {
            return;
        }
        gl.e3(new l06(languageSelectActivity, (byte) 2), 10L);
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
            if (this.b || mh0Var == null || (kha.R(mh0Var2.b, mh0Var.b) && mh0Var2.a > mh0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new adc(launchActivity, mh0Var2).show();
                } catch (Exception e2) {
                    yc4.g(e2, true);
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
    
        r0 = new ej6();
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
        r14 = (ej6) r14.a;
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
    
        r10 = me4.s(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x036b, code lost:
    
        r10.add(new y57(r11.currentAccount, r3, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0377, code lost:
    
        r2 = r2 + 1;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x037f, code lost:
    
        if (r0.i() != false) goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0381, code lost:
    
        gl.d3(new ke7(r11, r0, 1));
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
    
        if (fd2.r0(r7) != false) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x05d0, code lost:
    
        if (fd2.r0(r7) != false) goto L285;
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
    /* JADX WARN: Type inference failed for: r11v1, types: [ej6] */
    /* JADX WARN: Type inference failed for: r12v0, types: [ej6] */
    /* JADX WARN: Type inference failed for: r14v17, types: [cv1, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [ej6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [ej6, java.lang.Object] */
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
                ce7 ce7Var = (ce7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = ce7Var.Q;
                ConcurrentHashMap concurrentHashMap2 = ce7Var.P;
                boolean z4 = this.b;
                if (!z4) {
                    ce7Var.o(tL_messages_dialogs.dialogs);
                }
                ?? ej6Var = new ej6();
                ?? ej6Var2 = new ej6();
                ?? ej6Var3 = new ej6(tL_messages_dialogs.users.size());
                ?? ej6Var4 = new ej6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    ej6Var3.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    ej6Var4.k(chat.id, chat);
                }
                ArrayList arrayList4 = new ArrayList();
                int i7 = 0;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message2 = tL_messages_dialogs.messages.get(i7);
                    long j2 = ce7Var.s2;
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
                            TLRPC.Chat chat2 = (TLRPC.Chat) ej6Var4.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) ej6Var4.f(j4);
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
                    y57 y57Var = new y57(ce7Var.currentAccount, message2, (ej6) ej6Var3, (ej6) ej6Var4, false, false);
                    arrayList3.add(y57Var);
                    long B0 = y57.B0(y57Var.k);
                    ArrayList arrayList5 = (ArrayList) ej6Var2.f(B0);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList(1);
                    }
                    arrayList5.add(y57Var);
                    ej6Var2.k(B0, arrayList5);
                    i7 = i3 + 1;
                    arrayList4 = arrayList3;
                    z4 = z;
                }
                boolean z5 = z4;
                ce7Var.getFileLoader().m(arrayList4);
                for (0; i < tL_messages_dialogs.dialogs.size(); i + 1) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    fg3.w(dialog);
                    long j5 = ce7Var.s2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (fg3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) ej6Var4.f(-dialog.id);
                            i = (chat4 != null && fd2.r0(chat4)) ? i + 1 : 0;
                        } else if (fg3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) ej6Var4.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (fd2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) ej6Var2.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            y57 y57Var2 = (y57) arrayList.get(i9);
                            if (y57Var2 != null && (message = y57Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    ej6Var.k(dialog.id, dialog);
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
                gl.d3(new k9a((Object) ce7Var, (Object) tL_messages_dialogs, (Object) ej6Var, (Object) ej6Var2, z5, (Object) longSparseIntArray, (byte) 11));
                return;
            case 1:
                rg7 rg7Var = (rg7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (g11.a) {
                        yc4.b(rg7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    rg7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    rg7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    rg7Var.b.beginTransaction();
                    executeFast = rg7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                } catch (Exception e) {
                    e = e;
                    sQLitePreparedStatement = null;
                } catch (Throwable th) {
                    th = th;
                    sQLitePreparedStatement = null;
                }
                try {
                    SQLitePreparedStatement executeFast2 = rg7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                    try {
                        Iterator it = hashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            rv2 rv2Var = (rv2) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList6 = rv2Var.e;
                            ArrayList arrayList7 = rv2Var.g;
                            if (!arrayList6.isEmpty() && !arrayList7.isEmpty()) {
                                executeFast.requery();
                                executeFast.bindString(1, rv2Var.b);
                                executeFast.bindInteger(2, rv2Var.a);
                                executeFast.bindString(3, rv2Var.i);
                                executeFast.bindString(4, rv2Var.j);
                                executeFast.bindInteger(5, rv2Var.l);
                                executeFast.step();
                                for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, rv2Var.b);
                                    executeFast2.bindString(2, (String) arrayList6.get(i13));
                                    executeFast2.bindString(3, (String) arrayList7.get(i13));
                                    executeFast2.bindInteger(4, ((Integer) rv2Var.h.get(i13)).intValue());
                                    executeFast2.step();
                                }
                            }
                        }
                        executeFast.dispose();
                        try {
                            executeFast2.dispose();
                            rg7Var.b.commitTransaction();
                            if (z3) {
                                rg7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                rg7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                rg7Var.a.c(new rf7(rg7Var, false, 0 == true ? 1 : 0));
                            }
                            sQLiteDatabase2 = rg7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = executeFast2;
                            sQLitePreparedStatement = null;
                            z2 = true;
                            try {
                                rg7Var.p(e, z2);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                sQLiteDatabase2 = rg7Var.b;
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
                                sQLiteDatabase = rg7Var.b;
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
                            sQLiteDatabase = rg7Var.b;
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
                    rg7Var.p(e, z2);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase2 = rg7Var.b;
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
                    sQLiteDatabase = rg7Var.b;
                    if (sQLiteDatabase != null) {
                    }
                    throw th;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                rg7 rg7Var2 = (rg7) obj2;
                ej6 ej6Var5 = (ej6) obj;
                ej6 ej6Var6 = new ej6();
                if (z3) {
                    try {
                        rg7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        rg7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = rg7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < ej6Var5.m()) {
                    try {
                        try {
                            try {
                                long j6 = ej6Var5.j(i14);
                                ArrayList arrayList8 = (ArrayList) ej6Var5.n(i14);
                                if (arrayList8 != null) {
                                    ej6Var6.k(j6, rg7Var2.Y(arrayList8, j6));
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
                                rg7Var2.p(e, true);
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
                while (i16 < ej6Var5.m()) {
                    long j7 = ej6Var5.j(i16);
                    ArrayList arrayList9 = (ArrayList) ej6Var5.n(i16);
                    ot6 mediaDataController = rg7Var2.getMediaDataController();
                    qg7 a = qg7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        gl.d3(new di6(mediaDataController, sQLitePreparedStatement3, a, (byte) 6));
                        String join = TextUtils.join(",", arrayList9);
                        SQLiteDatabase sQLiteDatabase3 = rg7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        rg7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e8) {
                        e = e8;
                        rg7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z3) {
                    rg7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                eb ebVar = (eb) obj2;
                String str = (String) obj;
                va vaVar = ebVar.x;
                ArrayList arrayList10 = ebVar.y;
                arrayList10.clear();
                ly9.a().getClass();
                ArrayList arrayList11 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList11.add(jSONArray.getString(i17));
                    }
                } catch (Exception e9) {
                    yc4.g(e9, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList11.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e10) {
                        yc4.g(e10, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i19 = 0; i19 < jSONArray3.length(); i19++) {
                                String string = jSONArray3.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList11.add(string);
                                }
                            }
                        } catch (Exception e11) {
                            yc4.g(e11, false);
                        }
                    }
                }
                arrayList10.addAll(arrayList11);
                vaVar.g3.O(true);
                if (z3 != (!arrayList10.isEmpty())) {
                    vaVar.f3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                hd hdVar = (hd) obj2;
                View view = (View) obj;
                if (view instanceof npb) {
                    npb npbVar = (npb) view;
                    if (npbVar.a) {
                        npbVar.a = false;
                        npbVar.invalidate();
                    }
                }
                if (z3) {
                    hdVar.dismiss();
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
                ((cv1) obj2).Yc((y57) obj, z3);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                ?? r14 = ((mu1) obj2).a;
                r14.qc.b();
                if (!(tLObject instanceof TLRPC.TL_messages_stickerSet)) {
                    e31.b0(r14).Q(R.raw.error, 36, sc6.M0(z3 ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) r14).currentAccount;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                ot6.d0(i4).M1(tL_messages_stickerSet, false);
                if (r14.getParentActivity() == null || r14.getParentActivity() == null) {
                    return;
                }
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (!z3) {
                    i7b i7bVar = new i7b(r14.getParentActivity(), r14, tL_inputStickerSetID, null, r14.a0, r14.Ca);
                    boolean X7 = r14.X7();
                    i7bVar.i0 = X7;
                    i7bVar.n = X7;
                    r14.showDialog(i7bVar);
                    return;
                }
                ArrayList arrayList12 = new ArrayList(1);
                arrayList12.add(tL_inputStickerSetID);
                uy3 uy3Var = new uy3(r14, r14.getParentActivity(), r14.Ca, arrayList12);
                boolean X72 = r14.X7();
                uy3Var.i0 = X72;
                uy3Var.n = X72;
                r14.showDialog(uy3Var);
                return;
            case 11:
                s12 s12Var = (s12) obj2;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (!s12Var.J && editTextBoldCursor.isFocusable() && editTextBoldCursor.isShown()) {
                    s12Var.w0(true);
                    editTextBoldCursor.requestFocus();
                    if (z3) {
                        gl.d3(new gy1(s12Var, editTextBoldCursor, b2));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((zec) obj2).a((Bitmap) obj, Boolean.valueOf(z3));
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
                jn6 jn6Var = (jn6) obj2;
                jn6Var.getMessagesController().O1().r0(jn6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ hb7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ hb7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
