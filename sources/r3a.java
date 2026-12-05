// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r3a(fla flaVar, TLObject tLObject, Context context) {
        this.a = (byte) 17;
        this.b = flaVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b;
        TLRPC.Chat M0;
        byte b2 = 25;
        byte b3 = 4;
        byte b4 = 3;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                z3a z3aVar = (z3a) this.b;
                rl3 rl3Var = (rl3) this.c;
                z3aVar.S();
                c41.b0(rl3Var).c(ag6.M0(2131754481, null)).j();
                break;
            case 1:
                p4a p4aVar = (p4a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                p4aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                p4aVar.getSendMessagesHelper().c0(message2.id);
                p4aVar.getSendMessagesHelper().h0(message2.id, false);
                break;
            case 2:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                pj8 pj8Var = (pj8) this.c;
                secretMediaViewer.L = false;
                pj8Var.a.v0(false, true);
                break;
            case 3:
                ((SecretMediaViewer) ((cq4) this.b).c).i((File) this.c);
                break;
            case 4:
                ((l5a) this.b).sendAccessibilityEvent((View) this.c, 4);
                break;
            case 5:
                g8a g8aVar = (g8a) this.b;
                e eVar = (e) this.c;
                g8aVar.v(null, false, false);
                eVar.presentFragment(new StickersActivity(5, g8aVar.M0));
                v7a v7aVar = g8aVar.V1;
                if (v7aVar != null) {
                    v7aVar.run();
                    break;
                }
                break;
            case 6:
                k8a k8aVar = (k8a) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = k8aVar.T1;
                k8aVar.l2 = false;
                k8aVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    kh7.s1(k8aVar.a).k4(messages_messages.users, false);
                    kh7.s1(k8aVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Message message3 = arrayList2.get(i);
                        i++;
                        arrayList.add(new e97(k8aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList.size() < messages_messages.count) {
                        z = true;
                    }
                    k8aVar.j2 = z;
                    k8aVar.i2 = messages_messages.next_rate;
                } else {
                    k8aVar.j2 = false;
                    k8aVar.i2 = 0;
                }
                k8aVar.f2.O(true);
                break;
            case 7:
                k8a k8aVar2 = (k8a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                k8aVar2.A2 = false;
                k8aVar2.S1.addAll(arrayList3);
                k8aVar2.f2.O(true);
                break;
            case 8:
                eaa eaaVar = (eaa) this.b;
                String str = (String) this.c;
                eaaVar.f = null;
                raa raaVar = eaaVar.h;
                raaVar.R = false;
                raaVar.P.c = str.toLowerCase();
                raaVar.e();
                break;
            case 9:
                kea keaVar = (kea) this.b;
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                keaVar.getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                break;
            case 10:
                kea keaVar2 = (kea) this.b;
                e97 e97Var = (e97) this.c;
                if (e97Var != null && (message = e97Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        keaVar2.getNotificationCenter().k(52, Long.valueOf(e97.B0(e97Var.k)), tg4.u(e97Var));
                        break;
                    }
                }
                break;
            case 11:
                zda zdaVar = (zda) this.b;
                String str2 = (String) this.c;
                bea beaVar = zdaVar.b;
                HashSet hashSet = beaVar.c;
                hashSet.remove(str2);
                kea keaVar3 = beaVar.q;
                keaVar3.getNotificationCenter().k(rt7.x1, Long.valueOf(beaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = beaVar.g;
                    tL_messages_startHistoryImport.import_id = beaVar.k;
                    keaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new aea(beaVar, tL_messages_startHistoryImport));
                    break;
                }
                break;
            case 12:
                fea feaVar = (fea) this.b;
                String str3 = (String) this.c;
                HashMap hashMap = feaVar.a;
                hashMap.remove(str3);
                feaVar.o.getNotificationCenter().k(rt7.y1, feaVar.e);
                if (hashMap.isEmpty()) {
                    feaVar.b();
                    break;
                }
                break;
            case 13:
                uea ueaVar = (uea) this.b;
                bw1 bw1Var = (bw1) this.c;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ueaVar.dismiss();
                    break;
                }
                break;
            case 14:
                ((WindowManager) this.c).removeView(((uea) this.b).C);
                break;
            case 15:
                nia niaVar = (nia) this.b;
                pl.g((String) this.c);
                c41.b0(niaVar).k(false).j();
                break;
            case 16:
                ((nia) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 17:
                fla flaVar = (fla) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    flaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    flaVar.Q0();
                    if (flaVar.d2) {
                        flaVar.A0();
                    }
                }
                flaVar.c2 = false;
                break;
            case 18:
                xoa xoaVar = (xoa) this.b;
                yx8 yx8Var = (yx8) this.c;
                xoaVar.G = null;
                xoaVar.H = null;
                yx8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new x49((Object) yx8Var, (byte) 18)).start();
                break;
            case 19:
                f4b f4bVar = (f4b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                f4bVar.e = !f4bVar.e;
                runnableArr[0].run();
                f4bVar.k(true);
                break;
            case 20:
                bqa bqaVar = (bqa) this.b;
                gdb gdbVar = (gdb) this.c;
                dna dnaVar = bqaVar.c0;
                if (dnaVar != null) {
                    int i2 = gdbVar.a;
                    dnaVar.b.e(i2, dnaVar.d.i(i2));
                    break;
                }
                break;
            case 21:
                c41.b0(((ooa) this.b).f.y1).Q(R.raw.contact_check, 36, ag6.a0(null, null, 2131742335, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 22:
                yoa yoaVar = (yoa) this.b;
                String str4 = (String) this.c;
                if (!yoaVar.w.w1[yoaVar.r].a.isEmpty() && ((b = yoaVar.r) == 1 || b == 4)) {
                    e97 e97Var2 = (e97) a10.g(1, yoaVar.w.w1[b].a);
                    int f1 = e97Var2.f1();
                    long B0 = e97.B0(e97Var2.k);
                    bqa bqaVar2 = yoaVar.w;
                    yoaVar.F(f1, B0, bqaVar2.m1 == bqaVar2.y1.getUserConfig().e() ? e97Var2.Q1() : 0L, str4);
                } else if (yoaVar.r == 3) {
                    bqa bqaVar3 = yoaVar.w;
                    yoaVar.F(0, bqaVar3.m1, bqaVar3.G, str4);
                }
                byte b5 = yoaVar.r;
                if (b5 == 1 || b5 == 4) {
                    ArrayList arrayList4 = new ArrayList(yoaVar.w.w1[yoaVar.r].a);
                    yoaVar.s++;
                    Utilities.g.b(new ts9(yoaVar, str4, arrayList4, b2));
                    break;
                }
                break;
            case 23:
                yoa yoaVar2 = (yoa) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                bqa bqaVar4 = yoaVar2.w;
                boolean z2 = bqaVar4.Y0;
                xoa[] xoaVarArr = bqaVar4.n0;
                if (z2) {
                    yoaVar2.s--;
                    int b6 = yoaVar2.b();
                    yoaVar2.d = arrayList5;
                    int b7 = yoaVar2.b();
                    if (yoaVar2.s == 0 || b7 != 0) {
                        bqaVar4.E1(false);
                    }
                    for (int i3 = 0; i3 < xoaVarArr.length; i3++) {
                        xoa xoaVar2 = xoaVarArr[i3];
                        if (xoaVar2.F == yoaVar2.r) {
                            if (yoaVar2.s == 0 && b7 == 0) {
                                xoaVar2.w.d.setText(ag6.M0(2131747845, "NoResult"));
                                xoaVarArr[i3].w.f.setVisibility(8);
                                xoaVarArr[i3].w.e(false, true);
                            } else if (b6 == 0) {
                                bqaVar4.j(xoaVar2.h, 0, null);
                            }
                        }
                    }
                    yoaVar2.f();
                    break;
                }
                break;
            case 24:
                esa esaVar = (esa) this.b;
                esaVar.b = ((TL_account.updateSimBindState) this.c).state;
                esaVar.c = (int) (System.currentTimeMillis() / 1000);
                break;
            case 25:
                awa awaVar = (awa) this.b;
                DictationAsr.p0(awaVar.a, (String) this.c);
                awaVar.e();
                break;
            case 26:
                bwa bwaVar = (bwa) this.b;
                awa awaVar2 = (awa) this.c;
                View view = awaVar2.k0;
                View view2 = bwaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    rz4 rz4Var = new rz4(bwaVar.getParentActivity(), view, bwaVar.getResourceProvider(), new eqa(bwaVar, b4));
                    rz4Var.M = pl.M(220.0f);
                    rz4Var.n = pl.M(292.0f);
                    rz4Var.L = 0;
                    rz4Var.b0 = true;
                    int v0 = lvb.v0(lvb.G6, bwaVar.getResourceProvider());
                    String v02 = DictationAsr.v0(awaVar2.h, awaVar2.a);
                    for (String str5 : awaVar2.j0) {
                        rz4Var.a(new l7(bwaVar.getParentActivity(), dp3.R(str5), null, v0, str5.equals(v02)), 44, new r3a(awaVar2, str5, b2));
                    }
                    rz4Var.setFocusableInTouchMode(true);
                    rz4Var.setOnKeyListener(new dz1(rz4Var, b3));
                    viewGroup.addView(rz4Var, new FrameLayout.LayoutParams(-1, -1));
                    rz4Var.requestFocus();
                    rz4Var.g();
                    break;
                }
                break;
            case 27:
                e eVar2 = (e) this.b;
                new xxa(eVar2.getContext(), eVar2.getCurrentAccount(), eVar2.getResourceProvider(), (y0) this.c).show();
                break;
            case 28:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                pw5 pw5Var = (pw5) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                pw5Var.a(0L);
                break;
            default:
                d2b d2bVar = (d2b) this.b;
                Long l = (Long) this.c;
                String str6 = (l.longValue() >= 0 || (M0 = kh7.s1(d2bVar.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                u31 Q = d2bVar.j().Q(R.raw.contact_check, 36, pl.U2(TextUtils.isEmpty(str6) ? ag6.M0(2131749397, null) : ag6.a0(null, null, 2131749398, str6)));
                Q.u = true;
                Q.j();
                break;
        }
    }

    public /* synthetic */ r3a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
