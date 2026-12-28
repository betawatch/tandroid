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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class mda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mda(rma rmaVar, TLObject tLObject, Context context) {
        this.a = (byte) 9;
        this.b = rmaVar;
        this.c = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c8  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        byte b;
        boolean isEmpty;
        tub O0;
        boolean z = false;
        switch (this.a) {
            case 0:
                vfa vfaVar = (vfa) this.b;
                izc izcVar = (izc) this.c;
                vfaVar.getMessagesController().d4(izcVar.pts, izcVar.date, izcVar.pts_count);
                break;
            case 1:
                vfa vfaVar2 = (vfa) this.b;
                xa7 xa7Var = (xa7) this.c;
                if (xa7Var != null && (message = xa7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        vfaVar2.getNotificationCenter().k(52, Long.valueOf(xa7.E0(xa7Var.k)), ss6.t(xa7Var));
                        break;
                    }
                }
                break;
            case 2:
                kfa kfaVar = (kfa) this.b;
                String str = (String) this.c;
                mfa mfaVar = kfaVar.b;
                HashSet hashSet = mfaVar.c;
                hashSet.remove(str);
                vfa vfaVar3 = mfaVar.q;
                vfaVar3.getNotificationCenter().k(yv7.x1, Long.valueOf(mfaVar.j));
                if (hashSet.isEmpty()) {
                    p3e p3eVar = new p3e();
                    p3eVar.peer = mfaVar.g;
                    p3eVar.import_id = mfaVar.k;
                    vfaVar3.getConnectionsManager().sendRequest(p3eVar, new lfa(mfaVar, p3eVar));
                    break;
                }
                break;
            case 3:
                qfa qfaVar = (qfa) this.b;
                String str2 = (String) this.c;
                HashMap hashMap = qfaVar.a;
                hashMap.remove(str2);
                qfaVar.o.getNotificationCenter().k(yv7.y1, qfaVar.e);
                if (hashMap.isEmpty()) {
                    qfaVar.b();
                    break;
                }
                break;
            case 4:
                dga dgaVar = (dga) this.b;
                yv1 yv1Var = (yv1) this.c;
                if (yv1Var != null) {
                    yv1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    dgaVar.dismiss();
                    break;
                }
                break;
            case 5:
                ((WindowManager) this.c).removeView(((dga) this.b).C);
                break;
            case 6:
                ((lga) this.b).i((Bitmap) this.c);
                break;
            case 7:
                zja zjaVar = (zja) this.b;
                nm.g((String) this.c);
                u41.b0(zjaVar).k(false).j();
                break;
            case 8:
                ((zja) this.b).o0((ppb) this.c);
                break;
            case 9:
                rma rmaVar = (rma) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    rmaVar.e2 = (c0c) tLObject;
                    rmaVar.R0();
                    if (rmaVar.g2) {
                        rmaVar.B0();
                    }
                }
                rmaVar.f2 = false;
                break;
            case 10:
                spa spaVar = (spa) this.b;
                am8 am8Var = (am8) this.c;
                spaVar.H = null;
                spaVar.I = null;
                am8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new kw8((Object) am8Var, (byte) 25)).start();
                break;
            case 11:
                f5b f5bVar = (f5b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                f5bVar.e = !f5bVar.e;
                runnableArr[0].run();
                f5bVar.k(true);
                break;
            case 12:
                uqa uqaVar = (uqa) this.b;
                xdb xdbVar = (xdb) this.c;
                noa noaVar = uqaVar.P;
                if (noaVar != null) {
                    int i = xdbVar.a;
                    noaVar.b.f(i, noaVar.d.i(i));
                    break;
                }
                break;
            case 13:
                u41.b0(((ipa) this.b).f.k1).Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131742182, ((tub) this.c).title)).k(true);
                break;
            case 14:
                tpa tpaVar = (tpa) this.b;
                String str3 = (String) this.c;
                if (!tpaVar.w.i1[tpaVar.r].a.isEmpty() && ((b = tpaVar.r) == 1 || b == 4)) {
                    xa7 xa7Var2 = (xa7) h50.g(1, tpaVar.w.i1[b].a);
                    int j1 = xa7Var2.j1();
                    long E0 = xa7.E0(xa7Var2.k);
                    uqa uqaVar2 = tpaVar.w;
                    tpaVar.F(j1, E0, uqaVar2.c1 == uqaVar2.k1.getUserConfig().e() ? xa7Var2.X1() : 0L, str3);
                } else if (tpaVar.r == 3) {
                    uqa uqaVar3 = tpaVar.w;
                    tpaVar.F(0, uqaVar3.c1, uqaVar3.d, str3);
                }
                byte b2 = tpaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList = new ArrayList(tpaVar.w.i1[tpaVar.r].a);
                    tpaVar.s++;
                    Utilities.g.b(new xna((Object) tpaVar, (Object) str3, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
            case 15:
                tpa tpaVar2 = (tpa) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                uqa uqaVar4 = tpaVar2.w;
                boolean z2 = uqaVar4.M0;
                spa[] spaVarArr = uqaVar4.b0;
                if (z2) {
                    tpaVar2.s--;
                    int b3 = tpaVar2.b();
                    tpaVar2.d = arrayList2;
                    int b4 = tpaVar2.b();
                    if (tpaVar2.s == 0 || b4 != 0) {
                        uqaVar4.E1(false);
                    }
                    for (int i2 = 0; i2 < spaVarArr.length; i2++) {
                        spa spaVar2 = spaVarArr[i2];
                        if (spaVar2.y == tpaVar2.r) {
                            if (tpaVar2.s == 0 && b4 == 0) {
                                spaVar2.r.d.setText(ki6.M0(2131747736, "NoResult"));
                                spaVarArr[i2].r.f.setVisibility(8);
                                spaVarArr[i2].r.e(false, true);
                            } else if (b3 == 0) {
                                uqaVar4.j(spaVar2.h, 0, null);
                            }
                        }
                    }
                    tpaVar2.f();
                    break;
                }
                break;
            case 16:
                ((eta) this.b).c(((cyc) this.c).state, "update");
                break;
            case 17:
                eta etaVar = (eta) this.b;
                d8f d8fVar = (d8f) this.c;
                if (etaVar.r()) {
                    etaVar.V = true;
                    long d = etaVar.d("recovery", true);
                    if (d == 0) {
                        etaVar.l(2, d8fVar);
                        break;
                    } else {
                        etaVar.K = d;
                        etaVar.L = new cta(etaVar, d8fVar, d, false);
                        break;
                    }
                } else {
                    nm.h3(new gp0(d8fVar, (byte) 13));
                    break;
                }
            case 18:
                ((jl9) this.b).a((String) this.c);
                break;
            case 19:
                ((av1) this.b).a((Boolean) this.c);
                break;
            case 20:
                eta etaVar2 = (eta) this.b;
                zsa zsaVar = (zsa) this.c;
                boolean z3 = zsaVar != null;
                if (!etaVar2.H || z3) {
                    etaVar2.H = true;
                    etaVar2.getConnectionsManager().sendRequest(new hkd((byte) 10), new lk1((Object) etaVar2, z3, (Object) zsaVar, (byte) 15), 2);
                    break;
                }
            case 21:
                ((jua) ((ti2) this.b).c).d.d((laf) this.c);
                break;
            case 22:
                wwa wwaVar = (wwa) this.b;
                DictationAsr.F0(wwaVar.a, (String) this.c);
                wwaVar.f();
                break;
            case 23:
                xwa xwaVar = (xwa) this.b;
                wwa wwaVar2 = (wwa) this.c;
                View view = wwaVar2.y0;
                View view2 = xwaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    s25 s25Var = new s25(xwaVar.getParentActivity(), view, xwaVar.getResourceProvider(), new saa(xwaVar, (byte) 9));
                    s25Var.P = nm.M(220.0f);
                    s25Var.n = nm.M(292.0f);
                    s25Var.O = 0;
                    s25Var.e0 = true;
                    int u0 = aje.u0(aje.A6, xwaVar.getResourceProvider());
                    String M0 = DictationAsr.M0(wwaVar2.L, wwaVar2.a);
                    for (String str4 : wwaVar2.x0) {
                        s25Var.a(new k7(xwaVar.getParentActivity(), mq3.Q(str4), null, u0, str4.equals(M0)), 44, new mda((Object) wwaVar2, (Object) str4, (byte) 22));
                    }
                    s25Var.setFocusableInTouchMode(true);
                    s25Var.setOnKeyListener(new cz1(s25Var, (byte) 4));
                    viewGroup.addView(s25Var, new FrameLayout.LayoutParams(-1, -1));
                    s25Var.requestFocus();
                    s25Var.g();
                    break;
                }
                break;
            case 24:
                e eVar = (e) this.b;
                new sya(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (x0) this.c).show();
                break;
            case 25:
                c3b c3bVar = (c3b) this.b;
                fpc fpcVar = (fpc) this.c;
                mk9 mk9Var = c3bVar.Q2;
                if (mk9Var != null) {
                    c3bVar.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) c3bVar.q1();
                    ol9 ol9Var = mk9Var.a;
                    dl9 dl9Var = ol9Var.d;
                    if (tL_starGiftUnique != null && fpcVar != null) {
                        m25 m25Var = ol9Var.y;
                        if (m25Var != null) {
                            m25Var.x.a(tL_starGiftUnique.gift_id);
                            ol9Var.y.j();
                        }
                        dl9Var.l.clear();
                        dl9Var.m.clear();
                        dl9Var.n.clear();
                        dl9Var.v(null);
                        ol9Var.O = null;
                        ol9Var.Q = null;
                        if (dl9Var.m() || !dl9Var.k(tL_starGiftUnique.gift_id)) {
                            ol9Var.O = fpcVar;
                            ol9Var.P = tL_starGiftUnique.gift_id;
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(Long.valueOf(tL_starGiftUnique.gift_id));
                            dl9Var.t(arrayList3);
                        } else {
                            if (fpcVar instanceof tpc) {
                                isEmpty = dl9Var.h.isEmpty();
                            } else if (fpcVar instanceof rpc) {
                                isEmpty = dl9Var.i.isEmpty();
                            } else {
                                if (fpcVar instanceof xpc) {
                                    isEmpty = dl9Var.j.isEmpty();
                                }
                                if (z) {
                                    ol9Var.O = fpcVar;
                                    ol9Var.P = tL_starGiftUnique.gift_id;
                                    dl9Var.r();
                                } else if (!ol9Var.i0(fpcVar)) {
                                    dl9Var.r();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        ol9Var.H0();
                        break;
                    }
                }
                break;
            case 26:
                c3b c3bVar2 = (c3b) this.b;
                Long l = (Long) this.c;
                String str5 = (l.longValue() >= 0 || (O0 = gj7.w1(c3bVar2.a).O0(Long.valueOf(-l.longValue()))) == null) ? "" : O0.title;
                n41 Q = c3bVar2.i().Q(R.raw.contact_check, 36, nm.X2(TextUtils.isEmpty(str5) ? ki6.M0(2131749305, null) : ki6.a0(null, null, 2131749306, str5)));
                Q.u = true;
                Q.j();
                break;
            case 27:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                nz5 nz5Var = (nz5) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                nz5Var.a(0L);
                break;
            case 28:
                c3b c3bVar3 = (c3b) this.b;
                if (((o5b) this.c).e) {
                    c3bVar3.e2.setLoading(false);
                    c3bVar3.k1();
                    break;
                } else {
                    n41 Q2 = c3bVar3.i().Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            default:
                TextView textView = (TextView) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    s61[] s61VarArr = (s61[]) spanned.getSpans(0, spanned.length(), s61.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (s61VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(s61VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - nm.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mda(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
