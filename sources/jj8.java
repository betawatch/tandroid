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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jj8 extends on9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ qj8 e;

    /* JADX WARN: Multi-variable type inference failed */
    public jj8(qj8 qj8Var, Context context, int i) {
        this.e = qj8Var;
        this.c = context;
        this.d = i;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // un9
    public final int b() {
        return this.e.o0;
    }

    @Override // un9
    public final int d(int i) {
        qj8 qj8Var = this.e;
        if (i == qj8Var.V || i == qj8Var.k0 || i == qj8Var.a0 || i == qj8Var.d0) {
            return 2;
        }
        if (i == qj8Var.U) {
            return 1;
        }
        if (i == qj8Var.W) {
            return 3;
        }
        if (i == qj8Var.b0) {
            return 5;
        }
        if (i == qj8Var.c0) {
            return 6;
        }
        if (i == qj8Var.l0) {
            return 10;
        }
        if (i == qj8Var.m0) {
            return 11;
        }
        if (i == qj8Var.e0) {
            return 7;
        }
        if (i >= qj8Var.f0 && i < qj8Var.g0) {
            return qj8Var.O == null ? 8 : 12;
        }
        if (i < qj8Var.h0 || i >= qj8Var.i0) {
            return (i == qj8Var.o0 - 1 || i == qj8Var.n0) ? 4 : 2;
        }
        return 9;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = qo9Var.a;
        qj8 qj8Var = this.e;
        HashMap hashMap = qj8Var.Q;
        ArrayList arrayList = qj8Var.p0;
        xj8 xj8Var = qj8Var.t0;
        ArrayList arrayList2 = qj8Var.P;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                hrd.h(fqd.X5, xj8Var.getResourceProvider(), view);
                ((tj8) view).updateColors();
                break;
            case 2:
                ond ondVar = (ond) view;
                ondVar.setFixedSize(0);
                if (i != qj8Var.V) {
                    if (i != qj8Var.d0) {
                        if (i == qj8Var.k0) {
                            ondVar.setText(oo6.M0(2131743189, null));
                            break;
                        }
                    } else {
                        ondVar.setText("");
                        ondVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = oo6.M0(xj8Var.a ? 2131752367 : 2131743201, null);
                    } else {
                        M0 = oo6.M0(xj8Var.a ? 2131752251 : 2131743183, null);
                    }
                    ondVar.setText(an.I2(an.S2(M0, -1, 0, new hj8(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((pj8) view).updateColors();
                break;
            case 6:
                ymd ymdVar = (ymd) view;
                ymdVar.updateColors();
                hrd.h(fqd.X5, xj8Var.getResourceProvider(), ymdVar);
                ymdVar.updateColors();
                if (i == qj8Var.c0) {
                    ymdVar.k(oo6.M0(xj8Var.a ? 2131752253 : 2131743186, null), false);
                    break;
                }
                break;
            case 7:
                mr5 mr5Var = (mr5) view;
                if (i == qj8Var.e0) {
                    mr5Var.c(oo6.M0(2131743190, null), false);
                }
                hrd.h(fqd.X5, xj8Var.getResourceProvider(), mr5Var);
                break;
            case 8:
                dj8 dj8Var = (dj8) view;
                int i4 = i - qj8Var.f0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    dj8Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = qj8Var.r;
                    dj8Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = qj8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    dj8Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                qj8Var.J = view;
                wj8 wj8Var = qj8Var.I;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) xj8Var).currentAccount;
                ArrayList arrayList3 = tfb.v(i2, false).I;
                arrayList2.add(oo6.M0(2131749812, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (qj8Var.O == starGift) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(an.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        ao aoVar = new ao(starGift.getDocument(), textPaint.getFontMetricsInt());
                        aoVar.size = an.M(14.0f);
                        spannableStringBuilder.setSpan(aoVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                ij8 ij8Var = new ij8(this, b);
                ArrayList arrayList4 = wj8Var.f;
                boolean z3 = wj8Var.O == 0;
                wj8Var.O = 0;
                wj8Var.h = ij8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                wj8Var.c.f();
                wj8Var.a(i6, z3);
                qj8Var.l(wj8Var);
                view.post(new fj8(qj8Var, (byte) 2));
                break;
            case 11:
                ((oj8) view).updateColors();
                break;
            case 12:
                q85 q85Var = (q85) view;
                int i7 = i - qj8Var.f0;
                if (qj8Var.N != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    q85Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = qj8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = qj8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    q85Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        int i2;
        bqd bqdVar;
        View view;
        bqd bqdVar2;
        bqd bqdVar3;
        bqd bqdVar4;
        int i3;
        bqd bqdVar5;
        qj8 qj8Var = this.e;
        xj8 xj8Var = qj8Var.t0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = qj8Var.getContext();
                i2 = ((e) xj8Var).currentAccount;
                bqdVar = ((e) xj8Var).resourceProvider;
                tj8 tj8Var = new tj8(this.d ? 1 : 0, i2, bqdVar, context);
                qj8Var.f = tj8Var;
                hrd.h(fqd.X5, xj8Var.getResourceProvider(), tj8Var);
                tj8Var.a(qj8Var.h, false);
                tj8Var.setOnColorClick(new ij8(this, b));
                view = tj8Var;
                break;
            case 2:
            default:
                view = new ond(qj8Var.getContext(), xj8Var.getResourceProvider());
                break;
            case 3:
                pj8 pj8Var = new pj8(qj8Var, qj8Var.getContext());
                qj8Var.H = pj8Var;
                pj8Var.b(false);
                view = pj8Var;
                break;
            case 4:
                View fa2Var = new fa2(qj8Var.getContext(), (byte) 18);
                fa2Var.setTag(-33024);
                view = fa2Var;
                break;
            case 5:
                View view2 = new View(qj8Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View ymdVar = new ymd(qj8Var.getContext(), xj8Var.getResourceProvider());
                hrd.h(fqd.X5, xj8Var.getResourceProvider(), ymdVar);
                view = ymdVar;
                break;
            case 7:
                Context context2 = qj8Var.getContext();
                bqdVar2 = ((e) xj8Var).resourceProvider;
                View mr5Var = new mr5(context2, bqdVar2);
                hrd.h(fqd.X5, xj8Var.getResourceProvider(), mr5Var);
                view = mr5Var;
                break;
            case 8:
                Context context3 = qj8Var.getContext();
                bqdVar3 = ((e) xj8Var).resourceProvider;
                View dj8Var = new dj8(bqdVar3, context3, false);
                dj8Var.setTag(-33024);
                view = dj8Var;
                break;
            case 9:
                Context context4 = this.c;
                bqdVar4 = ((e) xj8Var).resourceProvider;
                ht4 ht4Var = new ht4(context4, bqdVar4);
                ht4Var.setIsSingleCell(true);
                ht4Var.setViewType(35);
                ht4Var.setTag(-33024);
                view = ht4Var;
                break;
            case 10:
                View fa2Var2 = new fa2(qj8Var.getContext(), (byte) 19);
                fa2Var2.setTag(-33024);
                view = fa2Var2;
                break;
            case 11:
                view = new oj8(qj8Var, qj8Var.getContext());
                break;
            case 12:
                Context context5 = qj8Var.getContext();
                i3 = ((e) xj8Var).currentAccount;
                bqdVar5 = ((e) xj8Var).resourceProvider;
                View q85Var = new q85(i3, bqdVar5, context5);
                q85Var.setTag(-33024);
                view = q85Var;
                break;
        }
        return new zm9(view);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        qj8 qj8Var = this.e;
        ArrayList arrayList = qj8Var.p0;
        int i = qo9Var.f;
        View view = qo9Var.a;
        if (i == 10) {
            qj8Var.J = view;
            view.post(new fj8(qj8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            dj8 dj8Var = (dj8) view;
            int b = qo9Var.b() - qj8Var.f0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            dj8Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = qj8Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = qj8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            dj8Var.b(z, false);
            return;
        }
        if (i == 12) {
            q85 q85Var = (q85) view;
            int b2 = qo9Var.b() - qj8Var.f0;
            if (qj8Var.N == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            q85Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = qj8Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = qj8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            q85Var.f(z, false);
        }
    }
}
