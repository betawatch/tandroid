// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class th5 extends be9 {
    public final Context c;
    public final /* synthetic */ wh5 d;

    public th5(wh5 wh5Var, Context context) {
        this.d = wh5Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 0;
    }

    @Override // ie9
    public final int b() {
        return this.d.H;
    }

    @Override // ie9
    public final int d(int i) {
        wh5 wh5Var = this.d;
        if ((i >= wh5Var.F && i < wh5Var.G) || i == wh5Var.K) {
            return 0;
        }
        if (i == wh5Var.E || i == wh5Var.I) {
            return 4;
        }
        if (i == wh5Var.y || i == wh5Var.L) {
            return 1;
        }
        return i == wh5Var.J ? 5 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2;
        wh5 wh5Var = this.d;
        boolean z = wh5Var.O;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 == 0) {
            gbb gbbVar = (gbb) view;
            if (i == wh5Var.K) {
                gbbVar.b(false, false);
                gbbVar.d(wh5Var.r, false, false);
                gbbVar.setDeleteAction(new bf5(this, (byte) 6));
                return;
            }
            i2 = ((e) wh5Var).currentAccount;
            ArrayList t0 = yw6.d0(i2).t0(wh5Var.e0());
            int i4 = i - wh5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            gbbVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            gbbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = wh5Var.r;
            gbbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : wh5Var.d0(wh5Var.w) != null ? wh5Var.d0(wh5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != wh5Var.y) {
                if (i == wh5Var.L) {
                    ((atb) view).setText(fg6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = fg6.M0(z ? 2131752087 : 2131752072, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((atb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new jj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((atb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                if4.g(e, true);
                ((atb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == wh5Var.I) {
                ((vj5) view).setText(fg6.M0(2131754427, null));
                return;
            } else {
                ((vj5) view).setText(fg6.M0(z ? 2131752088 : 2131752073, null));
                return;
            }
        }
        if (i3 == 5) {
            sh5 sh5Var = (sh5) view;
            boolean z2 = wh5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = wh5Var.r;
            sh5Var.b = z2;
            fw3 fw3Var = sh5Var.a;
            TextWatcher textWatcher = sh5Var.f;
            fw3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                fw3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                fw3Var.setText(str);
                fw3Var.setSelection(str.length());
            }
            fw3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View gbbVar;
        Context context = this.c;
        if (i == 0) {
            gbbVar = new gbb(context, 3);
            qwb.h(svb.d6, null, gbbVar);
        } else if (i == 1) {
            gbbVar = new atb(context);
        } else if (i != 5) {
            gbbVar = new vj5(context);
            qwb.h(svb.d6, null, gbbVar);
        } else {
            wh5 wh5Var = this.d;
            sh5 sh5Var = new sh5(wh5Var, context);
            wh5Var.P = sh5Var;
            gbbVar = sh5Var;
        }
        gbbVar.setLayoutParams(new qe9(-1, -2));
        return new md9(gbbVar);
    }
}
