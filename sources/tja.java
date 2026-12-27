// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tja(bxa bxaVar, TLObject tLObject, Context context) {
        this.a = (byte) 12;
        this.b = bxaVar;
        this.c = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        byte b;
        x51 b0;
        int i;
        int i2;
        boolean isEmpty;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (this.a) {
            case 0:
                vja vjaVar = (vja) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = vjaVar.W1;
                vjaVar.o2 = false;
                vjaVar.n2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    kq7.w1(vjaVar.a).q4(messages_messages.users, false);
                    kq7.w1(vjaVar.a).j4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TLRPC.Message message2 = arrayList2.get(i3);
                        i3++;
                        arrayList.add(new vh7(vjaVar.a, message2, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList.size() < messages_messages.count) {
                        z = true;
                    }
                    vjaVar.m2 = z;
                    vjaVar.l2 = messages_messages.next_rate;
                } else {
                    vjaVar.m2 = false;
                    vjaVar.l2 = 0;
                }
                vjaVar.i2.O(true);
                break;
            case 1:
                vja vjaVar2 = (vja) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                vjaVar2.D2 = false;
                vjaVar2.V1.addAll(arrayList3);
                vjaVar2.i2.O(true);
                break;
            case 2:
                rla rlaVar = (rla) this.b;
                String str = (String) this.c;
                rlaVar.f = null;
                ema emaVar = rlaVar.h;
                emaVar.U = false;
                emaVar.S.c = str.toLowerCase();
                emaVar.e();
                break;
            case 3:
                wpa wpaVar = (wpa) this.b;
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                wpaVar.getMessagesController().d4(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                break;
            case 4:
                wpa wpaVar2 = (wpa) this.b;
                vh7 vh7Var = (vh7) this.c;
                if (vh7Var != null && (message = vh7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        wpaVar2.getNotificationCenter().k(52, Long.valueOf(vh7.E0(vh7Var.k)), qz6.s(vh7Var));
                        break;
                    }
                }
                break;
            case 5:
                lpa lpaVar = (lpa) this.b;
                String str2 = (String) this.c;
                npa npaVar = lpaVar.b;
                HashSet hashSet = npaVar.c;
                hashSet.remove(str2);
                wpa wpaVar3 = npaVar.q;
                wpaVar3.getNotificationCenter().k(e38.x1, Long.valueOf(npaVar.j));
                if (hashSet.isEmpty()) {
                    rbd rbdVar = new rbd();
                    rbdVar.peer = npaVar.g;
                    rbdVar.import_id = npaVar.k;
                    wpaVar3.getConnectionsManager().sendRequest(rbdVar, new mpa(npaVar, rbdVar));
                    break;
                }
                break;
            case 6:
                rpa rpaVar = (rpa) this.b;
                String str3 = (String) this.c;
                HashMap hashMap = rpaVar.a;
                hashMap.remove(str3);
                rpaVar.o.getNotificationCenter().k(e38.y1, rpaVar.e);
                if (hashMap.isEmpty()) {
                    rpaVar.b();
                    break;
                }
                break;
            case 7:
                gqa gqaVar = (gqa) this.b;
                rx1 rx1Var = (rx1) this.c;
                if (rx1Var != null) {
                    rx1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    gqaVar.dismiss();
                    break;
                }
                break;
            case 8:
                ((WindowManager) this.c).removeView(((gqa) this.b).C);
                break;
            case 9:
                ((oqa) this.b).i((Bitmap) this.c);
                break;
            case 10:
                jua juaVar = (jua) this.b;
                an.g((String) this.c);
                x51.b0(juaVar).k(false).j();
                break;
            case 11:
                ((jua) this.b).o0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 12:
                bxa bxaVar = (bxa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    bxaVar.e2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    bxaVar.R0();
                    if (bxaVar.g2) {
                        bxaVar.B0();
                    }
                }
                bxaVar.f2 = false;
                break;
            case 13:
                o0b o0bVar = (o0b) this.b;
                k79 k79Var = (k79) this.c;
                o0bVar.H = null;
                o0bVar.I = null;
                k79Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new e59((Object) k79Var, (byte) 24)).start();
                break;
            case 14:
                jgb jgbVar = (jgb) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                jgbVar.e = !jgbVar.e;
                runnableArr[0].run();
                jgbVar.k(true);
                break;
            case 15:
                s1b s1bVar = (s1b) this.b;
                gpb gpbVar = (gpb) this.c;
                xya xyaVar = s1bVar.P;
                if (xyaVar != null) {
                    int i4 = gpbVar.a;
                    xyaVar.b.f(i4, xyaVar.d.i(i4));
                    break;
                }
                break;
            case 16:
                x51.b0(((f0b) this.b).f.k1).Q(R.raw.contact_check, 36, qo6.a0(null, null, 2131742182, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 17:
                p0b p0bVar = (p0b) this.b;
                String str4 = (String) this.c;
                if (!p0bVar.w.i1[p0bVar.r].a.isEmpty() && ((b = p0bVar.r) == 1 || b == 4)) {
                    vh7 vh7Var2 = (vh7) w50.g(1, p0bVar.w.i1[b].a);
                    int i1 = vh7Var2.i1();
                    long E0 = vh7.E0(vh7Var2.k);
                    s1b s1bVar2 = p0bVar.w;
                    p0bVar.F(i1, E0, s1bVar2.c1 == s1bVar2.k1.getUserConfig().e() ? vh7Var2.W1() : 0L, str4);
                } else if (p0bVar.r == 3) {
                    s1b s1bVar3 = p0bVar.w;
                    p0bVar.F(0, s1bVar3.c1, s1bVar3.d, str4);
                }
                byte b2 = p0bVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList4 = new ArrayList(p0bVar.w.i1[p0bVar.r].a);
                    p0bVar.s++;
                    Utilities.g.b(new kta((Object) p0bVar, (Object) str4, (Object) arrayList4, (byte) 6));
                    break;
                }
                break;
            case 18:
                p0b p0bVar2 = (p0b) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                s1b s1bVar4 = p0bVar2.w;
                boolean z3 = s1bVar4.M0;
                o0b[] o0bVarArr = s1bVar4.b0;
                if (z3) {
                    p0bVar2.s--;
                    int b3 = p0bVar2.b();
                    p0bVar2.d = arrayList5;
                    int b4 = p0bVar2.b();
                    if (p0bVar2.s == 0 || b4 != 0) {
                        s1bVar4.D1(false);
                    }
                    for (int i5 = 0; i5 < o0bVarArr.length; i5++) {
                        o0b o0bVar2 = o0bVarArr[i5];
                        if (o0bVar2.y == p0bVar2.r) {
                            if (p0bVar2.s == 0 && b4 == 0) {
                                o0bVar2.r.d.setText(qo6.M0(2131747736, "NoResult"));
                                o0bVarArr[i5].r.f.setVisibility(8);
                                o0bVarArr[i5].r.e(false, true);
                            } else if (b3 == 0) {
                                s1bVar4.j(o0bVar2.h, 0, null);
                            }
                        }
                    }
                    p0bVar2.f();
                    break;
                }
                break;
            case 19:
                ((c4b) this.b).c(((afc) this.c).state, "update");
                break;
            case 20:
                c4b c4bVar = (c4b) this.b;
                qhe qheVar = (qhe) this.c;
                if (c4bVar.r()) {
                    c4bVar.V = true;
                    long d = c4bVar.d("recovery", true);
                    if (d == 0) {
                        c4bVar.l(2, qheVar);
                        break;
                    } else {
                        c4bVar.K = d;
                        c4bVar.L = new a4b(c4bVar, qheVar, d, false);
                        break;
                    }
                } else {
                    an.h3(new eq0(qheVar, (byte) 13));
                    break;
                }
            case 21:
                ((pu9) this.b).a((String) this.c);
                break;
            case 22:
                ((pw1) this.b).a((Boolean) this.c);
                break;
            case 23:
                c4b c4bVar2 = (c4b) this.b;
                y3b y3bVar = (y3b) this.c;
                boolean z4 = y3bVar != null;
                if (!c4bVar2.H || z4) {
                    c4bVar2.H = true;
                    c4bVar2.getConnectionsManager().sendRequest(new wsc(), new wl1((Object) c4bVar2, z4, (Object) y3bVar, (byte) 15), 2);
                    break;
                }
            case 24:
                ((k5b) ((gl2) this.b).c).d.c((ake) this.c);
                break;
            case 25:
                y7b y7bVar = (y7b) this.b;
                DictationAsr.F0(y7bVar.a, (String) this.c);
                y7bVar.f();
                break;
            case 26:
                z7b z7bVar = (z7b) this.b;
                y7b y7bVar2 = (y7b) this.c;
                View view = y7bVar2.y0;
                View view2 = z7bVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    t65 t65Var = new t65(z7bVar.getParentActivity(), view, z7bVar.getResourceProvider(), new qha(z7bVar, (byte) 11));
                    t65Var.P = an.M(220.0f);
                    t65Var.n = an.M(292.0f);
                    t65Var.O = 0;
                    t65Var.e0 = true;
                    int u0 = ord.u0(ord.A6, z7bVar.getResourceProvider());
                    String M0 = DictationAsr.M0(y7bVar2.L, y7bVar2.a);
                    for (String str5 : y7bVar2.x0) {
                        t65Var.a(new m7(z7bVar.getParentActivity(), nt3.R(str5), null, u0, str5.equals(M0)), 44, new tja((Object) y7bVar2, (Object) str5, (byte) 25));
                    }
                    t65Var.setFocusableInTouchMode(true);
                    t65Var.setOnKeyListener(new x02(t65Var, (byte) 4));
                    viewGroup.addView(t65Var, new FrameLayout.LayoutParams(-1, -1));
                    t65Var.requestFocus();
                    t65Var.g();
                    break;
                }
                break;
            case 27:
                e eVar = (e) this.b;
                new u9b(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (x0) this.c).show();
                break;
            case 28:
                df dfVar = (df) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                dfVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        b0 = x51.b0(T);
                        i = R.raw.error;
                        i2 = 2131743330;
                    } else {
                        b0 = x51.b0(T);
                        i = R.raw.fire_on;
                        i2 = 2131743329;
                    }
                    sw2.v(null, i2, b0, i, 36);
                    break;
                }
                break;
            default:
                geb gebVar = (geb) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                qt9 qt9Var = gebVar.Q2;
                if (qt9Var != null) {
                    gebVar.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) gebVar.q1();
                    uu9 uu9Var = qt9Var.a;
                    ju9 ju9Var = uu9Var.d;
                    if (tL_starGiftUnique != null && starGiftAttribute != null) {
                        n65 n65Var = uu9Var.y;
                        if (n65Var != null) {
                            n65Var.x.a(tL_starGiftUnique.gift_id);
                            uu9Var.y.j();
                        }
                        ju9Var.l.clear();
                        ju9Var.m.clear();
                        ju9Var.n.clear();
                        ju9Var.v(null);
                        uu9Var.O = null;
                        uu9Var.Q = null;
                        if (ju9Var.m() || !ju9Var.k(tL_starGiftUnique.gift_id)) {
                            uu9Var.O = starGiftAttribute;
                            uu9Var.P = tL_starGiftUnique.gift_id;
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(Long.valueOf(tL_starGiftUnique.gift_id));
                            ju9Var.t(arrayList6);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = ju9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = ju9Var.i.isEmpty();
                            } else {
                                if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                    isEmpty = ju9Var.j.isEmpty();
                                }
                                if (z2) {
                                    uu9Var.O = starGiftAttribute;
                                    uu9Var.P = tL_starGiftUnique.gift_id;
                                    ju9Var.r();
                                } else if (!uu9Var.i0(starGiftAttribute)) {
                                    ju9Var.r();
                                }
                            }
                            z2 = !isEmpty;
                            if (z2) {
                            }
                        }
                        uu9Var.H0();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ tja(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
