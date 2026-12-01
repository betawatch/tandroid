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
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k95(int i, int[] iArr, uj5 uj5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = uj5Var;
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
        gl6 gl6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        fg7 fg7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        fg7 fg7Var2;
        k95 k95Var = this;
        fg7 fg7Var3 = (fg7) k95Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) k95Var.d;
        boolean z3 = true;
        try {
            i = 0;
            fg7Var3.getUserConfig().y(0, fg7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (r11.a) {
                    ae4.b("search migrate id " + message2.id + " date " + ve6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (r11.a) {
                ae4.b("migrate step with id " + message.id + " date " + ve6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (r11.a) {
                    ae4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    fg7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, fg7Var3.getUserConfig().L, fg7Var3.getUserConfig().M, fg7Var3.getUserConfig().N, fg7Var3.getUserConfig().O, fg7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            gl6Var = new gl6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                bh3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                gl6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = fg7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) gl6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (a87.B0(message3) == longValue) {
                                    messages_dialogs.messages.remove(i9);
                                    i9--;
                                    if (message3.id == dialog2.top_message) {
                                        dialog2.top_message = 0;
                                        break;
                                    }
                                }
                                i9++;
                            }
                        }
                    }
                    gl6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (r11.a) {
                    ae4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = fg7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    int size = messages_dialogs.messages.size();
                    i4 = k95Var.b;
                    str = "migrate stop due to reached loaded dialogs ";
                    if (i10 >= size) {
                        break;
                    }
                    TLRPC.Message message4 = messages_dialogs.messages.get(i10);
                    if (message4.date < max) {
                        if (i4 != -1) {
                            int i11 = i;
                            while (i11 < 2) {
                                int i12 = i11;
                                z = z3;
                                fg7 fg7Var4 = fg7Var3;
                                try {
                                    fg7Var3.getUserConfig().w(i12, fg7Var3.getUserConfig().K, fg7Var3.getUserConfig().L, fg7Var3.getUserConfig().M, fg7Var3.getUserConfig().N, fg7Var4.getUserConfig().O, fg7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    fg7Var3 = fg7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    fg7Var3 = fg7Var4;
                                    z3 = z;
                                    ae4.g(e, z3);
                                    gl.d3(new ae7(fg7Var3, (byte) 8));
                                    return;
                                }
                            }
                            z2 = z3;
                            fg7Var2 = fg7Var3;
                            if (r11.a) {
                                ae4.b("migrate stop due to reached loaded dialogs " + ve6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            fg7Var2 = fg7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = a87.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) gl6Var.f(B0);
                        gl6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        fg7Var2 = fg7Var3;
                    }
                    i10++;
                    k95Var = this;
                    fg7Var3 = fg7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                fg7Var = fg7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        fg7Var.getUserConfig().w(i14, fg7Var.getUserConfig().K, fg7Var.getUserConfig().L, fg7Var.getUserConfig().M, fg7Var.getUserConfig().N, fg7Var.getUserConfig().O, fg7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (r11.a) {
                        ae4.b(str2 + ve6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    fg7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        fg7Var.getUserConfig().O = message.peer_id.channel_id;
                        fg7Var.getUserConfig().N = 0L;
                        fg7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == fg7Var.getUserConfig().O) {
                                fg7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        fg7Var.getUserConfig().N = message.peer_id.chat_id;
                        fg7Var.getUserConfig().O = 0L;
                        fg7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == fg7Var.getUserConfig().N) {
                                fg7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        fg7Var.getUserConfig().M = message.peer_id.user_id;
                        fg7Var.getUserConfig().N = 0L;
                        fg7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == fg7Var.getUserConfig().M) {
                                fg7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    fg7Var3 = fg7Var;
                    fg7Var3.T3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                fg7Var = fg7Var3;
            }
            fg7Var3.T3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            ae4.g(e, z3);
            gl.d3(new ae7(fg7Var3, (byte) 8));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        fg7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        fg7Var3 = fg7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x05d3, code lost:
    
        if (r8 == null) goto L195;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        long j = 0;
        SQLiteCursor sQLiteCursor = null;
        int i = 0;
        i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                jc5 jc5Var = (jc5) this.c;
                hd[] hdVarArr = (hd[]) this.d;
                int i2 = this.b;
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new st0(jc5Var, i2, (byte) 6));
                    hdVarArr[0].show();
                    return;
                }
                return;
            case 1:
                rg5 rg5Var = (rg5) this.c;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                l0a l0aVar = rg5Var.d;
                sg5 sg5Var = rg5Var.x;
                if (i3 == rg5Var.n) {
                    rg5Var.h = false;
                    TLRPC.Chat chat = sg5Var.L1;
                    z7b z7bVar = sg5Var.p1;
                    if (!ae2.T(chat)) {
                        gl6 gl6Var = l0aVar.h;
                        ArrayList arrayList2 = l0aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            TLObject tLObject = (TLObject) arrayList.get(i4);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                gl6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                gl6Var.k(a87.B1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        l0aVar.i();
                    }
                    int i5 = rg5Var.f - 1;
                    boolean z = z7bVar.getVisibility() == 0;
                    rg5Var.f();
                    if (rg5Var.f > i5) {
                        sg5Var.E0(i5);
                    }
                    if (rg5Var.h || l0aVar.e() || !sg5Var.j1.W0()) {
                        return;
                    }
                    z7bVar.e(false, z);
                    return;
                }
                return;
            case 2:
                ei5 ei5Var = (ei5) this.c;
                int i6 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = ei5Var.R;
                int i7 = ei5Var.Q;
                if (i6 == ei5Var.W) {
                    String str3 = (ei5Var.e0[0] ? "$" : "#") + ei5Var.b0;
                    rab rabVar = ei5Var.T;
                    if (rabVar == null || !TextUtils.equals(rabVar.C, str3)) {
                        ei5Var.T = new rab(i7, null, str3);
                    }
                    if (ei5Var.T.i.size() <= 0) {
                        ei5Var.T.p(4, true);
                    }
                    ei5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    ei5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        a87 a87Var = (a87) m00.g(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = ei5Var.c0;
                        tL_channels_searchPosts.offset_peer = fg7.s1(i7).m1(a87Var.k.peer_id);
                    }
                    ei5Var.X = ConnectionsManager.getInstance(i7).sendRequest(tL_channels_searchPosts, new se7((Object) ei5Var, i6, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                z16 z16Var = (z16) this.c;
                g11 g11Var = (g11) this.d;
                int i8 = this.b;
                if (z16Var.M0.getCurrentBrush() instanceof g11) {
                    z16Var.a1 = true;
                }
                z16Var.s(g11Var);
                xz7 xz7Var = z16Var.j1;
                int i9 = xz7Var.d + 1;
                xz7Var.a(i9);
                gl.M3(xz7Var.a[i9], i8);
                xz7Var.e = true;
                return;
            case 4:
                int i10 = this.b;
                int[] iArr = (int[]) this.c;
                uj5 uj5Var = (uj5) this.d;
                String str4 = LaunchActivity.C1;
                ConnectionsManager.getInstance(i10).cancelRequest(iArr[0], true);
                if (uj5Var != null) {
                    uj5Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i11 = this.b;
                fb6 fb6Var = (fb6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    hb6 hb6Var = (hb6) it.next();
                    if (!hb6Var.d) {
                        if (i11 != -1) {
                            hb6Var.b.b(i11);
                        }
                        hb6Var.c = true;
                        fb6Var.invoke(hb6Var.a);
                    }
                }
                return;
            case 6:
                ov6 ov6Var = (ov6) this.c;
                int i12 = this.b;
                shc shcVar = (shc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = ov6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i12 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i13 = 0; i13 < readInt32; i13++) {
                                arrayList4.add(TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        i = sQLiteCursor.intValue(1);
                        j = ov6.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        ae4.g(th, true);
                        break;
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th2;
                    }
                }
                sQLiteCursor.dispose();
                ov6Var.B1(i12, arrayList4, true, i, j, new fs3(shcVar, arrayList4, (byte) 1));
                return;
            case 7:
                ov6 ov6Var2 = (ov6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i14 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        ov6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = ov6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i14);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = ov6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i14);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 8:
                iv6 iv6Var = (iv6) this.c;
                iv6 iv6Var2 = (iv6) this.d;
                int i15 = this.b;
                SparseArray sparseArray = iv6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i15);
                if (arrayList5 != null) {
                    arrayList5.remove(iv6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i15);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                cq1 cq1Var = (cq1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i16 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    cq1Var.a = (TLRPC.User) tLObject2;
                    fg7.s1(i16).i4(cq1Var.a, false, false);
                }
                sm4 sm4Var = cq1Var.c;
                t96 t96Var = cq1Var.b;
                cq1Var.setEnabled(cq1Var.a != null);
                TLRPC.User user = cq1Var.a;
                if (user != null) {
                    t96Var.setText(gl.O2(ve6.a0(null, null, 2131748345, ogc.r(user)), -1, 2, new ht((Object) cq1Var, user.id, (byte) 20), null));
                }
                t96Var.animate().alpha(1.0f).setDuration(220L).start();
                sm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new fh4(sm4Var)).start();
                return;
            case 10:
                fg7 fg7Var = (fg7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i17 = this.b;
                if (tLObject3 != null) {
                    fg7Var.k2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = fg7Var.X3.edit();
                    int i18 = tL_peerNotifySettings.flags & 1;
                    if (i17 == 0) {
                        if (i18 != 0) {
                            edit.putBoolean("EnablePreviewGroup", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", tL_peerNotifySettings.mute_until);
                        }
                    } else if (i17 == 1) {
                        if (i18 != 0) {
                            edit.putBoolean("EnablePreviewAll", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !tL_peerNotifySettings.stories_muted);
                        }
                        if ((tL_peerNotifySettings.flags & 128) != 0) {
                            edit.putBoolean("EnableHideStoriesSenders", tL_peerNotifySettings.stories_hide_sender);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableAll2", tL_peerNotifySettings.mute_until);
                        }
                        if ((tL_peerNotifySettings.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !tL_peerNotifySettings.stories_muted);
                        }
                    } else {
                        if (i18 != 0) {
                            edit.putBoolean("EnablePreviewChannel", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", tL_peerNotifySettings.mute_until);
                        }
                    }
                    fg7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i17);
                    edit.apply();
                    if (fg7Var.k2 == 0) {
                        fg7Var.getUserConfig().T = true;
                        fg7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                a();
                return;
            case 12:
                fg7 fg7Var2 = (fg7) this.c;
                int i19 = this.b;
                e eVar = (e) this.d;
                fg7Var2.getConnectionsManager().cancelRequest(i19, true);
                eVar.setVisibleDialog(null);
                return;
            case 13:
                of7 of7Var = (of7) this.c;
                int i20 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = of7Var.b;
                arrayList6.clear();
                of7Var.f = -1;
                of7Var.g = -1;
                for (int i21 = 0; i21 < i20; i21++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                of7Var.h.getNotificationCenter().k(nr7.f3, of7Var);
                of7Var.a(0, 80);
                return;
            case 14:
                ((vi7) this.c).getNotificationCenter().k(nr7.r1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 15:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 16:
                ((nr7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 17:
                ot7 ot7Var = (ot7) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                int i22 = this.b;
                ot7Var.w.addAll(0, arrayList7);
                if (a.x || !a.w) {
                    if (i22 == 3 || ((i22 == 1 && a.w) || (i22 == 2 && !a.w))) {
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
            case 18:
                sx7 sx7Var = (sx7) this.c;
                q55 q55Var = (q55) this.d;
                int i23 = this.b;
                sx7Var.run();
                gl.d3(new zm0(gl.T2(ve6.a0(null, null, 2131749520, px7.l(q55Var.b), ve6.x(i23, true))), c == true ? 1 : 0));
                return;
            case 19:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 20:
                l18 l18Var = (l18) this.c;
                g11 g11Var2 = (g11) this.d;
                int i24 = this.b;
                if (l18Var.E0.getCurrentBrush() instanceof g11) {
                    l18Var.S0 = true;
                }
                l18Var.s(g11Var2);
                xz7 xz7Var2 = l18Var.a1;
                int i25 = xz7Var2.d + 1;
                xz7Var2.a(i25);
                gl.M3(xz7Var2.a[i25], i24);
                xz7Var2.e = true;
                return;
            case 21:
                v18 v18Var = (v18) this.c;
                v18Var.e((qha) this.d, this.b, v18Var.h);
                v18Var.h = null;
                return;
            case 22:
                p pVar = (p) this.c;
                int i26 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i26 == -1) {
                    Parcelable.Creator<c68> creator = c68.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    c68 c68Var = (c68) (byteArrayExtra != null ? a4f.a(byteArrayExtra, creator) : null);
                    if (c68Var == null || (str = c68Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            gs9 a = e6f.a(string);
                            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            nd1 nd1Var = (nd1) a.d;
                            pVar.y0 = nd1Var.c() + " *" + nd1Var.d();
                        } else {
                            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = new TLRPC.TL_inputPaymentCredentialsGooglePay();
                            pVar.K0 = tL_inputPaymentCredentialsGooglePay;
                            tL_inputPaymentCredentialsGooglePay.payment_token = new TLRPC.TL_dataJSON();
                            pVar.K0.payment_token.data = jSONObject2.toString();
                            String optString = jSONObject.optString("description");
                            if (TextUtils.isEmpty(optString)) {
                                pVar.y0 = "Android Pay";
                            } else {
                                pVar.y0 = optString;
                            }
                        }
                        pVar.h0();
                    } catch (JSONException e2) {
                        ae4.g(e2, true);
                    }
                } else if (i26 == 1) {
                    int i27 = x70.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    ae4.d(sb.toString());
                }
                pVar.M0(true, false);
                pVar.I0(false);
                FrameLayout frameLayout = pVar.Q;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 23:
                lh8 lh8Var = (lh8) this.c;
                Uri uri = (Uri) this.d;
                int i28 = this.b;
                lh8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i29 = bgc.t0;
                    Point point = gl.q;
                    km kmVar = new km(file, true, 0L, 0, null, null, null, 0L, i29, false, point.x, point.y, null, 0, true);
                    Bitmap q = kmVar.q(0L, false);
                    kmVar.u();
                    gl.d3(new k95((Object) lh8Var, i28, (Object) q, (byte) 24));
                    return;
                } catch (Throwable th3) {
                    ae4.g(th3, true);
                    gl.d3(new a78(lh8Var, (byte) 21));
                    return;
                }
            case 24:
                lh8 lh8Var2 = (lh8) this.c;
                int i30 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i30 == lh8Var2.a) {
                    lh8Var2.setImageBitmap(bitmap);
                    lh8Var2.c = true;
                    lh8Var2.b = false;
                    return;
                }
                return;
            case 25:
                zm8 zm8Var = (zm8) this.c;
                ul1 ul1Var = (ul1) this.d;
                int i31 = this.b;
                ov1 ov1Var = ul1Var.b;
                int i32 = ov1.Ed;
                ov1Var.Sa(i31);
                zm8Var.b(i31 == 1 || i31 == 13);
                return;
            case 26:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.d;
                int i33 = this.b;
                RectF rectF = ProfileActivity.Z6;
                gl.g(str5);
                if (i33 == profileActivity.X2) {
                    p31.b0(profileActivity).i(ve6.M0(2131753706, null)).j();
                    return;
                } else {
                    p31.b0(profileActivity).i(ve6.M0(2131743839, null)).j();
                    return;
                }
            case 27:
                ow8 ow8Var = (ow8) this.c;
                yc9 yc9Var = (yc9) this.d;
                int i34 = this.b;
                if (yc9Var.b() == i34 && ow8Var.e.V2 == i34 && yc9Var.f == 2) {
                    ow8Var.t(yc9Var, i34);
                    return;
                }
                return;
            case 28:
                bla blaVar = (bla) this.c;
                int i35 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                x1b x1bVar = blaVar.e;
                if (i35 != -1) {
                    int i36 = tL_starGiftCollection.collection_id;
                    int i37 = x1bVar.a;
                    int f = x1bVar.f(i36);
                    if (f != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) x1bVar.e.remove(f);
                        x1bVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = fg7.s1(i37).j1(x1bVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i37).sendRequest(deletestargiftcollection, null);
                    }
                    blaVar.f(true);
                    wnc wncVar = blaVar.n;
                    if (i35 < x1bVar.d().size()) {
                        i35++;
                    }
                    wncVar.e(-1, i35);
                    blaVar.o();
                    return;
                }
                return;
            default:
                a49.p((e) this.c, this.b + 1, (y39) this.d);
                return;
        }
    }

    public /* synthetic */ k95(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ k95(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
