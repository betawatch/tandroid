// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ck5 extends bh9 {
    public final Context c;
    public final /* synthetic */ ek5 d;

    public ck5(ek5 ek5Var, Context context) {
        this.d = ek5Var;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f == 0;
    }

    @Override // gh9
    public final int b() {
        return this.d.K;
    }

    @Override // gh9
    public final int d(int i) {
        ek5 ek5Var = this.d;
        if ((i >= ek5Var.I && i < ek5Var.J) || i == ek5Var.N) {
            return 0;
        }
        if (i == ek5Var.H || i == ek5Var.L) {
            return 4;
        }
        if (i == ek5Var.y || i == ek5Var.O) {
            return 1;
        }
        return i == ek5Var.M ? 5 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2;
        ek5 ek5Var = this.d;
        boolean z = ek5Var.R;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        if (i3 == 0) {
            kdb kdbVar = (kdb) view;
            if (i == ek5Var.N) {
                kdbVar.b(false, false);
                kdbVar.d(ek5Var.r, false, false);
                kdbVar.setDeleteAction(new t35(this, (byte) 12));
                return;
            }
            i2 = ((e) ek5Var).currentAccount;
            ArrayList u0 = zz6.e0(i2).u0(ek5Var.m0());
            int i4 = i - ek5Var.I;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i4);
            kdbVar.d((TLRPC.TL_messages_stickerSet) u0.get(i4), i4 != u0.size() - 1, false);
            kdbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ek5Var.r;
            kdbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : ek5Var.l0(ek5Var.w) != null ? ek5Var.l0(ek5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != ek5Var.y) {
                if (i == ek5Var.O) {
                    ((fje) view).setText(fj6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = fj6.M0(z ? 2131752052 : 2131752037, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((fje) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new jj((Object) this, (byte) 2), indexOf, indexOf + 9, 18);
                ((fje) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                ug4.g(e, true);
                ((fje) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == ek5Var.L) {
                ((bm5) view).setText(fj6.M0(2131754427, null));
                return;
            } else {
                ((bm5) view).setText(fj6.M0(z ? 2131752053 : 2131752038, null));
                return;
            }
        }
        if (i3 == 5) {
            bk5 bk5Var = (bk5) view;
            boolean z2 = ek5Var.N > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = ek5Var.r;
            bk5Var.b = z2;
            ox3 ox3Var = bk5Var.a;
            ak5 ak5Var = bk5Var.f;
            ox3Var.removeTextChangedListener(ak5Var);
            if (tL_messages_stickerSet3 == null) {
                ox3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                ox3Var.setText(str);
                ox3Var.setSelection(str.length());
            }
            ox3Var.addTextChangedListener(ak5Var);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View kdbVar;
        Context context = this.c;
        if (i == 0) {
            kdbVar = new kdb(context, 3);
            ane.h(yle.X5, null, kdbVar);
        } else if (i == 1) {
            kdbVar = new fje(context);
        } else if (i != 5) {
            kdbVar = new bm5(context);
            ane.h(yle.X5, null, kdbVar);
        } else {
            ek5 ek5Var = this.d;
            bk5 bk5Var = new bk5(ek5Var, context);
            ek5Var.S = bk5Var;
            kdbVar = bk5Var;
        }
        kdbVar.setLayoutParams(new oh9(-1, -2));
        return new mg9(kdbVar);
    }
}
