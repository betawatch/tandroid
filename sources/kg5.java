// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kg5 extends tb9 {
    public final Context c;
    public final /* synthetic */ mg5 d;

    public kg5(mg5 mg5Var, Context context) {
        this.d = mg5Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 0;
    }

    @Override // cc9
    public final int b() {
        return this.d.H;
    }

    @Override // cc9
    public final int d(int i) {
        mg5 mg5Var = this.d;
        if ((i >= mg5Var.F && i < mg5Var.G) || i == mg5Var.K) {
            return 0;
        }
        if (i == mg5Var.E || i == mg5Var.I) {
            return 4;
        }
        if (i == mg5Var.y || i == mg5Var.L) {
            return 1;
        }
        return i == mg5Var.J ? 5 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2;
        mg5 mg5Var = this.d;
        boolean z = mg5Var.O;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 == 0) {
            r8b r8bVar = (r8b) view;
            if (i == mg5Var.K) {
                r8bVar.b(false, false);
                r8bVar.d(mg5Var.r, false, false);
                r8bVar.setDeleteAction(new sd5(this, (byte) 6));
                return;
            }
            i2 = ((e) mg5Var).currentAccount;
            ArrayList t0 = nv6.d0(i2).t0(mg5Var.e0());
            int i4 = i - mg5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            r8bVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            r8bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mg5Var.r;
            r8bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : mg5Var.d0(mg5Var.w) != null ? mg5Var.d0(mg5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != mg5Var.y) {
                if (i == mg5Var.L) {
                    ((nqb) view).setText(ue6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = ue6.M0(z ? 2131752086 : 2131752071, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((nqb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new ui(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((nqb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                zd4.g(e, true);
                ((nqb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == mg5Var.I) {
                ((li5) view).setText(ue6.M0(2131754427, null));
                return;
            } else {
                ((li5) view).setText(ue6.M0(z ? 2131752087 : 2131752072, null));
                return;
            }
        }
        if (i3 == 5) {
            jg5 jg5Var = (jg5) view;
            boolean z2 = mg5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = mg5Var.r;
            jg5Var.b = z2;
            fv3 fv3Var = jg5Var.a;
            TextWatcher textWatcher = jg5Var.f;
            fv3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                fv3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                fv3Var.setText(str);
                fv3Var.setSelection(str.length());
            }
            fv3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View r8bVar;
        Context context = this.c;
        if (i == 0) {
            r8bVar = new r8b(context, 3);
            cub.h(etb.d6, null, r8bVar);
        } else if (i == 1) {
            r8bVar = new nqb(context);
        } else if (i != 5) {
            r8bVar = new li5(context);
            cub.h(etb.d6, null, r8bVar);
        } else {
            mg5 mg5Var = this.d;
            jg5 jg5Var = new jg5(mg5Var, context);
            mg5Var.P = jg5Var;
            r8bVar = jg5Var;
        }
        r8bVar.setLayoutParams(new lc9(-1, -2));
        return new eb9(r8bVar);
    }
}
