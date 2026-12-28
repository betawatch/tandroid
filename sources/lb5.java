// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Status;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lb5(int i, int[] iArr, j66 j66Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = j66Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0348 A[Catch: Exception -> 0x0425, TryCatch #2 {Exception -> 0x0425, blocks: (B:84:0x0232, B:92:0x0256, B:94:0x025e, B:96:0x0285, B:98:0x029b, B:100:0x02a5, B:108:0x02b6, B:115:0x02c1, B:117:0x0301, B:119:0x0307, B:121:0x0333, B:123:0x0348, B:124:0x035f, B:126:0x0367, B:130:0x037b, B:128:0x0385, B:138:0x0388, B:140:0x038e, B:141:0x03a5, B:143:0x03ad, B:147:0x03c1, B:145:0x03ca, B:149:0x03cd, B:151:0x03d3, B:152:0x03ea, B:154:0x03f2, B:158:0x0406), top: B:83:0x0232 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0388 A[Catch: Exception -> 0x0425, TryCatch #2 {Exception -> 0x0425, blocks: (B:84:0x0232, B:92:0x0256, B:94:0x025e, B:96:0x0285, B:98:0x029b, B:100:0x02a5, B:108:0x02b6, B:115:0x02c1, B:117:0x0301, B:119:0x0307, B:121:0x0333, B:123:0x0348, B:124:0x035f, B:126:0x0367, B:130:0x037b, B:128:0x0385, B:138:0x0388, B:140:0x038e, B:141:0x03a5, B:143:0x03ad, B:147:0x03c1, B:145:0x03ca, B:149:0x03cd, B:151:0x03d3, B:152:0x03ea, B:154:0x03f2, B:158:0x0406), top: B:83:0x0232 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        int i;
        TLRPC.Message message;
        long j;
        int i2;
        long j2;
        xo6 xo6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        gj7 gj7Var;
        int i3;
        cic cicVar;
        int i4;
        String str;
        boolean z2;
        gj7 gj7Var2;
        lb5 lb5Var = this;
        gj7 gj7Var3 = (gj7) lb5Var.c;
        ebd ebdVar = (ebd) lb5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            gj7Var3.getUserConfig().y(0, gj7Var3.getUserConfig().m(0) + ebdVar.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= ebdVar.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = ebdVar.messages.get(i5);
                if (y21.a) {
                    tg4.b("search migrate id " + message2.id + " date " + ki6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (y21.a) {
                tg4.b("migrate step with id " + message.id + " date " + ki6.D0().y0().format(message.date * 1000));
            }
            if (ebdVar.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (y21.a) {
                    tg4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    gj7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, gj7Var3.getUserConfig().O, gj7Var3.getUserConfig().P, gj7Var3.getUserConfig().Q, gj7Var3.getUserConfig().R, gj7Var3.getUserConfig().S);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(ebdVar.dialogs.size() * 12);
            xo6Var = new xo6();
            for (int i8 = 0; i8 < ebdVar.dialogs.size(); i8++) {
                yxb yxbVar = ebdVar.dialogs.get(i8);
                fj3.w(yxbVar);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(yxbVar.id);
                xo6Var.k(yxbVar.id, yxbVar);
            }
            SQLiteDatabase sQLiteDatabase = gj7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    yxb yxbVar2 = (yxb) xo6Var.f(longValue);
                    if (yxbVar2 != null) {
                        if (yxbVar2.folder_id == intValue) {
                            ebdVar.dialogs.remove(yxbVar2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= ebdVar.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = ebdVar.messages.get(i9);
                                if (xa7.E0(message3) == longValue) {
                                    ebdVar.messages.remove(i9);
                                    i9--;
                                    if (message3.id == yxbVar2.top_message) {
                                        yxbVar2.top_message = 0;
                                        break;
                                    }
                                }
                                i9++;
                            }
                        }
                    }
                    xo6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (y21.a) {
                    tg4.b("migrate found missing dialogs " + ebdVar.dialogs.size());
                }
                queryFinalized = gj7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
            } catch (Exception e) {
                e = e;
                z = true;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            if (queryFinalized.next()) {
                int max = Math.max(1441062000, queryFinalized.intValue(0));
                int i10 = 0;
                while (true) {
                    int size = ebdVar.messages.size();
                    i4 = lb5Var.b;
                    str = "migrate stop due to reached loaded dialogs ";
                    if (i10 >= size) {
                        break;
                    }
                    TLRPC.Message message4 = ebdVar.messages.get(i10);
                    if (message4.date < max) {
                        if (i4 != -1) {
                            int i11 = i;
                            while (i11 < 2) {
                                int i12 = i11;
                                z = z3;
                                gj7 gj7Var4 = gj7Var3;
                                try {
                                    gj7Var3.getUserConfig().w(i12, gj7Var3.getUserConfig().N, gj7Var3.getUserConfig().O, gj7Var3.getUserConfig().P, gj7Var3.getUserConfig().Q, gj7Var4.getUserConfig().R, gj7Var4.getUserConfig().S);
                                    i11 = i12 + 1;
                                    gj7Var3 = gj7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    gj7Var3 = gj7Var4;
                                    z3 = z;
                                    tg4.g(e, z3);
                                    nm.h3(new yg7(gj7Var3, (byte) 8));
                                    return;
                                }
                            }
                            z2 = z3;
                            gj7Var2 = gj7Var3;
                            if (y21.a) {
                                tg4.b("migrate stop due to reached loaded dialogs " + ki6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            gj7Var2 = gj7Var3;
                        }
                        ebdVar.messages.remove(i10);
                        i10--;
                        long E0 = xa7.E0(message4);
                        yxb yxbVar3 = (yxb) xo6Var.f(E0);
                        xo6Var.l(E0);
                        if (yxbVar3 != null) {
                            ebdVar.dialogs.remove(yxbVar3);
                        }
                    } else {
                        z2 = z3;
                        gj7Var2 = gj7Var3;
                    }
                    i10++;
                    lb5Var = this;
                    gj7Var3 = gj7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                gj7Var = gj7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        gj7Var.getUserConfig().w(i14, gj7Var.getUserConfig().N, gj7Var.getUserConfig().O, gj7Var.getUserConfig().P, gj7Var.getUserConfig().Q, gj7Var.getUserConfig().R, gj7Var.getUserConfig().S);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (y21.a) {
                        tg4.b(str2 + ki6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    gj7Var.getUserConfig().O = message.date;
                    cicVar = message.peer_id;
                    if (cicVar.channel_id == 0) {
                        gj7Var.getUserConfig().R = message.peer_id.channel_id;
                        gj7Var.getUserConfig().Q = 0L;
                        gj7Var.getUserConfig().P = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= ebdVar.chats.size()) {
                                break;
                            }
                            tub tubVar = ebdVar.chats.get(i15);
                            if (tubVar.id == gj7Var.getUserConfig().R) {
                                gj7Var.getUserConfig().S = tubVar.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (cicVar.chat_id != 0) {
                        gj7Var.getUserConfig().Q = message.peer_id.chat_id;
                        gj7Var.getUserConfig().R = 0L;
                        gj7Var.getUserConfig().P = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= ebdVar.chats.size()) {
                                break;
                            }
                            tub tubVar2 = ebdVar.chats.get(i16);
                            if (tubVar2.id == gj7Var.getUserConfig().Q) {
                                gj7Var.getUserConfig().S = tubVar2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (cicVar.user_id != 0) {
                        gj7Var.getUserConfig().P = message.peer_id.user_id;
                        gj7Var.getUserConfig().Q = 0L;
                        gj7Var.getUserConfig().R = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= ebdVar.users.size()) {
                                break;
                            }
                            qzc qzcVar = ebdVar.users.get(i17);
                            if (qzcVar.id == gj7Var.getUserConfig().P) {
                                gj7Var.getUserConfig().S = qzcVar.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    gj7Var3 = gj7Var;
                    gj7Var3.a4(ebdVar, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                gj7Var = gj7Var3;
            }
            gj7Var3.a4(ebdVar, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            tg4.g(e, z3);
            nm.h3(new yg7(gj7Var3, (byte) 8));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        gj7Var.getUserConfig().O = message.date;
        cicVar = message.peer_id;
        if (cicVar.channel_id == 0) {
        }
        gj7Var3 = gj7Var;
    }

    private final void b() {
        vq8 vq8Var = (vq8) this.c;
        yv1 yv1Var = ((rm1) this.d).b;
        int i = yv1.Yd;
        int i2 = this.b;
        yv1Var.eb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        vq8Var.b(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:269:0x0626, code lost:
    
        if (r9 == null) goto L220;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        byte b = 10;
        long j = 0;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                mb5 mb5Var = (mb5) this.c;
                jwf jwfVar = (jwf) this.d;
                int i2 = this.b;
                nb5 nb5Var = mb5Var.c;
                if (nb5Var.c(jwfVar, i2)) {
                    nb5Var.f("invalid streaming JSON");
                    return;
                }
                return;
            case 1:
                mg5 mg5Var = (mg5) this.c;
                ze[] zeVarArr = (ze[]) this.d;
                int i3 = this.b;
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new xu0(mg5Var, i3, (byte) 6));
                    zeVarArr[0].show();
                    return;
                }
                return;
            case 2:
                fk5 fk5Var = (fk5) this.c;
                int i4 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                v3a v3aVar = fk5Var.d;
                gk5 gk5Var = fk5Var.x;
                if (i4 == fk5Var.n) {
                    fk5Var.h = false;
                    tub tubVar = gk5Var.O1;
                    zab zabVar = gk5Var.s1;
                    if (!pe2.T(tubVar)) {
                        xo6 xo6Var = v3aVar.h;
                        ArrayList arrayList2 = v3aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            TLObject tLObject = (TLObject) arrayList.get(i5);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                xo6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                xo6Var.k(xa7.G1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        v3aVar.i();
                    }
                    int i6 = fk5Var.f - 1;
                    boolean z = zabVar.getVisibility() == 0;
                    fk5Var.f();
                    if (fk5Var.f > i6) {
                        gk5Var.F0(i6);
                    }
                    if (fk5Var.h || v3aVar.e() || !gk5Var.m1.Z0()) {
                        return;
                    }
                    zabVar.e(false, z);
                    return;
                }
                return;
            case 3:
                sl5 sl5Var = (sl5) this.c;
                int i7 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = sl5Var.U;
                int i8 = sl5Var.T;
                if (i7 == sl5Var.Z) {
                    String str3 = (sl5Var.h0[0] ? "$" : "#") + sl5Var.e0;
                    rdb rdbVar = sl5Var.W;
                    if (rdbVar == null || !TextUtils.equals(rdbVar.C, str3)) {
                        sl5Var.W = new rdb(i8, null, str3);
                    }
                    if (sl5Var.W.i.size() <= 0) {
                        sl5Var.W.p(4, true);
                    }
                    sl5Var.V = true;
                    krd krdVar = new krd();
                    krdVar.flags |= 1;
                    sl5Var.e0 = str2;
                    krdVar.hashtag = str2;
                    krdVar.limit = 10;
                    if (arrayList3.isEmpty()) {
                        krdVar.offset_peer = new x5c();
                    } else {
                        xa7 xa7Var = (xa7) h50.g(1, arrayList3);
                        krdVar.offset_rate = sl5Var.f0;
                        krdVar.offset_peer = gj7.w1(i8).p1(xa7Var.k.peer_id);
                    }
                    sl5Var.a0 = ConnectionsManager.getInstance(i8).sendRequest(krdVar, new uh7((Object) sl5Var, i7, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 4:
                t56 t56Var = (t56) this.c;
                m21 m21Var = (m21) this.d;
                int i9 = this.b;
                if (t56Var.A0.getCurrentBrush() instanceof m21) {
                    t56Var.O0 = true;
                }
                t56Var.s(m21Var);
                j48 j48Var = t56Var.X0;
                int i10 = j48Var.d + 1;
                j48Var.a(i10);
                nm.Q3(j48Var.a[i10], i9);
                j48Var.e = true;
                return;
            case 5:
                int i11 = this.b;
                int[] iArr = (int[]) this.c;
                j66 j66Var = (j66) this.d;
                String str4 = LaunchActivity.I1;
                ConnectionsManager.getInstance(i11).cancelRequest(iArr[0], true);
                if (j66Var != null) {
                    j66Var.run();
                    return;
                }
                return;
            case 6:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i12 = this.b;
                we6 we6Var = (we6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ye6 ye6Var = (ye6) it.next();
                    if (!ye6Var.d) {
                        if (i12 != -1) {
                            ye6Var.b.c(i12);
                        }
                        ye6Var.c = true;
                        we6Var.invoke(ye6Var.a);
                    }
                }
                return;
            case 7:
                sm4 sm4Var = (sm4) this.c;
                tfa tfaVar = (tfa) this.d;
                int i13 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                String str5 = (String) sm4Var.c;
                if (str5 != null && !str5.isEmpty()) {
                    tfaVar.b = (String) sm4Var.c;
                    tfaVar.M = true;
                    if (((int[]) sm4Var.e) != null) {
                        tfaVar.N = new ArrayList();
                        while (true) {
                            int i14 = i + 1;
                            if (i14 < ((int[]) sm4Var.e).length) {
                                ysc yscVar = new ysc();
                                int[] iArr2 = (int[]) sm4Var.e;
                                yscVar.offset = iArr2[i];
                                yscVar.time_ms = iArr2[i14];
                                tfaVar.N.add(yscVar);
                                i += 2;
                            }
                        }
                    }
                }
                vfa.B(i13).q0(tfaVar);
                return;
            case 8:
                sy6 sy6Var = (sy6) this.c;
                int i15 = this.b;
                d8f d8fVar = (d8f) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = sy6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i15 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i16 = 0; i16 < readInt32; i16++) {
                                arrayList4.add(TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        i = sQLiteCursor.intValue(1);
                        j = sy6.t(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        tg4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                sy6Var.C1(i15, arrayList4, true, i, j, new mu3(d8fVar, arrayList4, (byte) 1));
                return;
            case 9:
                sy6 sy6Var2 = (sy6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i17 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        sy6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = sy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i17);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = sy6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i17);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 10:
                my6 my6Var = (my6) this.c;
                my6 my6Var2 = (my6) this.d;
                int i18 = this.b;
                SparseArray sparseArray = my6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i18);
                if (arrayList5 != null) {
                    arrayList5.remove(my6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i18);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                br1 br1Var = (br1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i19 = this.b;
                if (tLObject2 instanceof qzc) {
                    br1Var.a = (qzc) tLObject2;
                    gj7.w1(i19).p4(br1Var.a, false, false);
                }
                kp4 kp4Var = br1Var.c;
                kd6 kd6Var = br1Var.b;
                br1Var.setEnabled(br1Var.a != null);
                qzc qzcVar = br1Var.a;
                if (qzcVar != null) {
                    kd6Var.setText(nm.S2(ki6.a0(null, null, 2131748238, n6f.r(qzcVar)), -1, 2, new tu((Object) br1Var, qzcVar.id, (byte) 20), null));
                }
                kd6Var.animate().alpha(1.0f).setDuration(220L).start();
                kp4Var.animate().alpha(0.0f).setDuration(220L).setListener(new vl4(kp4Var)).start();
                return;
            case 12:
                gj7 gj7Var = (gj7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject3 != null) {
                    gj7Var.p2--;
                    hic hicVar = (hic) tLObject3;
                    SharedPreferences.Editor edit = gj7Var.c4.edit();
                    int i21 = hicVar.flags & 1;
                    if (i20 == 0) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewGroup", hicVar.show_previews);
                        }
                        if ((hicVar.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", hicVar.mute_until);
                        }
                    } else if (i20 == 1) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewAll", hicVar.show_previews);
                        }
                        if ((hicVar.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !hicVar.stories_muted);
                        }
                        if ((hicVar.flags & 128) != 0) {
                            edit.putBoolean("EnableHideStoriesSenders", hicVar.stories_hide_sender);
                        }
                        if ((hicVar.flags & 4) != 0) {
                            edit.putInt("EnableAll2", hicVar.mute_until);
                        }
                        if ((hicVar.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !hicVar.stories_muted);
                        }
                    } else {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewChannel", hicVar.show_previews);
                        }
                        if ((hicVar.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", hicVar.mute_until);
                        }
                    }
                    gj7Var.getNotificationsController().k0.a(hicVar.android_sound, edit, 0L, 0L, i20);
                    edit.apply();
                    if (gj7Var.p2 == 0) {
                        gj7Var.getUserConfig().W = true;
                        gj7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                gj7 gj7Var2 = (gj7) this.c;
                int i22 = this.b;
                e eVar = (e) this.d;
                gj7Var2.getConnectionsManager().cancelRequest(i22, true);
                eVar.setVisibleDialog(null);
                return;
            case 15:
                qi7 qi7Var = (qi7) this.c;
                int i23 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = qi7Var.b;
                arrayList6.clear();
                qi7Var.f = -1;
                qi7Var.g = -1;
                for (int i24 = 0; i24 < i23; i24++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                qi7Var.h.getNotificationCenter().k(yv7.k3, qi7Var);
                qi7Var.a(0, 80);
                return;
            case 16:
                ((xl7) this.c).getNotificationCenter().k(yv7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 17:
                xl7 xl7Var = (xl7) this.c;
                int i25 = this.b;
                a81 a81Var = (a81) this.d;
                sl7 sl7Var = new sl7();
                try {
                    try {
                        SQLiteCursor queryFinalized = xl7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i25, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    sl7Var.d = l0c.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    sl7Var.e = l0c.a(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                sl7Var.f = queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = xl7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i25 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            sl7Var.a.add(TLdeserialize);
                                            xl7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            xl7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    xl7Var.p(e, true);
                                    nm.h3(new yj7(a81Var, sl7Var, b));
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteCursor2 = queryFinalized2;
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
                                    }
                                    throw th;
                                }
                            }
                            queryFinalized2.dispose();
                            if (!arrayList8.isEmpty()) {
                                xl7Var.S(TextUtils.join(",", arrayList8), sl7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                xl7Var.n0(arrayList7, sl7Var.b, false);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            sQLiteCursor3 = queryFinalized;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor2 = queryFinalized;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
                nm.h3(new yj7(a81Var, sl7Var, b));
                return;
            case 18:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 19:
                ((yv7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                xx7 xx7Var = (xx7) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i26 = this.b;
                xx7Var.w.addAll(0, arrayList9);
                if (a.x || !a.w) {
                    if (i26 == 3 || ((i26 == 1 && a.w) || (i26 == 2 && !a.w))) {
                        Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                        intent.setFlags(268763140);
                        try {
                            a.b.startActivity(intent);
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 21:
                g28 g28Var = (g28) this.c;
                ma5 ma5Var = (ma5) this.d;
                int i27 = this.b;
                g28Var.run();
                nm.h3(new oo0(nm.X2(ki6.a0(null, null, 2131749428, d28.n(ma5Var.b), ki6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 23:
                y58 y58Var = (y58) this.c;
                m21 m21Var2 = (m21) this.d;
                int i28 = this.b;
                if (y58Var.s0.getCurrentBrush() instanceof m21) {
                    y58Var.G0 = true;
                }
                y58Var.s(m21Var2);
                j48 j48Var2 = y58Var.O0;
                int i29 = j48Var2.d + 1;
                j48Var2.a(i29);
                nm.Q3(j48Var2.a[i29], i28);
                j48Var2.e = true;
                return;
            case 24:
                i68 i68Var = (i68) this.c;
                i68Var.e((ala) this.d, this.b, i68Var.h);
                i68Var.h = null;
                return;
            case 25:
                m mVar = (m) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<na8> creator = na8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    na8 na8Var = (na8) (byteArrayExtra != null ? xwh.a(byteArrayExtra, creator) : null);
                    if (na8Var == null || (str = na8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (mVar.O0 == null && mVar.Q0 == null) {
                            wa7 a = m0i.a(string);
                            mVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            pe1 pe1Var = (pe1) a.d;
                            mVar.B0 = pe1Var.c() + " *" + pe1Var.d();
                        } else {
                            n5c n5cVar = new n5c();
                            mVar.N0 = n5cVar;
                            n5cVar.payment_token = new vxb();
                            mVar.N0.payment_token.data = jSONObject2.toString();
                            String optString = jSONObject.optString("description");
                            if (TextUtils.isEmpty(optString)) {
                                mVar.B0 = "Android Pay";
                            } else {
                                mVar.B0 = optString;
                            }
                        }
                        mVar.q0();
                    } catch (JSONException e5) {
                        tg4.g(e5, true);
                    }
                } else if (i30 == 1) {
                    int i31 = p90.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    tg4.d(sb.toString());
                }
                mVar.V0(true, false);
                mVar.R0(false);
                FrameLayout frameLayout = mVar.T;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 26:
                il8 il8Var = (il8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                il8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = b6f.w0;
                    Point point = nm.q;
                    rn rnVar = new rn(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = rnVar.q(0L, false);
                    rnVar.u();
                    nm.h3(new lb5((Object) il8Var, i32, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    tg4.g(th5, true);
                    nm.h3(new hh8(il8Var, (byte) 12));
                    return;
                }
            case 27:
                il8 il8Var2 = (il8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == il8Var2.a) {
                    il8Var2.setImageBitmap(bitmap);
                    il8Var2.c = true;
                    il8Var2.b = false;
                    return;
                }
                return;
            case 28:
                b();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str6 = (String) this.d;
                int i35 = this.b;
                RectF rectF = ProfileActivity.o7;
                nm.g(str6);
                if (i35 == profileActivity.a3) {
                    u41.b0(profileActivity).i(ki6.M0(2131753675, null)).j();
                    return;
                } else {
                    u41.b0(profileActivity).i(ki6.M0(2131743643, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ lb5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ lb5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
