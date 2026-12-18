// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tj7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        at3 at3Var = (at3) this.d;
        kj4 kj4Var = (kj4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        v18 f = v18.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(at3Var, iArr[i]);
        }
        kj4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        oh4 oh4Var = (oh4) this.c;
        int[] iArr = (int[]) this.d;
        TLMethod tLMethod = (TLMethod) this.e;
        xf xfVar = (xf) this.f;
        int k = qh4.k(oh4Var.a, this.b, tLMethod, new uf(xfVar, (byte) 25), 0);
        iArr[0] = k;
        if (k == 0) {
            qh4.e.postRunnable(new nh4(xfVar, (byte) 2), 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        lwc lwcVar;
        p25 p25Var;
        long j;
        p25 p25Var2;
        int i;
        t25 t25Var = (t25) this.c;
        int i2 = this.b;
        p25 p25Var3 = (p25) this.d;
        s25[] s25VarArr = (s25[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            t25Var.b.c = new o25(on6.M0(2131754284, null), on6.M0(2131754277, null), on6.M0(2131754272, null), on6.M0(2131748873, null), t25.o);
            lwcVar = t25Var.b.s(i2);
            try {
                u25 u25Var = t25Var.b;
                t25Var.m = (((p25) u25Var.e) == null || ((yh4) u25Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                pj4.g(th, true);
                p25Var = lwcVar == null ? (p25) lwcVar.c : (p25) t25Var.b.e;
                if (p25Var == null) {
                }
                if (g31.a) {
                }
                if (p25Var2 == null) {
                }
                Object[] objArr = new Object[s25VarArr.length];
                if (p25Var2 != null) {
                    while (i < s25VarArr.length) {
                    }
                }
                cm.f3(new zma(t25Var, p25Var2, r5, iArr, p25Var, s25VarArr, p25Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            lwcVar = null;
        }
        p25Var = lwcVar == null ? (p25) lwcVar.c : (p25) t25Var.b.e;
        if (p25Var == null) {
            j = elapsedRealtime;
            p25Var2 = p25Var;
        } else if (p25Var3 == null) {
            j = elapsedRealtime;
            p25Var2 = p25.l;
        } else {
            j = elapsedRealtime;
            p25Var2 = null;
        }
        if (g31.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(lwcVar == null ? " no change" : (lwcVar.a ? " full" : " incremental") + ", " + lwcVar.b + " rows read, " + (p25Var2.a.length + p25Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            pj4.b(sb.toString());
        }
        boolean z = p25Var2 == null && p25Var2 != p25Var3;
        Object[] objArr2 = new Object[s25VarArr.length];
        if (p25Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < s25VarArr.length; i++) {
                try {
                    s25VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    pj4.g(th3, true);
                }
            }
        }
        cm.f3(new zma(t25Var, p25Var2, z, iArr, p25Var, s25VarArr, p25Var3, objArr2));
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        u75 u75Var = (u75) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        yvc yvcVar = (yvc) this.f;
        long j = u75Var.V1;
        a75 a75Var = new a75(u75Var, yvcVar, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = u75Var.U1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = u75Var.U1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new f75(u75Var, context, this.b, starGift, j, a75Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ee eeVar = (ee) this.f;
        String str = LaunchActivity.G1;
        if (launchActivity.isFinishing()) {
            return;
        }
        if (tLObject == null || launchActivity.s0 == null) {
            ArrayList arrayList = launchActivity.a0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, launchActivity.b0);
            launchActivity.b0 = null;
            launchActivity.j0(true);
        } else {
            TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
            Bundle m = xv2.m("onlySelect", true);
            m.putString("importTitle", tL_messages_historyImportParsed.title);
            m.putBoolean("allowSwitchAccount", true);
            if (tL_messages_historyImportParsed.pm) {
                m.putInt("dialogsType", 12);
            } else if (tL_messages_historyImportParsed.group) {
                m.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = ep7.s1(i).q4.P3.f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (uri2.contains((String) it.next())) {
                        m.putInt("dialogsType", 12);
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    Iterator it2 = ep7.s1(i).q4.O3.f.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (uri2.contains((String) it2.next())) {
                            m.putInt("dialogsType", 11);
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        m.putInt("dialogsType", 13);
                    }
                }
            }
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
                PhotoViewer.q0().A(false, true);
            } else if (o.F() && o.u().Z) {
                o.u().l(false, true);
            }
            qtb.w();
            rk5 rk5Var = rk5.r5;
            if (rk5Var != null) {
                rk5Var.dismiss();
            }
            r7a r7aVar = r7a.T0;
            if (r7aVar != null) {
                r7aVar.dismiss();
            }
            if (cm.R1()) {
                launchActivity.s0.V(true, true);
                launchActivity.u0.V(true, true);
            }
            bp3 bp3Var = new bp3(m);
            bp3Var.H2 = launchActivity;
            ((ActionBarLayout) launchActivity.N()).T(bp3Var, !cm.R1() ? launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof iv6) : launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof iv6), false);
        }
        try {
            eeVar.dismiss();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    private final void f() {
        d51 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        xb6 xb6Var = (xb6) this.f;
        String str2 = LaunchActivity.G1;
        e eVar = (e) y40.g(1, launchActivity.h0);
        try {
            if (tLObject instanceof TL_chatlists.chatlist_ChatlistInvite) {
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = (TL_chatlists.chatlist_ChatlistInvite) tLObject;
                boolean z = chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite;
                if (z) {
                    TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInvite.chats;
                    arrayList = tL_chatlists_chatlistInvite.users;
                } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                    TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInviteAlready.chats;
                    arrayList = tL_chatlists_chatlistInviteAlready.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                ep7.s1(i).d4(arrayList2, false);
                ep7.s1(i).k4(arrayList, false);
                if (!z || !((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    jv4 jv4Var = new jv4(eVar, false);
                    jv4Var.S1 = -1;
                    jv4Var.W1 = "";
                    jv4Var.X1 = new ArrayList();
                    jv4Var.Z1 = "";
                    jv4Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    jv4Var.c2 = arrayList3;
                    jv4Var.t2 = -1;
                    jv4Var.w2 = -5;
                    jv4Var.R1 = str;
                    jv4Var.T1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        jv4Var.W1 = tL_textWithEntities.text;
                        jv4Var.X1 = tL_textWithEntities.entities;
                        jv4Var.Y1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        jv4Var.a2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        jv4Var.a2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        jv4Var.d2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        jv4Var.S1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                ko7 ko7Var = (ko7) arrayList4.get(i2);
                                if (ko7Var.a == jv4Var.S1) {
                                    jv4Var.W1 = ko7Var.b;
                                    jv4Var.X1 = ko7Var.c;
                                    jv4Var.Y1 = ko7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    jv4Var.V0();
                    eVar.showDialog(jv4Var);
                    xb6Var.run();
                    return;
                }
                b0 = d51.b0(eVar);
            } else {
                b0 = d51.b0(eVar);
            }
            xb6Var.run();
            return;
        } catch (Exception e) {
            pj4.g(e, true);
            return;
        }
        cyb.v(null, 2131747819, b0, null);
    }

    private final void g() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        xb6 xb6Var = (xb6) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.G1;
        ArrayList arrayList = launchActivity.h0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            xb6Var.run();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = on6.M0(R.string.AppName, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                eeVar.X = on6.M0(2131750641, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                eeVar.X = on6.M0(2131748761, null);
            } else {
                eeVar.X = on6.M0(2131748760, null);
            }
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            launchActivity.F0(alertDialog$Builder);
            return;
        }
        if (launchActivity.s0 == null || updates == null || updates.chats.isEmpty()) {
            return;
        }
        TLRPC.Chat chat = updates.chats.get(0);
        chat.left = false;
        chat.kicked = false;
        int i = this.b;
        ep7.s1(i).k4(updates.users, false);
        ep7.s1(i).d4(updates.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (arrayList.isEmpty() || ep7.s1(i).C(bundle, (e) y40.g(1, arrayList), null, null)) {
            zw1 zw1Var = new zw1(bundle);
            v18.f(i).k(v18.s, new Object[0]);
            ((ActionBarLayout) launchActivity.N()).T(zw1Var, false, true);
        }
    }

    private final void h() {
        ((bi6) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        dt6 dt6Var = (dt6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        pa5 pa5Var = new pa5();
        pa5Var.c = "inapp";
        pa5Var.b = str;
        arrayList.add(pa5Var.a());
        pj4.b("LoginBilling querying \"" + str + "\" product");
        yj0.h().o(arrayList, new zg(dt6Var, str, str2, str3, this.b));
    }

    private final void j() {
        cc7 cc7Var = (cc7) this.c;
        Pair pair = (Pair) this.d;
        cc7Var.b.i.O(((Integer) pair.first).intValue(), (sb7) pair.second, (im6) this.e, (k57) this.f, this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd A[Catch: all -> 0x0103, Exception -> 0x0106, TRY_ENTER, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2 A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa A[Catch: all -> 0x0103, Exception -> 0x0106, TRY_ENTER, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void k() {
        SQLitePreparedStatement sQLitePreparedStatement;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        sr7 sr7Var = (sr7) this.c;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        TL_feed.FeedPosition feedPosition = (TL_feed.FeedPosition) this.e;
        TL_feed.FeedPosition feedPosition2 = (TL_feed.FeedPosition) this.f;
        int i2 = 1;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer3 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        sQLitePreparedStatement2 = null;
        sQLitePreparedStatement2 = null;
        int i3 = 0;
        try {
            sr7Var.b.beginTransaction();
            try {
                sr7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = sr7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
                while (i3 < arrayList.size()) {
                    try {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                        if (message != null && message.peer_id != null) {
                            NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(message.getObjectSize());
                            try {
                                message.serializeToStream(nativeByteBuffer5);
                                executeFast.requery();
                                executeFast.bindInteger(1, i);
                                executeFast.bindInteger(2, i3);
                                executeFast.bindLong(3, ug7.B0(message));
                                executeFast.bindInteger(4, message.id);
                                executeFast.bindInteger(5, message.date);
                                executeFast.bindByteBuffer(6, nativeByteBuffer5);
                                executeFast.step();
                                nativeByteBuffer5.reuse();
                            } catch (Throwable th) {
                                nativeByteBuffer5.reuse();
                                throw th;
                            }
                        }
                        i3++;
                    } catch (Exception e) {
                        e = e;
                        i3 = 1;
                        sQLitePreparedStatement = null;
                        sQLitePreparedStatement2 = executeFast;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = null;
                    }
                }
                sQLitePreparedStatement = sr7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                try {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindInteger(1, i);
                    if (feedPosition != null) {
                        try {
                            if (feedPosition.peer != null) {
                                nativeByteBuffer = new NativeByteBuffer(feedPosition.getObjectSize());
                                try {
                                    feedPosition.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                                    if (feedPosition2 != null || feedPosition2.peer == null) {
                                        sQLitePreparedStatement.bindNull(3);
                                    } else {
                                        nativeByteBuffer2 = new NativeByteBuffer(feedPosition2.getObjectSize());
                                        try {
                                            feedPosition2.serializeToStream(nativeByteBuffer2);
                                            sQLitePreparedStatement.bindByteBuffer(3, nativeByteBuffer2);
                                            nativeByteBuffer4 = nativeByteBuffer2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            nativeByteBuffer3 = nativeByteBuffer;
                                            if (nativeByteBuffer3 != null) {
                                                nativeByteBuffer3.reuse();
                                            }
                                            if (nativeByteBuffer2 != null) {
                                                nativeByteBuffer2.reuse();
                                            }
                                            throw th;
                                        }
                                    }
                                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                                    sQLitePreparedStatement.step();
                                    if (nativeByteBuffer != null) {
                                        nativeByteBuffer.reuse();
                                    }
                                    if (nativeByteBuffer4 != null) {
                                        nativeByteBuffer4.reuse();
                                    }
                                    sr7Var.b.commitTransaction();
                                    if (executeFast != null) {
                                        executeFast.dispose();
                                    }
                                    sQLitePreparedStatement.dispose();
                                } catch (Throwable th4) {
                                    th = th4;
                                    nativeByteBuffer2 = nativeByteBuffer4;
                                    nativeByteBuffer3 = nativeByteBuffer;
                                    if (nativeByteBuffer3 != null) {
                                    }
                                    if (nativeByteBuffer2 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            nativeByteBuffer2 = null;
                            if (nativeByteBuffer3 != null) {
                            }
                            if (nativeByteBuffer2 != null) {
                            }
                            throw th;
                        }
                    }
                    sQLitePreparedStatement.bindNull(2);
                    nativeByteBuffer = null;
                    if (feedPosition2 != null) {
                    }
                    sQLitePreparedStatement.bindNull(3);
                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                    sQLitePreparedStatement.step();
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer4 != null) {
                    }
                    sr7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        sr7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                sr7Var.b.commitTransaction();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        i2 = i3;
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i2 != 0) {
                            try {
                                sr7Var.b.commitTransaction();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement2 = executeFast;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    if (i2 != 0) {
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                i3 = 1;
                sQLitePreparedStatement = null;
                sr7Var.p(e, true);
                if (sQLitePreparedStatement2 != null) {
                }
                if (sQLitePreparedStatement != null) {
                }
                if (i3 == 0) {
                }
            } catch (Throwable th8) {
                th = th8;
                sQLitePreparedStatement = null;
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th9) {
            th = th9;
            sQLitePreparedStatement = null;
            i2 = i3;
            if (sQLitePreparedStatement2 != null) {
            }
            if (sQLitePreparedStatement != null) {
            }
            if (i2 != 0) {
            }
            throw th;
        }
    }

    private final void l() {
        v18 v18Var = (v18) this.c;
        View view = (View) this.d;
        o18 o18Var = (o18) this.e;
        n18 n18Var = (n18) this.f;
        view.removeOnAttachStateChangeListener(o18Var);
        v18Var.n(n18Var, this.b);
    }

    private final void m() {
        bca bcaVar = (bca) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == bcaVar.I) {
            bcaVar.d = arrayList;
            bcaVar.e = arrayList2;
            bcaVar.L = arrayList3;
            bcaVar.f.f(arrayList, null);
            bcaVar.H = false;
            bcaVar.f();
            bcaVar.F();
        }
    }

    private final void n() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        yvc yvcVar = (yvc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            yvcVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = ztc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            v18.f(i).k(v18.r5, f);
            ep7.s1(i).y5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        yvcVar.a(null);
    }

    private final void o() {
        int i;
        z4b z4bVar = (z4b) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        ug7 ug7Var = (ug7) this.e;
        bf2 bf2Var = (bf2) this.f;
        int[] iArr = z4bVar.e;
        RLottieNative[] rLottieNativeArr = z4bVar.h1;
        if (z4bVar.Y0) {
            cm.f3(new x4b(z4bVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            i = this.b;
            if (i2 >= length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                int i3 = i2 == 0 ? 1 : i2 == 1 ? 8 : i2 == 2 ? 14 : i2 == 3 ? 20 : 2;
                if (i3 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    kj4.H(ztc.w0);
                    String y2 = cm.y2(kj4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(y2)) {
                        cm.f3(new y4b(document, i, ug7Var, bf2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(y2, iArr, null, null);
                        z4bVar.i1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            cm.f3(new x4b(z4bVar, (byte) 3));
        } else {
            cm.f3(new e59((Object) z4bVar, i, (Object) bf2Var, (byte) 15));
        }
    }

    private final void p() {
        f71 f71Var = (f71) this.c;
        jz0[] jz0VarArr = (jz0[]) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        f71Var.setLoading(false);
        jz0 jz0Var = jz0VarArr[0];
        if (jz0Var != null) {
            jz0Var.dismiss();
        }
        afb.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            d51.b0(S).V(Collections.singletonList(tLObject), on6.M0(2131744503, null), cm.V2(on6.a0(null, null, 2131744502, str)), null).k(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:240:0x05b2 A[Catch: Exception -> 0x0924, TryCatch #4 {Exception -> 0x0924, blocks: (B:227:0x054b, B:231:0x055b, B:233:0x0565, B:235:0x056b, B:236:0x056e, B:238:0x05ac, B:240:0x05b2, B:242:0x05b8, B:243:0x05bb, B:245:0x05c0, B:247:0x05c6, B:248:0x05c9, B:251:0x05d2, B:253:0x05dc, B:255:0x05ec, B:257:0x05f8, B:259:0x0604, B:262:0x064c, B:264:0x0652, B:265:0x0655, B:267:0x065e, B:268:0x0661, B:269:0x066b, B:272:0x0675, B:278:0x0688, B:280:0x068e, B:288:0x06bf, B:290:0x06c5, B:292:0x06e3, B:293:0x06f4, B:295:0x06f8, B:297:0x070f, B:298:0x0713, B:300:0x0719, B:301:0x071d, B:402:0x06ec, B:404:0x0614, B:406:0x0624, B:408:0x062e, B:410:0x0647, B:416:0x0574, B:418:0x057e, B:420:0x0584, B:421:0x0587, B:422:0x058b, B:424:0x0595, B:426:0x059b, B:428:0x05a1, B:429:0x05a4), top: B:226:0x054b }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05dc A[Catch: Exception -> 0x0924, TryCatch #4 {Exception -> 0x0924, blocks: (B:227:0x054b, B:231:0x055b, B:233:0x0565, B:235:0x056b, B:236:0x056e, B:238:0x05ac, B:240:0x05b2, B:242:0x05b8, B:243:0x05bb, B:245:0x05c0, B:247:0x05c6, B:248:0x05c9, B:251:0x05d2, B:253:0x05dc, B:255:0x05ec, B:257:0x05f8, B:259:0x0604, B:262:0x064c, B:264:0x0652, B:265:0x0655, B:267:0x065e, B:268:0x0661, B:269:0x066b, B:272:0x0675, B:278:0x0688, B:280:0x068e, B:288:0x06bf, B:290:0x06c5, B:292:0x06e3, B:293:0x06f4, B:295:0x06f8, B:297:0x070f, B:298:0x0713, B:300:0x0719, B:301:0x071d, B:402:0x06ec, B:404:0x0614, B:406:0x0624, B:408:0x062e, B:410:0x0647, B:416:0x0574, B:418:0x057e, B:420:0x0584, B:421:0x0587, B:422:0x058b, B:424:0x0595, B:426:0x059b, B:428:0x05a1, B:429:0x05a4), top: B:226:0x054b }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0675 A[Catch: Exception -> 0x0924, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0924, blocks: (B:227:0x054b, B:231:0x055b, B:233:0x0565, B:235:0x056b, B:236:0x056e, B:238:0x05ac, B:240:0x05b2, B:242:0x05b8, B:243:0x05bb, B:245:0x05c0, B:247:0x05c6, B:248:0x05c9, B:251:0x05d2, B:253:0x05dc, B:255:0x05ec, B:257:0x05f8, B:259:0x0604, B:262:0x064c, B:264:0x0652, B:265:0x0655, B:267:0x065e, B:268:0x0661, B:269:0x066b, B:272:0x0675, B:278:0x0688, B:280:0x068e, B:288:0x06bf, B:290:0x06c5, B:292:0x06e3, B:293:0x06f4, B:295:0x06f8, B:297:0x070f, B:298:0x0713, B:300:0x0719, B:301:0x071d, B:402:0x06ec, B:404:0x0614, B:406:0x0624, B:408:0x062e, B:410:0x0647, B:416:0x0574, B:418:0x057e, B:420:0x0584, B:421:0x0587, B:422:0x058b, B:424:0x0595, B:426:0x059b, B:428:0x05a1, B:429:0x05a4), top: B:226:0x054b }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0814 A[Catch: Exception -> 0x0954, TryCatch #3 {Exception -> 0x0954, blocks: (B:305:0x072e, B:306:0x0741, B:308:0x0747, B:310:0x0753, B:312:0x075d, B:314:0x076b, B:315:0x0771, B:317:0x0777, B:319:0x0781, B:321:0x078f, B:322:0x0793, B:324:0x0799, B:326:0x07a3, B:328:0x07b1, B:329:0x07b5, B:331:0x07bb, B:333:0x07c1, B:335:0x07cb, B:337:0x07d1, B:338:0x07d4, B:339:0x07d9, B:342:0x07e0, B:344:0x07e6, B:349:0x07f8, B:351:0x07fe, B:353:0x0814, B:360:0x0825, B:362:0x0831, B:364:0x086a, B:366:0x0881, B:367:0x0885, B:369:0x088b, B:370:0x088f, B:372:0x0899, B:373:0x08a5, B:375:0x08ab, B:376:0x08b5, B:380:0x08c2, B:382:0x08c8, B:384:0x08d4, B:386:0x090d, B:387:0x091a, B:346:0x07f4), top: B:304:0x072e }] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x05d0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e Q;
        boolean z;
        String lowerCase;
        xo6 xo6Var;
        int i;
        String str2;
        int i2;
        List<Address> fromLocationName;
        List<Address> fromLocationName2;
        HashSet hashSet;
        HashSet hashSet2;
        int i3;
        Locale locale;
        String str3;
        List<Address> list;
        HashSet hashSet3;
        List<Address> list2;
        HashSet hashSet4;
        int i4;
        String thoroughfare;
        Address address;
        boolean z2;
        StringBuilder sb;
        boolean z3;
        String countryName;
        HashSet hashSet5;
        StringBuilder sb2;
        boolean z4;
        StringBuilder sb3;
        boolean z5;
        String str4;
        int i5;
        final long j;
        long j2;
        long j3;
        str = "";
        long j4 = 0;
        Address address2 = null;
        int i6 = 0;
        switch (this.a) {
            case 0:
                ep7 ep7Var = (ep7) this.c;
                ha4 ha4Var = (ha4) this.d;
                ha4Var.b(ep7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                cm.f3(new dl7(ep7Var, ha4Var, (byte) 1));
                break;
            case 1:
                int i7 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.I1 && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    ig6 ig6Var = new ig6(11, i7, null, Q.getParentActivity(), Q);
                    ig6Var.o1(chat, arrayList, arrayList2, arrayList3, null);
                    ig6Var.show();
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                TLRPC.TL_help_support tL_help_support = (TLRPC.TL_help_support) this.d;
                ee eeVar = (ee) this.e;
                int i8 = this.b;
                e eVar = (e) this.f;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong("support_id2", tL_help_support.user.id);
                SerializedData serializedData = new SerializedData();
                tL_help_support.user.serializeToStream(serializedData);
                edit.putString("support_user", Base64.encodeToString(serializedData.toByteArray(), 0));
                edit.commit();
                serializedData.cleanup();
                try {
                    eeVar.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    pj4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(tL_help_support.user);
                sr7.a0(i8).q1(arrayList4, null, z, z);
                ep7.s1(i8).j4(tL_help_support.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tL_help_support.user.id);
                eVar.presentFragment(new zw1(bundle));
                break;
            case 3:
                ee[] eeVarArr = (ee[]) this.c;
                int[] iArr = (int[]) this.d;
                int i9 = this.b;
                ko1 ko1Var = (ko1) this.e;
                e eVar2 = (e) this.f;
                byte b = 0;
                ee eeVar2 = eeVarArr[0];
                if (eeVar2 != null) {
                    eeVar2.setOnCancelListener(new ag(iArr, i9, ko1Var, b));
                    eVar2.showDialog(eeVarArr[0]);
                    break;
                }
                break;
            case 4:
                o oVar = (o) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                String str5 = (String) this.f;
                int i10 = this.b;
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    Object obj = arrayList5.get(i11);
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) hashMap.get(obj);
                    if (obj instanceof TL_iv.RichText) {
                        TL_iv.RichText richText = (TL_iv.RichText) obj;
                        CharSequence z6 = o.z(oVar, oVar.y0[0].c.I, null, richText, richText, pageBlock, 1000);
                        if (!TextUtils.isEmpty(z6)) {
                            lowerCase = z6.toString().toLowerCase();
                        }
                        lowerCase = null;
                    } else {
                        if (obj instanceof String) {
                            lowerCase = ((String) obj).toLowerCase();
                        }
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        int i12 = 0;
                        while (true) {
                            int indexOf = lowerCase.indexOf(str5, i12);
                            if (indexOf >= 0) {
                                int length = str5.length() + indexOf;
                                if (indexOf == 0 || cm.L1(lowerCase.charAt(indexOf - 1))) {
                                    nx nxVar = new nx();
                                    nxVar.a = indexOf;
                                    nxVar.c = pageBlock;
                                    nxVar.b = obj;
                                    arrayList6.add(nxVar);
                                }
                                i12 = length;
                            }
                        }
                    }
                }
                cm.f3(new i17((Object) oVar, i10, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                xo6 xo6Var2 = (xo6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i13 = this.b;
                xo6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = xo6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = xo6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    i3 = 0;
                } catch (Exception unused) {
                }
                while (i3 < fromLocationName.size()) {
                    Address address3 = fromLocationName.get(i3);
                    Address address4 = (fromLocationName2 == null || i3 >= fromLocationName2.size()) ? address2 : fromLocationName2.get(i3);
                    if (address3.hasLatitude() && address3.hasLongitude()) {
                        list2 = fromLocationName;
                        double latitude = address3.getLatitude();
                        HashSet hashSet6 = hashSet2;
                        double longitude = address3.getLongitude();
                        locale = locale2;
                        StringBuilder sb4 = new StringBuilder();
                        str3 = str;
                        StringBuilder sb5 = new StringBuilder();
                        list = fromLocationName2;
                        StringBuilder sb6 = new StringBuilder();
                        String locality = address3.getLocality();
                        if (TextUtils.isEmpty(locality)) {
                            locality = address3.getAdminArea();
                        }
                        i = i13;
                        String str7 = locality;
                        if (address4 != null) {
                            try {
                                if (TextUtils.isEmpty(address4.getLocality())) {
                                    address4.getAdminArea();
                                }
                            } catch (Exception unused2) {
                                xo6Var = xo6Var2;
                            }
                        }
                        str2 = str6;
                        try {
                            thoroughfare = address3.getThoroughfare();
                            i4 = i3;
                        } catch (Exception unused3) {
                            xo6Var = xo6Var2;
                        }
                        if (TextUtils.isEmpty(thoroughfare)) {
                            address = address4;
                        } else {
                            address = address4;
                            if (!TextUtils.equals(thoroughfare, address3.getAdminArea())) {
                                if (sb6.length() > 0) {
                                    sb6.append(", ");
                                }
                                sb6.append(thoroughfare);
                                sb = sb6;
                                z2 = false;
                                if (TextUtils.isEmpty(str7)) {
                                    z3 = true;
                                } else {
                                    if (sb5.length() > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(str7);
                                    if (sb != null) {
                                        if (sb.length() > 0) {
                                            sb.append(", ");
                                        }
                                        sb.append(str7);
                                    }
                                    z3 = false;
                                }
                                boolean z7 = z2;
                                countryName = address3.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                    hashSet5 = hashSet;
                                    sb2 = sb;
                                    z4 = z3;
                                } else {
                                    sb2 = sb;
                                    z4 = z3;
                                    if ("US".equals(address3.getCountryCode()) || "AE".equals(address3.getCountryCode()) || ("GB".equals(address3.getCountryCode()) && "en".equals(locale.getLanguage()))) {
                                        String[] split = countryName.split(" ");
                                        int length2 = split.length;
                                        hashSet5 = hashSet;
                                        str4 = str3;
                                        int i14 = 0;
                                        while (i14 < length2) {
                                            int i15 = i14;
                                            String str8 = split[i15];
                                            if (str8.length() > 0) {
                                                i5 = length2;
                                                str4 = str4 + str8.charAt(0);
                                            } else {
                                                i5 = length2;
                                            }
                                            i14 = i15 + 1;
                                            length2 = i5;
                                        }
                                    } else {
                                        hashSet5 = hashSet;
                                        str4 = countryName;
                                    }
                                    if (sb5.length() > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(str4);
                                    if (sb4.length() > 0) {
                                        sb4.append(", ");
                                    }
                                    sb4.append(countryName);
                                }
                                if (xo6Var2.e) {
                                    StringBuilder sb7 = new StringBuilder();
                                    try {
                                        String addressLine = address3.getAddressLine(0);
                                        if (!TextUtils.isEmpty(addressLine)) {
                                            sb7.append(addressLine);
                                        }
                                    } catch (Exception unused4) {
                                    }
                                    if (sb7.length() > 0) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaVenue.geo = tL_geoPoint;
                                        tL_geoPoint.lat = latitude;
                                        tL_geoPoint._long = longitude;
                                        tL_messageMediaVenue.query_id = -1L;
                                        tL_messageMediaVenue.title = sb7.toString();
                                        tL_messageMediaVenue.icon = "pin";
                                        tL_messageMediaVenue.address = on6.M0(2131747208, null);
                                        arrayList7.add(tL_messageMediaVenue);
                                    }
                                    xo6Var = xo6Var2;
                                    hashSet4 = hashSet6;
                                } else {
                                    if (sb2 == null || sb2.length() <= 0) {
                                        xo6Var = xo6Var2;
                                        sb3 = sb4;
                                    } else {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                        TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                        tL_messageMediaVenue2.geo = tL_geoPoint2;
                                        tL_geoPoint2.lat = latitude;
                                        tL_geoPoint2._long = longitude;
                                        tL_messageMediaVenue2.query_id = -1L;
                                        tL_messageMediaVenue2.title = sb2.toString();
                                        tL_messageMediaVenue2.icon = "pin";
                                        tL_messageMediaVenue2.address = z7 ? on6.M0(2131747201, null) : on6.M0(2131747066, null);
                                        if (address != null) {
                                            TL_stories.TL_geoPointAddress tL_geoPointAddress = new TL_stories.TL_geoPointAddress();
                                            tL_messageMediaVenue2.geoAddress = tL_geoPointAddress;
                                            tL_geoPointAddress.country_iso2 = address.getCountryCode();
                                            String locality2 = address.getLocality();
                                            if (TextUtils.isEmpty(locality2)) {
                                                locality2 = address.getAdminArea();
                                            }
                                            if (TextUtils.isEmpty(locality2)) {
                                                locality2 = address.getSubAdminArea();
                                            }
                                            String adminArea = address.getAdminArea();
                                            StringBuilder sb8 = new StringBuilder();
                                            if (TextUtils.isEmpty(adminArea)) {
                                                xo6Var = xo6Var2;
                                                sb3 = sb4;
                                            } else {
                                                xo6Var = xo6Var2;
                                                try {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress2 = tL_messageMediaVenue2.geoAddress;
                                                    tL_geoPointAddress2.state = adminArea;
                                                    sb3 = sb4;
                                                    tL_geoPointAddress2.flags |= 1;
                                                } catch (Exception unused5) {
                                                }
                                            }
                                            if (!TextUtils.isEmpty(locality2)) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress3 = tL_messageMediaVenue2.geoAddress;
                                                tL_geoPointAddress3.city = locality2;
                                                tL_geoPointAddress3.flags |= 2;
                                            }
                                            if (!z7) {
                                                String thoroughfare2 = (TextUtils.equals(address.getThoroughfare(), str7) || TextUtils.equals(address.getThoroughfare(), address.getCountryName())) ? null : address.getThoroughfare();
                                                if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address.getSubLocality(), str7) && !TextUtils.equals(address.getSubLocality(), address.getCountryName())) {
                                                    thoroughfare2 = address.getSubLocality();
                                                }
                                                if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address.getLocality(), str7) && !TextUtils.equals(address.getLocality(), address.getCountryName())) {
                                                    thoroughfare2 = address.getLocality();
                                                }
                                                if (TextUtils.isEmpty(thoroughfare2) || TextUtils.equals(thoroughfare2, adminArea) || TextUtils.equals(thoroughfare2, address.getCountryName())) {
                                                    sb8 = null;
                                                } else {
                                                    if (sb8.length() > 0) {
                                                        sb8.append(", ");
                                                    }
                                                    sb8.append(thoroughfare2);
                                                }
                                                if (!TextUtils.isEmpty(sb8)) {
                                                    int i16 = 0;
                                                    while (true) {
                                                        String[] strArr = jp6.T;
                                                        if (i16 < 19) {
                                                            if (strArr[i16].equalsIgnoreCase(sb8.toString())) {
                                                                z5 = true;
                                                            } else {
                                                                i16++;
                                                            }
                                                        }
                                                    }
                                                }
                                                z5 = false;
                                                if (!TextUtils.isEmpty(sb8)) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress4 = tL_messageMediaVenue2.geoAddress;
                                                    tL_geoPointAddress4.flags |= 4;
                                                    tL_geoPointAddress4.street = sb8.toString();
                                                }
                                                if (!z5) {
                                                    arrayList7.add(tL_messageMediaVenue2);
                                                    if (arrayList7.size() >= i2) {
                                                        cm.f3(new i17((Object) xo6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            xo6Var = xo6Var2;
                                            sb3 = sb4;
                                        }
                                        z5 = false;
                                        if (!z5) {
                                        }
                                    }
                                    if (z4) {
                                        hashSet4 = hashSet6;
                                    } else {
                                        String sb9 = sb5.toString();
                                        hashSet4 = hashSet6;
                                        if (!hashSet4.contains(sb9)) {
                                            TLRPC.TL_messageMediaVenue tL_messageMediaVenue3 = new TLRPC.TL_messageMediaVenue();
                                            TLRPC.TL_geoPoint tL_geoPoint3 = new TLRPC.TL_geoPoint();
                                            tL_messageMediaVenue3.geo = tL_geoPoint3;
                                            tL_geoPoint3.lat = latitude;
                                            tL_geoPoint3._long = longitude;
                                            tL_messageMediaVenue3.query_id = -1L;
                                            tL_messageMediaVenue3.title = sb5.toString();
                                            tL_messageMediaVenue3.icon = "city";
                                            tL_messageMediaVenue3.emoji = jp6.b(address3.getCountryCode());
                                            hashSet4.add(tL_messageMediaVenue3.title);
                                            tL_messageMediaVenue3.address = on6.M0(2131747201, null);
                                            if (address != null) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress5 = new TL_stories.TL_geoPointAddress();
                                                tL_messageMediaVenue3.geoAddress = tL_geoPointAddress5;
                                                tL_geoPointAddress5.country_iso2 = address.getCountryCode();
                                                String locality3 = address.getLocality();
                                                if (TextUtils.isEmpty(locality3)) {
                                                    locality3 = address.getAdminArea();
                                                }
                                                if (TextUtils.isEmpty(locality3)) {
                                                    locality3 = address.getSubAdminArea();
                                                }
                                                String adminArea2 = address.getAdminArea();
                                                if (!TextUtils.isEmpty(adminArea2)) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress6 = tL_messageMediaVenue3.geoAddress;
                                                    tL_geoPointAddress6.state = adminArea2;
                                                    tL_geoPointAddress6.flags |= 1;
                                                }
                                                if (!TextUtils.isEmpty(locality3)) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress7 = tL_messageMediaVenue3.geoAddress;
                                                    tL_geoPointAddress7.city = locality3;
                                                    tL_geoPointAddress7.flags |= 2;
                                                }
                                            }
                                            arrayList7.add(tL_messageMediaVenue3);
                                            if (arrayList7.size() >= i2) {
                                                cm.f3(new i17((Object) xo6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                            }
                                        }
                                    }
                                    if (sb3.length() > 0) {
                                        hashSet3 = hashSet5;
                                        if (hashSet3.contains(sb3.toString())) {
                                            continue;
                                        } else {
                                            TLRPC.TL_messageMediaVenue tL_messageMediaVenue4 = new TLRPC.TL_messageMediaVenue();
                                            TLRPC.TL_geoPoint tL_geoPoint4 = new TLRPC.TL_geoPoint();
                                            tL_messageMediaVenue4.geo = tL_geoPoint4;
                                            tL_geoPoint4.lat = latitude;
                                            tL_geoPoint4._long = longitude;
                                            tL_messageMediaVenue4.query_id = -1L;
                                            tL_messageMediaVenue4.title = sb3.toString();
                                            tL_messageMediaVenue4.icon = "country";
                                            tL_messageMediaVenue4.emoji = jp6.b(address3.getCountryCode());
                                            hashSet3.add(tL_messageMediaVenue4.title);
                                            tL_messageMediaVenue4.address = on6.M0(2131751713, null);
                                            if (address != null) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                tL_geoPointAddress8.country_iso2 = address.getCountryCode();
                                            }
                                            arrayList7.add(tL_messageMediaVenue4);
                                            if (arrayList7.size() >= i2) {
                                                cm.f3(new i17((Object) xo6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                            }
                                        }
                                    }
                                }
                                hashSet3 = hashSet5;
                            }
                        }
                        String subLocality = address3.getSubLocality();
                        if (TextUtils.isEmpty(subLocality)) {
                            String locality4 = address3.getLocality();
                            if (TextUtils.isEmpty(locality4) || TextUtils.equals(locality4, str7)) {
                                z2 = true;
                                sb = null;
                                if (TextUtils.isEmpty(str7)) {
                                }
                                boolean z72 = z2;
                                countryName = address3.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                }
                                if (xo6Var2.e) {
                                }
                                hashSet3 = hashSet5;
                            } else {
                                if (sb6.length() > 0) {
                                    sb6.append(", ");
                                }
                                sb6.append(locality4);
                            }
                        } else {
                            if (sb6.length() > 0) {
                                sb6.append(", ");
                            }
                            sb6.append(subLocality);
                        }
                        sb = sb6;
                        z2 = false;
                        if (TextUtils.isEmpty(str7)) {
                        }
                        boolean z722 = z2;
                        countryName = address3.getCountryName();
                        if (TextUtils.isEmpty(countryName)) {
                        }
                        if (xo6Var2.e) {
                        }
                        hashSet3 = hashSet5;
                    } else {
                        locale = locale2;
                        str3 = str;
                        list = fromLocationName2;
                        hashSet3 = hashSet;
                        list2 = fromLocationName;
                        hashSet4 = hashSet2;
                        xo6Var = xo6Var2;
                        i = i13;
                        str2 = str6;
                        i4 = i3;
                    }
                    i3 = i4 + 1;
                    fromLocationName = list2;
                    hashSet2 = hashSet4;
                    hashSet = hashSet3;
                    locale2 = locale;
                    str = str3;
                    fromLocationName2 = list;
                    str6 = str2;
                    i13 = i;
                    xo6Var2 = xo6Var;
                    address2 = null;
                }
                xo6Var = xo6Var2;
                i = i13;
                str2 = str6;
                cm.f3(new i17((Object) xo6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i17 = this.b;
                HashSet hashSet7 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ep7.s1(i17).k4(updates.users, false);
                    ep7.s1(i17).d4(updates.chats, false);
                    ArrayList z0 = ep7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    while (i6 < size2) {
                        Object obj2 = z0.get(i6);
                        i6++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj2).call;
                    }
                    if (LaunchActivity.L1 != null && groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        u5d.g(LaunchActivity.L1, i17, tL_inputGroupCall, false, groupCall, hashSet7);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ep7.s1(i17).k4(groupcall.users, false);
                    ep7.s1(i17).d4(groupcall.chats, false);
                    if (LaunchActivity.L1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        u5d.g(LaunchActivity.L1, i17, tL_inputGroupCall2, false, groupCall2, hashSet7);
                        break;
                    }
                } else if (tL_error != null) {
                    d51.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                xf0 xf0Var = (xf0) this.d;
                xf0 xf0Var2 = (xf0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    TLRPC.User X1 = ep7.s1(i18).X1(Long.valueOf(jArr[0]));
                    ld0 ld0Var = new ld0((f6c) null);
                    ld0Var.q(X1);
                    xf0Var.g(X1, ld0Var);
                } else {
                    TLRPC.Chat M0 = ep7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    ld0 ld0Var2 = new ld0((f6c) null);
                    ld0Var2.p(M0);
                    xf0Var.g(M0, ld0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User X12 = ep7.s1(i18).X1(Long.valueOf(jArr[0]));
                    if (xf0Var2 != null) {
                        ld0 ld0Var3 = new ld0((f6c) null);
                        ld0Var3.q(X12);
                        xf0Var2.g(X12, ld0Var3);
                    }
                    if (textView != null) {
                        textView.setText(muc.r(X12));
                        break;
                    }
                } else {
                    TLRPC.Chat M02 = ep7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    if (xf0Var2 != null) {
                        ld0 ld0Var4 = new ld0((f6c) null);
                        ld0Var4.p(M02);
                        xf0Var2.g(M02, ld0Var4);
                    }
                    if (textView != null) {
                        textView.setText(M02 != null ? M02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((zw1) this.c).E9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (TL_account.getWebPagePreview) this.f);
                break;
            case 9:
                jw1 jw1Var = (jw1) this.c;
                fs1 fs1Var = (fs1) this.d;
                fs1Var.b = jw1Var.a.getMessagesController().r0(-((TLRPC.Chat) this.e).id, this.b, new ew1(jw1Var, fs1Var, (zw1) this.f));
                break;
            case 10:
                jw1 jw1Var2 = (jw1) this.c;
                int i19 = this.b;
                ug7 ug7Var = (ug7) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                zw1 zw1Var = jw1Var2.a;
                zw1Var.xb(i19, ug7Var.f1(), true, ug7.B0(ug7Var.k) == zw1Var.g7 ? 1 : 0, true, 0, num, bArr, new tv1(jw1Var2, ug7Var, (byte) 1));
                break;
            case 11:
                ((wj3) this.c).V0((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final ar3 ar3Var = (ar3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                tq3 tq3Var = ar3Var.n0;
                ArrayList arrayList11 = ar3Var.z0;
                int i21 = ar3Var.w0;
                ar3Var.H0--;
                if (i20 == ar3Var.h0) {
                    ar3Var.j0 = i20;
                    if (ar3Var.i0 != i20) {
                        tq3Var.b();
                    }
                    if (ar3Var.k0 != i20) {
                        ar3Var.M.clear();
                    }
                    ar3Var.R = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!ar3Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    boolean z8 = true;
                    int size3 = arrayList11.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) obj3;
                            ep7.s1(i21).j4(user, z8, false);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            ep7.s1(i21).b4(chat2, z8);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                ep7.s1(i21).g4((TLRPC.EncryptedChat) obj3, z8);
                            }
                            j = j4;
                        }
                        if (j == j4 || ((TLRPC.Dialog) ep7.s1(i21).W.f(j)) != null) {
                            j2 = j4;
                            j3 = j;
                        } else {
                            sr7 a0 = sr7.a0(i21);
                            j2 = j4;
                            j3 = j;
                            a0.a.b(new uq7(a0, j3, new lr7() { // from class: rq3
                                @Override // lr7
                                public final void a(int i24) {
                                    int i25 = ar3.this.w0;
                                    if (i24 != -1) {
                                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                        long j5 = j;
                                        tL_dialog.id = j5;
                                        if (i24 != 0) {
                                            tL_dialog.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof TLRPC.Chat) {
                                            tL_dialog.flags = dg2.T((TLRPC.Chat) obj4) ? 1 : 0;
                                        }
                                        ep7.s1(i25).W.k(j5, tL_dialog);
                                        ep7.s1(i25).y.add(tL_dialog);
                                        ep7.s1(i25).i5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (ar3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            ko3 ko3Var = ar3Var.Y;
                            boolean z9 = ko3Var != null && ko3Var.a() == j3;
                            int i24 = 0;
                            while (true) {
                                if (z9) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (i24 < size3) {
                                    zq3 zq3Var = (zq3) arrayList11.get(i24);
                                    if (zq3Var != null && zq3Var.c == j3) {
                                        z9 = true;
                                    }
                                    i24++;
                                }
                            }
                        }
                        z8 = true;
                        i23++;
                        j4 = j2;
                    }
                    ep7.s1(i21).k4(arrayList10, z8);
                    ar3Var.s = arrayList8;
                    ar3Var.K = arrayList9;
                    tq3Var.f(arrayList8, arrayList11);
                    ar3Var.f();
                    ko3 ko3Var2 = ar3Var.Y;
                    if (ko3Var2 != null) {
                        ko3Var2.d(ar3Var.H0 > 0 ? z8 : false, z8);
                        ar3Var.Y.c();
                        break;
                    }
                }
                break;
            case 13:
                a();
                break;
            case 14:
                b();
                break;
            case 15:
                c();
                break;
            case 16:
                d();
                break;
            case 17:
                e();
                break;
            case 18:
                f();
                break;
            case 19:
                g();
                break;
            case 20:
                h();
                break;
            case 21:
                i();
                break;
            case 22:
                j();
                break;
            case 23:
                k();
                break;
            case 24:
                l();
                break;
            case 25:
                m();
                break;
            case 26:
                n();
                break;
            case 27:
                o();
                break;
            case 28:
                p();
                break;
            default:
                dlb dlbVar = (dlb) this.c;
                int i25 = this.b;
                List list3 = (List) this.d;
                ArrayList arrayList12 = (ArrayList) this.e;
                np8 np8Var = (np8) this.f;
                if (dlbVar.M != null && !dlbVar.H) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / dlbVar.M.getWidth(), 1.0f / dlbVar.M.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i25);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i26 = (i25 / 90) % 2;
                    Bitmap bitmap = dlbVar.M;
                    if (i26 != 0) {
                        matrix.postScale(bitmap.getHeight(), dlbVar.M.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), dlbVar.M.getHeight());
                    }
                    if (list3.isEmpty()) {
                        alb albVar = new alb(dlbVar);
                        albVar.h.set(0.0f, 0.0f, dlbVar.M.getWidth(), dlbVar.M.getHeight());
                        albVar.i.set(albVar.h);
                        matrix.mapRect(albVar.i);
                        albVar.c = i25;
                        Bitmap e2 = dlbVar.e(0, 0, dlbVar.M, false);
                        albVar.d = e2;
                        if (e2 == null) {
                            pj4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            break;
                        } else {
                            albVar.f = albVar.g();
                            dlb.d(albVar, dlbVar.a0, dlbVar.b0);
                            dlbVar.S = albVar.j;
                            dlbVar.T = albVar.k;
                            arrayList12.add(albVar);
                            cm.f3(new r9b((Object) dlbVar, (Object) arrayList12, (Object) np8Var, (Object) albVar, (byte) 7));
                            dlbVar.I = albVar;
                            dlbVar.H = true;
                            dlbVar.y = false;
                            break;
                        }
                    } else {
                        for (int i27 = 0; i27 < list3.size(); i27++) {
                            clb clbVar = (clb) list3.get(i27);
                            alb albVar2 = new alb(dlbVar);
                            albVar2.h.set(clbVar.b, clbVar.c, r12 + clbVar.d, r14 + clbVar.e);
                            albVar2.i.set(albVar2.h);
                            matrix.mapRect(albVar2.i);
                            albVar2.c = i25;
                            Bitmap e3 = dlbVar.e(clbVar.b, clbVar.c, clbVar.a, false);
                            albVar2.d = e3;
                            if (e3 != null) {
                                albVar2.f = albVar2.g();
                                dlb.d(albVar2, dlbVar.a0, dlbVar.b0);
                                dlbVar.S = albVar2.j;
                                dlbVar.T = albVar2.k;
                                arrayList12.add(albVar2);
                            }
                        }
                        dlbVar.I = null;
                        dlbVar.H = true;
                        dlbVar.y = false;
                        cm.f3(new gab((Object) dlbVar, (Object) arrayList12, (byte) 12));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ tj7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ tj7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ tj7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ tj7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
