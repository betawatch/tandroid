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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rqb(x9c x9cVar, ArrayList arrayList, vc vcVar) {
        this.a = (byte) 15;
        this.b = x9cVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        re9 re9Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((gm3) obj2).a((TLRPC.Chat) obj);
                break;
            case 1:
                mwb mwbVar = (mwb) obj2;
                mwbVar.b((File) obj, mwbVar.i0);
                bm.f3(new no4(mwbVar, b2));
                break;
            case 2:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                nwb.w = str;
                if (str == null) {
                    nwb.w = String.format("(%.06f, %.06f)", Double.valueOf(nwb.x), Double.valueOf(nwb.y));
                }
                nwb.w1();
                hf9 hf9Var = themeActivity.b;
                if (hf9Var != null && (re9Var = (re9) hf9Var.L(themeActivity.Z)) != null) {
                    View view = re9Var.a;
                    if (view instanceof evb) {
                        ((evb) view).c(kh6.M0(2131753766, "AutoNightUpdateLocation"), nwb.w, false, false);
                        break;
                    }
                }
                break;
            case 3:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof ktb) {
                    ((ktb) view2).setChecked(themeActivity2.getMessagesController().h5());
                    break;
                }
                break;
            case 4:
                dzb dzbVar = (dzb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (dzbVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    dzbVar.C0.c(dzbVar.M0[0]);
                    break;
                }
                break;
            case 5:
                ((mzb) obj2).b0((TLRPC.TL_theme) obj);
                break;
            case 6:
                ((mzb) obj2).a0((String) obj);
                break;
            case 7:
                ((f) obj2).G1((mwb) obj);
                break;
            case 8:
                w0c w0cVar = (w0c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (w0cVar.k && !w0cVar.i) {
                    w0cVar.d.add(new v0c(w0cVar, bitmap));
                    w0cVar.k = false;
                    w0cVar.n.invalidate();
                    break;
                }
                break;
            case 9:
                bm.g((String) obj);
                ((z1c) obj2).b(true);
                break;
            case 10:
                bm.g(pa7.h0(((TLRPC.TodoItem) obj).title, false));
                ((z1c) obj2).b(true);
                break;
            case 11:
                f7c f7cVar = (f7c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i = 0; i < arrayList.size(); i++) {
                    ll7 ll7Var = (ll7) arrayList.get(i);
                    long j = -ll7Var.a;
                    wn6 wn6Var = (wn6) f7cVar.b.f(j);
                    if (wn6Var != null) {
                        wn6Var.l(ll7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) f7cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList2.size()) {
                                break;
                            }
                            if ((f7cVar.getMessagesController().B2(ll7Var.a) ? gi3.n(((TLRPC.TL_forumTopic) arrayList2.get(i2)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i2)).id) == ll7Var.b) {
                                arrayList2.remove(i2);
                                f7cVar.getNotificationCenter().k(dv7.A1, Long.valueOf(-j), Long.valueOf(ll7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    f7cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 12:
                Bundle bundle = new Bundle();
                f8c f8cVar = ((n7c) obj2).b;
                bundle.putLong("dialog_id", -f8cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                f8cVar.presentFragment(new k39(bundle, null));
                break;
            case 13:
                b8c b8cVar = (b8c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = b8cVar.f0;
                f8c f8cVar2 = b8cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ArrayList arrayList5 = f8cVar2.b;
                    if (i3 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        b8cVar.N();
                        if (!arrayList3.isEmpty()) {
                            b8cVar.o0 = false;
                            b8cVar.r0.b(0);
                        }
                        b8cVar.L(str2);
                        break;
                    } else {
                        if (((y7c) arrayList5.get(i3)).c != null && ((y7c) arrayList5.get(i3)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((y7c) arrayList5.get(i3)).c);
                            ((y7c) arrayList5.get(i3)).c.searchQuery = lowerCase;
                        }
                        i3++;
                    }
                }
                break;
            case 14:
                l8c l8cVar = ((h8c) obj2).b.a;
                l8cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                l8cVar.a0();
                break;
            case 15:
                x9c x9cVar = (x9c) obj2;
                xi7.s1(x9cVar.e).j4.d((ArrayList) obj, -x9cVar.f);
                break;
            case 16:
                xi7.s1(((x9c) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            case 17:
                pd2 pd2Var = (pd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (pd2Var != null) {
                    pd2Var.X(tL_messages_transcribedAudio.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 18:
                dv7 dv7Var = (dv7) obj2;
                dbc dbcVar = (dbc) obj;
                dv7Var.n(dbcVar, dv7.a2);
                dv7Var.n(dbcVar, dv7.b2);
                break;
            case 19:
                dcc dccVar = (dcc) obj2;
                TLObject tLObject = (TLObject) obj;
                tr9 tr9Var = dccVar.o1;
                dccVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        dccVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (tr9Var != null) {
                            tr9Var.set(richMessage);
                            dccVar.D1.D(tr9Var);
                            break;
                        }
                    }
                }
                if (dccVar.K1) {
                    dccVar.dismiss();
                    dv7.e().k(dv7.U4, 1, kh6.M0(2131743534, null));
                    break;
                } else {
                    kwb.x(null, 2131743534, new m41((FrameLayout) dccVar.b, dccVar.H0), null);
                    ybc ybcVar = dccVar.s1.e;
                    String str3 = dccVar.r1;
                    dccVar.q1 = str3;
                    ybcVar.setText(dcc.F0(str3, null, null, false));
                    break;
                }
                break;
            case 20:
                lt1 lt1Var = (lt1) obj2;
                ((o8) obj).d(true);
                rcc.a(lt1Var.getContext(), lt1Var.d);
                break;
            case 21:
                ((ndc) obj).K(((lt1) obj2).b, false, false);
                break;
            case 22:
                ((TwoStepVerificationActivity) obj2).r0((byte[]) obj);
                break;
            case 23:
                ((TwoStepVerificationActivity) obj2).q0((TLRPC.TL_error) obj);
                break;
            case 24:
                ((TwoStepVerificationActivity) obj2).j0((TL_account.updatePasswordSettings) obj);
                break;
            case 25:
                ((fgc) obj2).t0((String) obj);
                break;
            case 26:
                Runnable runnable = (Runnable) obj;
                for (nm2 nm2Var : ((fgc) obj2).x.f) {
                    nm2Var.E(0.0f);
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
                ((sgc) obj2).E.onClick((jtb) obj);
                break;
            default:
                njc njcVar = (njc) obj2;
                TLObject tLObject3 = (TLObject) obj;
                njcVar.getClass();
                if (tLObject3 != null) {
                    njcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject3).period / 60;
                    njcVar.getNotificationCenter().k(dv7.x5, new Object[0]);
                    njcVar.r0 = false;
                    njcVar.s0 = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rqb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
