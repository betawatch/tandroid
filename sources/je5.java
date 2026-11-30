// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class je5 extends k99 {
    public final Context c;
    public final /* synthetic */ le5 d;

    public je5(le5 le5Var, Context context) {
        this.d = le5Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 0;
    }

    @Override // r99
    public final int b() {
        return this.d.H;
    }

    @Override // r99
    public final int d(int i) {
        le5 le5Var = this.d;
        if ((i >= le5Var.F && i < le5Var.G) || i == le5Var.K) {
            return 0;
        }
        if (i == le5Var.E || i == le5Var.I) {
            return 4;
        }
        if (i == le5Var.y || i == le5Var.L) {
            return 1;
        }
        return i == le5Var.J ? 5 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2;
        le5 le5Var = this.d;
        boolean z = le5Var.O;
        int i3 = na9Var.f;
        View view = na9Var.a;
        if (i3 == 0) {
            f6b f6bVar = (f6b) view;
            if (i == le5Var.K) {
                f6bVar.b(false, false);
                f6bVar.d(le5Var.r, false, false);
                f6bVar.setDeleteAction(new qb5(this, (byte) 6));
                return;
            }
            i2 = ((e) le5Var).currentAccount;
            ArrayList t0 = ot6.d0(i2).t0(le5Var.c0());
            int i4 = i - le5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            f6bVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            f6bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = le5Var.r;
            f6bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : le5Var.b0(le5Var.w) != null ? le5Var.b0(le5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != le5Var.y) {
                if (i == le5Var.L) {
                    ((xnb) view).setText(sc6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = sc6.M0(z ? 2131752086 : 2131752071, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((xnb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new ui(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((xnb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                yc4.g(e, true);
                ((xnb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == le5Var.I) {
                ((kg5) view).setText(sc6.M0(2131754427, null));
                return;
            } else {
                ((kg5) view).setText(sc6.M0(z ? 2131752087 : 2131752072, null));
                return;
            }
        }
        if (i3 == 5) {
            ie5 ie5Var = (ie5) view;
            boolean z2 = le5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = le5Var.r;
            ie5Var.b = z2;
            hu3 hu3Var = ie5Var.a;
            TextWatcher textWatcher = ie5Var.f;
            hu3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                hu3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                hu3Var.setText(str);
                hu3Var.setSelection(str.length());
            }
            hu3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View f6bVar;
        Context context = this.c;
        if (i == 0) {
            f6bVar = new f6b(context, 3);
            nrb.h(pqb.d6, null, f6bVar);
        } else if (i == 1) {
            f6bVar = new xnb(context);
        } else if (i != 5) {
            f6bVar = new kg5(context);
            nrb.h(pqb.d6, null, f6bVar);
        } else {
            le5 le5Var = this.d;
            ie5 ie5Var = new ie5(le5Var, context);
            le5Var.P = ie5Var;
            f6bVar = ie5Var;
        }
        f6bVar.setLayoutParams(new z99(-1, -2));
        return new v89(f6bVar);
    }
}
