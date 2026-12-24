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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pk8 extends to9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wk8 e;

    /* JADX WARN: Multi-variable type inference failed */
    public pk8(wk8 wk8Var, Context context, int i) {
        this.e = wk8Var;
        this.c = context;
        this.d = i;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // zo9
    public final int b() {
        return this.e.o0;
    }

    @Override // zo9
    public final int d(int i) {
        wk8 wk8Var = this.e;
        if (i == wk8Var.V || i == wk8Var.k0 || i == wk8Var.a0 || i == wk8Var.d0) {
            return 2;
        }
        if (i == wk8Var.U) {
            return 1;
        }
        if (i == wk8Var.W) {
            return 3;
        }
        if (i == wk8Var.b0) {
            return 5;
        }
        if (i == wk8Var.c0) {
            return 6;
        }
        if (i == wk8Var.l0) {
            return 10;
        }
        if (i == wk8Var.m0) {
            return 11;
        }
        if (i == wk8Var.e0) {
            return 7;
        }
        if (i >= wk8Var.f0 && i < wk8Var.g0) {
            return wk8Var.O == null ? 8 : 12;
        }
        if (i < wk8Var.h0 || i >= wk8Var.i0) {
            return (i == wk8Var.o0 - 1 || i == wk8Var.n0) ? 4 : 2;
        }
        return 9;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = vp9Var.a;
        wk8 wk8Var = this.e;
        HashMap hashMap = wk8Var.Q;
        ArrayList arrayList = wk8Var.p0;
        dl8 dl8Var = wk8Var.t0;
        ArrayList arrayList2 = wk8Var.P;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                n9c.h(l8c.X5, dl8Var.getResourceProvider(), view);
                ((zk8) view).updateColors();
                break;
            case 2:
                s5c s5cVar = (s5c) view;
                s5cVar.setFixedSize(0);
                if (i != wk8Var.V) {
                    if (i != wk8Var.d0) {
                        if (i == wk8Var.k0) {
                            s5cVar.setText(xo6.M0(2131743186, null));
                            break;
                        }
                    } else {
                        s5cVar.setText("");
                        s5cVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = xo6.M0(dl8Var.a ? 2131752367 : 2131743198, null);
                    } else {
                        M0 = xo6.M0(dl8Var.a ? 2131752251 : 2131743180, null);
                    }
                    s5cVar.setText(cn.H2(cn.R2(M0, -1, 0, new ad8(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((vk8) view).updateColors();
                break;
            case 6:
                c5c c5cVar = (c5c) view;
                c5cVar.updateColors();
                n9c.h(l8c.X5, dl8Var.getResourceProvider(), c5cVar);
                c5cVar.updateColors();
                if (i == wk8Var.c0) {
                    c5cVar.k(xo6.M0(dl8Var.a ? 2131752253 : 2131743183, null), false);
                    break;
                }
                break;
            case 7:
                xr5 xr5Var = (xr5) view;
                if (i == wk8Var.e0) {
                    xr5Var.c(xo6.M0(2131743187, null), false);
                }
                n9c.h(l8c.X5, dl8Var.getResourceProvider(), xr5Var);
                break;
            case 8:
                kk8 kk8Var = (kk8) view;
                int i4 = i - wk8Var.f0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    kk8Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = wk8Var.r;
                    kk8Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = wk8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    kk8Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                wk8Var.J = view;
                cl8 cl8Var = wk8Var.I;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) dl8Var).currentAccount;
                ArrayList arrayList3 = ygb.v(i2, false).I;
                arrayList2.add(xo6.M0(2131749813, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (wk8Var.O == starGift) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(cn.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        co coVar = new co(starGift.getDocument(), textPaint.getFontMetricsInt());
                        coVar.size = cn.M(14.0f);
                        spannableStringBuilder.setSpan(coVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                ok8 ok8Var = new ok8(this, b);
                ArrayList arrayList4 = cl8Var.f;
                boolean z3 = cl8Var.O == 0;
                cl8Var.O = 0;
                cl8Var.h = ok8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                cl8Var.c.f();
                cl8Var.a(i6, z3);
                wk8Var.l(cl8Var);
                view.post(new mk8(wk8Var, (byte) 2));
                break;
            case 11:
                ((uk8) view).updateColors();
                break;
            case 12:
                w85 w85Var = (w85) view;
                int i7 = i - wk8Var.f0;
                if (wk8Var.N != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    w85Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = wk8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = wk8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    w85Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        int i2;
        h8c h8cVar;
        View view;
        h8c h8cVar2;
        h8c h8cVar3;
        h8c h8cVar4;
        int i3;
        h8c h8cVar5;
        wk8 wk8Var = this.e;
        dl8 dl8Var = wk8Var.t0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = wk8Var.getContext();
                i2 = ((e) dl8Var).currentAccount;
                h8cVar = ((e) dl8Var).resourceProvider;
                zk8 zk8Var = new zk8(this.d ? 1 : 0, i2, h8cVar, context);
                wk8Var.f = zk8Var;
                n9c.h(l8c.X5, dl8Var.getResourceProvider(), zk8Var);
                zk8Var.a(wk8Var.h, false);
                zk8Var.setOnColorClick(new ok8(this, b));
                view = zk8Var;
                break;
            case 2:
            default:
                view = new s5c(wk8Var.getContext(), dl8Var.getResourceProvider());
                break;
            case 3:
                vk8 vk8Var = new vk8(wk8Var, wk8Var.getContext());
                wk8Var.H = vk8Var;
                vk8Var.b(false);
                view = vk8Var;
                break;
            case 4:
                View na2Var = new na2(wk8Var.getContext(), (byte) 18);
                na2Var.setTag(-33024);
                view = na2Var;
                break;
            case 5:
                View view2 = new View(wk8Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View c5cVar = new c5c(wk8Var.getContext(), dl8Var.getResourceProvider());
                n9c.h(l8c.X5, dl8Var.getResourceProvider(), c5cVar);
                view = c5cVar;
                break;
            case 7:
                Context context2 = wk8Var.getContext();
                h8cVar2 = ((e) dl8Var).resourceProvider;
                View xr5Var = new xr5(context2, h8cVar2);
                n9c.h(l8c.X5, dl8Var.getResourceProvider(), xr5Var);
                view = xr5Var;
                break;
            case 8:
                Context context3 = wk8Var.getContext();
                h8cVar3 = ((e) dl8Var).resourceProvider;
                View kk8Var = new kk8(h8cVar3, context3, false);
                kk8Var.setTag(-33024);
                view = kk8Var;
                break;
            case 9:
                Context context4 = this.c;
                h8cVar4 = ((e) dl8Var).resourceProvider;
                pt4 pt4Var = new pt4(context4, h8cVar4);
                pt4Var.setIsSingleCell(true);
                pt4Var.setViewType(35);
                pt4Var.setTag(-33024);
                view = pt4Var;
                break;
            case 10:
                View na2Var2 = new na2(wk8Var.getContext(), (byte) 19);
                na2Var2.setTag(-33024);
                view = na2Var2;
                break;
            case 11:
                view = new uk8(wk8Var, wk8Var.getContext());
                break;
            case 12:
                Context context5 = wk8Var.getContext();
                i3 = ((e) dl8Var).currentAccount;
                h8cVar5 = ((e) dl8Var).resourceProvider;
                View w85Var = new w85(i3, h8cVar5, context5);
                w85Var.setTag(-33024);
                view = w85Var;
                break;
        }
        return new eo9(view);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        wk8 wk8Var = this.e;
        ArrayList arrayList = wk8Var.p0;
        int i = vp9Var.f;
        View view = vp9Var.a;
        if (i == 10) {
            wk8Var.J = view;
            view.post(new mk8(wk8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            kk8 kk8Var = (kk8) view;
            int b = vp9Var.b() - wk8Var.f0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            kk8Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = wk8Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = wk8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            kk8Var.b(z, false);
            return;
        }
        if (i == 12) {
            w85 w85Var = (w85) view;
            int b2 = vp9Var.b() - wk8Var.f0;
            if (wk8Var.N == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            w85Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = wk8Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = wk8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            w85Var.f(z, false);
        }
    }
}
