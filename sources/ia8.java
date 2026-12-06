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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ia8 extends be9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ pa8 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ia8(pa8 pa8Var, Context context, int i) {
        this.e = pa8Var;
        this.c = context;
        this.d = i;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // ie9
    public final int b() {
        return this.e.l0;
    }

    @Override // ie9
    public final int d(int i) {
        pa8 pa8Var = this.e;
        if (i == pa8Var.S || i == pa8Var.h0 || i == pa8Var.U || i == pa8Var.a0) {
            return 2;
        }
        if (i == pa8Var.R) {
            return 1;
        }
        if (i == pa8Var.T) {
            return 3;
        }
        if (i == pa8Var.V) {
            return 5;
        }
        if (i == pa8Var.W) {
            return 6;
        }
        if (i == pa8Var.i0) {
            return 10;
        }
        if (i == pa8Var.j0) {
            return 11;
        }
        if (i == pa8Var.b0) {
            return 7;
        }
        if (i >= pa8Var.c0 && i < pa8Var.d0) {
            return pa8Var.L == null ? 8 : 12;
        }
        if (i < pa8Var.e0 || i >= pa8Var.f0) {
            return (i == pa8Var.l0 - 1 || i == pa8Var.k0) ? 4 : 2;
        }
        return 9;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = ef9Var.a;
        pa8 pa8Var = this.e;
        HashMap hashMap = pa8Var.N;
        ArrayList arrayList = pa8Var.m0;
        wa8 wa8Var = pa8Var.q0;
        ArrayList arrayList2 = pa8Var.M;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                qwb.h(svb.d6, wa8Var.getResourceProvider(), view);
                ((sa8) view).updateColors();
                break;
            case 2:
                atb atbVar = (atb) view;
                atbVar.setFixedSize(0);
                if (i != pa8Var.S) {
                    if (i != pa8Var.a0) {
                        if (i == pa8Var.h0) {
                            atbVar.setText(fg6.M0(2131743337, null));
                            break;
                        }
                    } else {
                        atbVar.setText("");
                        atbVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = fg6.M0(wa8Var.a ? 2131752401 : 2131743349, null);
                    } else {
                        M0 = fg6.M0(wa8Var.a ? 2131752285 : 2131743331, null);
                    }
                    atbVar.setText(ul.F2(ul.P2(M0, -1, 0, new ga8(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((oa8) view).updateColors();
                break;
            case 6:
                ksb ksbVar = (ksb) view;
                ksbVar.updateColors();
                qwb.h(svb.d6, wa8Var.getResourceProvider(), ksbVar);
                ksbVar.updateColors();
                if (i == pa8Var.W) {
                    ksbVar.k(fg6.M0(wa8Var.a ? 2131752287 : 2131743334, null), false);
                    break;
                }
                break;
            case 7:
                vj5 vj5Var = (vj5) view;
                if (i == pa8Var.b0) {
                    vj5Var.c(fg6.M0(2131743338, null), false);
                }
                qwb.h(svb.d6, wa8Var.getResourceProvider(), vj5Var);
                break;
            case 8:
                ca8 ca8Var = (ca8) view;
                int i4 = i - pa8Var.c0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    ca8Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = pa8Var.r;
                    ca8Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = pa8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    ca8Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                pa8Var.G = view;
                va8 va8Var = pa8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) wa8Var).currentAccount;
                ArrayList arrayList3 = x4b.v(i2, false).I;
                arrayList2.add(fg6.M0(2131749885, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (pa8Var.L == starGift) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(ul.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        um umVar = new um(starGift.getDocument(), textPaint.getFontMetricsInt());
                        umVar.size = ul.M(14.0f);
                        spannableStringBuilder.setSpan(umVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                ha8 ha8Var = new ha8(this, b);
                ArrayList arrayList4 = va8Var.f;
                boolean z3 = va8Var.L == 0;
                va8Var.L = 0;
                va8Var.h = ha8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                va8Var.c.f();
                va8Var.a(i6, z3);
                pa8Var.l(va8Var);
                view.post(new ea8(pa8Var, (byte) 2));
                break;
            case 11:
                ((na8) view).updateColors();
                break;
            case 12:
                q15 q15Var = (q15) view;
                int i7 = i - pa8Var.c0;
                if (pa8Var.K != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    q15Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = pa8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = pa8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    q15Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        int i2;
        nvb nvbVar;
        View view;
        nvb nvbVar2;
        nvb nvbVar3;
        nvb nvbVar4;
        int i3;
        nvb nvbVar5;
        pa8 pa8Var = this.e;
        wa8 wa8Var = pa8Var.q0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = pa8Var.getContext();
                i2 = ((e) wa8Var).currentAccount;
                nvbVar = ((e) wa8Var).resourceProvider;
                sa8 sa8Var = new sa8(this.d ? 1 : 0, i2, nvbVar, context);
                pa8Var.f = sa8Var;
                qwb.h(svb.d6, wa8Var.getResourceProvider(), sa8Var);
                sa8Var.a(pa8Var.h, false);
                sa8Var.setOnColorClick(new ha8(this, b));
                view = sa8Var;
                break;
            case 2:
            default:
                view = new atb(pa8Var.getContext(), wa8Var.getResourceProvider());
                break;
            case 3:
                oa8 oa8Var = new oa8(pa8Var, pa8Var.getContext());
                pa8Var.E = oa8Var;
                oa8Var.b(false);
                view = oa8Var;
                break;
            case 4:
                View m82Var = new m82(pa8Var.getContext(), (byte) 18);
                m82Var.setTag(-33024);
                view = m82Var;
                break;
            case 5:
                View view2 = new View(pa8Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View ksbVar = new ksb(pa8Var.getContext(), wa8Var.getResourceProvider());
                qwb.h(svb.d6, wa8Var.getResourceProvider(), ksbVar);
                view = ksbVar;
                break;
            case 7:
                Context context2 = pa8Var.getContext();
                nvbVar2 = ((e) wa8Var).resourceProvider;
                View vj5Var = new vj5(context2, nvbVar2);
                qwb.h(svb.d6, wa8Var.getResourceProvider(), vj5Var);
                view = vj5Var;
                break;
            case 8:
                Context context3 = pa8Var.getContext();
                nvbVar3 = ((e) wa8Var).resourceProvider;
                View ca8Var = new ca8(nvbVar3, context3, false);
                ca8Var.setTag(-33024);
                view = ca8Var;
                break;
            case 9:
                Context context4 = this.c;
                nvbVar4 = ((e) wa8Var).resourceProvider;
                wn4 wn4Var = new wn4(context4, nvbVar4);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(35);
                wn4Var.setTag(-33024);
                view = wn4Var;
                break;
            case 10:
                View m82Var2 = new m82(pa8Var.getContext(), (byte) 19);
                m82Var2.setTag(-33024);
                view = m82Var2;
                break;
            case 11:
                view = new na8(pa8Var, pa8Var.getContext());
                break;
            case 12:
                Context context5 = pa8Var.getContext();
                i3 = ((e) wa8Var).currentAccount;
                nvbVar5 = ((e) wa8Var).resourceProvider;
                View q15Var = new q15(i3, nvbVar5, context5);
                q15Var.setTag(-33024);
                view = q15Var;
                break;
        }
        return new md9(view);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        pa8 pa8Var = this.e;
        ArrayList arrayList = pa8Var.m0;
        int i = ef9Var.f;
        View view = ef9Var.a;
        if (i == 10) {
            pa8Var.G = view;
            view.post(new ea8(pa8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            ca8 ca8Var = (ca8) view;
            int b = ef9Var.b() - pa8Var.c0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            ca8Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = pa8Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = pa8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            ca8Var.b(z, false);
            return;
        }
        if (i == 12) {
            q15 q15Var = (q15) view;
            int b2 = ef9Var.b() - pa8Var.c0;
            if (pa8Var.K == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            q15Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = pa8Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = pa8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            q15Var.f(z, false);
        }
    }
}
