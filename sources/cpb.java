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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cpb(vbc vbcVar, ArrayList arrayList, vc vcVar) {
        this.a = (byte) 16;
        this.b = vbcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qf9 qf9Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                oj7.s1(((dpb) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                break;
            case 1:
                ((bi3) obj2).a((TLRPC.Chat) obj);
                break;
            case 2:
                fyb fybVar = (fyb) obj2;
                fybVar.b((File) obj, fybVar.i0);
                bm.f3(new dp4(fybVar, b2));
                break;
            case 3:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                gyb.w = str;
                if (str == null) {
                    gyb.w = String.format("(%.06f, %.06f)", Double.valueOf(gyb.x), Double.valueOf(gyb.y));
                }
                gyb.u1();
                gg9 gg9Var = themeActivity.b;
                if (gg9Var != null && (qf9Var = (qf9) gg9Var.M(themeActivity.Z)) != null) {
                    View view = qf9Var.a;
                    if (view instanceof ywb) {
                        ((ywb) view).c(ki6.M0(2131753767, "AutoNightUpdateLocation"), gyb.w, false, false);
                        break;
                    }
                }
                break;
            case 4:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof evb) {
                    ((evb) view2).setChecked(themeActivity2.getMessagesController().h5());
                    break;
                }
                break;
            case 5:
                a1c a1cVar = (a1c) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (a1cVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    a1cVar.C0.c(a1cVar.M0[0]);
                    break;
                }
                break;
            case 6:
                ((j1c) obj2).c0((TLRPC.TL_theme) obj);
                break;
            case 7:
                ((j1c) obj2).b0((String) obj);
                break;
            case 8:
                ((f) obj2).G1((fyb) obj);
                break;
            case 9:
                u2c u2cVar = (u2c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (u2cVar.k && !u2cVar.i) {
                    u2cVar.d.add(new t2c(u2cVar, bitmap));
                    u2cVar.k = false;
                    u2cVar.n.invalidate();
                    break;
                }
                break;
            case 10:
                bm.g((String) obj);
                ((w3c) obj2).b(true);
                break;
            case 11:
                bm.g(db7.h0(((TLRPC.TodoItem) obj).title, false));
                ((w3c) obj2).b(true);
                break;
            case 12:
                d9c d9cVar = (d9c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i = 0; i < arrayList.size(); i++) {
                    bm7 bm7Var = (bm7) arrayList.get(i);
                    long j = -bm7Var.a;
                    wo6 wo6Var = (wo6) d9cVar.b.f(j);
                    if (wo6Var != null) {
                        wo6Var.l(bm7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) d9cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList2.size()) {
                                break;
                            }
                            if ((d9cVar.getMessagesController().B2(bm7Var.a) ? si3.n(((TLRPC.TL_forumTopic) arrayList2.get(i2)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i2)).id) == bm7Var.b) {
                                arrayList2.remove(i2);
                                d9cVar.getNotificationCenter().k(uv7.A1, Long.valueOf(-j), Long.valueOf(bm7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    d9cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 13:
                Bundle bundle = new Bundle();
                dac dacVar = ((l9c) obj2).b;
                bundle.putLong("dialog_id", -dacVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                dacVar.presentFragment(new h49(bundle, null));
                break;
            case 14:
                z9c z9cVar = (z9c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = z9cVar.f0;
                dac dacVar2 = z9cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ArrayList arrayList5 = dacVar2.b;
                    if (i3 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        z9cVar.N();
                        if (!arrayList3.isEmpty()) {
                            z9cVar.o0 = false;
                            z9cVar.r0.b(0);
                        }
                        z9cVar.L(str2);
                        break;
                    } else {
                        if (((w9c) arrayList5.get(i3)).c != null && ((w9c) arrayList5.get(i3)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((w9c) arrayList5.get(i3)).c);
                            ((w9c) arrayList5.get(i3)).c.searchQuery = lowerCase;
                        }
                        i3++;
                    }
                }
                break;
            case 15:
                jac jacVar = ((fac) obj2).b.a;
                jacVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                jacVar.b0();
                break;
            case 16:
                vbc vbcVar = (vbc) obj2;
                oj7.s1(vbcVar.e).j4.d((ArrayList) obj, -vbcVar.f);
                break;
            case 17:
                oj7.s1(((vbc) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            case 18:
                sd2 sd2Var = (sd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (sd2Var != null) {
                    sd2Var.e0(tL_messages_transcribedAudio.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 19:
                uv7 uv7Var = (uv7) obj2;
                bdc bdcVar = (bdc) obj;
                uv7Var.n(bdcVar, uv7.a2);
                uv7Var.n(bdcVar, uv7.b2);
                break;
            case 20:
                bec becVar = (bec) obj2;
                TLObject tLObject = (TLObject) obj;
                xs9 xs9Var = becVar.o1;
                becVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        becVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (xs9Var != null) {
                            xs9Var.set(richMessage);
                            becVar.D1.D(xs9Var);
                            break;
                        }
                    }
                }
                if (becVar.K1) {
                    becVar.dismiss();
                    uv7.e().k(uv7.U4, 1, ki6.M0(2131743504, null));
                    break;
                } else {
                    n4c.x(null, 2131743504, new m41((FrameLayout) becVar.b, becVar.H0), null);
                    wdc wdcVar = becVar.s1.e;
                    String str3 = becVar.r1;
                    becVar.q1 = str3;
                    wdcVar.setText(bec.F0(str3, null, null, false));
                    break;
                }
                break;
            case 21:
                it1 it1Var = (it1) obj2;
                ((o8) obj).d(true);
                pec.a(it1Var.getContext(), it1Var.d);
                break;
            case 22:
                ((lfc) obj).K(((it1) obj2).b, false, false);
                break;
            case 23:
                ((TwoStepVerificationActivity) obj2).k0((TL_account.updatePasswordSettings) obj);
                break;
            case 24:
                ((TwoStepVerificationActivity) obj2).r0((TLRPC.TL_error) obj);
                break;
            case 25:
                ((TwoStepVerificationActivity) obj2).s0((byte[]) obj);
                break;
            case 26:
                ((xhc) obj2).o0((String) obj);
                break;
            case 27:
                Runnable runnable = (Runnable) obj;
                for (zm2 zm2Var : ((xhc) obj2).s.f) {
                    zm2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 28:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i4 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    break;
                }
                break;
            default:
                ((kic) obj2).E.onClick((dvb) obj);
                break;
        }
    }

    public /* synthetic */ cpb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
