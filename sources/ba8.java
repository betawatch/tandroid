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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ba8 extends sd9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ia8 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ba8(ia8 ia8Var, Context context, int i) {
        this.e = ia8Var;
        this.c = context;
        this.d = i;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // yd9
    public final int b() {
        return this.e.l0;
    }

    @Override // yd9
    public final int d(int i) {
        ia8 ia8Var = this.e;
        if (i == ia8Var.S || i == ia8Var.h0 || i == ia8Var.U || i == ia8Var.a0) {
            return 2;
        }
        if (i == ia8Var.R) {
            return 1;
        }
        if (i == ia8Var.T) {
            return 3;
        }
        if (i == ia8Var.V) {
            return 5;
        }
        if (i == ia8Var.W) {
            return 6;
        }
        if (i == ia8Var.i0) {
            return 10;
        }
        if (i == ia8Var.j0) {
            return 11;
        }
        if (i == ia8Var.b0) {
            return 7;
        }
        if (i >= ia8Var.c0 && i < ia8Var.d0) {
            return ia8Var.L == null ? 8 : 12;
        }
        if (i < ia8Var.e0 || i >= ia8Var.f0) {
            return (i == ia8Var.l0 - 1 || i == ia8Var.k0) ? 4 : 2;
        }
        return 9;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = ue9Var.a;
        ia8 ia8Var = this.e;
        HashMap hashMap = ia8Var.N;
        ArrayList arrayList = ia8Var.m0;
        pa8 pa8Var = ia8Var.q0;
        ArrayList arrayList2 = ia8Var.M;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), view);
                ((la8) view).updateColors();
                break;
            case 2:
                tsb tsbVar = (tsb) view;
                tsbVar.setFixedSize(0);
                if (i != ia8Var.S) {
                    if (i != ia8Var.a0) {
                        if (i == ia8Var.h0) {
                            tsbVar.setText(ag6.M0(2131743336, null));
                            break;
                        }
                    } else {
                        tsbVar.setText("");
                        tsbVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = ag6.M0(pa8Var.a ? 2131752400 : 2131743348, null);
                    } else {
                        M0 = ag6.M0(pa8Var.a ? 2131752284 : 2131743330, null);
                    }
                    tsbVar.setText(pl.F2(pl.P2(M0, -1, 0, new z98(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((ha8) view).updateColors();
                break;
            case 6:
                dsb dsbVar = (dsb) view;
                dsbVar.updateColors();
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), dsbVar);
                dsbVar.updateColors();
                if (i == ia8Var.W) {
                    dsbVar.k(ag6.M0(pa8Var.a ? 2131752286 : 2131743333, null), false);
                    break;
                }
                break;
            case 7:
                pj5 pj5Var = (pj5) view;
                if (i == ia8Var.b0) {
                    pj5Var.c(ag6.M0(2131743337, null), false);
                }
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), pj5Var);
                break;
            case 8:
                v98 v98Var = (v98) view;
                int i4 = i - ia8Var.c0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    v98Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = ia8Var.r;
                    v98Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = ia8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    v98Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                ia8Var.G = view;
                oa8 oa8Var = ia8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) pa8Var).currentAccount;
                ArrayList arrayList3 = o4b.v(i2, false).I;
                arrayList2.add(ag6.M0(2131749884, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (ia8Var.L == starGift) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(pl.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        pm pmVar = new pm(starGift.getDocument(), textPaint.getFontMetricsInt());
                        pmVar.size = pl.M(14.0f);
                        spannableStringBuilder.setSpan(pmVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                aa8 aa8Var = new aa8(this, b);
                ArrayList arrayList4 = oa8Var.f;
                boolean z3 = oa8Var.L == 0;
                oa8Var.L = 0;
                oa8Var.h = aa8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                oa8Var.c.f();
                oa8Var.a(i6, z3);
                ia8Var.l(oa8Var);
                view.post(new x98(ia8Var, (byte) 2));
                break;
            case 11:
                ((ga8) view).updateColors();
                break;
            case 12:
                k15 k15Var = (k15) view;
                int i7 = i - ia8Var.c0;
                if (ia8Var.K != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    k15Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = ia8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = ia8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    k15Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        int i2;
        hvb hvbVar;
        View view;
        hvb hvbVar2;
        hvb hvbVar3;
        hvb hvbVar4;
        int i3;
        hvb hvbVar5;
        ia8 ia8Var = this.e;
        pa8 pa8Var = ia8Var.q0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = ia8Var.getContext();
                i2 = ((e) pa8Var).currentAccount;
                hvbVar = ((e) pa8Var).resourceProvider;
                la8 la8Var = new la8(this.d ? 1 : 0, i2, hvbVar, context);
                ia8Var.f = la8Var;
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), la8Var);
                la8Var.a(ia8Var.h, false);
                la8Var.setOnColorClick(new aa8(this, b));
                view = la8Var;
                break;
            case 2:
            default:
                view = new tsb(ia8Var.getContext(), pa8Var.getResourceProvider());
                break;
            case 3:
                ha8 ha8Var = new ha8(ia8Var, ia8Var.getContext());
                ia8Var.E = ha8Var;
                ha8Var.b(false);
                view = ha8Var;
                break;
            case 4:
                View h82Var = new h82(ia8Var.getContext(), (byte) 18);
                h82Var.setTag(-33024);
                view = h82Var;
                break;
            case 5:
                View view2 = new View(ia8Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View dsbVar = new dsb(ia8Var.getContext(), pa8Var.getResourceProvider());
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), dsbVar);
                view = dsbVar;
                break;
            case 7:
                Context context2 = ia8Var.getContext();
                hvbVar2 = ((e) pa8Var).resourceProvider;
                View pj5Var = new pj5(context2, hvbVar2);
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), pj5Var);
                view = pj5Var;
                break;
            case 8:
                Context context3 = ia8Var.getContext();
                hvbVar3 = ((e) pa8Var).resourceProvider;
                View v98Var = new v98(hvbVar3, context3, false);
                v98Var.setTag(-33024);
                view = v98Var;
                break;
            case 9:
                Context context4 = this.c;
                hvbVar4 = ((e) pa8Var).resourceProvider;
                vn4 vn4Var = new vn4(context4, hvbVar4);
                vn4Var.setIsSingleCell(true);
                vn4Var.setViewType(35);
                vn4Var.setTag(-33024);
                view = vn4Var;
                break;
            case 10:
                View h82Var2 = new h82(ia8Var.getContext(), (byte) 19);
                h82Var2.setTag(-33024);
                view = h82Var2;
                break;
            case 11:
                view = new ga8(ia8Var, ia8Var.getContext());
                break;
            case 12:
                Context context5 = ia8Var.getContext();
                i3 = ((e) pa8Var).currentAccount;
                hvbVar5 = ((e) pa8Var).resourceProvider;
                View k15Var = new k15(i3, hvbVar5, context5);
                k15Var.setTag(-33024);
                view = k15Var;
                break;
        }
        return new dd9(view);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        ia8 ia8Var = this.e;
        ArrayList arrayList = ia8Var.m0;
        int i = ue9Var.f;
        View view = ue9Var.a;
        if (i == 10) {
            ia8Var.G = view;
            view.post(new x98(ia8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            v98 v98Var = (v98) view;
            int b = ue9Var.b() - ia8Var.c0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            v98Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = ia8Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = ia8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            v98Var.b(z, false);
            return;
        }
        if (i == 12) {
            k15 k15Var = (k15) view;
            int b2 = ue9Var.b() - ia8Var.c0;
            if (ia8Var.K == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            k15Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = ia8Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = ia8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            k15Var.f(z, false);
        }
    }
}
