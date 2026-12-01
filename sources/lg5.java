// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lg5 extends sb9 {
    public final Context c;
    public final /* synthetic */ ng5 d;

    public lg5(ng5 ng5Var, Context context) {
        this.d = ng5Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 0;
    }

    @Override // bc9
    public final int b() {
        return this.d.H;
    }

    @Override // bc9
    public final int d(int i) {
        ng5 ng5Var = this.d;
        if ((i >= ng5Var.F && i < ng5Var.G) || i == ng5Var.K) {
            return 0;
        }
        if (i == ng5Var.E || i == ng5Var.I) {
            return 4;
        }
        if (i == ng5Var.y || i == ng5Var.L) {
            return 1;
        }
        return i == ng5Var.J ? 5 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2;
        ng5 ng5Var = this.d;
        boolean z = ng5Var.O;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        if (i3 == 0) {
            q8b q8bVar = (q8b) view;
            if (i == ng5Var.K) {
                q8bVar.b(false, false);
                q8bVar.d(ng5Var.r, false, false);
                q8bVar.setDeleteAction(new td5(this, (byte) 6));
                return;
            }
            i2 = ((e) ng5Var).currentAccount;
            ArrayList t0 = ov6.d0(i2).t0(ng5Var.d0());
            int i4 = i - ng5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            q8bVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            q8bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ng5Var.r;
            q8bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : ng5Var.c0(ng5Var.w) != null ? ng5Var.c0(ng5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != ng5Var.y) {
                if (i == ng5Var.L) {
                    ((lqb) view).setText(ve6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = ve6.M0(z ? 2131752086 : 2131752071, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((lqb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new ui(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((lqb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                ae4.g(e, true);
                ((lqb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == ng5Var.I) {
                ((mi5) view).setText(ve6.M0(2131754427, null));
                return;
            } else {
                ((mi5) view).setText(ve6.M0(z ? 2131752087 : 2131752072, null));
                return;
            }
        }
        if (i3 == 5) {
            kg5 kg5Var = (kg5) view;
            boolean z2 = ng5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = ng5Var.r;
            kg5Var.b = z2;
            gv3 gv3Var = kg5Var.a;
            TextWatcher textWatcher = kg5Var.f;
            gv3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                gv3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                gv3Var.setText(str);
                gv3Var.setSelection(str.length());
            }
            gv3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View q8bVar;
        Context context = this.c;
        if (i == 0) {
            q8bVar = new q8b(context, 3);
            aub.h(ctb.d6, null, q8bVar);
        } else if (i == 1) {
            q8bVar = new lqb(context);
        } else if (i != 5) {
            q8bVar = new mi5(context);
            aub.h(ctb.d6, null, q8bVar);
        } else {
            ng5 ng5Var = this.d;
            kg5 kg5Var = new kg5(ng5Var, context);
            ng5Var.P = kg5Var;
            q8bVar = kg5Var;
        }
        q8bVar.setLayoutParams(new kc9(-1, -2));
        return new db9(q8bVar);
    }
}
