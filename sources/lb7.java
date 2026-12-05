// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lb7 extends sd9 {
    public final Context c;
    public final /* synthetic */ nb7 d;

    public lb7(nb7 nb7Var, Context context) {
        this.d = nb7Var;
        this.c = context;
    }

    @Override // yd9
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 0) {
            return ((wn6) ue9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // yd9
    public final int b() {
        return this.d.R;
    }

    @Override // yd9
    public final int d(int i) {
        nb7 nb7Var = this.d;
        if (nb7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == nb7Var.I || i == nb7Var.P) {
            return 2;
        }
        if (i == nb7Var.L) {
            return 3;
        }
        if (i == nb7Var.M) {
            return 4;
        }
        if (i == nb7Var.O) {
            return 5;
        }
        if (i == nb7Var.Q) {
            return 6;
        }
        return i == nb7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = ue9Var.f;
        View view = ue9Var.a;
        nb7 nb7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                jwb.Z(view, this.c, R.drawable.greydivider_bottom, lvb.b7);
                return;
            }
            if (i7 == 2) {
                pj5 pj5Var = (pj5) view;
                if (i == nb7Var.P) {
                    pj5Var.setTopMargin(9);
                    pj5Var.setPadding(0, 0, 0, pl.M(8.0f));
                    pj5Var.setText(ag6.a0("StatisticOverview", null, 2131744493, new Object[0]));
                    return;
                } else {
                    pj5Var.setTopMargin(11);
                    pj5Var.setPadding(0, 0, 0, 0);
                    pj5Var.setText(ag6.a0("PublicShares", null, 2131746257, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                m8b m8bVar = (m8b) view;
                m8bVar.e(nb7Var.r, false);
                m8bVar.setLayoutParams(new ge9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    m8b m8bVar2 = (m8b) view;
                    m8bVar2.e(nb7Var.s, false);
                    m8bVar2.setLayoutParams(new ge9(-1, -2));
                    return;
                }
                return;
            }
            mb7 mb7Var = (mb7) view;
            TextView[] textViewArr = mb7Var.a;
            TextView[] textViewArr2 = mb7Var.b;
            nb7 nb7Var2 = mb7Var.c;
            z8b z8bVar = nb7Var2.f0;
            e97 e97Var = nb7Var2.n;
            if (z8bVar != null) {
                i3 = z8bVar.d();
                i4 = z8bVar.a();
                i5 = z8bVar.c();
            } else {
                boolean x4 = e97Var.x4();
                TL_stories.StoryItem storyItem = e97Var.l;
                int i8 = x4 ? storyItem.views.views_count : e97Var.k.views;
                int i9 = e97Var.x4() ? storyItem.views.forwards_count : e97Var.k.forwards;
                if (e97Var.x4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (e97Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < e97Var.k.reactions.results.size(); i10++) {
                        i6 += e97Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(pl.p0(i3, 0));
            textViewArr2[0].setText(ag6.M0(2131744491, null));
            textViewArr[1].setText(pl.p0(nb7Var2.V, 0));
            textViewArr2[1].setText(ag6.a0("PublicShares", null, 2131746257, new Object[0]));
            textViewArr[2].setText(pl.p0(i5, 0));
            textViewArr2[2].setText(ag6.a0("Reactions", null, 2131746061, new Object[0]));
            TLRPC.ChatFull chatFull = nb7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(pl.p0(Math.max(0, i4 - nb7Var2.V), 0));
            textViewArr2[3].setText(ag6.a0("PrivateShares", null, 2131746420, new Object[0]));
            mb7Var.a();
            return;
        }
        wn6 wn6Var = (wn6) view;
        int i11 = nb7Var.J;
        e97 e97Var2 = (i < i11 || i >= nb7Var.K) ? null : (e97) nb7Var.y.get(i - i11);
        TLRPC.Message message = e97Var2.k;
        TL_stories.StoryItem storyItem2 = e97Var2.l;
        long B0 = e97.B0(message);
        if (e97Var2.x4()) {
            TLObject X1 = uh3.D(B0) ? nb7Var.getMessagesController().X1(Long.valueOf(B0)) : nb7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            wn6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? ag6.M0(2131747810, null) : ag6.G(i2, "Views", new Object[0]), i != nb7Var.K - 1);
            cy5 cy5Var = new cy5(this, e97Var2, (byte) 12);
            wn6Var.r = storyItem2;
            wn6Var.a.setOnClickListener(cy5Var);
            return;
        }
        wn6Var.r = null;
        wn6Var.a.setOnClickListener(null);
        if (!uh3.D(B0)) {
            TLRPC.Chat M0 = nb7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!ne2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", ag6.G(i12, "Members", new Object[0]), ag6.G(e97Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = ag6.G(e97Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                wn6Var.c(chat, null, format, i != nb7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = nb7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        nb7 nb7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                nb7Var.getResourceProvider();
                view = new mja(context, (io9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new mb7(nb7Var, context);
                        view.setLayoutParams(new ge9(-1, -2));
                    } else if (i == 6) {
                        view = new x44(context, 16);
                        view.setLayoutParams(new ge9(-1, 16));
                    } else if (i != 7) {
                        view = new ff6(context, pl.M(40.0f), pl.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                mg0 mg0Var = new mg0(nb7Var.getResourceProvider());
                nb7Var.d0 = mg0Var;
                view = new kb7(this, this.c, i2, mg0Var, nb7Var.getResourceProvider());
            } else {
                pj5 pj5Var = new pj5(this.c, lvb.G6, 16, 11, false, nb7Var.getResourceProvider());
                pj5Var.setHeight(43);
                view = pj5Var;
            }
        } else {
            wn6 wn6Var = new wn6(this.c, 6, 2, false, nb7Var.getResourceProvider());
            wn6Var.setDividerColor(lvb.d7);
            view = wn6Var;
        }
        return new dd9(view);
    }
}
