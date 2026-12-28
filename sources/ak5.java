// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ak5 extends jf9 {
    public final Context c;
    public final /* synthetic */ ck5 d;

    public ak5(ck5 ck5Var, Context context) {
        this.d = ck5Var;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f == 0;
    }

    @Override // of9
    public final int b() {
        return this.d.K;
    }

    @Override // of9
    public final int d(int i) {
        ck5 ck5Var = this.d;
        if ((i >= ck5Var.I && i < ck5Var.J) || i == ck5Var.N) {
            return 0;
        }
        if (i == ck5Var.H || i == ck5Var.L) {
            return 4;
        }
        if (i == ck5Var.y || i == ck5Var.O) {
            return 1;
        }
        return i == ck5Var.M ? 5 : 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2;
        ck5 ck5Var = this.d;
        boolean z = ck5Var.R;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        if (i3 == 0) {
            rbb rbbVar = (rbb) view;
            if (i == ck5Var.N) {
                rbbVar.b(false, false);
                rbbVar.d(ck5Var.r, false, false);
                rbbVar.setDeleteAction(new s35(this, (byte) 12));
                return;
            }
            i2 = ((e) ck5Var).currentAccount;
            ArrayList u0 = sy6.e0(i2).u0(ck5Var.m0());
            int i4 = i - ck5Var.I;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i4);
            rbbVar.d((TLRPC.TL_messages_stickerSet) u0.get(i4), i4 != u0.size() - 1, false);
            rbbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ck5Var.r;
            rbbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : ck5Var.l0(ck5Var.w) != null ? ck5Var.l0(ck5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != ck5Var.y) {
                if (i == ck5Var.O) {
                    ((jge) view).setText(ki6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = ki6.M0(z ? 2131752052 : 2131752037, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((jge) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new jj((Object) this, (byte) 2), indexOf, indexOf + 9, 18);
                ((jge) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                ((jge) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == ck5Var.L) {
                ((zl5) view).setText(ki6.M0(2131754427, null));
                return;
            } else {
                ((zl5) view).setText(ki6.M0(z ? 2131752053 : 2131752038, null));
                return;
            }
        }
        if (i3 == 5) {
            zj5 zj5Var = (zj5) view;
            boolean z2 = ck5Var.N > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = ck5Var.r;
            zj5Var.b = z2;
            nx3 nx3Var = zj5Var.a;
            yj5 yj5Var = zj5Var.f;
            nx3Var.removeTextChangedListener(yj5Var);
            if (tL_messages_stickerSet3 == null) {
                nx3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                nx3Var.setText(str);
                nx3Var.setSelection(str.length());
            }
            nx3Var.addTextChangedListener(yj5Var);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View rbbVar;
        Context context = this.c;
        if (i == 0) {
            rbbVar = new rbb(context, 3);
            cke.h(aje.X5, null, rbbVar);
        } else if (i == 1) {
            rbbVar = new jge(context);
        } else if (i != 5) {
            rbbVar = new zl5(context);
            cke.h(aje.X5, null, rbbVar);
        } else {
            ck5 ck5Var = this.d;
            zj5 zj5Var = new zj5(ck5Var, context);
            ck5Var.S = zj5Var;
            rbbVar = zj5Var;
        }
        rbbVar.setLayoutParams(new wf9(-1, -2));
        return new ue9(rbbVar);
    }
}
