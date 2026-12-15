// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gd7 extends zf9 {
    public final Context c;
    public final /* synthetic */ id7 d;

    public gd7(id7 id7Var, Context context) {
        this.d = id7Var;
        this.c = context;
    }

    @Override // fg9
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 0) {
            return ((cq6) bh9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // fg9
    public final int b() {
        return this.d.R;
    }

    @Override // fg9
    public final int d(int i) {
        id7 id7Var = this.d;
        if (id7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == id7Var.I || i == id7Var.P) {
            return 2;
        }
        if (i == id7Var.L) {
            return 3;
        }
        if (i == id7Var.M) {
            return 4;
        }
        if (i == id7Var.O) {
            return 5;
        }
        if (i == id7Var.Q) {
            return 6;
        }
        return i == id7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = bh9Var.f;
        View view = bh9Var.a;
        id7 id7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                xyb.Z(view, this.c, R.drawable.greydivider_bottom, vxb.V6);
                return;
            }
            if (i7 == 2) {
                tl5 tl5Var = (tl5) view;
                if (i == id7Var.P) {
                    tl5Var.setTopMargin(9);
                    tl5Var.setPadding(0, 0, 0, bm.M(8.0f));
                    tl5Var.setText(fi6.a0("StatisticOverview", null, 2131744455, new Object[0]));
                    return;
                } else {
                    tl5Var.setTopMargin(11);
                    tl5Var.setPadding(0, 0, 0, 0);
                    tl5Var.setText(fi6.a0("PublicShares", null, 2131746225, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                zab zabVar = (zab) view;
                zabVar.e(id7Var.r, false);
                zabVar.setLayoutParams(new ng9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    zab zabVar2 = (zab) view;
                    zabVar2.e(id7Var.s, false);
                    zabVar2.setLayoutParams(new ng9(-1, -2));
                    return;
                }
                return;
            }
            hd7 hd7Var = (hd7) view;
            TextView[] textViewArr = hd7Var.a;
            TextView[] textViewArr2 = hd7Var.b;
            id7 id7Var2 = hd7Var.c;
            mbb mbbVar = id7Var2.f0;
            xa7 xa7Var = id7Var2.n;
            if (mbbVar != null) {
                i3 = mbbVar.d();
                i4 = mbbVar.a();
                i5 = mbbVar.c();
            } else {
                boolean y4 = xa7Var.y4();
                TL_stories.StoryItem storyItem = xa7Var.l;
                int i8 = y4 ? storyItem.views.views_count : xa7Var.k.views;
                int i9 = xa7Var.y4() ? storyItem.views.forwards_count : xa7Var.k.forwards;
                if (xa7Var.y4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (xa7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < xa7Var.k.reactions.results.size(); i10++) {
                        i6 += xa7Var.k.reactions.results.get(i10).count;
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
            textViewArr2[0].setText(fi6.M0(2131744453, null));
            textViewArr[1].setText(bm.p0(id7Var2.V, 0));
            textViewArr2[1].setText(fi6.a0("PublicShares", null, 2131746225, new Object[0]));
            textViewArr[2].setText(bm.p0(i5, 0));
            textViewArr2[2].setText(fi6.a0("Reactions", null, 2131746029, new Object[0]));
            TLRPC.ChatFull chatFull = id7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(bm.p0(Math.max(0, i4 - id7Var2.V), 0));
            textViewArr2[3].setText(fi6.a0("PrivateShares", null, 2131746388, new Object[0]));
            hd7Var.a();
            return;
        }
        cq6 cq6Var = (cq6) view;
        int i11 = id7Var.J;
        xa7 xa7Var2 = (i < i11 || i >= id7Var.K) ? null : (xa7) id7Var.y.get(i - i11);
        TLRPC.Message message = xa7Var2.k;
        TL_stories.StoryItem storyItem2 = xa7Var2.l;
        long B0 = xa7.B0(message);
        if (xa7Var2.y4()) {
            TLObject X1 = ri3.D(B0) ? id7Var.getMessagesController().X1(Long.valueOf(B0)) : id7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            cq6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? fi6.M0(2131747778, null) : fi6.G(i2, "Views", new Object[0]), i != id7Var.K - 1);
            cy5 cy5Var = new cy5(this, xa7Var2, (byte) 14);
            cq6Var.r = storyItem2;
            cq6Var.a.setOnClickListener(cy5Var);
            return;
        }
        cq6Var.r = null;
        cq6Var.a.setOnClickListener(null);
        if (!ri3.D(B0)) {
            TLRPC.Chat M0 = id7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!bf2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", fi6.G(i12, "Members", new Object[0]), fi6.G(xa7Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = fi6.G(xa7Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                cq6Var.c(chat, null, format, i != id7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = id7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        id7 id7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                id7Var.getResourceProvider();
                view = new wla(context, (ms9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new hd7(id7Var, context);
                        view.setLayoutParams(new ng9(-1, -2));
                    } else if (i == 6) {
                        view = new r54(context, 16);
                        view.setLayoutParams(new ng9(-1, 16));
                    } else if (i != 7) {
                        view = new kh6(context, bm.M(40.0f), bm.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                wg0 wg0Var = new wg0(id7Var.getResourceProvider());
                id7Var.d0 = wg0Var;
                view = new fd7(this, this.c, i2, wg0Var, id7Var.getResourceProvider());
            } else {
                tl5 tl5Var = new tl5(this.c, vxb.A6, 16, 11, false, id7Var.getResourceProvider());
                tl5Var.setHeight(43);
                view = tl5Var;
            }
        } else {
            cq6 cq6Var = new cq6(this.c, 6, 2, false, id7Var.getResourceProvider());
            cq6Var.setDividerColor(vxb.X6);
            view = cq6Var;
        }
        return new kf9(view);
    }
}
