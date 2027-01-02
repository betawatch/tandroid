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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hi(ut6 ut6Var, bvb bvbVar, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = ut6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        ave aveVar;
        dla dlaVar;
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
                jlb jlbVar = (jlb) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z2 && lc2.T(jlbVar)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(md6.M0(lc2.V(jlbVar) ? 2131752355 : 2131751453, null));
                            return;
                        }
                        if (jlbVar.monoforum) {
                            textView.setText(md6.M0(2131748631, null));
                            return;
                        } else if (jlbVar.megagroup) {
                            textView.setText(md6.M0(2131748627, null));
                            return;
                        } else {
                            textView.setText(md6.M0(2131748640, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                d41 d41Var = (d41) this.d;
                boolean z3 = this.b;
                jlb jlbVar2 = (jlb) this.c;
                ave aveVar2 = (ave) this.e;
                w31 I = d41Var.I(R.raw.star_premium_2, z3 ? md6.M0(2131753436, "BoostingGiveawayCreated") : md6.M0(2131753547, "BoostingAwardsCreated"), pm.S2(z3 ? md6.M0(lc2.V(jlbVar2) ? 2131753510 : 2131753509, null) : md6.M0(lc2.V(jlbVar2) ? 2131753512 : 2131753511, null), eve.pj, 0, new io0(jlbVar2), aveVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                d81 d81Var = (d81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = d81Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((xjf) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    d81Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                ku1 ku1Var = (ku1) this.c;
                cve cveVar = (cve) this.d;
                dve dveVar = (dve) this.e;
                boolean z5 = this.b;
                cve i6 = dveVar.i(false);
                int i7 = cveVar.a;
                UndoView undoView = ku1Var.R3;
                eve.K1(dveVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    eve.i0(dveVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((ku1) this.c).f9((n57) this.e, (String) this.d, this.b);
                return;
            case 6:
                wt1 wt1Var = (wt1) this.c;
                a9c a9cVar = (a9c) this.d;
                boolean z6 = this.b;
                n57 n57Var = (n57) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ku1 ku1Var2 = wt1Var.a;
                tm6.w(null, null, 2131743745, new Object[]{ku1Var2.getMessagesController().E1(pth.n(a9cVar.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                wk n = wk.n(a9cVar.suggested_post.price);
                int f = n.a == xk.b ? ku1Var2.getMessagesController().r4.g.f() : ku1Var2.getMessagesController().r4.d.f();
                if (z6) {
                    n = wk.j((n.b / 1000) * f, n.a);
                }
                if (a9cVar.suggested_post.schedule_date == 0) {
                    if (z6) {
                        tm6.w(null, null, 2131743742, new Object[]{n.g(), fc.R0(f)}, spannableStringBuilder);
                    } else {
                        tm6.w(null, null, 2131743741, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    tm6.w(null, null, 2131743743, new Object[]{n.g(), r77.B0(a9cVar.suggested_post.schedule_date), fc.R0(f)}, spannableStringBuilder);
                } else {
                    tm6.w(null, null, 2131743740, new Object[]{n.g(), r77.B0(a9cVar.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) ku1Var2).currentAccount;
                tm6.w(null, null, 2131743744, new Object[]{Long.valueOf(rd7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                w31[] w31VarArr = new w31[1];
                n1 n1Var = new n1(w31VarArr, (byte) 13);
                bf[] bfVarArr = new bf[1];
                bf s0 = sk.s0(ku1Var2, md6.M0(2131743725, null), spannableStringBuilder, md6.M0(a9cVar.suggested_post.schedule_date == 0 ? 2131747786 : 2131743724, null), false, new ib7((Object) wt1Var, (Object) a9cVar, (Object) bfVarArr, (Object) n57Var, (Object) n1Var, (byte) 19));
                bfVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z6 && n.a == xk.a) {
                    q21 a = r21.a(ku1Var2.getParentActivity());
                    aveVar = ((e) ku1Var2).resourceProvider;
                    w31 G = new d41(a, aveVar).G(R.raw.info, 10, md6.M0(2131743739, null));
                    G.j = 60000;
                    G.k(true);
                    w31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                iu1 iu1Var = (iu1) this.c;
                iu1Var.t((oz3) this.d, (mbd) this.e, this.b);
                iu1Var.p(iu1Var.h);
                it1 it1Var = iu1Var.B.q1;
                if (it1Var == null || (dlaVar = it1Var.P) == null) {
                    return;
                }
                dlaVar.invalidate();
                return;
            case 8:
                k32 k32Var = (k32) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                k32Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new nx1(k32Var, new ArrayList(), b2));
                    return;
                }
                String S0 = md6.D0().S0(lowerCase, true, false);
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
                        e32 e32Var = (e32) arrayList3.get(i9);
                        File file = e32Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = e32Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(e32Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                pm.h3(new nx1(k32Var, arrayList4, b2));
                return;
            case 9:
                m92 m92Var = (m92) this.c;
                bvb bvbVar = (bvb) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (bvbVar == null) {
                    cvb cvbVar = (cvb) tLObject;
                    m92Var.p0 = cvbVar;
                    nlb nlbVar = m92Var.c0;
                    if (nlbVar != null) {
                        nlbVar.exported_invite = cvbVar;
                    }
                    if (z8) {
                        if (m92Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(m92Var.getParentActivity());
                        alertDialog$Builder2.a.X = md6.M0(2131745553, null);
                        alertDialog$Builder2.a.V = md6.M0(2131745551, null);
                        alertDialog$Builder2.g(md6.M0(2131747363, null), null);
                        m92Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                s66 s66Var = m92Var.K;
                if (s66Var != null) {
                    cvb cvbVar2 = m92Var.p0;
                    s66Var.setLink(cvbVar2 != null ? cvbVar2.link : null);
                    m92Var.K.c(m92Var.p0, m92Var.d0);
                    return;
                }
                return;
            case 10:
                k92 k92Var = (k92) this.d;
                jlb jlbVar3 = (jlb) this.c;
                boolean z9 = this.b;
                xx5 xx5Var = (xx5) this.e;
                jlbVar3.join_to_send = z9;
                rd7 messagesController = ((ba2) ((st) k92Var.H).e).getMessagesController();
                long j = jlbVar3.id;
                xa7 xa7Var = new xa7((Object) k92Var, z9, (Object) jlbVar3, (byte) 15);
                x92 x92Var = new x92(k92Var, xx5Var, (byte) 1);
                messagesController.getClass();
                w3e w3eVar = new w3e();
                w3eVar.channel = messagesController.j1(j);
                w3eVar.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(w3eVar, new y95(messagesController, xa7Var, x92Var, b), 64);
                return;
            case 11:
                k92 k92Var2 = (k92) this.d;
                jlb jlbVar4 = (jlb) this.c;
                boolean z10 = this.b;
                wx5 wx5Var = (wx5) this.e;
                jlbVar4.join_request = z10;
                ((ba2) ((st) k92Var2.H).e).getMessagesController().v5(jlbVar4.id, 0L, z10, false, false, new z92(k92Var2, (byte) 0), new x92(k92Var2, wx5Var, (byte) 2));
                return;
            case 12:
                jc2 jc2Var = (jc2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                kke kkeVar = (kke) this.e;
                jc2Var.u = false;
                if (z11) {
                    jc2Var.v = false;
                }
                if (tLObject2 != null) {
                    msd msdVar = (msd) tLObject2;
                    rd7.w1(jc2Var.C.a).o4(msdVar.users, false);
                    rd7.w1(jc2Var.C.a).h4(msdVar.chats, false);
                    jc2Var.n(msdVar.participants, z11, kkeVar.offset, msdVar.next_offset, msdVar.version, msdVar.count);
                    return;
                }
                return;
            case 13:
                le2 le2Var = (le2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                le2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(le2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                wu2 wu2Var = (wu2) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                boolean z13 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList6.size();
                boolean z14 = false;
                int i11 = 0;
                while (i11 < size2) {
                    Object obj3 = arrayList6.get(i11);
                    i11++;
                    w8d w8dVar = (w8d) obj3;
                    ppb ppbVar = (ppb) wu2Var.j0.get(Long.valueOf(w8dVar.id));
                    if (ppbVar != null) {
                        wu2Var.i0.remove(ppbVar);
                        wu2Var.j0.remove(Long.valueOf(w8dVar.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    wu2Var.d(false);
                }
                jq7 notificationCenter = wu2Var.getNotificationCenter();
                int i12 = rd7.A5;
                notificationCenter.k(2, 1);
                wu2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    jq7.e().k(jq7.Y4, 1, md6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                uw9 uw9Var = (uw9) this.c;
                boolean z15 = this.b;
                u85 u85Var = (u85) this.d;
                yl3 yl3Var = (yl3) this.e;
                if (z15) {
                    return;
                }
                uw9Var.c = yl3Var;
                u85Var.setRightText(uw9Var.H(yl3Var));
                u85Var.setRightTextMargin(6);
                uw9Var.M.clear();
                uw9Var.d = true;
                uw9Var.f();
                uw9Var.P();
                return;
            case 16:
                zw3 zw3Var = (zw3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                bx3 bx3Var = zw3Var.s;
                if (zw3Var.r) {
                    if (tLObject3 instanceof old) {
                        old oldVar = (old) tLObject3;
                        sx3 sx3Var = bx3Var.r;
                        ArrayList arrayList7 = bx3Var.n;
                        int i13 = sx3.B1;
                        hg7.c0(sx3Var.a).B1(str6, oldVar);
                        zw3Var.h = oldVar.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(oldVar.results);
                        zw3Var.f();
                    }
                    bx3Var.d.c(false);
                    zw3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                m64 m64Var = (m64) this.d;
                yi8 yi8Var = (yi8) this.e;
                fv6 g = fv6.g(context);
                if (g == null) {
                    dog.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    p93 p93Var = m64Var.s;
                    p93Var.getClass();
                    p93Var.f.a(g);
                }
                LogSessionId i14 = g.i();
                synchronized (yi8Var) {
                    xi8 xi8Var = yi8Var.b;
                    xi8Var.getClass();
                    xi8Var.a(i14);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                ny0 ny0Var = (ny0) this.d;
                ave aveVar3 = (ave) this.e;
                pm.g(str7);
                ey0 ey0Var = ny0Var.c;
                if (z18) {
                    new d41(ey0Var, aveVar3).i(md6.M0(2131746827, null)).j();
                    return;
                } else {
                    new d41(ey0Var, aveVar3).k(false).j();
                    return;
                }
            case 19:
                vb5 vb5Var = (vb5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                nlb nlbVar2 = (nlb) this.e;
                boolean z19 = this.b;
                if (tLObject4 instanceof cvb) {
                    cvb cvbVar3 = (cvb) tLObject4;
                    if (nlbVar2 != null) {
                        nlbVar2.exported_invite = cvbVar3;
                        return;
                    } else {
                        vb5Var.k1(null, cvbVar3.link, true, z19);
                        return;
                    }
                }
                return;
            case 20:
                ny0 ny0Var2 = (ny0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z20 = this.b;
                bf bfVar = (bf) this.e;
                if (ny0Var2 != null && !ny0Var2.L) {
                    ny0Var2.s0(true);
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
                ye5 ye5Var = (ye5) this.c;
                bvb bvbVar2 = (bvb) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (bvbVar2 == null) {
                    ye5Var.f = (cvb) tLObject5;
                    if (z21) {
                        if (ye5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ye5Var.getParentActivity());
                        alertDialog$Builder3.a.X = md6.M0(2131745553, null);
                        alertDialog$Builder3.a.V = md6.M0(2131745551, null);
                        alertDialog$Builder3.g(md6.M0(2131747363, null), null);
                        ye5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                ye5Var.e = false;
                ye5Var.a.f();
                return;
            case 22:
                ux5 ux5Var = (ux5) this.c;
                bvb bvbVar3 = (bvb) this.d;
                boolean z22 = this.b;
                zce zceVar = (zce) this.e;
                e eVar = ux5Var.m1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (bvbVar3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(bvbVar3.text)) {
                        ux5Var.setOnDismissListener(new px5(ux5Var, z22, (byte) 1));
                    } else {
                        sk.c0(ux5Var.a, bvbVar3, eVar, zceVar, new Object[0]);
                    }
                }
                ux5Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                cd7 cd7Var = (cd7) this.d;
                l5 l5Var = (l5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                rsb rsbVar = new rsb();
                rsbVar.access_hash = cd7Var.b;
                rsbVar.id = cd7Var.a;
                rsbVar.mime_type = "sound/ogg";
                rsbVar.file_reference = cd7Var.c;
                rsbVar.dc_id = ConnectionsManager.getInstance(l5Var.a).getCurrentDatacenterId();
                sc4.I(l5Var.a);
                File M = sc4.M(rsbVar, null, true, true);
                if (!M.exists()) {
                    pm.h3(new hh6((Object) l5Var, (Object) rsbVar, (byte) 17));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    pm.h3(new hh6(mediaController, M, b2));
                    return;
                }
            case 24:
                ut6 ut6Var = (ut6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                ut6Var.getMessagesController().o4(arrayList8, z24);
                ut6Var.getMessagesController().h4(arrayList9, z24);
                return;
            case 25:
                ut6 ut6Var2 = (ut6) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                xj6 xj6Var = (xj6) this.e;
                try {
                    ut6Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = ut6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            xc4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = ut6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = ut6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i15 = 0;
                    while (i15 < arrayList10.size()) {
                        a9c a9cVar2 = (a9c) arrayList10.get(i15);
                        SparseArray sparseArray = (SparseArray) xj6Var.f(n57.E0(a9cVar2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(a9cVar2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            n57.G5(a9cVar2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(a9cVar2.getObjectSize());
                            a9cVar2.serializeToStream(nativeByteBuffer);
                            int i16 = i4;
                            while (i16 < arrayList2.size()) {
                                n57 n57Var2 = (n57) arrayList2.get(i16);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, a9cVar2.id);
                                        sQLitePreparedStatement4.bindInteger(3, n57Var2.j1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, n57.E0(n57Var2.k));
                                        sQLitePreparedStatement4.step();
                                    }
                                    i4++;
                                    i2 = 2;
                                    sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                    i3 = 1;
                                }
                                i16++;
                                i2 = 2;
                                i4 = 0;
                                i3 = 1;
                            }
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                            nativeByteBuffer.reuse();
                        }
                        i15++;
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
                    ut6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 26:
                ut6 ut6Var3 = (ut6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof vtb) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        ut6Var3.P1 = (vtb) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        ut6Var3.Q1 = (vtb) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                ut6 ut6Var4 = (ut6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof jpd) {
                    ut6Var4.v1(str8, z27, (jpd) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    ut6Var4.v1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                rd7 rd7Var = (rd7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                h5e h5eVar = (h5e) this.e;
                LongSparseIntArray longSparseIntArray = rd7Var.C0;
                if (tLObject8 != null) {
                    cid cidVar = (cid) tLObject8;
                    rd7Var.o4(cidVar.users, false);
                    rd7Var.h4(cidVar.chats, false);
                    rd7Var.getMessagesStorage().s1(cidVar.users, cidVar.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    rd7Var.D0 = Math.max(cidVar instanceof eid ? ((eid) cidVar).count : 0, cidVar.blocked.size());
                    rd7Var.E0 = cidVar.blocked.size() < h5eVar.limit;
                    int size3 = cidVar.blocked.size();
                    for (int i17 = 0; i17 < size3; i17++) {
                        longSparseIntArray.put(n57.G1(cidVar.blocked.get(i17).peer_id), 1);
                    }
                    rd7Var.B0 = false;
                    rd7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                rd7 rd7Var2 = (rd7) this.c;
                boolean z29 = this.b;
                k8d k8dVar = (k8d) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    rd7Var2.getNotificationCenter().k(2, 64);
                }
                rd7Var2.E5(0, -k8dVar.chat_id, arrayList11);
                rd7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ hi(k92 k92Var, jlb jlbVar, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = k92Var;
        this.c = jlbVar;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ hi(d41 d41Var, boolean z, jlb jlbVar, ave aveVar) {
        this.a = (byte) 1;
        this.d = d41Var;
        this.b = z;
        this.c = jlbVar;
        this.e = aveVar;
    }

    public /* synthetic */ hi(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ hi(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ hi(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hi(String str, int i, ny0 ny0Var, ave aveVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = ny0Var;
        this.e = aveVar;
    }

    public /* synthetic */ hi(boolean z, jlb jlbVar, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = jlbVar;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
