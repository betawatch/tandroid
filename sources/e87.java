// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e87 extends k99 {
    public final Context c;
    public final /* synthetic */ g87 d;

    public e87(g87 g87Var, Context context) {
        this.d = g87Var;
        this.c = context;
    }

    @Override // r99
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 0) {
            return ((qk6) na9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // r99
    public final int b() {
        return this.d.R;
    }

    @Override // r99
    public final int d(int i) {
        g87 g87Var = this.d;
        if (g87Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == g87Var.I || i == g87Var.P) {
            return 2;
        }
        if (i == g87Var.L) {
            return 3;
        }
        if (i == g87Var.M) {
            return 4;
        }
        if (i == g87Var.O) {
            return 5;
        }
        if (i == g87Var.Q) {
            return 6;
        }
        return i == g87Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = na9Var.f;
        View view = na9Var.a;
        byte b = 11;
        g87 g87Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                nrb.Z(view, this.c, R.drawable.greydivider_bottom, pqb.b7);
                return;
            }
            if (i7 == 2) {
                kg5 kg5Var = (kg5) view;
                if (i == g87Var.P) {
                    kg5Var.setTopMargin(9);
                    kg5Var.setPadding(0, 0, 0, gl.M(8.0f));
                    kg5Var.setText(sc6.a0("StatisticOverview", null, 2131744544, new Object[0]));
                    return;
                } else {
                    kg5Var.setTopMargin(11);
                    kg5Var.setPadding(0, 0, 0, 0);
                    kg5Var.setText(sc6.a0("PublicShares", null, 2131746302, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                u3b u3bVar = (u3b) view;
                u3bVar.e(g87Var.r, false);
                u3bVar.setLayoutParams(new z99(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    u3b u3bVar2 = (u3b) view;
                    u3bVar2.e(g87Var.s, false);
                    u3bVar2.setLayoutParams(new z99(-1, -2));
                    return;
                }
                return;
            }
            f87 f87Var = (f87) view;
            TextView[] textViewArr = f87Var.a;
            TextView[] textViewArr2 = f87Var.b;
            g87 g87Var2 = f87Var.c;
            h4b h4bVar = g87Var2.f0;
            y57 y57Var = g87Var2.n;
            if (h4bVar != null) {
                i3 = h4bVar.d();
                i6 = h4bVar.a();
                i4 = h4bVar.c();
            } else {
                boolean w4 = y57Var.w4();
                TL_stories.StoryItem storyItem = y57Var.l;
                int i8 = w4 ? storyItem.views.views_count : y57Var.k.views;
                int i9 = y57Var.w4() ? storyItem.views.forwards_count : y57Var.k.forwards;
                if (y57Var.w4()) {
                    i5 = storyItem.views.reactions_count;
                } else if (y57Var.k.reactions != null) {
                    i5 = 0;
                    for (int i10 = 0; i10 < y57Var.k.reactions.results.size(); i10++) {
                        i5 += y57Var.k.reactions.results.get(i10).count;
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
            textViewArr2[0].setText(sc6.M0(2131744542, null));
            textViewArr[1].setText(gl.p0(g87Var2.V, 0));
            textViewArr2[1].setText(sc6.a0("PublicShares", null, 2131746302, new Object[0]));
            textViewArr[2].setText(gl.p0(i4, 0));
            textViewArr2[2].setText(sc6.a0("Reactions", null, 2131746106, new Object[0]));
            TLRPC.ChatFull chatFull = g87Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i4 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(gl.p0(Math.max(0, i6 - g87Var2.V), 0));
            textViewArr2[3].setText(sc6.a0("PrivateShares", null, 2131746465, new Object[0]));
            f87Var.a();
            return;
        }
        qk6 qk6Var = (qk6) view;
        int i11 = g87Var.J;
        y57 y57Var2 = (i < i11 || i >= g87Var.K) ? null : (y57) g87Var.y.get(i - i11);
        TLRPC.Message message = y57Var2.k;
        TL_stories.StoryItem storyItem2 = y57Var2.l;
        long B0 = y57.B0(message);
        if (y57Var2.w4()) {
            TLObject X1 = fg3.D(B0) ? g87Var.getMessagesController().X1(Long.valueOf(B0)) : g87Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            qk6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? sc6.M0(2131747855, null) : sc6.G(i2, "Views", new Object[0]), i != g87Var.K - 1);
            vw5 vw5Var = new vw5(this, y57Var2, b);
            qk6Var.r = storyItem2;
            qk6Var.a.setOnClickListener(vw5Var);
            return;
        }
        qk6Var.r = null;
        qk6Var.a.setOnClickListener(null);
        if (!fg3.D(B0)) {
            TLRPC.Chat M0 = g87Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!fd2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", sc6.G(i12, "Members", new Object[0]), sc6.G(y57Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = sc6.G(y57Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                qk6Var.c(chat, null, format, i != g87Var.K - 1);
                return;
            }
            return;
        }
        chat2 = g87Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        g87 g87Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                g87Var.getResourceProvider();
                view = new efa(context, (ck9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new f87(g87Var, context);
                        view.setLayoutParams(new z99(-1, -2));
                    } else if (i == 6) {
                        view = new c34(context, 16);
                        view.setLayoutParams(new z99(-1, 16));
                    } else if (i != 7) {
                        view = new yb6(context, gl.M(40.0f), gl.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                of0 of0Var = new of0(g87Var.getResourceProvider());
                g87Var.d0 = of0Var;
                view = new d87(this, this.c, i2, of0Var, g87Var.getResourceProvider());
            } else {
                kg5 kg5Var = new kg5(this.c, pqb.G6, 16, 11, false, g87Var.getResourceProvider());
                kg5Var.setHeight(43);
                view = kg5Var;
            }
        } else {
            qk6 qk6Var = new qk6(this.c, 6, 2, false, g87Var.getResourceProvider());
            qk6Var.setDividerColor(pqb.d7);
            view = qk6Var;
        }
        return new v89(view);
    }
}
