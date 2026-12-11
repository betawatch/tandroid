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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class eb8 extends xe9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ lb8 e;

    /* JADX WARN: Multi-variable type inference failed */
    public eb8(lb8 lb8Var, Context context, int i) {
        this.e = lb8Var;
        this.c = context;
        this.d = i;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // df9
    public final int b() {
        return this.e.l0;
    }

    @Override // df9
    public final int d(int i) {
        lb8 lb8Var = this.e;
        if (i == lb8Var.S || i == lb8Var.h0 || i == lb8Var.U || i == lb8Var.a0) {
            return 2;
        }
        if (i == lb8Var.R) {
            return 1;
        }
        if (i == lb8Var.T) {
            return 3;
        }
        if (i == lb8Var.V) {
            return 5;
        }
        if (i == lb8Var.W) {
            return 6;
        }
        if (i == lb8Var.i0) {
            return 10;
        }
        if (i == lb8Var.j0) {
            return 11;
        }
        if (i == lb8Var.b0) {
            return 7;
        }
        if (i >= lb8Var.c0 && i < lb8Var.d0) {
            return lb8Var.L == null ? 8 : 12;
        }
        if (i < lb8Var.e0 || i >= lb8Var.f0) {
            return (i == lb8Var.l0 - 1 || i == lb8Var.k0) ? 4 : 2;
        }
        return 9;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = zf9Var.a;
        lb8 lb8Var = this.e;
        HashMap hashMap = lb8Var.N;
        ArrayList arrayList = lb8Var.m0;
        sb8 sb8Var = lb8Var.q0;
        ArrayList arrayList2 = lb8Var.M;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), view);
                ((ob8) view).updateColors();
                break;
            case 2:
                rtb rtbVar = (rtb) view;
                rtbVar.setFixedSize(0);
                if (i != lb8Var.S) {
                    if (i != lb8Var.a0) {
                        if (i == lb8Var.h0) {
                            rtbVar.setText(jh6.M0(2131743314, null));
                            break;
                        }
                    } else {
                        rtbVar.setText("");
                        rtbVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = jh6.M0(sb8Var.a ? 2131752402 : 2131743326, null);
                    } else {
                        M0 = jh6.M0(sb8Var.a ? 2131752286 : 2131743308, null);
                    }
                    rtbVar.setText(am.G2(am.Q2(M0, -1, 0, new cb8(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((kb8) view).updateColors();
                break;
            case 6:
                btb btbVar = (btb) view;
                btbVar.updateColors();
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), btbVar);
                btbVar.updateColors();
                if (i == lb8Var.W) {
                    btbVar.k(jh6.M0(sb8Var.a ? 2131752288 : 2131743311, null), false);
                    break;
                }
                break;
            case 7:
                yk5 yk5Var = (yk5) view;
                if (i == lb8Var.b0) {
                    yk5Var.c(jh6.M0(2131743315, null), false);
                }
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), yk5Var);
                break;
            case 8:
                ya8 ya8Var = (ya8) view;
                int i4 = i - lb8Var.c0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    ya8Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = lb8Var.r;
                    ya8Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = lb8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    ya8Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                lb8Var.G = view;
                rb8 rb8Var = lb8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) sb8Var).currentAccount;
                ArrayList arrayList3 = o5b.v(i2, false).I;
                arrayList2.add(jh6.M0(2131749887, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (lb8Var.L == starGift) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(am.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        an anVar = new an(starGift.getDocument(), textPaint.getFontMetricsInt());
                        anVar.size = am.M(14.0f);
                        spannableStringBuilder.setSpan(anVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                db8 db8Var = new db8(this, b);
                ArrayList arrayList4 = rb8Var.f;
                boolean z3 = rb8Var.L == 0;
                rb8Var.L = 0;
                rb8Var.h = db8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                rb8Var.c.f();
                rb8Var.a(i6, z3);
                lb8Var.l(rb8Var);
                view.post(new ab8(lb8Var, (byte) 2));
                break;
            case 11:
                ((jb8) view).updateColors();
                break;
            case 12:
                u25 u25Var = (u25) view;
                int i7 = i - lb8Var.c0;
                if (lb8Var.K != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    u25Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = lb8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = lb8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    u25Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        int i2;
        ewb ewbVar;
        View view;
        ewb ewbVar2;
        ewb ewbVar3;
        ewb ewbVar4;
        int i3;
        ewb ewbVar5;
        lb8 lb8Var = this.e;
        sb8 sb8Var = lb8Var.q0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = lb8Var.getContext();
                i2 = ((e) sb8Var).currentAccount;
                ewbVar = ((e) sb8Var).resourceProvider;
                ob8 ob8Var = new ob8(this.d ? 1 : 0, i2, ewbVar, context);
                lb8Var.f = ob8Var;
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), ob8Var);
                ob8Var.a(lb8Var.h, false);
                ob8Var.setOnColorClick(new db8(this, b));
                view = ob8Var;
                break;
            case 2:
            default:
                view = new rtb(lb8Var.getContext(), sb8Var.getResourceProvider());
                break;
            case 3:
                kb8 kb8Var = new kb8(lb8Var, lb8Var.getContext());
                lb8Var.E = kb8Var;
                kb8Var.b(false);
                view = kb8Var;
                break;
            case 4:
                View n82Var = new n82(lb8Var.getContext(), (byte) 18);
                n82Var.setTag(-33024);
                view = n82Var;
                break;
            case 5:
                View view2 = new View(lb8Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View btbVar = new btb(lb8Var.getContext(), sb8Var.getResourceProvider());
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), btbVar);
                view = btbVar;
                break;
            case 7:
                Context context2 = lb8Var.getContext();
                ewbVar2 = ((e) sb8Var).resourceProvider;
                View yk5Var = new yk5(context2, ewbVar2);
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), yk5Var);
                view = yk5Var;
                break;
            case 8:
                Context context3 = lb8Var.getContext();
                ewbVar3 = ((e) sb8Var).resourceProvider;
                View ya8Var = new ya8(ewbVar3, context3, false);
                ya8Var.setTag(-33024);
                view = ya8Var;
                break;
            case 9:
                Context context4 = this.c;
                ewbVar4 = ((e) sb8Var).resourceProvider;
                ao4 ao4Var = new ao4(context4, ewbVar4);
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(35);
                ao4Var.setTag(-33024);
                view = ao4Var;
                break;
            case 10:
                View n82Var2 = new n82(lb8Var.getContext(), (byte) 19);
                n82Var2.setTag(-33024);
                view = n82Var2;
                break;
            case 11:
                view = new jb8(lb8Var, lb8Var.getContext());
                break;
            case 12:
                Context context5 = lb8Var.getContext();
                i3 = ((e) sb8Var).currentAccount;
                ewbVar5 = ((e) sb8Var).resourceProvider;
                View u25Var = new u25(i3, ewbVar5, context5);
                u25Var.setTag(-33024);
                view = u25Var;
                break;
        }
        return new ie9(view);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        lb8 lb8Var = this.e;
        ArrayList arrayList = lb8Var.m0;
        int i = zf9Var.f;
        View view = zf9Var.a;
        if (i == 10) {
            lb8Var.G = view;
            view.post(new ab8(lb8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            ya8 ya8Var = (ya8) view;
            int b = zf9Var.b() - lb8Var.c0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            ya8Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = lb8Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = lb8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            ya8Var.b(z, false);
            return;
        }
        if (i == 12) {
            u25 u25Var = (u25) view;
            int b2 = zf9Var.b() - lb8Var.c0;
            if (lb8Var.K == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            u25Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = lb8Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = lb8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            u25Var.f(z, false);
        }
    }
}
