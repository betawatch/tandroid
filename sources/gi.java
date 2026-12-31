// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.media.metrics.LogSessionId;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gi(cw6 cw6Var, jxb jxbVar, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = cw6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        wue wueVar;
        zpa zpaVar;
        boolean z;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b = 25;
        byte b2 = 16;
        byte b3 = 3;
        int i2 = 2;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r13 = null;
        String str = null;
        int i3 = 1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                iqb iqbVar = (iqb) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z2 && gd2.T(iqbVar)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(rf6.M0(gd2.V(iqbVar) ? 2131752355 : 2131751453, null));
                            return;
                        }
                        if (iqbVar.monoforum) {
                            textView.setText(rf6.M0(2131748631, null));
                            return;
                        } else if (iqbVar.megagroup) {
                            textView.setText(rf6.M0(2131748627, null));
                            return;
                        } else {
                            textView.setText(rf6.M0(2131748640, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                j41 j41Var = (j41) this.d;
                boolean z3 = this.b;
                iqb iqbVar2 = (iqb) this.c;
                wue wueVar2 = (wue) this.e;
                c41 I = j41Var.I(R.raw.star_premium_2, z3 ? rf6.M0(2131753436, "BoostingGiveawayCreated") : rf6.M0(2131753547, "BoostingAwardsCreated"), pm.S2(z3 ? rf6.M0(gd2.V(iqbVar2) ? 2131753510 : 2131753509, null) : rf6.M0(gd2.V(iqbVar2) ? 2131753512 : 2131753511, null), ave.pj, 0, new lo0(iqbVar2), wueVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                j81 j81Var = (j81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = j81Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((yjf) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    j81Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                wu1 wu1Var = (wu1) this.c;
                yue yueVar = (yue) this.d;
                zue zueVar = (zue) this.e;
                boolean z5 = this.b;
                yue i6 = zueVar.i(false);
                int i7 = yueVar.a;
                UndoView undoView = wu1Var.R3;
                ave.K1(zueVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    ave.i0(zueVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((wu1) this.c).f9((z77) this.e, (String) this.d, this.b);
                return;
            case 6:
                iu1 iu1Var = (iu1) this.c;
                fac facVar = (fac) this.d;
                boolean z6 = this.b;
                z77 z77Var = (z77) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                wu1 wu1Var2 = iu1Var.a;
                zo6.v(null, null, 2131743807, new Object[]{wu1Var2.getMessagesController().E1(nth.n(facVar.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                wk n = wk.n(facVar.suggested_post.price);
                int f = n.a == xk.b ? wu1Var2.getMessagesController().r4.g.f() : wu1Var2.getMessagesController().r4.d.f();
                if (z6) {
                    n = wk.j((n.b / 1000) * f, n.a);
                }
                if (facVar.suggested_post.schedule_date == 0) {
                    if (z6) {
                        zo6.v(null, null, 2131743804, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        zo6.v(null, null, 2131743803, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    zo6.v(null, null, 2131743805, new Object[]{n.g(), ga7.A0(facVar.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    zo6.v(null, null, 2131743802, new Object[]{n.g(), ga7.A0(facVar.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) wu1Var2).currentAccount;
                zo6.v(null, null, 2131743806, new Object[]{Long.valueOf(gg7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                c41[] c41VarArr = new c41[1];
                n1 n1Var = new n1(c41VarArr, (byte) 13);
                bf[] bfVarArr = new bf[1];
                bf s0 = sk.s0(wu1Var2, rf6.M0(2131743787, null), spannableStringBuilder, rf6.M0(facVar.suggested_post.schedule_date == 0 ? 2131747786 : 2131743786, null), false, new vd7((Object) iu1Var, (Object) facVar, (Object) bfVarArr, (Object) z77Var, (Object) n1Var, (byte) 19));
                bfVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z6 && n.a == xk.a) {
                    v21 a = w21.a(wu1Var2.getParentActivity());
                    wueVar = ((e) wu1Var2).resourceProvider;
                    c41 G = new j41(a, wueVar).G(R.raw.info, 10, rf6.M0(2131743801, null));
                    G.j = 60000;
                    G.k(true);
                    c41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                uu1 uu1Var = (uu1) this.c;
                uu1Var.t((e14) this.d, (ibd) this.e, this.b);
                uu1Var.p(uu1Var.h);
                st1 st1Var = uu1Var.B.q1;
                if (st1Var == null || (zpaVar = st1Var.P) == null) {
                    return;
                }
                zpaVar.invalidate();
                return;
            case 8:
                x32 x32Var = (x32) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                x32Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new ay1(x32Var, new ArrayList(), b2));
                    return;
                }
                String S0 = rf6.D0().S0(lowerCase, true, false);
                if (!lowerCase.equals(S0) && S0.length() != 0) {
                    str = S0;
                }
                int i8 = (str != null ? 1 : 0) + 1;
                String[] strArr = new String[i8];
                strArr[0] = lowerCase;
                if (str != null) {
                    strArr[1] = str;
                }
                ArrayList arrayList4 = new ArrayList();
                if (!z7) {
                    for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                        r32 r32Var = (r32) arrayList3.get(i9);
                        File file = r32Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = r32Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(r32Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                pm.h3(new ay1(x32Var, arrayList4, b2));
                return;
            case 9:
                ga2 ga2Var = (ga2) this.c;
                jxb jxbVar = (jxb) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (jxbVar == null) {
                    kxb kxbVar = (kxb) tLObject;
                    ga2Var.p0 = kxbVar;
                    lqb lqbVar = ga2Var.c0;
                    if (lqbVar != null) {
                        lqbVar.exported_invite = kxbVar;
                    }
                    if (z8) {
                        if (ga2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ga2Var.getParentActivity());
                        alertDialog$Builder2.a.X = rf6.M0(2131745553, null);
                        alertDialog$Builder2.a.V = rf6.M0(2131745551, null);
                        alertDialog$Builder2.g(rf6.M0(2131747363, null), null);
                        ga2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                w86 w86Var = ga2Var.K;
                if (w86Var != null) {
                    kxb kxbVar2 = ga2Var.p0;
                    w86Var.setLink(kxbVar2 != null ? kxbVar2.link : null);
                    ga2Var.K.c(ga2Var.p0, ga2Var.d0);
                    return;
                }
                return;
            case 10:
                ea2 ea2Var = (ea2) this.d;
                iqb iqbVar3 = (iqb) this.c;
                boolean z9 = this.b;
                zz5 zz5Var = (zz5) this.e;
                iqbVar3.join_to_send = z9;
                gg7 messagesController = ((wa2) ((st) ea2Var.H).e).getMessagesController();
                long j = iqbVar3.id;
                kd7 kd7Var = new kd7((Object) ea2Var, z9, (Object) iqbVar3, (byte) 15);
                sa2 sa2Var = new sa2(ea2Var, zz5Var, (byte) 1);
                messagesController.getClass();
                r3e r3eVar = new r3e();
                r3eVar.channel = messagesController.j1(j);
                r3eVar.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(r3eVar, new ub5(messagesController, kd7Var, sa2Var, b), 64);
                return;
            case 11:
                ea2 ea2Var2 = (ea2) this.d;
                iqb iqbVar4 = (iqb) this.c;
                boolean z10 = this.b;
                yz5 yz5Var = (yz5) this.e;
                iqbVar4.join_request = z10;
                ((wa2) ((st) ea2Var2.H).e).getMessagesController().v5(iqbVar4.id, 0L, z10, false, false, new ua2(ea2Var2, (byte) 0), new sa2(ea2Var2, yz5Var, (byte) 2));
                return;
            case 12:
                ed2 ed2Var = (ed2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                cke ckeVar = (cke) this.e;
                ed2Var.u = false;
                if (z11) {
                    ed2Var.v = false;
                }
                if (tLObject2 != null) {
                    gsd gsdVar = (gsd) tLObject2;
                    gg7.w1(ed2Var.C.a).o4(gsdVar.users, false);
                    gg7.w1(ed2Var.C.a).h4(gsdVar.chats, false);
                    ed2Var.n(gsdVar.participants, z11, ckeVar.offset, gsdVar.next_offset, gsdVar.version, gsdVar.count);
                    return;
                }
                return;
            case 13:
                gf2 gf2Var = (gf2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                gf2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(gf2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                uv2 uv2Var = (uv2) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                boolean z13 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList6.size();
                boolean z14 = false;
                int i11 = 0;
                while (i11 < size2) {
                    Object obj3 = arrayList6.get(i11);
                    i11++;
                    s8d s8dVar = (s8d) obj3;
                    jub jubVar = (jub) uv2Var.j0.get(Long.valueOf(s8dVar.id));
                    if (jubVar != null) {
                        uv2Var.i0.remove(jubVar);
                        uv2Var.j0.remove(Long.valueOf(s8dVar.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    uv2Var.d(false);
                }
                ws7 notificationCenter = uv2Var.getNotificationCenter();
                int i12 = gg7.A5;
                notificationCenter.k(2, 1);
                uv2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    ws7.e().k(ws7.Y4, 1, rf6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                in3 in3Var = (in3) this.c;
                boolean z15 = this.b;
                qa5 qa5Var = (qa5) this.d;
                fn3 fn3Var = (fn3) this.e;
                if (z15) {
                    return;
                }
                in3Var.c = fn3Var;
                qa5Var.setRightText(in3Var.H(fn3Var));
                qa5Var.setRightTextMargin(6);
                in3Var.M.clear();
                in3Var.d = true;
                in3Var.f();
                in3Var.P();
                return;
            case 16:
                my3 my3Var = (my3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                oy3 oy3Var = my3Var.s;
                if (my3Var.r) {
                    if (tLObject3 instanceof kld) {
                        kld kldVar = (kld) tLObject3;
                        fz3 fz3Var = oy3Var.r;
                        ArrayList arrayList7 = oy3Var.n;
                        int i13 = fz3.B1;
                        wi7.c0(fz3Var.a).B1(str6, kldVar);
                        my3Var.h = kldVar.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(kldVar.results);
                        my3Var.f();
                    }
                    oy3Var.d.c(false);
                    my3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                e84 e84Var = (e84) this.d;
                sl8 sl8Var = (sl8) this.e;
                nx6 e = nx6.e(context);
                if (e == null) {
                    log.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    ua3 ua3Var = e84Var.s;
                    ua3Var.getClass();
                    ua3Var.f.a(e);
                }
                LogSessionId g = e.g();
                synchronized (sl8Var) {
                    rl8 rl8Var = sl8Var.b;
                    rl8Var.getClass();
                    rl8Var.a(g);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                sy0 sy0Var = (sy0) this.d;
                wue wueVar3 = (wue) this.e;
                pm.g(str7);
                jy0 jy0Var = sy0Var.c;
                if (z18) {
                    new j41(jy0Var, wueVar3).i(rf6.M0(2131746827, null)).j();
                    return;
                } else {
                    new j41(jy0Var, wueVar3).k(false).j();
                    return;
                }
            case 19:
                rd5 rd5Var = (rd5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                lqb lqbVar2 = (lqb) this.e;
                boolean z19 = this.b;
                if (tLObject4 instanceof kxb) {
                    kxb kxbVar3 = (kxb) tLObject4;
                    if (lqbVar2 != null) {
                        lqbVar2.exported_invite = kxbVar3;
                        return;
                    } else {
                        rd5Var.k1(null, kxbVar3.link, true, z19);
                        return;
                    }
                }
                return;
            case 20:
                sy0 sy0Var2 = (sy0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z20 = this.b;
                bf bfVar = (bf) this.e;
                if (sy0Var2 != null && !sy0Var2.L) {
                    sy0Var2.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z20) {
                        pm.h3(new k(editTextBoldCursor, b3));
                        return;
                    }
                    return;
                }
                if (bfVar == null || !bfVar.isShowing()) {
                    return;
                }
                bfVar.l(true);
                editTextBoldCursor.requestFocus();
                if (z20) {
                    pm.h3(new k(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 21:
                ug5 ug5Var = (ug5) this.c;
                jxb jxbVar2 = (jxb) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (jxbVar2 == null) {
                    ug5Var.f = (kxb) tLObject5;
                    if (z21) {
                        if (ug5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ug5Var.getParentActivity());
                        alertDialog$Builder3.a.X = rf6.M0(2131745553, null);
                        alertDialog$Builder3.a.V = rf6.M0(2131745551, null);
                        alertDialog$Builder3.g(rf6.M0(2131747363, null), null);
                        ug5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                ug5Var.e = false;
                ug5Var.a.f();
                return;
            case 22:
                wz5 wz5Var = (wz5) this.c;
                jxb jxbVar3 = (jxb) this.d;
                boolean z22 = this.b;
                tce tceVar = (tce) this.e;
                e eVar = wz5Var.m1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (jxbVar3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(jxbVar3.text)) {
                        wz5Var.setOnDismissListener(new rz5(wz5Var, z22, (byte) 1));
                    } else {
                        sk.c0(wz5Var.a, jxbVar3, eVar, tceVar, new Object[0]);
                    }
                }
                wz5Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                rf7 rf7Var = (rf7) this.d;
                l5 l5Var = (l5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = rf7Var.b;
                tL_document.id = rf7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = rf7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(l5Var.a).getCurrentDatacenterId();
                le4.I(l5Var.a);
                File M = le4.M(tL_document, null, true, true);
                if (!M.exists()) {
                    pm.h3(new mj6((Object) l5Var, (Object) tL_document, (byte) 17));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    pm.h3(new mj6(mediaController, M, b2));
                    return;
                }
            case 24:
                cw6 cw6Var = (cw6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                cw6Var.getMessagesController().o4(arrayList8, z24);
                cw6Var.getMessagesController().h4(arrayList9, z24);
                return;
            case 25:
                cw6 cw6Var2 = (cw6) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                bm6 bm6Var = (bm6) this.e;
                try {
                    cw6Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = cw6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            qe4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = cw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = cw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i14 = 0;
                    while (i14 < arrayList10.size()) {
                        fac facVar2 = (fac) arrayList10.get(i14);
                        SparseArray sparseArray = (SparseArray) bm6Var.f(z77.E0(facVar2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(facVar2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            z77.G5(facVar2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(facVar2.getObjectSize());
                            facVar2.serializeToStream(nativeByteBuffer);
                            int i15 = i4;
                            while (i15 < arrayList2.size()) {
                                z77 z77Var2 = (z77) arrayList2.get(i15);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, facVar2.id);
                                        sQLitePreparedStatement4.bindInteger(3, z77Var2.j1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, z77.E0(z77Var2.k));
                                        sQLitePreparedStatement4.step();
                                    }
                                    i4++;
                                    i2 = 2;
                                    sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                    i3 = 1;
                                }
                                i15++;
                                i2 = 2;
                                i4 = 0;
                                i3 = 1;
                            }
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                            nativeByteBuffer.reuse();
                        }
                        i14++;
                        i2 = 2;
                        i4 = 0;
                        sQLitePreparedStatement3 = sQLitePreparedStatement;
                        i3 = 1;
                    }
                    SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement3;
                    executeFast.dispose();
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    cw6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                cw6 cw6Var3 = (cw6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof pwb) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        cw6Var3.P1 = (pwb) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        cw6Var3.Q1 = (pwb) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                cw6 cw6Var4 = (cw6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof dpd) {
                    cw6Var4.v1(str8, z27, (dpd) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    cw6Var4.v1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                gg7 gg7Var = (gg7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                c5e c5eVar = (c5e) this.e;
                LongSparseIntArray longSparseIntArray = gg7Var.C0;
                if (tLObject8 != null) {
                    yhd yhdVar = (yhd) tLObject8;
                    gg7Var.o4(yhdVar.users, false);
                    gg7Var.h4(yhdVar.chats, false);
                    gg7Var.getMessagesStorage().s1(yhdVar.users, yhdVar.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    gg7Var.D0 = Math.max(yhdVar.count, yhdVar.blocked.size());
                    gg7Var.E0 = yhdVar.blocked.size() < c5eVar.limit;
                    int size3 = yhdVar.blocked.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        longSparseIntArray.put(z77.G1(yhdVar.blocked.get(i16).peer_id), 1);
                    }
                    gg7Var.B0 = false;
                    gg7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                gg7 gg7Var2 = (gg7) this.c;
                boolean z29 = this.b;
                g8d g8dVar = (g8d) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    gg7Var2.getNotificationCenter().k(2, 64);
                }
                gg7Var2.E5(0, -g8dVar.chat_id, arrayList11);
                gg7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ gi(ea2 ea2Var, iqb iqbVar, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = ea2Var;
        this.c = iqbVar;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ gi(j41 j41Var, boolean z, iqb iqbVar, wue wueVar) {
        this.a = (byte) 1;
        this.d = j41Var;
        this.b = z;
        this.c = iqbVar;
        this.e = wueVar;
    }

    public /* synthetic */ gi(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ gi(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ gi(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gi(String str, int i, sy0 sy0Var, wue wueVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = sy0Var;
        this.e = wueVar;
    }

    public /* synthetic */ gi(boolean z, iqb iqbVar, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = iqbVar;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
