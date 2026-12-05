// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.ByteBuffer;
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
import org.telegram.messenger.MediaController;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ re7(bw1 bw1Var, ArrayList arrayList, int i) {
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
        q51 q51Var = (q51) this.c;
        ak7 ak7Var = (ak7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = ak7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    ak7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    ak7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
            sQLiteCursor.dispose();
            pl.e3(new kf7((Object) q51Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    private final void b() {
        int i;
        lv1 lv1Var = (lv1) this.c;
        TLObject tLObject = (TLObject) this.d;
        bw1 bw1Var = lv1Var.a;
        bw1Var.yc.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (!z) {
            c41.b0(bw1Var).Q(R.raw.error, 36, ag6.M0(z2 ? 2131754428 : 2131754378, null)).k(true);
            return;
        }
        i = ((e) bw1Var).currentAccount;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
        sw6.d0(i).M1(tL_messages_stickerSet, false);
        if (bw1Var.getParentActivity() == null || bw1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        tL_inputStickerSetID.id = stickerSet.id;
        if (!z2) {
            zbb zbbVar = new zbb(bw1Var.getParentActivity(), bw1Var, tL_inputStickerSetID, null, bw1Var.a0, bw1Var.Da);
            boolean X7 = bw1Var.X7();
            zbbVar.g0 = X7;
            zbbVar.h = X7;
            bw1Var.showDialog(zbbVar);
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(tL_inputStickerSetID);
        p04 p04Var = new p04(bw1Var, bw1Var.getParentActivity(), bw1Var.Da, arrayList);
        boolean X72 = bw1Var.X7();
        p04Var.g0 = X72;
        p04Var.h = X72;
        bw1Var.showDialog(p04Var);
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
        cc2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new wb2(yb2Var, (byte) 1), new xb2(yb2Var, chat, (byte) 3));
    }

    private final void d() {
        ((ap2) this.c).T0((fkc) this.d, this.b, false);
    }

    private final void e() {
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
        b31 b31Var = new b31(rl3Var.getParentActivity(), null);
        b31Var.b.setText(z ? ag6.G(i2, "NotificationsMutedHintChats", new Object[0]) : ag6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            b31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            b31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        u31.g(rl3Var, b31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        ak7 ak7Var = (ak7) this.c;
        fkc fkcVar = (fkc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = ak7Var.b;
            } catch (Exception e) {
                ef4.g(e, true);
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
                        ct3 ct3Var = new ct3(byteBufferValue);
                        ct3Var.a = longValue;
                        arrayList.add(ct3Var);
                    } catch (Exception e2) {
                        ef4.g(e2, true);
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
            pl.e3(new at3(fkcVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        ze4 ze4Var = (ze4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        qg4 qg4Var = !z ? (qg4) ze4Var.h.get(str) : (qg4) ze4Var.n.get(str);
        ze4Var.y.remove(str);
        if (qg4Var != null) {
            ze4Var.n.remove(str);
            ze4Var.e.remove(qg4Var);
            ze4Var.f.remove(qg4Var);
            if (qg4Var.m != 3) {
                qg4Var.m = (byte) 2;
                Utilities.d.b(new mg4(qg4Var, (byte) 1));
                String str2 = qg4Var.l;
                if (str2 == null) {
                    Set set = r70.a;
                } else {
                    r70.a.remove(str2);
                }
                qg4Var.o.a();
                qg4Var.b();
            }
        }
    }

    private final void h() {
        ((nh4) this.c).c0((oq4) this.d, !this.b);
    }

    private final void i() {
        ((rq4) this.c).U0((oq4) this.d, !this.b);
    }

    private final void j() {
        bx4 bx4Var = (bx4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = bx4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            bx4Var.h = messages_botresults.next_offset;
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
            bx4Var.d = false;
            bx4Var.F(false);
            bx4Var.f();
        }
    }

    private final void k() {
        r75 r75Var = (r75) this.c;
        h12 h12Var = (h12) this.d;
        boolean z = this.b;
        if (r75Var.b) {
            return;
        }
        try {
            if (h12Var.b != ((m75) h12Var.c).l()) {
                r75Var.c("STORAGE_CANCELED");
                return;
            }
            owe.b = r75Var;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.u().P()) {
                r75Var.c("AUTH_UNAVAILABLE");
                return;
            }
            r75Var.e = launchActivity;
            try {
                if (z) {
                    r75Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    r75Var.d();
                } else {
                    r75Var.b();
                }
            } catch (Exception e) {
                ef4.g(e, true);
                r75Var.a();
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
            r75Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        ne5 ne5Var = (ne5) this.c;
        ne5 ne5Var2 = (ne5) this.d;
        if (this.b) {
            ne5Var.y.removeView(ne5Var2);
        }
        ne5Var2.setVisibility(8);
        ne5Var.A0 = null;
    }

    private final void m() {
        kr5 kr5Var = (kr5) this.c;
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
                    HashMap hashMap = kr5Var.l;
                    SparseArray sparseArray = kr5Var.m;
                    String str = (String) sparseArray.get(A);
                    if (str != null) {
                        ir5 ir5Var = (ir5) hashMap.get(str);
                        if (ir5Var != null) {
                            ArrayList arrayList = ir5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                ir5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(A);
                    }
                }
                yq5 yq5Var = (yq5) kr5Var.k.get(A);
                if (yq5Var != null) {
                    yq5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        qd qdVar = (qd) this.d;
        languageSelectActivity.getClass();
        qdVar.dismiss();
        if (this.b) {
            return;
        }
        pl.f3(new q36(languageSelectActivity, (byte) 2), 10L);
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
        ki0 ki0Var = (ki0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        ni0 e = ni0.e();
        String str2 = e.a;
        ki0 ki0Var2 = (str2 == null || (i = e.b) == 0) ? null : new ki0(str2, i, e.c);
        if (ki0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (ni0.e().j) {
                return;
            }
            if (this.b || ki0Var == null || (tla.R(ki0Var2.b, ki0Var.b) && ki0Var2.a > ki0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new yhc(launchActivity, ki0Var2).show();
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
            }
        }
    }

    private final void q() {
        pq6 pq6Var = (pq6) this.c;
        pq6Var.getMessagesController().O1().r0(pq6Var.e, (ArrayList) this.d, this.b, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x02df, code lost:
    
        if (r5 != null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02f1, code lost:
    
        r0 = new lm6();
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02fb, code lost:
    
        if (r15 >= r1.m()) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02fd, code lost:
    
        r2 = r1.j(r15);
        r4 = (java.util.ArrayList) r1.n(r15);
        r5 = r4.size();
        r8 = r7;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x030d, code lost:
    
        if (r6 >= r5) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x030f, code lost:
    
        r10 = r4.get(r6);
        r6 = r6 + 1;
        r10 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r10;
        r11 = r10.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0319, code lost:
    
        if (r11 == 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x031b, code lost:
    
        r12 = r13.o0;
        r14 = r10.id;
        r12 = (lm6) r12.a;
        r7 = (android.util.SparseIntArray) r12.f(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x032b, code lost:
    
        if (r7 == null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x032d, code lost:
    
        r17 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0334, code lost:
    
        if (r7.get(r11, -1) != r14) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0336, code lost:
    
        r7.delete(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x033d, code lost:
    
        if (r7.size() != 0) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x033f, code lost:
    
        r12.l(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0345, code lost:
    
        r1 = r10.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0347, code lost:
    
        if (r1 == 0) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0349, code lost:
    
        r1 = r13.c0(r2, r1);
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x034e, code lost:
    
        if (r1 == null) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0350, code lost:
    
        if (r8 != 0) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0352, code lost:
    
        r8 = tg4.t(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0357, code lost:
    
        r8.add(new e97(r13.currentAccount, r1, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0362, code lost:
    
        r1 = r17;
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0343, code lost:
    
        r17 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0365, code lost:
    
        r15 = r15 + 1;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x036d, code lost:
    
        if (r0.i() != false) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x036f, code lost:
    
        pl.e3(new sh7(r13, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0378, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x02ee, code lost:
    
        r5.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02ec, code lost:
    
        if (r5 != null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x05a0, code lost:
    
        if (ne2.r0(r7) != false) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x05b9, code lost:
    
        if (ne2.r0(r7) != false) goto L276;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04eb  */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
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
        ArrayList arrayList2;
        LongSparseIntArray longSparseIntArray;
        int i3;
        ArrayList arrayList3;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement3;
        int i4;
        int writeFrame;
        byte b = this.a;
        long j = 0;
        byte b2 = 6;
        byte b3 = 4;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        boolean z2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                kh7 kh7Var = (kh7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = kh7Var.S;
                ConcurrentHashMap concurrentHashMap2 = kh7Var.R;
                boolean z3 = this.b;
                if (!z3) {
                    kh7Var.o(tL_messages_dialogs.dialogs);
                }
                lm6 lm6Var = new lm6();
                lm6 lm6Var2 = new lm6();
                lm6 lm6Var3 = new lm6(tL_messages_dialogs.users.size());
                lm6 lm6Var4 = new lm6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    lm6Var3.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    lm6Var4.k(chat.id, chat);
                }
                ArrayList arrayList4 = new ArrayList();
                int i7 = 0;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message2 = tL_messages_dialogs.messages.get(i7);
                    boolean z4 = z3;
                    LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
                    long j2 = kh7Var.u2;
                    if ((j2 == 0 || j2 != message2.dialog_id) && (peer = message2.peer_id) != null) {
                        arrayList2 = arrayList4;
                        long j3 = peer.channel_id;
                        if (j3 != 0) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) lm6Var4.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) lm6Var4.f(j4);
                                if (chat3 != null) {
                                    if (chat3.migrated_to == null) {
                                        break;
                                    }
                                    longSparseIntArray = longSparseIntArray3;
                                    i3 = i7;
                                    arrayList3 = arrayList2;
                                }
                            }
                        }
                        i7 = i3 + 1;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList4 = arrayList3;
                        z3 = z4;
                    } else {
                        arrayList2 = arrayList4;
                    }
                    i3 = i7;
                    arrayList3 = arrayList2;
                    longSparseIntArray = longSparseIntArray3;
                    e97 e97Var = new e97(kh7Var.currentAccount, message2, lm6Var3, lm6Var4, false, false);
                    arrayList3.add(e97Var);
                    long B0 = e97.B0(e97Var.k);
                    ArrayList arrayList5 = (ArrayList) lm6Var2.f(B0);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList(1);
                    }
                    arrayList5.add(e97Var);
                    lm6Var2.k(B0, arrayList5);
                    i7 = i3 + 1;
                    longSparseIntArray2 = longSparseIntArray;
                    arrayList4 = arrayList3;
                    z3 = z4;
                }
                boolean z5 = z3;
                LongSparseIntArray longSparseIntArray4 = longSparseIntArray2;
                kh7Var.getFileLoader().m(arrayList4);
                while (i < tL_messages_dialogs.dialogs.size()) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    uh3.w(dialog);
                    long j5 = kh7Var.u2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (uh3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) lm6Var4.f(-dialog.id);
                            i = (chat4 != null && ne2.r0(chat4)) ? i + 1 : 0;
                        } else if (uh3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) lm6Var4.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (ne2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) lm6Var2.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            e97 e97Var2 = (e97) arrayList.get(i9);
                            if (e97Var2 != null && (message = e97Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    lm6Var.k(dialog.id, dialog);
                    longSparseIntArray4.put(dialog.id, dialog.unread_count);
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
                pl.e3(new rda((Object) kh7Var, (Object) tL_messages_dialogs, (Object) lm6Var, (Object) lm6Var2, z5, (Object) longSparseIntArray4, (byte) 11));
                return;
            case 1:
                ak7 ak7Var = (ak7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (e21.a) {
                        ef4.b(ak7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    ak7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    ak7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    ak7Var.b.beginTransaction();
                    executeFast = ak7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                } catch (Exception e) {
                    e = e;
                    sQLitePreparedStatement = null;
                } catch (Throwable th) {
                    th = th;
                    sQLitePreparedStatement = null;
                }
                try {
                    SQLitePreparedStatement executeFast2 = ak7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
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
                            ak7Var.b.commitTransaction();
                            if (z2) {
                                ak7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                ak7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                ak7Var.a.b(new zi7(ak7Var, false, false ? 1 : 0));
                            }
                            sQLiteDatabase2 = ak7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = executeFast2;
                            sQLitePreparedStatement = null;
                            z = true;
                            try {
                                ak7Var.p(e, z);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                sQLiteDatabase2 = ak7Var.b;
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
                                sQLiteDatabase = ak7Var.b;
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
                            sQLiteDatabase = ak7Var.b;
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
                    z = true;
                    sQLitePreparedStatement2 = null;
                    ak7Var.p(e, z);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase2 = ak7Var.b;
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
                    sQLiteDatabase = ak7Var.b;
                    if (sQLiteDatabase != null) {
                    }
                    throw th;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                ak7 ak7Var2 = (ak7) obj2;
                lm6 lm6Var5 = (lm6) obj;
                lm6 lm6Var6 = new lm6();
                try {
                    if (z2) {
                        try {
                            ak7Var2.b.beginTransaction();
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement3 = null;
                            ak7Var2.p(e, true);
                            break;
                        } catch (Throwable th6) {
                            th = th6;
                            if (sQLitePreparedStatement4 != null) {
                                sQLitePreparedStatement4.dispose();
                            }
                            throw th;
                        }
                    }
                    sQLitePreparedStatement3 = ak7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                    int i14 = 0;
                    while (i14 < lm6Var5.m()) {
                        try {
                            boolean z6 = z2;
                            long j6 = lm6Var5.j(i14);
                            ArrayList arrayList8 = (ArrayList) lm6Var5.n(i14);
                            if (arrayList8 != null) {
                                lm6Var6.k(j6, ak7Var2.Y(arrayList8, j6));
                                for (int i15 = 0; i15 < arrayList8.size(); i15++) {
                                    sQLitePreparedStatement3.requery();
                                    sQLitePreparedStatement3.bindLong(1, j6);
                                    sQLitePreparedStatement3.bindInteger(2, ((Integer) arrayList8.get(i15)).intValue());
                                    sQLitePreparedStatement3.step();
                                }
                            }
                            i14++;
                            z2 = z6 ? 1 : 0;
                        } catch (Exception e6) {
                            e = e6;
                            ak7Var2.p(e, true);
                        }
                    }
                    boolean z7 = z2;
                    int i16 = 0;
                    while (i16 < lm6Var5.m()) {
                        long j7 = lm6Var5.j(i16);
                        ArrayList arrayList9 = (ArrayList) lm6Var5.n(i16);
                        sw6 mediaDataController = ak7Var2.getMediaDataController();
                        zj7 a = zj7.a(j7, j);
                        mediaDataController.getClass();
                        pl.e3(new ll6(mediaDataController, sQLitePreparedStatement4, a, (byte) 6));
                        String join = TextUtils.join(",", arrayList9);
                        SQLiteDatabase sQLiteDatabase3 = ak7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        ak7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j;
                    }
                    if (z7) {
                        ak7Var2.b.commitTransaction();
                        break;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement4 = 4;
                }
                break;
            case 3:
                fb fbVar = (fb) obj2;
                String str = (String) obj;
                wa waVar = fbVar.x;
                ArrayList arrayList10 = fbVar.y;
                arrayList10.clear();
                s2a.a().getClass();
                ArrayList arrayList11 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList11.add(jSONArray.getString(i17));
                    }
                } catch (Exception e7) {
                    ef4.g(e7, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList11.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e8) {
                        ef4.g(e8, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i19 = 0; i19 < jSONArray3.length(); i19++) {
                                String string = jSONArray3.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList11.add(string);
                                }
                            }
                        } catch (Exception e9) {
                            ef4.g(e9, false);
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
                qd qdVar = (qd) obj2;
                View view = (View) obj;
                if (view instanceof iub) {
                    iub iubVar = (iub) view;
                    if (iubVar.a) {
                        iubVar.a = false;
                        iubVar.invalidate();
                    }
                }
                if (z2) {
                    qdVar.dismiss();
                    return;
                }
                return;
            case 5:
                int i20 = AnimatedPhoneNumberEditText.c2;
                ((AnimatedPhoneNumberEditText) obj2).C((String) obj, z2);
                return;
            case 6:
                a();
                return;
            case 7:
                ((CameraController) obj2).lambda$initCamera$4(z2, (Runnable) obj);
                return;
            case 8:
                ((bw1) obj2).fb(z2 ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((bw1) obj2).ad((e97) obj, z2);
                return;
            case 10:
                b();
                return;
            case 11:
                ((w22) obj2).e0((EditTextBoldCursor) obj, z2, 10);
                return;
            case 12:
                ((yjc) obj2).a((Bitmap) obj, Boolean.valueOf(z2));
                return;
            case 13:
                gb2 gb2Var = (gb2) obj2;
                ib2 ib2Var = gb2Var.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ib2Var.o2, ib2Var.getContext());
                String M0 = ag6.M0(2131743268, null);
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.S = M0;
                qdVar2.U = ag6.M0(2131743269, null);
                alertDialog$Builder.j(ag6.M0(2131747505, null), new jh(gb2Var, (TLRPC.TL_username) obj, z2, b2));
                alertDialog$Builder.o();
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
            case 28:
                q();
                return;
            default:
                hw3 hw3Var = (hw3) obj2;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                MediaController mediaController = (MediaController) hw3Var.b;
                while (byteBuffer.hasRemaining()) {
                    int remaining = byteBuffer.remaining();
                    ByteBuffer byteBuffer2 = mediaController.z1;
                    if (remaining > byteBuffer2.remaining()) {
                        i4 = byteBuffer.limit();
                        byteBuffer.limit(byteBuffer.position() + byteBuffer2.remaining());
                    } else {
                        i4 = -1;
                    }
                    byteBuffer2.put(byteBuffer);
                    if (byteBuffer2.position() == byteBuffer2.limit() || z2) {
                        writeFrame = mediaController.writeFrame(byteBuffer2, !z2 ? byteBuffer2.limit() : byteBuffer.position());
                        if (writeFrame != 0) {
                            byteBuffer2.rewind();
                            mediaController.l1 += (byteBuffer2.limit() / 2) / (mediaController.B1 / 1000);
                            mediaController.m1++;
                        } else {
                            ef4.d("writing frame failed");
                        }
                    }
                    if (i4 != -1) {
                        byteBuffer.limit(i4);
                    }
                }
                mediaController.N1.b(new kq6(hw3Var, byteBuffer, b3));
                return;
        }
    }

    public /* synthetic */ re7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ re7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
