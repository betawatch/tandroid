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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ae8 extends ai9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ he8 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ae8(he8 he8Var, Context context, int i) {
        this.e = he8Var;
        this.c = context;
        this.d = i;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // gi9
    public final int b() {
        return this.e.l0;
    }

    @Override // gi9
    public final int d(int i) {
        he8 he8Var = this.e;
        if (i == he8Var.S || i == he8Var.h0 || i == he8Var.U || i == he8Var.a0) {
            return 2;
        }
        if (i == he8Var.R) {
            return 1;
        }
        if (i == he8Var.T) {
            return 3;
        }
        if (i == he8Var.V) {
            return 5;
        }
        if (i == he8Var.W) {
            return 6;
        }
        if (i == he8Var.i0) {
            return 10;
        }
        if (i == he8Var.j0) {
            return 11;
        }
        if (i == he8Var.b0) {
            return 7;
        }
        if (i >= he8Var.c0 && i < he8Var.d0) {
            return he8Var.L == null ? 8 : 12;
        }
        if (i < he8Var.e0 || i >= he8Var.f0) {
            return (i == he8Var.l0 - 1 || i == he8Var.k0) ? 4 : 2;
        }
        return 9;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = cj9Var.a;
        he8 he8Var = this.e;
        HashMap hashMap = he8Var.N;
        ArrayList arrayList = he8Var.m0;
        oe8 oe8Var = he8Var.q0;
        ArrayList arrayList2 = he8Var.M;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                r1c.h(p0c.X5, oe8Var.getResourceProvider(), view);
                ((ke8) view).updateColors();
                break;
            case 2:
                wxb wxbVar = (wxb) view;
                wxbVar.setFixedSize(0);
                if (i != he8Var.S) {
                    if (i != he8Var.a0) {
                        if (i == he8Var.h0) {
                            wxbVar.setText(wi6.M0(2131743217, null));
                            break;
                        }
                    } else {
                        wxbVar.setText("");
                        wxbVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = wi6.M0(oe8Var.a ? 2131752399 : 2131743229, null);
                    } else {
                        M0 = wi6.M0(oe8Var.a ? 2131752283 : 2131743211, null);
                    }
                    wxbVar.setText(bm.H2(bm.R2(M0, -1, 0, new n68(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((ge8) view).updateColors();
                break;
            case 6:
                gxb gxbVar = (gxb) view;
                gxbVar.updateColors();
                r1c.h(p0c.X5, oe8Var.getResourceProvider(), gxbVar);
                gxbVar.updateColors();
                if (i == he8Var.W) {
                    gxbVar.k(wi6.M0(oe8Var.a ? 2131752285 : 2131743214, null), false);
                    break;
                }
                break;
            case 7:
                jm5 jm5Var = (jm5) view;
                if (i == he8Var.b0) {
                    jm5Var.c(wi6.M0(2131743218, null), false);
                }
                r1c.h(p0c.X5, oe8Var.getResourceProvider(), jm5Var);
                break;
            case 8:
                vd8 vd8Var = (vd8) view;
                int i4 = i - he8Var.c0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    vd8Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = he8Var.r;
                    vd8Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = he8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    vd8Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                he8Var.G = view;
                ne8 ne8Var = he8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) oe8Var).currentAccount;
                ArrayList arrayList3 = a9b.v(i2, false).I;
                arrayList2.add(wi6.M0(2131749846, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (he8Var.L == starGift) {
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
                zd8 zd8Var = new zd8(this, b);
                ArrayList arrayList4 = ne8Var.f;
                boolean z3 = ne8Var.L == 0;
                ne8Var.L = 0;
                ne8Var.h = zd8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                ne8Var.c.f();
                ne8Var.a(i6, z3);
                he8Var.l(ne8Var);
                view.post(new xd8(he8Var, (byte) 2));
                break;
            case 11:
                ((fe8) view).updateColors();
                break;
            case 12:
                u35 u35Var = (u35) view;
                int i7 = i - he8Var.c0;
                if (he8Var.K != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    u35Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = he8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = he8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    u35Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        int i2;
        k0c k0cVar;
        View view;
        k0c k0cVar2;
        k0c k0cVar3;
        k0c k0cVar4;
        int i3;
        k0c k0cVar5;
        he8 he8Var = this.e;
        oe8 oe8Var = he8Var.q0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = he8Var.getContext();
                i2 = ((e) oe8Var).currentAccount;
                k0cVar = ((e) oe8Var).resourceProvider;
                ke8 ke8Var = new ke8(this.d ? 1 : 0, i2, k0cVar, context);
                he8Var.f = ke8Var;
                r1c.h(p0c.X5, oe8Var.getResourceProvider(), ke8Var);
                ke8Var.a(he8Var.h, false);
                ke8Var.setOnColorClick(new zd8(this, b));
                view = ke8Var;
                break;
            case 2:
            default:
                view = new wxb(he8Var.getContext(), oe8Var.getResourceProvider());
                break;
            case 3:
                ge8 ge8Var = new ge8(he8Var, he8Var.getContext());
                he8Var.E = ge8Var;
                ge8Var.b(false);
                view = ge8Var;
                break;
            case 4:
                View i82Var = new i82(he8Var.getContext(), (byte) 18);
                i82Var.setTag(-33024);
                view = i82Var;
                break;
            case 5:
                View view2 = new View(he8Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View gxbVar = new gxb(he8Var.getContext(), oe8Var.getResourceProvider());
                r1c.h(p0c.X5, oe8Var.getResourceProvider(), gxbVar);
                view = gxbVar;
                break;
            case 7:
                Context context2 = he8Var.getContext();
                k0cVar2 = ((e) oe8Var).resourceProvider;
                View jm5Var = new jm5(context2, k0cVar2);
                r1c.h(p0c.X5, oe8Var.getResourceProvider(), jm5Var);
                view = jm5Var;
                break;
            case 8:
                Context context3 = he8Var.getContext();
                k0cVar3 = ((e) oe8Var).resourceProvider;
                View vd8Var = new vd8(k0cVar3, context3, false);
                vd8Var.setTag(-33024);
                view = vd8Var;
                break;
            case 9:
                Context context4 = this.c;
                k0cVar4 = ((e) oe8Var).resourceProvider;
                po4 po4Var = new po4(context4, k0cVar4);
                po4Var.setIsSingleCell(true);
                po4Var.setViewType(35);
                po4Var.setTag(-33024);
                view = po4Var;
                break;
            case 10:
                View i82Var2 = new i82(he8Var.getContext(), (byte) 19);
                i82Var2.setTag(-33024);
                view = i82Var2;
                break;
            case 11:
                view = new fe8(he8Var, he8Var.getContext());
                break;
            case 12:
                Context context5 = he8Var.getContext();
                i3 = ((e) oe8Var).currentAccount;
                k0cVar5 = ((e) oe8Var).resourceProvider;
                View u35Var = new u35(i3, k0cVar5, context5);
                u35Var.setTag(-33024);
                view = u35Var;
                break;
        }
        return new lh9(view);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        he8 he8Var = this.e;
        ArrayList arrayList = he8Var.m0;
        int i = cj9Var.f;
        View view = cj9Var.a;
        if (i == 10) {
            he8Var.G = view;
            view.post(new xd8(he8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            vd8 vd8Var = (vd8) view;
            int b = cj9Var.b() - he8Var.c0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            vd8Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = he8Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = he8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            vd8Var.b(z, false);
            return;
        }
        if (i == 12) {
            u35 u35Var = (u35) view;
            int b2 = cj9Var.b() - he8Var.c0;
            if (he8Var.K == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            u35Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = he8Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = he8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            u35Var.f(z, false);
        }
    }
}
