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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ u97(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        ahc ahcVar;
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
            rv4Var.b.c = new mv4(xd6.M0(2131754284, null), xd6.M0(2131754277, null), xd6.M0(2131754272, null));
            ahcVar = rv4Var.b.s(i2);
            try {
                sv4 sv4Var = rv4Var.b;
                rv4Var.m = (((nv4) sv4Var.e) == null || ((ob4) sv4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                ed4.g(th, true);
                nv4Var = ahcVar == null ? (nv4) ahcVar.c : (nv4) rv4Var.b.e;
                if (nv4Var == null) {
                }
                if (g11.a) {
                }
                if (nv4Var2 == null) {
                }
                Object[] objArr = new Object[qv4VarArr.length];
                if (nv4Var2 != null) {
                    while (i < qv4VarArr.length) {
                    }
                }
                hl.d3(new v9a(rv4Var, nv4Var2, r5, iArr, nv4Var, qv4VarArr, nv4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            ahcVar = null;
        }
        nv4Var = ahcVar == null ? (nv4) ahcVar.c : (nv4) rv4Var.b.e;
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
        if (g11.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(ahcVar == null ? " no change" : (ahcVar.a ? " full" : " incremental") + ", " + ahcVar.b + " rows read, " + (nv4Var2.a.length + nv4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            ed4.b(sb.toString());
        }
        boolean z = nv4Var2 == null && nv4Var2 != nv4Var3;
        Object[] objArr2 = new Object[qv4VarArr.length];
        if (nv4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < qv4VarArr.length; i++) {
                try {
                    qv4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    ed4.g(th3, true);
                }
            }
        }
        hl.d3(new v9a(rv4Var, nv4Var2, z, iArr, nv4Var, qv4VarArr, nv4Var3, objArr2));
    }

    private final void b() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        id idVar = (id) this.f;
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
            Bundle l = ls2.l("onlySelect", true);
            l.putString("importTitle", tL_messages_historyImportParsed.title);
            l.putBoolean("allowSwitchAccount", true);
            if (tL_messages_historyImportParsed.pm) {
                l.putInt("dialogsType", 12);
            } else if (tL_messages_historyImportParsed.group) {
                l.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = ef7.s1(i).l4.O3.f.iterator();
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
                    Iterator it2 = ef7.s1(i).l4.N3.f.iterator();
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
            qfb.w();
            lb5 lb5Var = lb5.s5;
            if (lb5Var != null) {
                lb5Var.dismiss();
            }
            vu9 vu9Var = vu9.Q0;
            if (vu9Var != null) {
                vu9Var.dismiss();
            }
            if (hl.P1()) {
                launchActivity.p0.W(true, true);
                launchActivity.r0.W(true, true);
            }
            gk3 gk3Var = new gk3(l);
            gk3Var.E2 = launchActivity;
            ((ActionBarLayout) launchActivity.N()).U(gk3Var, !hl.P1() ? launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof ol6) : launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof ol6), false);
        }
        try {
            idVar.dismiss();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    private final void c() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        qi5 qi5Var = (qi5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            qi5Var.run();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = xd6.M0(R.string.AppName, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                idVar.U = xd6.M0(2131750639, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                idVar.U = xd6.M0(2131748822, null);
            } else {
                idVar.U = xd6.M0(2131748821, null);
            }
            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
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
        ef7.s1(i).j4(updates.users, false);
        ef7.s1(i).c4(updates.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (arrayList.isEmpty() || ef7.s1(i).C(bundle, (e) b00.g(1, arrayList), null, null)) {
            cv1 cv1Var = new cv1(bundle);
            lq7.f(i).k(lq7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.N()).U(cv1Var, false, true);
        }
    }

    private final void d() {
        e31 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        qi5 qi5Var = (qi5) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) b00.g(1, launchActivity.e0);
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
                ef7.s1(i).c4(arrayList2, false);
                ef7.s1(i).j4(arrayList, false);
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
                                ke7 ke7Var = (ke7) arrayList4.get(i2);
                                if (ke7Var.a == so4Var.T1) {
                                    so4Var.X1 = ke7Var.b;
                                    so4Var.Y1 = ke7Var.c;
                                    so4Var.Z1 = ke7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    so4Var.b1();
                    eVar.showDialog(so4Var);
                    qi5Var.run();
                    return;
                }
                b0 = e31.b0(eVar);
            } else {
                b0 = e31.b0(eVar);
            }
            qi5Var.run();
            return;
        } catch (Exception e) {
            ed4.g(e, true);
            return;
        }
        irb.y(null, 2131747932, b0, null);
    }

    private final void e() {
        ((k86) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void f() {
        jj6 jj6Var = (jj6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        if3 if3Var = new if3();
        if3Var.b = "inapp";
        if3Var.a = str;
        arrayList.add(if3Var.a());
        ed4.b("LoginBilling querying \"" + str + "\" product");
        di0.h().o(arrayList, new eg(jj6Var, str, str2, str3, this.b));
    }

    private final void g() {
        k27 k27Var = (k27) this.c;
        Pair pair = (Pair) this.d;
        k27Var.b.i.O(((Integer) pair.first).intValue(), (a27) pair.second, (rc6) this.e, (pv6) this.f, this.b);
    }

    private final void h() {
        lq7 lq7Var = (lq7) this.c;
        View view = (View) this.d;
        eq7 eq7Var = (eq7) this.e;
        dq7 dq7Var = (dq7) this.f;
        view.removeOnAttachStateChangeListener(eq7Var);
        lq7Var.n(dq7Var, this.b);
    }

    private final void i() {
        cz9 cz9Var = (cz9) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == cz9Var.F) {
            cz9Var.d = arrayList;
            cz9Var.e = arrayList2;
            cz9Var.I = arrayList3;
            cz9Var.f.f(arrayList, null);
            cz9Var.E = false;
            cz9Var.f();
            cz9Var.F();
        }
    }

    private final void j() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        ngc ngcVar = (ngc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            ngcVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = wec.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            lq7.f(i).k(lq7.p5, f);
            ef7.s1(i).x5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ngcVar.a(null);
    }

    private final void k() {
        int i;
        gra graVar = (gra) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        a77 a77Var = (a77) this.e;
        fc2 fc2Var = (fc2) this.f;
        int[] iArr = graVar.e;
        RLottieNative[] rLottieNativeArr = graVar.g1;
        if (graVar.X0) {
            hl.d3(new era(graVar, (byte) 2));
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
                    zc4.H(wec.t0);
                    String w2 = hl.w2(zc4.K(document, null, true, true), 0);
                    if (TextUtils.isEmpty(w2)) {
                        hl.d3(new fra(document, i, a77Var, fc2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(w2, iArr, null, null);
                        graVar.h1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            hl.d3(new era(graVar, (byte) 3));
        } else {
            hl.d3(new o69((Object) graVar, i, (Object) fc2Var, (byte) 11));
        }
    }

    private final void l() {
        d51 d51Var = (d51) this.c;
        nx0[] nx0VarArr = (nx0[]) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        d51Var.setLoading(false);
        nx0 nx0Var = nx0VarArr[0];
        if (nx0Var != null) {
            nx0Var.dismiss();
        }
        e1b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            e31.b0(S).V(Collections.singletonList(tLObject), xd6.M0(2131744628, null), hl.T2(xd6.a0(null, null, 2131744627, str)), null).k(false);
        }
    }

    private final void m() {
        g7b g7bVar = (g7b) this.c;
        int i = this.b;
        List list = (List) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ld8 ld8Var = (ld8) this.f;
        if (g7bVar.J == null || g7bVar.E) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f / g7bVar.J.getWidth(), 1.0f / g7bVar.J.getHeight());
        matrix.postTranslate(-0.5f, -0.5f);
        matrix.postRotate(i);
        matrix.postTranslate(0.5f, 0.5f);
        int i2 = (i / 90) % 2;
        Bitmap bitmap = g7bVar.J;
        if (i2 != 0) {
            matrix.postScale(bitmap.getHeight(), g7bVar.J.getWidth());
        } else {
            matrix.postScale(bitmap.getWidth(), g7bVar.J.getHeight());
        }
        if (list.isEmpty()) {
            d7b d7bVar = new d7b(g7bVar);
            d7bVar.h.set(0.0f, 0.0f, g7bVar.J.getWidth(), g7bVar.J.getHeight());
            d7bVar.i.set(d7bVar.h);
            matrix.mapRect(d7bVar.i);
            d7bVar.c = i;
            Bitmap e = g7bVar.e(0, 0, g7bVar.J, false);
            d7bVar.d = e;
            if (e == null) {
                ed4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                return;
            }
            d7bVar.f = d7bVar.g();
            g7b.d(d7bVar, g7bVar.U, g7bVar.V);
            g7bVar.P = d7bVar.j;
            g7bVar.Q = d7bVar.k;
            arrayList.add(d7bVar);
            hl.d3(new cwa((Object) g7bVar, (Object) arrayList, (Object) ld8Var, (Object) d7bVar, (byte) 5));
            g7bVar.F = d7bVar;
            g7bVar.E = true;
            g7bVar.y = false;
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            f7b f7bVar = (f7b) list.get(i3);
            d7b d7bVar2 = new d7b(g7bVar);
            d7bVar2.h.set(f7bVar.b, f7bVar.c, r10 + f7bVar.d, r12 + f7bVar.e);
            d7bVar2.i.set(d7bVar2.h);
            matrix.mapRect(d7bVar2.i);
            d7bVar2.c = i;
            Bitmap e2 = g7bVar.e(f7bVar.b, f7bVar.c, f7bVar.a, false);
            d7bVar2.d = e2;
            if (e2 != null) {
                d7bVar2.f = d7bVar2.g();
                g7b.d(d7bVar2, g7bVar.U, g7bVar.V);
                g7bVar.P = d7bVar2.j;
                g7bVar.Q = d7bVar2.k;
                arrayList.add(d7bVar2);
            }
        }
        g7bVar.F = null;
        g7bVar.E = true;
        g7bVar.y = false;
        hl.d3(new u0b(g7bVar, arrayList, (byte) 4));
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
    /* JADX WARN: Type inference failed for: r9v21, types: [jz9, yl3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e Q;
        boolean z;
        String lowerCase;
        ff6 ff6Var;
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
                ef7 ef7Var = (ef7) this.c;
                y44 y44Var = (y44) this.d;
                y44Var.b(ef7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                hl.d3(new wa7(ef7Var, y44Var, (byte) 1));
                break;
            case 1:
                int i6 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.E1 && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    s66 s66Var = new s66(11, i6, null, Q.getParentActivity(), Q);
                    s66Var.u1(chat, arrayList, arrayList2, arrayList3, null);
                    s66Var.show();
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                TLRPC.TL_help_support tL_help_support = (TLRPC.TL_help_support) this.d;
                id idVar = (id) this.e;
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
                    idVar.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    ed4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(tL_help_support.user);
                uh7.a0(i7).n1(arrayList4, null, z, z);
                ef7.s1(i7).i4(tL_help_support.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tL_help_support.user.id);
                eVar.presentFragment(new cv1(bundle));
                break;
            case 3:
                id[] idVarArr = (id[]) this.c;
                int[] iArr = (int[]) this.d;
                int i8 = this.b;
                jm1 jm1Var = (jm1) this.e;
                e eVar2 = (e) this.f;
                byte b10 = 0;
                id idVar2 = idVarArr[0];
                if (idVar2 != null) {
                    idVar2.setOnCancelListener(new ef(iArr, i8, jm1Var, b10));
                    eVar2.showDialog(idVarArr[0]);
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
                                if (indexOf == 0 || hl.J1(lowerCase.charAt(indexOf - 1))) {
                                    ow owVar = new ow();
                                    owVar.a = indexOf;
                                    owVar.c = pageBlock;
                                    owVar.b = obj;
                                    arrayList6.add(owVar);
                                }
                                i11 = length;
                            }
                        }
                    }
                }
                hl.d3(new nr6((Object) oVar, i9, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                ff6 ff6Var2 = (ff6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                ff6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = ff6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = ff6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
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
                                ff6Var = ff6Var2;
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
                                        ff6Var = ff6Var2;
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
                                        if (ff6Var2.e) {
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
                                                tL_messageMediaVenue.address = xd6.M0(2131747321, null);
                                                arrayList7.add(tL_messageMediaVenue);
                                            }
                                            ff6Var = ff6Var2;
                                        } else {
                                            if (sb6 == null || sb6.length() <= 0) {
                                                sb = sb3;
                                                ff6Var = ff6Var2;
                                                sb2 = sb4;
                                                address2 = address4;
                                            } else {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                                sb = sb3;
                                                TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue2.geo = tL_geoPoint2;
                                                tL_geoPoint2.lat = latitude;
                                                tL_geoPoint2._long = longitude;
                                                ff6Var = ff6Var2;
                                                try {
                                                    tL_messageMediaVenue2.query_id = -1L;
                                                    tL_messageMediaVenue2.title = sb6.toString();
                                                    tL_messageMediaVenue2.icon = "pin";
                                                    tL_messageMediaVenue2.address = b5 != 0 ? xd6.M0(2131747314, null) : xd6.M0(2131747179, null);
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
                                                                String[] strArr = rf6.Q;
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
                                                                hl.d3(new nr6((Object) ff6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                                tL_messageMediaVenue3.emoji = rf6.b(address2.getCountryCode());
                                                hashSet2.add(tL_messageMediaVenue3.title);
                                                tL_messageMediaVenue3.address = xd6.M0(2131747314, null);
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
                                                    hl.d3(new nr6((Object) ff6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                                tL_messageMediaVenue4.emoji = rf6.b(address2.getCountryCode());
                                                hashSet.add(tL_messageMediaVenue4.title);
                                                tL_messageMediaVenue4.address = xd6.M0(2131751711, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                    tL_geoPointAddress8.country_iso2 = address5.getCountryCode();
                                                }
                                                arrayList7.add(tL_messageMediaVenue4);
                                                if (arrayList7.size() >= i2) {
                                                    hl.d3(new nr6((Object) ff6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                        if (ff6Var2.e) {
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
                                if (ff6Var2.e) {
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
                            ff6Var2 = ff6Var;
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
                    ff6Var = ff6Var2;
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
                    ff6Var2 = ff6Var;
                    address3 = null;
                }
                ff6Var = ff6Var2;
                i = i12;
                str2 = str6;
                hl.d3(new nr6((Object) ff6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ef7.s1(i16).j4(updates.users, false);
                    ef7.s1(i16).c4(updates.chats, false);
                    ArrayList z0 = ef7.z0(updates, TL_update.TL_updateGroupCall.class);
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
                        yoc.g(LaunchActivity.H1, i16, tL_inputGroupCall, false, groupCall, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ef7.s1(i16).j4(groupcall.users, false);
                    ef7.s1(i16).c4(groupcall.chats, false);
                    if (LaunchActivity.H1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        yoc.g(LaunchActivity.H1, i16, tL_inputGroupCall2, false, groupCall2, hashSet3);
                        break;
                    }
                } else if (tL_error != null) {
                    e31.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                de0 de0Var = (de0) this.d;
                de0 de0Var2 = (de0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    TLRPC.User X1 = ef7.s1(i18).X1(Long.valueOf(jArr[0]));
                    rb0 rb0Var = new rb0((trb) null);
                    rb0Var.q(X1);
                    de0Var.g(X1, rb0Var);
                } else {
                    TLRPC.Chat M0 = ef7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    rb0 rb0Var2 = new rb0((trb) null);
                    rb0Var2.p(M0);
                    de0Var.g(M0, rb0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User X12 = ef7.s1(i18).X1(Long.valueOf(jArr[0]));
                    if (de0Var2 != null) {
                        rb0 rb0Var3 = new rb0((trb) null);
                        rb0Var3.q(X12);
                        de0Var2.g(X12, rb0Var3);
                    }
                    if (textView != null) {
                        textView.setText(jfc.r(X12));
                        break;
                    }
                } else {
                    TLRPC.Chat M02 = ef7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    if (de0Var2 != null) {
                        rb0 rb0Var4 = new rb0((trb) null);
                        rb0Var4.p(M02);
                        de0Var2.g(M02, rb0Var4);
                    }
                    if (textView != null) {
                        textView.setText(M02 != null ? M02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((cv1) this.c).z9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (TL_account.getWebPagePreview) this.f);
                break;
            case 9:
                mu1 mu1Var = (mu1) this.c;
                fq1 fq1Var = (fq1) this.d;
                fq1Var.b = mu1Var.a.getMessagesController().r0(-((TLRPC.Chat) this.e).id, this.b, new hu1(mu1Var, fq1Var, (cv1) this.f));
                break;
            case 10:
                mu1 mu1Var2 = (mu1) this.c;
                int i19 = this.b;
                a77 a77Var = (a77) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                cv1 cv1Var = mu1Var2.a;
                cv1Var.sb(i19, a77Var.e1(), true, a77.B0(a77Var.k) == cv1Var.d7 ? 1 : 0, true, 0, num, bArr, new wt1(mu1Var2, a77Var, b9));
                break;
            case 11:
                ((ye3) this.c).b1((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final fm3 fm3Var = (fm3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ?? r9 = fm3Var.k0;
                ?? r10 = fm3Var.w0;
                int i21 = fm3Var.t0;
                fm3Var.E0--;
                if (i20 == fm3Var.e0) {
                    fm3Var.g0 = i20;
                    if (fm3Var.f0 != i20) {
                        r9.b();
                    }
                    if (fm3Var.h0 != i20) {
                        fm3Var.J.clear();
                    }
                    fm3Var.O = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!fm3Var.F(arrayList8.get(i22))) {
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
                            ef7.s1(i21).i4(user, true, z3);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            ef7.s1(i21).a4(chat2, true);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                ef7.s1(i21).f4((TLRPC.EncryptedChat) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((TLRPC.Dialog) ef7.s1(i21).R.f(j)) != null) {
                            z2 = z3;
                            j2 = j;
                        } else {
                            uh7 a0 = uh7.a0(i21);
                            z2 = z3;
                            j2 = j;
                            a0.a.c(new vg7(a0, j2, new oh7() { // from class: wl3
                                @Override // oh7
                                public final void a(int i24) {
                                    int i25 = fm3.this.t0;
                                    if (i24 != -1) {
                                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                        long j5 = j;
                                        tL_dialog.id = j5;
                                        if (i24 != 0) {
                                            tL_dialog.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof TLRPC.Chat) {
                                            tL_dialog.flags = gd2.T((TLRPC.Chat) obj4) ? 1 : 0;
                                        }
                                        ef7.s1(i25).R.k(j5, tL_dialog);
                                        ef7.s1(i25).y.add(tL_dialog);
                                        ef7.s1(i25).h5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (fm3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            oj3 oj3Var = fm3Var.V;
                            ?? r5 = z2;
                            char c = (oj3Var == null || oj3Var.a() != j2) ? z2 : 1;
                            while (true) {
                                if (c != 0) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (r5 < size3) {
                                    em3 em3Var = (em3) r10.get(r5);
                                    if (em3Var != null && em3Var.c == j2) {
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
                    ef7.s1(i21).j4(arrayList10, true);
                    fm3Var.s = arrayList8;
                    fm3Var.H = arrayList9;
                    r9.f(arrayList8, r10);
                    fm3Var.f();
                    oj3 oj3Var2 = fm3Var.V;
                    if (oj3Var2 != null) {
                        oj3Var2.d(fm3Var.E0 > 0 ? true : z5, true);
                        fm3Var.V.c();
                        break;
                    }
                }
                break;
            case 13:
                int i24 = this.b;
                int[] iArr2 = (int[]) this.c;
                bo3 bo3Var = (bo3) this.d;
                zc4 zc4Var = (zc4) this.e;
                TLRPC.Document document = (TLRPC.Document) this.f;
                lq7 f = lq7.f(i24);
                for (int i25 = 0; i25 < 3; i25++) {
                    f.a(bo3Var, iArr2[i25]);
                }
                zc4Var.Y(document, "speech_model", 3, 1);
                break;
            case 14:
                eb4 eb4Var = (eb4) this.c;
                int[] iArr3 = (int[]) this.d;
                int i26 = this.b;
                TLMethod tLMethod = (TLMethod) this.e;
                bf bfVar = (bf) this.f;
                int k = gb4.k(eb4Var.a, i26, tLMethod, new ye(bfVar, (byte) 25), 0);
                iArr3[0] = k;
                if (k == 0) {
                    gb4.e.postRunnable(new db4(bfVar, b8), 0L);
                    break;
                }
                break;
            case 15:
                a();
                break;
            case 16:
                qz4 qz4Var = (qz4) this.c;
                Context context = (Context) this.d;
                int i27 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                ngc ngcVar = (ngc) this.f;
                long j5 = qz4Var.W1;
                wy4 wy4Var = new wy4(qz4Var, ngcVar, b8);
                boolean z6 = starGift.limited;
                new bz4(qz4Var, context, i27, starGift, j5, wy4Var, z6 && (disallowedGiftsSettings2 = qz4Var.V1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, z6 && (disallowedGiftsSettings = qz4Var.V1) != null && disallowedGiftsSettings.disallow_unique_stargifts).show();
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
                aob aobVar = (aob) this.c;
                int i28 = this.b;
                ArrayList arrayList11 = (ArrayList) this.d;
                ik6 ik6Var = (ik6) this.e;
                ik6 ik6Var2 = (ik6) this.f;
                ArrayList arrayList12 = aobVar.o;
                ik6 ik6Var3 = aobVar.i;
                ik6 ik6Var4 = aobVar.h;
                ArrayList arrayList13 = aobVar.g;
                if (i28 == aobVar.c) {
                    arrayList13.clear();
                    arrayList13.addAll(arrayList11);
                    ik6Var4.b();
                    for (int i29 = 0; i29 < ik6Var.m(); i29++) {
                        ik6Var4.k(ik6Var.j(i29), (TLRPC.User) ik6Var.n(i29));
                    }
                    ik6Var3.b();
                    for (int i30 = 0; i30 < ik6Var2.m(); i30++) {
                        ik6Var3.k(ik6Var2.j(i30), (TLRPC.Chat) ik6Var2.n(i30));
                    }
                    aobVar.e = true;
                    aobVar.f = false;
                    if (aobVar.d == 0 && !arrayList13.isEmpty()) {
                        aobVar.d = ((Long) arrayList13.get(0)).longValue();
                    }
                    ArrayList arrayList14 = new ArrayList(arrayList12);
                    arrayList12.clear();
                    for (int i31 = 0; i31 < arrayList14.size(); i31++) {
                        ynb ynbVar = (ynb) arrayList14.get(i31);
                        aobVar.c(ynbVar.a, ynbVar.b);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ u97(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ u97(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ u97(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ u97(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
