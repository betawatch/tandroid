// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jd7 extends cg9 {
    public final Context c;
    public final /* synthetic */ ld7 d;

    public jd7(ld7 ld7Var, Context context) {
        this.d = ld7Var;
        this.c = context;
    }

    @Override // ig9
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof eq6) {
            ((eq6) view).a();
        }
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 0) {
            return ((eq6) eh9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // ig9
    public final int b() {
        return this.d.R;
    }

    @Override // ig9
    public final int d(int i) {
        ld7 ld7Var = this.d;
        if (ld7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == ld7Var.I || i == ld7Var.P) {
            return 2;
        }
        if (i == ld7Var.L) {
            return 3;
        }
        if (i == ld7Var.M) {
            return 4;
        }
        if (i == ld7Var.O) {
            return 5;
        }
        if (i == ld7Var.Q) {
            return 6;
        }
        return i == ld7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = eh9Var.f;
        View view = eh9Var.a;
        ld7 ld7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                ezb.Z(view, this.c, R.drawable.greydivider_bottom, cyb.V6);
                return;
            }
            if (i7 == 2) {
                vl5 vl5Var = (vl5) view;
                if (i == ld7Var.P) {
                    vl5Var.setTopMargin(9);
                    vl5Var.setPadding(0, 0, 0, bm.M(8.0f));
                    vl5Var.setText(hi6.a0("StatisticOverview", null, 2131744455, new Object[0]));
                    return;
                } else {
                    vl5Var.setTopMargin(11);
                    vl5Var.setPadding(0, 0, 0, 0);
                    vl5Var.setText(hi6.a0("PublicShares", null, 2131746225, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                cbb cbbVar = (cbb) view;
                cbbVar.e(ld7Var.r, false);
                cbbVar.setLayoutParams(new qg9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    cbb cbbVar2 = (cbb) view;
                    cbbVar2.e(ld7Var.s, false);
                    cbbVar2.setLayoutParams(new qg9(-1, -2));
                    return;
                }
                return;
            }
            kd7 kd7Var = (kd7) view;
            TextView[] textViewArr = kd7Var.a;
            TextView[] textViewArr2 = kd7Var.b;
            ld7 ld7Var2 = kd7Var.c;
            pbb pbbVar = ld7Var2.f0;
            ab7 ab7Var = ld7Var2.n;
            if (pbbVar != null) {
                i3 = pbbVar.d();
                i4 = pbbVar.a();
                i5 = pbbVar.c();
            } else {
                boolean y4 = ab7Var.y4();
                TL_stories.StoryItem storyItem = ab7Var.l;
                int i8 = y4 ? storyItem.views.views_count : ab7Var.k.views;
                int i9 = ab7Var.y4() ? storyItem.views.forwards_count : ab7Var.k.forwards;
                if (ab7Var.y4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (ab7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < ab7Var.k.reactions.results.size(); i10++) {
                        i6 += ab7Var.k.reactions.results.get(i10).count;
                    }
                } else {
                    i3 = i8;
                    i4 = i9;
                    i5 = 0;
                }
                i3 = i8;
                i5 = i6;
                i4 = i9;
            }
            textViewArr[0].setText(bm.p0(i3, 0));
            textViewArr2[0].setText(hi6.M0(2131744453, null));
            textViewArr[1].setText(bm.p0(ld7Var2.V, 0));
            textViewArr2[1].setText(hi6.a0("PublicShares", null, 2131746225, new Object[0]));
            textViewArr[2].setText(bm.p0(i5, 0));
            textViewArr2[2].setText(hi6.a0("Reactions", null, 2131746029, new Object[0]));
            TLRPC.ChatFull chatFull = ld7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(bm.p0(Math.max(0, i4 - ld7Var2.V), 0));
            textViewArr2[3].setText(hi6.a0("PrivateShares", null, 2131746388, new Object[0]));
            kd7Var.a();
            return;
        }
        eq6 eq6Var = (eq6) view;
        int i11 = ld7Var.J;
        ab7 ab7Var2 = (i < i11 || i >= ld7Var.K) ? null : (ab7) ld7Var.y.get(i - i11);
        TLRPC.Message message = ab7Var2.k;
        TL_stories.StoryItem storyItem2 = ab7Var2.l;
        long B0 = ab7.B0(message);
        if (ab7Var2.y4()) {
            TLObject X1 = si3.D(B0) ? ld7Var.getMessagesController().X1(Long.valueOf(B0)) : ld7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            eq6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? hi6.M0(2131747778, null) : hi6.G(i2, "Views", new Object[0]), i != ld7Var.K - 1);
            ey5 ey5Var = new ey5(this, ab7Var2, (byte) 14);
            eq6Var.r = storyItem2;
            eq6Var.a.setOnClickListener(ey5Var);
            return;
        }
        eq6Var.r = null;
        eq6Var.a.setOnClickListener(null);
        if (!si3.D(B0)) {
            TLRPC.Chat M0 = ld7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!bf2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", hi6.G(i12, "Members", new Object[0]), hi6.G(ab7Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = hi6.G(ab7Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                eq6Var.c(chat, null, format, i != ld7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = ld7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        ld7 ld7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ld7Var.getResourceProvider();
                view = new zla(context, (ps9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new kd7(ld7Var, context);
                        view.setLayoutParams(new qg9(-1, -2));
                    } else if (i == 6) {
                        view = new t54(context, 16);
                        view.setLayoutParams(new qg9(-1, 16));
                    } else if (i != 7) {
                        view = new mh6(context, bm.M(40.0f), bm.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                wg0 wg0Var = new wg0(ld7Var.getResourceProvider());
                ld7Var.d0 = wg0Var;
                view = new id7(this, this.c, i2, wg0Var, ld7Var.getResourceProvider());
            } else {
                vl5 vl5Var = new vl5(this.c, cyb.A6, 16, 11, false, ld7Var.getResourceProvider());
                vl5Var.setHeight(43);
                view = vl5Var;
            }
        } else {
            eq6 eq6Var = new eq6(this.c, 6, 2, false, ld7Var.getResourceProvider());
            eq6Var.setDividerColor(cyb.X6);
            view = eq6Var;
        }
        return new nf9(view);
    }
}
