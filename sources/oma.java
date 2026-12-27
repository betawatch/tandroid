// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class oma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oma(bwa bwaVar, TLObject tLObject, Context context) {
        this.a = (byte) 9;
        this.b = bwaVar;
        this.c = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0133  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        byte b;
        boolean isEmpty;
        TLRPC.Chat O0;
        boolean z = false;
        switch (this.a) {
            case 0:
                xoa xoaVar = (xoa) this.b;
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                xoaVar.getMessagesController().d4(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                break;
            case 1:
                xoa xoaVar2 = (xoa) this.b;
                hh7 hh7Var = (hh7) this.c;
                if (hh7Var != null && (message = hh7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        xoaVar2.getNotificationCenter().k(52, Long.valueOf(hh7.E0(hh7Var.k)), cz6.s(hh7Var));
                        break;
                    }
                }
                break;
            case 2:
                moa moaVar = (moa) this.b;
                String str = (String) this.c;
                ooa ooaVar = moaVar.b;
                HashSet hashSet = ooaVar.c;
                hashSet.remove(str);
                xoa xoaVar3 = ooaVar.q;
                xoaVar3.getNotificationCenter().k(q28.x1, Long.valueOf(ooaVar.j));
                if (hashSet.isEmpty()) {
                    had hadVar = new had();
                    hadVar.peer = ooaVar.g;
                    hadVar.import_id = ooaVar.k;
                    xoaVar3.getConnectionsManager().sendRequest(hadVar, new noa(ooaVar, hadVar));
                    break;
                }
                break;
            case 3:
                soa soaVar = (soa) this.b;
                String str2 = (String) this.c;
                HashMap hashMap = soaVar.a;
                hashMap.remove(str2);
                soaVar.o.getNotificationCenter().k(q28.y1, soaVar.e);
                if (hashMap.isEmpty()) {
                    soaVar.b();
                    break;
                }
                break;
            case 4:
                hpa hpaVar = (hpa) this.b;
                qx1 qx1Var = (qx1) this.c;
                if (qx1Var != null) {
                    qx1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    hpaVar.dismiss();
                    break;
                }
                break;
            case 5:
                ((WindowManager) this.c).removeView(((hpa) this.b).C);
                break;
            case 6:
                ((ppa) this.b).i((Bitmap) this.c);
                break;
            case 7:
                jta jtaVar = (jta) this.b;
                an.g((String) this.c);
                w51.b0(jtaVar).k(false).j();
                break;
            case 8:
                ((jta) this.b).o0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 9:
                bwa bwaVar = (bwa) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    bwaVar.e2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    bwaVar.R0();
                    if (bwaVar.g2) {
                        bwaVar.B0();
                    }
                }
                bwaVar.f2 = false;
                break;
            case 10:
                pza pzaVar = (pza) this.b;
                l69 l69Var = (l69) this.c;
                pzaVar.H = null;
                pzaVar.I = null;
                l69Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new f49((Object) l69Var, (byte) 24)).start();
                break;
            case 11:
                kfb kfbVar = (kfb) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                kfbVar.e = !kfbVar.e;
                runnableArr[0].run();
                kfbVar.k(true);
                break;
            case 12:
                t0b t0bVar = (t0b) this.b;
                hob hobVar = (hob) this.c;
                yxa yxaVar = t0bVar.P;
                if (yxaVar != null) {
                    int i = hobVar.a;
                    yxaVar.b.f(i, yxaVar.d.i(i));
                    break;
                }
                break;
            case 13:
                w51.b0(((gza) this.b).f.k1).Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131742182, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 14:
                qza qzaVar = (qza) this.b;
                String str3 = (String) this.c;
                if (!qzaVar.w.i1[qzaVar.r].a.isEmpty() && ((b = qzaVar.r) == 1 || b == 4)) {
                    hh7 hh7Var2 = (hh7) w50.g(1, qzaVar.w.i1[b].a);
                    int i1 = hh7Var2.i1();
                    long E0 = hh7.E0(hh7Var2.k);
                    t0b t0bVar2 = qzaVar.w;
                    qzaVar.F(i1, E0, t0bVar2.c1 == t0bVar2.k1.getUserConfig().e() ? hh7Var2.W1() : 0L, str3);
                } else if (qzaVar.r == 3) {
                    t0b t0bVar3 = qzaVar.w;
                    qzaVar.F(0, t0bVar3.c1, t0bVar3.d, str3);
                }
                byte b2 = qzaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList = new ArrayList(qzaVar.w.i1[qzaVar.r].a);
                    qzaVar.s++;
                    Utilities.g.b(new hxa((Object) qzaVar, (Object) str3, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
            case 15:
                qza qzaVar2 = (qza) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                t0b t0bVar4 = qzaVar2.w;
                boolean z2 = t0bVar4.M0;
                pza[] pzaVarArr = t0bVar4.b0;
                if (z2) {
                    qzaVar2.s--;
                    int b3 = qzaVar2.b();
                    qzaVar2.d = arrayList2;
                    int b4 = qzaVar2.b();
                    if (qzaVar2.s == 0 || b4 != 0) {
                        t0bVar4.D1(false);
                    }
                    for (int i2 = 0; i2 < pzaVarArr.length; i2++) {
                        pza pzaVar2 = pzaVarArr[i2];
                        if (pzaVar2.y == qzaVar2.r) {
                            if (qzaVar2.s == 0 && b4 == 0) {
                                pzaVar2.r.d.setText(oo6.M0(2131747736, "NoResult"));
                                pzaVarArr[i2].r.f.setVisibility(8);
                                pzaVarArr[i2].r.e(false, true);
                            } else if (b3 == 0) {
                                t0bVar4.j(pzaVar2.h, 0, null);
                            }
                        }
                    }
                    qzaVar2.f();
                    break;
                }
                break;
            case 16:
                ((d3b) this.b).c(((sdc) this.c).state, "update");
                break;
            case 17:
                d3b d3bVar = (d3b) this.b;
                ege egeVar = (ege) this.c;
                if (d3bVar.r()) {
                    d3bVar.V = true;
                    long d = d3bVar.d("recovery", true);
                    if (d == 0) {
                        d3bVar.l(2, egeVar);
                        break;
                    } else {
                        d3bVar.K = d;
                        d3bVar.L = new b3b(d3bVar, egeVar, d, false);
                        break;
                    }
                } else {
                    an.h3(new eq0(egeVar, (byte) 13));
                    break;
                }
            case 18:
                ((qt9) this.b).a((String) this.c);
                break;
            case 19:
                ((ow1) this.b).a((Boolean) this.c);
                break;
            case 20:
                d3b d3bVar2 = (d3b) this.b;
                y2b y2bVar = (y2b) this.c;
                boolean z3 = y2bVar != null;
                if (!d3bVar2.H || z3) {
                    d3bVar2.H = true;
                    d3bVar2.getConnectionsManager().sendRequest(new orc(), new vl1((Object) d3bVar2, z3, (Object) y2bVar, (byte) 15), 2);
                    break;
                }
            case 21:
                ((l4b) ((fl2) this.b).c).d.c((lie) this.c);
                break;
            case 22:
                z6b z6bVar = (z6b) this.b;
                DictationAsr.F0(z6bVar.a, (String) this.c);
                z6bVar.f();
                break;
            case 23:
                a7b a7bVar = (a7b) this.b;
                z6b z6bVar2 = (z6b) this.c;
                View view = z6bVar2.y0;
                View view2 = a7bVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    s65 s65Var = new s65(a7bVar.getParentActivity(), view, a7bVar.getResourceProvider(), new vja(a7bVar, (byte) 9));
                    s65Var.P = an.M(220.0f);
                    s65Var.n = an.M(292.0f);
                    s65Var.O = 0;
                    s65Var.e0 = true;
                    int u0 = fqd.u0(fqd.A6, a7bVar.getResourceProvider());
                    String M0 = DictationAsr.M0(z6bVar2.L, z6bVar2.a);
                    for (String str4 : z6bVar2.x0) {
                        s65Var.a(new m7(a7bVar.getParentActivity(), mt3.R(str4), null, u0, str4.equals(M0)), 44, new oma((Object) z6bVar2, (Object) str4, (byte) 22));
                    }
                    s65Var.setFocusableInTouchMode(true);
                    s65Var.setOnKeyListener(new w02(s65Var, (byte) 4));
                    viewGroup.addView(s65Var, new FrameLayout.LayoutParams(-1, -1));
                    s65Var.requestFocus();
                    s65Var.g();
                    break;
                }
                break;
            case 24:
                e eVar = (e) this.b;
                new v8b(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (x0) this.c).show();
                break;
            case 25:
                df dfVar = (df) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                dfVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        rw2.v(null, 2131743330, w51.b0(T), R.raw.error, 36);
                        break;
                    } else {
                        rw2.v(null, 2131743329, w51.b0(T), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 26:
                hdb hdbVar = (hdb) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                rs9 rs9Var = hdbVar.Q2;
                if (rs9Var != null) {
                    hdbVar.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) hdbVar.q1();
                    vt9 vt9Var = rs9Var.a;
                    kt9 kt9Var = vt9Var.d;
                    if (tL_starGiftUnique != null && starGiftAttribute != null) {
                        m65 m65Var = vt9Var.y;
                        if (m65Var != null) {
                            m65Var.x.a(tL_starGiftUnique.gift_id);
                            vt9Var.y.j();
                        }
                        kt9Var.l.clear();
                        kt9Var.m.clear();
                        kt9Var.n.clear();
                        kt9Var.v(null);
                        vt9Var.O = null;
                        vt9Var.Q = null;
                        if (kt9Var.m() || !kt9Var.k(tL_starGiftUnique.gift_id)) {
                            vt9Var.O = starGiftAttribute;
                            vt9Var.P = tL_starGiftUnique.gift_id;
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(Long.valueOf(tL_starGiftUnique.gift_id));
                            kt9Var.t(arrayList3);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = kt9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = kt9Var.i.isEmpty();
                            } else {
                                if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                    isEmpty = kt9Var.j.isEmpty();
                                }
                                if (z) {
                                    vt9Var.O = starGiftAttribute;
                                    vt9Var.P = tL_starGiftUnique.gift_id;
                                    kt9Var.r();
                                } else if (!vt9Var.i0(starGiftAttribute)) {
                                    kt9Var.r();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        vt9Var.H0();
                        break;
                    }
                }
                break;
            case 27:
                hdb hdbVar2 = (hdb) this.b;
                Long l = (Long) this.c;
                String str5 = (l.longValue() >= 0 || (O0 = wp7.w1(hdbVar2.a).O0(Long.valueOf(-l.longValue()))) == null) ? "" : O0.title;
                p51 Q = hdbVar2.j().Q(R.raw.contact_check, 36, an.X2(TextUtils.isEmpty(str5) ? oo6.M0(2131749305, null) : oo6.a0(null, null, 2131749306, str5)));
                Q.u = true;
                Q.j();
                break;
            case 28:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                z46 z46Var = (z46) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                z46Var.a(0L);
                break;
            default:
                hdb hdbVar3 = (hdb) this.b;
                if (((tfb) this.c).e) {
                    hdbVar3.e2.setLoading(false);
                    hdbVar3.k1();
                    break;
                } else {
                    p51 Q2 = hdbVar3.j().Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
        }
    }

    public /* synthetic */ oma(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
