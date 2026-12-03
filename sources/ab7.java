// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ab7 extends lc9 {
    public final Context c;
    public final /* synthetic */ cb7 d;

    public ab7(cb7 cb7Var, Context context) {
        this.d = cb7Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ((ln6) view).a();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
            return ((ln6) pd9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // sc9
    public final int b() {
        return this.d.R;
    }

    @Override // sc9
    public final int d(int i) {
        cb7 cb7Var = this.d;
        if (cb7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == cb7Var.I || i == cb7Var.P) {
            return 2;
        }
        if (i == cb7Var.L) {
            return 3;
        }
        if (i == cb7Var.M) {
            return 4;
        }
        if (i == cb7Var.O) {
            return 5;
        }
        if (i == cb7Var.Q) {
            return 6;
        }
        return i == cb7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = pd9Var.f;
        View view = pd9Var.a;
        byte b = 11;
        cb7 cb7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                vub.Z(view, this.c, R.drawable.greydivider_bottom, xtb.b7);
                return;
            }
            if (i7 == 2) {
                gj5 gj5Var = (gj5) view;
                if (i == cb7Var.P) {
                    gj5Var.setTopMargin(9);
                    gj5Var.setPadding(0, 0, 0, ol.M(8.0f));
                    gj5Var.setText(pf6.a0("StatisticOverview", null, 2131744538, new Object[0]));
                    return;
                } else {
                    gj5Var.setTopMargin(11);
                    gj5Var.setPadding(0, 0, 0, 0);
                    gj5Var.setText(pf6.a0("PublicShares", null, 2131746297, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                z6b z6bVar = (z6b) view;
                z6bVar.e(cb7Var.r, false);
                z6bVar.setLayoutParams(new bd9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    z6b z6bVar2 = (z6b) view;
                    z6bVar2.e(cb7Var.s, false);
                    z6bVar2.setLayoutParams(new bd9(-1, -2));
                    return;
                }
                return;
            }
            bb7 bb7Var = (bb7) view;
            TextView[] textViewArr = bb7Var.a;
            TextView[] textViewArr2 = bb7Var.b;
            cb7 cb7Var2 = bb7Var.c;
            m7b m7bVar = cb7Var2.f0;
            t87 t87Var = cb7Var2.n;
            if (m7bVar != null) {
                i3 = m7bVar.d();
                i6 = m7bVar.a();
                i4 = m7bVar.c();
            } else {
                boolean w4 = t87Var.w4();
                TL_stories.StoryItem storyItem = t87Var.l;
                int i8 = w4 ? storyItem.views.views_count : t87Var.k.views;
                int i9 = t87Var.w4() ? storyItem.views.forwards_count : t87Var.k.forwards;
                if (t87Var.w4()) {
                    i5 = storyItem.views.reactions_count;
                } else if (t87Var.k.reactions != null) {
                    i5 = 0;
                    for (int i10 = 0; i10 < t87Var.k.reactions.results.size(); i10++) {
                        i5 += t87Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(ol.p0(i3, 0));
            textViewArr2[0].setText(pf6.M0(2131744536, null));
            textViewArr[1].setText(ol.p0(cb7Var2.V, 0));
            textViewArr2[1].setText(pf6.a0("PublicShares", null, 2131746297, new Object[0]));
            textViewArr[2].setText(ol.p0(i4, 0));
            textViewArr2[2].setText(pf6.a0("Reactions", null, 2131746101, new Object[0]));
            TLRPC.ChatFull chatFull = cb7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i4 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(ol.p0(Math.max(0, i6 - cb7Var2.V), 0));
            textViewArr2[3].setText(pf6.a0("PrivateShares", null, 2131746460, new Object[0]));
            bb7Var.a();
            return;
        }
        ln6 ln6Var = (ln6) view;
        int i11 = cb7Var.J;
        t87 t87Var2 = (i < i11 || i >= cb7Var.K) ? null : (t87) cb7Var.y.get(i - i11);
        TLRPC.Message message = t87Var2.k;
        TL_stories.StoryItem storyItem2 = t87Var2.l;
        long B0 = t87.B0(message);
        if (t87Var2.w4()) {
            TLObject X1 = uh3.D(B0) ? cb7Var.getMessagesController().X1(Long.valueOf(B0)) : cb7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            ln6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? pf6.M0(2131747850, null) : pf6.G(i2, "Views", new Object[0]), i != cb7Var.K - 1);
            rz5 rz5Var = new rz5(this, t87Var2, b);
            ln6Var.r = storyItem2;
            ln6Var.a.setOnClickListener(rz5Var);
            return;
        }
        ln6Var.r = null;
        ln6Var.a.setOnClickListener(null);
        if (!uh3.D(B0)) {
            TLRPC.Chat M0 = cb7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!ne2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", pf6.G(i12, "Members", new Object[0]), pf6.G(t87Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = pf6.G(t87Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                ln6Var.c(chat, null, format, i != cb7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = cb7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        cb7 cb7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                cb7Var.getResourceProvider();
                view = new fia(context, (dn9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new bb7(cb7Var, context);
                        view.setLayoutParams(new bd9(-1, -2));
                    } else if (i == 6) {
                        view = new w44(context, 16);
                        view.setLayoutParams(new bd9(-1, 16));
                    } else if (i != 7) {
                        view = new ue6(context, ol.M(40.0f), ol.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                lg0 lg0Var = new lg0(cb7Var.getResourceProvider());
                cb7Var.d0 = lg0Var;
                view = new za7(this, this.c, i2, lg0Var, cb7Var.getResourceProvider());
            } else {
                gj5 gj5Var = new gj5(this.c, xtb.G6, 16, 11, false, cb7Var.getResourceProvider());
                gj5Var.setHeight(43);
                view = gj5Var;
            }
        } else {
            ln6 ln6Var = new ln6(this.c, 6, 2, false, cb7Var.getResourceProvider());
            ln6Var.setDividerColor(xtb.d7);
            view = ln6Var;
        }
        return new wb9(view);
    }
}
