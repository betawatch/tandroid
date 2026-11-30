// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g97 extends qa9 {
    public final Context c;
    public final /* synthetic */ i97 d;

    public g97(i97 i97Var, Context context) {
        this.d = i97Var;
        this.c = context;
    }

    @Override // xa9
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 0) {
            return ((ul6) ub9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // xa9
    public final int b() {
        return this.d.R;
    }

    @Override // xa9
    public final int d(int i) {
        i97 i97Var = this.d;
        if (i97Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == i97Var.I || i == i97Var.P) {
            return 2;
        }
        if (i == i97Var.L) {
            return 3;
        }
        if (i == i97Var.M) {
            return 4;
        }
        if (i == i97Var.O) {
            return 5;
        }
        if (i == i97Var.Q) {
            return 6;
        }
        return i == i97Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = ub9Var.f;
        View view = ub9Var.a;
        byte b = 11;
        i97 i97Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                vsb.Z(view, this.c, R.drawable.greydivider_bottom, xrb.b7);
                return;
            }
            if (i7 == 2) {
                oh5 oh5Var = (oh5) view;
                if (i == i97Var.P) {
                    oh5Var.setTopMargin(9);
                    oh5Var.setPadding(0, 0, 0, hl.M(8.0f));
                    oh5Var.setText(xd6.a0("StatisticOverview", null, 2131744544, new Object[0]));
                    return;
                } else {
                    oh5Var.setTopMargin(11);
                    oh5Var.setPadding(0, 0, 0, 0);
                    oh5Var.setText(xd6.a0("PublicShares", null, 2131746302, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                a5b a5bVar = (a5b) view;
                a5bVar.e(i97Var.r, false);
                a5bVar.setLayoutParams(new gb9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    a5b a5bVar2 = (a5b) view;
                    a5bVar2.e(i97Var.s, false);
                    a5bVar2.setLayoutParams(new gb9(-1, -2));
                    return;
                }
                return;
            }
            h97 h97Var = (h97) view;
            TextView[] textViewArr = h97Var.a;
            TextView[] textViewArr2 = h97Var.b;
            i97 i97Var2 = h97Var.c;
            n5b n5bVar = i97Var2.f0;
            a77 a77Var = i97Var2.n;
            if (n5bVar != null) {
                i3 = n5bVar.d();
                i6 = n5bVar.a();
                i4 = n5bVar.c();
            } else {
                boolean w4 = a77Var.w4();
                TL_stories.StoryItem storyItem = a77Var.l;
                int i8 = w4 ? storyItem.views.views_count : a77Var.k.views;
                int i9 = a77Var.w4() ? storyItem.views.forwards_count : a77Var.k.forwards;
                if (a77Var.w4()) {
                    i5 = storyItem.views.reactions_count;
                } else if (a77Var.k.reactions != null) {
                    i5 = 0;
                    for (int i10 = 0; i10 < a77Var.k.reactions.results.size(); i10++) {
                        i5 += a77Var.k.reactions.results.get(i10).count;
                    }
                } else {
                    i3 = i8;
                    i4 = 0;
                    i6 = i9;
                }
                i3 = i8;
                i4 = i5;
                i6 = i9;
            }
            textViewArr[0].setText(hl.p0(i3, 0));
            textViewArr2[0].setText(xd6.M0(2131744542, null));
            textViewArr[1].setText(hl.p0(i97Var2.V, 0));
            textViewArr2[1].setText(xd6.a0("PublicShares", null, 2131746302, new Object[0]));
            textViewArr[2].setText(hl.p0(i4, 0));
            textViewArr2[2].setText(xd6.a0("Reactions", null, 2131746106, new Object[0]));
            TLRPC.ChatFull chatFull = i97Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i4 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(hl.p0(Math.max(0, i6 - i97Var2.V), 0));
            textViewArr2[3].setText(xd6.a0("PrivateShares", null, 2131746465, new Object[0]));
            h97Var.a();
            return;
        }
        ul6 ul6Var = (ul6) view;
        int i11 = i97Var.J;
        a77 a77Var2 = (i < i11 || i >= i97Var.K) ? null : (a77) i97Var.y.get(i - i11);
        TLRPC.Message message = a77Var2.k;
        TL_stories.StoryItem storyItem2 = a77Var2.l;
        long B0 = a77.B0(message);
        if (a77Var2.w4()) {
            TLObject X1 = ig3.D(B0) ? i97Var.getMessagesController().X1(Long.valueOf(B0)) : i97Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            ul6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? xd6.M0(2131747855, null) : xd6.G(i2, "Views", new Object[0]), i != i97Var.K - 1);
            yx5 yx5Var = new yx5(this, a77Var2, b);
            ul6Var.r = storyItem2;
            ul6Var.a.setOnClickListener(yx5Var);
            return;
        }
        ul6Var.r = null;
        ul6Var.a.setOnClickListener(null);
        if (!ig3.D(B0)) {
            TLRPC.Chat M0 = i97Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!gd2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", xd6.G(i12, "Members", new Object[0]), xd6.G(a77Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = xd6.G(a77Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                ul6Var.c(chat, null, format, i != i97Var.K - 1);
                return;
            }
            return;
        }
        chat2 = i97Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        i97 i97Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                i97Var.getResourceProvider();
                view = new kga(context, (jl9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new h97(i97Var, context);
                        view.setLayoutParams(new gb9(-1, -2));
                    } else if (i == 6) {
                        view = new f34(context, 16);
                        view.setLayoutParams(new gb9(-1, 16));
                    } else if (i != 7) {
                        view = new cd6(context, hl.M(40.0f), hl.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                of0 of0Var = new of0(i97Var.getResourceProvider());
                i97Var.d0 = of0Var;
                view = new f97(this, this.c, i2, of0Var, i97Var.getResourceProvider());
            } else {
                oh5 oh5Var = new oh5(this.c, xrb.G6, 16, 11, false, i97Var.getResourceProvider());
                oh5Var.setHeight(43);
                view = oh5Var;
            }
        } else {
            ul6 ul6Var = new ul6(this.c, 6, 2, false, i97Var.getResourceProvider());
            ul6Var.setDividerColor(xrb.d7);
            view = ul6Var;
        }
        return new ba9(view);
    }
}
