// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class np5 extends no9 {
    public final Context c;
    public final /* synthetic */ pp5 d;

    public np5(pp5 pp5Var, Context context) {
        this.d = pp5Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 0;
    }

    @Override // to9
    public final int b() {
        return this.d.K;
    }

    @Override // to9
    public final int d(int i) {
        pp5 pp5Var = this.d;
        if ((i >= pp5Var.I && i < pp5Var.J) || i == pp5Var.N) {
            return 0;
        }
        if (i == pp5Var.H || i == pp5Var.L) {
            return 4;
        }
        if (i == pp5Var.y || i == pp5Var.O) {
            return 1;
        }
        return i == pp5Var.M ? 5 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2;
        pp5 pp5Var = this.d;
        boolean z = pp5Var.R;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 == 0) {
            zmb zmbVar = (zmb) view;
            if (i == pp5Var.N) {
                zmbVar.b(false, false);
                zmbVar.d(pp5Var.r, false, false);
                zmbVar.setDeleteAction(new t75(this, (byte) 12));
                return;
            }
            i2 = ((e) pp5Var).currentAccount;
            ArrayList u0 = q57.e0(i2).u0(pp5Var.m0());
            int i4 = i - pp5Var.I;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i4);
            zmbVar.d((TLRPC.TL_messages_stickerSet) u0.get(i4), i4 != u0.size() - 1, false);
            zmbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = pp5Var.r;
            zmbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : pp5Var.l0(pp5Var.w) != null ? pp5Var.l0(pp5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != pp5Var.y) {
                if (i == pp5Var.O) {
                    ((xod) view).setText(qo6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = qo6.M0(z ? 2131752052 : 2131752037, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((xod) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new pk(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((xod) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                mk4.g(e, true);
                ((xod) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == pp5Var.L) {
                ((or5) view).setText(qo6.M0(2131754427, null));
                return;
            } else {
                ((or5) view).setText(qo6.M0(z ? 2131752053 : 2131752038, null));
                return;
            }
        }
        if (i3 == 5) {
            mp5 mp5Var = (mp5) view;
            boolean z2 = pp5Var.N > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = pp5Var.r;
            mp5Var.b = z2;
            o04 o04Var = mp5Var.a;
            TextWatcher textWatcher = mp5Var.f;
            o04Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                o04Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                o04Var.setText(str);
                o04Var.setSelection(str.length());
            }
            o04Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View zmbVar;
        Context context = this.c;
        if (i == 0) {
            zmbVar = new zmb(context, 3);
            qsd.h(ord.X5, null, zmbVar);
        } else if (i == 1) {
            zmbVar = new xod(context);
        } else if (i != 5) {
            zmbVar = new or5(context);
            qsd.h(ord.X5, null, zmbVar);
        } else {
            pp5 pp5Var = this.d;
            mp5 mp5Var = new mp5(pp5Var, context);
            pp5Var.S = mp5Var;
            zmbVar = mp5Var;
        }
        zmbVar.setLayoutParams(new bp9(-1, -2));
        return new yn9(zmbVar);
    }
}
