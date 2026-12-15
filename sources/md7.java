// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class md7 extends fg9 {
    public final Context c;
    public final /* synthetic */ od7 d;

    public md7(od7 od7Var, Context context) {
        this.d = od7Var;
        this.c = context;
    }

    @Override // lg9
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof hq6) {
            ((hq6) view).a();
        }
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 0) {
            return ((hq6) hh9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // lg9
    public final int b() {
        return this.d.R;
    }

    @Override // lg9
    public final int d(int i) {
        od7 od7Var = this.d;
        if (od7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == od7Var.I || i == od7Var.P) {
            return 2;
        }
        if (i == od7Var.L) {
            return 3;
        }
        if (i == od7Var.M) {
            return 4;
        }
        if (i == od7Var.O) {
            return 5;
        }
        if (i == od7Var.Q) {
            return 6;
        }
        return i == od7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = hh9Var.f;
        View view = hh9Var.a;
        od7 od7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                izb.Z(view, this.c, R.drawable.greydivider_bottom, gyb.V6);
                return;
            }
            if (i7 == 2) {
                yl5 yl5Var = (yl5) view;
                if (i == od7Var.P) {
                    yl5Var.setTopMargin(9);
                    yl5Var.setPadding(0, 0, 0, bm.M(8.0f));
                    yl5Var.setText(ki6.a0("StatisticOverview", null, 2131744455, new Object[0]));
                    return;
                } else {
                    yl5Var.setTopMargin(11);
                    yl5Var.setPadding(0, 0, 0, 0);
                    yl5Var.setText(ki6.a0("PublicShares", null, 2131746225, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                fbb fbbVar = (fbb) view;
                fbbVar.e(od7Var.r, false);
                fbbVar.setLayoutParams(new tg9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    fbb fbbVar2 = (fbb) view;
                    fbbVar2.e(od7Var.s, false);
                    fbbVar2.setLayoutParams(new tg9(-1, -2));
                    return;
                }
                return;
            }
            nd7 nd7Var = (nd7) view;
            TextView[] textViewArr = nd7Var.a;
            TextView[] textViewArr2 = nd7Var.b;
            od7 od7Var2 = nd7Var.c;
            sbb sbbVar = od7Var2.f0;
            db7 db7Var = od7Var2.n;
            if (sbbVar != null) {
                i3 = sbbVar.d();
                i4 = sbbVar.a();
                i5 = sbbVar.c();
            } else {
                boolean y4 = db7Var.y4();
                TL_stories.StoryItem storyItem = db7Var.l;
                int i8 = y4 ? storyItem.views.views_count : db7Var.k.views;
                int i9 = db7Var.y4() ? storyItem.views.forwards_count : db7Var.k.forwards;
                if (db7Var.y4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (db7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < db7Var.k.reactions.results.size(); i10++) {
                        i6 += db7Var.k.reactions.results.get(i10).count;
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
            textViewArr2[0].setText(ki6.M0(2131744453, null));
            textViewArr[1].setText(bm.p0(od7Var2.V, 0));
            textViewArr2[1].setText(ki6.a0("PublicShares", null, 2131746225, new Object[0]));
            textViewArr[2].setText(bm.p0(i5, 0));
            textViewArr2[2].setText(ki6.a0("Reactions", null, 2131746029, new Object[0]));
            TLRPC.ChatFull chatFull = od7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(bm.p0(Math.max(0, i4 - od7Var2.V), 0));
            textViewArr2[3].setText(ki6.a0("PrivateShares", null, 2131746388, new Object[0]));
            nd7Var.a();
            return;
        }
        hq6 hq6Var = (hq6) view;
        int i11 = od7Var.J;
        db7 db7Var2 = (i < i11 || i >= od7Var.K) ? null : (db7) od7Var.y.get(i - i11);
        TLRPC.Message message = db7Var2.k;
        TL_stories.StoryItem storyItem2 = db7Var2.l;
        long B0 = db7.B0(message);
        if (db7Var2.y4()) {
            TLObject X1 = si3.D(B0) ? od7Var.getMessagesController().X1(Long.valueOf(B0)) : od7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            hq6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? ki6.M0(2131747778, null) : ki6.G(i2, "Views", new Object[0]), i != od7Var.K - 1);
            hy5 hy5Var = new hy5(this, db7Var2, (byte) 14);
            hq6Var.r = storyItem2;
            hq6Var.a.setOnClickListener(hy5Var);
            return;
        }
        hq6Var.r = null;
        hq6Var.a.setOnClickListener(null);
        if (!si3.D(B0)) {
            TLRPC.Chat M0 = od7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!bf2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", ki6.G(i12, "Members", new Object[0]), ki6.G(db7Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = ki6.G(db7Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                hq6Var.c(chat, null, format, i != od7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = od7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        od7 od7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                od7Var.getResourceProvider();
                view = new cma(context, (ss9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new nd7(od7Var, context);
                        view.setLayoutParams(new tg9(-1, -2));
                    } else if (i == 6) {
                        view = new u54(context, 16);
                        view.setLayoutParams(new tg9(-1, 16));
                    } else if (i != 7) {
                        view = new ph6(context, bm.M(40.0f), bm.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                wg0 wg0Var = new wg0(od7Var.getResourceProvider());
                od7Var.d0 = wg0Var;
                view = new ld7(this, this.c, i2, wg0Var, od7Var.getResourceProvider());
            } else {
                yl5 yl5Var = new yl5(this.c, gyb.A6, 16, 11, false, od7Var.getResourceProvider());
                yl5Var.setHeight(43);
                view = yl5Var;
            }
        } else {
            hq6 hq6Var = new hq6(this.c, 6, 2, false, od7Var.getResourceProvider());
            hq6Var.setDividerColor(gyb.X6);
            view = hq6Var;
        }
        return new qf9(view);
    }
}
