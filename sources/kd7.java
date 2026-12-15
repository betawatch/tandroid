// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kd7 extends dg9 {
    public final Context c;
    public final /* synthetic */ md7 d;

    public kd7(md7 md7Var, Context context) {
        this.d = md7Var;
        this.c = context;
    }

    @Override // jg9
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof fq6) {
            ((fq6) view).a();
        }
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 0) {
            return ((fq6) fh9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // jg9
    public final int b() {
        return this.d.R;
    }

    @Override // jg9
    public final int d(int i) {
        md7 md7Var = this.d;
        if (md7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == md7Var.I || i == md7Var.P) {
            return 2;
        }
        if (i == md7Var.L) {
            return 3;
        }
        if (i == md7Var.M) {
            return 4;
        }
        if (i == md7Var.O) {
            return 5;
        }
        if (i == md7Var.Q) {
            return 6;
        }
        return i == md7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = fh9Var.f;
        View view = fh9Var.a;
        md7 md7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                gzb.Z(view, this.c, R.drawable.greydivider_bottom, eyb.V6);
                return;
            }
            if (i7 == 2) {
                wl5 wl5Var = (wl5) view;
                if (i == md7Var.P) {
                    wl5Var.setTopMargin(9);
                    wl5Var.setPadding(0, 0, 0, bm.M(8.0f));
                    wl5Var.setText(ii6.a0("StatisticOverview", null, 2131744455, new Object[0]));
                    return;
                } else {
                    wl5Var.setTopMargin(11);
                    wl5Var.setPadding(0, 0, 0, 0);
                    wl5Var.setText(ii6.a0("PublicShares", null, 2131746225, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                dbb dbbVar = (dbb) view;
                dbbVar.e(md7Var.r, false);
                dbbVar.setLayoutParams(new rg9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    dbb dbbVar2 = (dbb) view;
                    dbbVar2.e(md7Var.s, false);
                    dbbVar2.setLayoutParams(new rg9(-1, -2));
                    return;
                }
                return;
            }
            ld7 ld7Var = (ld7) view;
            TextView[] textViewArr = ld7Var.a;
            TextView[] textViewArr2 = ld7Var.b;
            md7 md7Var2 = ld7Var.c;
            qbb qbbVar = md7Var2.f0;
            bb7 bb7Var = md7Var2.n;
            if (qbbVar != null) {
                i3 = qbbVar.d();
                i4 = qbbVar.a();
                i5 = qbbVar.c();
            } else {
                boolean y4 = bb7Var.y4();
                TL_stories.StoryItem storyItem = bb7Var.l;
                int i8 = y4 ? storyItem.views.views_count : bb7Var.k.views;
                int i9 = bb7Var.y4() ? storyItem.views.forwards_count : bb7Var.k.forwards;
                if (bb7Var.y4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (bb7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < bb7Var.k.reactions.results.size(); i10++) {
                        i6 += bb7Var.k.reactions.results.get(i10).count;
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
            textViewArr2[0].setText(ii6.M0(2131744453, null));
            textViewArr[1].setText(bm.p0(md7Var2.V, 0));
            textViewArr2[1].setText(ii6.a0("PublicShares", null, 2131746225, new Object[0]));
            textViewArr[2].setText(bm.p0(i5, 0));
            textViewArr2[2].setText(ii6.a0("Reactions", null, 2131746029, new Object[0]));
            TLRPC.ChatFull chatFull = md7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(bm.p0(Math.max(0, i4 - md7Var2.V), 0));
            textViewArr2[3].setText(ii6.a0("PrivateShares", null, 2131746388, new Object[0]));
            ld7Var.a();
            return;
        }
        fq6 fq6Var = (fq6) view;
        int i11 = md7Var.J;
        bb7 bb7Var2 = (i < i11 || i >= md7Var.K) ? null : (bb7) md7Var.y.get(i - i11);
        TLRPC.Message message = bb7Var2.k;
        TL_stories.StoryItem storyItem2 = bb7Var2.l;
        long B0 = bb7.B0(message);
        if (bb7Var2.y4()) {
            TLObject X1 = si3.D(B0) ? md7Var.getMessagesController().X1(Long.valueOf(B0)) : md7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            fq6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? ii6.M0(2131747778, null) : ii6.G(i2, "Views", new Object[0]), i != md7Var.K - 1);
            fy5 fy5Var = new fy5(this, bb7Var2, (byte) 14);
            fq6Var.r = storyItem2;
            fq6Var.a.setOnClickListener(fy5Var);
            return;
        }
        fq6Var.r = null;
        fq6Var.a.setOnClickListener(null);
        if (!si3.D(B0)) {
            TLRPC.Chat M0 = md7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!bf2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", ii6.G(i12, "Members", new Object[0]), ii6.G(bb7Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = ii6.G(bb7Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                fq6Var.c(chat, null, format, i != md7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = md7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        md7 md7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                md7Var.getResourceProvider();
                view = new ama(context, (qs9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new ld7(md7Var, context);
                        view.setLayoutParams(new rg9(-1, -2));
                    } else if (i == 6) {
                        view = new u54(context, 16);
                        view.setLayoutParams(new rg9(-1, 16));
                    } else if (i != 7) {
                        view = new nh6(context, bm.M(40.0f), bm.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                wg0 wg0Var = new wg0(md7Var.getResourceProvider());
                md7Var.d0 = wg0Var;
                view = new jd7(this, this.c, i2, wg0Var, md7Var.getResourceProvider());
            } else {
                wl5 wl5Var = new wl5(this.c, eyb.A6, 16, 11, false, md7Var.getResourceProvider());
                wl5Var.setHeight(43);
                view = wl5Var;
            }
        } else {
            fq6 fq6Var = new fq6(this.c, 6, 2, false, md7Var.getResourceProvider());
            fq6Var.setDividerColor(eyb.X6);
            view = fq6Var;
        }
        return new of9(view);
    }
}
