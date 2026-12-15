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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class apb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ apb(tbc tbcVar, ArrayList arrayList, vc vcVar) {
        this.a = (byte) 16;
        this.b = tbcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        of9 of9Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mj7.s1(((bpb) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                break;
            case 1:
                ((bi3) obj2).a((TLRPC.Chat) obj);
                break;
            case 2:
                dyb dybVar = (dyb) obj2;
                dybVar.b((File) obj, dybVar.i0);
                bm.f3(new dp4(dybVar, b2));
                break;
            case 3:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                eyb.w = str;
                if (str == null) {
                    eyb.w = String.format("(%.06f, %.06f)", Double.valueOf(eyb.x), Double.valueOf(eyb.y));
                }
                eyb.u1();
                eg9 eg9Var = themeActivity.b;
                if (eg9Var != null && (of9Var = (of9) eg9Var.M(themeActivity.Z)) != null) {
                    View view = of9Var.a;
                    if (view instanceof wwb) {
                        ((wwb) view).c(ii6.M0(2131753767, "AutoNightUpdateLocation"), eyb.w, false, false);
                        break;
                    }
                }
                break;
            case 4:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof cvb) {
                    ((cvb) view2).setChecked(themeActivity2.getMessagesController().h5());
                    break;
                }
                break;
            case 5:
                y0c y0cVar = (y0c) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (y0cVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    y0cVar.C0.c(y0cVar.M0[0]);
                    break;
                }
                break;
            case 6:
                ((h1c) obj2).c0((TLRPC.TL_theme) obj);
                break;
            case 7:
                ((h1c) obj2).b0((String) obj);
                break;
            case 8:
                ((f) obj2).G1((dyb) obj);
                break;
            case 9:
                s2c s2cVar = (s2c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (s2cVar.k && !s2cVar.i) {
                    s2cVar.d.add(new r2c(s2cVar, bitmap));
                    s2cVar.k = false;
                    s2cVar.n.invalidate();
                    break;
                }
                break;
            case 10:
                bm.g((String) obj);
                ((u3c) obj2).b(true);
                break;
            case 11:
                bm.g(bb7.h0(((TLRPC.TodoItem) obj).title, false));
                ((u3c) obj2).b(true);
                break;
            case 12:
                b9c b9cVar = (b9c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i = 0; i < arrayList.size(); i++) {
                    zl7 zl7Var = (zl7) arrayList.get(i);
                    long j = -zl7Var.a;
                    uo6 uo6Var = (uo6) b9cVar.b.f(j);
                    if (uo6Var != null) {
                        uo6Var.l(zl7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) b9cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList2.size()) {
                                break;
                            }
                            if ((b9cVar.getMessagesController().B2(zl7Var.a) ? si3.n(((TLRPC.TL_forumTopic) arrayList2.get(i2)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i2)).id) == zl7Var.b) {
                                arrayList2.remove(i2);
                                b9cVar.getNotificationCenter().k(sv7.A1, Long.valueOf(-j), Long.valueOf(zl7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    b9cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 13:
                Bundle bundle = new Bundle();
                bac bacVar = ((j9c) obj2).b;
                bundle.putLong("dialog_id", -bacVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                bacVar.presentFragment(new f49(bundle, null));
                break;
            case 14:
                x9c x9cVar = (x9c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = x9cVar.f0;
                bac bacVar2 = x9cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ArrayList arrayList5 = bacVar2.b;
                    if (i3 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        x9cVar.N();
                        if (!arrayList3.isEmpty()) {
                            x9cVar.o0 = false;
                            x9cVar.r0.b(0);
                        }
                        x9cVar.L(str2);
                        break;
                    } else {
                        if (((u9c) arrayList5.get(i3)).c != null && ((u9c) arrayList5.get(i3)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((u9c) arrayList5.get(i3)).c);
                            ((u9c) arrayList5.get(i3)).c.searchQuery = lowerCase;
                        }
                        i3++;
                    }
                }
                break;
            case 15:
                hac hacVar = ((dac) obj2).b.a;
                hacVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                hacVar.b0();
                break;
            case 16:
                tbc tbcVar = (tbc) obj2;
                mj7.s1(tbcVar.e).j4.d((ArrayList) obj, -tbcVar.f);
                break;
            case 17:
                mj7.s1(((tbc) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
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
                sv7 sv7Var = (sv7) obj2;
                zcc zccVar = (zcc) obj;
                sv7Var.n(zccVar, sv7.a2);
                sv7Var.n(zccVar, sv7.b2);
                break;
            case 20:
                zdc zdcVar = (zdc) obj2;
                TLObject tLObject = (TLObject) obj;
                vs9 vs9Var = zdcVar.o1;
                zdcVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        zdcVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (vs9Var != null) {
                            vs9Var.set(richMessage);
                            zdcVar.D1.D(vs9Var);
                            break;
                        }
                    }
                }
                if (zdcVar.K1) {
                    zdcVar.dismiss();
                    sv7.e().k(sv7.U4, 1, ii6.M0(2131743504, null));
                    break;
                } else {
                    l4c.x(null, 2131743504, new m41((FrameLayout) zdcVar.b, zdcVar.H0), null);
                    udc udcVar = zdcVar.s1.e;
                    String str3 = zdcVar.r1;
                    zdcVar.q1 = str3;
                    udcVar.setText(zdc.F0(str3, null, null, false));
                    break;
                }
                break;
            case 21:
                it1 it1Var = (it1) obj2;
                ((o8) obj).d(true);
                nec.a(it1Var.getContext(), it1Var.d);
                break;
            case 22:
                ((jfc) obj).K(((it1) obj2).b, false, false);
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
                ((vhc) obj2).o0((String) obj);
                break;
            case 27:
                Runnable runnable = (Runnable) obj;
                for (zm2 zm2Var : ((vhc) obj2).s.f) {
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
                ((iic) obj2).E.onClick((bvb) obj);
                break;
        }
    }

    public /* synthetic */ apb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
