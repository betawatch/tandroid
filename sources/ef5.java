// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ef5 extends t99 {
    public final Context c;
    public final /* synthetic */ gf5 d;

    public ef5(gf5 gf5Var, Context context) {
        this.d = gf5Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 0;
    }

    @Override // aa9
    public final int b() {
        return this.d.H;
    }

    @Override // aa9
    public final int d(int i) {
        gf5 gf5Var = this.d;
        if ((i >= gf5Var.F && i < gf5Var.G) || i == gf5Var.K) {
            return 0;
        }
        if (i == gf5Var.E || i == gf5Var.I) {
            return 4;
        }
        if (i == gf5Var.y || i == gf5Var.L) {
            return 1;
        }
        return i == gf5Var.J ? 5 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2;
        gf5 gf5Var = this.d;
        boolean z = gf5Var.O;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 == 0) {
            m6b m6bVar = (m6b) view;
            if (i == gf5Var.K) {
                m6bVar.b(false, false);
                m6bVar.d(gf5Var.r, false, false);
                m6bVar.setDeleteAction(new fc5(this, (byte) 7));
                return;
            }
            i2 = ((e) gf5Var).currentAccount;
            ArrayList t0 = iu6.d0(i2).t0(gf5Var.e0());
            int i4 = i - gf5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            m6bVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            m6bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = gf5Var.r;
            m6bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : gf5Var.d0(gf5Var.w) != null ? gf5Var.d0(gf5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != gf5Var.y) {
                if (i == gf5Var.L) {
                    ((job) view).setText(nd6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = nd6.M0(z ? 2131752062 : 2131752047, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((job) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new vj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((job) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                fd4.g(e, true);
                ((job) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == gf5Var.I) {
                ((fh5) view).setText(nd6.M0(2131754427, null));
                return;
            } else {
                ((fh5) view).setText(nd6.M0(z ? 2131752063 : 2131752048, null));
                return;
            }
        }
        if (i3 == 5) {
            df5 df5Var = (df5) view;
            boolean z2 = gf5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = gf5Var.r;
            df5Var.b = z2;
            gv3 gv3Var = df5Var.a;
            TextWatcher textWatcher = df5Var.f;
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

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View m6bVar;
        Context context = this.c;
        if (i == 0) {
            m6bVar = new m6b(context, 3);
            asb.h(brb.d6, null, m6bVar);
        } else if (i == 1) {
            m6bVar = new job(context);
        } else if (i != 5) {
            m6bVar = new fh5(context);
            asb.h(brb.d6, null, m6bVar);
        } else {
            gf5 gf5Var = this.d;
            df5 df5Var = new df5(gf5Var, context);
            gf5Var.P = df5Var;
            m6bVar = df5Var;
        }
        m6bVar.setLayoutParams(new ja9(-1, -2));
        return new e99(m6bVar);
    }
}
