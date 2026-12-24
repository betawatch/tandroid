// default package

import android.content.Context;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_getSimBindState;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qma(tpa tpaVar, TLObject tLObject, Context context) {
        this.a = (byte) 1;
        this.b = tpaVar;
        this.c = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02d7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        boolean isEmpty;
        TLRPC.Chat M0;
        byte b2 = 13;
        byte b3 = 8;
        byte b4 = 3;
        byte b5 = 4;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((bna) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 1:
                tpa tpaVar = (tpa) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    tpaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    tpaVar.R0();
                    if (tpaVar.d2) {
                        tpaVar.B0();
                    }
                }
                tpaVar.c2 = false;
                break;
            case 2:
                gta gtaVar = (gta) this.b;
                y19 y19Var = (y19) this.c;
                gtaVar.E = null;
                gtaVar.F = null;
                y19Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new o29((Object) y19Var, (byte) 21)).start();
                break;
            case 3:
                r8b r8bVar = (r8b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                r8bVar.e = !r8bVar.e;
                runnableArr[0].run();
                r8bVar.k(true);
                break;
            case 4:
                kua kuaVar = (kua) this.b;
                shb shbVar = (shb) this.c;
                pra praVar = kuaVar.M;
                if (praVar != null) {
                    int i = shbVar.a;
                    praVar.b.f(i, praVar.d.i(i));
                    break;
                }
                break;
            case 5:
                j41.b0(((xsa) this.b).f.h1).Q(R.raw.contact_check, 36, wi6.a0(null, null, 2131742210, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 6:
                hta htaVar = (hta) this.b;
                String str = (String) this.c;
                if (!htaVar.w.f1[htaVar.r].a.isEmpty() && ((b = htaVar.r) == 1 || b == 4)) {
                    fc7 fc7Var = (fc7) o40.h(1, htaVar.w.f1[b].a);
                    int i1 = fc7Var.i1();
                    long E0 = fc7.E0(fc7Var.k);
                    kua kuaVar2 = htaVar.w;
                    htaVar.F(i1, E0, kuaVar2.Z0 == kuaVar2.h1.getUserConfig().e() ? fc7Var.T1() : 0L, str);
                    htaVar = htaVar;
                } else if (htaVar.r == 3) {
                    kua kuaVar3 = htaVar.w;
                    htaVar.F(0, kuaVar3.Z0, kuaVar3.d, str);
                }
                byte b6 = htaVar.r;
                if (b6 == 1 || b6 == 4) {
                    ArrayList arrayList = new ArrayList(htaVar.w.f1[htaVar.r].a);
                    htaVar.s++;
                    Utilities.g.b(new dra(htaVar, str, arrayList, b5));
                    break;
                }
                break;
            case 7:
                hta htaVar2 = (hta) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                kua kuaVar4 = htaVar2.w;
                boolean z2 = kuaVar4.J0;
                gta[] gtaVarArr = kuaVar4.V;
                if (z2) {
                    htaVar2.s--;
                    int b7 = htaVar2.b();
                    htaVar2.d = arrayList2;
                    int b8 = htaVar2.b();
                    if (htaVar2.s == 0 || b8 != 0) {
                        kuaVar4.D1(false);
                    }
                    for (int i2 = 0; i2 < gtaVarArr.length; i2++) {
                        gta gtaVar2 = gtaVarArr[i2];
                        if (gtaVar2.y == htaVar2.r) {
                            if (htaVar2.s == 0 && b8 == 0) {
                                gtaVar2.r.d.setText(wi6.M0(2131747764, "NoResult"));
                                gtaVarArr[i2].r.f.setVisibility(8);
                                gtaVarArr[i2].r.e(false, true);
                            } else if (b7 == 0) {
                                kuaVar4.j(gtaVar2.h, 0, null);
                            }
                        }
                    }
                    htaVar2.f();
                    break;
                }
                break;
            case 8:
                swa swaVar = (swa) this.b;
                cqc cqcVar = (cqc) this.c;
                if (swaVar.r()) {
                    swaVar.S = true;
                    long d = swaVar.d("recovery", true);
                    if (d == 0) {
                        swaVar.l(2, cqcVar);
                        break;
                    } else {
                        swaVar.H = d;
                        swaVar.I = new qwa(swaVar, cqcVar, d, false);
                        break;
                    }
                } else {
                    bm.g3(new qo0(cqcVar, b2));
                    break;
                }
            case 9:
                ((swa) this.b).c(((TL_account.updateSimBindState) this.c).state, "update");
                break;
            case 10:
                ((co9) this.b).a((String) this.c);
                break;
            case 11:
                ((nx1) this.b).a((Boolean) this.c);
                break;
            case 12:
                swa swaVar2 = (swa) this.b;
                owa owaVar = (owa) this.c;
                boolean z3 = owaVar != null;
                if (!swaVar2.E || z3) {
                    swaVar2.E = true;
                    swaVar2.getConnectionsManager().sendRequest(new TLMethod_account_getSimBindState(), new fk1((Object) swaVar2, z3, (Object) owaVar, (byte) 15), 2);
                    break;
                }
            case 13:
                l0b l0bVar = (l0b) this.b;
                DictationAsr.F0(l0bVar.a, (String) this.c);
                l0bVar.f();
                break;
            case 14:
                m0b m0bVar = (m0b) this.b;
                l0b l0bVar2 = (l0b) this.c;
                View view = l0bVar2.v0;
                View view2 = m0bVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    y15 y15Var = new y15(m0bVar.getParentActivity(), view, m0bVar.getResourceProvider(), new eea(m0bVar, b3));
                    y15Var.M = bm.M(220.0f);
                    y15Var.n = bm.M(292.0f);
                    y15Var.L = 0;
                    y15Var.b0 = true;
                    int u0 = p0c.u0(p0c.A6, m0bVar.getResourceProvider());
                    String M02 = DictationAsr.M0(l0bVar2.I, l0bVar2.a);
                    for (String str2 : l0bVar2.u0) {
                        y15Var.a(new m7(m0bVar.getParentActivity(), cq3.R(str2), null, u0, str2.equals(M02)), 44, new qma(l0bVar2, str2, b2));
                    }
                    y15Var.setFocusableInTouchMode(true);
                    y15Var.setOnKeyListener(new bz1(y15Var, (byte) 4));
                    viewGroup.addView(y15Var, new FrameLayout.LayoutParams(-1, -1));
                    y15Var.requestFocus();
                    y15Var.g();
                    break;
                }
                break;
            case 15:
                e eVar = (e) this.b;
                new g2b(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 16:
                o6b o6bVar = (o6b) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                an9 an9Var = o6bVar.N2;
                if (an9Var != null) {
                    o6bVar.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) o6bVar.q1();
                    ho9 ho9Var = an9Var.a;
                    wn9 wn9Var = ho9Var.d;
                    if (tL_starGiftUnique != null && starGiftAttribute != null) {
                        s15 s15Var = ho9Var.y;
                        if (s15Var != null) {
                            s15Var.x.r(tL_starGiftUnique.gift_id);
                            ho9Var.y.j();
                        }
                        wn9Var.l.clear();
                        wn9Var.m.clear();
                        wn9Var.n.clear();
                        wn9Var.v(null);
                        ho9Var.M = null;
                        ho9Var.O = null;
                        if (wn9Var.m() || !wn9Var.k(tL_starGiftUnique.gift_id)) {
                            ho9Var.M = starGiftAttribute;
                            ho9Var.N = tL_starGiftUnique.gift_id;
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(Long.valueOf(tL_starGiftUnique.gift_id));
                            wn9Var.t(arrayList3);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = wn9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = wn9Var.i.isEmpty();
                            } else {
                                if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                    isEmpty = wn9Var.j.isEmpty();
                                }
                                if (z) {
                                    ho9Var.M = starGiftAttribute;
                                    ho9Var.N = tL_starGiftUnique.gift_id;
                                    wn9Var.r();
                                } else if (!ho9Var.a0(starGiftAttribute)) {
                                    wn9Var.r();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        ho9Var.E0();
                        break;
                    }
                }
                break;
            case 17:
                o6b o6bVar2 = (o6b) this.b;
                Long l = (Long) this.c;
                String str3 = (l.longValue() >= 0 || (M0 = pk7.u1(o6bVar2.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                b41 Q = o6bVar2.j().Q(R.raw.contact_check, 36, bm.W2(TextUtils.isEmpty(str3) ? wi6.M0(2131749335, null) : wi6.a0(null, null, 2131749336, str3)));
                Q.u = true;
                Q.j();
                break;
            case 18:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                jz5 jz5Var = (jz5) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                jz5Var.a(0L);
                break;
            case 19:
                o6b o6bVar3 = (o6b) this.b;
                if (((a9b) this.c).e) {
                    o6bVar3.b2.setLoading(false);
                    o6bVar3.k1();
                    break;
                } else {
                    b41 Q2 = o6bVar3.j().Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 20:
                TextView textView = (TextView) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    i61[] i61VarArr = (i61[]) spanned.getSpans(0, spanned.length(), i61.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (i61VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(i61VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - bm.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        break;
                    }
                }
                break;
            case 21:
                ir2 ir2Var = (ir2) this.b;
                dv7 dv7Var = (dv7) this.c;
                Boolean bool = Boolean.FALSE;
                ir2Var.a(bool);
                dv7Var.a(bool);
                break;
            case 22:
                pk7.u1(((o6b) this.b).a).b4((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 23:
                ((o6b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 24:
                o6b o6bVar4 = (o6b) this.b;
                j41.b0((zv1) this.c).L(R.raw.gift, wi6.M0(2131744577, null), bm.W2(wi6.a0(null, null, 2131744575, qi3.s(o6bVar4.O1))), wi6.M0(2131744576, null), new j4b(o6bVar4, b4)).k(true);
                break;
            case 25:
                o6b o6bVar5 = (o6b) this.b;
                ((boolean[]) this.c)[0] = true;
                o6bVar5.b2.setLoading(false);
                o6bVar5.k1();
                break;
            case 26:
                o6b o6bVar6 = (o6b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.c;
                o40.w(wi6.a0(null, null, 2131749337, tL_starGiftUnique2.title + " #" + tL_starGiftUnique2.num), o6bVar6.j(), R.raw.ic_delete, 36);
                break;
            case 27:
                ((o6b) this.b).v2((CharSequence) this.c);
                break;
            case 28:
                ((o6b) this.b).J1((TL_stars.TL_payments_uniqueStarGift) this.c);
                break;
            default:
                de deVar = (de) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                deVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        xu2.u(null, 2131743358, j41.b0(T), R.raw.error, 36);
                        break;
                    } else {
                        xu2.u(null, 2131743357, j41.b0(T), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qma(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
