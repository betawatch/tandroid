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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kd7(ov1 ov1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = ov1Var;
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
        d51 d51Var = (d51) this.c;
        vi7 vi7Var = (vi7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = vi7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    vi7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    vi7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
            sQLiteCursor.dispose();
            gl.d3(new ge7((Object) d51Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    private final void b() {
        ta2 ta2Var = (ta2) this.c;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
        va2 va2Var = ta2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, va2Var.o2, va2Var.getContext());
        String M0 = ue6.M0(2131743314, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131743315, null);
        alertDialog$Builder.j(ue6.M0(2131747545, null), new ah((Object) ta2Var, (Object) tL_username, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void c() {
        lb2 lb2Var = (lb2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        pb2 pb2Var = lb2Var.y.d;
        pb2Var.P = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        pb2Var.Q = true;
        pb2Var.getMessagesController().q5(chat.id, 0L, false, false, false, new jb2(lb2Var, (byte) 1), new kb2(lb2Var, chat, (byte) 3));
    }

    private final void d() {
        boolean z;
        pk3 pk3Var = (pk3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        yk3 yk3Var = pk3Var.b;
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
                yk3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        o21 o21Var = new o21(yk3Var.getParentActivity(), null);
        o21Var.b.setText(z ? ue6.G(i2, "NotificationsMutedHintChats", new Object[0]) : ue6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            o21Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            o21Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        h31.g(yk3Var, o21Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void e() {
        SQLiteDatabase sQLiteDatabase;
        vi7 vi7Var = (vi7) this.c;
        vhc vhcVar = (vhc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = vi7Var.b;
            } catch (Exception e) {
                zd4.g(e, true);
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
                        zd4.g(e2, true);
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
            gl.d3(new es3(vhcVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void f() {
        ud4 ud4Var = (ud4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        kf4 kf4Var = !z ? (kf4) ud4Var.h.get(str) : (kf4) ud4Var.n.get(str);
        ud4Var.y.remove(str);
        if (kf4Var != null) {
            ud4Var.n.remove(str);
            ud4Var.e.remove(kf4Var);
            ud4Var.f.remove(kf4Var);
            if (kf4Var.m != 3) {
                kf4Var.m = (byte) 2;
                Utilities.d.c(new gf4(kf4Var, (byte) 1));
                String str2 = kf4Var.l;
                if (str2 == null) {
                    Set set = d70.a;
                } else {
                    d70.a.remove(str2);
                }
                kf4Var.o.a();
                kf4Var.b();
            }
        }
    }

    private final void g() {
        ((op4) this.c).U0((lp4) this.d, !this.b);
    }

    private final void h() {
        xv4 xv4Var = (xv4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = xv4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            xv4Var.h = messages_botresults.next_offset;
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
            xv4Var.d = false;
            xv4Var.F(false);
            xv4Var.f();
        }
    }

    private final void i() {
        n65 n65Var = (n65) this.c;
        u02 u02Var = (u02) this.d;
        boolean z = this.b;
        if (n65Var.b) {
            return;
        }
        try {
            if (u02Var.b != ((i65) u02Var.c).l()) {
                n65Var.c("STORAGE_CANCELED");
                return;
            }
            aue.b = n65Var;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.u().P()) {
                n65Var.c("AUTH_UNAVAILABLE");
                return;
            }
            n65Var.e = launchActivity;
            try {
                if (z) {
                    n65Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    n65Var.d();
                } else {
                    n65Var.b();
                }
            } catch (Exception e) {
                zd4.g(e, true);
                n65Var.a();
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
            n65Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void j() {
        kd5 kd5Var = (kd5) this.c;
        kd5 kd5Var2 = (kd5) this.d;
        if (this.b) {
            kd5Var.y.removeView(kd5Var2);
        }
        kd5Var2.setVisibility(8);
        kd5Var.A0 = null;
    }

    private final void k() {
        hq5 hq5Var = (hq5) this.c;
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
                    HashMap hashMap = hq5Var.l;
                    SparseArray sparseArray = hq5Var.m;
                    String str = (String) sparseArray.get(A);
                    if (str != null) {
                        fq5 fq5Var = (fq5) hashMap.get(str);
                        if (fq5Var != null) {
                            ArrayList arrayList = fq5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                fq5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(A);
                    }
                }
                vp5 vp5Var = (vp5) hq5Var.k.get(A);
                if (vp5Var != null) {
                    vp5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void l() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        hd hdVar = (hd) this.d;
        languageSelectActivity.getClass();
        hdVar.dismiss();
        if (this.b) {
            return;
        }
        gl.e3(new l26(languageSelectActivity, (byte) 2), 10L);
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
        wh0 wh0Var = (wh0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        zh0 e = zh0.e();
        String str2 = e.a;
        wh0 wh0Var2 = (str2 == null || (i = e.b) == 0) ? null : new wh0(str2, i, e.c);
        if (wh0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (zh0.e().j) {
                return;
            }
            if (this.b || wh0Var == null || (wja.R(wh0Var2.b, wh0Var.b) && wh0Var2.a > wh0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new ofc(launchActivity, wh0Var2).show();
                } catch (Exception e2) {
                    zd4.g(e2, true);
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
    
        r0 = new fl6();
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
        r14 = (fl6) r14.b;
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
    
        r10 = nf4.t(r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0358, code lost:
    
        r10.add(new z77(r11.currentAccount, r4, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0364, code lost:
    
        r2 = r2 + 1;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x036c, code lost:
    
        if (r0.i() != false) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x036e, code lost:
    
        gl.d3(new ng7(r11, r0, 1));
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
    
        if (ae2.r0(r7) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x05bd, code lost:
    
        if (ae2.r0(r7) != false) goto L277;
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
    /* JADX WARN: Type inference failed for: r11v1, types: [fl6] */
    /* JADX WARN: Type inference failed for: r12v0, types: [fl6] */
    /* JADX WARN: Type inference failed for: r14v16, types: [org.telegram.ui.ActionBar.e, ov1] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [fl6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [fl6, java.lang.Object] */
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
                fg7 fg7Var = (fg7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = fg7Var.Q;
                ConcurrentHashMap concurrentHashMap2 = fg7Var.P;
                boolean z4 = this.b;
                if (!z4) {
                    fg7Var.o(tL_messages_dialogs.dialogs);
                }
                ?? fl6Var = new fl6();
                ?? fl6Var2 = new fl6();
                ?? fl6Var3 = new fl6(tL_messages_dialogs.users.size());
                ?? fl6Var4 = new fl6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    fl6Var3.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    fl6Var4.k(chat.id, chat);
                }
                ArrayList arrayList4 = new ArrayList();
                int i7 = 0;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message2 = tL_messages_dialogs.messages.get(i7);
                    long j2 = fg7Var.s2;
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
                            TLRPC.Chat chat2 = (TLRPC.Chat) fl6Var4.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) fl6Var4.f(j4);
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
                    z77 z77Var = new z77(fg7Var.currentAccount, message2, (fl6) fl6Var3, (fl6) fl6Var4, false, false);
                    arrayList3.add(z77Var);
                    long B0 = z77.B0(z77Var.k);
                    ArrayList arrayList5 = (ArrayList) fl6Var2.f(B0);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList(1);
                    }
                    arrayList5.add(z77Var);
                    fl6Var2.k(B0, arrayList5);
                    i7 = i3 + 1;
                    arrayList4 = arrayList3;
                    z4 = z;
                }
                boolean z5 = z4;
                fg7Var.getFileLoader().m(arrayList4);
                for (0; i < tL_messages_dialogs.dialogs.size(); i + 1) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    bh3.w(dialog);
                    long j5 = fg7Var.s2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (bh3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) fl6Var4.f(-dialog.id);
                            i = (chat4 != null && ae2.r0(chat4)) ? i + 1 : 0;
                        } else if (bh3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) fl6Var4.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (ae2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) fl6Var2.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            z77 z77Var2 = (z77) arrayList.get(i9);
                            if (z77Var2 != null && (message = z77Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    fl6Var.k(dialog.id, dialog);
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
                gl.d3(new uba((Object) fg7Var, (Object) tL_messages_dialogs, (Object) fl6Var, (Object) fl6Var2, z5, (Object) longSparseIntArray, (byte) 11));
                return;
            case 1:
                vi7 vi7Var = (vi7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (r11.a) {
                        zd4.b(vi7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    vi7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    vi7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    vi7Var.b.beginTransaction();
                    executeFast = vi7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                } catch (Exception e) {
                    e = e;
                    sQLitePreparedStatement = null;
                } catch (Throwable th) {
                    th = th;
                    sQLitePreparedStatement = null;
                }
                try {
                    SQLitePreparedStatement executeFast2 = vi7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                    try {
                        Iterator it = hashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            mw2 mw2Var = (mw2) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList6 = mw2Var.e;
                            ArrayList arrayList7 = mw2Var.g;
                            if (!arrayList6.isEmpty() && !arrayList7.isEmpty()) {
                                executeFast.requery();
                                executeFast.bindString(1, mw2Var.b);
                                executeFast.bindInteger(2, mw2Var.a);
                                executeFast.bindString(3, mw2Var.i);
                                executeFast.bindString(4, mw2Var.j);
                                executeFast.bindInteger(5, mw2Var.l);
                                executeFast.step();
                                for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, mw2Var.b);
                                    executeFast2.bindString(2, (String) arrayList6.get(i13));
                                    executeFast2.bindString(3, (String) arrayList7.get(i13));
                                    executeFast2.bindInteger(4, ((Integer) mw2Var.h.get(i13)).intValue());
                                    executeFast2.step();
                                }
                            }
                        }
                        executeFast.dispose();
                        try {
                            executeFast2.dispose();
                            vi7Var.b.commitTransaction();
                            if (z3) {
                                vi7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                vi7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                vi7Var.a.c(new uh7(vi7Var, false, 0 == true ? 1 : 0));
                            }
                            sQLiteDatabase2 = vi7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = executeFast2;
                            sQLitePreparedStatement = null;
                            z2 = true;
                            try {
                                vi7Var.p(e, z2);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                sQLiteDatabase2 = vi7Var.b;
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
                                sQLiteDatabase = vi7Var.b;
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
                            sQLiteDatabase = vi7Var.b;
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
                    vi7Var.p(e, z2);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase2 = vi7Var.b;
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
                    sQLiteDatabase = vi7Var.b;
                    if (sQLiteDatabase != null) {
                    }
                    throw th;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                vi7 vi7Var2 = (vi7) obj2;
                fl6 fl6Var5 = (fl6) obj;
                fl6 fl6Var6 = new fl6();
                if (z3) {
                    try {
                        vi7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        vi7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = vi7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < fl6Var5.m()) {
                    try {
                        try {
                            long j6 = fl6Var5.j(i14);
                            ArrayList arrayList8 = (ArrayList) fl6Var5.n(i14);
                            if (arrayList8 != null) {
                                fl6Var6.k(j6, vi7Var2.Y(arrayList8, j6));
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
                            vi7Var2.p(e, true);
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
                while (i16 < fl6Var5.m()) {
                    long j7 = fl6Var5.j(i16);
                    ArrayList arrayList9 = (ArrayList) fl6Var5.n(i16);
                    nv6 mediaDataController = vi7Var2.getMediaDataController();
                    ui7 a = ui7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        gl.d3(new ok6((Object) mediaDataController, (Object) sQLitePreparedStatement3, (Object) a, (byte) 5));
                        String join = TextUtils.join(",", arrayList9);
                        SQLiteDatabase sQLiteDatabase3 = vi7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        vi7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e7) {
                        e = e7;
                        vi7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z3) {
                    vi7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                eb ebVar = (eb) obj2;
                String str = (String) obj;
                va vaVar = ebVar.x;
                ArrayList arrayList10 = ebVar.y;
                arrayList10.clear();
                w0a.a().getClass();
                ArrayList arrayList11 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList11.add(jSONArray.getString(i17));
                    }
                } catch (Exception e8) {
                    zd4.g(e8, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList11.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e9) {
                        zd4.g(e9, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i19 = 0; i19 < jSONArray3.length(); i19++) {
                                String string = jSONArray3.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList11.add(string);
                                }
                            }
                        } catch (Exception e10) {
                            zd4.g(e10, false);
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
                if (view instanceof csb) {
                    csb csbVar = (csb) view;
                    if (csbVar.a) {
                        csbVar.a = false;
                        csbVar.invalidate();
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
                ((ov1) obj2).fb(z3 ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((ov1) obj2).Yc((z77) obj, z3);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                ?? r14 = ((yu1) obj2).a;
                r14.tc.b();
                if (!(tLObject instanceof TLRPC.TL_messages_stickerSet)) {
                    p31.b0(r14).Q(R.raw.error, 36, ue6.M0(z3 ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) r14).currentAccount;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                nv6.d0(i4).M1(tL_messages_stickerSet, false);
                if (r14.getParentActivity() == null || r14.getParentActivity() == null) {
                    return;
                }
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (!z3) {
                    u9b u9bVar = new u9b(r14.getParentActivity(), r14, tL_inputStickerSetID, null, r14.a0, r14.Da);
                    boolean X7 = r14.X7();
                    u9bVar.g0 = X7;
                    u9bVar.h = X7;
                    r14.showDialog(u9bVar);
                    return;
                }
                ArrayList arrayList12 = new ArrayList(1);
                arrayList12.add(tL_inputStickerSetID);
                tz3 tz3Var = new tz3(r14, r14.getParentActivity(), r14.Da, arrayList12);
                boolean X72 = r14.X7();
                tz3Var.g0 = X72;
                tz3Var.h = X72;
                r14.showDialog(tz3Var);
                return;
            case 11:
                ((j22) obj2).e0((EditTextBoldCursor) obj, z3, 10);
                return;
            case 12:
                ((ohc) obj2).a((Bitmap) obj, Boolean.valueOf(z3));
                return;
            case 13:
                b();
                return;
            case 14:
                c();
                return;
            case 15:
                ((mo2) obj2).T0((vhc) obj, z3, false);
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
                ((hg4) obj2).c0((lp4) obj, !z3);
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
                jp6 jp6Var = (jp6) obj2;
                jp6Var.getMessagesController().O1().r0(jp6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ kd7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ kd7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
