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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bg7(kw1 kw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = kw1Var;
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
        a61 a61Var = (a61) this.c;
        ml7 ml7Var = (ml7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = ml7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    ml7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    ml7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
            sQLiteCursor.dispose();
            bm.f3(new vg7((Object) a61Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    private final void b() {
        int i;
        uv1 uv1Var = (uv1) this.c;
        TLObject tLObject = (TLObject) this.d;
        kw1 kw1Var = uv1Var.a;
        kw1Var.yc.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (!z) {
            m41.b0(kw1Var).Q(R.raw.error, 36, kh6.M0(z2 ? 2131754428 : 2131754378, null)).k(true);
            return;
        }
        i = ((e) kw1Var).currentAccount;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
        dy6.d0(i).M1(tL_messages_stickerSet, false);
        if (kw1Var.getParentActivity() == null || kw1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        tL_inputStickerSetID.id = stickerSet.id;
        if (!z2) {
            fdb fdbVar = new fdb(kw1Var.getParentActivity(), kw1Var, tL_inputStickerSetID, null, kw1Var.a0, kw1Var.Da);
            boolean X7 = kw1Var.X7();
            fdbVar.g0 = X7;
            fdbVar.h = X7;
            kw1Var.showDialog(fdbVar);
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(tL_inputStickerSetID);
        y04 y04Var = new y04(kw1Var, kw1Var.getParentActivity(), kw1Var.Da, arrayList);
        boolean X72 = kw1Var.X7();
        y04Var.g0 = X72;
        y04Var.h = X72;
        kw1Var.showDialog(y04Var);
    }

    private final void c() {
        ic2 ic2Var = (ic2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        mc2 mc2Var = ic2Var.y.d;
        mc2Var.P = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        mc2Var.Q = true;
        mc2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new hc2(ic2Var, (byte) 1), new dc2(ic2Var, chat, (byte) 4));
    }

    private final void d() {
        ((jp2) this.c).T0((glc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        sl3 sl3Var = (sl3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        bm3 bm3Var = sl3Var.b;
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
                bm3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        l31 l31Var = new l31(bm3Var.getParentActivity(), null);
        l31Var.b.setText(z ? kh6.G(i2, "NotificationsMutedHintChats", new Object[0]) : kh6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            l31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            l31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        e41.g(bm3Var, l31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        ml7 ml7Var = (ml7) this.c;
        glc glcVar = (glc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = ml7Var.b;
            } catch (Exception e) {
                mf4.g(e, true);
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
                        kt3 kt3Var = new kt3(byteBufferValue);
                        kt3Var.a = longValue;
                        arrayList.add(kt3Var);
                    } catch (Exception e2) {
                        mf4.g(e2, true);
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
            bm.f3(new it3(glcVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        hf4 hf4Var = (hf4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        yg4 yg4Var = !z ? (yg4) hf4Var.h.get(str) : (yg4) hf4Var.n.get(str);
        hf4Var.y.remove(str);
        if (yg4Var != null) {
            hf4Var.n.remove(str);
            hf4Var.e.remove(yg4Var);
            hf4Var.f.remove(yg4Var);
            if (yg4Var.m != 3) {
                yg4Var.m = (byte) 2;
                Utilities.d.b(new ug4(yg4Var, (byte) 1));
                String str2 = yg4Var.l;
                if (str2 == null) {
                    Set set = b80.a;
                } else {
                    b80.a.remove(str2);
                }
                yg4Var.o.a();
                yg4Var.b();
            }
        }
    }

    private final void h() {
        ((vh4) this.c).c0((wq4) this.d, !this.b);
    }

    private final void i() {
        ((zq4) this.c).U0((wq4) this.d, !this.b);
    }

    private final void j() {
        lx4 lx4Var = (lx4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = lx4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            lx4Var.h = messages_botresults.next_offset;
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
            lx4Var.d = false;
            lx4Var.F(false);
            lx4Var.f();
        }
    }

    private final void k() {
        c95 c95Var = (c95) this.c;
        q12 q12Var = (q12) this.d;
        boolean z = this.b;
        if (c95Var.b) {
            return;
        }
        try {
            if (q12Var.b != ((x85) q12Var.c).l()) {
                c95Var.c("STORAGE_CANCELED");
                return;
            }
            mxe.b = c95Var;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.t().P()) {
                c95Var.c("AUTH_UNAVAILABLE");
                return;
            }
            c95Var.e = launchActivity;
            try {
                if (z) {
                    c95Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    c95Var.d();
                } else {
                    c95Var.b();
                }
            } catch (Exception e) {
                mf4.g(e, true);
                c95Var.a();
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
            c95Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        yf5 yf5Var = (yf5) this.c;
        yf5 yf5Var2 = (yf5) this.d;
        if (this.b) {
            yf5Var.y.removeView(yf5Var2);
        }
        yf5Var2.setVisibility(8);
        yf5Var.A0 = null;
    }

    private final void m() {
        vs5 vs5Var = (vs5) this.c;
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
                    HashMap hashMap = vs5Var.l;
                    SparseArray sparseArray = vs5Var.m;
                    String str = (String) sparseArray.get(A);
                    if (str != null) {
                        ts5 ts5Var = (ts5) hashMap.get(str);
                        if (ts5Var != null) {
                            ArrayList arrayList = ts5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                ts5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(A);
                    }
                }
                js5 js5Var = (js5) vs5Var.k.get(A);
                if (js5Var != null) {
                    js5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        de deVar = (de) this.d;
        languageSelectActivity.getClass();
        deVar.dismiss();
        if (this.b) {
            return;
        }
        bm.g3(new b56(languageSelectActivity, (byte) 2), 10L);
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
        ui0 ui0Var = (ui0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        xi0 e = xi0.e();
        String str2 = e.a;
        ui0 ui0Var2 = (str2 == null || (i = e.b) == 0) ? null : new ui0(str2, i, e.c);
        if (ui0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (xi0.e().j) {
                return;
            }
            if (this.b || ui0Var == null || (bna.Q(ui0Var2.b, ui0Var.b) && ui0Var2.a > ui0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new zic(launchActivity, ui0Var2).show();
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
            }
        }
    }

    private final void q() {
        as6 as6Var = (as6) this.c;
        as6Var.getMessagesController().O1().r0(as6Var.e, (ArrayList) this.d, this.b, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x02df, code lost:
    
        if (r13 != null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02f1, code lost:
    
        r0 = new wn6();
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02fb, code lost:
    
        if (r15 >= r1.m()) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02fd, code lost:
    
        r2 = r1.j(r15);
        r4 = (java.util.ArrayList) r1.n(r15);
        r5 = r4.size();
        r9 = r6;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x030d, code lost:
    
        if (r7 >= r5) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x030f, code lost:
    
        r10 = r4.get(r7);
        r7 = r7 + 1;
        r10 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r10;
        r11 = r10.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0319, code lost:
    
        if (r11 == 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x031b, code lost:
    
        r13 = r12.o0;
        r14 = r10.id;
        r13 = (wn6) r13.a;
        r6 = (android.util.SparseIntArray) r13.f(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x032b, code lost:
    
        if (r6 == null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x032d, code lost:
    
        r17 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0334, code lost:
    
        if (r6.get(r11, -1) != r14) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0336, code lost:
    
        r6.delete(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x033d, code lost:
    
        if (r6.size() != 0) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x033f, code lost:
    
        r13.l(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0345, code lost:
    
        r1 = r10.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0347, code lost:
    
        if (r1 == 0) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0349, code lost:
    
        r1 = r12.c0(r2, r1);
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x034e, code lost:
    
        if (r1 == null) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0350, code lost:
    
        if (r9 != 0) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0352, code lost:
    
        r9 = bh4.s(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0357, code lost:
    
        r9.add(new pa7(r12.currentAccount, r1, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0362, code lost:
    
        r1 = r17;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0343, code lost:
    
        r17 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0365, code lost:
    
        r15 = r15 + 1;
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x036d, code lost:
    
        if (r0.i() != false) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x036f, code lost:
    
        bm.f3(new fj7(r12, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0378, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x02ee, code lost:
    
        r13.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02ec, code lost:
    
        if (r13 != null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x05a1, code lost:
    
        if (we2.r0(r7) != false) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x05ba, code lost:
    
        if (we2.r0(r7) != false) goto L276;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x02d5: MOVE (r6 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:726), block:B:202:0x02d5 */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04ec  */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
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
        SQLitePreparedStatement sQLitePreparedStatement4;
        int i4;
        int writeFrame;
        byte b = this.a;
        long j = 0;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        boolean z2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                xi7 xi7Var = (xi7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = xi7Var.S;
                ConcurrentHashMap concurrentHashMap2 = xi7Var.R;
                boolean z3 = this.b;
                if (!z3) {
                    xi7Var.o(tL_messages_dialogs.dialogs);
                }
                wn6 wn6Var = new wn6();
                wn6 wn6Var2 = new wn6();
                wn6 wn6Var3 = new wn6(tL_messages_dialogs.users.size());
                wn6 wn6Var4 = new wn6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    wn6Var3.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    wn6Var4.k(chat.id, chat);
                }
                ArrayList arrayList4 = new ArrayList();
                int i7 = 0;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message2 = tL_messages_dialogs.messages.get(i7);
                    boolean z4 = z3;
                    LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
                    long j2 = xi7Var.u2;
                    if ((j2 == 0 || j2 != message2.dialog_id) && (peer = message2.peer_id) != null) {
                        arrayList2 = arrayList4;
                        long j3 = peer.channel_id;
                        if (j3 != 0) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) wn6Var4.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) wn6Var4.f(j4);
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
                    pa7 pa7Var = new pa7(xi7Var.currentAccount, message2, wn6Var3, wn6Var4, false, false);
                    arrayList3.add(pa7Var);
                    long B0 = pa7.B0(pa7Var.k);
                    ArrayList arrayList5 = (ArrayList) wn6Var2.f(B0);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList(1);
                    }
                    arrayList5.add(pa7Var);
                    wn6Var2.k(B0, arrayList5);
                    i7 = i3 + 1;
                    longSparseIntArray2 = longSparseIntArray;
                    arrayList4 = arrayList3;
                    z3 = z4;
                }
                boolean z5 = z3;
                LongSparseIntArray longSparseIntArray4 = longSparseIntArray2;
                xi7Var.getFileLoader().m(arrayList4);
                while (i < tL_messages_dialogs.dialogs.size()) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    gi3.w(dialog);
                    long j5 = xi7Var.u2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (gi3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) wn6Var4.f(-dialog.id);
                            i = (chat4 != null && we2.r0(chat4)) ? i + 1 : 0;
                        } else if (gi3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) wn6Var4.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (we2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) wn6Var2.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            pa7 pa7Var2 = (pa7) arrayList.get(i9);
                            if (pa7Var2 != null && (message = pa7Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    wn6Var.k(dialog.id, dialog);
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
                bm.f3(new xea((Object) xi7Var, (Object) tL_messages_dialogs, (Object) wn6Var, (Object) wn6Var2, z5, (Object) longSparseIntArray4, (byte) 11));
                return;
            case 1:
                ml7 ml7Var = (ml7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (o21.a) {
                        mf4.b(ml7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    ml7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    ml7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    ml7Var.b.beginTransaction();
                    executeFast = ml7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                } catch (Exception e) {
                    e = e;
                    sQLitePreparedStatement = null;
                } catch (Throwable th) {
                    th = th;
                    sQLitePreparedStatement = null;
                }
                try {
                    SQLitePreparedStatement executeFast2 = ml7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                    try {
                        Iterator it = hashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            px2 px2Var = (px2) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList6 = px2Var.e;
                            ArrayList arrayList7 = px2Var.g;
                            if (!arrayList6.isEmpty() && !arrayList7.isEmpty()) {
                                executeFast.requery();
                                executeFast.bindString(1, px2Var.b);
                                executeFast.bindInteger(2, px2Var.a);
                                executeFast.bindString(3, px2Var.i);
                                executeFast.bindString(4, px2Var.j);
                                executeFast.bindInteger(5, px2Var.l);
                                executeFast.step();
                                for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, px2Var.b);
                                    executeFast2.bindString(2, (String) arrayList6.get(i13));
                                    executeFast2.bindString(3, (String) arrayList7.get(i13));
                                    executeFast2.bindInteger(4, ((Integer) px2Var.h.get(i13)).intValue());
                                    executeFast2.step();
                                }
                            }
                        }
                        executeFast.dispose();
                        try {
                            executeFast2.dispose();
                            ml7Var.b.commitTransaction();
                            if (z2) {
                                ml7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                ml7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                ml7Var.a.b(new lk7(ml7Var, false, false ? 1 : 0));
                            }
                            sQLiteDatabase2 = ml7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = executeFast2;
                            sQLitePreparedStatement = null;
                            z = true;
                            try {
                                ml7Var.p(e, z);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                sQLiteDatabase2 = ml7Var.b;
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
                                sQLiteDatabase = ml7Var.b;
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
                            sQLiteDatabase = ml7Var.b;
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
                    ml7Var.p(e, z);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase2 = ml7Var.b;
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
                    sQLiteDatabase = ml7Var.b;
                    if (sQLiteDatabase != null) {
                    }
                    throw th;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                ml7 ml7Var2 = (ml7) obj2;
                wn6 wn6Var5 = (wn6) obj;
                wn6 wn6Var6 = new wn6();
                try {
                    if (z2) {
                        try {
                            ml7Var2.b.beginTransaction();
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement4 = null;
                            ml7Var2.p(e, true);
                            break;
                        } catch (Throwable th6) {
                            th = th6;
                            if (sQLitePreparedStatement5 != null) {
                                sQLitePreparedStatement5.dispose();
                            }
                            throw th;
                        }
                    }
                    sQLitePreparedStatement4 = ml7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                    int i14 = 0;
                    while (i14 < wn6Var5.m()) {
                        try {
                            boolean z6 = z2;
                            long j6 = wn6Var5.j(i14);
                            ArrayList arrayList8 = (ArrayList) wn6Var5.n(i14);
                            if (arrayList8 != null) {
                                wn6Var6.k(j6, ml7Var2.Y(arrayList8, j6));
                                for (int i15 = 0; i15 < arrayList8.size(); i15++) {
                                    sQLitePreparedStatement4.requery();
                                    sQLitePreparedStatement4.bindLong(1, j6);
                                    sQLitePreparedStatement4.bindInteger(2, ((Integer) arrayList8.get(i15)).intValue());
                                    sQLitePreparedStatement4.step();
                                }
                            }
                            i14++;
                            z2 = z6 ? 1 : 0;
                        } catch (Exception e6) {
                            e = e6;
                            ml7Var2.p(e, true);
                        }
                    }
                    boolean z7 = z2;
                    int i16 = 0;
                    while (i16 < wn6Var5.m()) {
                        long j7 = wn6Var5.j(i16);
                        ArrayList arrayList9 = (ArrayList) wn6Var5.n(i16);
                        dy6 mediaDataController = ml7Var2.getMediaDataController();
                        ll7 a = ll7.a(j7, j);
                        mediaDataController.getClass();
                        long j8 = j;
                        bm.f3(new fn6((Object) mediaDataController, (Object) sQLitePreparedStatement5, (Object) a, (byte) 5));
                        String join = TextUtils.join(",", arrayList9);
                        SQLiteDatabase sQLiteDatabase3 = ml7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        ml7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    }
                    if (z7) {
                        ml7Var2.b.commitTransaction();
                        break;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement5 = sQLitePreparedStatement3;
                }
                break;
            case 3:
                ib ibVar = (ib) obj2;
                String str = (String) obj;
                za zaVar = ibVar.x;
                ArrayList arrayList10 = ibVar.y;
                arrayList10.clear();
                z3a.a().getClass();
                ArrayList arrayList11 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList11.add(jSONArray.getString(i17));
                    }
                } catch (Exception e7) {
                    mf4.g(e7, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList11.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e8) {
                        mf4.g(e8, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i19 = 0; i19 < jSONArray3.length(); i19++) {
                                String string = jSONArray3.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList11.add(string);
                                }
                            }
                        } catch (Exception e9) {
                            mf4.g(e9, false);
                        }
                    }
                }
                arrayList10.addAll(arrayList11);
                zaVar.h3.O(true);
                if (z2 != (!arrayList10.isEmpty())) {
                    zaVar.g3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                de deVar = (de) obj2;
                View view = (View) obj;
                if (view instanceof lvb) {
                    lvb lvbVar = (lvb) view;
                    if (lvbVar.a) {
                        lvbVar.a = false;
                        lvbVar.invalidate();
                    }
                }
                if (z2) {
                    deVar.dismiss();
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
                ((kw1) obj2).fb(z2 ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((kw1) obj2).bd((pa7) obj, z2);
                return;
            case 10:
                b();
                return;
            case 11:
                ((f32) obj2).e0((EditTextBoldCursor) obj, z2, 10);
                return;
            case 12:
                ((zkc) obj2).a((Bitmap) obj, Boolean.valueOf(z2));
                return;
            case 13:
                qb2 qb2Var = (qb2) obj2;
                sb2 sb2Var = qb2Var.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sb2Var.o2, sb2Var.getContext());
                String M0 = kh6.M0(2131743260, null);
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M0;
                deVar2.U = kh6.M0(2131743261, null);
                alertDialog$Builder.j(kh6.M0(2131747497, null), new vh((Object) qb2Var, obj, z2, (byte) 6));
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
                qw3 qw3Var = (qw3) obj2;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                MediaController mediaController = (MediaController) qw3Var.b;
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
                            mf4.d("writing frame failed");
                        }
                    }
                    if (i4 != -1) {
                        byteBuffer.limit(i4);
                    }
                }
                mediaController.N1.b(new qn6((Object) qw3Var, (Object) byteBuffer, (byte) 7));
                return;
        }
    }

    public /* synthetic */ bg7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ bg7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
