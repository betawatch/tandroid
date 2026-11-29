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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o97(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        egc egcVar;
        nv4 nv4Var;
        long j;
        nv4 nv4Var2;
        int i;
        rv4 rv4Var = (rv4) this.c;
        int i2 = this.b;
        nv4 nv4Var3 = (nv4) this.d;
        qv4[] qv4VarArr = (qv4[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            rv4Var.b.c = new mv4(nd6.M0(2131754260, null), nd6.M0(2131754253, null), nd6.M0(2131754248, null));
            egcVar = rv4Var.b.s(i2);
            try {
                sv4 sv4Var = rv4Var.b;
                rv4Var.m = (((nv4) sv4Var.e) == null || ((pb4) sv4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                fd4.g(th, true);
                nv4Var = egcVar == null ? (nv4) egcVar.c : (nv4) rv4Var.b.e;
                if (nv4Var == null) {
                }
                if (f21.a) {
                }
                if (nv4Var2 == null) {
                }
                Object[] objArr = new Object[qv4VarArr.length];
                if (nv4Var2 != null) {
                    while (i < qv4VarArr.length) {
                    }
                }
                hm.c3(new v8a(rv4Var, nv4Var2, r5, iArr, nv4Var, qv4VarArr, nv4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            egcVar = null;
        }
        nv4Var = egcVar == null ? (nv4) egcVar.c : (nv4) rv4Var.b.e;
        if (nv4Var == null) {
            j = elapsedRealtime;
            nv4Var2 = nv4Var;
        } else if (nv4Var3 == null) {
            j = elapsedRealtime;
            nv4Var2 = nv4.l;
        } else {
            j = elapsedRealtime;
            nv4Var2 = null;
        }
        if (f21.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(egcVar == null ? " no change" : (egcVar.a ? " full" : " incremental") + ", " + egcVar.b + " rows read, " + (nv4Var2.a.length + nv4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            fd4.b(sb.toString());
        }
        boolean z = nv4Var2 == null && nv4Var2 != nv4Var3;
        Object[] objArr2 = new Object[qv4VarArr.length];
        if (nv4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < qv4VarArr.length; i++) {
                try {
                    qv4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    fd4.g(th3, true);
                }
            }
        }
        hm.c3(new v8a(rv4Var, nv4Var2, z, iArr, nv4Var, qv4VarArr, nv4Var3, objArr2));
    }

    private final void b() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ie ieVar = (ie) this.f;
        String str = LaunchActivity.C1;
        if (launchActivity.isFinishing()) {
            return;
        }
        if (tLObject == null || launchActivity.p0 == null) {
            ArrayList arrayList = launchActivity.X;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.X = arrayList;
            }
            arrayList.add(0, launchActivity.Y);
            launchActivity.Y = null;
            launchActivity.j0(true);
        } else {
            TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
            Bundle l = ht2.l("onlySelect", true);
            l.putString("importTitle", tL_messages_historyImportParsed.title);
            l.putBoolean("allowSwitchAccount", true);
            if (tL_messages_historyImportParsed.pm) {
                l.putInt("dialogsType", 12);
            } else if (tL_messages_historyImportParsed.group) {
                l.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = ye7.t1(i).m4.N3.f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (uri2.contains((String) it.next())) {
                        l.putInt("dialogsType", 12);
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    Iterator it2 = ye7.t1(i).m4.M3.f.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (uri2.contains((String) it2.next())) {
                            l.putInt("dialogsType", 11);
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        l.putInt("dialogsType", 13);
                    }
                }
            }
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                PhotoViewer.r0().z(false, true);
            } else if (o.F() && o.u().W) {
                o.u().l(false, true);
            }
            seb.w();
            db5 db5Var = db5.s5;
            if (db5Var != null) {
                db5Var.dismiss();
            }
            wt9 wt9Var = wt9.Q0;
            if (wt9Var != null) {
                wt9Var.dismiss();
            }
            if (hm.O1()) {
                launchActivity.p0.W(true, true);
                launchActivity.r0.W(true, true);
            }
            bl3 bl3Var = new bl3(l);
            bl3Var.E2 = launchActivity;
            ((ActionBarLayout) launchActivity.N()).U(bl3Var, !hm.O1() ? launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof fl6) : launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof fl6), false);
        }
        try {
            ieVar.dismiss();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    private final void c() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        hi5 hi5Var = (hi5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            hi5Var.run();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = nd6.M0(R.string.AppName, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                ieVar.U = nd6.M0(2131750615, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                ieVar.U = nd6.M0(2131748798, null);
            } else {
                ieVar.U = nd6.M0(2131748797, null);
            }
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            launchActivity.F0(alertDialog$Builder);
            return;
        }
        if (launchActivity.p0 == null || updates == null || updates.chats.isEmpty()) {
            return;
        }
        TLRPC.Chat chat = updates.chats.get(0);
        chat.left = false;
        chat.kicked = false;
        int i = this.b;
        ye7.t1(i).k4(updates.users, false);
        ye7.t1(i).d4(updates.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (arrayList.isEmpty() || ye7.t1(i).C(bundle, (e) b10.g(1, arrayList), null, null)) {
            zv1 zv1Var = new zv1(bundle);
            op7.f(i).k(op7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.N()).U(zv1Var, false, true);
        }
    }

    private final void d() {
        d41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        hi5 hi5Var = (hi5) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) b10.g(1, launchActivity.e0);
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
                ye7.t1(i).d4(arrayList2, false);
                ye7.t1(i).k4(arrayList, false);
                if (!z || !((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    so4 so4Var = new so4(eVar, false);
                    so4Var.T1 = -1;
                    so4Var.X1 = "";
                    so4Var.Y1 = new ArrayList();
                    so4Var.a2 = "";
                    so4Var.c2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    so4Var.d2 = arrayList3;
                    so4Var.u2 = -1;
                    so4Var.x2 = -5;
                    so4Var.S1 = str;
                    so4Var.U1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        so4Var.X1 = tL_textWithEntities.text;
                        so4Var.Y1 = tL_textWithEntities.entities;
                        so4Var.Z1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        so4Var.b2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        so4Var.b2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        so4Var.e2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        so4Var.T1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().G0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                ee7 ee7Var = (ee7) arrayList4.get(i2);
                                if (ee7Var.a == so4Var.T1) {
                                    so4Var.X1 = ee7Var.b;
                                    so4Var.Y1 = ee7Var.c;
                                    so4Var.Z1 = ee7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    so4Var.b1();
                    eVar.showDialog(so4Var);
                    hi5Var.run();
                    return;
                }
                b0 = d41.b0(eVar);
            } else {
                b0 = d41.b0(eVar);
            }
            hi5Var.run();
            return;
        } catch (Exception e) {
            fd4.g(e, true);
            return;
        }
        yqb.x(null, 2131747908, b0, null);
    }

    private final void e() {
        ((c86) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void f() {
        bj6 bj6Var = (bj6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        j5 j5Var = new j5();
        j5Var.b = "inapp";
        j5Var.a = str;
        arrayList.add(j5Var.a());
        fd4.b("LoginBilling querying \"" + str + "\" product");
        dj0.h().o(arrayList, new eh(bj6Var, str, str2, str3, this.b));
    }

    private final void g() {
        c27 c27Var = (c27) this.c;
        Pair pair = (Pair) this.d;
        c27Var.b.i.O(((Integer) pair.first).intValue(), (s17) pair.second, (ic6) this.e, (hv6) this.f, this.b);
    }

    private final void h() {
        op7 op7Var = (op7) this.c;
        View view = (View) this.d;
        hp7 hp7Var = (hp7) this.e;
        gp7 gp7Var = (gp7) this.f;
        view.removeOnAttachStateChangeListener(hp7Var);
        op7Var.n(gp7Var, this.b);
    }

    private final void i() {
        dy9 dy9Var = (dy9) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == dy9Var.F) {
            dy9Var.d = arrayList;
            dy9Var.e = arrayList2;
            dy9Var.I = arrayList3;
            dy9Var.f.f(arrayList, null);
            dy9Var.E = false;
            dy9Var.f();
            dy9Var.F();
        }
    }

    private final void j() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        rfc rfcVar = (rfc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            rfcVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = aec.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            op7.f(i).k(op7.p5, f);
            ye7.t1(i).y5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        rfcVar.a(null);
    }

    private final void k() {
        int i;
        hqa hqaVar = (hqa) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        s67 s67Var = (s67) this.e;
        bd2 bd2Var = (bd2) this.f;
        int[] iArr = hqaVar.e;
        RLottieNative[] rLottieNativeArr = hqaVar.g1;
        if (hqaVar.X0) {
            hm.c3(new fqa(hqaVar, (byte) 2));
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
                    ad4.G(aec.t0);
                    String v2 = hm.v2(ad4.J(document, null, true, true), 0);
                    if (TextUtils.isEmpty(v2)) {
                        hm.c3(new gqa(document, i, s67Var, bd2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(v2, iArr, null, null);
                        hqaVar.h1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            hm.c3(new fqa(hqaVar, (byte) 3));
        } else {
            hm.c3(new p59((Object) hqaVar, i, (Object) bd2Var, (byte) 11));
        }
    }

    private final void l() {
        c61 c61Var = (c61) this.c;
        my0[] my0VarArr = (my0[]) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        c61Var.setLoading(false);
        my0 my0Var = my0VarArr[0];
        if (my0Var != null) {
            my0Var.dismiss();
        }
        e0b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            d41.b0(S).V(Collections.singletonList(tLObject), nd6.M0(2131744604, null), hm.S2(nd6.a0(null, null, 2131744603, str)), null).k(false);
        }
    }

    private final void m() {
        h6b h6bVar = (h6b) this.c;
        int i = this.b;
        List list = (List) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        nc8 nc8Var = (nc8) this.f;
        if (h6bVar.J == null || h6bVar.E) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f / h6bVar.J.getWidth(), 1.0f / h6bVar.J.getHeight());
        matrix.postTranslate(-0.5f, -0.5f);
        matrix.postRotate(i);
        matrix.postTranslate(0.5f, 0.5f);
        int i2 = (i / 90) % 2;
        Bitmap bitmap = h6bVar.J;
        if (i2 != 0) {
            matrix.postScale(bitmap.getHeight(), h6bVar.J.getWidth());
        } else {
            matrix.postScale(bitmap.getWidth(), h6bVar.J.getHeight());
        }
        byte b = 1;
        if (list.isEmpty()) {
            e6b e6bVar = new e6b(h6bVar);
            e6bVar.h.set(0.0f, 0.0f, h6bVar.J.getWidth(), h6bVar.J.getHeight());
            e6bVar.i.set(e6bVar.h);
            matrix.mapRect(e6bVar.i);
            e6bVar.c = i;
            Bitmap e = h6bVar.e(0, 0, h6bVar.J, false);
            e6bVar.d = e;
            if (e == null) {
                fd4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                return;
            }
            e6bVar.f = e6bVar.g();
            h6b.d(e6bVar, h6bVar.U, h6bVar.V);
            h6bVar.P = e6bVar.j;
            h6bVar.Q = e6bVar.k;
            arrayList.add(e6bVar);
            hm.c3(new gwa((Object) h6bVar, arrayList, (Object) nc8Var, (Object) e6bVar, (byte) 4));
            h6bVar.F = e6bVar;
            h6bVar.E = true;
            h6bVar.y = false;
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            g6b g6bVar = (g6b) list.get(i3);
            e6b e6bVar2 = new e6b(h6bVar);
            e6bVar2.h.set(g6bVar.b, g6bVar.c, r10 + g6bVar.d, r12 + g6bVar.e);
            e6bVar2.i.set(e6bVar2.h);
            matrix.mapRect(e6bVar2.i);
            e6bVar2.c = i;
            Bitmap e2 = h6bVar.e(g6bVar.b, g6bVar.c, g6bVar.a, false);
            e6bVar2.d = e2;
            if (e2 != null) {
                e6bVar2.f = e6bVar2.g();
                h6b.d(e6bVar2, h6bVar.U, h6bVar.V);
                h6bVar.P = e6bVar2.j;
                h6bVar.Q = e6bVar2.k;
                arrayList.add(e6bVar2);
            }
        }
        h6bVar.F = null;
        h6bVar.E = true;
        h6bVar.y = false;
        hm.c3(new e5b(h6bVar, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0593 A[Catch: Exception -> 0x0902, TryCatch #4 {Exception -> 0x0902, blocks: (B:252:0x053c, B:254:0x0546, B:256:0x054c, B:257:0x054f, B:259:0x058d, B:261:0x0593, B:263:0x0599, B:264:0x059c, B:266:0x05a1, B:268:0x05a7, B:269:0x05aa, B:272:0x05b4, B:274:0x05be, B:276:0x05ce, B:278:0x05da, B:280:0x05e6, B:283:0x062e, B:285:0x0634, B:286:0x0637, B:288:0x0640, B:289:0x0643, B:290:0x064d, B:293:0x0657, B:299:0x066a, B:301:0x0670, B:309:0x06a1, B:311:0x06a7, B:425:0x05f6, B:427:0x0606, B:429:0x0610, B:431:0x0629, B:437:0x0555, B:439:0x055f, B:441:0x0565, B:442:0x0568, B:443:0x056c, B:445:0x0576, B:447:0x057c, B:449:0x0582, B:450:0x0585), top: B:251:0x053c }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05be A[Catch: Exception -> 0x0902, TryCatch #4 {Exception -> 0x0902, blocks: (B:252:0x053c, B:254:0x0546, B:256:0x054c, B:257:0x054f, B:259:0x058d, B:261:0x0593, B:263:0x0599, B:264:0x059c, B:266:0x05a1, B:268:0x05a7, B:269:0x05aa, B:272:0x05b4, B:274:0x05be, B:276:0x05ce, B:278:0x05da, B:280:0x05e6, B:283:0x062e, B:285:0x0634, B:286:0x0637, B:288:0x0640, B:289:0x0643, B:290:0x064d, B:293:0x0657, B:299:0x066a, B:301:0x0670, B:309:0x06a1, B:311:0x06a7, B:425:0x05f6, B:427:0x0606, B:429:0x0610, B:431:0x0629, B:437:0x0555, B:439:0x055f, B:441:0x0565, B:442:0x0568, B:443:0x056c, B:445:0x0576, B:447:0x057c, B:449:0x0582, B:450:0x0585), top: B:251:0x053c }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0657 A[Catch: Exception -> 0x0902, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0902, blocks: (B:252:0x053c, B:254:0x0546, B:256:0x054c, B:257:0x054f, B:259:0x058d, B:261:0x0593, B:263:0x0599, B:264:0x059c, B:266:0x05a1, B:268:0x05a7, B:269:0x05aa, B:272:0x05b4, B:274:0x05be, B:276:0x05ce, B:278:0x05da, B:280:0x05e6, B:283:0x062e, B:285:0x0634, B:286:0x0637, B:288:0x0640, B:289:0x0643, B:290:0x064d, B:293:0x0657, B:299:0x066a, B:301:0x0670, B:309:0x06a1, B:311:0x06a7, B:425:0x05f6, B:427:0x0606, B:429:0x0610, B:431:0x0629, B:437:0x0555, B:439:0x055f, B:441:0x0565, B:442:0x0568, B:443:0x056c, B:445:0x0576, B:447:0x057c, B:449:0x0582, B:450:0x0585), top: B:251:0x053c }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x07f8 A[Catch: Exception -> 0x0934, TryCatch #3 {Exception -> 0x0934, blocks: (B:314:0x06bd, B:316:0x06ca, B:317:0x06d9, B:319:0x06dd, B:321:0x06f4, B:322:0x06f8, B:324:0x06fe, B:325:0x0702, B:327:0x0711, B:328:0x0724, B:330:0x072a, B:332:0x0736, B:334:0x0740, B:336:0x074e, B:337:0x0754, B:339:0x075a, B:341:0x0764, B:343:0x0772, B:344:0x0776, B:346:0x077c, B:348:0x0786, B:350:0x0794, B:351:0x0798, B:353:0x079e, B:355:0x07a4, B:357:0x07ae, B:359:0x07b4, B:360:0x07b7, B:361:0x07bc, B:364:0x07c3, B:366:0x07c9, B:371:0x07dc, B:373:0x07e2, B:375:0x07f8, B:382:0x080d, B:384:0x0817, B:386:0x0850, B:388:0x0867, B:389:0x086b, B:391:0x0871, B:392:0x0875, B:394:0x087f, B:395:0x0889, B:397:0x088f, B:398:0x0899, B:401:0x08a2, B:403:0x08a8, B:405:0x08b2, B:407:0x08eb, B:408:0x08f8, B:368:0x07d8, B:421:0x06d2), top: B:313:0x06bd }] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x05b1  */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v101 */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v108 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [int] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r9v21, types: [ky9, tm3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e Q;
        boolean z;
        String lowerCase;
        ve6 ve6Var;
        int i;
        String str2;
        int i2;
        List<Address> fromLocationName;
        List<Address> fromLocationName2;
        HashSet hashSet;
        HashSet hashSet2;
        int i3;
        byte b;
        Address address;
        Locale locale;
        String str3;
        List<Address> list;
        byte b2;
        List<Address> list2;
        int i4;
        byte b3;
        byte b4;
        String countryName;
        byte b5;
        byte b6;
        StringBuilder sb;
        StringBuilder sb2;
        Address address2;
        byte b7;
        String str4;
        int i5;
        final long j;
        boolean z2;
        long j2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        str = "";
        byte b8 = 2;
        long j3 = 0;
        Address address3 = null;
        byte b9 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ye7 ye7Var = (ye7) this.c;
                r54 r54Var = (r54) this.d;
                r54Var.b(ye7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                hm.c3(new qa7(ye7Var, r54Var, (byte) 1));
                break;
            case 1:
                int i6 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.E1 && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    j66 j66Var = new j66(11, i6, null, Q.getParentActivity(), Q);
                    j66Var.u1(chat, arrayList, arrayList2, arrayList3, null);
                    j66Var.show();
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                TLRPC.TL_help_support tL_help_support = (TLRPC.TL_help_support) this.d;
                ie ieVar = (ie) this.e;
                int i7 = this.b;
                e eVar = (e) this.f;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong("support_id2", tL_help_support.user.id);
                SerializedData serializedData = new SerializedData();
                tL_help_support.user.serializeToStream(serializedData);
                edit.putString("support_user", Base64.encodeToString(serializedData.toByteArray(), 0));
                edit.commit();
                serializedData.cleanup();
                try {
                    ieVar.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    fd4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(tL_help_support.user);
                nh7.a0(i7).n1(arrayList4, null, z, z);
                ye7.t1(i7).j4(tL_help_support.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tL_help_support.user.id);
                eVar.presentFragment(new zv1(bundle));
                break;
            case 3:
                ie[] ieVarArr = (ie[]) this.c;
                int[] iArr = (int[]) this.d;
                int i8 = this.b;
                hn1 hn1Var = (hn1) this.e;
                e eVar2 = (e) this.f;
                byte b10 = 0;
                ie ieVar2 = ieVarArr[0];
                if (ieVar2 != null) {
                    ieVar2.setOnCancelListener(new fg(iArr, i8, hn1Var, b10));
                    eVar2.showDialog(ieVarArr[0]);
                    break;
                }
                break;
            case 4:
                o oVar = (o) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                String str5 = (String) this.f;
                int i9 = this.b;
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = arrayList5.get(i10);
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) hashMap.get(obj);
                    if (obj instanceof TL_iv.RichText) {
                        TL_iv.RichText richText = (TL_iv.RichText) obj;
                        CharSequence z4 = o.z(oVar, oVar.v0[0].c.F, null, richText, richText, pageBlock, 1000);
                        if (!TextUtils.isEmpty(z4)) {
                            lowerCase = z4.toString().toLowerCase();
                        }
                        lowerCase = null;
                    } else {
                        if (obj instanceof String) {
                            lowerCase = ((String) obj).toLowerCase();
                        }
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        int i11 = 0;
                        while (true) {
                            int indexOf = lowerCase.indexOf(str5, i11);
                            if (indexOf >= 0) {
                                int length = str5.length() + indexOf;
                                if (indexOf == 0 || hm.I1(lowerCase.charAt(indexOf - 1))) {
                                    ox oxVar = new ox();
                                    oxVar.a = indexOf;
                                    oxVar.c = pageBlock;
                                    oxVar.b = obj;
                                    arrayList6.add(oxVar);
                                }
                                i11 = length;
                            }
                        }
                    }
                }
                hm.c3(new er6((Object) oVar, i9, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                ve6 ve6Var2 = (ve6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                ve6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = ve6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = ve6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    i3 = 0;
                } catch (Exception unused) {
                }
                while (i3 < fromLocationName.size()) {
                    Address address4 = fromLocationName.get(i3);
                    if (fromLocationName2 != null) {
                        b = b8;
                        if (i3 < fromLocationName2.size()) {
                            address = fromLocationName2.get(i3);
                            if (address4.hasLatitude() || !address4.hasLongitude()) {
                                locale = locale2;
                                str3 = str;
                                list = fromLocationName2;
                                b2 = b9;
                                list2 = fromLocationName;
                                ve6Var = ve6Var2;
                                i = i12;
                                str2 = str6;
                                i4 = i3;
                            } else {
                                b2 = b9;
                                list2 = fromLocationName;
                                double latitude = address4.getLatitude();
                                double longitude = address4.getLongitude();
                                StringBuilder sb3 = new StringBuilder();
                                locale = locale2;
                                StringBuilder sb4 = new StringBuilder();
                                str3 = str;
                                StringBuilder sb5 = new StringBuilder();
                                String locality = address4.getLocality();
                                if (TextUtils.isEmpty(locality)) {
                                    locality = address4.getAdminArea();
                                }
                                Address address5 = address;
                                String str7 = locality;
                                if (address5 != null && TextUtils.isEmpty(address5.getLocality())) {
                                    address5.getAdminArea();
                                }
                                list = fromLocationName2;
                                String thoroughfare = address4.getThoroughfare();
                                i = i12;
                                if (TextUtils.isEmpty(thoroughfare)) {
                                    str2 = str6;
                                } else {
                                    str2 = str6;
                                    try {
                                    } catch (Exception unused2) {
                                        ve6Var = ve6Var2;
                                    }
                                    if (!TextUtils.equals(thoroughfare, address4.getAdminArea())) {
                                        if (sb5.length() > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(thoroughfare);
                                        b3 = 0;
                                        if (TextUtils.isEmpty(str7)) {
                                            b4 = b2;
                                        } else {
                                            if (sb4.length() > 0) {
                                                sb4.append(", ");
                                            }
                                            sb4.append(str7);
                                            if (sb5 != null) {
                                                if (sb5.length() > 0) {
                                                    sb5.append(", ");
                                                }
                                                sb5.append(str7);
                                            }
                                            b4 = 0;
                                        }
                                        StringBuilder sb6 = sb5;
                                        countryName = address4.getCountryName();
                                        if (TextUtils.isEmpty(countryName)) {
                                            b5 = b3;
                                            b6 = b4;
                                            i4 = i3;
                                        } else {
                                            b5 = b3;
                                            b6 = b4;
                                            if ("US".equals(address4.getCountryCode()) || "AE".equals(address4.getCountryCode()) || ("GB".equals(address4.getCountryCode()) && "en".equals(locale.getLanguage()))) {
                                                String[] split = countryName.split(" ");
                                                int length2 = split.length;
                                                i4 = i3;
                                                str4 = str3;
                                                int i13 = 0;
                                                while (i13 < length2) {
                                                    int i14 = i13;
                                                    String str8 = split[i14];
                                                    if (str8.length() > 0) {
                                                        i5 = length2;
                                                        str4 = str4 + str8.charAt(0);
                                                    } else {
                                                        i5 = length2;
                                                    }
                                                    i13 = i14 + 1;
                                                    length2 = i5;
                                                }
                                            } else {
                                                i4 = i3;
                                                str4 = countryName;
                                            }
                                            if (sb4.length() > 0) {
                                                sb4.append(", ");
                                            }
                                            sb4.append(str4);
                                            if (sb3.length() > 0) {
                                                sb3.append(", ");
                                            }
                                            sb3.append(countryName);
                                        }
                                        if (ve6Var2.e) {
                                            StringBuilder sb7 = new StringBuilder();
                                            try {
                                                String addressLine = address4.getAddressLine(0);
                                                if (!TextUtils.isEmpty(addressLine)) {
                                                    sb7.append(addressLine);
                                                }
                                            } catch (Exception unused3) {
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
                                                tL_messageMediaVenue.address = nd6.M0(2131747297, null);
                                                arrayList7.add(tL_messageMediaVenue);
                                            }
                                            ve6Var = ve6Var2;
                                        } else {
                                            if (sb6 == null || sb6.length() <= 0) {
                                                sb = sb3;
                                                ve6Var = ve6Var2;
                                                sb2 = sb4;
                                                address2 = address4;
                                            } else {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                                sb = sb3;
                                                TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue2.geo = tL_geoPoint2;
                                                tL_geoPoint2.lat = latitude;
                                                tL_geoPoint2._long = longitude;
                                                ve6Var = ve6Var2;
                                                try {
                                                    tL_messageMediaVenue2.query_id = -1L;
                                                    tL_messageMediaVenue2.title = sb6.toString();
                                                    tL_messageMediaVenue2.icon = "pin";
                                                    tL_messageMediaVenue2.address = b5 != 0 ? nd6.M0(2131747290, null) : nd6.M0(2131747155, null);
                                                } catch (Exception unused4) {
                                                }
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue2.geoAddress = tL_geoPointAddress;
                                                    tL_geoPointAddress.country_iso2 = address5.getCountryCode();
                                                    String locality2 = address5.getLocality();
                                                    if (TextUtils.isEmpty(locality2)) {
                                                        locality2 = address5.getAdminArea();
                                                    }
                                                    if (TextUtils.isEmpty(locality2)) {
                                                        locality2 = address5.getSubAdminArea();
                                                    }
                                                    String adminArea = address5.getAdminArea();
                                                    StringBuilder sb8 = new StringBuilder();
                                                    if (TextUtils.isEmpty(adminArea)) {
                                                        sb2 = sb4;
                                                        address2 = address4;
                                                    } else {
                                                        sb2 = sb4;
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress2 = tL_messageMediaVenue2.geoAddress;
                                                        tL_geoPointAddress2.state = adminArea;
                                                        address2 = address4;
                                                        tL_geoPointAddress2.flags |= 1;
                                                    }
                                                    if (!TextUtils.isEmpty(locality2)) {
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress3 = tL_messageMediaVenue2.geoAddress;
                                                        tL_geoPointAddress3.city = locality2;
                                                        tL_geoPointAddress3.flags |= 2;
                                                    }
                                                    if (b5 == 0) {
                                                        String thoroughfare2 = (TextUtils.equals(address5.getThoroughfare(), str7) || TextUtils.equals(address5.getThoroughfare(), address5.getCountryName())) ? null : address5.getThoroughfare();
                                                        if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address5.getSubLocality(), str7) && !TextUtils.equals(address5.getSubLocality(), address5.getCountryName())) {
                                                            thoroughfare2 = address5.getSubLocality();
                                                        }
                                                        if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address5.getLocality(), str7) && !TextUtils.equals(address5.getLocality(), address5.getCountryName())) {
                                                            thoroughfare2 = address5.getLocality();
                                                        }
                                                        if (TextUtils.isEmpty(thoroughfare2) || TextUtils.equals(thoroughfare2, adminArea) || TextUtils.equals(thoroughfare2, address5.getCountryName())) {
                                                            sb8 = null;
                                                        } else {
                                                            if (sb8.length() > 0) {
                                                                sb8.append(", ");
                                                            }
                                                            sb8.append(thoroughfare2);
                                                        }
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                            int i15 = 0;
                                                            while (true) {
                                                                String[] strArr = hf6.Q;
                                                                if (i15 < 19) {
                                                                    if (strArr[i15].equalsIgnoreCase(sb8.toString())) {
                                                                        b7 = b2;
                                                                    } else {
                                                                        i15++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        b7 = 0;
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                            TL_stories.TL_geoPointAddress tL_geoPointAddress4 = tL_messageMediaVenue2.geoAddress;
                                                            tL_geoPointAddress4.flags |= 4;
                                                            tL_geoPointAddress4.street = sb8.toString();
                                                        }
                                                        if (b7 == 0) {
                                                            arrayList7.add(tL_messageMediaVenue2);
                                                            if (arrayList7.size() >= i2) {
                                                                hm.c3(new er6((Object) ve6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    sb2 = sb4;
                                                    address2 = address4;
                                                }
                                                b7 = 0;
                                                if (b7 == 0) {
                                                }
                                            }
                                            if (b6 == 0 && !hashSet2.contains(sb2.toString())) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue3 = new TLRPC.TL_messageMediaVenue();
                                                TLRPC.TL_geoPoint tL_geoPoint3 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue3.geo = tL_geoPoint3;
                                                tL_geoPoint3.lat = latitude;
                                                tL_geoPoint3._long = longitude;
                                                tL_messageMediaVenue3.query_id = -1L;
                                                tL_messageMediaVenue3.title = sb2.toString();
                                                tL_messageMediaVenue3.icon = "city";
                                                tL_messageMediaVenue3.emoji = hf6.b(address2.getCountryCode());
                                                hashSet2.add(tL_messageMediaVenue3.title);
                                                tL_messageMediaVenue3.address = nd6.M0(2131747290, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress5 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue3.geoAddress = tL_geoPointAddress5;
                                                    tL_geoPointAddress5.country_iso2 = address5.getCountryCode();
                                                    String locality3 = address5.getLocality();
                                                    if (TextUtils.isEmpty(locality3)) {
                                                        locality3 = address5.getAdminArea();
                                                    }
                                                    if (TextUtils.isEmpty(locality3)) {
                                                        locality3 = address5.getSubAdminArea();
                                                    }
                                                    String adminArea2 = address5.getAdminArea();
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
                                                    hm.c3(new er6((Object) ve6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                            if (sb.length() > 0 && !hashSet.contains(sb.toString())) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue4 = new TLRPC.TL_messageMediaVenue();
                                                TLRPC.TL_geoPoint tL_geoPoint4 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue4.geo = tL_geoPoint4;
                                                tL_geoPoint4.lat = latitude;
                                                tL_geoPoint4._long = longitude;
                                                tL_messageMediaVenue4.query_id = -1L;
                                                tL_messageMediaVenue4.title = sb.toString();
                                                tL_messageMediaVenue4.icon = "country";
                                                tL_messageMediaVenue4.emoji = hf6.b(address2.getCountryCode());
                                                hashSet.add(tL_messageMediaVenue4.title);
                                                tL_messageMediaVenue4.address = nd6.M0(2131751687, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                    tL_geoPointAddress8.country_iso2 = address5.getCountryCode();
                                                }
                                                arrayList7.add(tL_messageMediaVenue4);
                                                if (arrayList7.size() >= i2) {
                                                    hm.c3(new er6((Object) ve6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                        }
                                    }
                                }
                                String subLocality = address4.getSubLocality();
                                if (TextUtils.isEmpty(subLocality)) {
                                    String locality4 = address4.getLocality();
                                    if (TextUtils.isEmpty(locality4) || TextUtils.equals(locality4, str7)) {
                                        b3 = b2;
                                        sb5 = null;
                                        if (TextUtils.isEmpty(str7)) {
                                        }
                                        StringBuilder sb62 = sb5;
                                        countryName = address4.getCountryName();
                                        if (TextUtils.isEmpty(countryName)) {
                                        }
                                        if (ve6Var2.e) {
                                        }
                                    } else {
                                        if (sb5.length() > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(locality4);
                                    }
                                } else {
                                    if (sb5.length() > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(subLocality);
                                }
                                b3 = 0;
                                if (TextUtils.isEmpty(str7)) {
                                }
                                StringBuilder sb622 = sb5;
                                countryName = address4.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                }
                                if (ve6Var2.e) {
                                }
                            }
                            i3 = i4 + 1;
                            fromLocationName = list2;
                            b8 = b;
                            b9 = b2;
                            locale2 = locale;
                            str = str3;
                            fromLocationName2 = list;
                            str6 = str2;
                            i12 = i;
                            ve6Var2 = ve6Var;
                            address3 = null;
                        }
                    } else {
                        b = b8;
                    }
                    address = address3;
                    if (address4.hasLatitude()) {
                    }
                    locale = locale2;
                    str3 = str;
                    list = fromLocationName2;
                    b2 = b9;
                    list2 = fromLocationName;
                    ve6Var = ve6Var2;
                    i = i12;
                    str2 = str6;
                    i4 = i3;
                    i3 = i4 + 1;
                    fromLocationName = list2;
                    b8 = b;
                    b9 = b2;
                    locale2 = locale;
                    str = str3;
                    fromLocationName2 = list;
                    str6 = str2;
                    i12 = i;
                    ve6Var2 = ve6Var;
                    address3 = null;
                }
                ve6Var = ve6Var2;
                i = i12;
                str2 = str6;
                hm.c3(new er6((Object) ve6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ye7.t1(i16).k4(updates.users, false);
                    ye7.t1(i16).d4(updates.chats, false);
                    ArrayList z0 = ye7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj2 = z0.get(i17);
                        i17++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj2).call;
                    }
                    if (LaunchActivity.H1 != null && groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        aoc.g(LaunchActivity.H1, i16, tL_inputGroupCall, false, groupCall, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ye7.t1(i16).k4(groupcall.users, false);
                    ye7.t1(i16).d4(groupcall.chats, false);
                    if (LaunchActivity.H1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        aoc.g(LaunchActivity.H1, i16, tL_inputGroupCall2, false, groupCall2, hashSet3);
                        break;
                    }
                } else if (tL_error != null) {
                    d41.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                df0 df0Var = (df0) this.d;
                df0 df0Var2 = (df0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    TLRPC.User Y1 = ye7.t1(i18).Y1(Long.valueOf(jArr[0]));
                    rc0 rc0Var = new rc0((wqb) null);
                    rc0Var.q(Y1);
                    df0Var.g(Y1, rc0Var);
                } else {
                    TLRPC.Chat N0 = ye7.t1(i18).N0(Long.valueOf(-jArr[0]));
                    rc0 rc0Var2 = new rc0((wqb) null);
                    rc0Var2.p(N0);
                    df0Var.g(N0, rc0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User Y12 = ye7.t1(i18).Y1(Long.valueOf(jArr[0]));
                    if (df0Var2 != null) {
                        rc0 rc0Var3 = new rc0((wqb) null);
                        rc0Var3.q(Y12);
                        df0Var2.g(Y12, rc0Var3);
                    }
                    if (textView != null) {
                        textView.setText(nec.r(Y12));
                        break;
                    }
                } else {
                    TLRPC.Chat N02 = ye7.t1(i18).N0(Long.valueOf(-jArr[0]));
                    if (df0Var2 != null) {
                        rc0 rc0Var4 = new rc0((wqb) null);
                        rc0Var4.p(N02);
                        df0Var2.g(N02, rc0Var4);
                    }
                    if (textView != null) {
                        textView.setText(N02 != null ? N02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((zv1) this.c).B9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (TL_account.getWebPagePreview) this.f);
                break;
            case 9:
                jv1 jv1Var = (jv1) this.c;
                dr1 dr1Var = (dr1) this.d;
                dr1Var.b = jv1Var.a.getMessagesController().r0(-((TLRPC.Chat) this.e).id, this.b, new ev1(jv1Var, dr1Var, (zv1) this.f));
                break;
            case 10:
                jv1 jv1Var2 = (jv1) this.c;
                int i19 = this.b;
                s67 s67Var = (s67) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                zv1 zv1Var = jv1Var2.a;
                zv1Var.tb(i19, s67Var.e1(), true, s67.B0(s67Var.k) == zv1Var.d7 ? 1 : 0, true, 0, num, bArr, new tu1(jv1Var2, s67Var, b9));
                break;
            case 11:
                ((vf3) this.c).b1((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final an3 an3Var = (an3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ?? r9 = an3Var.k0;
                ?? r10 = an3Var.w0;
                int i21 = an3Var.t0;
                an3Var.E0--;
                if (i20 == an3Var.e0) {
                    an3Var.g0 = i20;
                    if (an3Var.f0 != i20) {
                        r9.b();
                    }
                    if (an3Var.h0 != i20) {
                        an3Var.J.clear();
                    }
                    an3Var.O = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!an3Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    int size3 = r10.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) obj3;
                            ye7.t1(i21).j4(user, true, z3);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            ye7.t1(i21).b4(chat2, true);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                ye7.t1(i21).g4((TLRPC.EncryptedChat) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((TLRPC.Dialog) ye7.t1(i21).R.f(j)) != null) {
                            z2 = z3;
                            j2 = j;
                        } else {
                            nh7 a0 = nh7.a0(i21);
                            z2 = z3;
                            j2 = j;
                            a0.a.c(new og7(a0, j2, new hh7() { // from class: rm3
                                @Override // hh7
                                public final void a(int i24) {
                                    int i25 = an3.this.t0;
                                    if (i24 != -1) {
                                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                        long j5 = j;
                                        tL_dialog.id = j5;
                                        if (i24 != 0) {
                                            tL_dialog.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof TLRPC.Chat) {
                                            tL_dialog.flags = de2.T((TLRPC.Chat) obj4) ? 1 : 0;
                                        }
                                        ye7.t1(i25).R.k(j5, tL_dialog);
                                        ye7.t1(i25).y.add(tL_dialog);
                                        ye7.t1(i25).i5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (an3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            jk3 jk3Var = an3Var.V;
                            ?? r5 = z2;
                            char c = (jk3Var == null || jk3Var.a() != j2) ? z2 : 1;
                            while (true) {
                                if (c != 0) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (r5 < size3) {
                                    zm3 zm3Var = (zm3) r10.get(r5);
                                    if (zm3Var != null && zm3Var.c == j2) {
                                        c = 1;
                                    }
                                    c = c;
                                    r5++;
                                }
                            }
                        }
                        i23++;
                        j3 = j4;
                        z3 = z2;
                    }
                    boolean z5 = z3;
                    ye7.t1(i21).k4(arrayList10, true);
                    an3Var.s = arrayList8;
                    an3Var.H = arrayList9;
                    r9.f(arrayList8, r10);
                    an3Var.f();
                    jk3 jk3Var2 = an3Var.V;
                    if (jk3Var2 != null) {
                        jk3Var2.d(an3Var.E0 > 0 ? true : z5, true);
                        an3Var.V.c();
                        break;
                    }
                }
                break;
            case 13:
                int i24 = this.b;
                int[] iArr2 = (int[]) this.c;
                vo3 vo3Var = (vo3) this.d;
                ad4 ad4Var = (ad4) this.e;
                TLRPC.Document document = (TLRPC.Document) this.f;
                op7 f = op7.f(i24);
                for (int i25 = 0; i25 < 3; i25++) {
                    f.a(vo3Var, iArr2[i25]);
                }
                ad4Var.X(document, "speech_model", 3, 1);
                break;
            case 14:
                fb4 fb4Var = (fb4) this.c;
                int[] iArr3 = (int[]) this.d;
                int i26 = this.b;
                TLMethod tLMethod = (TLMethod) this.e;
                cg cgVar = (cg) this.f;
                int k = hb4.k(fb4Var.a, i26, tLMethod, new zf(cgVar, (byte) 25), 0);
                iArr3[0] = k;
                if (k == 0) {
                    hb4.e.postRunnable(new eb4(cgVar, b8), 0L);
                    break;
                }
                break;
            case 15:
                a();
                break;
            case 16:
                rz4 rz4Var = (rz4) this.c;
                Context context = (Context) this.d;
                int i27 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                rfc rfcVar = (rfc) this.f;
                long j5 = rz4Var.W1;
                xy4 xy4Var = new xy4(rz4Var, rfcVar, b8);
                boolean z6 = starGift.limited;
                new cz4(rz4Var, context, i27, starGift, j5, xy4Var, z6 && (disallowedGiftsSettings2 = rz4Var.V1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, z6 && (disallowedGiftsSettings = rz4Var.V1) != null && disallowedGiftsSettings.disallow_unique_stargifts).show();
                break;
            case 17:
                b();
                break;
            case 18:
                c();
                break;
            case 19:
                d();
                break;
            case 20:
                e();
                break;
            case 21:
                f();
                break;
            case 22:
                g();
                break;
            case 23:
                h();
                break;
            case 24:
                i();
                break;
            case 25:
                j();
                break;
            case 26:
                k();
                break;
            case 27:
                l();
                break;
            case 28:
                m();
                break;
            default:
                enb enbVar = (enb) this.c;
                int i28 = this.b;
                ArrayList arrayList11 = (ArrayList) this.d;
                zj6 zj6Var = (zj6) this.e;
                zj6 zj6Var2 = (zj6) this.f;
                ArrayList arrayList12 = enbVar.o;
                zj6 zj6Var3 = enbVar.i;
                zj6 zj6Var4 = enbVar.h;
                ArrayList arrayList13 = enbVar.g;
                if (i28 == enbVar.c) {
                    arrayList13.clear();
                    arrayList13.addAll(arrayList11);
                    zj6Var4.b();
                    for (int i29 = 0; i29 < zj6Var.m(); i29++) {
                        zj6Var4.k(zj6Var.j(i29), (TLRPC.User) zj6Var.n(i29));
                    }
                    zj6Var3.b();
                    for (int i30 = 0; i30 < zj6Var2.m(); i30++) {
                        zj6Var3.k(zj6Var2.j(i30), (TLRPC.Chat) zj6Var2.n(i30));
                    }
                    enbVar.e = true;
                    enbVar.f = false;
                    if (enbVar.d == 0 && !arrayList13.isEmpty()) {
                        enbVar.d = ((Long) arrayList13.get(0)).longValue();
                    }
                    ArrayList arrayList14 = new ArrayList(arrayList12);
                    arrayList12.clear();
                    for (int i31 = 0; i31 < arrayList14.size(); i31++) {
                        cnb cnbVar = (cnb) arrayList14.get(i31);
                        enbVar.c(cnbVar.a, cnbVar.b);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ o97(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ o97(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ o97(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ o97(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
