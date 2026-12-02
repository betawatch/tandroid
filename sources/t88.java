// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class t88 extends lc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ a98 e;

    /* JADX WARN: Multi-variable type inference failed */
    public t88(a98 a98Var, Context context, int i) {
        this.e = a98Var;
        this.c = context;
        this.d = i;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // sc9
    public final int b() {
        return this.e.l0;
    }

    @Override // sc9
    public final int d(int i) {
        a98 a98Var = this.e;
        if (i == a98Var.S || i == a98Var.h0 || i == a98Var.U || i == a98Var.a0) {
            return 2;
        }
        if (i == a98Var.R) {
            return 1;
        }
        if (i == a98Var.T) {
            return 3;
        }
        if (i == a98Var.V) {
            return 5;
        }
        if (i == a98Var.W) {
            return 6;
        }
        if (i == a98Var.i0) {
            return 10;
        }
        if (i == a98Var.j0) {
            return 11;
        }
        if (i == a98Var.b0) {
            return 7;
        }
        if (i >= a98Var.c0 && i < a98Var.d0) {
            return a98Var.L == null ? 8 : 12;
        }
        if (i < a98Var.e0 || i >= a98Var.f0) {
            return (i == a98Var.l0 - 1 || i == a98Var.k0) ? 4 : 2;
        }
        return 9;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = pd9Var.a;
        a98 a98Var = this.e;
        HashMap hashMap = a98Var.N;
        ArrayList arrayList = a98Var.m0;
        h98 h98Var = a98Var.q0;
        ArrayList arrayList2 = a98Var.M;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                vub.h(xtb.d6, h98Var.getResourceProvider(), view);
                ((d98) view).updateColors();
                break;
            case 2:
                grb grbVar = (grb) view;
                grbVar.setFixedSize(0);
                if (i != a98Var.S) {
                    if (i != a98Var.a0) {
                        if (i == a98Var.h0) {
                            grbVar.setText(pf6.M0(2131743381, null));
                            break;
                        }
                    } else {
                        grbVar.setText("");
                        grbVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = pf6.M0(h98Var.a ? 2131752400 : 2131743393, null);
                    } else {
                        M0 = pf6.M0(h98Var.a ? 2131752284 : 2131743375, null);
                    }
                    grbVar.setText(ol.E2(ol.O2(M0, -1, 0, new r88(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((z88) view).updateColors();
                break;
            case 6:
                qqb qqbVar = (qqb) view;
                qqbVar.updateColors();
                vub.h(xtb.d6, h98Var.getResourceProvider(), qqbVar);
                qqbVar.updateColors();
                if (i == a98Var.W) {
                    qqbVar.k(pf6.M0(h98Var.a ? 2131752286 : 2131743378, null), false);
                    break;
                }
                break;
            case 7:
                gj5 gj5Var = (gj5) view;
                if (i == a98Var.b0) {
                    gj5Var.c(pf6.M0(2131743382, null), false);
                }
                vub.h(xtb.d6, h98Var.getResourceProvider(), gj5Var);
                break;
            case 8:
                n88 n88Var = (n88) view;
                int i4 = i - a98Var.c0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    n88Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = a98Var.r;
                    n88Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = a98Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    n88Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                a98Var.G = view;
                g98 g98Var = a98Var.F;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) h98Var).currentAccount;
                ArrayList arrayList3 = c3b.v(i2, false).I;
                arrayList2.add(pf6.M0(2131749884, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (a98Var.L == starGift) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(ol.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        om omVar = new om(starGift.getDocument(), textPaint.getFontMetricsInt());
                        omVar.size = ol.M(14.0f);
                        spannableStringBuilder.setSpan(omVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                s88 s88Var = new s88(this, b);
                ArrayList arrayList4 = g98Var.f;
                boolean z3 = g98Var.L == 0;
                g98Var.L = 0;
                g98Var.h = s88Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                g98Var.c.f();
                g98Var.a(i6, z3);
                a98Var.l(g98Var);
                view.post(new p88(a98Var, (byte) 2));
                break;
            case 11:
                ((y88) view).updateColors();
                break;
            case 12:
                b15 b15Var = (b15) view;
                int i7 = i - a98Var.c0;
                if (a98Var.K != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    b15Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = a98Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = a98Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    b15Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        int i2;
        stb stbVar;
        View view;
        stb stbVar2;
        stb stbVar3;
        stb stbVar4;
        int i3;
        stb stbVar5;
        a98 a98Var = this.e;
        h98 h98Var = a98Var.q0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = a98Var.getContext();
                i2 = ((e) h98Var).currentAccount;
                stbVar = ((e) h98Var).resourceProvider;
                d98 d98Var = new d98(this.d ? 1 : 0, i2, stbVar, context);
                a98Var.f = d98Var;
                vub.h(xtb.d6, h98Var.getResourceProvider(), d98Var);
                d98Var.a(a98Var.h, false);
                d98Var.setOnColorClick(new s88(this, b));
                view = d98Var;
                break;
            case 2:
            default:
                view = new grb(a98Var.getContext(), h98Var.getResourceProvider());
                break;
            case 3:
                z88 z88Var = new z88(a98Var, a98Var.getContext());
                a98Var.E = z88Var;
                z88Var.b(false);
                view = z88Var;
                break;
            case 4:
                View h82Var = new h82(a98Var.getContext(), (byte) 18);
                h82Var.setTag(-33024);
                view = h82Var;
                break;
            case 5:
                View view2 = new View(a98Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View qqbVar = new qqb(a98Var.getContext(), h98Var.getResourceProvider());
                vub.h(xtb.d6, h98Var.getResourceProvider(), qqbVar);
                view = qqbVar;
                break;
            case 7:
                Context context2 = a98Var.getContext();
                stbVar2 = ((e) h98Var).resourceProvider;
                View gj5Var = new gj5(context2, stbVar2);
                vub.h(xtb.d6, h98Var.getResourceProvider(), gj5Var);
                view = gj5Var;
                break;
            case 8:
                Context context3 = a98Var.getContext();
                stbVar3 = ((e) h98Var).resourceProvider;
                View n88Var = new n88(stbVar3, context3, false);
                n88Var.setTag(-33024);
                view = n88Var;
                break;
            case 9:
                Context context4 = this.c;
                stbVar4 = ((e) h98Var).resourceProvider;
                ln4 ln4Var = new ln4(context4, stbVar4);
                ln4Var.setIsSingleCell(true);
                ln4Var.setViewType(35);
                ln4Var.setTag(-33024);
                view = ln4Var;
                break;
            case 10:
                View h82Var2 = new h82(a98Var.getContext(), (byte) 19);
                h82Var2.setTag(-33024);
                view = h82Var2;
                break;
            case 11:
                view = new y88(a98Var, a98Var.getContext());
                break;
            case 12:
                Context context5 = a98Var.getContext();
                i3 = ((e) h98Var).currentAccount;
                stbVar5 = ((e) h98Var).resourceProvider;
                View b15Var = new b15(i3, stbVar5, context5);
                b15Var.setTag(-33024);
                view = b15Var;
                break;
        }
        return new wb9(view);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        a98 a98Var = this.e;
        ArrayList arrayList = a98Var.m0;
        int i = pd9Var.f;
        View view = pd9Var.a;
        if (i == 10) {
            a98Var.G = view;
            view.post(new p88(a98Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            n88 n88Var = (n88) view;
            int b = pd9Var.b() - a98Var.c0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            n88Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = a98Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = a98Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            n88Var.b(z, false);
            return;
        }
        if (i == 12) {
            b15 b15Var = (b15) view;
            int b2 = pd9Var.b() - a98Var.c0;
            if (a98Var.K == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            b15Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = a98Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = a98Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            b15Var.f(z, false);
        }
    }
}
