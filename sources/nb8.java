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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nb8 extends gf9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ub8 e;

    /* JADX WARN: Multi-variable type inference failed */
    public nb8(ub8 ub8Var, Context context, int i) {
        this.e = ub8Var;
        this.c = context;
        this.d = i;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // mf9
    public final int b() {
        return this.e.l0;
    }

    @Override // mf9
    public final int d(int i) {
        ub8 ub8Var = this.e;
        if (i == ub8Var.S || i == ub8Var.h0 || i == ub8Var.U || i == ub8Var.a0) {
            return 2;
        }
        if (i == ub8Var.R) {
            return 1;
        }
        if (i == ub8Var.T) {
            return 3;
        }
        if (i == ub8Var.V) {
            return 5;
        }
        if (i == ub8Var.W) {
            return 6;
        }
        if (i == ub8Var.i0) {
            return 10;
        }
        if (i == ub8Var.j0) {
            return 11;
        }
        if (i == ub8Var.b0) {
            return 7;
        }
        if (i >= ub8Var.c0 && i < ub8Var.d0) {
            return ub8Var.L == null ? 8 : 12;
        }
        if (i < ub8Var.e0 || i >= ub8Var.f0) {
            return (i == ub8Var.l0 - 1 || i == ub8Var.k0) ? 4 : 2;
        }
        return 9;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = ig9Var.a;
        ub8 ub8Var = this.e;
        HashMap hashMap = ub8Var.N;
        ArrayList arrayList = ub8Var.m0;
        bc8 bc8Var = ub8Var.q0;
        ArrayList arrayList2 = ub8Var.M;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), view);
                ((xb8) view).updateColors();
                break;
            case 2:
                wtb wtbVar = (wtb) view;
                wtbVar.setFixedSize(0);
                if (i != ub8Var.S) {
                    if (i != ub8Var.a0) {
                        if (i == ub8Var.h0) {
                            wtbVar.setText(kh6.M0(2131743328, null));
                            break;
                        }
                    } else {
                        wtbVar.setText("");
                        wtbVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = kh6.M0(bc8Var.a ? 2131752401 : 2131743340, null);
                    } else {
                        M0 = kh6.M0(bc8Var.a ? 2131752285 : 2131743322, null);
                    }
                    wtbVar.setText(bm.G2(bm.Q2(M0, -1, 0, new lb8(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((tb8) view).updateColors();
                break;
            case 6:
                gtb gtbVar = (gtb) view;
                gtbVar.updateColors();
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), gtbVar);
                gtbVar.updateColors();
                if (i == ub8Var.W) {
                    gtbVar.k(kh6.M0(bc8Var.a ? 2131752287 : 2131743325, null), false);
                    break;
                }
                break;
            case 7:
                zk5 zk5Var = (zk5) view;
                if (i == ub8Var.b0) {
                    zk5Var.c(kh6.M0(2131743329, null), false);
                }
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), zk5Var);
                break;
            case 8:
                hb8 hb8Var = (hb8) view;
                int i4 = i - ub8Var.c0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    hb8Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = ub8Var.r;
                    hb8Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = ub8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    hb8Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                ub8Var.G = view;
                ac8 ac8Var = ub8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) bc8Var).currentAccount;
                ArrayList arrayList3 = s5b.v(i2, false).I;
                arrayList2.add(kh6.M0(2131749886, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (ub8Var.L == starGift) {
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
                mb8 mb8Var = new mb8(this, b);
                ArrayList arrayList4 = ac8Var.f;
                boolean z3 = ac8Var.L == 0;
                ac8Var.L = 0;
                ac8Var.h = mb8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                ac8Var.c.f();
                ac8Var.a(i6, z3);
                ub8Var.l(ac8Var);
                view.post(new jb8(ub8Var, (byte) 2));
                break;
            case 11:
                ((sb8) view).updateColors();
                break;
            case 12:
                u25 u25Var = (u25) view;
                int i7 = i - ub8Var.c0;
                if (ub8Var.K != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    u25Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = ub8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = ub8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    u25Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        int i2;
        iwb iwbVar;
        View view;
        iwb iwbVar2;
        iwb iwbVar3;
        iwb iwbVar4;
        int i3;
        iwb iwbVar5;
        ub8 ub8Var = this.e;
        bc8 bc8Var = ub8Var.q0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = ub8Var.getContext();
                i2 = ((e) bc8Var).currentAccount;
                iwbVar = ((e) bc8Var).resourceProvider;
                xb8 xb8Var = new xb8(this.d ? 1 : 0, i2, iwbVar, context);
                ub8Var.f = xb8Var;
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), xb8Var);
                xb8Var.a(ub8Var.h, false);
                xb8Var.setOnColorClick(new mb8(this, b));
                view = xb8Var;
                break;
            case 2:
            default:
                view = new wtb(ub8Var.getContext(), bc8Var.getResourceProvider());
                break;
            case 3:
                tb8 tb8Var = new tb8(ub8Var, ub8Var.getContext());
                ub8Var.E = tb8Var;
                tb8Var.b(false);
                view = tb8Var;
                break;
            case 4:
                View q82Var = new q82(ub8Var.getContext(), (byte) 18);
                q82Var.setTag(-33024);
                view = q82Var;
                break;
            case 5:
                View view2 = new View(ub8Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View gtbVar = new gtb(ub8Var.getContext(), bc8Var.getResourceProvider());
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), gtbVar);
                view = gtbVar;
                break;
            case 7:
                Context context2 = ub8Var.getContext();
                iwbVar2 = ((e) bc8Var).resourceProvider;
                View zk5Var = new zk5(context2, iwbVar2);
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), zk5Var);
                view = zk5Var;
                break;
            case 8:
                Context context3 = ub8Var.getContext();
                iwbVar3 = ((e) bc8Var).resourceProvider;
                View hb8Var = new hb8(iwbVar3, context3, false);
                hb8Var.setTag(-33024);
                view = hb8Var;
                break;
            case 9:
                Context context4 = this.c;
                iwbVar4 = ((e) bc8Var).resourceProvider;
                bo4 bo4Var = new bo4(context4, iwbVar4);
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(35);
                bo4Var.setTag(-33024);
                view = bo4Var;
                break;
            case 10:
                View q82Var2 = new q82(ub8Var.getContext(), (byte) 19);
                q82Var2.setTag(-33024);
                view = q82Var2;
                break;
            case 11:
                view = new sb8(ub8Var, ub8Var.getContext());
                break;
            case 12:
                Context context5 = ub8Var.getContext();
                i3 = ((e) bc8Var).currentAccount;
                iwbVar5 = ((e) bc8Var).resourceProvider;
                View u25Var = new u25(i3, iwbVar5, context5);
                u25Var.setTag(-33024);
                view = u25Var;
                break;
        }
        return new re9(view);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        ub8 ub8Var = this.e;
        ArrayList arrayList = ub8Var.m0;
        int i = ig9Var.f;
        View view = ig9Var.a;
        if (i == 10) {
            ub8Var.G = view;
            view.post(new jb8(ub8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            hb8 hb8Var = (hb8) view;
            int b = ig9Var.b() - ub8Var.c0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            hb8Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = ub8Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = ub8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            hb8Var.b(z, false);
            return;
        }
        if (i == 12) {
            u25 u25Var = (u25) view;
            int b2 = ig9Var.b() - ub8Var.c0;
            if (ub8Var.K == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            u25Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = ub8Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = ub8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            u25Var.f(z, false);
        }
    }
}
