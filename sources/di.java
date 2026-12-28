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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ di(sy6 sy6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = sy6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        wie wieVar;
        wua wuaVar;
        boolean z;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b = 13;
        byte b2 = 3;
        int i2 = 2;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r12 = null;
        String str = null;
        int i3 = 1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                tub tubVar = (tub) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z2 && pe2.T(tubVar)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(ki6.M0(pe2.V(tubVar) ? 2131752355 : 2131751453, null));
                            return;
                        }
                        if (tubVar.monoforum) {
                            textView.setText(ki6.M0(2131748634, null));
                            return;
                        } else if (tubVar.megagroup) {
                            textView.setText(ki6.M0(2131748630, null));
                            return;
                        } else {
                            textView.setText(ki6.M0(2131748643, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                u41 u41Var = (u41) this.d;
                boolean z3 = this.b;
                tub tubVar2 = (tub) this.c;
                wie wieVar2 = (wie) this.e;
                n41 I = u41Var.I(R.raw.star_premium_2, z3 ? ki6.M0(2131753436, "BoostingGiveawayCreated") : ki6.M0(2131753547, "BoostingAwardsCreated"), nm.S2(z3 ? ki6.M0(pe2.V(tubVar2) ? 2131753510 : 2131753509, null) : ki6.M0(pe2.V(tubVar2) ? 2131753512 : 2131753511, null), aje.pj, 0, new ro0(tubVar2), wieVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                u81 u81Var = (u81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = u81Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((d8f) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    u81Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                yv1 yv1Var = (yv1) this.c;
                yie yieVar = (yie) this.d;
                zie zieVar = (zie) this.e;
                boolean z5 = this.b;
                yie i6 = zieVar.i(false);
                int i7 = yieVar.a;
                UndoView undoView = yv1Var.R3;
                aje.K1(zieVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    aje.i0(zieVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((yv1) this.c).f9((String) this.d, (xa7) this.e, this.b);
                return;
            case 6:
                kv1 kv1Var = (kv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                xa7 xa7Var = (xa7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                yv1 yv1Var2 = kv1Var.a;
                ss6.v(null, null, 2131743843, new Object[]{yv1Var2.getMessagesController().E1(fj3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                uk n = uk.n(message.suggested_post.price);
                int f = n.a == vk.b ? yv1Var2.getMessagesController().r4.g.f() : yv1Var2.getMessagesController().r4.d.f();
                if (z6) {
                    n = uk.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        ss6.v(null, null, 2131743840, new Object[]{n.g(), dc.R0(f)}, spannableStringBuilder);
                    } else {
                        ss6.v(null, null, 2131743839, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    ss6.v(null, null, 2131743841, new Object[]{n.g(), gd7.B0(message.suggested_post.schedule_date), dc.R0(f)}, spannableStringBuilder);
                } else {
                    ss6.v(null, null, 2131743838, new Object[]{n.g(), gd7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) yv1Var2).currentAccount;
                ss6.v(null, null, 2131743842, new Object[]{Long.valueOf(gj7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                n41[] n41VarArr = new n41[1];
                n1 n1Var = new n1(n41VarArr, b);
                ze[] zeVarArr = new ze[1];
                ze s0 = qk.s0(yv1Var2, ki6.M0(2131743823, null), spannableStringBuilder, ki6.M0(message.suggested_post.schedule_date == 0 ? 2131747819 : 2131743822, null), false, new sg7((Object) kv1Var, (Object) message, (Object) zeVarArr, (Object) xa7Var, (Object) n1Var, (byte) 19));
                zeVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z6 && n.a == vk.a) {
                    g31 a = h31.a(yv1Var2.getParentActivity());
                    wieVar = ((e) yv1Var2).resourceProvider;
                    n41 G = new u41(a, wieVar).G(R.raw.info, 10, ki6.M0(2131743837, null));
                    G.j = 60000;
                    G.k(true);
                    n41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                wv1 wv1Var = (wv1) this.c;
                wv1Var.t((x24) this.d, (s1d) this.e, this.b);
                wv1Var.p(wv1Var.h);
                pu1 pu1Var = wv1Var.B.q1;
                if (pu1Var == null || (wuaVar = pu1Var.P) == null) {
                    return;
                }
                wuaVar.invalidate();
                return;
            case 8:
                a52 a52Var = (a52) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                a52Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b3 = 16;
                if (lowerCase.length() == 0) {
                    nm.h3(new az1(a52Var, new ArrayList(), b3));
                    return;
                }
                String S0 = ki6.D0().S0(lowerCase, true, false);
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
                        u42 u42Var = (u42) arrayList3.get(i9);
                        File file = u42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = u42Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(u42Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                nm.h3(new az1(a52Var, arrayList4, b3));
                return;
            case 9:
                nb2 nb2Var = (nb2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    xzb xzbVar = (xzb) tLObject;
                    nb2Var.p0 = xzbVar;
                    vub vubVar = nb2Var.c0;
                    if (vubVar != null) {
                        vubVar.exported_invite = xzbVar;
                    }
                    if (z8) {
                        if (nb2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nb2Var.getParentActivity());
                        alertDialog$Builder2.a.X = ki6.M0(2131745586, null);
                        alertDialog$Builder2.a.V = ki6.M0(2131745584, null);
                        alertDialog$Builder2.g(ki6.M0(2131747396, null), null);
                        nb2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                fc6 fc6Var = nb2Var.K;
                if (fc6Var != null) {
                    xzb xzbVar2 = nb2Var.p0;
                    fc6Var.setLink(xzbVar2 != null ? xzbVar2.link : null);
                    nb2Var.K.c(nb2Var.p0, nb2Var.d0);
                    return;
                }
                return;
            case 10:
                kb2 kb2Var = (kb2) this.d;
                tub tubVar3 = (tub) this.c;
                boolean z9 = this.b;
                j36 j36Var = (j36) this.e;
                tubVar3.join_to_send = z9;
                gj7 messagesController = ((dc2) ((m82) kb2Var.H).e).getMessagesController();
                long j = tubVar3.id;
                eg7 eg7Var = new eg7((Object) kb2Var, z9, (Object) tubVar3, (byte) 15);
                zb2 zb2Var = new zb2(kb2Var, j36Var, (byte) 1);
                messagesController.getClass();
                urd urdVar = new urd();
                urdVar.channel = messagesController.j1(j);
                urdVar.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(urdVar, new me5(messagesController, eg7Var, zb2Var, (byte) 22), 64);
                return;
            case 11:
                kb2 kb2Var2 = (kb2) this.d;
                tub tubVar4 = (tub) this.c;
                boolean z10 = this.b;
                i36 i36Var = (i36) this.e;
                tubVar4.join_request = z10;
                ((dc2) ((m82) kb2Var2.H).e).getMessagesController().x5(tubVar4.id, 0L, z10, false, false, new bc2(kb2Var2, (byte) 0), new zb2(kb2Var2, i36Var, (byte) 2));
                return;
            case 12:
                ne2 ne2Var = (ne2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                e8e e8eVar = (e8e) this.e;
                ne2Var.u = false;
                if (z11) {
                    ne2Var.v = false;
                }
                if (tLObject2 != null) {
                    sgd sgdVar = (sgd) tLObject2;
                    gj7.w1(ne2Var.C.a).q4(sgdVar.users, false);
                    gj7.w1(ne2Var.C.a).j4(sgdVar.chats, false);
                    ne2Var.n(sgdVar.participants, z11, e8eVar.offset, sgdVar.next_offset, sgdVar.version, sgdVar.count);
                    return;
                }
                return;
            case 13:
                sg2 sg2Var = (sg2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                sg2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(sg2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                hx2 hx2Var = (hx2) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                boolean z13 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList6.size();
                boolean z14 = false;
                int i11 = 0;
                while (i11 < size2) {
                    Object obj3 = arrayList6.get(i11);
                    i11++;
                    qzc qzcVar = (qzc) obj3;
                    rxb rxbVar = (rxb) hx2Var.j0.get(Long.valueOf(qzcVar.id));
                    if (rxbVar != null) {
                        hx2Var.i0.remove(rxbVar);
                        hx2Var.j0.remove(Long.valueOf(qzcVar.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    hx2Var.d(false);
                }
                yv7 notificationCenter = hx2Var.getNotificationCenter();
                int i12 = gj7.A5;
                notificationCenter.k(2, 1);
                hx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    yv7.e().k(yv7.Y4, 1, ki6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                xo3 xo3Var = (xo3) this.c;
                boolean z15 = this.b;
                id5 id5Var = (id5) this.d;
                uo3 uo3Var = (uo3) this.e;
                if (z15) {
                    return;
                }
                xo3Var.c = uo3Var;
                id5Var.setRightText(xo3Var.H(uo3Var));
                id5Var.setRightTextMargin(6);
                xo3Var.M.clear();
                xo3Var.d = true;
                xo3Var.f();
                xo3Var.P();
                return;
            case 16:
                c04 c04Var = (c04) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                e04 e04Var = c04Var.s;
                if (c04Var.r) {
                    if (tLObject3 instanceof kad) {
                        kad kadVar = (kad) tLObject3;
                        v04 v04Var = e04Var.r;
                        ArrayList arrayList7 = e04Var.n;
                        int i13 = v04.B1;
                        xl7.b0(v04Var.a).A1(str6, kadVar);
                        c04Var.h = kadVar.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(kadVar.results);
                        c04Var.f();
                    }
                    e04Var.d.c(false);
                    c04Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                ea4 ea4Var = (ea4) this.d;
                uo8 uo8Var = (uo8) this.e;
                d07 e = d07.e(context);
                if (e == null) {
                    cdg.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    ic3 ic3Var = ea4Var.s;
                    ic3Var.getClass();
                    ic3Var.f.a(e);
                }
                LogSessionId g = e.g();
                synchronized (uo8Var) {
                    to8 to8Var = uo8Var.b;
                    to8Var.getClass();
                    to8Var.a(g);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                dz0 dz0Var = (dz0) this.d;
                wie wieVar3 = (wie) this.e;
                nm.g(str7);
                uy0 uy0Var = dz0Var.c;
                if (z18) {
                    new u41(uy0Var, wieVar3).i(ki6.M0(2131746860, null)).j();
                    return;
                } else {
                    new u41(uy0Var, wieVar3).k(false).j();
                    return;
                }
            case 19:
                mg5 mg5Var = (mg5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                vub vubVar2 = (vub) this.e;
                boolean z19 = this.b;
                if (tLObject4 instanceof xzb) {
                    xzb xzbVar3 = (xzb) tLObject4;
                    if (vubVar2 != null) {
                        vubVar2.exported_invite = xzbVar3;
                        return;
                    } else {
                        mg5Var.k1(null, xzbVar3.link, true, z19);
                        return;
                    }
                }
                return;
            case 20:
                dz0 dz0Var2 = (dz0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z20 = this.b;
                ze zeVar = (ze) this.e;
                if (dz0Var2 != null && !dz0Var2.L) {
                    dz0Var2.s0(true);
                    editTextBoldCursor.requestFocus();
                    if (z20) {
                        nm.h3(new k(editTextBoldCursor, b2));
                        return;
                    }
                    return;
                }
                if (zeVar == null || !zeVar.isShowing()) {
                    return;
                }
                zeVar.l(true);
                editTextBoldCursor.requestFocus();
                if (z20) {
                    nm.h3(new k(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 21:
                rj5 rj5Var = (rj5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    rj5Var.f = (xzb) tLObject5;
                    if (z21) {
                        if (rj5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rj5Var.getParentActivity());
                        alertDialog$Builder3.a.X = ki6.M0(2131745586, null);
                        alertDialog$Builder3.a.V = ki6.M0(2131745584, null);
                        alertDialog$Builder3.g(ki6.M0(2131747396, null), null);
                        rj5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                rj5Var.e = false;
                rj5Var.a.f();
                return;
            case 22:
                g36 g36Var = (g36) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                v0e v0eVar = (v0e) this.e;
                e eVar = g36Var.m1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        g36Var.setOnDismissListener(new c36(g36Var, z22, (byte) 0));
                    } else {
                        qk.c0(g36Var.a, tL_error3, eVar, v0eVar, new Object[0]);
                    }
                }
                g36Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                si7 si7Var = (si7) this.d;
                j5 j5Var = (j5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = si7Var.b;
                tL_document.id = si7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = si7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(j5Var.a).getCurrentDatacenterId();
                og4.I(j5Var.a);
                File M = og4.M(tL_document, null, true, true);
                if (!M.exists()) {
                    nm.h3(new vm6((Object) j5Var, (Object) tL_document, (byte) 14));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    nm.h3(new vm6(mediaController, M, b));
                    return;
                }
            case 24:
                sy6 sy6Var = (sy6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                sy6Var.getMessagesController().q4(arrayList8, z24);
                sy6Var.getMessagesController().j4(arrayList9, z24);
                return;
            case 25:
                sy6 sy6Var2 = (sy6) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                xo6 xo6Var = (xo6) this.e;
                try {
                    sy6Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = sy6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            tg4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = sy6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = sy6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i14 = 0;
                    while (i14 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i14);
                        SparseArray sparseArray = (SparseArray) xo6Var.f(xa7.E0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            xa7.F5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i15 = i4;
                            while (i15 < arrayList2.size()) {
                                xa7 xa7Var2 = (xa7) arrayList2.get(i15);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, xa7Var2.j1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, xa7.E0(xa7Var2.k));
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
                    sy6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                sy6 sy6Var3 = (sy6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof jzb) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        sy6Var3.P1 = (jzb) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        sy6Var3.Q1 = (jzb) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                sy6 sy6Var4 = (sy6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    sy6Var4.v1(str8, z27, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    sy6Var4.v1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                gj7 gj7Var = (gj7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                ftd ftdVar = (ftd) this.e;
                LongSparseIntArray longSparseIntArray = gj7Var.C0;
                if (tLObject8 != null) {
                    c7d c7dVar = (c7d) tLObject8;
                    gj7Var.q4(c7dVar.users, false);
                    gj7Var.j4(c7dVar.chats, false);
                    gj7Var.getMessagesStorage().r1(c7dVar.users, c7dVar.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    gj7Var.D0 = Math.max(c7dVar.count, c7dVar.blocked.size());
                    gj7Var.E0 = c7dVar.blocked.size() < ftdVar.limit;
                    int size3 = c7dVar.blocked.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        longSparseIntArray.put(xa7.G1(c7dVar.blocked.get(i16).peer_id), 1);
                    }
                    gj7Var.B0 = false;
                    gj7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                gj7 gj7Var2 = (gj7) this.c;
                boolean z29 = this.b;
                ezc ezcVar = (ezc) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    gj7Var2.getNotificationCenter().k(2, 64);
                }
                gj7Var2.G5(0, -ezcVar.chat_id, arrayList11);
                gj7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ di(kb2 kb2Var, tub tubVar, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = kb2Var;
        this.c = tubVar;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ di(u41 u41Var, boolean z, tub tubVar, wie wieVar) {
        this.a = (byte) 1;
        this.d = u41Var;
        this.b = z;
        this.c = tubVar;
        this.e = wieVar;
    }

    public /* synthetic */ di(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ di(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ di(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ di(String str, int i, dz0 dz0Var, wie wieVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = dz0Var;
        this.e = wieVar;
    }

    public /* synthetic */ di(boolean z, tub tubVar, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = tubVar;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
