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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pf7(hw1 hw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = hw1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        ce ceVar = (ce) this.c;
        View view = (View) this.d;
        if (view instanceof hvb) {
            hvb hvbVar = (hvb) view;
            if (hvbVar.a) {
                hvbVar.a = false;
                hvbVar.invalidate();
            }
        }
        if (this.b) {
            ceVar.dismiss();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b2, code lost:
    
        if (r1 == null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        a61 a61Var = (a61) this.c;
        zk7 zk7Var = (zk7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = zk7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    zk7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    zk7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            sQLiteCursor.dispose();
            am.f3(new ig7((Object) a61Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    private final void c() {
        ((CameraController) this.c).lambda$initCamera$4(this.b, (Runnable) this.d);
    }

    private final void d() {
        ((hw1) this.c).gb(this.b ? 1 : 0, (ArrayList) this.d, false, false);
    }

    private final void e() {
        ((hw1) this.c).cd((ca7) this.d, this.b);
    }

    private final void f() {
        int i;
        rv1 rv1Var = (rv1) this.c;
        TLObject tLObject = (TLObject) this.d;
        hw1 hw1Var = rv1Var.a;
        hw1Var.Cc.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (!z) {
            m41.b0(hw1Var).Q(R.raw.error, 36, jh6.M0(z2 ? 2131754428 : 2131754378, null)).k(true);
            return;
        }
        i = ((e) hw1Var).currentAccount;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
        rx6.d0(i).M1(tL_messages_stickerSet, false);
        if (hw1Var.getParentActivity() == null || hw1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        tL_inputStickerSetID.id = stickerSet.id;
        if (!z2) {
            adb adbVar = new adb(hw1Var.getParentActivity(), hw1Var, tL_inputStickerSetID, null, hw1Var.a0, hw1Var.Ha);
            boolean Y7 = hw1Var.Y7();
            adbVar.g0 = Y7;
            adbVar.h = Y7;
            hw1Var.showDialog(adbVar);
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(tL_inputStickerSetID);
        w04 w04Var = new w04(hw1Var, hw1Var.getParentActivity(), hw1Var.Ha, arrayList);
        boolean Y72 = hw1Var.Y7();
        w04Var.g0 = Y72;
        w04Var.h = Y72;
        hw1Var.showDialog(w04Var);
    }

    private final void g() {
        ((b32) this.c).e0((EditTextBoldCursor) this.d, this.b, 10);
    }

    private final void h() {
        ((qkc) this.c).a((Bitmap) this.d, Boolean.valueOf(this.b));
    }

    private final void i() {
        ob2 ob2Var = (ob2) this.c;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
        qb2 qb2Var = ob2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qb2Var.o2, qb2Var.getContext());
        String M0 = jh6.M0(2131743246, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131743247, null);
        alertDialog$Builder.j(jh6.M0(2131747489, null), new uh((Object) ob2Var, (Object) tL_username, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void j() {
        gc2 gc2Var = (gc2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        kc2 kc2Var = gc2Var.y.d;
        kc2Var.P = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        kc2Var.Q = true;
        kc2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new fc2(gc2Var, (byte) 1), new bc2(gc2Var, chat, (byte) 4));
    }

    private final void k() {
        ((jp2) this.c).T0((xkc) this.d, this.b, false);
    }

    private final void l() {
        boolean z;
        rl3 rl3Var = (rl3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        am3 am3Var = rl3Var.b;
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
                am3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        l31 l31Var = new l31(am3Var.getParentActivity(), null);
        l31Var.b.setText(z ? jh6.G(i2, "NotificationsMutedHintChats", new Object[0]) : jh6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            l31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            l31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        e41.g(am3Var, l31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m() {
        SQLiteDatabase sQLiteDatabase;
        zk7 zk7Var = (zk7) this.c;
        xkc xkcVar = (xkc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = zk7Var.b;
            } catch (Exception e) {
                lf4.g(e, true);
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
                        it3 it3Var = new it3(byteBufferValue);
                        it3Var.a = longValue;
                        arrayList.add(it3Var);
                    } catch (Exception e2) {
                        lf4.g(e2, true);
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
            am.f3(new gt3(xkcVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void n() {
        gf4 gf4Var = (gf4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        xg4 xg4Var = !z ? (xg4) gf4Var.h.get(str) : (xg4) gf4Var.n.get(str);
        gf4Var.y.remove(str);
        if (xg4Var != null) {
            gf4Var.n.remove(str);
            gf4Var.e.remove(xg4Var);
            gf4Var.f.remove(xg4Var);
            if (xg4Var.m != 3) {
                xg4Var.m = (byte) 2;
                Utilities.d.b(new tg4(xg4Var, (byte) 1));
                String str2 = xg4Var.l;
                if (str2 == null) {
                    Set set = b80.a;
                } else {
                    b80.a.remove(str2);
                }
                xg4Var.o.a();
                xg4Var.b();
            }
        }
    }

    private final void o() {
        ((uh4) this.c).d0((uq4) this.d, !this.b);
    }

    private final void p() {
        ((xq4) this.c).U0((uq4) this.d, !this.b);
    }

    private final void q() {
        jx4 jx4Var = (jx4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = jx4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            jx4Var.h = messages_botresults.next_offset;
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
            jx4Var.d = false;
            jx4Var.F(false);
            jx4Var.f();
        }
    }

    private final void r() {
        b95 b95Var = (b95) this.c;
        m12 m12Var = (m12) this.d;
        boolean z = this.b;
        if (b95Var.b) {
            return;
        }
        try {
            if (m12Var.b != ((w85) m12Var.c).l()) {
                b95Var.c("STORAGE_CANCELED");
                return;
            }
            exe.b = b95Var;
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.s().P()) {
                b95Var.c("AUTH_UNAVAILABLE");
                return;
            }
            b95Var.e = launchActivity;
            try {
                if (z) {
                    b95Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    b95Var.d();
                } else {
                    b95Var.b();
                }
            } catch (Exception e) {
                lf4.g(e, true);
                b95Var.a();
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
            b95Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void s() {
        yf5 yf5Var = (yf5) this.c;
        yf5 yf5Var2 = (yf5) this.d;
        if (this.b) {
            yf5Var.y.removeView(yf5Var2);
        }
        yf5Var2.setVisibility(8);
        yf5Var.A0 = null;
    }

    private final void t() {
        us5 us5Var = (us5) this.c;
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
                    HashMap hashMap = us5Var.l;
                    SparseArray sparseArray = us5Var.m;
                    String str = (String) sparseArray.get(A);
                    if (str != null) {
                        ss5 ss5Var = (ss5) hashMap.get(str);
                        if (ss5Var != null) {
                            ArrayList arrayList = ss5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                ss5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(A);
                    }
                }
                is5 is5Var = (is5) us5Var.k.get(A);
                if (is5Var != null) {
                    is5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void u() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        ce ceVar = (ce) this.d;
        languageSelectActivity.getClass();
        ceVar.dismiss();
        if (this.b) {
            return;
        }
        am.g3(new y46(languageSelectActivity, (byte) 2), 10L);
    }

    private final void v() {
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        vi0 vi0Var = (vi0) this.d;
        String str = LaunchActivity.D1;
        ((ApplicationLoaderImpl) a.a).getClass();
        yi0 e = yi0.e();
        String str2 = e.a;
        vi0 vi0Var2 = (str2 == null || (i = e.b) == 0) ? null : new vi0(str2, i, e.c);
        if (vi0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (yi0.e().j) {
                return;
            }
            if (this.b || vi0Var == null || (uma.Q(vi0Var2.b, vi0Var.b) && vi0Var2.a > vi0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new pic(launchActivity, vi0Var2).show();
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
            }
        }
    }

    private final void w() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        e eVar = (e) this.d;
        String str = LaunchActivity.D1;
        launchActivity.u0(eVar, this.b, false);
    }

    private final void x() {
        zr6 zr6Var = (zr6) this.c;
        zr6Var.getMessagesController().O1().r0(zr6Var.e, (ArrayList) this.d, this.b, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x029a, code lost:
    
        if (r11 != null) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x029c, code lost:
    
        r11.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x029f, code lost:
    
        r0 = new vn6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02a9, code lost:
    
        if (r2 >= r1.m()) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02ab, code lost:
    
        r5 = r1.j(r2);
        r3 = (java.util.ArrayList) r1.n(r2);
        r8 = r3.size();
        r11 = r4;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02bb, code lost:
    
        if (r9 >= r8) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02bd, code lost:
    
        r12 = r3.get(r9);
        r9 = r9 + 1;
        r12 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02c7, code lost:
    
        if (r13 == 0) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02c9, code lost:
    
        r14 = r10.o0;
        r15 = r12.id;
        r14 = (vn6) r14.b;
        r4 = (android.util.SparseIntArray) r14.f(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02d9, code lost:
    
        if (r4 == null) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02e0, code lost:
    
        if (r4.get(r13, -1) != r15) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02e2, code lost:
    
        r4.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02e9, code lost:
    
        if (r4.size() != 0) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02eb, code lost:
    
        r14.l(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02ee, code lost:
    
        r4 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02f0, code lost:
    
        if (r4 == 0) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02f2, code lost:
    
        r4 = r10.c0(r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02f7, code lost:
    
        if (r4 == null) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02f9, code lost:
    
        if (r11 != null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02fb, code lost:
    
        r11 = ah4.s(r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0300, code lost:
    
        r11.add(new ca7(r10.currentAccount, r4, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x030c, code lost:
    
        r2 = r2 + 1;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0314, code lost:
    
        if (r0.i() != false) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0316, code lost:
    
        am.f3(new ti7(r10, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x031f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0289, code lost:
    
        if (r11 != null) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0523, code lost:
    
        if (r13 != r10.dialog_id) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0540, code lost:
    
        if (ve2.r0(r7) != false) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0559, code lost:
    
        if (ve2.r0(r7) != false) goto L281;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x027b: MOVE (r5 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:636), block:B:208:0x027b */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0485  */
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
        ArrayList arrayList4;
        SQLitePreparedStatement sQLitePreparedStatement5;
        SQLiteCursor queryFinalized;
        TLRPC.Message message2;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        long j = 0;
        boolean z2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                li7 li7Var = (li7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = li7Var.S;
                ConcurrentHashMap concurrentHashMap2 = li7Var.R;
                boolean z3 = this.b;
                if (!z3) {
                    li7Var.o(tL_messages_dialogs.dialogs);
                }
                vn6 vn6Var = new vn6();
                vn6 vn6Var2 = new vn6();
                vn6 vn6Var3 = new vn6(tL_messages_dialogs.users.size());
                vn6 vn6Var4 = new vn6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i4 = 0; i4 < tL_messages_dialogs.users.size(); i4++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i4);
                    vn6Var3.k(user.id, user);
                }
                for (int i5 = 0; i5 < tL_messages_dialogs.chats.size(); i5++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i5);
                    vn6Var4.k(chat.id, chat);
                }
                ArrayList arrayList5 = new ArrayList();
                int i6 = 0;
                while (i6 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message3 = tL_messages_dialogs.messages.get(i6);
                    long j2 = li7Var.u2;
                    if (j2 != 0) {
                        z = z3;
                        arrayList2 = arrayList5;
                        break;
                    } else {
                        z = z3;
                        arrayList2 = arrayList5;
                    }
                    TLRPC.Peer peer = message3.peer_id;
                    if (peer != null) {
                        long j3 = peer.channel_id;
                        if (j3 != 0) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) vn6Var4.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) vn6Var4.f(j4);
                                if (chat3 != null) {
                                    if (chat3.migrated_to == null) {
                                        break;
                                    }
                                    arrayList3 = arrayList2;
                                    i3 = i6;
                                }
                            }
                        }
                        i6 = i3 + 1;
                        arrayList5 = arrayList3;
                        z3 = z;
                    }
                    i3 = i6;
                    arrayList3 = arrayList2;
                    ca7 ca7Var = new ca7(li7Var.currentAccount, message3, vn6Var3, vn6Var4, false, false);
                    arrayList3.add(ca7Var);
                    long B0 = ca7.B0(ca7Var.k);
                    ArrayList arrayList6 = (ArrayList) vn6Var2.f(B0);
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList(1);
                    }
                    arrayList6.add(ca7Var);
                    vn6Var2.k(B0, arrayList6);
                    i6 = i3 + 1;
                    arrayList5 = arrayList3;
                    z3 = z;
                }
                boolean z4 = z3;
                li7Var.getFileLoader().m(arrayList5);
                for (0; i < tL_messages_dialogs.dialogs.size(); i + 1) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    fi3.w(dialog);
                    long j5 = li7Var.u2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (fi3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) vn6Var4.f(-dialog.id);
                            i = (chat4 != null && ve2.r0(chat4)) ? i + 1 : 0;
                        } else if (fi3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) vn6Var4.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (ve2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) vn6Var2.f(dialog.id)) != null) {
                        int i7 = Integer.MIN_VALUE;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ca7 ca7Var2 = (ca7) arrayList.get(i8);
                            if (ca7Var2 != null && (message = ca7Var2.k) != null && (i2 = message.date) > i7) {
                                i7 = i2;
                            }
                        }
                        if (i7 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i7;
                        }
                    }
                    vn6Var.k(dialog.id, dialog);
                    longSparseIntArray.put(dialog.id, dialog.unread_count);
                    Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                    if (num == null) {
                        num = 0;
                    }
                    int i9 = dialog.read_inbox_max_id;
                    int i10 = dialog.top_message;
                    if (i9 > i10) {
                        dialog.read_inbox_max_id = i10;
                    }
                    int intValue = num.intValue();
                    int i11 = dialog.top_message;
                    if (intValue > i11) {
                        num = Integer.valueOf(i11);
                    }
                    concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num.intValue(), dialog.read_inbox_max_id)));
                    Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                    if (num2 == null) {
                        num2 = 0;
                    }
                    concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num2.intValue(), dialog.read_outbox_max_id)));
                }
                am.f3(new pea((Object) li7Var, (Object) tL_messages_dialogs, (Object) vn6Var, (Object) vn6Var2, z4, (Object) longSparseIntArray, (byte) 11));
                return;
            case 1:
                zk7 zk7Var = (zk7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (o21.a) {
                        lf4.b(zk7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    zk7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    zk7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    zk7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = zk7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement = zk7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                        try {
                            Iterator it = hashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                mx2 mx2Var = (mx2) ((Map.Entry) it.next()).getValue();
                                ArrayList arrayList7 = mx2Var.e;
                                ArrayList arrayList8 = mx2Var.g;
                                if (!arrayList7.isEmpty() && !arrayList8.isEmpty()) {
                                    executeFast.requery();
                                    executeFast.bindString(1, mx2Var.b);
                                    executeFast.bindInteger(2, mx2Var.a);
                                    executeFast.bindString(3, mx2Var.i);
                                    executeFast.bindString(4, mx2Var.j);
                                    executeFast.bindInteger(5, mx2Var.l);
                                    executeFast.step();
                                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindString(1, mx2Var.b);
                                        sQLitePreparedStatement.bindString(2, (String) arrayList7.get(i12));
                                        sQLitePreparedStatement.bindString(3, (String) arrayList8.get(i12));
                                        sQLitePreparedStatement.bindInteger(4, ((Integer) mx2Var.h.get(i12)).intValue());
                                        sQLitePreparedStatement.step();
                                    }
                                }
                            }
                            executeFast.dispose();
                            try {
                                sQLitePreparedStatement.dispose();
                                zk7Var.b.commitTransaction();
                                if (z2) {
                                    zk7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                    zk7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                    zk7Var.a.b(new yj7(zk7Var, false, null == true ? 1 : 0));
                                }
                                sQLiteDatabase2 = zk7Var.b;
                                if (sQLiteDatabase2 == null) {
                                    return;
                                }
                            } catch (Exception e) {
                                e = e;
                                sQLitePreparedStatement2 = null;
                                try {
                                    zk7Var.p(e, true);
                                    if (sQLitePreparedStatement2 != null) {
                                        sQLitePreparedStatement2.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    sQLiteDatabase2 = zk7Var.b;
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
                                    sQLiteDatabase = zk7Var.b;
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
                                sQLiteDatabase = zk7Var.b;
                                if (sQLiteDatabase != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = executeFast;
                            zk7Var.p(e, true);
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase2 = zk7Var.b;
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
                            sQLiteDatabase = zk7Var.b;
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
                zk7 zk7Var2 = (zk7) obj2;
                vn6 vn6Var5 = (vn6) obj;
                vn6 vn6Var6 = new vn6();
                try {
                    if (z2) {
                        try {
                            zk7Var2.b.beginTransaction();
                        } catch (Exception e5) {
                            e = e5;
                            arrayList4 = null;
                            sQLitePreparedStatement5 = null;
                            zk7Var2.p(e, true);
                            break;
                        } catch (Throwable th6) {
                            th = th6;
                            sQLitePreparedStatement4 = null;
                            if (sQLitePreparedStatement4 != null) {
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement4 = sQLitePreparedStatement3;
                }
                try {
                    sQLitePreparedStatement5 = zk7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                    for (int i13 = 0; i13 < vn6Var5.m(); i13++) {
                        try {
                            long j6 = vn6Var5.j(i13);
                            ArrayList arrayList9 = (ArrayList) vn6Var5.n(i13);
                            if (arrayList9 != null) {
                                vn6Var6.k(j6, zk7Var2.Y(arrayList9, j6));
                                for (int i14 = 0; i14 < arrayList9.size(); i14++) {
                                    sQLitePreparedStatement5.requery();
                                    sQLitePreparedStatement5.bindLong(1, j6);
                                    sQLitePreparedStatement5.bindInteger(2, ((Integer) arrayList9.get(i14)).intValue());
                                    sQLitePreparedStatement5.step();
                                }
                            }
                        } catch (Exception e6) {
                            e = e6;
                            arrayList4 = null;
                        }
                    }
                    int i15 = 0;
                    while (i15 < vn6Var5.m()) {
                        long j7 = vn6Var5.j(i15);
                        ArrayList arrayList10 = (ArrayList) vn6Var5.n(i15);
                        rx6 mediaDataController = zk7Var2.getMediaDataController();
                        yk7 a = yk7.a(j7, j);
                        mediaDataController.getClass();
                        long j8 = j;
                        arrayList4 = null;
                        try {
                            am.f3(new vm6((Object) mediaDataController, (Object) arrayList4, (Object) a, (byte) 7));
                            String join = TextUtils.join(",", arrayList10);
                            SQLiteDatabase sQLiteDatabase3 = zk7Var2.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                            zk7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                            i15++;
                            j = j8;
                        } catch (Exception e7) {
                            e = e7;
                            zk7Var2.p(e, true);
                        }
                    }
                    arrayList4 = null;
                    if (z2) {
                        zk7Var2.b.commitTransaction();
                        break;
                    }
                } catch (Exception e8) {
                    e = e8;
                    arrayList4 = null;
                    sQLitePreparedStatement5 = null;
                } catch (Throwable th8) {
                    th = th8;
                    sQLitePreparedStatement4 = null;
                    if (sQLitePreparedStatement4 != null) {
                        sQLitePreparedStatement4.dispose();
                    }
                    throw th;
                }
                break;
            case 3:
                hb hbVar = (hb) obj2;
                String str = (String) obj;
                ya yaVar = hbVar.x;
                ArrayList arrayList11 = hbVar.y;
                arrayList11.clear();
                q3a.a().getClass();
                ArrayList arrayList12 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        arrayList12.add(jSONArray.getString(i16));
                    }
                } catch (Exception e9) {
                    lf4.g(e9, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i17 = 0; i17 < jSONArray2.length(); i17++) {
                            arrayList12.add(jSONArray2.getJSONObject(i17).getString("key"));
                        }
                    } catch (Exception e10) {
                        lf4.g(e10, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i18 = 0; i18 < jSONArray3.length(); i18++) {
                                String string = jSONArray3.getJSONObject(i18).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList12.add(string);
                                }
                            }
                        } catch (Exception e11) {
                            lf4.g(e11, false);
                        }
                    }
                }
                arrayList11.addAll(arrayList12);
                yaVar.h3.O(true);
                if (z2 != (!arrayList11.isEmpty())) {
                    yaVar.g3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                a();
                return;
            case 5:
                int i19 = AnimatedPhoneNumberEditText.c2;
                ((AnimatedPhoneNumberEditText) obj2).C((String) obj, z2);
                return;
            case 6:
                b();
                return;
            case 7:
                c();
                return;
            case 8:
                d();
                return;
            case 9:
                e();
                return;
            case 10:
                f();
                return;
            case 11:
                g();
                return;
            case 12:
                h();
                return;
            case 13:
                i();
                return;
            case 14:
                j();
                return;
            case 15:
                k();
                return;
            case 16:
                l();
                return;
            case 17:
                m();
                return;
            case 18:
                n();
                return;
            case 19:
                o();
                return;
            case 20:
                p();
                return;
            case 21:
                q();
                return;
            case 22:
                r();
                return;
            case 23:
                s();
                return;
            case 24:
                t();
                return;
            case 25:
                u();
                return;
            case 26:
                v();
                return;
            case 27:
                w();
                return;
            case 28:
                x();
                return;
            default:
                rx6 rx6Var = (rx6) obj2;
                yk7 yk7Var = (yk7) obj;
                try {
                    if (yk7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase4 = rx6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase4.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + yk7Var.a + " AND tid = " + yk7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase5 = rx6Var.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        queryFinalized = sQLiteDatabase5.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + yk7Var.a, new Object[0]);
                    }
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        message2 = null;
                    } else {
                        message2 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (message2 != null || z2) {
                        am.f3(new ev6(rx6Var, message2, yk7Var));
                        return;
                    }
                    return;
                } catch (Exception e12) {
                    lf4.g(e12, true);
                    return;
                }
        }
    }

    public /* synthetic */ pf7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ pf7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
