// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nh5 extends sd9 {
    public final Context c;
    public final /* synthetic */ qh5 d;

    public nh5(qh5 qh5Var, Context context) {
        this.d = qh5Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 0;
    }

    @Override // yd9
    public final int b() {
        return this.d.H;
    }

    @Override // yd9
    public final int d(int i) {
        qh5 qh5Var = this.d;
        if ((i >= qh5Var.F && i < qh5Var.G) || i == qh5Var.K) {
            return 0;
        }
        if (i == qh5Var.E || i == qh5Var.I) {
            return 4;
        }
        if (i == qh5Var.y || i == qh5Var.L) {
            return 1;
        }
        return i == qh5Var.J ? 5 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2;
        qh5 qh5Var = this.d;
        boolean z = qh5Var.O;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 == 0) {
            xab xabVar = (xab) view;
            if (i == qh5Var.K) {
                xabVar.b(false, false);
                xabVar.d(qh5Var.r, false, false);
                xabVar.setDeleteAction(new ve5(this, (byte) 6));
                return;
            }
            i2 = ((e) qh5Var).currentAccount;
            ArrayList t0 = sw6.d0(i2).t0(qh5Var.e0());
            int i4 = i - qh5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            xabVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            xabVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = qh5Var.r;
            xabVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : qh5Var.d0(qh5Var.w) != null ? qh5Var.d0(qh5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != qh5Var.y) {
                if (i == qh5Var.L) {
                    ((tsb) view).setText(ag6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = ag6.M0(z ? 2131752086 : 2131752071, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((tsb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new dj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((tsb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                ef4.g(e, true);
                ((tsb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == qh5Var.I) {
                ((pj5) view).setText(ag6.M0(2131754427, null));
                return;
            } else {
                ((pj5) view).setText(ag6.M0(z ? 2131752087 : 2131752072, null));
                return;
            }
        }
        if (i3 == 5) {
            mh5 mh5Var = (mh5) view;
            boolean z2 = qh5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = qh5Var.r;
            mh5Var.b = z2;
            bw3 bw3Var = mh5Var.a;
            TextWatcher textWatcher = mh5Var.f;
            bw3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                bw3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                bw3Var.setText(str);
                bw3Var.setSelection(str.length());
            }
            bw3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View xabVar;
        Context context = this.c;
        if (i == 0) {
            xabVar = new xab(context, 3);
            jwb.h(lvb.d6, null, xabVar);
        } else if (i == 1) {
            xabVar = new tsb(context);
        } else if (i != 5) {
            xabVar = new pj5(context);
            jwb.h(lvb.d6, null, xabVar);
        } else {
            qh5 qh5Var = this.d;
            mh5 mh5Var = new mh5(qh5Var, context);
            qh5Var.P = mh5Var;
            xabVar = mh5Var;
        }
        xabVar.setLayoutParams(new ge9(-1, -2));
        return new dd9(xabVar);
    }
}
