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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mc8 extends fg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ tc8 e;

    /* JADX WARN: Multi-variable type inference failed */
    public mc8(tc8 tc8Var, Context context, int i) {
        this.e = tc8Var;
        this.c = context;
        this.d = i;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // lg9
    public final int b() {
        return this.e.l0;
    }

    @Override // lg9
    public final int d(int i) {
        tc8 tc8Var = this.e;
        if (i == tc8Var.S || i == tc8Var.h0 || i == tc8Var.U || i == tc8Var.a0) {
            return 2;
        }
        if (i == tc8Var.R) {
            return 1;
        }
        if (i == tc8Var.T) {
            return 3;
        }
        if (i == tc8Var.V) {
            return 5;
        }
        if (i == tc8Var.W) {
            return 6;
        }
        if (i == tc8Var.i0) {
            return 10;
        }
        if (i == tc8Var.j0) {
            return 11;
        }
        if (i == tc8Var.b0) {
            return 7;
        }
        if (i >= tc8Var.c0 && i < tc8Var.d0) {
            return tc8Var.L == null ? 8 : 12;
        }
        if (i < tc8Var.e0 || i >= tc8Var.f0) {
            return (i == tc8Var.l0 - 1 || i == tc8Var.k0) ? 4 : 2;
        }
        return 9;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = hh9Var.a;
        tc8 tc8Var = this.e;
        HashMap hashMap = tc8Var.N;
        ArrayList arrayList = tc8Var.m0;
        ad8 ad8Var = tc8Var.q0;
        ArrayList arrayList2 = tc8Var.M;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                izb.h(gyb.X5, ad8Var.getResourceProvider(), view);
                ((wc8) view).updateColors();
                break;
            case 2:
                qvb qvbVar = (qvb) view;
                qvbVar.setFixedSize(0);
                if (i != tc8Var.S) {
                    if (i != tc8Var.a0) {
                        if (i == tc8Var.h0) {
                            qvbVar.setText(ki6.M0(2131743298, null));
                            break;
                        }
                    } else {
                        qvbVar.setText("");
                        qvbVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = ki6.M0(ad8Var.a ? 2131752402 : 2131743310, null);
                    } else {
                        M0 = ki6.M0(ad8Var.a ? 2131752286 : 2131743292, null);
                    }
                    qvbVar.setText(bm.G2(bm.Q2(M0, -1, 0, new kc8(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((sc8) view).updateColors();
                break;
            case 6:
                avb avbVar = (avb) view;
                avbVar.updateColors();
                izb.h(gyb.X5, ad8Var.getResourceProvider(), avbVar);
                avbVar.updateColors();
                if (i == tc8Var.W) {
                    avbVar.k(ki6.M0(ad8Var.a ? 2131752288 : 2131743295, null), false);
                    break;
                }
                break;
            case 7:
                yl5 yl5Var = (yl5) view;
                if (i == tc8Var.b0) {
                    yl5Var.c(ki6.M0(2131743299, null), false);
                }
                izb.h(gyb.X5, ad8Var.getResourceProvider(), yl5Var);
                break;
            case 8:
                gc8 gc8Var = (gc8) view;
                int i4 = i - tc8Var.c0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    gc8Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = tc8Var.r;
                    gc8Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = tc8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    gc8Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                tc8Var.G = view;
                zc8 zc8Var = tc8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) ad8Var).currentAccount;
                ArrayList arrayList3 = g7b.v(i2, false).I;
                arrayList2.add(ki6.M0(2131749883, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (tc8Var.L == starGift) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(bm.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        bn bnVar = new bn(starGift.getDocument(), textPaint.getFontMetricsInt());
                        bnVar.size = bm.M(14.0f);
                        spannableStringBuilder.setSpan(bnVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                lc8 lc8Var = new lc8(this, b);
                ArrayList arrayList4 = zc8Var.f;
                boolean z3 = zc8Var.L == 0;
                zc8Var.L = 0;
                zc8Var.h = lc8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                zc8Var.c.f();
                zc8Var.a(i6, z3);
                tc8Var.l(zc8Var);
                view.post(new ic8(tc8Var, (byte) 2));
                break;
            case 11:
                ((rc8) view).updateColors();
                break;
            case 12:
                m35 m35Var = (m35) view;
                int i7 = i - tc8Var.c0;
                if (tc8Var.K != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    m35Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = tc8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = tc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    m35Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        int i2;
        cyb cybVar;
        View view;
        cyb cybVar2;
        cyb cybVar3;
        cyb cybVar4;
        int i3;
        cyb cybVar5;
        tc8 tc8Var = this.e;
        ad8 ad8Var = tc8Var.q0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = tc8Var.getContext();
                i2 = ((e) ad8Var).currentAccount;
                cybVar = ((e) ad8Var).resourceProvider;
                wc8 wc8Var = new wc8(this.d ? 1 : 0, i2, cybVar, context);
                tc8Var.f = wc8Var;
                izb.h(gyb.X5, ad8Var.getResourceProvider(), wc8Var);
                wc8Var.a(tc8Var.h, false);
                wc8Var.setOnColorClick(new lc8(this, b));
                view = wc8Var;
                break;
            case 2:
            default:
                view = new qvb(tc8Var.getContext(), ad8Var.getResourceProvider());
                break;
            case 3:
                sc8 sc8Var = new sc8(tc8Var, tc8Var.getContext());
                tc8Var.E = sc8Var;
                sc8Var.b(false);
                view = sc8Var;
                break;
            case 4:
                View n82Var = new n82(tc8Var.getContext(), (byte) 18);
                n82Var.setTag(-33024);
                view = n82Var;
                break;
            case 5:
                View view2 = new View(tc8Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View avbVar = new avb(tc8Var.getContext(), ad8Var.getResourceProvider());
                izb.h(gyb.X5, ad8Var.getResourceProvider(), avbVar);
                view = avbVar;
                break;
            case 7:
                Context context2 = tc8Var.getContext();
                cybVar2 = ((e) ad8Var).resourceProvider;
                View yl5Var = new yl5(context2, cybVar2);
                izb.h(gyb.X5, ad8Var.getResourceProvider(), yl5Var);
                view = yl5Var;
                break;
            case 8:
                Context context3 = tc8Var.getContext();
                cybVar3 = ((e) ad8Var).resourceProvider;
                View gc8Var = new gc8(cybVar3, context3, false);
                gc8Var.setTag(-33024);
                view = gc8Var;
                break;
            case 9:
                Context context4 = this.c;
                cybVar4 = ((e) ad8Var).resourceProvider;
                ro4 ro4Var = new ro4(context4, cybVar4);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(35);
                ro4Var.setTag(-33024);
                view = ro4Var;
                break;
            case 10:
                View n82Var2 = new n82(tc8Var.getContext(), (byte) 19);
                n82Var2.setTag(-33024);
                view = n82Var2;
                break;
            case 11:
                view = new rc8(tc8Var, tc8Var.getContext());
                break;
            case 12:
                Context context5 = tc8Var.getContext();
                i3 = ((e) ad8Var).currentAccount;
                cybVar5 = ((e) ad8Var).resourceProvider;
                View m35Var = new m35(i3, cybVar5, context5);
                m35Var.setTag(-33024);
                view = m35Var;
                break;
        }
        return new qf9(view);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        tc8 tc8Var = this.e;
        ArrayList arrayList = tc8Var.m0;
        int i = hh9Var.f;
        View view = hh9Var.a;
        if (i == 10) {
            tc8Var.G = view;
            view.post(new ic8(tc8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            gc8 gc8Var = (gc8) view;
            int b = hh9Var.b() - tc8Var.c0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            gc8Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = tc8Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = tc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            gc8Var.b(z, false);
            return;
        }
        if (i == 12) {
            m35 m35Var = (m35) view;
            int b2 = hh9Var.b() - tc8Var.c0;
            if (tc8Var.K == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            m35Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = tc8Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = tc8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            m35Var.f(z, false);
        }
    }
}
