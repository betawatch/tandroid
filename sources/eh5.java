// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class eh5 extends kc9 {
    public final Context c;
    public final /* synthetic */ gh5 d;

    public eh5(gh5 gh5Var, Context context) {
        this.d = gh5Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 0;
    }

    @Override // rc9
    public final int b() {
        return this.d.H;
    }

    @Override // rc9
    public final int d(int i) {
        gh5 gh5Var = this.d;
        if ((i >= gh5Var.F && i < gh5Var.G) || i == gh5Var.K) {
            return 0;
        }
        if (i == gh5Var.E || i == gh5Var.I) {
            return 4;
        }
        if (i == gh5Var.y || i == gh5Var.L) {
            return 1;
        }
        return i == gh5Var.J ? 5 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2;
        gh5 gh5Var = this.d;
        boolean z = gh5Var.O;
        int i3 = od9Var.f;
        View view = od9Var.a;
        if (i3 == 0) {
            j9b j9bVar = (j9b) view;
            if (i == gh5Var.K) {
                j9bVar.b(false, false);
                j9bVar.d(gh5Var.r, false, false);
                j9bVar.setDeleteAction(new me5(this, (byte) 6));
                return;
            }
            i2 = ((e) gh5Var).currentAccount;
            ArrayList t0 = gw6.d0(i2).t0(gh5Var.e0());
            int i4 = i - gh5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            j9bVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            j9bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = gh5Var.r;
            j9bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : gh5Var.d0(gh5Var.w) != null ? gh5Var.d0(gh5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != gh5Var.y) {
                if (i == gh5Var.L) {
                    ((frb) view).setText(of6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = of6.M0(z ? 2131752086 : 2131752071, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((frb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new cj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((frb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                ue4.g(e, true);
                ((frb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == gh5Var.I) {
                ((fj5) view).setText(of6.M0(2131754427, null));
                return;
            } else {
                ((fj5) view).setText(of6.M0(z ? 2131752087 : 2131752072, null));
                return;
            }
        }
        if (i3 == 5) {
            dh5 dh5Var = (dh5) view;
            boolean z2 = gh5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = gh5Var.r;
            dh5Var.b = z2;
            zv3 zv3Var = dh5Var.a;
            TextWatcher textWatcher = dh5Var.f;
            zv3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                zv3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                zv3Var.setText(str);
                zv3Var.setSelection(str.length());
            }
            zv3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View j9bVar;
        Context context = this.c;
        if (i == 0) {
            j9bVar = new j9b(context, 3);
            uub.h(wtb.d6, null, j9bVar);
        } else if (i == 1) {
            j9bVar = new frb(context);
        } else if (i != 5) {
            j9bVar = new fj5(context);
            uub.h(wtb.d6, null, j9bVar);
        } else {
            gh5 gh5Var = this.d;
            dh5 dh5Var = new dh5(gh5Var, context);
            gh5Var.P = dh5Var;
            j9bVar = dh5Var;
        }
        j9bVar.setLayoutParams(new ad9(-1, -2));
        return new vb9(j9bVar);
    }
}
