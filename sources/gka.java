// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gka(tva tvaVar, TLObject tLObject, Context context) {
        this.a = (byte) 10;
        this.b = tvaVar;
        this.c = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ff  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        byte b;
        int i;
        TLRPC.Chat M0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                hka hkaVar = (hka) this.b;
                String str = (String) this.c;
                hkaVar.f = null;
                uka ukaVar = hkaVar.h;
                ukaVar.U = false;
                ukaVar.S.c = str.toLowerCase();
                ukaVar.e();
                break;
            case 1:
                noa noaVar = (noa) this.b;
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                noaVar.getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                break;
            case 2:
                noa noaVar2 = (noa) this.b;
                ug7 ug7Var = (ug7) this.c;
                if (ug7Var != null && (message = ug7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        noaVar2.getNotificationCenter().k(52, Long.valueOf(ug7.B0(ug7Var.k)), ny6.r(ug7Var));
                        break;
                    }
                }
                break;
            case 3:
                coa coaVar = (coa) this.b;
                String str2 = (String) this.c;
                eoa eoaVar = coaVar.b;
                HashSet hashSet = eoaVar.c;
                hashSet.remove(str2);
                noa noaVar3 = eoaVar.q;
                noaVar3.getNotificationCenter().k(v18.x1, Long.valueOf(eoaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = eoaVar.g;
                    tL_messages_startHistoryImport.import_id = eoaVar.k;
                    noaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new doa(eoaVar, tL_messages_startHistoryImport));
                    break;
                }
                break;
            case 4:
                ioa ioaVar = (ioa) this.b;
                String str3 = (String) this.c;
                HashMap hashMap = ioaVar.a;
                hashMap.remove(str3);
                ioaVar.o.getNotificationCenter().k(v18.y1, ioaVar.e);
                if (hashMap.isEmpty()) {
                    ioaVar.b();
                    break;
                }
                break;
            case 5:
                xoa xoaVar = (xoa) this.b;
                zw1 zw1Var = (zw1) this.c;
                if (zw1Var != null) {
                    zw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    xoaVar.dismiss();
                    break;
                }
                break;
            case 6:
                ((WindowManager) this.c).removeView(((xoa) this.b).C);
                break;
            case 7:
                ((fpa) this.b).i((Bitmap) this.c);
                break;
            case 8:
                ata ataVar = (ata) this.b;
                cm.g((String) this.c);
                d51.b0(ataVar).k(false).j();
                break;
            case 9:
                ((ata) this.b).n0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 10:
                tva tvaVar = (tva) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    tvaVar.e2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    tvaVar.Q0();
                    if (tvaVar.g2) {
                        tvaVar.A0();
                    }
                }
                tvaVar.f2 = false;
                break;
            case 11:
                hza hzaVar = (hza) this.b;
                d79 d79Var = (d79) this.c;
                hzaVar.H = null;
                hzaVar.I = null;
                d79Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new t79((Object) d79Var, (byte) 21)).start();
                break;
            case 12:
                reb rebVar = (reb) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                rebVar.e = !rebVar.e;
                runnableArr[0].run();
                rebVar.k(true);
                break;
            case 13:
                m0b m0bVar = (m0b) this.b;
                pnb pnbVar = (pnb) this.c;
                pxa pxaVar = m0bVar.P;
                if (pxaVar != null) {
                    int i3 = pnbVar.a;
                    pxaVar.b.f(i3, pxaVar.d.i(i3));
                    break;
                }
                break;
            case 14:
                d51.b0(((xya) this.b).f.i1).Q(R.raw.contact_check, 36, on6.a0(null, null, 2131742255, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 15:
                iza izaVar = (iza) this.b;
                String str4 = (String) this.c;
                if (!izaVar.w.g1[izaVar.r].a.isEmpty() && ((b = izaVar.r) == 1 || b == 4)) {
                    ug7 ug7Var2 = (ug7) y40.g(1, izaVar.w.g1[b].a);
                    int f1 = ug7Var2.f1();
                    long B0 = ug7.B0(ug7Var2.k);
                    m0b m0bVar2 = izaVar.w;
                    izaVar.F(f1, B0, m0bVar2.a1 == m0bVar2.i1.getUserConfig().e() ? ug7Var2.S1() : 0L, str4);
                } else if (izaVar.r == 3) {
                    m0b m0bVar3 = izaVar.w;
                    izaVar.F(0, m0bVar3.a1, m0bVar3.d, str4);
                }
                byte b2 = izaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList = new ArrayList(izaVar.w.g1[izaVar.r].a);
                    izaVar.s++;
                    Utilities.g.b(new eza(izaVar, str4, arrayList));
                    break;
                }
                break;
            case 16:
                iza izaVar2 = (iza) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                m0b m0bVar4 = izaVar2.w;
                boolean z = m0bVar4.M0;
                hza[] hzaVarArr = m0bVar4.b0;
                if (z) {
                    izaVar2.s--;
                    int b3 = izaVar2.b();
                    izaVar2.d = arrayList2;
                    int b4 = izaVar2.b();
                    if (izaVar2.s == 0 || b4 != 0) {
                        m0bVar4.C1(false);
                    }
                    for (int i4 = 0; i4 < hzaVarArr.length; i4++) {
                        hza hzaVar2 = hzaVarArr[i4];
                        if (hzaVar2.y == izaVar2.r) {
                            if (izaVar2.s == 0 && b4 == 0) {
                                hzaVar2.r.d.setText(on6.M0(2131747777, "NoResult"));
                                hzaVarArr[i4].r.f.setVisibility(8);
                                hzaVarArr[i4].r.e(false, true);
                            } else if (b3 == 0) {
                                m0bVar4.j(hzaVar2.h, 0, null);
                            }
                        }
                    }
                    izaVar2.f();
                    break;
                }
                break;
            case 17:
                q2b q2bVar = (q2b) this.b;
                q2bVar.b = ((TL_account.updateSimBindState) this.c).state;
                q2bVar.c = (int) (System.currentTimeMillis() / 1000);
                break;
            case 18:
                ((v3b) ((mk2) this.b).c).d.c((kyc) this.c);
                break;
            case 19:
                j6b j6bVar = (j6b) this.b;
                DictationAsr.u0(j6bVar.a, (String) this.c);
                j6bVar.f();
                break;
            case 20:
                k6b k6bVar = (k6b) this.b;
                j6b j6bVar2 = (j6b) this.c;
                View view = j6bVar2.y0;
                View view2 = k6bVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    s55 s55Var = new s55(k6bVar.getParentActivity(), view, k6bVar.getResourceProvider(), new uva(k6bVar, (byte) 6));
                    s55Var.P = cm.M(220.0f);
                    s55Var.n = cm.M(292.0f);
                    s55Var.O = 0;
                    s55Var.e0 = true;
                    int u0 = j6c.u0(j6c.A6, k6bVar.getResourceProvider());
                    String A0 = DictationAsr.A0(j6bVar2.L, j6bVar2.a);
                    String[] strArr = j6bVar2.x0;
                    int length = strArr.length;
                    while (i2 < length) {
                        String str5 = strArr[i2];
                        s55Var.a(new m7(k6bVar.getParentActivity(), ns3.R(str5), null, u0, str5.equals(A0)), 44, new gka((Object) j6bVar2, (Object) str5, (byte) 19));
                        i2++;
                    }
                    s55Var.setFocusableInTouchMode(true);
                    s55Var.setOnKeyListener(new g02(s55Var, (byte) 4));
                    viewGroup.addView(s55Var, new FrameLayout.LayoutParams(-1, -1));
                    s55Var.requestFocus();
                    s55Var.g();
                    break;
                }
                break;
            case 21:
                e eVar = (e) this.b;
                new f8b(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (x0) this.c).show();
                break;
            case 22:
                pcb pcbVar = (pcb) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                cs9 cs9Var = pcbVar.Q2;
                if (cs9Var != null) {
                    pcbVar.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) pcbVar.o1();
                    it9 it9Var = cs9Var.a;
                    ys9 ys9Var = it9Var.d;
                    if (tL_starGiftUnique != null && starGiftAttribute != null) {
                        m55 m55Var = it9Var.y;
                        if (m55Var != null) {
                            m55Var.x.H0(tL_starGiftUnique.gift_id);
                            it9Var.y.j();
                        }
                        ys9Var.l.clear();
                        ys9Var.m.clear();
                        ys9Var.n.clear();
                        ys9Var.v(null);
                        it9Var.P = null;
                        it9Var.R = null;
                        if (ys9Var.m() || !ys9Var.k(tL_starGiftUnique.gift_id)) {
                            it9Var.P = starGiftAttribute;
                            it9Var.Q = tL_starGiftUnique.gift_id;
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(Long.valueOf(tL_starGiftUnique.gift_id));
                            ys9Var.t(arrayList3);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                i = ys9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                i = ys9Var.i.isEmpty();
                            } else {
                                if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                    i = ys9Var.j.isEmpty();
                                }
                                if (i2 != 0) {
                                    it9Var.P = starGiftAttribute;
                                    it9Var.Q = tL_starGiftUnique.gift_id;
                                    ys9Var.r();
                                } else if (!it9Var.h0(starGiftAttribute)) {
                                    ys9Var.r();
                                }
                            }
                            i2 = i ^ 1;
                            if (i2 != 0) {
                            }
                        }
                        it9Var.L0();
                        break;
                    }
                }
                break;
            case 23:
                pcb pcbVar2 = (pcb) this.b;
                Long l = (Long) this.c;
                String str6 = (l.longValue() >= 0 || (M0 = ep7.s1(pcbVar2.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                w41 Q = pcbVar2.j().Q(R.raw.contact_check, 36, cm.V2(TextUtils.isEmpty(str6) ? on6.M0(2131749348, null) : on6.a0(null, null, 2131749349, str6)));
                Q.u = true;
                Q.j();
                break;
            case 24:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                b46 b46Var = (b46) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                b46Var.a(0L);
                break;
            case 25:
                pcb pcbVar3 = (pcb) this.b;
                if (((afb) this.c).e) {
                    pcbVar3.e2.setLoading(false);
                    pcbVar3.i1();
                    break;
                } else {
                    w41 Q2 = pcbVar3.j().Q(R.raw.error, 36, on6.a0(null, null, 2131743400, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 26:
                TextView textView = (TextView) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    c71[] c71VarArr = (c71[]) spanned.getSpans(0, spanned.length(), c71.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (c71VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(c71VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - cm.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        break;
                    }
                }
                break;
            case 27:
                ep7.s1(((pcb) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 28:
                ((pcb) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            default:
                pcb pcbVar4 = (pcb) this.b;
                ((boolean[]) this.c)[0] = true;
                pcbVar4.e2.setLoading(false);
                pcbVar4.i1();
                break;
        }
    }

    public /* synthetic */ gka(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
