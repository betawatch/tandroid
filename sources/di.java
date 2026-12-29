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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class di implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ di(zz6 zz6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 27;
        this.c = zz6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        ule uleVar;
        rwa rwaVar;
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
                bxb bxbVar = (bxb) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z2 && qe2.T(bxbVar)) {
                    View d = alertDialog$Builder.a.d(-1);
                    if (d instanceof TextView) {
                        TextView textView = (TextView) d;
                        if (zArr[0]) {
                            textView.setText(fj6.M0(qe2.V(bxbVar) ? 2131752355 : 2131751453, null));
                            return;
                        }
                        if (bxbVar.monoforum) {
                            textView.setText(fj6.M0(2131748631, null));
                            return;
                        } else if (bxbVar.megagroup) {
                            textView.setText(fj6.M0(2131748627, null));
                            return;
                        } else {
                            textView.setText(fj6.M0(2131748640, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                v41 v41Var = (v41) this.d;
                boolean z3 = this.b;
                bxb bxbVar2 = (bxb) this.c;
                ule uleVar2 = (ule) this.e;
                o41 I = v41Var.I(R.raw.star_premium_2, z3 ? fj6.M0(2131753436, "BoostingGiveawayCreated") : fj6.M0(2131753547, "BoostingAwardsCreated"), nm.S2(z3 ? fj6.M0(qe2.V(bxbVar2) ? 2131753510 : 2131753509, null) : fj6.M0(qe2.V(bxbVar2) ? 2131753512 : 2131753511, null), yle.pj, 0, new ro0(bxbVar2), uleVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                v81 v81Var = (v81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = v81Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    ((ubf) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    v81Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                yv1 yv1Var = (yv1) this.c;
                wle wleVar = (wle) this.d;
                xle xleVar = (xle) this.e;
                boolean z5 = this.b;
                wle i6 = xleVar.i(false);
                int i7 = wleVar.a;
                UndoView undoView = yv1Var.R3;
                yle.K1(xleVar, false, i7, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    yle.i0(xleVar, i6, true);
                    return;
                }
                return;
            case 5:
                ((yv1) this.c).f9((dc7) this.e, (String) this.d, this.b);
                return;
            case 6:
                kv1 kv1Var = (kv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                dc7 dc7Var = (dc7) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                yv1 yv1Var2 = kv1Var.a;
                zt6.v(null, null, 2131743809, new Object[]{yv1Var2.getMessagesController().E1(gj3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                uk n = uk.n(message.suggested_post.price);
                int f = n.a == vk.b ? yv1Var2.getMessagesController().r4.g.f() : yv1Var2.getMessagesController().r4.d.f();
                if (z6) {
                    n = uk.j((n.b / 1000) * f, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        zt6.v(null, null, 2131743806, new Object[]{n.g(), dc.R0(f)}, spannableStringBuilder);
                    } else {
                        zt6.v(null, null, 2131743805, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    zt6.v(null, null, 2131743807, new Object[]{n.g(), me7.B0(message.suggested_post.schedule_date), dc.R0(f)}, spannableStringBuilder);
                } else {
                    zt6.v(null, null, 2131743804, new Object[]{n.g(), me7.B0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) yv1Var2).currentAccount;
                zt6.v(null, null, 2131743808, new Object[]{Long.valueOf(mk7.w1(i).r4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                o41[] o41VarArr = new o41[1];
                n1 n1Var = new n1(o41VarArr, (byte) 13);
                ze[] zeVarArr = new ze[1];
                ze s0 = qk.s0(yv1Var2, fj6.M0(2131743789, null), spannableStringBuilder, fj6.M0(message.suggested_post.schedule_date == 0 ? 2131747786 : 2131743788, null), false, new yh7((Object) kv1Var, (Object) message, (Object) zeVarArr, (Object) dc7Var, (Object) n1Var, (byte) 19));
                zeVarArr[0] = s0;
                s0.setOnDismissListener(n1Var);
                if (z6 && n.a == vk.a) {
                    h31 a = i31.a(yv1Var2.getParentActivity());
                    uleVar = ((e) yv1Var2).resourceProvider;
                    o41 G = new v41(a, uleVar).G(R.raw.info, 10, fj6.M0(2131743803, null));
                    G.j = 60000;
                    G.k(true);
                    o41VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                wv1 wv1Var = (wv1) this.c;
                wv1Var.t((y24) this.d, (m4d) this.e, this.b);
                wv1Var.p(wv1Var.h);
                qu1 qu1Var = wv1Var.B.q1;
                if (qu1Var == null || (rwaVar = qu1Var.P) == null) {
                    return;
                }
                rwaVar.invalidate();
                return;
            case 8:
                b52 b52Var = (b52) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                b52Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    nm.h3(new bz1(b52Var, new ArrayList(), b2));
                    return;
                }
                String S0 = fj6.D0().S0(lowerCase, true, false);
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
                        v42 v42Var = (v42) arrayList3.get(i9);
                        File file = v42Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < i8) {
                                    String str3 = strArr[i10];
                                    String str4 = v42Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(v42Var);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                }
                nm.h3(new bz1(b52Var, arrayList4, b2));
                return;
            case 9:
                ob2 ob2Var = (ob2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    o2c o2cVar = (o2c) tLObject;
                    ob2Var.p0 = o2cVar;
                    dxb dxbVar = ob2Var.c0;
                    if (dxbVar != null) {
                        dxbVar.exported_invite = o2cVar;
                    }
                    if (z8) {
                        if (ob2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ob2Var.getParentActivity());
                        alertDialog$Builder2.a.X = fj6.M0(2131745553, null);
                        alertDialog$Builder2.a.V = fj6.M0(2131745551, null);
                        alertDialog$Builder2.g(fj6.M0(2131747363, null), null);
                        ob2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                jc6 jc6Var = ob2Var.K;
                if (jc6Var != null) {
                    o2c o2cVar2 = ob2Var.p0;
                    jc6Var.setLink(o2cVar2 != null ? o2cVar2.link : null);
                    ob2Var.K.c(ob2Var.p0, ob2Var.d0);
                    return;
                }
                return;
            case 10:
                lb2 lb2Var = (lb2) this.d;
                bxb bxbVar3 = (bxb) this.c;
                boolean z9 = this.b;
                k36 k36Var = (k36) this.e;
                bxbVar3.join_to_send = z9;
                mk7 messagesController = ((ec2) ((n82) lb2Var.H).e).getMessagesController();
                long j = bxbVar3.id;
                lh7 lh7Var = new lh7((Object) lb2Var, z9, (Object) bxbVar3, (byte) 15);
                ac2 ac2Var = new ac2(lb2Var, k36Var, (byte) 1);
                messagesController.getClass();
                pud pudVar = new pud();
                pudVar.channel = messagesController.j1(j);
                pudVar.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(pudVar, new oe5(messagesController, lh7Var, ac2Var, b), 64);
                return;
            case 11:
                lb2 lb2Var2 = (lb2) this.d;
                bxb bxbVar4 = (bxb) this.c;
                boolean z10 = this.b;
                j36 j36Var = (j36) this.e;
                bxbVar4.join_request = z10;
                ((ec2) ((n82) lb2Var2.H).e).getMessagesController().v5(bxbVar4.id, 0L, z10, false, false, new cc2(lb2Var2, (byte) 0), new ac2(lb2Var2, j36Var, (byte) 2));
                return;
            case 12:
                oe2 oe2Var = (oe2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                bbe bbeVar = (bbe) this.e;
                oe2Var.u = false;
                if (z11) {
                    oe2Var.v = false;
                }
                if (tLObject2 != null) {
                    mjd mjdVar = (mjd) tLObject2;
                    mk7.w1(oe2Var.C.a).o4(mjdVar.users, false);
                    mk7.w1(oe2Var.C.a).h4(mjdVar.chats, false);
                    oe2Var.n(mjdVar.participants, z11, bbeVar.offset, mjdVar.next_offset, mjdVar.version, mjdVar.count);
                    return;
                }
                return;
            case 13:
                tg2 tg2Var = (tg2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                tg2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(tg2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                jx2 jx2Var = (jx2) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                boolean z13 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList6.size();
                boolean z14 = false;
                int i11 = 0;
                while (i11 < size2) {
                    Object obj3 = arrayList6.get(i11);
                    i11++;
                    k2d k2dVar = (k2d) obj3;
                    zzb zzbVar = (zzb) jx2Var.j0.get(Long.valueOf(k2dVar.id));
                    if (zzbVar != null) {
                        jx2Var.i0.remove(zzbVar);
                        jx2Var.j0.remove(Long.valueOf(k2dVar.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    jx2Var.d(false);
                }
                ex7 notificationCenter = jx2Var.getNotificationCenter();
                int i12 = mk7.A5;
                notificationCenter.k(2, 1);
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    ex7.e().k(ex7.Y4, 1, fj6.a0("DeletedFromYourContacts", null, 2131751389, str5));
                    return;
                }
                return;
            case 15:
                yo3 yo3Var = (yo3) this.c;
                boolean z15 = this.b;
                kd5 kd5Var = (kd5) this.d;
                vo3 vo3Var = (vo3) this.e;
                if (z15) {
                    return;
                }
                yo3Var.c = vo3Var;
                kd5Var.setRightText(yo3Var.H(vo3Var));
                kd5Var.setRightTextMargin(6);
                yo3Var.M.clear();
                yo3Var.d = true;
                yo3Var.f();
                yo3Var.P();
                return;
            case 16:
                d04 d04Var = (d04) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                f04 f04Var = d04Var.s;
                if (d04Var.r) {
                    if (tLObject3 instanceof edd) {
                        edd eddVar = (edd) tLObject3;
                        w04 w04Var = f04Var.r;
                        ArrayList arrayList7 = f04Var.n;
                        int i13 = w04.B1;
                        cn7.c0(w04Var.a).B1(str6, eddVar);
                        d04Var.h = eddVar.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(eddVar.results);
                        d04Var.f();
                    }
                    f04Var.d.c(false);
                    d04Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                fa4 fa4Var = (fa4) this.d;
                mq8 mq8Var = (mq8) this.e;
                k17 e = k17.e(context);
                if (e == null) {
                    tgg.g("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    jc3 jc3Var = fa4Var.s;
                    jc3Var.getClass();
                    jc3Var.f.a(e);
                }
                LogSessionId g = e.g();
                synchronized (mq8Var) {
                    lq8 lq8Var = mq8Var.b;
                    lq8Var.getClass();
                    lq8Var.a(g);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                dz0 dz0Var = (dz0) this.d;
                ule uleVar3 = (ule) this.e;
                nm.g(str7);
                uy0 uy0Var = dz0Var.c;
                if (z18) {
                    new v41(uy0Var, uleVar3).i(fj6.M0(2131746827, null)).j();
                    return;
                } else {
                    new v41(uy0Var, uleVar3).k(false).j();
                    return;
                }
            case 19:
                og5 og5Var = (og5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                dxb dxbVar2 = (dxb) this.e;
                boolean z19 = this.b;
                if (tLObject4 instanceof o2c) {
                    o2c o2cVar3 = (o2c) tLObject4;
                    if (dxbVar2 != null) {
                        dxbVar2.exported_invite = o2cVar3;
                        return;
                    } else {
                        og5Var.k1(null, o2cVar3.link, true, z19);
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
                        nm.h3(new k(editTextBoldCursor, b3));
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
                tj5 tj5Var = (tj5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    tj5Var.f = (o2c) tLObject5;
                    if (z21) {
                        if (tj5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(tj5Var.getParentActivity());
                        alertDialog$Builder3.a.X = fj6.M0(2131745553, null);
                        alertDialog$Builder3.a.V = fj6.M0(2131745551, null);
                        alertDialog$Builder3.g(fj6.M0(2131747363, null), null);
                        tj5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                tj5Var.e = false;
                tj5Var.a.f();
                return;
            case 22:
                h36 h36Var = (h36) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                s3e s3eVar = (s3e) this.e;
                e eVar = h36Var.m1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        h36Var.setOnDismissListener(new d36(h36Var, z22, (byte) 0));
                    } else {
                        qk.c0(h36Var.a, tL_error3, eVar, s3eVar, new Object[0]);
                    }
                }
                h36Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                xj7 xj7Var = (xj7) this.d;
                j5 j5Var = (j5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = xj7Var.b;
                tL_document.id = xj7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = xj7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(j5Var.a).getCurrentDatacenterId();
                pg4.I(j5Var.a);
                File M = pg4.M(tL_document, null, true, true);
                if (!M.exists()) {
                    nm.h3(new dn6((Object) j5Var, (Object) tL_document, (byte) 17));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    nm.h3(new dn6(mediaController, M, b2));
                    return;
                }
            case 24:
                zz6 zz6Var = (zz6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z24 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                zz6Var.getMessagesController().o4(arrayList8, z24);
                zz6Var.getMessagesController().h4(arrayList9, z24);
                return;
            case 25:
                zz6 zz6Var2 = (zz6) this.c;
                boolean z25 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                sp6 sp6Var = (sp6) this.e;
                try {
                    zz6Var2.getMessagesStorage().b.beginTransaction();
                    if (z25) {
                        try {
                            executeFast = zz6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            ug4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = zz6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = zz6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i14 = 0;
                    while (i14 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i14);
                        SparseArray sparseArray = (SparseArray) sp6Var.f(dc7.E0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            dc7.G5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i15 = i4;
                            while (i15 < arrayList2.size()) {
                                dc7 dc7Var2 = (dc7) arrayList2.get(i15);
                                while (i4 < i2) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i4 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i3, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(i2, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, dc7Var2.j1());
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, dc7.E0(dc7Var2.k));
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
                    zz6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                zz6 zz6Var3 = (zz6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z26 = this.b;
                if (tLObject6 instanceof a2c) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z26) {
                        zz6Var3.P1 = (a2c) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        zz6Var3.Q1 = (a2c) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 27:
                zz6 zz6Var4 = (zz6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z27 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    zz6Var4.v1(str8, z27, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    zz6Var4.v1(str8, z27, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            case 28:
                mk7 mk7Var = (mk7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z28 = this.b;
                awd awdVar = (awd) this.e;
                LongSparseIntArray longSparseIntArray = mk7Var.C0;
                if (tLObject8 != null) {
                    w9d w9dVar = (w9d) tLObject8;
                    mk7Var.o4(w9dVar.users, false);
                    mk7Var.h4(w9dVar.chats, false);
                    mk7Var.getMessagesStorage().s1(w9dVar.users, w9dVar.chats, true, true);
                    if (z28) {
                        longSparseIntArray.clear();
                    }
                    mk7Var.D0 = Math.max(w9dVar.count, w9dVar.blocked.size());
                    mk7Var.E0 = w9dVar.blocked.size() < awdVar.limit;
                    int size3 = w9dVar.blocked.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        longSparseIntArray.put(dc7.G1(w9dVar.blocked.get(i16).peer_id), 1);
                    }
                    mk7Var.B0 = false;
                    mk7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
            default:
                mk7 mk7Var2 = (mk7) this.c;
                boolean z29 = this.b;
                y1d y1dVar = (y1d) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                if (z29) {
                    mk7Var2.getNotificationCenter().k(2, 64);
                }
                mk7Var2.E5(0, -y1dVar.chat_id, arrayList11);
                mk7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public /* synthetic */ di(lb2 lb2Var, bxb bxbVar, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = lb2Var;
        this.c = bxbVar;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ di(v41 v41Var, boolean z, bxb bxbVar, ule uleVar) {
        this.a = (byte) 1;
        this.d = v41Var;
        this.b = z;
        this.c = bxbVar;
        this.e = uleVar;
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
    public /* synthetic */ di(String str, int i, dz0 dz0Var, ule uleVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = dz0Var;
        this.e = uleVar;
    }

    public /* synthetic */ di(boolean z, bxb bxbVar, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = bxbVar;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
