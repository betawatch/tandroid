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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kc8 extends dg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ rc8 e;

    /* JADX WARN: Multi-variable type inference failed */
    public kc8(rc8 rc8Var, Context context, int i) {
        this.e = rc8Var;
        this.c = context;
        this.d = i;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // jg9
    public final int b() {
        return this.e.l0;
    }

    @Override // jg9
    public final int d(int i) {
        rc8 rc8Var = this.e;
        if (i == rc8Var.S || i == rc8Var.h0 || i == rc8Var.U || i == rc8Var.a0) {
            return 2;
        }
        if (i == rc8Var.R) {
            return 1;
        }
        if (i == rc8Var.T) {
            return 3;
        }
        if (i == rc8Var.V) {
            return 5;
        }
        if (i == rc8Var.W) {
            return 6;
        }
        if (i == rc8Var.i0) {
            return 10;
        }
        if (i == rc8Var.j0) {
            return 11;
        }
        if (i == rc8Var.b0) {
            return 7;
        }
        if (i >= rc8Var.c0 && i < rc8Var.d0) {
            return rc8Var.L == null ? 8 : 12;
        }
        if (i < rc8Var.e0 || i >= rc8Var.f0) {
            return (i == rc8Var.l0 - 1 || i == rc8Var.k0) ? 4 : 2;
        }
        return 9;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = fh9Var.a;
        rc8 rc8Var = this.e;
        HashMap hashMap = rc8Var.N;
        ArrayList arrayList = rc8Var.m0;
        yc8 yc8Var = rc8Var.q0;
        ArrayList arrayList2 = rc8Var.M;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), view);
                ((uc8) view).updateColors();
                break;
            case 2:
                ovb ovbVar = (ovb) view;
                ovbVar.setFixedSize(0);
                if (i != rc8Var.S) {
                    if (i != rc8Var.a0) {
                        if (i == rc8Var.h0) {
                            ovbVar.setText(ii6.M0(2131743298, null));
                            break;
                        }
                    } else {
                        ovbVar.setText("");
                        ovbVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = ii6.M0(yc8Var.a ? 2131752402 : 2131743310, null);
                    } else {
                        M0 = ii6.M0(yc8Var.a ? 2131752286 : 2131743292, null);
                    }
                    ovbVar.setText(bm.G2(bm.Q2(M0, -1, 0, new ic8(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((qc8) view).updateColors();
                break;
            case 6:
                yub yubVar = (yub) view;
                yubVar.updateColors();
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), yubVar);
                yubVar.updateColors();
                if (i == rc8Var.W) {
                    yubVar.k(ii6.M0(yc8Var.a ? 2131752288 : 2131743295, null), false);
                    break;
                }
                break;
            case 7:
                wl5 wl5Var = (wl5) view;
                if (i == rc8Var.b0) {
                    wl5Var.c(ii6.M0(2131743299, null), false);
                }
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), wl5Var);
                break;
            case 8:
                ec8 ec8Var = (ec8) view;
                int i4 = i - rc8Var.c0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    ec8Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = rc8Var.r;
                    ec8Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = rc8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    ec8Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                rc8Var.G = view;
                xc8 xc8Var = rc8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) yc8Var).currentAccount;
                ArrayList arrayList3 = e7b.v(i2, false).I;
                arrayList2.add(ii6.M0(2131749883, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (rc8Var.L == starGift) {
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
                jc8 jc8Var = new jc8(this, b);
                ArrayList arrayList4 = xc8Var.f;
                boolean z3 = xc8Var.L == 0;
                xc8Var.L = 0;
                xc8Var.h = jc8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                xc8Var.c.f();
                xc8Var.a(i6, z3);
                rc8Var.l(xc8Var);
                view.post(new gc8(rc8Var, (byte) 2));
                break;
            case 11:
                ((pc8) view).updateColors();
                break;
            case 12:
                k35 k35Var = (k35) view;
                int i7 = i - rc8Var.c0;
                if (rc8Var.K != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    k35Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = rc8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = rc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    k35Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        int i2;
        ayb aybVar;
        View view;
        ayb aybVar2;
        ayb aybVar3;
        ayb aybVar4;
        int i3;
        ayb aybVar5;
        rc8 rc8Var = this.e;
        yc8 yc8Var = rc8Var.q0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = rc8Var.getContext();
                i2 = ((e) yc8Var).currentAccount;
                aybVar = ((e) yc8Var).resourceProvider;
                uc8 uc8Var = new uc8(this.d ? 1 : 0, i2, aybVar, context);
                rc8Var.f = uc8Var;
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), uc8Var);
                uc8Var.a(rc8Var.h, false);
                uc8Var.setOnColorClick(new jc8(this, b));
                view = uc8Var;
                break;
            case 2:
            default:
                view = new ovb(rc8Var.getContext(), yc8Var.getResourceProvider());
                break;
            case 3:
                qc8 qc8Var = new qc8(rc8Var, rc8Var.getContext());
                rc8Var.E = qc8Var;
                qc8Var.b(false);
                view = qc8Var;
                break;
            case 4:
                View n82Var = new n82(rc8Var.getContext(), (byte) 18);
                n82Var.setTag(-33024);
                view = n82Var;
                break;
            case 5:
                View view2 = new View(rc8Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View yubVar = new yub(rc8Var.getContext(), yc8Var.getResourceProvider());
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), yubVar);
                view = yubVar;
                break;
            case 7:
                Context context2 = rc8Var.getContext();
                aybVar2 = ((e) yc8Var).resourceProvider;
                View wl5Var = new wl5(context2, aybVar2);
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), wl5Var);
                view = wl5Var;
                break;
            case 8:
                Context context3 = rc8Var.getContext();
                aybVar3 = ((e) yc8Var).resourceProvider;
                View ec8Var = new ec8(aybVar3, context3, false);
                ec8Var.setTag(-33024);
                view = ec8Var;
                break;
            case 9:
                Context context4 = this.c;
                aybVar4 = ((e) yc8Var).resourceProvider;
                ro4 ro4Var = new ro4(context4, aybVar4);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(35);
                ro4Var.setTag(-33024);
                view = ro4Var;
                break;
            case 10:
                View n82Var2 = new n82(rc8Var.getContext(), (byte) 19);
                n82Var2.setTag(-33024);
                view = n82Var2;
                break;
            case 11:
                view = new pc8(rc8Var, rc8Var.getContext());
                break;
            case 12:
                Context context5 = rc8Var.getContext();
                i3 = ((e) yc8Var).currentAccount;
                aybVar5 = ((e) yc8Var).resourceProvider;
                View k35Var = new k35(i3, aybVar5, context5);
                k35Var.setTag(-33024);
                view = k35Var;
                break;
        }
        return new of9(view);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        rc8 rc8Var = this.e;
        ArrayList arrayList = rc8Var.m0;
        int i = fh9Var.f;
        View view = fh9Var.a;
        if (i == 10) {
            rc8Var.G = view;
            view.post(new gc8(rc8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            ec8 ec8Var = (ec8) view;
            int b = fh9Var.b() - rc8Var.c0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            ec8Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = rc8Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = rc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            ec8Var.b(z, false);
            return;
        }
        if (i == 12) {
            k35 k35Var = (k35) view;
            int b2 = fh9Var.b() - rc8Var.c0;
            if (rc8Var.K == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            k35Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = rc8Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = rc8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            k35Var.f(z, false);
        }
    }
}
