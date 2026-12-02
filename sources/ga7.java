// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ga7 extends tb9 {
    public final Context c;
    public final /* synthetic */ ia7 d;

    public ga7(ia7 ia7Var, Context context) {
        this.d = ia7Var;
        this.c = context;
    }

    @Override // cc9
    public final void A(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 0) {
            return ((rm6) zc9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // cc9
    public final int b() {
        return this.d.R;
    }

    @Override // cc9
    public final int d(int i) {
        ia7 ia7Var = this.d;
        if (ia7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == ia7Var.I || i == ia7Var.P) {
            return 2;
        }
        if (i == ia7Var.L) {
            return 3;
        }
        if (i == ia7Var.M) {
            return 4;
        }
        if (i == ia7Var.O) {
            return 5;
        }
        if (i == ia7Var.Q) {
            return 6;
        }
        return i == ia7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = zc9Var.f;
        View view = zc9Var.a;
        byte b = 11;
        ia7 ia7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                cub.Z(view, this.c, R.drawable.greydivider_bottom, etb.b7);
                return;
            }
            if (i7 == 2) {
                li5 li5Var = (li5) view;
                if (i == ia7Var.P) {
                    li5Var.setTopMargin(9);
                    li5Var.setPadding(0, 0, 0, gl.M(8.0f));
                    li5Var.setText(ue6.a0("StatisticOverview", null, 2131744539, new Object[0]));
                    return;
                } else {
                    li5Var.setTopMargin(11);
                    li5Var.setPadding(0, 0, 0, 0);
                    li5Var.setText(ue6.a0("PublicShares", null, 2131746297, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                g6b g6bVar = (g6b) view;
                g6bVar.e(ia7Var.r, false);
                g6bVar.setLayoutParams(new lc9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    g6b g6bVar2 = (g6b) view;
                    g6bVar2.e(ia7Var.s, false);
                    g6bVar2.setLayoutParams(new lc9(-1, -2));
                    return;
                }
                return;
            }
            ha7 ha7Var = (ha7) view;
            TextView[] textViewArr = ha7Var.a;
            TextView[] textViewArr2 = ha7Var.b;
            ia7 ia7Var2 = ha7Var.c;
            t6b t6bVar = ia7Var2.f0;
            z77 z77Var = ia7Var2.n;
            if (t6bVar != null) {
                i3 = t6bVar.d();
                i6 = t6bVar.a();
                i4 = t6bVar.c();
            } else {
                boolean w4 = z77Var.w4();
                TL_stories.StoryItem storyItem = z77Var.l;
                int i8 = w4 ? storyItem.views.views_count : z77Var.k.views;
                int i9 = z77Var.w4() ? storyItem.views.forwards_count : z77Var.k.forwards;
                if (z77Var.w4()) {
                    i5 = storyItem.views.reactions_count;
                } else if (z77Var.k.reactions != null) {
                    i5 = 0;
                    for (int i10 = 0; i10 < z77Var.k.reactions.results.size(); i10++) {
                        i5 += z77Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(gl.p0(i3, 0));
            textViewArr2[0].setText(ue6.M0(2131744537, null));
            textViewArr[1].setText(gl.p0(ia7Var2.V, 0));
            textViewArr2[1].setText(ue6.a0("PublicShares", null, 2131746297, new Object[0]));
            textViewArr[2].setText(gl.p0(i4, 0));
            textViewArr2[2].setText(ue6.a0("Reactions", null, 2131746101, new Object[0]));
            TLRPC.ChatFull chatFull = ia7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i4 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(gl.p0(Math.max(0, i6 - ia7Var2.V), 0));
            textViewArr2[3].setText(ue6.a0("PrivateShares", null, 2131746460, new Object[0]));
            ha7Var.a();
            return;
        }
        rm6 rm6Var = (rm6) view;
        int i11 = ia7Var.J;
        z77 z77Var2 = (i < i11 || i >= ia7Var.K) ? null : (z77) ia7Var.y.get(i - i11);
        TLRPC.Message message = z77Var2.k;
        TL_stories.StoryItem storyItem2 = z77Var2.l;
        long B0 = z77.B0(message);
        if (z77Var2.w4()) {
            TLObject X1 = bh3.D(B0) ? ia7Var.getMessagesController().X1(Long.valueOf(B0)) : ia7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            rm6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? ue6.M0(2131747850, null) : ue6.G(i2, "Views", new Object[0]), i != ia7Var.K - 1);
            wy5 wy5Var = new wy5(this, z77Var2, b);
            rm6Var.r = storyItem2;
            rm6Var.a.setOnClickListener(wy5Var);
            return;
        }
        rm6Var.r = null;
        rm6Var.a.setOnClickListener(null);
        if (!bh3.D(B0)) {
            TLRPC.Chat M0 = ia7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!ae2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", ue6.G(i12, "Members", new Object[0]), ue6.G(z77Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = ue6.G(z77Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                rm6Var.c(chat, null, format, i != ia7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = ia7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        ia7 ia7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ia7Var.getResourceProvider();
                view = new pha(context, (nm9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new ha7(ia7Var, context);
                        view.setLayoutParams(new lc9(-1, -2));
                    } else if (i == 6) {
                        view = new b44(context, 16);
                        view.setLayoutParams(new lc9(-1, 16));
                    } else if (i != 7) {
                        view = new zd6(context, gl.M(40.0f), gl.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                yf0 yf0Var = new yf0(ia7Var.getResourceProvider());
                ia7Var.d0 = yf0Var;
                view = new fa7(this, this.c, i2, yf0Var, ia7Var.getResourceProvider());
            } else {
                li5 li5Var = new li5(this.c, etb.G6, 16, 11, false, ia7Var.getResourceProvider());
                li5Var.setHeight(43);
                view = li5Var;
            }
        } else {
            rm6 rm6Var = new rm6(this.c, 6, 2, false, ia7Var.getResourceProvider());
            rm6Var.setDividerColor(etb.d7);
            view = rm6Var;
        }
        return new eb9(view);
    }
}
