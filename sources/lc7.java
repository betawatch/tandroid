// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lc7 extends xe9 {
    public final Context c;
    public final /* synthetic */ nc7 d;

    public lc7(nc7 nc7Var, Context context) {
        this.d = nc7Var;
        this.c = context;
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 0) {
            return ((ip6) zf9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // df9
    public final int b() {
        return this.d.R;
    }

    @Override // df9
    public final int d(int i) {
        nc7 nc7Var = this.d;
        if (nc7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == nc7Var.I || i == nc7Var.P) {
            return 2;
        }
        if (i == nc7Var.L) {
            return 3;
        }
        if (i == nc7Var.M) {
            return 4;
        }
        if (i == nc7Var.O) {
            return 5;
        }
        if (i == nc7Var.Q) {
            return 6;
        }
        return i == nc7Var.N ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = zf9Var.f;
        View view = zf9Var.a;
        nc7 nc7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                hxb.Z(view, this.c, R.drawable.greydivider_bottom, jwb.b7);
                return;
            }
            if (i7 == 2) {
                yk5 yk5Var = (yk5) view;
                if (i == nc7Var.P) {
                    yk5Var.setTopMargin(9);
                    yk5Var.setPadding(0, 0, 0, am.M(8.0f));
                    yk5Var.setText(jh6.a0("StatisticOverview", null, 2131744471, new Object[0]));
                    return;
                } else {
                    yk5Var.setTopMargin(11);
                    yk5Var.setPadding(0, 0, 0, 0);
                    yk5Var.setText(jh6.a0("PublicShares", null, 2131746241, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                m9b m9bVar = (m9b) view;
                m9bVar.e(nc7Var.r, false);
                m9bVar.setLayoutParams(new lf9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    m9b m9bVar2 = (m9b) view;
                    m9bVar2.e(nc7Var.s, false);
                    m9bVar2.setLayoutParams(new lf9(-1, -2));
                    return;
                }
                return;
            }
            mc7 mc7Var = (mc7) view;
            TextView[] textViewArr = mc7Var.a;
            TextView[] textViewArr2 = mc7Var.b;
            nc7 nc7Var2 = mc7Var.c;
            z9b z9bVar = nc7Var2.f0;
            ca7 ca7Var = nc7Var2.n;
            if (z9bVar != null) {
                i3 = z9bVar.d();
                i4 = z9bVar.a();
                i5 = z9bVar.c();
            } else {
                boolean x4 = ca7Var.x4();
                TL_stories.StoryItem storyItem = ca7Var.l;
                int i8 = x4 ? storyItem.views.views_count : ca7Var.k.views;
                int i9 = ca7Var.x4() ? storyItem.views.forwards_count : ca7Var.k.forwards;
                if (ca7Var.x4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (ca7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < ca7Var.k.reactions.results.size(); i10++) {
                        i6 += ca7Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(am.p0(i3, 0));
            textViewArr2[0].setText(jh6.M0(2131744469, null));
            textViewArr[1].setText(am.p0(nc7Var2.V, 0));
            textViewArr2[1].setText(jh6.a0("PublicShares", null, 2131746241, new Object[0]));
            textViewArr[2].setText(am.p0(i5, 0));
            textViewArr2[2].setText(jh6.a0("Reactions", null, 2131746045, new Object[0]));
            TLRPC.ChatFull chatFull = nc7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(am.p0(Math.max(0, i4 - nc7Var2.V), 0));
            textViewArr2[3].setText(jh6.a0("PrivateShares", null, 2131746404, new Object[0]));
            mc7Var.a();
            return;
        }
        ip6 ip6Var = (ip6) view;
        int i11 = nc7Var.J;
        ca7 ca7Var2 = (i < i11 || i >= nc7Var.K) ? null : (ca7) nc7Var.y.get(i - i11);
        TLRPC.Message message = ca7Var2.k;
        TL_stories.StoryItem storyItem2 = ca7Var2.l;
        long B0 = ca7.B0(message);
        if (ca7Var2.x4()) {
            TLObject X1 = fi3.D(B0) ? nc7Var.getMessagesController().X1(Long.valueOf(B0)) : nc7Var.getMessagesController().M0(Long.valueOf(-B0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            ip6Var.c(X1, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? jh6.M0(2131747794, null) : jh6.G(i2, "Views", new Object[0]), i != nc7Var.K - 1);
            gx5 gx5Var = new gx5(this, ca7Var2, (byte) 14);
            ip6Var.r = storyItem2;
            ip6Var.a.setOnClickListener(gx5Var);
            return;
        }
        ip6Var.r = null;
        ip6Var.a.setOnClickListener(null);
        if (!fi3.D(B0)) {
            TLRPC.Chat M0 = nc7Var.getMessagesController().M0(Long.valueOf(-B0));
            if (!ve2.T(M0) || M0.megagroup) {
                int i12 = M0.participants_count;
                chat2 = M0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", jh6.G(i12, "Members", new Object[0]), jh6.G(ca7Var2.k.views, "Views", new Object[0]));
                    chat = M0;
                }
            } else {
                format = jh6.G(ca7Var2.k.views, "Views", new Object[0]);
                chat = M0;
            }
            if (chat == null) {
                ip6Var.c(chat, null, format, i != nc7Var.K - 1);
                return;
            }
            return;
        }
        chat2 = nc7Var.getMessagesController().X1(Long.valueOf(B0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        nc7 nc7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                nc7Var.getResourceProvider();
                view = new mka(context, (gp9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new mc7(nc7Var, context);
                        view.setLayoutParams(new lf9(-1, -2));
                    } else if (i == 6) {
                        view = new d54(context, 16);
                        view.setLayoutParams(new lf9(-1, 16));
                    } else if (i != 7) {
                        view = new og6(context, am.M(40.0f), am.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                wg0 wg0Var = new wg0(nc7Var.getResourceProvider());
                nc7Var.d0 = wg0Var;
                view = new kc7(this, this.c, i2, wg0Var, nc7Var.getResourceProvider());
            } else {
                yk5 yk5Var = new yk5(this.c, jwb.G6, 16, 11, false, nc7Var.getResourceProvider());
                yk5Var.setHeight(43);
                view = yk5Var;
            }
        } else {
            ip6 ip6Var = new ip6(this.c, 6, 2, false, nc7Var.getResourceProvider());
            ip6Var.setDividerColor(jwb.d7);
            view = ip6Var;
        }
        return new ie9(view);
    }
}
