// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gsb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gsb(rbc rbcVar, ArrayList arrayList, vc vcVar) {
        this.a = (byte) 15;
        this.b = rbcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nf9 nf9Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((bi3) obj2).a((TLRPC.Chat) obj);
                break;
            case 1:
                byb bybVar = (byb) obj2;
                bybVar.b((File) obj, bybVar.i0);
                bm.f3(new cp4(bybVar, b2));
                break;
            case 2:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                cyb.w = str;
                if (str == null) {
                    cyb.w = String.format("(%.06f, %.06f)", Double.valueOf(cyb.x), Double.valueOf(cyb.y));
                }
                cyb.u1();
                dg9 dg9Var = themeActivity.b;
                if (dg9Var != null && (nf9Var = (nf9) dg9Var.M(themeActivity.Z)) != null) {
                    View view = nf9Var.a;
                    if (view instanceof uwb) {
                        ((uwb) view).c(hi6.M0(2131753767, "AutoNightUpdateLocation"), cyb.w, false, false);
                        break;
                    }
                }
                break;
            case 3:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof avb) {
                    ((avb) view2).setChecked(themeActivity2.getMessagesController().h5());
                    break;
                }
                break;
            case 4:
                w0c w0cVar = (w0c) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (w0cVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    w0cVar.C0.c(w0cVar.M0[0]);
                    break;
                }
                break;
            case 5:
                ((f1c) obj2).c0((TLRPC.TL_theme) obj);
                break;
            case 6:
                ((f1c) obj2).b0((String) obj);
                break;
            case 7:
                ((f) obj2).G1((byb) obj);
                break;
            case 8:
                q2c q2cVar = (q2c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (q2cVar.k && !q2cVar.i) {
                    q2cVar.d.add(new p2c(q2cVar, bitmap));
                    q2cVar.k = false;
                    q2cVar.n.invalidate();
                    break;
                }
                break;
            case 9:
                bm.g((String) obj);
                ((s3c) obj2).b(true);
                break;
            case 10:
                bm.g(ab7.h0(((TLRPC.TodoItem) obj).title, false));
                ((s3c) obj2).b(true);
                break;
            case 11:
                z8c z8cVar = (z8c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i = 0; i < arrayList.size(); i++) {
                    yl7 yl7Var = (yl7) arrayList.get(i);
                    long j = -yl7Var.a;
                    to6 to6Var = (to6) z8cVar.b.f(j);
                    if (to6Var != null) {
                        to6Var.l(yl7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) z8cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList2.size()) {
                                break;
                            }
                            if ((z8cVar.getMessagesController().B2(yl7Var.a) ? si3.n(((TLRPC.TL_forumTopic) arrayList2.get(i2)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i2)).id) == yl7Var.b) {
                                arrayList2.remove(i2);
                                z8cVar.getNotificationCenter().k(rv7.A1, Long.valueOf(-j), Long.valueOf(yl7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    z8cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 12:
                Bundle bundle = new Bundle();
                z9c z9cVar = ((h9c) obj2).b;
                bundle.putLong("dialog_id", -z9cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                z9cVar.presentFragment(new e49(bundle, null));
                break;
            case 13:
                v9c v9cVar = (v9c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = v9cVar.f0;
                z9c z9cVar2 = v9cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ArrayList arrayList5 = z9cVar2.b;
                    if (i3 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        v9cVar.N();
                        if (!arrayList3.isEmpty()) {
                            v9cVar.o0 = false;
                            v9cVar.r0.b(0);
                        }
                        v9cVar.L(str2);
                        break;
                    } else {
                        if (((s9c) arrayList5.get(i3)).c != null && ((s9c) arrayList5.get(i3)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((s9c) arrayList5.get(i3)).c);
                            ((s9c) arrayList5.get(i3)).c.searchQuery = lowerCase;
                        }
                        i3++;
                    }
                }
                break;
            case 14:
                fac facVar = ((bac) obj2).b.a;
                facVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                facVar.b0();
                break;
            case 15:
                rbc rbcVar = (rbc) obj2;
                lj7.s1(rbcVar.e).j4.d((ArrayList) obj, -rbcVar.f);
                break;
            case 16:
                lj7.s1(((rbc) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            case 17:
                sd2 sd2Var = (sd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (sd2Var != null) {
                    sd2Var.e0(tL_messages_transcribedAudio.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 18:
                rv7 rv7Var = (rv7) obj2;
                xcc xccVar = (xcc) obj;
                rv7Var.n(xccVar, rv7.a2);
                rv7Var.n(xccVar, rv7.b2);
                break;
            case 19:
                xdc xdcVar = (xdc) obj2;
                TLObject tLObject = (TLObject) obj;
                us9 us9Var = xdcVar.o1;
                xdcVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        xdcVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (us9Var != null) {
                            us9Var.set(richMessage);
                            xdcVar.D1.D(us9Var);
                            break;
                        }
                    }
                }
                if (xdcVar.K1) {
                    xdcVar.dismiss();
                    rv7.e().k(rv7.U4, 1, hi6.M0(2131743504, null));
                    break;
                } else {
                    j4c.x(null, 2131743504, new m41((FrameLayout) xdcVar.b, xdcVar.H0), null);
                    sdc sdcVar = xdcVar.s1.e;
                    String str3 = xdcVar.r1;
                    xdcVar.q1 = str3;
                    sdcVar.setText(xdc.F0(str3, null, null, false));
                    break;
                }
                break;
            case 20:
                it1 it1Var = (it1) obj2;
                ((o8) obj).d(true);
                lec.a(it1Var.getContext(), it1Var.d);
                break;
            case 21:
                ((hfc) obj).K(((it1) obj2).b, false, false);
                break;
            case 22:
                ((TwoStepVerificationActivity) obj2).k0((TL_account.updatePasswordSettings) obj);
                break;
            case 23:
                ((TwoStepVerificationActivity) obj2).r0((TLRPC.TL_error) obj);
                break;
            case 24:
                ((TwoStepVerificationActivity) obj2).s0((byte[]) obj);
                break;
            case 25:
                ((thc) obj2).o0((String) obj);
                break;
            case 26:
                Runnable runnable = (Runnable) obj;
                for (zm2 zm2Var : ((thc) obj2).s.f) {
                    zm2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 27:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i4 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    break;
                }
                break;
            case 28:
                ((gic) obj2).E.onClick((zub) obj);
                break;
            default:
                dlc dlcVar = (dlc) obj2;
                TLObject tLObject3 = (TLObject) obj;
                dlcVar.getClass();
                if (tLObject3 != null) {
                    dlcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject3).period / 60;
                    dlcVar.getNotificationCenter().k(rv7.x5, new Object[0]);
                    dlcVar.r0 = false;
                    dlcVar.s0 = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gsb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
