// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ek7 extends no9 {
    public final Context c;
    public final /* synthetic */ gk7 d;

    public ek7(gk7 gk7Var, Context context) {
        this.d = gk7Var;
        this.c = context;
    }

    @Override // to9
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 0) {
            return ((sw6) pp9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override // to9
    public final int b() {
        return this.d.U;
    }

    @Override // to9
    public final int d(int i) {
        gk7 gk7Var = this.d;
        if (gk7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i == gk7Var.L || i == gk7Var.S) {
            return 2;
        }
        if (i == gk7Var.O) {
            return 3;
        }
        if (i == gk7Var.P) {
            return 4;
        }
        if (i == gk7Var.R) {
            return 5;
        }
        if (i == gk7Var.T) {
            return 6;
        }
        return i == gk7Var.Q ? 7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        String format;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = pp9Var.f;
        View view = pp9Var.a;
        gk7 gk7Var = this.d;
        if (i7 != 0) {
            if (i7 == 1) {
                qsd.Z(view, this.c, R.drawable.greydivider_bottom, ord.V6);
                return;
            }
            if (i7 == 2) {
                or5 or5Var = (or5) view;
                if (i == gk7Var.S) {
                    or5Var.setTopMargin(9);
                    or5Var.setPadding(0, 0, 0, an.M(8.0f));
                    or5Var.setText(qo6.a0("StatisticOverview", null, 2131744348, new Object[0]));
                    return;
                } else {
                    or5Var.setTopMargin(11);
                    or5Var.setPadding(0, 0, 0, 0);
                    or5Var.setText(qo6.a0("PublicShares", null, 2131746147, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                pkb pkbVar = (pkb) view;
                pkbVar.e(gk7Var.r, false);
                pkbVar.setLayoutParams(new bp9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    pkb pkbVar2 = (pkb) view;
                    pkbVar2.e(gk7Var.s, false);
                    pkbVar2.setLayoutParams(new bp9(-1, -2));
                    return;
                }
                return;
            }
            fk7 fk7Var = (fk7) view;
            TextView[] textViewArr = fk7Var.a;
            TextView[] textViewArr2 = fk7Var.b;
            gk7 gk7Var2 = fk7Var.c;
            clb clbVar = gk7Var2.i0;
            vh7 vh7Var = gk7Var2.n;
            if (clbVar != null) {
                i3 = clbVar.d();
                i4 = clbVar.a();
                i5 = clbVar.c();
            } else {
                boolean I4 = vh7Var.I4();
                TL_stories.StoryItem storyItem = vh7Var.l;
                int i8 = I4 ? storyItem.views.views_count : vh7Var.k.views;
                int i9 = vh7Var.I4() ? storyItem.views.forwards_count : vh7Var.k.forwards;
                if (vh7Var.I4()) {
                    i6 = storyItem.views.reactions_count;
                } else if (vh7Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < vh7Var.k.reactions.results.size(); i10++) {
                        i6 += vh7Var.k.reactions.results.get(i10).count;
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
            textViewArr[0].setText(an.p0(i3, 0));
            textViewArr2[0].setText(qo6.M0(2131744346, null));
            textViewArr[1].setText(an.p0(gk7Var2.Y, 0));
            textViewArr2[1].setText(qo6.a0("PublicShares", null, 2131746147, new Object[0]));
            textViewArr[2].setText(an.p0(i5, 0));
            textViewArr2[2].setText(qo6.a0("Reactions", null, 2131745951, new Object[0]));
            TLRPC.ChatFull chatFull = gk7Var2.a;
            if (chatFull != null && (chatFull.available_reactions instanceof g2c) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(an.p0(Math.max(0, i4 - gk7Var2.Y), 0));
            textViewArr2[3].setText(qo6.a0("PrivateShares", null, 2131746310, new Object[0]));
            fk7Var.a();
            return;
        }
        sw6 sw6Var = (sw6) view;
        int i11 = gk7Var.M;
        vh7 vh7Var2 = (i < i11 || i >= gk7Var.N) ? null : (vh7) gk7Var.y.get(i - i11);
        TLRPC.Message message = vh7Var2.k;
        TL_stories.StoryItem storyItem2 = vh7Var2.l;
        long E0 = vh7.E0(message);
        if (vh7Var2.I4()) {
            TLObject b2 = dm3.D(E0) ? gk7Var.getMessagesController().b2(Long.valueOf(E0)) : gk7Var.getMessagesController().O0(Long.valueOf(-E0));
            TL_stories.StoryViews storyViews = storyItem2.views;
            sw6Var.c(b2, null, (storyViews == null || (i2 = storyViews.views_count) == 0) ? qo6.M0(2131747701, null) : qo6.G(i2, "Views", new Object[0]), i != gk7Var.N - 1);
            j46 j46Var = new j46(this, vh7Var2, (byte) 14);
            sw6Var.r = storyItem2;
            sw6Var.a.setOnClickListener(j46Var);
            return;
        }
        sw6Var.r = null;
        sw6Var.a.setOnClickListener(null);
        if (!dm3.D(E0)) {
            TLRPC.Chat O0 = gk7Var.getMessagesController().O0(Long.valueOf(-E0));
            if (!yg2.T(O0) || O0.megagroup) {
                int i12 = O0.participants_count;
                chat2 = O0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", qo6.G(i12, "Members", new Object[0]), qo6.G(vh7Var2.k.views, "Views", new Object[0]));
                    chat = O0;
                }
            } else {
                format = qo6.G(vh7Var2.k.views, "Views", new Object[0]);
                chat = O0;
            }
            if (chat == null) {
                sw6Var.c(chat, null, format, i != gk7Var.N - 1);
                return;
            }
            return;
        }
        chat2 = gk7Var.getMessagesController().b2(Long.valueOf(E0));
        format = null;
        chat = chat2;
        if (chat == null) {
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        gk7 gk7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                gk7Var.getResourceProvider();
                view = new iva(context, (de9) null);
            } else if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        view = new fk7(gk7Var, context);
                        view.setLayoutParams(new bp9(-1, -2));
                    } else if (i == 6) {
                        view = new o94(context, 16);
                        view.setLayoutParams(new bp9(-1, 16));
                    } else if (i != 7) {
                        view = new vn6(context, an.M(40.0f), an.M(120.0f));
                    }
                }
                int i2 = i == 4 ? 1 : 2;
                fi0 fi0Var = new fi0(gk7Var.getResourceProvider());
                gk7Var.g0 = fi0Var;
                view = new dk7(this, this.c, i2, fi0Var, gk7Var.getResourceProvider());
            } else {
                or5 or5Var = new or5(this.c, ord.A6, 16, 11, false, gk7Var.getResourceProvider());
                or5Var.setHeight(43);
                view = or5Var;
            }
        } else {
            sw6 sw6Var = new sw6(6, 2, gk7Var.getResourceProvider(), this.c, false);
            sw6Var.setDividerColor(ord.X6);
            view = sw6Var;
        }
        return new yn9(view);
    }
}
