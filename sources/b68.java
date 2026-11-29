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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b68 extends t99 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ i68 e;

    /* JADX WARN: Multi-variable type inference failed */
    public b68(i68 i68Var, Context context, int i) {
        this.e = i68Var;
        this.c = context;
        this.d = i;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // aa9
    public final int b() {
        return this.e.l0;
    }

    @Override // aa9
    public final int d(int i) {
        i68 i68Var = this.e;
        if (i == i68Var.S || i == i68Var.h0 || i == i68Var.U || i == i68Var.a0) {
            return 2;
        }
        if (i == i68Var.R) {
            return 1;
        }
        if (i == i68Var.T) {
            return 3;
        }
        if (i == i68Var.V) {
            return 5;
        }
        if (i == i68Var.W) {
            return 6;
        }
        if (i == i68Var.i0) {
            return 10;
        }
        if (i == i68Var.j0) {
            return 11;
        }
        if (i == i68Var.b0) {
            return 7;
        }
        if (i >= i68Var.c0 && i < i68Var.d0) {
            return i68Var.L == null ? 8 : 12;
        }
        if (i < i68Var.e0 || i >= i68Var.f0) {
            return (i == i68Var.l0 - 1 || i == i68Var.k0) ? 4 : 2;
        }
        return 9;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = xa9Var.a;
        i68 i68Var = this.e;
        HashMap hashMap = i68Var.N;
        ArrayList arrayList = i68Var.m0;
        p68 p68Var = i68Var.q0;
        ArrayList arrayList2 = i68Var.M;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                asb.h(brb.d6, p68Var.getResourceProvider(), view);
                ((l68) view).updateColors();
                break;
            case 2:
                job jobVar = (job) view;
                jobVar.setFixedSize(0);
                if (i != i68Var.S) {
                    if (i != i68Var.a0) {
                        if (i == i68Var.h0) {
                            jobVar.setText(nd6.M0(2131743363, null));
                            break;
                        }
                    } else {
                        jobVar.setText("");
                        jobVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = nd6.M0(p68Var.a ? 2131752376 : 2131743375, null);
                    } else {
                        M0 = nd6.M0(p68Var.a ? 2131752260 : 2131743357, null);
                    }
                    jobVar.setText(hm.D2(hm.N2(M0, -1, 0, new z58(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((h68) view).updateColors();
                break;
            case 6:
                tnb tnbVar = (tnb) view;
                tnbVar.updateColors();
                asb.h(brb.d6, p68Var.getResourceProvider(), tnbVar);
                tnbVar.updateColors();
                if (i == i68Var.W) {
                    tnbVar.k(nd6.M0(p68Var.a ? 2131752262 : 2131743360, null), false);
                    break;
                }
                break;
            case 7:
                fh5 fh5Var = (fh5) view;
                if (i == i68Var.b0) {
                    fh5Var.c(nd6.M0(2131743364, null), false);
                }
                asb.h(brb.d6, p68Var.getResourceProvider(), fh5Var);
                break;
            case 8:
                v58 v58Var = (v58) view;
                int i4 = i - i68Var.c0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    v58Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = i68Var.r;
                    v58Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = i68Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    v58Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                i68Var.G = view;
                o68 o68Var = i68Var.F;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) p68Var).currentAccount;
                ArrayList arrayList3 = e0b.v(i2, false).I;
                arrayList2.add(nd6.M0(2131749860, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (i68Var.L == starGift) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(hm.L(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        hn hnVar = new hn(starGift.getDocument(), textPaint.getFontMetricsInt());
                        hnVar.size = hm.L(14.0f);
                        spannableStringBuilder.setSpan(hnVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                a68 a68Var = new a68(this, b);
                ArrayList arrayList4 = o68Var.f;
                boolean z3 = o68Var.L == 0;
                o68Var.L = 0;
                o68Var.h = a68Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                o68Var.c.f();
                o68Var.a(i6, z3);
                i68Var.l(o68Var);
                view.post(new x58(i68Var, (byte) 2));
                break;
            case 11:
                ((g68) view).updateColors();
                break;
            case 12:
                lz4 lz4Var = (lz4) view;
                int i7 = i - i68Var.c0;
                if (i68Var.K != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    lz4Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = i68Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = i68Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    lz4Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        int i2;
        wqb wqbVar;
        View view;
        wqb wqbVar2;
        wqb wqbVar3;
        wqb wqbVar4;
        int i3;
        wqb wqbVar5;
        i68 i68Var = this.e;
        p68 p68Var = i68Var.q0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = i68Var.getContext();
                i2 = ((e) p68Var).currentAccount;
                wqbVar = ((e) p68Var).resourceProvider;
                l68 l68Var = new l68(this.d ? 1 : 0, i2, wqbVar, context);
                i68Var.f = l68Var;
                asb.h(brb.d6, p68Var.getResourceProvider(), l68Var);
                l68Var.a(i68Var.h, false);
                l68Var.setOnColorClick(new a68(this, b));
                view = l68Var;
                break;
            case 2:
            default:
                view = new job(i68Var.getContext(), p68Var.getResourceProvider());
                break;
            case 3:
                h68 h68Var = new h68(i68Var, i68Var.getContext());
                i68Var.E = h68Var;
                h68Var.b(false);
                view = h68Var;
                break;
            case 4:
                View w72Var = new w72(i68Var.getContext(), (byte) 18);
                w72Var.setTag(-33024);
                view = w72Var;
                break;
            case 5:
                View view2 = new View(i68Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View tnbVar = new tnb(i68Var.getContext(), p68Var.getResourceProvider());
                asb.h(brb.d6, p68Var.getResourceProvider(), tnbVar);
                view = tnbVar;
                break;
            case 7:
                Context context2 = i68Var.getContext();
                wqbVar2 = ((e) p68Var).resourceProvider;
                View fh5Var = new fh5(context2, wqbVar2);
                asb.h(brb.d6, p68Var.getResourceProvider(), fh5Var);
                view = fh5Var;
                break;
            case 8:
                Context context3 = i68Var.getContext();
                wqbVar3 = ((e) p68Var).resourceProvider;
                View v58Var = new v58(wqbVar3, context3, false);
                v58Var.setTag(-33024);
                view = v58Var;
                break;
            case 9:
                Context context4 = this.c;
                wqbVar4 = ((e) p68Var).resourceProvider;
                xl4 xl4Var = new xl4(context4, wqbVar4);
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(35);
                xl4Var.setTag(-33024);
                view = xl4Var;
                break;
            case 10:
                View w72Var2 = new w72(i68Var.getContext(), (byte) 19);
                w72Var2.setTag(-33024);
                view = w72Var2;
                break;
            case 11:
                view = new g68(i68Var, i68Var.getContext());
                break;
            case 12:
                Context context5 = i68Var.getContext();
                i3 = ((e) p68Var).currentAccount;
                wqbVar5 = ((e) p68Var).resourceProvider;
                View lz4Var = new lz4(i3, wqbVar5, context5);
                lz4Var.setTag(-33024);
                view = lz4Var;
                break;
        }
        return new e99(view);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        i68 i68Var = this.e;
        ArrayList arrayList = i68Var.m0;
        int i = xa9Var.f;
        View view = xa9Var.a;
        if (i == 10) {
            i68Var.G = view;
            view.post(new x58(i68Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            v58 v58Var = (v58) view;
            int b = xa9Var.b() - i68Var.c0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            v58Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = i68Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = i68Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            v58Var.b(z, false);
            return;
        }
        if (i == 12) {
            lz4 lz4Var = (lz4) view;
            int b2 = xa9Var.b() - i68Var.c0;
            if (i68Var.K == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            lz4Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = i68Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = i68Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            lz4Var.f(z, false);
        }
    }
}
