// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ok7 extends to9 {
    public final Context c;
    public final /* synthetic */ qk7 d;

    public ok7(qk7 qk7Var, Context context) {
        this.d = qk7Var;
        this.c = context;
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
            return ((yw6) vp9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // zo9
    public final int b() {
        return this.d.U;
    }

    @Override // zo9
    public final int d(int i) {
        qk7 qk7Var = this.d;
        if (qk7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == qk7Var.L || i == qk7Var.S) {
            return 2;
        }
        if (i == qk7Var.O) {
            return 3;
        }
        if (i == qk7Var.P) {
            return 4;
        }
        if (i == qk7Var.R) {
            return 5;
        }
        if (i == qk7Var.T) {
            return 6;
        }
        return i == qk7Var.Q ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = vp9Var.f;
        View view = vp9Var.a;
        qk7 qk7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                n9c.Z(view, this.c, R.drawable.greydivider_bottom, l8c.V6);
                return;
            }
            if (i7 == 2) {
                xr5 xr5Var = (xr5) view;
                if (i == qk7Var.S) {
                    xr5Var.setTopMargin(9);
                    xr5Var.setPadding(0, 0, 0, cn.M(8.0f));
                    xr5Var.setText(xo6.a0("StatisticOverview", null, 2131744345, new Object[0]));
                    return;
                } else {
                    xr5Var.setTopMargin(11);
                    xr5Var.setPadding(0, 0, 0, 0);
                    xr5Var.setText(xo6.a0("PublicShares", null, 2131746144, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                wkb wkbVar = (wkb) view;
                wkbVar.e(qk7Var.r, false);
                wkbVar.setLayoutParams(new hp9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    wkb wkbVar2 = (wkb) view;
                    wkbVar2.e(qk7Var.s, false);
                    wkbVar2.setLayoutParams(new hp9(-1, -2));
                    return;
                }
                return;
            }
            pk7 pk7Var = (pk7) view;
            TextView[] textViewArr = pk7Var.a;
            TextView[] textViewArr2 = pk7Var.b;
            qk7 qk7Var2 = pk7Var.c;
            jlb jlbVar = qk7Var2.i0;
            fi7 fi7Var = qk7Var2.n;
            if (jlbVar != null) {
                i3 = jlbVar.d();
                i4 = jlbVar.a();
                i5 = jlbVar.c();
            } else {
                boolean I4 = fi7Var.I4();
                TL_stories.StoryItem storyItem = fi7Var.l;
                int i8 = I4 ? storyItem.views.views_count : fi7Var.k.views;
                int i9 = fi7Var.I4() ? storyItem.views.forwards_count : fi7Var.k.forwards;
                if (fi7Var.I4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (fi7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < fi7Var.k.reactions.results.size(); i10++) {
                        i6 += fi7Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(cn.p0(i3, 0));
            textViewArr2[0].setText(xo6.M0(2131744343, null));
            textViewArr[1].setText(cn.p0(qk7Var2.Y, 0));
            textViewArr2[1].setText(xo6.a0("PublicShares", null, 2131746144, new Object[0]));
            textViewArr[2].setText(cn.p0(i5, 0));
            textViewArr2[2].setText(xo6.a0("Reactions", null, 2131745948, new Object[0]));
            TLRPC.ChatFull chatFull = qk7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(cn.p0(Math.max(0, i4 - qk7Var2.Y), 0));
            textViewArr2[3].setText(xo6.a0("PrivateShares", null, 2131746307, new Object[0]));
            pk7Var.a();
            return;
        }
        yw6 yw6Var = (yw6) view;
        int i11 = qk7Var.M;
        fi7 fi7Var2 = (i < i11 || i >= qk7Var.N) ? null : (fi7) qk7Var.y.get(i - i11);
        TLRPC.Message message = fi7Var2.k;
        TL_stories.StoryItem storyItem2 = fi7Var2.l;
        long E0 = fi7.E0(message);
        if (fi7Var2.I4()) {
            TLObject a2 = km3.D(E0) ? qk7Var.getMessagesController().a2(Long.valueOf(E0)) : qk7Var.getMessagesController().N0(Long.valueOf(-E0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            yw6Var.c(a2, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? xo6.M0(2131747698, null) : xo6.G(i2, "Views", new Object[0]), i != qk7Var.N - 1);
            r46 r46Var = new r46(this, fi7Var2, (byte) 14);
            yw6Var.r = storyItem2;
            yw6Var.a.setOnClickListener(r46Var);
            return;
        }
        yw6Var.r = null;
        yw6Var.a.setOnClickListener(null);
        if (!km3.D(E0)) {
            TLRPC.Chat N0 = qk7Var.getMessagesController().N0(Long.valueOf(-E0));
            if (!hh2.T(N0) || N0.megagroup) {
                int i12 = N0.participants_count;
                chat2 = N0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", xo6.G(i12, "Members", new Object[0]), xo6.G(fi7Var2.k.views, "Views", new Object[0]));
                    chat = N0;
                }
            } else {
                format = xo6.G(fi7Var2.k.views, "Views", new Object[0]);
                chat = N0;
            }
            if (chat == null) {
                yw6Var.c(chat, null, format, i != qk7Var.N - 1);
                return;
            }
            return;
        }
        chat2 = qk7Var.getMessagesController().a2(Long.valueOf(E0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        qk7 qk7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                qk7Var.getResourceProvider();
                view = new qva(context, (dg9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new pk7(qk7Var, context);
                        view.setLayoutParams(new hp9(-1, -2));
                    } else if (i == 6) {
                        view = new u94(context, 16);
                        view.setLayoutParams(new hp9(-1, 16));
                    } else if (i != 7) {
                        view = new co6(context, cn.M(40.0f), cn.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                ii0 ii0Var = new ii0(qk7Var.getResourceProvider());
                qk7Var.g0 = ii0Var;
                view = new nk7(this, this.c, i2, ii0Var, qk7Var.getResourceProvider());
            } else {
                xr5 xr5Var = new xr5(this.c, l8c.A6, 16, 11, false, qk7Var.getResourceProvider());
                xr5Var.setHeight(43);
                view = xr5Var;
            }
        } else {
            yw6 yw6Var = new yw6(6, 2, qk7Var.getResourceProvider(), this.c, false);
            yw6Var.setDividerColor(l8c.X6);
            view = yw6Var;
        }
        return new eo9(view);
    }
}
