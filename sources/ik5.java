// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ik5 extends ai9 {
    public final Context c;
    public final /* synthetic */ kk5 d;

    public ik5(kk5 kk5Var, Context context) {
        this.d = kk5Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 0;
    }

    @Override // gi9
    public final int b() {
        return this.d.H;
    }

    @Override // gi9
    public final int d(int i) {
        kk5 kk5Var = this.d;
        if ((i >= kk5Var.F && i < kk5Var.G) || i == kk5Var.K) {
            return 0;
        }
        if (i == kk5Var.E || i == kk5Var.I) {
            return 4;
        }
        if (i == kk5Var.y || i == kk5Var.L) {
            return 1;
        }
        return i == kk5Var.J ? 5 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        kk5 kk5Var = this.d;
        boolean z = kk5Var.O;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        if (i3 == 0) {
            lfb lfbVar = (lfb) view;
            if (i == kk5Var.K) {
                lfbVar.b(false, false);
                lfbVar.d(kk5Var.r, false, false);
                lfbVar.setDeleteAction(new uf5(this, (byte) 10));
                return;
            }
            i2 = ((e) kk5Var).currentAccount;
            ArrayList u0 = uz6.e0(i2).u0(kk5Var.e0());
            int i4 = i - kk5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i4);
            lfbVar.d((TLRPC.TL_messages_stickerSet) u0.get(i4), i4 != u0.size() - 1, false);
            lfbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = kk5Var.r;
            lfbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : kk5Var.d0(kk5Var.w) != null ? kk5Var.d0(kk5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != kk5Var.y) {
                if (i == kk5Var.L) {
                    ((wxb) view).setText(wi6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = wi6.M0(z ? 2131752085 : 2131752070, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((wxb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new pj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((wxb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                zf4.g(e, true);
                ((wxb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == kk5Var.I) {
                ((jm5) view).setText(wi6.M0(2131754427, null));
                return;
            } else {
                ((jm5) view).setText(wi6.M0(z ? 2131752086 : 2131752071, null));
                return;
            }
        }
        if (i3 == 5) {
            hk5 hk5Var = (hk5) view;
            boolean z2 = kk5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = kk5Var.r;
            hk5Var.b = z2;
            zw3 zw3Var = hk5Var.a;
            TextWatcher textWatcher = hk5Var.f;
            zw3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                zw3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                zw3Var.setText(str);
                zw3Var.setSelection(str.length());
            }
            zw3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View lfbVar;
        Context context = this.c;
        if (i == 0) {
            lfbVar = new lfb(context, 3);
            r1c.h(p0c.X5, null, lfbVar);
        } else if (i == 1) {
            lfbVar = new wxb(context);
        } else if (i != 5) {
            lfbVar = new jm5(context);
            r1c.h(p0c.X5, null, lfbVar);
        } else {
            kk5 kk5Var = this.d;
            hk5 hk5Var = new hk5(kk5Var, context);
            kk5Var.P = hk5Var;
            lfbVar = hk5Var;
        }
        lfbVar.setLayoutParams(new oi9(-1, -2));
        return new lh9(lfbVar);
    }
}
