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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b4a(qla qlaVar, TLObject tLObject, Context context) {
        this.a = (byte) 17;
        this.b = qlaVar;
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
                j4a j4aVar = (j4a) this.b;
                xl3 xl3Var = (xl3) this.c;
                j4aVar.S();
                h41.b0(xl3Var).c(fg6.M0(2131754481, null)).j();
                break;
            case 1:
                z4a z4aVar = (z4a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                z4aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                z4aVar.getSendMessagesHelper().c0(message2.id);
                z4aVar.getSendMessagesHelper().h0(message2.id, false);
                break;
            case 2:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                xj8 xj8Var = (xj8) this.c;
                secretMediaViewer.L = false;
                xj8Var.a.v0(false, true);
                break;
            case 3:
                ((SecretMediaViewer) ((xp4) this.b).c).i((File) this.c);
                break;
            case 4:
                ((v5a) this.b).sendAccessibilityEvent((View) this.c, 4);
                break;
            case 5:
                r8a r8aVar = (r8a) this.b;
                e eVar = (e) this.c;
                r8aVar.v(null, false, false);
                eVar.presentFragment(new StickersActivity(5, r8aVar.M0));
                g8a g8aVar = r8aVar.V1;
                if (g8aVar != null) {
                    g8aVar.run();
                    break;
                }
                break;
            case 6:
                v8a v8aVar = (v8a) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = v8aVar.T1;
                v8aVar.l2 = false;
                v8aVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    qh7.s1(v8aVar.a).k4(messages_messages.users, false);
                    qh7.s1(v8aVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Message message3 = arrayList2.get(i);
                        i++;
                        arrayList.add(new k97(v8aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList.size() < messages_messages.count) {
                        z = true;
                    }
                    v8aVar.j2 = z;
                    v8aVar.i2 = messages_messages.next_rate;
                } else {
                    v8aVar.j2 = false;
                    v8aVar.i2 = 0;
                }
                v8aVar.f2.O(true);
                break;
            case 7:
                v8a v8aVar2 = (v8a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                v8aVar2.A2 = false;
                v8aVar2.S1.addAll(arrayList3);
                v8aVar2.f2.O(true);
                break;
            case 8:
                paa paaVar = (paa) this.b;
                String str = (String) this.c;
                paaVar.f = null;
                cba cbaVar = paaVar.h;
                cbaVar.R = false;
                cbaVar.P.c = str.toLowerCase();
                cbaVar.e();
                break;
            case 9:
                vea veaVar = (vea) this.b;
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                veaVar.getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                break;
            case 10:
                vea veaVar2 = (vea) this.b;
                k97 k97Var = (k97) this.c;
                if (k97Var != null && (message = k97Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        veaVar2.getNotificationCenter().k(52, Long.valueOf(k97.B0(k97Var.k)), xg4.t(k97Var));
                        break;
                    }
                }
                break;
            case 11:
                kea keaVar = (kea) this.b;
                String str2 = (String) this.c;
                mea meaVar = keaVar.b;
                HashSet hashSet = meaVar.c;
                hashSet.remove(str2);
                vea veaVar3 = meaVar.q;
                veaVar3.getNotificationCenter().k(yt7.x1, Long.valueOf(meaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = meaVar.g;
                    tL_messages_startHistoryImport.import_id = meaVar.k;
                    veaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new lea(meaVar, tL_messages_startHistoryImport));
                    break;
                }
                break;
            case 12:
                qea qeaVar = (qea) this.b;
                String str3 = (String) this.c;
                HashMap hashMap = qeaVar.a;
                hashMap.remove(str3);
                qeaVar.o.getNotificationCenter().k(yt7.y1, qeaVar.e);
                if (hashMap.isEmpty()) {
                    qeaVar.b();
                    break;
                }
                break;
            case 13:
                ffa ffaVar = (ffa) this.b;
                gw1 gw1Var = (gw1) this.c;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ffaVar.dismiss();
                    break;
                }
                break;
            case 14:
                ((WindowManager) this.c).removeView(((ffa) this.b).C);
                break;
            case 15:
                yia yiaVar = (yia) this.b;
                ul.g((String) this.c);
                h41.b0(yiaVar).k(false).j();
                break;
            case 16:
                ((yia) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 17:
                qla qlaVar = (qla) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    qlaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    qlaVar.Q0();
                    if (qlaVar.d2) {
                        qlaVar.A0();
                    }
                }
                qlaVar.c2 = false;
                break;
            case 18:
                jpa jpaVar = (jpa) this.b;
                gy8 gy8Var = (gy8) this.c;
                jpaVar.G = null;
                jpaVar.H = null;
                gy8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new g59((Object) gy8Var, (byte) 18)).start();
                break;
            case 19:
                o4b o4bVar = (o4b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                o4bVar.e = !o4bVar.e;
                runnableArr[0].run();
                o4bVar.k(true);
                break;
            case 20:
                oqa oqaVar = (oqa) this.b;
                pdb pdbVar = (pdb) this.c;
                pna pnaVar = oqaVar.c0;
                if (pnaVar != null) {
                    int i2 = pdbVar.a;
                    pnaVar.b.e(i2, pnaVar.d.i(i2));
                    break;
                }
                break;
            case 21:
                h41.b0(((apa) this.b).f.y1).Q(R.raw.contact_check, 36, fg6.a0(null, null, 2131742336, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 22:
                kpa kpaVar = (kpa) this.b;
                String str4 = (String) this.c;
                if (!kpaVar.w.w1[kpaVar.r].a.isEmpty() && ((b = kpaVar.r) == 1 || b == 4)) {
                    k97 k97Var2 = (k97) f10.g(1, kpaVar.w.w1[b].a);
                    int f1 = k97Var2.f1();
                    long B0 = k97.B0(k97Var2.k);
                    oqa oqaVar2 = kpaVar.w;
                    kpaVar.F(f1, B0, oqaVar2.m1 == oqaVar2.y1.getUserConfig().e() ? k97Var2.Q1() : 0L, str4);
                } else if (kpaVar.r == 3) {
                    oqa oqaVar3 = kpaVar.w;
                    kpaVar.F(0, oqaVar3.m1, oqaVar3.G, str4);
                }
                byte b5 = kpaVar.r;
                if (b5 == 1 || b5 == 4) {
                    ArrayList arrayList4 = new ArrayList(kpaVar.w.w1[kpaVar.r].a);
                    kpaVar.s++;
                    Utilities.g.b(new et9(kpaVar, str4, arrayList4, b2));
                    break;
                }
                break;
            case 23:
                kpa kpaVar2 = (kpa) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                oqa oqaVar4 = kpaVar2.w;
                boolean z2 = oqaVar4.Y0;
                jpa[] jpaVarArr = oqaVar4.n0;
                if (z2) {
                    kpaVar2.s--;
                    int b6 = kpaVar2.b();
                    kpaVar2.d = arrayList5;
                    int b7 = kpaVar2.b();
                    if (kpaVar2.s == 0 || b7 != 0) {
                        oqaVar4.E1(false);
                    }
                    for (int i3 = 0; i3 < jpaVarArr.length; i3++) {
                        jpa jpaVar2 = jpaVarArr[i3];
                        if (jpaVar2.F == kpaVar2.r) {
                            if (kpaVar2.s == 0 && b7 == 0) {
                                jpaVar2.w.d.setText(fg6.M0(2131747846, "NoResult"));
                                jpaVarArr[i3].w.f.setVisibility(8);
                                jpaVarArr[i3].w.e(false, true);
                            } else if (b6 == 0) {
                                oqaVar4.j(jpaVar2.h, 0, null);
                            }
                        }
                    }
                    kpaVar2.f();
                    break;
                }
                break;
            case 24:
                rsa rsaVar = (rsa) this.b;
                rsaVar.b = ((TL_account.updateSimBindState) this.c).state;
                rsaVar.c = (int) (System.currentTimeMillis() / 1000);
                break;
            case 25:
                iwa iwaVar = (iwa) this.b;
                DictationAsr.p0(iwaVar.a, (String) this.c);
                iwaVar.e();
                break;
            case 26:
                jwa jwaVar = (jwa) this.b;
                iwa iwaVar2 = (iwa) this.c;
                View view = iwaVar2.k0;
                View view2 = jwaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    xz4 xz4Var = new xz4(jwaVar.getParentActivity(), view, jwaVar.getResourceProvider(), new rqa(jwaVar, b4));
                    xz4Var.M = ul.M(220.0f);
                    xz4Var.n = ul.M(292.0f);
                    xz4Var.L = 0;
                    xz4Var.b0 = true;
                    int w0 = svb.w0(svb.G6, jwaVar.getResourceProvider());
                    String v0 = DictationAsr.v0(iwaVar2.h, iwaVar2.a);
                    for (String str5 : iwaVar2.j0) {
                        xz4Var.a(new m7(jwaVar.getParentActivity(), ip3.R(str5), null, w0, str5.equals(v0)), 44, new b4a(iwaVar2, str5, b2));
                    }
                    xz4Var.setFocusableInTouchMode(true);
                    xz4Var.setOnKeyListener(new iz1(xz4Var, b3));
                    viewGroup.addView(xz4Var, new FrameLayout.LayoutParams(-1, -1));
                    xz4Var.requestFocus();
                    xz4Var.g();
                    break;
                }
                break;
            case 27:
                e eVar2 = (e) this.b;
                new gya(eVar2.getContext(), eVar2.getCurrentAccount(), eVar2.getResourceProvider(), (y0) this.c).show();
                break;
            case 28:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                uw5 uw5Var = (uw5) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                uw5Var.a(0L);
                break;
            default:
                m2b m2bVar = (m2b) this.b;
                Long l = (Long) this.c;
                String str6 = (l.longValue() >= 0 || (M0 = qh7.s1(m2bVar.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                z31 Q = m2bVar.j().Q(R.raw.contact_check, 36, ul.U2(TextUtils.isEmpty(str6) ? fg6.M0(2131749398, null) : fg6.a0(null, null, 2131749399, str6)));
                Q.u = true;
                Q.j();
                break;
        }
    }

    public /* synthetic */ b4a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
