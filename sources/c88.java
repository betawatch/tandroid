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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c88 extends sb9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ j88 e;

    /* JADX WARN: Multi-variable type inference failed */
    public c88(j88 j88Var, Context context, int i) {
        this.e = j88Var;
        this.c = context;
        this.d = i;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // bc9
    public final int b() {
        return this.e.l0;
    }

    @Override // bc9
    public final int d(int i) {
        j88 j88Var = this.e;
        if (i == j88Var.S || i == j88Var.h0 || i == j88Var.U || i == j88Var.a0) {
            return 2;
        }
        if (i == j88Var.R) {
            return 1;
        }
        if (i == j88Var.T) {
            return 3;
        }
        if (i == j88Var.V) {
            return 5;
        }
        if (i == j88Var.W) {
            return 6;
        }
        if (i == j88Var.i0) {
            return 10;
        }
        if (i == j88Var.j0) {
            return 11;
        }
        if (i == j88Var.b0) {
            return 7;
        }
        if (i >= j88Var.c0 && i < j88Var.d0) {
            return j88Var.L == null ? 8 : 12;
        }
        if (i < j88Var.e0 || i >= j88Var.f0) {
            return (i == j88Var.l0 - 1 || i == j88Var.k0) ? 4 : 2;
        }
        return 9;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = yc9Var.a;
        j88 j88Var = this.e;
        HashMap hashMap = j88Var.N;
        ArrayList arrayList = j88Var.m0;
        q88 q88Var = j88Var.q0;
        ArrayList arrayList2 = j88Var.M;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                aub.h(ctb.d6, q88Var.getResourceProvider(), view);
                ((m88) view).updateColors();
                break;
            case 2:
                lqb lqbVar = (lqb) view;
                lqbVar.setFixedSize(0);
                if (i != j88Var.S) {
                    if (i != j88Var.a0) {
                        if (i == j88Var.h0) {
                            lqbVar.setText(ve6.M0(2131743387, null));
                            break;
                        }
                    } else {
                        lqbVar.setText("");
                        lqbVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = ve6.M0(q88Var.a ? 2131752400 : 2131743399, null);
                    } else {
                        M0 = ve6.M0(q88Var.a ? 2131752284 : 2131743381, null);
                    }
                    lqbVar.setText(gl.E2(gl.O2(M0, -1, 0, new a88(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((i88) view).updateColors();
                break;
            case 6:
                vpb vpbVar = (vpb) view;
                vpbVar.updateColors();
                aub.h(ctb.d6, q88Var.getResourceProvider(), vpbVar);
                vpbVar.updateColors();
                if (i == j88Var.W) {
                    vpbVar.k(ve6.M0(q88Var.a ? 2131752286 : 2131743384, null), false);
                    break;
                }
                break;
            case 7:
                mi5 mi5Var = (mi5) view;
                if (i == j88Var.b0) {
                    mi5Var.c(ve6.M0(2131743388, null), false);
                }
                aub.h(ctb.d6, q88Var.getResourceProvider(), mi5Var);
                break;
            case 8:
                w78 w78Var = (w78) view;
                int i4 = i - j88Var.c0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    w78Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = j88Var.r;
                    w78Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = j88Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    w78Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                j88Var.G = view;
                p88 p88Var = j88Var.F;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) q88Var).currentAccount;
                ArrayList arrayList3 = i2b.v(i2, false).I;
                arrayList2.add(ve6.M0(2131749884, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (j88Var.L == starGift) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(gl.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        gm gmVar = new gm(starGift.getDocument(), textPaint.getFontMetricsInt());
                        gmVar.size = gl.M(14.0f);
                        spannableStringBuilder.setSpan(gmVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                b88 b88Var = new b88(this, b);
                ArrayList arrayList4 = p88Var.f;
                boolean z3 = p88Var.L == 0;
                p88Var.L = 0;
                p88Var.h = b88Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                p88Var.c.f();
                p88Var.a(i6, z3);
                j88Var.l(p88Var);
                view.post(new y78(j88Var, (byte) 2));
                break;
            case 11:
                ((h88) view).updateColors();
                break;
            case 12:
                h05 h05Var = (h05) view;
                int i7 = i - j88Var.c0;
                if (j88Var.K != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    h05Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = j88Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = j88Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    h05Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        int i2;
        ysb ysbVar;
        View view;
        ysb ysbVar2;
        ysb ysbVar3;
        ysb ysbVar4;
        int i3;
        ysb ysbVar5;
        j88 j88Var = this.e;
        q88 q88Var = j88Var.q0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = j88Var.getContext();
                i2 = ((e) q88Var).currentAccount;
                ysbVar = ((e) q88Var).resourceProvider;
                m88 m88Var = new m88(this.d ? 1 : 0, i2, ysbVar, context);
                j88Var.f = m88Var;
                aub.h(ctb.d6, q88Var.getResourceProvider(), m88Var);
                m88Var.a(j88Var.h, false);
                m88Var.setOnColorClick(new b88(this, b));
                view = m88Var;
                break;
            case 2:
            default:
                view = new lqb(j88Var.getContext(), q88Var.getResourceProvider());
                break;
            case 3:
                i88 i88Var = new i88(j88Var, j88Var.getContext());
                j88Var.E = i88Var;
                i88Var.b(false);
                view = i88Var;
                break;
            case 4:
                View u72Var = new u72(j88Var.getContext(), (byte) 18);
                u72Var.setTag(-33024);
                view = u72Var;
                break;
            case 5:
                View view2 = new View(j88Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View vpbVar = new vpb(j88Var.getContext(), q88Var.getResourceProvider());
                aub.h(ctb.d6, q88Var.getResourceProvider(), vpbVar);
                view = vpbVar;
                break;
            case 7:
                Context context2 = j88Var.getContext();
                ysbVar2 = ((e) q88Var).resourceProvider;
                View mi5Var = new mi5(context2, ysbVar2);
                aub.h(ctb.d6, q88Var.getResourceProvider(), mi5Var);
                view = mi5Var;
                break;
            case 8:
                Context context3 = j88Var.getContext();
                ysbVar3 = ((e) q88Var).resourceProvider;
                View w78Var = new w78(ysbVar3, context3, false);
                w78Var.setTag(-33024);
                view = w78Var;
                break;
            case 9:
                Context context4 = this.c;
                ysbVar4 = ((e) q88Var).resourceProvider;
                sm4 sm4Var = new sm4(context4, ysbVar4);
                sm4Var.setIsSingleCell(true);
                sm4Var.setViewType(35);
                sm4Var.setTag(-33024);
                view = sm4Var;
                break;
            case 10:
                View u72Var2 = new u72(j88Var.getContext(), (byte) 19);
                u72Var2.setTag(-33024);
                view = u72Var2;
                break;
            case 11:
                view = new h88(j88Var, j88Var.getContext());
                break;
            case 12:
                Context context5 = j88Var.getContext();
                i3 = ((e) q88Var).currentAccount;
                ysbVar5 = ((e) q88Var).resourceProvider;
                View h05Var = new h05(i3, ysbVar5, context5);
                h05Var.setTag(-33024);
                view = h05Var;
                break;
        }
        return new db9(view);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        j88 j88Var = this.e;
        ArrayList arrayList = j88Var.m0;
        int i = yc9Var.f;
        View view = yc9Var.a;
        if (i == 10) {
            j88Var.G = view;
            view.post(new y78(j88Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            w78 w78Var = (w78) view;
            int b = yc9Var.b() - j88Var.c0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            w78Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = j88Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = j88Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            w78Var.b(z, false);
            return;
        }
        if (i == 12) {
            h05 h05Var = (h05) view;
            int b2 = yc9Var.b() - j88Var.c0;
            if (j88Var.K == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            h05Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = j88Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = j88Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            h05Var.f(z, false);
        }
    }
}
