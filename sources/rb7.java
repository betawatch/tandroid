// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rb7 extends be9 {
    public final Context c;
    public final /* synthetic */ tb7 d;

    public rb7(tb7 tb7Var, Context context) {
        this.d = tb7Var;
        this.c = context;
    }

    @Override // ie9
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
            return ((co6) ef9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // ie9
    public final int b() {
        return this.d.R;
    }

    @Override // ie9
    public final int d(int i) {
        tb7 tb7Var = this.d;
        if (tb7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == tb7Var.I || i == tb7Var.P) {
            return 2;
        }
        if (i == tb7Var.L) {
            return 3;
        }
        if (i == tb7Var.M) {
            return 4;
        }
        if (i == tb7Var.O) {
            return 5;
        }
        if (i == tb7Var.Q) {
            return 6;
        }
        return i == tb7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = ef9Var.f;
        View view = ef9Var.a;
        tb7 tb7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                qwb.Z(view, this.c, R.drawable.greydivider_bottom, svb.b7);
                return;
            }
            if (i7 == 2) {
                vj5 vj5Var = (vj5) view;
                if (i == tb7Var.P) {
                    vj5Var.setTopMargin(9);
                    vj5Var.setPadding(0, 0, 0, ul.M(8.0f));
                    vj5Var.setText(fg6.a0("StatisticOverview", null, 2131744494, new Object[0]));
                    return;
                } else {
                    vj5Var.setTopMargin(11);
                    vj5Var.setPadding(0, 0, 0, 0);
                    vj5Var.setText(fg6.a0("PublicShares", null, 2131746258, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                v8b v8bVar = (v8b) view;
                v8bVar.e(tb7Var.r, false);
                v8bVar.setLayoutParams(new qe9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    v8b v8bVar2 = (v8b) view;
                    v8bVar2.e(tb7Var.s, false);
                    v8bVar2.setLayoutParams(new qe9(-1, -2));
                    return;
                }
                return;
            }
            sb7 sb7Var = (sb7) view;
            TextView[] textViewArr = sb7Var.a;
            TextView[] textViewArr2 = sb7Var.b;
            tb7 tb7Var2 = sb7Var.c;
            i9b i9bVar = tb7Var2.f0;
            k97 k97Var = tb7Var2.n;
            if (i9bVar != null) {
                i3 = i9bVar.d();
                i4 = i9bVar.a();
                i5 = i9bVar.c();
            } else {
                boolean x4 = k97Var.x4();
                TL_stories.StoryItem storyItem = k97Var.l;
                int i8 = x4 ? storyItem.views.views_count : k97Var.k.views;
                int i9 = k97Var.x4() ? storyItem.views.forwards_count : k97Var.k.forwards;
                if (k97Var.x4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (k97Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < k97Var.k.reactions.results.size(); i10++) {
                        i6 += k97Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(ul.p0(i3, 0));
            textViewArr2[0].setText(fg6.M0(2131744492, null));
            textViewArr[1].setText(ul.p0(tb7Var2.V, 0));
            textViewArr2[1].setText(fg6.a0("PublicShares", null, 2131746258, new Object[0]));
            textViewArr[2].setText(ul.p0(i5, 0));
            textViewArr2[2].setText(fg6.a0("Reactions", null, 2131746062, new Object[0]));
            TLRPC.ChatFull chatFull = tb7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(ul.p0(Math.max(0, i4 - tb7Var2.V), 0));
            textViewArr2[3].setText(fg6.a0("PrivateShares", null, 2131746421, new Object[0]));
            sb7Var.a();
            return;
        }
        co6 co6Var = (co6) view;
        int i11 = tb7Var.J;
        k97 k97Var2 = (i < i11 || i >= tb7Var.K) ? null : (k97) tb7Var.y.get(i - i11);
        TLRPC.Message message = k97Var2.k;
        TL_stories.StoryItem storyItem2 = k97Var2.l;
        long B0 = k97.B0(message);
        if (k97Var2.x4()) {
            TLObject X1 = ai3.D(B0) ? tb7Var.getMessagesController().X1(Long.valueOf(B0)) : tb7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            co6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? fg6.M0(2131747811, null) : fg6.G(i2, "Views", new Object[0]), i != tb7Var.K - 1);
            hy5 hy5Var = new hy5(this, k97Var2, (byte) 12);
            co6Var.r = storyItem2;
            co6Var.a.setOnClickListener(hy5Var);
            return;
        }
        co6Var.r = null;
        co6Var.a.setOnClickListener(null);
        if (!ai3.D(B0)) {
            TLRPC.Chat M0 = tb7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!se2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", fg6.G(i12, "Members", new Object[0]), fg6.G(k97Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = fg6.G(k97Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                co6Var.c(chat, null, format, i != tb7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = tb7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        tb7 tb7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                tb7Var.getResourceProvider();
                view = new xja(context, (to9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new sb7(tb7Var, context);
                        view.setLayoutParams(new qe9(-1, -2));
                    } else if (i == 6) {
                        view = new b54(context, 16);
                        view.setLayoutParams(new qe9(-1, 16));
                    } else if (i != 7) {
                        view = new kf6(context, ul.M(40.0f), ul.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                rg0 rg0Var = new rg0(tb7Var.getResourceProvider());
                tb7Var.d0 = rg0Var;
                view = new qb7(this, this.c, i2, rg0Var, tb7Var.getResourceProvider());
            } else {
                vj5 vj5Var = new vj5(this.c, svb.G6, 16, 11, false, tb7Var.getResourceProvider());
                vj5Var.setHeight(43);
                view = vj5Var;
            }
        } else {
            co6 co6Var = new co6(this.c, 6, 2, false, tb7Var.getResourceProvider());
            co6Var.setDividerColor(svb.d7);
            view = co6Var;
        }
        return new md9(view);
    }
}
